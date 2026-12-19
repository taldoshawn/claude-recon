package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class j1 extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ k0 CK;
    public final /* synthetic */ e37.j CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j1(k0 k0Var, e37.j jVar, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = k0Var;
        this.CL = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        e37.j jVar = this.CL;
        k0 k0Var = this.CK;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return k0Var.PG(jVar, false, new hz(k0Var, this, (byte) 0)) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                e37.br brVarB09 = k0Var.B09(k0Var.V1());
                e37.bw bwVar = k0Var.KF;
                g8 g8Var = new g8(jVar, (byte) 1);
                this.CJ = true;
                return bwVar.L(brVarB09, g8Var, this) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                k0 k0Var2 = this.CK;
                if (!k0Var2.TZ()) {
                    return b2Var;
                }
                this.CJ = true;
                return k0.B53(k0Var2, this.CL, null, true, null, null, 0L, this, 122) == bVar ? bVar : b2Var;
        }
    }
}
