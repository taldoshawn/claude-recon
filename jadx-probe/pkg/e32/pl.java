package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class pl extends g51.c implements pn {
    public final String B;
    public final boolean C;

    public pl(String str, int i) {
        str = (i & 1) != 0 ? null : str;
        boolean z = (i & 2) == 0;
        this.B = str;
        this.C = z;
    }

    public final String B38() {
        return this.B;
    }
}
