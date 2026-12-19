package com.anthropic.claude.code.remote.bottomsheet;

import com.anthropic.claude.code.remote.bottomsheet.CodeRemoteBottomSheetDestination;
import d64.ck;
import d98.x1;
import e4.cj;
import f16.c11;
import f16.c69;
import f16.cw;
import f16.dd1;
import f16.p6;
import f16.rc;
import f16.tx;
import f19.bp;
import f19.j2;
import f19.k2;
import f33.cs8;
import f33.pv;
import f36.vw;
import h0.jh;
import h14.d9;
import h14.dv;
import h14.fw;
import h14.h2;
import h14.h3;
import h14.h8;
import h14.hd;
import h14.hj;
import h23.cm;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import h9.dl;
import h9.dq;
import i36.bj;
import j18.d04;
import j18.dv3;
import j18.lz;
import j77.cc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import k58.dm;
import k67.cb;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b6 {
    public static final void B(final d9 d9Var, final fw fwVar, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1880298986);
        int iV = g51.d.V(bfVar, fwVar, i, g51.d.F(bfVar, d9Var, i, i));
        final byte b = 1;
        if (g51.d.J6(bfVar, iV)) {
            boolean z = d9Var.CN;
            p69.k kVar = d9Var.K6;
            final byte b44 = 0;
            if (z) {
                bfVar.CD(-1023501521);
                kVar.invoke(fwVar, bfVar, Integer.valueOf((iV >> 3) & 14));
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: f19.k5
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            h14.fw fwVar2 = fwVar;
                            h14.d9 d9Var2 = d9Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b56) {
                                case 0:
                                    com.anthropic.claude.code.remote.bottomsheet.b6.B(d9Var2, fwVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.code.remote.bottomsheet.b6.B(d9Var2, fwVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                bfVar.CD(-1023473652);
                bfVar.Z(false);
                p69.l lVar = d9Var.K4;
                e4.b6 b6VarB = e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0);
                j6.s sVar = j6.s.CF;
                g51.h.B(bfVar, sVar, b6VarB);
                cj cjVar = new cj(1.0f, lVar != null);
                j6.m mVar2 = j6.c.CF;
                g51.h.B(bfVar, cjVar, e4.z.D(mVar2, false));
                fw fwVarB = fwVar;
                if (lVar != null) {
                    fwVarB = fw.B(fwVar, 0.0f, 0.0f, 29);
                }
                kVar.invoke(fwVarB, bfVar, 0);
                bfVar.Z(true);
                if (lVar == null) {
                    bfVar.CD(902605915);
                } else {
                    bfVar.CD(902605916);
                    g51.h.B(bfVar, hj.C(sVar, false, null, 3), e4.z.D(mVar2, false));
                    hd.B(fw.B(fwVar, ((o6.h) h0.ct.N(8.0f, new o6.h(fwVar.C))).CF, 0.0f, 29), false, lVar, bfVar, 48);
                    bfVar.Z(true);
                }
                bfVar.Z(false);
                bfVar.Z(true);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            jVar = new p69.j() { // from class: f19.k5
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b56 = b;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    h14.fw fwVar2 = fwVar;
                    h14.d9 d9Var2 = d9Var;
                    h9.m mVar3 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b56) {
                        case 0:
                            com.anthropic.claude.code.remote.bottomsheet.b6.B(d9Var2, fwVar2, mVar3, h9.j.C2(i24 | 1));
                            break;
                        default:
                            com.anthropic.claude.code.remote.bottomsheet.b6.B(d9Var2, fwVar2, mVar3, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0178  */
    public static final void C(final p6 p6Var, final p69.b bVar, final p69.b bVar2, final bp bpVar, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(387450457);
        int iGF = g51.d.GF(bfVar, bpVar, i, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, p6Var, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            cs8 cs8Var = p6Var.B84;
            h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iGF, 4) | bfVar.L(cs8Var), new k2(p6Var, cs8Var, (byte) 0)), bfVar);
            CodeRemoteBottomSheetDestination.StepPage stepPage = (CodeRemoteBottomSheetDestination.StepPage) p52.b2.CF(cs8Var.B());
            if (stepPage == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: f19.k4
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC3);
                                break;
                            case 2:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC4);
                                break;
                            case 3:
                                ((Integer) obj2).getClass();
                                int iC5 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC5);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC6 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC6);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else if (p6Var.WQ()) {
                bfVar.CD(1959876617);
                bfVar.Z(false);
                if (stepPage instanceof CodeRemoteBottomSheetDestination.PlanView) {
                    bfVar.CD(1960060602);
                    h9.j.L(bfVar, cs8Var, (p69.j) g51.r.C(bfVar, g51.r.D(iGF, 4) | bfVar.L(cs8Var), new b0(cs8Var, p6Var)));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1960228777);
                    bfVar.Z(false);
                }
                c6 c6VarBS = h9.j.BS(bfVar.Q(h8.B), bfVar);
                Object objBV = bfVar.BV();
                bs bsVar = h9.l.B;
                if (objBV == bsVar) {
                    objBV = d37.b5.F(bfVar);
                }
                jh jhVar = (jh) objBV;
                if (p6Var.ZB()) {
                    bfVar.CD(-1322231504);
                    h9.j.L(bfVar, jhVar, (p69.j) g51.r.C(bfVar, g51.r.D(iGF, 4), new j2(p6Var, jhVar, (byte) 1)));
                } else {
                    bfVar.CD(1960610697);
                }
                bfVar.Z(false);
                bj.D(stepPage, (p69.b) g51.r.C(bfVar, g51.r.D(iGF, 4), new tx(p6Var, (byte) 25)), bfVar, 0, 0);
                bfVar.C8(-1322224118, stepPage);
                d9 d9Var = (d9) bpVar.invoke(F(stepPage, p6Var, bfVar, (iGF << 3) & 112), bfVar, Integer.valueOf((iGF >> 6) & 112));
                bfVar.Z(false);
                if (d9Var == null) {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b44 = 2;
                    jVar = new p69.j() { // from class: f19.k4
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b410 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            switch (b410) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i24 | 1);
                                    com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i24 | 1);
                                    com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC3);
                                    break;
                                case 2:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i24 | 1);
                                    com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC4);
                                    break;
                                case 3:
                                    ((Integer) obj2).getClass();
                                    int iC5 = h9.j.C2(i24 | 1);
                                    com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC5);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC6 = h9.j.C2(i24 | 1);
                                    com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC6);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    boolean z8 = ((p69.b) c6VarBS.getValue()).invoke() == null;
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = new cm();
                        bfVar.CQ(objBV2);
                    }
                    cm cmVar = (cm) objBV2;
                    if (z8) {
                        z = cmVar.B() ? false : true;
                    }
                    if (dv.BP(z, new rc(bVar, p6Var), bfVar)) {
                        ctVarB5 = bfVar.B5();
                        if (ctVarB5 == null) {
                            return;
                        }
                        final byte b56 = 3;
                        jVar = new p69.j() { // from class: f19.k4
                            @Override // p69.j
                            public final Object invoke(Object obj, Object obj2) {
                                byte b410 = b56;
                                p51.b2 b2Var = p51.b2.B;
                                int i24 = i;
                                switch (b410) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iC2 = h9.j.C2(i24 | 1);
                                        com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC2);
                                        break;
                                    case 1:
                                        ((Integer) obj2).getClass();
                                        int iC3 = h9.j.C2(i24 | 1);
                                        com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC3);
                                        break;
                                    case 2:
                                        ((Integer) obj2).getClass();
                                        int iC4 = h9.j.C2(i24 | 1);
                                        com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC4);
                                        break;
                                    case 3:
                                        ((Integer) obj2).getClass();
                                        int iC5 = h9.j.C2(i24 | 1);
                                        com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC5);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iC6 = h9.j.C2(i24 | 1);
                                        com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC6);
                                        break;
                                }
                                return b2Var;
                            }
                        };
                    } else {
                        if (z8) {
                            bfVar.CD(-1322207269);
                            x.B(p6Var, null, bfVar, iGF & 14, 2);
                        } else {
                            bfVar.CD(1961280297);
                        }
                        bfVar.Z(false);
                        LinkedHashMap linkedHashMap = p6Var.B86;
                        Object cbVar = linkedHashMap.get(stepPage);
                        if (cbVar == null) {
                            cbVar = new cb(false);
                            linkedHashMap.put(stepPage, cbVar);
                        }
                        int i24 = 2;
                        Class cls = null;
                        int i39 = 0;
                        D(cs8Var, stepPage, (cb) cbVar, d9Var, jhVar, cmVar, p6Var.BD3(), (p69.j) ((p70.m) g51.r.C(bfVar, g51.r.D(iGF, 4), new dd1(i24, p6Var, cls, "", "9a850f1b2aa4", i39, (byte) 15))), (p69.j) ((p70.m) g51.r.C(bfVar, g51.r.D(iGF, 4), new dd1(i24, p6Var, cls, "", "91b12f3d5d7c", i39, (byte) 16))), i9.k.G(1644187478, new f19.q((Object) p6Var, c6VarBS, (Object) cs8Var, (Object) bVar2, (byte) 8), bfVar), bfVar, 805528064);
                    }
                }
            } else {
                bfVar.CD(1959811269);
                h9.j.L(bfVar, cs8Var, (p69.j) g51.r.C(bfVar, bfVar.L(cs8Var), new z(cs8Var)));
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b78 = 1;
                jVar = new p69.j() { // from class: f19.k4
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b410 = b78;
                        p51.b2 b2Var = p51.b2.B;
                        int i210 = i;
                        switch (b410) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i210 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i210 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC3);
                                break;
                            case 2:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i210 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC4);
                                break;
                            case 3:
                                ((Integer) obj2).getClass();
                                int iC5 = h9.j.C2(i210 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC5);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC6 = h9.j.C2(i210 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC6);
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
            final byte b88 = 4;
            jVar = new p69.j() { // from class: f19.k4
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b88;
                    p51.b2 b2Var = p51.b2.B;
                    int i210 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i210 | 1);
                            com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i210 | 1);
                            com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC3);
                            break;
                        case 2:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i210 | 1);
                            com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC4);
                            break;
                        case 3:
                            ((Integer) obj2).getClass();
                            int iC5 = h9.j.C2(i210 | 1);
                            com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC5);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC6 = h9.j.C2(i210 | 1);
                            com.anthropic.claude.code.remote.bottomsheet.b6.C(p6Var, bVar, bVar2, bpVar, (h9.m) obj, iC6);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void D(cs8 cs8Var, CodeRemoteBottomSheetDestination.StepPage stepPage, cb cbVar, d9 d9Var, jh jhVar, cm cmVar, boolean z, p69.j jVar, p69.j jVar2, i9.d dVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(328241850);
        if (g51.d.J4(bfVar, g51.d.H1(bfVar, dVar, i, g51.d.GX(bfVar, jVar2, i, g51.d.GT(bfVar, jVar, i, g51.d.DC(bfVar, z, i, g51.d.CT(bfVar, cmVar, i, g51.d.CB(bfVar, jhVar, i, g51.d.BT(bfVar, d9Var, i, g51.d.HB(bfVar, cbVar, i, g51.d.H7(bfVar, stepPage, i, g51.d.F(bfVar, cs8Var, i, i)))))))))))) {
            cc.D(n.BM(stepPage) == 1, i9.k.G(910456485, new ck(d9Var, z, cs8Var, stepPage, cbVar, jVar, cmVar, jhVar, dVar, jVar2, (byte) 6), bfVar), bfVar, 48, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new x1(cs8Var, stepPage, cbVar, d9Var, jhVar, cmVar, z, jVar, jVar2, dVar, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [h9.bf, h9.m] */
    /* JADX WARN: Type inference failed for: r4v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static final CodeRemoteBottomSheetDestination.StepPage F(final CodeRemoteBottomSheetDestination.StepPage stepPage, final p6 p6Var, h9.m mVar, int i) {
        ?? r6;
        boolean z;
        ?? r7;
        boolean z8 = stepPage instanceof CodeRemoteBottomSheetDestination.ToolCallDetail;
        bs bsVar = h9.l.B;
        final ?? r10 = 0;
        if (z8) {
            bf bfVar = (bf) mVar;
            bfVar.CD(1994483172);
            Object objBV = bfVar.BV();
            if (objBV == bsVar) {
                objBV = dl.C(new p69.b() { // from class: f19.k3
                    /* JADX WARN: Code duplicated, block: B:14:0x0040 A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
                    @Override // p69.b
                    public final Object invoke() {
                        dv3 dv3Var;
                        Object next;
                        Object objPrevious;
                        byte b = r10;
                        CodeRemoteBottomSheetDestination.StepPage stepPage2 = stepPage;
                        p6 p6Var2 = p6Var;
                        switch (b) {
                            case 0:
                                dv3 dv3Var2 = ((CodeRemoteBottomSheetDestination.ToolCallDetail) stepPage2).B;
                                String str = dv3Var2.CF;
                                Iterator it = new p52.bp(p6Var2.WL.C.P(dv3Var2.CG), (byte) 0).iterator();
                                do {
                                    ListIterator listIterator = ((p52.bm) it).CG;
                                    dv3Var = null;
                                    if (listIterator.hasPrevious()) {
                                        d04 d04Var = (d04) listIterator.previous();
                                        if (d04Var instanceof lz) {
                                            Iterator it2 = ((lz) d04Var).K1.iterator();
                                            do {
                                                next = null;
                                                if (it2.hasNext()) {
                                                    next = it2.next();
                                                }
                                                dv3Var = (dv3) next;
                                            } while (!p70.q.H(((dv3) next).CF, str));
                                            dv3Var = (dv3) next;
                                        } else {
                                            dv3Var = d04Var instanceof dv3 ? (dv3) d04Var : null;
                                            if (dv3Var == null || !p70.q.H(dv3Var.CF, str)) {
                                                dv3Var = null;
                                            }
                                        }
                                    }
                                    return dv3Var;
                                } while (dv3Var == null);
                                return dv3Var;
                            default:
                                CodeRemoteBottomSheetDestination.CollapsedToolCalls collapsedToolCalls = (CodeRemoteBottomSheetDestination.CollapsedToolCalls) stepPage2;
                                String str2 = collapsedToolCalls.B.JZ;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                ArrayList arrayListP2 = p6Var2.P2(str2);
                                ListIterator listIterator2 = arrayListP2.listIterator(arrayListP2.size());
                                do {
                                    objPrevious = null;
                                    if (listIterator2.hasPrevious()) {
                                        objPrevious = listIterator2.previous();
                                    }
                                    if (objPrevious instanceof lz) {
                                        return (lz) objPrevious;
                                    }
                                    return null;
                                } while (!p70.q.H(((d04) objPrevious).getId(), collapsedToolCalls.B.JX));
                                if (objPrevious instanceof lz) {
                                    return null;
                                }
                                return (lz) objPrevious;
                        }
                    }
                });
                bfVar.CQ(objBV);
            }
            dv3 dv3Var = (dv3) ((dq) objBV).getValue();
            CodeRemoteBottomSheetDestination.ToolCallDetail toolCallDetail = dv3Var != null ? new CodeRemoteBottomSheetDestination.ToolCallDetail(dv3Var) : null;
            bfVar.Z(false);
            r6 = toolCallDetail;
        } else if (stepPage instanceof CodeRemoteBottomSheetDestination.CollapsedToolCalls) {
            bf bfVar2 = (bf) mVar;
            bfVar2.CD(-766941945);
            CodeRemoteBottomSheetDestination.CollapsedToolCalls collapsedToolCalls = (CodeRemoteBottomSheetDestination.CollapsedToolCalls) stepPage;
            if (collapsedToolCalls.B.JZ != null) {
                bfVar2.CD(1994764807);
                Object objBV2 = bfVar2.BV();
                if (objBV2 == bsVar) {
                    final byte b = 1;
                    objBV2 = dl.C(new p69.b() { // from class: f19.k3
                        /* JADX WARN: Code duplicated, block: B:14:0x0040 A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:15:0x0042  */
                        @Override // p69.b
                        public final Object invoke() {
                            dv3 dv3Var2;
                            Object next;
                            Object objPrevious;
                            byte b44 = b;
                            CodeRemoteBottomSheetDestination.StepPage stepPage2 = stepPage;
                            p6 p6Var2 = p6Var;
                            switch (b44) {
                                case 0:
                                    dv3 dv3Var3 = ((CodeRemoteBottomSheetDestination.ToolCallDetail) stepPage2).B;
                                    String str = dv3Var3.CF;
                                    Iterator it = new p52.bp(p6Var2.WL.C.P(dv3Var3.CG), (byte) 0).iterator();
                                    do {
                                        ListIterator listIterator = ((p52.bm) it).CG;
                                        dv3Var2 = null;
                                        if (listIterator.hasPrevious()) {
                                            d04 d04Var = (d04) listIterator.previous();
                                            if (d04Var instanceof lz) {
                                                Iterator it2 = ((lz) d04Var).K1.iterator();
                                                do {
                                                    next = null;
                                                    if (it2.hasNext()) {
                                                        next = it2.next();
                                                    }
                                                    dv3Var2 = (dv3) next;
                                                } while (!p70.q.H(((dv3) next).CF, str));
                                                dv3Var2 = (dv3) next;
                                            } else {
                                                dv3Var2 = d04Var instanceof dv3 ? (dv3) d04Var : null;
                                                if (dv3Var2 == null || !p70.q.H(dv3Var2.CF, str)) {
                                                    dv3Var2 = null;
                                                }
                                            }
                                        }
                                        return dv3Var2;
                                    } while (dv3Var2 == null);
                                    return dv3Var2;
                                default:
                                    CodeRemoteBottomSheetDestination.CollapsedToolCalls collapsedToolCalls2 = (CodeRemoteBottomSheetDestination.CollapsedToolCalls) stepPage2;
                                    String str2 = collapsedToolCalls2.B.JZ;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    ArrayList arrayListP2 = p6Var2.P2(str2);
                                    ListIterator listIterator2 = arrayListP2.listIterator(arrayListP2.size());
                                    do {
                                        objPrevious = null;
                                        if (listIterator2.hasPrevious()) {
                                            objPrevious = listIterator2.previous();
                                        }
                                        if (objPrevious instanceof lz) {
                                            return (lz) objPrevious;
                                        }
                                        return null;
                                    } while (!p70.q.H(((d04) objPrevious).getId(), collapsedToolCalls2.B.JX));
                                    if (objPrevious instanceof lz) {
                                        return null;
                                    }
                                    return (lz) objPrevious;
                            }
                        }
                    });
                    bfVar2.CQ(objBV2);
                }
                lz lzVar = (lz) ((dq) objBV2).getValue();
                CodeRemoteBottomSheetDestination.CollapsedToolCalls collapsedToolCalls2 = lzVar != null ? new CodeRemoteBottomSheetDestination.CollapsedToolCalls(lzVar, collapsedToolCalls.C) : null;
                bfVar2.Z(false);
                r7 = collapsedToolCalls2;
            } else {
                bfVar2.CD(1994824513);
                pv pvVarVH = p6Var.VH();
                Object objBV3 = bfVar2.BV();
                if (objBV3 == bsVar) {
                    List listBH = p6Var.BH8.BH(p6Var.T7());
                    if (!listBH.isEmpty()) {
                        Iterator it = listBH.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            d04 d04Var = (d04) it.next();
                            if (d04Var instanceof lz) {
                                lz lzVar2 = (lz) d04Var;
                                if (p70.q.H(lzVar2.JX, collapsedToolCalls.B.JX)) {
                                    z = true;
                                    if (lzVar2.K1.size() == collapsedToolCalls.B.K1.size()) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    objBV3 = Boolean.valueOf(z);
                    bfVar2.CQ(objBV3);
                }
                boolean zBooleanValue = ((Boolean) objBV3).booleanValue();
                Object objBV4 = bfVar2.BV();
                if (objBV4 == bsVar) {
                    objBV4 = dl.C(new e71.ck(zBooleanValue, (Object) p6Var, (Object) stepPage, (byte) 18));
                    bfVar2.CQ(objBV4);
                }
                lz lzVar3 = (lz) ((dq) objBV4).getValue();
                if (lzVar3 == null) {
                    bfVar2.CD(1995449937);
                } else {
                    bfVar2.CD(1995449938);
                    boolean zL = bfVar2.L(lzVar3) | bfVar2.L(pvVarVH);
                    Object objBV5 = bfVar2.BV();
                    if (zL || objBV5 == bsVar) {
                        lz lzVarB38 = pvVarVH.B38(lzVar3);
                        List list = (List) pvVarVH.JX.get(lzVar3.JX);
                        if (list == null) {
                            list = p52.b9.CF;
                        }
                        objBV5 = new CodeRemoteBottomSheetDestination.CollapsedToolCalls(lzVarB38, vw.CW(lzVar3, list));
                        bfVar2.CQ(objBV5);
                    }
                    r10 = (CodeRemoteBottomSheetDestination.CollapsedToolCalls) objBV5;
                }
                bfVar2.Z(false);
                bfVar2.Z(false);
                r7 = r10;
            }
            bfVar2.Z(false);
            r6 = r7;
        } else {
            if (stepPage instanceof CodeRemoteBottomSheetDestination.ToolCallRunDetail) {
                bf bfVar3 = (bf) mVar;
                bfVar3.CD(-766903705);
                bfVar3.Z(false);
            } else {
                bf bfVar4 = (bf) mVar;
                bfVar4.CD(-766893369);
                bfVar4.Z(false);
            }
            r6 = stepPage;
        }
        ?? r13 = (bf) mVar;
        return (CodeRemoteBottomSheetDestination.StepPage) dm.L(new Object[0], stepPage, (p69.b) g51.r.C(r13, r13.N(r6), new c69(r6, (byte) 15)), r13);
    }

    public static final void G(p6 p6Var, CodeRemoteBottomSheetDestination codeRemoteBottomSheetDestination, p69.b bVar, h3 h3Var) {
        l07.h hVar;
        cs8 cs8Var = p6Var.B84;
        if ((codeRemoteBottomSheetDestination instanceof CodeRemoteBottomSheetDestination.StepPage) && p6Var.WQ() && p6Var.WP() != c11.CF && (hVar = (l07.h) bVar.invoke()) != null && (!hVar.isOpen() || !cs8Var.B().isEmpty())) {
            g21.k kVar = p6Var.LS.B;
            cw.C.getClass();
            if (g21.p.C(kVar, cw.FQ())) {
                cs8Var.getClass();
                cs8Var.B.setValue(p52.v.S(codeRemoteBottomSheetDestination));
                cs8Var.C.P(0);
                return;
            }
        }
        if (!(codeRemoteBottomSheetDestination instanceof CodeRemoteBottomSheetDestination.PlanView)) {
            h3Var.X(codeRemoteBottomSheetDestination);
            return;
        }
        l08.j jVar = h3Var.B;
        if (((g32.j) h3Var.G()) instanceof CodeRemoteBottomSheetDestination.PlanView) {
            jVar.H(new h2((byte) 2), new d51.q(codeRemoteBottomSheetDestination, (byte) 26));
        } else {
            h3Var.X(codeRemoteBottomSheetDestination);
        }
    }

    public static final boolean H(p6 p6Var, dv3 dv3Var) {
        dv3 dv3Var2;
        CodeRemoteBottomSheetDestination.StepPage stepPage = (CodeRemoteBottomSheetDestination.StepPage) p6Var.B85.getValue();
        CodeRemoteBottomSheetDestination.ToolCallDetail toolCallDetail = stepPage instanceof CodeRemoteBottomSheetDestination.ToolCallDetail ? (CodeRemoteBottomSheetDestination.ToolCallDetail) stepPage : null;
        String str = null;
        if (toolCallDetail != null && (dv3Var2 = toolCallDetail.B) != null) {
            str = dv3Var2.CF;
        }
        return p70.q.H(str, dv3Var.CF);
    }
}
