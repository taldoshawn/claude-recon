package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class j4 extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ k0 CK;
    public final /* synthetic */ hn CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j4(k0 k0Var, hn hnVar, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = k0Var;
        this.CL = hnVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        hn hnVar = this.CL;
        k0 k0Var = this.CK;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (!this.CJ) {
                    e37.bw bwVar = k0Var.KF;
                    String str = hnVar.B;
                    d2.fs fsVar = new d2.fs(hnVar, false, (byte) 27);
                    this.CJ = true;
                    if (bwVar.G(str, fsVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 1:
                p51.j.F(obj);
                if (!this.CJ) {
                    e37.bw bwVar2 = k0Var.KF;
                    e37.br brVarR = k0Var.KZ.R();
                    e31.n nVar = new e31.n(hnVar, (byte) 4);
                    this.CJ = true;
                    if (bwVar2.B(brVarR, nVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    e37.c6 c6Var = k0Var.KZ;
                    String str2 = hnVar.B;
                    String str3 = hnVar.C;
                    this.CJ = true;
                    e37.bw bwVar3 = (e37.bw) c6Var.D;
                    e37.br brVarR2 = c6Var.R();
                    e37.c9 c9Var = new e37.c9(str2, str3);
                    e37.bb bbVar = bwVar3.B;
                    Object objCC = null;
                    if (bbVar != null && (objCC = bbVar.CC(brVarR2, c9Var, new c67.bg(bbVar, this, (byte) 23))) != bVar) {
                        objCC = b2Var;
                    }
                    if (objCC == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
        }
    }
}
