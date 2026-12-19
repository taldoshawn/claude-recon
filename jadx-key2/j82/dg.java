package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class dg {
    public final d5 B;
    public final int C;
    public final dn D;
    public final boolean F;
    public final String G;
    public final d09.m H;
    public final boolean J;
    public final boolean K;
    public final boolean L;

    public /* synthetic */ dg(d5 d5Var, int i, dn dnVar, boolean z, String str, d09.m mVar, boolean z8, boolean z10, boolean z11, int i24) {
        this(d5Var, i, dnVar, (i24 & 8) != 0 ? false : z, (i24 & 16) != 0 ? null : str, (i24 & 32) != 0 ? null : mVar, (i24 & 64) != 0 ? false : z8, (i24 & 128) != 0 ? false : z10, (i24 & 256) != 0 ? false : z11);
    }

    public dg(d5 d5Var, int i, dn dnVar, boolean z, String str, d09.m mVar, boolean z8, boolean z10, boolean z11) {
        this.B = d5Var;
        this.C = i;
        this.D = dnVar;
        this.F = z;
        this.G = str;
        this.H = mVar;
        this.J = z8;
        this.K = z10;
        this.L = z11;
    }
}
