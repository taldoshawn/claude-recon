package d71;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class hb {
    public static final void B(c79.cw cwVar, h32.s sVar, g3.w wVar, g3.w wVar2, j6.w wVar3, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-897831527);
        int iCN = g51.d.CN(bfVar, wVar3, i, 0, g51.d.BT(bfVar, wVar2, i, g51.d.BB(bfVar, wVar, i, g51.d.V(bfVar, sVar, i, g51.d.G5(bfVar, cwVar, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            e4.j jVar = e4.q.D;
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVar3, e4.b5.B(jVar, kVar, bfVar, 0));
            String strS = g35.f.S(R.string.artifact_report_reason_header, bfVar);
            boolean zL = bfVar.L(cwVar);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new h19.bn(cwVar.D);
                bfVar.CQ(objBV);
            }
            h01.bs.P(sVar, "", null, strS, (h19.bn) objBV, bfVar, ((iCN >> 3) & 14) | 48, 4);
            if (sVar.B.getValue() == null || !sVar.C()) {
                bfVar.CD(-474607681);
                bfVar.Z(false);
            } else {
                bfVar.CD(-475129504);
                g51.h.B(bfVar, e4.q.BB(j6.s.CF, 0.0f, 0.0f, 0.0f, 16.0f, 7), e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), kVar, bfVar, 6));
                D(wVar, g35.f.S(R.string.artifact_report_name_placeholder, bfVar), f4.cd.J, bfVar, ((iCN >> 6) & 14) | 384);
                D(wVar2, g35.f.S(R.string.artifact_report_email_placeholder, bfVar), new f4.cd(0, (Boolean) null, 6, 0, (Boolean) null, 123), bfVar, ((iCN >> 9) & 14) | 384);
                String strS2 = g35.f.S(R.string.artifact_report_contact_footer, bfVar);
                j93.b3 b3Var = j93.b4.B;
                h0.kt.C(strS2, null, j93.b4.B(bfVar).D4, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131066);
                bfVar.Z(true);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d48.d(i, (Object) cwVar, (Object) sVar, (Object) wVar, (Object) wVar2, (Object) wVar3, (byte) 12);
        }
    }

    public static final void C(final d69.db dbVar, final d68.bm bmVar, final d69.g1 g1Var, final d69.f0 f0Var, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2048317821);
        int iBT = g51.d.BT(bfVar, f0Var, i, g51.d.BB(bfVar, g1Var, i, g51.d.V(bfVar, bmVar, i, g51.d.F(bfVar, dbVar, i, i))));
        if (g51.d.JC(bfVar, iBT)) {
            d69.d6 d6Var = (d69.d6) dbVar.J.getValue();
            if (d6Var == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d71.h1
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                hb.C(dbVar, bmVar, g1Var, f0Var, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                hb.C(dbVar, bmVar, g1Var, f0Var, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                d69.d9 d9Var = d6Var.B;
                byte b44 = 0;
                h9.j.J(f0Var, (p69.g) g51.r.C(bfVar, g51.r.D(iBT, 2048), new h4(f0Var, (byte) 0)), bfVar);
                if (d9Var instanceof d69.d8) {
                    bfVar.CD(-1458774199);
                    h9.j.P(g1Var, (d69.fj) f0Var.KR.getValue(), (p69.j) g51.r.C(bfVar, g51.r.D(iBT, 288), new c67.t(g1Var, bmVar, (byte) 25)), bfVar);
                    h9.j.J(g1Var, (p69.g) g51.r.C(bfVar, g51.r.D(iBT, 256), new h5(g1Var, b44)), bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1458470523);
                    bfVar.Z(false);
                }
                bfVar.C8(1338426468, d6Var);
                d69.g9 g9Var = d6Var.C;
                boolean z = d9Var instanceof d69.d7;
                int i24 = R.string._0_resource_name_obfuscated_res_0x7f1402a2;
                if (z) {
                    i24 = R.string.artifact_report_comment;
                }
                F(g9Var, g35.f.S(i24, bfVar), d68.bz.N(bmVar.JZ, bmVar.JX).B41(), g35.f.S(R.string.artifact_report_use_form, bfVar), (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iBT, 4), new d62.v(0, dbVar, null, "", "ba19a7fa0875", 0, (byte) 26))), bfVar, 0);
                bfVar.Z(false);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar = new p69.j() { // from class: d71.h1
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i210 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i210 | 1);
                            hb.C(dbVar, bmVar, g1Var, f0Var, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i210 | 1);
                            hb.C(dbVar, bmVar, g1Var, f0Var, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void D(g3.w wVar, String str, f4.cd cdVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-989187145);
        int iBB = g51.d.BB(bfVar, cdVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, wVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            j6.w wVarH = e4.dn.H(j6.s.CF, 1.0f);
            j93.b3 b3Var = j93.b4.B;
            g3.r rVar = g3.r.C;
            h02.r.B(wVar, str, wVarH, false, false, str, j93.b4.B(bfVar).B.BC(), null, cdVar, null, rVar, null, null, bfVar, ((iBB << 18) & 234881024) | (iBB & 14) | 384 | (iBB & 112) | ((iBB << 12) & 458752), 6, 6808);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((Object) wVar, (Object) str, (Object) cdVar, i, (byte) 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0051  */
    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r22v1, types: [h14.g6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [h9.bf, h9.m, java.lang.Object] */
    public static final void F(d69.g9 g9Var, String str, String str2, String str3, p69.b bVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        i9.d dVarG;
        List list;
        Object next;
        ?? r10 = (h9.bf) mVar;
        r10.CG(-66575597);
        int iGJ = g51.d.GJ(r10, bVar, i, g51.d.BT(r10, str3, i, g51.d.BB(r10, str2, i, g51.d.V(r10, str, i, g51.d.F(r10, g9Var, i, i)))));
        if (g51.d.J8(r10, iGJ)) {
            c79.cw cwVar = (c79.cw) g9Var.G.getValue();
            int i24 = iGJ >> 3;
            boolean zL = r10.L(cwVar);
            if (((i24 & 112) ^ 48) <= 32 || !r10.L(str2)) {
                z = (i24 & 48) == 32;
            }
            boolean z10 = zL | z;
            if (((i24 & 896) ^ 384) <= 256 || !r10.L(str3)) {
                z8 = (i24 & 384) == 256;
            }
            boolean z11 = z8 | z10;
            Object objBV = r10.BV();
            h9.bs bsVar = h9.l.B;
            ?? r2 = objBV;
            if (z11 || objBV == bsVar) {
                ?? arrayList = 0;
                if (cwVar != null) {
                    List<c79.cw.b> list2 = cwVar.B;
                    arrayList = new ArrayList(p52.b3.B5(list2, 10));
                    for (c79.cw.b bVar2 : list2) {
                        String str4 = bVar2.B;
                        String str5 = bVar2.C;
                        i9.d dVar = null;
                        if (bVar2.D) {
                            dVar = new i9.d(-1047751511, new d37.fn(cwVar, str2, str3, (byte) 13), true);
                        }
                        arrayList.add(new h32.p(str4, str5, dVar));
                    }
                }
                if (arrayList == 0) {
                    arrayList = p52.b9.CF;
                }
                r10.CQ(arrayList);
                r2 = arrayList;
            }
            h32.s sVarC8 = h01.bs.C8((List) r2, null, null, null, r10, 0, 14);
            g3.w wVarL = g3.l.L(null, 0L, r10, 0, 3);
            g3.w wVarL2 = g3.l.L(null, 0L, r10, 0, 3);
            Object objBV2 = r10.BV();
            if (objBV2 == bsVar) {
                objBV2 = new h14.bc_(new c18.t(g9Var, sVarC8, wVarL, wVarL2, (byte) 23), new h6((byte) 0), new h6((byte) 1));
                r10.CQ(objBV2);
            }
            h14.bc_ bc_Var = (h14.bc_) objBV2;
            byte b = 0;
            byte b44 = 0;
            ?? C4 = f93.h.C4(null, null, null, false, null, false, (p69.b) g51.r.C(r10, g51.r.D(iGJ, 4), new d68.k5(g9Var, bc_Var, (byte) 20)), null, null, null, null, bVar, r10, 0, (iGJ >> 6) & 896, 4031);
            Object objBV3 = r10.BV();
            if (objBV3 == bsVar) {
                objBV3 = h0.ct.M(0, r10);
            }
            h9.cf cfVar = (h9.cf) objBV3;
            h9.j.L(r10, Integer.valueOf(cfVar.N()), (p69.j) g51.r.C(r10, g51.r.D(iGJ, 4), new d65.n(g9Var, (byte) 7)));
            c79.cw.b bVar3 = null;
            if (cwVar != null && (list = cwVar.B) != null) {
                Iterator it = list.iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                } while (!p70.q.H(((c79.cw.b) next).B, sVarC8.B.getValue()));
                bVar3 = (c79.cw.b) next;
            }
            if (bVar3 == null || !sVarC8.C()) {
                r10.CD(922313322);
                dVarG = null;
            } else {
                r10.CD(445394839);
                dVarG = i9.k.G(1936522963, new h7(g9Var, bVar3, sVarC8, wVarL, wVarL2, b), r10);
            }
            r10.Z(false);
            h14.dv.B(C4, str, null, null, false, null, null, 0, null, null, null, null, dVarG, null, null, null, false, true, false, false, 0.0f, i9.k.G(1460086805, new h8(g9Var, cwVar, sVarC8, wVarL, wVarL2, str2, str3, bc_Var, C4, cfVar, b44), r10), r10, (iGJ & 112) | 8, 12582912, 48, 1961980);
            C4.B(((Boolean) g9Var.K.getValue()).booleanValue(), r10, 64);
        } else {
            r10.C4();
        }
        h9.ct ctVarB5 = r10.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d48.d(i, (Object) g9Var, (Object) str, (Object) str2, (Object) str3, (Object) bVar, (byte) 11);
        }
    }

    public static final void G(String str, String str2, String str3, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1485325591);
        int iCN = g51.d.CN(bfVar, wVar, i, 0, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            g51.h.B(bfVar, e4.q.B6(e4.dn.H(wVar, 1.0f), 24.0f), e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.K2, bfVar, 54));
            j6.w wVarC = n1.x.C(j6.s.CF, false, (p69.g) g51.r.C(bfVar, false, new fb((byte) 7)));
            j93.b3 b3Var = j93.b4.B;
            h0.kt.C(str, wVarC, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, iCN & 14, 0, 131064);
            p69.b bVarB2 = k61.w.B2(false, str, bVar, bfVar, ((iCN << 3) & 112) | 6 | ((iCN >> 3) & 896));
            i9.d dVar = nw.B;
            if (dVar == null) {
                dVar = new i9.d(705447750, new d37.cr((byte) 16), false);
                nw.B = dVar;
            }
            g86.ff.C(bVarB2, null, false, null, null, null, null, null, null, false, dVar, bfVar, 0, 6, 1022);
            H("https://claude.com/form/anthropic-content-reporting", str2, str3, bfVar, (iCN & 112) | 6 | (iCN & 896));
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h3(str, str2, str3, bVar, wVar, i, (byte) 0);
        }
    }

    public static final void H(String str, String str2, String str3, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1995396748);
        int iBB = g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            Object objQ = bfVar.Q(m4.cm.F);
            k54.p pVarB = k54.s.B(bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            m4.cg cgVar = (m4.cg) objQ;
            g51.h.B(bfVar, j6.s.CF, e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            j93.b3 b3Var = j93.b4.B;
            h0.kt.C(str3, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, (iBB >> 6) & 14, 0, 131066);
            p69.b bVar = (p69.b) g51.r.C(bfVar, g51.r.D(iBB, 4) | bfVar.N(b8Var) | bfVar.N(cgVar) | g51.r.D(iBB, 32) | bfVar.N(pVarB), new c68.b2(b8Var, cgVar, str2, pVarB, str, (byte) 26));
            i9.d dVar = nw.C;
            if (dVar == null) {
                dVar = new i9.d(-723265925, new d37.cr((byte) 17), false);
                nw.C = dVar;
            }
            g86.ff.C(bVar, null, false, null, null, null, null, null, null, false, dVar, bfVar, 0, 6, 1022);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h2(str, str2, str3, i, (byte) 0);
        }
    }
}
