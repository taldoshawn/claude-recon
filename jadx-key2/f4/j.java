package f4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g5.b7 CG;
    public final /* synthetic */ int CH;

    public /* synthetic */ j(g5.b7 b7Var, int i, byte b) {
        this.CF = b;
        this.CG = b7Var;
        this.CH = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        g5.b7 b7Var = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                c8.R(b7Var, mVar, h9.j.C2(i | 1));
                break;
            default:
                c8.Q(b7Var, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
