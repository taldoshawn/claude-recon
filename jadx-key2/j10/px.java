package j10;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class px implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ q2 CG;

    public /* synthetic */ px(q2 q2Var, byte b) {
        this.CF = b;
        this.CG = q2Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        q2 q2Var = this.CG;
        switch (b) {
            case 0:
                q2Var.B1 = false;
                q2Var.B0 = null;
                break;
            case 1:
                q2Var.BC = true;
                break;
            case 2:
                q2Var.B1 = false;
                q2Var.B0 = null;
                break;
            case 3:
                q2Var.D.D(q2Var.T);
                break;
            default:
                m6 m6Var = q2Var.S;
                if (m6Var != null) {
                    m6Var.close();
                }
                break;
        }
        return b2Var;
    }
}
