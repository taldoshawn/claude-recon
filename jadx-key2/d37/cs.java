package d37;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cs implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ i33.z CG;

    public /* synthetic */ cs(i33.z zVar, byte b) {
        this.CF = b;
        this.CG = zVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        i33.z zVar = this.CG;
        p69.b bVar = (p69.b) obj;
        switch (b) {
            case 0:
                zVar.B(g66.d.CG, bVar);
                break;
            default:
                zVar.B(g66.d.CF, bVar);
                break;
        }
        return b2Var;
    }
}
