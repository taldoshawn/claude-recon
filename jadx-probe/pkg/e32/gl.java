package e32;

/* JADX INFO: loaded from: classes.dex */
public final class gl extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ k0 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gl(k0 k0Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = k0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        k0 k0Var = this.CK;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                mz mzVar = k0Var.L5;
                this.CJ = true;
                mzVar.getClass();
                return mzVar.B(new mt(mzVar, this, (byte) 0)) == bVar ? bVar : b2Var;
            default:
                e81.ks ksVar = k0Var.JX;
                p51.j.F(obj);
                if (this.CJ || ((d27.z) ksVar.F.getValue()) == null) {
                    return b2Var;
                }
                this.CJ = true;
                ksVar.getClass();
                return ksVar.G(new c69.h(ksVar, this, (byte) 6)) == bVar ? bVar : b2Var;
        }
    }
}
