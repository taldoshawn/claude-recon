package j82;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class bc_ implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ b CG;

    public /* synthetic */ bc_(b bVar, byte b) {
        this.CF = b;
        this.CG = bVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        b bVar = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(bVar.D() != null);
            case 1:
                return Boolean.valueOf(bVar.D() != null);
            case 2:
                bVar.B(new fs(true));
                return b2Var;
            case 3:
                bVar.B(new fs(true));
                return b2Var;
            default:
                return Boolean.valueOf(bVar.D() == null);
        }
    }
}
