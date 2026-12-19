package j10;

import j18.c67;
import j18.c72;
import j18.c74;
import j18.rf;
import j18.vs;

/* JADX INFO: loaded from: classes2.dex */
public final class lr implements lm {
    public final i22.k B;
    public final j11.c7 C;
    public final q14.c D;
    public final g12.j F;
    public final g73.b G;
    public final g62.c H;

    public lr(i22.k kVar, j11.c7 c7Var, q14.c cVar, g12.j jVar, g73.b bVar, g62.c cVar2) {
        this.B = kVar;
        this.C = c7Var;
        this.D = cVar;
        this.F = jVar;
        this.G = bVar;
        this.H = cVar2;
    }

    public final Object B(String str, ln lnVar) {
        Object objC = lnVar.CG;
        p51.j.F(objC);
        if (!lnVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions/{sessionId}/share");
            mVar.P = true;
            mVar.N("sessionId", j77.z.C1(str));
            i22.n nVarC = mVar.C();
            g51.n nVarBQ = i94.c2.BQ();
            lnVar.CJ = true;
            objC = this.B.C(nVarC, nVarBQ, lnVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        return new d27.f(fVar.CF, ((vs) fVar.CG).B38());
    }

    @Override // j10.lm
    public final Object BC(String str, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions/{sessionId}/share/secret-scan");
        mVar.N("sessionId", j77.z.C1(str));
        return this.B.C(mVar.C(), i93.b5.C8(), fVar);
    }

    @Override // j10.lm
    public final Object BZ(String str, boolean z, e36.ch chVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/share");
        mVar.P = true;
        mVar.N("sessionId", j77.z.C1(str));
        if (z) {
            mVar.K(new rf(), i94.c2.BP());
        }
        return this.B.C(mVar.C(), i94.ch.C0(), chVar);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x014f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0153  */
    /* JADX WARN: Code duplicated, block: B:34:0x0156  */
    /* JADX WARN: Code duplicated, block: B:39:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x01b5 A[PHI: r1 r3 r7 r10 r11 r12 r13 r16 r17
      0x01b5: PHI (r1v3 p70.b5) = (r1v4 p70.b5), (r1v5 p70.b5), (r1v5 p70.b5), (r1v6 p70.b5) binds: [B:33:0x0153, B:24:0x0113, B:26:0x0119, B:37:0x01aa] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r3v3 java.util.List) = (r3v4 java.util.List), (r3v5 java.util.List), (r3v5 java.util.List), (r3v6 java.util.List) binds: [B:33:0x0153, B:24:0x0113, B:26:0x0119, B:37:0x01aa] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r7v2 p70.b7) = (r7v4 p70.b7), (r7v5 p70.b7), (r7v5 p70.b7), (r7v6 p70.b7) binds: [B:33:0x0153, B:24:0x0113, B:26:0x0119, B:37:0x01aa] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r10v2 j18.d61) = (r10v3 j18.d61), (r10v4 j18.d61), (r10v4 j18.d61), (r10v5 j18.d61) binds: [B:33:0x0153, B:24:0x0113, B:26:0x0119, B:37:0x01aa] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r11v2 java.lang.String) = (r11v3 java.lang.String), (r11v4 java.lang.String), (r11v4 java.lang.String), (r11v5 java.lang.String) binds: [B:33:0x0153, B:24:0x0113, B:26:0x0119, B:37:0x01aa] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r12v2 j18.d59) = (r12v3 j18.d59), (r12v4 j18.d59), (r12v4 j18.d59), (r12v5 j18.d59) binds: [B:33:0x0153, B:24:0x0113, B:26:0x0119, B:37:0x01aa] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r13v2 int) = (r13v3 int), (r13v4 int), (r13v4 int), (r13v5 int) binds: [B:33:0x0153, B:24:0x0113, B:26:0x0119, B:37:0x01aa] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r16v1 p70.b7) = (r16v2 p70.b7), (r16v3 p70.b7), (r16v3 p70.b7), (r16v4 p70.b7) binds: [B:33:0x0153, B:24:0x0113, B:26:0x0119, B:37:0x01aa] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r17v1 int) = (r17v2 int), (r17v3 int), (r17v3 int), (r17v4 int) binds: [B:33:0x0153, B:24:0x0113, B:26:0x0119, B:37:0x01aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00fc, code lost:
    
        if (p90.b9.BX(r0.getDefault(), new d48.cm(r1, r2, r3, r22, r7, r6), r24) != r18) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0196, code lost:
    
        if (p90.b9.BX(r0.getDefault(), new d48.cm(r1, r2, r3, r22, r7, r6), r24) != r18) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01ea, code lost:
    
        if (r9 == r18) goto L43;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0196 -> B:36:0x0198). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(p69.j r23, j10.lp r24) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.lr.C(p69.j, j10.lp):java.lang.Object");
    }

    public final Object D(String str, ln lnVar) {
        Object objC = lnVar.CG;
        p51.j.F(objC);
        if (!lnVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CK, "v1/code/sessions/{sessionId}/share");
            mVar.N("sessionId", j77.z.C1(str));
            i22.n nVarC = mVar.C();
            q09.d dVarC = q10.b.C(i90.l.BF());
            lnVar.CJ = true;
            objC = this.B.C(nVarC, dVarC, lnVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        c74 c74Var = (c74) fVar.CG;
        if (c74Var == null) {
            c74Var = new c74();
        }
        return new d27.f(i, c74Var);
    }

    @Override // j10.lm
    public final Object DH(String str, g51.f fVar) {
        return B(str, new ln(this, fVar, (byte) 0));
    }

    @Override // j10.lm
    public final Object F0(k32.c3 c3Var, f31.f4 f4Var) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions:resolve");
        mVar.P = true;
        mVar.K(new c67(c3Var.B()), i90.h.BN());
        return this.B.C(mVar.C(), c72.B, f4Var);
    }

    @Override // j10.lm
    public final Object F1(k32.c3 c3Var, boolean z, p58.f fVar) {
        return C(new d72.n((Object) this, z, (Object) c3Var, (byte) 14), new lp(this, fVar));
    }

    @Override // j10.lm
    public final Object F8(String str, boolean z, p58.f fVar) {
        return C(new d72.n((Object) this, z, (Object) str, (byte) 13), new lp(this, fVar));
    }

    @Override // j10.lm
    public final Object FH(String str, g51.f fVar) {
        return D(str, new ln(this, fVar, (byte) 1));
    }
}
