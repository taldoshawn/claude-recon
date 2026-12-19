package q13;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class bh extends bt {
    public long[] B;
    public int C;

    public bh() {
        this(0, new long[10]);
    }

    @Override // q13.bt
    public final Object B() {
        return Arrays.copyOf(this.B, this.C);
    }

    @Override // q13.bt
    public final void C(int i) {
        long[] jArr = this.B;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.B = Arrays.copyOf(jArr, i);
        }
    }

    @Override // q13.bt
    public final int F() {
        return this.C;
    }

    public final void G(long j) {
        C(F() + 1);
        long[] jArr = this.B;
        int i = this.C;
        this.C = i + 1;
        jArr[i] = j;
    }

    public bh(int i, long[] jArr) {
        this.B = jArr;
        this.C = i;
    }

    public bh(int i) {
        this(0, new long[i]);
    }
}
