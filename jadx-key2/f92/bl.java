package f92;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class bl {
    public final byte[] B;
    public int C;
    public f80.d D;

    public bl(byte[] bArr) {
        this.B = bArr;
    }

    public final boolean B() {
        int i = this.C;
        this.C = i + 1;
        return this.B[i] != 0;
    }

    public final byte[] C() {
        int iD = D();
        int i = this.C + iD;
        this.C = i;
        return p52.t.BN(this.B, i - iD, i);
    }

    public final int D() {
        int i = this.C;
        byte b = this.B[i];
        if (b < 0) {
            return (int) Q();
        }
        this.C = i + 1;
        return b;
    }

    public final double F() {
        long jP = 0;
        for (int i = 0; i < 8; i++) {
            jP |= ((long) P()) << (i * 8);
        }
        return Double.longBitsToDouble(jP);
    }

    public final long G() {
        long jQ = Q();
        return (-(jQ & 1)) ^ (jQ >>> 1);
    }

    public final Integer H() {
        if (B()) {
            return Integer.valueOf((int) G());
        }
        return null;
    }

    public final Long J() {
        if (B()) {
            return Long.valueOf(G());
        }
        return null;
    }

    public final String K() {
        int iD = D();
        if (iD == 0) {
            return null;
        }
        return N(iD - 1);
    }

    public final String L() {
        return N(D());
    }

    public final List M() {
        int iD = D();
        if (iD == 0) {
            return p52.b9.CF;
        }
        ArrayList arrayList = new ArrayList(iD);
        do {
            arrayList.add(L());
            iD--;
        } while (iD > 0);
        return arrayList;
    }

    public final String N(int i) {
        if (i == 0) {
            return "";
        }
        int i24 = this.C + i;
        this.C = i24;
        byte[] bArr = this.B;
        if (i > 256 || bArr.length < 2048) {
            return p79.b5.BS(bArr, i24 - i, i24, 4);
        }
        f80.d dVar = this.D;
        if (dVar == null) {
            dVar = new f80.d(bArr);
            this.D = dVar;
        }
        int i39 = this.C - i;
        int[] iArr = (int[]) dVar.CH;
        int[] iArr2 = (int[]) dVar.CJ;
        byte[] bArr2 = (byte[]) dVar.CF;
        int i100 = i39 + i;
        int i101 = i100 - 1;
        int i102 = (((((bArr2[i101] << 8) + i) + (bArr2[i101 - (i / 8)] << 16)) + (bArr2[i101 - (i / 2)] << 24)) * (-1640531535)) >>> 24;
        String[] strArr = (String[]) dVar.CG;
        String str = strArr[i102];
        if (str != null && iArr2[i102] == i) {
            int i103 = iArr[i102];
            int i104 = i;
            while (i104 > 0 && bArr2[(i103 + i104) - 1] == bArr2[(i39 + i104) - 1]) {
                i104--;
            }
            if (i104 == 0) {
                return str;
            }
        }
        iArr[i102] = i39;
        iArr2[i102] = i;
        String strBS = p79.b5.BS(bArr2, i39, i100, 4);
        strArr[i102] = strBS;
        return strBS;
    }

    public final int P() {
        int i = this.C;
        this.C = i + 1;
        return this.B[i] & 255;
    }

    public final long Q() {
        int i = 0;
        long j = 0;
        while (true) {
            int i24 = this.C;
            this.C = i24 + 1;
            long j30 = this.B[i24];
            j |= (127 & j30) << i;
            if (j30 >= 0) {
                return j;
            }
            i += 7;
        }
    }
}
