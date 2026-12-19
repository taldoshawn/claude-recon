package f4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b1 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d9 CG;

    public /* synthetic */ b1(d9 d9Var, byte b) {
        this.CF = b;
        this.CG = d9Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        d9 d9Var = this.CG;
        byte b44 = 2;
        switch (b) {
            case 0:
                return Boolean.valueOf(d9Var != null ? ((Boolean) new b1(d9Var, b44).invoke()).booleanValue() : false);
            case 1:
                return Boolean.valueOf(d9Var != null ? ((Boolean) new b1(d9Var, b44).invoke()).booleanValue() : false);
            default:
                n4.l lVar = d9Var.C;
                n4.bn bnVar = (n4.bn) d9Var.B.getValue();
                return Boolean.valueOf(p70.q.H(lVar, bnVar != null ? bnVar.B.B : null));
        }
    }
}
