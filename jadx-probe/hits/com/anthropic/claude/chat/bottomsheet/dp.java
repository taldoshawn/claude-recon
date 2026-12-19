package com.anthropic.claude.chat.bottomsheet;

import d54.ss;
import d68.fw;
import d71.hl;
import d71.km;
import d71.p5;
import d72.nw;
import d98.bf4;
import e00.fs;
import e00.h1;
import e00.kf;
import e00.kg;
import e00.kh;
import e00.kk;
import h0.kt;
import h14.g1;
import h14.gz;
import h14.h3;
import h14.h9;
import java.util.ArrayList;
import java.util.List;
import k09.nj;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dp {
    public static final void B(ArrayList arrayList, boolean z, boolean z8, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-364031395);
        if (g51.d.JF(bfVar, g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.H4(bfVar, arrayList, i, i))))) {
            e4.b6 b6VarB = e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, sVar, b6VarB);
            if (arrayList.isEmpty()) {
                bfVar.CD(-1874044177);
                bfVar.Z(false);
            } else {
                ss.S(4.0f, -1874436265, bfVar, bfVar, sVar);
                int size = arrayList.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj = arrayList.get(i24);
                    i24++;
                    d2.r.L(e4.b7.B, true, null, null, null, null, i9.k.G(1947100214, new d93.t((c91.bg.b) obj, z, z8, (byte) 2), bfVar), bfVar, 1572918, 30);
                }
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new km(arrayList, z, z8, i, (byte) 2);
        }
    }

    public static final void C(c91.bg.b bVar, boolean z, boolean z8, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1577696107);
        int iBC = g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iBC)) {
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.dn.H(sVar, 1.0f), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            String str = bVar.B;
            j93.b3 b3Var = j93.b4.B;
            int i24 = iBC << 18;
            h02.b5.J(str, null, j93.b4.D(bfVar).W.B.K, j93.b4.B(bfVar).B.DR(), ((o6.d) bfVar.Q(m4.cm.H)).D7() <= 1.3f ? 5 : Integer.MAX_VALUE, 2, null, z, z8, null, null, bfVar, (29360128 & i24) | 196608 | (i24 & 234881024), 0, 1602);
            e4.q.F(e4.dn.K(sVar, 4.0f), bfVar);
            int i39 = bVar.D;
            kt.C(g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120176, i39, new Object[]{Integer.valueOf(i39)}, bfVar), null, j93.b4.B(bfVar).X, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131066);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new km(bVar, z, z8, i, (byte) 3);
        }
    }

    public static final void D(String str, c91.bg bgVar, boolean z, String str2, p69.g gVar, p69.g gVar2, p69.g gVar3, p69.j jVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(327534489);
        int iGX = g51.d.GX(bfVar, bVar, i, g51.d.GT(bfVar, jVar, i, g51.d.GQ(bfVar, gVar3, i, g51.d.GM(bfVar, gVar2, i, g51.d.HJ(bfVar, gVar, i, g51.d.BT(bfVar, str2, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, bgVar, i, g51.d.F(bfVar, str, i, i)))))))));
        if (g51.d.J7(bfVar, iGX)) {
            c68.b1 b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
            l01.b.D((p69.g) g51.r.C(bfVar, bfVar.N(b1Var), new d51.cq(b1Var, (byte) 3)), bfVar, 0);
            ResearchDetailsSheetDestination.Dismissed dismissed = ResearchDetailsSheetDestination.Dismissed.INSTANCE;
            String strL = l01.b.L(p70.b8.B(ResearchDetailsSheetDestination.class));
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = e00.bn.JX;
                bfVar.CQ(objBV);
            }
            p69.g gVar4 = (p69.g) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = e00.bk.K0;
                bfVar.CQ(objBV2);
            }
            p69.b bVar2 = (p69.b) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = e00.bk.K1;
                bfVar.CQ(objBV3);
            }
            p69.b bVar3 = (p69.b) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = new bf4(dismissed, (byte) 8);
                bfVar.CQ(objBV4);
            }
            l08.j jVarBK = k28.b.BK(strL, true, bVar3, null, dismissed, (p69.b) objBV4, bfVar);
            bfVar.CD(-1441625080);
            i36.bj.F(jVarBK, null, bfVar, 8, 2);
            bfVar.Z(false);
            h14.b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV5 = bfVar.BV();
            if (zN || objBV5 == bsVar) {
                objBV5 = new d99.bc_(b4VarBM, jVarBK, dismissed, (byte) 6);
                bfVar.CQ(objBV5);
            }
            p69.b bVar4 = (p69.b) objBV5;
            bfVar.CD(-437761250);
            g04.b.H(jVarBK, strL, bVar4, bfVar, 8);
            bfVar.Z(false);
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV6;
            Object objBV7 = bfVar.BV();
            if (objBV7 == bsVar) {
                objBV7 = h9.j.BH(null);
                bfVar.CQ(objBV7);
            }
            h9.c6 c6Var = (h9.c6) objBV7;
            boolean zL = bfVar.L(bVar4) | bfVar.L(null);
            Object objBV8 = bfVar.BV();
            if (zL || objBV8 == bsVar) {
                objBV8 = new d37.b8(bVar4, (byte) 9);
                bfVar.CQ(objBV8);
            }
            d99.bd bdVar = new d99.bd(bVar4, bVar, (byte) 2);
            g04.b.J(c6Var, strL, jVarBK, cfVar, h9.CH, null, gz.CG, gVar4, false, bVar2, null, b4VarBM, (p69.b) objBV8, bdVar, bfVar, 28166, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV9 = bfVar.BV();
            if (zL2 || objBV9 == bsVar) {
                objBV9 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar4);
                bfVar.CQ(objBV9);
            }
            h3 h3Var = (h3) objBV9;
            l01.b.D((p69.g) g51.r.C(bfVar, bfVar.N(h3Var), new dn(h3Var)), bfVar, 0);
            boolean zD = g51.r.D(iGX, 4);
            Object objBV10 = bfVar.BV();
            if (zD || objBV10 == bsVar) {
                objBV10 = h9.j.BH(null);
                bfVar.CQ(objBV10);
            }
            g1 g1Var = g1.B;
            j93.b3 b3Var = j93.b4.B;
            h14.dq.G(h3Var, null, g1.G(j93.b4.B(bfVar).B.BK(), 0L, 0L, bfVar, 24576, 14), false, false, 0.0f, null, null, null, null, false, new d72.bb(bgVar, gVar, h3Var, str2, z, (h9.c6) objBV10, gVar2, gVar3, jVar), bfVar, 0, 0, 2042);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fw(str, bgVar, z, str2, gVar, gVar2, gVar3, jVar, bVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:8:0x0048  */
    public static final void F(c91.bg bgVar, String str, p69.b bVar, h14.fw fwVar, boolean z, j6.w wVar, h9.m mVar, int i) {
        boolean z8;
        boolean z10;
        boolean z11;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-714830242);
        int iD5 = g51.d.D5(bfVar, wVar, i, 0, g51.d.CC(bfVar, z, i, g51.d.BT(bfVar, fwVar, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, bgVar, i, i))))));
        if (g51.d.J5(bfVar, iD5)) {
            d5.dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            c91.b9 b9Var = bgVar.H;
            if (b9Var != c91.b9.CJ) {
                z8 = bgVar.D > 0;
            }
            c91.b9 b9Var2 = c91.b9.CM;
            c91.b9 b9Var3 = c91.b9.CL;
            if (b9Var != b9Var2) {
                z10 = b9Var == b9Var3;
            }
            int i24 = 0;
            if (!bgVar.C) {
                i24 = 3;
                if (b9Var != b9Var3) {
                    i24 = 2;
                    if (!z8) {
                        i24 = 1;
                    }
                }
            }
            g51.h.B(bfVar, d2.r.W(h14.dv.BG(d5.t.B7(wVar, dlVarB0, false, null, false, 14), fwVar), null, 3), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            if (str != null) {
                bfVar.CD(380140328);
                j93.b3 b3Var = j93.b4.B;
                kt.C(str, e4.q.BB(e4.dn.H(j6.s.CF, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7), j93.b4.B(bfVar).X, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, ((iD5 >> 3) & 14) | 48, 0, 131064);
                bfVar.Z(false);
            } else {
                bfVar.CD(380432782);
                bfVar.Z(false);
            }
            if (!z8) {
                z11 = z10 ? false : true;
            }
            nw.T(i9.k.G(-239700164, new kk(i24, z8, z10, z), bfVar), false, z11, null, null, null, false, L(i24 == 1, bfVar), 0.0f, 0.0f, null, null, bfVar, 54, 0, 3960);
            if (z8) {
                bfVar.CD(381354877);
                nw.T(i9.k.G(-1890479602, new hl(i24, bgVar, z, (byte) 4), bfVar), true, !z10, null, null, null, false, L(i24 == 2, bfVar), 0.0f, 0.0f, null, i9.k.G(1146627254, new kg(bgVar, i24, z, bVar, z10), bfVar), bfVar, 54, 48, 1912);
                bfVar.Z(false);
            } else {
                bfVar.CD(383041742);
                bfVar.Z(false);
            }
            if (z10) {
                bfVar.CD(383111306);
                nw.T(i9.k.G(1567692751, new d50.d9(i24, z, (byte) 9), bfVar), false, true, null, null, null, false, L(i24 == 3, bfVar), 0.0f, 0.0f, null, null, bfVar, 438, 0, 3960);
                bfVar.Z(false);
            } else {
                bfVar.CD(383924622);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.f(bgVar, str, bVar, fwVar, z, wVar, i, (byte) 11);
        }
    }

    public static final void G(c91.bg bgVar, boolean z, boolean z8, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1451324375);
        int iGF = g51.d.GF(bfVar, bVar, i, g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, bgVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            g51.h.B(bfVar, j6.s.CF, e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            boolean z10 = !bgVar.K.isEmpty();
            i9.d dVarG = i9.k.G(1874168905, new kf(bgVar, (byte) 0), bfVar);
            e4.b7 b7Var = e4.b7.B;
            d2.r.L(b7Var, z10, null, null, null, null, dVarG, bfVar, 1572870, 30);
            if (bVar != null) {
                bfVar.CD(1861356444);
                K(bVar, bfVar, (iGF >> 9) & 14);
                bfVar.Z(false);
            } else {
                bfVar.CD(1861422753);
                bfVar.Z(false);
            }
            List list = bgVar.L;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                c91.bg.b bVar2 = (c91.bg.b) obj;
                if (bVar2.D > 0 && bVar2.B.length() > 0) {
                    arrayList.add(obj);
                }
            }
            d2.r.L(b7Var, !arrayList.isEmpty(), null, null, null, null, i9.k.G(-454555022, new d93.t(arrayList, z, z8, (byte) 1), bfVar), bfVar, 1572870, 30);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new kg(bgVar, z, z8, bVar, i);
        }
    }

    public static final void H(float f, int i, int i24, h9.m mVar, String str, String str2) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(429323004);
        int iBQ = g51.d.BQ(bfVar, f, i24, g51.d.B8(bfVar, i, i24, g51.d.V(bfVar, str2, i24, g51.d.F(bfVar, str, i24, i24))));
        if (g51.d.JC(bfVar, iBQ)) {
            nj njVar = new nj(str2, null);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, n1.x.C(e4.dn.H(sVar, 1.0f), true, (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19))), e4.dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
            j77.ck.BB(njVar, null, 0L, 0L, 0L, 0.0f, 16.0f, null, false, bfVar, 1572864, 446);
            e4.q.F(e4.dn.B2(sVar, 8.0f), bfVar);
            boolean zD = g51.r.D(iBQ, 4);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                objBV = p79.x.DF(str, "www.");
                bfVar.CQ(objBV);
            }
            j93.b3 b3Var = j93.b4.B;
            kt.C((String) objBV, new e4.cj(1.0f, true), j93.b4.B(bfVar).X, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131064);
            String strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120176, i, new Object[]{Integer.valueOf(i)}, bfVar);
            kt.C(String.valueOf(i), k56.cr.B4(e4.q.B8(sVar, 8.0f, 0.0f, 2), strP), j93.b4.B(bfVar).X, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131064);
            g51.h.B(bfVar, e4.dn.B2(sVar, 95.0f), e4.z.D(j6.c.CF, false));
            e4.z.B(d5.t.K(k0.l.D(e4.dn.K(e4.dn.B2(sVar, ((i / f) * 95.0f) + 0.0f), 6.0f), f3.n.C(3.0f)), j93.b4.B(bfVar).DH, k3.k.C), bfVar, 0);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new kh(f, i, i24, str, str2);
        }
    }

    public static final void J(c91.bg bgVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1178135387);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, bgVar, i, i))) {
            j6.s sVar = j6.s.CF;
            j6.w wVarH = e4.dn.H(sVar, 1.0f);
            j93.b3 b3Var = j93.b4.B;
            g51.h.B(bfVar, e4.q.B6(d5.t.M(wVarH, 1.0f, j93.b4.B(bfVar).DH, f3.n.C(12.0f)), 16.0f), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141d04, bfVar), null, j93.b4.B(bfVar).X, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131066);
            e4.q.F(e4.dn.K(sVar, 8.0f), bfVar);
            boolean zL = bfVar.L(bgVar.K);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = p52.b2.DJ(p52.b2.DD(bgVar.K, new e00.km()), 4);
                bfVar.CQ(objBV);
            }
            List list = (List) objBV;
            if (list.isEmpty()) {
                bfVar.CD(-29633293);
                bfVar.Z(false);
            } else {
                bfVar.CD(-30201244);
                float f = ((c91.cp) p52.b2.C1(list)).D;
                int i24 = 0;
                for (Object obj : list) {
                    int i39 = i24 + 1;
                    if (i24 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    c91.cp cpVar = (c91.cp) obj;
                    if (i24 > 0) {
                        ss.S(8.0f, 1962795249, bfVar, bfVar, sVar);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1962872129);
                        bfVar.Z(false);
                    }
                    d2.r.L(e4.b7.B, true, null, null, null, null, i9.k.G(-794612903, new p5(cpVar, f, (byte) 1), bfVar), bfVar, 1572918, 30);
                    i24 = i39;
                }
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fs(bgVar, i, (byte) 3);
        }
    }

    public static final void K(p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1490253900);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, bVar, i, i))) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.D(bfVar);
            }
            e2.s sVar = (e2.s) objBV;
            e4.d3 d3VarC = e4.q.C(0.0f, 12.0f, 1);
            j6.s sVar2 = j6.s.CF;
            j6.w wVarH = e4.dn.H(sVar2, 1.0f);
            j93.b4.B.getClass();
            f3.l lVar = j93.b3.G;
            j6.w wVarBN = k56.cr.BN(wVarH, lVar, k56.cr.N(k51.cx.D(sVar2, lVar, sVar, false, false, bfVar, 390, 12), false, null, new n1.r(0), sVar, bVar, 3), 4.0f, 0.0f, 0.0f, 0.0f, 56);
            i9.d dVar = e00.h3.B;
            if (dVar == null) {
                dVar = new i9.d(734309428, new h1((byte) 7), false);
                e00.h3.B = dVar;
            }
            i9.d dVar2 = e00.h3.C;
            if (dVar2 == null) {
                dVar2 = new i9.d(2035156540, new h1((byte) 8), false);
                e00.h3.C = dVar2;
            }
            f07.bv.F(dVar, wVarBN, 48.0f, d3VarC, null, null, 0.0f, null, dVar2, bfVar, 100666374, 240);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.v(bVar, false, i, (byte) 17);
        }
    }

    public static final e95.c L(boolean z, h9.m mVar) {
        if (z) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(1677219830);
            j93.b3 b3Var = j93.b4.B;
            e95.c cVar = new e95.c(10, j93.b4.B(bfVar).CV, 0L);
            bfVar.Z(false);
            return cVar;
        }
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CD(1677385897);
        j93.b3 b3Var2 = j93.b4.B;
        e95.c cVar2 = new e95.c(6, j93.b4.B(bfVar2).D4, j93.b4.B(bfVar2).DH);
        bfVar2.Z(false);
        return cVar2;
    }
}
