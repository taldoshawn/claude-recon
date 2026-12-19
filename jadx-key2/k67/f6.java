package k67;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f6 {
    public static final long B;
    public static final long C;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(250, p80.m.MILLISECONDS);
        C = p80.l.W(5, p80.m.SECONDS);
    }

    public static final k2.f B(j6.v vVar) {
        Object lVar;
        if (!vVar.K2) {
            return null;
        }
        try {
            lVar = m3.d.V(vVar);
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        if (lVar instanceof p51.l) {
            lVar = null;
        }
        m1.bh bhVar = (m1.bh) lVar;
        if (bhVar != null) {
            return m1.x.H(bhVar, true);
        }
        return null;
    }

    public static final boolean C(k2.f fVar, k2.f fVar2) {
        k2.f fVarQ = fVar.Q(fVar2);
        float f = fVarQ.D - fVarQ.B;
        if (f > 0.0f) {
            float f22 = fVarQ.F - fVarQ.C;
            if (f22 > 0.0f) {
                float f59 = fVar2.D - fVar2.B;
                if (f >= 0.8f * f59) {
                    float f83 = fVar2.F - fVar2.C;
                    if (f22 >= 0.5f * f83 && fVar.D - fVar.B <= f59 * 1.5f && fVar.F - fVar.C <= f83 * 1.5f) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [p76.n] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public static final ArrayList D(List list, p69.g gVar, Map map, boolean z) {
        ?? Q;
        int i;
        int[] iArr = new int[list.size()];
        int size = list.size() - 1;
        int iMin = Integer.MAX_VALUE;
        if (size >= 0) {
            do {
                i = size - 1;
                Integer num = (Integer) map.get(gVar.invoke(list.get(size)));
                if (num != null) {
                    iArr[size] = num.intValue();
                    iMin = Math.min(iMin, num.intValue());
                } else {
                    iArr[size] = iMin;
                }
                size = i;
            } while (i >= 0);
        }
        if (z) {
            p76.n nVarQ = p52.v.Q(list);
            Q = new ArrayList();
            Iterator it = nVarQ.iterator();
            while (((p76.m) it).CH) {
                Object next = ((p52.bh) it).next();
                int iIntValue = ((Number) next).intValue();
                if (map.get(gVar.invoke(list.get(iIntValue))) != null || iArr[iIntValue] == Integer.MAX_VALUE) {
                    Q.add(next);
                }
            }
        } else {
            Q = p52.v.Q(list);
        }
        List listDD = p52.b2.DD(Q, p55.c.B(new e29.k(iArr, (byte) 4), new k39.b6((Object) map, (Object) gVar, (Object) list, (byte) 23), new k63.ct((byte) 21)));
        ArrayList arrayList = new ArrayList(p52.b3.B5(listDD, 10));
        Iterator it2 = listDD.iterator();
        while (it2.hasNext()) {
            arrayList.add(list.get(((Number) it2.next()).intValue()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01ce  */
    public static final f5 F(List list, e0.fl flVar, Boolean bool, boolean z, h9.m mVar, int i, int i24) {
        boolean z8;
        Object next;
        ArrayList arrayListZ;
        Object obj;
        Object objZ;
        boolean z10 = z;
        if ((i24 & 8) != 0) {
            z10 = true;
        }
        boolean z11 = (i24 & 32) != 0;
        k61.h hVarBJ = k26.h.BJ(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = new f5();
            bfVar.CQ(objBV);
        }
        f5 f5Var = (f5) objBV;
        f5Var.B0 = hVarBJ;
        k57.b bVar = f5Var.C;
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            boolean z12 = cVar.B() == 2;
            j4.k.F(lVarB, lVarC, gVarG);
            boolean zBD = hVarBJ.BD();
            f5Var.Z = flVar;
            f5Var.W = z12;
            p58.f fVar = null;
            if (!zBD) {
                f5Var.J = null;
                f5Var.K = null;
                f5Var.T = null;
            }
            if (z10 != f5Var.H) {
                f5Var.H = z10;
                f5Var.J = null;
                f5Var.K = null;
                f5Var.T = null;
                bVar.CG = null;
                bVar.CH = null;
            }
            if (p70.q.H(f5Var.G, Boolean.TRUE) && p70.q.H(bool, Boolean.FALSE)) {
                f5Var.J = null;
                f5Var.K = null;
                f5Var.T = null;
                f5Var.V = null;
                bVar.CG = null;
            }
            f5Var.G = bool;
            if (z10 && !z12 && ((f5Var.M || f5Var.N != null) && (obj = f5Var.J) != null && (objZ = bVar.Z(obj, list)) != null)) {
                if (f5Var.P) {
                    objZ = p52.b9.CF;
                }
                f5Var.K = new j82.fw(obj, objZ, f5Var.N);
            }
            if (z12 && !zBD) {
                Collection collectionValues = f5Var.D.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                } while (!((f2) next).K6);
                f2 f2Var = (f2) next;
                if (f2Var != null && (arrayListZ = bVar.Z(f2Var.K3, list)) != null) {
                    k2.f fVarB = B(f2Var);
                    if (fVarB == null || fVarB.R()) {
                        arrayListZ = null;
                    }
                    if (arrayListZ != null) {
                        f5Var.L = new k63.cl(f2Var.K3, arrayListZ);
                    }
                }
            }
            boolean z13 = false;
            if (z11 && z10 && (f5Var.J != null || f5Var.K != null || f5Var.T != null || ((f5Var.W && (f5Var.V != null || f5Var.L != null)) || (f5Var.X && ((LinkedHashMap) bVar.CG) != null)))) {
                z13 = true;
            }
            bVar.BB(list, z13, false);
            k63.cl clVar = f5Var.L;
            if (clVar == null) {
                bfVar.CD(1595030165);
            } else {
                bfVar.CD(1595030166);
                boolean zN = bfVar.N(f5Var) | bfVar.N(clVar);
                Object objBV2 = bfVar.BV();
                if (zN || objBV2 == bsVar) {
                    objBV2 = new k51.b(f5Var, clVar, (byte) 19);
                    bfVar.CQ(objBV2);
                }
                h9.j.L(bfVar, clVar, (p69.j) objBV2);
            }
            bfVar.Z(false);
            z9.v vVar = z9.v.ON_STOP;
            boolean zN2 = bfVar.N(f5Var);
            Object objBV3 = bfVar.BV();
            if (zN2 || objBV3 == bsVar) {
                objBV3 = new k56.ck((Object) f5Var, (byte) 14);
                bfVar.CQ(objBV3);
            }
            h47.d.M(vVar, null, (p69.b) objBV3, bfVar, 6, 2);
            boolean zN3 = bfVar.N(cVar) | bfVar.N(f5Var);
            Object objBV4 = bfVar.BV();
            if (zN3 || objBV4 == bsVar) {
                objBV4 = new h35.n(cVar, f5Var, fVar, (byte) 27);
                bfVar.CQ(objBV4);
            }
            h9.j.P(f5Var, cVar, (p69.j) objBV4, bfVar);
            if (!hVarBJ.BD()) {
                bfVar.CD(1596145112);
                bfVar.Z(false);
                return f5Var;
            }
            bfVar.CD(1595408025);
            h9.c6 c6VarBS = h9.j.BS(bfVar.Q(m4.cm.X), bfVar);
            boolean zN4 = bfVar.N(f5Var);
            if (((57344 & i) ^ 24576) <= 16384 || !bfVar.N(null)) {
                z8 = (i & 24576) == 16384;
            }
            boolean zL = bfVar.L(hVarBJ) | z8 | zN4 | bfVar.L(c6VarBS);
            Object objBV5 = bfVar.BV();
            if (zL || objBV5 == bsVar) {
                objBV5 = new k38.d(f5Var, hVarBJ, c6VarBS, (byte) 5);
                bfVar.CQ(objBV5);
            }
            h9.j.P(f5Var, hVarBJ, (p69.j) objBV5, bfVar);
            boolean zN5 = bfVar.N(f5Var);
            Object objBV6 = bfVar.BV();
            if (zN5 || objBV6 == bsVar) {
                objBV6 = new f4(f5Var, (byte) 1);
                bfVar.CQ(objBV6);
            }
            h9.j.J(f5Var, (p69.g) objBV6, bfVar);
            bfVar.Z(false);
            return f5Var;
        } catch (Throwable th) {
            j4.k.F(lVarB, lVarC, gVarG);
            throw th;
        }
    }
}
