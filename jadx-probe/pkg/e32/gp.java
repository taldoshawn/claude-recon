package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class gp implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;

    public /* synthetic */ gp(k0 k0Var, byte b) {
        this.CF = b;
        this.CG = k0Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        byte b = this.CF;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                hm hmVarVV = k0Var.VV();
                boolean z8 = false;
                if (hmVarVV != null) {
                    if (!(hmVarVV.C instanceof hh)) {
                        hmVarVV = null;
                    }
                    if (hmVarVV == null || !k0Var.B67(hmVarVV)) {
                        if (!k0Var.XQ()) {
                            z8 = true;
                        }
                    }
                } else if (!k0Var.XQ()) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            default:
                if (k0Var.TR() != null && !k0Var.XK()) {
                    z = k0Var.XQ() ? false : true;
                }
                return Boolean.valueOf(z);
        }
    }
}
