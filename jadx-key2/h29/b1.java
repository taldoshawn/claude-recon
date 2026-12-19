package h29;

/* JADX INFO: loaded from: classes2.dex */
public final class b1 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ b7 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b1(b7 b7Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = b7Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object objC6;
        p59.b bVar;
        byte b = this.CF;
        b7 b7Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                p51.j.F(obj);
                boolean z = this.CJ;
                do {
                    p90.c7 c7Var = b7Var.BR;
                    if (c7Var == null) {
                        return p51.b2.B;
                    }
                    this.CJ = true;
                    objC6 = c7Var.C6(this);
                    bVar = p59.b.CF;
                } while (objC6 != bVar);
                return bVar;
            default:
                this.CG = obj;
                return b7Var.BT(this);
        }
    }
}
