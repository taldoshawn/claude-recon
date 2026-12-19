package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class j5 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ e37.j CK;
    public final /* synthetic */ k0 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(k0 k0Var, e37.j jVar) {
        super(2, null);
        this.CH = (byte) 1;
        this.CK = jVar;
        this.CL = k0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        e37.j jVar = this.CK;
        k0 k0Var = this.CL;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                String str = jVar.P;
                this.CJ = true;
                return k0Var.R1(str, true, new d98.m1(k0Var, this, (byte) 12)) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p90.cr crVar = p90.cr.CG;
                d37.c0 c0Var = new d37.c0(jVar, k0Var, (byte) 23);
                this.CJ = true;
                return p90.b9.BX(crVar, c0Var, this) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return k0Var.PG(jVar, false, new hz(k0Var, this, (byte) 0)) == bVar ? bVar : b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j5(k0 k0Var, e37.j jVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = k0Var;
        this.CK = jVar;
    }
}
