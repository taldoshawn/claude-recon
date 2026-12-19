package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class j2 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ k0 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j2(k0 k0Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = k0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        k0 k0Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return k0Var.PJ(this);
            case 1:
                this.CG = obj;
                return k0Var.R2(null, null, this);
            case 2:
                this.CG = obj;
                return k0Var.X2(null, this);
            case 3:
                this.CG = obj;
                Object objZT = k0Var.ZT(null, this);
                if (objZT == p59.b.CF) {
                    return objZT;
                }
                String str = (String) objZT;
                if (str != null) {
                    return new g25.v(str);
                }
                return null;
            case 4:
                this.CG = obj;
                return k0Var.ZV(this);
            case 5:
                this.CG = obj;
                return this.CH.B52(null, null, false, false, null, null, 0L, this);
            case 6:
                this.CG = obj;
                return k0Var.B54(this);
            default:
                this.CG = obj;
                return k0Var.BB5(null, this);
        }
    }
}
