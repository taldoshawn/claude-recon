package com.anthropic.claude.app;

import d37.c9;
import d37.h2;
import d37.h8;
import d37.h9;
import d37.hk;
import d37.hm;
import d37.hn;
import d37.hp;
import d37.hr;
import d37.hs;
import d37.ht;
import d37.hw;
import d37.hz;
import e4.cj;
import e4.dc;
import e4.dn;
import f07.bv;
import g86.cl;
import g90.d2;
import h03.bw;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import k3.bd;
import k51.fj;
import k67.bc_;
import m3.cf;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static final void B(final d37.n nVar, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-199360087);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(nVar) : bfVar.N(nVar) ? 4 : 2) | i;
        }
        final byte b = 2;
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            final byte b44 = 0;
            if (nVar.D() == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: d37.hq
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            n nVar2 = nVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b56) {
                                case 0:
                                    com.anthropic.claude.app.w.B(nVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                case 1:
                                    com.anthropic.claude.app.w.B(nVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.app.w.B(nVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                hk hkVar = (hk) g17.b.C(hk.class, bfVar);
                if (hkVar.R.N() > 0) {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b56 = 1;
                    jVar = new p69.j() { // from class: d37.hq
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b510 = b56;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            n nVar2 = nVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b510) {
                                case 0:
                                    com.anthropic.claude.app.w.B(nVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                case 1:
                                    com.anthropic.claude.app.w.B(nVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.app.w.B(nVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    g29.d dVar = (g29.d) g17.b.C(g29.d.class, bfVar);
                    boolean Z = d5.t.Z(bfVar);
                    Object objBV = bfVar.BV();
                    bs bsVar = h9.l.B;
                    if (objBV == bsVar) {
                        objBV = h9.j.BH(Boolean.FALSE);
                        bfVar.CQ(objBV);
                    }
                    c6 c6Var = (c6) objBV;
                    Boolean boolValueOf = Boolean.valueOf(Z);
                    boolean zN = bfVar.N(dVar) | bfVar.N(hkVar) | bfVar.M(Z);
                    Object objBV2 = bfVar.BV();
                    if (zN || objBV2 == bsVar) {
                        objBV2 = new hw(dVar, hkVar, Z, c6Var);
                        bfVar.CQ(objBV2);
                    }
                    h9.j.L(bfVar, boolValueOf, (p69.j) objBV2);
                    if (((Boolean) c6Var.getValue()).booleanValue()) {
                        bfVar.CD(1688501679);
                        Object objBV3 = bfVar.BV();
                        if (objBV3 == bsVar) {
                            objBV3 = new d37.r(c6Var, (byte) 5);
                            bfVar.CQ(objBV3);
                        }
                        F((p69.b) objBV3, true, null, null, bfVar, 54, 12);
                    } else {
                        bfVar.CD(804011769);
                    }
                    bfVar.Z(false);
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            jVar = new p69.j() { // from class: d37.hq
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    n nVar2 = nVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b510) {
                        case 0:
                            com.anthropic.claude.app.w.B(nVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        case 1:
                            com.anthropic.claude.app.w.B(nVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            com.anthropic.claude.app.w.B(nVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0054  */
    public static final void C(int i, h9.m mVar, List list, p69.b bVar, p69.g gVar) {
        Object next;
        boolean z;
        Object next2;
        bf bfVar = (bf) mVar;
        bfVar.CG(936280694);
        int iGB = g51.d.GB(bfVar, gVar, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, list, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            Iterator it = list.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (!p70.q.H(((h2) next).B39(), "close"));
            h2 h2Var = (h2) next;
            if ((iGB & 14) != 4) {
                z = false;
                if ((iGB & 8) != 0 && bfVar.L(list)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            Object obj = objBV;
            if (z || objBV == bsVar) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((h2) obj2).B39() == null) {
                        arrayList.add(obj2);
                    }
                }
                bfVar.CQ(arrayList);
                obj = arrayList;
            }
            List list2 = (List) obj;
            h2 h2Var2 = h2Var;
            if (h2Var == null) {
                Iterator it2 = list.iterator();
                do {
                    next2 = null;
                    if (!it2.hasNext()) {
                        break;
                    } else {
                        next2 = it2.next();
                    }
                } while (!p70.q.H(((h2) next2).B39(), "back"));
                h2Var2 = (h2) next2;
            }
            if (h2Var2 != null) {
                bfVar.CD(2117596501);
                bv.B("rippling-garden-close", (p69.b) g51.r.C(bfVar, g51.r.D(iGB, 256) | bfVar.L(h2Var2), new hm(gVar, h2Var2, (byte) 0)), bfVar, 6);
            } else {
                bfVar.CD(1221042636);
            }
            bfVar.Z(false);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.q.B8(dn.K(dn.H(sVar, 1.0f), 64.0f), 12.0f, 0.0f, 2), dc.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.JZ, bfVar, 54));
            g98.c cVar = g98.d.F;
            cl.L(cVar.Q, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b4, bfVar), f07.t.CF(bfVar), bVar, null, false, bfVar, (iGB << 6) & 7168, 48);
            e4.q.F(new cj(1.0f, true), bfVar);
            boolean zL = bfVar.L(list2);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            c6 c6Var = (c6) objBV2;
            fj fjVarBD = k51.b4.BD(bfVar);
            g51.h.B(bfVar, fjVarBD.C(((Boolean) c6Var.getValue()).booleanValue(), bfVar, 0), e4.z.D(j6.c.CF, false));
            cl.L(cVar.DL, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412bf, bfVar), !list2.isEmpty(), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var) | bfVar.N(list2), new hn(list2, c6Var, (byte) 0)), null, false, bfVar, 0, 48);
            bw.B(((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new c9(c6Var, (byte) 4)), new b63.k(list2, gVar, (byte) 4), null, 0L, null, null, fjVarBD, null, 0.0f, false, false, false, d2.B9(sVar, true, (p69.g) g51.r.B(bfVar, new d2.w((byte) 9))), null, bfVar, 0, 0, 114552);
            bfVar.Z(true);
            if (h2Var != null) {
                bfVar.CD(222497216);
                cl.L(cVar.LB, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b6, bfVar), true, (p69.b) g51.r.C(bfVar, g51.r.D(iGB, 256) | bfVar.L(h2Var), new hm(gVar, h2Var, (byte) 1)), null, false, bfVar, 384, 48);
            } else {
                bfVar.CD(-1692392120);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hp(list, bVar, gVar, i);
        }
    }

    public static final void D(final k3.b1 b1Var, final bd bdVar, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1291997740);
        int iH7 = g51.d.H7(bfVar, bdVar, i, g51.d.F(bfVar, b1Var, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            j6.w wVarF = dn.F(j6.s.CF, 1.0f);
            final byte b = 0;
            if (b1Var != null) {
                j6.w wVarK = d5.t.K(wVarF, b1Var.B, k3.k.C);
                if (bdVar == null) {
                    bfVar.CD(-364274592);
                    e4.q.F(wVarK, bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-364273947);
                    d5.t.H(bdVar, null, wVarK, null, m1.b0.CG, null, bfVar, ((iH7 >> 3) & 14) | 24624, 232);
                    bfVar.Z(false);
                }
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: d37.hv
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            k3.bd bdVar2 = bdVar;
                            k3.b1 b1Var2 = b1Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b44) {
                                case 0:
                                    com.anthropic.claude.app.w.D(b1Var2, bdVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.app.w.D(b1Var2, bdVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d37.hv
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    k3.bd bdVar2 = bdVar;
                    k3.b1 b1Var2 = b1Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.app.w.D(b1Var2, bdVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            com.anthropic.claude.app.w.D(b1Var2, bdVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void F(p69.b bVar, boolean z, d37.n nVar, hk hkVar, h9.m mVar, int i, int i24) {
        boolean zBQ;
        p69.j jVarB8;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1424817204);
        int iHG = g51.d.HG(bfVar, hkVar, i, i24, g51.d.HC(bfVar, nVar, i, i24, g51.d.B6(bfVar, z, i, i24, g51.d.G5(bfVar, bVar, i, i))));
        if (g51.d.JC(bfVar, iHG)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 2) != 0) {
                    z = false;
                }
                nVar = (d37.n) g17.b.C(d37.n.class, bfVar);
                hkVar = (hk) g17.b.C(hk.class, bfVar);
            } else {
                bfVar.C4();
            }
            int i39 = iHG & (-8065);
            bfVar.B0();
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            hk hkVar2 = hkVar;
            if (objBV == bsVar) {
                objBV = new h9(hkVar2, !z);
                bfVar.CQ(objBV);
            }
            h8 h8VarB = ((h9) objBV).B();
            boolean Z = d5.t.Z(bfVar);
            byte b = 2;
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(h8VarB) | bfVar.M(Z), new b72.g(h8VarB, Z, (byte) 2)), bfVar);
            String strD = nVar.D();
            byte b44 = 0;
            if (strD == null || z) {
                bfVar.CD(433043902);
                bfVar.Z(false);
                zBQ = false;
            } else {
                bfVar.CD(845253111);
                zBQ = bc_.BQ(480.0f, bfVar);
                bfVar.Z(false);
            }
            if (zBQ) {
                bfVar.CD(845255519);
                b06.l.F(bfVar, 0);
            } else {
                bfVar.CD(433135574);
            }
            bfVar.Z(false);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h0.ct.B0(bfVar);
            }
            cf cfVar = (cf) objBV2;
            if (z) {
                bfVar.CD(433247793);
                bfVar.Z(false);
                jVarB8 = null;
            } else {
                bfVar.CD(845260153);
                jVarB8 = b4.b.B8((p69.g) g51.r.C(bfVar, bfVar.N(cfVar), new hr(cfVar, b44)), bfVar);
                bfVar.Z(false);
            }
            String str = hkVar2.L;
            p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.N(h8VarB), new b63.b(h8VarB, (byte) 19));
            boolean zN = bfVar.N(h8VarB) | bfVar.L(jVarB8);
            Object objBV3 = bfVar.BV();
            if (zN || objBV3 == bsVar) {
                objBV3 = new hz(h8VarB, jVarB8, (byte) 0);
                bfVar.CQ(objBV3);
            }
            p69.g gVar2 = (p69.g) objBV3;
            i9.d dVarG = i9.k.G(784720430, new c27.b2(cfVar, h8VarB, bVar, b), bfVar);
            p69.b bVar2 = (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(h8VarB), new b70.b4(h8VarB, (byte) 6)));
            i9.d dVarG2 = i9.k.G(880342086, new hs(Z, hkVar2, (byte) 0), bfVar);
            h43.bv bvVarC = h8VarB.C();
            if (!nVar.C()) {
                bvVarC = null;
            }
            h45.b3.M(strD, str, gVar, bVar, gVar2, dVarG, bVar2, true, true, dVarG2, bvVarC, z, null, null, null, null, null, bfVar, ((i39 << 9) & 7168) | 918749184, (i39 & 112) | 8, 126976);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ht((Object) bVar, z, (Object) nVar, (Object) hkVar, i, i24, (byte) 0);
        }
    }

    public static final List G(String str) {
        Object lVar;
        try {
            lVar = (List) h47.d.BJ(q18.h.B).B(new q13.g(c00.h.B2(), (byte) 0), str);
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        if (lVar instanceof p51.l) {
            lVar = p52.b9.CF;
        }
        ArrayList arrayList = new ArrayList();
        for (h2 h2Var : (Iterable) lVar) {
            String strBH = k33.b1.BH(h2Var.getTitle());
            h2 h2VarB38 = strBH != null ? h2.B38(h2Var, bc_.BM(strBH, 40)) : null;
            if (h2VarB38 != null) {
                arrayList.add(h2VarB38);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((h2) obj).getId())) {
                arrayList2.add(obj);
            }
        }
        return p52.b2.DJ(arrayList2, 8);
    }
}
