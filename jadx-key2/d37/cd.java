package d37;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cd implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ cf CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ int CJ;

    public /* synthetic */ cd(cf cfVar, p69.b bVar, int i, byte b) {
        this.CF = b;
        this.CG = cfVar;
        this.CH = bVar;
        this.CJ = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        p69.b bVar = this.CH;
        cf cfVar = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                cfVar.C(bVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                cfVar.B(bVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
