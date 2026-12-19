package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class cv extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ d0 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cv(d0 d0Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = d0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        d0 d0Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return d0Var.B(null, null, this);
            case 1:
                this.CG = obj;
                return d0Var.C(null, this);
            case 2:
                this.CG = obj;
                return d0Var.G(null, this);
            case 3:
                this.CG = obj;
                return d0Var.H(null, this);
            case 4:
                this.CG = obj;
                return d0Var.K(null, this);
            case 5:
                this.CG = obj;
                return d0Var.N(null, 0, this);
            case 6:
                this.CG = obj;
                return d0Var.P(null, this);
            case 7:
                this.CG = obj;
                return d0Var.Q(null, this);
            case 8:
                this.CG = obj;
                return d0Var.T(null, this);
            case 9:
                this.CG = obj;
                return d0Var.W(this);
            case 10:
                this.CG = obj;
                return d0Var.B2(null, this);
            case 11:
                this.CG = obj;
                return d0Var.B3(null, null, this);
            case 12:
                this.CG = obj;
                return d0Var.B9(null, this);
            case 13:
                this.CG = obj;
                return d0Var.BH(null, this);
            default:
                this.CG = obj;
                return this.CH.BL(null, null, null, null, null, null, this);
        }
    }
}
