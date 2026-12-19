package f92;

import f88.jm;

/* JADX INFO: loaded from: classes5.dex */
public final class f7 extends p60.d {
    public final /* synthetic */ byte CF;
    public jm CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ f8 CJ;
    public byte CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f7(f8 f8Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CJ = f8Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        f8 f8Var = this.CJ;
        switch (b) {
            case 0:
                this.CH = obj;
                return f8Var.H(null, this);
            case 1:
                this.CH = obj;
                return f8Var.J(null, this);
            default:
                this.CH = obj;
                return f8Var.K(null, this);
        }
    }
}
