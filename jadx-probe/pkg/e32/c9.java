package e32;

import c70.tl;
import d54.z1;
import d98.dq3;
import d98.dt7;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final class c9 {
    public final e38.bt B;
    public final o88.f B0;
    public final HashSet B1;
    public p69.b B2;
    public final j63.bb C;
    public final c68.bf D;
    public final q41.w F;
    public final g12.j G;
    public final g21.k H;
    public final g12.b J;
    public final g33.n K;
    public final d48.ct L;
    public final e19.cs M;
    public final k64.n N;
    public final e38.l P;
    public final AtomicInteger Q = new AtomicInteger(0);
    public final h9.cf R = new h9.cf(0);
    public final h9.b3 S;
    public final h9.b3 T;
    public final h9.b3 V;
    public final h9.b3 W;
    public final h9.b3 X;
    public HashMap Z;

    public c9(e38.bt btVar, j63.bb bbVar, c68.bf bfVar, q41.w wVar, g12.j jVar, g21.k kVar, g12.b bVar, g33.n nVar, d48.ct ctVar, e19.cs csVar, k64.n nVar2, e38.l lVar) {
        this.B = btVar;
        this.C = bbVar;
        this.D = bfVar;
        this.F = wVar;
        this.G = jVar;
        this.H = kVar;
        this.J = bVar;
        this.K = nVar;
        this.L = ctVar;
        this.M = csVar;
        this.N = nVar2;
        this.P = lVar;
        final byte b = 0;
        this.S = h9.dl.C(new p69.b(this) { // from class: e32.bp
            public final /* synthetic */ c9 CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b44 = b;
                c9 c9Var = this.CG;
                switch (b44) {
                    case 0:
                        ArrayList arrayListBF = ((e38.cm) c9Var.B).BF();
                        ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListBF, 10));
                        int size = arrayListBF.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayListBF.get(i);
                            i++;
                            arrayList.add(new bn((e38.bq) obj));
                        }
                        return arrayList;
                    case 1:
                        Boolean bool = (Boolean) ((e38.cm) c9Var.B).BS.getValue();
                        bool.getClass();
                        return bool;
                    case 2:
                        Boolean bool2 = (Boolean) ((e38.cm) c9Var.B).BT.getValue();
                        bool2.getClass();
                        return bool2;
                    case 3:
                        return Boolean.valueOf(!((e38.cm) c9Var.B).BF().isEmpty());
                    default:
                        ArrayList arrayListBF2 = ((e38.cm) c9Var.B).BF();
                        boolean z = false;
                        if (!arrayListBF2.isEmpty()) {
                            int size2 = arrayListBF2.size();
                            int i24 = 0;
                            while (i24 < size2) {
                                Object obj2 = arrayListBF2.get(i24);
                                i24++;
                                if (((e38.bq) obj2).BL()) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        h9.bs bsVar = h9.bs.CL;
        final byte b44 = 1;
        this.T = new h9.b3(bsVar, new p69.b(this) { // from class: e32.bp
            public final /* synthetic */ c9 CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b410 = b44;
                c9 c9Var = this.CG;
                switch (b410) {
                    case 0:
                        ArrayList arrayListBF = ((e38.cm) c9Var.B).BF();
                        ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListBF, 10));
                        int size = arrayListBF.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayListBF.get(i);
                            i++;
                            arrayList.add(new bn((e38.bq) obj));
                        }
                        return arrayList;
                    case 1:
                        Boolean bool = (Boolean) ((e38.cm) c9Var.B).BS.getValue();
                        bool.getClass();
                        return bool;
                    case 2:
                        Boolean bool2 = (Boolean) ((e38.cm) c9Var.B).BT.getValue();
                        bool2.getClass();
                        return bool2;
                    case 3:
                        return Boolean.valueOf(!((e38.cm) c9Var.B).BF().isEmpty());
                    default:
                        ArrayList arrayListBF2 = ((e38.cm) c9Var.B).BF();
                        boolean z = false;
                        if (!arrayListBF2.isEmpty()) {
                            int size2 = arrayListBF2.size();
                            int i24 = 0;
                            while (i24 < size2) {
                                Object obj2 = arrayListBF2.get(i24);
                                i24++;
                                if (((e38.bq) obj2).BL()) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final byte b56 = 2;
        this.V = h9.dl.C(new p69.b(this) { // from class: e32.bp
            public final /* synthetic */ c9 CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b410 = b56;
                c9 c9Var = this.CG;
                switch (b410) {
                    case 0:
                        ArrayList arrayListBF = ((e38.cm) c9Var.B).BF();
                        ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListBF, 10));
                        int size = arrayListBF.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayListBF.get(i);
                            i++;
                            arrayList.add(new bn((e38.bq) obj));
                        }
                        return arrayList;
                    case 1:
                        Boolean bool = (Boolean) ((e38.cm) c9Var.B).BS.getValue();
                        bool.getClass();
                        return bool;
                    case 2:
                        Boolean bool2 = (Boolean) ((e38.cm) c9Var.B).BT.getValue();
                        bool2.getClass();
                        return bool2;
                    case 3:
                        return Boolean.valueOf(!((e38.cm) c9Var.B).BF().isEmpty());
                    default:
                        ArrayList arrayListBF2 = ((e38.cm) c9Var.B).BF();
                        boolean z = false;
                        if (!arrayListBF2.isEmpty()) {
                            int size2 = arrayListBF2.size();
                            int i24 = 0;
                            while (i24 < size2) {
                                Object obj2 = arrayListBF2.get(i24);
                                i24++;
                                if (((e38.bq) obj2).BL()) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final byte b78 = 3;
        this.W = new h9.b3(bsVar, new p69.b(this) { // from class: e32.bp
            public final /* synthetic */ c9 CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b410 = b78;
                c9 c9Var = this.CG;
                switch (b410) {
                    case 0:
                        ArrayList arrayListBF = ((e38.cm) c9Var.B).BF();
                        ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListBF, 10));
                        int size = arrayListBF.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayListBF.get(i);
                            i++;
                            arrayList.add(new bn((e38.bq) obj));
                        }
                        return arrayList;
                    case 1:
                        Boolean bool = (Boolean) ((e38.cm) c9Var.B).BS.getValue();
                        bool.getClass();
                        return bool;
                    case 2:
                        Boolean bool2 = (Boolean) ((e38.cm) c9Var.B).BT.getValue();
                        bool2.getClass();
                        return bool2;
                    case 3:
                        return Boolean.valueOf(!((e38.cm) c9Var.B).BF().isEmpty());
                    default:
                        ArrayList arrayListBF2 = ((e38.cm) c9Var.B).BF();
                        boolean z = false;
                        if (!arrayListBF2.isEmpty()) {
                            int size2 = arrayListBF2.size();
                            int i24 = 0;
                            while (i24 < size2) {
                                Object obj2 = arrayListBF2.get(i24);
                                i24++;
                                if (((e38.bq) obj2).BL()) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final byte b88 = 4;
        this.X = new h9.b3(bsVar, new p69.b(this) { // from class: e32.bp
            public final /* synthetic */ c9 CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b410 = b88;
                c9 c9Var = this.CG;
                switch (b410) {
                    case 0:
                        ArrayList arrayListBF = ((e38.cm) c9Var.B).BF();
                        ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListBF, 10));
                        int size = arrayListBF.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayListBF.get(i);
                            i++;
                            arrayList.add(new bn((e38.bq) obj));
                        }
                        return arrayList;
                    case 1:
                        Boolean bool = (Boolean) ((e38.cm) c9Var.B).BS.getValue();
                        bool.getClass();
                        return bool;
                    case 2:
                        Boolean bool2 = (Boolean) ((e38.cm) c9Var.B).BT.getValue();
                        bool2.getClass();
                        return bool2;
                    case 3:
                        return Boolean.valueOf(!((e38.cm) c9Var.B).BF().isEmpty());
                    default:
                        ArrayList arrayListBF2 = ((e38.cm) c9Var.B).BF();
                        boolean z = false;
                        if (!arrayListBF2.isEmpty()) {
                            int size2 = arrayListBF2.size();
                            int i24 = 0;
                            while (i24 < size2) {
                                Object obj2 = arrayListBF2.get(i24);
                                i24++;
                                if (((e38.bq) obj2).BL()) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        this.Z = new HashMap();
        this.B0 = new o88.f(b78);
        this.B1 = new HashSet();
        this.B2 = new d37.db((byte) 26);
    }

    public static void B(c9 c9Var, List list, List list2, Set set, boolean z, e19.c5 c5Var, int i) {
        if ((i & 8) != 0) {
            z = false;
        }
        p69.b bqVar = c5Var;
        if ((i & 16) != 0) {
            bqVar = new bq((byte) 3);
        }
        e38.cm cmVar = (e38.cm) c9Var.B;
        int size = cmVar.BF().size();
        cmVar.G(list, list2, set, z);
        if (cmVar.BF().size() > size) {
            bqVar.invoke();
        }
    }

    public static /* synthetic */ void B5(c9 c9Var, k26.s sVar, e38.h0 h0Var, int i) {
        if ((i & 2) != 0) {
            h0Var = null;
        }
        c9Var.B4(sVar, h0Var, false);
    }

    public static final boolean BJ(c9 c9Var, String str) {
        i5.c cVarBC = ((e38.cm) c9Var.B).BC();
        if (cVarBC == null || !cVarBC.isEmpty()) {
            ListIterator listIterator = cVarBC.listIterator(0);
            while (listIterator.hasNext()) {
                e38.bq bqVar = (e38.bq) listIterator.next();
                if (bqVar instanceof e38.bj) {
                    String strD6 = ((e38.bj) bqVar).D6();
                    if (strD6 != null ? strD6.equals(str) : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Object D(c9 c9Var, q41.bf bfVar, String str, c70.df dfVar, p69.j jVar, p69.b bVar, p69.b bVar2, e21.k kVar, String str2, String str3, d98.hc hcVar, e19.c5 c5Var, boolean z, g51.f fVar, int i) {
        if ((i & 32) != 0) {
            bVar = null;
        }
        if ((i & 64) != 0) {
            bVar2 = new bq((byte) 0);
        }
        if ((i & 128) != 0) {
            kVar = null;
        }
        if ((i & 256) != 0) {
            str2 = null;
        }
        if ((i & 512) != 0) {
            str3 = null;
        }
        p69.b bqVar = hcVar;
        if ((i & 1024) != 0) {
            bqVar = new bq((byte) 1);
        }
        p69.b bqVar2 = c5Var;
        if ((i & 2048) != 0) {
            bqVar2 = new bq((byte) 2);
        }
        if ((i & 4096) != 0) {
            z = false;
        }
        c9Var.getClass();
        return c9Var.C(bfVar, str, dfVar, tl.CHAT_SCREEN, jVar, bVar, bVar2, kVar, str2, str3, bqVar, bqVar2, z, new z1(c9Var, fVar, (byte) 4));
    }

    public static Object G(c9 c9Var, ArrayList arrayList, String str, c70.df dfVar, tl tlVar, p69.g gVar, p69.j jVar, p69.g gVar2, p69.l lVar, p58.f fVar, int i) {
        e29.v vVar = new e29.v((byte) 13);
        if ((i & 128) != 0) {
            gVar2 = null;
        }
        Object objT = p90.b9.T(new bz(c9Var, str, arrayList, new bq((byte) 4), jVar, gVar2, vVar, dfVar, tlVar, gVar, lVar), fVar);
        return objT == p59.b.CF ? objT : p51.b2.B;
    }

    public static void R(c9 c9Var, String str, Set set, Set set2, int i) {
        ArrayList arrayListBF;
        if ((i & 2) != 0) {
            set = null;
        }
        if ((i & 4) != 0) {
            set2 = p52.bc_.CF;
        }
        e38.cm cmVar = (e38.cm) c9Var.B;
        if (set != null) {
            j4.x xVar = cmVar.BF;
            arrayListBF = new ArrayList();
            ListIterator listIterator = xVar.listIterator();
            while (true) {
                j4.b6 b6Var = (j4.b6) listIterator;
                if (!b6Var.hasNext()) {
                    break;
                }
                Object next = b6Var.next();
                if (set.contains(((e38.bq) next).B17())) {
                    arrayListBF.add(next);
                }
            }
        } else {
            arrayListBF = cmVar.BF();
        }
        ArrayList arrayList = new ArrayList();
        int size = arrayListBF.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayListBF.get(i24);
            i24++;
            if (obj instanceof e38.bk) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i39 = 0;
        while (i39 < size2) {
            Object obj2 = arrayList.get(i39);
            i39++;
            e38.bk bkVar = (e38.bk) obj2;
            if (cmVar.BV.contains(bkVar.B17()) || set2.contains(k32.cp.B(bkVar.BW().MB()))) {
                if (d75.j.BD(bkVar.BW()) != null && cmVar.CJ(str, bkVar)) {
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        g21.k kVar = cmVar.R;
        bg.C.getClass();
        if (g21.p.N(kVar, bg.K())) {
            int size3 = arrayList2.size();
            int i100 = 0;
            while (i100 < size3) {
                Object obj3 = arrayList2.get(i100);
                i100++;
                cmVar.B3(((e38.bk) obj3).BW(), str);
            }
        }
    }

    public final boolean B0() {
        return ((Boolean) this.X.getValue()).booleanValue();
    }

    public final Set B1() {
        e38.cm cmVar = (e38.cm) this.B;
        if (cmVar.B8.isEmpty()) {
            return p52.bc_.CF;
        }
        j4.x xVar = cmVar.BF;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ListIterator listIterator = xVar.listIterator();
        while (true) {
            j4.b6 b6Var = (j4.b6) listIterator;
            if (!b6Var.hasNext()) {
                return linkedHashSet;
            }
            e38.bq bqVar = (e38.bq) b6Var.next();
            String strD = cmVar.D7(bqVar) ? bqVar.B17().D() : null;
            if (strD != null) {
                linkedHashSet.add(strD);
            }
        }
    }

    public final ArrayList B2() {
        c84.cq cqVarBW;
        ArrayList arrayListBF = ((e38.cm) this.B).BF();
        ArrayList arrayList = new ArrayList();
        int size = arrayListBF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBF.get(i);
            i++;
            e38.bq bqVar = (e38.bq) obj;
            e38.bk bkVar = bqVar instanceof e38.bk ? (e38.bk) bqVar : null;
            String strMB = null;
            if (bkVar != null) {
                if (!bkVar.TX()) {
                    bkVar = null;
                }
                if (bkVar != null && (cqVarBW = bkVar.BW()) != null) {
                    strMB = cqVarBW.MB();
                }
            }
            k32.cp cpVarB = strMB != null ? k32.cp.B(strMB) : null;
            if (cpVarB != null) {
                arrayList.add(cpVarB);
            }
        }
        return arrayList;
    }

    public final ArrayList B3() {
        ArrayList arrayListBF = ((e38.cm) this.B).BF();
        ArrayList arrayList = new ArrayList();
        int size = arrayListBF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBF.get(i);
            i++;
            e38.bq bqVar = (e38.bq) obj;
            e38.b7 b7Var = bqVar instanceof e38.b7 ? (e38.b7) bqVar : null;
            p51.k kVar = b7Var != null ? new p51.k(b7Var.B17(), b7Var.B38()) : null;
            if (kVar != null) {
                arrayList.add(kVar);
            }
        }
        return arrayList;
    }

    public final void B4(k26.s sVar, e38.h0 h0Var, boolean z) {
        e38.cm cmVar = (e38.cm) this.B;
        boolean z8 = false;
        if (cmVar.B2 != null && sVar == null) {
            z8 = true;
        }
        p51.q qVarBH = cmVar.BH();
        cmVar.B2 = sVar;
        if (sVar == null) {
            h0Var = null;
        }
        cmVar.B3 = h0Var;
        boolean z10 = false;
        if (z && sVar != null) {
            z10 = true;
        }
        cmVar.B4 = z10;
        if (!cmVar.BH().equals(qVarBH)) {
            j4.b4 b4Var = cmVar.B8;
            ArrayList arrayListBD = cmVar.BD();
            int size = arrayListBD.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListBD.get(i);
                i++;
                cmVar.B5((p82.c) obj);
            }
            p52.b7.BH(b4Var, p52.b2.DZ(arrayListBD));
        }
        if (z8) {
            cmVar.B5 = true;
            cmVar.CR();
        }
    }

    public final Object B6(p82.c cVar, c0 c0Var) {
        Object objC7;
        Object obj = c0Var.CG;
        p51.j.F(obj);
        if (c0Var.CJ) {
            g25.v vVar = (g25.v) obj;
            objC7 = null;
            if (vVar != null) {
                objC7 = vVar.B;
            }
        } else {
            c0Var.CJ = true;
            e38.cm cmVar = (e38.cm) this.B;
            objC7 = cmVar.C7(cVar, new dq3(cmVar, c0Var, (byte) 17));
            p59.b bVar = p59.b.CF;
            if (objC7 == bVar) {
                return bVar;
            }
        }
        return (String) objC7;
    }

    public final int B7(String str) {
        int i = d72.nh.BD(this.H).C;
        Integer num = ((e38.cm) this.B).D3(str).M;
        int iIntValue = i;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return Math.min(i, iIntValue);
    }

    public final int B8(String str) {
        int iB7 = B7(str) - ((e38.cm) this.B).BF().size();
        if (iB7 < 0) {
            return 0;
        }
        return iB7;
    }

    public final List B9(String str) {
        int iX = d2.fn.X(((e38.cm) this.B).D3(str).B39());
        if (iX != 0) {
            return (iX == 1 || iX == 4) ? e38.q.C(e38.q.B(d72.nh.BD(this.H))) : e38.z.B();
        }
        return p52.b9.CF;
    }

    public final void BB(int i) {
        if (i == 0) {
            return;
        }
        this.Q.addAndGet(-i);
        h9.cf cfVar = this.R;
        cfVar.P(cfVar.N() + 1);
    }

    public final Object BC(String str, bn bnVar, dq3 dq3Var) {
        q41.bf bfVar;
        Object obj = dq3Var.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (dq3Var.CH) {
            bnVar = (bn) dq3Var.CJ;
        } else {
            if (bnVar == null) {
                o80.k.X();
                return null;
            }
            e38.bt btVar = this.B;
            e38.bq bqVarB38 = bnVar.B38();
            dq3Var.CJ = bnVar;
            dq3Var.CH = true;
            ((e38.cm) btVar).C3(str, bqVarB38);
            if (p51.b2.B == bVar) {
                return bVar;
            }
        }
        synchronized (this.B0) {
            HashMap map = this.Z;
            bfVar = map != null ? (q41.bf) map.remove(bnVar.B17()) : null;
        }
        if (bfVar != null) {
            Q(p52.v.S(bfVar));
        }
        return p51.b2.B;
    }

    public final void BD(Set set, Set set2) {
        e38.cm cmVar = (e38.cm) this.B;
        if (!set.isEmpty() || !set2.isEmpty()) {
            p52.b7.BG(cmVar.BF, new e21.k(set, set2, cmVar, (byte) 7), true);
        }
        BQ();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d1 A[PHI: r12 r13 r14
      0x00d1: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v1 java.lang.String), (r12v6 java.lang.String) binds: [B:27:0x00a8, B:29:0x00cf, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v3 boolean) binds: [B:27:0x00a8, B:29:0x00cf, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r14v2 p69.j) = (r14v9 p69.j), (r14v10 p69.j), (r14v11 p69.j) binds: [B:27:0x00a8, B:29:0x00cf, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ec A[RETURN] */
    public final Object BF(String str, boolean z, e00.dz dzVar, c2 c2Var) {
        Iterator it;
        p69.j jVar;
        Iterable iterable;
        p69.j jVar2;
        p51.j.F(c2Var.CG);
        byte b = c2Var.CJ;
        p51.b2 b2Var = p51.b2.B;
        e38.bt btVar = this.B;
        p59.b bVar = p59.b.CF;
        int i = 0;
        if (b != 0) {
            z = c2Var.CH;
            if (b != 1) {
                p69.j jVar3 = (p69.j) c2Var.CL;
                if (b != 2) {
                    return b2Var;
                }
                str = (String) c2Var.CK;
                jVar2 = jVar3;
            } else {
                it = (Iterator) c2Var.CN;
                Iterable iterable2 = c2Var.CM;
                p69.j jVar4 = (p69.j) c2Var.CL;
                str = (String) c2Var.CK;
                iterable = iterable2;
                jVar = jVar4;
            }
            c2Var.CK = null;
            c2Var.CL = null;
            c2Var.CM = null;
            c2Var.CN = null;
            c2Var.CH = z;
            c2Var.CJ = (byte) 3;
            e38.br brVar = e38.bt.B;
            if (e38.bt.C(btVar, str, jVar2, new e38.bs(btVar, c2Var)) == bVar) {
                return bVar;
            }
            return b2Var;
        }
        ArrayList arrayListBF = ((e38.cm) btVar).BF();
        ArrayList arrayList = new ArrayList();
        int size = arrayListBF.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayListBF.get(i24);
            i24++;
        }
        int size2 = arrayList.size();
        int i39 = 0;
        while (i39 < size2) {
            Object obj2 = arrayList.get(i39);
            i39++;
            ((e38.cm) btVar).Q((e38.bq) obj2);
        }
        int size3 = arrayList.size();
        int i100 = 0;
        while (i100 < size3) {
            Object obj3 = arrayList.get(i100);
            i100++;
        }
        it = arrayList.iterator();
        iterable = arrayList;
        jVar = dzVar;
        while (it.hasNext()) {
            e38.bq bqVar = (e38.bq) it.next();
            c2Var.CK = str;
            c2Var.CL = jVar;
            c2Var.CM = iterable;
            c2Var.CN = it;
            c2Var.CH = z;
            c2Var.CJ = (byte) 1;
            ((e38.cm) btVar).C3(str, bqVar);
            if (b2Var == bVar) {
                return bVar;
            }
        }
        jVar2 = jVar;
        if (((List) iterable).isEmpty()) {
            c2Var.CK = null;
            c2Var.CL = null;
            c2Var.CM = null;
            c2Var.CN = null;
            c2Var.CH = z;
            c2Var.CJ = (byte) 3;
            e38.br brVar2 = e38.bt.B;
            if (e38.bt.C(btVar, str, jVar2, new e38.bs(btVar, c2Var)) == bVar) {
                return b2Var;
            }
        } else {
            k42.g gVar = new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140b8f), null, null, null, i, 30);
            c2Var.CK = str;
            c2Var.CL = jVar;
            c2Var.CM = null;
            c2Var.CN = null;
            c2Var.CH = z;
            c2Var.CJ = (byte) 2;
            Object objInvoke = jVar.invoke(gVar, c2Var);
            jVar2 = jVar;
            if (objInvoke != bVar) {
                c2Var.CK = null;
                c2Var.CL = null;
                c2Var.CM = null;
                c2Var.CN = null;
                c2Var.CH = z;
                c2Var.CJ = (byte) 3;
                e38.br brVar3 = e38.bt.B;
                if (e38.bt.C(btVar, str, jVar2, new e38.bs(btVar, c2Var)) == bVar) {
                    return b2Var;
                }
            }
        }
        return bVar;
    }

    public final Object BG(p82.c cVar, byte[] bArr, String str, String str2, d98.hc hcVar, e00.dz dzVar, d47.w wVar) {
        Object objPut;
        boolean z;
        Object objBV = wVar.CG;
        Object obj = p59.b.CF;
        p51.j.F(objBV);
        if (wVar.CH) {
            dzVar = (e00.dz) wVar.CN;
            hcVar = (d98.hc) wVar.CM;
            str2 = (String) wVar.CL;
            str = (String) wVar.CK;
            cVar = (p82.c) wVar.CJ;
        } else {
            wVar.CJ = cVar;
            wVar.CK = str;
            wVar.CL = str2;
            wVar.CM = hcVar;
            wVar.CN = dzVar;
            wVar.CH = true;
            objBV = BV("markup", "markup_", g25.bg.C(str, "jpg"), "Failed to write markup output", g59.z.CH, new bs(bArr, (byte) 0), new d70.v(this, wVar, (byte) 5));
            if (objBV == obj) {
                return obj;
            }
        }
        q41.bf bfVar = (q41.bf) objBV;
        if (bfVar == null) {
            return Boolean.FALSE;
        }
        String str3 = ((g25.v) this.M.invoke(bfVar)).B;
        synchronized (this.B0) {
            HashMap map = this.Z;
            objPut = null;
            z = true;
            if (map != null) {
                objPut = map.put(cVar, bfVar);
                z = false;
            }
        }
        if (z) {
            Q(p52.v.S(bfVar));
            return Boolean.TRUE;
        }
        q41.bf bfVar2 = (q41.bf) objPut;
        if (bfVar2 != null) {
            Q(p52.v.S(bfVar2));
        }
        p90.b9.BF(this.J, null, 0, new d37.k5((Object) str2, (Object) this, (Object) cVar, (Object) str3, (Object) str, (Object) hcVar, (Object) dzVar, (byte) 7), 3);
        return Boolean.TRUE;
    }

    public final Object BH(List list, String str, gs gsVar, gt gtVar, gt gtVar2, e00.dz dzVar, dq3 dq3Var) {
        p51.j.F(dq3Var.CG);
        if (dq3Var.CH) {
            return (ArrayList) dq3Var.CJ;
        }
        p70.b2 b2Var = new p70.b2();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!BJ(this, ((g25.v) obj).B)) {
                arrayList2.add(obj);
            }
        }
        c3 c3Var = c3.CG;
        c4 c4Var = new c4(this, str, dzVar, gtVar, b2Var, gtVar2, gsVar, arrayList, null);
        dq3Var.CJ = arrayList;
        dq3Var.CH = true;
        Object objG = G(this, arrayList2, str, c70.df.RESTORED_SHARE, tl.CHAT_SCREEN, c3Var, dzVar, null, c4Var, dq3Var, 416);
        p59.b bVar = p59.b.CF;
        return objG == bVar ? bVar : arrayList;
    }

    public final Object BK(String str, k26.s sVar, e38.fw fwVar, p58.f fVar) {
        e38.cm cmVar = (e38.cm) this.B;
        return cmVar.C8(str, sVar, fwVar, new dt7(cmVar, fVar, (byte) 1));
    }

    public final void BL(String str, q41.bf bfVar) {
        Object next;
        boolean zEquals;
        e38.ht htVarB40;
        p58.f fVar = null;
        ListIterator listIterator = ((e38.cm) this.B).BC().listIterator(0);
        do {
            next = null;
            if (!listIterator.hasNext()) {
                break;
            }
            next = listIterator.next();
            e38.bq bqVar = (e38.bq) next;
            e38.bh bhVar = bqVar instanceof e38.bh ? (e38.bh) bqVar : null;
            String strD6 = bhVar != null ? bhVar.D6() : null;
            if (strD6 != null ? strD6.equals(str) : false) {
                break;
            }
            e38.bj bjVar = bqVar instanceof e38.bj ? (e38.bj) bqVar : null;
            String strD7 = bjVar != null ? bjVar.D6() : null;
            if (strD7 != null ? strD7.equals(str) : false) {
                break;
            }
            e38.b9 b9Var = bqVar instanceof e38.b9 ? (e38.b9) bqVar : null;
            String strB38 = null;
            if (b9Var != null && (htVarB40 = b9Var.B40()) != null) {
                strB38 = htVarB40.B38();
            }
            zEquals = false;
            if (strB38 != null) {
                zEquals = strB38.equals(str);
            }
        } while (!zEquals);
        e38.bq bqVar2 = (e38.bq) next;
        if (bqVar2 == null) {
            Q(p52.v.S(bfVar));
            return;
        }
        synchronized (this.B0) {
            HashMap map = this.Z;
            boolean z = true;
            if (map != null) {
                z = false;
                if (!map.containsKey(bqVar2.B17())) {
                    map.put(bqVar2.B17(), bfVar);
                    return;
                }
            }
            List listS = p52.v.S(bfVar);
            if (z) {
                p90.b9.BF(this.J, null, 0, new c72.c9((Object) this, (Object) listS, fVar, (byte) 19), 3);
            } else {
                Q(listS);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r12.invoke(r0, r13) == r7) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        if (r0.C9(r9, r10, r3, r11, r12, new e32.bt(r0, r13, 1)) == r7) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BM(java.lang.String r9, e38.bj r10, c70.dg r11, p69.j r12, e32.c1 r13) {
        /*
            r8 = this;
            java.lang.Object r0 = r13.CG
            p51.j.F(r0)
            byte r0 = r13.CJ
            if (r0 != 0) goto L44
            boolean r0 = d75.j.B5(r10)
            p59.b r7 = p59.b.CF
            if (r0 == 0) goto L2e
            e38.g9 r3 = r10.M2()
            if (r3 == 0) goto L44
            r1 = 1
            r13.CJ = r1
            e38.bt r0 = r8.B
            e38.cm r0 = (e38.cm) r0
            e32.bt r6 = new e32.bt
            r6.<init>(r0, r13, r1)
            r1 = r9
            r2 = r10
            r4 = r11
            r5 = r12
            java.lang.Object r9 = r0.C9(r1, r2, r3, r4, r5, r6)
            if (r9 != r7) goto L44
            goto L43
        L2e:
            e38.bn r10 = r10.BN()
            if (r10 == 0) goto L44
            k42.t r0 = r10.R()
            if (r0 == 0) goto L44
            r1 = 2
            r13.CJ = r1
            java.lang.Object r0 = r12.invoke(r0, r13)
            if (r0 != r7) goto L44
        L43:
            return r7
        L44:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.c9.BM(java.lang.String, e38.bj, c70.dg, p69.j, e32.c1):java.lang.Object");
    }

    public final LinkedHashSet BN(Set set) {
        Object value;
        e38.cm cmVar = (e38.cm) this.B;
        ArrayList arrayListBF = cmVar.BF();
        ArrayList arrayList = new ArrayList();
        int size = arrayListBF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBF.get(i);
            i++;
            e38.bq bqVar = (e38.bq) obj;
            if (((bqVar instanceof e38.bj) && e38.b3.D(bqVar) == null) || set.contains(bqVar.B17())) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList.get(i24);
            i24++;
            linkedHashSet.add(((e38.bq) obj2).B17());
        }
        cmVar.BG.setValue(p52.bs.B8(cmVar.BG(), linkedHashSet));
        p93.d1 d1Var = cmVar.BL;
        do {
            value = d1Var.getValue();
        } while (!d37.b5.B4((Number) value, 1, d1Var, value));
        return linkedHashSet;
    }

    public final e38.gz BP(Set set) {
        e38.cm cmVar = (e38.cm) this.B;
        ArrayList arrayListBF = cmVar.BF();
        ArrayList arrayList = new ArrayList();
        int size = arrayListBF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBF.get(i);
            i++;
            e38.bq bqVar = (e38.bq) obj;
            if (!(bqVar instanceof e38.bj) && (set == null || set.contains(bqVar.B17()))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList.get(i24);
            i24++;
            Long l = (Long) cmVar.BR.get(((e38.bq) obj2).B17());
            if (l != null) {
                arrayList2.add(l);
            }
        }
        Long l52 = (Long) p52.b2.CG(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj3 = arrayList.get(i39);
            i39++;
            e38.bq bqVar2 = (e38.bq) obj3;
            e38.c0 c0Var = (e38.c0) cmVar.BQ.get(bqVar2.B17());
            e38.gx gxVar = null;
            if (c0Var != null) {
                gxVar = new e38.gx(c0Var.C(), c0Var.B(), bqVar2.B17().D());
            }
            if (gxVar != null) {
                arrayList3.add(gxVar);
            }
        }
        return new e38.gz(l52, arrayList3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r8v0, types: [e32.c9] */
    public final void BQ() {
        ?? arrayList;
        i5.c cVarBC = ((e38.cm) this.B).BC();
        HashSet hashSet = new HashSet();
        int i = 0;
        ListIterator listIterator = cVarBC.listIterator(0);
        while (listIterator.hasNext()) {
            hashSet.add(((e38.bq) listIterator.next()).B17());
        }
        synchronized (this.B0) {
            try {
                HashMap map = this.Z;
                if (map == null) {
                    arrayList = p52.b9.CF;
                } else {
                    Set setKeySet = map.keySet();
                    setKeySet.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : setKeySet) {
                        if (!hashSet.contains((p82.c) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = new ArrayList();
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        q41.bf bfVar = (q41.bf) map.remove((p82.c) obj2);
                        if (bfVar != null) {
                            arrayList.add(bfVar);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Q(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[LOOP:0: B:70:0x01b9->B:105:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bb A[Catch: all -> 0x01b1, TryCatch #2 {all -> 0x01b1, blocks: (B:64:0x01aa, B:69:0x01b4, B:71:0x01bb, B:73:0x01c9), top: B:96:0x01aa }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0200 A[Catch: all -> 0x0025, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0025, blocks: (B:9:0x0020, B:14:0x002c, B:76:0x0200), top: B:98:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0207 A[Catch: all -> 0x027c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x027c, blocks: (B:60:0x019f, B:79:0x0207), top: B:101:0x019f }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0271  */
    /* JADX WARN: Code duplicated, block: B:96:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01fc, code lost:
    
        if (r33.invoke(r0, r37) != r12) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0273, code lost:
    
        if (r0 == r12) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BR(j63.b1 r29, e32.b7 r30, java.lang.String r31, c70.tl r32, e00.dz r33, d98.hc r34, e32.fd r35, e00.cc r36, e32.c6 r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.c9.BR(j63.b1, e32.b7, java.lang.String, c70.tl, e00.dz, d98.hc, e32.fd, e00.cc, e32.c6):java.lang.Object");
    }

    public final Object BS(byte[] bArr, String str, String str2, c0 c0Var) {
        Object objBV = c0Var.CG;
        p51.j.F(objBV);
        if (!c0Var.CJ) {
            if (B8(str2) - this.Q.get() <= 0) {
                return new n0(new n5(B7(str2)));
            }
            c0Var.CJ = true;
            objBV = BV("markup", "markup_", g25.bg.C(str, "jpg"), "Failed to write markup output", g59.z.CH, new bs(bArr, (byte) 0), new d70.v(this, c0Var, (byte) 5));
            Object obj = p59.b.CF;
            if (objBV == obj) {
                return obj;
            }
        }
        q41.bf bfVar = (q41.bf) objBV;
        return bfVar != null ? new n1(bfVar) : new n0(n6.CH);
    }

    public final q41.bf BT(String str, String str2, String str3, p69.g gVar) throws Exception {
        q41.w wVar = this.F;
        g33.n nVar = this.K;
        if (nVar.D()) {
            m00.d.J("This account's sign-out has begun");
            return null;
        }
        q41.bf bfVar = (q41.bf) this.L.invoke(str, str2, "." + str3);
        this.P.B(bfVar);
        try {
            q41.bh bhVar = new q41.bh(wVar.BV(bfVar, false));
            try {
                gVar.invoke(bhVar);
                try {
                    bhVar.close();
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    bhVar.close();
                } catch (Throwable th3) {
                    l58.b.C(th, th3);
                }
            }
            if (th != null) {
                throw th;
            }
            if (!nVar.D()) {
                return bfVar;
            }
            try {
                wVar.B4(bfVar, false);
            } catch (IOException unused) {
            }
            m00.d.J("This account's sign-out has begun");
            return null;
        } catch (Exception e) {
            try {
                wVar.B4(bfVar, false);
            } catch (IOException unused2) {
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (r4 != r6) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Comparable BV(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, g59.z r13, p69.g r14, d70.v r15) {
        /*
            r8 = this;
            r0 = r13
            r1 = r12
            java.lang.Object r4 = r15.CG
            byte r2 = r15.CH
            g12.j r5 = r8.G
            p59.b r6 = p59.b.CF
            if (r2 == 0) goto L2b
            r0 = 1
            if (r2 != r0) goto L23
            java.lang.Object r2 = r15.CL
            p70.b7 r2 = (p70.b7) r2
            java.lang.Object r0 = r15.CK
            g59.z r0 = (g59.z) r0
            java.lang.Object r1 = r15.CJ
            java.lang.String r1 = (java.lang.String) r1
            p51.j.F(r4)     // Catch: java.lang.Exception -> L1f java.util.concurrent.CancellationException -> L21
            goto L4b
        L1f:
            r2 = move-exception
            goto L55
        L21:
            r3 = move-exception
            goto L6a
        L23:
            java.lang.Object r3 = r15.CM
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
            p51.j.F(r4)
            goto L92
        L2b:
            p70.b7 r2 = d98.fq.T(r4)
            p90.b4 r4 = r5.C()     // Catch: java.util.concurrent.CancellationException -> L50 java.lang.Exception -> L54
            e32.c7 r3 = new e32.c7     // Catch: java.util.concurrent.CancellationException -> L50 java.lang.Exception -> L54
            r7 = r3
            r12 = r14
            r13 = r2
            r14 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.util.concurrent.CancellationException -> L50 java.lang.Exception -> L54
            r15.CJ = r1     // Catch: java.util.concurrent.CancellationException -> L50 java.lang.Exception -> L52
            r15.CK = r0     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> L50
            r15.CL = r2     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> L50
            r7 = 1
            r15.CH = r7     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> L50
            java.lang.Object r4 = p90.b9.BX(r4, r3, r15)     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> L50
            if (r4 == r6) goto L91
        L4b:
            q41.bf r4 = (q41.bf) r4     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> L50
            return r4
        L4e:
            r2 = move-exception
            goto L55
        L50:
            r3 = move-exception
            goto L6a
        L52:
            r2 = move-exception
            goto L55
        L54:
            r2 = move-exception
        L55:
            com.anthropic.claude.core.telemetry.SilentException r3 = new com.anthropic.claude.core.telemetry.SilentException
            java.lang.String r2 = i3.b.B4(r2)
            java.lang.String r4 = ": "
            java.lang.String r1 = e8.l.X(r1, r4, r2)
            r3.<init>(r1)
            r1 = 0
            r2 = 6
            com.anthropic.claude.core.telemetry.SilentException.B(r3, r0, r1, r2)
            return r1
        L6a:
            java.lang.Object r4 = r2.CF
            q41.bf r4 = (q41.bf) r4
            if (r4 == 0) goto L92
            p90.cr r0 = p90.cr.CG
            p90.b4 r1 = r5.C()
            p58.k r7 = m90.jk.C9(r0, r1)
            e32.c8 r5 = new e32.c8
            r1 = 0
            r5.<init>(r8, r4, r1)
            r15.CJ = r1
            r15.CK = r1
            r15.CL = r1
            r15.CM = r3
            r0 = 2
            r15.CH = r0
            java.lang.Object r0 = p90.b9.BX(r7, r5, r15)
            if (r0 != r6) goto L92
        L91:
            return r6
        L92:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.c9.BV(java.lang.String, java.lang.String, java.lang.String, java.lang.String, g59.z, p69.g, d70.v):java.lang.Comparable");
    }

    public final q41.bf BW(String str, String str2) {
        try {
            return BT("mcp_app_image", "mcp_app_image_", g25.bg.C(str2, "jpg"), new bs(p66.c.B(cb.D, str, 0, 6), (byte) 1));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0128  */
    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:63:0x0136  */
    /* JADX WARN: Code duplicated, block: B:66:0x013d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0152  */
    /* JADX WARN: Code duplicated, block: B:85:0x015c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0160  */
    /* JADX WARN: Code duplicated, block: B:90:0x0167  */
    public final Object C(q41.bf bfVar, String str, c70.df dfVar, tl tlVar, p69.j jVar, p69.b bVar, p69.b bVar2, p69.g gVar, String str2, String str3, p69.b bVar3, p69.b bVar4, boolean z, z1 z1Var) throws Throwable {
        String str4;
        p70.b2 b2Var;
        p70.b2 b2Var2;
        p70.b2 b2Var3;
        q41.bf bfVar2 = bfVar;
        p69.g gVar2 = gVar;
        Object obj = z1Var.CH;
        p59.b bVar5 = p59.b.CF;
        byte b = z1Var.CJ;
        if (b != 0) {
            if (b == 1) {
                p69.b bVar6 = (p69.b) z1Var.CM;
                p69.g gVar3 = (p69.g) z1Var.CL;
                q41.bf bfVar3 = (q41.bf) z1Var.CK;
                try {
                    p51.j.F(obj);
                    ((Boolean) obj).getClass();
                    return p51.b2.B;
                } finally {
                    Q(p52.v.S(bfVar3));
                    bVar6.invoke();
                    if (gVar3 != null) {
                        d55.fc.N(0, gVar3);
                    }
                }
            }
            if (b == 2) {
                p51.j.F(obj);
                return p51.b2.B;
            }
            b2Var3 = (p70.b2) z1Var.JX;
            b2Var2 = (p70.b2) z1Var.CP;
            b2Var = (p70.b2) z1Var.CN;
            str4 = (String) z1Var.CG;
            bVar3 = (p69.b) z1Var.CM;
            gVar2 = (p69.g) z1Var.CL;
            bfVar2 = (q41.bf) z1Var.CK;
            try {
                p51.j.F(obj);
                if (!b2Var3.CF) {
                    BB(1);
                    bVar3.invoke();
                }
                if (!b2Var2.CF) {
                    b2Var2.CF = true;
                    if (gVar2 != null) {
                        d55.fc.N(0, gVar2);
                    }
                }
                if (!b2Var.CF) {
                    BL(str4, bfVar2);
                }
                return p51.b2.B;
            } catch (Throwable th) {
                th = th;
                if (!b2Var3.CF) {
                    BB(1);
                    bVar3.invoke();
                }
                if (!b2Var2.CF) {
                    b2Var2.CF = true;
                    if (gVar2 != null) {
                        d55.fc.N(0, gVar2);
                    }
                }
                if (!b2Var.CF) {
                    BL(str4, bfVar2);
                }
                throw th;
            }
        }
        p51.j.F(obj);
        g25.v vVar = (g25.v) this.M.invoke(bfVar2);
        str4 = vVar.B;
        if (dfVar != c70.df.CAMERA) {
            c70.df dfVar2 = c70.df.SCREEN_CAPTURE;
        }
        if (dfVar != c70.df.UNSPECIFIED) {
            c70.df dfVar3 = c70.df.MCP_APP_TOOL;
        }
        if (z) {
            synchronized (this.B0) {
                this.B1.add(vVar);
            }
        }
        if (str3 == null) {
            str3 = g25.bg.D(bfVar.D(), "image/jpeg");
        }
        b2Var = new p70.b2();
        b2Var2 = new p70.b2();
        b2Var3 = new p70.b2();
        this.Q.addAndGet(1);
        d2.fn.Q(1, this.R);
        try {
            e38.bt btVar = this.B;
            try {
                e00.gd gdVar = new e00.gd(b2Var3, this, bVar3, bVar4, (byte) 14);
                try {
                    e19.c5 c5Var = new e19.c5((Object) b2Var2, (Object) gVar2, (byte) 19);
                    try {
                        br brVar = new br(b2Var, bVar2, (byte) 0);
                        z1Var.CK = bfVar2;
                        z1Var.CL = gVar2;
                        try {
                            z1Var.CM = bVar3;
                            z1Var.CG = str4;
                            z1Var.CN = b2Var;
                            z1Var.CP = b2Var2;
                            z1Var.JX = b2Var3;
                            z1Var.CJ = (byte) 3;
                            try {
                                if (e38.bt.B(btVar, str4, str, dfVar, tlVar, jVar, str3, gdVar, c5Var, bVar, brVar, str2, null, z, null, null, z1Var, 26624) == bVar5) {
                                    return bVar5;
                                }
                                if (!b2Var3.CF) {
                                    BB(1);
                                    bVar3.invoke();
                                }
                                if (!b2Var2.CF) {
                                    b2Var2.CF = true;
                                    if (gVar2 != null) {
                                        d55.fc.N(0, gVar2);
                                    }
                                }
                                if (!b2Var.CF) {
                                    BL(str4, bfVar2);
                                }
                                return p51.b2.B;
                            } catch (Throwable th2) {
                                th = th2;
                                if (!b2Var3.CF) {
                                    BB(1);
                                    bVar3.invoke();
                                }
                                if (!b2Var2.CF) {
                                    b2Var2.CF = true;
                                    if (gVar2 != null) {
                                        d55.fc.N(0, gVar2);
                                    }
                                }
                                if (!b2Var.CF) {
                                    BL(str4, bfVar2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object F(Collection collection, List list, String str, c70.df dfVar, tl tlVar, p69.j jVar, p69.g gVar, p69.b bVar, p69.b bVar2, bt btVar) {
        p69.j jVar2;
        p69.g gVar2 = gVar;
        Object obj = btVar.CH;
        p51.j.F(obj);
        byte b = btVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = p59.b.CF;
        byte b44 = 1;
        if (b == 0) {
            p52.b2.CZ(collection, list);
            btVar.CK = collection;
            btVar.CL = list;
            btVar.CG = str;
            btVar.CM = dfVar;
            btVar.CN = tlVar;
            btVar.CP = (p70.n) jVar;
            btVar.JX = gVar;
            btVar.JZ = bVar;
            btVar.K0 = bVar2;
            btVar.CJ = (byte) 1;
            p51.j.F(new d48.d9(this, btVar, b44).CG);
            obj = Boolean.FALSE;
            jVar2 = jVar;
            if (obj != obj2) {
            }
            return obj2;
        }
        bVar2 = (p69.b) btVar.K0;
        bVar = (p69.b) btVar.JZ;
        if (b != 1) {
            return b2Var;
        }
        gVar2 = (p69.g) btVar.JX;
        p69.j jVar3 = (p69.j) ((p70.n) btVar.CP);
        tlVar = (tl) btVar.CN;
        dfVar = (c70.df) btVar.CM;
        str = (String) btVar.CG;
        list = (List) btVar.CL;
        collection = (Collection) btVar.CK;
        jVar2 = jVar3;
        if (!((Boolean) obj).booleanValue()) {
            Collection<g25.v> collection2 = collection;
            ArrayList arrayList = new ArrayList(p52.b3.B5(collection2, 10));
            for (g25.v vVar : collection2) {
                String str2 = vVar.B;
                arrayList.add(new p51.k(vVar, Boolean.TRUE));
            }
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(list, 10));
            for (g25.v vVar2 : list) {
                String str3 = vVar2.B;
                arrayList2.add(new p51.k(vVar2, Boolean.FALSE));
            }
            ArrayList arrayListCZ = p52.b2.CZ(arrayList, arrayList2);
            e29.v vVar3 = new e29.v((byte) 14);
            bv bvVar = new bv(this, str, dfVar, tlVar, jVar2, bVar, bVar2, null);
            btVar.CK = null;
            btVar.CL = null;
            btVar.CG = null;
            btVar.CM = null;
            btVar.CN = null;
            btVar.CP = null;
            btVar.JX = null;
            btVar.JZ = null;
            btVar.K0 = null;
            btVar.CJ = (byte) 2;
            p69.g gVar3 = gVar2;
            if (G(this, arrayListCZ, str, dfVar, tlVar, vVar3, jVar2, gVar3, bvVar, btVar, 288) == obj2) {
                return obj2;
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0070, code lost:
    
        if (r5 == r8) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(java.lang.String r10, int r11, int r12, e32.g r13) {
        /*
            r9 = this;
            java.lang.Object r5 = r13.CK
            p51.j.F(r5)
            byte r0 = r13.CL
            p59.b r8 = p59.b.CF
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 46
            if (r0 == 0) goto L1f
            int r7 = r13.CJ
            if (r0 == r1) goto L1a
            java.lang.Object r1 = r13.CM
            java.lang.String r1 = (java.lang.String) r1
            goto L73
        L1a:
            int r12 = r13.CH
            int r11 = r13.CG
            goto L40
        L1f:
            int r9 = r9.B7(r10)
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r9)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r13.CG = r11
            r13.CH = r12
            r5 = 2132020077(0x7f140b6d, float:1.9678507E38)
            r13.CJ = r5
            r13.CL = r1
            java.lang.String r5 = g35.f.H(r5, r0)
            r7 = 2132020077(0x7f140b6d, float:1.9678507E38)
            if (r5 == r8) goto L72
        L40:
            r1 = r5
            java.lang.String r1 = (java.lang.String) r1
            if (r11 != 0) goto L50
            k42.m r0 = new k42.m
            g35.h r5 = new g35.h
            r5.<init>(r7)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L50:
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r11)
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r12)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r5}
            r13.CM = r1
            r13.CG = r11
            r13.CH = r12
            r13.CJ = r7
            r5 = 2
            r13.CL = r5
            r5 = 2132020082(0x7f140b72, float:1.9678517E38)
            java.lang.String r5 = g35.f.H(r5, r0)
            if (r5 != r8) goto L73
        L72:
            return r8
        L73:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = "\n"
            r0.append(r5)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            g35.h r5 = new g35.h
            r5.<init>(r7)
            k42.m r0 = new k42.m
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.c9.H(java.lang.String, int, int, e32.g):java.lang.Object");
    }

    public final Object J(String str, c0 c0Var) {
        p51.j.F(c0Var.CG);
        if (!c0Var.CJ) {
            c0Var.CJ = true;
            e38.cm cmVar = (e38.cm) this.B;
            Object objD4 = cmVar.D4(str, new dq3(cmVar, c0Var, (byte) 18));
            p59.b bVar = p59.b.CF;
            if (objD4 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public final Object K(String str, c1 c1Var) {
        p51.j.F(c1Var.CG);
        byte b = c1Var.CJ;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b != 0) {
            if (b == 1) {
            }
        }
        c1Var.CJ = (byte) 1;
        Object objT = p90.b9.T(new c62.bl((Object) this, str, (p58.f) null, (byte) 8), c1Var);
        if (objT != bVar) {
            objT = b2Var;
        }
        if (objT != bVar) {
        }
        c1Var.CJ = (byte) 2;
        return L(c1Var) == bVar ? bVar : b2Var;
    }

    public final Object L(p58.f fVar) {
        e38.cm cmVar = (e38.cm) this.B;
        Object objL = cmVar.L(new e38.c5(cmVar, fVar, (byte) 0));
        return objL == p59.b.CF ? objL : p51.b2.B;
    }

    public final void M(Set set) {
        e38.cm cmVar = (e38.cm) this.B;
        cmVar.BG.setValue(p52.bs.B6(cmVar.BG(), set));
    }

    public final void N() {
        Object value;
        e38.cm cmVar = (e38.cm) this.B;
        ArrayList arrayListBF = cmVar.BF();
        int size = arrayListBF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBF.get(i);
            i++;
            e38.bq bqVar = (e38.bq) obj;
            if (bqVar instanceof e38.bj) {
                p90.c7 c7Var = (p90.c7) cmVar.BH.remove(bqVar.B17());
                if (c7Var != null) {
                    c7Var.J(null);
                }
                p58.k kVar = (p90.z) cmVar.BJ.remove(bqVar.B17());
                if (kVar != null) {
                    ((p90.cm) kVar).J(null);
                }
                cmVar.C1((e38.bj) bqVar);
            }
            p90.c7 c7Var2 = (p90.c7) cmVar.BK.remove(bqVar.B17());
            if (c7Var2 != null) {
                c7Var2.J(null);
            }
        }
        p52.b7.BG(cmVar.BF, new e31.n(cmVar, (byte) 11), true);
        cmVar.BV.retainAll(cmVar.BG());
        p93.d1 d1Var = cmVar.BL;
        do {
            value = d1Var.getValue();
        } while (!d37.b5.B4((Number) value, 1, d1Var, value));
        BQ();
    }

    public final Serializable P(j63.n nVar, c78.f1 f1Var) {
        j63.bh bhVarB39;
        p70.b6 b6Var;
        Object objBV = f1Var.CK;
        p51.j.F(objBV);
        if (f1Var.CL) {
            b6Var = (p70.b6) f1Var.CJ;
            bhVarB39 = (j63.bh) f1Var.CH;
            nVar = (j63.n) f1Var.CG;
        } else {
            bhVarB39 = nVar.B39();
            if (bhVarB39 == null) {
                return null;
            }
            p90.c7 c7VarB5 = p90.b9.B5(f1Var.getContext());
            b6Var = new p70.b6();
            String strC = g25.bg.C(nVar.B42(), "bin");
            e00.cj cjVar = new e00.cj((Object) bhVarB39, (Object) b6Var, (Object) c7VarB5, (Object) this, (byte) 17);
            f1Var.CG = nVar;
            f1Var.CH = bhVarB39;
            f1Var.CJ = b6Var;
            f1Var.CL = true;
            objBV = BV("uploads", "shared_", strC, "Failed to copy a shared file kept open", g59.z.CG, cjVar, new d70.v(this, f1Var, (byte) 5));
            p59.b bVar = p59.b.CF;
            if (objBV == bVar) {
                return bVar;
            }
        }
        q41.bf bfVar = (q41.bf) objBV;
        if (bfVar == null) {
            return null;
        }
        String str = ((g25.v) this.M.invoke(bfVar)).B;
        String strC2 = bhVarB39.C();
        if (strC2 == null) {
            strC2 = bfVar.D();
        }
        return new p51.k(bfVar, new e38.d7(str, strC2, new Long(b6Var.CF), nVar.B42(), null, 112));
    }

    public final void Q(List list) {
        if (list.isEmpty()) {
            return;
        }
        p90.b9.BF(this.J, this.G.C(), 0, new d77.p(list, this, (byte) 29), 2);
    }

    public final void S(Set set) {
        j4.x xVar = ((e38.cm) this.B).BF;
        int size = xVar.size();
        for (int i = 0; i < size; i++) {
            e38.bq bqVar = (e38.bq) xVar.get(i);
            if (bqVar instanceof e38.bk) {
                e38.bk bkVar = (e38.bk) bqVar;
                if (bkVar.TX() && set.contains(k32.cp.B(bkVar.BW().MB()))) {
                    xVar.set(i, d75.j.B1(bkVar));
                }
            }
        }
    }

    public final void T(Object obj, boolean z) {
        e38.cm cmVar = (e38.cm) this.B;
        LinkedHashSet linkedHashSet = cmVar.BB;
        boolean zIsEmpty = linkedHashSet.isEmpty();
        if (z) {
            linkedHashSet.add(obj);
        } else {
            linkedHashSet.remove(obj);
        }
        if (!zIsEmpty || linkedHashSet.isEmpty() || cmVar.B2 == null) {
            return;
        }
        cmVar.CR();
    }

    public final boolean V() {
        return ((Boolean) this.V.getValue()).booleanValue();
    }

    public final List W() {
        return (List) this.S.getValue();
    }

    public final boolean X() {
        return ((Boolean) this.W.getValue()).booleanValue();
    }

    public final boolean Z() {
        this.R.N();
        return this.Q.get() > 0;
    }
}
