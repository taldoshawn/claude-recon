package c84;

/* JADX INFO: loaded from: classes2.dex */
public final class cl extends g51.c implements cq {
    public final String B;
    public final String C;
    public final p80.n D;
    public final String F;
    public final String G;
    public final Long H;
    public final String J;
    public final cc K;
    public final boolean L;
    public final ck M;
    public final String N;
    public final String P;
    public final String Q;
    public final String R;
    public final c1 S;
    public final Boolean T;
    public final String V;
    public final String W;
    public final String X;

    public /* synthetic */ cl(String str, String str2, String str3, Long l, cc ccVar, ck ckVar, String str4, String str5, String str6, String str7, c1 c1Var, Boolean bool, String str8, String str9, String str10, int i) {
        this(str, str2, null, (i & 8) != 0 ? null : str3, null, l, null, (i & 128) != 0 ? null : ccVar, false, (i & 512) != 0 ? null : ckVar, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? null : str5, (i & 4096) != 0 ? null : str6, (i & 8192) != 0 ? null : str7, (i & 16384) != 0 ? null : c1Var, (32768 & i) != 0 ? null : bool, (65536 & i) != 0 ? null : str8, (131072 & i) != 0 ? null : str9, (262144 & i) != 0 ? null : str10);
    }

    public final boolean B38() {
        return this.M != null;
    }

    @Override // c84.cq
    public final String HJ() {
        return this.C;
    }

    public final String HM() {
        String str = this.F;
        if (this.J == null) {
            return str;
        }
        return null;
    }

    @Override // c84.cq
    public final String MB() {
        return this.B;
    }

    @Override // c84.cq
    public final boolean R6() {
        return this.L;
    }

    @Override // c84.cq
    public final String X0() {
        return this.V;
    }

    public cl(String str, String str2, p80.n nVar, String str3, String str4, Long l, String str5, cc ccVar, boolean z, ck ckVar, String str6, String str7, String str8, String str9, c1 c1Var, Boolean bool, String str10, String str11, String str12) {
        this.B = str;
        this.C = str2;
        this.D = nVar;
        this.F = str3;
        this.G = str4;
        this.H = l;
        this.J = str5;
        this.K = ccVar;
        this.L = z;
        this.M = ckVar;
        this.N = str6;
        this.P = str7;
        this.Q = str8;
        this.R = str9;
        this.S = c1Var;
        this.T = bool;
        this.V = str10;
        this.W = str11;
        this.X = str12;
    }
}
