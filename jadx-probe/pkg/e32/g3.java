package e32;

/* JADX INFO: loaded from: classes.dex */
public final class g3 extends g51.l implements p69.j {
    public int CF;
    public int CG;
    public byte CH;
    public final /* synthetic */ k0 CJ;
    public final /* synthetic */ h9.c6 CK;
    public final /* synthetic */ p69.b CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(k0 k0Var, h9.c6 c6Var, p69.b bVar, p58.f fVar) {
        super(2, fVar);
        this.CJ = k0Var;
        this.CK = c6Var;
        this.CL = bVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new g3(this.CJ, this.CK, this.CL, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006d, code lost:
    
        if (h9.j.B7(getContext()).BT(r6, r8) == r9) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006f, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        if (p93.v.B7(r0, r1, r8) != r9) goto L8;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006d -> B:19:0x0070). Please report as a decompilation issue!!! */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            p51.j.F(r9)
            byte r0 = r8.CH
            h9.c6 r5 = r8.CK
            e32.k0 r3 = r8.CJ
            p59.b r9 = p59.b.CF
            r2 = 1
            r7 = 2
            if (r0 == 0) goto L16
            if (r0 == r2) goto L32
            int r3 = r8.CG
            int r4 = r8.CF
            goto L70
        L16:
            e19.s r0 = new e19.s
            p69.b r1 = r8.CL
            r4 = 4
            r0.<init>(r3, r1, r4)
            d54.d1 r0 = g10.b.F(r0)
            d98.bk3 r1 = new d98.bk3
            r4 = 8
            r6 = 0
            r1.<init>(r4, r7, r6)
            r8.CH = r2
            java.lang.Object r0 = p93.v.B7(r0, r1, r8)
            if (r0 == r9) goto L6f
        L32:
            boolean r0 = r3.TW()
            if (r0 != 0) goto L72
            boolean r0 = r3.SW()
            if (r0 == 0) goto L72
            boolean r0 = r3.T5()
            if (r0 != 0) goto L72
            java.lang.Object r0 = r5.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.getClass()
            h9.cj r1 = r3.LB
            r1.setValue(r0)
            r3 = 0
            r4 = 2
        L54:
            if (r3 >= r4) goto L72
            e32.fq r6 = new e32.fq
            r6.<init>(r2)
            r8.CF = r4
            r8.CG = r3
            r8.CH = r7
            p58.k r0 = r8.getContext()
            h9.bt r0 = h9.j.B7(r0)
            java.lang.Object r0 = r0.BT(r6, r8)
            if (r0 != r9) goto L70
        L6f:
            return r9
        L70:
            int r3 = r3 + r2
            goto L54
        L72:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.setValue(r0)
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.g3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
