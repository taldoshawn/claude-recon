package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.j CG;
    public final /* synthetic */ j6.w CH;
    public final /* synthetic */ int CJ;

    public /* synthetic */ b0(j6.w wVar, p69.j jVar, int i) {
        this.CF = (byte) 3;
        this.CH = wVar;
        this.CG = jVar;
        this.CJ = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        p69.j jVar = this.CG;
        j6.w wVar = this.CH;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                k7.B(h9.j.C2(i | 1), mVar, wVar, jVar);
                break;
            case 1:
                f10.w.B(h9.j.C2(i | 1), mVar, wVar, jVar);
                break;
            case 2:
                k56.f6.B(h9.j.C2(i | 1), mVar, wVar, jVar);
                break;
            default:
                p0.t.C(h9.j.C2(i | 1), mVar, wVar, jVar);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ b0(p69.j jVar, j6.w wVar, int i, byte b) {
        this.CF = b;
        this.CG = jVar;
        this.CH = wVar;
        this.CJ = i;
    }
}
