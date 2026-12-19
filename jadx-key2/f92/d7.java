package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d7 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d8 CG;

    public /* synthetic */ d7(d8 d8Var, byte b) {
        this.CF = b;
        this.CG = d8Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        d8 d8Var = this.CG;
        switch (b) {
            case 0:
                f04.f2.BD((gf) d8Var.CG);
                d8Var.CN = ((cj) d8Var.CF).K().F;
                break;
            default:
                if (!d8Var.CM) {
                    ((gf) d8Var.CG).B7.setValue(Boolean.TRUE);
                }
                break;
        }
        return b2Var;
    }
}
