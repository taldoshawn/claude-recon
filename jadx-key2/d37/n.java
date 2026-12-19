package d37;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final g21.k B;
    public final boolean C;
    public final boolean D;
    public final b04.f F;
    public final p51.p G;
    public final p51.p H;
    public final p51.p J;
    public final p51.p K;
    public final p51.p L;

    public n(g21.k kVar, boolean z, boolean z8, int i) {
        byte b = 0;
        z = (i & 2) != 0 ? false : z;
        byte b44 = 4;
        z8 = (i & 4) != 0 ? false : z8;
        this.B = kVar;
        this.C = z;
        this.D = z8;
        this.F = new b04.f(new l(this, b), new l(this, (byte) 1), new l(this, (byte) 2));
        this.G = p51.j.D(new l(this, (byte) 3));
        this.H = p51.j.D(new l(this, b44));
        this.J = p51.j.D(new l(this, (byte) 5));
        this.K = p51.j.D(new l(this, (byte) 6));
        this.L = p51.j.D(new l(this, (byte) 7));
    }

    public final d54.j1 B() {
        Object obj = null;
        if (this.C || this.D) {
            return null;
        }
        k.C.getClass();
        g21.b1 b1VarC9 = k.C9();
        g21.k kVar = this.B;
        g21.m mVarP = g21.p.P(kVar, b1VarC9);
        if (mVarP == null) {
            return null;
        }
        if (!mVarP.D && (!mVarP.D() || mVarP.C() == null)) {
            return null;
        }
        String str = (String) g21.p.Q(kVar, k.C9(), q13.c5.B, g59.z.CH);
        p52.d dVar = new p52.d(d54.j1.CL, (byte) 0);
        while (dVar.hasNext()) {
            Object next = dVar.next();
            if (((d54.j1) next).CF.equals(str)) {
                obj = next;
                break;
            }
        }
        return (d54.j1) obj;
    }

    public final boolean C() {
        k.C.getClass();
        jc jcVar = (jc) g21.p.Q(this.B, k.D2(), g51.p.B(jc.class), g59.z.CH);
        return (jcVar == null || !jcVar.C || D() == null) ? false : true;
    }

    public final String D() {
        String str;
        k.C.getClass();
        jc jcVar = (jc) g21.p.Q(this.B, k.D2(), g51.p.B(jc.class), g59.z.CH);
        if (jcVar == null || (str = jcVar.B) == null || p79.x.D1(str)) {
            return null;
        }
        return str;
    }

    public final String F() {
        String str;
        k.C.getClass();
        jc jcVar = (jc) g21.p.Q(this.B, k.F4(), g51.p.B(jc.class), g59.z.CH);
        if (jcVar == null || (str = jcVar.B) == null || p79.x.D1(str)) {
            return null;
        }
        return str;
    }

    public final boolean G() {
        return ((Boolean) this.G.getValue()).booleanValue();
    }

    public final boolean H() {
        k.C.getClass();
        g21.n nVarBC = k.BC();
        g21.k kVar = this.B;
        return g21.p.N(kVar, nVarBC) && g21.p.C(kVar, k.BH());
    }
}
