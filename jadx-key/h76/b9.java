package h76;

import f33.d3;
import h34.mb;
import h75.fl;
import p90.cx;
import p93.d1;

/* JADX INFO: loaded from: classes2.dex */
public final class b9 {
    public final d57.b3 B;
    public final h52.x C;
    public final g62.c D;
    public final g21.t F;
    public final bh G;
    public final j H;
    public final c68.b1 J;
    public final p96.f K;
    public final d1 L = p93.v.D(bw.CH);
    public volatile cx M;
    public volatile Long N;
    public volatile bz P;

    public b9(g12.j jVar, d57.b3 b3Var, h52.x xVar, g62.c cVar, g21.t tVar, bh bhVar, j jVar2, c68.b1 b1Var) {
        this.B = b3Var;
        this.C = xVar;
        this.D = cVar;
        this.F = tVar;
        this.G = bhVar;
        this.H = jVar2;
        this.J = b1Var;
        this.K = p90.b9.D(jVar.C());
    }

    public final Object B(String str, h43.bh bhVar) {
        Object objC = bhVar.CG;
        p51.j.F(objC);
        if (!bhVar.CH) {
            p66.b bVar = p66.c.H;
            byte[] bArrBT = p79.b5.BT(str);
            String strC = bVar.C(bArrBT, 0, bArrBT.length);
            h52.s sVar = h52.s.CJ;
            h75.bt btVar = new h75.bt((byte) 11);
            bhVar.CH = true;
            h52.b bVar2 = (h52.b) this.C;
            objC = bVar2.C(sVar.CF, btVar, new d52.w(strC, (byte) 2), new mb(bVar2, bhVar, (byte) 4));
            p59.b bVar3 = p59.b.CF;
            if (objC == bVar3) {
                return bVar3;
            }
        }
        return bg.B((h52.q) objC);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0260  */
    /* JADX WARN: Code duplicated, block: B:106:0x026d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0279  */
    /* JADX WARN: Code duplicated, block: B:112:0x027c  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:38:0x0185 A[PHI: r2 r3 r4 r5 r6 r9 r10 r12 r14 r26 r29
      0x0185: PHI (r2v13 java.lang.Object) = (r2v12 java.lang.Object), (r2v0 java.lang.Object) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r3v8 h76.c0) = (r3v7 h76.c0), (r3v20 h76.c0) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r4v5 h76.bl) = (r4v4 h76.bl), (r4v14 h76.bl) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r5v3 boolean) = (r5v2 boolean), (r5v6 boolean) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r6v3 long) = (r6v2 long), (r6v7 long) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r9v3 java.lang.String) = (r9v2 java.lang.String), (r9v11 java.lang.String) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r10v4 long) = (r10v3 long), (r10v8 long) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r12v5 long) = (r12v4 long), (r12v9 long) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r14v4 long) = (r14v3 long), (r14v7 long) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r26v1 long) = (r26v0 long), (r26v2 long) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r29v2 h76.b7) = (r29v1 h76.b7), (r29v5 h76.b7) binds: [B:37:0x0183, B:11:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0189  */
    /* JADX WARN: Code duplicated, block: B:42:0x018d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0197  */
    /* JADX WARN: Code duplicated, block: B:47:0x019d  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:61:0x01cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:63:0x01db  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:76:0x020f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0215  */
    /* JADX WARN: Code duplicated, block: B:80:0x0219  */
    /* JADX WARN: Code duplicated, block: B:83:0x0221  */
    /* JADX WARN: Code duplicated, block: B:86:0x0229  */
    /* JADX WARN: Code duplicated, block: B:91:0x0236  */
    /* JADX WARN: Code duplicated, block: B:96:0x0243  */
    /* JADX WARN: Code duplicated, block: B:98:0x0249  */
    /* JADX WARN: Code duplicated, block: B:99:0x025d  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02bf, code lost:
    
        if (r2 == r25) goto L114;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(java.lang.String r31, p80.j r32, boolean r33, p69.g r34, h76.b8 r35) {
        /*
            Method dump skipped, instruction units count: 733
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h76.b9.C(java.lang.String, p80.j, boolean, p69.g, h76.b8):java.lang.Object");
    }

    public final Object D(String str, long j, p58.f fVar) {
        p80.h hVar = p80.j.CG;
        long jG = j - this.D.G();
        if (jG < 0) {
            jG = 0;
        }
        return p90.b9.C2(p80.l.X(jG, p80.m.MILLISECONDS), new h50.b7((Object) this, (Object) str, (byte) 12), fVar);
    }

    public final void F(String str) {
        if (((c0) this.L.getValue()).RK(str)) {
            return;
        }
        K(str, bl.CG, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    public final h52.n G(bz bzVar, boolean z) {
        boolean z8;
        h52.q qVarB39 = bzVar.B39();
        h52.n nVar = qVarB39 instanceof h52.n ? (h52.n) qVarB39 : null;
        if (nVar == null) {
            return null;
        }
        if (z) {
            z8 = bb.H(nVar.B39());
        }
        if (!bb.G(bzVar.C2())) {
            return null;
        }
        if (!nVar.B39().F() && !z8) {
            return null;
        }
        if (z8) {
            fl.C.getClass();
            if (!g21.p.C(this.F, fl.BB())) {
                return null;
            }
        }
        return nVar;
    }

    public final boolean H(String str) {
        h52.m mVarB39;
        Object value = this.L.getValue();
        bz bzVar = value instanceof bz ? (bz) value : null;
        if (bzVar != null) {
            h52.q qVarB39 = bzVar.B39();
            h52.n nVar = !(qVarB39 instanceof h52.n) ? null : (h52.n) qVarB39;
            if (nVar != null && (mVarB39 = nVar.B39()) != null && bzVar.RK(str) && G(bzVar, false) == null) {
                if (!mVarB39.B() && this.P != bzVar) {
                    return true;
                }
                g21.t tVar = this.F;
                fl.C.getClass();
                if (!g21.p.C(tVar, fl.B9())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void J(String str, String str2) {
        d1 d1Var = this.L;
        Object value = d1Var.getValue();
        bz bzVar = value instanceof bz ? (bz) value : null;
        if (bzVar != null && bzVar.RK(str) && p70.q.H(bzVar.B39(), new h52.p(str2))) {
            d1Var.P(bzVar, bz.B38(bzVar));
        }
    }

    public final boolean K(String str, bl blVar, c0 c0Var) {
        boolean zP;
        if (!this.B.D) {
            g31.j jVar = g31.j.CG;
            c48.m mVar = g31.l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "Claude", "Skipping integrity token request: AppBuildConfig.requestsPlayIntegrity is false.");
            }
            bz bzVar = new bz(str, new h52.n(h52.m.UNSUPPORTED_BUILD), blVar, null);
            d1 d1Var = this.L;
            if (c0Var != null) {
                return d1Var.P(c0Var, bzVar);
            }
            d1Var.R(null, bzVar);
            return true;
        }
        long jG = this.D.G();
        long jB = this.D.B();
        Boolean bool = (Boolean) ((g) this.H).D.K0.getValue();
        bool.getClass();
        bx bxVar = new bx(str, blVar, jG, jB, bool, p90.b9.M(this.K, null, 0, new d3(this, (byte) 14), 3));
        d1 d1Var2 = this.L;
        if (c0Var != null) {
            zP = d1Var2.P(c0Var, bxVar);
        } else {
            d1Var2.R(null, bxVar);
            zP = true;
        }
        if (!zP) {
            return false;
        }
        this.G.C();
        cx cxVar = this.M;
        if (cxVar != null) {
            cxVar.J(null);
        }
        this.M = p90.b9.BF(this.K, null, 0, new h29.l(this, str, bxVar, blVar, (byte) 5), 3);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x009a, code lost:
    
        if (r3 != r6) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c0, code lost:
    
        if (r3 == r6) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c2, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(java.lang.String r11, h76.c0 r12, long r13, boolean r15, d38.g1 r16) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h76.b9.L(java.lang.String, h76.c0, long, boolean, d38.g1):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r4 == r5) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(java.lang.String r9, h76.c0 r10, h76.b7 r11, p69.g r12, f66.b r13) {
        /*
            r8 = this;
            java.lang.Object r4 = r13.CG
            p51.j.F(r4)
            byte r6 = r13.CH
            p59.b r5 = p59.b.CF
            r1 = 1
            r2 = 0
            if (r6 == 0) goto L1c
            java.lang.Object r3 = r13.CL
            h76.bx r3 = (h76.bx) r3
            java.lang.Object r11 = r13.CK
            h76.b7 r11 = (h76.b7) r11
            if (r6 != r1) goto L72
            java.lang.Object r9 = r13.CJ
            java.lang.String r9 = (java.lang.String) r9
            goto L4b
        L1c:
            if (r11 == 0) goto L22
            h76.c0 r10 = r11.B()
        L22:
            p93.d1 r0 = r8.L
            java.lang.Object r3 = r0.getValue()
            boolean r0 = r3 instanceof h76.bx
            if (r0 == 0) goto L2f
            h76.bx r3 = (h76.bx) r3
            goto L30
        L2f:
            r3 = 0
        L30:
            if (r3 == 0) goto L94
            if (r10 != 0) goto L3a
            boolean r0 = r3.RK(r9)
            if (r0 != 0) goto L3b
        L3a:
            r3 = 0
        L3b:
            if (r3 == 0) goto L94
            r13.CJ = r9
            r13.CK = r11
            r13.CL = r3
            r13.CH = r1
            java.lang.Object r4 = r12.invoke(r13)
            if (r4 == r5) goto L71
        L4b:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r0 = r4.booleanValue()
            if (r0 == 0) goto L94
            g62.c r0 = r8.D
            long r0 = r0.G()
            long r6 = h76.bb.B()
            long r6 = p80.j.P(r6)
            long r0 = r0 + r6
            r13.CJ = r2
            r13.CK = r11
            r13.CL = r3
            r2 = 2
            r13.CH = r2
            java.lang.Object r4 = r8.D(r9, r0, r13)
            if (r4 != r5) goto L72
        L71:
            return r5
        L72:
            h76.c0 r4 = (h76.c0) r4
            h76.b7 r5 = new h76.b7
            h76.bl r6 = r3.C2()
            r3 = 0
            if (r11 == 0) goto L81
            boolean r3 = r11.F()
        L81:
            if (r11 == 0) goto L89
            h52.n r0 = r11.C()
            if (r0 != 0) goto L90
        L89:
            h52.n r0 = new h52.n
            h52.m r1 = h52.m.TIMEOUT
            r0.<init>(r1)
        L90:
            r5.<init>(r4, r6, r3, r0)
            return r5
        L94:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: h76.b9.M(java.lang.String, h76.c0, h76.b7, p69.g, f66.b):java.lang.Object");
    }
}
