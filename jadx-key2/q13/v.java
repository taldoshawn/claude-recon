package q13;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class v extends bt {
    public double[] B;
    public int C;

    public v() {
        this(new double[10], 0);
    }

    @Override // q13.bt
    public final Object B() {
        return Arrays.copyOf(this.B, this.C);
    }

    @Override // q13.bt
    public final void C(int i) {
        double[] dArr = this.B;
        if (dArr.length < i) {
            int length = dArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.B = Arrays.copyOf(dArr, i);
        }
    }

    @Override // q13.bt
    public final int F() {
        return this.C;
    }

    public final void G(double d) {
        C(F() + 1);
        double[] dArr = this.B;
        int i = this.C;
        this.C = i + 1;
        dArr[i] = d;
    }

    public v(double[] dArr, int i) {
        this.B = dArr;
        this.C = i;
    }

    public v(int i) {
        this(new double[i], 0);
    }
}
