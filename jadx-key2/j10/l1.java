package j10;

/* JADX INFO: loaded from: classes4.dex */
public final class l1 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ l6 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l1(l6 l6Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = l6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        l6 l6Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return l6Var.T(null, null, null, this);
            case 1:
                this.CG = obj;
                return this.CH.B6(null, null, 0L, null, false, this);
            case 2:
                this.CG = obj;
                return l6Var.B8(null, null, this);
            case 3:
                this.CG = obj;
                return l6Var.BD(this);
            case 4:
                this.CG = obj;
                return this.CH.BH(null, false, null, false, null, null, false, null, false, null, null, null, null, this);
            case 5:
                this.CG = obj;
                return l6Var.BQ(null, this);
            default:
                this.CG = obj;
                return l6Var.BZ(null, this);
        }
    }
}
