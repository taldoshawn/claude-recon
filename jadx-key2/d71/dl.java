package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dl implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d64.f9 CG;

    public /* synthetic */ dl(d64.f9 f9Var, byte b) {
        this.CF = b;
        this.CG = f9Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        d64.f9 f9Var = this.CG;
        switch (b) {
            case 0:
                return f9Var.C;
            default:
                f9Var.F = true;
                return p51.b2.B;
        }
    }
}
