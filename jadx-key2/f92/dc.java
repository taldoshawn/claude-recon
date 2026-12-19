package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dc implements p69.b {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ dk CG;
    public final /* synthetic */ boolean CH;

    public /* synthetic */ dc(dk dkVar, boolean z) {
        this.CG = dkVar;
        this.CH = z;
    }

    @Override // p69.b
    public final Object invoke() {
        switch (this.CF) {
            case 0:
                boolean z = this.CH;
                dk dkVar = this.CG;
                cj cjVar = dkVar.CF;
                byte b = 0;
                if (z) {
                    dn dnVar = cjVar.B4;
                    cj cjVar2 = (cj) dnVar.CF;
                    bm bmVar = new bm();
                    m.D(bmVar, cjVar2);
                    f88.g6.H(19, 0L, bmVar.L(), cjVar2);
                    f3 f3Var = ((cj) dnVar.CF).B8;
                    f3Var.KV = f3Var.BL();
                } else {
                    f3 f3Var2 = cjVar.B8;
                    f3Var2.BJ(new dv(b));
                    f3Var2.KW = null;
                }
                c2 c2Var = dkVar.CF.B8.CH;
                cj cjVar3 = c2Var.CF;
                if (c2Var.J() != z) {
                    p93.d1 d1Var = c2Var.CG;
                    Boolean boolValueOf = Boolean.valueOf(z);
                    d1Var.getClass();
                    d1Var.R(null, boolValueOf);
                    cjVar3.B8.JX = true;
                    c2Var.K2.Z();
                    c2Var.K0 = false;
                    if (z) {
                        cjVar3.B8.CK.H = true;
                        if (!p70.q.H(cjVar3.J().B.CP(), f60.ft.CH)) {
                            b14.k kVar = cjVar3.B4.CJ;
                            if (((p51.k) ((gf) kVar.CJ).BC.getValue()) == null) {
                                kVar.N();
                            }
                        }
                        if (c2Var.CJ != 0) {
                            cjVar3.M(new s(2L, 120, m.B));
                        }
                        if (c2Var.F() && c2Var.CJ == 0) {
                            c2Var.K0 = true;
                        } else {
                            c2Var.R();
                        }
                    }
                }
                break;
            default:
                this.CG.CF.J().BG.setValue(Boolean.valueOf(this.CH));
                break;
        }
        return p51.b2.B;
    }

    public /* synthetic */ dc(boolean z, dk dkVar) {
        this.CH = z;
        this.CG = dkVar;
    }
}
