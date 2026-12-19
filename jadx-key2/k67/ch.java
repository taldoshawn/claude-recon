package k67;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ch implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ e4.f2 CG;
    public final /* synthetic */ o6.d CH;
    public final /* synthetic */ e4.f2 CJ;
    public final /* synthetic */ e4.f2 CK;

    public /* synthetic */ ch(e4.dz dzVar, o6.d dVar, e4.dz dzVar2, e4.f fVar, byte b) {
        this.CF = b;
        this.CG = dzVar;
        this.CH = dVar;
        this.CJ = dzVar2;
        this.CK = fVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        e4.f2 f2Var = this.CK;
        e4.f2 f2Var2 = this.CJ;
        o6.d dVar = this.CH;
        e4.f2 f2Var3 = this.CG;
        switch (b) {
            case 0:
                int iB = f2Var3.B(dVar);
                float fJ = 0.0f;
                if (iB > 0 && f2Var2.B(dVar) == 0) {
                    fJ = p76.v.J(((iB - f2Var.B(dVar)) * 10.0f) / iB, 0.0f, 1.0f);
                }
                return Float.valueOf(fJ);
            default:
                int iB2 = f2Var3.B(dVar);
                boolean z = false;
                if (f2Var2.B(dVar) == iB2 && f2Var.B(dVar) == iB2) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
