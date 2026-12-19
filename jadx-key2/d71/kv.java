package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kv implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d69.g1 CG;
    public final /* synthetic */ d69.bp CH;

    public /* synthetic */ kv(d69.bp bpVar, d69.g1 g1Var) {
        this.CF = (byte) 2;
        this.CH = bpVar;
        this.CG = g1Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        boolean z8;
        byte b = this.CF;
        d69.g1 g1Var = this.CG;
        d69.bp bpVar = this.CH;
        switch (b) {
            case 0:
                if (g1Var.BC()) {
                    z = bpVar.C() ? false : true;
                }
                return Boolean.valueOf(z);
            case 1:
                if (g1Var.BB()) {
                    z8 = bpVar.C() ? false : true;
                }
                return Boolean.valueOf(z8);
            default:
                bpVar.K1 = 0;
                bpVar.K2 = 0;
                bpVar.K3 = null;
                p90.cx cxVar = bpVar.CP;
                if (cxVar != null) {
                    cxVar.J(null);
                }
                bpVar.CP = null;
                bpVar.JX = false;
                bpVar.JZ = false;
                bpVar.K0 = false;
                bpVar.CN.setValue(bpVar.CM);
                g1Var.BV(true);
                return p51.b2.B;
        }
    }

    public /* synthetic */ kv(d69.g1 g1Var, d69.bp bpVar, byte b) {
        this.CF = b;
        this.CG = g1Var;
        this.CH = bpVar;
    }
}
