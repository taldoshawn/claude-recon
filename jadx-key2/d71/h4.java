package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h4 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d69.f0 CG;

    public /* synthetic */ h4(d69.f0 f0Var, byte b) {
        this.CF = b;
        this.CG = f0Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        d69.f0 f0Var = this.CG;
        switch (b) {
            case 0:
                f0Var.KQ.setValue(Boolean.TRUE);
                f0Var.CJ.B();
                return new d3.d7(f0Var, (byte) 14);
            default:
                f0Var.CN.invoke(d69.ck.CF);
                return new k8((byte) 0);
        }
    }
}
