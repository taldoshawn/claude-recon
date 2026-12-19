package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class fs extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public Object CK;
    public /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs(k0 k0Var, e33.bj bjVar, p69.b bVar, p69.b bVar2, ks ksVar, h9.c6 c6Var, h9.c6 c6Var2, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 0;
        this.CK = k0Var;
        this.CL = bjVar;
        this.CH = bVar;
        this.CJ = bVar2;
        this.CM = ksVar;
        this.CN = c6Var;
        this.CP = c6Var2;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CP;
        Object obj3 = this.CN;
        Object obj4 = this.CM;
        Object obj5 = this.CJ;
        Object obj6 = this.CH;
        switch (b) {
            case 0:
                return new fs((k0) this.CK, (e33.bj) this.CL, (p69.b) obj6, (p69.b) obj5, (ks) obj4, (h9.c6) obj3, (h9.c6) obj2, fVar);
            case 1:
                fs fsVar = new fs((e66.b) obj4, (p69.b) obj6, (i22.n) obj3, (p69.g) obj2, (p69.b) obj5, fVar);
                fsVar.CL = obj;
                return fsVar;
            case 2:
                fs fsVar2 = new fs(this.CL, obj6, obj5, obj4, obj3, obj2, fVar, (byte) 2);
                fsVar2.CK = obj;
                return fsVar2;
            case 3:
                fs fsVar3 = new fs((k51.bb) this.CL, (h9.dq) obj6, (g82.ff) obj5, (h9.c6) obj3, (h9.c6) obj2, (d3.p) obj4, fVar);
                fsVar3.CK = obj;
                return fsVar3;
            default:
                return new fs(this.CL, obj6, obj5, obj4, obj3, obj2, fVar, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0058  */
    /* JADX WARN: Code duplicated, block: B:249:0x060d A[Catch: all -> 0x0652, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0652, blocks: (B:249:0x060d, B:260:0x061b), top: B:307:0x0596 }] */
    /* JADX WARN: Code duplicated, block: B:327:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0232  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0035 -> B:10:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r52) {
        /*
            Method dump skipped, instruction units count: 1744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.fs.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs(k51.bb bbVar, h9.dq dqVar, g82.ff ffVar, h9.c6 c6Var, h9.c6 c6Var2, d3.p pVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 3;
        this.CL = bbVar;
        this.CH = dqVar;
        this.CJ = ffVar;
        this.CN = c6Var;
        this.CP = c6Var2;
        this.CM = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fs(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CL = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CM = obj4;
        this.CN = obj5;
        this.CP = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs(e66.b bVar, p69.b bVar2, i22.n nVar, p69.g gVar, p69.b bVar3, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 1;
        this.CM = bVar;
        this.CH = bVar2;
        this.CN = nVar;
        this.CP = gVar;
        this.CJ = bVar3;
    }
}
