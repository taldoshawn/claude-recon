package q13;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import m90.l2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bq {
    public static final q11.g[] B = new q11.g[0];
    public static final q09.d[] C = new q09.d[0];

    public static final b6 B(String str, q09.d dVar) {
        return new b6(str, new b7(dVar));
    }

    public static final Set C(q11.g gVar) {
        if (gVar instanceof p) {
            return ((p) gVar).B();
        }
        HashSet hashSet = new HashSet(gVar.G());
        int iG = gVar.G();
        for (int i = 0; i < iG; i++) {
            hashSet.add(gVar.H(i));
        }
        return hashSet;
    }

    public static final q11.g[] D(List list) {
        q11.g[] gVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (gVarArr = (q11.g[]) list.toArray(new q11.g[0])) == null) ? B : gVarArr;
    }

    public static final c77.g F(String str, Enum[] enumArr, String[] strArr, Annotation[][] annotationArr, Annotation[] annotationArr2) {
        b1 b1Var = new b1(str, enumArr.length);
        if (annotationArr2 != null) {
            for (Annotation annotation : annotationArr2) {
                b1Var.P(annotation);
            }
        }
        int length = enumArr.length;
        int i = 0;
        int i24 = 0;
        while (i24 < length) {
            Enum r2 = enumArr[i24];
            int i39 = i + 1;
            String strName = (String) p52.t.C9(strArr, i);
            if (strName == null) {
                strName = r2.name();
            }
            b1Var.N(strName, false);
            Annotation[] annotationArr3 = (Annotation[]) p52.t.C9(annotationArr, i);
            if (annotationArr3 != null) {
                for (Annotation annotation2 : annotationArr3) {
                    int i100 = b1Var.F;
                    List[] listArr = b1Var.H;
                    List arrayList = listArr[i100];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                        listArr[b1Var.F] = arrayList;
                    }
                    arrayList.add(annotation2);
                }
            }
            i24++;
            i = i39;
        }
        c77.g gVar = new c77.g(str, enumArr);
        gVar.D = b1Var;
        return gVar;
    }

    public static final int G(q11.g gVar, q11.g[] gVarArr) {
        int iHashCode = (gVar.DG().hashCode() * 31) + Arrays.hashCode(gVarArr);
        int iG = gVar.G();
        int i = 1;
        while (true) {
            if (!(iG > 0)) {
                break;
            }
            int i24 = iG - 1;
            int i39 = i * 31;
            String strDG = gVar.K(gVar.G() - iG).DG();
            int iHashCode2 = 0;
            if (strDG != null) {
                iHashCode2 = strDG.hashCode();
            }
            i = i39 + iHashCode2;
            iG = i24;
        }
        int iG2 = gVar.G();
        int i100 = 1;
        while (true) {
            if (!(iG2 > 0)) {
                return (((iHashCode * 31) + i) * 31) + i100;
            }
            int i101 = iG2 - 1;
            int i102 = i100 * 31;
            l2 l2VarD = gVar.K(gVar.G() - iG2).D();
            int iHashCode3 = 0;
            if (l2VarD != null) {
                iHashCode3 = l2VarD.hashCode();
            }
            i100 = i102 + iHashCode3;
            iG2 = i101;
        }
    }

    public static final void H(int i, String str) {
        if (i >= 0) {
            return;
        }
        o80.k.W(z7.d.M(i, "Illegal index ", ", ", str, " expects only non-negative indices"));
    }

    public static final String J(q11.g gVar) {
        return p52.b2.C9(p76.v.X(0, gVar.G()), ", ", gVar.DG() + '(', ")", new o9.c(gVar, (byte) 23), 24);
    }
}
