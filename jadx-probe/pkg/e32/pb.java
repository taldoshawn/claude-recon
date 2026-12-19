package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pb implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ pf CG;

    public /* synthetic */ pb(pf pfVar, byte b) {
        this.CF = b;
        this.CG = pfVar;
    }

    @Override // p69.b
    public final Object invoke() {
        int iN;
        int iN2;
        int iN3;
        byte b = this.CF;
        pf pfVar = this.CG;
        switch (b) {
            case 0:
                iN = pfVar.C.N();
                break;
            case 1:
                iN2 = pfVar.B.N();
                iN3 = pfVar.F.N();
                iN = iN2 + iN3;
                break;
            case 2:
                iN2 = pfVar.B.N();
                iN3 = pfVar.G.N();
                iN = iN2 + iN3;
                break;
            case 3:
                iN = pfVar.C.N();
                break;
            case 4:
                iN2 = pfVar.B.N();
                iN3 = pfVar.D.N();
                iN = iN2 + iN3;
                break;
            default:
                iN = pfVar.B.N();
                break;
        }
        return Integer.valueOf(iN);
    }
}
