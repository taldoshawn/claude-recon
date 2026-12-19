package j10;

/* JADX INFO: loaded from: classes5.dex */
public final class nm extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ nn CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nm(nn nnVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = nnVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        nn nnVar = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return nnVar.B(null, this);
            case 1:
                this.CG = obj;
                return nnVar.C(null, this);
            case 2:
                this.CG = obj;
                return nnVar.D(null, null, null, this);
            case 3:
                this.CG = obj;
                return nnVar.G(null, null, this);
            case 4:
                this.CG = obj;
                return this.CH.J(null, null, null, false, null, null, false, false, this);
            case 5:
                this.CG = obj;
                return nnVar.M(null, null, this);
            case 6:
                this.CG = obj;
                return nnVar.N(null, false, this);
            case 7:
                this.CG = obj;
                return nnVar.P(null, null, this);
            default:
                this.CG = obj;
                return nnVar.Q(null, this);
        }
    }
}
