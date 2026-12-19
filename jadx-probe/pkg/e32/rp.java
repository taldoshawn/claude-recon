package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class rp {
    public final h9.cj B;
    public final d3.g C;
    public final d3.g D;
    public final d3.g F;
    public final d3.g G;
    public final d3.g H;
    public final h9.cj J;
    public final h9.cj K;
    public boolean L;
    public k7.c M;
    public k7.c N;
    public m1.bh P;
    public m1.bh Q;
    public k2.f R;
    public k2.f S;
    public final j6.w T;
    public final j6.w V;
    public final rn W;

    public rp(e38.bq bqVar, boolean z) {
        this.B = h9.j.BH(z ? rq.CF : rq.CH);
        byte b = 0;
        this.C = d3.h.B(0.0f);
        this.D = d3.h.B(z ? 0.0f : 1.0f);
        boolean z8 = bqVar instanceof e38.bh;
        e38.bh bhVar = z8 ? (e38.bh) bqVar : null;
        float fB = bhVar != null ? s.B(bhVar, 0.0f) : 1.0f;
        if (z && fB < 1.0f) {
            fB = 0.0f;
        }
        this.F = d3.h.B(fB);
        this.G = d3.h.B(1.0f);
        this.H = d3.h.B(0.0f);
        this.J = h9.j.BH(Boolean.valueOf(!z8));
        this.K = h9.j.BH(Boolean.FALSE);
        k2.f fVar = k2.f.G;
        this.R = fVar;
        this.S = fVar;
        rn rnVar = new rn(this, b);
        j6.s sVar = j6.s.CF;
        this.T = k0.l.J(m1.x.T(sVar, rnVar), new rn(this, (byte) 1));
        this.V = k0.l.J(m1.x.T(sVar, new rn(this, (byte) 2)), new rn(this, (byte) 3));
        this.W = new rn(this, (byte) 4);
    }

    public final k7.c B() {
        return this.N;
    }

    public final k2.f C() {
        return this.S;
    }

    public final m1.bh D() {
        return this.Q;
    }

    public final d3.g F() {
        return this.D;
    }

    public final d3.g G() {
        return this.H;
    }

    public final d3.g H() {
        return this.C;
    }

    public final k7.c J() {
        return this.M;
    }

    public final k2.f K() {
        return this.R;
    }

    public final m1.bh L() {
        return this.P;
    }

    public final rq M() {
        return (rq) this.B.getValue();
    }

    public final void N(k3.b9 b9Var) {
        k7.c cVar = this.M;
        if (cVar != null) {
            b9Var.B(cVar);
        }
        k7.c cVar2 = this.N;
        if (cVar2 != null) {
            b9Var.B(cVar2);
        }
        this.M = null;
        this.N = null;
    }

    public final void P(rq rqVar) {
        this.B.setValue(rqVar);
    }
}
