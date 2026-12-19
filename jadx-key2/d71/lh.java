package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lh implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ r5 CG;
    public final /* synthetic */ p69.j CH;

    public /* synthetic */ lh(r5 r5Var, p69.j jVar, byte b) {
        this.CF = b;
        this.CG = r5Var;
        this.CH = jVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.j jVar = this.CH;
        r5 r5Var = this.CG;
        h9.m mVar = (h9.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!g51.d.J9(mVar, iIntValue)) {
                    ((h9.bf) mVar).C4();
                } else {
                    m9.K(r5Var, "subtitle", jVar, mVar, 48);
                }
                break;
            default:
                if (!g51.d.J9(mVar, iIntValue)) {
                    ((h9.bf) mVar).C4();
                } else {
                    m9.K(r5Var, "close", jVar, mVar, 48);
                }
                break;
        }
        return b2Var;
    }
}
