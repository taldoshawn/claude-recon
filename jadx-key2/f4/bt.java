package f4;

import f36.xz;

/* JADX INFO: loaded from: classes2.dex */
public final class bt extends p60.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ l8.b2 CH;
    public final /* synthetic */ cs CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt(l8.b2 b2Var, cs csVar, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = b2Var;
        this.CJ = csVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        switch (this.CF) {
            case 0:
                return new bt(this.CH, this.CJ, fVar, (byte) 0);
            case 1:
                return new bt(this.CH, this.CJ, fVar, (byte) 1);
            default:
                return new bt(this.CH, this.CJ, fVar, (byte) 2);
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
        }
        return ((bt) create(b8Var, fVar)).invokeSuspend(b2Var);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        l8.b2 b2Var = this.CH;
        final cs csVar = this.CJ;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var2 = p51.b2.B;
        final byte b44 = 1;
        final byte b56 = 0;
        switch (b) {
            case 0:
                boolean z = this.CG;
                if (!z) {
                    p51.j.F(obj);
                    this.CG = true;
                    if (c6.M(b2Var, csVar, this) == bVar) {
                        return bVar;
                    }
                } else {
                    if (!z) {
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p51.j.F(obj);
                }
                return b2Var2;
            case 1:
                boolean z8 = this.CG;
                if (z8) {
                    if (z8) {
                        p51.j.F(obj);
                        return b2Var2;
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                p51.j.F(obj);
                this.CG = true;
                Object objH = e0.d2.H(b2Var, new e0.d1(csVar, (p58.f) null, (byte) 2), this);
                if (objH != bVar) {
                    objH = b2Var2;
                }
                return objH == bVar ? bVar : b2Var2;
            default:
                boolean z10 = this.CG;
                if (z10) {
                    if (z10) {
                        p51.j.F(obj);
                        return b2Var2;
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                p51.j.F(obj);
                this.CG = true;
                Object objX = e0.d2.X(this.CH, new cj(csVar, (byte) 0), new p69.b() { // from class: f4.ck
                    @Override // p69.b
                    public final Object invoke() {
                        byte b78 = b56;
                        p51.b2 b2Var3 = p51.b2.B;
                        cs csVar2 = csVar;
                        switch (b78) {
                            case 0:
                                csVar2.C();
                                break;
                            default:
                                csVar2.onCancel();
                                break;
                        }
                        return b2Var3;
                    }
                }, new p69.b() { // from class: f4.ck
                    @Override // p69.b
                    public final Object invoke() {
                        byte b78 = b44;
                        p51.b2 b2Var3 = p51.b2.B;
                        cs csVar2 = csVar;
                        switch (b78) {
                            case 0:
                                csVar2.C();
                                break;
                            default:
                                csVar2.onCancel();
                                break;
                        }
                        return b2Var3;
                    }
                }, new xz(csVar, (byte) 4), this);
                if (objX != bVar) {
                    objX = b2Var2;
                }
                return objX == bVar ? bVar : b2Var2;
        }
    }
}
