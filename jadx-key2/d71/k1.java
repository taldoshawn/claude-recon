package d71;

import c61.d46;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ boolean CH;
    public final /* synthetic */ Object CJ;
    public Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(e48.s sVar, boolean z, boolean z8, k61.cc ccVar, k1.p pVar, h9.c6 c6Var, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 3;
        this.CK = sVar;
        this.CG = z;
        this.CH = z8;
        this.CL = ccVar;
        this.CJ = pVar;
        this.CM = c6Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CM;
        Object obj3 = this.CJ;
        Object obj4 = this.CL;
        switch (b) {
            case 0:
                k1 k1Var = new k1(this.CK, obj4, obj3, obj2, fVar, (byte) 0);
                k1Var.CH = ((Boolean) obj).booleanValue();
                return k1Var;
            case 1:
                k1 k1Var2 = new k1((q) obj3, this.CK, (d68.bm) obj4, this.CM, fVar);
                k1Var2.CH = ((Boolean) obj).booleanValue();
                return k1Var2;
            case 2:
                k1 k1Var3 = new k1(this.CK, obj4, obj3, obj2, fVar, (byte) 2);
                k1Var3.CH = ((Boolean) obj).booleanValue();
                return k1Var3;
            case 3:
                return new k1((e48.s) this.CK, this.CG, this.CH, (k61.cc) obj4, (k1.p) obj3, (h9.c6) obj2, fVar);
            case 4:
                k1 k1Var4 = new k1(this.CK, obj4, obj3, obj2, fVar, (byte) 4);
                k1Var4.CH = ((Boolean) obj).booleanValue();
                return k1Var4;
            case 5:
                return new k1((e67.b) obj4, (e67.j) obj3, (String) obj2, this.CH, fVar);
            case 6:
                k1 k1Var5 = new k1((f31.f8) obj4, (h9.c6) obj3, (h9.c6) obj2, fVar);
                k1Var5.CH = ((Boolean) obj).booleanValue();
                return k1Var5;
            case 7:
                k1 k1Var6 = new k1((byte) 7, (f62.dm) obj4, (c61.h) obj3, (d46) obj2, fVar, this.CH);
                k1Var6.CK = obj;
                return k1Var6;
            case 8:
                return new k1((h03.bf) this.CK, (f80.d) obj4, (boolean[]) obj3, this.CH, (m3.cf) obj2, fVar);
            case 9:
                k1 k1Var7 = new k1(this.CK, obj4, obj3, obj2, fVar, (byte) 9);
                k1Var7.CH = ((Boolean) obj).booleanValue();
                return k1Var7;
            case 10:
                k1 k1Var8 = new k1(this.CK, obj4, obj3, obj2, fVar, (byte) 10);
                k1Var8.CH = ((Boolean) obj).booleanValue();
                return k1Var8;
            default:
                k1 k1Var9 = new k1((byte) 11, (k51.bb) obj4, (p69.b) obj3, (h9.dq) obj2, fVar, this.CH);
                k1Var9.CK = obj;
                return k1Var9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01af  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x01ad -> B:94:0x01b1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.k1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(h03.bf bfVar, f80.d dVar, boolean[] zArr, boolean z, m3.cf cfVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 8;
        this.CK = bfVar;
        this.CL = dVar;
        this.CJ = zArr;
        this.CH = z;
        this.CM = cfVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(q qVar, Object obj, d68.bm bmVar, Object obj2, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 1;
        this.CJ = qVar;
        this.CK = obj;
        this.CL = bmVar;
        this.CM = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(e67.b bVar, e67.j jVar, String str, boolean z, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 5;
        this.CL = bVar;
        this.CJ = jVar;
        this.CM = str;
        this.CH = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k1(byte b, Object obj, Object obj2, Object obj3, p58.f fVar, boolean z) {
        super(2, fVar);
        this.CF = b;
        this.CH = z;
        this.CL = obj;
        this.CJ = obj2;
        this.CM = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k1(Object obj, Object obj2, Object obj3, Object obj4, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CK = obj;
        this.CL = obj2;
        this.CJ = obj3;
        this.CM = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(f31.f8 f8Var, h9.c6 c6Var, h9.c6 c6Var2, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 6;
        this.CL = f8Var;
        this.CJ = c6Var;
        this.CM = c6Var2;
    }
}
