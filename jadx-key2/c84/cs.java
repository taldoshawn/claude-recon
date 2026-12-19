package c84;

/* JADX INFO: loaded from: classes2.dex */
public final class cs extends g51.c implements cq {
    public final String B;
    public final String C;
    public final cc D;
    public final cc F;
    public final p80.n G;
    public final String H;
    public final String J;
    public final Long K;
    public final String L;
    public final String M;
    public final ct N;
    public final String P;
    public final String Q;
    public final String R;
    public final cc S;
    public final boolean T;

    public /* synthetic */ cs(String str, String str2, cc ccVar, cc ccVar2, Long l, String str3, String str4, String str5, String str6, String str7, int i) {
        this(str, str2, ccVar, (i & 8) != 0 ? null : ccVar2, null, null, null, (i & 128) != 0 ? null : l, (i & 256) != 0 ? null : str3, (i & 512) != 0 ? null : str4, null, (i & 2048) != 0 ? null : str5, (i & 4096) != 0 ? null : str6, (i & 8192) != 0 ? null : str7, null, false);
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
        return this.T;
    }

    @Override // c84.cq
    public final String X0() {
        return this.Q;
    }

    public cs(String str, String str2, cc ccVar, cc ccVar2, p80.n nVar, String str3, String str4, Long l, String str5, String str6, ct ctVar, String str7, String str8, String str9, cc ccVar3, boolean z) {
        this.B = str;
        this.C = str2;
        this.D = ccVar;
        this.F = ccVar2;
        this.G = nVar;
        this.H = str3;
        this.J = str4;
        this.K = l;
        this.L = str5;
        this.M = str6;
        this.N = ctVar;
        this.P = str7;
        this.Q = str8;
        this.R = str9;
        this.S = ccVar3;
        this.T = z;
    }
}
