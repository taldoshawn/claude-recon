package d37;

import d89.ln;

/* JADX INFO: loaded from: classes.dex */
public final class kp extends g51.l implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public byte CG;
    public Object CH;
    public Object CJ;
    public Object CK;
    public Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(f43.g gVar, e59.h hVar, ln lnVar, g39.b7 b7Var, z9.x xVar, bk bkVar, g74.n nVar, i35.f fVar, c68.b1 b1Var, p58.f fVar2) {
        super(2, fVar2);
        this.CJ = gVar;
        this.CK = hVar;
        this.CL = lnVar;
        this.CM = b7Var;
        this.CN = xVar;
        this.CP = bkVar;
        this.JX = nVar;
        this.JZ = fVar;
        this.K0 = b1Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.K0;
        Object obj3 = this.JZ;
        Object obj4 = this.JX;
        Object obj5 = this.CP;
        Object obj6 = this.CN;
        Object obj7 = this.CM;
        switch (b) {
            case 0:
                kp kpVar = new kp((f43.g) this.CJ, (e59.h) this.CK, (ln) this.CL, (g39.b7) obj7, (z9.x) obj6, (bk) obj5, (g74.n) obj4, (i35.f) obj3, (c68.b1) obj2, fVar);
                kpVar.CH = obj;
                return kpVar;
            case 1:
                kp kpVar2 = new kp((e6.b8) obj7, (h9.c6) obj6, (h9.c6) obj5, (h9.c6) obj4, (h9.c6) obj3, (h9.c6) obj2, fVar);
                kpVar2.CH = obj;
                return kpVar2;
            default:
                return new kp((k61.cm) this.CL, (k61.cc) obj7, (m4.dt) obj6, (h9.c6) obj5, (k61.cp) obj4, (p69.b) obj3, (h9.c6) obj2, fVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:33:0x0129 A[PHI: r3
      0x0129: PHI (r3v8 p70.b5) = (r3v9 p70.b5), (r3v12 p70.b5) binds: [B:32:0x0127, B:29:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0135  */
    /* JADX WARN: Code duplicated, block: B:37:0x0149  */
    /* JADX WARN: Code duplicated, block: B:65:0x0224  */
    /* JADX WARN: Code duplicated, block: B:67:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0133 -> B:31:0x00f1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0187 -> B:41:0x018a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.kp.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(k61.cm cmVar, k61.cc ccVar, m4.dt dtVar, h9.c6 c6Var, k61.cp cpVar, p69.b bVar, h9.c6 c6Var2, p58.f fVar) {
        super(2, fVar);
        this.CL = cmVar;
        this.CM = ccVar;
        this.CN = dtVar;
        this.CP = c6Var;
        this.JX = cpVar;
        this.JZ = bVar;
        this.K0 = c6Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(e6.b8 b8Var, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, h9.c6 c6Var5, p58.f fVar) {
        super(2, fVar);
        this.CM = b8Var;
        this.CN = c6Var;
        this.CP = c6Var2;
        this.JX = c6Var3;
        this.JZ = c6Var4;
        this.K0 = c6Var5;
    }
}
