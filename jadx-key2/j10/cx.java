package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class cx extends p60.d {
    public final /* synthetic */ byte CF;
    public d0 CG;
    public String CH;
    public d0 CJ;
    public q14.b4 CK;
    public /* synthetic */ Object CL;
    public final /* synthetic */ d0 CM;
    public byte CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cx(d0 d0Var, g51.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CM = d0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CL = obj;
                return this.CM.B6(null, null, null, null, null, null, null, this);
            default:
                this.CL = obj;
                return this.CM.BB(null, null, this);
        }
    }
}
