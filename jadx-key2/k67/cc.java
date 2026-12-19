package k67;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class cc implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ cg CG;

    public /* synthetic */ cc(cg cgVar, byte b) {
        this.CF = b;
        this.CG = cgVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        cg cgVar = this.CG;
        switch (b) {
            case 0:
                return cgVar.C();
            case 1:
                return cgVar.C.Z();
            case 2:
                e6.b8 b8Var = cgVar.C;
                e6.s sVarZ = b8Var.Z();
                if (b8Var.M.G()) {
                    sVarZ = null;
                }
                return new p51.k(sVarZ, cgVar.B());
            default:
                e6.b8 b8Var2 = cgVar.C;
                return new cf(b8Var2.Z(), b8Var2.M.G(), cgVar.B());
        }
    }
}
