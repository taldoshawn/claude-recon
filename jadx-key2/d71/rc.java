package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class rc extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ d69.g1 CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ q CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc(d69.g1 g1Var, Object obj, q qVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = g1Var;
        this.CL = obj;
        this.CM = qVar;
        switch (b) {
            case 1:
                super(2, null);
                break;
            default:
                break;
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        q qVar = this.CM;
        Object obj2 = this.CL;
        p59.b bVar = p59.b.CF;
        d69.g1 g1Var = this.CK;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p93.cg cgVarBX = h9.j.BX(new d68.ch(g1Var, (byte) 22));
                pt ptVar = new pt(obj2, g1Var, qVar);
                this.CJ = true;
                return cgVarBX.B(ptVar, this) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p93.cg cgVarBX2 = h9.j.BX(new d68.ch(g1Var, (byte) 23));
                gr grVar = new gr(obj2, g1Var, qVar, (p58.f) null);
                this.CJ = true;
                return p93.v.P(cgVarBX2, grVar, this) == bVar ? bVar : b2Var;
        }
    }
}
