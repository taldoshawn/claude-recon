package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lc implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ r5 CG;

    public /* synthetic */ lc(r5 r5Var, byte b) {
        this.CF = b;
        this.CG = r5Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        r5 r5Var = this.CG;
        switch (b) {
            case 0:
                boolean z = false;
                if (r5Var != null && r5Var.F()) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 1:
                boolean z8 = false;
                if (r5Var != null && r5Var.D()) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 2:
                r5Var.H();
                return b2Var;
            case 3:
                r5Var.D.invoke();
                return b2Var;
            case 4:
                r5Var.D.invoke();
                return b2Var;
            default:
                r5Var.D.invoke();
                return b2Var;
        }
    }
}
