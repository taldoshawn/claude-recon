package f92;

import d54.ss;
import f60.hz;
import f60.j0;
import f60.j1;
import f60.jn;
import f60.k0;
import f88.k3;
import f88.ks;
import f88.kt;
import f88.kx;
import f88.lt;
import f88.lx;
import f88.m0;
import f88.n7;
import f88.tp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class bb {
    public final cj B;
    public final gf C;
    public String G;
    public long H;
    public boolean J;
    public long K;
    public boolean L;
    public boolean M;
    public p90.cx N;
    public final f04.f4 R;
    public boolean S;
    public final p90.b0 D = p90.b9.C();
    public volatile p90.b0 F = p90.b9.C();
    public final ArrayList P = new ArrayList();
    public List Q = p52.b9.CF;
    public final b9 T = new b9(this);

    public bb(cj cjVar) {
        this.B = cjVar;
        this.C = cjVar.J();
        this.R = new f04.f4(cjVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    public static k0 M(ArrayList arrayList) {
        boolean z;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k0 k0Var = ((k) obj).B;
            if (k0Var != null) {
                arrayList2.add(k0Var);
            }
        }
        Iterator it = arrayList2.iterator();
        Object next = null;
        if (it.hasNext()) {
            next = it.next();
            while (it.hasNext()) {
                k0 k0Var2 = (k0) it.next();
                k0 k0Var3 = (k0) next;
                k0 k0VarH = m.H(k0Var3, k0Var2);
                Boolean bool = k0Var2.H;
                LinkedHashMap linkedHashMapBJ = p52.bk.BJ(k0Var3.J, k0Var2.J);
                if (!k0Var3.L) {
                    z = k0Var2.L;
                }
                if (p70.q.H(k0Var2.C, j0.CH)) {
                    k0Var2 = k0Var3;
                }
                next = k0.B(k0VarH, null, null, null, null, bool, linkedHashMapBJ, z, k0Var2.M, 159);
            }
        }
        return (k0) next;
    }

    public final void B(p69.b bVar) {
        p90.b9.BF(this.B.P, null, 0, new f52.b0((Object) this, (Object) bVar, (byte) 23), 3);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void C(k kVar) {
        boolean z;
        boolean z8;
        Object objPrevious;
        j jVar = j.CK;
        kVar.H(jVar);
        String str = kVar.D;
        k0 k0Var = kVar.B;
        kx kxVar = k0Var != null ? k0Var.G : null;
        gf gfVar = this.C;
        byte b = 0;
        if (kxVar != null) {
            gfVar.B8.setValue(Boolean.TRUE);
            gfVar.B9.setValue(null);
            Iterator it = kVar.B0.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                f89.p.CP(gfVar, ((k32.d5) next).B, false);
            }
        }
        p83.j jVarD = gfVar.D();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarD) {
            if (((k) obj) == kVar) {
                break;
            } else {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            k kVar2 = (k) obj2;
            if (kVar2.C() == jVar && kVar.G(kVar2)) {
                arrayList2.add(obj2);
            }
        }
        kVar.X = arrayList2;
        if (str != null) {
            p83.j jVarD2 = gfVar.D();
            ListIterator listIterator = jVarD2.listIterator(((p52.b) jVarD2).B());
            do {
                if (!listIterator.hasPrevious()) {
                    o80.k.B0("List contains no element matching the predicate.");
                    return;
                }
                objPrevious = listIterator.previous();
            } while (((k) objPrevious).D == null);
            z = objPrevious != kVar;
        }
        if (str == null && kVar.X.isEmpty()) {
            z8 = true;
            if (!kVar.V && gfVar.Z() != null) {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        kVar.W = z8;
        boolean zL = L(kVar);
        f60.df dfVar = f60.df.CH;
        if (zL || z || J(kVar)) {
            G(kVar, dfVar);
            return;
        }
        if (!kVar.W) {
            this.B.B(new b6(kVar, dfVar, b));
        }
        if (str == null) {
            B(new b4(this, kVar, (byte) 2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004f A[EDGE_INSN: B:18:0x004f->B:19:0x0050 BREAK  A[LOOP:0: B:14:0x003f->B:57:?]] */
    public final void D(k kVar) {
        boolean z;
        Object obj;
        long j = kVar.S;
        k0 k0Var = kVar.B;
        cj cjVar = this.B;
        kVar.S = Math.min(j, cjVar.K().F);
        boolean zL = L(kVar);
        gf gfVar = this.C;
        if (!zL) {
            z = false;
            break;
        }
        z = true;
        if ((k0Var != null ? k0Var.G : null) == null && kVar.B() != h.CH) {
            ArrayList arrayListCZ = p52.b2.CZ(gfVar.D(), this.P);
            if (!arrayListCZ.isEmpty()) {
                int size = arrayListCZ.size();
                int i = 0;
                do {
                    if (i >= size) {
                        z = false;
                        break;
                    } else {
                        obj = arrayListCZ.get(i);
                        i++;
                    }
                } while (!kVar.G((k) obj));
            } else {
                z = false;
                break;
            }
        }
        kVar.L = z;
        ((cj) cjVar.V.CF).M(new s(31L, 92, m.B));
        gfVar.B6.setValue(((p84.b) gfVar.D()).add((Object) kVar));
        if ((k0Var != null ? k0Var.G : null) != null) {
            ArrayList arrayListH = H();
            HashSet hashSet = kVar.B0;
            int size2 = arrayListH.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj2 = arrayListH.get(i24);
                i24++;
                ss.B0(((kt) obj2).CG.B, hashSet);
            }
        }
        if ((k0Var != null ? k0Var.F : null) instanceof hz) {
            this.R.C = true;
        }
        if (gfVar.Z() != null || cjVar.B8.CP.D) {
            Q(kVar);
            return;
        }
        if (!cjVar.G.B) {
            B(new b4(kVar, this));
            return;
        }
        List list = kVar.F;
        if (list == null || !list.isEmpty() || this.L) {
            return;
        }
        ListIterator listIterator = ((p84.b) gfVar.D()).listIterator(0);
        while (listIterator.hasNext()) {
            k kVar2 = (k) listIterator.next();
            if (kVar2.F != null) {
                G(kVar2, f60.df.CH);
            }
        }
    }

    public final Object F(p69.g gVar, p58.f fVar) {
        if (this.D.S()) {
            cj.H(g04.bd.KT);
            return m.C;
        }
        p90.b0 b0VarC = p90.b9.C();
        p90.b0 b0Var = this.F;
        this.B.L(new f91.bv(gVar, b0VarC, (byte) 6));
        p99.h hVar = new p99.h(fVar.getContext());
        byte b = 25;
        hVar.J(b0VarC.BL(), new e99.q(b, 2, null));
        hVar.J(this.D.BL(), new d58.t((byte) 28, 2, null));
        hVar.J(b0Var.BL(), new d58.t((byte) 29, 2, null));
        hVar.K(p90.b9.B5(this.B.P.CF).D2(), new f81.n((byte) 3, 1, null));
        return p99.h.F(hVar, fVar);
    }

    public final void G(k kVar, f60.dj djVar) {
        this.B.B(new b6(kVar, djVar, (byte) 0));
        gf gfVar = this.C;
        gfVar.B6.setValue(((p84.b) gfVar.D()).G(kVar));
        Iterator it = kVar.X.iterator();
        while (it.hasNext()) {
            G((k) it.next(), f60.df.CH);
        }
        this.S = true;
    }

    public final ArrayList H() {
        p83.j jVarC9 = this.C.B.C9();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarC9) {
            if (obj instanceof kt) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            m0 m0Var = ((kt) obj2).KB;
            m0Var.getClass();
            if (!(m0Var instanceof ks)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public final boolean J(k kVar) {
        Object objPrevious;
        if (!kVar.W) {
            return false;
        }
        cj cjVar = this.B;
        if (cjVar.B8.BB()) {
            return true;
        }
        if (this.C.Z() == null) {
            return false;
        }
        ArrayList arrayListH = H();
        ListIterator listIterator = arrayListH.listIterator(arrayListH.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (!p70.q.H(((kt) objPrevious).KB, lx.CH));
        kt ktVar = (kt) objPrevious;
        if (ktVar == null) {
            return true;
        }
        String str = ktVar.CG.B;
        String str2 = cjVar.B0.CP;
        return str2 != null ? p70.q.H(str, str2) : false;
    }

    public final boolean K(String str) {
        tp tpVar = (tp) this.C.B.BC().get(str != null ? new k32.d5(str) : null);
        return tpVar != null && tpVar.J() && tpVar.BJ == null && tpVar.BV != 2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fc  */
    public final boolean L(k kVar) {
        boolean zEquals;
        String str;
        boolean zEquals2;
        List list = kVar.F;
        gf gfVar = this.C;
        f88.f1 f1VarZ = gfVar.Z();
        if (f1VarZ == null) {
            return false;
        }
        String str2 = f1VarZ.F;
        String str3 = f1VarZ.D;
        if (list != null) {
            return gfVar.BF() != null && p52.b2.DZ(list).equals(p52.b2.DZ((List) gfVar.B0.getValue()));
        }
        k0 k0Var = kVar.B;
        if (k0Var == null) {
            String str4 = kVar.C;
            if (str4 == null) {
                str4 = str3;
            }
            if (!p70.q.H(str4, str3)) {
                return false;
            }
            String str5 = kVar.D;
            if (str5 == null) {
                str5 = str2;
            }
            if (str5 == null) {
                zEquals2 = true;
                if (str2 != null) {
                    zEquals2 = false;
                }
            } else if (str2 != null) {
                zEquals2 = str5.equals(str2);
            } else {
                zEquals2 = false;
            }
            return zEquals2;
        }
        j1 j1Var = k0Var.C;
        Boolean bool = k0Var.H;
        c84.k kVarBF = gfVar.BF();
        if (bool != null) {
            n7 n7Var = f1VarZ.H;
            if (n7Var == null || !Boolean.valueOf(n7Var.B).equals(bool)) {
                return false;
            }
            String str6 = n7Var.C;
            k32.ff ffVar = str6 != null ? new k32.ff(str6) : null;
            return p70.q.H(f07.b5.BR(j1Var, ffVar), ffVar);
        }
        j1 j1Var2 = k0Var.B;
        String str7 = null;
        if (kVarBF != null && (str = kVarBF.G) != null) {
            k32.fh fhVar = new k32.fh(str);
            if (fhVar.B.length() <= 0) {
                fhVar = null;
            }
            if (fhVar != null) {
                str7 = fhVar.B;
            }
        }
        k32.fh fhVar2 = str7 != null ? new k32.fh(str7) : null;
        if (!p70.q.H(f07.b5.BR(j1Var2, fhVar2), fhVar2)) {
            return false;
        }
        String str8 = f1VarZ.G;
        k32.ff ffVar2 = str8 != null ? new k32.ff(str8) : null;
        if (!p70.q.H(f07.b5.BR(j1Var, ffVar2), ffVar2)) {
            return false;
        }
        j1 j1Var3 = k0Var.D;
        String str9 = kVarBF != null ? kVarBF.F : null;
        Object objBR = f07.b5.BR(j1Var3, str9 != null ? new k32.dt(str9) : null);
        k32.dt dtVar = (k32.dt) objBR;
        String str10 = dtVar != null ? dtVar.B : null;
        if (str10 != null ? str10.equals("none") : false) {
            objBR = null;
        }
        k32.dt dtVar2 = (k32.dt) objBR;
        String str11 = dtVar2 != null ? dtVar2.B : null;
        String str12 = kVarBF != null ? kVarBF.F : null;
        if (str11 == null) {
            zEquals = true;
            if (str12 != null) {
                zEquals = false;
            }
        } else if (str12 != null) {
            zEquals = str11.equals(str12);
        } else {
            zEquals = false;
        }
        if (!zEquals) {
            return false;
        }
        j1 j1Var4 = k0Var.F;
        Boolean bool2 = kVarBF != null ? kVarBF.C : null;
        if (!p70.q.H(f07.b5.BR(j1Var4, bool2), bool2)) {
            return false;
        }
        kx kxVar = k0Var.G;
        if (kxVar != null) {
            f80.d dVar = this.B.B4.CM;
            if (kxVar != (dVar != null ? (kx) dVar.CG : null)) {
                return false;
            }
        }
        Map map = k0Var.J;
        if (map.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!p70.q.H(((Map) gfVar.Z.getValue()).get(new k32.d3(((k32.d3) entry.getKey()).B)), (Boolean) entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    public final void N() {
        f60.b1.D("intent ask the hub again whether the conversation is archived", new g59.b2[0]);
        this.B.L(new f67.v(this, (byte) 20));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public final void P(String str, f60.fz fzVar, boolean z) {
        boolean z8;
        f60.fz fzVar2 = f60.fz.CG;
        gf gfVar = this.C;
        cj cjVar = this.B;
        if (fzVar != fzVar2) {
            z8 = false;
            if (cjVar.G.B && gfVar.Z() == null) {
                z8 = true;
            }
        } else {
            z8 = true;
        }
        k32.d7 d7Var = new k32.d7(str);
        if (!z8) {
            d7Var = null;
        }
        String str2 = d7Var != null ? d7Var.B : null;
        gfVar.BB.setValue(str2 != null ? new k32.d7(str2) : null);
        if (!z) {
            this.K = cjVar.K().F;
        }
        this.G = null;
        ListIterator listIterator = ((p84.b) gfVar.D()).listIterator(0);
        while (listIterator.hasNext()) {
            k kVar = (k) listIterator.next();
            if (kVar.D != null) {
                if (kVar.C() == (z8 ? j.CF : j.CK)) {
                    G(kVar, f60.dh.CH);
                }
            }
        }
        if (z8) {
            return;
        }
        p90.b0 b0Var = new p90.b0(p90.b9.B5(cjVar.P.CF));
        if (!z && cjVar.J) {
            cjVar.B(new b6(this, b0Var, (byte) 1));
        }
        k kVar2 = new k(null, null, str, null, 11);
        kVar2.J = p52.v.S(b0Var);
        kVar2.S = this.K;
        D(kVar2);
    }

    public final void Q(k kVar) {
        h7 h7Var;
        ListIterator listIterator = ((p84.b) this.C.D()).listIterator(0);
        while (listIterator.hasNext()) {
            k kVar2 = (k) listIterator.next();
            if (kVar2.C() == j.CG && kVar.G(kVar2)) {
                kVar2.M = p52.b2.D0(kVar2.M, kVar);
            }
        }
        kVar.H(j.CH);
        b7 b7Var = new b7(kVar, this);
        cj cjVar = this.B;
        kVar.H = cjVar.Q(b7Var);
        cjVar.B2.B2(kVar.S);
        k0 k0Var = kVar.B;
        String str = kVar.C;
        if (str != null) {
            bm bmVar = new bm();
            bmVar.M(0);
            bmVar.H(str);
            h7Var = new h7(12, bmVar.L());
        } else {
            String str2 = kVar.D;
            if (str2 != null) {
                bm bmVar2 = new bm();
                bmVar2.M(2);
                bmVar2.H(str2);
                h7Var = new h7(12, bmVar2.L());
            } else if (k0Var == null) {
                List list = kVar.F;
                if (list == null) {
                    list = p52.b9.CF;
                }
                bm bmVar3 = new bm();
                bmVar3.M(19);
                t.BV(bmVar3, list);
                h7Var = new h7(12, bmVar3.L());
            } else {
                boolean z = k0Var.M;
                Map map = k0Var.J;
                if (map.isEmpty()) {
                    Boolean bool = k0Var.H;
                    if (bool != null) {
                        boolean zEquals = bool.equals(Boolean.TRUE);
                        k32.ff ffVar = (k32.ff) f07.b5.BR(k0Var.C, null);
                        String str3 = ffVar != null ? ffVar.B : null;
                        if (str3 == null) {
                            str3 = null;
                        }
                        bm bmVar4 = new bm();
                        bmVar4.M(22);
                        bmVar4.M(zEquals ? 1 : 0);
                        bmVar4.G(str3);
                        bmVar4.M(z ? 1 : 0);
                        h7Var = new h7(12, bmVar4.L());
                    } else {
                        bm bmVar5 = new bm();
                        bmVar5.M(16);
                        bmVar5.M(z ? 1 : 0);
                        m.B1(bmVar5, k0Var);
                        h7Var = new h7(12, bmVar5.L());
                    }
                } else {
                    List<Map.Entry> listDT = p52.b2.DT(map.entrySet());
                    bm bmVar6 = new bm();
                    bmVar6.M(4);
                    bmVar6.P(listDT.size());
                    for (Map.Entry entry : listDT) {
                        String str4 = ((k32.d3) entry.getKey()).B;
                        boolean zH = p70.q.H(entry.getValue(), Boolean.TRUE);
                        bmVar6.H(str4);
                        bmVar6.M(zH ? 1 : 0);
                    }
                    h7Var = new h7(12, bmVar6.L());
                }
            }
        }
        cjVar.M(new s(kVar.H, h7Var.B, h7Var.C));
        kVar.T = cjVar.B7.CJ.L;
    }

    public final void R(h hVar) {
        gf gfVar = this.C;
        p83.j jVarD = gfVar.D();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarD) {
            k kVar = (k) obj;
            if (kVar.C() == j.CF && kVar.B() == hVar) {
                arrayList.add(obj);
            }
        }
        k kVar2 = (k) p52.b2.CF(arrayList);
        if (kVar2 == null) {
            return;
        }
        if (arrayList.size() != 1) {
            kVar2 = new k(M(arrayList), kVar2.C, kVar2.D, kVar2.F);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            p52.b7.BB(arrayList2, ((k) obj2).J);
        }
        kVar2.J = arrayList2;
        HashSet hashSet = kVar2.B0;
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj3 = arrayList.get(i24);
            i24++;
            p52.b7.BB(arrayList3, ((k) obj3).B0);
        }
        p52.b7.BB(hashSet, arrayList3);
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            o80.k.B1();
            return;
        }
        long j = ((k) it.next()).S;
        while (it.hasNext()) {
            long j30 = ((k) it.next()).S;
            if (j > j30) {
                j = j30;
            }
        }
        kVar2.S = j;
        kVar2.L = L(kVar2);
        int size3 = arrayList.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj4 = arrayList.get(i39);
            i39++;
            ((k) obj4).H(j.CH);
        }
        gfVar.B6.setValue(p83.b.J(p52.b2.D0(p52.b2.CX(gfVar.D(), p52.b2.DZ(arrayList)), kVar2)));
        if (kVar2.F == null) {
            Q(kVar2);
            return;
        }
        if (L(kVar2)) {
            G(kVar2, f60.df.CH);
        } else if (f60.dc.N(gfVar).contains(f88.dz.KC)) {
            G(kVar2, m.C);
        } else {
            Q(kVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[LOOP:1: B:27:0x0059->B:41:?, LOOP_END, SYNTHETIC] */
    public final void S() {
        ArrayList arrayListH;
        int size;
        int i;
        Object obj;
        p83.l lVar;
        p83.c cVar;
        gf gfVar = this.C;
        kx kxVarR = gfVar.R();
        if (kxVarR == null) {
            return;
        }
        f88.dx dxVarC1 = gfVar.B.C1();
        if (dxVarC1 != null && (lVar = dxVarC1.B) != null && (cVar = (p83.c) lVar.values()) != null && !cVar.isEmpty()) {
            Iterator<E> it = cVar.iterator();
            while (true) {
                if (it.hasNext()) {
                    k3 k3Var = (k3) it.next();
                    if (k3Var.D != c84.d0.CF || k3Var.B5 != null) {
                    }
                } else if (this.B.B8.CP.S) {
                    arrayListH = H();
                    if (!arrayListH.isEmpty()) {
                        size = arrayListH.size();
                        i = 0;
                        while (i < size) {
                            obj = arrayListH.get(i);
                            i++;
                            if (((kt) obj).KB instanceof lt) {
                                kxVarR = com.anthropic.claude.conversation.bardhub.sends.b.BH(kxVarR);
                                break;
                            }
                        }
                    }
                }
                kxVarR = null;
            }
        } else if (this.B.B8.CP.S) {
            arrayListH = H();
            if (!arrayListH.isEmpty()) {
                size = arrayListH.size();
                i = 0;
                while (i < size) {
                    obj = arrayListH.get(i);
                    i++;
                    if (((kt) obj).KB instanceof lt) {
                        kxVarR = com.anthropic.claude.conversation.bardhub.sends.b.BH(kxVarR);
                        break;
                    }
                }
            }
        } else {
            kxVarR = null;
        }
        gfVar.B9.setValue(kxVarR);
    }

    public final k0 T(jn jnVar) {
        gf gfVar = this.C;
        p83.j jVarD = gfVar.D();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarD) {
            if (((k) obj).C().compareTo(j.CH) <= 0) {
                arrayList.add(obj);
            }
        }
        k0 k0VarB = m.B(arrayList);
        kx kxVar = k0VarB.G;
        if (kxVar == null || !kx.CF.contains(kxVar) || (kxVar == kx.CH && (((Boolean) gfVar.B7.getValue()).booleanValue() || p70.q.H(jnVar.N().L, new f60.gd(kx.CG, true))))) {
            kxVar = null;
        }
        return k0.B(k0VarB, null, null, null, kxVar, null, null, false, false, 1007);
    }
}
