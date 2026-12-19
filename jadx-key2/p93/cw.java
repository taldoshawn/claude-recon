package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class cw extends p60.l implements p69.k {
    public byte CF;
    public /* synthetic */ q CG;
    public /* synthetic */ int CH;
    public final /* synthetic */ cx CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(cx cxVar, p58.f fVar) {
        super(3, fVar);
        this.CJ = cxVar;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        cw cwVar = new cw(this.CJ, (p58.f) obj3);
        cwVar.CG = (q) obj;
        cwVar.CH = iIntValue;
        return cwVar.invokeSuspend(p51.b2.B);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r3.emit(p93.cn.CF, r14) == r6) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
    
        if (r3.emit(p93.cn.CH, r14) == r6) goto L30;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            p93.cx r7 = r14.CJ
            long r8 = r7.C
            p93.q r3 = r14.CG
            int r4 = r14.CH
            byte r5 = r14.CF
            p59.b r6 = p59.b.CF
            r0 = 1
            r2 = 0
            r10 = 5
            r11 = 4
            r12 = 3
            r13 = 2
            if (r5 == 0) goto L34
            if (r5 == r0) goto L30
            if (r5 == r13) goto L2c
            if (r5 == r12) goto L28
            if (r5 == r11) goto L24
            if (r5 == r10) goto L30
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p99.d.Q(r0)
            return r2
        L24:
            p51.j.F(r15)
            goto L76
        L28:
            p51.j.F(r15)
            goto L6a
        L2c:
            p51.j.F(r15)
            goto L56
        L30:
            p51.j.F(r15)
            goto L85
        L34:
            p51.j.F(r15)
            if (r4 <= 0) goto L48
            r14.CG = r2
            r14.CH = r4
            r14.CF = r0
            p93.cn r0 = p93.cn.CF
            java.lang.Object r14 = r3.emit(r0, r14)
            if (r14 != r6) goto L85
            goto L84
        L48:
            long r0 = r7.B
            r14.CG = r3
            r14.CH = r4
            r14.CF = r13
            java.lang.Object r0 = p90.b9.V(r0, r14)
            if (r0 == r6) goto L84
        L56:
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 <= 0) goto L76
            r14.CG = r3
            r14.CH = r4
            r14.CF = r12
            p93.cn r0 = p93.cn.CG
            java.lang.Object r0 = r3.emit(r0, r14)
            if (r0 == r6) goto L84
        L6a:
            r14.CG = r3
            r14.CH = r4
            r14.CF = r11
            java.lang.Object r0 = p90.b9.V(r8, r14)
            if (r0 == r6) goto L84
        L76:
            r14.CG = r2
            r14.CH = r4
            r14.CF = r10
            p93.cn r0 = p93.cn.CH
            java.lang.Object r0 = r3.emit(r0, r14)
            if (r0 != r6) goto L85
        L84:
            return r6
        L85:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p93.cw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
