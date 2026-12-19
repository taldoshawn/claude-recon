package d71;

/* JADX INFO: loaded from: classes5.dex */
public final class r4 extends p60.k implements p69.j {
    public final /* synthetic */ byte CG;
    public byte CH;
    public /* synthetic */ Object CJ;
    public Object CK;
    public final /* synthetic */ Object CL;
    public Object CM;
    public Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(p58.f fVar, p69.b bVar, p69.b bVar2, p69.g gVar, p69.j jVar) {
        super(2, fVar);
        this.CG = (byte) 1;
        this.CK = gVar;
        this.CL = bVar;
        this.CM = (q95.j) bVar2;
        this.CN = jVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CG;
        Object obj2 = this.CL;
        switch (b) {
            case 0:
                r4 r4Var = new r4((p69.g) this.CK, (p69.b) obj2, fVar, (byte) 0);
                r4Var.CJ = obj;
                return r4Var;
            case 1:
                r4 r4Var2 = new r4(fVar, (p69.b) obj2, (q95.j) this.CM, (p69.g) this.CK, (p69.j) this.CN);
                r4Var2.CJ = obj;
                return r4Var2;
            case 2:
                r4 r4Var3 = new r4((h9.c6) this.CK, (h9.c6) obj2, fVar, (byte) 2);
                r4Var3.CJ = obj;
                return r4Var3;
            case 3:
                r4 r4Var4 = new r4((g92.b4) obj2, fVar);
                r4Var4.CJ = obj;
                return r4Var4;
            default:
                r4 r4Var5 = new r4((String) this.CK, (p70.b5) obj2, fVar, (byte) 4);
                r4Var5.CJ = obj;
                return r4Var5;
        }
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CG;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                return ((r4) create((l8.bj) obj, (p58.f) obj2)).invokeSuspend(b2Var);
            case 1:
                return ((r4) create((l8.bj) obj, (p58.f) obj2)).invokeSuspend(b2Var);
            case 2:
                return ((r4) create((l8.bj) obj, (p58.f) obj2)).invokeSuspend(b2Var);
            case 3:
                return ((r4) create((l8.bj) obj, (p58.f) obj2)).invokeSuspend(b2Var);
            default:
                return ((r4) create((p78.s) obj, (p58.f) obj2)).invokeSuspend(b2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0341  */
    /* JADX WARN: Code duplicated, block: B:164:0x034c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x02e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:? A[LOOP:2: B:146:0x033b->B:166:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x02f1 -> B:132:0x02f5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.r4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r4(Object obj, Object obj2, p58.f fVar, byte b) {
        super(2, fVar);
        this.CG = b;
        this.CK = obj;
        this.CL = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(g92.b4 b4Var, p58.f fVar) {
        super(2, fVar);
        this.CG = (byte) 3;
        this.CL = b4Var;
    }
}
