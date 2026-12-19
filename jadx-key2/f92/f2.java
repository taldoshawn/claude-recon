package f92;

/* JADX INFO: loaded from: classes5.dex */
public final class f2 implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ f3 CG;

    public /* synthetic */ f2(f3 f3Var, byte b) {
        this.CF = b;
        this.CG = f3Var;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                f3 f3Var = this.CG;
                ((cj) f3Var.CF).L(new f53.cz(0, f3Var, null, "", "878ab7171e22", 0, (byte) 26));
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                f3 f3Var2 = this.CG;
                ((cj) f3Var2.CF).L(new f0(zBooleanValue, f3Var2));
                break;
        }
        return b2Var;
    }
}
