package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f0 implements p69.b {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ f3 CH;

    public /* synthetic */ f0(f3 f3Var, boolean z) {
        this.CH = f3Var;
        this.CG = z;
    }

    @Override // p69.b
    public final Object invoke() {
        int i;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        f3 f3Var = this.CH;
        boolean z = this.CG;
        switch (b) {
            case 0:
                if (!f3Var.B6()) {
                    f3Var.B0(!z);
                }
                break;
            default:
                byte[] bArr = m.B;
                if (z && f3Var.CP.B != 1 && (f3Var.BB() || (i = f3Var.L2) == 4 || i == 5)) {
                    f3Var.BD(f60.fl.CH);
                }
                ((cj) f3Var.CF).M(z ? new s(0L, 15, bArr) : new s(0L, 17, bArr));
                f3Var.JX = true;
                break;
        }
        return b2Var;
    }

    public /* synthetic */ f0(boolean z, f3 f3Var) {
        this.CG = z;
        this.CH = f3Var;
    }
}
