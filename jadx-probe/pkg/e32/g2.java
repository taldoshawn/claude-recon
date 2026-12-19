package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class g2 extends p60.k implements p69.j {
    public final /* synthetic */ byte CG;
    public Object CH;
    public byte CJ;
    public /* synthetic */ Object CK;
    public Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(b19.bd bdVar, g8.k kVar, f4.cs csVar, p58.f fVar) {
        super(2, fVar);
        this.CG = (byte) 3;
        this.CH = bdVar;
        this.CL = kVar;
        this.CM = csVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CG;
        Object obj2 = this.CM;
        switch (b) {
            case 0:
                g2 g2Var = new g2(this.CL, obj2, fVar, (byte) 0);
                g2Var.CK = obj;
                return g2Var;
            case 1:
                g2 g2Var2 = new g2((f0.b8) obj2, fVar);
                g2Var2.CK = obj;
                return g2Var2;
            case 2:
                g2 g2Var3 = new g2((b05.b6) this.CL, (g5.b3) obj2, fVar);
                g2Var3.CK = obj;
                return g2Var3;
            case 3:
                g2 g2Var4 = new g2((b19.bd) this.CH, (g8.k) this.CL, (f4.cs) obj2, fVar);
                g2Var4.CK = obj;
                return g2Var4;
            case 4:
                g2 g2Var5 = new g2((g92.b4) this.CL, (l8.x) this.CH, (p70.b6) obj2, fVar);
                g2Var5.CK = obj;
                return g2Var5;
            case 5:
                g2 g2Var6 = new g2(this.CL, obj2, fVar, (byte) 5);
                g2Var6.CK = obj;
                return g2Var6;
            default:
                g2 g2Var7 = new g2((p69.g) this.CL, (j84.r4) obj2, fVar);
                g2Var7.CK = obj;
                return g2Var7;
        }
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CG;
        p51.b2 b2Var = p51.b2.B;
        l8.bj bjVar = (l8.bj) obj;
        p58.f fVar = (p58.f) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((g2) create(bjVar, fVar)).invokeSuspend(b2Var);
    }

    /* JADX WARN: Code duplicated, block: B:202:0x0405 A[Catch: all -> 0x03c0, TryCatch #0 {all -> 0x03c0, blocks: (B:188:0x03bc, B:200:0x03fa, B:202:0x0405, B:198:0x03ec, B:204:0x0411, B:205:0x0413), top: B:230:0x03bc }] */
    /* JADX WARN: Code duplicated, block: B:204:0x0411 A[Catch: all -> 0x03c0, LOOP:4: B:201:0x0403->B:204:0x0411, LOOP_END, TryCatch #0 {all -> 0x03c0, blocks: (B:188:0x03bc, B:200:0x03fa, B:202:0x0405, B:198:0x03ec, B:204:0x0411, B:205:0x0413), top: B:230:0x03bc }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0480  */
    /* JADX WARN: Code duplicated, block: B:244:0x0413 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x03ea A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x037d -> B:174:0x037f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:199:0x03f8 -> B:200:0x03fa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0152 -> B:63:0x0154). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x01f3 -> B:95:0x01f5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 1228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.g2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(g92.b4 b4Var, l8.x xVar, p70.b6 b6Var, p58.f fVar) {
        super(2, fVar);
        this.CG = (byte) 4;
        this.CL = b4Var;
        this.CH = xVar;
        this.CM = b6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(p69.g gVar, p69.g gVar2, p58.f fVar) {
        super(2, fVar);
        this.CG = (byte) 6;
        this.CL = gVar;
        this.CM = (j84.r4) gVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(b05.b6 b6Var, p69.b bVar, p58.f fVar) {
        super(2, fVar);
        this.CG = (byte) 2;
        this.CL = b6Var;
        this.CM = (g5.b3) bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g2(Object obj, Object obj2, p58.f fVar, byte b) {
        super(2, fVar);
        this.CG = b;
        this.CL = obj;
        this.CM = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(f0.b8 b8Var, p58.f fVar) {
        super(2, fVar);
        this.CG = (byte) 1;
        this.CM = b8Var;
    }
}
