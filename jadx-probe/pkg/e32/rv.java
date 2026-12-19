package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rv implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g89.c CG;

    public /* synthetic */ rv(g89.c cVar, byte b) {
        this.CF = b;
        this.CG = cVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        g89.c cVar = this.CG;
        switch (b) {
            case 0:
                cVar.B(true);
                return Boolean.TRUE;
            case 1:
                cVar.B(true);
                return b2Var;
            case 2:
                cVar.B(false);
                return b2Var;
            case 3:
                cVar.B(true);
                return b2Var;
            case 4:
                cVar.B(true);
                return b2Var;
            default:
                cVar.B(true);
                return b2Var;
        }
    }
}
