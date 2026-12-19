package d71;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rh {
    public static final h9.b7 B = new h9.b7(new h6((byte) 14), (byte) 1);
    public static final h9.b7 C = new h9.b7(new h6((byte) 15), (byte) 1);
    public static final long D;
    public static final long F;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        D = p80.l.W(2, mVar);
        F = p80.l.W(5, mVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    public static final void B(q qVar, h9.m mVar, int i) {
        h9.ct ctVarB5;
        d68.jz jzVar;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-306280895);
        int iH4 = g51.d.H4(bfVar, qVar, i, i);
        if (g51.d.J9(bfVar, iH4)) {
            d69.g1 g1Var = qVar.B;
            Object value = g1Var.K3.getValue();
            if (value != null) {
                if (!g1Var.M0.contains(d68.bg.VoiceCall)) {
                    value = null;
                }
                if (value != null) {
                    boolean zL = bfVar.L(g1Var) | bfVar.N(value);
                    int i24 = iH4 & 14;
                    if (i24 != 4) {
                        z = false;
                        if ((iH4 & 8) != 0 && bfVar.N(qVar)) {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                    h9.j.P(qVar, value, (p69.j) g51.r.C(bfVar, z | zL, new rc(g1Var, value, qVar, (byte) 0)), bfVar);
                    boolean zL2 = bfVar.L(g1Var) | bfVar.N(value);
                    boolean z8 = true;
                    if (i24 != 4 && ((iH4 & 8) == 0 || !bfVar.N(qVar))) {
                        z8 = false;
                    }
                    h9.j.P(qVar, value, (p69.j) g51.r.C(bfVar, z8 | zL2, new rc(g1Var, value, qVar, (byte) 1)), bfVar);
                }
                ctVarB5.F = jzVar;
            }
            ctVarB5 = bfVar.B5();
            if (ctVarB5 != null) {
                jzVar = new d68.jz(qVar, i, (byte) 9);
                ctVarB5.F = jzVar;
            }
            return;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            jzVar = new d68.jz(qVar, i, (byte) 10);
            ctVarB5.F = jzVar;
        }
    }

    public static final void C(q qVar, h9.dq dqVar, h9.cj cjVar, h9.m mVar, int i) {
        r9 r9Var;
        h9.ct ctVarB5;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2076622834);
        int iBB = g51.d.BB(bfVar, cjVar, i, g51.d.V(bfVar, dqVar, i, g51.d.H4(bfVar, qVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            d69.g1 g1Var = qVar.B;
            if (g1Var.K3.getValue() == null || !g1Var.M0.contains(d68.bg.VoiceCall)) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    r9Var = new r9(qVar, dqVar, cjVar, i, (byte) 0);
                }
            } else {
                m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
                p69.b bVar = (p69.b) bfVar.Q(B);
                p69.b bVar2 = (p69.b) g51.r.C(bfVar, g51.r.D(iBB, 32) | bfVar.L(dtVar), new rb(dtVar, dqVar, (byte) 0));
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                if (objBV == bsVar) {
                    objBV = h9.j.BH(Boolean.FALSE);
                    bfVar.CQ(objBV);
                }
                h9.c6 c6Var = (h9.c6) objBV;
                p93.p pVarF = rm.F(qVar, cjVar, (p69.b) g51.r.C(bfVar, bfVar.L(bVar2) | bfVar.L(bVar), new c18.t(bVar, c6Var, dqVar, bVar2, (byte) 29)), bfVar, (iBB & 14) | ((iBB >> 3) & 112));
                p93.p pVar = (p93.p) bfVar.Q(C);
                boolean zL = bfVar.L(pVarF) | bfVar.L(pVar);
                Object objBV2 = bfVar.BV();
                if (zL || objBV2 == bsVar) {
                    objBV2 = new d54.lp(pVarF, pVar, new rg((byte) 0, 3, null), (byte) 3);
                    bfVar.CQ(objBV2);
                }
                p93.p pVar2 = (p93.p) objBV2;
                p69.j jVarD = rs.D(true, bfVar);
                p69.j jVarBT = g3.BT(bfVar);
                h9.j.M(g1Var, pVar2, jVarD, jVarBT, (p69.j) g51.r.C(bfVar, bfVar.L(g1Var) | bfVar.N(pVar2) | bfVar.N(jVarD) | bfVar.N(jVarBT) | bfVar.L(bVar2), new d54.j8(g1Var, pVar2, jVarD, c6Var, jVarBT, bVar2, (byte) 7)), bfVar);
                if (g1Var.MJ.C()) {
                    bfVar.CD(1525328220);
                    k61.w.D(bfVar, 0);
                } else {
                    bfVar.CD(40548020);
                }
                bfVar.Z(false);
                h9.j.J(g1Var, (p69.g) g51.r.C(bfVar, bfVar.L(g1Var), new h5(g1Var, (byte) 4)), bfVar);
            }
            ctVarB5.F = r9Var;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            r9Var = new r9(qVar, dqVar, cjVar, i, (byte) 1);
            ctVarB5.F = r9Var;
        }
    }
}
