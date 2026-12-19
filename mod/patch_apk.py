#!/usr/bin/env python3
"""Patch base.apk do Claude 1.261211.51: API HTTP local + cleartext liberado.

- Troca a string DEX exata "https://api.anthropic.com" (len 25) por
  "http://xxxxx@127.0.0.1:80" (len 25), mantendo o string_data_item valido.
- No network_security_config.xml (AXML binario), muda todo atributo
  cleartextTrafficPermitted de false para true.
- Remove assinaturas antigas de META-INF; o apksigner assina depois.
"""

import hashlib
import struct
import sys
import zipfile
import zlib

OLD_URL = b"https://api.anthropic.com"
NEW_URL = b"http://xxxxx@127.0.0.1:80"
if len(OLD_URL) != 25 or len(NEW_URL) != 25:
    raise SystemExit("Tamanhos de URL inesperados")

# DEX string_data_item: ULEB128 utf16_size (25 = 1 byte) + MUTF-8 + NUL.
OLD_STR = bytes([len(OLD_URL)]) + OLD_URL + b"\x00"
NEW_STR = bytes([len(NEW_URL)]) + NEW_URL + b"\x00"

NSCA_PATH = "res/xml/network_security_config.xml"
ATTR_NAME = "cleartextTrafficPermitted"


def fix_dex_header(data):
    """Recalcula assinatura SHA-1 (20 bytes em 12) e checksum Adler32 (4 bytes em 8)."""
    if len(data) < 112 or data[:4] != b"dex\n" or data[7:8] != b"\x00":
        raise ValueError("DEX invalido")
    buf = bytearray(data)
    buf[12:32] = hashlib.sha1(bytes(buf[32:])).digest()
    checksum = zlib.adler32(bytes(buf[12:])) & 0xFFFFFFFF
    struct.pack_into("<I", buf, 8, checksum)
    return bytes(buf)


def check_dex_header(data):
    if len(data) < 112 or data[:4] != b"dex\n" or data[7:8] != b"\x00":
        return False
    if hashlib.sha1(data[32:]).digest() != data[12:32]:
        return False
    return (zlib.adler32(data[12:]) & 0xFFFFFFFF) == struct.unpack_from("<I", data, 8)[0]


def read_len8(buf, pos):
    b0 = buf[pos]
    pos += 1
    if b0 & 0x80:
        return ((b0 & 0x7F) << 8) | buf[pos], pos + 1
    return b0, pos


def decode_string_pool(buf, off, size):
    chunk_type, header_size, chunk_size = struct.unpack_from("<HHI", buf, off)
    if chunk_type != 0x0001:
        raise ValueError("network_security_config: chunk nao e string pool")
    if chunk_size != size:
        raise ValueError(f"string pool inconsistente: {size} != {chunk_size}")
    str_count, _style_count, flags, strings_start, _styles_start = struct.unpack_from(
        "<IIIII", buf, off + 8
    )
    if not (flags & 0x100):
        raise ValueError("network_security_config: string pool nao e UTF-8")
    offsets = struct.unpack_from(f"<{str_count}I", buf, off + header_size)
    base = off + strings_start
    out = []
    for rel in offsets:
        pos = base + rel
        _utf16_len, pos = read_len8(buf, pos)
        byte_len, pos = read_len8(buf, pos)
        out.append(buf[pos : pos + byte_len].decode("utf-8"))
    return out


def patch_nsca(data):
    buf = bytearray(data)
    if len(buf) < 8 or struct.unpack_from("<H", buf, 0)[0] != 0x0003:
        raise ValueError("network_security_config: XML binario invalido")
    strings = None
    found = 0
    changed = 0
    pos = 8
    while pos + 8 <= len(buf):
        chunk_type, _header_size, chunk_size = struct.unpack_from("<HHI", buf, pos)
        if chunk_size < 8 or pos + chunk_size > len(buf):
            raise ValueError(f"chunk invalido em 0x{pos:x}")
        if chunk_type == 0x0001:
            strings = decode_string_pool(buf, pos, chunk_size)
        elif chunk_type == 0x0102:
            if strings is None:
                raise ValueError("start element antes do string pool")
            attr_start, attr_size, attr_count = struct.unpack_from(
                "<HHH", buf, pos + 16 + 8
            )
            attr_base = pos + 16 + attr_start
            for i in range(attr_count):
                a = attr_base + i * attr_size
                if a + 20 > len(buf):
                    raise ValueError("atributo fora do XML")
                a_name = struct.unpack_from("<I", buf, a + 4)[0]
                tv_size = buf[a + 12]
                tv_type = buf[a + 15]
                tv_data = struct.unpack_from("<I", buf, a + 16)[0]
                if a_name < len(strings) and strings[a_name] == ATTR_NAME:
                    if tv_type != 0x12 or tv_size != 8:
                        raise ValueError(f"{ATTR_NAME} nao e booleano")
                    found += 1
                    if tv_data != 1:
                        struct.pack_into("<I", buf, a + 16, 1)
                        changed += 1
        pos += chunk_size
    if found != 2:
        raise ValueError(f"esperava 2 atributos {ATTR_NAME}, achei {found}")
    return bytes(buf), found, changed


def is_old_signature(name):
    low = name.lower()
    if low == "meta-inf/manifest.mf":
        return True
    return low.startswith("meta-inf/") and low.endswith((".sf", ".rsa", ".dsa", ".ec"))


def patch_apk(src, dst):
    dex_hits = 0
    xml_changed = 0
    with zipfile.ZipFile(src, "r") as zin, zipfile.ZipFile(dst, "w") as zout:
        if NSCA_PATH not in zin.namelist():
            raise ValueError("network_security_config.xml ausente no base.apk")
        for info in zin.infolist():
            name = info.filename
            if is_old_signature(name):
                continue
            data = zin.read(info)
            if name.startswith("classes") and name.endswith(".dex"):
                n = data.count(OLD_STR)
                if n:
                    data = fix_dex_header(data.replace(OLD_STR, NEW_STR))
                    dex_hits += n
            elif name == NSCA_PATH:
                data, _found, changed = patch_nsca(data)
                xml_changed += changed
            zi = zipfile.ZipInfo(name, date_time=info.date_time)
            zi.compress_type = info.compress_type
            zi.external_attr = info.external_attr
            zi.internal_attr = info.internal_attr
            zi.create_system = info.create_system
            zout.writestr(zi, data)
    if dex_hits != 1:
        raise ValueError(f"esperava 1 URL antiga em DEX, achei {dex_hits}")
    if xml_changed not in (1, 2):
        raise ValueError(f"esperava alterar 1 ou 2 atributos NSCA, alterei {xml_changed}")
    verify_apk(dst)


def verify_apk(path):
    import os
    old_left = 0
    new_count = 0
    dex_files = 0
    with zipfile.ZipFile(path, "r") as z:
        for name in z.namelist():
            if name.startswith("classes") and name.endswith(".dex"):
                data = z.read(name)
                dex_files += 1
                if not check_dex_header(data):
                    raise ValueError(f"DEX com assinatura/checksum invalido: {name}")
                old_left += data.count(OLD_STR)
                new_count += data.count(NEW_STR)
        _patched, found, changed = patch_nsca(z.read(NSCA_PATH))
        if changed != 0:
            raise ValueError("NSCA ainda tem cleartext false")
    if old_left != 0:
        raise ValueError(f"URL antiga restou em DEX: {old_left}")
    if new_count != 1:
        raise ValueError(f"URL nova esperada 1x em DEX, achei {new_count}")
    print(
        f"OK: {dex_files} DEX validos, {new_count} URL trocada, "
        f"{found} atributos NSCA true, tamanho {os.path.getsize(path)} bytes"
    )


def main():
    if len(sys.argv) != 3:
        raise SystemExit("uso: patch_apk.py <base.apk original> <base-patched.apk>")
    patch_apk(sys.argv[1], sys.argv[2])


if __name__ == "__main__":
    main()
