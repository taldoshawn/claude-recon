package com.anthropic.claude.project.knowledge;

import c68.b1;
import c70.q5;
import c70.sm;
import c84.cc;
import c84.cq;
import c84.cs;
import c84.d2;
import d37.b5;
import d48.dd;
import d54.vq;
import d71.dh;
import d98.bf4;
import e81.h4;
import e81.jh;
import e81.jj;
import f36.th;
import f44.d9;
import g90.g8;
import g92.b2;
import h34.df;
import h34.fx;
import h34.g7;
import h34.g9;
import h34.hs;
import h34.ht;
import h34.hv;
import h34.hw;
import h34.j0;
import h34.jg;
import h34.lx;
import h34.m4;
import h34.w;
import h35.b4;
import h35.b7;
import h35.bc_;
import h35.bd;
import h35.bg;
import h35.bk;
import h35.bp;
import h35.c1;
import h35.c2;
import h35.c4;
import h35.ct;
import h35.d5;
import h36.bj;
import h36.bl;
import h36.bm;
import h36.bn;
import h36.c5;
import h36.c7;
import h41.z;
import h9.bf;
import h9.bs;
import h9.c6;
import i05.cl;
import i50.cv;
import i54.d6;
import i74.b6;
import i79.b0;
import i79.b9;
import i79.bb;
import i79.bh;
import i79.cm;
import i79.cn;
import i79.cp;
import i79.v;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import k32.dn;
import p52.b3;
import p70.b8;

/* JADX INFO: loaded from: classes5.dex */
public abstract class p {
    /* JADX WARN: Code duplicated, block: B:205:0x066b  */
    /* JADX WARN: Code duplicated, block: B:231:0x0746  */
    /* JADX WARN: Code duplicated, block: B:263:0x085c  */
    /* JADX WARN: Code duplicated, block: B:270:0x0878  */
    /* JADX WARN: Code duplicated, block: B:275:0x0883  */
    /* JADX WARN: Code duplicated, block: B:278:0x0894 A[LOOP:5: B:276:0x088c->B:278:0x0894, LOOP_END] */
    public static final void B(cp cpVar, List list, ProjectKnowledgePreviewDestination.Preview preview, p69.b bVar, g7 g7Var, p69.b bVar2, p69.b bVar3, h9.m mVar, int i) {
        boolean z;
        i79.q qVar;
        Object obj;
        boolean z8;
        HashSet hashSet;
        Iterator it;
        Object obj2;
        p69.g gVar;
        boolean z10;
        boolean z11;
        boolean z12;
        p69.b bVar4;
        String str;
        i79.m mVar2;
        c2 c2VarBW;
        bn blVar;
        c1 c1Var;
        bf bfVar = (bf) mVar;
        bfVar.CG(-32277723);
        int iGQ = g51.d.GQ(bfVar, bVar3, i, g51.d.GM(bfVar, bVar2, i, g51.d.HJ(bfVar, g7Var, i, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, preview, i, g51.d.H7(bfVar, list, i, g51.d.H4(bfVar, cpVar, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            g21.k kVar = (g21.k) g17.b.C(g21.k.class, bfVar);
            b1 b1Var = (b1) g17.b.C(b1.class, bfVar);
            g21.k kVar2 = (g21.k) g17.b.C(g21.k.class, bfVar);
            g36.r rVar = (g36.r) g17.b.C(g36.r.class, bfVar);
            fx fxVar = (fx) g17.b.C(fx.class, bfVar);
            g9 g9Var = (g9) g17.b.C(g9.class, bfVar);
            boolean zL = bfVar.L(kVar2) | bfVar.L(rVar) | bfVar.L(fxVar) | bfVar.L(g9Var);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            Object obj3 = objBV;
            if (zL || objBV == bsVar) {
                b0 b0Var = new b0(new b4(kVar2), rVar, fxVar, g9Var);
                bfVar.CQ(b0Var);
                obj3 = b0Var;
            }
            b0 b0Var2 = (b0) obj3;
            p92.p pVar = (p92.p) bfVar.Q(k43.b.B);
            Object objBV2 = bfVar.BV();
            Object obj4 = objBV2;
            if (objBV2 == bsVar) {
                bd bdVar = new bd(null);
                bfVar.CQ(bdVar);
                obj4 = bdVar;
            }
            bd bdVar2 = (bd) obj4;
            bk bkVarBF = b7.BF(bdVar2, new bg("project_knowledge", preview.B), preview, sm.UNSPECIFIED, (p69.b) g51.r.C(bfVar, false, new i63.b1((byte) 21)), (p69.g) g51.r.C(bfVar, bfVar.N(b1Var), new dd(b1Var, (byte) 18)), bVar2, null, null, null, bfVar, (iGQ & 896) | 27656 | ((iGQ << 3) & 3670016), 1920);
            i55.f fVar = new i55.f((Object) bdVar2, (Object) preview, (Object) b1Var, (Object) bVar2, (byte) 7);
            boolean zL2 = bfVar.L(kVar);
            Object objBV3 = bfVar.BV();
            Object obj5 = objBV3;
            if (zL2 || objBV3 == bsVar) {
                c4.C.getClass();
                bd bdVar3 = new bd(new bc_(kVar, c4.X()));
                bfVar.CQ(bdVar3);
                obj5 = bdVar3;
            }
            bd bdVar4 = (bd) obj5;
            p69.g gVar2 = (p69.g) g51.r.C(bfVar, bfVar.N(pVar), new e50.k(pVar, (byte) 17));
            String str2 = preview.B;
            b4 b4Var = b0Var2.B;
            bfVar.CD(712877434);
            if (pVar == null) {
                bfVar.CD(-1281472090);
                bfVar.Z(false);
                z = true;
            } else {
                bfVar.CD(-2119547210);
                z = !((Boolean) bfVar.Q(b2.B)).booleanValue();
                bfVar.Z(false);
            }
            if (z) {
                bfVar.Z(false);
                qVar = null;
            } else {
                g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
                boolean zL3 = bfVar.L(str2) | bfVar.L(b0Var2) | bfVar.L(pVar) | bfVar.L(b1Var) | bfVar.L(b2Var);
                Object objBV4 = bfVar.BV();
                Object obj6 = objBV4;
                if (zL3 || objBV4 == bsVar) {
                    i79.q qVar2 = new i79.q(new z(b2Var, (byte) 12), pVar, b1Var, b0Var2);
                    bfVar.CQ(qVar2);
                    obj6 = qVar2;
                }
                qVar = (i79.q) obj6;
                h9.j.J(qVar, (p69.g) g51.r.C(bfVar, bfVar.N(qVar), new cl(qVar, (byte) 29)), bfVar);
                bfVar.Z(false);
            }
            boolean z13 = bfVar.Q(b2.F) == null;
            i9.d dVarG = i9.k.G(424855821, new i75.cl((Object) cpVar, (Object) bVar, (byte) 1), bfVar);
            boolean z14 = cpVar instanceof cm;
            h4 h4Var = h4.CH;
            if (z14) {
                bfVar.CD(489604296);
                cm cmVar = (cm) cpVar;
                d21.b0 b0Var3 = cmVar.G;
                g16.b2 b2Var2 = (g16.b2) bfVar.Q(g17.b.B);
                i79.b7 b7Var = (i79.b7) l01.b.Q(b8.B(i79.b7.class), l01.b.L(b8.B(i79.b7.class)), null, (p69.g) g51.r.C(bfVar, bfVar.L(b0Var3) | bfVar.N(b2Var2), new i54.bn(b0Var3, b2Var2, (byte) 23)), bfVar, 4);
                g36.r rVar2 = (g36.r) g17.b.C(g36.r.class, bfVar);
                if (((Boolean) k67.bc_.B7(bfVar).getValue()).booleanValue()) {
                    bfVar.CD(489878429);
                } else {
                    bfVar.CD(-954031058);
                    l01.m.G((p69.g) g51.r.C(bfVar, bfVar.L(b7Var) | bfVar.N(rVar2), new j(b7Var, rVar2)), bfVar, 0);
                }
                bfVar.Z(false);
                i9.d dVarG2 = i9.k.G(929662954, new e07.m((Object) cpVar, (Object) bVar, (Object) bkVarBF, (byte) 8), bfVar);
                bh bhVar = (bh) b7Var.CK.getValue();
                if (p70.q.H(bhVar, i79.bc_.CH)) {
                    bfVar.CD(-954004654);
                    dVarG.invoke(bfVar, 6);
                    bfVar.Z(false);
                } else if (p70.q.H(bhVar, i79.bg.CH)) {
                    bfVar.CD(490712205);
                    boolean zL4 = bfVar.L(b7Var);
                    Object objBV5 = bfVar.BV();
                    Object obj7 = objBV5;
                    if (zL4 || objBV5 == bsVar) {
                        i79.p pVar2 = new i79.p(cmVar.C, b7Var.CL, new j0(b7Var.CH, b7Var.CG, (byte) 29));
                        bfVar.CQ(pVar2);
                        obj7 = pVar2;
                    }
                    i79.p pVar3 = (i79.p) obj7;
                    int i24 = iGQ >> 6;
                    bfVar.CD(1933994017);
                    if (g7Var == null || !b4Var.B()) {
                        bfVar.Z(false);
                        c1Var = null;
                    } else {
                        c6 c6VarBS = h9.j.BS(gVar2, bfVar);
                        boolean z15 = true;
                        if ((((i24 & 896) ^ 384) <= 256 || !bfVar.L(g7Var)) && (i24 & 384) != 256) {
                            z15 = false;
                        }
                        boolean zL5 = bfVar.L(pVar3) | z15;
                        Object objBV6 = bfVar.BV();
                        Object obj8 = objBV6;
                        if (zL5 || objBV6 == bsVar) {
                            i79.b1 b1Var2 = new i79.b1(g7Var, pVar3, c6VarBS, (byte) 1);
                            bfVar.CQ(b1Var2);
                            obj8 = b1Var2;
                        }
                        c1Var = new c1((p69.b) obj8, g7Var.P0(pVar3.D) ? 1 : 0, false, 12);
                        bfVar.Z(false);
                    }
                    c2 c2VarBW2 = h02.bn.BW(b0Var2, new Object[]{pVar3}, (p69.j) g51.r.C(bfVar, bfVar.L(b0Var2) | bfVar.N(pVar3), new i75.cl((Object) b0Var2, (Object) pVar3, (byte) 2)), bfVar, 0);
                    Object lxVar = null;
                    if (c1Var != null && qVar != null) {
                        LinkedHashMap linkedHashMap = qVar.J;
                        if (!z13) {
                            if (linkedHashMap.containsKey(pVar3)) {
                                lxVar = (g92.t) linkedHashMap.get(pVar3);
                            } else {
                                lxVar = new lx((m4) ((df) qVar.B.invoke()), new ht(pVar3.D, null, true, Long.valueOf(pVar3.B), pVar3.F), qVar.H, qVar.C, qVar.G);
                                linkedHashMap.put(pVar3, lxVar);
                            }
                        }
                    }
                    dVarG2.X5(c1Var, c2VarBW2, lxVar, bfVar, 3072);
                    bfVar.Z(false);
                } else {
                    if (!(bhVar instanceof b9)) {
                        throw b5.W(-954005501, false, bfVar);
                    }
                    bfVar.CD(491230525);
                    b9 b9Var = (b9) bhVar;
                    boolean z16 = b9Var instanceof i79.bf;
                    i79.b8 b8Var = i79.b8.CH;
                    bb bbVar = bb.CH;
                    if (z16) {
                        str = ((i79.bf) bhVar).B;
                    } else {
                        if (!b9Var.equals(bbVar) && !b9Var.equals(b8Var) && !(b9Var instanceof i79.bd)) {
                            o80.k.X();
                            return;
                        }
                        str = null;
                    }
                    byte b = 0;
                    if (str == null) {
                        bfVar.CD(491497837);
                        bfVar.Z(false);
                        mVar2 = null;
                    } else {
                        bfVar.CD(491497838);
                        boolean zL6 = bfVar.L(cmVar.C) | bfVar.L(str);
                        Object objBV7 = bfVar.BV();
                        Object obj9 = objBV7;
                        if (zL6 || objBV7 == bsVar) {
                            i79.m mVar3 = new i79.m(cmVar.C, str);
                            bfVar.CQ(mVar3);
                            obj9 = mVar3;
                        }
                        mVar2 = (i79.m) obj9;
                        bfVar.Z(false);
                    }
                    if (mVar2 == null) {
                        bfVar.CD(491618334);
                        bfVar.Z(false);
                        c2VarBW = null;
                    } else {
                        bfVar.CD(491618335);
                        c2VarBW = h02.bn.BW(b0Var2, new Object[]{mVar2}, (p69.j) g51.r.C(bfVar, bfVar.L(b0Var2) | bfVar.N(mVar2), new i75.cl((Object) b0Var2, (Object) mVar2, (byte) 3)), bfVar, 0);
                        bfVar.Z(false);
                    }
                    c1 c1Var2 = null;
                    if (mVar2 == null) {
                        bfVar.CD(491751541);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(491751542);
                        int i39 = ((iGQ >> 6) & 896) | 64;
                        bfVar.CD(-637867355);
                        if (g7Var == null || !b4Var.B()) {
                            bfVar.Z(false);
                        } else {
                            c6 c6VarBS2 = h9.j.BS(gVar2, bfVar);
                            boolean z17 = true;
                            if ((((i39 & 896) ^ 384) <= 256 || !bfVar.L(g7Var)) && (i39 & 384) != 256) {
                                z17 = false;
                            }
                            c1Var2 = new c1((p69.b) g51.r.C(bfVar, bfVar.L(mVar2) | z17, new i79.b1(g7Var, mVar2, c6VarBS2, b)), g7Var.P0(mVar2.D) ? 1 : 0, false, 12);
                            bfVar.Z(false);
                        }
                        bfVar.Z(false);
                    }
                    g92.t lxVar2 = null;
                    if (mVar2 != null && c1Var2 != null && qVar != null) {
                        cv cvVar = new cv(mVar2, (byte) 11);
                        LinkedHashMap linkedHashMap2 = qVar.J;
                        if (!z13) {
                            if (linkedHashMap2.containsKey(mVar2)) {
                                lxVar2 = (g92.t) linkedHashMap2.get(mVar2);
                            } else {
                                hw hwVar = (hw) cvVar.invoke();
                                lxVar2 = hwVar != null ? new lx((m4) ((df) qVar.B.invoke()), hwVar, qVar.H, qVar.C, qVar.G) : null;
                                linkedHashMap2.put(mVar2, lxVar2);
                            }
                        }
                    }
                    if (str == null || str.length() <= 2000000) {
                        bfVar.CD(492122736);
                        String str3 = cmVar.C;
                        p69.b bVar5 = (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(b7Var), new l(0, b7Var, null, "", "bd93b868d299", 0)));
                        if (b9Var.equals(bbVar)) {
                            blVar = h36.bk.CH;
                        } else if (z16) {
                            blVar = new bm(((i79.bf) b9Var).B);
                        } else if (b9Var.equals(b8Var)) {
                            blVar = new bj(bVar5);
                        } else {
                            if (!(b9Var instanceof i79.bd)) {
                                o80.k.X();
                                return;
                            }
                            blVar = new bl(((i79.bd) b9Var).B);
                        }
                        h36.b.S(str3, blVar, h4Var, bVar, bkVarBF, c2VarBW, c1Var2, lxVar2, bfVar, (iGQ & 7168) | 384, 0);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(492024559);
                        dVarG2.X5(c1Var2, c2VarBW, lxVar2, bfVar, 3072);
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                if (!(cpVar instanceof cn)) {
                    throw b5.W(-954031667, false, bfVar);
                }
                bfVar.CD(493010483);
                jh jhVar = (jh) g17.b.C(jh.class, bfVar);
                cn cnVar = (cn) cpVar;
                cq cqVar = cnVar.G;
                byte b44 = -1;
                if (cqVar != null) {
                    b44 = 0;
                    if (!(cqVar instanceof cs)) {
                        b44 = 1;
                        if (!(cqVar instanceof c84.cn)) {
                            b44 = 2;
                            if (!(cqVar instanceof c84.cl)) {
                                b44 = -2;
                                if (cqVar instanceof d2) {
                                    b44 = 3;
                                }
                            }
                        }
                    }
                }
                if (b44 == 0) {
                    bfVar.CD(493089316);
                    if (cnVar.H == null) {
                        bfVar.CD(493022976);
                        dVarG.invoke(bfVar, 6);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(493204078);
                        boolean zBN = k67.bc_.BN(false, bfVar, 1);
                        boolean zBooleanValue = ((Boolean) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, bfVar.M(zBN) | bfVar.N(kVar), new g8(zBN, kVar, (byte) 15)), bfVar, 0)).booleanValue();
                        Object objBV8 = bfVar.BV();
                        Object objF = objBV8;
                        if (objBV8 == bsVar) {
                            objF = b5.F(bfVar);
                        }
                        h0.jh jhVar2 = (h0.jh) objF;
                        i79.r rVar3 = (i79.r) bfVar.Q(i79.s.B);
                        if (zBooleanValue) {
                            bfVar.CD(494120066);
                            h9.j.H(rVar3, jhVar2, (p69.g) g51.r.C(bfVar, bfVar.L(rVar3), new i54.bn(rVar3, jhVar2, (byte) 22)), bfVar);
                            bfVar.Z(false);
                        } else {
                            bfVar.CD(494453533);
                            bfVar.Z(false);
                        }
                        d5 d5VarBN = b7.BN(bfVar);
                        h9.j.P(d5VarBN, jhVar2, (p69.j) g51.r.C(bfVar, bfVar.N(d5VarBN), new m(d5VarBN, jhVar2)), bfVar);
                        cs csVar = (cs) cqVar;
                        boolean zL7 = bfVar.L(csVar.B);
                        Object objBV9 = bfVar.BV();
                        if (zL7) {
                            ArrayList arrayListD = D(list);
                            bfVar.CQ(arrayListD);
                            obj = arrayListD;
                        } else {
                            obj = objBV9;
                            if (objBV9 == bsVar) {
                                ArrayList arrayListD2 = D(list);
                                bfVar.CQ(arrayListD2);
                                obj = arrayListD2;
                            }
                        }
                        List<cs> list2 = (List) obj;
                        if ((iGQ & 112) != 32) {
                            z8 = false;
                            if ((iGQ & 64) != 0 && bfVar.L(list)) {
                                z8 = true;
                            }
                        } else {
                            z8 = true;
                        }
                        Object objBV10 = bfVar.BV();
                        if (z8) {
                            hashSet = new HashSet();
                            it = list.iterator();
                            while (it.hasNext()) {
                                hashSet.add(new k32.cp(((i88.bn) it.next()).C.MB()));
                            }
                            bfVar.CQ(hashSet);
                            obj2 = hashSet;
                        } else {
                            obj2 = objBV10;
                            if (objBV10 == bsVar) {
                                hashSet = new HashSet();
                                it = list.iterator();
                                while (it.hasNext()) {
                                    hashSet.add(new k32.cp(((i88.bn) it.next()).C.MB()));
                                }
                                bfVar.CQ(hashSet);
                                obj2 = hashSet;
                            }
                        }
                        HashSet hashSet2 = (HashSet) obj2;
                        bfVar.CD(-953856381);
                        ArrayList arrayList = new ArrayList(b3.B5(list2, 10));
                        for (cs csVar2 : list2) {
                            bfVar.C8(301061657, new k32.cp(csVar2.B));
                            boolean z18 = !hashSet2.contains(new k32.cp(csVar2.B));
                            p69.g gVar3 = (p69.g) ((p70.m) g51.r.C(bfVar, bfVar.N(d5VarBN), new n(1, d5VarBN, null, "", "1ac82f1f332e", 0)));
                            int i100 = (57344 & iGQ) | 512;
                            boolean zL8 = bfVar.L(csVar2);
                            Object objBV11 = bfVar.BV();
                            Object obj10 = objBV11;
                            if (zL8 || objBV11 == bsVar) {
                                k26.b8 b8Var2 = new k26.b8(d03.b7.B("organizations/{organization}/files/{file}/contents", jhVar.C.F, csVar2.B));
                                bfVar.CQ(b8Var2);
                                obj10 = b8Var2;
                            }
                            String str4 = ((k26.b8) obj10).B;
                            c2 c2VarBW3 = h02.bn.BW(b0Var2, new Object[]{new k26.b8(str4), csVar2.C}, (p69.j) g51.r.C(bfVar, bfVar.L(b0Var2) | bfVar.L(str4) | bfVar.L(csVar2), new d6(b0Var2, str4, csVar2, (byte) 9)), bfVar, 0);
                            h36.c6 c6VarBV = h02.bn.BV(b0Var2, str4, csVar2.C, g7Var, gVar3, bfVar, (i100 >> 3) & 7168);
                            c1 c1Var3 = c6VarBV != null ? c6VarBV.CF : null;
                            g92.t lxVar3 = null;
                            if (c1Var3 != null && qVar != null) {
                                String str5 = csVar2.B;
                                String str6 = csVar2.C;
                                p51.k kVar3 = new p51.k(new k32.cp(str5), str6);
                                LinkedHashMap linkedHashMap3 = qVar.J;
                                if (linkedHashMap3.containsKey(kVar3)) {
                                    lxVar3 = (g92.t) linkedHashMap3.get(kVar3);
                                } else {
                                    hs hsVar = jg.C(str6) ? null : new hs(str5, str6);
                                    lxVar3 = hsVar != null ? new lx((m4) ((df) qVar.B.invoke()), hsVar, qVar.H, qVar.C, qVar.G) : null;
                                    linkedHashMap3.put(kVar3, lxVar3);
                                }
                            }
                            cc ccVar = new cc(str4, null, null, null, 14);
                            cc ccVarV = b96.b.V(csVar2);
                            String str7 = csVar2.C;
                            ct ctVar = new ct(ccVarV, str7, csVar2.B, c1Var3 != null, lxVar3, z18, b7.B9(ccVar, str7, csVar2.K), ccVar);
                            c1 c1VarBW = null;
                            if (c1Var3 != null) {
                                c1VarBW = b7.BW(c1Var3, c2VarBW3);
                            }
                            v vVar = new v(ctVar, c2VarBW3, c1VarBW);
                            bfVar.Z(false);
                            arrayList.add(vVar);
                        }
                        bfVar.Z(false);
                        boolean zL9 = bfVar.L(arrayList);
                        Object objBV12 = bfVar.BV();
                        if (zL9 || objBV12 == bsVar) {
                            bfVar.CQ(arrayList);
                            objBV12 = arrayList;
                        }
                        List list3 = (List) objBV12;
                        boolean zL10 = bfVar.L(list3);
                        Object objBV13 = bfVar.BV();
                        Object obj11 = objBV13;
                        if (zL10 || objBV13 == bsVar) {
                            ArrayList arrayList2 = new ArrayList(b3.B5(list3, 10));
                            Iterator it2 = list3.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((v) it2.next()).B);
                            }
                            bfVar.CQ(arrayList2);
                            obj11 = arrayList2;
                        }
                        List list4 = (List) obj11;
                        Iterator it3 = list2.iterator();
                        int i101 = 0;
                        while (true) {
                            if (!it3.hasNext()) {
                                i101 = -1;
                                break;
                            } else if (p70.q.H(((cs) it3.next()).B, csVar.B)) {
                                break;
                            } else {
                                i101++;
                            }
                        }
                        boolean z19 = !zBooleanValue;
                        p69.g gVar4 = (p69.g) g51.r.C(bfVar, false, new b6((byte) 16));
                        p69.b bVar6 = (p69.b) g51.r.C(bfVar, false, new i63.b1((byte) 19));
                        if (b4Var.B()) {
                            bfVar.CD(496328630);
                            gVar = (p69.g) g51.r.C(bfVar, bfVar.N(list3), new th(list3, (byte) 18));
                            bfVar.Z(false);
                        } else {
                            bfVar.CD(496372184);
                            bfVar.Z(false);
                            gVar = null;
                        }
                        if (list3 != null && list3.isEmpty()) {
                            z10 = false;
                            break;
                        }
                        Iterator it4 = list3.iterator();
                        do {
                            if (!it4.hasNext()) {
                                z10 = false;
                                break;
                            }
                            z10 = true;
                        } while (!((v) it4.next()).C.C);
                        boolean zL11 = bfVar.L(list3);
                        Object objBV14 = bfVar.BV();
                        if (zL11 || objBV14 == bsVar) {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it5 = list3.iterator();
                            while (it5.hasNext()) {
                                c1 c1Var4 = ((v) it5.next()).D;
                                if (c1Var4 != null) {
                                    arrayList3.add(c1Var4);
                                }
                            }
                            if (arrayList3.size() != list3.size()) {
                                arrayList3 = null;
                            }
                            objBV14 = arrayList3 != null ? new k(1, arrayList3, null, "", "be586f670039", 0) : null;
                            bfVar.CQ(objBV14);
                        }
                        h41.v.M(list4, i101, h4Var, z19, gVar4, bVar, bVar6, null, null, false, null, gVar, z10, jhVar2, (p69.g) ((p70.m) objBV14), bfVar, ((iGQ << 6) & 458752) | 1597824, 3072, 1920);
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                } else if (b44 == 1) {
                    bfVar.CD(496918157);
                    c84.cn cnVar2 = (c84.cn) cqVar;
                    boolean zL12 = bfVar.L(cnVar2);
                    Object objBV15 = bfVar.BV();
                    if (zL12 || objBV15 == bsVar) {
                        String strF = jhVar.F(cqVar);
                        objBV15 = strF != null ? new k26.b8(strF) : null;
                        bfVar.CQ(objBV15);
                    }
                    k26.b8 b8Var3 = (k26.b8) objBV15;
                    String str8 = b8Var3 != null ? b8Var3.B : null;
                    int i102 = iGQ >> 3;
                    h36.c6 c6VarBV2 = h02.bn.BV(b0Var2, str8, cnVar2.C, g7Var, gVar2, bfVar, i102 & 7168);
                    if (bfVar.Q(l07.j.B) != null) {
                        z11 = z13;
                    }
                    String str9 = cnVar2.C;
                    h29.bl blVar2 = str8 != null ? new h29.bl((Object) b0Var2, (Object) str8, (Object) str9, (byte) 24) : null;
                    c7 c5Var = c6VarBV2;
                    if (c6VarBV2 == null) {
                        c5Var = new c5(null);
                    }
                    g92.t lxVar4 = null;
                    if (c6VarBV2 != null && str8 != null && qVar != null) {
                        p51.k kVar4 = new p51.k(new k26.b8(str8), str9);
                        LinkedHashMap linkedHashMap4 = qVar.J;
                        if (!z11) {
                            if (linkedHashMap4.containsKey(kVar4)) {
                                lxVar4 = (g92.t) linkedHashMap4.get(kVar4);
                            } else {
                                lxVar4 = new lx((m4) ((df) qVar.B.invoke()), new hv(str8, str9), qVar.H, qVar.C, qVar.G);
                                linkedHashMap4.put(kVar4, lxVar4);
                            }
                        }
                    }
                    h36.b.N(cnVar2, h4Var, bVar, null, blVar2, c5Var, lxVar4, fVar, bfVar, (i102 & 896) | 48);
                    bfVar.Z(false);
                } else if (b44 == 2) {
                    bfVar.CD(498280359);
                    c84.cl clVar = (c84.cl) cqVar;
                    boolean zL13 = bfVar.L(clVar);
                    Object objBV16 = bfVar.BV();
                    if (zL13 || objBV16 == bsVar) {
                        String strF2 = jhVar.F(cqVar);
                        objBV16 = strF2 != null ? new k26.b8(strF2) : null;
                        bfVar.CQ(objBV16);
                    }
                    k26.b8 b8Var4 = (k26.b8) objBV16;
                    String str10 = b8Var4 != null ? b8Var4.B : null;
                    boolean zL14 = bfVar.L(clVar);
                    Object objBV17 = bfVar.BV();
                    Object obj12 = objBV17;
                    if (zL14 || objBV17 == bsVar) {
                        q41.p pVar4 = jj.B;
                        String str11 = clVar.B;
                        String str12 = clVar.C;
                        Long l = clVar.H;
                        String strHM = clVar.HM();
                        String str13 = clVar.G;
                        if (str13 == null) {
                            str13 = clVar.C;
                        }
                        k26.bb bbVar2 = new k26.bb(str11, str12, l, strHM, str13);
                        bfVar.CQ(bbVar2);
                        obj12 = bbVar2;
                    }
                    k26.bb bbVar3 = (k26.bb) obj12;
                    h36.c6 c6VarBV3 = h02.bn.BV(b0Var2, str10, clVar.C, g7Var, gVar2, bfVar, (iGQ >> 3) & 7168);
                    h9.b7 b7Var2 = l07.j.B;
                    boolean z20 = bfVar.Q(b7Var2) != null;
                    if ((bdVar4.B(bfVar.Q(b7Var2) != null, true, null).B && h36.b.B8(bbVar3)) || h36.b.BC(bbVar3, false, z20, 1)) {
                        z12 = z13;
                    }
                    byte b56 = 24;
                    f13.c2 c2Var = new f13.c2(fVar, bdVar4, preview, b1Var, bVar2, bkVarBF, (byte) 24);
                    c7 c5Var2 = c6VarBV3;
                    if (c6VarBV3 == null) {
                        c5Var2 = new c5(null);
                    }
                    h29.bl blVar3 = str10 != null ? new h29.bl(b0Var2, str10, clVar.C, b56) : null;
                    if (c6VarBV3 == null || qVar == null) {
                        bfVar.CD(500288353);
                        bfVar.Z(false);
                        bVar4 = null;
                    } else {
                        bfVar.CD(500359343);
                        bVar4 = (p69.b) g51.r.C(bfVar, bfVar.L(qVar) | bfVar.L(clVar) | bfVar.M(z12), new d9((Object) qVar, (Object) cqVar, z12, (byte) 27));
                        bfVar.Z(false);
                    }
                    h36.b.M(bbVar3, h4Var, q5.USER_FILES_API_FILE, bVar, w.CG, null, false, null, false, false, null, null, null, c2Var, c5Var2, blVar3, null, bVar4, null, bVar3, bfVar, (iGQ & 7168) | 25008, (iGQ << 9) & 1879048192, 335840);
                    bfVar.Z(false);
                } else {
                    if (b44 != 3) {
                        throw b5.W(-953923400, false, bfVar);
                    }
                    bfVar.CD(-953679227);
                    h36.b.X((d2) cqVar, h4Var, bVar, bfVar, ((iGQ >> 3) & 896) | 48);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i02.f(cpVar, list, preview, bVar, g7Var, bVar2, bVar3, i);
        }
    }

    public static final void C(l08.j jVar, List list, List list2, boolean z, boolean z8, g7 g7Var, p69.b bVar, String str, p69.g gVar, h9.m mVar, int i, int i24) {
        p69.b bVar2 = bVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(625047092);
        int iGS = g51.d.GS(bfVar, bVar2, i, i24, g51.d.HP(bfVar, g7Var, i, i24, g51.d.CC(bfVar, z8, i, g51.d.BV(bfVar, z, i, g51.d.HB(bfVar, list2, i, g51.d.H7(bfVar, list, i, g51.d.H4(bfVar, jVar, i, i)))))));
        int i39 = i24 & 128;
        int i100 = 12582912;
        if (i39 != 0) {
            iGS |= i100;
        } else if ((12582912 & i) == 0) {
            i100 = 4194304;
            if (bfVar.L(str != null ? new dn(str) : null)) {
                i100 = 8388608;
            }
            iGS |= i100;
        }
        int iGX = g51.d.GX(bfVar, gVar, i, iGS);
        if (g51.d.J7(bfVar, iGX)) {
            if ((i24 & 64) != 0) {
                bVar2 = (p69.b) g51.r.C(bfVar, false, new i63.b1((byte) 18));
            }
            if (i39 != 0) {
                str = null;
            }
            int i101 = iGX & 14;
            boolean z10 = true;
            if (i101 != 4 && ((iGX & 8) == 0 || !bfVar.N(jVar))) {
                z10 = false;
            }
            k26.b4.F(jVar, null, null, i9.k.G(-1423970742, new vq(list, list2, z, z8, (p69.b) g51.r.C(bfVar, z10, new i75.d(jVar, (byte) 11)), gVar, str, g7Var, bVar2), bfVar), bfVar, i101 | 3072, 6);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dh(jVar, list, list2, z, z8, g7Var, bVar2, str, gVar, i, i24);
        }
    }

    public static final ArrayList D(List list) {
        List<cp> listDD = p52.b2.DD(h05.k.CN(list), new i79.cq());
        ArrayList arrayList = new ArrayList();
        for (cp cpVar : listDD) {
            cn cnVar = cpVar instanceof cn ? (cn) cpVar : null;
            cq cqVar = cnVar != null ? cnVar.G : null;
            cs csVar = cqVar instanceof cs ? (cs) cqVar : null;
            if (csVar != null) {
                arrayList.add(csVar);
            }
        }
        return arrayList;
    }

    public static final bp F(bd bdVar, ProjectKnowledgePreviewDestination.Preview preview, b1 b1Var, p69.b bVar, bf bfVar) {
        return b7.BF(bdVar, new bg("project_knowledge", preview.B), preview, sm.UNSPECIFIED, (p69.b) g51.r.C(bfVar, false, new i63.b1((byte) 20)), (p69.g) g51.r.C(bfVar, bfVar.N(b1Var), new dd(b1Var, (byte) 19)), bVar, null, null, null, bfVar, 100690952, 1664);
    }

    public static final l08.j G(h9.m mVar) {
        ProjectKnowledgePreviewDestination.Dismissed dismissed = ProjectKnowledgePreviewDestination.Dismissed.INSTANCE;
        String strL = l01.b.L(b8.B(ProjectKnowledgePreviewDestination.class));
        bf bfVar = (bf) mVar;
        Object objBV = bfVar.BV();
        bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = i79.b5.CG;
            bfVar.CQ(objBV);
        }
        p69.b bVar = (p69.b) objBV;
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = new bf4(dismissed, (byte) 25);
            bfVar.CQ(objBV2);
        }
        l08.j jVarBK = k28.b.BK(strL, false, bVar, null, dismissed, (p69.b) objBV2, bfVar);
        i36.bj.V(jVarBK, null, bfVar, 0, 3);
        return jVarBK;
    }
}
