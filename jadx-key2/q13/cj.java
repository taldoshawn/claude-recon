package q13;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class cj extends bt {
    public short[] B;
    public int C;

    public cj() {
        this(new short[10], 0);
    }

    @Override // q13.bt
    public final Object B() {
        return new p51.b1(Arrays.copyOf(this.B, this.C));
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

    public cj(short[] sArr, int i) {
        this.B = sArr;
        this.C = i;
    }

    public cj(int i) {
        this(new short[i], 0);
    }
}
