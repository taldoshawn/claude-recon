package d71;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l1 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ long CG;
    public final /* synthetic */ int CH;

    public /* synthetic */ l1(long j, int i, byte b) {
        this.CF = b;
        this.CG = j;
        this.CH = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        long j = this.CG;
        h9.m mVar = (h9.m) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.intValue();
                m9.B(j, mVar, h9.j.C2(i | 1));
                break;
            case 1:
                num.intValue();
                f04.f0.M(j, mVar, h9.j.C2(i | 1));
                break;
            case 2:
                num.getClass();
                f27.n.C(j, mVar, h9.j.C2(i | 1));
                break;
            case 3:
                num.intValue();
                f44.bq.F(j, mVar, h9.j.C2(i | 1));
                break;
            case 4:
                num.getClass();
                g82.db.D(j, mVar, h9.j.C2(i | 1));
                break;
            case 5:
                num.intValue();
                h01.p.K(j, mVar, h9.j.C2(i | 1));
                break;
            case 6:
                num.intValue();
                h01.p.P(j, mVar, h9.j.C2(i | 1));
                break;
            case 7:
                num.intValue();
                h01.bm.N(j, mVar, h9.j.C2(i | 1));
                break;
            case 8:
                num.intValue();
                i98.t.J(j, mVar, h9.j.C2(i | 1));
                break;
            case 9:
                num.getClass();
                j77.ck.K(j, mVar, h9.j.C2(i | 1));
                break;
            default:
                num.intValue();
                k67.fq.C(j, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
