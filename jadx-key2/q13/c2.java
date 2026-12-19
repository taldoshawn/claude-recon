package q13;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class c2 extends bt {
    public short[] B;
    public int C;

    public c2() {
        this(new short[10], 0);
    }

    @Override // q13.bt
    public final Object B() {
        return Arrays.copyOf(this.B, this.C);
    }

    @Override // q13.bt
    public final void C(int i) {
        short[] sArr = this.B;
        if (sArr.length < i) {
            int length = sArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.B = Arrays.copyOf(sArr, i);
        }
    }

    @Override // q13.bt
    public final int F() {
        return this.C;
    }

    public final void G(short s) {
        C(F() + 1);
        short[] sArr = this.B;
        int i = this.C;
        this.C = i + 1;
        sArr[i] = s;
    }

    public c2(short[] sArr, int i) {
        this.B = sArr;
        this.C = i;
    }

    public c2(int i) {
        this(new short[i], 0);
    }
}
