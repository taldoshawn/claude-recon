package c84;

/* JADX INFO: loaded from: classes2.dex */
public final class cn extends g51.c implements cq {
    public final String B;
    public final String C;
    public final cc D;
    public final c7 F;
    public final p80.n G;
    public final String H;
    public final String J;
    public final Long K;
    public final String L;
    public final String M;
    public final String N;
    public final String P;
    public final boolean Q;

    public /* synthetic */ cn(String str, String str2, cc ccVar, c7 c7Var, Long l, String str3, String str4, String str5, String str6, int i) {
        this(str, str2, ccVar, c7Var, null, null, null, l, (i & 256) != 0 ? null : str3, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : str5, (i & 2048) != 0 ? null : str6, false);
    }

    @Override // c84.cq
    public final String HJ() {
        return this.C;
    }

    @Override // c84.cq
    public final String MB() {
        return this.B;
    }

    @Override // c84.cq
    public final boolean R6() {
        return this.Q;
    }

    @Override // c84.cq
    public final String X0() {
        return this.N;
    }

    public cn(String str, String str2, cc ccVar, c7 c7Var, p80.n nVar, String str3, String str4, Long l, String str5, String str6, String str7, String str8, boolean z) {
        this.B = str;
        this.C = str2;
        this.D = ccVar;
        this.F = c7Var;
        this.G = nVar;
        this.H = str3;
        this.J = str4;
        this.K = l;
        this.L = str5;
        this.M = str6;
        this.N = str7;
        this.P = str8;
        this.Q = z;
    }
}
