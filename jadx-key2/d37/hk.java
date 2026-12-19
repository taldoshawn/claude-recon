package d37;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hk {
    public final n B;
    public final g12.z C;
    public final g33.n D;
    public final g62.c F;
    public final k40.t G;
    public final j59.bf H;
    public final g69.b J;
    public final g34.d K;
    public final String L;
    public final q14.w M;
    public final g25.c7 N;
    public h6 P;
    public h8 Q;
    public final h9.cf R;
    public final h9.cj S;
    public final h9.cj T;
    public String V;

    public hk(g66.bg bgVar, n nVar, g12.z zVar, g33.n nVar2, g62.c cVar, k40.t tVar, j59.bf bfVar, g69.b bVar, g34.d dVar, g12.j jVar, g25.j jVar2) {
        this.B = nVar;
        this.C = zVar;
        this.D = nVar2;
        this.F = cVar;
        this.G = tVar;
        this.H = bfVar;
        this.J = bVar;
        this.K = dVar;
        this.L = "/mobile/rippling-garden/".concat(k32.dg.C(bgVar.F));
        q14.w wVarBJ = h47.d.BJ(q18.h.B);
        this.M = wVarBJ;
        this.N = g25.b2.B(jVar2, "page_ground", wVarBJ, jVar);
        this.R = new h9.cf(0);
        this.S = h9.j.BH(null);
        this.T = h9.j.BH(null);
        p90.b9.BF(zVar, null, 0, new h4((Object) this, (byte) 0), 3);
    }

    public final Object B(hc hcVar) {
        p51.j.F(hcVar.CG);
        if (!hcVar.CJ) {
            byte b = 0;
            p93.k kVarC = p93.br.C(new c17.b4((Object) new c38.q(this.D, (byte) 2), (byte) 26), p93.v.J(new hg(this, b)), new hb(g10.b.F(new b72.h(this, (byte) 14)), b));
            hcVar.CJ = true;
            Object objB6 = p93.v.B6(kVarC, hcVar);
            p59.b bVar = p59.b.CF;
            if (objB6 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v5, types: [p52.bb] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    public final Object C(h5 h5Var, int i, hd hdVar) {
        Object objD = hdVar.CH;
        p51.j.F(objD);
        byte b = hdVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            hdVar.CK = h5Var;
            hdVar.CG = i;
            hdVar.CJ = (byte) 1;
            objD = D(new hc(this, hdVar, (byte) 1));
            if (objD != bVar) {
            }
            return bVar;
        }
        i = hdVar.CG;
        h5Var = (h5) hdVar.CK;
        if (b != 1) {
            return b2Var;
        }
        h6 h6Var = (h6) objD;
        Map mapBL = p52.bk.BL(h6Var.B38(), new p51.k(new Integer(i), h5Var.B()));
        String strC = h5Var.C();
        ?? linkedHashMap = 0;
        if (strC != null) {
            Map mapT = b5.T(h5Var.B(), strC, h6Var.B39());
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapT.entrySet()) {
                if (mapBL.containsValue((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        if (linkedHashMap == 0) {
            linkedHashMap = p52.bb.CF;
        }
        h6 h6Var2 = new h6(mapBL, linkedHashMap);
        if (!h6Var2.equals(h6Var)) {
            this.P = h6Var2;
            if (strC == null) {
                this.V = null;
                this.T.setValue(null);
            }
            if (((g69.k) this.J).B()) {
                g51.n nVarBD = d89.cn.BD();
                hdVar.CK = null;
                hdVar.CG = i;
                hdVar.CJ = (byte) 2;
                if (this.N.P("ground", nVarBD, h6Var2, hdVar) == bVar) {
                    return bVar;
                }
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    public final Object D(hc hcVar) {
        g25.c3 c3Var;
        Object objG = hcVar.CG;
        p51.j.F(objG);
        h6 h6Var = null;
        if (hcVar.CJ) {
            if (objG instanceof g25.c3) {
                c3Var = (g25.c3) objG;
            } else {
                c3Var = null;
            }
            if (c3Var != null) {
                h6Var = (h6) c3Var.B;
            }
        } else {
            h6 h6Var2 = this.P;
            if (h6Var2 != null) {
                return h6Var2;
            }
            if (((g69.k) this.J).B()) {
                g51.n nVarBD = d89.cn.BD();
                hcVar.CJ = true;
                objG = this.N.G("ground", nVarBD, hcVar);
                p59.b bVar = p59.b.CF;
                if (objG == bVar) {
                    return bVar;
                }
                if (objG instanceof g25.c3) {
                    c3Var = (g25.c3) objG;
                } else {
                    c3Var = null;
                }
                if (c3Var != null) {
                    h6Var = (h6) c3Var.B;
                }
            }
        }
        h6 h6Var3 = this.P;
        if (h6Var3 != null) {
            return h6Var3;
        }
        if (h6Var == null) {
            h6Var = new h6();
        }
        this.P = h6Var;
        return h6Var;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0125 A[PHI: r3 r4 r5 r6 r7 r13
      0x0125: PHI (r3v8 java.lang.String) = (r3v2 java.lang.String), (r3v2 java.lang.String), (r3v9 java.lang.String) binds: [B:34:0x00ee, B:43:0x010b, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x0125: PHI (r4v13 k3.bd) = (r4v7 k3.bd), (r4v7 k3.bd), (r4v15 k3.bd) binds: [B:34:0x00ee, B:43:0x010b, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x0125: PHI (r5v7 java.lang.String) = (r5v2 java.lang.String), (r5v2 java.lang.String), (r5v8 java.lang.String) binds: [B:34:0x00ee, B:43:0x010b, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x0125: PHI (r6v3 d37.h6) = (r6v1 d37.h6), (r6v1 d37.h6), (r6v4 d37.h6) binds: [B:34:0x00ee, B:43:0x010b, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x0125: PHI (r7v1 int) = (r7v0 int), (r7v0 int), (r7v2 int) binds: [B:34:0x00ee, B:43:0x010b, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x0125: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v3 boolean) binds: [B:34:0x00ee, B:43:0x010b, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:52:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0143  */
    /* JADX WARN: Code duplicated, block: B:56:0x014d  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0121, code lost:
    
        if (r4 != r9) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(boolean r13, d37.hh r14) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.hk.F(boolean, d37.hh):java.lang.Object");
    }

    public final int G(boolean z) {
        g62.c cVar = this.F;
        return ((int) ((((cVar.D() / 60000) + ((long) cVar.C())) / 60) % 24)) + (z ? 24 : 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        if (r3 == r4) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(boolean r7, d37.hj r8) {
        /*
            r6 = this;
            java.lang.Object r3 = r8.CH
            p51.j.F(r3)
            byte r0 = r8.CJ
            p59.b r4 = p59.b.CF
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L12
            if (r0 != r1) goto L74
            boolean r7 = r8.CG
            goto L21
        L12:
            r8.CG = r7
            r8.CJ = r1
            d37.hh r0 = new d37.hh
            r0.<init>(r6, r8, r2)
            java.lang.Object r3 = r6.F(r7, r0)
            if (r3 == r4) goto L73
        L21:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r5 = r3.booleanValue()
            d37.h8 r3 = r6.Q
            if (r3 == 0) goto L43
            boolean r0 = r3.F()
            if (r0 == r7) goto L37
            boolean r0 = r3.D()
            if (r0 == 0) goto L38
        L37:
            r3 = 0
        L38:
            if (r3 == 0) goto L43
            h43.bv r0 = r3.C()
            if (r0 == 0) goto L43
            r0.S()
        L43:
            if (r5 == 0) goto L85
            d37.n r0 = r6.B
            boolean r0 = r0.C()
            if (r0 == 0) goto L85
            d37.h8 r0 = r6.Q
            if (r0 == 0) goto L5d
            h43.bv r0 = r0.C()
            if (r0 == 0) goto L5d
            boolean r0 = r0.B3()
            if (r0 == r1) goto L85
        L5d:
            r8.CG = r7
            r0 = 2
            r8.CJ = r0
            j59.bf r0 = r6.H
            j59.m r0 = (j59.m) r0
            j49.g6 r1 = new j49.g6
            r3 = 12
            r1.<init>(r0, r8, r3)
            java.lang.Object r3 = r0.B(r1)
            if (r3 != r4) goto L74
        L73:
            return r4
        L74:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto L85
            g33.n r6 = r6.D
            boolean r0 = r6.D()
            if (r0 != 0) goto L85
            r2 = 1
        L85:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.hk.H(boolean, d37.hj):java.lang.Object");
    }
}
