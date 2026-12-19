package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class cz extends p60.d {
    public final /* synthetic */ byte CF;
    public d0 CG;
    public String CH;
    public d0 CJ;
    public q14.b4 CK;
    public boolean CL;
    public /* synthetic */ Object CM;
    public final /* synthetic */ d0 CN;
    public byte CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz(d0 d0Var, g51.l lVar, byte b) {
        super(lVar);
        this.CF = b;
        this.CN = d0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        d0 d0Var = this.CN;
        switch (b) {
            case 0:
                this.CM = obj;
                return d0Var.B8(null, false, this);
            case 1:
                this.CM = obj;
                return d0Var.BC(null, false, this);
            default:
                this.CM = obj;
                return d0Var.BD(null, null, false, this);
        }
    }
}
