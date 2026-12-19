package f92;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class d4 extends g51.f implements p69.g {
    public d6 CH;
    public byte CJ;
    public final /* synthetic */ d6 CK;
    public final /* synthetic */ List CL;
    public final /* synthetic */ f72.n CM;
    public final /* synthetic */ g5 CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(d6 d6Var, List list, f72.n nVar, g5 g5Var) {
        super(1, null);
        this.CK = d6Var;
        this.CL = list;
        this.CM = nVar;
        this.CN = g5Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043 A[Catch: Retryable -> 0x0063, PHI: r1
      0x0043: PHI (r1v5 f92.d6) = (r1v1 f92.d6), (r1v6 f92.d6) binds: [B:12:0x0022, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Retryable -> 0x0063, blocks: (B:5:0x0009, B:22:0x0060, B:8:0x000f, B:16:0x003f, B:18:0x0043, B:19:0x0045, B:11:0x0016, B:13:0x0024), top: B:30:0x0005 }] */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r7 == r0) goto L21;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            p59.b r0 = p59.b.CF
            byte r1 = r6.CJ
            r2 = 1
            if (r1 == 0) goto L13
            if (r1 == r2) goto Ld
            p51.j.F(r7)     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            goto L60
        Ld:
            f92.d6 r1 = r6.CH
            p51.j.F(r7)     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            goto L3f
        L13:
            p51.j.F(r7)
            f92.d6 r1 = r6.CK     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            java.lang.Object r7 = r1.CF     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            f92.cj r7 = (f92.cj) r7     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            k26.g r7 = r7.D     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            java.lang.String r7 = k26.h.B1(r7)     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            if (r7 == 0) goto L43
            f92.d6 r3 = r6.CK     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            java.util.List r4 = r6.CL     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            java.lang.Object r3 = r3.CF     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            f92.cj r3 = (f92.cj) r3     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            f62.h3 r3 = r3.H     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            r6.CH = r1     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            r6.CJ = r2     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            d54.z1 r2 = new d54.z1     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            r5 = 6
            r2.<init>(r6, r5)     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            java.lang.Object r7 = f74.v.B(r3, r7, r4, r2)     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            if (r7 != r0) goto L3f
            goto L5f
        L3f:
            java.util.List r7 = (java.util.List) r7     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            if (r7 != 0) goto L45
        L43:
            java.util.List r7 = r6.CL     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
        L45:
            r1.CM = r7     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            f72.n r7 = r6.CM     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            f92.g5 r1 = r6.CN     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            f92.d6 r2 = r6.CK     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            java.util.List r2 = r2.CM     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            f92.g5 r1 = f92.m.Q(r1, r2)     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            r2 = 0
            r6.CH = r2     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            r2 = 2
            r6.CJ = r2     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            java.lang.Object r7 = r7.invoke(r1, r6)     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            if (r7 != r0) goto L60
        L5f:
            return r0
        L60:
            f92.bs r7 = (f92.bs) r7     // Catch: com.anthropic.claude.bardhub.BardError.Retryable -> L63
            return r7
        L63:
            r6 = move-exception
            java.lang.Throwable r7 = r6.getCause()
            boolean r7 = r7 instanceof d85.w
            if (r7 == 0) goto L71
            f92.bs r6 = f92.gh.B(r6)
            return r6
        L71:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.d4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
