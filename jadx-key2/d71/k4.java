package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class k4 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ d69.g1 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k4(d69.g1 g1Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = g1Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        d69.g1 g1Var = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.cg cgVarBX = h9.j.BX(new d68.ch(g1Var, (byte) 12));
                k3 k3Var = new k3((byte) 1, 2, null);
                this.CJ = true;
                Object objB7 = p93.v.B7(cgVarBX, k3Var, this);
                return objB7 == bVar ? bVar : objB7;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.cg cgVarBX2 = h9.j.BX(new d68.ch(g1Var, (byte) 13));
                k3 k3Var2 = new k3((byte) 5, 2, null);
                this.CJ = true;
                Object objB8 = p93.v.B7(cgVarBX2, k3Var2, this);
                return objB8 == bVar ? bVar : objB8;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p93.cg cgVarBX3 = h9.j.BX(new d68.ch(g1Var, (byte) 14));
                d27.t tVar = new d27.t((byte) 19, 2, null);
                this.CJ = true;
                Object objB9 = p93.v.B7(cgVarBX3, tVar, this);
                return objB9 == bVar ? bVar : objB9;
        }
    }
}
