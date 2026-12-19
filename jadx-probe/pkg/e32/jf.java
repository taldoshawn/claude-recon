package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class jf extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ k0 CK;
    public final /* synthetic */ e37.j CL;
    public final /* synthetic */ String CM;
    public final /* synthetic */ e37.br CN;
    public final /* synthetic */ e37.j CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jf(k0 k0Var, e37.j jVar, String str, e37.br brVar, e37.j jVar2, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = k0Var;
        this.CL = jVar;
        this.CM = str;
        this.CN = brVar;
        this.CP = jVar2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005e A[PHI: r12
      0x005e: PHI (r12v1 java.lang.Object) = (r12v0 java.lang.Object), (r12v3 java.lang.Object) binds: [B:11:0x0035, B:13:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                boolean z = this.CJ;
                k0 k0Var = this.CK;
                if (z) {
                    obj2 = b2Var;
                    if (((Boolean) obj).booleanValue()) {
                        k0Var.B76(null);
                    }
                } else {
                    e37.bw bwVar = k0Var.KF;
                    e37.c9 c9Var = new e37.c9(this.CM, null);
                    e37.j jVar = this.CP;
                    e37.j jVar2 = this.CL;
                    b7 b7Var = new b7(jVar, jVar2, (byte) 7);
                    this.CJ = true;
                    bwVar.getClass();
                    obj = bwVar.B3(jVar2, c9Var, this.CN, b7Var, new e37.bv(bwVar, this, (byte) 10));
                    if (obj != obj2) {
                        obj2 = b2Var;
                        if (((Boolean) obj).booleanValue()) {
                            k0Var.B76(null);
                        }
                    }
                }
                return obj2;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p90.cr crVar = p90.cr.CG;
                jf jfVar = new jf(this.CK, this.CL, this.CM, this.CN, this.CP, (byte) 0);
                this.CJ = true;
                return p90.b9.BX(crVar, jfVar, this) == obj2 ? obj2 : b2Var;
        }
    }
}
