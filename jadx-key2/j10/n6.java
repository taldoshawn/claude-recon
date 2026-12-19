package j10;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n6 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h25.n CG;

    public /* synthetic */ n6(h25.n nVar, byte b) {
        this.CF = b;
        this.CG = nVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h25.n nVar = this.CG;
        byte b44 = 1;
        switch (b) {
            case 0:
                g16.c.J((g16.w) obj, g16.b9.H, new n6(nVar, (byte) 2));
                return b2Var;
            case 1:
                return nf.B((g16.b2) obj, nVar, true);
            case 2:
                g16.b3 b3Var = (g16.b3) obj;
                n6 n6Var = new n6(nVar, b44);
                g16.g gVar = b3Var.B;
                gVar.B(b3Var.C, 3, j19.b1.class, null, n6Var);
                gVar.B(b3Var.C, 3, j19.b2.class, null, new n6(nVar, (byte) 3));
                return b2Var;
            default:
                return new j19.b2(nf.B((g16.b2) obj, nVar, false));
        }
    }
}
