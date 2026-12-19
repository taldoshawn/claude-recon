package f4;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p60.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ g5.b7 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(g5.b7 b7Var, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = b7Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        g5.b7 b7Var = this.CH;
        switch (b) {
            case 0:
                return new q(b7Var, fVar, (byte) 0);
            case 1:
                return new q(b7Var, fVar, (byte) 1);
            case 2:
                return new q(b7Var, fVar, (byte) 2);
            default:
                return new q(b7Var, fVar, (byte) 3);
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((q) create(b8Var, fVar)).invokeSuspend(b2Var);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        g5.b7 b7Var = this.CH;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                boolean z = this.CG;
                if (!z) {
                    p51.j.F(obj);
                    this.CG = true;
                    return b7Var.K(true, this) == bVar ? bVar : b2Var;
                }
                if (z) {
                    p51.j.F(obj);
                    return b2Var;
                }
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z8 = this.CG;
                if (!z8) {
                    p51.j.F(obj);
                    this.CG = true;
                    return b7Var.B5(false, this) == bVar ? bVar : b2Var;
                }
                if (z8) {
                    p51.j.F(obj);
                    return b2Var;
                }
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z10 = this.CG;
                if (!z10) {
                    p51.j.F(obj);
                    this.CG = true;
                    return b7Var.M(this) == bVar ? bVar : b2Var;
                }
                if (z10) {
                    p51.j.F(obj);
                    return b2Var;
                }
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z11 = this.CG;
                if (!z11) {
                    p51.j.F(obj);
                    this.CG = true;
                    return b7Var.BF(this) == bVar ? bVar : b2Var;
                }
                if (z11) {
                    p51.j.F(obj);
                    return b2Var;
                }
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
