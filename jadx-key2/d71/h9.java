package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class h9 implements h9.b5 {
    public final /* synthetic */ byte B;
    public final /* synthetic */ d69.g1 C;

    public /* synthetic */ h9(d69.g1 g1Var, byte b) {
        this.B = b;
        this.C = g1Var;
    }

    @Override // h9.b5
    public final void B() {
        byte b = this.B;
        d69.g1 g1Var = this.C;
        switch (b) {
            case 0:
                g1Var.BL(null);
                break;
            case 1:
                g1Var.H();
                break;
            default:
                g1Var.MF.setValue(Boolean.FALSE);
                break;
        }
    }
}
