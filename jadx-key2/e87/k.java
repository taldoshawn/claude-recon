package e87;

import d28.bg;
import d74.bm;
import e86.bd;
import e86.bf;
import h9.cj;
import j78.bj;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import k32.cl;
import k32.fb;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ b0 CG;

    public /* synthetic */ k(b0 b0Var, byte b) {
        this.CF = b;
        this.CG = b0Var;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0306  */
    /* JADX WARN: Code duplicated, block: B:172:0x0324  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, p52.b9] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v14, types: [e86.bg, e86.bh] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v7, types: [e86.bd, e86.bh] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        Object bc_Var;
        byte b = this.CF;
        b0 b0Var = this.CG;
        switch (b) {
            case 0:
                String strF = b0Var.F();
                String str = ((cl) b0Var.H.invoke()).B;
                b1 b1Var = b0Var.G;
                d28.b bVarH = b1Var.H();
                Set set = (Set) ((cj) b1Var.L).getValue();
                boolean zH = b0Var.H();
                z zVar = (z) b0Var.K.getValue();
                x xVar = zVar instanceof x ? (x) zVar : null;
                List list = null;
                list = null;
                if (xVar != null) {
                    if (!b0Var.F().equalsIgnoreCase(xVar.C7())) {
                        xVar = null;
                    }
                    if (xVar != null) {
                        list = xVar.C;
                    }
                }
                ?? arrayList = p52.b9.CF;
                ?? r7 = list;
                if (list == null) {
                    r7 = arrayList;
                }
                b bVar = (b) b0Var.L.getValue();
                s sVarC = b0Var.C();
                n nVar = sVarC instanceof n ? (n) sVarC : null;
                ?? r10 = nVar != null ? nVar.B : 0;
                if (r10 == 0) {
                    r10 = arrayList;
                }
                if (strF.length() == 0) {
                    return arrayList;
                }
                if (!zH) {
                    z = bm.CC(strF);
                }
                ?? r2 = bVarH != null ? bVarH.B : 0;
                if (r2 == 0) {
                    r2 = arrayList;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : r2) {
                    Set set2 = set;
                    String str2 = ((bg) obj).C;
                    if (!p52.b2.BQ(set2, str2 != null ? new k32.bm(str2) : null)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    d28.b9 b9Var = ((bg) obj2).B;
                    d28.b5 b5Var = b9Var instanceof d28.b5 ? (d28.b5) b9Var : null;
                    String str3 = b5Var != null ? b5Var.B : null;
                    k32.c cVar = str3 != null ? new k32.c(str3) : null;
                    if (cVar != null) {
                        arrayList3.add(cVar);
                    }
                }
                Set setDZ = p52.b2.DZ(arrayList3);
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList2.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj3 = arrayList2.get(i24);
                    i24++;
                    if (((bg) obj3).C == null) {
                        arrayList4.add(obj3);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList4.size();
                int i39 = 0;
                while (i39 < size3) {
                    Object obj4 = arrayList4.get(i39);
                    i39++;
                    d28.b9 b9Var2 = ((bg) obj4).B;
                    d28.b5 b5Var2 = b9Var2 instanceof d28.b5 ? (d28.b5) b9Var2 : null;
                    String str4 = b5Var2 != null ? b5Var2.B : null;
                    k32.c cVar2 = str4 != null ? new k32.c(str4) : null;
                    if (cVar2 != null) {
                        arrayList5.add(cVar2);
                    }
                }
                Set setDZ2 = p52.b2.DZ(arrayList5);
                ArrayList arrayList6 = new ArrayList();
                int size4 = arrayList2.size();
                int i100 = 0;
                while (i100 < size4) {
                    Object obj5 = arrayList2.get(i100);
                    i100++;
                    String str5 = ((bg) obj5).G;
                    String lowerCase2 = null;
                    if (str5 != null) {
                        lowerCase2 = str5.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                    }
                    if (lowerCase2 != null) {
                        arrayList6.add(lowerCase2);
                    }
                }
                Set setDZ3 = p52.b2.DZ(arrayList6);
                ArrayList arrayList7 = new ArrayList();
                int size5 = arrayList2.size();
                int i101 = 0;
                while (i101 < size5) {
                    Object obj6 = arrayList2.get(i101);
                    i101++;
                    d28.b9 b9Var3 = ((bg) obj6).B;
                    d28.b7 b7Var = b9Var3 instanceof d28.b7 ? (d28.b7) b9Var3 : null;
                    String str6 = b7Var != null ? b7Var.B : null;
                    fb fbVar = str6 != null ? new fb(str6) : null;
                    if (fbVar != null) {
                        arrayList7.add(fbVar);
                    }
                }
                Set setDZ4 = p52.b2.DZ(arrayList7);
                if (bVar == null || !z || !p79.b5.BX(bVar.B, strF)) {
                    bVar = null;
                }
                if (z) {
                    r7 = arrayList;
                }
                ArrayList arrayListCZ = p52.b2.CZ(r7, p52.v.V(bVar != null ? bVar.C : null));
                ArrayList arrayList8 = new ArrayList();
                int size6 = arrayListCZ.size();
                int i102 = 0;
                while (i102 < size6) {
                    Object obj7 = arrayListCZ.get(i102);
                    i102++;
                    e86.bg bgVar = (e86.bg) obj7;
                    String lowerCase3 = bgVar.D.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    if (!lowerCase3.equals(lowerCase) && !z7.d.B5(bgVar.B, setDZ2)) {
                        arrayList8.add(obj7);
                    }
                }
                ArrayList arrayList9 = new ArrayList(p52.b3.B5(arrayList8, 10));
                int size7 = arrayList8.size();
                int i103 = 0;
                while (i103 < size7) {
                    Object obj8 = arrayList8.get(i103);
                    i103++;
                    ?? bfVar = (e86.bg) obj8;
                    if (z7.d.B5(bfVar.B, setDZ) || c68.p.B0(bfVar.D, Locale.ROOT, setDZ3)) {
                        bfVar = new bf(bfVar);
                    }
                    arrayList9.add(bfVar);
                }
                ArrayList arrayList10 = new ArrayList(p52.b3.B5(arrayListCZ, 10));
                int size8 = arrayListCZ.size();
                int i104 = 0;
                while (i104 < size8) {
                    Object obj9 = arrayListCZ.get(i104);
                    i104++;
                    String lowerCase4 = ((e86.bg) obj9).D.toLowerCase(Locale.ROOT);
                    lowerCase4.getClass();
                    arrayList10.add(lowerCase4);
                }
                Set setDZ5 = p52.b2.DZ(arrayList10);
                if (bVarH != null && bVarH.D) {
                    String strBB = bj.BB(strF);
                    ArrayList arrayList11 = new ArrayList();
                    for (Object obj10 : r10) {
                        if (p79.x.CF(bj.BB(((bd) obj10).C), strBB, true)) {
                            arrayList11.add(obj10);
                        }
                    }
                    arrayList = new ArrayList(p52.b3.B5(arrayList11, 10));
                    int size9 = arrayList11.size();
                    int i105 = 0;
                    while (i105 < size9) {
                        Object obj11 = arrayList11.get(i105);
                        i105++;
                        ?? bfVar2 = (bd) obj11;
                        if (setDZ4.contains(new fb(bfVar2.B))) {
                            bfVar2 = new bf(bfVar2);
                        }
                        arrayList.add(bfVar2);
                    }
                }
                String lowerCase5 = strF.toLowerCase(Locale.ROOT);
                lowerCase5.getClass();
                if (!bm.CC(strF) || lowerCase5.equals(lowerCase) || setDZ5.contains(lowerCase5)) {
                    strF = null;
                } else if ((bVar != null ? bVar.C : null) != null) {
                    strF = null;
                }
                if (strF == null) {
                    bc_Var = null;
                } else if (setDZ3.contains(lowerCase5)) {
                    bc_Var = new bf(new e86.bc_(strF));
                    if (bVar == null && z) {
                        bc_Var = null;
                    }
                } else {
                    bc_Var = new e86.bc_(strF);
                }
                return p52.b2.CZ(p52.b2.CZ(arrayList9, arrayList), p52.v.V(bc_Var));
            default:
                String strF2 = b0Var.F();
                Boolean boolValueOf = Boolean.valueOf(b0Var.H());
                d28.b bVarH2 = b0Var.G.H();
                return new p51.q(strF2, boolValueOf, bVarH2 != null ? Boolean.valueOf(bVarH2.D) : null);
        }
    }
}
