package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hg implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d69.f8 CG;
    public final /* synthetic */ int CH;

    public /* synthetic */ hg(d69.f8 f8Var, int i, byte b) {
        this.CF = b;
        this.CG = f8Var;
        this.CH = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        d69.f8 f8Var = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                g3.H(f8Var, mVar, h9.j.C2(i | 1));
                break;
            case 1:
                g3.H(f8Var, mVar, h9.j.C2(i | 1));
                break;
            default:
                g3.J(f8Var, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
