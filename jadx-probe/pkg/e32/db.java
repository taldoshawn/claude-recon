package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class db implements p69.b {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ h9.c6 CH;
    public final /* synthetic */ p69.b CJ;

    public /* synthetic */ db(k0 k0Var, h9.c6 c6Var, p69.b bVar) {
        this.CG = k0Var;
        this.CH = c6Var;
        this.CJ = bVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p69.b bVar = this.CJ;
        h9.c6 c6Var = this.CH;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                if (!k0Var.XM()) {
                    ((k61.b8) c6Var.getValue()).D(k61.b7.CG);
                    k0Var.B88(j77.f9.TalkBar);
                    if (bVar != null) {
                        bVar.invoke();
                    }
                }
                return p51.b2.B;
            default:
                boolean z = false;
                if (k0Var.JZ.B() && ((Boolean) c6Var.getValue()).booleanValue() && !((Boolean) bVar.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ db(k0 k0Var, p69.b bVar, h9.c6 c6Var) {
        this.CG = k0Var;
        this.CJ = bVar;
        this.CH = c6Var;
    }
}
