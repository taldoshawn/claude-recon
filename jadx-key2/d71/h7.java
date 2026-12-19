package d71;

import android.content.Context;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination;
import com.anthropic.claude.code.remote.bottomsheet.PickerSheetDestination;
import d54.vs;
import d98.cw6;
import d98.dg4;
import e89.s3;
import e89.s6;
import e89.t6;
import f16.bh8;
import f16.bk6;
import f16.bk8;
import f33.br2;
import f33.ct2;
import f33.ct4;
import f33.ct5;
import f34.ts;
import j18.d59;
import j18.x8;
import j84.c70;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h7 implements p69.l {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    public /* synthetic */ h7(h32.s sVar, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CJ = sVar;
        this.CG = obj;
        this.CH = obj2;
        this.CK = obj3;
        this.CL = obj4;
    }

    private final Object B(Object obj, Object obj2, Object obj3, Object obj4) {
        g16.b2 b2Var = (g16.b2) this.CG;
        g25.m mVar = (g25.m) this.CH;
        g12.j jVar = (g12.j) this.CJ;
        g73.b bVar = (g73.b) this.CK;
        h9.c6 c6Var = (h9.c6) this.CL;
        f33.h7 h7Var = new f33.h7((p90.b8) obj, ((ts) ((f16.c2) b2Var.G(f16.c2.class, null))).B((f16.bm) obj3), (e38.fm) b2Var.G(e38.fm.class, null), (c68.b1) b2Var.G(c68.b1.class, null), (g21.k) b2Var.G(g21.k.class, null), mVar, jVar, (g12.b) b2Var.G(g12.b.class, null), bVar, (p69.b) obj2, (f16.l0) obj4);
        List list = (List) c6Var.getValue();
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(f16.cm.CX((f16.bl) it.next(), bVar.B()));
        }
        p52.b7.BB(h7Var.Q, arrayList);
        return h7Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004a  */
    private final Object C(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        List list = (List) this.CG;
        ct5 ct5Var = (ct5) this.CH;
        h14.h3 h3Var = (h14.h3) this.CJ;
        PickerSheetDestination.SubfolderSelection subfolderSelection = (PickerSheetDestination.SubfolderSelection) this.CK;
        ct2 ct2Var = (ct2) this.CL;
        e4.cz czVar = (e4.cz) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iV = g51.d.V(mVar, czVar, iIntValue, iIntValue);
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iV & 145) != 144, iV & 1)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1408c3, bfVar);
            if (!list.isEmpty()) {
                z = ct5Var instanceof ct4;
            }
            g86.w.C(strS, e4.q.B8(e4.q.B5(e4.dn.H(j6.s.CF, 1.0f), czVar), 0.0f, 8.0f, 1), z, null, null, null, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar, bfVar.N(h3Var) | bfVar.N(subfolderSelection) | bfVar.L(ct2Var) | bfVar.N(list), new bh8((Object) h3Var, (Object) subfolderSelection, (Object) ct2Var, (Object) list, (byte) 18)), bfVar, 0, 0, 8184);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object D(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = (String) this.CG;
        p69.k kVar = (p69.k) this.CH;
        k51.jh jhVar = (k51.jh) this.CK;
        g98.d dVar = (g98.d) this.CL;
        p69.b bVar = (p69.b) obj;
        j6.w wVar = (j6.w) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iV = g51.d.V(mVar, wVar, iIntValue, g51.d.G5(mVar, bVar, iIntValue, iIntValue));
        if (g51.d.JF(mVar, iV)) {
            f31.hs.R(str, (String) kVar.invoke(this.CJ, mVar, 0), bVar, e4.dn.H(wVar.TS(jhVar.B()), 1.0f), false, null, dVar, mVar, (iV << 6) & 896, 48);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008f  */
    private final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        p69.b bVar;
        boolean z;
        p69.g gVar = (p69.g) this.CG;
        p69.g gVar2 = (p69.g) this.CH;
        f36.rm rmVar = (f36.rm) this.CJ;
        p69.k kVar = (p69.k) this.CK;
        p69.g gVar3 = (p69.g) this.CL;
        e4.dg dgVar = (e4.dg) obj;
        Integer num = (Integer) obj2;
        int iIntValue = num.intValue();
        h9.m mVar = (h9.m) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        int iS = g51.d.S(mVar, iIntValue, iIntValue2, g51.d.F(mVar, dgVar, iIntValue2, iIntValue2));
        if (g51.d.JF(mVar, iS)) {
            x8 x8Var = (x8) gVar.invoke(num);
            p69.b bVar2 = x8Var != null ? (p69.b) gVar2.invoke(x8Var) : null;
            if (x8Var == null) {
                h9.bf bfVar = (h9.bf) mVar;
                bfVar.CD(1623819595);
                bfVar.Z(false);
                bVar = null;
            } else {
                h9.bf bfVar2 = (h9.bf) mVar;
                bfVar2.CD(1623819596);
                bVar = (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar3) | bfVar2.N(x8Var), new f36.dl(gVar3, x8Var, (byte) 1));
                bfVar2.Z(false);
            }
            p69.b bVar3 = rmVar != null ? (p69.b) rmVar.B.invoke(num) : null;
            if (rmVar != null) {
                z = ((Boolean) rmVar.C.invoke(num)).booleanValue();
            }
            f36.g3.C(dgVar, bVar2, bVar, bVar3, z, false, (g92.t) kVar.invoke(num, mVar, Integer.valueOf((iS >> 3) & 14)), mVar, iS & 14, 16);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object G(Object obj, Object obj2, Object obj3, Object obj4) {
        h35.c2 c2VarC5;
        p69.g gVar = (p69.g) this.CG;
        f36.qf qfVar = (f36.qf) this.CH;
        f36.qg qgVar = (f36.qg) this.CJ;
        bk8 bk8Var = (bk8) this.CK;
        f36.fn fnVar = (f36.fn) this.CL;
        e4.dg dgVar = (e4.dg) obj;
        Integer num = (Integer) obj2;
        int iIntValue = num.intValue();
        h9.m mVar = (h9.m) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        int iS = g51.d.S(mVar, iIntValue, iIntValue2, g51.d.F(mVar, dgVar, iIntValue2, iIntValue2));
        if (g51.d.JF(mVar, iS)) {
            if (qgVar == null) {
                h9.bf bfVar = (h9.bf) mVar;
                bfVar.CD(-1246797458);
                bfVar.Z(false);
                c2VarC5 = null;
            } else {
                h9.bf bfVar2 = (h9.bf) mVar;
                bfVar2.CD(-178766605);
                c2VarC5 = f36.jx.C5(qgVar, (bk6) bk8Var.B.get(iIntValue), bfVar2, 8);
                bfVar2.Z(false);
            }
            f36.fw.BF(dgVar, iIntValue, gVar, qfVar, c2VarC5, (g92.t) fnVar.invoke(num, mVar, Integer.valueOf((iS >> 3) & 14)), mVar, iS & 126);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object H(Object obj, Object obj2, Object obj3, Object obj4) {
        h32.s sVar = (h32.s) this.CJ;
        String str = (String) this.CG;
        h14.bc_ bc_Var = (h14.bc_) this.CH;
        h14.g6 g6Var = (h14.g6) this.CK;
        h9.c6 c6Var = (h9.c6) this.CL;
        e4.cz czVar = (e4.cz) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iV = g51.d.V(mVar, czVar, iIntValue, iIntValue);
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iV & 145) != 144, iV & 1)) {
            h01.bs.P(sVar, str, e4.q.B5(j6.s.CF, czVar), null, null, bfVar, 0, 24);
            bc_Var.B(g6Var, null, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var) | bfVar.N(g6Var), new f25.r(g6Var, c6Var, (byte) 2)), bfVar, 8, 2);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0109  */
    private final Object J(Object obj, Object obj2, Object obj3, Object obj4) {
        h36.c2 c0Var;
        boolean z;
        h36.bn bnVar = (h36.bn) this.CG;
        h36.bp bpVar = (h36.bp) this.CH;
        String str = (String) this.CJ;
        h36.bq bqVar = (h36.bq) this.CK;
        h36.d dVar = (h36.d) this.CL;
        o6.h hVar = (o6.h) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if ((iIntValue & 48) == 0) {
            iIntValue |= ((h9.bf) mVar).H(hVar.CF) ? 32 : 16;
        }
        h9.bf bfVar = (h9.bf) mVar;
        if (!bfVar.C1((iIntValue & 145) != 144, iIntValue & 1)) {
            bfVar.C4();
        } else if (bnVar instanceof h36.bj) {
            bfVar.CD(462708274);
            h36.b.R("", g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141181, bfVar), null, hVar.CF, ((h36.bj) bnVar).B, null, bfVar, ((iIntValue << 6) & 7168) | 6, 36);
            bfVar.Z(false);
        } else if (bnVar instanceof h36.bl) {
            bfVar.CD(462714950);
            String strQ = ((h36.bl) bnVar).B;
            if (strQ == null) {
                strQ = d37.b5.Q(bfVar, 462716844, R.string._0_resource_name_obfuscated_res_0x7f141182, bfVar, false);
            } else {
                bfVar.CD(462716348);
                bfVar.Z(false);
            }
            h36.b.R("", strQ, null, hVar.CF, null, null, bfVar, ((iIntValue << 6) & 7168) | 6, 52);
            bfVar.Z(false);
        } else {
            if (!p70.q.H(bnVar, h36.bk.CH) && !(bnVar instanceof h36.bm)) {
                throw d37.b5.W(462707371, false, bfVar);
            }
            bfVar.CD(462722334);
            if (bpVar != null) {
                bfVar.CD(1459507518);
                String str2 = bpVar.JX;
                p24.b0 b0Var = bpVar.JZ;
                String strB = g25.b4.B(str);
                if (strB.equals("txt")) {
                    c0Var = h36.c1.CH;
                } else {
                    String strG = g25.t.G(strB);
                    boolean zContains = g25.b4.B.contains(strB);
                    boolean z8 = false;
                    if (strG == null && g25.bn.B.contains(strB) && !strB.equals("csv")) {
                        z8 = true;
                    }
                    if (strG != null) {
                        strB = strG;
                    }
                    if (!zContains) {
                        z = z8;
                    }
                    boolean z10 = false;
                    if (strG != null && !zContains) {
                        z10 = true;
                    }
                    c0Var = new h36.c0(strB, z, z10);
                }
                h36.b.B3(str2, b0Var, c0Var, str, bqVar.CN, hVar.CF, 0.0f, bfVar, 32768 | ((iIntValue << 12) & 458752), 64);
                bfVar.Z(false);
            } else {
                bfVar.CD(1459878712);
                h36.b.H(dVar, null, "PreviewTextContent", hVar.CF, bfVar, ((iIntValue << 6) & 7168) | 384, 2);
                bfVar.Z(false);
            }
            bfVar.Z(false);
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    private final Object K(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        boolean zBooleanValue;
        boolean z8;
        h9.c6 c6Var = (h9.c6) this.CG;
        h38.f fVar = (h38.f) this.CH;
        i05.b5 b5Var = (i05.b5) this.CJ;
        h9.cf cfVar = (h9.cf) this.CK;
        h9.c6 c6Var2 = (h9.c6) this.CL;
        o6.h hVar = (o6.h) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        p51.b2 b2Var = p51.b2.B;
        if ((iIntValue & 48) == 0) {
            iIntValue |= ((h9.bf) mVar).H(hVar.CF) ? 32 : 16;
        }
        h9.bf bfVar = (h9.bf) mVar;
        if (!bfVar.C1((iIntValue & 145) != 144, iIntValue & 1)) {
            bfVar.C4();
            return b2Var;
        }
        boolean zC = h14.h8.C(bfVar);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            if (!zC) {
                z8 = ((Boolean) c6Var.getValue()).booleanValue() ? false : true;
            }
            objBV = Boolean.valueOf(z8);
            bfVar.CQ(objBV);
        }
        boolean zBooleanValue2 = ((Boolean) objBV).booleanValue();
        h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new h35.b9(c6Var, (byte) 3)), bfVar);
        if (((Boolean) ((p69.b) bfVar.Q(k67.gg.C)).invoke()).booleanValue()) {
            bfVar.CD(-256590973);
            bfVar.Z(false);
            z = true;
        } else {
            bfVar.CD(-146824016);
            if (((Boolean) bfVar.Q(l07.j.F)).booleanValue()) {
                bfVar.CD(-146822001);
                z = !((Collection) bfVar.Q(k51.gc.F)).isEmpty();
                bfVar.Z(false);
            } else {
                bfVar.CD(-256513498);
                bfVar.Z(false);
                z = false;
            }
            bfVar.Z(false);
        }
        if (z) {
            bfVar.CD(-256330593);
            bfVar.Z(false);
        } else {
            bfVar.CD(-256472821);
            h9.j.J(b2Var, (p69.g) g51.r.C(bfVar, false, new h03.c2(cfVar, (byte) 8)), bfVar);
            bfVar.Z(false);
        }
        i05.d7 d7Var = (i05.d7) c6Var2.getValue();
        if (d7Var == null) {
            bfVar.CD(-146815157);
            d7Var = (i05.d7) fVar.invoke(bfVar, 0);
        } else {
            bfVar.CD(-146815591);
        }
        bfVar.Z(false);
        boolean z10 = false;
        j6.w wVarBB = e4.q.BB(e4.dn.F(j6.s.CF, 1.0f), 0.0f, 0.0f, 0.0f, hVar.CF, 7);
        if (((i05.d7) c6Var2.getValue()) != null) {
            bfVar.CD(-146810070);
            zBooleanValue = ((Boolean) bfVar.Q(l07.j.F)).booleanValue();
            bfVar.Z(false);
        } else {
            bfVar.CD(-256143637);
            bfVar.Z(false);
            zBooleanValue = false;
        }
        if (zBooleanValue && !zC) {
            z10 = true;
        }
        d7Var.B(wVarBB, zBooleanValue2, z10, bfVar, 48);
        p69.b bVar = (p69.b) bfVar.Q(h14.h8.G);
        if (!g90.bg.G(bfVar)) {
            bfVar.CD(-255849473);
            bfVar.Z(false);
            return b2Var;
        }
        bfVar.CD(-146802277);
        p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.L(bVar), new h14.bp(bVar, (byte) 14));
        i9.d dVar = h02.r.C;
        if (dVar == null) {
            dVar = new i9.d(1538777172, new h14.hp((byte) 6), false);
            h02.r.C = dVar;
        }
        i05.b4.C(b5Var, bVar2, null, dVar, bfVar, 3072, 4);
        bfVar.Z(false);
        return b2Var;
    }

    private final Object L(Object obj, Object obj2, Object obj3, Object obj4) {
        h32.s sVar = (h32.s) this.CJ;
        p69.b bVar = (p69.b) this.CG;
        h93.cg cgVar = (h93.cg) this.CH;
        Context context = (Context) this.CK;
        String str = (String) this.CL;
        e4.cz czVar = (e4.cz) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iV = g51.d.V(mVar, czVar, iIntValue, iIntValue);
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iV & 145) != 144, iV & 1)) {
            h93.b5.C(sVar, (h93.b6) bVar.invoke(), e4.q.B5(j6.s.CF, czVar), (p69.g) g51.r.C(bfVar, bfVar.L(cgVar) | bfVar.N(context) | bfVar.L(str) | bfVar.L(sVar), new h50.bj((Object) cgVar, (Object) context, (Object) str, (Object) sVar, (byte) 8)), bfVar, 0);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object M(Object obj, Object obj2, Object obj3, Object obj4) {
        i70.w wVar = (i70.w) this.CG;
        i70.cq cqVar = (i70.cq) this.CH;
        h14.h3 h3Var = (h14.h3) this.CJ;
        i64.g gVar = (i64.g) this.CK;
        i64.l lVar = (i64.l) this.CL;
        e4.cz czVar = (e4.cz) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iV = g51.d.V(mVar, czVar, iIntValue, iIntValue);
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iV & 145) != 144, iV & 1)) {
            h14.g1 g1Var = h14.g1.B;
            h14.dv.C(czVar, d5.t.K(j6.s.CF, h14.g1.L(bfVar), k3.k.C), 0.0f, 0.0f, i9.k.G(-994463859, new f39.b3((Object) wVar, (Object) cqVar, (Object) h3Var, (Object) gVar, (Object) lVar, (byte) 29), bfVar), bfVar, ((iV >> 3) & 14) | 24576, 12);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object N(Object obj, Object obj2, Object obj3, Object obj4) {
        i70.w wVar = (i70.w) this.CG;
        i70.cq cqVar = (i70.cq) this.CH;
        h14.g6 g6Var = (h14.g6) this.CJ;
        i64.g gVar = (i64.g) this.CK;
        i64.l lVar = (i64.l) this.CL;
        e4.cz czVar = (e4.cz) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iV = g51.d.V(mVar, czVar, iIntValue, iIntValue);
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iV & 145) != 144, iV & 1)) {
            h14.g1 g1Var = h14.g1.B;
            h14.dv.C(czVar, d5.t.K(j6.s.CF, h14.g1.L(bfVar), k3.k.C), 0.0f, 0.0f, i9.k.G(-1500940802, new i70.d2((Object) wVar, (Object) cqVar, (Object) g6Var, (Object) gVar, (Object) lVar, (byte) 0), bfVar), bfVar, ((iV >> 3) & 14) | 24576, 12);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object P(Object obj, Object obj2, Object obj3, Object obj4) {
        i78.f fVar = (i78.f) this.CG;
        h0.jh jhVar = (h0.jh) this.CH;
        h14.g6 g6Var = (h14.g6) this.CJ;
        p69.b bVar = (p69.b) this.CK;
        k51.c8 c8Var = (k51.c8) this.CL;
        e4.cz czVar = (e4.cz) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iV = g51.d.V(mVar, czVar, iIntValue, iIntValue);
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iV & 145) != 144, iV & 1)) {
            f89.p.D(fVar.CM, jhVar, bfVar, 48);
            fVar.K8.B(g6Var, null, null, bfVar, 8, 6);
            i3.b.K(fVar.CL, (p69.j) g51.r.C(bfVar, bfVar.L(bVar) | bfVar.N(g6Var), new g80.m((Object) bVar, (Object) g6Var, (byte) 12)), bfVar, 0);
            g51.h.B(bfVar, e4.q.B5(j6.s.CF, czVar), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            k51.b4.H(c8Var, false, i9.k.G(626650716, new h95.bj(fVar, g6Var, (byte) 11), bfVar), bfVar, 392, 2);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object Q(Object obj, Object obj2, Object obj3, Object obj4) {
        c68.b1 b1Var = (c68.b1) this.CG;
        p69.b bVar = (p69.b) this.CH;
        j23.m mVar = (j23.m) this.CJ;
        p69.g gVar = (p69.g) this.CK;
        p69.g gVar2 = (p69.g) this.CL;
        e4.b7 b7Var = (e4.b7) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        h9.m mVar2 = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iW = g51.d.W(mVar2, zBooleanValue, iIntValue, g51.d.F(mVar2, b7Var, iIntValue, iIntValue));
        if (!g51.d.JF(mVar2, iW)) {
            ((h9.bf) mVar2).C4();
        } else if (zBooleanValue) {
            h9.bf bfVar = (h9.bf) mVar2;
            bfVar.CD(-2062239754);
            j23.b3.R(b7Var, (p69.b) g51.r.C(bfVar, bfVar.N(b1Var) | bfVar.L(bVar), new vs(b1Var, bVar, (byte) 8)), ((Boolean) mVar.CP.getValue()).booleanValue(), (i62.c2) mVar.K1.getValue(), mVar.NZ(), mVar.CG.G().T, (p69.b) g51.r.C(bfVar, bfVar.L(mVar), new j23.k(mVar, (byte) 1)), mVar.P0(), mVar.CM, (j23.b8) mVar.K3.getValue(), gVar, gVar2, bfVar, iW & 14, 0);
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar2;
            bfVar2.CD(-2061228255);
            g66.bg bgVar = mVar.CG;
            g66.bg bgVar2 = mVar.CG;
            c78.g1 g1VarG = c78.cf.G(bgVar.G());
            c78.fc fcVar = bgVar2.G().G;
            String str = bgVar2.G().H;
            c78.f8 f8Var = bgVar2.G().K;
            j23.b4 b4Var = new j23.b4(g1VarG, fcVar, str, f8Var != null ? f8Var.G : null);
            j23.b4 b4Var2 = (j23.b4) k58.dm.L(new Object[0], b4Var, (p69.b) g51.r.C(bfVar2, bfVar2.L(b4Var), new i99.cj((Object) b4Var, (byte) 18)), bfVar2);
            j23.b3.B1(b7Var, b4Var2.JX, b4Var2.JZ, mVar.P0(), b4Var2.K0, b4Var2.K1, mVar.CM, (p69.b) g51.r.C(bfVar2, bfVar2.L(mVar), new j23.k(mVar, (byte) 2)), (i62.c2) mVar.K1.getValue(), mVar.NZ(), bgVar2.G().T, (p69.b) g51.r.C(bfVar2, bfVar2.L(mVar), new j23.k(mVar, (byte) 3)), (j23.b8) mVar.K3.getValue(), (p69.b) g51.r.C(bfVar2, bfVar2.N(b1Var) | bfVar2.L(bVar), new vs(b1Var, bVar, (byte) 9)), gVar, gVar2, bfVar2, iW & 14, 0);
            bfVar2.Z(false);
        }
        return p51.b2.B;
    }

    private final Object R(Object obj, Object obj2, Object obj3, Object obj4) {
        List list = (List) this.CG;
        j25.k kVar = (j25.k) this.CH;
        h9.c6 c6Var = (h9.c6) this.CJ;
        p69.b bVar = (p69.b) this.CK;
        String str = (String) this.CL;
        e4.cz czVar = (e4.cz) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        int iV = g51.d.V(mVar, czVar, iIntValue, iIntValue);
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iV & 145) != 144, iV & 1)) {
            i94.ch.M(czVar, list, kVar.B, (p69.g) g51.r.C(bfVar, bfVar.L(c6Var), new j24.bj(c6Var, (byte) 16)), bVar, bfVar, ((iV >> 3) & 14) | 24576);
            if (str != null) {
                bfVar.CD(139170319);
                j93.b3 b3Var = j93.b4.B;
                h0.kt.C(str, e4.q.BB(e4.q.B5(j6.s.CF, czVar), 0.0f, 12.0f, 0.0f, 0.0f, 13), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131064);
                bfVar.Z(false);
            } else {
                bfVar.CD(139420489);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object S(Object obj, Object obj2, Object obj3, Object obj4) {
        k09.cj cjVar = (k09.cj) this.CG;
        ArrayList arrayList = (ArrayList) this.CH;
        k09.cg cgVar = (k09.cg) this.CJ;
        k00.v vVar = (k00.v) this.CK;
        String str = (String) this.CL;
        o6.h hVar = (o6.h) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if ((iIntValue & 48) == 0) {
            iIntValue |= ((h9.bf) mVar).H(hVar.CF) ? 32 : 16;
        }
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 145) != 144, iIntValue & 1)) {
            int iOrdinal = cjVar.J.ordinal();
            byte b = 0;
            if (iOrdinal == 0) {
                bfVar.CD(1889773553);
                j77.ck.B0(0, 2, bfVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14109a, bfVar), null);
                bfVar.Z(false);
            } else if (iOrdinal == 1) {
                bfVar.CD(1889777166);
                j77.ck.B0(0, 2, bfVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14110a, bfVar), null);
                bfVar.Z(false);
            } else if (iOrdinal == 3) {
                bfVar.CD(-1546211761);
                j77.ck.B8(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141115, bfVar), null, null, bfVar, 0, 6);
                bfVar.CD(1889790484);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = arrayList.get(i);
                    i++;
                    k09.d6 d6Var = (k09.d6) obj5;
                    j77.ck.C(d6Var, vVar, null, i9.k.G(1440687776, new k00.b9(d6Var, b), bfVar), bfVar, 3136, 4);
                }
                bfVar.Z(false);
                j77.ck.W(bfVar, 0);
                bfVar.Z(false);
            } else if (iOrdinal != 4) {
                bfVar.CD(1889797833);
                if (o6.h.D(hVar.CF, k67.bc_.J(560, bfVar)) >= 0) {
                    bfVar.CD(-1545784054);
                    g51.h.B(bfVar, j6.s.CF, e4.dc.B(e4.q.B, j6.c.JX, bfVar, 0));
                    k09.d6 d6Var2 = (k09.d6) p52.b2.C3(arrayList);
                    if (1.0f <= 0.0d) {
                        e5.b.B("invalid weight; must be greater than zero");
                    }
                    float f = Float.MAX_VALUE;
                    if (1.0f <= Float.MAX_VALUE) {
                        f = 1.0f;
                    }
                    j78.cf.D(d6Var2, cgVar, vVar, new e4.cj(f, true), bfVar, 512, 0);
                    if (1.0f <= 0.0d) {
                        e5.b.B("invalid weight; must be greater than zero");
                    }
                    float f22 = Float.MAX_VALUE;
                    if (1.0f <= Float.MAX_VALUE) {
                        f22 = 1.0f;
                    }
                    g51.h.B(bfVar, e4.q.BB(new e4.cj(f22, true), 0.0f, j77.ck.CL(4.0f, bfVar, 0), 0.0f, 0.0f, 13), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
                    j78.cf.B1(cgVar, cjVar, str, vVar, bfVar, 4096);
                    h0.ct.B5(bfVar, true, true, false);
                } else {
                    bfVar.CD(-1545493150);
                    j78.cf.D((k09.d6) p52.b2.C3(arrayList), cgVar, vVar, null, bfVar, 512, 8);
                    j78.cf.B1(cgVar, cjVar, str, vVar, bfVar, 4096);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(1889780818);
                j77.ck.B0(0, 2, bfVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14111a, bfVar), null);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object T(Object obj, Object obj2, Object obj3, Object obj4) {
        Integer num = (Integer) this.CG;
        p51.k kVar = (p51.k) this.CH;
        Double d = (Double) this.CJ;
        k09.dq dqVar = (k09.dq) this.CK;
        c70 c70Var = (c70) this.CL;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 129) != 128, iIntValue & 1)) {
            if (num == null) {
                bfVar.CD(-1119639531);
            } else {
                bfVar.CD(-1119639530);
                j77.ck.BL(g98.d.F.GD, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1410a0, bfVar), j77.f7.BQ(num.intValue(), bfVar), false, null, null, null, bfVar, 0, 120);
            }
            bfVar.Z(false);
            if (kVar == null) {
                bfVar.CD(-1119516988);
            } else {
                bfVar.CD(-1119516987);
                j77.ck.BL(g98.d.F.KD, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1410d4, bfVar), j77.f7.C6(kVar, bfVar), false, null, null, null, bfVar, 0, 120);
            }
            bfVar.Z(false);
            if (d == null) {
                bfVar.CD(-1119377457);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1119377456);
                double dDoubleValue = d.doubleValue();
                g98.d dVar = g98.d.F.MD;
                g35.h hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14111d);
                k09.f3 f3Var = dqVar.D;
                if (!(f3Var != null ? p70.q.H(f3Var.C, Boolean.TRUE) : false)) {
                    hVar = null;
                }
                j77.f7.G(dVar, R.string._0_resource_name_obfuscated_res_0x7f14111e, dDoubleValue, hVar, null, bfVar, 0, 16);
                bfVar.Z(false);
            }
            j77.f7.R(dqVar, c70Var, bfVar, 0);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0300  */
    /* JADX WARN: Code duplicated, block: B:127:0x0357  */
    /* JADX WARN: Code duplicated, block: B:204:0x0546  */
    /* JADX WARN: Code duplicated, block: B:224:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:272:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:311:0x090e  */
    /* JADX WARN: Code duplicated, block: B:313:0x0914  */
    /* JADX WARN: Code duplicated, block: B:335:0x0980  */
    /* JADX WARN: Code duplicated, block: B:386:0x0bae  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:77:0x0280  */
    /* JADX WARN: Code duplicated, block: B:91:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:99:0x02eb  */
    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        Object objB;
        i9.d dVarG;
        boolean z8;
        e89.rs rsVar;
        i9.d dVarG2;
        boolean z10;
        j6.w wVarB6;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        e52.q qVar;
        boolean z15;
        boolean z16;
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        h9.bs bsVar = h9.l.B;
        p51.b2 b2Var = p51.b2.B;
        Object obj5 = this.CL;
        Object obj6 = this.CK;
        Object obj7 = this.CJ;
        Object obj8 = this.CH;
        Object obj9 = this.CG;
        byte b44 = 0;
        final byte b56 = 0;
        Class cls = null;
        int i = 0;
        switch (b) {
            case 0:
                d69.g9 g9Var = (d69.g9) obj9;
                c79.cw.b bVar = (c79.cw.b) obj8;
                h32.s sVar2 = (h32.s) obj7;
                g3.w wVar = (g3.w) obj6;
                g3.w wVar2 = (g3.w) obj5;
                e4.cz czVar = (e4.cz) obj2;
                h9.m mVar = (h9.m) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                int iV = g51.d.V(mVar, czVar, iIntValue, iIntValue);
                h9.bf bfVar = (h9.bf) mVar;
                if (bfVar.C1((iV & 145) != 144, iV & 1)) {
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14241e, bfVar);
                    if (!((Boolean) g9Var.J.getValue()).booleanValue()) {
                        z = ((Boolean) g9Var.K.getValue()).booleanValue();
                    }
                    h01.bs.Q(null, strS, z, false, true, (p69.b) g51.r.C(bfVar, bfVar.L(g9Var) | bfVar.N(bVar) | bfVar.L(sVar2) | bfVar.L(wVar) | bfVar.L(wVar2), new c68.b2(g9Var, bVar, sVar2, wVar, wVar2, (byte) 25)), e4.q.B5(sVar, czVar), false, bfVar, 27654, 128);
                } else {
                    bfVar.C4();
                }
                return b2Var;
            case 1:
                d77.h hVar = (d77.h) obj9;
                p69.g gVar = (p69.g) obj8;
                h99.f fVar = (h99.f) obj7;
                p69.b bVar2 = (p69.b) obj6;
                p69.b bVar3 = (p69.b) obj5;
                d73.b bVar4 = (d73.b) obj;
                j6.w wVar3 = (j6.w) obj2;
                h9.m mVar2 = (h9.m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                int iV2 = g51.d.V(mVar2, wVar3, iIntValue2, g51.d.F(mVar2, bVar4, iIntValue2, iIntValue2));
                if (g51.d.JF(mVar2, iV2)) {
                    g51.h.B(mVar2, sVar, e4.b5.B(e4.q.D, j6.c.K1, mVar2, 0));
                    d77.dv.Z(hVar, mVar2, 0);
                    boolean z17 = true;
                    e4.cj cjVar = new e4.cj(1.0f, true);
                    if (h14.h8.C(mVar2)) {
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        bfVar2.CD(-294064664);
                        bfVar2.Z(false);
                    } else {
                        h9.bf bfVar3 = (h9.bf) mVar2;
                        bfVar3.CD(-425127456);
                        z17 = bfVar3.Q(l07.j.C) != null;
                        bfVar3.Z(false);
                    }
                    g51.h.B(mVar2, k56.b.BG(cjVar, z17, gVar), e4.z.D(j6.c.CF, false));
                    d77.bz bzVarPM = hVar.PM();
                    String str = hVar.CH;
                    d77.c0 c0Var = hVar.K5;
                    h9.bf bfVar4 = (h9.bf) mVar2;
                    int i24 = 1;
                    q67.f.D(bVar4, bzVarPM, str, fVar, hVar.K6, wVar3, (p69.b) g51.r.C(mVar2, bfVar4.L(hVar) | bfVar4.L(bVar2), new d77.t(hVar, bVar2, (byte) 2)), (p69.g) ((p70.m) g51.r.C(mVar2, bfVar4.N(c0Var), new d72.mw(i24, c0Var, cls, "", "92799e90b040", i, (byte) 3))), (p69.b) g51.r.C(mVar2, bfVar4.L(hVar), new d77.f(hVar, (byte) 16)), bVar3, (p69.g) ((p70.m) g51.r.C(mVar2, bfVar4.L(hVar), new d72.mw(i24, hVar, cls, "", "69973e2a2a41", i, (byte) 4))), mVar2, (iV2 & 14) | 36864 | ((iV2 << 12) & 458752), 0);
                    bfVar4.Z(true);
                    bfVar4.Z(true);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 2:
                d98.mm mmVar = (d98.mm) obj9;
                p90.b8 b8Var = (p90.b8) obj8;
                l08.j jVar = (l08.j) obj7;
                h9.c6 c6Var = (h9.c6) obj6;
                h9.c6 c6Var2 = (h9.c6) obj5;
                final com.anthropic.claude.chat.bottomsheet.fc fcVar = (com.anthropic.claude.chat.bottomsheet.fc) obj;
                final ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination = (ChatScreenModalBottomSheetDestination) obj2;
                int iIntValue3 = ((Integer) obj4).intValue();
                h9.bf bfVar5 = (h9.bf) ((h9.m) obj3);
                bfVar5.CD(579023798);
                byte b78 = 0;
                p69.b bVar5 = null;
                if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewSources) {
                    bfVar5.CD(1109394578);
                    p69.g gVar2 = (p69.g) c6Var2.getValue();
                    bfVar5.CD(215612257);
                    c85.b bVar6 = (c85.b) mmVar.W1.C().B().get(((ChatScreenModalBottomSheetDestination.ViewSources) chatScreenModalBottomSheetDestination).B);
                    if (bVar6 == null) {
                        objB = new h14.fx();
                        if (!mmVar.Q2.K() && !mmVar.R7()) {
                            objB = null;
                        }
                        bfVar5.Z(false);
                    } else {
                        List listD2 = d98.cz.D2(bVar6, bfVar5);
                        l01.b.D((p69.g) g51.r.C(bfVar5, bfVar5.L(mmVar) | bfVar5.N(listD2), new com.anthropic.claude.chat.bottomsheet.f8(mmVar, listD2)), bfVar5, 0);
                        objB = new h14.d9(h02.g.C2(listD2.size(), bfVar5), 0, null, null, null, null, null, false, false, false, null, false, null, null, false, new i9.d(913595919, new h29.bl((Object) listD2, g51.r.C(bfVar5, bfVar5.L(mmVar), new d98.j4(mmVar, (byte) 9)), (p69.g) g51.r.C(bfVar5, bfVar5.L(mmVar) | bfVar5.L(gVar2), new e00.l1(mmVar, gVar2, (byte) 1)), (byte) 7), true), 262014);
                        bfVar5.Z(false);
                    }
                    bfVar5.Z(false);
                } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewLink) {
                    bfVar5.CD(1109553422);
                    ChatScreenModalBottomSheetDestination.PreviewLink previewLink = (ChatScreenModalBottomSheetDestination.PreviewLink) chatScreenModalBottomSheetDestination;
                    p69.g gVar3 = (p69.g) c6Var2.getValue();
                    m4.cg cgVar = (m4.cg) bfVar5.Q(m4.cm.F);
                    k09.lq lqVar = previewLink.B;
                    String str2 = previewLink.C;
                    if (str2 == null) {
                        str2 = lqVar.B;
                    }
                    k09.lq lqVarB = k09.lq.B(lqVar, str2, null, null, null, 254);
                    objB = new h14.d9(g35.f.N(R.plurals._0_resource_name_obfuscated_res_0x7f120117, 1, bfVar5), 0, null, null, null, null, null, false, false, false, null, false, null, null, false, i9.k.G(-1782730122, new d47.bd((Object) lqVarB, g51.r.C(bfVar5, bfVar5.N(cgVar) | bfVar5.L(lqVarB) | bfVar5.N(b8Var) | bfVar5.L(mmVar), new e00.l3(cgVar, lqVarB, b8Var, mmVar, b78)), g51.r.C(bfVar5, bfVar5.L(mmVar) | bfVar5.L(lqVarB), new e00.l4(mmVar, lqVarB, b44)), g51.r.C(bfVar5, bfVar5.L(gVar3) | bfVar5.L(lqVarB), new e00.l5(gVar3, lqVarB, (byte) 0)), (byte) 24), bfVar5), 261118);
                    bfVar5.Z(false);
                } else {
                    h9.bf bfVar6 = bfVar5;
                    bfVar5.CD(1109652591);
                    objB = (h14.d9) c6Var.getValue();
                    e89.rs rsVar2 = mmVar.B00;
                    e92.dl dlVar = mmVar.Q2;
                    boolean zEquals = chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SessionDetails.INSTANCE);
                    h14.fx fxVar = com.anthropic.claude.chat.bottomsheet.cf.B;
                    if (zEquals) {
                        bfVar6.CD(-1913823013);
                        bfVar6.Z(false);
                        if (objB == null) {
                            objB = fxVar;
                        }
                    } else {
                        objB = null;
                        if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.SessionEdits) {
                            bfVar6.CD(-1913719566);
                            if (rsVar2 != null) {
                                rsVar = rsVar2;
                                if (mmVar.R5() == null && !mmVar.R4()) {
                                    rsVar = null;
                                }
                            } else {
                                rsVar = null;
                            }
                            if (rsVar != null) {
                                bfVar6.CD(-1913604711);
                                bfVar6.CD(1323748360);
                                Object objBV = bfVar5.BV();
                                if (objBV == bsVar) {
                                    objBV = h0.ct.B0(bfVar5);
                                }
                                m3.cf cfVar = (m3.cf) objBV;
                                s6 s6VarC6 = rsVar.C6(null, bfVar6, 6);
                                if (cfVar.B == null || fcVar.C(chatScreenModalBottomSheetDestination)) {
                                    cfVar.B = s6VarC6;
                                }
                                bfVar6.Z(false);
                                Object obj10 = cfVar.B;
                                if (obj10 != null) {
                                    s6 s6Var = (s6) obj10;
                                    dg4 dg4VarR5 = mmVar.R5();
                                    boolean zF3 = mmVar.F3();
                                    byte b88 = 1;
                                    p69.b bVar7 = (p69.b) ((p70.m) g51.r.C(bfVar5, bfVar6.N(jVar), new e00.fr(0, jVar, null, "", "c1bebb4ca5f4", 1, (byte) 9)));
                                    i9.d dVarG3 = i9.k.G(101845035, new d47.bd((Object) chatScreenModalBottomSheetDestination, (Object) mmVar, (Object) rsVar, (Object) jVar, (byte) 21), bfVar5);
                                    String strQ = s6Var.B;
                                    bfVar6 = bfVar5;
                                    Object obj11 = null;
                                    if (strQ == null) {
                                        strQ = d37.b5.Q(bfVar5, -1146563634, R.string._0_resource_name_obfuscated_res_0x7f142252, bfVar5, false);
                                    } else {
                                        bfVar5.CD(-1146564037);
                                        bfVar5.Z(false);
                                    }
                                    h14.d9 d9VarBP = d72.nw.BP(strQ, zF3, d72.n5.CP(s6Var, dg4VarR5), dVarG3, 24);
                                    p69.j jVar2 = s6Var.D;
                                    g82.m mVar3 = jVar2 != null ? new g82.m(3, obj11, jVar2) : null;
                                    p69.k kVar = s6Var.G;
                                    if (kVar == null) {
                                        bfVar6.CD(-1183496577);
                                        bfVar6.Z(false);
                                        dVarG2 = null;
                                    } else {
                                        bfVar6.CD(-1183496576);
                                        dVarG2 = i9.k.G(1275523037, new e00.kz(b88, bVar7, kVar), bfVar6);
                                        bfVar6.Z(false);
                                    }
                                    p69.b bVar8 = s6Var.F;
                                    boolean z18 = bVar8 != null;
                                    if (bVar8 == null) {
                                        bfVar6.CD(-1183334881);
                                        bfVar6.Z(false);
                                    } else {
                                        bfVar6.CD(-1183334880);
                                        bVar5 = (p69.b) g51.r.C(bfVar6, bfVar6.L(bVar8), new e00.hr(bVar8, (byte) 1));
                                        bfVar6.Z(false);
                                    }
                                    objB = h14.d9.B(d9VarBP, null, null, mVar3, dVarG2, true, z18, bVar5, false, null, 517279);
                                    bfVar6.Z(false);
                                } else {
                                    p99.d.Q("Required value was null.");
                                }
                                return objB;
                            }
                            bfVar6.CD(-1913604712);
                            bfVar6.Z(false);
                            if (objB == null) {
                                if (dlVar.K()) {
                                    if (p70.q.H(rsVar2 != null ? rsVar2.C1() : null, s3.CH)) {
                                        if (!mmVar.R7()) {
                                            fxVar = null;
                                        }
                                    }
                                } else if (!mmVar.R7()) {
                                    fxVar = null;
                                }
                                objB = fxVar;
                            }
                            bfVar6.Z(false);
                        } else if (chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.BackgroundTasks.INSTANCE)) {
                            bfVar6.CD(-1912934274);
                            e89.b9 b9Var = mmVar.B01;
                            if (b9Var == null) {
                                bfVar6.CD(-1912899121);
                                bfVar6.Z(false);
                                objB = null;
                            } else {
                                bfVar6.CD(-1912899120);
                                String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b0c, bfVar6);
                                boolean zF4 = mmVar.F3();
                                int i39 = (iIntValue3 & 14) ^ 6;
                                p69.g gVar4 = (p69.g) g51.r.C(bfVar6, (i39 > 4 && bfVar6.L(fcVar)) || (iIntValue3 & 6) == 4, new p69.g() { // from class: e00.fk
                                    @Override // p69.g
                                    public final Object invoke(Object obj12) {
                                        byte b100 = b56;
                                        ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination2 = chatScreenModalBottomSheetDestination;
                                        com.anthropic.claude.chat.bottomsheet.fc fcVar2 = fcVar;
                                        switch (b100) {
                                            case 0:
                                                fcVar2.D(new CollapsedToolsSheetDestination.HostPage(new ChatScreenModalBottomSheetDestination.BackgroundTask((String) obj12)), chatScreenModalBottomSheetDestination2);
                                                return p51.b2.B;
                                            default:
                                                e65.c6 c6Var3 = (e65.c6) obj12;
                                                fx fxVar2 = fcVar2.H;
                                                boolean z19 = false;
                                                if (fxVar2 != null && fcVar2.D((CollapsedToolsSheetDestination) fxVar2.invoke(c6Var3), chatScreenModalBottomSheetDestination2)) {
                                                    z19 = true;
                                                }
                                                return Boolean.valueOf(z19);
                                        }
                                    }
                                });
                                if (i39 <= 4 || !bfVar6.L(fcVar)) {
                                    z8 = (iIntValue3 & 6) == 4;
                                }
                                final byte b100 = 1;
                                objB = h14.d9.B(d72.nw.BP(strS2, zF4, null, com.anthropic.claude.chat.bottomsheet.cf.Q(mmVar, b9Var, gVar4, (p69.g) g51.r.C(bfVar6, z8, new p69.g() { // from class: e00.fk
                                    @Override // p69.g
                                    public final Object invoke(Object obj12) {
                                        byte b101 = b100;
                                        ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination2 = chatScreenModalBottomSheetDestination;
                                        com.anthropic.claude.chat.bottomsheet.fc fcVar2 = fcVar;
                                        switch (b101) {
                                            case 0:
                                                fcVar2.D(new CollapsedToolsSheetDestination.HostPage(new ChatScreenModalBottomSheetDestination.BackgroundTask((String) obj12)), chatScreenModalBottomSheetDestination2);
                                                return p51.b2.B;
                                            default:
                                                e65.c6 c6Var3 = (e65.c6) obj12;
                                                fx fxVar2 = fcVar2.H;
                                                boolean z19 = false;
                                                if (fxVar2 != null && fcVar2.D((CollapsedToolsSheetDestination) fxVar2.invoke(c6Var3), chatScreenModalBottomSheetDestination2)) {
                                                    z19 = true;
                                                }
                                                return Boolean.valueOf(z19);
                                        }
                                    }
                                }), bfVar6, 0), 28), null, null, null, null, fcVar.B == null, false, null, true, null, 392959);
                                bfVar6.Z(false);
                            }
                            if (objB == null) {
                                objB = fxVar;
                            }
                            bfVar6.Z(false);
                        } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.BackgroundTask) {
                            bfVar6.CD(-1912257730);
                            b16.b9 b9VarP = com.anthropic.claude.chat.bottomsheet.cf.P((ChatScreenModalBottomSheetDestination.BackgroundTask) chatScreenModalBottomSheetDestination, mmVar, bfVar6);
                            if (b9VarP == null) {
                                bfVar6.CD(-1912223352);
                                bfVar6.Z(false);
                            } else {
                                bfVar6.CD(-1912223351);
                                String str3 = (String) b9VarP.CG;
                                boolean zF5 = mmVar.F3();
                                String str4 = (String) b9VarP.CH;
                                if (str4 == null) {
                                    bfVar6.CD(-371490657);
                                    bfVar6.Z(false);
                                    dVarG = null;
                                } else {
                                    bfVar6.CD(-371490656);
                                    dVarG = i9.k.G(-145873798, new d52.b6(str4, (byte) 28), bfVar6);
                                    bfVar6.Z(false);
                                }
                                objB = h14.d9.B(d72.nw.BN(str3, zF5, dVarG, (p83.f) b9VarP.CJ, (p69.j) b9VarP.CK, (i9.d) b9VarP.CL), null, null, null, null, false, false, null, b9VarP.CF, null, 393215);
                                bfVar6.Z(false);
                            }
                            if (objB == null) {
                                if (!dlVar.K() && !mmVar.R7()) {
                                    fxVar = null;
                                }
                                objB = fxVar;
                            }
                            bfVar6.Z(false);
                        } else {
                            bfVar6.CD(1323800444);
                            bfVar6.Z(false);
                            objB = fxVar;
                        }
                    }
                    bfVar5.Z(false);
                }
                bfVar5.Z(false);
                return objB;
            case 3:
                p69.b bVar9 = (p69.b) obj9;
                p69.b bVar10 = (p69.b) obj8;
                e29.bd bdVar = (e29.bd) obj7;
                h9.c6 c6Var3 = (h9.c6) obj6;
                h9.c6 c6Var4 = (h9.c6) obj5;
                e29.bc_ bc_Var = (e29.bc_) obj2;
                h9.m mVar4 = (h9.m) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= (iIntValue4 & 64) == 0 ? ((h9.bf) mVar4).L(bc_Var) : ((h9.bf) mVar4).N(bc_Var) ? 32 : 16;
                }
                h9.bf bfVar7 = (h9.bf) mVar4;
                if (!bfVar7.C1((iIntValue4 & 145) != 144, iIntValue4 & 1)) {
                    bfVar7.C4();
                } else if (bc_Var instanceof e29.bb) {
                    bfVar7.CD(-674914468);
                    t6 t6VarCJ = d72.nx.CJ((e29.bb) bc_Var, bfVar7);
                    f07.t.V(t6VarCJ.B, null, 0, t6VarCJ.D, null, null, 0L, bfVar7, 0, 118);
                    bfVar7.Z(false);
                } else if (bc_Var instanceof e29.b2) {
                    bfVar7.CD(532421824);
                    f07.t.V(g35.f.S(((e29.b2) bc_Var).B, bfVar7), null, 0, null, null, null, 0L, bfVar7, 0, 126);
                    bfVar7.Z(false);
                } else if (bc_Var instanceof e29.b5) {
                    bfVar7.CD(532425836);
                    String strS3 = g35.f.S(((e29.b5) bc_Var).B, bfVar7);
                    j6.w wVarC = k0.l.C(sVar, 0.0f);
                    Object objBV2 = bfVar7.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = new d50.v((byte) 19);
                        bfVar7.CQ(objBV2);
                    }
                    f07.t.V(strS3, n1.x.B(wVarC, (p69.g) objBV2), 0, null, null, null, 0L, bfVar7, 0, 124);
                    bfVar7.Z(false);
                } else {
                    boolean z19 = bc_Var instanceof e29.b4;
                    if (z19 && !d72.nx.BS(bc_Var)) {
                        bfVar7.CD(532431926);
                        d72.pf.B5(((e29.b4) bc_Var).JG(), bVar9, null, null, false, bfVar7, 0, 28);
                        bfVar7.Z(false);
                    } else if (bc_Var instanceof e29.b6) {
                        bfVar7.CD(532435918);
                        e29.b6 b6Var = (e29.b6) bc_Var;
                        if (b6Var.C) {
                            bfVar7.CD(-674333404);
                            d72.pf.B2(b6Var.B, d72.nx.BM(bfVar7), 2, null, null, bfVar7, 384, 24);
                            bfVar7.Z(false);
                        } else {
                            bfVar7.CD(-674176017);
                            f07.t.V(b6Var.B, null, 2, null, null, null, 0L, bfVar7, 384, 122);
                            bfVar7.Z(false);
                        }
                        bfVar7.Z(false);
                    } else if (bc_Var instanceof e29.b8) {
                        bfVar7.CD(532448000);
                        f07.t.V(g35.f.S(((e29.b8) bc_Var).CF, bfVar7), null, 0, null, null, null, 0L, bfVar7, 0, 126);
                        bfVar7.Z(false);
                    } else {
                        boolean z20 = bc_Var instanceof e29.z;
                        if (z20 || z19 || (bc_Var instanceof e29.b0)) {
                            bfVar7.CD(532456359);
                            g51.h.B(bfVar7, sVar, e4.b5.B(new e4.m(z20 ? 8.0f : 0.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar7, 0));
                            k51.bz bzVarK = k51.c0.K(bfVar7);
                            if (z20) {
                                bfVar7.CD(1411058265);
                                e29.z zVar = (e29.z) bc_Var;
                                if (!zVar.C) {
                                    bVar10 = null;
                                }
                                d72.nx.D(zVar, bVar10, k51.c0.G(sVar, bzVarK, bfVar7, 6), bfVar7, (iIntValue4 >> 3) & 14);
                            } else {
                                bfVar7.CD(793231279);
                            }
                            bfVar7.Z(false);
                            e29.b4 b4Var = z19 ? (e29.b4) bc_Var : null;
                            t6 t6VarJG = b4Var != null ? b4Var.JG() : null;
                            if (t6VarJG == null) {
                                z10 = false;
                                if ((bc_Var instanceof e29.b0) && bdVar.J) {
                                    z10 = true;
                                }
                            } else {
                                z10 = true;
                            }
                            if (z20) {
                                bfVar7.CD(794485167);
                                bfVar7.Z(false);
                            } else {
                                bfVar7.CD(1411075556);
                                k26.b4.J(196608, 24, e29.p.K, d2.cd.C, bfVar7, null, null, i9.k.G(1679748404, new d52.s((Object) bVar9, z10, (Object) bc_Var, (Object) c6Var3, (Object) bzVarK, (Object) t6VarJG, (byte) 7), bfVar7), z10);
                                bfVar7.Z(false);
                            }
                            Object objBV3 = bfVar7.BV();
                            if (objBV3 == bsVar) {
                                objBV3 = d37.b5.G(z10, bfVar7);
                            }
                            h9.c6 c6Var5 = (h9.c6) objBV3;
                            boolean zM = bfVar7.M(z10);
                            Object objBV4 = bfVar7.BV();
                            if (zM || objBV4 == bsVar) {
                                objBV4 = new cw6(z10, c6Var5, (byte) 1);
                                bfVar7.CQ(objBV4);
                            }
                            h9.j.R((p69.b) objBV4, bfVar7);
                            boolean zBooleanValue = ((Boolean) c6Var5.getValue()).booleanValue();
                            boolean z21 = false;
                            if (zBooleanValue && !z10 && (bc_Var instanceof e29.b0)) {
                                z21 = true;
                            }
                            if (z10) {
                                wVarB6 = e4.dn.B6(e4.dn.M(sVar, 28.0f, 0.0f, 2), null, 3);
                            } else {
                                wVarB6 = sVar;
                                if (z21) {
                                    wVarB6 = e4.dn.B6(e4.dn.M(sVar, 28.0f, 0.0f, 2), null, 3);
                                }
                            }
                            f99.d dVarX3 = bc_Var.X3();
                            if (dVarX3 == null) {
                                bfVar7.CD(794947407);
                            } else {
                                bfVar7.CD(794947408);
                                boolean zL = bfVar7.L(c6Var4);
                                Object objBV5 = bfVar7.BV();
                                if (zL || objBV5 == bsVar) {
                                    objBV5 = new e12.d(c6Var4, (byte) 9);
                                    bfVar7.CQ(objBV5);
                                }
                                f07.t.Z(dVarX3, k51.c0.D(k3.k.S(wVarB6, (p69.g) objBV5), bzVarK, new k51.bz[0], bfVar7, 0), bfVar7, 0);
                            }
                            bfVar7.Z(false);
                            if (z21) {
                                bfVar7.CD(1411127050);
                                e4.q.F(e4.dn.K(sVar, e29.p.L(bfVar7)), bfVar7);
                            } else {
                                bfVar7.CD(795318447);
                            }
                            bfVar7.Z(false);
                            bfVar7.Z(true);
                            bfVar7.Z(false);
                        } else {
                            if (!bc_Var.equals(e29.b1.CH)) {
                                throw d37.b5.W(532418888, false, bfVar7);
                            }
                            bfVar7.CD(-671300643);
                            e4.q.F(sVar, bfVar7);
                            bfVar7.Z(false);
                        }
                    }
                }
                return b2Var;
            case 4:
                e99.dw dwVar = (e99.dw) obj9;
                f91.bl blVar = (f91.bl) obj8;
                e99.dn dnVar = (e99.dn) obj7;
                f91.r rVar = (f91.r) obj6;
                f91.b6 b6Var2 = (f91.b6) obj5;
                int iIntValue5 = ((Integer) obj).intValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                int iIntValue6 = ((Integer) obj4).intValue();
                h9.bf bfVar8 = (h9.bf) ((h9.m) obj3);
                bfVar8.CD(-1077775133);
                Object objBV6 = bfVar8.BV();
                if (objBV6 == bsVar) {
                    if (b6Var2.G < 0) {
                        z15 = blVar.F() ? false : true;
                    }
                    objBV6 = Boolean.valueOf(z15);
                    bfVar8.CQ(objBV6);
                }
                boolean zBooleanValue3 = ((Boolean) objBV6).booleanValue();
                Object objBV7 = bfVar8.BV();
                if (objBV7 == bsVar) {
                    if (b6Var2.G >= 0 && (!f04.fx.BF(blVar.D()) || (qVar = (e52.q) p52.b2.C3(dwVar.C)) == null || d72.ns.BS(qVar.JX))) {
                        f91.b1 b1Var = (f91.b1) dnVar.B.C;
                        b1Var.getClass();
                        z14 = b1Var.M - b6Var2.G < 64;
                    }
                    objBV7 = Boolean.valueOf(z14);
                    bfVar8.CQ(objBV7);
                }
                boolean zBooleanValue4 = ((Boolean) objBV7).booleanValue();
                boolean zL2 = bfVar8.L(dwVar);
                if (((iIntValue6 & 14) ^ 6) <= 4 || !bfVar8.J(iIntValue5)) {
                    z11 = (iIntValue6 & 6) == 4;
                }
                boolean z22 = zL2 | z11;
                if (((iIntValue6 & 112) ^ 48) <= 32 || !bfVar8.M(zBooleanValue2)) {
                    z12 = (iIntValue6 & 48) == 32;
                }
                boolean zL3 = bfVar8.L(blVar) | z12 | z22;
                Object objBV8 = bfVar8.BV();
                Object obj12 = objBV8;
                if (zL3 || objBV8 == bsVar) {
                    List list = dwVar.C;
                    boolean z23 = false;
                    if (!zBooleanValue2 && !blVar.D().H7()) {
                        z23 = true;
                    }
                    int size = list.size();
                    List listCZ = list;
                    if (iIntValue5 < size || z23) {
                        List listDJ = p52.b2.DJ(list, iIntValue5);
                        List listBV = p52.b2.BV(listDJ, 1);
                        e52.q qVar2 = (e52.q) p52.b2.CF(listDJ);
                        listCZ = p52.b2.CZ(listBV, p52.v.V(qVar2 != null ? e52.q.B38(qVar2, 1, false, 27) : null));
                    }
                    bfVar8.CQ(listCZ);
                    obj12 = listCZ;
                }
                List list2 = (List) obj12;
                if (zBooleanValue2) {
                    z13 = blVar.F() ? false : true;
                }
                e52.b2 b2VarC8 = e99.b6.C8(dnVar, blVar, rVar, dwVar, list2, zBooleanValue3, zBooleanValue4, z13, null, bfVar8, 1769472, 128);
                bfVar8.Z(false);
                return b2VarC8;
            case 5:
                f16.h1 h1Var = (f16.h1) obj9;
                d59 d59Var = (d59) obj8;
                p83.f fVar2 = (p83.f) obj7;
                p69.g gVar5 = (p69.g) obj6;
                h9.c6 c6Var6 = (h9.c6) obj5;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue5 = bool.booleanValue();
                p69.b bVar11 = (p69.b) obj2;
                h9.m mVar5 = (h9.m) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                int iG7 = g51.d.G7(mVar5, bVar11, iIntValue7, g51.d.G(mVar5, zBooleanValue5, iIntValue7, iIntValue7));
                if (g51.d.JF(mVar5, iG7)) {
                    h9.j.J(bool, (p69.g) g51.r.C(mVar5, g51.r.D(iG7, 4), new f0(zBooleanValue5, c6Var6, (byte) 4)), mVar5);
                    f16.jz.R(h1Var, d59Var, fVar2, zBooleanValue5, bVar11, null, gVar5, mVar5, (iG7 << 9) & 64512, 32);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 6:
                f16.h1 h1Var2 = (f16.h1) obj9;
                h9.c6 c6Var7 = (h9.c6) obj8;
                f20.bf bfVar9 = (f20.bf) obj7;
                p69.g gVar6 = (p69.g) obj6;
                h9.c6 c6Var8 = (h9.c6) obj5;
                p69.g gVar7 = (p69.g) obj;
                p69.b bVar12 = (p69.b) obj2;
                int iIntValue8 = ((Integer) obj4).intValue();
                h9.bf bfVar10 = (h9.bf) ((h9.m) obj3);
                bfVar10.CD(-171307613);
                h9.j.J(b2Var, (p69.g) g51.r.C(bfVar10, bfVar10.L(c6Var7) | bfVar10.L(bfVar9) | bfVar10.L(h1Var2), new f15.db(bfVar9, c6Var7, h1Var2, (byte) 19)), bfVar10);
                Object objBV9 = bfVar10.BV();
                if (objBV9 == bsVar) {
                    String str5 = bfVar9.B;
                    if (!(bfVar9.D instanceof f20.cl)) {
                        str5 = null;
                    }
                    objBV9 = new f20.dg(4, str5);
                    bfVar10.CQ(objBV9);
                }
                f20.dg dgVar = (f20.dg) objBV9;
                p69.g gVar8 = (p69.g) g51.r.C(bfVar10, bfVar10.L(h1Var2) | bfVar10.L(gVar6), new f16.j3(h1Var2, gVar6, c6Var8, (byte) 2));
                if (((iIntValue8 & 14) ^ 6) <= 4 || !bfVar10.L(gVar7)) {
                    z16 = (iIntValue8 & 6) == 4;
                }
                p69.g gVar9 = (p69.g) g51.r.C(bfVar10, z16, new d50.d(gVar7, c6Var8, (byte) 8));
                p69.g gVar10 = (p69.g) g51.r.C(bfVar10, bfVar10.L(h1Var2), new f16.g0(h1Var2, (byte) 12));
                int i100 = (iIntValue8 << 9) & 57344;
                String str6 = dgVar.JZ;
                c68.b1 b1Var2 = (c68.b1) g17.b.C(c68.b1.class, bfVar10);
                f16.fz fzVar = (f16.fz) g17.b.C(f16.fz.class, bfVar10);
                com.anthropic.claude.code.remote.stores.b bVar13 = (com.anthropic.claude.code.remote.stores.b) g17.b.C(com.anthropic.claude.code.remote.stores.b.class, bfVar10);
                g62.c cVar = (g62.c) g17.b.C(g62.c.class, bfVar10);
                boolean zL4 = bfVar10.L(dgVar);
                Object objBV10 = bfVar10.BV();
                if (zL4 || objBV10 == bsVar) {
                    objBV10 = f04.dp.C7(fzVar, str6, false);
                    bfVar10.CQ(objBV10);
                }
                br2 br2Var = (br2) objBV10;
                h14.d9 d9Var = new h14.d9(g35.f.S(f20.bl.C7(br2Var, str6), bfVar10), 0, null, null, null, null, null, false, br2Var.B11(((o6.d) bfVar10.Q(m4.cm.H)).D7() > 1.3f), false, null, false, null, null, false, f20.bl.C6(dgVar, br2Var, gVar8, gVar9, gVar10, bVar12, b1Var2, bVar13, cVar, null, bfVar10, (i100 << 3) & 458752, 512), 261758);
                bfVar10.Z(false);
                return d9Var;
            case 7:
                return B(obj, obj2, obj3, obj4);
            case 8:
                return C(obj, obj2, obj3, obj4);
            case 9:
                return D(obj, obj2, obj3, obj4);
            case 10:
                return F(obj, obj2, obj3, obj4);
            case 11:
                return G(obj, obj2, obj3, obj4);
            case 12:
                return H(obj, obj2, obj3, obj4);
            case 13:
                return J(obj, obj2, obj3, obj4);
            case 14:
                return K(obj, obj2, obj3, obj4);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return L(obj, obj2, obj3, obj4);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return M(obj, obj2, obj3, obj4);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return N(obj, obj2, obj3, obj4);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return P(obj, obj2, obj3, obj4);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Q(obj, obj2, obj3, obj4);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return R(obj, obj2, obj3, obj4);
            case 21:
                return S(obj, obj2, obj3, obj4);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return T(obj, obj2, obj3, obj4);
            default:
                k59.cx cxVar = (k59.cx) obj9;
                d2.bh bhVar = (d2.bh) obj8;
                h9.c6 c6Var9 = (h9.c6) obj7;
                k58.b3 b3Var = (k58.b3) obj6;
                p69.g gVar11 = (p69.g) obj5;
                h9.m mVar6 = (h9.m) obj3;
                int iIntValue9 = ((Integer) obj4).intValue();
                h9.bf bfVar11 = (h9.bf) mVar6;
                if (bfVar11.C1((iIntValue9 & 129) != 128, iIntValue9 & 1)) {
                    k59.j9.B(cxVar.C, bhVar, (p69.b) g51.r.C(bfVar11, bfVar11.L(c6Var9), new k59.gj(c6Var9, (byte) 4)), b3Var, gVar11, bfVar11, 0);
                } else {
                    bfVar11.C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ h7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
        this.CL = obj5;
    }
}
