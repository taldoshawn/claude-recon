package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ c9 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(c9 c9Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = c9Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        c9 c9Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return c9Var.J(null, this);
            case 1:
                this.CG = obj;
                Object objB6 = c9Var.B6(null, this);
                if (objB6 == p59.b.CF) {
                    return objB6;
                }
                String str = (String) objB6;
                if (str != null) {
                    return new g25.v(str);
                }
                return null;
            default:
                this.CG = obj;
                return c9Var.BS(null, null, null, this);
        }
    }
}
