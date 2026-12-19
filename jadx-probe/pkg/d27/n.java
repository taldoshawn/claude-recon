package d27;

import com.anthropic.claude.api.errors.ResponseJsonParseException;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final q B = new q(6, 500L, 0L);

    public static final String B(d dVar) {
        if (dVar instanceof b) {
            return z7.d.R("http_", ((b) dVar).CF);
        }
        String strT = z7.d.T(((c) dVar).B);
        return strT == null ? "exception" : strT;
    }

    public static final Throwable B0(d dVar) {
        c cVar = dVar instanceof c ? (c) dVar : null;
        if (cVar != null) {
            return cVar.B;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        if (r3 == r1) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object B1(int r7, d27.s r8, p69.g r9, java.lang.Long r10, java.lang.Long r11, p74.f r12, p69.j r13, p69.g r14, d27.k r15) {
        /*
            r2 = r11
            java.lang.Object r3 = r15.CH
            p51.j.F(r3)
            byte r0 = r15.CJ
            r4 = 1
            if (r0 == 0) goto L10
            java.lang.Long r2 = r15.CG
            if (r0 != r4) goto L42
            return r3
        L10:
            p59.b r1 = p59.b.CF
            r11 = r12
            if (r2 != 0) goto L29
            r0 = 0
            r15.CG = r0
            r15.CJ = r4
            d27.j r0 = new d27.j
            r0.<init>(r15)
            r12 = r13
            r13 = r14
            r14 = r0
            java.lang.Object r8 = W(r7, r8, r9, r10, r11, r12, r13, r14)
            if (r8 == r1) goto L41
            return r8
        L29:
            long r4 = r2.longValue()
            d27.l r3 = new d27.l
            r6 = r3
            r12 = r13
            r13 = r14
            r14 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
            r15.CG = r2
            r0 = 2
            r15.CJ = r0
            java.lang.Object r3 = p90.b9.C1(r4, r3, r15)
            if (r3 != r1) goto L42
        L41:
            return r1
        L42:
            d27.g r3 = (d27.g) r3
            if (r3 != 0) goto L55
            d27.c r0 = new d27.c
            com.anthropic.claude.api.result.RetryBudgetExceededException r1 = new com.anthropic.claude.api.result.RetryBudgetExceededException
            long r2 = r2.longValue()
            r1.<init>(r2)
            r0.<init>(r1)
            return r0
        L55:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d27.n.B1(int, d27.s, p69.g, java.lang.Long, java.lang.Long, p74.f, p69.j, p69.g, d27.k):java.lang.Object");
    }

    public static Object B2(int i, s sVar, p69.g gVar, Long l, p74.f fVar, p69.j jVar, p69.g gVar2, p58.f fVar2, int i24) {
        if ((i24 & 16) != 0) {
            l = null;
        }
        if ((i24 & 32) != 0) {
            fVar = null;
        }
        if ((i24 & 64) != 0) {
            jVar = new c77.f((byte) 4);
        }
        return B1(i, sVar, gVar, null, l, fVar, jVar, gVar2, new k(fVar2, (byte) 1));
    }

    public static Object B3(g59.m mVar, p69.g gVar, p69.g gVar2, p58.f fVar, int i) {
        p74.d dVar = p74.f.CF;
        if ((i & 4) != 0) {
            gVar = m.CF;
        }
        return B2(2, B, new b61.f(gVar, (byte) 4), null, dVar, new b63.g(mVar, (byte) 2), gVar2, fVar, 24);
    }

    public static final boolean C(d dVar) {
        if (J(dVar)) {
            return true;
        }
        Throwable thB0 = B0(dVar);
        return (thB0 == null || !g59.r.G(thB0) || p52.t.D9(new g59.s[]{g59.s.CF, g59.s.CG}).contains(g59.r.H(thB0))) ? false : true;
    }

    public static final Integer D(d dVar) {
        int iN = d26.g.N(dVar);
        if (iN == -1) {
            o80.k.X();
            return null;
        }
        if (iN != 0) {
            Throwable th = ((c) dVar).B;
            ResponseJsonParseException responseJsonParseException = th instanceof ResponseJsonParseException ? (ResponseJsonParseException) th : null;
            if (responseJsonParseException != null) {
                return responseJsonParseException.CG;
            }
        } else {
            int i = ((b) dVar).CF;
            Integer numValueOf = Integer.valueOf(i);
            if (i != 0) {
                return numValueOf;
            }
        }
        return null;
    }

    public static final long F(d dVar) {
        return ((dVar instanceof c) && g59.q.M(((c) dVar).B)) ? 1100L : 0L;
    }

    public static final String G(d dVar) {
        com.anthropic.claude.api.errors.b bVar;
        b bVar2 = dVar instanceof b ? (b) dVar : null;
        if (bVar2 == null || (bVar = bVar2.CG) == null) {
            return null;
        }
        return bVar.B7();
    }

    public static final boolean H(d dVar) {
        return (dVar instanceof b) && ((b) dVar).CG.B9(c98.d.MUST_UPGRADE);
    }

    public static final boolean J(d dVar) {
        return (dVar instanceof c) && g59.q.H(((c) dVar).B);
    }

    public static final boolean K(d dVar) {
        return (dVar instanceof b) && p70.q.H(((b) dVar).CG.D(), "free_user_project_limit");
    }

    public static final boolean L(d dVar) {
        return (dVar instanceof b) && ((b) dVar).CF == 404;
    }

    public static final boolean M(d dVar) {
        return V(dVar, "project_not_found") || V(dVar, null);
    }

    public static final boolean N(d dVar) {
        if (!(dVar instanceof b)) {
            return false;
        }
        b bVar = (b) dVar;
        return bVar.CF == 403 && p70.q.H(bVar.CG.D(), "project_permission_denied");
    }

    public static final boolean P(d dVar) {
        if (!(dVar instanceof b)) {
            return false;
        }
        b bVar = (b) dVar;
        return bVar.CF == 403 && p70.q.H(bVar.CG.D(), "projects_disabled");
    }

    public static final boolean Q(d dVar) {
        return (dVar instanceof c) && g59.q.N(((c) dVar).B);
    }

    public static final boolean R(d dVar, p69.g gVar) {
        int iN = d26.g.N(dVar);
        if (iN == -1) {
            o80.k.X();
            return false;
        }
        if (iN != 0) {
            return ((Boolean) gVar.invoke(((c) dVar).B)).booleanValue();
        }
        int i = ((b) dVar).CF;
        return i == 408 || i >= 500;
    }

    public static final boolean S(d dVar) {
        return (dVar instanceof b) && L(dVar) && p70.q.H(((b) dVar).CG.B1(), "not_found_error");
    }

    public static final boolean T(d dVar, String str) {
        return (dVar instanceof b) && S(dVar) && p70.q.H(((b) dVar).CG.X(), str);
    }

    public static final boolean V(d dVar, String str) {
        if (!(dVar instanceof b) || !S(dVar)) {
            return false;
        }
        com.anthropic.claude.api.errors.b bVar = ((b) dVar).CG;
        return p70.q.H(bVar.D(), str) && p70.q.H(bVar.F(), "user_facing");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x009f  */
    /* JADX WARN: Code duplicated, block: B:16:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:18:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x0120 A[PHI: r3 r4 r5 r6 r7 r9 r10 r11 r12 r13 r14 r15 r16
      0x0120: PHI (r3v2 p70.b7) = (r3v3 p70.b7), (r3v7 p70.b7) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r4v2 p69.g) = (r4v3 p69.g), (r4v6 p69.g) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r5v3 d27.d) = (r5v6 d27.d), (r5v11 d27.d) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r6v3 int) = (r6v4 int), (r6v8 int) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r7v0 long) = (r7v4 long), (r7v8 long) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r9v0 int) = (r9v5 int), (r9v7 int) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r10v0 int) = (r10v3 int), (r10v4 int) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r11v2 int) = (r11v3 int), (r11v6 int) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r12v2 d27.s) = (r12v3 d27.s), (r12v6 d27.s) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r13v2 p69.g) = (r13v3 p69.g), (r13v6 p69.g) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r14v2 java.lang.Long) = (r14v3 java.lang.Long), (r14v6 java.lang.Long) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r15v2 p74.f) = (r15v3 p74.f), (r15v6 p74.f) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r16v2 p69.j) = (r16v3 p69.j), (r16v8 p69.j) binds: [B:37:0x011e, B:8:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x0164  */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0098, code lost:
    
        if (r5 != r17) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x015a, code lost:
    
        if (r5 == r17) goto L40;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:14:0x009f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x00ac, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x015a -> B:41:0x015d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object W(int r11, d27.s r12, p69.g r13, java.lang.Long r14, p74.f r15, p69.j r16, p69.g r17, d27.j r18) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d27.n.W(int, d27.s, p69.g, java.lang.Long, p74.f, p69.j, p69.g, d27.j):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r3 != r4) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        return (d27.g) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r3 == r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        r3 = (d27.g) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if (r3 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        return new d27.c(new com.anthropic.claude.api.result.RetryAttemptTimeoutException(r5.longValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        if (r0 != 1) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object X(java.lang.Long r5, p69.g r6, d27.k r7) {
        /*
            java.lang.Object r3 = r7.CH
            p51.j.F(r3)
            byte r0 = r7.CJ
            r1 = 1
            if (r0 == 0) goto Lf
            java.lang.Long r5 = r7.CG
            if (r0 == r1) goto L1e
            goto L36
        Lf:
            p59.b r4 = p59.b.CF
            if (r5 != 0) goto L21
            r0 = 0
            r7.CG = r0
            r7.CJ = r1
            java.lang.Object r3 = r6.invoke(r7)
            if (r3 == r4) goto L35
        L1e:
            d27.g r3 = (d27.g) r3
            return r3
        L21:
            long r0 = r5.longValue()
            c86.s r2 = new c86.s
            r3 = 2
            r2.<init>(r6, r3)
            r7.CG = r5
            r7.CJ = r3
            java.lang.Object r3 = p90.b9.C1(r0, r2, r7)
            if (r3 != r4) goto L36
        L35:
            return r4
        L36:
            d27.g r3 = (d27.g) r3
            if (r3 != 0) goto L49
            d27.c r0 = new d27.c
            com.anthropic.claude.api.result.RetryAttemptTimeoutException r1 = new com.anthropic.claude.api.result.RetryAttemptTimeoutException
            long r2 = r5.longValue()
            r1.<init>(r2)
            r0.<init>(r1)
            return r0
        L49:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d27.n.X(java.lang.Long, p69.g, d27.k):java.lang.Object");
    }

    public static final Object Z(g gVar) {
        if (gVar instanceof f) {
            return ((f) gVar).CG;
        }
        return null;
    }
}
