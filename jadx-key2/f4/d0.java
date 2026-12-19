package f4;

import e0.dw;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends p60.l implements p69.k {
    public final /* synthetic */ byte CF = 1;
    public boolean CG;
    public /* synthetic */ dw CH;
    public /* synthetic */ long CJ;
    public final /* synthetic */ e2.s CK;
    public Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(p90.b8 b8Var, h9.c6 c6Var, e2.s sVar, p58.f fVar) {
        super(3, fVar);
        this.CL = b8Var;
        this.CM = c6Var;
        this.CK = sVar;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        e2.s sVar = this.CK;
        Object obj4 = this.CM;
        dw dwVar = (dw) obj;
        k2.d dVar = (k2.d) obj2;
        switch (b) {
            case 0:
                long j = dVar.B;
                d0 d0Var = new d0((p90.b8) this.CL, (h9.c6) obj4, sVar, (p58.f) obj3);
                d0Var.CH = dwVar;
                d0Var.CJ = j;
                return d0Var.invokeSuspend(b2Var);
            default:
                long j30 = dVar.B;
                d0 d0Var2 = new d0((p69.b) obj4, sVar, (p58.f) obj3);
                d0Var2.CH = dwVar;
                d0Var2.CJ = j30;
                return d0Var2.invokeSuspend(b2Var);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        e2.w wVar;
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        e2.s sVar = this.CK;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CM;
        switch (b) {
            case 0:
                p90.b8 b8Var = (p90.b8) this.CL;
                dw dwVar = this.CH;
                long j = this.CJ;
                boolean z = this.CG;
                if (!z) {
                    p51.j.F(obj);
                    p90.b9.BF(b8Var, null, 0, new d5.c((h9.c6) obj2, j, this.CK, (p58.f) null, (byte) 2), 3);
                    this.CH = null;
                    this.CJ = j;
                    this.CG = true;
                    obj = dwVar.G(this);
                    if (obj == bVar) {
                        return bVar;
                    }
                } else {
                    if (!z) {
                        p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p51.j.F(obj);
                }
                p90.b9.BF(b8Var, null, 0, new cz((h9.c6) obj2, ((Boolean) obj).booleanValue(), sVar, null), 3);
                return b2Var;
            default:
                dw dwVar2 = this.CH;
                long j30 = this.CJ;
                if (this.CG) {
                    wVar = (e2.w) this.CL;
                    try {
                        p51.j.F(obj);
                    } catch (Throwable th) {
                        th = th;
                        sVar.B(new e2.v(wVar));
                        throw th;
                    }
                } else {
                    p51.j.F(obj);
                    if (!((Boolean) ((p69.b) obj2).invoke()).booleanValue()) {
                        return b2Var;
                    }
                    wVar = new e2.w(j30);
                    sVar.B(wVar);
                    try {
                        this.CH = null;
                        this.CL = wVar;
                        this.CJ = j30;
                        this.CG = true;
                        obj = dwVar2.G(this);
                        if (obj == bVar) {
                            return bVar;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sVar.B(new e2.v(wVar));
                        throw th;
                    }
                }
                sVar.B(((Boolean) obj).booleanValue() ? new e2.x(wVar) : new e2.v(wVar));
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(p69.b bVar, e2.s sVar, p58.f fVar) {
        super(3, fVar);
        this.CM = bVar;
        this.CK = sVar;
    }
}
