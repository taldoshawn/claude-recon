package e32;

/* JADX INFO: loaded from: classes.dex */
public final class mg {
    public final h9.bm B;
    public final boolean C;
    public final boolean D;
    public final boolean F;
    public final boolean G;
    public final p69.j H;

    public mg(h9.bm bmVar, boolean z, boolean z8, boolean z10, p69.j jVar, int i) {
        boolean z11 = (i & 2) == 0;
        z = (i & 4) != 0 ? false : z;
        z8 = (i & 8) != 0 ? false : z8;
        z10 = (i & 16) != 0 ? false : z10;
        this.B = bmVar;
        this.C = z11;
        this.D = z;
        this.F = z8;
        this.G = z10;
        this.H = jVar;
    }
}
