package e32;

import j18.d59;
import j18.df4;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gs extends p70.n implements p69.b {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ Object CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs(k0 k0Var) {
        super(0, null, "", "cd0c43738d05", 0);
        this.CG = k0Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        Object obj = this.CG;
        switch (b) {
            case 0:
                k0 k0Var = (k0) obj;
                boolean z = true;
                if (!k0Var.XK() && !k0Var.XQ()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                d59 d59VarD = ((f41.d9) obj).CG.D();
                boolean z8 = false;
                if (d59VarD != null && df4.J(d59VarD)) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs(f41.d9 d9Var) {
        super(0, null, "", "5b8d0c8159bd", 0);
        this.CG = d9Var;
    }
}
