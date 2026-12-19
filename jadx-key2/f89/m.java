package f89;

import c84.cd;
import c84.cq;
import c84.d0;
import c84.g4;
import c84.g6;
import c89.b6;
import c91.bg;
import d3.br;
import d37.db;
import d54.ss;
import d98.d03;
import d98.d05;
import d98.d07;
import d98.d08;
import d98.d14;
import d98.fq;
import d98.hq;
import e65.bq;
import e65.c5;
import e67.b8;
import f04.dp;
import f04.f0;
import f04.fx;
import f07.bv;
import f15.fc;
import f33.qr;
import f60.d4;
import f60.d9;
import f60.dc;
import f60.fv;
import f60.jc;
import f84.dl;
import f84.dm;
import f88.bb;
import f88.bc_;
import f88.f1;
import f88.f7;
import f88.jr;
import f88.js;
import f88.jt;
import f88.k3;
import f88.kk;
import f88.km;
import f88.kv;
import f88.ld;
import f88.lj;
import f88.pk;
import f88.pl;
import f88.pp;
import f88.sz;
import f88.tg;
import f88.th;
import f88.tj;
import f88.tk;
import f88.tl;
import f88.tx;
import h9.bs;
import h9.cj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import k32.d5;
import k32.dx;
import p52.b2;
import p52.b3;
import p52.b7;
import p52.b9;
import p52.bh;
import p90.b4;
import p90.cx;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public final p69.b B;
    public cx B0;
    public volatile br B1;
    public final b64.q B2;
    public final HashMap B3;
    public p83.g B4;
    public final HashMap B5;
    public final c26.t C;
    public final p69.b D;
    public final p69.b F;
    public final p69.b G;
    public final p96.f H;
    public final b4 J;
    public final p80.x K;
    public final k26.s L;
    public final Integer M;
    public final boolean N;
    public final boolean P;
    public final p69.g Q;
    public final boolean R;
    public final cj S;
    public final cj T;
    public final cj V;
    public final cj W;
    public final j92.k X;
    public final j92.m Z;

    public m(p69.b bVar, c26.t tVar, p69.b bVar2, hq hqVar, p69.b bVar3, p96.f fVar, b4 b4Var, p80.x xVar, k26.s sVar, Integer num, boolean z, boolean z8, p69.g gVar, boolean z10, int i) {
        p69.b dbVar = (i & 8) != 0 ? new db((byte) 26) : hqVar;
        b4Var = (i & 64) != 0 ? null : b4Var;
        sVar = (i & 256) != 0 ? k26.r.INSTANCE : sVar;
        num = (i & 512) != 0 ? null : num;
        z = (i & 1024) != 0 ? false : z;
        z8 = (i & 2048) != 0 ? false : z8;
        z10 = (i & 8192) != 0 ? false : z10;
        this.B = bVar;
        this.C = tVar;
        this.D = bVar2;
        this.F = dbVar;
        this.G = bVar3;
        this.H = fVar;
        this.J = b4Var;
        this.K = xVar;
        this.L = sVar;
        this.M = num;
        this.N = z;
        this.P = z8;
        this.Q = gVar;
        this.R = z10;
        s sVar2 = s.J;
        bs bsVar = bs.CJ;
        this.S = new cj(sVar2, bsVar);
        this.T = new cj(t.BF(sVar2), bs.CL);
        this.V = h9.j.BH(null);
        this.W = new cj(sVar2, bsVar);
        this.X = new j92.k();
        this.Z = new j92.m();
        b64.q qVar = new b64.q();
        qVar.CF = sVar;
        qVar.CJ = b9.CF;
        qVar.CK = q.F;
        this.B2 = qVar;
        this.B3 = new HashMap();
        this.B5 = new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    public static f B0(b bVar, int i, boolean z, boolean z8) {
        List listB;
        boolean z10;
        Set setB39;
        f90.h hVarD6 = i != Integer.MAX_VALUE ? f0.D6(bVar.B(), i, z, z8) : null;
        if (hVarD6 == null || (listB = hVarD6.B38()) == null) {
            listB = bVar.B();
        }
        p76.n nVarQ = p52.v.Q(listB);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = nVarQ.iterator();
        while (((p76.m) it).CH) {
            Object next = ((bh) it).next();
            if (!((f88.v) listB.get(((Number) next).intValue())).D().L()) {
                linkedHashSet.add(next);
            }
        }
        if (linkedHashSet.isEmpty()) {
            Set setB310 = hVarD6 != null ? hVarD6.B39() : null;
            if (setB310 == null) {
            }
        } else {
            Iterator it2 = linkedHashSet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    Set setB311 = hVarD6 != null ? hVarD6.B39() : null;
                    z10 = setB311 == null && !setB311.isEmpty();
                } else if (!b0.c.BK(((f88.v) listB.get(((Number) it2.next()).intValue())).D().D())) {
                }
            }
        }
        if (hVarD6 != null && (setB39 = hVarD6.B39()) != null) {
            linkedHashSet.addAll(setB39);
        }
        return new f(listB, linkedHashSet, z10);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[LOOP:6: B:43:0x00e4->B:137:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00df  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.lang.String] */
    public static final d05 L(m mVar, b bVar) {
        boolean z;
        boolean z8;
        int size;
        int i;
        Object obj;
        boolean z10;
        d14 d14VarC4;
        k3 k3VarD = bVar.D();
        List<f88.v> listB = bVar.B();
        ArrayList arrayList = new ArrayList();
        for (f88.v vVar : listB) {
            String strB5 = bv.B5(vVar);
            p51.k kVarC4 = strB5 != null ? f07.l.C4(vVar.D().D(), strB5) : null;
            if (kVarC4 != null) {
                arrayList.add(kVarC4);
            }
        }
        ArrayList arrayList2 = new ArrayList(b3.B5(arrayList, 10));
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList.get(i24);
            i24++;
            arrayList2.add((String) ((p51.k) obj2).CF);
        }
        ?? BN = b0.c.BN(arrayList2, "\n\n");
        p83.f fVar = k3VarD.Z;
        p83.f fVar2 = k3VarD.B0;
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj3 = arrayList.get(i39);
            i39++;
            b7.BB(arrayList3, (List) ((p51.k) obj3).CG);
        }
        ArrayList arrayListCZ = b2.CZ(fVar, arrayList3);
        if (listB.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = listB.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            bb bbVarD = ((f88.v) it.next()).D().D();
            f88.z zVar = bbVarD instanceof f88.z ? (f88.z) bbVarD : null;
            if (zVar != null) {
                z = true;
                if (zVar.F) {
                    break;
                }
            }
        }
        b9 b9Var = b9.CF;
        Collection collection = b9Var;
        if (fVar2 != null) {
            collection = fVar2;
        }
        if (collection.isEmpty()) {
            if (!arrayListCZ.isEmpty()) {
                size = arrayListCZ.size();
                i = 0;
                while (true) {
                    if (i < size) {
                        obj = arrayListCZ.get(i);
                        i++;
                        if (l60.f.B0(((g6) obj).C)) {
                            z8 = true;
                        }
                    }
                }
            }
            z8 = false;
        } else {
            Iterator it2 = collection.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    if (!arrayListCZ.isEmpty()) {
                        size = arrayListCZ.size();
                        i = 0;
                        while (true) {
                            if (i < size) {
                                obj = arrayListCZ.get(i);
                                i++;
                                if (l60.f.B0(((g6) obj).C)) {
                                }
                            }
                        }
                    }
                    z8 = false;
                } else if (b96.b.B4((cq) it2.next())) {
                }
                z8 = true;
            }
        }
        d14 d14VarB = null;
        if (BN.equals(BN) && (d14VarC4 = dp.C4(arrayList2, k3VarD.BV, z8)) != null) {
            String strC = d14VarC4.C();
            if (strC.length() > 0 && !z) {
                d08.K(strC);
            }
            d14VarB = d14.B(d14VarC4, null);
        }
        if (!z && !d08.K(BN)) {
            k33.b3.B(BN);
        }
        String str = k3VarD.B;
        int i100 = k3VarD.F;
        cd cdVar = k3VarD.P;
        tx txVar = k3VarD.B6;
        String str2 = k3VarD.B9;
        boolean z11 = k3VarD.M;
        tk tkVar = k3VarD.BK;
        pk pkVar = k3VarD.BL;
        ?? r16 = BN;
        ?? Substring = r16;
        if (!BN.equals(BN)) {
            Substring = r16;
            if (d08.K(BN)) {
                Substring = BN.substring(0, 20001);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = listB.iterator();
        while (it3.hasNext()) {
            bb bbVarD2 = ((f88.v) it3.next()).D().D();
            f88.z zVar2 = bbVarD2 instanceof f88.z ? (f88.z) bbVarD2 : null;
            List list = zVar2 != null ? zVar2.CF : null;
            if (list == null) {
                list = b9Var;
            }
            b7.BB(arrayList4, list);
        }
        p83.f fVar3 = k3VarD.B0;
        p83.f fVar4 = k3VarD.B1;
        p83.f fVar5 = k3VarD.B2;
        Long l = k3VarD.K;
        String str3 = k3VarD.M ? k3VarD.N : k3VarD.C;
        String str4 = k3VarD.B4;
        tg tgVar = k3VarD.B5;
        boolean z12 = k3VarD.C9;
        String str5 = k3VarD.BB;
        tl tlVarBN = fx.BN(k3VarD);
        if (fx.BR(k3VarD)) {
            z10 = false;
        } else {
            if (!listB.isEmpty()) {
                Iterator it4 = listB.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        bb bbVarD3 = ((f88.v) it4.next()).D().D();
                        f88.z zVar3 = bbVarD3 instanceof f88.z ? (f88.z) bbVarD3 : null;
                        if (zVar3 != null && zVar3.B) {
                            z10 = false;
                        }
                    }
                }
            }
            z10 = true;
        }
        boolean z13 = k3VarD.BZ;
        boolean z14 = k3VarD.C0;
        pl plVar = k3VarD.C1;
        boolean z15 = k3VarD.C2;
        boolean z16 = k3VarD.C3;
        String str6 = k3VarD.C4;
        km kmVar = k3VarD.T;
        km kmVar2 = kmVar;
        if (kmVar == null || !mVar.R || ((fVar2 != null && !fVar2.isEmpty()) || !arrayListCZ.isEmpty() || !((p52.b) k3VarD.B1).isEmpty() || !((p52.b) k3VarD.B2).isEmpty())) {
            kmVar2 = null;
        }
        return new d05(str, i100, cdVar, txVar, str2, z11, BN, tkVar, pkVar, fVar3, arrayListCZ, fVar4, fVar5, null, Substring, arrayList4, l, str3, str4, tgVar, str5, tlVarBN, z10, d14VarB, z13, z14, plVar, z15, z16, str6, kmVar2, z12, 0, 256, 13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [d98.d07] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4, types: [d98.d03, d98.d07] */
    public final List B(List list, Map map) {
        bq bqVar;
        String strB39;
        if (map.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ?? B = (d07) it.next();
            if (B instanceof d03) {
                d03 d03Var = (d03) B;
                List<c5> list2 = d03Var.J;
                ArrayList arrayList2 = new ArrayList(b3.B5(list2, 10));
                boolean z = false;
                for (c5 c5Var : list2) {
                    if ((c5Var instanceof bq) && (strB39 = (bqVar = (bq) c5Var).B39()) != null) {
                        lj ljVar = (lj) map.get(dx.B(dx.B(strB39).D()));
                        bg bgVarB42 = ljVar != null ? ljVar.B42() : null;
                        if (bgVarB42 != null) {
                            bq bqVarB41 = bqVar.B41(bgVarB42);
                            if (bqVarB41 != c5Var) {
                                z = true;
                            }
                            c5Var = bqVarB41;
                        }
                    }
                    arrayList2.add(c5Var);
                }
                if (z) {
                    B = d03.B(d03Var, arrayList2, null, false, null, null, false, -65, 3);
                    String str = B.B;
                    HashMap map2 = this.B3;
                    d dVar = (d) map2.get(str);
                    if (dVar != null) {
                        map2.put(str, d.B38(dVar, B));
                    }
                }
            }
            arrayList.add(B);
        }
        return arrayList;
    }

    public final void B1() {
        if (this.B0 != null) {
            return;
        }
        this.B0 = p90.b9.BF(this.H, null, 0, new d70.br((Object) this, (p58.f) null, (byte) 24), 3);
    }

    public final d07 C(List list, int i, int i24, boolean z, f90.k kVar) {
        d dVar = (d) this.B3.get(((b) list.get(i)).C());
        if (dVar == null) {
            return null;
        }
        int iH = kVar != null ? kVar.H() : Integer.MAX_VALUE;
        d07 d07VarB39 = dVar.B39();
        if (dVar.B40(list, i, i24, z, kVar != null ? kVar.G() : null, iH)) {
            return d07VarB39;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015d A[EDGE_INSN: B:100:0x015d->B:82:0x015d BREAK  A[LOOP:0: B:6:0x0020->B:79:0x0154], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x015d A[EDGE_INSN: B:101:0x015d->B:82:0x015d BREAK  A[LOOP:0: B:6:0x0020->B:79:0x0154], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:63:0x0124  */
    /* JADX WARN: Code duplicated, block: B:66:0x012a  */
    /* JADX WARN: Code duplicated, block: B:67:0x012d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0131  */
    /* JADX WARN: Code duplicated, block: B:73:0x0138  */
    /* JADX WARN: Code duplicated, block: B:75:0x0140  */
    /* JADX WARN: Code duplicated, block: B:77:0x0148  */
    /* JADX WARN: Code duplicated, block: B:99:0x015d A[EDGE_INSN: B:99:0x015d->B:82:0x015d BREAK  A[LOOP:0: B:6:0x0020->B:79:0x0154], SYNTHETIC] */
    public final int D(List list, int i) {
        tx txVar;
        tx txVar2;
        k3 k3VarD;
        f88.v vVar;
        bb bbVarD;
        f88.b3 b3Var;
        bc_ bc_VarD;
        int i24 = i + 1;
        k3 k3VarD2 = ((b) list.get(i)).D();
        d0 d0VarF = ((b) list.get(i)).F();
        d0 d0Var = d0.CF;
        if (d0VarF != d0Var) {
            cd cdVar = k3VarD2.P;
            cd cdVar2 = cd.CK;
            if (cdVar != cdVar2) {
                loop0: while (i24 < list.size()) {
                    b bVar = (b) list.get(i24);
                    b bVar2 = (b) list.get(i24 - 1);
                    if (bVar.F() == d0Var || bVar.D().P == cdVar2 || bVar.D().BN) {
                        break;
                    }
                    boolean z = k3VarD2.BN;
                    tk tkVar = k3VarD2.BK;
                    if (z || bVar.D().BR || k3VarD2.BR) {
                        break;
                    }
                    k26.s sVar = this.L;
                    if (sVar instanceof k26.q) {
                        break;
                    }
                    if (!sVar.equals(k26.r.INSTANCE)) {
                        o80.k.X();
                        return 0;
                    }
                    if (!fx.BJ(bVar.D()).isEmpty() || (bVar.D().BK instanceof th) || (tkVar instanceof th) || (bVar.D().BK instanceof tj) || (tkVar instanceof tj) || bVar.D().B9 != null) {
                        break;
                    }
                    ArrayList arrayListBK = fx.BK(bVar.D());
                    if (!arrayListBK.isEmpty()) {
                        int size = arrayListBK.size();
                        int i39 = 0;
                        while (i39 < size) {
                            Object obj = arrayListBK.get(i39);
                            i39++;
                            if (((ld) obj).CB()) {
                                break loop0;
                            }
                        }
                        txVar = bVar.D().B6;
                        txVar2 = tx.D;
                        if (!p70.q.H(txVar, txVar2)) {
                            break;
                        }
                        if (!this.P && p70.q.H(bVar2.D().C(), "end_turn")) {
                            if (this.N) {
                                vVar = (f88.v) b2.CF(bVar2.B());
                                if (vVar != null) {
                                    bbVarD = null;
                                } else {
                                    bbVarD = null;
                                }
                                if (bbVarD instanceof f88.b3) {
                                    b3Var = (f88.b3) bbVarD;
                                } else {
                                    b3Var = null;
                                }
                                if ((b3Var != null ? b3Var.H : null) instanceof sz) {
                                    break;
                                    break;
                                }
                                if (!p70.q.H(k3VarD2.B6, txVar2)) {
                                    k3VarD = bVar2.D();
                                    if (k3VarD.G) {
                                        Set set = g4.B;
                                        if (g4.B(k3VarD.C())) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                i24++;
                            } else {
                                List listB = bVar2.B();
                                if (!listB.isEmpty()) {
                                    Iterator it = listB.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((f88.v) it.next()).D().D() instanceof f88.z) {
                                                vVar = (f88.v) b2.CF(bVar2.B());
                                                if (vVar != null || (bc_VarD = vVar.D()) == null) {
                                                    bbVarD = null;
                                                } else {
                                                    bbVarD = bc_VarD.D();
                                                }
                                                if (bbVarD instanceof f88.b3) {
                                                    b3Var = (f88.b3) bbVarD;
                                                } else {
                                                    b3Var = null;
                                                }
                                                if ((b3Var != null ? b3Var.H : null) instanceof sz) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (!p70.q.H(k3VarD2.B6, txVar2)) {
                                    k3VarD = bVar2.D();
                                    if (k3VarD.G) {
                                        Set set2 = g4.B;
                                        if (g4.B(k3VarD.C())) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                i24++;
                            }
                        } else {
                            if (!p70.q.H(k3VarD2.B6, txVar2)) {
                                k3VarD = bVar2.D();
                                if (k3VarD.G) {
                                    Set set3 = g4.B;
                                    if (g4.B(k3VarD.C())) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i24++;
                        }
                    } else {
                        txVar = bVar.D().B6;
                        txVar2 = tx.D;
                        if (!p70.q.H(txVar, txVar2)) {
                            break;
                            break;
                        }
                        if (!this.P) {
                            if (!p70.q.H(k3VarD2.B6, txVar2)) {
                                k3VarD = bVar2.D();
                                if (k3VarD.G) {
                                    Set set4 = g4.B;
                                    if (g4.B(k3VarD.C())) {
                                        break;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i24++;
                        } else {
                            if (!p70.q.H(k3VarD2.B6, txVar2)) {
                                k3VarD = bVar2.D();
                                if (k3VarD.G) {
                                    Set set5 = g4.B;
                                    if (g4.B(k3VarD.C())) {
                                        break;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i24++;
                        }
                    }
                }
            }
        }
        return i24;
    }

    public final s F() {
        return (s) this.S.getValue();
    }

    public final s G() {
        return (s) this.W.getValue();
    }

    public final v H() {
        return (v) this.T.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r20v2, types: [java.util.ArrayList] */
    public final w J(f60.db dbVar, f88.dx dxVar, q qVar) {
        p83.l lVarBC;
        boolean z;
        ?? arrayList;
        boolean z8;
        dbVar.DH();
        jc jcVar = dbVar instanceof jc ? (jc) dbVar : null;
        k26.s sVar = this.L;
        fc fcVarG9 = jcVar != null ? ((dl) jcVar).G9(sVar) : null;
        f87.k kVarBZ = q33.k.BZ(dbVar, sVar);
        String strB4 = fcVarG9 != null ? fcVarG9.B4() : dbVar.CJ();
        d4 d4VarDZ = dbVar.DZ();
        kv kvVarB = dc.B(dbVar, sVar);
        Long lValueOf = kvVarB != null ? Long.valueOf(kvVarB.D) : null;
        if (fcVarG9 == null || (lVarBC = fcVarG9.BN()) == null) {
            lVarBC = dbVar.BC();
        }
        fv fvVarCP = dbVar.CP();
        long j = dbVar.B2().JX;
        if (q33.k.B9(dbVar.CP(), dbVar.BL()) && kVarBZ.equals(f87.b.CH)) {
            z = dbVar.F0() == null;
        }
        boolean zBooleanValue = ((Boolean) this.G.invoke()).booleanValue();
        List listDP = dbVar.DP();
        String strD0 = dbVar.D0();
        boolean zCS = dbVar.CS();
        boolean z10 = dbVar.CG() != null;
        if (this.N) {
            p83.f fVar = dbVar.B7().C;
            arrayList = new ArrayList();
            for (Object obj : fVar) {
                jt jtVar = (jt) obj;
                if (jtVar.B44() && jtVar.B39() == jr.CG && jtVar.B42() != js.CH) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = b9.CF;
        }
        f1 f1VarM = dbVar.M();
        if (f1VarM != null) {
            z8 = f1VarM.M;
        }
        return new w(dxVar, strB4, qVar, d4VarDZ, lValueOf, lVarBC, fvVarCP, j, kVarBZ, z, zBooleanValue, listDP, strD0, z10, arrayList, z8, dbVar.F2(), d9.G(dbVar), d9.H(dbVar), dbVar.CN(), dbVar.DC(), zCS);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009b A[EDGE_INSN: B:38:0x009b->B:39:0x009c BREAK  A[LOOP:4: B:33:0x0084->B:97:?]] */
    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Code duplicated, block: B:95:0x009b A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0062, please report this as an issue */
    public final Object K(b bVar, f90.k kVar, boolean z, g gVar) {
        int iH;
        Integer numB39;
        j92.f fVar;
        List listB;
        Iterator it;
        ArrayList arrayList;
        b bVar2;
        Object objS = gVar.CM;
        p51.j.F(objS);
        boolean z8 = gVar.CP;
        HashMap map = this.B5;
        if (z8) {
            iH = gVar.CL;
            z = gVar.CK;
            numB39 = gVar.CJ;
            bVar2 = gVar.CH;
            arrayList = gVar.CG;
            bVar = gVar.CF;
        } else {
            iH = kVar != null ? kVar.H() : Integer.MAX_VALUE;
            c cVar = (c) fq.G(map, bVar.C());
            boolean z10 = false;
            byte b = 1;
            if (kVar != null && kVar.F()) {
                z10 = true;
            }
            boolean z11 = false;
            if (kVar != null && !kVar.D()) {
                z11 = true;
            }
            f fVarB0 = B0(bVar, iH, z10, !z11);
            numB39 = this.M;
            if (numB39 == null) {
                numB39 = cVar != null ? cVar.B39() : null;
                if (numB39 == null) {
                    fVar = (j92.f) this.D.invoke();
                    numB39 = null;
                    if (fVar != null) {
                        listB = bVar.B();
                        if (!listB.isEmpty()) {
                            fVar = null;
                            break;
                        }
                        it = listB.iterator();
                        do {
                            if (it.hasNext()) {
                                fVar = null;
                                break;
                            }
                        } while (!((f88.v) it.next()).D().H());
                        if (fVar != null) {
                            numB39 = Integer.valueOf(fVar.C);
                        }
                    }
                }
            } else {
                if (bVar.D().P == cd.CK) {
                    numB39 = null;
                }
                if (numB39 == null) {
                    if (cVar != null) {
                    }
                    if (numB39 == null) {
                        fVar = (j92.f) this.D.invoke();
                        numB39 = null;
                        if (fVar != null) {
                            listB = bVar.B();
                            if (!listB.isEmpty()) {
                                fVar = null;
                                break;
                            }
                            it = listB.iterator();
                            do {
                                if (it.hasNext()) {
                                    fVar = null;
                                    break;
                                }
                            } while (!((f88.v) it.next()).D().H());
                            if (fVar != null) {
                                numB39 = Integer.valueOf(fVar.C);
                            }
                        }
                    }
                }
            }
            p83.f<pp> fVar2 = bVar.D().BM;
            List listB38 = fVarB0.B38();
            arrayList = new ArrayList(b3.B5(fVar2, 10));
            for (pp ppVar : fVar2) {
                byte b44 = 13;
                arrayList.add(pp.B(ppVar, p76.v.X((-p52.v.C(listB38, listB38.size(), new d36.h(ppVar.D().CF, b44))) - 1, (-p52.v.C(listB38, listB38.size(), new d36.h(ppVar.D().CG + 1, b44))) - 1), 30));
            }
            gVar.CF = bVar;
            gVar.CG = arrayList;
            gVar.CH = bVar;
            gVar.CJ = numB39;
            gVar.CK = z;
            gVar.CL = iH;
            gVar.CP = true;
            k3 k3VarD = bVar.D();
            boolean z12 = false;
            if (k3VarD.G && !fVarB0.B40()) {
                z12 = true;
            }
            boolean z13 = false;
            if (k3VarD.G && fVarB0.B39().isEmpty()) {
                Set set = g4.B;
                if (g4.D(k3VarD.C())) {
                    z13 = true;
                }
            }
            String str = k3VarD.B;
            List listB39 = fVarB0.B38();
            Set setB39 = fVarB0.B39();
            List listB2 = bVar.B();
            boolean z14 = false;
            if (!listB2.isEmpty()) {
                Iterator it2 = listB2.iterator();
                while (it2.hasNext()) {
                    if (((f88.v) it2.next()).D().C()) {
                        z14 = true;
                        break;
                    }
                }
            }
            c26.t tVar = this.C;
            e67.s sVar = (e67.s) tVar.CK;
            Map map2 = (Map) tVar.CL;
            d5 d5Var = new d5(str);
            Object jVar = map2.get(d5Var);
            if (jVar == null) {
                jVar = new d73.j((g73.b) tVar.CH);
                map2.put(d5Var, jVar);
            }
            d73.j jVar2 = (d73.j) jVar;
            HashMap map3 = (HashMap) tVar.CM;
            d5 d5Var2 = new d5(str);
            Object b8Var = map3.get(d5Var2);
            if (b8Var == null) {
                b8Var = new b8();
                map3.put(d5Var2, b8Var);
            }
            b8 b8Var2 = (b8) b8Var;
            dm dmVar = new dm(numB39, tVar, str, b);
            sVar.getClass();
            ArrayList arrayList2 = new ArrayList(listB39.size());
            Iterator it3 = listB39.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    b8Var2.C().B();
                    l79.k kVarB = b8Var2.B();
                    ArrayList arrayList3 = new ArrayList(b3.B5(listB39, 10));
                    Iterator it4 = listB39.iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(f88.dl.B(((f88.v) it4.next()).D().F()));
                    }
                    objS = sVar.S(str, arrayList2, z12, jVar2, z14, z, setB39, true, kVarB, dmVar, z13, arrayList3, true, new e67.n(sVar, gVar));
                    break;
                }
                b6 b6VarC = ((f88.v) it3.next()).C();
                if (b6VarC == null) {
                    b8Var2.B().K();
                    objS = sVar.BB(str, listB39, z12, z13, jVar2, z, setB39, arrayList, b8Var2.C(), dmVar, new e67.r(sVar, gVar));
                    break;
                }
                arrayList2.add(b6VarC);
            }
            p59.b bVar3 = p59.b.CF;
            bVar2 = bVar;
            if (objS == bVar3) {
                return bVar3;
            }
        }
        c cVar2 = new c(bVar2, z, iH, numB39, (List) objS, arrayList);
        map.put(new d5(bVar.C()), cVar2);
        return cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:113:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0244 A[EDGE_INSN: B:117:0x0244->B:95:0x0244 BREAK  A[LOOP:4: B:80:0x01d3->B:94:0x0240], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1 A[LOOP:3: B:76:0x019b->B:78:0x01a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x01da  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:86:0x0202  */
    /* JADX WARN: Code duplicated, block: B:87:0x0213  */
    /* JADX WARN: Code duplicated, block: B:89:0x0218  */
    /* JADX WARN: Code duplicated, block: B:92:0x0234  */
    /* JADX WARN: Code duplicated, block: B:98:0x026e  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x029f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0113, code lost:
    
        if (r5 != r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x029d, code lost:
    
        if (r5 == r1) goto L100;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x029d -> B:101:0x02a0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(f90.j r28, f89.h r29) {
        /*
            Method dump skipped, instruction units count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f89.m.M(f90.j, f89.h):java.lang.Object");
    }

    public final Object N(b bVar, boolean z, d71.l lVar) {
        Object objV = lVar.CH;
        p51.j.F(objV);
        boolean z8 = lVar.CJ;
        HashMap map = this.B3;
        if (z8) {
            z = lVar.CG;
            bVar = (b) lVar.CK;
        } else {
            d dVar = (d) map.get(bVar.C());
            d07 d07VarB39 = dVar != null ? dVar.B39() : null;
            d05 d05Var = !(d07VarB39 instanceof d05) ? null : (d05) d07VarB39;
            if (d05Var != null && dVar.B40(p52.v.S(bVar), 0, 1, z, null, Integer.MAX_VALUE)) {
                return d05Var;
            }
            k3 k3VarD = bVar.D();
            List listB = bVar.B();
            lVar.CK = bVar;
            lVar.CG = z;
            lVar.CJ = true;
            objV = V(k3VarD, listB, new qr(this, lVar, (byte) 1));
            p59.b bVar2 = p59.b.CF;
            if (objV == bVar2) {
                return bVar2;
            }
        }
        map.put(bVar.C(), new d(p52.v.S(bVar), z, null, Integer.MAX_VALUE, (d05) objV, 0));
        return objV;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0045 -> B:11:0x0048). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0047
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable P(java.util.List r9, f90.k r10, boolean r11, f89.j r12) {
        /*
            r8 = this;
            java.lang.Object r4 = r12.CM
            p51.j.F(r4)
            boolean r0 = r12.CP
            if (r0 == 0) goto L16
            int r3 = r12.CL
            boolean r11 = r12.CK
            java.util.ArrayList r0 = r12.CJ
            java.util.ArrayList r7 = r12.CH
            f90.k r10 = r12.CG
            java.util.List r9 = r12.CF
            goto L48
        L16:
            java.util.ArrayList r7 = new java.util.ArrayList
            int r0 = r9.size()
            r7.<init>(r0)
            r2 = 0
        L20:
            int r0 = r9.size()
            if (r2 >= r0) goto L4d
            int r3 = r8.D(r9, r2)
            r12.CF = r9
            r12.CG = r10
            r12.CH = r7
            r12.CJ = r7
            r12.CK = r11
            r12.CL = r3
            r0 = 1
            r12.CP = r0
            r0 = r8
            r1 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            java.lang.Object r4 = r0.Q(r1, r2, r3, r4, r5, r6)
            p59.b r1 = p59.b.CF
            r0 = r7
            if (r4 != r1) goto L48
            return r1
        L48:
            r0.add(r4)
            r2 = r3
            goto L20
        L4d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f89.m.P(java.util.List, f90.k, boolean, f89.j):java.io.Serializable");
    }

    public final Object Q(List list, int i, int i24, f90.k kVar, boolean z, p58.f fVar) {
        if (((b) list.get(i)).F() == d0.CF) {
            d07 d07VarC = C(list, i, i24, z, null);
            if (d07VarC != null) {
                return d07VarC;
            }
            Object objN = N((b) list.get(i), z, new d71.l(this, fVar, (byte) 11));
            return objN == p59.b.CF ? objN : (d07) objN;
        }
        if (kVar == null) {
            kVar = null;
            break;
        }
        String strG = kVar.G();
        int i39 = i;
        while (true) {
            if (i39 >= i24) {
                kVar = null;
                break;
            }
            if (p70.q.H(((b) list.get(i39)).C(), strG)) {
                break;
            }
            i39++;
        }
        d07 d07VarC2 = C(list, i, i24, z, kVar);
        return d07VarC2 == null ? W(list.subList(i, i24), z, kVar, new l(this, fVar, (byte) 0)) : d07VarC2;
    }

    public final w R() {
        f60.db dbVar = (f60.db) this.B.invoke();
        f88.dx dxVarBL = dbVar.BL();
        b64.q qVar = this.B2;
        f7 text = dbVar.getText();
        text.F();
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            return J(dbVar, dxVarBL, qVar.BZ(dxVarBL, text));
        } finally {
            j4.k.F(lVarB, lVarC, gVarG);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p83.l S(kk kkVar, f90.k kVar, List list) {
        Object objPrevious;
        if (kVar == null) {
            return kkVar.J;
        }
        ListIterator listIterator = list.listIterator(list.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (!p70.q.H(((b) objPrevious).C(), kVar.G()));
        p83.k kVarBuilder = kkVar.J.builder();
        b7.BF(((p52.n) kVarBuilder).B(), new f73.j(this, kVar, (b) objPrevious), true);
        return kVarBuilder.build();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x012f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0144  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x01da  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x0206  */
    /* JADX WARN: Code duplicated, block: B:85:0x020a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0231 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r48v0, types: [java.util.List, p52.b9] */
    /* JADX WARN: Type inference failed for: r48v1 */
    /* JADX WARN: Type inference failed for: r48v2, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0208 -> B:89:0x0234). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x022f -> B:88:0x0232). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object T(java.util.List r50, f90.k r51, boolean r52, f89.k r53) {
        /*
            Method dump skipped, instruction units count: 1259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f89.m.T(java.util.List, f90.k, boolean, f89.k):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0240  */
    /* JADX WARN: Code duplicated, block: B:106:0x0243  */
    /* JADX WARN: Code duplicated, block: B:109:0x025f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0265  */
    /* JADX WARN: Code duplicated, block: B:114:0x026f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0281  */
    /* JADX WARN: Code duplicated, block: B:117:0x0284  */
    /* JADX WARN: Code duplicated, block: B:123:0x0290  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:143:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x028d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0269 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:? A[LOOP:7: B:49:0x0134->B:168:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0136  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0 A[DONT_INVERT, PHI: r0 r1 r2 r3 r4 r7 r11 r15 r39
      0x01a0: PHI (r0v1 f88.k3) = (r0v0 f88.k3), (r0v0 f88.k3), (r0v2 f88.k3) binds: [B:61:0x015c, B:63:0x0164, B:75:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r1v1 f89.m) = (r1v0 f89.m), (r1v0 f89.m), (r1v2 f89.m) binds: [B:61:0x015c, B:63:0x0164, B:75:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r2v45 d98.d14) = (r2v14 d98.d14), (r2v14 d98.d14), (r2v46 d98.d14) binds: [B:61:0x015c, B:63:0x0164, B:75:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r3v4 int) = (r3v2 int), (r3v2 int), (r3v6 int) binds: [B:61:0x015c, B:63:0x0164, B:75:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r4v15 int) = (r4v40 int), (r4v41 int), (r4v42 int) binds: [B:61:0x015c, B:63:0x0164, B:75:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v0 java.lang.String), (r7v2 java.lang.String) binds: [B:61:0x015c, B:63:0x0164, B:75:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r11v2 java.util.List) = (r11v19 java.util.List), (r11v20 java.util.List), (r11v21 java.util.List) binds: [B:61:0x015c, B:63:0x0164, B:75:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r15v4 java.lang.String) = (r15v1 java.lang.String), (r15v1 java.lang.String), (r15v5 java.lang.String) binds: [B:61:0x015c, B:63:0x0164, B:75:0x019c] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r39v1 java.util.List) = (r39v0 java.util.List), (r39v0 java.util.List), (r39v2 java.util.List) binds: [B:61:0x015c, B:63:0x0164, B:75:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:93:0x020d  */
    /* JADX WARN: Code duplicated, block: B:95:0x021f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0222  */
    /* JADX WARN: Code duplicated, block: B:99:0x0226  */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0198, code lost:
    
        if (r14 != r9) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01c9, code lost:
    
        if (r14 == r9) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V(f88.k3 r38, java.util.List r39, f33.qr r40) {
        /*
            Method dump skipped, instruction units count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f89.m.V(f88.k3, java.util.List, f33.qr):java.lang.Object");
    }

    public final Object W(List list, boolean z, f90.k kVar, l lVar) {
        List listDT;
        int iH;
        Object objT = lVar.CJ;
        p51.j.F(objT);
        if (lVar.CK) {
            iH = lVar.CH;
            z = lVar.CG;
            listDT = (List) lVar.CM;
            kVar = (f90.k) lVar.CL;
        } else {
            listDT = b2.DT(list);
            iH = kVar != null ? kVar.H() : Integer.MAX_VALUE;
            lVar.CL = kVar;
            lVar.CM = listDT;
            lVar.CG = z;
            lVar.CH = iH;
            lVar.CK = true;
            objT = T(listDT, kVar, z, new k(this, lVar));
            p59.b bVar = p59.b.CF;
            if (objT == bVar) {
                return bVar;
            }
        }
        d03 d03Var = (d03) objT;
        this.B3.put(((b) b2.C1(listDT)).C(), new d(listDT, z, kVar != null ? kVar.G() : null, iH, d03Var, 0));
        return d03Var;
    }

    public final void X(Set set) {
        Set setKeySet = this.B3.keySet();
        setKeySet.getClass();
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            if (!ss.B8((String) it.next(), set)) {
                it.remove();
            }
        }
        Set set2 = set;
        this.B5.keySet().retainAll(set2);
        c26.t tVar = this.C;
        if (((Map) tVar.CJ) == null) {
            ((Map) tVar.CL).keySet().retainAll(set2);
        }
        ((HashMap) tVar.CM).keySet().retainAll(set2);
        ((HashMap) tVar.CN).keySet().retainAll(set2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    public final void Z(s sVar, v vVar) {
        List list = sVar.C;
        if (vVar.equals(H())) {
            s sVarF = F();
            Object objCF = b2.CF(list);
            d03 d03Var = objCF instanceof d03 ? (d03) objCF : null;
            if (d03Var == null || d03Var.Q || d03Var.B9) {
                d03Var = null;
            }
            if (d03Var != null) {
                List list2 = d03Var.B4;
                Object objCF2 = b2.CF(sVarF.C);
                d03 d03Var2 = objCF2 instanceof d03 ? (d03) objCF2 : null;
                if (d03Var2 == null || d03Var2.Q || d03Var2.B9) {
                    d03Var2 = null;
                }
                if (!p70.q.H(list2, d03Var2 != null ? d03Var2.B4 : null) || list.size() != sVarF.C.size() || sVar.B.B(sVarF.B)) {
                    this.W.setValue(sVar);
                }
            } else {
                this.W.setValue(sVar);
            }
        } else {
            this.W.setValue(sVar);
        }
        this.S.setValue(sVar);
        this.T.setValue(vVar);
        z zVar = sVar.D;
        this.V.setValue(zVar != null ? zVar.C : null);
    }
}
