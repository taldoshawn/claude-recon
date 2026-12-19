package q13;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class b2 extends bt {
    public float[] B;
    public int C;

    public b2() {
        this(0, new float[10]);
    }

    @Override // q13.bt
    public final Object B() {
        return Arrays.copyOf(this.B, this.C);
    }

    @Override // q13.bt
    public final void C(int i) {
        float[] fArr = this.B;
        if (fArr.length < i) {
            int length = fArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.B = Arrays.copyOf(fArr, i);
        }
    }

    @Override // q13.bt
    public final int F() {
        return this.C;
    }

    public final void G(float f) {
        C(F() + 1);
        float[] fArr = this.B;
        int i = this.C;
        this.C = i + 1;
        fArr[i] = f;
    }

    public b2(int i, float[] fArr) {
        this.B = fArr;
        this.C = i;
    }

    public b2(int i) {
        this(0, new float[i]);
    }
}
