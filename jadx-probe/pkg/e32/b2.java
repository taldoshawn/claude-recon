package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b2 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ p69.g CH;
    public final /* synthetic */ p69.b CJ;

    public /* synthetic */ b2(p69.b bVar, p69.g gVar, boolean z, byte b) {
        this.CF = b;
        this.CJ = bVar;
        this.CH = gVar;
        this.CG = z;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        boolean z = this.CG;
        p69.g gVar = this.CH;
        p69.b bVar = this.CJ;
        switch (b) {
            case 0:
                if (z) {
                    gVar.invoke(Boolean.TRUE);
                } else {
                    bVar.invoke();
                }
                return b2Var;
            case 1:
                if (z) {
                    gVar.invoke(null);
                } else {
                    bVar.invoke();
                }
                return b2Var;
            case 2:
                Boolean bool = (Boolean) bVar.invoke();
                if (bool.booleanValue()) {
                    gVar.invoke(Boolean.valueOf(z));
                }
                return bool;
            default:
                Boolean bool2 = (Boolean) bVar.invoke();
                if (bool2.booleanValue()) {
                    gVar.invoke(Boolean.valueOf(z));
                }
                return bool2;
        }
    }

    public /* synthetic */ b2(boolean z, p69.g gVar, p69.b bVar, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = gVar;
        this.CJ = bVar;
    }
}
