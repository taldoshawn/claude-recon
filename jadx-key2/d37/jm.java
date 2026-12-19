package d37;

/* JADX INFO: loaded from: classes.dex */
public final class jm extends g51.l implements p69.j {
    public byte CF;
    public final /* synthetic */ j63.bb CG;
    public final /* synthetic */ g74.b0 CH;
    public final /* synthetic */ p69.b CJ;
    public final /* synthetic */ p69.b CK;
    public final /* synthetic */ p69.b CL;
    public final /* synthetic */ p69.b CM;
    public final /* synthetic */ p69.b CN;
    public final /* synthetic */ z9.x CP;
    public final /* synthetic */ com.anthropic.claude.app.b5 JX;
    public final /* synthetic */ h9.cf JZ;
    public final /* synthetic */ int K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm(j63.bb bbVar, g74.b0 b0Var, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, p69.b bVar5, z9.x xVar, com.anthropic.claude.app.b5 b5Var, h9.cf cfVar, int i, p58.f fVar) {
        super(2, fVar);
        this.CG = bbVar;
        this.CH = b0Var;
        this.CJ = bVar;
        this.CK = bVar2;
        this.CL = bVar3;
        this.CM = bVar4;
        this.CN = bVar5;
        this.CP = xVar;
        this.JX = b5Var;
        this.JZ = cfVar;
        this.K0 = i;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new jm(this.CG, this.CH, this.CJ, this.CK, this.CL, this.CM, this.CN, this.CP, this.JX, this.JZ, this.K0, fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0070, code lost:
    
        if (p93.v.P(r3, r7, r14) == r15) goto L10;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            p51.j.F(r15)
            byte r0 = r14.CF
            g74.b0 r3 = r14.CH
            j63.bb r4 = r14.CG
            p59.b r15 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L11
            if (r0 == r2) goto L2a
            goto L73
        L11:
            d37.f4 r0 = new d37.f4
            r0.<init>(r4, r3, r2)
            d54.d1 r0 = g10.b.F(r0)
            c69.b r1 = new c69.b
            r5 = 6
            r6 = 0
            r7 = 2
            r1.<init>(r5, r7, r6)
            r14.CF = r2
            java.lang.Object r0 = p93.v.B7(r0, r1, r14)
            if (r0 == r15) goto L72
        L2a:
            j63.b9 r12 = r4.BP(r3)
            c09.b6 r0 = new c09.b6
            b6.bd r5 = new b6.bd
            z9.x r1 = r14.CP
            r2 = 20
            r5.<init>(r1, r2)
            p69.b r7 = r14.CN
            g74.b0 r1 = r14.CH
            p69.b r2 = r14.CJ
            p69.b r3 = r14.CK
            p69.b r4 = r14.CL
            p69.b r6 = r14.CM
            r8 = 1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            c68.bm r4 = new c68.bm
            j63.bb r5 = r14.CG
            com.anthropic.claude.app.b5 r9 = r14.JX
            h9.cf r10 = r14.JZ
            r6 = r1
            r7 = r3
            r8 = r2
            r11 = 2
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            d54.d1 r3 = g10.b.F(r4)
            d37.jl r7 = new d37.jl
            com.anthropic.claude.app.b5 r10 = r14.JX
            j63.bb r8 = r14.CG
            int r9 = r14.K0
            r11 = r0
            r13 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r0 = 2
            r14.CF = r0
            java.lang.Object r0 = p93.v.P(r3, r7, r14)
            if (r0 != r15) goto L73
        L72:
            return r15
        L73:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.jm.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
