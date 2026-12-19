package com.anthropic.claude.chat.share;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import c13.q;
import d2.fn;
import d3.dd;
import d37.b5;
import d37.k3;
import d48.bh;
import d5.dl;
import d5.t;
import d54.z7;
import d56.br;
import d56.bt;
import d56.z;
import d61.n;
import d68.fr;
import d68.fs;
import d69.g9;
import d71.d7;
import d71.g3;
import d71.hb;
import d72.pf;
import d92.bl;
import d98.bf4;
import d98.d45;
import d98.f0;
import d98.ld;
import e0.ds;
import e0.fl;
import e00.hr;
import e00.kf;
import e04.b1;
import e4.cl;
import e4.cx;
import e4.dn;
import e4.f4;
import e52.cn;
import e52.fk;
import e77.dg;
import e8.l;
import e86.bm;
import e86.bv;
import e86.bx;
import e86.c1;
import e86.cg;
import e86.cj;
import e86.cp;
import e86.cq;
import e86.cr;
import e86.d0;
import e86.d1;
import e86.d2;
import e86.d5;
import e86.d8;
import g16.b2;
import g51.r;
import g82.db;
import g82.p;
import g90.fg;
import h0.jh;
import h0.kt;
import h11.cd;
import h9.b7;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cs;
import h9.ct;
import h9.m;
import i36.bj;
import j6.s;
import j6.w;
import j93.b3;
import j93.b4;
import j93.b9;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import k26.b0;
import k54.v;
import k56.lp;
import k67.bc_;
import k67.cz;
import l8.bd;
import m4.cm;
import m4.dm;
import org.chromium.net.R;
import p70.b8;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {
    public static final void B(boolean z, cz czVar, w wVar, i9.d dVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(17949473);
        int iGF = g51.d.GF(bfVar, dVar, i, g51.d.BB(bfVar, wVar, i, g51.d.V(bfVar, czVar, i, g51.d.G(bfVar, z, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            g3.B5(czVar, i9.k.G(813067618, new d7((Object) wVar, z, (Object) dVar, (byte) 9), bfVar), bfVar, ((iGF >> 3) & 14) | 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf(z, czVar, wVar, dVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006f  */
    public static final void C(String str, p69.j jVar, p69.g gVar, w wVar, c1 c1Var, p69.b bVar, boolean z, m mVar, int i) {
        boolean z8;
        int i24;
        p69.b bVarB2;
        p69.b bVarB3;
        c1 c1Var2 = c1Var;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1571615360);
        byte b = 24;
        int iDN = g51.d.DN(bfVar, z, i, 24, g51.d.GP(bfVar, bVar, i, 24, g51.d.CH(bfVar, c1Var2, i, 24, g51.d.C5(bfVar, wVar, i, 24, g51.d.GB(bfVar, gVar, i, g51.d.G7(bfVar, jVar, i, g51.d.F(bfVar, str, i, i)))))));
        if (g51.d.JD(bfVar, iDN)) {
            bfVar.C6();
            byte b44 = 0;
            if ((i & 1) == 0 || bfVar.BC()) {
                b2 b2Var = (b2) bfVar.Q(g17.b.B);
                if (((iDN & 14) ^ 6) <= 4 || !bfVar.L(str)) {
                    z8 = (iDN & 6) == 4;
                }
                c1Var2 = (c1) l01.b.Q(b8.B(c1.class), l01.b.L(b8.B(c1.class)), null, (p69.g) r.C(bfVar, bfVar.N(b2Var) | z8, new z(str, b2Var, (byte) 1)), bfVar, 4);
                i24 = iDN & (-57345);
                wVar = s.CF;
            } else {
                bfVar.C4();
                i24 = iDN & (-57345);
            }
            bfVar.B0();
            e86.d7 d7VarF = c1Var2.F();
            cg cgVar = c1Var2.JZ;
            if (d7VarF == null) {
                throw b5.W(1506154507, false, bfVar);
            }
            boolean z10 = d7VarF instanceof d2;
            c1 c1Var3 = c1Var2;
            int i39 = 0;
            Class cls = null;
            if (z10) {
                bfVar.CD(1506156176);
                bVarB2 = k61.w.B2(((d2) d7VarF).C, l.X(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142305, bfVar), ", ", g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142304, bfVar)), (p69.b) ((p70.m) r.C(bfVar, bfVar.L(c1Var2), new dg(i39, c1Var3, cls, "", "5516ef420067", b44, (byte) 28))), bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-553592214);
                p77.b bVar2 = (p70.m) r.C(bfVar, bfVar.L(c1Var2), new dg(i39, c1Var3, cls, "", "5516ef420067", b44, (byte) 29));
                bfVar.Z(false);
                bVarB2 = (p69.b) bVar2;
            }
            if (d7VarF instanceof d0) {
                bfVar.CD(1506166686);
                d0 d0Var = (d0) d7VarF;
                String strQ = d0Var.C;
                boolean z11 = d0Var.D;
                p69.b bVar3 = (p69.b) ((p70.m) r.C(bfVar, bfVar.L(c1Var2), new dg(i39, c1Var3, cls, "", "0089e3f6e994", b44, (byte) 26)));
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142321, bfVar);
                if (strQ == null) {
                    strQ = b5.Q(bfVar, 281151307, R.string._0_resource_name_obfuscated_res_0x7f14231f, bfVar, false);
                } else {
                    bfVar.CD(281150966);
                    bfVar.Z(false);
                }
                bVarB3 = k61.w.B2(z11, l.X(strS, ", ", strQ), bVar3, bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-553375989);
                p77.b bVar4 = (p70.m) r.C(bfVar, bfVar.L(c1Var2), new dg(i39, c1Var3, cls, "", "0089e3f6e994", b44, (byte) 27));
                bfVar.Z(false);
                bVarB3 = (p69.b) bVar4;
            }
            fr frVarB = fs.B(bfVar, 0, 1);
            l01.b.D((p69.g) r.C(bfVar, bfVar.L(c1Var2), new z7(c1Var2, (byte) 19)), bfVar, 0);
            byte b56 = 16;
            h9.j.L(bfVar, p51.b2.B, (p69.j) r.C(bfVar, bfVar.L(c1Var2), new bl(c1Var2, b56)));
            boolean zL = bfVar.L(c1Var2);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = new d45.ct(c1Var2, b56);
                bfVar.CQ(objBV);
            }
            n.G((p69.b) objBV, bfVar, 0);
            int i100 = 2;
            if (!z10) {
                i100 = 3;
                if (!(d7VarF instanceof d1)) {
                    i100 = 0;
                }
            }
            String str2 = null;
            byte b78 = 2;
            if (i100 != 0) {
                if (i100 == 1) {
                    str2 = "UNSPECIFIED";
                } else if (i100 == 2) {
                    str2 = "SETTING_UP";
                } else {
                    if (i100 != 3) {
                        throw null;
                    }
                    str2 = "NEED_ACCESS";
                }
            }
            f07.bs.D(str2, (p69.g) r.C(bfVar, bfVar.J(i100 != 0 ? fn.X(i100) : -1) | bfVar.L(c1Var2), new k3(i100, c1Var2)), bfVar, 0);
            l01.b.B(z, (p69.b) r.C(bfVar, r.D(i24, 131072), new hr(bVar, b)), bfVar, (i24 >> 18) & 14);
            p69.g gVarBJ = b0.BJ(c1Var2.K5, null, bfVar, 0, 2);
            i3.b.K(c1Var2.K6, (p69.j) r.C(bfVar, bfVar.L(gVarBJ), new cp(gVarBJ, b44)), bfVar, 0);
            dm dmVarC = v.C(bfVar);
            c6 c6VarBS = h9.j.BS(bfVar.Q(p25.g.D), bfVar);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(null);
                bfVar.CQ(objBV2);
            }
            c6 c6Var = (c6) objBV2;
            String str3 = (String) c6Var.getValue();
            if (str3 == null) {
                bfVar.CD(-552284294);
                bfVar.Z(false);
            } else {
                bfVar.CD(-552284293);
                fg.D(str3, (p69.b) r.C(bfVar, false, new e73.m(c6Var, (byte) 5)), null, null, null, null, null, null, false, bfVar, 48, 1020);
                bfVar.Z(false);
            }
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new e85.c(dmVarC, c6Var, c6VarBS, b78);
                bfVar.CQ(objBV3);
            }
            p69.j jVar2 = (p69.j) objBV3;
            g9 g9Var = (g9) cgVar.K.getValue();
            if (g9Var == null) {
                bfVar.CD(-551835352);
                bfVar.Z(false);
            } else {
                bfVar.CD(-551835351);
                bfVar.C8(118921536, g9Var);
                hb.F(g9Var, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140cbe, bfVar), cgVar.J, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142324, bfVar), (p69.b) r.C(bfVar, bfVar.L(c1Var2) | bfVar.L(g9Var) | r.D(i24, 131072), new e82.l((Object) c1Var2, (Object) g9Var, (Object) bVar, (byte) 8)), bfVar, 0);
                bfVar.Z(false);
                bfVar.Z(false);
            }
            dl dlVarB0 = t.B0(0, bfVar, 0, 1);
            q qVar = new q(2);
            qVar.B(k22.d.B.B(c1Var2.K8));
            qVar.C(g92.b2.D(c1Var2.K3, bfVar));
            ArrayList arrayList = qVar.B;
            h9.j.D((cs[]) arrayList.toArray(new cs[arrayList.size()]), i9.k.G(-1842998720, new f0(d7VarF, c1Var2, bVar, jVar2, dlVarB0, wVar, jVar, gVar, frVarB, bVarB3, bVarB2), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.t(str, jVar, gVar, wVar, c1Var2, bVar, z, i);
        }
    }

    public static final void D(String str, List list, p69.b bVar, p pVar, m mVar, int i) {
        boolean zBooleanValue;
        bf bfVar = (bf) mVar;
        bfVar.CG(280944140);
        int iBT = g51.d.BT(bfVar, pVar, i, g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, list, i, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iBT)) {
            byte b = 0;
            if (list.isEmpty()) {
                bfVar.CD(-1284033478);
                bfVar.Z(false);
                zBooleanValue = true;
            } else {
                bfVar.CD(-595608685);
                zBooleanValue = ((Boolean) bfVar.Q(cd.B)).booleanValue();
                bfVar.Z(false);
            }
            db.C(null, new b1(str, list, (byte) 2), pVar, new cq(bVar, b), 0.0f, null, null, zBooleanValue, 0, null, null, false, false, null, bfVar, (iBT >> 3) & 896, 0, 32625);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e16.c((Object) str, (Object) list, (Object) bVar, (Object) pVar, i, (byte) 27);
        }
    }

    public static final void F(String str, fl flVar, p69.j jVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1000812979);
        int iGD = g51.d.GD(bfVar, jVar, i, 0, g51.d.H7(bfVar, flVar, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iGD)) {
            j6.k kVar = j6.c.K2;
            s sVar = s.CF;
            w wVarH = dn.H(sVar, 1.0f);
            b3 b3Var = b4.B;
            w wVarK = t.K(wVarH, b4.B(bfVar).D3, k3.k.C);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = cr.CF;
                bfVar.CQ(objBV);
            }
            w wVarC = bd.C(wVarK, p51.b2.B, (PointerInputEventHandler) objBV);
            w wVarP = e0.t.P(wVarC, flVar, ds.CF, false, true, null, 52);
            WeakHashMap weakHashMap = f4.B4;
            g51.h.B(bfVar, h11.b1.N(e4.q.BM(wVarP, new cl(new e4.ds(cx.F(bfVar).J, cx.F(bfVar).C), 32)), bfVar), e4.b5.B(e4.q.D, kVar, bfVar, 48));
            n4.bs bsVar = b4.D(bfVar).W.B.R;
            kt.C(str, e4.q.B7(dn.H(sVar, 1.0f), 16.0f, 8.0f), b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, bsVar, bfVar, (iGD & 14) | 48, 0, 130040);
            if (jVar != null) {
                bfVar.CD(-132671472);
                g51.h.B(bfVar, e4.q.BB(sVar, 16.0f, 0.0f, 16.0f, 8.0f, 2), e4.z.D(j6.c.CF, false));
                h0.ct.B2((iGD >> 6) & 14, jVar, bfVar, true, false);
            } else {
                bfVar.CD(182225663);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cn((Object) str, (Object) flVar, (Object) jVar, i, (byte) 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [p69.l] */
    /* JADX WARN: Type inference failed for: r47v0, types: [java.lang.Object, p69.l] */
    /* JADX WARN: Type inference failed for: r47v1, types: [p69.l] */
    /* JADX WARN: Type inference failed for: r47v2, types: [i9.d] */
    /* JADX WARN: Type inference failed for: r47v3, types: [i9.d] */
    /* JADX WARN: Type inference failed for: r47v4 */
    /* JADX WARN: Type inference failed for: r47v5 */
    /* JADX WARN: Type inference failed for: r47v6 */
    public static final void G(final d8 d8Var, final String str, final p69.j jVar, final p pVar, final p69.b bVar, final p69.j jVar2, final w wVar, List list, p69.b bVar2, String str2, p69.j jVar3, p69.j jVar4, p69.l lVar, m mVar, int i, int i24, int i39) {
        int i100;
        boolean z;
        ?? r47;
        e99.t tVar;
        b9 b9VarD;
        int i101;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1489801036);
        int iG3 = g51.d.G3(bfVar, str2, i, i39, g51.d.H0(bfVar, bVar2, i, i39, g51.d.HW(bfVar, list, i, i39, g51.d.DM(bfVar, wVar, i, i39, g51.d.GM(bfVar, jVar2, i, g51.d.GJ(bfVar, bVar, i, g51.d.BT(bfVar, pVar, i, g51.d.GD(bfVar, jVar, i, i39, g51.d.V(bfVar, str, i, g51.d.F(bfVar, d8Var, i, i))))))))));
        int i102 = i39 & 1024;
        if (i102 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 = i24 | (bfVar.N(jVar3) ? 4 : 2);
            }
        }
        if ((i24 & 48) == 0) {
            if ((i39 & 2048) == 0) {
                i101 = bfVar.N(jVar4) ? 32 : 16;
            }
            i100 |= i101;
        }
        int i103 = i39 & 4096;
        if (i103 != 0) {
            i100 |= 384;
        } else if ((i24 & 384) == 0) {
            i100 |= bfVar.N(lVar) ? 256 : 128;
        }
        if ((306783379 & iG3) == 306783378) {
            z = (i100 & 147) != 146;
        }
        if (bfVar.C1(z, iG3 & 1)) {
            bfVar.C6();
            byte b = 3;
            byte b44 = 13;
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i39 & 128) != 0) {
                    list = p52.b9.CF;
                }
                if ((i39 & 256) != 0) {
                    bVar2 = null;
                }
                if ((i39 & 512) != 0) {
                    str2 = null;
                }
                if (i102 != 0) {
                    jVar3 = (p69.j) r.C(bfVar, false, new e74.b(b44));
                }
                if ((i39 & 2048) != 0) {
                    jVar4 = new e86.cl(b);
                    i100 &= -113;
                }
                if (i103 != 0 && (lVar = pf.C) == 0) {
                    lVar = new i9.d(1829835844, new bh((byte) 10), false);
                    pf.C = lVar;
                }
            } else {
                bfVar.C4();
                if ((i39 & 2048) != 0) {
                    i100 &= -113;
                }
            }
            bfVar.B0();
            k56.q.F(new lp(false), bfVar, 0, 0);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            final p90.b8 b8Var = (p90.b8) objBV;
            final e86.d7 d7VarF = d8Var.F();
            g36.r rVar = (g36.r) g17.b.C(g36.r.class, bfVar);
            if (((Boolean) bc_.B7(bfVar).getValue()).booleanValue()) {
                bfVar.CD(1531046894);
            } else {
                bfVar.CD(1513991438);
                bfVar.C8(-1474634648, d8Var);
                l01.m.G((p69.g) r.C(bfVar, r.D(iG3, 4) | bfVar.N(rVar), new e82.b3(d8Var, rVar, b)), bfVar, 0);
                bfVar.Z(false);
            }
            bfVar.Z(false);
            final String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141303, bfVar);
            SharedChatModalBottomSheetDestination.Closed closed = SharedChatModalBottomSheetDestination.Closed.INSTANCE;
            p69.b bVar3 = (p69.b) r.C(bfVar, false, new e85.h((byte) 6));
            if (!d8Var.C5()) {
                bVar3 = null;
            }
            String strL = l01.b.L(b8.B(SharedChatModalBottomSheetDestination.class));
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new bf4(closed, (byte) 13);
                bfVar.CQ(objBV2);
            }
            final l08.j jVarBK = k28.b.BK(strL, true, bVar3, null, closed, (p69.b) objBV2, bfVar);
            bj.V(jVarBK, null, bfVar, 0, 3);
            final m4.cg cgVar = (m4.cg) bfVar.Q(cm.F);
            final h99.f fVarD1 = d98.cz.D1(jVar2, (p69.g) r.C(bfVar, bfVar.N(jVarBK), new br(jVarBK, b44)), (p69.j) r.C(bfVar, bfVar.N(jVarBK), new bt(jVarBK, (byte) 3)), (p69.g) ((p70.m) r.C(bfVar, r.D(iG3, 4), new e76.l(1, d8Var, null, "", "9769a7404d99", 0, (byte) 16))), bfVar);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = b5.F(bfVar);
            }
            final jh jhVar = (jh) objBV3;
            final e6.b8 b8VarB = e6.bc_.B(0, 0, bfVar, 0, 3);
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = new d45();
                bfVar.CQ(objBV4);
            }
            final d45 d45Var = (d45) objBV4;
            bm bmVar = (bm) j3.b.G(new Object[0], bm.D, (p69.b) r.C(bfVar, false, new e85.h((byte) 7)), bfVar, 384);
            d5 d5Var = d7VarF instanceof d5 ? (d5) d7VarF : null;
            f91.j jVar5 = d5Var != null ? d5Var.C : null;
            if (jVar5 == null) {
                bfVar.CD(1532754683);
                bfVar.Z(false);
                tVar = null;
            } else {
                bfVar.CD(1532754684);
                bv bvVarK = K(d8Var, (k15.p) jVar4.invoke(bfVar, Integer.valueOf((i100 >> 3) & 14)), jVar3, bfVar, (iG3 & 14) | 64 | ((i100 << 6) & 896));
                e99.w wVar2 = (e99.w) g17.b.C(e99.w.class, bfVar);
                Object objBV5 = bfVar.BV();
                if (objBV5 == bsVar) {
                    objBV5 = h9.j.B0(bfVar);
                    bfVar.CQ(objBV5);
                }
                p90.b8 b8Var2 = (p90.b8) objBV5;
                c6 c6VarBS = h9.j.BS(bvVarK, bfVar);
                boolean zL = bfVar.L(jVar5) | bfVar.L(jVarBK);
                Object objBV6 = bfVar.BV();
                if (zL || objBV6 == bsVar) {
                    objBV6 = wVar2.B(new f(d8Var, bmVar, jVarBK, fVarD1, c6VarBS, b8Var2), jVar5, b8Var2);
                    bfVar.CQ(objBV6);
                }
                tVar = (e99.t) objBV6;
                bfVar.Z(false);
            }
            final h14.cx cxVarC = h14.d2.C(bfVar);
            cs csVarB = k43.b.B.B(d8Var.R());
            cs csVarB2 = h14.d2.B.B(cxVarC);
            b7 b7Var = j93.d8.F;
            b09.t tVarN = d8Var.N();
            if (!((Boolean) ((p51.p) tVarN.CJ).getValue()).booleanValue() || ((j22.v) ((fk) tVarN.CF)).C()) {
                bfVar.CD(-1474557224);
                b3 b3Var = b4.B;
                b9VarD = b4.D(bfVar);
            } else {
                bfVar.CD(-1474558610);
                b3 b3Var2 = b4.B;
                b9VarD = (b9) b4.D(bfVar).M.getValue();
            }
            bfVar.Z(false);
            final List list2 = list;
            final e99.t tVar2 = tVar;
            final ?? r25 = lVar;
            final p69.j jVar6 = jVar4;
            final p69.j jVar7 = jVar3;
            final p69.b bVar4 = bVar2;
            final String str3 = str2;
            h9.j.D(new cs[]{csVarB, csVarB2, b7Var.B(b9VarD)}, i9.k.G(-491973644, new p69.j() { // from class: e86.ch
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    h9.m mVar2 = (h9.m) obj;
                    if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                        l08.j jVar8 = jVarBK;
                        d8 d8Var2 = d8Var;
                        com.anthropic.claude.chat.share.h.B(jVar8, d8Var2, jVar2, mVar2, 0);
                        d7 d7Var = d7VarF;
                        i9.d dVarG = i9.k.G(1982129529, new e71.cw(d7Var, strS, list2, bVar, pVar), mVar2);
                        String str4 = str;
                        e99.t tVar3 = tVar2;
                        e6.b8 b8Var3 = b8VarB;
                        i9.d dVarG2 = i9.k.G(82213050, new e71.cw((Object) d7Var, (Object) str4, (Object) tVar3, (Object) b8Var3, (Object) jVar, (byte) 6), mVar2);
                        jh jhVar2 = jhVar;
                        h11.b1.C(wVar, null, dVarG, dVarG2, i9.k.G(-1817703429, new d51.cd(jhVar2, (byte) 7), mVar2), null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(-82401874, new ck(d8Var2, cxVarC, jhVar2, d7Var, r25, tVar3, jVar6, jVar7, d45Var, b8Var3, bVar4, str3, b8Var, cgVar, jVar8, fVarD1), mVar2), mVar2, 28032, 3072, 8162);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 48);
            r47 = lVar;
        } else {
            bfVar.C4();
            r47 = lVar;
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cj(d8Var, str, jVar, pVar, bVar, jVar2, wVar, list, bVar2, str2, jVar3, jVar4, (p69.l) r47, i, i24, i39);
        }
    }

    public static final void H(g59.m mVar) {
        g59.b1 b1Var = g59.b1.B;
        g59.b1.C("Unsupported in a shared chat", new g59.b2[]{g04.b.BC("function", mVar)}, "Log");
    }

    public static final k15.p J(p69.g gVar, p69.g gVar2, p69.j jVar, kf kfVar, bx bxVar, ld ldVar) {
        byte b = 26;
        return new k15.p("", null, gVar, new e85.h((byte) 8), jVar, kfVar, new e85.b3((byte) 8), new e85.b3((byte) 9), new e85.b3((byte) 10), new e85.b3((byte) 11), new d37.db(b), new c26.b5((byte) 13), new d37.db(b), new dd((byte) 20), gVar2, null, null, null, null, new e85.b3((byte) 12), null, null, null, bxVar, null, null, null, null, null, e86.b8.CK, null, null, null, null, null, ldVar, null, null, null, null, null, null, null, null, null, null, false, 2046263296, 4194239);
    }

    public static final bv K(d8 d8Var, k15.p pVar, p69.j jVar, m mVar, int i) {
        e44.b9 b9Var;
        if (d8Var.MB()) {
            bf bfVar = (bf) mVar;
            bfVar.CD(-303654144);
            b9Var = (e44.b9) g17.b.C(e44.b9.class, bfVar);
            bfVar.Z(false);
        } else {
            bf bfVar2 = (bf) mVar;
            bfVar2.CD(-823312809);
            bfVar2.Z(false);
            b9Var = null;
        }
        boolean z = true;
        if ((((i & 14) ^ 6) <= 4 || !((bf) mVar).L(d8Var)) && (i & 6) != 4) {
            z = false;
        }
        boolean z8 = true;
        if ((((i & 112) ^ 48) <= 32 || !((bf) mVar).L(pVar)) && (i & 48) != 32) {
            z8 = false;
        }
        boolean z10 = z | z8;
        boolean z11 = true;
        if ((((i & 896) ^ 384) <= 256 || !((bf) mVar).L(jVar)) && (i & 384) != 256) {
            z11 = false;
        }
        bf bfVar3 = (bf) mVar;
        boolean zL = bfVar3.L(b9Var) | z11 | z10;
        Object objBV = bfVar3.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new bv(pVar, jVar, d8Var.MB(), b9Var);
            bfVar3.CQ(objBV);
        }
        return (bv) objBV;
    }
}
