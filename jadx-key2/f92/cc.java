package f92;

/* JADX INFO: loaded from: classes5.dex */
public final class cc extends g51.g implements p69.j {
    public p90.c7 CJ;
    public byte CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ p69.g CM;
    public final /* synthetic */ cj CN;
    public final /* synthetic */ int CP;
    public final /* synthetic */ long JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(boolean z, p69.g gVar, cj cjVar, int i, long j) {
        super(2, null);
        this.CL = z;
        this.CM = gVar;
        this.CN = cjVar;
        this.CP = i;
        this.JX = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r11 != r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r11 == r3) goto L20;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r7 = r10.CH
            p90.b8 r7 = (p90.b8) r7
            byte r0 = r10.CK
            f92.cj r1 = r10.CN
            r9 = 1
            if (r0 == 0) goto L19
            p90.c7 r5 = r10.CJ
            if (r0 == r9) goto L15
            p51.j.F(r11)     // Catch: java.lang.Throwable -> L13
            goto L50
        L13:
            r2 = move-exception
            goto L6e
        L15:
            p51.j.F(r11)     // Catch: java.lang.Throwable -> L13
            goto L40
        L19:
            p51.j.F(r11)
            p58.k r0 = r7.CG()
            p90.c7 r5 = p90.b9.B5(r0)
            boolean r0 = r10.CL     // Catch: java.lang.Throwable -> L13
            p69.g r4 = r10.CM
            p59.b r3 = p59.b.CF
            r2 = 2
            if (r0 == 0) goto L43
            p90.cr r8 = p90.cr.CG     // Catch: java.lang.Throwable -> L13
            e54.bf r6 = new e54.bf     // Catch: java.lang.Throwable -> L13
            r6.<init>(r4, r2)     // Catch: java.lang.Throwable -> L13
            r10.CH = r7     // Catch: java.lang.Throwable -> L13
            r10.CJ = r5     // Catch: java.lang.Throwable -> L13
            r10.CK = r9     // Catch: java.lang.Throwable -> L13
            java.lang.Object r11 = p90.b9.BX(r8, r6, r10)     // Catch: java.lang.Throwable -> L13
            if (r11 == r3) goto L4f
        L40:
            f92.bs r11 = (f92.bs) r11     // Catch: java.lang.Throwable -> L13
            goto L52
        L43:
            r10.CH = r7     // Catch: java.lang.Throwable -> L13
            r10.CJ = r5     // Catch: java.lang.Throwable -> L13
            r10.CK = r2     // Catch: java.lang.Throwable -> L13
            java.lang.Object r11 = r4.invoke(r10)     // Catch: java.lang.Throwable -> L13
            if (r11 != r3) goto L50
        L4f:
            return r3
        L50:
            f92.bs r11 = (f92.bs) r11     // Catch: java.lang.Throwable -> L13
        L52:
            long r3 = r10.JX     // Catch: java.lang.Throwable -> L6d
            d38.d6 r0 = new d38.d6     // Catch: java.lang.Throwable -> L6d
            r2 = r11
            r6 = 1
            r0.<init>(r1, r2, r3, r5, r6)     // Catch: java.lang.Throwable -> L6d
            r1.L(r0)     // Catch: java.lang.Throwable -> L6d
            int r0 = r10.CP     // Catch: java.lang.Throwable -> L6d
            if (r0 != r9) goto L7c
            f53.j r0 = new f53.j     // Catch: java.lang.Throwable -> L6d
            r2 = 23
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L6d
            r1.L(r0)     // Catch: java.lang.Throwable -> L6d
            goto L7c
        L6d:
            r2 = move-exception
        L6e:
            p90.b9.Z(r7)
            d38.d6 r0 = new d38.d6
            long r3 = r10.JX
            r6 = 2
            r0.<init>(r1, r2, r3, r5, r6)
            r1.L(r0)
        L7c:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.cc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
