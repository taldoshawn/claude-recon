package e32;

/* JADX INFO: loaded from: classes.dex */
public final class gr extends g51.l implements p69.j {
    public p90.cx CF;
    public int CG;
    public byte CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ k0 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr(k0 k0Var, p58.f fVar) {
        super(2, fVar);
        this.CK = k0Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        gr grVar = new gr(this.CK, fVar);
        grVar.CJ = obj;
        return grVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0097, code lost:
    
        if (p93.v.B7(r8, r0, r11) == r7) goto L17;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0097 -> B:18:0x009a). Please report as a decompilation issue!!! */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r6 = r11.CJ
            p90.b8 r6 = (p90.b8) r6
            p51.j.F(r12)
            byte r0 = r11.CH
            e32.k0 r3 = r11.CK
            p59.b r7 = p59.b.CF
            r4 = 1
            r9 = 1
            r10 = 0
            if (r0 == 0) goto L1a
            int r4 = r11.CG
            if (r0 == r9) goto L3a
            p90.cx r5 = r11.CF
            goto L9a
        L1a:
            e32.gg r0 = new e32.gg
            r1 = 10
            r0.<init>(r3, r1)
            d54.d1 r0 = g10.b.F(r0)
            i33.b5 r1 = new i33.b5
            r2 = 17
            r1.<init>(r0, r2)
            r11.CJ = r6
            r11.CF = r10
            r11.CG = r4
            r11.CH = r9
            java.lang.Object r12 = p93.v.B6(r1, r11)
            if (r12 == r7) goto L99
        L3a:
            e32.mr r12 = (e32.mr) r12
            e32.c9 r0 = r3.RN()
            r0.T(r3, r10)
            e32.c9 r0 = r3.RN()
            k26.s r1 = r3.V4()
            e38.h0 r2 = r12.M()
            e32.mp r5 = e32.mp.CH
            boolean r5 = r12.equals(r5)
            r0.B4(r1, r2, r5)
            r3.L1 = r12
            r1 = 2
            r2 = 3
            if (r4 == 0) goto L67
            c73.g r0 = new c73.g
            r0.<init>(r3, r12, r10, r1)
            p90.b9.BF(r6, r10, r10, r0, r2)
            r4 = 0
        L67:
            e32.mq r0 = e32.mq.CH
            boolean r0 = r12.equals(r0)
            r5 = 0
            if (r0 != 0) goto L79
            d98.rr r0 = new d98.rr
            r0.<init>(r3, r1)
            p90.cx r5 = p90.b9.BF(r6, r10, r10, r0, r2)
        L79:
            e32.gg r0 = new e32.gg
            r2 = 11
            r0.<init>(r3, r2)
            d54.d1 r8 = g10.b.F(r0)
            e32.j r0 = new e32.j
            r2 = 9
            r0.<init>(r2)
            r11.CJ = r6
            r11.CF = r5
            r11.CG = r4
            r11.CH = r1
            java.lang.Object r0 = p93.v.B7(r8, r0, r11)
            if (r0 != r7) goto L9a
        L99:
            return r7
        L9a:
            if (r5 == 0) goto L9f
            r5.J(r10)
        L9f:
            e32.c9 r0 = r3.RN()
            r1 = 6
            e32.c9.B5(r0, r10, r10, r1)
            r3.L1 = r10
            boolean r0 = r3.XG()
            if (r0 != 0) goto Lb9
            e32.ks r0 = r3.S5()
            java.lang.String r0 = r0.BK()
            if (r0 == 0) goto L1a
        Lb9:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.gr.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
