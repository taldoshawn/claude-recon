package k67;

import h34.gt;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d6 {
    public static final h9.b7 B = new h9.b7(new k65.c5((byte) 21), (byte) 1);
    public static final h9.b7 C = new h9.b7(new k65.c5((byte) 22), (byte) 0);

    public static final void B(final i13.cb cbVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(92296834);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(cbVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            if (cbVar != null) {
                h9.cf cfVar = (h9.cf) cbVar.CG;
                boolean zL = bfVar.L(cfVar);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = new k59.fj(cfVar, (byte) 18);
                    bfVar.CQ(objBV);
                }
                h9.j.J(cfVar, (p69.g) objBV, bfVar);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: k67.d5
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        i13.cb cbVar2 = cbVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).intValue();
                        switch (b44) {
                            case 0:
                                d6.B(cbVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                            default:
                                d6.B(cbVar2, mVar2, h9.j.C2(i39 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: k67.d5
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    i13.cb cbVar2 = cbVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b410) {
                        case 0:
                            d6.B(cbVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            d6.B(cbVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void C(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(296329954);
        if (bfVar.C1(i != 0, i & 1)) {
            d4 d4Var = (d4) bfVar.Q(C);
            B(d4Var != null ? d4Var.C : null, bfVar, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k58.b4(i, (byte) 8);
        }
    }

    public static final void D(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(7741634);
        if (bfVar.C1(i != 0, i & 1)) {
            d4 d4Var = (d4) bfVar.Q(C);
            B(d4Var != null ? d4Var.F : null, bfVar, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new gt(i, (byte) 12);
        }
    }

    public static final j6.w F(j6.w wVar, h9.m mVar) {
        j6.w wVarF;
        h9.bf bfVar = (h9.bf) mVar;
        d4 d4Var = (d4) bfVar.Q(C);
        if (d4Var == null) {
            bfVar.CD(1099785677);
            bfVar.Z(false);
            wVarF = null;
        } else {
            bfVar.CD(1099785678);
            boolean zN = bfVar.N(d4Var);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new k59.fj(d4Var, (byte) 17);
                bfVar.CQ(objBV);
            }
            wVarF = k1.d.F(wVar, (p69.g) objBV);
            bfVar.Z(false);
        }
        return wVarF == null ? wVar : wVarF;
    }
}
