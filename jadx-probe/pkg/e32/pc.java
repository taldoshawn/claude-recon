package e32;

/* JADX INFO: loaded from: classes.dex */
public final class pc extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ pf CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pc(pf pfVar, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = pfVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        switch (this.CF) {
            case 0:
                return new pc(this.CH, fVar, (byte) 0);
            default:
                return new pc(this.CH, fVar, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        pf pfVar = this.CH;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                float fN = pfVar.D.N();
                d3.ck ckVar = j93.cp.B;
                d45.bx bxVar = new d45.bx(pfVar, (byte) 26);
                this.CG = true;
                return d3.h.J(fN, 0.0f, ckVar, bxVar, this, 4) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                d54.d1 d1VarF = g10.b.F(new pb(pfVar, (byte) 0));
                pc pcVar = new pc(pfVar, null, 0 == true ? 1 : 0);
                this.CG = true;
                return p93.v.P(d1VarF, pcVar, this) == bVar ? bVar : b2Var;
        }
    }
}
