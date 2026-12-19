package d99;

import c70.lh;
import c70.pk;
import c70.pn;
import c70.pr;
import c70.pt;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import com.anthropic.claude.chat.bottomsheet.bp;
import com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination;
import d2.fs;
import d37.hz;
import d45.c1;
import d48.c5;
import d72.nr;
import d72.nv;
import d72.p1;
import d72.pf;
import d72.rz;
import d89.fz;
import d89.kp;
import d89.lf;
import d89.lg;
import d89.n1;
import d98.b79;
import d98.bd1;
import d98.bg3;
import d98.bg6;
import d98.bk9;
import d98.c56;
import d98.d9;
import d98.ds6;
import d98.mm;
import d98.zv;
import e00.cc;
import e00.dr;
import e00.f1;
import e00.gd;
import e00.kf;
import e29.bq;
import e32.k0;
import e32.lv;
import e32.qn;
import e32.qx;
import e4.cl;
import e4.dn;
import e4.f4;
import e54.dt;
import e55.bv;
import e86.d4;
import e86.d7;
import e86.d8;
import e89.hw;
import e89.p4;
import e89.qj;
import e89.qk;
import e89.tt;
import f04.bj;
import f15.fk;
import f15.j7;
import f15.lc;
import f15.n7;
import f15.n9;
import f15.qt;
import f60.bx;
import f88.cq;
import f88.cr;
import f88.cs;
import f88.ct;
import f88.cv;
import f88.cx;
import f88.gr;
import f88.gs;
import f88.gt;
import f88.gv;
import f88.gw;
import f88.hn;
import f88.hs;
import f88.k2;
import f88.kg;
import f88.kh;
import f88.kj;
import f88.ld;
import f88.sq;
import f88.sr;
import f88.ss;
import f88.td;
import f88.vb;
import f88.vd;
import g86.bn;
import g86.bt;
import g86.ds;
import h0.kt;
import h14.fw;
import h14.h3;
import h34.g7;
import h9.bs;
import h9.c6;
import h9.dq;
import i99.gg;
import j77.f7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import k09.p5;
import k09.px;
import k09.pz;
import k21.cf;
import k32.d5;
import k51.bz;
import k51.hp;
import k51.k3;
import k61.cn;
import m1.c7;
import m4.cm;
import org.chromium.net.R;
import p52.bh;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ d(mm mmVar, p69.j jVar, k0 k0Var, String str) {
        this.CF = (byte) 16;
        this.CH = mmVar;
        this.CG = jVar;
        this.CK = k0Var;
        this.CJ = str;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    private final Object B(Object obj, Object obj2) {
        String strT;
        g35.h hVar;
        String strS;
        String strT2;
        List list = (List) this.CH;
        ArrayList arrayList = (ArrayList) this.CJ;
        ArrayList arrayList2 = (ArrayList) this.CG;
        ArrayList arrayList3 = (ArrayList) this.CK;
        h9.m mVar = (h9.m) obj;
        if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
            Iterator it = p52.v.Q(list).iterator();
            while (((p76.m) it).CH) {
                int iNextInt = ((bh) it).nextInt();
                String strC0 = f7.C0((q02.n) arrayList.get(iNextInt), true, false, mVar, 48, 4);
                p51.k kVar = (p51.k) arrayList2.get(iNextInt);
                if (kVar == null) {
                    h9.bf bfVar = (h9.bf) mVar;
                    bfVar.CD(1993960888);
                    bfVar.Z(false);
                    strT = null;
                } else {
                    h9.bf bfVar2 = (h9.bf) mVar;
                    bfVar2.CD(1993960889);
                    ss ssVar = (ss) kVar.CF;
                    String str = (String) kVar.CG;
                    int iOrdinal = ssVar.ordinal();
                    int i = R.string._0_resource_name_obfuscated_res_0x7f140d27;
                    if (iOrdinal != 0) {
                        i = R.string._0_resource_name_obfuscated_res_0x7f140d29;
                        if (iOrdinal != 1) {
                            i = R.string._0_resource_name_obfuscated_res_0x7f140d28;
                            if (iOrdinal != 2) {
                                i = R.string._0_resource_name_obfuscated_res_0x7f140d25;
                                if (iOrdinal != 3) {
                                    i = R.string._0_resource_name_obfuscated_res_0x7f140d26;
                                }
                            }
                        }
                    }
                    strT = g35.f.T(i, new Object[]{str}, bfVar2);
                    bfVar2.Z(false);
                }
                sr srVar = ((sq.d) list.get(iNextInt)).G;
                if (srVar == null) {
                    hVar = null;
                } else {
                    if (arrayList2.get(iNextInt) != null && srVar != sr.CP) {
                        srVar = null;
                    }
                    if (srVar != null) {
                        switch (srVar.ordinal()) {
                            case 0:
                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140d39);
                                break;
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140d34);
                                break;
                            case 5:
                            case 6:
                            case 7:
                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140d36);
                                break;
                            case 8:
                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140d3a);
                                break;
                            case 9:
                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140d38);
                                break;
                            case 10:
                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140d37);
                                break;
                            case 11:
                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140d35);
                                break;
                            case 12:
                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140d3b);
                                break;
                            default:
                                hVar = null;
                                break;
                        }
                    } else {
                        hVar = null;
                    }
                }
                if (hVar == null) {
                    h9.bf bfVar3 = (h9.bf) mVar;
                    bfVar3.CD(1994290139);
                    bfVar3.Z(false);
                    strS = null;
                } else {
                    h9.bf bfVar4 = (h9.bf) mVar;
                    bfVar4.CD(1994290140);
                    strS = g35.f.S(hVar.B, bfVar4);
                    bfVar4.Z(false);
                }
                if (strS != null && strT != null) {
                    h9.bf bfVar5 = (h9.bf) mVar;
                    bfVar5.CD(-2013869021);
                    strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140d2d, new Object[]{strC0, strS, arrayList3.get(iNextInt), strT}, bfVar5);
                    bfVar5.Z(false);
                } else if (strS != null) {
                    h9.bf bfVar6 = (h9.bf) mVar;
                    bfVar6.CD(-2013863824);
                    strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140d2e, new Object[]{strC0, strS, arrayList3.get(iNextInt)}, bfVar6);
                    bfVar6.Z(false);
                } else if (strT != null) {
                    h9.bf bfVar7 = (h9.bf) mVar;
                    bfVar7.CD(-2013859250);
                    strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140d2c, new Object[]{strC0, arrayList3.get(iNextInt), strT}, bfVar7);
                    bfVar7.Z(false);
                } else {
                    h9.bf bfVar8 = (h9.bf) mVar;
                    bfVar8.CD(-2013855078);
                    strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140d2b, new Object[]{strC0, arrayList3.get(iNextInt)}, bfVar8);
                    bfVar8.Z(false);
                }
                h9.bf bfVar9 = (h9.bf) mVar;
                e4.z.B(n1.x.C(j6.s.CF, false, (p69.g) g51.r.C(bfVar9, bfVar9.L(strT2), new e93.h(strT2, (byte) 10))), bfVar9, 0);
            }
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        j6.w wVar;
        kj kjVar;
        Object next;
        c72.h hVar;
        Object objInvoke;
        i93.bd bdVar;
        String str;
        p69.b bVar;
        byte b = 0;
        boolean z = false;
        z = false;
        boolean z8 = false;
        byte b44 = 23;
        boolean z10 = false;
        switch (this.CF) {
            case 0:
                gw gwVar = (gw) this.CH;
                String str2 = (String) this.CJ;
                j6.s sVar = j6.s.CF;
                p69.b bVar2 = (p69.b) this.CG;
                p69.g gVar = (p69.g) this.CK;
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    if (gwVar == null) {
                        throw d37.b5.W(-389279936, false, (h9.bf) mVar);
                    }
                    if (gwVar instanceof gt) {
                        h9.bf bfVar = (h9.bf) mVar;
                        bfVar.CD(-389278477);
                        nv.B2(((gt) gwVar).B, str2, bfVar, 0);
                        bfVar.Z(false);
                    } else if (gwVar instanceof gv) {
                        h9.bf bfVar2 = (h9.bf) mVar;
                        bfVar2.CD(-389275566);
                        cf.T(((gv) gwVar).B, androidx.compose.ui.platform.b.B(dn.H(sVar, 1.0f), "code_tool_approval_face"), null, null, bfVar2, 0, 12);
                        bfVar2.Z(false);
                    } else if (gwVar instanceof gr) {
                        h9.bf bfVar3 = (h9.bf) mVar;
                        bfVar3.CD(-389270755);
                        nv.N((gr) gwVar, bVar2, gVar, bfVar3, 0);
                        bfVar3.Z(false);
                    } else {
                        h9.bf bfVar4 = (h9.bf) mVar;
                        bfVar4.CD(-389267794);
                        p1.B0(((gs) gwVar).B, bfVar4, 0);
                        bfVar4.Z(false);
                    }
                }
                return p51.b2.B;
            case 1:
                ChatScreenModalBottomSheetDestination.ServerToolApproval serverToolApproval = (ChatScreenModalBottomSheetDestination.ServerToolApproval) this.CH;
                mm mmVar = (mm) this.CJ;
                hn hnVar = (hn) this.CK;
                p69.b bVar3 = (p69.b) this.CG;
                p5 p5Var = (p5) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                if (serverToolApproval.C) {
                    bd1 bd1Var = mmVar.B54;
                    bd1Var.getClass();
                    px pxVarB = pz.B(p5Var);
                    bd1Var.B8.D(hnVar.B, zv.W(bd1Var.W(hnVar)), pxVarB);
                    n1 n1Var = (n1) bd1Var.R.invoke();
                    String str3 = hnVar.K;
                    if (n1Var == null) {
                        bd1Var.S(hnVar.B, str3, pxVarB);
                    } else {
                        String str4 = hnVar.B;
                        if (pxVarB == null) {
                            n1Var.K(str4, str3);
                        } else {
                            n1Var.B(str4, str3, pxVarB);
                        }
                    }
                    bVar3.invoke();
                } else {
                    mmVar.B54.C(hnVar, hs.H(p5Var, false, zBooleanValue, hnVar.B45(), 1), true);
                }
                return p51.b2.B;
            case 2:
                List list = (List) this.CH;
                hw hwVar = (hw) this.CJ;
                fw fwVar = (fw) this.CG;
                h3 h3Var = (h3) this.CK;
                h9.m mVar2 = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                bs bsVar = h9.l.B;
                if (g51.d.J9(mVar2, iIntValue)) {
                    hp hpVarB = k51.hs.B(mVar2);
                    h9.bf bfVar5 = (h9.bf) mVar2;
                    boolean zN = bfVar5.N(hpVarB);
                    Object objBV = bfVar5.BV();
                    if (zN || objBV == bsVar) {
                        objBV = new fs(hpVarB, false, (byte) 23);
                        bfVar5.CQ(objBV);
                    }
                    p69.g gVar2 = (p69.g) objBV;
                    boolean zN2 = bfVar5.N(hpVarB) | bfVar5.N(h3Var);
                    Object objBV2 = bfVar5.BV();
                    if (zN2 || objBV2 == bsVar) {
                        objBV2 = new hz(hpVarB, h3Var, (byte) 24);
                        bfVar5.CQ(objBV2);
                    }
                    d73.l.N(list, hwVar, fwVar, gVar2, (p69.g) objBV2, bfVar5, 0, 0);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return p51.b2.B;
            case 3:
                p4 p4Var = (p4) this.CH;
                ld ldVar = (ld) this.CJ;
                p69.b bVar4 = (p69.b) this.CG;
                dq dqVar = (dq) this.CK;
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    p4Var.JZ(ldVar, (bx) dqVar.getValue(), fw.H, bVar4, mVar3, 0);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return p51.b2.B;
            case 4:
                mm mmVar2 = (mm) this.CH;
                ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination = (ChatScreenModalBottomSheetDestination) this.CJ;
                l08.j jVar = (l08.j) this.CG;
                i9.d dVar = (i9.d) this.CK;
                h9.m mVar4 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                bs bsVar2 = h9.l.B;
                h9.bf bfVar6 = (h9.bf) mVar4;
                if (bfVar6.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    boolean zN3 = bfVar6.N(chatScreenModalBottomSheetDestination);
                    Object objBV3 = bfVar6.BV();
                    if (zN3 || objBV3 == bsVar2) {
                        objBV3 = new dr(chatScreenModalBottomSheetDestination, b);
                        bfVar6.CQ(objBV3);
                    }
                    p69.b bVar5 = (p69.b) objBV3;
                    boolean zN4 = bfVar6.N(chatScreenModalBottomSheetDestination);
                    Object objBV4 = bfVar6.BV();
                    byte b56 = 1;
                    if (zN4 || objBV4 == bsVar2) {
                        objBV4 = new e00.dn(chatScreenModalBottomSheetDestination, b56);
                        bfVar6.CQ(objBV4);
                    }
                    p69.g gVar3 = (p69.g) objBV4;
                    boolean zN5 = bfVar6.N(jVar);
                    Object objBV5 = bfVar6.BV();
                    if (zN5 || objBV5 == bsVar2) {
                        objBV5 = new c56(b, jVar, null == true ? 1 : 0, "", "707b87c9c159", 1, (byte) 16);
                        bfVar6.CQ(objBV5);
                    }
                    bg3.C(mmVar2, bVar5, gVar3, (p69.b) ((p70.m) objBV5), i9.k.G(1534437900, new cc(dVar, chatScreenModalBottomSheetDestination, b56), bfVar6), bfVar6, 24576);
                } else {
                    bfVar6.C4();
                }
                return p51.b2.B;
            case 5:
                tt ttVar = (tt) this.CH;
                p69.b bVar6 = (p69.b) this.CG;
                String str5 = (String) this.CJ;
                p69.b bVar7 = (p69.b) this.CK;
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    e16.h.H(ttVar, bVar6, str5, bVar7, mVar5, 0);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return p51.b2.B;
            case 6:
                l08.j jVar2 = (l08.j) this.CH;
                mm mmVar3 = (mm) this.CJ;
                j08.g gVar4 = (j08.g) this.CK;
                p69.b bVar8 = (p69.b) this.CG;
                cx cxVar = (cx) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                bp.C(jVar2);
                if (!zBooleanValue2) {
                    bVar8 = null;
                }
                d98.pz.B0(mmVar3, cxVar, 2, gVar4, bVar8);
                return p51.b2.B;
            case 7:
                c68.m.H((c68.b1) this.CH, new lh((pr) this.CJ, ((Boolean) obj2).booleanValue(), ((h9.cf) ((f0.d) this.CG).G.CH).N(), ((List) this.CK).size(), (pn) obj));
                return p51.b2.B;
            case 8:
                return ((bg6) this.CH).D.BC((pt) this.CK, (d73.h) this.CG, pk.DOCUMENT_PREVIEW, new c26.b5((byte) 13), (p90.b8) obj, (p69.g) obj2, (String) this.CJ);
            case 9:
                e12.w wVar2 = (e12.w) this.CH;
                h3 h3Var2 = (h3) this.CJ;
                e04.d dVar2 = (e04.d) this.CG;
                ChatOptionsBottomSheetDestination chatOptionsBottomSheetDestination = (ChatOptionsBottomSheetDestination) this.CK;
                h9.m mVar6 = (h9.m) obj;
                if (g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412f2, mVar6);
                    boolean zP3 = wVar2.P3();
                    if (wVar2.NZ() && !h3Var2.F.C()) {
                        z10 = true;
                    }
                    h9.bf bfVar7 = (h9.bf) mVar6;
                    ds.B(strS, zP3, null, z10, null, null, null, null, null, null, 0, null, null, false, (p69.b) g51.r.C(bfVar7, bfVar7.N(wVar2) | bfVar7.N(h3Var2) | bfVar7.N(chatOptionsBottomSheetDestination) | bfVar7.N(dVar2), new gd(wVar2, h3Var2, chatOptionsBottomSheetDestination, dVar2, (byte) 6)), bfVar7, 0, 0, 32756);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return p51.b2.B;
            case 10:
                e12.g gVar5 = (e12.g) this.CH;
                h3 h3Var3 = (h3) this.CJ;
                ChatOptionsBottomSheetDestination chatOptionsBottomSheetDestination2 = (ChatOptionsBottomSheetDestination) this.CG;
                c6 c6Var = (c6) this.CK;
                h9.m mVar7 = (h9.m) obj;
                if (g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    h9.bf bfVar8 = (h9.bf) mVar7;
                    d74.x.P(gVar5.P0(), gVar5.NZ(), (p69.b) g51.r.C(bfVar8, bfVar8.N(h3Var3) | bfVar8.N(chatOptionsBottomSheetDestination2), new e04.n(h3Var3, chatOptionsBottomSheetDestination2, (byte) 6)), (p69.b) g51.r.C(bfVar8, bfVar8.L(c6Var), new ds6(c6Var, (byte) 25)), bfVar8, 0);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return p51.b2.B;
            case 11:
                String str6 = (String) this.CJ;
                h15.v vVar = (h15.v) this.CH;
                String str7 = (String) this.CG;
                d29.n nVar = (d29.n) this.CK;
                h9.m mVar8 = (h9.m) obj;
                if (!g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar8).C4();
                } else if (str6 != null) {
                    h9.bf bfVar9 = (h9.bf) mVar8;
                    bfVar9.CD(-200731914);
                    h13.b0.B(str6, i9.k.G(-11974503, new e12.c(nVar, b), bfVar9), null, null, null, 0L, vVar.B, 1, 0, bfVar9, 12582960, 316);
                    bfVar9.Z(false);
                } else {
                    h9.bf bfVar10 = (h9.bf) mVar8;
                    bfVar10.CD(-200378700);
                    kt.C(k67.bc_.BK(str7, 1), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, vVar.B, bfVar10, 0, 24960, 110590);
                    bfVar10.Z(false);
                }
                return p51.b2.B;
            case 12:
                e29.q qVar = (e29.q) this.CH;
                g86.bf bfVar11 = (g86.bf) this.CJ;
                p69.b bVar9 = (p69.b) this.CG;
                bq bqVar = (bq) this.CK;
                h9.m mVar9 = (h9.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                h9.bf bfVar12 = (h9.bf) mVar9;
                if (!bfVar12.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    bfVar12.C4();
                } else if (qVar.J.isEmpty()) {
                    bfVar12.CD(1385983077);
                    bfVar12.Z(false);
                } else {
                    bfVar12.CD(1385388218);
                    j6.w wVar3 = j6.s.CF;
                    g51.h.B(bfVar12, k56.b.B5(wVar3), e4.z.D(j6.c.CF, false));
                    List list2 = qVar.J;
                    j6.w wVarB3 = e4.q.B3(wVar3, (-e29.p.C) + 0.0f, 0.0f, 2);
                    if (bqVar != null && (wVar = bqVar.D) != null) {
                        wVar3 = wVar;
                    }
                    e29.p.J(list2, bfVar11, bVar9, wVarB3.TS(wVar3), 0.0f, null, null, bfVar12, 0, 112);
                    bfVar12.Z(true);
                    bfVar12.Z(false);
                }
                return p51.b2.B;
            case 13:
                p69.j jVar3 = (p69.j) this.CH;
                j6.w wVar4 = (j6.w) this.CJ;
                e32.bf bfVar13 = (e32.bf) this.CG;
                o6.h hVar2 = (o6.h) this.CK;
                h9.m mVar10 = (h9.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                h9.bf bfVar14 = (h9.bf) mVar10;
                if (bfVar14.C1((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    j6.s sVar2 = j6.s.CF;
                    WeakHashMap weakHashMap = f4.B4;
                    e4.f fVar = e4.cx.F(bfVar14).H;
                    lv.D(jVar3, m1.x.P(sVar2, (p69.k) g51.r.C(bfVar14, bfVar14.L(fVar), new kf(fVar, (byte) 9))).TS(cn.B(wVar4, bfVar13.B)), hVar2, bfVar14, 0, 0);
                } else {
                    bfVar14.C4();
                }
                return p51.b2.B;
            case 14:
                qn qnVar = (qn) this.CH;
                e41.h hVar3 = (e41.h) this.CJ;
                p69.j jVar4 = (p69.j) this.CG;
                qx qxVar = (qx) this.CK;
                h9.m mVar11 = (h9.m) obj;
                if (g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    String strBL = qnVar != null ? qnVar.B : null;
                    h9.bf bfVar15 = (h9.bf) mVar11;
                    if (strBL == null) {
                        bfVar15.CD(-1576586397);
                        strBL = d75.j.BL(hVar3, bfVar15);
                    } else {
                        bfVar15.CD(-1576587110);
                    }
                    bfVar15.Z(false);
                    h9.bf bfVar16 = (h9.bf) mVar11;
                    g86.w.C(strBL, null, false, null, bn.CH, null, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar16, bfVar16.L(qnVar) | bfVar16.L(jVar4) | bfVar16.N(hVar3), new e36.b9((Object) qnVar, (Object) jVar4, (Object) hVar3, (byte) 10)), bfVar16, 24576, 0, 8174);
                    nr.Q(qxVar.D, jVar4, bfVar16, 0);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                j6.w wVar5 = (j6.w) this.CH;
                bv bvVar = (bv) this.CJ;
                o6.r rVar = (o6.r) this.CG;
                p69.j jVar5 = (p69.j) this.CK;
                h9.m mVar12 = (h9.m) obj;
                if (g51.d.J9(mVar12, ((Integer) obj2).intValue())) {
                    h9.bf bfVar17 = (h9.bf) mVar12;
                    boolean zL = bfVar17.L(bvVar);
                    Object objBV6 = bfVar17.BV();
                    if (zL || objBV6 == h9.l.B) {
                        objBV6 = new bk9(bvVar, (byte) 2);
                        bfVar17.CQ(objBV6);
                    }
                    g51.h.B(bfVar17, wVar5, (c7) objBV6);
                    p1.B5(bvVar, bfVar17, 0);
                    h9.j.C(cm.N.B(rVar), jVar5, bfVar17, 8);
                    bfVar17.Z(true);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                Set set = p52.bc_.CF;
                mm mmVar4 = (mm) this.CH;
                p69.j jVar6 = (p69.j) this.CG;
                k0 k0Var = (k0) this.CK;
                String str8 = (String) this.CJ;
                mmVar4.W6.M(null);
                jVar6.invoke((k2) obj, (Set) obj2);
                td tdVar = (td) mmVar4.BB6.B.invoke(new d5(str8));
                Set set2 = null;
                if (tdVar != null && (kjVar = tdVar.CF) != null) {
                    if (kjVar instanceof ct) {
                        set2 = ((ct) kjVar).C;
                    } else {
                        if (kjVar instanceof kg) {
                            vd vdVar = ((kg) kjVar).B;
                            vb vbVar = vdVar instanceof vb ? (vb) vdVar : null;
                            set2 = vbVar != null ? vbVar.D : null;
                            if (set2 == null) {
                            }
                        } else if (!(kjVar instanceof kh) && !(kjVar instanceof cs) && !(kjVar instanceof cq) && !kjVar.equals(cr.CH) && !kjVar.equals(cv.CH)) {
                            o80.k.X();
                            return null;
                        }
                        set2 = set;
                    }
                }
                if (set2 != null) {
                    set = set2;
                }
                k0Var.KQ.setValue(set);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                c92.b5 b5Var = (c92.b5) this.CH;
                mm mmVar5 = (mm) this.CJ;
                p69.b bVar10 = (p69.b) this.CG;
                qj qjVar = (qj) this.CK;
                h9.m mVar13 = (h9.m) obj;
                if (g51.d.J9(mVar13, ((Integer) obj2).intValue())) {
                    h9.bf bfVar18 = (h9.bf) mVar13;
                    bfVar18.C8(835604444, c92.bb.H(b5Var));
                    e54.dn.C(mmVar5, b5Var, bVar10, qjVar, bfVar18, 0);
                    bfVar18.Z(false);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                dt dtVar = (dt) this.CH;
                c72.bb bbVar = (c72.bb) this.CJ;
                c72.b3 b3Var = (c72.b3) this.CG;
                e77.b6 b6Var = (e77.b6) this.CK;
                i93.cn cnVar = (i93.cn) obj;
                String str9 = (String) obj2;
                Iterator it = c72.h.MZ.iterator();
                do {
                    next = null;
                    if (it.hasNext()) {
                        next = it.next();
                    }
                    hVar = (c72.h) next;
                    objInvoke = dtVar.invoke();
                    bdVar = b6Var.C;
                    if (bdVar != null && p80.j.B6(p80.v.K(bdVar.B.CF), p80.m.SECONDS) < 15) {
                        objInvoke = null;
                    }
                    str = (String) objInvoke;
                    if (hVar != null && str != null && bbVar != null) {
                        c72.bb.D(bbVar, hVar, new c72.bv(12, (String) null, false, str9), e8.l.W(str, cnVar.CG), null, null, b3Var, null, null, null, null, null, null, null, null, 16344);
                    }
                    return p51.b2.B;
                } while (!((c72.h) next).CF.equals(cnVar.CF));
                hVar = (c72.h) next;
                objInvoke = dtVar.invoke();
                bdVar = b6Var.C;
                if (bdVar != null) {
                    objInvoke = null;
                }
                str = (String) objInvoke;
                if (hVar != null) {
                    c72.bb.D(bbVar, hVar, new c72.bv(12, (String) null, false, str9), e8.l.W(str, cnVar.CG), null, null, b3Var, null, null, null, null, null, null, null, null, 16344);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p69.b bVar11 = (p69.b) this.CG;
                p69.b bVar12 = (p69.b) this.CH;
                k1.b2 b2Var = (k1.b2) this.CJ;
                p69.b bVar13 = (p69.b) this.CK;
                h9.m mVar14 = (h9.m) obj;
                if (g51.d.J9(mVar14, ((Integer) obj2).intValue())) {
                    g86.w.C(e77.bv.H(gg.CF, mVar14), null, false, null, null, null, e77.bv.H(gg.CG, mVar14), null, null, 0, null, null, null, bVar11, mVar14, 0, 0, 8126);
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b7, mVar14);
                    g86.bp bpVar = g86.bp.CH;
                    g86.w.C(strS2, null, false, null, bpVar, null, null, null, null, 0, null, null, null, bVar12, mVar14, 24576, 0, 8174);
                    g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b5, mVar14), k1.d.H(j6.s.CF, b2Var), false, null, bpVar, null, null, null, null, 0, null, null, null, bVar13, mVar14, 24576, 0, 8172);
                } else {
                    ((h9.bf) mVar14).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                f88.g gVar6 = (f88.g) this.CH;
                e85.j jVar7 = (e85.j) this.CJ;
                j6.w wVar6 = (j6.w) this.CG;
                p69.g gVar7 = (p69.g) this.CK;
                h9.m mVar15 = (h9.m) obj;
                if (g51.d.J9(mVar15, ((Integer) obj2).intValue())) {
                    for (f88.b3.b bVar14 : gVar6.K2) {
                        String str10 = bVar14.C;
                        String str11 = bVar14.B;
                        f88.b3.b bVarB = jVar7.B();
                        String str12 = bVarB != null ? bVarB.B : null;
                        boolean zH = str12 != null ? p70.q.H(str11, str12) : false;
                        boolean z11 = false;
                        if (bVar14.F == f88.b1.CF && !jVar7.D()) {
                            z11 = true;
                        }
                        bt btVar = bVar14.D.ordinal() != 0 ? g86.bp.CH : bn.CH;
                        j6.w wVar7 = wVar6;
                        if (!bVar14.J) {
                            wVar7 = j6.s.CF;
                        }
                        h9.bf bfVar19 = (h9.bf) mVar15;
                        ds.B(str10, zH, null, z11, null, btVar, null, null, null, wVar7, 0, null, null, false, (p69.b) g51.r.C(bfVar19, bfVar19.L(gVar7) | bfVar19.L(bVar14), new e85.x(gVar7, bVar14, (byte) 0)), bfVar19, 0, 0, 31700);
                    }
                } else {
                    ((h9.bf) mVar15).C4();
                }
                return p51.b2.B;
            case 21:
                d7 d7Var = (d7) this.CH;
                d8 d8Var = (d8) this.CK;
                p69.b bVar15 = (p69.b) this.CG;
                String str13 = (String) this.CJ;
                h9.m mVar16 = (h9.m) obj;
                if (g51.d.J9(mVar16, ((Integer) obj2).intValue())) {
                    d4 d4Var = (d4) d7Var;
                    h9.bf bfVar20 = (h9.bf) mVar16;
                    d98.cx.D(d4Var.JX, (p69.b) g51.r.C(bfVar20, bfVar20.L(d8Var), new e86.cm(d8Var, (byte) 1)), bVar15, null, d4Var.K0, null, null, null, (p69.b) ((p70.m) g51.r.C(bfVar20, bfVar20.L(d8Var), new e86.cs(b, d8Var, null == true ? 1 : 0, "", "5637a16b4bc8", false ? 1 : 0, (byte) 0))), null, false, str13, false, false, (p69.b) g51.r.C(bfVar20, bfVar20.L(d8Var), new e86.cm(d8Var, (byte) 2)), null, null, bfVar20, 0, 0, 112360);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                f88.b3.b bVar16 = (f88.b3.b) this.CH;
                Set set3 = (Set) this.CJ;
                p69.g gVar8 = (p69.g) this.CK;
                bz bzVar = (bz) this.CG;
                h9.m mVar17 = (h9.m) obj;
                if (g51.d.J9(mVar17, ((Integer) obj2).intValue())) {
                    boolean zContains = set3.contains(new k32.bc_(bVar16.B));
                    h9.bf bfVar21 = (h9.bf) mVar17;
                    if (gVar8 == null) {
                        bfVar21.CD(-1255782434);
                        bVar = null;
                    } else {
                        bfVar21.CD(-1255782433);
                        bVar = (p69.b) g51.r.C(bfVar21, bfVar21.L(gVar8) | bfVar21.L(bVar16), new e85.x(gVar8, bVar16, (byte) 1));
                    }
                    bfVar21.Z(false);
                    e71.j.C(bVar16, zContains, bVar, bzVar, null, 2, mVar17, 196608, 16);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                f91.bq bqVar2 = (f91.bq) this.CH;
                e99.dn dnVar = (e99.dn) this.CJ;
                f91.b6 b6Var2 = (f91.b6) this.CG;
                f91.r rVar2 = (f91.r) this.CK;
                h9.m mVar18 = (h9.m) obj;
                if (g51.d.J9(mVar18, ((Integer) obj2).intValue())) {
                    e99.b6.G((f91.bd) bqVar2, e99.b6.CC(dnVar, b6Var2, rVar2, 0, mVar18, 0, 4), dnVar, mVar18, 0);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return p51.b2.B;
            case 24:
                b79 b79Var = (b79) this.CH;
                d9 d9Var = (d9) this.CJ;
                p69.b bVar17 = (p69.b) this.CG;
                f04.b0 b0Var = (f04.b0) this.CK;
                h9.m mVar19 = (h9.m) obj;
                if (g51.d.J9(mVar19, ((Integer) obj2).intValue())) {
                    j6.s sVar3 = j6.s.CF;
                    g51.h.B(mVar19, dn.H(sVar3, 1.0f), e4.b5.B(e4.q.D, j6.c.K2, mVar19, 48));
                    p69.b bVarF = f04.r.F(b79Var, d9Var, mVar19);
                    mm mmVar6 = b79Var.B;
                    h9.bf bfVar22 = (h9.bf) mVar19;
                    boolean zL2 = bfVar22.L(d9Var) | bfVar22.L(bVarF) | bfVar22.L(bVar17);
                    Object objBV7 = bfVar22.BV();
                    if (zL2 || objBV7 == h9.l.B) {
                        byte b78 = 14;
                        c1 c1Var = new c1(bVar17, new f1(d9Var, (byte) 3), b78);
                        p69.b bVar18 = d9Var.BB;
                        objBV7 = f04.r.D(mmVar6, c1Var, bVar18 != null ? new c1(bVar17, bVar18, b78) : null, bVarF != null ? new c1(bVar17, bVarF, b78) : null);
                        bfVar22.CQ(objBV7);
                    }
                    rz.F(b0Var, mmVar6.X3, (f04.j) objBV7, sVar3, mVar19, 3072);
                    kp kpVarC = fz.C(mVar19);
                    j6.w wVarX = e4.q.X(sVar3);
                    j6.m mVar20 = j6.c.CF;
                    g51.h.B(mVar19, wVarX, e4.z.D(mVar20, false));
                    e4.b3 b3Var2 = e4.b3.B;
                    j6.w wVarK = dn.K(dn.B5(k0.l.F(b3Var2.C(sVar3)), j6.c.K0, true), 384.0f);
                    lg lgVar = (lg) h9.j.V(((lf) pf.BQ(b0Var).N).X, mVar19, 0, 3).getValue();
                    if (lgVar == null) {
                        bfVar22.CD(-2025616206);
                    } else {
                        bfVar22.CD(-2025616205);
                        rz.D(lgVar, kpVarC, wVarK, b3Var2.C(sVar3), mVar19, 0);
                    }
                    bfVar22.Z(false);
                    WeakHashMap weakHashMap2 = f4.B4;
                    g51.h.B(mVar19, e4.q.BM(sVar3, new cl(e4.cx.F(mVar19).R, 32)), e4.z.D(mVar20, false));
                    bj.L(b79Var, b0Var, null, new f04.t(kpVarC, bVar17), null, mVar19, 384, 16);
                    h0.ct.B5(bfVar22, true, true, true);
                } else {
                    ((h9.bf) mVar19).C4();
                }
                return p51.b2.B;
            case 25:
                return B(obj, obj2);
            case 26:
                String str14 = (String) this.CJ;
                k51.k2 k2Var = (k51.k2) this.CH;
                bz bzVar2 = (bz) this.CG;
                i9.d dVar3 = (i9.d) this.CK;
                ((Integer) obj2).getClass();
                h9.bf bfVar23 = (h9.bf) ((h9.m) obj);
                bfVar23.CD(-411649135);
                g82.b6 b6Var3 = new g82.b6(str14, k3.C(j6.s.CF, k2Var, bzVar2, bfVar23, 6), z, i9.k.G(1143798001, new c5(dVar3, b44), bfVar23), 4);
                bfVar23.Z(false);
                return b6Var3;
            case 27:
                j6.s sVar4 = j6.s.CF;
                qk qkVar = (qk) this.CH;
                String str15 = (String) this.CJ;
                n4.bs bsVar3 = (n4.bs) this.CG;
                p69.j jVar8 = (p69.j) this.CK;
                h9.m mVar21 = (h9.m) obj;
                if (g51.d.J9(mVar21, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar21, qkVar != null ? e4.q.B7(sVar4, 16.0f, 12.0f) : e4.q.B7(sVar4, 12.0f, 14.0f), e4.b5.B(e4.q.D, j6.c.K1, mVar21, 0));
                    kt.C(str15, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar3, mVar21, 0, 0, 131070);
                    jVar8.invoke(mVar21, 0);
                    ((h9.bf) mVar21).Z(true);
                } else {
                    ((h9.bf) mVar21).C4();
                }
                return p51.b2.B;
            case 28:
                g7 g7Var = (g7) this.CH;
                String str16 = (String) this.CJ;
                String str17 = (String) this.CG;
                fk fkVar = (fk) this.CK;
                h9.m mVar22 = (h9.m) obj;
                if (g51.d.J9(mVar22, ((Integer) obj2).intValue())) {
                    h9.j.C(h34.fs.B.B(g7Var), i9.k.G(-2045640243, new e85.c(str16, str17, fkVar, b44), mVar22), mVar22, 48);
                } else {
                    ((h9.bf) mVar22).C4();
                }
                return p51.b2.B;
            default:
                qt qtVar = (qt) this.CH;
                j7 j7Var = (j7) this.CJ;
                n7 n7Var = (n7) this.CG;
                p90.b8 b8Var = (p90.b8) this.CK;
                ((Integer) obj2).getClass();
                h9.bf bfVar24 = (h9.bf) ((h9.m) obj);
                bfVar24.CD(1704854075);
                g98.d dVar4 = e50.b4.B;
                n9 n9Var = qtVar.D;
                if (n9Var.D(j7Var, n7Var) != null && !n9Var.F(j7Var, n7Var)) {
                    z8 = true;
                }
                List listS = p52.v.S(e50.b4.D(z8, (p69.b) g51.r.C(bfVar24, bfVar24.N(qtVar) | bfVar24.L(j7Var) | bfVar24.N(b8Var) | bfVar24.N(n7Var), new lc(qtVar, j7Var, b8Var, n7Var, (byte) 8)), bfVar24, 0));
                bfVar24.Z(false);
                return listS;
        }
    }

    public /* synthetic */ d(d7 d7Var, d8 d8Var, p69.b bVar, String str) {
        this.CF = (byte) 21;
        this.CH = d7Var;
        this.CK = d8Var;
        this.CG = bVar;
        this.CJ = str;
    }

    public /* synthetic */ d(p69.b bVar, p69.b bVar2, k1.b2 b2Var, p69.b bVar3) {
        this.CF = (byte) 19;
        this.CG = bVar;
        this.CH = bVar2;
        this.CJ = b2Var;
        this.CK = bVar3;
    }

    public /* synthetic */ d(gw gwVar, String str, p69.b bVar, p69.g gVar) {
        this.CF = (byte) 0;
        this.CH = gwVar;
        this.CJ = str;
        this.CG = bVar;
        this.CK = gVar;
    }

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CG = obj4;
    }

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = obj3;
        this.CK = obj4;
    }

    public /* synthetic */ d(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = obj2;
        this.CJ = str;
        this.CK = obj3;
    }

    public /* synthetic */ d(String str, Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CJ = str;
        this.CH = obj;
        this.CG = obj2;
        this.CK = obj3;
    }
}
