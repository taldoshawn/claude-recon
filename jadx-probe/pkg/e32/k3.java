package e32;

/* JADX INFO: loaded from: classes.dex */
public final class k3 {
    public final g21.k B;
    public final g20.b C;

    public k3(g21.k kVar, g20.b bVar) {
        this.B = kVar;
        this.C = bVar;
    }

    public final boolean B() {
        k2.C.getClass();
        return g21.p.N(this.B, k2.BB());
    }

    public final boolean C() {
        k2.C.getClass();
        return g21.p.N(this.B, k2.B1());
    }

    public final boolean D() {
        g20.b bVar = this.C;
        if (!bVar.B(d01.c.SKILLS) || !bVar.B(d01.c.WIGGLE)) {
            return false;
        }
        k2.C.getClass();
        r5 r5Var = (r5) g21.p.J(this.B, k2.B9(), g51.p.B(r5.class), g59.z.CH);
        return r5Var != null ? p70.q.H(r5Var.B, Boolean.TRUE) : false;
    }

    public final void F() {
        k2.C.getClass();
        g21.p.C(this.B, k2.B2());
    }
}
