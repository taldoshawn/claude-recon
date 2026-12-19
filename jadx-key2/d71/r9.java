package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r9 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ q CG;
    public final /* synthetic */ h9.dq CH;
    public final /* synthetic */ h9.cj CJ;
    public final /* synthetic */ int CK;

    public /* synthetic */ r9(q qVar, h9.dq dqVar, h9.cj cjVar, int i, byte b) {
        this.CF = b;
        this.CG = qVar;
        this.CH = dqVar;
        this.CJ = cjVar;
        this.CK = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        h9.cj cjVar = this.CJ;
        h9.dq dqVar = this.CH;
        q qVar = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                rh.C(qVar, dqVar, cjVar, mVar, h9.j.C2(i | 1));
                break;
            case 1:
                rh.C(qVar, dqVar, cjVar, mVar, h9.j.C2(i | 1));
                break;
            case 2:
                rm.C(qVar, dqVar, cjVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                rm.C(qVar, dqVar, cjVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
