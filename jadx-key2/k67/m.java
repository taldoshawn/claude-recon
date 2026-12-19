package k67;

/* JADX INFO: loaded from: classes6.dex */
public final class m {
    public final d3.g B = d3.h.B(0.0f);
    public final h9.cj C = h9.j.BH(Boolean.FALSE);

    public final boolean B() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    public final Object C(k58.bf bfVar) {
        p51.j.F(bfVar.CG);
        if (!bfVar.CH) {
            Float f = new Float(1.0f);
            d3.d9 d9VarB7 = d3.h.B7(400, 0, d3.bd.F, 2);
            bfVar.CH = true;
            Object objC = d3.g.C(this.B, f, d9VarB7, null, null, bfVar, 12);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        this.C.setValue(Boolean.TRUE);
        return p51.b2.B;
    }
}
