package f4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g8.c1 CG;

    public /* synthetic */ z(g8.c1 c1Var, byte b) {
        this.CF = b;
        this.CG = c1Var;
    }

    @Override // p69.b
    public final Object invoke() {
        long jD;
        byte b = this.CF;
        g8.c1 c1Var = this.CG;
        switch (b) {
            case 0:
                jD = c1Var.D();
                break;
            default:
                jD = c1Var.D();
                break;
        }
        return Long.valueOf(jD);
    }
}
