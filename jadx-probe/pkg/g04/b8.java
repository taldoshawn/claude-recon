package g04;

import c70.mp;
import c84.d0;
import c89.f2;
import d2.fn;
import d54.ss;
import d98.fq;
import f04.dp;
import f53.d4;
import f60.d6;
import f60.d8;
import f60.db;
import f60.dc;
import f60.gw;
import f60.jc;
import f84.dl;
import f88.cw;
import f88.dx;
import f88.g6;
import f88.k3;
import f88.k7;
import f88.kc;
import f88.kp;
import f88.ks;
import f88.kt;
import f88.kv;
import f88.kw;
import f88.lk;
import f88.ln;
import f88.lq;
import f88.lr;
import f88.lx;
import f88.lz;
import f88.m0;
import f88.pt;
import f88.t0;
import f88.tp;
import f88.tq;
import f88.tr;
import f88.ts;
import f88.tt;
import f88.vw;
import f94.cl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import k32.d5;
import p52.bk;
import p52.bm;

/* JADX INFO: loaded from: classes.dex */
public abstract class b8 {
    public static final long B;
    public static final /* synthetic */ int C = 0;

    static {
        int i = g37.p.C;
        B = p80.j.P(g37.p.B);
    }

    public static final HashSet B(db dbVar, String str) {
        p78.l lVarBR = p78.t.BR(new p52.b0(dbVar.BC().entrySet(), (byte) 1), new d4(str, (byte) 27));
        HashSet hashSet = new HashSet();
        p78.k kVar = new p78.k(lVarBR);
        while (kVar.hasNext()) {
            Map.Entry entry = (Map.Entry) kVar.next();
            d5 d5Var = new d5(((tp) entry.getValue()).C);
            String str2 = ((tp) entry.getValue()).D;
            d5 d5Var2 = null;
            if (str2 != null) {
                d5Var2 = new d5(str2);
            }
            p52.b7.BB(hashSet, p52.t.C0(new d5[]{d5Var, d5Var2}));
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x007d A[RETURN] */
    public static final int B0(kc kcVar, p69.g gVar) {
        f88.bb bbVarD = kcVar.B().D();
        int iB1 = g6.B1(bbVarD);
        if (iB1 == -1) {
            o80.k.X();
            return 0;
        }
        if (iB1 != 0) {
            if (iB1 != 1) {
                if (iB1 == 2) {
                    if (kcVar.C().C() <= 0) {
                        return 0;
                    }
                    return 2;
                }
                if (iB1 != 3) {
                    return 0;
                }
                f88.b3 b3Var = (f88.b3) bbVarD;
                t0 t0Var = b3Var.H;
                if (t0Var != null ? f07.b5.BB(t0Var) : ((Boolean) gVar.invoke(b3Var.B)).booleanValue()) {
                    return 3;
                }
                return 0;
            }
            return 1;
        }
        c89.b6 b6Var = ((f88.x) bbVarD).B;
        int iR = g6.R(b6Var);
        if (iR == -1) {
            o80.k.X();
            return 0;
        }
        if (iR != 0) {
            if (iR == 1 || iR == 2 || iR == 3) {
                if (kcVar.C().C() > 0) {
                    return 2;
                }
                return 0;
            }
            if (iR != 4) {
                return 0;
            }
            f2 f2Var = (f2) b6Var;
            if (p70.q.H(f2Var.V, Boolean.TRUE) || !((Boolean) gVar.invoke(f2Var.D)).booleanValue()) {
                return 0;
            }
            return 3;
        }
        return 1;
    }

    public static final void B1(h hVar, String str, String str2) {
        tp tpVar = (tp) fq.H(hVar.BC(), str);
        if (tpVar == null || tpVar.BJ != null || str2 == null || !N(hVar, str, tpVar, str2)) {
            return;
        }
        p83.l lVarBC = hVar.BC();
        d5 d5Var = new d5(str);
        String str3 = tpVar.D;
        if (str3 == null) {
            str3 = tpVar.C;
        }
        hVar.B3(lVarBC.BB(d5Var, tp.B(tpVar, null, str2, str3, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -7, 65535)));
    }

    public static final boolean B2(h hVar, tp tpVar, String str) {
        p83.l lVar;
        ts tsVar = tpVar.B;
        tq tqVar = tsVar instanceof tq ? (tq) tsVar : null;
        if ((tqVar != null ? tqVar.H() : null) == null) {
            return false;
        }
        dx dxVarC1 = hVar.C1();
        if (dxVarC1 != null && (lVar = dxVarC1.B) != null && fq.B4(lVar, str)) {
            return false;
        }
        p83.j<kw> jVarC9 = hVar.C9();
        if (jVarC9 != null && jVarC9.isEmpty()) {
            return false;
        }
        for (kw kwVar : jVarC9) {
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (p70.q.H(ktVar.KB, lz.CH) && p70.q.H(ktVar.CG.B, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void B3(cl clVar, mp mpVar) {
        Map.Entry entryL = L(clVar, Q(clVar));
        if (entryL != null) {
            if (((tp) entryL.getValue()).BJ != null) {
                entryL = null;
            }
            if (entryL != null) {
                clVar.B3(clVar.B.BC().BB(entryL.getKey(), tp.B((tp) entryL.getValue(), null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, mpVar, null, null, null, null, -1, 63487)));
            }
        }
    }

    public static final void B4(h hVar, String str, long j) {
        tp tpVar = (tp) fq.H(hVar.BC(), str);
        if (tpVar != null) {
            if (!P(tpVar)) {
                tpVar = null;
            }
            if (tpVar != null) {
                p83.l lVarBC = hVar.BC();
                d5 d5Var = new d5(str);
                Long l = tpVar.G;
                if (l != null) {
                    j = l.longValue();
                }
                hVar.B3(lVarBC.BB(d5Var, tp.B(tpVar, null, null, null, Long.valueOf(j), null, tpVar.J + 1, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -81, 65535)));
            }
        }
    }

    public static final void B5(h hVar, String str, long j) {
        tp tpVar = (tp) fq.H(hVar.BC(), str);
        if (tpVar != null) {
            if (!P(tpVar) || tpVar.H != null) {
                tpVar = null;
            }
            if (tpVar != null) {
                hVar.B3(hVar.BC().BB(new d5(str), tp.B(tpVar, null, null, null, null, Long.valueOf(j), 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -33, 65535)));
            }
        }
    }

    public static final void B6(h hVar, int i, boolean z, long j, cw cwVar) {
        tt ttVarB38;
        Map.Entry entryL = L(hVar, Q(hVar));
        if (entryL == null) {
            return;
        }
        tt ttVar = ((tp) entryL.getValue()).BT;
        if (ttVar == null) {
            ttVar = new tt();
        }
        if (z) {
            lr lrVarB39 = ttVar.B39();
            if (lrVarB39 == null) {
                lrVarB39 = new lr(j, i);
            }
            ttVarB38 = tt.B38(ttVar, null, lr.B38(lrVarB39, i, p52.b2.CZ(lrVarB39.B39(), p52.v.V(cwVar))), null, 5);
        } else {
            lr lrVarB41 = ttVar.B41();
            if (lrVarB41 == null) {
                lrVarB41 = new lr(j, i);
            }
            ttVarB38 = tt.B38(ttVar, lr.B38(lrVarB41, i, p52.b2.CZ(lrVarB41.B39(), p52.v.V(cwVar))), null, null, 6);
        }
        hVar.B3(hVar.BC().BB(entryL.getKey(), tp.B((tp) entryL.getValue(), null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, ttVarB38, -1, 32767)));
    }

    public static final String B7(h hVar, String str) {
        d5 d5Var;
        Map.Entry entryM = str == null ? M(hVar, hVar.BC()) : K(hVar, str, hVar.BC());
        if (entryM == null) {
            hVar.DQ(hVar.W() + 1);
        } else {
            hVar.B3(hVar.BC().BB(entryM.getKey(), tp.B((tp) entryM.getValue(), null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, ((tp) entryM.getValue()).BG + 1, null, null, null, false, null, null, null, null, null, null, -1, 65519)));
        }
        if (entryM == null || (d5Var = (d5) entryM.getKey()) == null) {
            return null;
        }
        return d5Var.B;
    }

    public static final void B8(h hVar, Long l) {
        for (Map.Entry entry : hVar.BC().entrySet()) {
            String str = ((d5) entry.getKey()).B;
            tp tpVar = (tp) entry.getValue();
            k7 k7VarF = tpVar.F();
            Long l52 = tpVar.B6;
            if (k7VarF != null && k7VarF.B51()) {
                if (l52 == null && l != null) {
                    long jLongValue = l.longValue();
                    String strFJ = k7VarF.FJ();
                    dx dxVarBL = hVar.BL();
                    Long l53 = tpVar.B2;
                    if (l53 != null && l53.longValue() >= jLongValue && tpVar.BJ == null && !tpVar.BC && !fq.B4(dxVarBL.B, tpVar.C) && !fq.B4(dxVarBL.B, strFJ)) {
                        hVar.B3(hVar.BC().BB(new d5(str), tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, l, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -67108865, 65535)));
                    }
                }
                if (l52 != null && fq.B4(hVar.BL().B, k7VarF.FJ())) {
                    hVar.B3(hVar.BC().BB(new d5(str), tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -67108865, 65535)));
                }
            }
        }
    }

    public static final void B9(h hVar, String str, b3 b3Var) {
        tp tpVar = (tp) fq.H(hVar.BC(), str);
        if (tpVar != null) {
            if (tpVar.K != null) {
                tpVar = null;
            }
            if (tpVar != null) {
                hVar.B3(hVar.BC().BB(new d5(str), tp.B(tpVar, null, null, null, null, null, 0, Long.valueOf(b3Var.B), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -129, 65535)));
            }
        }
    }

    public static final boolean BB(tp tpVar, String str) {
        if (p70.q.H(tpVar.C, str)) {
            return true;
        }
        String str2 = tpVar.D;
        if (str2 != null ? str2.equals(str) : false) {
            return true;
        }
        k7 k7VarF = tpVar.F();
        String strFJ = k7VarF != null ? k7VarF.FJ() : null;
        return strFJ != null ? strFJ.equals(str) : false;
    }

    public static final void BC(h hVar, String str, String str2) {
        Object next;
        Iterator it = hVar.BC().entrySet().iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            if (!((tp) entry.getValue()).J() && p70.q.H(((tp) entry.getValue()).C, str)) {
                break;
            }
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            ts tsVar = ((tp) entry2.getValue()).B;
            tq tqVar = !(tsVar instanceof tq) ? null : (tq) tsVar;
            if (tqVar == null || p70.q.H(tqVar.G().FJ(), str2)) {
                return;
            }
            hVar.B3(hVar.BC().BB(entry2.getKey(), tp.B((tp) entry2.getValue(), tq.C(tqVar, k7.B38(tqVar.G(), str2, null, 0, 0, 0, null, 0, 2147483646), 0L, 0L, 0L, null, false, 126), null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -2, 65535)));
        }
    }

    public static final List BD(dx dxVar, tp tpVar) {
        k7 k7VarF = tpVar.F();
        if (k7VarF == null) {
            return p52.b9.CF;
        }
        String strFJ = k7VarF.FJ();
        List listC = dxVar.C();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Object obj : listC) {
            if (z) {
                arrayList.add(obj);
            } else {
                k3 k3Var = (k3) obj;
                if (!p70.q.H(k3Var.B, strFJ)) {
                    String str = k3Var.B4;
                    if (str != null ? str.equals(strFJ) : false) {
                    }
                }
                arrayList.add(obj);
                z = true;
            }
        }
        return p52.b2.BT(arrayList, 1);
    }

    public static final String BF(h hVar, String str) {
        p83.l lVar;
        p83.c cVar;
        Object next;
        dx dxVarC1 = hVar.C1();
        if (dxVarC1 == null || (lVar = dxVarC1.B) == null || (cVar = (p83.c) lVar.values()) == null) {
            return null;
        }
        Iterator<E> it = cVar.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            k3 k3Var = (k3) next;
            if (k3Var.D == d0.CG) {
                String str2 = k3Var.B4;
                if (str2 != null ? str2.equals(str) : false) {
                    break;
                }
            }
        }
        k3 k3Var2 = (k3) next;
        if (k3Var2 == null) {
            return null;
        }
        d5 d5Var = new d5(k3Var2.B);
        String str3 = d5Var.B;
        if (p70.q.H(str3, str) || !fq.B4(hVar.BL().B, str3)) {
            d5Var = null;
        }
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void BG(h hVar, long j, boolean z) {
        int iNextIndex;
        Long l;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if ((kwVar instanceof kv) && (l = ((kv) kwVar).G) != null && l.longValue() == j) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex >= 0) {
            Object obj = hVar.C9().get(iNextIndex);
            obj.getClass();
            if (((kv) obj).L != z) {
                p83.j jVarC10 = hVar.C9();
                Object obj2 = hVar.C9().get(iNextIndex);
                obj2.getClass();
                hVar.BZ(((p84.b) jVarC10).set(iNextIndex, (Object) kv.B38((kv) obj2, z, null, 1791)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void BH(h hVar, ks ksVar, long j) {
        int iNextIndex;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if (kwVar instanceof kv) {
                kv kvVar = (kv) kwVar;
                if (kvVar.isOpen() && kvVar.D == j) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex >= 0) {
            p83.j jVarC10 = hVar.C9();
            Object obj = hVar.C9().get(iNextIndex);
            obj.getClass();
            hVar.BZ(((p84.b) jVarC10).set(iNextIndex, (Object) kv.B38((kv) obj, false, ksVar, 1279)));
        }
    }

    public static final void BJ(h hVar, b3 b3Var, p69.g gVar) {
        for (Map.Entry entry : hVar.BC().entrySet()) {
            String str = ((d5) entry.getKey()).B;
            tp tpVar = (tp) entry.getValue();
            if (tpVar.W == null) {
                d8 d8Var = tpVar.BJ;
                d6 d6Var = d8Var instanceof d6 ? (d6) d8Var : null;
                if (d6Var != null && d6Var.C() && (tpVar.B instanceof tq)) {
                    List listBD = BD(hVar.BL(), tpVar);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listBD) {
                        if (((k3) obj).D == d0.CG) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        ss.Z(((k3) obj2).B, arrayList2);
                    }
                    if (S(hVar, arrayList2, gVar)) {
                        hVar.B3(hVar.BC().BB(new d5(str), tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, Long.valueOf(b3Var.B), null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -131073, 65535)));
                    }
                }
            }
        }
    }

    public static final List BK(dx dxVar, tp tpVar) {
        k3 k3Var;
        p83.l lVar = dxVar.B;
        String str = tpVar.C;
        String strC = tpVar.C();
        if (p70.q.H(strC, str)) {
            return p52.v.S(p52.v.S(new d5(str)));
        }
        p52.s sVar = new p52.s();
        p52.s sVar2 = new p52.s();
        String str2 = str;
        int i = 0;
        while (str2 != null) {
            int i24 = i + 1;
            if (i >= lVar.size() || (k3Var = (k3) fq.H(lVar, str2)) == null) {
                break;
            }
            if (k3Var.D == d0.CG) {
                sVar2.addFirst(new d5(str2));
            } else if (!sVar2.isEmpty()) {
                sVar.addFirst(sVar2);
                sVar2 = new p52.s();
            }
            if (str2.equals(strC)) {
                if (!sVar2.isEmpty()) {
                    sVar.addFirst(sVar2);
                }
                return sVar;
            }
            str2 = k3Var.C;
            i = i24;
        }
        return p52.v.S(p52.v.S(new d5(str)));
    }

    public static final ArrayList BL(dx dxVar, tp tpVar) {
        return p52.b3.B6(BK(dxVar, tpVar));
    }

    public static final boolean BP(h hVar, String str) {
        p83.j<kw> jVarC9 = hVar.C9();
        if (jVarC9 != null && jVarC9.isEmpty()) {
            return false;
        }
        for (kw kwVar : jVarC9) {
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                m0 m0Var = ktVar.KB;
                if (p70.q.H(m0Var, lx.CH) || m0Var.XT()) {
                    if (p70.q.H(ktVar.CG.B, str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public static final void BQ(h hVar, long j) {
        boolean z;
        Object next;
        Object next2;
        Long lH;
        kv kvVarG = dc.G(hVar);
        if (kvVarG != null) {
            z = kvVarG.D == j;
        }
        if (z) {
            J(hVar);
        }
        Iterator it = hVar.BC().entrySet().iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            if (!((tp) entry.getValue()).J() && (lH = ((tp) entry.getValue()).H()) != null && lH.longValue() == j) {
                break;
            }
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 == null) {
            Iterator it2 = hVar.BC().entrySet().iterator();
            while (true) {
                next2 = null;
                if (!it2.hasNext()) {
                    break;
                }
                next2 = it2.next();
                Long lH2 = ((tp) ((Map.Entry) next2).getValue()).H();
                if (lH2 != null && lH2.longValue() == j) {
                    break;
                }
            }
            entry2 = (Map.Entry) next2;
        }
        if (entry2 != null) {
            hVar.B3(hVar.BC().BB(entry2.getKey(), tp.B((tp) entry2.getValue(), null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -33554433, 65535)));
        }
    }

    public static final void C(h hVar, Map.Entry entry, lq lqVar, long j) {
        tt ttVar = ((tp) entry.getValue()).BT;
        if (ttVar == null || ttVar.B40() != null) {
            return;
        }
        if (ttVar.B41() == null && ttVar.B39() == null) {
            return;
        }
        hVar.B3(hVar.BC().BB(entry.getKey(), tp.B((tp) entry.getValue(), null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, tt.B38(ttVar, null, null, new lk(lqVar, j), 3), -1, 32767)));
    }

    public static final void D(h hVar, lq lqVar, long j, String str) {
        H(hVar);
        Map.Entry entryL = L(hVar, str);
        if (entryL == null) {
            return;
        }
        C(hVar, entryL, lqVar, j);
    }

    public static void F(h hVar, b3 b3Var, String str, boolean z, Long l, long j, boolean z8, k26.s sVar, int i) {
        p83.l lVarBC;
        if ((i & 2) != 0) {
            str = Q(hVar);
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            j = 0;
        }
        if ((i & 32) != 0) {
            z8 = false;
        }
        if ((i & 64) != 0) {
            sVar = k26.r.INSTANCE;
        }
        jc jcVar = hVar instanceof jc ? (jc) hVar : null;
        if (jcVar == null || (lVarBC = ((dl) jcVar).G9(sVar).BN()) == null) {
            lVarBC = hVar.BC();
        }
        Map.Entry entryM = z ? M(hVar, lVarBC) : K(hVar, str, lVarBC);
        p84.f fVarBuilder = ((p84.b) hVar.C9()).BS(new g((byte) 11)).builder();
        int iB = fVarBuilder.B();
        for (int i24 = 0; i24 < iB; i24++) {
            kw kwVar = (kw) fVarBuilder.get(i24);
            if (kwVar instanceof kv) {
                kv kvVar = (kv) kwVar;
                if (kvVar.isOpen()) {
                    fVarBuilder.set(i24, kv.B38(kv.B38(kvVar, false, kp.CH, 1279), false, null, 1983));
                }
            }
        }
        boolean z10 = z;
        hVar.BZ(((p84.b) fVarBuilder.G()).add((Object) new kv(str, z10, b3Var.B, j, l, z8, true, false, false, vw.CH, sVar)));
        if (entryM == null) {
            hVar.DQ(hVar.W() + 1);
            return;
        }
        C(hVar, entryM, ln.CH, b3Var.B);
        tp tpVar = (tp) bk.B9(hVar.BC(), entryM.getKey());
        hVar.B3(hVar.BC().BB(entryM.getKey(), tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, new f88.p(b3Var.B, z10), null, null, null, 0, null, false, false, 0, tpVar.BF + 1, 0, null, null, null, false, null, null, null, null, null, null, -33554433, 65527)));
    }

    public static final void G(h hVar, b3 b3Var) {
        dp.M(hVar, k.CH);
        for (Map.Entry entry : hVar.BC().entrySet()) {
            String str = ((d5) entry.getKey()).B;
            tp tpVar = (tp) entry.getValue();
            if (!tpVar.J()) {
                c89.q qVar = tpVar.BQ;
                if ((qVar != null ? qVar.B : null) == c89.p.CF) {
                    hVar.B3(hVar.BC().BB(new d5(str), tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, Long.valueOf(b3Var.B), null, -1, 45055)));
                }
            }
        }
    }

    public static final void H(h hVar) {
        if (hVar.F0() instanceof gw) {
            hVar.H(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void J(h hVar) {
        int iNextIndex;
        p83.j jVarC9 = hVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            kw kwVar = (kw) listIterator.previous();
            if ((kwVar instanceof kv) && ((kv) kwVar).J) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex >= 0) {
            p83.j jVarC10 = hVar.C9();
            Object obj = hVar.C9().get(iNextIndex);
            obj.getClass();
            hVar.BZ(((p84.b) jVarC10).set(iNextIndex, (Object) kv.B38((kv) obj, false, null, 1983)));
        }
    }

    public static final Map.Entry K(db dbVar, String str, p83.l lVar) {
        Object next;
        if (str == null) {
            Map.Entry entryL = L(dbVar, null);
            if (entryL == null || !lVar.containsKey(entryL.getKey())) {
                return null;
            }
            return entryL;
        }
        Iterator it = lVar.entrySet().iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            if (!((tp) entry.getValue()).J() && p70.q.H(((tp) entry.getValue()).C, str)) {
                break;
            }
        }
        return (Map.Entry) next;
    }

    public static final Map.Entry L(db dbVar, String str) {
        Object next;
        Object next2;
        if (str != null) {
            Iterator it = dbVar.BC().entrySet().iterator();
            while (true) {
                next2 = null;
                if (!it.hasNext()) {
                    break;
                }
                next2 = it.next();
                Map.Entry entry = (Map.Entry) next2;
                if (!((tp) entry.getValue()).J() && p70.q.H(((tp) entry.getValue()).C, str)) {
                    break;
                }
            }
            Map.Entry entry2 = (Map.Entry) next2;
            if (entry2 != null) {
                return entry2;
            }
        }
        HashSet hashSetL = dc.L(dbVar);
        Iterator it2 = dbVar.BC().entrySet().iterator();
        while (true) {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
            Map.Entry entry3 = (Map.Entry) next;
            if (!((tp) entry3.getValue()).J() && !ss.B7(((tp) entry3.getValue()).C, hashSetL)) {
                break;
            }
        }
        return (Map.Entry) next;
    }

    public static final Map.Entry M(db dbVar, p83.l lVar) {
        Map.Entry entry;
        Object obj;
        HashSet hashSetL = dc.L(dbVar);
        Set setEntrySet = lVar.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setEntrySet) {
            Map.Entry entry2 = (Map.Entry) obj2;
            if (!((tp) entry2.getValue()).J() && !ss.B7(((tp) entry2.getValue()).C, hashSetL)) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.size() <= 1) {
            return (Map.Entry) p52.b2.C3(arrayList);
        }
        Iterator itS = c68.p.S(dbVar.BL().C());
        do {
            ListIterator listIterator = ((bm) itS).CG;
            entry = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            k3 k3Var = (k3) listIterator.previous();
            int size = arrayList.size();
            int i = 0;
            do {
                obj = null;
                if (i >= size) {
                    break;
                }
                obj = arrayList.get(i);
                i++;
            } while (!BB((tp) ((Map.Entry) obj).getValue(), k3Var.B));
            entry = (Map.Entry) obj;
        } while (entry == null);
        return entry == null ? (Map.Entry) p52.b2.C1(arrayList) : entry;
    }

    public static final boolean N(db dbVar, String str, tp tpVar, String str2) {
        String str3 = tpVar.C;
        if (p70.q.H(str2, str3)) {
            return false;
        }
        Collection collectionValues = dbVar.BC().values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (p70.q.H(((tp) it.next()).C, str2)) {
                    return false;
                }
            }
        }
        dx dxVarBL = dbVar.BL();
        HashSet hashSetB = B(dbVar, str);
        p83.l lVar = dxVarBL.B;
        k3 k3Var = (k3) fq.H(lVar, str2);
        String str4 = k3Var != null ? k3Var.C : null;
        int i = 0;
        while (str4 != null) {
            int i24 = i + 1;
            if (i >= lVar.size()) {
                return false;
            }
            if (str4.equals(str3)) {
                return true;
            }
            if (ss.B7(str4, hashSetB)) {
                return false;
            }
            k3 k3Var2 = (k3) fq.H(lVar, str4);
            str4 = null;
            if (k3Var2 != null) {
                str4 = k3Var2.C;
            }
            i = i24;
        }
        return false;
    }

    public static final boolean P(tp tpVar) {
        return (tpVar.J() || tpVar.N != null || tpVar.D()) ? false : true;
    }

    public static final String Q(db dbVar) {
        kt ktVarDW = dbVar.DW();
        return ktVarDW != null ? ktVarDW.CG.B : dbVar.CJ();
    }

    public static final boolean R(db dbVar) {
        Collection<tp> collectionValues = dbVar.BC().values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        for (tp tpVar : collectionValues) {
            if (T(tpVar) && !(tpVar.BJ instanceof f60.d4)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean S(db dbVar, ArrayList arrayList, p69.g gVar) {
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p83.j<kc> jVarB = dbVar.getText().B(((d5) obj).B);
            if (!jVarB.isEmpty()) {
                for (kc kcVar : jVarB) {
                    int iB0 = B0(kcVar, gVar);
                    if (iB0 != 0) {
                        int iX = fn.X(iB0);
                        if (iX == 1) {
                            f88.bb bbVarD = kcVar.B().D();
                            f88.z zVar = bbVarD instanceof f88.z ? (f88.z) bbVarD : null;
                            if ((zVar != null ? zVar.C : null) != pt.CG) {
                                return true;
                            }
                        } else if (iX == 2) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean T(tp tpVar) {
        k7 k7VarF = tpVar.F();
        return k7VarF != null && k7VarF.B40() && tpVar.L == null;
    }

    public static final void V(h hVar, b3 b3Var) {
        String strCJ = hVar.CJ();
        if (strCJ != null) {
            Collection<tp> collectionValues = hVar.BC().values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                for (tp tpVar : collectionValues) {
                    if (!tpVar.J() || p70.q.H(tpVar.C, strCJ)) {
                        return;
                    }
                }
            }
            hVar.B3(hVar.BC().BB(new d5(strCJ), new tp(new tr(b3Var.B, b3Var.C), strCJ, null, -4)));
            J(hVar);
        }
    }

    public static final void W(h hVar, b3 b3Var) {
        Object next;
        Object next2;
        Iterator it = hVar.BC().entrySet().iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            if (T((tp) entry.getValue()) && !(((tp) entry.getValue()).BJ instanceof f60.d4)) {
                break;
            }
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 == null) {
            Iterator it2 = hVar.BC().entrySet().iterator();
            do {
                next2 = null;
                if (!it2.hasNext()) {
                    break;
                } else {
                    next2 = it2.next();
                }
            } while (!T((tp) ((Map.Entry) next2).getValue()));
            entry2 = (Map.Entry) next2;
            if (entry2 == null) {
                return;
            }
        }
        hVar.B3(hVar.BC().BB(entry2.getKey(), tp.B((tp) entry2.getValue(), null, null, null, null, null, 0, null, Long.valueOf(b3Var.B), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -257, 65535)));
    }

    public static final void X(h hVar, String str) {
        tp tpVar = (tp) fq.H(hVar.BC(), str);
        if (tpVar != null) {
            if (tpVar.BH) {
                tpVar = null;
            }
            if (tpVar != null) {
                hVar.B3(hVar.BC().BB(new d5(str), tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -1, 65503)));
            }
        }
    }

    public static final boolean Z(h hVar, tp tpVar) {
        return (fq.B4(hVar.BL().B, tpVar.C) || BP(hVar, tpVar.C)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0248  */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [java.lang.Long, java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [f88.jg, java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v2, types: [f88.jg] */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [f88.jg, f88.tm] */
    /* JADX WARN: Type inference failed for: r30v2, types: [f88.tm] */
    /* JADX WARN: Type inference failed for: r30v7 */
    /* JADX WARN: Type inference failed for: r30v9 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [f88.tm, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r31v2, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r34v1, types: [f88.jh, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r34v2, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r34v3 */
    /* JADX WARN: Type inference failed for: r34v4 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:100:0x0250
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static final void BM(g04.h r69, g04.b3 r70, long r71, p69.g r73, p69.g r74, p69.j r75, p69.g r76, f88.jh r77) {
        /*
            Method dump skipped, instruction units count: 2247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g04.b8.BM(g04.h, g04.b3, long, p69.g, p69.g, p69.j, p69.g, f88.jh):void");
    }
}
