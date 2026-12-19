package f92;

/* JADX INFO: loaded from: classes5.dex */
public final class d5 implements f60.cc {
    public final /* synthetic */ cj CF;
    public final /* synthetic */ d6 CG;

    public d5(cj cjVar, d6 d6Var) {
        this.CF = cjVar;
        this.CG = d6Var;
    }

    public final Object B(String str, f44.dp dpVar) {
        f60.cb cbVar;
        Object objZ = dpVar.CG;
        p51.j.F(objZ);
        boolean z = dpVar.CH;
        d6 d6Var = this.CG;
        if (z) {
            str = (String) dpVar.CJ;
        } else {
            if (!d6Var.B0()) {
                return new f60.c6(false);
            }
            String strR = m.R(this.CF.H);
            bm bmVar = new bm();
            bmVar.M(2);
            bmVar.H(strR);
            bmVar.M(0);
            bmVar.G(str);
            f15.gb gbVar = new f15.gb(new h7(70, bmVar.L()), new f91.db((byte) 15));
            dpVar.CJ = str;
            dpVar.CH = true;
            objZ = d6.Z(d6Var, gbVar, 0L, dpVar, 6);
            p59.b bVar = p59.b.CF;
            if (objZ == bVar) {
                return bVar;
            }
        }
        d2 d2Var = (d2) objZ;
        if (d2Var != null) {
            dl dlVar = d2Var.H;
            if (((cj) d6Var.CF).B8.BB()) {
                dlVar = null;
            }
            if (dlVar != null) {
                if (str != null && p70.q.H(dlVar.J, Boolean.TRUE)) {
                    dlVar = null;
                }
                if (dlVar != null) {
                    b58.dv dvVar = dlVar.D;
                    boolean z8 = true;
                    if (!p70.q.H(dvVar != null ? (String) dvVar.CG : null, "HubDeviceSigner")) {
                        if (!p70.q.H(dvVar != null ? (String) dvVar.CF : null, "device_signature_required")) {
                            z8 = false;
                        }
                    }
                    return new f60.c6(z8);
                }
            }
        }
        return (d2Var == null || (cbVar = (f60.cb) d2Var.G) == null) ? f60.c5.CH : cbVar;
    }

    @Override // f60.cc
    public final Object J(p58.f fVar) {
        return B(null, new f44.dp(this, fVar, (byte) 24));
    }

    @Override // f60.cc
    public final Object K(String str, g51.f fVar) {
        if (str == null) {
            str = "";
        }
        return B(str, new f44.dp(this, fVar, (byte) 24));
    }

    @Override // f60.cc
    public final void P(p82.c cVar) {
        d6 d6Var = this.CG;
        cj cjVar = this.CF;
        cjVar.L(new c9(d6Var, cjVar, cVar, (byte) 4));
    }
}
