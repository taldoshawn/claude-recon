package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b4 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k CG;
    public final /* synthetic */ bb CH;

    public /* synthetic */ b4(k kVar, bb bbVar) {
        this.CF = (byte) 1;
        this.CG = kVar;
        this.CH = bbVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        k kVar = this.CG;
        bb bbVar = this.CH;
        switch (b) {
            case 0:
                if (((p84.b) bbVar.C.D()).contains(kVar) && kVar.C() == j.CG) {
                    bbVar.G(kVar, m.C);
                }
                break;
            case 1:
                if (kVar.C() == j.CF) {
                    bbVar.G(kVar, m.C);
                }
                break;
            default:
                if (((p84.b) bbVar.C.D()).contains(kVar)) {
                    if (!bbVar.L(kVar)) {
                        bbVar.B.V.T("WriteAckedUnstated", "hub acked a change the conversation row does not state");
                    }
                    bbVar.G(kVar, f60.df.CH);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ b4(bb bbVar, k kVar, byte b) {
        this.CF = b;
        this.CH = bbVar;
        this.CG = kVar;
    }
}
