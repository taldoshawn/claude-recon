package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class jj extends g51.f implements p69.g {
    public byte CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ k0 CK;
    public final /* synthetic */ boolean CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj(k0 k0Var, boolean z, boolean z8) {
        super(1, null);
        this.CJ = z;
        this.CK = k0Var;
        this.CL = z8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        if (r2.B14(r4.CL, new e32.jl(r2, r4, (byte) 0)) == r3) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
    
        if (r2.B15(new e32.hz(r2, r4, (byte) 3)) == r3) goto L11;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            p51.j.F(r5)
            byte r0 = r4.CH
            if (r0 != 0) goto L31
            p59.b r3 = p59.b.CF
            boolean r0 = r4.CJ
            e32.k0 r2 = r4.CK
            if (r0 == 0) goto L1f
            r0 = 1
            r4.CH = r0
            e32.hz r0 = new e32.hz
            r1 = 3
            r0.<init>(r2, r4, r1)
            java.lang.Object r0 = r2.B15(r0)
            if (r0 != r3) goto L31
            goto L30
        L1f:
            r0 = 2
            r4.CH = r0
            e32.jl r0 = new e32.jl
            r1 = 0
            r0.<init>(r2, r4, r1)
            boolean r4 = r4.CL
            java.lang.Object r0 = r2.B14(r4, r0)
            if (r0 != r3) goto L31
        L30:
            return r3
        L31:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.jj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
