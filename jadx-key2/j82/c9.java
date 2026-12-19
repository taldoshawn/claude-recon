package j82;

import d09.p7;
import d09.s9;
import d09.sc;
import d38.gn;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class c9 {
    public final String B;
    public final b10.l C;
    public final p80.t D;
    public int F;
    public boolean G;
    public long H;
    public boolean J;
    public final /* synthetic */ cj K;

    public c9(cj cjVar, String str, b10.l lVar, p80.t tVar) {
        this.K = cjVar;
        this.B = str;
        this.C = lVar;
        this.D = tVar;
        this.F = 2;
        this.G = true;
        this.H = tVar.B();
    }

    public final p80.t B() {
        return this.D.D7(this.H);
    }

    public final b10.l C() {
        return this.C;
    }

    public final boolean D() {
        return this.J;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x0110 A[PHI: r2 r5 r6 r8 r9
      0x0110: PHI (r2v0 long) = (r2v4 long), (r2v15 long) binds: [B:62:0x010e, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r5v1 java.lang.Object) = (r5v9 java.lang.Object), (r5v0 java.lang.Object) binds: [B:62:0x010e, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r6v1 long) = (r6v2 long), (r6v6 long) binds: [B:62:0x010e, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r8v0 j82.cs) = (r8v2 j82.cs), (r8v5 j82.cs) binds: [B:62:0x010e, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r9v0 int) = (r9v2 int), (r9v4 int) binds: [B:62:0x010e, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0119  */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e3, code lost:
    
        if (p80.j.J(p80.j.B1(r11.B(), r14.H), p80.j.B2(r2, j82.cj.Z)) > 0) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012f, code lost:
    
        if (r5 == r10) goto L68;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x012f -> B:69:0x0132). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(j82.c7 r15) {
        /*
            Method dump skipped, instruction units count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.c9.F(j82.c7):java.lang.Object");
    }

    public final Object G(p58.f fVar) {
        return F(new c7(this, fVar));
    }

    public final Object H(boolean z, c8 c8Var) {
        Object objQ = c8Var.CG;
        p51.j.F(objQ);
        if (!c8Var.CJ) {
            String str = (String) this.C.CH;
            c8Var.CJ = true;
            Set set = cj.B3;
            cj cjVar = this.K;
            cjVar.getClass();
            objQ = cjVar.Q(this.B, str, this.D, z, null, new gn(cjVar, c8Var, (byte) 9));
            p59.b bVar = p59.b.CF;
            if (objQ == bVar) {
                return bVar;
            }
        }
        g9 g9Var = (g9) objQ;
        sc scVar = g9Var != null ? g9Var.B : null;
        if (scVar instanceof s9) {
            return (s9) scVar;
        }
        return null;
    }

    public final Object J(c8 c8Var) {
        Object objH = c8Var.CG;
        p51.j.F(objH);
        if (!c8Var.CJ) {
            c8Var.CJ = true;
            objH = H(false, new c8(this, c8Var, (byte) 0));
            p59.b bVar = p59.b.CF;
            if (objH == bVar) {
                return bVar;
            }
        }
        s9 s9Var = (s9) objH;
        boolean z = false;
        if (s9Var != null) {
            p7 p7Var = s9Var.JX;
            Set set = cj.B3;
            this.K.getClass();
            if (cj.H(p7Var)) {
                z = true;
            }
        }
        this.J = z;
        boolean z8 = false;
        if (s9Var != null && s9Var.P8()) {
            z8 = true;
        }
        return Boolean.valueOf(z8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
    
        if (r3 == r6) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(h95.c3 r11) {
        /*
            r10 = this;
            java.lang.Object r3 = r11.CG
            p51.j.F(r3)
            byte r0 = r11.CH
            p59.b r6 = p59.b.CF
            r9 = 1
            if (r0 == 0) goto Lf
            if (r0 == r9) goto L36
            goto L4d
        Lf:
            long r2 = j82.cj.X
            p80.t r1 = r10.D
            long r4 = r1.B()
            long r7 = r10.H
            long r4 = p80.j.B1(r4, r7)
            long r2 = p80.j.B1(r2, r4)
            r11.CH = r9
            j82.cj r0 = r10.K
            r0.getClass()
            i97.k2 r5 = new i97.k2
            r4 = 29
            r5.<init>(r0, r11, r4)
            r4 = 0
            java.lang.Object r3 = r0.B0(r1, r2, r4, r5)
            if (r3 == r6) goto L4c
        L36:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto L5b
            r0 = 2
            r11.CH = r0
            j82.c8 r0 = new j82.c8
            r0.<init>(r10, r11, r9)
            java.lang.Object r3 = r10.J(r0)
            if (r3 != r6) goto L4d
        L4c:
            return r6
        L4d:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto L5b
            r0 = 0
            r10.G = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L5b:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.c9.K(h95.c3):java.lang.Object");
    }

    public final Object L(p58.f fVar) {
        return K(new h95.c3(this, fVar, (byte) 29));
    }

    public /* synthetic */ c9(cj cjVar, String str, b10.l lVar, p80.t tVar, int i) {
        this(cjVar, str, lVar, tVar);
    }
}
