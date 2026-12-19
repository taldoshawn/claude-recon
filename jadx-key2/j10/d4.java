package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class d4 implements d1 {
    public static final long C;
    public final i22.k B;

    static {
        p80.h hVar = p80.j.CG;
        C = p80.l.W(15, p80.m.SECONDS);
    }

    public d4(i22.k kVar) {
        this.B = kVar;
    }

    public final Object B(d2 d2Var) {
        Object objC2 = d2Var.CG;
        p51.j.F(objC2);
        if (!d2Var.CJ) {
            d3 d3Var = new d3(this, (byte) 0);
            d2Var.CJ = true;
            objC2 = p90.b9.C2(C, d3Var, d2Var);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        return Boolean.valueOf(objC2 instanceof d27.f);
    }

    public final Enum C(d2 d2Var) {
        Object objC2 = d2Var.CG;
        p51.j.F(objC2);
        if (!d2Var.CJ) {
            d3 d3Var = new d3(this, (byte) 1);
            d2Var.CJ = true;
            objC2 = p90.b9.C2(C, d3Var, d2Var);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC2;
        if (gVar == null || !(gVar instanceof d27.f)) {
            return d5.CH;
        }
        return ((d6) ((d27.f) gVar).CG).B == null ? d5.CG : d5.CF;
    }
}
