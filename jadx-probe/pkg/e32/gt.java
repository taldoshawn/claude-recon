package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class gt implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;

    public /* synthetic */ gt(k0 k0Var, byte b) {
        this.CF = b;
        this.CG = k0Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                g25.v vVar = (g25.v) obj;
                String str = vVar.B;
                return Boolean.valueOf(k0Var.SJ().contains(vVar));
            default:
                k0Var.QQ(((g25.v) obj).B);
                k0Var.KN.setValue(hd.CF);
                return p51.b2.B;
        }
    }
}
