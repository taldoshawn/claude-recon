package j10;

/* JADX INFO: loaded from: classes4.dex */
public final class hw extends g51.f implements p69.g {
    public long CH;
    public byte CJ;
    public final /* synthetic */ j03.n CK;
    public final /* synthetic */ p70.b7 CL;
    public final /* synthetic */ p70.b5 CM;
    public final /* synthetic */ hx CN;
    public final /* synthetic */ hv CP;
    public final /* synthetic */ p69.g JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(j03.n nVar, p70.b7 b7Var, p70.b5 b5Var, hx hxVar, hv hvVar, p69.g gVar) {
        super(1, null);
        this.CK = nVar;
        this.CL = b7Var;
        this.CM = b5Var;
        this.CN = hxVar;
        this.CP = hvVar;
        this.JX = gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        if (r12 == r6) goto L26;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            p51.j.F(r12)
            byte r0 = r11.CJ
            p70.b7 r7 = r11.CL
            p59.b r6 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L11
            long r3 = r11.CH
            if (r0 == r2) goto L61
            goto L6f
        L11:
            j03.n r0 = r11.CK
            java.lang.Object r5 = r0.invoke()
            java.lang.Long r5 = (java.lang.Long) r5
            java.lang.Object r4 = r7.CF
            d27.d r4 = (d27.d) r4
            p70.b5 r3 = r11.CM
            int r0 = r3.CF
            r9 = 0
            if (r0 <= 0) goto L32
            if (r4 == 0) goto L32
            if (r5 == 0) goto L32
            long r0 = r5.longValue()
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 > 0) goto L32
            return r4
        L32:
            int r0 = r3.CF
            j10.hx r8 = r11.CN
            if (r0 <= 0) goto L3b
            r8.C9(r0)
        L3b:
            int r0 = r3.CF
            int r0 = r0 + r2
            r3.CF = r0
            j10.hv r0 = r11.CP
            long r3 = r0.K
            if (r5 == 0) goto L4e
            long r0 = r5.longValue()
            long r3 = java.lang.Math.min(r3, r0)
        L4e:
            int r0 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r0 <= 0) goto L61
            f16.b66 r0 = new f16.b66
            r0.<init>(r8, r2)
            r11.CH = r3
            r11.CJ = r2
            java.lang.Object r0 = p90.b9.C1(r3, r0, r11)
            if (r0 == r6) goto L6e
        L61:
            r11.CH = r3
            r0 = 2
            r11.CJ = r0
            p69.g r0 = r11.JX
            java.lang.Object r12 = r0.invoke(r11)
            if (r12 != r6) goto L6f
        L6e:
            return r6
        L6f:
            r0 = r12
            d27.g r0 = (d27.g) r0
            boolean r1 = r0 instanceof d27.d
            if (r1 == 0) goto L78
            r7.CF = r0
        L78:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.hw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
