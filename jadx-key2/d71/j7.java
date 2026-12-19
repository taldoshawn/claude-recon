package d71;

import f36.b74;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j7 implements p69.b {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ String CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    public /* synthetic */ j7(d69.g1 g1Var, d68.jq jqVar, boolean z, boolean z8, String str, boolean z10) {
        this.CL = g1Var;
        this.CM = jqVar;
        this.CH = z;
        this.CJ = z8;
        this.CG = str;
        this.CK = z10;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj = this.CM;
        Object obj2 = this.CL;
        switch (b) {
            case 0:
                d69.g1 g1Var = (d69.g1) obj2;
                d68.jq jqVar = (d68.jq) obj;
                g1Var.LR = jqVar;
                boolean z = this.CH;
                if (z || this.CJ) {
                    jqVar.G.setValue(Boolean.valueOf(z));
                }
                jqVar.H = new d68.h6(1, g1Var, null, "", "a434170b1b96", 0, (byte) 21);
                jqVar.J = this.CG;
                jqVar.K.setValue(Boolean.valueOf(this.CK));
                break;
            default:
                String str = (String) obj2;
                f92.d0 d0Var = (f92.d0) obj;
                f92.bm bmVar = new f92.bm();
                bmVar.M(12);
                String str2 = this.CG;
                bmVar.H(str2);
                bmVar.H(str);
                boolean z8 = this.CH;
                bmVar.M(z8 ? 1 : 0);
                boolean z10 = this.CJ;
                bmVar.M(z10 ? 1 : 0);
                byte[] bArrL = bmVar.L();
                f92.cj cjVar = (f92.cj) d0Var.CF;
                e32.cs csVar = new e32.cs(d0Var, str2, str, this.CK, z8, z10);
                if (!cjVar.J().B8()) {
                    f88.g6.H(12, cjVar.Q(csVar), bArrL, cjVar);
                } else {
                    cjVar.L(new b74(csVar, (byte) 7));
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ j7(f92.d0 d0Var, String str, String str2, boolean z, boolean z8, boolean z10) {
        this.CG = str;
        this.CL = str2;
        this.CH = z;
        this.CJ = z8;
        this.CM = d0Var;
        this.CK = z10;
    }
}
