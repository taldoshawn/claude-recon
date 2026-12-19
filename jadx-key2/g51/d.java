package g51;

import h9.bf;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static int B(Object obj, float f, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 6) == 0) {
            return (((bf) mVar).H(f) ? 4 : 2) | i24;
        }
        return i24;
    }

    public static int B0(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) != 0) {
            return i39;
        }
        int i100 = 16;
        if ((i24 & 2) == 0 && ((bf) mVar).K(j)) {
            i100 = 32;
        }
        return i100 | i39;
    }

    public static int B1(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) != 0) {
            return i39;
        }
        int i100 = 16;
        if ((i24 & 2) == 0 && ((bf) mVar).L(obj2)) {
            i100 = 32;
        }
        return i100 | i39;
    }

    public static int B2(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 2) != 0) {
            return i39 | 48;
        }
        if ((i & 48) == 0) {
            return (((bf) mVar).H(f) ? 32 : 16) | i39;
        }
        return i39;
    }

    public static int B3(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i39 & 2) != 0) {
            return i100 | 48;
        }
        if ((i24 & 48) == 0) {
            return (((bf) mVar).J(i) ? 32 : 16) | i100;
        }
        return i100;
    }

    public static int B4(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 2) != 0) {
            return i39 | 48;
        }
        if ((i & 48) == 0) {
            return (((bf) mVar).K(j) ? 32 : 16) | i39;
        }
        return i39;
    }

    public static int B5(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 2) != 0) {
            return i39 | 48;
        }
        if ((i & 48) == 0) {
            return (((bf) mVar).L(obj2) ? 32 : 16) | i39;
        }
        return i39;
    }

    public static int B6(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 2) != 0) {
            return i39 | 48;
        }
        if ((i & 48) == 0) {
            return (((bf) mVar).M(z) ? 32 : 16) | i39;
        }
        return i39;
    }

    public static int B7(Object obj, float f, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) == 0) {
            return (((bf) mVar).H(f) ? 256 : 128) | i24;
        }
        return i24;
    }

    public static int B8(Object obj, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 384) == 0) {
            return (((bf) mVar).J(i) ? 256 : 128) | i39;
        }
        return i39;
    }

    public static int B9(Object obj, long j, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) == 0) {
            return (((bf) mVar).K(j) ? 256 : 128) | i24;
        }
        return i24;
    }

    public static int BB(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) == 0) {
            return (((bf) mVar).L(obj2) ? 256 : 128) | i24;
        }
        return i24;
    }

    public static int BC(Object obj, boolean z, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) == 0) {
            return (((bf) mVar).M(z) ? 256 : 128) | i24;
        }
        return i24;
    }

    public static int BD(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) != 0) {
            return i39;
        }
        int i100 = 128;
        if ((i24 & 4) == 0 && ((bf) mVar).H(f)) {
            i100 = 256;
        }
        return i100 | i39;
    }

    public static int BF(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 384) != 0) {
            return i100;
        }
        int i101 = 128;
        if ((i39 & 4) == 0 && ((bf) mVar).J(i)) {
            i101 = 256;
        }
        return i101 | i100;
    }

    public static int BG(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) != 0) {
            return i39;
        }
        int i100 = 128;
        if ((i24 & 4) == 0 && ((bf) mVar).K(j)) {
            i100 = 256;
        }
        return i100 | i39;
    }

    public static int BH(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) != 0) {
            return i39;
        }
        int i100 = 128;
        if ((i24 & 4) == 0 && ((bf) mVar).L(obj2)) {
            i100 = 256;
        }
        return i100 | i39;
    }

    public static int BJ(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) != 0) {
            return i39;
        }
        int i100 = 128;
        if ((i24 & 4) == 0 && ((bf) mVar).M(z)) {
            i100 = 256;
        }
        return i100 | i39;
    }

    public static int BK(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 4) != 0) {
            return i39 | 384;
        }
        if ((i & 384) == 0) {
            return (((bf) mVar).H(f) ? 256 : 128) | i39;
        }
        return i39;
    }

    public static int BL(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i39 & 4) != 0) {
            return i100 | 384;
        }
        if ((i24 & 384) == 0) {
            return (((bf) mVar).J(i) ? 256 : 128) | i100;
        }
        return i100;
    }

    public static int BM(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 4) != 0) {
            return i39 | 384;
        }
        if ((i & 384) == 0) {
            return (((bf) mVar).K(j) ? 256 : 128) | i39;
        }
        return i39;
    }

    public static int BN(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 4) != 0) {
            return i39 | 384;
        }
        if ((i & 384) == 0) {
            return (((bf) mVar).L(obj2) ? 256 : 128) | i39;
        }
        return i39;
    }

    public static int BP(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 4) != 0) {
            return i39 | 384;
        }
        if ((i & 384) == 0) {
            return (((bf) mVar).M(z) ? 256 : 128) | i39;
        }
        return i39;
    }

    public static int BQ(Object obj, float f, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) == 0) {
            return (((bf) mVar).H(f) ? 2048 : 1024) | i24;
        }
        return i24;
    }

    public static int BR(Object obj, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 3072) == 0) {
            return (((bf) mVar).J(i) ? 2048 : 1024) | i39;
        }
        return i39;
    }

    public static int BS(Object obj, long j, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) == 0) {
            return (((bf) mVar).K(j) ? 2048 : 1024) | i24;
        }
        return i24;
    }

    public static int BT(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) == 0) {
            return (((bf) mVar).L(obj2) ? 2048 : 1024) | i24;
        }
        return i24;
    }

    public static int BV(Object obj, boolean z, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) == 0) {
            return (((bf) mVar).M(z) ? 2048 : 1024) | i24;
        }
        return i24;
    }

    public static int BW(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) != 0) {
            return i39;
        }
        int i100 = 1024;
        if ((i24 & 8) == 0 && ((bf) mVar).H(f)) {
            i100 = 2048;
        }
        return i100 | i39;
    }

    public static int BX(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 3072) != 0) {
            return i100;
        }
        int i101 = 1024;
        if ((i39 & 8) == 0 && ((bf) mVar).J(i)) {
            i101 = 2048;
        }
        return i101 | i100;
    }

    public static int BZ(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) != 0) {
            return i39;
        }
        int i100 = 1024;
        if ((i24 & 8) == 0 && ((bf) mVar).K(j)) {
            i100 = 2048;
        }
        return i100 | i39;
    }

    public static int C(Object obj, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 6) == 0) {
            return (((bf) mVar).J(i) ? 4 : 2) | i39;
        }
        return i39;
    }

    public static int C0(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) != 0) {
            return i39;
        }
        int i100 = 1024;
        if ((i24 & 8) == 0 && ((bf) mVar).L(obj2)) {
            i100 = 2048;
        }
        return i100 | i39;
    }

    public static int C1(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) != 0) {
            return i39;
        }
        int i100 = 1024;
        if ((i24 & 8) == 0 && ((bf) mVar).M(z)) {
            i100 = 2048;
        }
        return i100 | i39;
    }

    public static int C2(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 8) != 0) {
            return i39 | 3072;
        }
        if ((i & 3072) == 0) {
            return (((bf) mVar).H(f) ? 2048 : 1024) | i39;
        }
        return i39;
    }

    public static int C3(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i39 & 8) != 0) {
            return i100 | 3072;
        }
        if ((i24 & 3072) == 0) {
            return (((bf) mVar).J(i) ? 2048 : 1024) | i100;
        }
        return i100;
    }

    public static int C4(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 8) != 0) {
            return i39 | 3072;
        }
        if ((i & 3072) == 0) {
            return (((bf) mVar).K(j) ? 2048 : 1024) | i39;
        }
        return i39;
    }

    public static int C5(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 8) != 0) {
            return i39 | 3072;
        }
        if ((i & 3072) == 0) {
            return (((bf) mVar).L(obj2) ? 2048 : 1024) | i39;
        }
        return i39;
    }

    public static int C6(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 8) != 0) {
            return i39 | 3072;
        }
        if ((i & 3072) == 0) {
            return (((bf) mVar).M(z) ? 2048 : 1024) | i39;
        }
        return i39;
    }

    public static int C7(Object obj, float f, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) == 0) {
            return (((bf) mVar).H(f) ? 16384 : 8192) | i24;
        }
        return i24;
    }

    public static int C8(Object obj, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 24576) == 0) {
            return (((bf) mVar).J(i) ? 16384 : 8192) | i39;
        }
        return i39;
    }

    public static int C9(Object obj, long j, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) == 0) {
            return (((bf) mVar).K(j) ? 16384 : 8192) | i24;
        }
        return i24;
    }

    public static int CB(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) == 0) {
            return (((bf) mVar).L(obj2) ? 16384 : 8192) | i24;
        }
        return i24;
    }

    public static int CC(Object obj, boolean z, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) == 0) {
            return (((bf) mVar).M(z) ? 16384 : 8192) | i24;
        }
        return i24;
    }

    public static int CD(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) != 0) {
            return i39;
        }
        int i100 = 8192;
        if ((i24 & 16) == 0 && ((bf) mVar).H(f)) {
            i100 = 16384;
        }
        return i100 | i39;
    }

    public static int CF(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 24576) != 0) {
            return i100;
        }
        int i101 = 8192;
        if ((i39 & 16) == 0 && ((bf) mVar).J(i)) {
            i101 = 16384;
        }
        return i101 | i100;
    }

    public static int CG(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) != 0) {
            return i39;
        }
        int i100 = 8192;
        if ((i24 & 16) == 0 && ((bf) mVar).K(j)) {
            i100 = 16384;
        }
        return i100 | i39;
    }

    public static int CH(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) != 0) {
            return i39;
        }
        int i100 = 8192;
        if ((i24 & 16) == 0 && ((bf) mVar).L(obj2)) {
            i100 = 16384;
        }
        return i100 | i39;
    }

    public static int CJ(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) != 0) {
            return i39;
        }
        int i100 = 8192;
        if ((i24 & 16) == 0 && ((bf) mVar).M(z)) {
            i100 = 16384;
        }
        return i100 | i39;
    }

    public static int CK(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 16) != 0) {
            return i39 | 24576;
        }
        if ((i & 24576) == 0) {
            return (((bf) mVar).H(f) ? 16384 : 8192) | i39;
        }
        return i39;
    }

    public static int CL(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i39 & 16) != 0) {
            return i100 | 24576;
        }
        if ((i24 & 24576) == 0) {
            return (((bf) mVar).J(i) ? 16384 : 8192) | i100;
        }
        return i100;
    }

    public static int CM(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 16) != 0) {
            return i39 | 24576;
        }
        if ((i & 24576) == 0) {
            return (((bf) mVar).K(j) ? 16384 : 8192) | i39;
        }
        return i39;
    }

    public static int CN(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 16) != 0) {
            return i39 | 24576;
        }
        if ((i & 24576) == 0) {
            return (((bf) mVar).L(obj2) ? 16384 : 8192) | i39;
        }
        return i39;
    }

    public static int CP(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 16) != 0) {
            return i39 | 24576;
        }
        if ((i & 24576) == 0) {
            return (((bf) mVar).M(z) ? 16384 : 8192) | i39;
        }
        return i39;
    }

    public static int CQ(Object obj, float f, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 196608) == 0) {
            return (((bf) mVar).H(f) ? 131072 : 65536) | i24;
        }
        return i24;
    }

    public static int CR(Object obj, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 196608) == 0) {
            return (((bf) mVar).J(i) ? 131072 : 65536) | i39;
        }
        return i39;
    }

    public static int CS(Object obj, long j, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 196608) == 0) {
            return (((bf) mVar).K(j) ? 131072 : 65536) | i24;
        }
        return i24;
    }

    public static int CT(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 196608) == 0) {
            return (((bf) mVar).L(obj2) ? 131072 : 65536) | i24;
        }
        return i24;
    }

    public static int CV(Object obj, boolean z, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 196608) == 0) {
            return (((bf) mVar).M(z) ? 131072 : 65536) | i24;
        }
        return i24;
    }

    public static int CW(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 196608) != 0) {
            return i39;
        }
        int i100 = 65536;
        if ((i24 & 32) == 0 && ((bf) mVar).H(f)) {
            i100 = 131072;
        }
        return i100 | i39;
    }

    public static int CX(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 196608) != 0) {
            return i100;
        }
        int i101 = 65536;
        if ((i39 & 32) == 0 && ((bf) mVar).J(i)) {
            i101 = 131072;
        }
        return i101 | i100;
    }

    public static int CZ(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 196608) != 0) {
            return i39;
        }
        int i100 = 65536;
        if ((i24 & 32) == 0 && ((bf) mVar).K(j)) {
            i100 = 131072;
        }
        return i100 | i39;
    }

    public static int D(Object obj, long j, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 6) == 0) {
            return (((bf) mVar).K(j) ? 4 : 2) | i24;
        }
        return i24;
    }

    public static int D0(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 196608) != 0) {
            return i39;
        }
        int i100 = 65536;
        if ((i24 & 32) == 0 && ((bf) mVar).L(obj2)) {
            i100 = 131072;
        }
        return i100 | i39;
    }

    public static int D1(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 196608) != 0) {
            return i39;
        }
        int i100 = 65536;
        if ((i24 & 32) == 0 && ((bf) mVar).M(z)) {
            i100 = 131072;
        }
        return i100 | i39;
    }

    public static int D2(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 32) != 0) {
            return i39 | 196608;
        }
        if ((i & 196608) == 0) {
            return (((bf) mVar).H(f) ? 131072 : 65536) | i39;
        }
        return i39;
    }

    public static int D3(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i39 & 32) != 0) {
            return i100 | 196608;
        }
        if ((i24 & 196608) == 0) {
            return (((bf) mVar).J(i) ? 131072 : 65536) | i100;
        }
        return i100;
    }

    public static int D4(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 32) != 0) {
            return i39 | 196608;
        }
        if ((i & 196608) == 0) {
            return (((bf) mVar).K(j) ? 131072 : 65536) | i39;
        }
        return i39;
    }

    public static int D5(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 32) != 0) {
            return i39 | 196608;
        }
        if ((i & 196608) == 0) {
            return (((bf) mVar).L(obj2) ? 131072 : 65536) | i39;
        }
        return i39;
    }

    public static int D6(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 32) != 0) {
            return i39 | 196608;
        }
        if ((i & 196608) == 0) {
            return (((bf) mVar).M(z) ? 131072 : 65536) | i39;
        }
        return i39;
    }

    public static int D7(Object obj, float f, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 1572864) == 0) {
            return (((bf) mVar).H(f) ? 1048576 : 524288) | i24;
        }
        return i24;
    }

    public static int D8(Object obj, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 1572864) == 0) {
            return (((bf) mVar).J(i) ? 1048576 : 524288) | i39;
        }
        return i39;
    }

    public static int D9(Object obj, long j, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 1572864) == 0) {
            return (((bf) mVar).K(j) ? 1048576 : 524288) | i24;
        }
        return i24;
    }

    public static int DB(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 1572864) == 0) {
            return (((bf) mVar).L(obj2) ? 1048576 : 524288) | i24;
        }
        return i24;
    }

    public static int DC(Object obj, boolean z, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 1572864) == 0) {
            return (((bf) mVar).M(z) ? 1048576 : 524288) | i24;
        }
        return i24;
    }

    public static int DD(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 1572864) != 0) {
            return i39;
        }
        int i100 = 524288;
        if ((i24 & 64) == 0 && ((bf) mVar).H(f)) {
            i100 = 1048576;
        }
        return i100 | i39;
    }

    public static int DF(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 1572864) != 0) {
            return i100;
        }
        int i101 = 524288;
        if ((i39 & 64) == 0 && ((bf) mVar).J(i)) {
            i101 = 1048576;
        }
        return i101 | i100;
    }

    public static int DG(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 1572864) != 0) {
            return i39;
        }
        int i100 = 524288;
        if ((i24 & 64) == 0 && ((bf) mVar).K(j)) {
            i100 = 1048576;
        }
        return i100 | i39;
    }

    public static int DH(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 1572864) != 0) {
            return i39;
        }
        int i100 = 524288;
        if ((i24 & 64) == 0 && ((bf) mVar).L(obj2)) {
            i100 = 1048576;
        }
        return i100 | i39;
    }

    public static int DJ(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 1572864) != 0) {
            return i39;
        }
        int i100 = 524288;
        if ((i24 & 64) == 0 && ((bf) mVar).M(z)) {
            i100 = 1048576;
        }
        return i100 | i39;
    }

    public static int DK(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 64) != 0) {
            return i39 | 1572864;
        }
        if ((i & 1572864) == 0) {
            return (((bf) mVar).H(f) ? 1048576 : 524288) | i39;
        }
        return i39;
    }

    public static int DL(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i39 & 64) != 0) {
            return i100 | 1572864;
        }
        if ((i24 & 1572864) == 0) {
            return (((bf) mVar).J(i) ? 1048576 : 524288) | i100;
        }
        return i100;
    }

    public static int DM(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 64) != 0) {
            return i39 | 1572864;
        }
        if ((i & 1572864) == 0) {
            return (((bf) mVar).L(obj2) ? 1048576 : 524288) | i39;
        }
        return i39;
    }

    public static int DN(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 64) != 0) {
            return i39 | 1572864;
        }
        if ((i & 1572864) == 0) {
            return (((bf) mVar).M(z) ? 1048576 : 524288) | i39;
        }
        return i39;
    }

    public static int DP(Object obj, float f, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 12582912) == 0) {
            return (((bf) mVar).H(f) ? 8388608 : 4194304) | i24;
        }
        return i24;
    }

    public static int DQ(Object obj, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 12582912) == 0) {
            return (((bf) mVar).J(i) ? 8388608 : 4194304) | i39;
        }
        return i39;
    }

    public static int DR(Object obj, long j, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 12582912) == 0) {
            return (((bf) mVar).K(j) ? 8388608 : 4194304) | i24;
        }
        return i24;
    }

    public static int DS(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 12582912) == 0) {
            return (((bf) mVar).L(obj2) ? 8388608 : 4194304) | i24;
        }
        return i24;
    }

    public static int DT(Object obj, boolean z, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 12582912) == 0) {
            return (((bf) mVar).M(z) ? 8388608 : 4194304) | i24;
        }
        return i24;
    }

    public static int DV(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 12582912) != 0) {
            return i39;
        }
        int i100 = 4194304;
        if ((i24 & 128) == 0 && ((bf) mVar).H(f)) {
            i100 = 8388608;
        }
        return i100 | i39;
    }

    public static int DW(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 12582912) != 0) {
            return i100;
        }
        int i101 = 4194304;
        if ((i39 & 128) == 0 && ((bf) mVar).J(i)) {
            i101 = 8388608;
        }
        return i101 | i100;
    }

    public static int DX(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 12582912) != 0) {
            return i39;
        }
        int i100 = 4194304;
        if ((i24 & 128) == 0 && ((bf) mVar).K(j)) {
            i100 = 8388608;
        }
        return i100 | i39;
    }

    public static int DZ(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 12582912) != 0) {
            return i39;
        }
        int i100 = 4194304;
        if ((i24 & 128) == 0 && ((bf) mVar).L(obj2)) {
            i100 = 8388608;
        }
        return i100 | i39;
    }

    public static int F(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 6) == 0) {
            return (((bf) mVar).L(obj2) ? 4 : 2) | i24;
        }
        return i24;
    }

    public static int F0(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 12582912) != 0) {
            return i39;
        }
        int i100 = 4194304;
        if ((i24 & 128) == 0 && ((bf) mVar).M(z)) {
            i100 = 8388608;
        }
        return i100 | i39;
    }

    public static int F1(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 128) != 0) {
            return i39 | 12582912;
        }
        if ((i & 12582912) == 0) {
            return (((bf) mVar).H(f) ? 8388608 : 4194304) | i39;
        }
        return i39;
    }

    public static int F2(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i39 & 128) != 0) {
            return i100 | 12582912;
        }
        if ((i24 & 12582912) == 0) {
            return (((bf) mVar).J(i) ? 8388608 : 4194304) | i100;
        }
        return i100;
    }

    public static int F3(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 128) != 0) {
            return i39 | 12582912;
        }
        if ((i & 12582912) == 0) {
            return (((bf) mVar).K(j) ? 8388608 : 4194304) | i39;
        }
        return i39;
    }

    public static int F4(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 128) != 0) {
            return i39 | 12582912;
        }
        if ((i & 12582912) == 0) {
            return (((bf) mVar).L(obj2) ? 8388608 : 4194304) | i39;
        }
        return i39;
    }

    public static int F5(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 128) != 0) {
            return i39 | 12582912;
        }
        if ((i & 12582912) == 0) {
            return (((bf) mVar).M(z) ? 8388608 : 4194304) | i39;
        }
        return i39;
    }

    public static int F6(Object obj, float f, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 100663296) == 0) {
            return (((bf) mVar).H(f) ? 67108864 : 33554432) | i24;
        }
        return i24;
    }

    public static int F7(Object obj, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 100663296) == 0) {
            return (((bf) mVar).J(i) ? 67108864 : 33554432) | i39;
        }
        return i39;
    }

    public static int F8(Object obj, long j, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 100663296) == 0) {
            return (((bf) mVar).K(j) ? 67108864 : 33554432) | i24;
        }
        return i24;
    }

    public static int F9(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 100663296) == 0) {
            return (((bf) mVar).L(obj2) ? 67108864 : 33554432) | i24;
        }
        return i24;
    }

    public static int FB(Object obj, boolean z, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 100663296) == 0) {
            return (((bf) mVar).M(z) ? 67108864 : 33554432) | i24;
        }
        return i24;
    }

    public static int FC(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 100663296) != 0) {
            return i39;
        }
        int i100 = 33554432;
        if ((i24 & 256) == 0 && ((bf) mVar).H(f)) {
            i100 = 67108864;
        }
        return i100 | i39;
    }

    public static int FD(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 100663296) != 0) {
            return i100;
        }
        int i101 = 33554432;
        if ((i39 & 256) == 0 && ((bf) mVar).J(i)) {
            i101 = 67108864;
        }
        return i101 | i100;
    }

    public static int FF(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 100663296) != 0) {
            return i39;
        }
        int i100 = 33554432;
        if ((i24 & 256) == 0 && ((bf) mVar).K(j)) {
            i100 = 67108864;
        }
        return i100 | i39;
    }

    public static int FG(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 100663296) != 0) {
            return i39;
        }
        int i100 = 33554432;
        if ((i24 & 256) == 0 && ((bf) mVar).L(obj2)) {
            i100 = 67108864;
        }
        return i100 | i39;
    }

    public static int FH(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 100663296) != 0) {
            return i39;
        }
        int i100 = 33554432;
        if ((i24 & 256) == 0 && ((bf) mVar).M(z)) {
            i100 = 67108864;
        }
        return i100 | i39;
    }

    public static int FJ(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 256) != 0) {
            return i39 | 100663296;
        }
        if ((i & 100663296) == 0) {
            return (((bf) mVar).H(f) ? 67108864 : 33554432) | i39;
        }
        return i39;
    }

    public static int FK(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i39 & 256) != 0) {
            return i100 | 100663296;
        }
        if ((i24 & 100663296) == 0) {
            return (((bf) mVar).J(i) ? 67108864 : 33554432) | i100;
        }
        return i100;
    }

    public static int FL(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 256) != 0) {
            return i39 | 100663296;
        }
        if ((i & 100663296) == 0) {
            return (((bf) mVar).K(j) ? 67108864 : 33554432) | i39;
        }
        return i39;
    }

    public static int FM(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 256) != 0) {
            return i39 | 100663296;
        }
        if ((i & 100663296) == 0) {
            return (((bf) mVar).L(obj2) ? 67108864 : 33554432) | i39;
        }
        return i39;
    }

    public static int FN(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 256) != 0) {
            return i39 | 100663296;
        }
        if ((i & 100663296) == 0) {
            return (((bf) mVar).M(z) ? 67108864 : 33554432) | i39;
        }
        return i39;
    }

    public static int FP(Object obj, float f, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 805306368) == 0) {
            return (((bf) mVar).H(f) ? 536870912 : 268435456) | i24;
        }
        return i24;
    }

    public static int FQ(Object obj, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 805306368) == 0) {
            return (((bf) mVar).J(i) ? 536870912 : 268435456) | i39;
        }
        return i39;
    }

    public static int FR(Object obj, long j, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 805306368) == 0) {
            return (((bf) mVar).K(j) ? 536870912 : 268435456) | i24;
        }
        return i24;
    }

    public static int FS(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 805306368) == 0) {
            return (((bf) mVar).L(obj2) ? 536870912 : 268435456) | i24;
        }
        return i24;
    }

    public static int FT(Object obj, boolean z, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 805306368) == 0) {
            return (((bf) mVar).M(z) ? 536870912 : 268435456) | i24;
        }
        return i24;
    }

    public static int FV(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 805306368) != 0) {
            return i39;
        }
        int i100 = 268435456;
        if ((i24 & 512) == 0 && ((bf) mVar).H(f)) {
            i100 = 536870912;
        }
        return i100 | i39;
    }

    public static int FW(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 805306368) != 0) {
            return i100;
        }
        int i101 = 268435456;
        if ((i39 & 512) == 0 && ((bf) mVar).J(i)) {
            i101 = 536870912;
        }
        return i101 | i100;
    }

    public static int FX(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 805306368) != 0) {
            return i39;
        }
        int i100 = 268435456;
        if ((i24 & 512) == 0 && ((bf) mVar).K(j)) {
            i100 = 536870912;
        }
        return i100 | i39;
    }

    public static int FZ(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 805306368) != 0) {
            return i39;
        }
        int i100 = 268435456;
        if ((i24 & 512) == 0 && ((bf) mVar).L(obj2)) {
            i100 = 536870912;
        }
        return i100 | i39;
    }

    public static int G(Object obj, boolean z, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 6) == 0) {
            return (((bf) mVar).M(z) ? 4 : 2) | i24;
        }
        return i24;
    }

    public static int G0(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 805306368) != 0) {
            return i39;
        }
        int i100 = 268435456;
        if ((i24 & 512) == 0 && ((bf) mVar).M(z)) {
            i100 = 536870912;
        }
        return i100 | i39;
    }

    public static int G1(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 512) != 0) {
            return i39 | 805306368;
        }
        if ((i & 805306368) == 0) {
            return (((bf) mVar).H(f) ? 536870912 : 268435456) | i39;
        }
        return i39;
    }

    public static int G2(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i39 & 512) != 0) {
            return i100 | 805306368;
        }
        if ((i24 & 805306368) == 0) {
            return (((bf) mVar).J(i) ? 536870912 : 268435456) | i100;
        }
        return i100;
    }

    public static int G3(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 512) != 0) {
            return i39 | 805306368;
        }
        if ((i & 805306368) == 0) {
            return (((bf) mVar).L(obj2) ? 536870912 : 268435456) | i39;
        }
        return i39;
    }

    public static int G4(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 512) != 0) {
            return i39 | 805306368;
        }
        if ((i & 805306368) == 0) {
            return (((bf) mVar).M(z) ? 536870912 : 268435456) | i39;
        }
        return i39;
    }

    public static int G5(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 6) == 0) {
            return (((bf) mVar).N(obj2) ? 4 : 2) | i24;
        }
        return i24;
    }

    public static int G6(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 1) != 0) {
            return i39 | 6;
        }
        if ((i & 6) == 0) {
            return (((bf) mVar).N(obj2) ? 4 : 2) | i39;
        }
        return i39;
    }

    public static int G7(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) == 0) {
            return (((bf) mVar).N(obj2) ? 32 : 16) | i24;
        }
        return i24;
    }

    public static int G8(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) != 0) {
            return i39;
        }
        int i100 = 16;
        if ((i24 & 2) == 0 && ((bf) mVar).N(obj2)) {
            i100 = 32;
        }
        return i100 | i39;
    }

    public static int G9(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 2) != 0) {
            return i39 | 48;
        }
        if ((i & 48) == 0) {
            return (((bf) mVar).N(obj2) ? 32 : 16) | i39;
        }
        return i39;
    }

    public static int GB(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) == 0) {
            return (((bf) mVar).N(obj2) ? 256 : 128) | i24;
        }
        return i24;
    }

    public static int GC(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) != 0) {
            return i39;
        }
        int i100 = 128;
        if ((i24 & 4) == 0 && ((bf) mVar).N(obj2)) {
            i100 = 256;
        }
        return i100 | i39;
    }

    public static int GD(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 4) != 0) {
            return i39 | 384;
        }
        if ((i & 384) == 0) {
            return (((bf) mVar).N(obj2) ? 256 : 128) | i39;
        }
        return i39;
    }

    public static int GF(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) == 0) {
            return (((bf) mVar).N(obj2) ? 2048 : 1024) | i24;
        }
        return i24;
    }

    public static int GG(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) != 0) {
            return i39;
        }
        int i100 = 1024;
        if ((i24 & 8) == 0 && ((bf) mVar).N(obj2)) {
            i100 = 2048;
        }
        return i100 | i39;
    }

    public static int GH(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 8) != 0) {
            return i39 | 3072;
        }
        if ((i & 3072) == 0) {
            return (((bf) mVar).N(obj2) ? 2048 : 1024) | i39;
        }
        return i39;
    }

    public static int GJ(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) == 0) {
            return (((bf) mVar).N(obj2) ? 16384 : 8192) | i24;
        }
        return i24;
    }

    public static int GK(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) != 0) {
            return i39;
        }
        int i100 = 8192;
        if ((i24 & 16) == 0 && ((bf) mVar).N(obj2)) {
            i100 = 16384;
        }
        return i100 | i39;
    }

    public static int GL(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 16) != 0) {
            return i39 | 24576;
        }
        if ((i & 24576) == 0) {
            return (((bf) mVar).N(obj2) ? 16384 : 8192) | i39;
        }
        return i39;
    }

    public static int GM(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 196608) == 0) {
            return (((bf) mVar).N(obj2) ? 131072 : 65536) | i24;
        }
        return i24;
    }

    public static int GN(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 196608) != 0) {
            return i39;
        }
        int i100 = 65536;
        if ((i24 & 32) == 0 && ((bf) mVar).N(obj2)) {
            i100 = 131072;
        }
        return i100 | i39;
    }

    public static int GP(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 32) != 0) {
            return i39 | 196608;
        }
        if ((i & 196608) == 0) {
            return (((bf) mVar).N(obj2) ? 131072 : 65536) | i39;
        }
        return i39;
    }

    public static int GQ(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 1572864) == 0) {
            return (((bf) mVar).N(obj2) ? 1048576 : 524288) | i24;
        }
        return i24;
    }

    public static int GR(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 1572864) != 0) {
            return i39;
        }
        int i100 = 524288;
        if ((i24 & 64) == 0 && ((bf) mVar).N(obj2)) {
            i100 = 1048576;
        }
        return i100 | i39;
    }

    public static int GS(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 64) != 0) {
            return i39 | 1572864;
        }
        if ((i & 1572864) == 0) {
            return (((bf) mVar).N(obj2) ? 1048576 : 524288) | i39;
        }
        return i39;
    }

    public static int GT(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 12582912) == 0) {
            return (((bf) mVar).N(obj2) ? 8388608 : 4194304) | i24;
        }
        return i24;
    }

    public static int GV(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 12582912) != 0) {
            return i39;
        }
        int i100 = 4194304;
        if ((i24 & 128) == 0 && ((bf) mVar).N(obj2)) {
            i100 = 8388608;
        }
        return i100 | i39;
    }

    public static int GW(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 128) != 0) {
            return i39 | 12582912;
        }
        if ((i & 12582912) == 0) {
            return (((bf) mVar).N(obj2) ? 8388608 : 4194304) | i39;
        }
        return i39;
    }

    public static int GX(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 100663296) == 0) {
            return (((bf) mVar).N(obj2) ? 67108864 : 33554432) | i24;
        }
        return i24;
    }

    public static int GZ(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 100663296) != 0) {
            return i39;
        }
        int i100 = 33554432;
        if ((i24 & 256) == 0 && ((bf) mVar).N(obj2)) {
            i100 = 67108864;
        }
        return i100 | i39;
    }

    public static int H(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 6) != 0) {
            return i39;
        }
        int i100 = 2;
        if ((i24 & 1) == 0 && ((bf) mVar).H(f)) {
            i100 = 4;
        }
        return i100 | i39;
    }

    public static int H0(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 256) != 0) {
            return i39 | 100663296;
        }
        if ((i & 100663296) == 0) {
            return (((bf) mVar).N(obj2) ? 67108864 : 33554432) | i39;
        }
        return i39;
    }

    public static int H1(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 805306368) == 0) {
            return (((bf) mVar).N(obj2) ? 536870912 : 268435456) | i24;
        }
        return i24;
    }

    public static int H2(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 805306368) != 0) {
            return i39;
        }
        int i100 = 268435456;
        if ((i24 & 512) == 0 && ((bf) mVar).N(obj2)) {
            i100 = 536870912;
        }
        return i100 | i39;
    }

    public static int H3(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 512) != 0) {
            return i39 | 805306368;
        }
        if ((i & 805306368) == 0) {
            return (((bf) mVar).N(obj2) ? 536870912 : 268435456) | i39;
        }
        return i39;
    }

    public static int H4(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 6) != 0) {
            return i24;
        }
        bf bfVar = (bf) mVar;
        return ((i & 8) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 4 : 2) | i24;
    }

    public static int H5(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 6) != 0) {
            return i39;
        }
        int i100 = 2;
        if ((i24 & 1) == 0) {
            bf bfVar = (bf) mVar;
            if ((i & 8) == 0 ? bfVar.L(obj2) : bfVar.N(obj2)) {
                i100 = 4;
            }
        }
        return i100 | i39;
    }

    public static int H6(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 1) != 0) {
            return i39 | 6;
        }
        if ((i & 6) != 0) {
            return i39;
        }
        bf bfVar = (bf) mVar;
        return ((i & 8) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 4 : 2) | i39;
    }

    public static int H7(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) != 0) {
            return i24;
        }
        bf bfVar = (bf) mVar;
        return ((i & 64) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 32 : 16) | i24;
    }

    public static int H8(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) != 0) {
            return i39;
        }
        int i100 = 16;
        if ((i24 & 2) == 0) {
            bf bfVar = (bf) mVar;
            if ((i & 64) == 0 ? bfVar.L(obj2) : bfVar.N(obj2)) {
                i100 = 32;
            }
        }
        return i100 | i39;
    }

    public static int H9(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 2) != 0) {
            return i39 | 48;
        }
        if ((i & 48) != 0) {
            return i39;
        }
        bf bfVar = (bf) mVar;
        return ((i & 64) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 32 : 16) | i39;
    }

    public static int HB(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) != 0) {
            return i24;
        }
        bf bfVar = (bf) mVar;
        return ((i & 512) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 256 : 128) | i24;
    }

    public static int HC(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 384) != 0) {
            return i39;
        }
        int i100 = 128;
        if ((i24 & 4) == 0) {
            bf bfVar = (bf) mVar;
            if ((i & 512) == 0 ? bfVar.L(obj2) : bfVar.N(obj2)) {
                i100 = 256;
            }
        }
        return i100 | i39;
    }

    public static int HD(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 4) != 0) {
            return i39 | 384;
        }
        if ((i & 384) != 0) {
            return i39;
        }
        bf bfVar = (bf) mVar;
        return ((i & 512) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 256 : 128) | i39;
    }

    public static int HF(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) != 0) {
            return i24;
        }
        bf bfVar = (bf) mVar;
        return ((i & 4096) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 2048 : 1024) | i24;
    }

    public static int HG(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 3072) != 0) {
            return i39;
        }
        int i100 = 1024;
        if ((i24 & 8) == 0) {
            bf bfVar = (bf) mVar;
            if ((i & 4096) == 0 ? bfVar.L(obj2) : bfVar.N(obj2)) {
                i100 = 2048;
            }
        }
        return i100 | i39;
    }

    public static int HH(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 8) != 0) {
            return i39 | 3072;
        }
        if ((i & 3072) != 0) {
            return i39;
        }
        bf bfVar = (bf) mVar;
        return ((i & 4096) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 2048 : 1024) | i39;
    }

    public static int HJ(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) != 0) {
            return i24;
        }
        bf bfVar = (bf) mVar;
        return ((i & 32768) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 16384 : 8192) | i24;
    }

    public static int HK(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 24576) != 0) {
            return i39;
        }
        int i100 = 8192;
        if ((i24 & 16) == 0) {
            bf bfVar = (bf) mVar;
            if ((i & 32768) == 0 ? bfVar.L(obj2) : bfVar.N(obj2)) {
                i100 = 16384;
            }
        }
        return i100 | i39;
    }

    public static int HL(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 16) != 0) {
            return i39 | 24576;
        }
        if ((i & 24576) != 0) {
            return i39;
        }
        bf bfVar = (bf) mVar;
        return ((i & 32768) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 16384 : 8192) | i39;
    }

    public static int HM(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((196608 & i) != 0) {
            return i24;
        }
        bf bfVar = (bf) mVar;
        return ((i & 262144) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 131072 : 65536) | i24;
    }

    public static int HN(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((196608 & i) != 0) {
            return i39;
        }
        int i100 = 65536;
        if ((i24 & 32) == 0) {
            bf bfVar = (bf) mVar;
            if ((i & 262144) == 0 ? bfVar.L(obj2) : bfVar.N(obj2)) {
                i100 = 131072;
            }
        }
        return i100 | i39;
    }

    public static int HP(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 32) != 0) {
            return i39 | 196608;
        }
        if ((i & 196608) != 0) {
            return i39;
        }
        bf bfVar = (bf) mVar;
        return ((i & 262144) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 131072 : 65536) | i39;
    }

    public static int HQ(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((1572864 & i) != 0) {
            return i24;
        }
        bf bfVar = (bf) mVar;
        return ((i & 2097152) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 1048576 : 524288) | i24;
    }

    public static int HR(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((1572864 & i) != 0) {
            return i39;
        }
        int i100 = 524288;
        if ((i24 & 64) == 0) {
            bf bfVar = (bf) mVar;
            if ((i & 2097152) == 0 ? bfVar.L(obj2) : bfVar.N(obj2)) {
                i100 = 1048576;
            }
        }
        return i100 | i39;
    }

    public static int HS(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 64) != 0) {
            return i39 | 1572864;
        }
        if ((i & 1572864) != 0) {
            return i39;
        }
        bf bfVar = (bf) mVar;
        return ((i & 2097152) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 1048576 : 524288) | i39;
    }

    public static int HT(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((12582912 & i) != 0) {
            return i24;
        }
        bf bfVar = (bf) mVar;
        return ((i & 16777216) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 8388608 : 4194304) | i24;
    }

    public static int HV(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((12582912 & i) != 0) {
            return i39;
        }
        int i100 = 4194304;
        if ((i24 & 128) == 0) {
            bf bfVar = (bf) mVar;
            if ((i & 16777216) == 0 ? bfVar.L(obj2) : bfVar.N(obj2)) {
                i100 = 8388608;
            }
        }
        return i100 | i39;
    }

    public static int HW(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 128) != 0) {
            return i39 | 12582912;
        }
        if ((i & 12582912) != 0) {
            return i39;
        }
        bf bfVar = (bf) mVar;
        return ((i & 16777216) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 8388608 : 4194304) | i39;
    }

    public static int HX(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((100663296 & i) != 0) {
            return i24;
        }
        bf bfVar = (bf) mVar;
        return ((i & 134217728) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 67108864 : 33554432) | i24;
    }

    public static int HZ(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((100663296 & i) != 0) {
            return i39;
        }
        int i100 = 33554432;
        if ((i24 & 256) == 0) {
            bf bfVar = (bf) mVar;
            if ((i & 134217728) == 0 ? bfVar.L(obj2) : bfVar.N(obj2)) {
                i100 = 67108864;
            }
        }
        return i100 | i39;
    }

    public static int J(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 6) != 0) {
            return i100;
        }
        int i101 = 2;
        if ((i39 & 1) == 0 && ((bf) mVar).J(i)) {
            i101 = 4;
        }
        return i101 | i100;
    }

    public static int J0(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 256) != 0) {
            return i39 | 100663296;
        }
        if ((i & 100663296) != 0) {
            return i39;
        }
        bf bfVar = (bf) mVar;
        return ((i & 134217728) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 67108864 : 33554432) | i39;
    }

    public static int J1(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((805306368 & i) != 0) {
            return i24;
        }
        bf bfVar = (bf) mVar;
        return ((i & 1073741824) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 536870912 : 268435456) | i24;
    }

    public static int J2(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((805306368 & i) != 0) {
            return i39;
        }
        int i100 = 268435456;
        if ((i24 & 512) == 0) {
            bf bfVar = (bf) mVar;
            if ((i & 1073741824) == 0 ? bfVar.L(obj2) : bfVar.N(obj2)) {
                i100 = 536870912;
            }
        }
        return i100 | i39;
    }

    public static int J3(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 512) != 0) {
            return i39 | 805306368;
        }
        if ((i & 805306368) != 0) {
            return i39;
        }
        bf bfVar = (bf) mVar;
        return ((i & 1073741824) == 0 ? bfVar.L(obj2) : bfVar.N(obj2) ? 536870912 : 268435456) | i39;
    }

    public static boolean J4(Object obj, int i) {
        return ((bf) ((h9.m) obj)).C1((306783379 & i) != 306783378, i & 1);
    }

    public static boolean J5(Object obj, int i) {
        return ((bf) ((h9.m) obj)).C1((74899 & i) != 74898, i & 1);
    }

    public static boolean J6(Object obj, int i) {
        return ((bf) ((h9.m) obj)).C1((i & 19) != 18, i & 1);
    }

    public static boolean J7(Object obj, int i) {
        return ((bf) ((h9.m) obj)).C1((38347923 & i) != 38347922, i & 1);
    }

    public static boolean J8(Object obj, int i) {
        return ((bf) ((h9.m) obj)).C1((i & 9363) != 9362, i & 1);
    }

    public static boolean J9(Object obj, int i) {
        return ((bf) ((h9.m) obj)).C1((i & 3) != 2, i & 1);
    }

    public static boolean JB(Object obj, int i) {
        return ((bf) ((h9.m) obj)).C1((4793491 & i) != 4793490, i & 1);
    }

    public static boolean JC(Object obj, int i) {
        return ((bf) ((h9.m) obj)).C1((i & 1171) != 1170, i & 1);
    }

    public static boolean JD(Object obj, int i) {
        return ((bf) ((h9.m) obj)).C1((599187 & i) != 599186, i & 1);
    }

    public static boolean JF(Object obj, int i) {
        return ((bf) ((h9.m) obj)).C1((i & 147) != 146, i & 1);
    }

    public static int K(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 6) != 0) {
            return i39;
        }
        int i100 = 2;
        if ((i24 & 1) == 0 && ((bf) mVar).K(j)) {
            i100 = 4;
        }
        return i100 | i39;
    }

    public static int L(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 6) != 0) {
            return i39;
        }
        int i100 = 2;
        if ((i24 & 1) == 0 && ((bf) mVar).L(obj2)) {
            i100 = 4;
        }
        return i100 | i39;
    }

    public static int M(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 1) != 0) {
            return i39 | 6;
        }
        if ((i & 6) == 0) {
            return (((bf) mVar).H(f) ? 4 : 2) | i39;
        }
        return i39;
    }

    public static int N(Object obj, long j, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 1) != 0) {
            return i39 | 6;
        }
        if ((i & 6) == 0) {
            return (((bf) mVar).K(j) ? 4 : 2) | i39;
        }
        return i39;
    }

    public static int P(Object obj, Object obj2, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 1) != 0) {
            return i39 | 6;
        }
        if ((i & 6) == 0) {
            return (((bf) mVar).L(obj2) ? 4 : 2) | i39;
        }
        return i39;
    }

    public static int Q(Object obj, boolean z, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 1) != 0) {
            return i39 | 6;
        }
        if ((i & 6) == 0) {
            return (((bf) mVar).M(z) ? 4 : 2) | i39;
        }
        return i39;
    }

    public static int R(Object obj, float f, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) == 0) {
            return (((bf) mVar).H(f) ? 32 : 16) | i24;
        }
        return i24;
    }

    public static int S(Object obj, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 48) == 0) {
            return (((bf) mVar).J(i) ? 32 : 16) | i39;
        }
        return i39;
    }

    public static int T(Object obj, long j, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) == 0) {
            return (((bf) mVar).K(j) ? 32 : 16) | i24;
        }
        return i24;
    }

    public static int V(Object obj, Object obj2, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) == 0) {
            return (((bf) mVar).L(obj2) ? 32 : 16) | i24;
        }
        return i24;
    }

    public static int W(Object obj, boolean z, int i, int i24) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) == 0) {
            return (((bf) mVar).M(z) ? 32 : 16) | i24;
        }
        return i24;
    }

    public static int X(Object obj, float f, int i, int i24, int i39) {
        h9.m mVar = (h9.m) obj;
        if ((i & 48) != 0) {
            return i39;
        }
        int i100 = 16;
        if ((i24 & 2) == 0 && ((bf) mVar).H(f)) {
            i100 = 32;
        }
        return i100 | i39;
    }

    public static int Z(Object obj, int i, int i24, int i39, int i100) {
        h9.m mVar = (h9.m) obj;
        if ((i24 & 48) != 0) {
            return i100;
        }
        int i101 = 16;
        if ((i39 & 2) == 0 && ((bf) mVar).J(i)) {
            i101 = 32;
        }
        return i101 | i100;
    }
}
