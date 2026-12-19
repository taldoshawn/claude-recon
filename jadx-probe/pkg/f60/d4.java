package f60;

/* JADX INFO: loaded from: classes.dex */
public final class d4 extends g51.c implements d8 {
    public final String B;
    public final boolean C;
    public final com.anthropic.claude.api.errors.b D;
    public final f88.cw F;
    public final d6 G;
    public final boolean H;
    public final boolean J;
    public final boolean K;
    public final boolean L;

    public /* synthetic */ d4(String str, com.anthropic.claude.api.errors.b bVar, f88.cw cwVar, d6 d6Var, boolean z, boolean z8, boolean z10, boolean z11, int i) {
        this((i & 1) != 0 ? null : str, false, (i & 4) != 0 ? null : bVar, (i & 8) != 0 ? null : cwVar, (i & 16) != 0 ? null : d6Var, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z8, (i & 128) != 0 ? false : z10, (i & 256) != 0 ? false : z11);
    }

    public static d4 B38(d4 d4Var, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            str = d4Var.B;
        }
        if ((i & 2) != 0) {
            z = d4Var.C;
        }
        return new d4(str, z, d4Var.D, d4Var.F, d4Var.G, d4Var.H, d4Var.J, d4Var.K, (i & 256) != 0 ? d4Var.L : true);
    }

    public d4(String str, boolean z, com.anthropic.claude.api.errors.b bVar, f88.cw cwVar, d6 d6Var, boolean z8, boolean z10, boolean z11, boolean z12) {
        this.B = str;
        this.C = z;
        this.D = bVar;
        this.F = cwVar;
        this.G = d6Var;
        this.H = z8;
        this.J = z10;
        this.K = z11;
        this.L = z12;
    }
}
