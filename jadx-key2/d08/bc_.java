package d08;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bc_ implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p70.b7 CG;

    public /* synthetic */ bc_(p70.b7 b7Var, byte b) {
        this.CF = b;
        this.CG = b7Var;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p70.b7 b7Var = this.CG;
        switch (b) {
            case 0:
                ((Integer) obj).getClass();
                b7Var.CF = (d27.d) obj2;
                break;
            case 1:
                b7Var.CF = (k2.d) obj2;
                ((l8.x) obj).B();
                break;
            case 2:
                ((Float) obj).getClass();
                Float f = (Float) obj2;
                f.getClass();
                b7Var.CF = f;
                break;
            default:
                ((Float) obj).getClass();
                Float f22 = (Float) obj2;
                f22.getClass();
                b7Var.CF = f22;
                break;
        }
        return b2Var;
    }
}
