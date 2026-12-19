package p70;

/* JADX INFO: loaded from: classes2.dex */
public final class p {
    public final byte B;
    public int C;
    public final Object[] D;
    public final int[] F;

    /* JADX WARN: Multi-variable type inference failed */
    public p(int i) {
        this.B = i;
        this.D = new Object[i];
        this.F = new int[i];
    }

    public final void B(int i) {
        int i24 = this.C;
        this.C = i24 + 1;
        this.F[i24] = i;
    }

    public final int[] C() {
        byte b = this.B;
        int i = b - 1;
        Object[] objArr = this.D;
        int i24 = 0;
        int length = 0;
        if (i >= 0) {
            while (true) {
                Object obj = objArr[i24];
                length += obj != null ? ((int[]) obj).length : 1;
                if (i24 == i) {
                    break;
                }
                i24++;
            }
        }
        int[] iArr = new int[length];
        int[] iArr2 = this.F;
        int i39 = 0;
        int i100 = 0;
        int i101 = 0;
        if (i >= 0) {
            while (true) {
                Object obj2 = objArr[i101];
                if (obj2 != null) {
                    if (i100 < i101) {
                        int i102 = i101 - i100;
                        System.arraycopy(iArr2, i100, iArr, i39, i102);
                        i39 += i102;
                    }
                    int length2 = ((int[]) obj2).length;
                    System.arraycopy(obj2, 0, iArr, i39, length2);
                    i39 += length2;
                    i100 = i101 + 1;
                }
                if (i101 == i) {
                    break;
                }
                i101++;
            }
        }
        if (i100 < b) {
            System.arraycopy(iArr2, i100, iArr, i39, b - i100);
        }
        return iArr;
    }
}
