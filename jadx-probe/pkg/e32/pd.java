package e32;

/* JADX INFO: loaded from: classes.dex */
public final class pd implements h9.b5 {
    public final /* synthetic */ byte B;
    public final /* synthetic */ pf C;

    public /* synthetic */ pd(pf pfVar, byte b) {
        this.B = b;
        this.C = pfVar;
    }

    @Override // h9.b5
    public final void B() {
        byte b = this.B;
        pf pfVar = this.C;
        switch (b) {
            case 0:
                pfVar.B.P(0);
                pfVar.C.P(0);
                pfVar.D.P(0);
                break;
            default:
                pfVar.F.P(0);
                pfVar.G.P(0);
                break;
        }
    }
}
