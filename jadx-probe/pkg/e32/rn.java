package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rn implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ rp CG;

    public /* synthetic */ rn(rp rpVar, byte b) {
        this.CF = b;
        this.CG = rpVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        rq rqVar = rq.CH;
        p51.b2 b2Var = p51.b2.B;
        rp rpVar = this.CG;
        switch (b) {
            case 0:
                rpVar.P = (m1.bh) obj;
                break;
            case 1:
                s.D((k6.f) obj, rpVar.M, rpVar.M() == rqVar, 1.0f, ((Number) rpVar.G.G()).floatValue());
                break;
            case 2:
                rpVar.Q = (m1.bh) obj;
                break;
            case 3:
                k6.f fVar = (k6.f) obj;
                float fFloatValue = ((Number) rpVar.D.G()).floatValue();
                s.D(fVar, rpVar.N, rpVar.M() == rqVar, fFloatValue, m90.jk.C4(0.5f, 1.0f, fFloatValue));
                break;
            default:
                ((c42.g) obj).G = new c6.k(rpVar, (byte) 11);
                break;
        }
        return b2Var;
    }
}
