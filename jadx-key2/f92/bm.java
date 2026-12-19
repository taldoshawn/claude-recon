package f92;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import m90.jk;

/* JADX INFO: loaded from: classes5.dex */
public final class bm {
    public byte[] B;
    public int C;

    public bm() {
        this.B = new byte[128];
    }

    public q41.p B(int i) {
        if (i < 0) {
            return null;
        }
        byte[] bArr = this.B;
        int length = bArr.length;
        int i24 = this.C;
        if (i > length - i24) {
            return null;
        }
        jk.BL(bArr.length, i24, i);
        q41.p pVar = new q41.p(p52.t.BN(bArr, i24, i24 + i));
        this.C += i;
        return pVar;
    }

    public void C(byte[] bArr) {
        P(bArr.length);
        int length = bArr.length + this.C;
        byte[] bArrCopyOf = this.B;
        if (length > bArrCopyOf.length) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, Math.max(length, bArrCopyOf.length * 2));
            this.B = bArrCopyOf;
        }
        p52.t.BJ(bArr, bArrCopyOf, this.C, 0, 0, 12);
        this.C += bArr.length;
    }

    public void D(long j) {
        P((j << 1) ^ (j >> 63));
    }

    public Integer F(int i) {
        byte[] bArr = this.B;
        int i24 = 0;
        if (i > bArr.length - this.C) {
            return null;
        }
        for (int i39 = 0; i39 < i; i39++) {
            int i100 = this.C;
            this.C = i100 + 1;
            i24 = (i24 << 8) | (bArr[i100] & 255);
        }
        return Integer.valueOf(i24);
    }

    public void G(String str) {
        if (str == null) {
            M(0);
            return;
        }
        byte[] bArrBT = p79.b5.BT(str);
        P(bArrBT.length + 1);
        int length = this.C + bArrBT.length;
        byte[] bArrCopyOf = this.B;
        if (length > bArrCopyOf.length) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, Math.max(length, bArrCopyOf.length * 2));
            this.B = bArrCopyOf;
        }
        p52.t.BJ(bArrBT, bArrCopyOf, this.C, 0, 0, 12);
        this.C = bArrBT.length + this.C;
    }

    public void H(String str) {
        C(p79.b5.BT(str));
    }

    public void J(Collection collection) {
        P(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            H((String) it.next());
        }
    }

    public int K(int i) {
        int i24 = this.C + i;
        byte[] bArr = this.B;
        int i39 = 0;
        if (i24 > bArr.length * 8) {
            f62.bs.D();
            return 0;
        }
        for (int i100 = 0; i100 < i; i100++) {
            int i101 = this.C;
            i39 = (i39 << 1) | ((bArr[i101 / 8] >> (7 - (i101 % 8))) & 1);
            this.C = i101 + 1;
        }
        return i39;
    }

    public byte[] L() {
        return Arrays.copyOf(this.B, this.C);
    }

    public void M(int i) {
        int i24 = this.C + 1;
        byte[] bArrCopyOf = this.B;
        if (i24 > bArrCopyOf.length) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, Math.max(i24, bArrCopyOf.length * 2));
            this.B = bArrCopyOf;
        }
        int i39 = this.C;
        this.C = i39 + 1;
        bArrCopyOf[i39] = (byte) i;
    }

    public long N() {
        int i = 0;
        while (K(1) == 0) {
            i++;
            if (i >= 32) {
                p99.d.B3("Failed requirement.");
                return 0L;
            }
        }
        return ((1 << i) - 1) + (((long) K(i)) & 4294967295L);
    }

    public void P(long j) {
        while (true) {
            long j30 = j >>> 7;
            if (j30 == 0) {
                M((int) j);
                return;
            } else {
                M(((int) j) | 128);
                j = j30;
            }
        }
    }

    public bm(q41.p pVar) {
        this.B = pVar.B2();
    }
}
