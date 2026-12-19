package e32;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class br implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p70.b2 CG;
    public final /* synthetic */ p69.b CH;

    public /* synthetic */ br(p70.b2 b2Var, p69.b bVar, byte b) {
        this.CF = b;
        this.CG = b2Var;
        this.CH = bVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.b bVar = this.CH;
        p70.b2 b2Var2 = this.CG;
        boolean z = true;
        switch (b) {
            case 0:
                b2Var2.CF = true;
                bVar.invoke();
                return b2Var;
            case 1:
                if (b2Var2.CF && !((Boolean) bVar.invoke()).booleanValue()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                if (!b2Var2.CF) {
                    b2Var2.CF = true;
                    bVar.invoke();
                }
                return b2Var;
        }
    }
}
