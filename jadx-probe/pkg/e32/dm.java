package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dm implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ h9.dq CH;
    public final /* synthetic */ h9.c6 CJ;
    public final /* synthetic */ h9.dq CK;

    public /* synthetic */ dm(k0 k0Var, h9.dq dqVar, h9.c6 c6Var, h9.dq dqVar2, byte b) {
        this.CF = b;
        this.CG = k0Var;
        this.CH = dqVar;
        this.CJ = c6Var;
        this.CK = dqVar2;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        h9.dq dqVar = this.CK;
        h9.c6 c6Var = this.CJ;
        h9.dq dqVar2 = this.CH;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(ft.X(k0Var, dqVar2, c6Var, dqVar));
            default:
                boolean z = false;
                if (((Boolean) dqVar2.getValue()).booleanValue() && !((k61.cc) c6Var.getValue()).BD() && (((rr) dqVar.getValue()).C || ((c84.cd) k0Var.NJ.getValue()) == c84.cd.CJ)) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
