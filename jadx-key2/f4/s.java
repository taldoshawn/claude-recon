package f4;

/* JADX INFO: loaded from: classes.dex */
public final class s implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g5.b7 CG;
    public final /* synthetic */ g5.b7 CH;

    public /* synthetic */ s(g5.b7 b7Var, g5.b7 b7Var2, byte b) {
        this.CF = b;
        this.CG = b7Var;
        this.CH = b7Var2;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        g5.b7 b7Var = this.CG;
        g5.b7 b7Var2 = this.CH;
        switch (b) {
            case 0:
                b7Var2.B8();
                b7Var.BD(g5.bd.CH);
                break;
            default:
                p69.b bVar = b7Var2.R;
                if (bVar != null) {
                    bVar.invoke();
                }
                b7Var.BD(g5.bd.CF);
                break;
        }
        return b2Var;
    }
}
