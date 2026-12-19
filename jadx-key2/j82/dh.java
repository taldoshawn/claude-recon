package j82;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes6.dex */
public final class dh {
    public final String B;
    public final h9.cj B0;
    public p80.t B1;
    public final h9.cj B2;
    public final h9.cj B3;
    public d44.w B4;
    public boolean B5;
    public final p80.t B6;
    public p90.bd B7;
    public p80.t B8;
    public final h9.cj B9;
    public final h9.cj BB;
    public final h9.cj BC;
    public final LinkedHashSet BD;
    public final LinkedHashSet BF;
    public final LinkedHashSet BG;
    public final int BH;
    public final int BJ;
    public final int BK;
    public final String C;
    public final String D;
    public final g3 F;
    public final String G;
    public final p80.t H;
    public final String J;
    public final io.sentry.config.f K;
    public final boolean L;
    public final boolean M;
    public p90.cx N;
    public boolean P;
    public boolean Q;
    public final h9.cj R;
    public boolean S;
    public final h9.cj T;
    public Boolean V;
    public boolean W;
    public final h9.cj X;
    public final h9.cj Z;

    public dh(String str, String str2, String str3, int i, g3 g3Var, p80.t tVar, cx cxVar, String str4, p80.t tVar2, String str5, io.sentry.config.f fVar, int i24) {
        this.B = str;
        this.C = str2;
        this.D = str3;
        this.BH = i;
        this.F = g3Var;
        this.G = str4;
        this.H = tVar2;
        this.J = str5;
        this.K = fVar;
        this.BJ = i24;
        boolean z = false;
        if (!cxVar.equals(cv.CH)) {
            if (!cxVar.equals(cw.CH) && !cxVar.equals(ct.CH)) {
                o80.k.X();
                throw null;
            }
            z = true;
        }
        this.L = z;
        this.M = cxVar instanceof ct;
        this.BK = j77.f6.BN(cxVar);
        this.R = h9.j.BH(g3Var == g3.CF ? new dt(tVar) : dr.CH);
        this.T = h9.j.BH(null);
        Boolean bool = Boolean.FALSE;
        this.X = h9.j.BH(bool);
        Boolean bool2 = Boolean.TRUE;
        this.Z = h9.j.BH(bool2);
        this.B0 = h9.j.BH(bool2);
        this.B1 = tVar;
        this.B2 = h9.j.BH(bool);
        this.B3 = h9.j.BH(bool);
        this.B6 = tVar;
        this.B9 = h9.j.BH(bool);
        this.BB = h9.j.BH(bool);
        this.BC = h9.j.BH(bool);
        this.BD = new LinkedHashSet();
        this.BF = new LinkedHashSet();
        this.BG = new LinkedHashSet();
    }

    public final boolean B() {
        return ((Boolean) this.B2.getValue()).booleanValue();
    }

    public final dv C() {
        return (dv) this.R.getValue();
    }

    public final boolean D() {
        return this.Q || this.F == g3.CF || C().KQ();
    }

    public final boolean F() {
        return this.L || this.G != null;
    }

    public final void G(boolean z) {
        this.BB.setValue(Boolean.valueOf(z));
    }

    public final void H(p80.t tVar) {
        this.B1 = tVar;
    }

    public final void J() {
        this.R.setValue(new ds(C().KQ()));
    }
}
