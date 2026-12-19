package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ n CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(n nVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = nVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        n nVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                d54.d1 d1VarF = g10.b.F(nVar.D);
                j jVar = new j((byte) 1, 2, null);
                this.CJ = true;
                Object objB7 = p93.v.B7(d1VarF, jVar, this);
                return objB7 == bVar ? bVar : objB7;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d3.g gVarG = nVar.G();
                Float f = new Float(1.0f);
                d3.ck ckVar = s.B;
                this.CJ = true;
                return d3.g.C(gVarG, f, ckVar, null, null, this, 12) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return nVar.B(new g(nVar, this, (byte) 0)) == bVar ? bVar : b2Var;
        }
    }
}
