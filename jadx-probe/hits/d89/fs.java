package d89;

/* JADX INFO: loaded from: classes4.dex */
public final class fs extends g51.c implements fv {
    public final e65.ch B;
    public final String C;
    public final c89.f2 D;
    public final c89.f0 F;
    public final boolean G;
    public final String H;
    public final boolean J;

    public fs(e65.ch chVar, String str, c89.f2 f2Var, c89.f0 f0Var, boolean z, String str2, boolean z8) {
        this.B = chVar;
        this.C = str;
        this.D = f2Var;
        this.F = f0Var;
        this.G = z;
        this.H = str2;
        this.J = z8;
    }

    public static fs B38(fs fsVar, e65.ch chVar, c89.f2 f2Var, int i) {
        if ((i & 1) != 0) {
            chVar = fsVar.B;
        }
        String str = fsVar.C;
        if ((i & 4) != 0) {
            f2Var = fsVar.D;
        }
        return new fs(chVar, str, f2Var, fsVar.F, fsVar.G, fsVar.H, (i & 64) != 0 ? fsVar.J : true);
    }

    public final boolean B39() {
        return this.J;
    }

    @Override // d89.fw
    public final String JR() {
        return this.H;
    }
}
