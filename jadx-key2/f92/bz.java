package f92;

import c61.bh6;
import c61.bl8;
import d55.hc;
import f33.cx1;
import f88.hn;
import f88.hp;
import f88.hr;
import f88.jb;
import f88.jc;
import f88.jf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class bz extends q {
    public final f75.b CH;
    public final f63.j CJ;
    public final h9.cj CK;
    public final h9.cj CL;
    public final h9.cj CM;
    public final h9.cj CN;
    public final h9.cj CP;
    public final HashMap JX;
    public final HashSet JZ;

    public bz(cj cjVar) {
        super(cjVar);
        k26.g gVar = cjVar.D;
        k26.f fVar = gVar instanceof k26.f ? (k26.f) gVar : null;
        k26.bk bkVar = fVar != null ? fVar.B : null;
        this.CH = bkVar == null ? f75.b.CHAT : bkVar.ordinal() != 1 ? f75.b.COWORK : f75.b.CODE;
        f63.j jVar = new f63.j(cjVar.H);
        this.CJ = jVar;
        p52.b9 b9Var = p52.b9.CF;
        this.CK = h9.j.BH(new f63.l(b9Var, jVar, null));
        this.CL = h9.j.BH(b9Var);
        this.CM = h9.j.BH(Boolean.FALSE);
        p52.bb bbVar = p52.bb.CF;
        this.CN = h9.j.BH(bbVar);
        this.CP = h9.j.BH(bbVar);
        this.JX = new HashMap();
        this.JZ = new HashSet();
    }

    public static g59.b2 BB(String str) {
        return g04.b.BC("id", str != null ? new g59.m(str) : null);
    }

    public static boolean BG(f88.gm gmVar, f88.gm gmVar2) {
        return p70.q.H(gmVar.FN(), gmVar2.FN()) && p70.q.H(gmVar.L5(), gmVar2.L5());
    }

    public static /* synthetic */ void BM(bz bzVar, String str, String str2, byte[] bArr, String str3, int i) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        bzVar.BL(str, str2, bArr, str3, false);
    }

    @Override // f92.q
    public final void B() {
        bl8 bl8Var;
        cj cjVar = (cj) this.CF;
        gf gfVar = (gf) this.CG;
        if (BD() && cjVar.B8.B5()) {
            p52.b9 b9Var = p52.b9.CF;
            BN(b9Var, b9Var);
        }
        if (!BC()) {
            return;
        }
        String str = B3().D;
        byte b = 0;
        if (str != null && BF(str)) {
            f63.l lVarB3 = B3();
            this.CK.setValue(new f63.l(lVarB3.B, lVarB3.C, null));
        }
        hn hnVar = B3().K;
        HashSet hashSet = this.JZ;
        if (hnVar != null) {
            k32.cj cjVar2 = new k32.cj(hnVar.B);
            if (!BF(cjVar2.B) || B8()) {
                cjVar2 = null;
            }
            String str2 = cjVar2 != null ? cjVar2.B : null;
            if (str2 != null) {
                boolean zD = gfVar.BL().D();
                if (zD && hashSet.add(p52.v.T("forgotten", new k32.cj(str2), BH(str2), null))) {
                    f60.b1.C(gfVar, "hub tool approval refusal forgotten: a message waits behind the ask", BB(str2));
                }
                if (!zD && hashSet.add(p52.v.T("not listed", new k32.cj(str2), BH(str2), null))) {
                    f60.b1.C(gfVar, "hub tool approval not listed: answer refused as no longer pending", BB(str2));
                }
                if (zD) {
                    this.CN.setValue(p52.bk.BF(B4(), new k32.cj(str2)));
                }
            }
        }
        hn hnVarW = W();
        if (hnVarW != null) {
            String str3 = hnVarW.B;
            if (hashSet.add(p52.v.T("pending", new k32.cj(str3), BH(str3), Boolean.valueOf(hnVarW.J7())))) {
                f60.b1.C(gfVar, "hub tool approval pending", BB(hnVarW.B), new g59.b2("answerDropped", Boolean.valueOf(hnVarW.J7())));
            }
            if (cjVar.B8.CH.L()) {
                gd gdVar = cjVar.B3;
                p51.k kVar = new p51.k(hnVarW.C, Long.valueOf(gdVar.B.BV));
                if (!kVar.equals(gdVar.F)) {
                    f78.b7 b7Var = new f78.b7(hnVarW, (byte) 12);
                    cj cjVar3 = gdVar.B;
                    if (cjVar3.F.MW()) {
                        p90.b9.BF(cjVar3.P, null, 0, new gc(gdVar, b7Var, b), 3);
                    }
                }
                gdVar.F = kVar;
            }
        }
        for (f88.g8 g8Var : B3().N) {
            if (BF(g8Var.B)) {
                String str4 = g8Var.B;
                if (hashSet.add(p52.v.T("request not listed", new k32.cj(str4), BH(str4), null))) {
                    f60.b1.C(gfVar, "hub connector request not listed: answer refused as no longer pending", BB(g8Var.B));
                }
            }
        }
        String str5 = B3().R;
        if (str5 != null) {
            BK(str5, "tool approval ask in a shape this build cannot answer; no sheet shown", new p51.k("turn_waits", Boolean.valueOf(B8())));
        }
        ArrayList arrayList = B3().S;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            BK(((k32.cj) obj).B, "connector sign-in ask names no connector, or (for an auth ask) no waiting invocation; no card can drive it", new p51.k[0]);
        }
        f88.gl glVarBJ = BJ();
        if (glVarBJ != null) {
            if (glVarBJ.B39()) {
                glVarBJ = null;
            }
            if (glVarBJ != null) {
                BK(glVarBJ.B, "question ask in a shape this build cannot show; surfaced as unanswerable", new p51.k[0]);
            }
        }
        f63.l lVarB4 = B3();
        f88.g8 g8VarZ = Z();
        LinkedHashMap linkedHashMap = lVarB4.F;
        p53.d dVarP = p52.v.P();
        if (lVarB4.C.F) {
            ArrayList arrayListN = f70.q.N(linkedHashMap);
            int size2 = arrayListN.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj2 = arrayListN.get(i24);
                i24++;
                dVarP.add(new p51.k(new k32.cj(((k32.cj) obj2).B), "in a shape this build cannot show; sent with no nonce, not shown"));
            }
            ArrayList arrayListH = f70.q.H(linkedHashMap);
            int size3 = arrayListH.size();
            int i39 = 0;
            while (i39 < size3) {
                Object obj3 = arrayListH.get(i39);
                i39++;
                dVarP.add(new p51.k(new k32.cj(((k32.cj) obj3).B), "read short: an input request with no connector behind it; not shown"));
            }
            if (p70.q.H(g8VarZ != null ? g8VarZ.J : null, f88.fq.CH)) {
                dVarP.add(new p51.k(new k32.cj(g8VarZ.B), "in a shape this build cannot show; shown with a decline alone"));
            }
            if (p70.q.H(g8VarZ != null ? g8VarZ.J : null, f88.fr.CH)) {
                bh6 bh6Var = (bh6) linkedHashMap.get(g8VarZ.B);
                String str6 = null;
                if (bh6Var != null && (bl8Var = bh6Var.CL) != null) {
                    str6 = bl8Var.CP;
                }
                if (str6 != null && str6.length() != 0) {
                    dVarP.add(new p51.k(new k32.cj(g8VarZ.B), "read short: link withheld by the app's own check"));
                }
            }
        }
        ListIterator listIterator = p52.v.J(dVarP).listIterator(0);
        while (true) {
            p53.c cVar = (p53.c) listIterator;
            if (!cVar.hasNext()) {
                return;
            }
            p51.k kVar2 = (p51.k) cVar.next();
            BK(((k32.cj) kVar2.CF).B, e8.l.W("connector request ", (String) kVar2.CG), new p51.k[0]);
        }
    }

    public final void B0(g04.bd bdVar) {
        g04.bf bfVar = ((cj) this.CF).BC;
        if (bfVar != null) {
            bfVar.C(bdVar);
            throw null;
        }
        p70.q.M("transaction");
        throw null;
    }

    public final List B1(String str) {
        f63.l lVarB3 = B3();
        cx1 cx1Var = new cx1(this, (byte) 9);
        f63.j jVar = lVarB3.C;
        if (!jVar.D) {
            return p52.b9.CF;
        }
        List listQ = f70.bl.B.Q(lVarB3.F, str, jVar.B, new f53.ch(1, lVarB3.G, null, "", "405ba07b41e8", 0, (byte) 10), new hc(cx1Var, (byte) 18));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((hn) obj).B48().length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final Map B2() {
        return (Map) this.CP.getValue();
    }

    public final f63.l B3() {
        return (f63.l) this.CK.getValue();
    }

    public final Map B4() {
        return (Map) this.CN.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    public final p83.f B5() {
        f88.fm fmVar;
        cj cjVar = (cj) this.CF;
        ArrayList arrayListF = cjVar.B1.W().F();
        cq cqVar = (cq) cjVar.B2.CK.getValue();
        f88.fm fmVar2 = cqVar != null ? cqVar.B : null;
        if (((List) this.CL.getValue()).isEmpty() && arrayListF.isEmpty() && fmVar2 == null && B3().J == null) {
            return p84.k.CG;
        }
        if (BD()) {
            if (fmVar2 == null) {
                fmVar2 = B3().J;
            }
            return p83.b.D(p52.b2.CZ(arrayListF, p52.v.V(fmVar2)));
        }
        f88.fm fmVarBP = BP();
        if (fmVarBP != null) {
            fmVar = fmVarBP;
            if (fmVarBP.K0.CF != hp.CG) {
                fmVar = null;
            }
            if (fmVar == null) {
                fmVar = fmVar2;
                if (fmVar2 == null) {
                    fmVar = fmVarBP;
                    if (fmVarBP == null) {
                        fmVar = B3().J;
                    }
                }
            }
        } else {
            fmVar = fmVar2;
            if (fmVar2 == null) {
                fmVar = fmVarBP;
                if (fmVarBP == null) {
                    fmVar = B3().J;
                }
            }
        }
        return p83.b.D(p52.b2.CZ(p52.b2.CZ(arrayListF, p52.t.C0(new f88.gm[]{fmVar, W(), BQ(), Z(), BJ()})), B7()));
    }

    public final ArrayList B6() {
        p83.f fVar = B3().Q;
        ArrayList arrayList = new ArrayList();
        for (Object obj : fVar) {
            f88.dh dhVar = (f88.dh) obj;
            if (!B2().containsKey(new k32.cj(dhVar.B)) && !BF(dhVar.B)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List B7() {
        if (!BC()) {
            return p52.b9.CF;
        }
        f88.dh dhVar = B3().P;
        if (dhVar == null || !B8()) {
            dhVar = null;
        }
        return p52.b2.CZ(p52.v.V(dhVar), B6());
    }

    public final boolean B8() {
        gf gfVar = (gf) this.CG;
        return gfVar.J() == f60.dd.CH || gfVar.B.CJ() != null;
    }

    public final void B9(f88.gm gmVar) {
        this.CN.setValue(p52.bk.BL(B4(), new p51.k(new k32.cj(gmVar.FN()), new bv(gmVar.L5(), new jb()))));
    }

    public final boolean BC() {
        return (BD() || ((List) this.CL.getValue()).isEmpty()) ? false : true;
    }

    public final boolean BD() {
        return ((Boolean) this.CM.getValue()).booleanValue();
    }

    public final boolean BF(String str) {
        bv bvVar = (bv) B4().get(new k32.cj(str));
        if (bvVar == null || !p70.q.H(bvVar.B, BH(str))) {
            return false;
        }
        jf jfVar = bvVar.C;
        jc jcVar = jfVar instanceof jc ? (jc) jfVar : null;
        return jcVar != null && jcVar.C;
    }

    public final String BH(String str) {
        Object next;
        Iterator it = ((List) this.CL.getValue()).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!((bw) next).B.equals(str));
        bw bwVar = (bw) next;
        if (bwVar != null) {
            return bwVar.C;
        }
        return null;
    }

    public final f88.gl BJ() {
        f88.gl glVar = B3().M;
        if (glVar == null) {
            return null;
        }
        if (!glVar.B39() && !B8()) {
            glVar = null;
        }
        if (glVar == null) {
            return null;
        }
        bv bvVar = (bv) B4().get(new k32.cj(glVar.B));
        return f88.gl.B38(glVar, bvVar != null ? bvVar.C : null);
    }

    public final void BK(String str, String str2, p51.k... kVarArr) {
        if (this.JZ.add(p52.v.T(str2, new k32.cj(str)))) {
            c13.q qVar = new c13.q(2);
            qVar.B(new p51.k("elicitation_id", str));
            qVar.C(kVarArr);
            ArrayList arrayList = qVar.B;
            ((cj) this.CF).B(new n(str2, this, p52.bk.BC((p51.k[]) arrayList.toArray(new p51.k[arrayList.size()])), (byte) 1));
        }
    }

    public final void BL(String str, String str2, byte[] bArr, String str3, boolean z) {
        Object next;
        final c72.bn bnVar;
        this.CN.setValue(p52.bk.BF(B4(), new k32.cj(str)));
        this.CP.setValue(p52.bk.BL(B2(), new p51.k(new k32.cj(str), str2)));
        final bx bxVar = new bx(str, str2, str3);
        cj cjVar = (cj) this.CF;
        long jQ = cjVar.Q(new f75.f(bxVar, this, (byte) 27));
        HashMap map = this.JX;
        for (Object obj : map.values()) {
            obj.getClass();
            bx bxVar2 = (bx) obj;
            if (p70.q.H(bxVar2.B, str)) {
                bxVar2.F = true;
            }
        }
        Long lValueOf = Long.valueOf(jQ);
        Iterator it = ((List) this.CL.getValue()).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!((bw) next).B.equals(bxVar.B));
        bw bwVar = (bw) next;
        int i = bwVar != null ? bwVar.F : 0;
        if (i != 0) {
            int iX = d2.fn.X(i);
            f75.b bVar = f75.b.CHAT;
            f75.b bVar2 = this.CH;
            if (iX == 1) {
                bnVar = bVar2 == bVar ? c72.bn.TOOL_PERMISSION : bwVar.G ? c72.bn.PLAN : c72.bn.TOOL;
            } else if (iX == 2) {
                bnVar = c72.bn.QUESTION;
            }
            final c72.s pVar = bVar2 == bVar ? new c72.p((String) cjVar.G.J) : new c72.r(k26.h.B3(cjVar.D));
            final c72.bb bbVar = cjVar.H.L.C;
            final f91.bv bvVar = new f91.bv(this, bxVar, (byte) 11);
            cjVar.B(new b() { // from class: f92.bt
                @Override // f92.b
                public final void run() {
                    bz bzVar = this;
                    c72.h hVar = bzVar.CH.CF;
                    cj cjVar2 = (cj) bzVar.CF;
                    bxVar.H = new f53.ch(1, c72.bb.L(bbVar, hVar, cjVar2.P, bnVar.CF, null, pVar, (g62.d) ((b64.q) cjVar2.G.H).CK, null, null, bvVar, 200), null, "", "2697b63100de", 0, (byte) 19);
                }
            });
        }
        map.put(lValueOf, bxVar);
        bm bmVar = new bm();
        bmVar.M(30);
        bmVar.H(str);
        bmVar.H(str2);
        bmVar.M(z ? 1 : 0);
        bmVar.C(bArr);
        f88.g6.H(40, jQ, bmVar.L(), cjVar);
    }

    public final void BN(List list, List list2) {
        this.CM.setValue(Boolean.FALSE);
        hn hnVar = B3().K;
        String str = null;
        if (hnVar != null) {
            k32.cj cjVar = new k32.cj(hnVar.B);
            if (!((cj) this.CF).F.J2()) {
                cjVar = null;
            }
            if (cjVar != null) {
                str = cjVar.B;
            }
        }
        this.CK.setValue(new f63.l(list2, this.CJ, str));
        this.CL.setValue(list);
        Map mapB4 = B4();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapB4.entrySet()) {
            String str2 = ((k32.cj) entry.getKey()).B;
            bv bvVar = (bv) entry.getValue();
            String strBH = BH(str2);
            if (strBH != null && (strBH.equals(bvVar.B) || (bvVar.C instanceof jc))) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.CN.setValue(linkedHashMap);
        Map mapB2 = B2();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : mapB2.entrySet()) {
            String str3 = ((k32.cj) entry2.getKey()).B;
            if (p70.q.H(BH(str3), (String) entry2.getValue())) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        this.CP.setValue(linkedHashMap2);
    }

    public final f88.fm BP() {
        f88.fm fmVar = B3().H;
        if (fmVar == null) {
            return null;
        }
        bv bvVar = (bv) B4().get(new k32.cj(fmVar.JX));
        return f88.fm.B38(fmVar, bvVar != null ? bvVar.C : null);
    }

    public final f88.g8 BQ() {
        f88.g8 g8Var = B3().L;
        if (g8Var != null) {
            if (BF(g8Var.B)) {
                g8Var = null;
            }
            if (g8Var != null) {
                bv bvVar = (bv) B4().get(new k32.cj(g8Var.B));
                return f88.g8.B38(g8Var, null, bvVar != null ? bvVar.C : null, 383);
            }
        }
        return null;
    }

    public final void T(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((k32.cj) obj).B;
            if (BH(str) != null && !B2().containsKey(new k32.cj(str))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ((cj) this.CF).C(new f60.dr(arrayList));
    }

    public final boolean V(hr hrVar) {
        if (!(hrVar instanceof f88.gl) && !(hrVar instanceof f88.g8)) {
            return false;
        }
        f88.gm gmVar = (f88.gm) hrVar;
        return p70.q.H(B2().get(new k32.cj(gmVar.FN())), gmVar.L5()) && gmVar.LX() == null;
    }

    public final hn W() {
        bl8 bl8Var;
        hn hnVar = B3().K;
        if (hnVar == null) {
            return null;
        }
        if (B2().containsKey(new k32.cj(hnVar.B)) || (!B8() && BF(hnVar.B))) {
            hnVar = null;
        }
        if (hnVar == null) {
            return null;
        }
        bv bvVar = (bv) B4().get(new k32.cj(hnVar.B));
        hn hnVarB39 = hn.B39(hnVar, null, null, null, bvVar != null ? bvVar.C : null, false, B8(), null, null, null, -17039361, 511);
        List<hn> listB1 = (hnVarB39.B42() || hnVarB39.J7() || hnVarB39.B48().length() == 0) ? p52.b9.CF : B1(hnVarB39.B);
        if (listB1.isEmpty()) {
            return hnVarB39;
        }
        ArrayList arrayList = new ArrayList();
        for (hn hnVar2 : listB1) {
            f88.gn gnVar = hnVar2.BF;
            p51.k kVar = gnVar != null ? new p51.k(new k32.cj(hnVar2.B), gnVar) : null;
            if (kVar != null) {
                arrayList.add(kVar);
            }
        }
        Map mapBQ = p52.bk.BQ(arrayList);
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(listB1, 10));
        Iterator it = listB1.iterator();
        while (it.hasNext()) {
            arrayList2.add(((hn) it.next()).B40());
        }
        f63.l lVarB3 = B3();
        String str = hnVarB39.B;
        lVarB3.getClass();
        f70.bl blVar = f70.bl.B;
        bh6 bh6Var = (bh6) lVarB3.F.get(str);
        String strBB = null;
        if (bh6Var != null && (bl8Var = bh6Var.CL) != null) {
            strBB = f70.bl.BB(bl8Var);
        }
        return hn.B39(hnVarB39, null, null, null, null, false, false, arrayList2, strBB, mapBQ, -402653185, 507);
    }

    public final f88.g8 Z() {
        Object next;
        Iterator it = B3().N.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (BF(((f88.g8) next).B));
        f88.g8 g8Var = (f88.g8) next;
        if (g8Var == null) {
            return null;
        }
        bv bvVar = (bv) B4().get(new k32.cj(g8Var.B));
        return f88.g8.B38(g8Var, null, bvVar != null ? bvVar.C : null, 383);
    }
}
