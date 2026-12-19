package d37;

/* JADX INFO: loaded from: classes5.dex */
public final class dj extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ p69.g CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj(p69.g gVar, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = gVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        p69.g gVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return gVar.invoke(this) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return gVar.invoke(this) == bVar ? bVar : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objInvoke = gVar.invoke(this);
                return objInvoke == bVar ? bVar : objInvoke;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objInvoke2 = gVar.invoke(this);
                return objInvoke2 == bVar ? bVar : objInvoke2;
            case 4:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return gVar.invoke(this) == bVar ? bVar : b2Var;
            case 5:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objInvoke3 = gVar.invoke(this);
                return objInvoke3 == bVar ? bVar : objInvoke3;
            case 6:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objInvoke4 = gVar.invoke(this);
                return objInvoke4 == bVar ? bVar : objInvoke4;
            case 7:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    obj = gVar.invoke(this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                d27.g gVar2 = (d27.g) obj;
                if (gVar2 == null) {
                    return new d27.f(200, Boolean.FALSE);
                }
                if (!(gVar2 instanceof d27.f)) {
                    return gVar2;
                }
                d27.f fVar = (d27.f) gVar2;
                int i = fVar.CF;
                return new d27.f(i, Boolean.TRUE);
            case 8:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    obj = gVar.invoke(this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                return p79.b5.BT((String) obj);
            case 9:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objInvoke5 = gVar.invoke(this);
                return objInvoke5 == bVar ? bVar : objInvoke5;
            case 10:
                p51.j.F(obj);
                if (!this.CJ) {
                    long j = i97.bb.F;
                    i97.b9 b9Var = new i97.b9(gVar, (byte) 0);
                    this.CJ = true;
                    obj = p90.b9.C2(j, b9Var, this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                d27.g gVar3 = (d27.g) obj;
                return gVar3 == null ? new d27.c(new IllegalStateException("no answer in time")) : gVar3;
            case 11:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objInvoke6 = gVar.invoke(this);
                return objInvoke6 == bVar ? bVar : objInvoke6;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p90.cr crVar = p90.cr.CG;
                i97.b9 b9Var2 = new i97.b9(gVar, (byte) 6);
                this.CJ = true;
                return p90.b9.BX(crVar, b9Var2, this) == bVar ? bVar : b2Var;
        }
    }
}
