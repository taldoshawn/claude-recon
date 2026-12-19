package e32;

import d98.dq3;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final p90.b8 B;
    public final j6.w B0;
    public final j6.w B1;
    public final k3.b9 C;
    public final d78.z D;
    public final e00.ck F;
    public final LinkedHashMap G = new LinkedHashMap();
    public final LinkedHashSet H = new LinkedHashSet();
    public final j4.x J = new j4.x();
    public final j4.x K = new j4.x();
    public List L = p52.b9.CF;
    public final h9.cj M = h9.j.BH(d3.h.B(0.0f));
    public p90.cx N;
    public p90.cx P;
    public p90.cx Q;
    public int R;
    public final h9.cj S;
    public m1.bh T;
    public m1.bh V;
    public m1.bh W;
    public final h9.cj X;
    public final j6.w Z;

    public n(p90.b8 b8Var, k3.b9 b9Var, d78.z zVar, e00.ck ckVar) {
        this.B = b8Var;
        this.C = b9Var;
        this.D = zVar;
        this.F = ckVar;
        Boolean bool = Boolean.FALSE;
        this.S = h9.j.BH(bool);
        this.X = h9.j.BH(bool);
        d dVar = new d(this, (byte) 0);
        j6.s sVar = j6.s.CF;
        this.Z = m1.x.T(sVar, dVar);
        this.B0 = k0.l.J(m1.x.T(sVar, new d(this, (byte) 1)), new d(this, (byte) 2));
        this.B1 = m1.x.P(k0.l.J(m1.x.T(k3.k.S(sVar, new d(this, (byte) 3)), new d(this, (byte) 4)), new d(this, (byte) 5)), new d48.v((Object) this, (byte) 14));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4 A[PHI: r3 r4 r5
      0x00e4: PHI (r3v10 int) = (r3v6 int), (r3v11 int), (r3v11 int) binds: [B:7:0x0024, B:39:0x00c4, B:41:0x00e2] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r4v6 int) = (r4v1 int), (r4v7 int), (r4v7 int) binds: [B:7:0x0024, B:39:0x00c4, B:41:0x00e2] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r5v10 e32.rp) = (r5v7 e32.rp), (r5v12 e32.rp), (r5v12 e32.rp) binds: [B:7:0x0024, B:39:0x00c4, B:41:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0115 A[PHI: r3 r4 r5 r7
      0x0115: PHI (r3v9 int) = (r3v7 int), (r3v10 int) binds: [B:6:0x001c, B:48:0x0113] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r4v4 int) = (r4v2 int), (r4v6 int) binds: [B:6:0x001c, B:48:0x0113] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r5v8 java.lang.Object) = (r5v0 java.lang.Object), (r5v11 java.lang.Object) binds: [B:6:0x001c, B:48:0x0113] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r7v1 int) = (r7v0 int), (r7v2 int) binds: [B:6:0x001c, B:48:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x012c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[PHI: r3 r4
      PHI (r3v11 int) = (r3v4 int), (r3v8 int), (r3v9 int), (r3v10 int), (r3v12 int) binds: [B:23:0x007e, B:5:0x0017, B:50:0x0129, B:43:0x00e8, B:4:0x0012] A[DONT_GENERATE, DONT_INLINE]
      PHI (r4v7 int) = (r4v0 int), (r4v3 int), (r4v5 int), (r4v6 int), (r4v8 int) binds: [B:23:0x007e, B:5:0x0017, B:50:0x0129, B:43:0x00e8, B:4:0x0012] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (h9.j.B7(r15.getContext()).BT(r0, r15) != r6) goto L23;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00ea, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00e8 -> B:24:0x007f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0129 -> B:24:0x007f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(e32.g r15) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.n.B(e32.g):java.lang.Object");
    }

    public final rp C() {
        rp rpVar;
        Iterator it = this.L.iterator();
        do {
            rpVar = null;
            if (!it.hasNext()) {
                break;
            }
            rpVar = (rp) this.G.get(((bn) it.next()).B17());
            if (rpVar == null || rpVar.M() != rq.CF) {
                rpVar = null;
            }
        } while (rpVar == null);
        return rpVar;
    }

    public final Object D(rp rpVar, boolean z, dq3 dq3Var) {
        p51.j.F(dq3Var.CG);
        boolean z8 = dq3Var.CH;
        j4.x xVar = this.J;
        p51.b2 b2Var = p51.b2.B;
        rq rqVar = rq.CG;
        if (!z8) {
            if (rpVar.M() == rqVar) {
                xVar.add(rpVar);
                p70.b2 b2Var2 = new p70.b2();
                d3.g gVarH = rpVar.H();
                Float f = new Float(1.0f);
                d3.ck ckVar = s.C;
                d55.jz jzVar = new d55.jz((Object) b2Var2, z, (Object) rpVar, (Object) this, (byte) 5);
                dq3Var.CJ = rpVar;
                dq3Var.CH = true;
                Object objC = d3.g.C(gVarH, f, ckVar, null, jzVar, dq3Var, 4);
                p59.b bVar = p59.b.CF;
                if (objC == bVar) {
                    return bVar;
                }
            }
            return b2Var;
        }
        rpVar = (rp) dq3Var.CJ;
        xVar.remove(rpVar);
        if (rpVar.M() == rqVar) {
            rpVar.P(rq.CH);
        }
        return b2Var;
    }

    public final void F(List list, e19.bf bfVar) {
        if (list.equals(this.L)) {
            return;
        }
        boolean zBooleanValue = ((Boolean) bfVar.invoke()).booleanValue();
        this.L = list;
        LinkedHashMap linkedHashMap = this.G;
        Set setKeySet = linkedHashMap.keySet();
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((bn) it.next()).B17());
        }
        setKeySet.retainAll(hashSet);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            bn bnVar = (bn) it2.next();
            p82.c cVarB17 = bnVar.B17();
            if (linkedHashMap.get(cVarB17) == null) {
                e38.bq bqVarB38 = bnVar.B38();
                boolean z = false;
                if (this.H.add(bnVar.B17()) && !zBooleanValue && (bqVarB38 instanceof e38.bj) && ((e38.bj) bqVarB38).BN() == null) {
                    z = true;
                }
                linkedHashMap.put(cVarB17, new rp(bqVarB38, z));
            }
        }
        boolean zIsEmpty = list.isEmpty();
        h9.cj cjVar = this.M;
        h9.cj cjVar2 = this.X;
        if (zIsEmpty) {
            if (((Boolean) cjVar2.getValue()).booleanValue()) {
                return;
            }
            cjVar.setValue(d3.h.B(0.0f));
            return;
        }
        p90.cx cxVar = this.P;
        if (cxVar != null) {
            cxVar.J(null);
        }
        cjVar2.setValue(Boolean.FALSE);
        if (zBooleanValue) {
            cjVar.setValue(d3.h.B(1.0f));
        }
    }

    public final d3.g G() {
        return (d3.g) this.M.getValue();
    }

    public final void H() {
        if (this.L.isEmpty() || ((Number) G().H.getValue()).floatValue() >= 1.0f) {
            return;
        }
        p90.b9.BF(this.B, null, 0, new l(this, (byte) 1), 3);
    }
}
