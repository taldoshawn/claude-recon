package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 extends g51.f implements p69.j {
    public int CH;
    public int CJ;
    public int CK;
    public byte CL;
    public final /* synthetic */ p69.b CM;
    public final /* synthetic */ p69.b CN;
    public final /* synthetic */ k61.h CP;
    public final /* synthetic */ k61.cp JX;
    public final /* synthetic */ m4.dt JZ;
    public final /* synthetic */ p69.b K0;
    public final /* synthetic */ l4.c K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(p69.b bVar, p69.b bVar2, k61.h hVar, k61.cp cpVar, m4.dt dtVar, p69.b bVar3, l4.c cVar) {
        super(2, null);
        this.CM = bVar;
        this.CN = bVar2;
        this.CP = hVar;
        this.JX = cpVar;
        this.JZ = dtVar;
        this.K0 = bVar3;
        this.K1 = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047 A[PHI: r3
      0x0047: PHI (r3v3 int) = (r3v4 int), (r3v5 int) binds: [B:11:0x0045, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x007f A[PHI: r4 r5
      0x007f: PHI (r4v0 int) = (r4v3 int), (r4v5 int) binds: [B:16:0x007d, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x007f: PHI (r5v0 int) = (r5v1 int), (r5v2 int) binds: [B:16:0x007d, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0096  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0099 -> B:10:0x002b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00bb -> B:10:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            p51.j.F(r14)
            byte r3 = r13.CL
            p69.b r8 = r13.CN
            p69.b r6 = r13.K0
            p69.b r7 = r13.CM
            p59.b r14 = p59.b.CF
            r10 = 1
            r11 = 2
            r12 = 0
            if (r3 == 0) goto L21
            if (r3 == r10) goto L1e
            if (r3 == r11) goto L19
            int r3 = r13.CH
            goto L2b
        L19:
            int r5 = r13.CK
            int r4 = r13.CJ
            goto L7f
        L1e:
            int r3 = r13.CH
            goto L47
        L21:
            java.lang.Object r0 = r7.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
        L2b:
            d52.bf r0 = new d52.bf
            r1 = 20
            r0.<init>(r6, r1)
            p93.cg r0 = h9.j.BX(r0)
            d71.k3 r1 = new d71.k3
            r2 = 11
            r1.<init>(r2, r11, r12)
            r13.CH = r3
            r13.CL = r10
            java.lang.Object r0 = p93.v.B7(r0, r1, r13)
            if (r0 == r14) goto Lbd
        L47:
            java.lang.Object r0 = r7.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r4 = 0
            if (r0 == r3) goto L55
            r4 = 1
        L55:
            java.lang.Object r0 = r8.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r5 = r0.intValue()
            d52.bf r0 = new d52.bf
            r1 = 21
            r0.<init>(r6, r1)
            p93.cg r9 = h9.j.BX(r0)
            d71.k3 r0 = new d71.k3
            r1 = 12
            r0.<init>(r1, r11, r12)
            r13.CH = r3
            r13.CJ = r4
            r13.CK = r5
            r13.CL = r11
            java.lang.Object r0 = p93.v.B7(r9, r0, r13)
            if (r0 == r14) goto Lbd
        L7f:
            java.lang.Object r0 = r7.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            java.lang.Object r0 = r8.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 0
            if (r0 == r5) goto L97
            r1 = 1
        L97:
            if (r4 == 0) goto L2b
            if (r1 == 0) goto L2b
            d71.nz r9 = new d71.nz
            l4.c r0 = r13.K1
            r9.<init>(r6, r0)
            r13.CH = r3
            r13.CJ = r4
            r13.CK = r5
            r0 = 3
            r13.CL = r0
            k58.bf r0 = new k58.bf
            r1 = 5
            r0.<init>(r13, r1)
            k61.h r1 = r13.CP
            k61.cp r2 = r13.JX
            m4.dt r4 = r13.JZ
            java.lang.Object r0 = k61.w.Z(r1, r2, r4, r9, r0)
            if (r0 != r14) goto L2b
        Lbd:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.p0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
