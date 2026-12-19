package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gm implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ d68.fq CH;
    public final /* synthetic */ d68.fp CJ;

    public /* synthetic */ gm(boolean z, d68.fq fqVar, d68.fp fpVar, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = fqVar;
        this.CJ = fpVar;
    }

    @Override // p69.b
    public final Object invoke() {
        d68.fn fnVarF;
        byte b = this.CF;
        d68.fp fpVar = this.CJ;
        d68.fq fqVar = this.CH;
        boolean z = this.CG;
        switch (b) {
            case 0:
                boolean z8 = false;
                if (!z) {
                    d68.fn fnVarF2 = fqVar.F();
                    if ((fnVarF2 != null ? fnVarF2.B : null) != fpVar) {
                        z8 = true;
                    }
                }
                return Boolean.valueOf(z8);
            default:
                boolean z10 = true;
                if (!z) {
                    if (!fqVar.S.CJ.CF.containsValue(new k32.c2(fpVar.C)) || ((fnVarF = fqVar.F()) != null && fnVarF.B != fpVar)) {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
        }
    }
}
