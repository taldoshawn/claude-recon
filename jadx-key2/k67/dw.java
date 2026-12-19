package k67;

/* JADX INFO: loaded from: classes6.dex */
public final class dw extends g51.c implements dx {
    public final String B;
    public final int C;
    public final int D;

    public dw(String str, int i, int i24) {
        this.B = str;
        this.C = i;
        this.D = i24;
    }

    public static dw B38(dw dwVar, String str, int i, int i24, int i39) {
        if ((i39 & 1) != 0) {
            str = dwVar.B;
        }
        if ((i39 & 2) != 0) {
            i = dwVar.C;
        }
        if ((i39 & 4) != 0) {
            i24 = dwVar.D;
        }
        return new dw(str, i, i24);
    }

    @Override // k67.dx
    public final int B6() {
        return this.C;
    }

    @Override // k67.dx
    public final int BB() {
        return this.D;
    }
}
