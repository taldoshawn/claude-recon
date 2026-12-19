package d37;

/* JADX INFO: loaded from: classes.dex */
public abstract class l2 {
    public static final long B;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(1, p80.m.SECONDS);
    }

    public static final void B(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1400838871);
        if (bfVar.C1(i != 0, i & 1)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new l3();
                bfVar.CQ(objBV);
            }
            l3 l3Var = (l3) objBV;
            m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            boolean zL = bfVar.L(dtVar) | bfVar.L(dVar);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new b7.b0(dVar, dtVar, (byte) 19);
                bfVar.CQ(objBV2);
            }
            p69.b bVar = (p69.b) objBV2;
            String str = (String) bVar.invoke();
            boolean zL2 = bfVar.L(str) | bfVar.N(l3Var);
            Object objBV3 = bfVar.BV();
            if (zL2 || objBV3 == bsVar) {
                objBV3 = new b7.b0(l3Var, str, (byte) 20);
                bfVar.CQ(objBV3);
            }
            h9.j.R((p69.b) objBV3, bfVar);
            boolean zN = bfVar.N(l3Var);
            Object objBV4 = bfVar.BV();
            if (zN || objBV4 == bsVar) {
                objBV4 = new c62.bb(l3Var, null, (byte) 7);
                bfVar.CQ(objBV4);
            }
            h9.j.P(l3Var, str, (p69.j) objBV4, bfVar);
            boolean zL3 = bfVar.L(bVar) | bfVar.N(l3Var);
            Object objBV5 = bfVar.BV();
            if (zL3 || objBV5 == bsVar) {
                objBV5 = new b7.b2(l3Var, bVar, (byte) 21);
                bfVar.CQ(objBV5);
            }
            h47.d.T(l3Var, dtVar, dVar, null, (p69.g) objBV5, bfVar, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b7.b7(i, (byte) 5);
        }
    }
}
