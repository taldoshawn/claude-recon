package f92;

import d54.ss;
import f16.bz5;
import f33.ck4;
import f88.k3;
import f88.k9;
import f88.tj;
import f88.tn;
import f88.tp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import m90.jm;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g8 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ gb CG;

    public /* synthetic */ g8(gb gbVar, byte b) {
        this.CF = b;
        this.CG = gbVar;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:141:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:147:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:258:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:274:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:278:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:280:0x0509  */
    /* JADX WARN: Code duplicated, block: B:286:0x051f  */
    /* JADX WARN: Code duplicated, block: B:289:0x053e A[LOOP:10: B:288:0x053c->B:289:0x053e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:292:0x055a  */
    /* JADX WARN: Code duplicated, block: B:297:0x057f  */
    /* JADX WARN: Code duplicated, block: B:300:0x0586  */
    /* JADX WARN: Code duplicated, block: B:303:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:306:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:344:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x056b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x0558 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0145  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        boolean z8;
        k3 k3Var;
        ArrayList arrayListJ;
        ArrayList arrayList;
        int size;
        int i;
        ArrayList arrayList2;
        int size2;
        int i24;
        Object obj;
        boolean zEquals;
        boolean zB7;
        k3 k3Var2;
        ListIterator listIterator;
        Object objPrevious;
        final String str;
        String str2;
        final String str3;
        tn tnVarN;
        List list;
        k9 k9Var;
        List list2;
        k32.d5 d5Var;
        k3 k3Var3;
        k3 k3Var4;
        Object objPrevious2;
        p83.l lVar;
        tn tnVarN2;
        Long l;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        gb gbVar = this.CG;
        switch (b) {
            case 0:
                final gb gbVar2 = this.CG;
                gbVar2.G = false;
                HashSet hashSet = gbVar2.B0;
                cj cjVar = gbVar2.B;
                boolean z10 = cjVar.M;
                gf gfVar = gbVar2.C;
                f88.f1 f1VarM = gfVar.M();
                g04.f fVar = gfVar.B;
                f88.f7 f7Var = fVar.G;
                if (f1VarM != null) {
                    if (f1VarM.B || cjVar.B8.CP.J) {
                        f1VarM = null;
                    }
                    if (f1VarM != null) {
                        Long l52 = f1VarM.B0;
                        f88.dx dxVarBL = gfVar.BL();
                        HashMap map = gbVar2.B3;
                        String str4 = fVar.D8().C;
                        if (str4 != null) {
                            k32.d5 d5Var2 = new k32.d5(str4);
                            String str5 = d5Var2.B;
                            String str6 = gbVar2.Z;
                            if (str6 != null ? p70.q.H(str5, str6) : false) {
                                d5Var2 = null;
                            }
                            String str7 = d5Var2 != null ? d5Var2.B : null;
                            if (str7 != null && (tnVarN2 = f88.f8.N(f7Var, dxVarBL, str7)) != null) {
                                if (tnVarN2.B.B.M) {
                                    tnVarN2 = null;
                                }
                                if (tnVarN2 != null) {
                                    gbVar2.Z = str7;
                                    gbVar2.G(tnVarN2, f1VarM, new f53.j((byte) 24));
                                }
                            }
                        }
                        for (Map.Entry entry : fVar.BC().entrySet()) {
                            final String str8 = ((k32.d5) entry.getKey()).B;
                            tp tpVar = (tp) entry.getValue();
                            if (!ss.B7(str8, hashSet)) {
                                f88.dx dxVarC1 = fVar.C1();
                                if (dxVarC1 == null || (lVar = dxVarC1.B) == null || (k3Var2 = (k3) d98.fq.H(lVar, tpVar.C)) == null) {
                                    k3Var2 = null;
                                } else if (!ss.B8(k3Var2.B, gfVar.K())) {
                                    k3Var2 = null;
                                }
                                if (tpVar.J()) {
                                    if (k3Var2 != null) {
                                        String str9 = k3Var2.B;
                                        p51.k kVar = (p51.k) d98.fq.G(map, str9);
                                        if ((kVar != null ? ((Number) kVar.CF).intValue() : 0) != 0 || f7Var.B(str9).isEmpty()) {
                                        }
                                    }
                                    List<List> listBK = g04.b8.BK(dxVarBL, tpVar);
                                    p83.l lVar2 = dxVarBL.B;
                                    if (!listBK.isEmpty()) {
                                        Iterator it = listBK.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                List list3 = (List) it.next();
                                                if (!m.Z(dxVarBL, list3)) {
                                                    if (list3 == null || !list3.isEmpty()) {
                                                        Iterator it2 = list3.iterator();
                                                        while (true) {
                                                            if (it2.hasNext()) {
                                                                k3 k3Var5 = (k3) d98.fq.H(lVar2, ((k32.d5) it2.next()).B);
                                                                if (k3Var5 == null || !gbVar2.D(k3Var5)) {
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    hashSet.add(new k32.d5(str8));
                                    ArrayList arrayList3 = new ArrayList();
                                    for (List list4 : listBK) {
                                        ListIterator listIterator2 = list4.listIterator(list4.size());
                                        while (true) {
                                            objPrevious2 = null;
                                            if (listIterator2.hasPrevious()) {
                                                objPrevious2 = listIterator2.previous();
                                                k3 k3Var6 = (k3) d98.fq.H(lVar2, ((k32.d5) objPrevious2).B);
                                                if (k3Var6 == null || k3Var6.H) {
                                                }
                                            }
                                        }
                                        k32.d5 d5Var3 = (k32.d5) objPrevious2;
                                        String str10 = d5Var3 != null ? d5Var3.B : null;
                                        k32.d5 d5Var4 = str10 != null ? new k32.d5(str10) : null;
                                        if (d5Var4 != null) {
                                            arrayList3.add(d5Var4);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i39 = 0;
                                    while (i39 < size3) {
                                        Object obj2 = arrayList3.get(i39);
                                        i39++;
                                        tn tnVarN3 = f88.f8.N(f7Var, dxVarBL, ((k32.d5) obj2).B);
                                        if (tnVarN3 == null) {
                                            gbVar2.Q = true;
                                        } else {
                                            final byte b44 = 0;
                                            gbVar2.G(tnVarN3, f1VarM, new p69.b() { // from class: f92.g9
                                                @Override // p69.b
                                                public final Object invoke() {
                                                    byte b56 = b44;
                                                    p51.b2 b2Var2 = p51.b2.B;
                                                    String str11 = str8;
                                                    gb gbVar3 = gbVar2;
                                                    switch (b56) {
                                                        case 0:
                                                            gbVar3.B0.remove(new k32.d5(str11));
                                                            gbVar3.W = 2;
                                                            break;
                                                        case 1:
                                                            gbVar3.B3.remove(new k32.d5(str11));
                                                            break;
                                                        default:
                                                            gbVar3.B2.remove(new k32.d5(str11));
                                                            break;
                                                    }
                                                    return b2Var2;
                                                }
                                            });
                                        }
                                    }
                                }
                                f88.dx dxVarB = dxVarBL;
                                Class cls = null;
                                if (k3Var2 != null) {
                                    dxVarB = f88.dx.B(dxVarBL, dxVarBL.B.BB(new k32.d5(k3Var2.B), k3Var2), null, null, null, 14);
                                }
                                HashSet hashSet2 = gbVar2.B2;
                                List listBK2 = g04.b8.BK(dxVarB, tpVar);
                                p83.l lVar3 = dxVarB.B;
                                List list5 = (List) p52.b2.CF(listBK2);
                                if (list5 != null) {
                                    if (m.Z(dxVarB, list5)) {
                                        list5 = null;
                                    }
                                    if (list5 != null) {
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj3 : list5) {
                                            k3 k3Var7 = (k3) d98.fq.H(lVar3, ((k32.d5) obj3).B);
                                            if (k3Var7 == null || !gbVar2.D(k3Var7)) {
                                                listIterator = arrayList4.listIterator(arrayList4.size());
                                                while (true) {
                                                    objPrevious = null;
                                                    if (listIterator.hasPrevious()) {
                                                        objPrevious = listIterator.previous();
                                                        k3Var4 = (k3) d98.fq.H(lVar3, ((k32.d5) objPrevious).B);
                                                        if (k3Var4 != null || k3Var4.H) {
                                                        }
                                                    }
                                                }
                                                k32.d5 d5Var5 = (k32.d5) objPrevious;
                                                str = d5Var5 != null ? d5Var5.B : null;
                                                k32.d5 d5Var6 = (k32.d5) p52.b2.C4(list5, arrayList4.size());
                                                str2 = d5Var6 != null ? d5Var6.B : null;
                                                str3 = null;
                                                if (str2 != null) {
                                                    d5Var = new k32.d5(str2);
                                                    k3Var3 = (k3) d98.fq.H(lVar3, d5Var.B);
                                                    if (k3Var3 != null || k3Var3.M) {
                                                        d5Var = null;
                                                    }
                                                    if (d5Var != null) {
                                                        str3 = d5Var.B;
                                                    }
                                                }
                                                p51.k kVar2 = (p51.k) map.get(str3 != null ? new k32.d5(str3) : null);
                                                long j = cjVar.K().F;
                                                if (str3 == null && (kVar2 == null || j - ((Number) kVar2.CG).longValue() >= 15000)) {
                                                    gbVar2.H.BK(15000L, new f53.cz(0, gbVar2, cls, "", "f14890e7e3b2", 0, (byte) 29));
                                                    tn tnVarN4 = f88.f8.N(f7Var, dxVarB, str3);
                                                    final byte b56 = 1;
                                                    tn tnVar = tnVarN4 != null ? new tn(tnVarN4.B, p52.b2.D0(p52.b2.BV(tnVarN4.C, 1), m.G((k9) p52.b2.CC(tnVarN4.C)))) : null;
                                                    int size4 = 0;
                                                    if (tnVar != null && (list = tnVar.C) != null && (k9Var = (k9) p52.b2.CC(list)) != null && (list2 = k9Var.C) != null) {
                                                        size4 = list2.size();
                                                    }
                                                    int iIntValue = kVar2 != null ? ((Number) kVar2.CF).intValue() : 0;
                                                    map.put(new k32.d5(str3), new p51.k(Integer.valueOf(Math.max(size4, iIntValue)), Long.valueOf(j)));
                                                    if (tnVar != null && size4 > iIntValue) {
                                                        if (str != null) {
                                                            ss.B0(str, hashSet2);
                                                        }
                                                        gbVar2.G(tnVar, f1VarM, new p69.b() { // from class: f92.g9
                                                            @Override // p69.b
                                                            public final Object invoke() {
                                                                byte b510 = b56;
                                                                p51.b2 b2Var2 = p51.b2.B;
                                                                String str11 = str3;
                                                                gb gbVar3 = gbVar2;
                                                                switch (b510) {
                                                                    case 0:
                                                                        gbVar3.B0.remove(new k32.d5(str11));
                                                                        gbVar3.W = 2;
                                                                        break;
                                                                    case 1:
                                                                        gbVar3.B3.remove(new k32.d5(str11));
                                                                        break;
                                                                    default:
                                                                        gbVar3.B2.remove(new k32.d5(str11));
                                                                        break;
                                                                }
                                                                return b2Var2;
                                                            }
                                                        });
                                                    }
                                                }
                                                if (str == null && ss.B2(str, hashSet2) && (tnVarN = f88.f8.N(f7Var, dxVarB, str)) != null) {
                                                    final byte b78 = 2;
                                                    gbVar2.G(tnVarN, f1VarM, new p69.b() { // from class: f92.g9
                                                        @Override // p69.b
                                                        public final Object invoke() {
                                                            byte b510 = b78;
                                                            p51.b2 b2Var2 = p51.b2.B;
                                                            String str11 = str;
                                                            gb gbVar3 = gbVar2;
                                                            switch (b510) {
                                                                case 0:
                                                                    gbVar3.B0.remove(new k32.d5(str11));
                                                                    gbVar3.W = 2;
                                                                    break;
                                                                case 1:
                                                                    gbVar3.B3.remove(new k32.d5(str11));
                                                                    break;
                                                                default:
                                                                    gbVar3.B2.remove(new k32.d5(str11));
                                                                    break;
                                                            }
                                                            return b2Var2;
                                                        }
                                                    });
                                                }
                                            } else {
                                                arrayList4.add(obj3);
                                            }
                                        }
                                        listIterator = arrayList4.listIterator(arrayList4.size());
                                        while (true) {
                                            objPrevious = null;
                                            if (listIterator.hasPrevious()) {
                                                objPrevious = listIterator.previous();
                                                k3Var4 = (k3) d98.fq.H(lVar3, ((k32.d5) objPrevious).B);
                                                if (k3Var4 != null) {
                                                }
                                            }
                                        }
                                        k32.d5 d5Var7 = (k32.d5) objPrevious;
                                        if (d5Var7 != null) {
                                        }
                                        k32.d5 d5Var8 = (k32.d5) p52.b2.C4(list5, arrayList4.size());
                                        if (d5Var8 != null) {
                                        }
                                        str3 = null;
                                        if (str2 != null) {
                                            d5Var = new k32.d5(str2);
                                            k3Var3 = (k3) d98.fq.H(lVar3, d5Var.B);
                                            if (k3Var3 != null) {
                                                d5Var = null;
                                            } else {
                                                d5Var = null;
                                            }
                                            if (d5Var != null) {
                                                str3 = d5Var.B;
                                            }
                                        }
                                        p51.k kVar3 = (p51.k) map.get(str3 != null ? new k32.d5(str3) : null);
                                        long j30 = cjVar.K().F;
                                        if (str3 == null) {
                                        }
                                        if (str == null) {
                                        }
                                    }
                                }
                            }
                        }
                        f88.dx dxVarBL2 = gfVar.BL();
                        HashSet hashSet3 = gbVar2.S;
                        ArrayList arrayListB = gbVar2.B(dxVarBL2);
                        if (z10 && !arrayListB.equals(gbVar2.K)) {
                            ArrayList arrayList5 = gbVar2.K;
                            if (arrayList5 == null) {
                                gbVar2.C();
                            } else if (!arrayList5.isEmpty()) {
                                int size5 = arrayList5.size();
                                int i100 = 0;
                                while (i100 < size5) {
                                    Object obj4 = arrayList5.get(i100);
                                    i100++;
                                    if (!d98.fq.B4(dxVarBL2.B, ((k3) obj4).B)) {
                                        gbVar2.C();
                                    }
                                }
                            }
                            gbVar2.K = arrayListB;
                            gbVar2.Q = true;
                        }
                        k3 k3Var8 = (k3) p52.b2.C3(arrayListB);
                        if (k3Var8 != null) {
                            String str11 = k3Var8.B;
                            k32.d5 d5Var9 = new k32.d5(str11);
                            if (fVar.D() == f60.g8.CF && (!z10 || k3Var8.C == null)) {
                                d5Var9 = null;
                            }
                            String str12 = d5Var9 != null ? d5Var9.B : null;
                            long jLongValue = l52 != null ? l52.longValue() : 0L;
                            if (hashSet3.isEmpty() || gbVar2.T || gbVar2.X || arrayListB.isEmpty()) {
                                z = false;
                            } else {
                                int size6 = arrayListB.size();
                                int i101 = 0;
                                do {
                                    if (i101 < size6) {
                                        Object obj5 = arrayListB.get(i101);
                                        i101++;
                                        zB7 = ss.B7(((k3) obj5).B, hashSet3);
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } while (!zB7);
                            }
                            boolean z11 = false;
                            if ((gbVar2.R || z) && gfVar.J().B()) {
                                String str13 = ((k3) p52.b2.CC(arrayListB)).B;
                                f88.dx dxVarC2 = fVar.C1();
                                String str14 = dxVarC2 != null ? dxVarC2.C : null;
                                if (str14 != null ? p70.q.H(str13, str14) : false) {
                                    z11 = true;
                                }
                            }
                            if (gbVar2.Q || z11 || jLongValue > gbVar2.M) {
                                z8 = true;
                            } else {
                                boolean z12 = k3Var8.BK instanceof tj;
                                z8 = false;
                                if (z12) {
                                    k3 k3Var9 = (k3) p52.b2.C3(gbVar2.J);
                                    String str15 = k3Var9 != null ? k3Var9.B : null;
                                    if (!(str15 != null ? p70.q.H(str11, str15) : false)) {
                                        z8 = true;
                                    }
                                }
                            }
                            boolean z13 = false;
                            if (hashSet.isEmpty() && (arrayListB.size() != gbVar2.J.size() || !p70.q.H(((k3) p52.b2.CC(arrayListB)).B, ((k3) p52.b2.CC(gbVar2.J)).B))) {
                                z13 = true;
                            }
                            if (z8) {
                                k3Var = (k3) p52.b2.C4(dxVarBL2.C(), arrayListB.size());
                                if (k3Var != null || k3Var.D != c84.d0.CG || k3Var.M) {
                                    k3Var = null;
                                } else if (ss.B8(k3Var.B, gfVar.K())) {
                                    k3Var = null;
                                }
                                ArrayList arrayListJ2 = f88.f8.J(f7Var, arrayListB);
                                arrayListJ = f88.f8.J(f7Var, p52.v.V(k3Var));
                                arrayList = new ArrayList(p52.b3.B5(arrayListJ, 10));
                                size = arrayListJ.size();
                                i = 0;
                                while (i < size) {
                                    Object obj6 = arrayListJ.get(i);
                                    i++;
                                    arrayList.add(m.G((k9) obj6));
                                }
                                arrayList2 = new ArrayList();
                                size2 = arrayList.size();
                                i24 = 0;
                                while (i24 < size2) {
                                    obj = arrayList.get(i24);
                                    i24++;
                                    if (!((k9) obj).C.isEmpty()) {
                                        arrayList2.add(obj);
                                    }
                                }
                                ArrayList arrayListCZ = p52.b2.CZ(arrayListJ2, arrayList2);
                                if (jLongValue > Math.max(gbVar2.M, gbVar2.N)) {
                                    gbVar2.C();
                                }
                                f88.f1 f1VarB = f88.f1.B(f1VarM, false, null, null, null, null, false, false, false, null, l52 != null ? Long.valueOf(gbVar2.N) : null, null, null, 7340031);
                                gbVar2.J = arrayListB;
                                gbVar2.L = str12;
                                gbVar2.M = jLongValue;
                                gbVar2.Q = false;
                                if (z11) {
                                    gbVar2.R = false;
                                }
                                hashSet3.clear();
                                if (z) {
                                    gbVar2.T = true;
                                    gbVar2.V.BK(15000L, new g8(gbVar2, (byte) 3));
                                }
                                ((p92.p) gbVar2.B5.getValue()).G(new c62.b1(gbVar2, new bz5((Object) gbVar2, (Object) arrayListCZ, (Object) f1VarB, (Object) str12, (byte) 17), (byte) 18));
                            } else if (arrayListB.size() >= gbVar2.J.size()) {
                                if (z13) {
                                    k3Var = (k3) p52.b2.C4(dxVarBL2.C(), arrayListB.size());
                                    if (k3Var != null) {
                                        k3Var = null;
                                    } else {
                                        k3Var = null;
                                    }
                                    ArrayList arrayListJ3 = f88.f8.J(f7Var, arrayListB);
                                    arrayListJ = f88.f8.J(f7Var, p52.v.V(k3Var));
                                    arrayList = new ArrayList(p52.b3.B5(arrayListJ, 10));
                                    size = arrayListJ.size();
                                    i = 0;
                                    while (i < size) {
                                        Object obj7 = arrayListJ.get(i);
                                        i++;
                                        arrayList.add(m.G((k9) obj7));
                                    }
                                    arrayList2 = new ArrayList();
                                    size2 = arrayList.size();
                                    i24 = 0;
                                    while (i24 < size2) {
                                        obj = arrayList.get(i24);
                                        i24++;
                                        if (!((k9) obj).C.isEmpty()) {
                                            arrayList2.add(obj);
                                        }
                                    }
                                    ArrayList arrayListCZ2 = p52.b2.CZ(arrayListJ3, arrayList2);
                                    if (jLongValue > Math.max(gbVar2.M, gbVar2.N)) {
                                        gbVar2.C();
                                    }
                                    f88.f1 f1VarB2 = f88.f1.B(f1VarM, false, null, null, null, null, false, false, false, null, l52 != null ? Long.valueOf(gbVar2.N) : null, null, null, 7340031);
                                    gbVar2.J = arrayListB;
                                    gbVar2.L = str12;
                                    gbVar2.M = jLongValue;
                                    gbVar2.Q = false;
                                    if (z11) {
                                        gbVar2.R = false;
                                    }
                                    hashSet3.clear();
                                    if (z) {
                                        gbVar2.T = true;
                                        gbVar2.V.BK(15000L, new g8(gbVar2, (byte) 3));
                                    }
                                    ((p92.p) gbVar2.B5.getValue()).G(new c62.b1(gbVar2, new bz5((Object) gbVar2, (Object) arrayListCZ2, (Object) f1VarB2, (Object) str12, (byte) 17), (byte) 18));
                                } else {
                                    String str16 = gbVar2.L;
                                    if (str12 == null) {
                                        zEquals = true;
                                        if (str16 != null) {
                                            zEquals = false;
                                        }
                                    } else if (str16 != null) {
                                        zEquals = str12.equals(str16);
                                    } else {
                                        zEquals = false;
                                    }
                                    if (!zEquals) {
                                        k3Var = (k3) p52.b2.C4(dxVarBL2.C(), arrayListB.size());
                                        if (k3Var != null) {
                                            k3Var = null;
                                        } else {
                                            k3Var = null;
                                        }
                                        ArrayList arrayListJ4 = f88.f8.J(f7Var, arrayListB);
                                        arrayListJ = f88.f8.J(f7Var, p52.v.V(k3Var));
                                        arrayList = new ArrayList(p52.b3.B5(arrayListJ, 10));
                                        size = arrayListJ.size();
                                        i = 0;
                                        while (i < size) {
                                            Object obj8 = arrayListJ.get(i);
                                            i++;
                                            arrayList.add(m.G((k9) obj8));
                                        }
                                        arrayList2 = new ArrayList();
                                        size2 = arrayList.size();
                                        i24 = 0;
                                        while (i24 < size2) {
                                            obj = arrayList.get(i24);
                                            i24++;
                                            if (!((k9) obj).C.isEmpty()) {
                                                arrayList2.add(obj);
                                            }
                                        }
                                        ArrayList arrayListCZ3 = p52.b2.CZ(arrayListJ4, arrayList2);
                                        if (jLongValue > Math.max(gbVar2.M, gbVar2.N)) {
                                            gbVar2.C();
                                        }
                                        f88.f1 f1VarB3 = f88.f1.B(f1VarM, false, null, null, null, null, false, false, false, null, l52 != null ? Long.valueOf(gbVar2.N) : null, null, null, 7340031);
                                        gbVar2.J = arrayListB;
                                        gbVar2.L = str12;
                                        gbVar2.M = jLongValue;
                                        gbVar2.Q = false;
                                        if (z11) {
                                            gbVar2.R = false;
                                        }
                                        hashSet3.clear();
                                        if (z) {
                                            gbVar2.T = true;
                                            gbVar2.V.BK(15000L, new g8(gbVar2, (byte) 3));
                                        }
                                        ((p92.p) gbVar2.B5.getValue()).G(new c62.b1(gbVar2, new bz5((Object) gbVar2, (Object) arrayListCZ3, (Object) f1VarB3, (Object) str12, (byte) 17), (byte) 18));
                                    }
                                }
                            }
                        }
                    }
                }
                return b2Var;
            case 1:
                p92.k kVarB = jm.B(Integer.MAX_VALUE, 0, null, 6);
                p90.b9.BF(gbVar.B.P, null, 4, new ck4(kVarB, gbVar, (byte) 14), 1);
                return kVarB;
            case 2:
                Long l53 = gbVar.P;
                gf gfVar2 = gbVar.C;
                if (!p70.q.H(l53, gfVar2.BV())) {
                    fd fdVar = gbVar.B.X;
                    ((cj) fdVar.CF).M(new s(0L, 59, m.B));
                    if (fdVar.K0 == 3) {
                        gbVar.P = gfVar2.BV();
                        f88.f1 f1VarM2 = gfVar2.M();
                        long jLongValue2 = 0;
                        if (f1VarM2 != null && (l = f1VarM2.B0) != null) {
                            jLongValue2 = l.longValue();
                        }
                        long j60 = gbVar.N;
                        if (jLongValue2 > j60) {
                            gbVar.Q = true;
                        }
                        gbVar.N = Math.max(jLongValue2, j60);
                    }
                }
                return b2Var;
            case 3:
                gbVar.T = false;
                gbVar.F();
                return b2Var;
            default:
                gbVar.Q = true;
                gbVar.F();
                return b2Var;
        }
    }
}
