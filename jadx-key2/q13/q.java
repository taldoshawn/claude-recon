package q13;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends bt {
    public char[] B;
    public int C;

    public q() {
        this(new char[10], 0);
    }

    @Override // q13.bt
    public final Object B() {
        return Arrays.copyOf(this.B, this.C);
    }

    @Override // q13.bt
    public final void C(int i) {
        char[] cArr = this.B;
        if (cArr.length < i) {
            int length = cArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.B = Arrays.copyOf(cArr, i);
        }
    }

    @Override // q13.bt
    public final int F() {
        return this.C;
    }

    public final void G(char c) {
        C(F() + 1);
        char[] cArr = this.B;
        int i = this.C;
        this.C = i + 1;
        cArr[i] = c;
    }

    public q(char[] cArr, int i) {
        this.B = cArr;
        this.C = i;
    }

    public q(int i) {
        this(new char[i], 0);
    }
}
