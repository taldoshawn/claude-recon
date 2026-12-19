package com.anthropic.claude.chat.bottomsheet;

import e32.k0;

/* JADX INFO: loaded from: classes4.dex */
public final class fj extends p60.l implements p69.k {
    public byte CF;
    public /* synthetic */ byte[] CG;
    public /* synthetic */ String CH;
    public final /* synthetic */ k0 CJ;
    public final /* synthetic */ ChatScreenModalBottomSheetDestination.MarkupImage CK;
    public final /* synthetic */ c84.cs CL;
    public final /* synthetic */ e00.dm CM;
    public final /* synthetic */ g35.j CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(k0 k0Var, ChatScreenModalBottomSheetDestination.MarkupImage markupImage, c84.cs csVar, e00.dm dmVar, g35.j jVar, p58.f fVar) {
        super(3, fVar);
        this.CJ = k0Var;
        this.CK = markupImage;
        this.CL = csVar;
        this.CM = dmVar;
        this.CN = jVar;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        e00.dm dmVar = this.CM;
        g35.j jVar = this.CN;
        fj fjVar = new fj(this.CJ, this.CK, this.CL, dmVar, jVar, (p58.f) obj3);
        fjVar.CG = (byte[]) obj;
        fjVar.CH = (String) obj2;
        return fjVar.invokeSuspend(p51.b2.B);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00fe, code lost:
    
        if (r15 != r8) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0133, code lost:
    
        if (r15 == r8) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [e38.bf] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [e38.bg] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v4, types: [e38.bq] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.chat.bottomsheet.fj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
