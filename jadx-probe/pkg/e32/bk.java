package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bk implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ c CG;
    public final /* synthetic */ j6.w CH;
    public final /* synthetic */ p69.b CJ;
    public final /* synthetic */ int CK;

    public /* synthetic */ bk(c cVar, j6.w wVar, p69.b bVar, int i, byte b) {
        this.CF = b;
        this.CG = cVar;
        this.CH = wVar;
        this.CJ = bVar;
        this.CK = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        p69.b bVar = this.CJ;
        j6.w wVar = this.CH;
        c cVar = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                bm.G(cVar, wVar, bVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                bm.B(cVar, wVar, bVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
