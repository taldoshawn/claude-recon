package j10;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n8 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ j11.c7 CG;

    public /* synthetic */ n8(j11.c7 c7Var, byte b) {
        this.CF = b;
        this.CG = c7Var;
    }

    @Override // p69.b
    public final Object invoke() {
        boolean zN;
        byte b = this.CF;
        j11.c7 c7Var = this.CG;
        switch (b) {
            case 0:
                g21.k kVar = ((j11.bk) c7Var).B;
                j09.b.C.getClass();
                zN = g21.p.N(kVar, j09.b.W());
                break;
            default:
                g21.k kVar2 = ((j11.bk) c7Var).B;
                j09.b.C.getClass();
                zN = g21.p.C(kVar2, j09.b.B7());
                break;
        }
        return Boolean.valueOf(zN);
    }
}
