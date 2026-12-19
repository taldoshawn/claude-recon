package f92;

/* JADX INFO: loaded from: classes4.dex */
public final class c4 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ c6 CG;

    public /* synthetic */ c4(c6 c6Var, byte b) {
        this.CF = b;
        this.CG = c6Var;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        c6 c6Var = this.CG;
        switch (b) {
            case 0:
                String str = ((k32.c7) obj2).B;
                f62.n nVar = c6Var.CH;
                if (nVar.B4()) {
                    nVar.GG();
                }
                break;
            default:
                String str2 = ((k32.c7) obj2).B;
                f62.n nVar2 = c6Var.CH;
                if (nVar2.B4()) {
                    nVar2.GG();
                }
                break;
        }
        return b2Var;
    }
}
