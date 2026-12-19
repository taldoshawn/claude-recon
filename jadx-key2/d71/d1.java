package d71;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d1 {
    public static final Map B = p52.bk.BC(new p51.k("offered", d68.s.CF), new p51.k("pending", d68.s.CG));
    public static final p79.v C = new p79.v("[a-z][a-z0-9-]{0,23}:nth-of-type\\([1-9][0-9]{0,3}\\)");
    public static final p79.v D = new p79.v("#[A-Za-z_-][A-Za-z0-9_-]{0,31}|\\[data-id=\"[A-Za-z0-9_-]{1,64}\"\\]");
    public static final p79.v F;
    public static final Map G;
    public static final q09.d H;
    public static final q14.w J;

    static {
        p79.v vVar = new p79.v("[a-z][a-z0-9-]{0,23}");
        p79.v vVar2 = new p79.v("[A-Za-z0-9._/-]{1,64}");
        F = new p79.v("f-[0-9a-f]{8}-[0-9a-f]{4}(?:-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12})?#[0-9a-f]{8}-[0-9a-f]{4}(?:-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12})?/(?:bk_[0-9a-f]{6}|[A-Za-z0-9]{1,16}\\.\\d{1,8})(?:@\\d{1,8}-\\d{1,8})?(?:;thread=[0-9a-f]{8}-[0-9a-f]{4}(?:-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12})?)?");
        byte b = 19;
        int i = 1;
        Class cls = null;
        int i24 = 0;
        G = p52.bk.BC(new p51.k("label", new d68.dn(b)), new p51.k("quote", new d68.dn(b)), new p51.k("detail", new d68.dn((byte) 20)), new p51.k("path", new d68.dn((byte) 21)), new p51.k("tag", new d68.h6(i, vVar, cls, "", "f36520c785d5", i24, (byte) 14)), new p51.k("file", new d68.h6(i, vVar2, cls, "", "f36520c785d5", i24, (byte) 15)));
        H = g51.p.C(d0.class);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        p70.h hVarB = p70.b8.B(d0.class);
        d68.dn dnVar = new d68.dn((byte) 22);
        p69.g gVar = (p69.g) map5.get(hVarB);
        if (gVar != null && !gVar.equals(dnVar)) {
            f62.bs.J("Default deserializers provider for ", hVarB, " is already registered: ", gVar);
        } else {
            map5.put(hVarB, dnVar);
            J = h47.d.BJ(new b64.q(map, map2, map3, map4, map5));
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    public static d69.p B(bt btVar, String str) {
        Integer numM;
        Object next;
        boolean z;
        boolean z8;
        Boolean boolH;
        String strB;
        Object next2;
        boolean z10;
        if (!p79.b5.BX(btVar.B, str)) {
            return null;
        }
        q14.n nVar = btVar.C;
        boolean zH = p70.q.H(nVar, q14.b1.INSTANCE);
        p52.bb bbVar = p52.bb.CF;
        if (zH) {
            return new d69.p((Map) bbVar, false, false, (Boolean) null, false, (d69.cr) null, 126);
        }
        if (!(nVar instanceof q14.b4)) {
            f62.bs.H("chrome snapshot is neither an object nor null");
            return null;
        }
        q14.b4 b4Var = (q14.b4) nVar;
        Object obj = b4Var.get("v");
        q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
        if (b9Var != null) {
            if (b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null && (numM = q14.p.M(b9Var)) != null) {
                if (numM.intValue() != 1) {
                    return new d69.p((Map) bbVar, false, false, (Boolean) null, false, (d69.cr) null, 126);
                }
                q14.n nVar2 = (q14.n) b4Var.get("actions");
                List<b5> list = null;
                if (nVar2 != null) {
                    q13.g gVar = new q13.g(g51.p.B(b5.class), (byte) 0);
                    q14.w wVar = J;
                    wVar.getClass();
                    list = (List) q15.b1.B0(wVar, nVar2, gVar, null);
                }
                if (list == null) {
                    list = p52.b9.CF;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (b5 b5Var : list) {
                    p52.d dVar = new p52.d(d69.n.JZ, (byte) 0);
                    do {
                        next2 = null;
                        if (!dVar.hasNext()) {
                            break;
                        }
                        next2 = dVar.next();
                    } while (!p70.q.H(((d69.n) next2).CF, b5Var.B));
                    d69.n nVar3 = (d69.n) next2;
                    if (nVar3 != null) {
                        if (b5Var.C) {
                            z10 = p70.q.H(linkedHashMap.get(nVar3), Boolean.TRUE);
                        }
                        linkedHashMap.put(nVar3, Boolean.valueOf(z10));
                    }
                }
                Map mapB5 = p52.bl.B5(linkedHashMap);
                Iterator it = list.iterator();
                while (true) {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                    b5 b5Var2 = (b5) next;
                    if (p70.q.H(b5Var2.B, "open_page_list") && b5Var2.D > 1) {
                        break;
                    }
                }
                b5 b5Var3 = (b5) next;
                d69.cr crVar = null;
                if (b5Var3 != null) {
                    int i = b5Var3.D;
                    String str2 = b5Var3.F;
                    if (str2 == null || (strB = k33.h.B(str2)) == null || k33.t.H(strB)) {
                        strB = null;
                    }
                    crVar = new d69.cr(i, strB);
                }
                if (list.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    b5 b5Var4 = (b5) it2.next();
                    if (p70.q.H(b5Var4.B, "rename")) {
                        z = true;
                        if (!b5Var4.C) {
                            break;
                        }
                    }
                }
                if (list.isEmpty()) {
                    z8 = false;
                    break;
                }
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z8 = false;
                        break;
                    }
                    b5 b5Var5 = (b5) it3.next();
                    if (p70.q.H(b5Var5.B, "save_now")) {
                        z8 = true;
                        if (!b5Var5.C) {
                            break;
                        }
                    }
                }
                Object obj2 = b4Var.get("leaveLosesWork");
                q14.b9 b9Var2 = obj2 instanceof q14.b9 ? (q14.b9) obj2 : null;
                Boolean boolValueOf = null;
                if (b9Var2 != null && (boolH = q14.p.H(b9Var2)) != null) {
                    boolValueOf = Boolean.valueOf(!boolH.booleanValue());
                }
                Set setD9 = p52.t.D9(new String[]{"saving", "unsaved", "reconnecting"});
                Object obj3 = b4Var.get("saved");
                q14.b9 b9Var3 = obj3 instanceof q14.b9 ? (q14.b9) obj3 : null;
                return new d69.p(mapB5, z, z8, boolValueOf, p52.b2.BQ(setD9, b9Var3 != null ? b9Var3.B() : null), crVar, 32);
            }
        }
        f62.bs.H("chrome snapshot has no unquoted integer v");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0342  */
    /* JADX WARN: Code duplicated, block: B:378:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:388:0x0700  */
    /* JADX WARN: Code duplicated, block: B:447:0x07de  */
    /* JADX WARN: Code duplicated, block: B:469:0x0832  */
    /* JADX WARN: Code duplicated, block: B:61:0x014c  */
    public static d69.dx C(String str, String str2, c84.d dVar) {
        d69.dx dxVar;
        c79.fd fdVar;
        String str3;
        Object next;
        d69.d4 d4Var;
        String str4;
        Object next2;
        d69.bm bmVar;
        d68.cs cpVar;
        String strB;
        d68.cb cbVar;
        Boolean bool;
        Boolean bool2;
        c8.f fVar;
        String strB2;
        String str5;
        Object next3;
        String str6;
        q14.b9 b9Var;
        d69.dx dxVarT;
        d69.cj cjVar;
        String str7;
        Integer numBH;
        try {
            d0 d0Var = (d0) J.B(H, str);
            iIntValue = 0;
            int iIntValue = 0;
            if (d0Var instanceof bv) {
                boolean z = ((bv) d0Var).B;
                boolean z8 = ((bv) d0Var).C;
                boolean z10 = ((bv) d0Var).D;
                boolean z11 = ((bv) d0Var).F;
                boolean z12 = ((bv) d0Var).G;
                boolean z13 = ((bv) d0Var).H;
                String str8 = ((bv) d0Var).J;
                List list = ((bv) d0Var).K;
                if (list == null) {
                    list = p52.b9.CF;
                }
                List list2 = list;
                q14.n nVar = ((bv) d0Var).L;
                q14.b9 b9Var2 = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
                if (b9Var2 != null && (numBH = j78.k.BH(b9Var2)) != null) {
                    iIntValue = numBH.intValue();
                }
                return new d69.q(z, z8, z10, z11, z12, z13, str8, list2, iIntValue);
            }
            try {
                if (d0Var instanceof bp) {
                    Boolean bool3 = ((bp) d0Var).D;
                    boolean zBooleanValue = (bool3 == null && (bool3 = ((bp) d0Var).C) == null) ? false : bool3.booleanValue();
                    Boolean bool4 = ((bp) d0Var).C;
                    boolean z14 = ((bp) d0Var).H;
                    boolean z15 = ((bp) d0Var).J;
                    Boolean bool5 = ((bp) d0Var).F;
                    Boolean bool6 = Boolean.TRUE;
                    boolean zH = p70.q.H(bool5, bool6);
                    boolean zH2 = p70.q.H(((bp) d0Var).G, bool6);
                    boolean zH3 = p70.q.H(((bp) d0Var).K, bool6);
                    boolean zH4 = p70.q.H(((bp) d0Var).L, bool6);
                    Map map = B;
                    q14.n nVar2 = ((bp) d0Var).R;
                    dxVar = null;
                    q14.b9 b9Var3 = nVar2 instanceof q14.b9 ? (q14.b9) nVar2 : null;
                    d68.s sVar = (d68.s) map.get(b9Var3 != null ? b9Var3.B() : null);
                    q14.n nVar3 = ((bp) d0Var).S;
                    q14.b4 b4Var = nVar3 instanceof q14.b4 ? (q14.b4) nVar3 : null;
                    int iD = b4Var != null ? D(b4Var) : 0;
                    boolean zH5 = p70.q.H(((bp) d0Var).P, bool6);
                    List list3 = ((bp) d0Var).T;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list3) {
                        if (!p79.x.D1(((c79.b9) obj).B)) {
                            arrayList.add(obj);
                        }
                    }
                    Boolean bool7 = ((bp) d0Var).V;
                    Boolean bool8 = Boolean.TRUE;
                    boolean zH6 = p70.q.H(bool7, bool8);
                    String str9 = ((bp) d0Var).W;
                    if (str9 != null) {
                        k32.cm cmVar = k32.cm.B;
                        String strH = k32.cm.H(str9);
                        if (strH == null) {
                            strH = null;
                        }
                        k32.dg dgVarB = strH != null ? k32.dg.B(strH) : null;
                        if (dgVarB != null) {
                            str7 = dgVarB.B;
                        } else {
                            str7 = null;
                        }
                    } else {
                        str7 = null;
                    }
                    d69.b bVar = new d69.b(zBooleanValue, bool4, z14, z15, zH, zH2, zH3, zH4, sVar, iD, zH5, arrayList, zH6, str7, p70.q.H(((bp) d0Var).Q, bool8), p70.q.H(((bp) d0Var).X, bool8), p70.q.H(((bp) d0Var).Z, bool8), ((bp) d0Var).M, p70.q.H(((bp) d0Var).N, bool8));
                    if (p79.b5.BX(((bp) d0Var).B, str2)) {
                        return bVar;
                    }
                } else {
                    dxVar = null;
                    if (d0Var instanceof ch) {
                        String str10 = ((ch) d0Var).B;
                        String str11 = ((ch) d0Var).C;
                        q14.n nVar4 = ((ch) d0Var).D;
                        Locale locale = Locale.ROOT;
                        String lowerCase = str10.toLowerCase(locale);
                        lowerCase.getClass();
                        p79.v vVar = k32.cw.B;
                        if (!vVar.H(lowerCase)) {
                            lowerCase = null;
                        }
                        if (lowerCase != null) {
                            String lowerCase2 = str11.toLowerCase(locale);
                            lowerCase2.getClass();
                            if (!vVar.H(lowerCase2)) {
                                lowerCase2 = null;
                            }
                            cjVar = lowerCase2 == null ? null : new d69.cj(lowerCase, lowerCase2, nVar4);
                        }
                        if (cjVar != null) {
                            return cjVar;
                        }
                        dVar.invoke("a comment_draft echo with a malformed uuid or id");
                        return null;
                    }
                    int i = 1;
                    if (!(d0Var instanceof bz)) {
                        if (d0Var instanceof bt) {
                            return B((bt) d0Var, str2);
                        }
                        if (d0Var instanceof cs) {
                            if (((cs) d0Var).L) {
                                String str12 = ((cs) d0Var).B;
                                if (!d69.gj.C.H(str12)) {
                                    str12 = null;
                                }
                                dxVarT = str12 != null ? new d69.dc(str12) : null;
                            } else {
                                dxVarT = c00.h.T(((cs) d0Var).B, ((cs) d0Var).C, ((cs) d0Var).D, ((cs) d0Var).F, ((cs) d0Var).G, ((cs) d0Var).H, ((cs) d0Var).J, ((cs) d0Var).K, ((cs) d0Var).M);
                            }
                            if (dxVarT != null) {
                                return dxVarT;
                            }
                            dVar.invoke("a save_file echo whose id cannot be answered");
                            return null;
                        }
                        if (d0Var instanceof c2) {
                            p79.v vVar2 = d69.gj.C;
                            String str13 = ((c2) d0Var).B;
                            if (!d69.gj.C.H(str13)) {
                                str13 = null;
                            }
                            if (str13 != null) {
                                return new d69.df(str13, p70.q.H(((c2) d0Var).C, "too_large"));
                            }
                        } else if (d0Var instanceof c5) {
                            String str14 = ((c5) d0Var).C;
                            Iterator it = d68.v.CJ.iterator();
                            do {
                                p52.d dVar2 = (p52.d) it;
                                if (!dVar2.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = dVar2.next();
                                str6 = ((d68.v) next3).CF;
                                q14.n nVar5 = ((c5) d0Var).D;
                                b9Var = nVar5 instanceof q14.b9 ? (q14.b9) nVar5 : null;
                            } while (!p70.q.H(str6, b9Var != null ? b9Var.B() : null));
                            d68.v vVar3 = (d68.v) next3;
                            if (vVar3 == null) {
                                vVar3 = d68.v.Failed;
                            }
                            d69.b7 b7Var = new d69.b7(str14, vVar3);
                            if (p79.b5.BX(((c5) d0Var).B, str2)) {
                                return b7Var;
                            }
                        } else if (d0Var instanceof c8) {
                            int iB38 = ((c8) d0Var).B38();
                            c8.b bVar2 = ((c8) d0Var).D;
                            if (bVar2 == null || (fVar = bVar2.C) == null) {
                                cbVar = null;
                            } else {
                                p80.n nVar6 = fVar.C;
                                boolean zH7 = p70.q.H(fVar.B, "updated");
                                c8.c cVar = ((c8) d0Var).D.B;
                                if (cVar == null) {
                                    strB2 = null;
                                } else {
                                    if (cVar.B) {
                                        cVar = null;
                                    }
                                    if (cVar == null || (str5 = cVar.C) == null || (strB2 = k33.h.B(str5)) == null || p79.x.D1(strB2)) {
                                        strB2 = null;
                                    }
                                }
                                cbVar = new d68.cb(strB2, nVar6, zH7);
                            }
                            boolean zB39 = ((c8) d0Var).B39("usage");
                            boolean zB310 = ((c8) d0Var).B39("copy_markdown");
                            if (((c8) d0Var).B39("hide_comments")) {
                                bool = Boolean.TRUE;
                            } else {
                                bool = Boolean.FALSE;
                                if (!((c8) d0Var).B39("show_all_comments")) {
                                    bool2 = null;
                                }
                                d69.bj bjVar = new d69.bj(iB38, cbVar, zB39, zB310, bool2);
                                if (((c8) d0Var).C < 2 && p79.b5.BX(((c8) d0Var).B, str2)) {
                                    return bjVar;
                                }
                            }
                            bool2 = bool;
                            d69.bj bjVar2 = new d69.bj(iB38, cbVar, zB39, zB310, bool2);
                            if (((c8) d0Var).C < 2) {
                            }
                        } else if (d0Var instanceof cm) {
                            List<cm.b> list4 = ((cm) d0Var).D;
                            ArrayList arrayList2 = new ArrayList(p52.b3.B5(list4, 10));
                            for (cm.b bVar3 : list4) {
                                String str15 = bVar3.C;
                                if (str15 == null) {
                                    str15 = bVar3.D;
                                }
                                if (str15 == null || (strB = k33.h.B(str15)) == null || p79.x.D1(strB)) {
                                    strB = null;
                                }
                                arrayList2.add(p51.j.G(strB, bVar3));
                            }
                            ArrayList arrayList3 = new ArrayList();
                            int size = arrayList2.size();
                            int i24 = 0;
                            while (i24 < size) {
                                Object obj2 = arrayList2.get(i24);
                                i24++;
                                p51.k kVar = (p51.k) obj2;
                                String str16 = (String) kVar.CF;
                                cm.b bVar4 = (cm.b) kVar.CG;
                                if (str16 != null || p70.q.H(bVar4.B, "claude")) {
                                    arrayList3.add(obj2);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
                            int size2 = arrayList3.size();
                            int i39 = 0;
                            while (i39 < size2) {
                                Object obj3 = arrayList3.get(i39);
                                i39++;
                                arrayList4.add((String) ((p51.k) obj3).CF);
                            }
                            d68.cx cxVar = new d68.cx(arrayList4, p76.v.B(((cm) d0Var).F - arrayList4.size(), 0));
                            if (!((cm) d0Var).C || ((cm) d0Var).F <= 0) {
                                cxVar = null;
                            }
                            d69.d1 d1Var = new d69.d1(cxVar);
                            if (p79.b5.BX(((cm) d0Var).B, str2)) {
                                return d1Var;
                            }
                        } else if (d0Var instanceof cg) {
                            String str17 = ((cg) d0Var).C;
                            if (((cg) d0Var).D && ((cg) d0Var).F != null) {
                                cpVar = new d68.cp(((cg) d0Var).F);
                            } else if (p70.q.H(((cg) d0Var).G, "empty")) {
                                cpVar = d68.cm.CH;
                            } else if (p70.q.H(((cg) d0Var).G, "too_large")) {
                                cpVar = d68.cq.CH;
                            } else {
                                cpVar = p70.q.H(((cg) d0Var).G, "unavailable") ? d68.cr.CH : d68.cn.CH;
                            }
                            d69.ch chVar = new d69.ch(str17, cpVar);
                            if (p79.b5.BX(((cg) d0Var).B, str2)) {
                                return chVar;
                            }
                        } else {
                            if (d0Var instanceof cw) {
                                return new d69.fg(((cw) d0Var).B);
                            }
                            if (d0Var instanceof bx) {
                                String str18 = ((bx) d0Var).B;
                                Long l = ((bx) d0Var).D;
                                boolean z16 = ((bx) d0Var).F == cr.CF;
                                d68.q qVarB41 = ((bx) d0Var).B41();
                                bx.b bVar5 = ((bx) d0Var).M;
                                d69.b0 b0VarBJ = b06.l.BJ(str18, l, z16, qVarB41, bVar5 != null ? bVar5.B38() : null, ((bx) d0Var).B43(), ((bx) d0Var).B42(), ((bx) d0Var).J, ((bx) d0Var).K, ((bx) d0Var).L, ((bx) d0Var).B40());
                                if (b0VarBJ != null) {
                                    return b0VarBJ;
                                }
                                dVar.invoke("a comment_summon echo with a malformed uuid or no id to answer");
                                return null;
                            }
                            if (d0Var instanceof cb) {
                                if (p79.b5.BX(((cb) d0Var).B, str2)) {
                                    String str19 = ((cb) d0Var).C;
                                    String str20 = ((cb) d0Var).D;
                                    String str21 = ((cb) d0Var).F;
                                    String str22 = ((cb) d0Var).G;
                                    if (((cb) d0Var).H != ck.CF) {
                                        i = 2;
                                    }
                                    d69.bq bqVarBC = b96.b.BC(str19, str20, str21, str22, i);
                                    if (bqVarBC != null) {
                                        return bqVarBC;
                                    }
                                    dVar.invoke("an invitation echo with a member off its grammar");
                                    return null;
                                }
                            } else if (d0Var instanceof cc) {
                                if (p79.b5.BX(((cc) d0Var).B, str2)) {
                                    String str23 = ((cc) d0Var).C;
                                    String str24 = ((cc) d0Var).D;
                                    if (!d69.c5.C.H(str23)) {
                                        str23 = null;
                                    }
                                    if (str23 == null) {
                                        bmVar = null;
                                    } else {
                                        Iterator it2 = d69.bw.CM.iterator();
                                        do {
                                            p52.d dVar3 = (p52.d) it2;
                                            if (!dVar3.hasNext()) {
                                                next2 = null;
                                                break;
                                            }
                                            next2 = dVar3.next();
                                        } while (!p70.q.H(((d69.bw) next2).CF, str24));
                                        d69.bw bwVar = (d69.bw) next2;
                                        if (bwVar == null) {
                                            bwVar = d69.bw.Unavailable;
                                        }
                                        bmVar = new d69.bm(str23, bwVar);
                                    }
                                    if (bmVar != null) {
                                        return bmVar;
                                    }
                                    dVar.invoke("an invitation_accept echo with a malformed re");
                                    return null;
                                }
                            } else if (d0Var instanceof cd) {
                                String str25 = ((cd) d0Var).C;
                                if (str25 != null) {
                                    if (!p79.b5.BX(((cd) d0Var).B, str2)) {
                                        str25 = null;
                                    }
                                    if (str25 != null) {
                                        if (!k32.cw.B.H(str25)) {
                                            str25 = null;
                                        }
                                        if (str25 != null) {
                                            return new d69.cb(k32.b5.B(str25).B, ((cd) d0Var).D);
                                        }
                                        dVar.invoke("an invite_hold echo with an invite off its grammar");
                                        return null;
                                    }
                                }
                            } else {
                                if (d0Var instanceof c1) {
                                    return new d69.b4(((c1) d0Var).B);
                                }
                                if (d0Var instanceof ct) {
                                    String str26 = ((ct) d0Var).D;
                                    if (!p79.b5.BX(((ct) d0Var).B, str2)) {
                                        str26 = null;
                                    }
                                    if (str26 != null) {
                                        int iHashCode = str26.hashCode();
                                        if (iHashCode == -934521548) {
                                            if (!str26.equals("report")) {
                                            }
                                            return new d69.dw(((ct) d0Var).C, false, true, p70.q.H(((ct) d0Var).D, "report"));
                                        }
                                        if (iHashCode == -191501435) {
                                            if (!str26.equals("feedback")) {
                                            }
                                            return new d69.dw(((ct) d0Var).C, false, true, p70.q.H(((ct) d0Var).D, "report"));
                                        }
                                        if (iHashCode == 109400031 && str26.equals("share")) {
                                            q14.n nVar7 = ((ct) d0Var).F;
                                            if (nVar7 != null && !p70.q.H(nVar7, q14.b1.INSTANCE)) {
                                                if (nVar7 instanceof q14.b4) {
                                                    return new d69.dw(((ct) d0Var).C, true);
                                                }
                                                if (!(nVar7 instanceof q14.f) && !(nVar7 instanceof q14.b9)) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                dVar.invoke("a sheet echo whose rect is neither a box nor null");
                                                return null;
                                            }
                                            return new d69.dw(((ct) d0Var).C, false);
                                        }
                                    }
                                } else if (d0Var instanceof cx) {
                                    String str27 = ((cx) d0Var).C;
                                    String str28 = ((cx) d0Var).D;
                                    if (str28 != null) {
                                        k32.cm cmVar2 = k32.cm.B;
                                        String strH2 = k32.cm.H(str28);
                                        if (strH2 == null) {
                                            strH2 = null;
                                        }
                                        k32.dg dgVarB2 = strH2 != null ? k32.dg.B(strH2) : null;
                                        if (dgVarB2 != null) {
                                            str4 = dgVarB2.B;
                                        } else {
                                            str4 = null;
                                        }
                                    } else {
                                        str4 = null;
                                    }
                                    d69.fj fjVar = new d69.fj(str27, str4);
                                    if (p79.b5.BX(((cx) d0Var).B, str2)) {
                                        return fjVar;
                                    }
                                } else if (d0Var instanceof cn) {
                                    if (p79.b5.BX(((cn) d0Var).B, str2)) {
                                        String str29 = ((cn) d0Var).C;
                                        String str30 = ((cn) d0Var).D;
                                        if (d69.f1.B.H(str29)) {
                                            Iterator it3 = d69.d3.CH.iterator();
                                            do {
                                                p52.d dVar4 = (p52.d) it3;
                                                if (!dVar4.hasNext()) {
                                                    next = null;
                                                    break;
                                                }
                                                next = dVar4.next();
                                            } while (!p70.q.H(((d69.d3) next).CF, str30));
                                            d69.d3 d3Var = (d69.d3) next;
                                            if (d3Var != null) {
                                                d4Var = new d69.d4(str2, str29, d3Var);
                                            } else {
                                                d4Var = null;
                                            }
                                        } else {
                                            d4Var = null;
                                        }
                                        if (d4Var != null) {
                                            return d4Var;
                                        }
                                        dVar.invoke("a plan_offer echo with a member off its grammar");
                                        return null;
                                    }
                                } else if (d0Var instanceof bq) {
                                    d69.d dVar5 = d69.d.CH;
                                    if (p79.b5.BX(((bq) d0Var).B, str2)) {
                                        return dVar5;
                                    }
                                } else if (d0Var instanceof c0) {
                                    if (p79.b5.BX(((c0) d0Var).B, str2)) {
                                        String str31 = ((c0) d0Var).C;
                                        d69.b3 b3Var = d69.f1.B.H(str31) ? new d69.b3(str31) : null;
                                        if (b3Var != null) {
                                            return b3Var;
                                        }
                                        dVar.invoke("a contact_pick echo with an id off its grammar");
                                        return null;
                                    }
                                } else if (d0Var instanceof cq) {
                                    d69.cf cfVar = new d69.cf(p70.q.H(((cq) d0Var).C, Boolean.TRUE));
                                    if (p79.b5.BX(((cq) d0Var).B, str2)) {
                                        return cfVar;
                                    }
                                } else if (d0Var instanceof c7) {
                                    d69.bh bhVar = d69.bh.CH;
                                    if (p79.b5.BX(((c7) d0Var).B, str2)) {
                                        return bhVar;
                                    }
                                } else if (d0Var instanceof c6) {
                                    d69.b8 b8VarB3 = b4.b.B3(((c6) d0Var).C);
                                    c6.b bVar6 = ((c6) d0Var).D;
                                    d69.d0 d0VarB38 = bVar6 != null ? bVar6.B38() : null;
                                    String str32 = ((c6) d0Var).F;
                                    if (str32 != null) {
                                        k32.cm cmVar3 = k32.cm.B;
                                        String strH3 = k32.cm.H(str32);
                                        if (strH3 == null) {
                                            strH3 = null;
                                        }
                                        k32.dg dgVarB3 = strH3 != null ? k32.dg.B(strH3) : null;
                                        if (dgVarB3 != null) {
                                            str3 = dgVarB3.B;
                                        } else {
                                            str3 = null;
                                        }
                                    } else {
                                        str3 = null;
                                    }
                                    d69.cd cdVar = new d69.cd(b8VarB3, d0VarB38, str3);
                                    if (p79.b5.BX(((c6) d0Var).B, str2)) {
                                        return cdVar;
                                    }
                                } else if (d0Var instanceof c3) {
                                    d69.b5 b5Var = d69.b5.CH;
                                    if (p79.b5.BX(((c3) d0Var).B, str2)) {
                                        return b5Var;
                                    }
                                } else if (d0Var instanceof bs) {
                                    boolean z17 = ((bs) d0Var).C;
                                    boolean z18 = ((bs) d0Var).D;
                                    c79.fd fdVar2 = ((bs) d0Var).F;
                                    if (fdVar2 != null) {
                                        float f = fdVar2.B;
                                        if (0.1f > f || f > 0.9f) {
                                            fdVar = null;
                                        } else {
                                            float f22 = fdVar2.C;
                                            if (0.1f > f22 || f22 > 0.9f) {
                                                fdVar = null;
                                            } else {
                                                fdVar = fdVar2;
                                            }
                                        }
                                    } else {
                                        fdVar = null;
                                    }
                                    c79.fc fcVar = ((bs) d0Var).H;
                                    float f59 = fcVar != null ? fcVar.B : 2.0f;
                                    c79.fc fcVar2 = ((bs) d0Var).H;
                                    d69.g gVar = new d69.g(z17, z18, fdVar, ((bs) d0Var).G ? new k65.bz(f59, fcVar2 != null ? fcVar2.C : 0.0f) : null, ((bs) d0Var).J, ((bs) d0Var).K);
                                    if (p79.b5.BX(((bs) d0Var).B, str2)) {
                                        return gVar;
                                    }
                                } else if (d0Var instanceof cz) {
                                    d69.fr frVar = new d69.fr(((cz) d0Var).D, d68.dh.B(((cz) d0Var).F, ((cz) d0Var).D));
                                    if (p70.q.H(((cz) d0Var).C, "ambient") && p79.b5.BX(((cz) d0Var).B, str2)) {
                                        return frVar;
                                    }
                                } else {
                                    if (d0Var instanceof c9) {
                                        return new d69.bk(((c9) d0Var).B);
                                    }
                                    if (d0Var instanceof c4) {
                                        d69.b6 b6Var = new d69.b6(((c4) d0Var).C);
                                        if (p79.b5.BX(((c4) d0Var).B, str2)) {
                                            return b6Var;
                                        }
                                    } else {
                                        if (d0Var instanceof cp) {
                                            return new d69.d5(((cp) d0Var).C);
                                        }
                                        if (d0Var instanceof br) {
                                            return new d69.f(((br) d0Var).B);
                                        }
                                        if (d0Var instanceof cf) {
                                            return new d69.cc(q67.f.BB(((cf) d0Var).B), ((cf) d0Var).B38());
                                        }
                                        if (d0Var instanceof cl) {
                                            d69.cq cqVarB = ((cl) d0Var).B();
                                            if (p79.b5.BX(((cl) d0Var).B, str2)) {
                                                return cqVarB;
                                            }
                                        } else if (!p70.q.H(d0Var, cj.INSTANCE)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                }
                            }
                        }
                    } else if (p79.b5.BX(((bz) d0Var).B, str2)) {
                        String lowerCase3 = ((bz) d0Var).C.toLowerCase(Locale.ROOT);
                        lowerCase3.getClass();
                        if (!k32.cw.B.H(lowerCase3)) {
                            lowerCase3 = null;
                        }
                        if (lowerCase3 != null) {
                            return new d69.b1(lowerCase3, ((bz) d0Var).D != null);
                        }
                        dVar.invoke("a comment_thread echo with a malformed thread id");
                        return null;
                    }
                }
                return dxVar;
            } catch (IllegalArgumentException unused) {
                dVar.invoke("not a state echo in a wire shape this build reads");
                return null;
            }
        } catch (IllegalArgumentException unused2) {
        }
    }

    public static int D(q14.b4 b4Var) {
        boolean zH = p70.q.H(F(b4Var, "names"), "v2");
        String strF = F(b4Var, "level");
        if (p70.q.H(F(b4Var, "tip"), "page")) {
            strF = null;
        }
        if (strF == null) {
            return 1;
        }
        int iHashCode = strF.hashCode();
        if (iHashCode == -1495015604) {
            if (strF.equals("commenter")) {
                return zH ? 4 : 5;
            }
            return 1;
        }
        if (iHashCode != 3619493) {
            return (iHashCode == 570398262 && strF.equals("interact")) ? 5 : 1;
        }
        if (strF.equals("view")) {
            return zH ? 2 : 3;
        }
        return 1;
    }

    public static final String F(q14.b4 b4Var, String str) {
        Object obj = b4Var.get(str);
        q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
        if (b9Var != null) {
            return b9Var.B();
        }
        return null;
    }
}
