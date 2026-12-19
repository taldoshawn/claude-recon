package q13;

import dalvik.annotation.optimization.NeverInline;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m90.l2;

/* JADX INFO: loaded from: classes2.dex */
public class bs implements q11.g, p {
    public final String B;
    public final b5 C;
    public final int D;
    public int F = -1;
    public final String[] G;
    public final List[] H;
    public ArrayList J;
    public final boolean[] K;
    public Map L;
    public final p51.h M;
    public final p51.h N;
    public final p51.h P;

    public bs(String str, b5 b5Var, int i) {
        this.B = str;
        this.C = b5Var;
        this.D = i;
        String[] strArr = new String[i];
        for (int i24 = 0; i24 < i; i24++) {
            strArr[i24] = "[UNINITIALIZED]";
        }
        this.G = strArr;
        int i39 = this.D;
        this.H = new List[i39];
        this.K = new boolean[i39];
        this.L = p52.bb.CF;
        final byte b = 0;
        p69.b bVar = new p69.b(this) { // from class: q13.br
            public final /* synthetic */ bs CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                q09.d[] dVarArrChildSerializers;
                byte b44 = b;
                bs bsVar = this.CG;
                switch (b44) {
                    case 0:
                        b5 b5Var2 = bsVar.C;
                        return (b5Var2 == null || (dVarArrChildSerializers = b5Var2.childSerializers()) == null) ? bq.C : dVarArrChildSerializers;
                    case 1:
                        b5 b5Var3 = bsVar.C;
                        ArrayList arrayList = null;
                        if (b5Var3 != null) {
                            q09.d[] dVarArrB = b5Var3.B();
                            arrayList = new ArrayList(dVarArrB.length);
                            for (q09.d dVar : dVarArrB) {
                                arrayList.add(dVar.getDescriptor());
                            }
                        }
                        return bq.D(arrayList);
                    default:
                        return Integer.valueOf(bq.G(bsVar, (q11.g[]) bsVar.N.getValue()));
                }
            }
        };
        final byte b44 = 2;
        this.M = p51.j.C(2, bVar);
        final byte b56 = 1;
        this.N = p51.j.C(2, new p69.b(this) { // from class: q13.br
            public final /* synthetic */ bs CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                q09.d[] dVarArrChildSerializers;
                byte b410 = b56;
                bs bsVar = this.CG;
                switch (b410) {
                    case 0:
                        b5 b5Var2 = bsVar.C;
                        return (b5Var2 == null || (dVarArrChildSerializers = b5Var2.childSerializers()) == null) ? bq.C : dVarArrChildSerializers;
                    case 1:
                        b5 b5Var3 = bsVar.C;
                        ArrayList arrayList = null;
                        if (b5Var3 != null) {
                            q09.d[] dVarArrB = b5Var3.B();
                            arrayList = new ArrayList(dVarArrB.length);
                            for (q09.d dVar : dVarArrB) {
                                arrayList.add(dVar.getDescriptor());
                            }
                        }
                        return bq.D(arrayList);
                    default:
                        return Integer.valueOf(bq.G(bsVar, (q11.g[]) bsVar.N.getValue()));
                }
            }
        });
        this.P = p51.j.C(2, new p69.b(this) { // from class: q13.br
            public final /* synthetic */ bs CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                q09.d[] dVarArrChildSerializers;
                byte b410 = b44;
                bs bsVar = this.CG;
                switch (b410) {
                    case 0:
                        b5 b5Var2 = bsVar.C;
                        return (b5Var2 == null || (dVarArrChildSerializers = b5Var2.childSerializers()) == null) ? bq.C : dVarArrChildSerializers;
                    case 1:
                        b5 b5Var3 = bsVar.C;
                        ArrayList arrayList = null;
                        if (b5Var3 != null) {
                            q09.d[] dVarArrB = b5Var3.B();
                            arrayList = new ArrayList(dVarArrB.length);
                            for (q09.d dVar : dVarArrB) {
                                arrayList.add(dVar.getDescriptor());
                            }
                        }
                        return bq.D(arrayList);
                    default:
                        return Integer.valueOf(bq.G(bsVar, (q11.g[]) bsVar.N.getValue()));
                }
            }
        });
    }

    @Override // q13.p
    public final Set B() {
        return this.L.keySet();
    }

    @Override // q11.g
    public l2 D() {
        return q11.l.C;
    }

    @Override // q11.g
    public final String DG() {
        return this.B;
    }

    @Override // q11.g
    public final int F(String str) {
        Integer num = (Integer) this.L.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // q11.g
    public final int G() {
        return this.D;
    }

    @Override // q11.g
    public final String H(int i) {
        return this.G[i];
    }

    @Override // q11.g
    public final List J(int i) {
        List list = this.H[i];
        return list == null ? p52.b9.CF : list;
    }

    @Override // q11.g
    public q11.g K(int i) {
        return ((q09.d[]) this.M.getValue())[i].getDescriptor();
    }

    @Override // q11.g
    public final boolean M(int i) {
        return this.K[i];
    }

    public final void N(String str, boolean z) {
        int i = this.F + 1;
        this.F = i;
        String[] strArr = this.G;
        strArr[i] = str;
        this.K[i] = z;
        this.H[i] = null;
        if (i == this.D - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i24 = 0; i24 < length; i24++) {
                map.put(strArr[i24], Integer.valueOf(i24));
            }
            this.L = map;
        }
    }

    @NeverInline
    public final void P(Annotation annotation) {
        ArrayList arrayList = this.J;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.J = arrayList;
        }
        arrayList.add(annotation);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bs)) {
            return false;
        }
        q11.g gVar = (q11.g) obj;
        if (!p70.q.H(this.B, gVar.DG()) || !Arrays.equals((q11.g[]) this.N.getValue(), (q11.g[]) ((bs) obj).N.getValue())) {
            return false;
        }
        int iG = gVar.G();
        int i = this.D;
        if (i != iG) {
            return false;
        }
        for (int i24 = 0; i24 < i; i24++) {
            if (!p70.q.H(K(i24).DG(), gVar.K(i24).DG()) || !p70.q.H(K(i24).D(), gVar.K(i24).D())) {
                return false;
            }
        }
        return true;
    }

    @Override // q11.g
    public final List getAnnotations() {
        ArrayList arrayList = this.J;
        return arrayList == null ? p52.b9.CF : arrayList;
    }

    public int hashCode() {
        return ((Number) this.P.getValue()).intValue();
    }

    public String toString() {
        return bq.J(this);
    }
}
