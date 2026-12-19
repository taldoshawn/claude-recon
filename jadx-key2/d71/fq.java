package d71;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fq implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ long CH;
    public final /* synthetic */ int CJ;

    public /* synthetic */ fq(int i, long j, int i24, byte b) {
        this.CF = b;
        this.CG = i;
        this.CH = j;
        this.CJ = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        long j = this.CH;
        int i24 = this.CG;
        h9.m mVar = (h9.m) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.intValue();
                fs.C(j, mVar, i24, h9.j.C2(i | 1));
                break;
            case 1:
                num.intValue();
                f13.c3.S(j, mVar, i24, h9.j.C2(i | 1));
                break;
            case 2:
                num.getClass();
                f44.n9.M(j, mVar, i24, h9.j.C2(i | 1));
                break;
            case 3:
                num.intValue();
                f9.m.C(j, mVar, i24, h9.j.C2(i | 1));
                break;
            default:
                num.intValue();
                f9.m.C(j, mVar, i24, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
