package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class jh extends g51.l implements p69.g {
    public byte CF;
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ String CJ;
    public final /* synthetic */ e37.j CK;
    public final /* synthetic */ long CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh(k0 k0Var, String str, String str2, e37.j jVar, long j, p58.f fVar) {
        super(1, fVar);
        this.CG = k0Var;
        this.CH = str;
        this.CJ = str2;
        this.CK = jVar;
        this.CL = j;
    }

    @Override // p60.b
    public final p58.f create(p58.f fVar) {
        return new jh(this.CG, this.CH, this.CJ, this.CK, this.CL, fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        if (e32.k0.B53(r13.CG, r13.CK, r13.CJ, false, null, null, r13.CL, r13, 60) == r3) goto L12;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            p51.j.F(r14)
            byte r0 = r13.CF
            p59.b r3 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto Ld
            if (r0 == r1) goto L25
            goto L44
        Ld:
            r13.CF = r1
            e32.k0 r0 = r13.CG
            r0.getClass()
            d98.dq3 r1 = new d98.dq3
            r2 = 12
            r1.<init>(r0, r13, r2)
            java.lang.String r2 = r13.CH
            java.lang.String r4 = r13.CJ
            java.lang.Object r14 = r0.B63(r2, r4, r1)
            if (r14 == r3) goto L43
        L25:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r0 = r14.booleanValue()
            if (r0 == 0) goto L44
            r0 = 2
            r13.CF = r0
            e32.k0 r5 = r13.CG
            e37.j r6 = r13.CK
            java.lang.String r7 = r13.CJ
            long r11 = r13.CL
            r8 = 0
            r9 = 0
            r10 = 0
            r14 = 60
            java.lang.Object r0 = e32.k0.B53(r5, r6, r7, r8, r9, r10, r11, r13, r14)
            if (r0 != r3) goto L44
        L43:
            return r3
        L44:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.jh.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
