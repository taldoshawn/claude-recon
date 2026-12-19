package f4;

/* JADX INFO: loaded from: classes.dex */
public final class r implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g5.b7 CG;
    public final /* synthetic */ p90.b8 CH;
    public final /* synthetic */ g5.b7 CJ;

    public /* synthetic */ r(g5.b7 b7Var, p90.b8 b8Var, g5.b7 b7Var2, byte b) {
        this.CF = b;
        this.CG = b7Var;
        this.CH = b8Var;
        this.CJ = b7Var2;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        g5.bd bdVar = g5.bd.CF;
        g5.b7 b7Var = this.CG;
        g5.b7 b7Var2 = this.CJ;
        p90.b8 b8Var = this.CH;
        switch (b) {
            case 0:
                p90.b9.BF(b8Var, null, 4, new q(b7Var2, null, (byte) 0), 1);
                b7Var.BD(bdVar);
                break;
            case 1:
                p90.b9.BF(b8Var, null, 4, new q(b7Var2, null, (byte) 1), 1);
                b7Var.BD(bdVar);
                break;
            default:
                p90.b9.BF(b8Var, null, 4, new q(b7Var2, null, (byte) 2), 1);
                b7Var.BD(bdVar);
                break;
        }
        return b2Var;
    }
}
