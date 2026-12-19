package d37;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jj implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.cf CG;

    public /* synthetic */ jj(h9.cf cfVar, byte b) {
        this.CF = b;
        this.CG = cfVar;
    }

    @Override // p69.b
    public final Object invoke() {
        int iN;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.cf cfVar = this.CG;
        switch (b) {
            case 0:
                b5.X(1, cfVar);
                return b2Var;
            case 1:
                b5.X(1, cfVar);
                return b2Var;
            case 2:
                iN = cfVar.N();
                break;
            case 3:
                b5.X(1, cfVar);
                return b2Var;
            case 4:
                cfVar.P(0);
                return b2Var;
            case 5:
                iN = cfVar.N();
                break;
            default:
                return Boolean.valueOf(cfVar.N() == 0);
        }
        return Integer.valueOf(iN);
    }
}
