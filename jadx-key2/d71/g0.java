package d71;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ d5.dl CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(d5.dl dlVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = dlVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        d5.dl dlVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                int iN = dlVar.H.N();
                this.CJ = true;
                return dlVar.V(iN, new d3.ck(null, 7), this) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return dlVar.Z(0, this) == bVar ? bVar : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                int iN2 = dlVar.H.N();
                this.CJ = true;
                return dlVar.V(iN2, new d3.ck(null, 7), this) == bVar ? bVar : b2Var;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return dlVar.V(0, new d3.ck(null, 7), this) == bVar ? bVar : b2Var;
            case 4:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                int iN3 = dlVar.H.N();
                this.CJ = true;
                return dlVar.V(iN3, new d3.ck(null, 7), this) == bVar ? bVar : b2Var;
            case 5:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p93.cg cgVarBX = h9.j.BX(new h30.b2(dlVar, (byte) 12));
                d40.r rVar = new d40.r(dlVar, (byte) 24);
                this.CJ = true;
                return cgVarBX.B(rVar, this) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return dlVar.Z(0, this) == bVar ? bVar : b2Var;
        }
    }
}
