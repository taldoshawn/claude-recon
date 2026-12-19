package d37;

import com.anthropic.router.model.Destination;
import d54.bc6;
import d54.qc;
import d98.b50;
import d98.c30;
import d98.c40;
import d98.d03;
import d98.d05;
import d98.d06;
import d98.d07;
import d98.mm;
import d98.ms;
import d98.zt;
import f15.nh;
import f16.lk;
import f16.p6;
import f44.r3;
import f88.p1;
import f88.p2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import k56.q5;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hs implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ hs(List list, boolean z) {
        this.CF = (byte) 27;
        this.CH = list;
        this.CG = z;
    }

    private final Object B(Object obj, Object obj2) {
        List list = (List) this.CH;
        h9.m mVar = (h9.m) obj;
        if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                i70.v.B(e4.q.BB(j6.s.CF, 0.0f, 0.0f, 0.0f, 4.0f, 7), this.CG, (String) it.next(), mVar, 0);
            }
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object C(Object obj, Object obj2) {
        i74.r rVar = (i74.r) this.CH;
        h9.m mVar = (h9.m) obj;
        if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
            ((h9.bf) mVar).C4();
        } else if (this.CG) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-1207575517);
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(-1207806157);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar2, h11.b1.N(sVar, bfVar2), e4.b5.B(e4.q.D, j6.c.K1, bfVar2, 0));
            h01.bq.X(rVar, bfVar2, 0);
            WeakHashMap weakHashMap = e4.f4.B4;
            e4.q.F(e4.h.Q(sVar, e4.cx.F(bfVar2).R), bfVar2);
            bfVar2.Z(true);
            bfVar2.Z(false);
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:192:0x0532  */
    /* JADX WARN: Code duplicated, block: B:257:0x067f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d6 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:26:0x00c7, B:33:0x00d6, B:35:0x00e0, B:37:0x00e9, B:38:0x00ed, B:40:0x00f3, B:42:0x0101, B:44:0x0104, B:45:0x0107), top: B:419:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e0 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:26:0x00c7, B:33:0x00d6, B:35:0x00e0, B:37:0x00e9, B:38:0x00ed, B:40:0x00f3, B:42:0x0101, B:44:0x0104, B:45:0x0107), top: B:419:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:26:0x00c7, B:33:0x00d6, B:35:0x00e0, B:37:0x00e9, B:38:0x00ed, B:40:0x00f3, B:42:0x0101, B:44:0x0104, B:45:0x0107), top: B:419:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f3 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:26:0x00c7, B:33:0x00d6, B:35:0x00e0, B:37:0x00e9, B:38:0x00ed, B:40:0x00f3, B:42:0x0101, B:44:0x0104, B:45:0x0107), top: B:419:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:422:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x00ed A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x010a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        float fJ;
        boolean z;
        long jBQ;
        int size;
        boolean z8;
        h03.bg bgVar;
        h03.bg bgVar2;
        h03.bg bgVar3;
        h9.bf bfVar;
        Object objD;
        boolean z10;
        Set setN;
        Iterator it;
        byte b = this.CF;
        j6.w wVarB = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        boolean zP0 = this.CG;
        Object obj3 = this.CH;
        Object obj4 = null;
        int iP = 0;
        byte b44 = 2;
        int i = 0;
        switch (b) {
            case 0:
                hk hkVar = (hk) obj3;
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    h9.bf bfVar2 = (h9.bf) mVar;
                    h9.j.L(bfVar2, Boolean.valueOf(zP0), (p69.j) g51.r.C(bfVar2, bfVar2.N(hkVar) | bfVar2.M(zP0), new j0((Object) hkVar, zP0, (byte) (false ? 1 : 0))));
                    com.anthropic.claude.app.w.D((k3.b1) hkVar.S.getValue(), (k3.bd) hkVar.T.getValue(), bfVar2, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                k51.d0 d0Var = (k51.d0) obj3;
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    h9.bf bfVar3 = (h9.bf) mVar2;
                    h9.j.L(bfVar3, b2Var, (p69.j) g51.r.C(bfVar3, bfVar3.M(zP0) | bfVar3.L(d0Var), new qc(zP0, d0Var, false ? 1 : 0)));
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 2:
                bc6 bc6Var = (bc6) obj3;
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    e4.df dfVarB = e4.dc.B(e4.q.B, j6.c.JZ, mVar3, 48);
                    j6.s sVar = j6.s.CF;
                    g51.h.B(mVar3, sVar, dfVarB);
                    String str = bc6Var.B;
                    boolean z11 = bc6Var.D;
                    h9.bf bfVar4 = (h9.bf) mVar3;
                    if (((Boolean) bfVar4.Q(j93.cq.B)).booleanValue()) {
                        bfVar4.CD(-303513671);
                        fJ = k67.bc_.J(28, bfVar4);
                    } else {
                        bfVar4.CD(-303512558);
                        fJ = ((o6.h) p76.v.P(new o6.h(k67.bc_.J(44, bfVar4)), new o6.h(44.0f), new o6.h(48.0f))).CF;
                    }
                    bfVar4.Z(false);
                    f07.bs.S(str, z11, null, n1.x.B(sVar, (p69.g) g51.r.C(mVar3, false, new d50.v((byte) 19))), fJ, null, bc6Var.F, null, null, mVar3, 384, 0, 1952);
                    if (!zP0 || p79.x.CG(bc6Var.C, '@')) {
                        bfVar4.CD(-835435132);
                    } else {
                        bfVar4.CD(-835604268);
                        String str2 = bc6Var.C;
                        j6.w wVarB2 = n1.x.B(e4.q.BB(sVar, 8.0f, 0.0f, 12.0f, 0.0f, 10), (p69.g) g51.r.C(mVar3, false, new d50.v((byte) 19)));
                        j93.b3 b3Var = j93.b4.B;
                        h0.kt.C(str2, wVarB2, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, j93.b4.D(mVar3).W.B.N, mVar3, 0, 24960, 110588);
                    }
                    bfVar4.Z(false);
                    bfVar4.Z(true);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 3:
                k58.bb bbVar = (k58.bb) obj3;
                p69.b bVar = (p69.b) obj2;
                l04.bb bbVarM = ((l04.cp) obj).M();
                if (zP0 || bbVarM == null || !l04.bf.C(bbVarM.B, bbVar.C)) {
                    z = false;
                } else {
                    Iterable iterable = (Iterable) bVar.invoke();
                    z = true;
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            if (((Destination) it2.next()) != bbVarM.C) {
                                z = false;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 4:
                j93.b7 b7Var = (j93.b7) obj3;
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    h9.bf bfVar5 = (h9.bf) mVar4;
                    if (zP0) {
                        bfVar5.CD(1500597095);
                        h01.d.B(0, 2, bfVar5, null, b7Var.K);
                    } else {
                        bfVar5.CD(1500598361);
                        f08.b.K(0, 7, 0L, bfVar5, null);
                    }
                    bfVar5.Z(false);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
            case 5:
                d79.c3 c3Var = (d79.c3) obj3;
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    d73.l.V(c3Var.B, zP0, mVar5, 0);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 6:
                mm mmVar = (mm) obj3;
                ms.M(mmVar, (f88.k2) obj, (Set) obj2);
                if (zP0) {
                    b50 b50Var = mmVar.NH;
                    if (!b50Var.BC && b50Var.BP == null) {
                        c30 c30VarXW = mmVar.XW(null);
                        mmVar.Z3 = c30VarXW;
                        e92.hh hhVarTJ = mmVar.TJ();
                        if ((hhVarTJ != null ? hhVarTJ.B38() : null) == f88.kx.CG) {
                            mmVar.XV.setValue(Boolean.TRUE);
                        }
                        mmVar.XT(c30VarXW);
                    }
                }
                return b2Var;
            case 7:
                e33.p pVar = (e33.p) obj3;
                h9.m mVar6 = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar6 = (h9.bf) mVar6;
                if (bfVar6.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    e4.j jVar = e4.q.D;
                    j6.k kVar = j6.c.K1;
                    g51.h.B(bfVar6, wVarB, e4.b5.B(jVar, kVar, bfVar6, 0));
                    f07.x.F(pVar.H, null, 1, 0.0f, 6.0f, 2.0f, j6.c.JZ, null, kVar, null, false, null, null, i9.k.G(396269776, new c40((Object) pVar, (byte) 18), bfVar6), bfVar6, 102457728, 3072, 7818);
                    String str3 = pVar.J;
                    if (str3 == null) {
                        bfVar6.CD(1536225349);
                        bfVar6.Z(false);
                    } else {
                        bfVar6.CD(1536225350);
                        if (zP0) {
                            bfVar6.CD(664515397);
                            j93.b3 b3Var2 = j93.b4.B;
                            jBQ = j93.b4.B(bfVar6).CZ;
                        } else {
                            p51.f fVar = j93.bm.B;
                            bfVar6.CD(664519035);
                            j93.b3 b3Var3 = j93.b4.B;
                            jBQ = j93.b4.B(bfVar6).B.BQ();
                        }
                        bfVar6.Z(false);
                        h0.kt.C(k67.bc_.BK(str3, pVar.K), null, jBQ, null, 0L, null, null, 0L, null, null, 0L, 2, false, pVar.K, 0, null, j93.b4.D(bfVar6).W.B.R, bfVar6, 0, 384, 110586);
                        bfVar6.Z(false);
                    }
                    bfVar6.Z(true);
                } else {
                    bfVar6.C4();
                }
                return b2Var;
            case 8:
                zt ztVar = (zt) obj3;
                d07 d07Var = (d07) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                byte b56 = 0;
                if (!(d07Var instanceof d05)) {
                    b56 = 1;
                    if (!(d07Var instanceof d03)) {
                        b56 = -2;
                        if (d07Var instanceof d06) {
                            b56 = 2;
                        }
                    }
                }
                if (b56 == -1) {
                    o80.k.X();
                    return null;
                }
                if (b56 == 0) {
                    d05 d05Var = (d05) d07Var;
                    if (!d05Var.BF) {
                        iP = (d05Var.BG != null || (zP0 && d05Var.D())) ? 3 : e92.h.P(d05Var.J, iIntValue2) + 2 + (d05Var.C() > 0 ? 3 : 0);
                    }
                } else if (b56 != 1) {
                    iP = e92.h.P(((d06) d07Var).D, iIntValue2) + 2;
                } else {
                    d03 d03Var = (d03) d07Var;
                    if (!d03Var.C()) {
                        ArrayList arrayListC = zt.C(ztVar, d03Var.J, d03Var.BF, false);
                        int size2 = arrayListC.size();
                        int i24 = 0;
                        int i39 = 0;
                        while (i24 < size2) {
                            Object obj5 = arrayListC.get(i24);
                            i24++;
                            e55.bb bbVar2 = (e55.bb) obj5;
                            byte b78 = -1;
                            if (bbVar2 != null) {
                                b78 = 0;
                                if (!(bbVar2 instanceof e55.b8)) {
                                    b78 = -2;
                                    if (bbVar2 instanceof e55.b9) {
                                        b78 = 1;
                                    }
                                }
                            }
                            if (b78 == -1) {
                                o80.k.X();
                                return null;
                            }
                            int iP2 = 3;
                            if (b78 != 0) {
                                e65.c5 c5Var = ((e55.b9) bbVar2).B;
                                if (c5Var == null) {
                                    o80.k.X();
                                    return null;
                                }
                                if (c5Var instanceof e65.c0) {
                                    iP2 = e92.h.P(((e65.c0) c5Var).CF, iIntValue2);
                                } else if ((c5Var instanceof e65.bj) || (c5Var instanceof e65.c4)) {
                                    iP2 = 0;
                                } else {
                                    if (c5Var instanceof e65.c3) {
                                        size = ((e65.c3) c5Var).JX.size();
                                    } else if (c5Var instanceof e65.bg) {
                                        size = ((e65.bg) c5Var).C.size();
                                    } else if (c5Var instanceof e65.c2) {
                                        iP2 = e92.h.P(((e65.c2) c5Var).JX, iIntValue2) + 3;
                                    } else if (c5Var instanceof e65.bn) {
                                        j99.d dVar = ((e65.bn) c5Var).K3;
                                        if (dVar instanceof j99.c) {
                                            continue;
                                        } else {
                                            if (!p70.q.H(dVar, j99.b.CH)) {
                                                o80.k.X();
                                                return null;
                                            }
                                            iP2 = 0;
                                        }
                                    } else if (c5Var instanceof e65.bx) {
                                        e65.bx bxVar = (e65.bx) c5Var;
                                        Set setB38 = bxVar.D.B38();
                                        Iterator it3 = bxVar.D.D.iterator();
                                        int i100 = 0;
                                        while (it3.hasNext()) {
                                            ArrayList arrayList = ((p2) it3.next()).K0;
                                            int i101 = 0;
                                            if (!arrayList.isEmpty()) {
                                                int size3 = arrayList.size();
                                                int i102 = 0;
                                                while (i102 < size3) {
                                                    Object obj6 = arrayList.get(i102);
                                                    i102++;
                                                    if (!setB38.contains(Integer.valueOf(((p1) obj6).B)) && (i101 = i101 + 1) < 0) {
                                                        p52.v.B2();
                                                        throw null;
                                                    }
                                                }
                                            }
                                            i100 += i101;
                                        }
                                        iP2 = (i100 * 2) + 3;
                                    } else if ((c5Var instanceof e65.c1) || (c5Var instanceof e65.br) || (c5Var instanceof e65.bm)) {
                                        iP2 = 0;
                                    }
                                    iP2 = size * 3;
                                }
                            }
                            i39 += iP2;
                        }
                        int i103 = i39 + 2;
                        List list = d03Var.S;
                        int i104 = 3;
                        if ((list == null || list.isEmpty()) && d03Var.T.isEmpty()) {
                            i104 = 0;
                        }
                        iP = i103 + i104;
                    }
                }
                return Integer.valueOf(iP);
            case 9:
                g86.b8 b8Var = (g86.b8) obj3;
                h9.m mVar7 = (h9.m) obj;
                if (g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    f13.br.H(zP0, i9.k.G(-531741868, new e58.cr(b8Var, (byte) 20), mVar7), mVar7, 48);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var;
            case 10:
                nh nhVar = (nh) obj3;
                h9.m mVar8 = (h9.m) obj;
                if (g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    nhVar.B.F(zP0 ? r3.CH : r3.CF, nhVar.D, mVar8, 0);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var;
            case 11:
                com.anthropic.claude.code.remote.state.c cVar = (com.anthropic.claude.code.remote.state.c) obj3;
                ((Integer) obj2).getClass();
                h9.bf bfVar7 = (h9.bf) ((h9.m) obj);
                bfVar7.CD(-852270689);
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412ab, bfVar7);
                i74.c cVarB = cVar.B();
                if (cVarB != null) {
                    zP0 = cVarB.B.P0();
                }
                if (!zP0 && !p79.x.D1(cVar.H.G().CH)) {
                    strS = null;
                }
                bfVar7.Z(false);
                return strS;
            case 12:
                h9.c6 c6Var = (h9.c6) obj3;
                ((Integer) obj2).getClass();
                h9.bf bfVar8 = (h9.bf) ((h9.m) obj);
                bfVar8.CD(-754668277);
                String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403d6, bfVar8);
                if (!zP0) {
                    strS2 = null;
                }
                List listS = p52.v.S(new g82.l(g98.d.F.K5, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403d3, bfVar8), (j6.w) null, false, false, strS2, false, 0, (String) null, (String) null, (String) null, (p69.j) null, (Object) null, (p69.k) null, (p69.b) g51.r.C(bfVar8, bfVar8.L(c6Var), new f19.c1(c6Var, (byte) 0)), 32732));
                bfVar8.Z(false);
                return listS;
            case 13:
                p6 p6Var = (p6) obj3;
                ((Integer) obj2).intValue();
                h9.bf bfVar9 = (h9.bf) ((h9.m) obj);
                bfVar9.CD(-866550408);
                if (zP0) {
                    z8 = p6Var.WN() != null;
                }
                bfVar9.Z(false);
                return Boolean.valueOf(z8);
            case 14:
                e71.cb cbVar = (e71.cb) obj3;
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    h9.bf bfVar10 = (h9.bf) mVar9;
                    if (zP0) {
                        bfVar10.CD(1136637427);
                    } else {
                        bfVar10.CD(-378976428);
                        cbVar.invoke(bfVar10, 0);
                    }
                    bfVar10.Z(false);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                f31.hn hnVar = (f31.hn) obj3;
                h9.m mVar10 = (h9.m) obj;
                if (g51.d.J9(mVar10, ((Integer) obj2).intValue())) {
                    f31.k4.G(hnVar, zP0, mVar10, 0);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                f36.gf gfVar = (f36.gf) obj3;
                ((Integer) obj2).getClass();
                h9.bf bfVar11 = (h9.bf) ((h9.m) obj);
                bfVar11.CD(875348038);
                lk lkVar = gfVar.B;
                lk lkVar2 = gfVar.C;
                if (zP0) {
                    lkVar2 = null;
                }
                p69.b bVar2 = gfVar.D;
                List listBB = h02.r.BB(bfVar11);
                q5 q5VarC = k56.jf.C(bfVar11);
                boolean zIsEmpty = listBB.isEmpty();
                List listD0 = listBB;
                if (!zIsEmpty) {
                    listD0 = p52.b2.D0(listBB, new h03.bh(null, 0L, false, 15));
                }
                if (q5VarC == null) {
                    bfVar11.CD(4037369);
                    bfVar11.Z(false);
                    bgVar = null;
                } else {
                    bfVar11.CD(4037370);
                    bgVar = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412cb, bfVar11), g98.d.F.D6, false, null, false, "selected words", null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar11, bfVar11.N(q5VarC), new d98.fp(q5VarC, (byte) 1)), 4194268);
                    bfVar11.Z(false);
                }
                h03.bh bhVar = q5VarC != null ? new h03.bh(null, 0L, false, 15) : null;
                String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140bc3, bfVar11);
                g98.c cVar2 = g98.d.F;
                h03.bg bgVar4 = new h03.bg(strS3, cVar2.D6, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, lkVar, 4194300);
                if (lkVar2 == null) {
                    bfVar11.CD(4362838);
                    bfVar11.Z(false);
                    bgVar2 = null;
                } else {
                    bfVar11.CD(4362839);
                    bgVar2 = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140bc9, bfVar11), cVar2.JD, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, lkVar2, 4194300);
                    bfVar11.Z(false);
                }
                if (bVar2 == null) {
                    bfVar11.CD(4507391);
                    bfVar11.Z(false);
                    bgVar3 = null;
                } else {
                    bfVar11.CD(4507392);
                    bgVar3 = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140d95, bfVar11), cVar2.X, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, bVar2, 4194300);
                    bfVar11.Z(false);
                }
                ArrayList arrayListCZ = p52.b2.CZ(listD0, p52.t.C0(new h03.bn[]{bgVar, bhVar, bgVar4, bgVar2, bgVar3}));
                bfVar11.Z(false);
                return arrayListCZ;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                f44.jg jgVar = (f44.jg) obj3;
                h9.m mVar11 = (h9.m) obj;
                if (g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    for (Object obj7 : jgVar.JZ) {
                        i++;
                        if (iP < 0) {
                            p52.v.B3();
                            throw null;
                        }
                        f44.jn jnVar = (f44.jn) obj7;
                        if (iP <= 0 || zP0) {
                            bfVar = (h9.bf) mVar11;
                            bfVar.CD(698173718);
                        } else {
                            bfVar = (h9.bf) mVar11;
                            bfVar.CD(-808764213);
                            j93.b3 b3Var4 = j93.b4.B;
                            f07.x.B(1.0f, 384, 2, j93.b4.B(bfVar).DG, bfVar, null);
                        }
                        bfVar.Z(false);
                        f44.fp.J(jnVar, mVar11, 0);
                        iP = i;
                    }
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                f44.jc jcVar = (f44.jc) obj3;
                h9.m mVar12 = (h9.m) obj;
                if (g51.d.J9(mVar12, ((Integer) obj2).intValue())) {
                    h9.bf bfVar12 = (h9.bf) mVar12;
                    if (jcVar.K1) {
                        bfVar12.CD(-1512742848);
                        f44.fp.BF(jcVar.JX, zP0, bfVar12, 0);
                    } else {
                        bfVar12.CD(349662903);
                    }
                    bfVar12.Z(false);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                k41.c cVar3 = (k41.c) obj3;
                ((Integer) obj2).getClass();
                h9.bf bfVar13 = (h9.bf) ((h9.m) obj);
                bfVar13.CD(1328031894);
                k41.c cVar4 = k41.c.J;
                g82.dw dwVarH = g82.bl.H(cVar3, bfVar13);
                p69.b bVar3 = cVar3.D;
                if (dwVarH.equals(g82.dt.CH)) {
                    bfVar13.CD(57647933);
                    bfVar13.Z(false);
                    objD = null;
                } else {
                    int i105 = 3;
                    if (dwVarH instanceof g82.dv) {
                        bfVar13.CD(1387334132);
                        objD = new g82.m(i105, obj4, i9.k.G(-540240064, new g78.d((g82.dv) dwVarH, (byte) 5), bfVar13));
                        bfVar13.Z(false);
                    } else if (dwVarH.equals(g82.ds.CH)) {
                        bfVar13.CD(57767625);
                        if (zP0) {
                            bfVar13.CD(57827362);
                        } else {
                            bfVar13.CD(1387337480);
                            g82.bl.C(cVar3.C, bfVar13, 0);
                        }
                        bfVar13.Z(false);
                        objD = new g82.l(g98.d.F.SQ, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412c2, bfVar13), (j6.w) null, false, false, (String) null, false, 0, (String) null, (String) null, (String) null, (p69.j) null, (Object) null, (p69.k) null, cVar3.F, 32764);
                        bfVar13.Z(false);
                    } else if (dwVarH.equals(g82.dq.CH)) {
                        bfVar13.CD(1387343449);
                        objD = f89.t.BX(bVar3, i9.k.G(-1565551533, new f25.bl(cVar3, b44), bfVar13));
                        bfVar13.Z(false);
                    } else {
                        if (!(dwVarH instanceof g82.dr)) {
                            throw b5.W(1387331415, false, bfVar13);
                        }
                        bfVar13.CD(1387346262);
                        p69.b bVar4 = ((g82.dr) dwVarH).B;
                        if (bVar4 != null) {
                            bVar3 = bVar4;
                        }
                        objD = g82.q.D(null, null, bVar3, bfVar13, 3);
                        bfVar13.Z(false);
                    }
                }
                List listV = p52.v.V(objD);
                bfVar13.Z(false);
                return listV;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                k6.h hVar = (k6.h) obj;
                h0.hw hwVar = h0.hw.B;
                k6.h.CR(hVar, ((h0.hp) obj3).B(zP0, true), hVar.D9(4.0f) / 2.0f, ((k2.d) obj2).B, 0.0f, null, 0, 120);
                return b2Var;
            case 21:
                h01.j jVar2 = (h01.j) obj3;
                h9.m mVar13 = (h9.m) obj;
                if (g51.d.J9(mVar13, ((Integer) obj2).intValue())) {
                    h01.p.G(jVar2, null, this.CG, null, mVar13, 0, 10);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g98.l lVar = (g98.l) obj3;
                h9.m mVar14 = (h9.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                h9.bf bfVar14 = (h9.bf) mVar14;
                if (bfVar14.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    e4.df dfVarB2 = e4.dc.B(e4.q.B, j6.c.JZ, bfVar14, 48);
                    j6.s sVar2 = j6.s.CF;
                    g51.h.B(bfVar14, sVar2, dfVarB2);
                    if (zP0) {
                        bfVar14.CD(-1126138458);
                        g98.j.D(g98.d.F.JB, null, e4.q.BB(sVar2, 12.0f, 0.0f, 0.0f, 0.0f, 14), lVar, 0L, bfVar14, 432, 16);
                        bfVar14.Z(false);
                    } else {
                        bfVar14.CD(-550301085);
                        bfVar14.Z(false);
                    }
                    h0.ct.B4(bfVar14, -550258182, false, true);
                } else {
                    bfVar14.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                h23.cs csVar = (h23.cs) obj3;
                h9.m mVar15 = (h9.m) obj;
                if (g51.d.J9(mVar15, ((Integer) obj2).intValue())) {
                    csVar.B(zP0, false, mVar15, 48);
                } else {
                    ((h9.bf) mVar15).C4();
                }
                return b2Var;
            case 24:
                h9.dq dqVar = (h9.dq) obj3;
                h9.m mVar16 = (h9.m) obj;
                if (g51.d.J9(mVar16, ((Integer) obj2).intValue())) {
                    g98.c cVar5 = g98.d.F;
                    g98.d dVar2 = zP0 ? cVar5.HK : cVar5.HR;
                    h14.g1 g1Var = h14.g1.B;
                    g98.j.D(dVar2, null, e4.dn.W(wVarB, h14.g1.J(mVar16)), null, ((k3.b1) dqVar.getValue()).B, mVar16, 48, 8);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return b2Var;
            case 25:
                h48.fq fqVar = (h48.fq) obj3;
                h9.m mVar17 = (h9.m) obj;
                if (g51.d.J9(mVar17, ((Integer) obj2).intValue())) {
                    g98.c cVar6 = g98.d.F;
                    g98.d dVar3 = zP0 ? cVar6.BM : cVar6.BR;
                    j6.w wVarB5 = e4.q.B5(wVarB, fqVar.CK);
                    j93.b3 b3Var5 = j93.b4.B;
                    g98.j.D(dVar3, null, wVarB5, g98.l.CH, j93.b4.B(mVar17).B.BQ(), mVar17, 3120, 0);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return b2Var;
            case 26:
                g74.n nVar = (g74.n) obj3;
                g74.b1 b1Var = (g74.b1) obj2;
                if (((h70.b2) obj).K1 != null) {
                    j4.l lVarB = j4.k.B();
                    p69.g gVarG = lVarB != null ? lVarB.G() : null;
                    j4.l lVarC = j4.k.C(lVarB);
                    boolean z12 = true;
                    if (b1Var != null) {
                        try {
                            if (nVar.S(b1Var.B)) {
                                j4.k.F(lVarB, lVarC, gVarG);
                                if (z12) {
                                }
                            } else {
                                if (b1Var == null || zP0) {
                                    setN = nVar.N();
                                    if ((setN instanceof Collection) || !setN.isEmpty()) {
                                        it = setN.iterator();
                                        while (it.hasNext()) {
                                            if (!nVar.S(((g74.b1) it.next()).B) && (iP = iP + 1) < 0) {
                                                p52.v.B2();
                                                throw null;
                                            }
                                        }
                                    }
                                    if (iP <= 1) {
                                        z12 = false;
                                    }
                                } else {
                                    z12 = false;
                                }
                                j4.k.F(lVarB, lVarC, gVarG);
                                z10 = z12;
                            }
                        } catch (Throwable th) {
                            j4.k.F(lVarB, lVarC, gVarG);
                            throw th;
                        }
                    } else {
                        if (b1Var == null) {
                            setN = nVar.N();
                            if (setN instanceof Collection) {
                                it = setN.iterator();
                                while (it.hasNext()) {
                                    if (!nVar.S(((g74.b1) it.next()).B)) {
                                    }
                                }
                            } else {
                                it = setN.iterator();
                                while (it.hasNext()) {
                                    if (!nVar.S(((g74.b1) it.next()).B)) {
                                    }
                                }
                            }
                            if (iP <= 1) {
                                z12 = false;
                            }
                        } else {
                            setN = nVar.N();
                            if (setN instanceof Collection) {
                                it = setN.iterator();
                                while (it.hasNext()) {
                                    if (!nVar.S(((g74.b1) it.next()).B)) {
                                    }
                                }
                            } else {
                                it = setN.iterator();
                                while (it.hasNext()) {
                                    if (!nVar.S(((g74.b1) it.next()).B)) {
                                    }
                                }
                            }
                            if (iP <= 1) {
                                z12 = false;
                            }
                        }
                        j4.k.F(lVarB, lVarC, gVarG);
                        if (z12) {
                        }
                    }
                }
                return Boolean.valueOf(z10);
            case 27:
                return B(obj, obj2);
            case 28:
                return C(obj, obj2);
            default:
                i82.d1 d1Var = (i82.d1) obj3;
                h9.m mVar18 = (h9.m) obj;
                if (g51.d.J9(mVar18, ((Integer) obj2).intValue())) {
                    String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141aef, mVar18);
                    boolean z13 = this.CG;
                    h9.bf bfVar15 = (h9.bf) mVar18;
                    if (z13) {
                        bfVar15.CD(-268753173);
                    } else {
                        bfVar15.CD(-268752102);
                        wVarB = n1.x.B(k0.l.C(wVarB, 0.0f), (p69.g) g51.r.C(bfVar15, false, new i81.c((byte) 18)));
                    }
                    bfVar15.Z(false);
                    h9.bf bfVar16 = (h9.bf) mVar18;
                    g86.w.C(strS4, wVarB, z13, null, g86.bp.CH, null, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar16, bfVar16.N(d1Var), new i50.cv((Object) d1Var, (byte) 20)), bfVar16, 24576, 0, 8168);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ hs(Object obj, boolean z, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = z;
    }

    public /* synthetic */ hs(boolean z, Object obj, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = obj;
    }
}
