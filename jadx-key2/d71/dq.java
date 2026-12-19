package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class dq implements h9.b5 {
    public final /* synthetic */ byte B;
    public final /* synthetic */ d69.fq C;

    public /* synthetic */ dq(d69.fq fqVar, byte b) {
        this.B = b;
        this.C = fqVar;
    }

    @Override // h9.b5
    public final void B() {
        byte b = this.B;
        d69.fq fqVar = this.C;
        switch (b) {
            case 0:
                fqVar.R.P(fqVar.R.N() - 1);
                break;
            default:
                fqVar.Z = ds.CH;
                fqVar.B0 = ds.CJ;
                break;
        }
    }
}
