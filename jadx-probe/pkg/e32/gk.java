package e32;

/* JADX INFO: loaded from: classes.dex */
public final class gk extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ k0 CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gk(k0 k0Var, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = k0Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        k0 k0Var = this.CJ;
        switch (b) {
            case 0:
                gk gkVar = new gk(k0Var, fVar, (byte) 0);
                gkVar.CH = obj;
                return gkVar;
            default:
                gk gkVar2 = new gk(k0Var, fVar, (byte) 1);
                gkVar2.CH = obj;
                return gkVar2;
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        k0 k0Var = this.CJ;
        switch (b) {
            case 0:
                p90.b8 b8Var = (p90.b8) this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                d50.bm bmVar = new d50.bm(g10.b.F(new gg(k0Var, (byte) 8)), (byte) 6);
                c13.r rVar = new c13.r(b8Var, k0Var, (byte) 21);
                this.CH = null;
                this.CG = true;
                return bmVar.B(rVar, this) == bVar ? bVar : b2Var;
            default:
                p90.b8 b8Var2 = (p90.b8) this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                e59.h hVar = k0Var.KG.B;
                d54.d1 d1VarF = g10.b.F(new e27.c(hVar != null ? hVar.F(b8Var2) : null, k0Var, (byte) 13));
                c62.b9 b9Var = new c62.b9(k0Var, null, (byte) 13);
                this.CH = null;
                this.CG = true;
                return p93.v.P(d1VarF, b9Var, this) == bVar ? bVar : b2Var;
        }
    }
}
