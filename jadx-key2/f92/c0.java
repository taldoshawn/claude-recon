package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c0 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ c2 CG;

    public /* synthetic */ c0(c2 c2Var, byte b) {
        this.CF = b;
        this.CG = c2Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        boolean z = false;
        p51.b2 b2Var = p51.b2.B;
        c2 c2Var = this.CG;
        switch (b) {
            case 0:
                c2Var.K0 = true;
                return b2Var;
            case 1:
                c2Var.CP++;
                c2Var.JZ = true;
                c2Var.K2.Z();
                c2Var.K0 = false;
                c2Var.CF.B8.JX = true;
                return b2Var;
            case 2:
                int i = c2Var.CP - 1;
                c2Var.CP = i;
                if (i == 0) {
                    c2Var.R();
                }
                return b2Var;
            case 3:
                c2Var.JX++;
                return b2Var;
            case 4:
                c2Var.JX--;
                return b2Var;
            case 5:
                c2Var.CL = true;
                return b2Var;
            default:
                cj cjVar = c2Var.CF;
                if (cjVar.J().B5() && !cjVar.M) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
