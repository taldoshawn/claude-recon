package e87;

import d37.j7;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ b0 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(b0 b0Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = b0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        b0 b0Var = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p93.p pVarV = p93.v.V(h9.j.BX(new k(b0Var, (byte) 1)), 300L);
                j7 j7Var = new j7(b0Var, (byte) 16);
                this.CJ = true;
                return p93.v.P(pVarV, j7Var, this) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return b0Var.K(new e73.c(b0Var, this, (byte) 15)) == bVar ? bVar : b2Var;
        }
    }
}
