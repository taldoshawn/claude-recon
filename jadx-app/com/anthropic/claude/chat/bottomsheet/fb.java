package com.anthropic.claude.chat.bottomsheet;

import d98.x1;
import e00.ft;
import e00.jg;
import e00.l8;
import h0.jh;
import h14.h8;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fb {
    public static final void B(final l08.j jVar, final l8 l8Var, final p69.b bVar, final ft ftVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1626302983);
        int iGF = g51.d.GF(bfVar, ftVar, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, l8Var, i, g51.d.H4(bfVar, jVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            l51.b bVar2 = (l51.b) jVar.CG.getValue();
            l39.b bVar3 = bVar2.B;
            boolean z = ((p69.b) bfVar.Q(h8.B)).invoke() == null;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new h23.cm();
                bfVar.CQ(objBV);
            }
            h23.cm cmVar = (h23.cm) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = d37.b5.F(bfVar);
            }
            jh jhVar = (jh) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h0.ct.B0(bfVar);
            }
            m3.cf cfVar = (m3.cf) objBV3;
            if (p70.q.H(bVar3.B, CollapsedToolsSheetDestination.Dismissed.INSTANCE)) {
                bfVar.CD(1961610764);
                if (cfVar.B != null) {
                    bfVar.CD(-490907801);
                    h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(iGF, 256), new jg(bVar, (byte) 2)));
                } else {
                    bfVar.CD(1961758107);
                }
                bfVar.Z(false);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar2 = new p69.j() { // from class: e00.l9
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.chat.bottomsheet.fb.B(jVar, l8Var, bVar, ftVar, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.chat.bottomsheet.fb.B(jVar, l8Var, bVar, ftVar, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                Object objM = e8.l.M(1961778939, false, bfVar);
                if (objM == bsVar) {
                    objM = new int[1];
                    bfVar.CQ(objM);
                }
                int[] iArr = (int[]) objM;
                boolean zL = bfVar.L(bVar3.D);
                Object objBV4 = bfVar.BV();
                if (zL || objBV4 == bsVar) {
                    int i24 = iArr[0];
                    iArr[0] = i24 + 1;
                    objBV4 = Integer.valueOf(i24);
                    bfVar.CQ(objBV4);
                }
                l01.b.F(bVar3, i9.k.G(2076815749, new x1(bVar3, ftVar, bVar2, bVar, jVar, cfVar, z, cmVar, ((Number) objBV4).intValue(), jhVar, l8Var), bfVar), bfVar, 48);
            }
            ctVarB5.F = jVar2;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar2 = new p69.j() { // from class: e00.l9
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i210 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i210 | 1);
                            com.anthropic.claude.chat.bottomsheet.fb.B(jVar, l8Var, bVar, ftVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i210 | 1);
                            com.anthropic.claude.chat.bottomsheet.fb.B(jVar, l8Var, bVar, ftVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar2;
        }
    }
}
