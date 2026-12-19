package g51;

/* JADX INFO: loaded from: classes6.dex */
public abstract class s {
    public static final void B(Object[] objArr, int i, int i24, int i39) {
        int iMax = i;
        if (i >= i24) {
            iMax = Math.max(i, i24 + i39);
        }
        int iMin = i < i24 ? Math.min(i24, i + i39) : i + i39;
        while (iMax < iMin) {
            objArr[iMax] = null;
            iMax++;
        }
    }

    public static final int C(int[] iArr, int i, int i24, int i39, int i100, int i101) {
        if (i < Math.max(i39, i100) + i101) {
            return i + 1;
        }
        return i24 < Math.min(i39, i100) ? iArr.length / 5 : Math.max(1, iArr[(i * 5) + 3]) + i;
    }
}
