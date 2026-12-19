package f4;

/* JADX INFO: loaded from: classes.dex */
public final class w implements g8.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g5.b7 CG;

    public /* synthetic */ w(g5.b7 b7Var, byte b) {
        this.CF = b;
        this.CG = b7Var;
    }

    @Override // g8.p
    public final long B() {
        byte b = this.CF;
        g5.b7 b7Var = this.CG;
        switch (b) {
            case 0:
                return b7Var.T(true).C;
            case 1:
                return b7Var.B1(true, true).C;
            default:
                return b7Var.B1(false, true).C;
        }
    }
}
