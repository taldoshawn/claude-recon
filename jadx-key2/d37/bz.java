package d37;

/* JADX INFO: loaded from: classes.dex */
public final class bz extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ c6 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bz(c6 c6Var, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = c6Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        c6 c6Var = this.CH;
        switch (b) {
            case 0:
                return new bz(c6Var, fVar, (byte) 0);
            default:
                return new bz(c6Var, fVar, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        c6 c6Var = this.CH;
        p59.b bVar = p59.b.CF;
        p58.f fVar = null;
        Object[] objArr = 0;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                p93.cg cgVarBX = h9.j.BX(new bw(c6Var, objArr == true ? 1 : 0));
                this.CG = true;
                Object objB = cgVarBX.B(new j25.bg(bx.CF, (byte) 21), this);
                if (objB != bVar) {
                    objB = b2Var;
                }
                return objB == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                byte b44 = 3;
                bw bwVar = new bw(c6Var, b44);
                c69.b bVar2 = new c69.b(b44, 2, fVar);
                this.CG = true;
                return gm.B9(bwVar, bVar2, this) == bVar ? bVar : b2Var;
        }
    }
}
