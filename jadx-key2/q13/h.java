package q13;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends bt {
    public boolean[] B;
    public int C;

    public h() {
        this(0, new boolean[10]);
    }

    @Override // q13.bt
    public final Object B() {
        return Arrays.copyOf(this.B, this.C);
    }

    @Override // q13.bt
    public final void C(int i) {
        boolean[] zArr = this.B;
        if (zArr.length < i) {
            int length = zArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.B = Arrays.copyOf(zArr, i);
        }
    }

    @Override // q13.bt
    public final int F() {
        return this.C;
    }

    public final void G(boolean z) {
        C(F() + 1);
        boolean[] zArr = this.B;
        int i = this.C;
        this.C = i + 1;
        zArr[i] = z;
    }

    public h(int i, boolean[] zArr) {
        this.B = zArr;
        this.C = i;
    }

    public h(int i) {
        this(0, new boolean[i]);
    }
}
