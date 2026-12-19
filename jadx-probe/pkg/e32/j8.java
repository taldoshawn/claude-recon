package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class j8 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ k0 CK;
    public final /* synthetic */ h3 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j8(k0 k0Var, h3 h3Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = k0Var;
        this.CL = h3Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        h3 h3Var = this.CL;
        Object obj2 = p59.b.CF;
        k0 k0Var = this.CK;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    obj2 = b2Var;
                    if (k0Var.MT == h3Var) {
                        k0Var.MT = null;
                        k0Var.WV(h3Var);
                    }
                } else {
                    d54.d1 d1VarF = g10.b.F(new d98.hc(k0Var, (byte) 23));
                    j jVar = new j((byte) 16, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(d1VarF, jVar, this) != obj2) {
                        obj2 = b2Var;
                        if (k0Var.MT == h3Var) {
                            k0Var.MT = null;
                            k0Var.WV(h3Var);
                        }
                    }
                }
                return obj2;
            default:
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        this.CJ = true;
                        if (k0Var.PK(new d37.hj(k0Var, this, (byte) 2)) == obj2) {
                            return obj2;
                        }
                    }
                    k0Var.B25(h3Var);
                    k0Var.MW--;
                    return b2Var;
                } catch (Throwable th) {
                    k0Var.MW--;
                    throw th;
                }
        }
    }
}
