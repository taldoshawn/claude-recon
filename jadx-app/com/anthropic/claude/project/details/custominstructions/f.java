package com.anthropic.claude.project.details.custominstructions;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends g51.f implements p69.j {
    public byte CH;
    public final /* synthetic */ g CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(2, null);
        this.CJ = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0072 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0053, code lost:
    
        if (r15 != r10) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 != 1) goto L19;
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
            byte r0 = r14.CH
            p51.b2 r11 = p51.b2.B
            com.anthropic.claude.project.details.custominstructions.g r9 = r14.CJ
            p59.b r10 = p59.b.CF
            r13 = 1
            if (r0 == 0) goto L11
            if (r0 == r13) goto L55
            goto L72
        L11:
            boolean r0 = r9.P0()
            if (r0 != 0) goto L1b
            boolean r0 = r9.CN
            if (r0 == 0) goto L5d
        L1b:
            i88.ck r3 = r9.CH
            com.anthropic.claude.project.details.custominstructions.CustomInstructionsDialogRoute$EditCustomInstructions r0 = r9.CG
            java.lang.String r1 = r0.B
            g3.w r0 = r9.CL
            g3.m r0 = r0.G()
            java.lang.CharSequence r0 = r0.CH
            java.lang.String r2 = d55.fc.L(r0)
            r14.CH = r13
            i88.c0 r12 = r3.B3()
            f33.c49 r0 = new f33.c49
            i79.c8 r4 = new i79.c8
            r4.<init>(r3, r1, r2, r13)
            i88.cg r5 = new i88.cg
            r5.<init>(r3, r13)
            d89.hh r7 = new d89.hh
            r2 = 21
            r7.<init>(r1, r2)
            i88.bm r2 = i88.bm.CK
            r3 = 0
            r6 = 0
            r8 = 160(0xa0, float:2.24E-43)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r15 = r12.R(r0, r14)
            if (r15 == r10) goto L71
        L55:
            d27.g r15 = (d27.g) r15
            if (r15 == 0) goto L8a
            boolean r0 = r15 instanceof d27.f
            if (r0 == 0) goto L73
        L5d:
            i76.b r0 = i76.b.CJ
            h9.cj r1 = r9.CK
            r1.setValue(r0)
            p92.k r0 = r9.CJ
            r1 = 2
            r14.CH = r1
            i76.c r1 = i76.c.CH
            java.lang.Object r14 = r0.N(r1, r14)
            if (r14 != r10) goto L72
        L71:
            return r10
        L72:
            return r11
        L73:
            d27.d r15 = (d27.d) r15
            boolean r0 = h04.h.BQ(r15)
            if (r0 == 0) goto L7d
            r9.CN = r13
        L7d:
            h9.cj r0 = r9.K1
            r0.setValue(r15)
            i76.b r0 = i76.b.CG
            h9.cj r1 = r9.CK
            r1.setValue(r0)
            return r11
        L8a:
            o80.k.X()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.project.details.custominstructions.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
