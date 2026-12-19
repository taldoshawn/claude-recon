package d37;

/* JADX INFO: loaded from: classes.dex */
public final class jl extends g51.l implements p69.j {
    public boolean CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ j63.bb CH;
    public final /* synthetic */ int CJ;
    public final /* synthetic */ com.anthropic.claude.app.b5 CK;
    public final /* synthetic */ c09.b6 CL;
    public final /* synthetic */ j63.b9 CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl(j63.bb bbVar, int i, com.anthropic.claude.app.b5 b5Var, c09.b6 b6Var, j63.b9 b9Var, p58.f fVar) {
        super(2, fVar);
        this.CH = bbVar;
        this.CJ = i;
        this.CK = b5Var;
        this.CL = b6Var;
        this.CM = b9Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        jl jlVar = new jl(this.CH, this.CJ, this.CK, this.CL, this.CM, fVar);
        jlVar.CG = obj;
        return jlVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        j2 j2Var = (j2) this.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (!this.CF && j2Var != null && this.CH.X == this.CJ) {
            com.anthropic.claude.app.b5 b5Var = this.CK;
            c09.b6 b6Var = this.CL;
            j63.b9 b9Var = this.CM;
            this.CG = null;
            this.CF = true;
            b5Var.getClass();
            if (b5Var.D(b6Var, b9Var, new c72.b9(b5Var, this, (byte) 2)) == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
