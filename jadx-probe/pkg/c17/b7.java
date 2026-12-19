package c17;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b7 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ bd CG;
    public final /* synthetic */ b87.b CH;

    public /* synthetic */ b7(bd bdVar, b87.b bVar, byte b) {
        this.CF = b;
        this.CG = bdVar;
        this.CH = bVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        b87.b bVar = this.CH;
        bd bdVar = this.CG;
        d0.j jVar = (d0.j) obj;
        switch (b) {
            case 0:
                bdVar.B(bVar, jVar);
                break;
            default:
                bdVar.C(bVar, jVar);
                break;
        }
        return b2Var;
    }
}
