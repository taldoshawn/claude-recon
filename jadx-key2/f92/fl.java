package f92;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import m90.jk;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fl extends p70.n implements p69.g {
    public static final fl CF = new fl(1, null, "", "691ed38c3b67", 1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r26v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.ArrayList] */
    @Override // p69.g
    public final Object invoke(Object obj) {
        b14.k kVar;
        d21.b8 b8Var;
        bl blVar = (bl) obj;
        int iD = blVar.D();
        ?? arrayList = p52.b9.CF;
        ?? arrayList2 = arrayList;
        if (iD != 0) {
            arrayList2 = new ArrayList(iD);
            do {
                k32.bq bqVar = new k32.bq("pinned");
                k32.bq bqVar2 = new k32.bq("recents");
                int iP = blVar.P();
                if (iP == 0) {
                    bqVar = null;
                } else if (iP != 1) {
                    bqVar = bqVar2;
                }
                String str = bqVar != null ? bqVar.B : null;
                if (str == null) {
                    c92.k.B(c92.j.CH, "RecentGroup.id", null);
                    str = "unspecified";
                }
                String strL = blVar.L();
                int iD2 = blVar.D();
                ?? arrayList3 = arrayList;
                if (iD2 != 0) {
                    arrayList3 = new ArrayList(iD2);
                    do {
                        arrayList3.add(m.W(blVar));
                        iD2--;
                    } while (iD2 > 0);
                }
                String strK = blVar.K();
                if (strK == null) {
                    strK = null;
                }
                arrayList2.add(new d23.b6(str, strL, strK, arrayList3));
                iD--;
            } while (iD > 0);
        }
        int iD3 = blVar.D();
        ?? arrayList4 = arrayList;
        if (iD3 != 0) {
            arrayList4 = new ArrayList(iD3);
            do {
                arrayList4.add(t.BH(blVar));
                iD3--;
            } while (iD3 > 0);
        }
        int iD4 = blVar.D();
        ?? arrayList5 = arrayList;
        if (iD4 != 0) {
            arrayList5 = new ArrayList(iD4);
            do {
                arrayList5.add(t.BH(blVar));
                iD4--;
            } while (iD4 > 0);
        }
        Integer numH = blVar.H();
        Integer numH2 = blVar.H();
        d23.bc_ bc_Var = null;
        if (blVar.B()) {
            int iD5 = blVar.D();
            ?? arrayList6 = arrayList;
            if (iD5 != 0) {
                arrayList6 = new ArrayList(iD5);
                do {
                    String strL2 = blVar.L();
                    d21.h hVar = null;
                    if (strL2.length() != 0) {
                        String strL3 = blVar.L();
                        String strL4 = blVar.L();
                        boolean zB = blVar.B();
                        p80.n nVarC = null;
                        if (blVar.B()) {
                            long jG = blVar.G();
                            int iG = (int) blVar.G();
                            p80.n nVar = p80.n.CH;
                            nVarC = p80.h.C(jG, iG);
                        }
                        p80.n nVarC2 = null;
                        if (blVar.B()) {
                            long jG2 = blVar.G();
                            int iG2 = (int) blVar.G();
                            p80.n nVar2 = p80.n.CH;
                            nVarC2 = p80.h.C(jG2, iG2);
                        }
                        d21.k kVar2 = blVar.B() ? new d21.k(blVar.L(), blVar.K()) : null;
                        boolean zB2 = blVar.B();
                        boolean zB3 = blVar.B();
                        int iD6 = blVar.D();
                        ?? arrayList7 = arrayList;
                        if (iD6 != 0) {
                            arrayList7 = new ArrayList(iD6);
                            do {
                                switch (blVar.P()) {
                                    case 0:
                                        b8Var = d21.b8.CF;
                                        break;
                                    case 1:
                                        b8Var = d21.b8.CG;
                                        break;
                                    case 2:
                                        b8Var = d21.b8.CH;
                                        break;
                                    case 3:
                                        b8Var = d21.b8.CJ;
                                        break;
                                    case 4:
                                        b8Var = d21.b8.CK;
                                        break;
                                    case 5:
                                        b8Var = d21.b8.CL;
                                        break;
                                    case 6:
                                        b8Var = d21.b8.CM;
                                        break;
                                    case 7:
                                        b8Var = d21.b8.CN;
                                        break;
                                    case 8:
                                        b8Var = d21.b8.CP;
                                        break;
                                    default:
                                        b8Var = d21.b8.JX;
                                        break;
                                }
                                arrayList7.add(b8Var);
                                iD6--;
                            } while (iD6 > 0);
                        }
                        hVar = new d21.h(strL2, strL3, strL4, zB, blVar.B(), m.T(nVarC, "RecentProject.created_at"), m.T(nVarC2, "RecentProject.updated_at"), kVar2, zB2, zB3, arrayList7);
                    }
                    if (hVar == null) {
                        m.X("RecentProject.uuid");
                        hVar = null;
                    }
                    if (hVar != null) {
                        arrayList6.add(hVar);
                    }
                    iD5--;
                } while (iD5 > 0);
            }
            boolean zB4 = blVar.B();
            boolean zB5 = blVar.B();
            if (blVar.B()) {
                List listM = blVar.M();
                int iD7 = blVar.D();
                boolean zB6 = blVar.B();
                boolean zB7 = blVar.B();
                int iD8 = blVar.D();
                ?? arrayList8 = arrayList;
                if (iD8 != 0) {
                    arrayList8 = new ArrayList(iD8);
                    do {
                        arrayList8.add(new d23.bf(blVar.L(), blVar.L(), blVar.L(), blVar.L(), blVar.L(), blVar.L()));
                        iD8--;
                    } while (iD8 > 0);
                }
                int iD9 = blVar.D();
                if (iD9 != 0) {
                    arrayList = new ArrayList(iD9);
                    do {
                        String strL5 = blVar.L();
                        String strK2 = blVar.K();
                        String strK3 = blVar.K();
                        String strK4 = blVar.K();
                        d23.q qVar = null;
                        if (blVar.B()) {
                            String strL6 = blVar.L();
                            byte[] bArrC = blVar.C();
                            double dF = blVar.F();
                            int length = bArrC.length;
                            jk.BL(bArrC.length, 0L, length);
                            qVar = new d23.q((float) dF, strL6, q41.b.C(p52.t.BN(bArrC, 0, length), true, q41.b.B));
                        }
                        arrayList.add(new bg(strL5, strK2, strK3, strK4, qVar));
                        iD9--;
                    } while (iD9 > 0);
                }
                Set setDZ = p52.b2.DZ(p52.b2.DJ(listM, iD7));
                int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
                if (iB7 < 16) {
                    iB7 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
                for (bg bgVar : arrayList) {
                    linkedHashMap.put(bgVar.B, new d23.p(bgVar.C, bgVar.D, bgVar.F, bgVar.G));
                }
                kVar = new b14.k(listM, setDZ, zB6, zB7, (List) arrayList8, linkedHashMap);
            } else {
                kVar = null;
            }
            if (!zB4) {
                arrayList6 = 0;
            }
            bc_Var = new d23.bc_(arrayList6, zB5, kVar);
        }
        return new d23.b7(arrayList2, arrayList4, arrayList5, numH, numH2, bc_Var);
    }
}
