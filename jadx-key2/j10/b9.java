package j10;

/* JADX INFO: loaded from: classes5.dex */
public final class b9 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ bj CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9(bj bjVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = bjVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        bj bjVar = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return bjVar.D(null, null, 0, this);
            case 1:
                this.CG = obj;
                return bjVar.L(null, null, this);
            case 2:
                this.CG = obj;
                return this.CH.R(null, null, null, null, this);
            case 3:
                this.CG = obj;
                return bjVar.T(null, null, this);
            case 4:
                this.CG = obj;
                return bjVar.X(null, null, null, this);
            case 5:
                this.CG = obj;
                return bjVar.B1(null, null, null, this);
            case 6:
                this.CG = obj;
                return this.CH.B5(null, null, null, null, this);
            case 7:
                this.CG = obj;
                return bjVar.BC(null, null, null, this);
            case 8:
                this.CG = obj;
                return bjVar.BD(null, null, null, this);
            case 9:
                this.CG = obj;
                return bjVar.BF(null, null, false, this);
            case 10:
                this.CG = obj;
                return bjVar.BP(null, null, null, this);
            default:
                this.CG = obj;
                return bjVar.BQ(null, null, this);
        }
    }
}
