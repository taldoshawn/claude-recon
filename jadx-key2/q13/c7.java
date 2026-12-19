package q13;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class c7 extends bt {
    public byte[] B;
    public int C;

    public c7() {
        this(0, new byte[10]);
    }

    @Override // q13.bt
    public final Object B() {
        return new p51.s(Arrays.copyOf(this.B, this.C));
    }

    @Override // q13.bt
    public final void C(int i) {
        byte[] bArr = this.B;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.B = Arrays.copyOf(bArr, i);
        }
    }

    @Override // q13.bt
    public final int F() {
        return this.C;
    }

    public final void G(byte b) {
        C(F() + 1);
        byte[] bArr = this.B;
        int i = this.C;
        this.C = i + 1;
        bArr[i] = b;
    }

    public c7(int i, byte[] bArr) {
        this.B = bArr;
        this.C = i;
    }

    public c7(int i) {
        this(0, new byte[i]);
    }
}
