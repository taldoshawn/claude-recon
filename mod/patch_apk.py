#!/usr/bin/env python3
"""Patch base.apk do Claude 1.261211.51 para API local em http://localhost:8000.

- Mantem a string pool do DEX intacta (ordenada). Localiza o indice de
  "https://api.anthropic.com" e o indice ja existente de
  "http://localhost:8000" (f89.p/BD) e troca as instrucoes const-string
  que carregam a URL antiga para o indice da URL local.
- Recalcula assinatura SHA-1 e checksum Adler32 dos DEX alterados.
- Muda cleartextTrafficPermitted de false para true no
  res/xml/network_security_config.xml (AXML binario).
- Remove assinaturas antigas de META-INF; o apksigner assina depois.
"""

import hashlib
import struct
import sys
import zipfile
import zlib

OLD_URL = b"https://api.anthropic.com"
NEW_URL = b"http://localhost:8000"
NSCA_PATH = "res/xml/network_security_config.xml"
ATTR_NAME = "cleartextTrafficPermitted"


def read_uleb128(buf, pos):
    result = 0
    shift = 0
    while True:
        if pos >= len(buf):
            raise ValueError("ULEB128 truncado")
        b = buf[pos]
        pos += 1
        result |= (b & 0x7F) << shift
        if not (b & 0x80):
            return result, pos
        shift += 7
        if shift > 35:
            raise ValueError("ULEB128 invalido")


def read_sleb128(buf, pos):
    result = 0
    shift = 0
    while True:
        if pos >= len(buf):
            raise ValueError("SLEB128 truncado")
        b = buf[pos]
        pos += 1
        result |= (b & 0x7F) << shift
        shift += 7
        if not (b & 0x80):
            if shift < 32 and (b & 0x40):
                result -= 1 << shift
            return result, pos
        if shift > 35:
            raise ValueError("SLEB128 invalido")


def fix_dex_header(data):
    """Recalcula assinatura SHA-1 (12..32) e checksum Adler32 (8..12)."""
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
    checksum = struct.unpack_from("<I", data, 8)[0]
    return checksum == (zlib.adler32(data[12:]) & 0xFFFFFFFF)


def read_dex_strings(data):
    if len(data) < 112 or data[:4] != b"dex\n":
        raise ValueError("DEX invalido")
    str_count, str_off = struct.unpack_from("<II", data, 0x38)
    if str_off < 0 or str_off + str_count * 4 > len(data):
        raise ValueError("string_ids fora do DEX")
    out = []
    for i in range(str_count):
        off = struct.unpack_from("<I", data, str_off + i * 4)[0]
        _utf16_len, p = read_uleb128(data, off)
        end = data.index(0, p)
        out.append(bytes(data[p:end]))
    return out


def code_item_offsets(data):
    if len(data) < 112:
        raise ValueError("DEX invalido")
    map_off = struct.unpack_from("<I", data, 0x34)[0]
    if map_off + 4 > len(data):
        raise ValueError("map_list fora do DEX")
    map_size = struct.unpack_from("<I", data, map_off)[0]
    code_off = None
    code_count = None
    for i in range(map_size):
        item_off = map_off + 4 + i * 12
        if item_off + 12 > len(data):
            raise ValueError("map_item fora do DEX")
        item_type, _unused, size, off = struct.unpack_from("<HHII", data, item_off)
        if item_type == 0x2001:
            code_off = off
            code_count = size
    if code_off is None:
        return []
    out = []
    pos = code_off
    for _ in range(code_count):
        if pos + 16 > len(data):
            raise ValueError("code_item fora do DEX")
        out.append(pos)
        _regs, _ins, _outs, tries_size, _debug, insns_size = struct.unpack_from(
            "<HHHHII", data, pos
        )
        if pos + 16 + insns_size * 2 > len(data):
            raise ValueError("insns fora do DEX")
        p = pos + 16 + insns_size * 2
        if tries_size:
            if insns_size & 1:
                p += 2
            p += tries_size * 8
            if p > len(data):
                raise ValueError("try_item fora do DEX")
            handlers_size, p = read_uleb128(data, p)
            for _h in range(handlers_size):
                h_size, p = read_sleb128(data, p)
                if h_size <= 0:
                    _catch_all, p = read_uleb128(data, p)
                for _k in range(abs(h_size)):
                    _type_idx, p = read_uleb128(data, p)
                    _addr, p = read_uleb128(data, p)
        pos = (p + 3) & ~3
    if pos > len(data) + 3:
        raise ValueError("fim dos code_items fora do DEX")
    return out


def insn_units(word):
    op = word & 0xFF
    if op in (
        0x00, 0x0E, 0x0F, 0x10, 0x11, 0x12, 0x1D, 0x1E, 0x21, 0x27, 0x28,
    ):
        return 1
    if 0x01 <= op <= 0x0D or 0x7B <= op <= 0x8F or 0xB0 <= op <= 0xCF:
        return 1
    if op in (
        0x02, 0x05, 0x08, 0x13, 0x15, 0x16, 0x19, 0x1A, 0x1C, 0x1F, 0x20,
        0x22, 0x23, 0x29, 0xFE, 0xFF,
    ):
        return 2
    if 0x2D <= op <= 0x3D or 0x44 <= op <= 0x6D or 0x90 <= op <= 0xAF:
        return 2
    if 0xD0 <= op <= 0xE2:
        return 2
    if op in (
        0x03, 0x06, 0x09, 0x14, 0x17, 0x1B, 0x24, 0x25, 0x26, 0x2A, 0x2B,
        0x2C, 0xFC, 0xFD,
    ):
        return 3
    if 0x6E <= op <= 0x72 or 0x74 <= op <= 0x78:
        return 3
    if op in (0xFA, 0xFB):
        return 4
    if op == 0x18:
        return 5
    return 1


def find_const_string_refs(buf, target_idx):
    refs = []
    for pos in code_item_offsets(buf):
        insns_size = struct.unpack_from("<I", buf, pos + 12)[0]
        base = pos + 16

        def word(i):
            return struct.unpack_from("<H", buf, base + i * 2)[0]

        i = 0
        while i < insns_size:
            w = word(i)
            if w == 0x0100 and i + 1 < insns_size:
                i += 4 + word(i + 1) * 2
                continue
            if w == 0x0200 and i + 1 < insns_size:
                i += 2 + word(i + 1) * 4
                continue
            if w == 0x0300 and i + 3 < insns_size:
                elem_width = word(i + 1)
                size = word(i + 2) | (word(i + 3) << 16)
                i += 4 + (elem_width * size + 1) // 2
                continue
            op = w & 0xFF
            if op == 0x1A:
                if i + 1 < insns_size and word(i + 1) == target_idx:
                    refs.append((base + (i + 1) * 2, False))
                i += 2
                continue
            if op == 0x1B:
                if i + 2 < insns_size:
                    idx = word(i + 1) | (word(i + 2) << 16)
                    if idx == target_idx:
                        refs.append((base + (i + 1) * 2, True))
                i += 3
                continue
            i += insn_units(w)
    return refs


def patch_dex_refs(data, old_idx, new_idx):
    buf = bytearray(data)
    refs = find_const_string_refs(buf, old_idx)
    if not refs:
        raise ValueError("URL antiga sem const-string no DEX")
    for off, jumbo in refs:
        if jumbo:
            struct.pack_into("<I", buf, off, new_idx)
        else:
            if new_idx > 0xFFFF:
                raise ValueError("indice novo nao cabe em const-string 16 bits")
            struct.pack_into("<H", buf, off, new_idx)
    patched = fix_dex_header(bytes(buf))
    if find_const_string_refs(patched, old_idx):
        raise ValueError("sobrou referencia a URL antiga no DEX")
    return patched, len(refs)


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
        raise ValueError("string pool inconsistente")
    str_count, _style_count, flags, strings_start, _styles_start = struct.unpack_from(
        "<IIIII", buf, off + 8
    )
    if not (flags & 0x100):
        raise ValueError("network_security_config: string pool nao e UTF-8")
    offsets = struct.unpack_from("<%dI" % str_count, buf, off + header_size)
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
            raise ValueError("chunk invalido em 0x%x" % pos)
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
                        raise ValueError("%s nao e booleano" % ATTR_NAME)
                    found += 1
                    if tv_data != 1:
                        struct.pack_into("<I", buf, a + 16, 1)
                        changed += 1
        pos += chunk_size
    if found != 2:
        raise ValueError("esperava 2 atributos %s, achei %d" % (ATTR_NAME, found))
    return bytes(buf), found, changed


def is_old_signature(name):
    low = name.lower()
    if low == "meta-inf/manifest.mf":
        return True
    return low.startswith("meta-inf/") and low.endswith((".sf", ".rsa", ".dsa", ".ec"))


def patch_apk(src, dst):
    patched_refs = 0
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
                strs = read_dex_strings(data)
                if OLD_URL in strs:
                    old_idx = strs.index(OLD_URL)
                    if NEW_URL not in strs:
                        raise ValueError("%s ausente no string pool do %s" % (NEW_URL, name))
                    new_idx = strs.index(NEW_URL)
                    data, nrefs = patch_dex_refs(data, old_idx, new_idx)
                    patched_refs += nrefs
                    print("%s: URL %d -> %d em %d const-string" % (name, old_idx, new_idx, nrefs))
            elif name == NSCA_PATH:
                data, _found, changed = patch_nsca(data)
                xml_changed += changed
            zi = zipfile.ZipInfo(name, date_time=info.date_time)
            zi.compress_type = info.compress_type
            zi.external_attr = info.external_attr
            zi.internal_attr = info.internal_attr
            zi.create_system = info.create_system
            zout.writestr(zi, data)
    if patched_refs < 1:
        raise ValueError("nenhuma const-string da URL antiga encontrada")
    if xml_changed not in (1, 2):
        raise ValueError("esperava alterar 1 ou 2 atributos NSCA, alterei %d" % xml_changed)
    return verify_apk(dst, patched_refs, xml_changed)


def verify_apk(path, patched_refs, xml_changed):
    dex_files = 0
    old_refs_left = 0
    new_refs = 0
    dex_with_old = 0
    with zipfile.ZipFile(path, "r") as z:
        for name in z.namelist():
            if name.startswith("classes") and name.endswith(".dex"):
                data = z.read(name)
                dex_files += 1
                if not check_dex_header(data):
                    raise ValueError("DEX com assinatura/checksum invalido: %s" % name)
                strs = read_dex_strings(data)
                if OLD_URL in strs:
                    dex_with_old += 1
                    old_idx = strs.index(OLD_URL)
                    if NEW_URL not in strs:
                        raise ValueError("NEW_URL ausente em %s" % name)
                    new_idx = strs.index(NEW_URL)
                    old_refs_left += len(find_const_string_refs(data, old_idx))
                    new_refs += len(find_const_string_refs(data, new_idx))
        _patched, found, changed = patch_nsca(z.read(NSCA_PATH))
        if changed != 0:
            raise ValueError("NSCA ainda tem cleartext false")
    if old_refs_left != 0:
        raise ValueError("sobraram %d refs a URL antiga" % old_refs_left)
    if dex_with_old != 1:
        raise ValueError("esperava 1 DEX com URL antiga, achei %d" % dex_with_old)
    if new_refs < 1:
        raise ValueError("nenhuma const-string da URL local apos patch")
    print(
        "OK: %d DEX validos, %d refs trocadas, %d refs URL local, %d atributos NSCA true, %d bytes"
        % (dex_files, patched_refs, new_refs, found, len(open(path, "rb").read()))
    )


def main():
    if len(sys.argv) != 3:
        raise SystemExit("uso: patch_apk.py <base.apk original> <base-patched.apk>")
    patch_apk(sys.argv[1], sys.argv[2])


if __name__ == "__main__":
    main()
