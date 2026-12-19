package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n1 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ n6 CG;

    public /* synthetic */ n1(n6 n6Var, byte b) {
        this.CF = b;
        this.CG = n6Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        n6 n6Var = this.CG;
        switch (b) {
            case 0:
                return new d54.dk((p69.b) n6Var.H.invoke(), (byte) 3);
            default:
                d69.f7 f7Var = (d69.f7) obj;
                l88.cr crVar = n6Var.V;
                if (crVar != null && ((Boolean) ((d68.h6) crVar.CH).invoke(f7Var.B)).booleanValue()) {
                    ((d70.h) crVar.CK).invoke(f7Var.B);
                }
                return p51.b2.B;
        }
    }
}
