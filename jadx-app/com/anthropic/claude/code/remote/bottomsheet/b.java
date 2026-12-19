package com.anthropic.claude.code.remote.bottomsheet;

import d71.ph;
import e58.c1;
import f16.c50;
import f16.cz3;
import f16.df;
import f36.np;
import h14.gz;
import h14.h3;
import h14.h9;
import h14.j5;
import h14.j6;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import i36.bj;
import m3.cf;
import m4.cm;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    public static final void B(final h3 h3Var, final p69.b bVar, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(-591034138);
        if (g51.d.J6(bfVar, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, h3Var, i, i)))) {
            final byte b = 0;
            if (h3Var.Q()) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: f19.l
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            p69.b bVar2 = bVar;
                            h14.h3 h3Var2 = h3Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b44) {
                                case 0:
                                    com.anthropic.claude.code.remote.bottomsheet.b.B(h3Var2, bVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.code.remote.bottomsheet.b.B(h3Var2, bVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                l4.c cVar = (l4.c) bfVar.Q(cm.M);
                k61.h hVarBJ = k26.h.BJ(bfVar);
                Object objBV = bfVar.BV();
                bs bsVar = h9.l.B;
                if (objBV == bsVar) {
                    if (cVar.B() == 2) {
                        j4.l lVarB = j4.k.B();
                        p69.g gVarG = lVarB != null ? lVarB.G() : null;
                        j4.l lVarC = j4.k.C(lVarB);
                        try {
                            if (!hVarBJ.BD()) {
                                z8 = ((Boolean) bVar.invoke()).booleanValue();
                            }
                            j4.k.F(lVarB, lVarC, gVarG);
                            z = z8;
                        } catch (Throwable th) {
                            j4.k.F(lVarB, lVarC, gVarG);
                            throw th;
                        }
                    }
                    objBV = Boolean.valueOf(z);
                    bfVar.CQ(objBV);
                }
                if (((Boolean) objBV).booleanValue()) {
                    bfVar.CD(-1048107212);
                    boolean zN = bfVar.N(h3Var) | bfVar.N(cVar);
                    Object objBV2 = bfVar.BV();
                    if (zN || objBV2 == bsVar) {
                        objBV2 = new c50(h3Var, cVar, (byte) 29);
                        bfVar.CQ(objBV2);
                    }
                    k51.b4.B(0, (p69.b) objBV2, bfVar, 0);
                } else {
                    bfVar.CD(1868520508);
                }
                bfVar.Z(false);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: f19.l
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    p69.b bVar2 = bVar;
                    h14.h3 h3Var2 = h3Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.code.remote.bottomsheet.b.B(h3Var2, bVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            com.anthropic.claude.code.remote.bottomsheet.b.B(h3Var2, bVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final f19.k C(p69.g gVar, h9.m mVar) {
        bf bfVar = (bf) mVar;
        Object objBV = bfVar.BV();
        Object obj = h9.l.B;
        if (objBV == obj) {
            objBV = new np();
            bfVar.CQ(objBV);
        }
        np npVar = (np) objBV;
        Object objBV2 = bfVar.BV();
        if (objBV2 == obj) {
            objBV2 = h9.j.BH(null);
            bfVar.CQ(objBV2);
        }
        c6 c6Var = (c6) objBV2;
        Object objBV3 = bfVar.BV();
        if (objBV3 == obj) {
            objBV3 = h0.ct.B0(bfVar);
        }
        cf cfVar = (cf) objBV3;
        j5 j5VarB = j6.B((p69.b) g51.r.C(bfVar, bfVar.N(cfVar), new ph(cfVar, (byte) 17)), bfVar);
        String strL = l01.b.L(p70.b8.B(CodeRemoteBottomSheetDestination.class));
        p69.g gVar2 = (p69.g) g51.r.C(bfVar, false, new cz3((byte) 25));
        p69.g gVar3 = (p69.g) g51.r.C(bfVar, bfVar.L(gVar), new e46.l(gVar, (byte) 24));
        c50 c50Var = new c50(j5VarB, npVar, (byte) 28);
        Object objBV4 = bfVar.BV();
        if (objBV4 == obj) {
            objBV4 = f19.m.CG;
            bfVar.CQ(objBV4);
        }
        p69.b bVar = (p69.b) objBV4;
        Object objBV5 = bfVar.BV();
        if (objBV5 == obj) {
            objBV5 = f19.m.CH;
            bfVar.CQ(objBV5);
        }
        p69.b bVar2 = (p69.b) objBV5;
        Object objBV6 = bfVar.BV();
        if (objBV6 == obj) {
            objBV6 = new f19.m((byte) 4);
            bfVar.CQ(objBV6);
        }
        l08.j jVarBK = k28.b.BK(strL, true, bVar2, null, CodeRemoteBottomSheetDestination.Closed.CH, (p69.b) objBV6, bfVar);
        bfVar.CD(778370005);
        bj.F(jVarBK, null, bfVar, 8, 2);
        h9.j.L(bfVar, jVarBK, (p69.j) g51.r.C(bfVar, bfVar.N(jVarBK), new e77.t(jVarBK, c6Var, null, (byte) 14)));
        bfVar.Z(false);
        h14.b4 b4VarBM = g04.b.BM(strL, bfVar);
        boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
        Object objBV7 = bfVar.BV();
        if (zN || objBV7 == obj) {
            objBV7 = new df(b4VarBM, jVarBK, (byte) 2);
            bfVar.CQ(objBV7);
        }
        p69.b bVar3 = (p69.b) objBV7;
        Object objM = e8.l.M(-685644005, false, bfVar);
        if (objM == obj) {
            objM = h0.ct.M(0, bfVar);
        }
        h9.cf cfVar2 = (h9.cf) objM;
        Object objBV8 = bfVar.BV();
        if (objBV8 == obj) {
            objBV8 = h9.j.BH(null);
            bfVar.CQ(objBV8);
        }
        c6 c6Var2 = (c6) objBV8;
        boolean zL = bfVar.L(null) | bfVar.L(bVar3);
        Object objBV9 = bfVar.BV();
        if (zL || objBV9 == obj) {
            objBV9 = new d37.b8(bVar3, (byte) 17);
            bfVar.CQ(objBV9);
        }
        c1 c1Var = new c1(bVar3, c50Var, (byte) 16);
        g04.b.J(c6Var2, strL, jVarBK, cfVar2, h9.CF, gVar2, gz.CG, gVar3, false, bVar, null, b4VarBM, (p69.b) objBV9, c1Var, bfVar, 224774, 0);
        boolean zL2 = bfVar.L(jVarBK);
        Object objBV10 = bfVar.BV();
        if (zL2 || objBV10 == obj) {
            objBV10 = new h3(jVarBK, c6Var2, cfVar2, b4VarBM, bVar3);
            bfVar.CQ(objBV10);
        }
        h3 h3Var = (h3) objBV10;
        cfVar.B = h3Var;
        boolean zL3 = bfVar.L(h3Var);
        Object objBV11 = bfVar.BV();
        if (zL3 || objBV11 == obj) {
            objBV11 = new f19.k(h3Var, npVar, c6Var, j5VarB);
            bfVar.CQ(objBV11);
        }
        return (f19.k) objBV11;
    }
}
