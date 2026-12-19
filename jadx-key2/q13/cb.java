package q13;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class cb extends bt {
    public int[] B;
    public int C;

    public cb() {
        this(0, new int[10]);
    }

    @Override // q13.bt
    public final Object B() {
        return new p51.v(Arrays.copyOf(this.B, this.C));
    }

    @Override // q13.bt
    public final void C(int i) {
        int[] iArr = this.B;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.B = Arrays.copyOf(iArr, i);
        }
    }

    @Override // q13.bt
    public final int F() {
        return this.C;
    }

    public final void G(int i) {
        C(F() + 1);
        int[] iArr = this.B;
        int i24 = this.C;
        this.C = i24 + 1;
        iArr[i24] = i;
    }

    public cb(int i, int[] iArr) {
        this.B = iArr;
        this.C = i;
    }

    public cb(int i) {
        this(0, new int[i]);
    }
}
