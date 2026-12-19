package d71;

import d54.bl5;

/* JADX INFO: loaded from: classes3.dex */
public final class rf extends g51.l implements p69.j {
    public byte CF;
    public /* synthetic */ boolean CG;
    public final /* synthetic */ p93.p CH;
    public final /* synthetic */ d69.g1 CJ;
    public final /* synthetic */ p69.j CK;
    public final /* synthetic */ h9.c6 CL;
    public final /* synthetic */ p69.j CM;
    public final /* synthetic */ p69.b CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf(p93.p pVar, d69.g1 g1Var, p69.j jVar, h9.c6 c6Var, p69.j jVar2, p69.b bVar, p58.f fVar) {
        super(2, fVar);
        this.CH = pVar;
        this.CJ = g1Var;
        this.CK = jVar;
        this.CL = c6Var;
        this.CM = jVar2;
        this.CN = bVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        rf rfVar = new rf(this.CH, this.CJ, this.CK, this.CL, this.CM, this.CN, fVar);
        rfVar.CG = ((Boolean) obj).booleanValue();
        return rfVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f A[PHI: r12
      0x001f: PHI (r12v2 java.lang.Object) = (r12v1 java.lang.Object), (r12v0 java.lang.Object) binds: [B:8:0x001d, B:4:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        d69.g1 g1Var;
        bl5 bl5Var;
        boolean z = this.CG;
        p51.j.F(obj);
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b != 0) {
            if (b == 1) {
                zBooleanValue = ((Boolean) obj).booleanValue();
                g1Var = this.CJ;
                if (zBooleanValue) {
                    g1Var.H();
                    return b2Var;
                }
                bl5Var = new bl5(this.CH, g1Var, this.CK, this.CL, this.CM, this.CN, (byte) 1);
                this.CG = z;
                this.CF = (byte) 2;
                if (p90.b9.T(bl5Var, this) == bVar) {
                    return bVar;
                }
            }
            return b2Var;
        }
        if (z) {
            this.CG = z;
            this.CF = (byte) 1;
            obj = p93.v.B6(this.CH, this);
            if (obj != bVar) {
                zBooleanValue = ((Boolean) obj).booleanValue();
                g1Var = this.CJ;
                if (zBooleanValue) {
                    g1Var.H();
                    return b2Var;
                }
                bl5Var = new bl5(this.CH, g1Var, this.CK, this.CL, this.CM, this.CN, (byte) 1);
                this.CG = z;
                this.CF = (byte) 2;
                if (p90.b9.T(bl5Var, this) == bVar) {
                }
            }
            return bVar;
        }
        return b2Var;
    }
}
