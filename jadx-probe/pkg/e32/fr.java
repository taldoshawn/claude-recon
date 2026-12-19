package e32;

/* JADX INFO: loaded from: classes.dex */
public final class fr implements h9.b5 {
    public final /* synthetic */ byte B;
    public final /* synthetic */ h9.c6 C;
    public final /* synthetic */ h9.c6 D;

    public /* synthetic */ fr(h9.c6 c6Var, h9.c6 c6Var2, byte b) {
        this.B = b;
        this.C = c6Var;
        this.D = c6Var2;
    }

    @Override // h9.b5
    public final void B() {
        byte b = this.B;
        h9.c6 c6Var = this.D;
        h9.c6 c6Var2 = this.C;
        switch (b) {
            case 0:
                Boolean bool = Boolean.FALSE;
                c6Var2.setValue(bool);
                c6Var.setValue(bool);
                break;
            default:
                p69.g gVar = (p69.g) c6Var2.getValue();
                Boolean bool2 = Boolean.FALSE;
                gVar.invoke(bool2);
                ((p69.g) c6Var.getValue()).invoke(bool2);
                break;
        }
    }
}
