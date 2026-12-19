package e32;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rw implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int[] CG;

    public /* synthetic */ rw(int[] iArr, byte b) {
        this.CF = b;
        this.CG = iArr;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p52.bb bbVar = p52.bb.CF;
        int[] iArr = this.CG;
        m1.cc ccVar = (m1.cc) obj;
        m1.c6 c6Var = (m1.c6) obj2;
        o6.b bVar = (o6.b) obj3;
        switch (b) {
            case 0:
                boolean zBP = ccVar.BP();
                iArr[zBP ? 1 : 0] = o6.b.L(bVar.B);
                m1.d2 d2VarBM = c6Var.BM(bVar.B);
                return ccVar.C7(d2VarBM.CF, d2VarBM.CG, bbVar, new f(d2VarBM, (byte) 6));
            default:
                iArr[0] = o6.b.M(bVar.B);
                m1.d2 d2VarBM2 = c6Var.BM(bVar.B);
                return ccVar.C7(d2VarBM2.CF, d2VarBM2.CG, bbVar, new i98.p(d2VarBM2, (byte) 19));
        }
    }
}
