package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b7 implements p69.g {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ bb CG;
    public final /* synthetic */ k CH;

    public /* synthetic */ b7(bb bbVar, k kVar) {
        this.CG = bbVar;
        this.CH = kVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        k kVar = this.CH;
        bb bbVar = this.CG;
        switch (b) {
            case 0:
                kVar.H(j.CJ);
                kVar.K = (dl) obj;
                kVar.V = bbVar.B.BF;
                break;
            default:
                kVar.J = p52.v.S((p90.z) obj);
                bbVar.D(kVar);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ b7(k kVar, bb bbVar) {
        this.CH = kVar;
        this.CG = bbVar;
    }
}
