package d37;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends g51.l implements p69.j {
    public final /* synthetic */ byte CF = 0;
    public boolean CG;
    public final /* synthetic */ c6 CH;
    public final /* synthetic */ d3.dd CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(d3.dd ddVar, c6 c6Var, p58.f fVar) {
        super(2, fVar);
        this.CJ = ddVar;
        this.CH = c6Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        d3.dd ddVar = this.CJ;
        c6 c6Var = this.CH;
        switch (b) {
            case 0:
                c1 c1Var = new c1(ddVar, c6Var, fVar);
                c1Var.CG = ((Boolean) obj).booleanValue();
                return c1Var;
            default:
                return new c1(c6Var, ddVar, fVar);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        d3.dd ddVar = this.CJ;
        c6 c6Var = this.CH;
        switch (b) {
            case 0:
                boolean z = this.CG;
                p51.j.F(obj);
                ddVar.invoke(Boolean.valueOf(z));
                g21.k kVar = c6Var.CJ.B;
                k.C.getClass();
                g21.p.C(kVar, k.DT());
                return b2Var;
            default:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                bw bwVar = new bw(c6Var, (byte) 2);
                c1 c1Var = new c1(ddVar, c6Var, (p58.f) null);
                this.CG = true;
                Object objB9 = gm.B9(bwVar, c1Var, this);
                p59.b bVar = p59.b.CF;
                return objB9 == bVar ? bVar : b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(c6 c6Var, d3.dd ddVar, p58.f fVar) {
        super(2, fVar);
        this.CH = c6Var;
        this.CJ = ddVar;
    }
}
