package d37;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bw implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ c6 CG;

    public /* synthetic */ bw(c6 c6Var, byte b) {
        this.CF = b;
        this.CG = c6Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        c6 c6Var = this.CG;
        switch (b) {
            case 0:
                g21.k kVar = c6Var.CJ.B;
                if (!kVar.C()) {
                    return null;
                }
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar, k.DN()));
            case 1:
                return Boolean.valueOf(((h68.f) c6Var.CH.B.getValue()) != null);
            case 2:
                g21.k kVar2 = c6Var.CJ.B;
                if (!kVar2.C()) {
                    return null;
                }
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar2, k.DT()));
            case 3:
                g21.k kVar3 = c6Var.CJ.B;
                if (!kVar3.C()) {
                    return null;
                }
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar3, k.D6()));
            case 4:
                g21.k kVar4 = c6Var.CJ.B;
                if (!kVar4.C()) {
                    return null;
                }
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar4, k.B3()));
            case 5:
                g21.k kVar5 = c6Var.CJ.B;
                if (!kVar5.C()) {
                    return null;
                }
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar5, k.S()));
            default:
                g21.k kVar6 = c6Var.CJ.B;
                if (!kVar6.C()) {
                    return null;
                }
                k.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar6, k.D0()));
        }
    }
}
