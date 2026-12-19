package e87;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ j CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(j jVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        j jVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                b1 b1Var = jVar.K;
                this.CJ = true;
                return b1Var.Q(this) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                b1 b1Var2 = jVar.K;
                this.CJ = true;
                return b1Var2.Q(this) == bVar ? bVar : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                b1 b1Var3 = jVar.K;
                this.CJ = true;
                return b1Var3.Q(this) == bVar ? bVar : b2Var;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                b1 b1Var4 = jVar.K;
                this.CJ = true;
                return b1Var4.Q(this) == bVar ? bVar : b2Var;
            case 4:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                b1 b1Var5 = jVar.K;
                this.CJ = true;
                return b1Var5.Q(this) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                b1 b1Var6 = jVar.K;
                this.CJ = true;
                return b1Var6.Q(this) == bVar ? bVar : b2Var;
        }
    }
}
