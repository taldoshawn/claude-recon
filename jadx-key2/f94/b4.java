package f94;

/* JADX INFO: loaded from: classes5.dex */
public final class b4 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ bc_ CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b4(bc_ bc_Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = bc_Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        bc_ bc_Var = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objD7 = bc_Var.D7(null, this);
                return objD7 == bVar ? bVar : objD7;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objD8 = bc_Var.D7(null, this);
                return objD8 == bVar ? bVar : objD8;
        }
    }
}
