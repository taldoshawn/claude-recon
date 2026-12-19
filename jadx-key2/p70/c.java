package p70;

import p52.bh;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends bh {
    public final int[] CF;
    public int CG;

    public c(int[] iArr) {
        this.CF = iArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.CG < this.CF.length;
    }

    @Override // p52.bh
    public final int nextInt() {
        try {
            int[] iArr = this.CF;
            int i = this.CG;
            this.CG = i + 1;
            return iArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.CG--;
            o80.k.B0(e.getMessage());
            return 0;
        }
    }
}
