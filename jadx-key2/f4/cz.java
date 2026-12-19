package f4;

/* JADX INFO: loaded from: classes2.dex */
public final class cz extends p60.l implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public boolean CG;
    public final /* synthetic */ boolean CH;
    public Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(d3.g gVar, boolean z, d3.p pVar, p69.b bVar, p58.f fVar) {
        super(2, fVar);
        this.CJ = gVar;
        this.CH = z;
        this.CK = pVar;
        this.CL = bVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        switch (this.CF) {
            case 0:
                return new cz((h9.c6) this.CK, this.CH, (e2.s) this.CL, fVar);
            default:
                return new cz((d3.g) this.CJ, this.CH, (d3.p) this.CK, (p69.b) this.CL, fVar);
        }
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p90.b8 b8Var = (p90.b8) obj;
        p58.f fVar = (p58.f) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((cz) create(b8Var, fVar)).invokeSuspend(b2Var);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CL;
        Object obj3 = this.CK;
        boolean z = this.CH;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                h9.c6 c6Var = (h9.c6) obj3;
                boolean z8 = this.CG;
                if (!z8) {
                    p51.j.F(obj);
                    e2.w wVar = (e2.w) c6Var.getValue();
                    if (wVar == null) {
                        return b2Var;
                    }
                    e2.s sVar = (e2.s) obj2;
                    e2.q xVar = z ? new e2.x(wVar) : new e2.v(wVar);
                    if (sVar != null) {
                        this.CJ = c6Var;
                        this.CG = true;
                        if (sVar.D(xVar, this) == bVar) {
                            return bVar;
                        }
                    }
                } else {
                    if (!z8) {
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c6Var = (h9.c6) this.CJ;
                    p51.j.F(obj);
                }
                c6Var.setValue(null);
                return b2Var;
            default:
                boolean z10 = this.CG;
                if (!z10) {
                    p51.j.F(obj);
                    d3.g gVar = (d3.g) this.CJ;
                    float f = z ? 1.0f : 0.0f;
                    this.CG = true;
                    if (d3.g.C(gVar, new Float(f), (d3.p) obj3, null, null, this, 12) == bVar) {
                        return bVar;
                    }
                } else {
                    if (!z10) {
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p51.j.F(obj);
                }
                ((p69.b) obj2).invoke();
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(h9.c6 c6Var, boolean z, e2.s sVar, p58.f fVar) {
        super(2, fVar);
        this.CK = c6Var;
        this.CH = z;
        this.CL = sVar;
    }
}
