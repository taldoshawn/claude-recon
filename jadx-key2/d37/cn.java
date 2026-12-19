package d37;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class cn extends g51.l implements p69.j {
    public long CF;
    public boolean CG;
    public /* synthetic */ boolean CH;
    public final /* synthetic */ g62.c CJ;
    public final /* synthetic */ File CK;
    public final /* synthetic */ cl CL;
    public final /* synthetic */ cl CM;
    public final /* synthetic */ cl CN;
    public final /* synthetic */ d51.c6 CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn(g62.c cVar, File file, cl clVar, cl clVar2, cl clVar3, d51.c6 c6Var, p58.f fVar) {
        super(2, fVar);
        this.CJ = cVar;
        this.CK = file;
        this.CL = clVar;
        this.CM = clVar2;
        this.CN = clVar3;
        this.CP = c6Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        cn cnVar = new cn(this.CJ, this.CK, this.CL, this.CM, this.CN, this.CP, fVar);
        cnVar.CH = ((Boolean) obj).booleanValue();
        return cnVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0046  */
    /* JADX WARN: Code duplicated, block: B:15:0x0055  */
    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0092  */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:6:0x0013  */
    /* JADX WARN: Code duplicated, block: B:8:0x002e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x002c -> B:9:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0092
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.cn.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
