package k67;

import d98.c32;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c8 {
    public final boolean B;
    public final p69.g C;
    public final p69.j D;
    public final p69.j F;
    public final h9.cj G;
    public final ArrayList H;
    public final ArrayList J;
    public final h9.cj K;

    public c8(e6.b8 b8Var, boolean z, List list, c32 c32Var, p69.j jVar, int i) {
        list = (i & 4) != 0 ? null : list;
        p69.g c5Var = (i & 8) != 0 ? new c5((byte) 0) : c32Var;
        k51.dx dxVar = new k51.dx((byte) 11);
        this.B = z;
        this.C = c5Var;
        this.D = dxVar;
        this.F = jVar;
        this.G = h9.j.BH(b8Var);
        this.H = new ArrayList();
        this.J = new ArrayList();
        this.K = h9.j.BH(null);
        if (list != null) {
            H(new c7(list, b8Var, fq.S(b8Var), false, true));
        }
    }

    public final c7 B() {
        return (c7) this.K.getValue();
    }

    public final e6.b8 C() {
        return (e6.b8) this.G.getValue();
    }

    public final boolean D() {
        c7 c7VarB = B();
        return c7VarB != null && c7VarB.G;
    }

    public final List F() {
        c7 c7VarB = B();
        ArrayList arrayList = this.H;
        if (c7VarB == null || (!arrayList.isEmpty() && (c7VarB.C != C() || C().Z().C() != 0))) {
            c7VarB = null;
        }
        boolean z = this.B;
        if (c7VarB != null || arrayList.isEmpty()) {
            if (c7VarB == null) {
                return null;
            }
            if (z && c7VarB.F) {
                c7VarB = null;
            }
            if (c7VarB != null) {
                return c7VarB.B;
            }
            return null;
        }
        e6.b8 b8VarC = C();
        if (z && ((fq.V(b8VarC) || fq.Q(b8VarC)) && !((Boolean) this.C.invoke(b8VarC)).booleanValue())) {
            b8VarC = null;
        }
        if (b8VarC != null) {
            return fq.T(b8VarC);
        }
        return null;
    }

    public final e6.b8 G(h9.m mVar) {
        boolean zL = ((h9.bf) mVar).L(this);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            j4.l lVarB = j4.k.B();
            p69.g gVarG = lVarB != null ? lVarB.G() : null;
            j4.l lVarC = j4.k.C(lVarB);
            try {
                objBV = new c6(this);
                j4.k.F(lVarB, lVarC, gVarG);
                bfVar.CQ(objBV);
            } catch (Throwable th) {
                j4.k.F(lVarB, lVarC, gVarG);
                throw th;
            }
        }
        return ((c6) objBV).CH;
    }

    public final void H(c7 c7Var) {
        this.K.setValue(c7Var);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    public final void J() {
        boolean z;
        boolean z8;
        boolean z10;
        if (this.H.isEmpty()) {
            e6.b8 b8VarC = C();
            ArrayList arrayListT = fq.T(b8VarC);
            c48.d dVar = b8VarC.G;
            c7 c7VarB = B();
            if (c7VarB == null || c7VarB.C != b8VarC || b8VarC.Z().C() != 0 || !fq.S(b8VarC).equals(c7VarB.D)) {
                c7VarB = null;
            }
            List list = arrayListT;
            if (arrayListT == null) {
                list = null;
                if (c7VarB != null) {
                    list = c7VarB.B;
                }
            }
            boolean z11 = this.B;
            p69.g gVar = this.C;
            if (z11 && fq.V(b8VarC)) {
                z = ((Boolean) gVar.invoke(b8VarC)).booleanValue() ? false : true;
            }
            p69.j jVar = this.D;
            this.G.setValue((e6.b8) (z ? jVar.invoke(Integer.MAX_VALUE, 0) : jVar.invoke(Integer.valueOf(((h9.cf) dVar.C).N()), Integer.valueOf(((h9.cf) dVar.D).N()))));
            c7 c7Var = null;
            if (!z && list != null) {
                e6.b8 b8VarC2 = C();
                p51.k kVarS = fq.S(C());
                if (fq.Q(b8VarC)) {
                    z8 = ((Boolean) gVar.invoke(b8VarC)).booleanValue() ? false : true;
                }
                if (arrayListT == null && c7VarB != null) {
                    z10 = c7VarB.G;
                }
                c7Var = new c7(list, b8VarC2, kVarS, z8, z10);
            }
            H(c7Var);
            this.F.invoke(b8VarC, C());
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006d A[PHI: r2
      0x006d: PHI (r2v1 p51.k) = (r2v0 p51.k), (r2v2 p51.k), (r2v5 p51.k) binds: [B:9:0x0026, B:11:0x002c, B:19:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean K(p69.g gVar, p69.g gVar2, p69.g gVar3) {
        c7 c7VarB = B();
        if (c7VarB != null) {
            List list = c7VarB.B;
            e6.b8 b8Var = c7VarB.C;
            if (b8Var.Z().C() > 0 || !fq.S(b8Var).equals(c7VarB.D)) {
                H(null);
                return false;
            }
            p51.k kVarP = fq.P(list, gVar);
            p51.k kVarP2 = kVarP;
            if (kVarP == null && (kVarP2 = fq.P(list, gVar2)) == null) {
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((c9) it.next()).B());
                }
                Integer num = (Integer) gVar3.invoke(arrayList);
                kVarP2 = num != null ? new p51.k(Integer.valueOf(num.intValue()), 0) : null;
                if (kVarP2 != null) {
                    int iIntValue = ((Number) kVarP2.CF).intValue();
                    int iIntValue2 = ((Number) kVarP2.CG).intValue();
                    H(null);
                    b8Var.B(iIntValue, iIntValue2);
                    if (!c7VarB.G) {
                    }
                }
            } else {
                int iIntValue3 = ((Number) kVarP2.CF).intValue();
                int iIntValue4 = ((Number) kVarP2.CG).intValue();
                H(null);
                b8Var.B(iIntValue3, iIntValue4);
                if (!c7VarB.G && kVarP != null) {
                    return true;
                }
            }
        }
        return false;
    }
}
