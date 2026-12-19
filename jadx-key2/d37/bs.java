package d37;

/* JADX INFO: loaded from: classes.dex */
public final class bs extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ c6 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bs(c6 c6Var, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = c6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        c6 c6Var = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p80.h hVar = p80.j.CG;
                this.CJ = true;
                c6Var.getClass();
                return c6Var.NZ(0L, new bh(c6Var, this, (byte) 1)) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                long jG = dl.G();
                this.CJ = true;
                c6Var.getClass();
                return c6Var.NZ(jG, new bh(c6Var, this, (byte) 1)) == bVar ? bVar : b2Var;
        }
    }
}
