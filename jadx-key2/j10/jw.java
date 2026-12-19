package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class jw extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ jz CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jw(jz jzVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = jzVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        jz jzVar = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return this.CH.G(null, null, null, null, null, this);
            case 1:
                this.CG = obj;
                return this.CH.J(null, null, null, null, null, this);
            case 2:
                this.CG = obj;
                return jzVar.K(null, null, this);
            case 3:
                this.CG = obj;
                return jzVar.M(null, this);
            case 4:
                this.CG = obj;
                return jzVar.Q(null, null, null, this);
            default:
                this.CG = obj;
                return jzVar.R(null, this);
        }
    }
}
