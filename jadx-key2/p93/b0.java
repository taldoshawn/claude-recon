package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends p60.l implements p69.k {
    public p92.p CF;
    public p70.b7 CG;
    public p70.b6 CH;
    public byte CJ;
    public /* synthetic */ p90.b8 CK;
    public /* synthetic */ q CL;
    public final /* synthetic */ p69.g CM;
    public final /* synthetic */ p CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(p69.g gVar, p pVar, p58.f fVar) {
        super(3, fVar);
        this.CM = gVar;
        this.CN = pVar;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        b0 b0Var = new b0(this.CM, this.CN, (p58.f) obj3);
        b0Var.CK = (p90.b8) obj;
        b0Var.CL = (q) obj2;
        return b0Var.invokeSuspend(p51.b2.B);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004d A[PHI: r3 r4
      0x004d: PHI (r3v4 p70.b7) = (r3v1 p70.b7), (r3v2 p70.b7), (r3v6 p70.b7) binds: [B:11:0x0029, B:34:0x00ca, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r4v4 ??) = (r4v7 ??), (r4v8 ??), (r4v9 ??) binds: [B:11:0x0029, B:34:0x00ca, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095 A[PHI: r3 r4 r5
      0x0095: PHI (r3v2 p70.b7) = (r3v3 p70.b7), (r3v4 p70.b7), (r3v4 p70.b7) binds: [B:27:0x008c, B:15:0x0058, B:21:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0095: PHI (r4v2 ??) = (r4v12 ??), (r4v13 ??), (r4v14 ??) binds: [B:27:0x008c, B:15:0x0058, B:21:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0095: PHI (r5v0 p70.b6) = (r5v1 p70.b6), (r5v2 p70.b6), (r5v2 p70.b6) binds: [B:27:0x008c, B:15:0x0058, B:21:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, p90.b, p92.z] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ca -> B:12:0x004d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p93.b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
