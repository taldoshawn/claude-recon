package p93;

/* JADX INFO: loaded from: classes.dex */
public final class bq extends p60.l implements p69.k {
    public final /* synthetic */ byte CF;
    public q CG;
    public byte CH;
    public /* synthetic */ q CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ p51.d CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bq(p51.d dVar, p58.f fVar, byte b) {
        super(3, fVar);
        this.CF = b;
        this.CL = dVar;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p51.d dVar = this.CL;
        q qVar = (q) obj;
        switch (b) {
            case 0:
                bq bqVar = new bq(dVar, (p58.f) obj3, (byte) 0);
                bqVar.CJ = qVar;
                bqVar.CK = obj2;
                return bqVar.invokeSuspend(b2Var);
            case 1:
                bq bqVar2 = new bq((p58.f) obj3, dVar, (byte) 1);
                bqVar2.CJ = qVar;
                bqVar2.CK = (Object[]) obj2;
                return bqVar2.invokeSuspend(b2Var);
            case 2:
                bq bqVar3 = new bq((p58.f) obj3, dVar, (byte) 2);
                bqVar3.CJ = qVar;
                bqVar3.CK = (Object[]) obj2;
                return bqVar3.invokeSuspend(b2Var);
            default:
                bq bqVar4 = new bq(dVar, (p58.f) obj3, (byte) 3);
                bqVar4.CJ = qVar;
                bqVar4.CK = (Object[]) obj2;
                return bqVar4.invokeSuspend(b2Var);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p51.d dVar = this.CL;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                q qVar = this.CJ;
                Object obj2 = this.CK;
                byte b44 = this.CH;
                if (b44 == 0) {
                    p51.j.F(obj);
                    this.CJ = null;
                    this.CK = null;
                    this.CG = qVar;
                    this.CH = (byte) 1;
                    obj = ((p69.j) dVar).invoke(obj2, this);
                    if (obj != bVar) {
                    }
                    return bVar;
                }
                if (b44 != 1) {
                    if (b44 == 2) {
                        p51.j.F(obj);
                        return b2Var;
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qVar = this.CG;
                p51.j.F(obj);
                this.CJ = null;
                this.CK = null;
                this.CG = null;
                this.CH = (byte) 2;
                if (qVar.emit(obj, this) != bVar) {
                    return b2Var;
                }
                return bVar;
            case 1:
                q qVar2 = this.CJ;
                Object[] objArr = (Object[]) this.CK;
                byte b56 = this.CH;
                if (b56 == 0) {
                    p51.j.F(obj);
                    Object obj3 = objArr[0];
                    Object obj4 = objArr[1];
                    Object obj5 = objArr[2];
                    this.CJ = null;
                    this.CK = null;
                    this.CG = qVar2;
                    this.CH = (byte) 1;
                    obj = ((p69.l) dVar).invoke(obj3, obj4, obj5, this);
                    if (obj != bVar) {
                    }
                    return bVar;
                }
                if (b56 != 1) {
                    if (b56 == 2) {
                        p51.j.F(obj);
                        return b2Var;
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qVar2 = this.CG;
                p51.j.F(obj);
                this.CJ = null;
                this.CK = null;
                this.CG = null;
                this.CH = (byte) 2;
                if (qVar2.emit(obj, this) != bVar) {
                    return b2Var;
                }
                return bVar;
            case 2:
                q qVar3 = this.CJ;
                Object[] objArr2 = (Object[]) this.CK;
                byte b78 = this.CH;
                if (b78 == 0) {
                    p51.j.F(obj);
                    Object obj6 = objArr2[0];
                    Object obj7 = objArr2[1];
                    Object obj8 = objArr2[2];
                    Object obj9 = objArr2[3];
                    this.CJ = null;
                    this.CK = null;
                    this.CG = qVar3;
                    this.CH = (byte) 1;
                    obj = ((p69.m) dVar).X5(obj6, obj7, obj8, obj9, this);
                    if (obj != bVar) {
                    }
                    return bVar;
                }
                if (b78 != 1) {
                    if (b78 == 2) {
                        p51.j.F(obj);
                        return b2Var;
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qVar3 = this.CG;
                p51.j.F(obj);
                this.CJ = null;
                this.CK = null;
                this.CG = null;
                this.CH = (byte) 2;
                if (qVar3.emit(obj, this) != bVar) {
                    return b2Var;
                }
                return bVar;
            default:
                q qVar4 = this.CJ;
                Object[] objArr3 = (Object[]) this.CK;
                byte b88 = this.CH;
                if (b88 == 0) {
                    p51.j.F(obj);
                    Object obj10 = objArr3[0];
                    Object obj11 = objArr3[1];
                    this.CJ = null;
                    this.CK = null;
                    this.CG = qVar4;
                    this.CH = (byte) 1;
                    obj = ((p69.k) dVar).invoke(obj10, obj11, this);
                    if (obj != bVar) {
                    }
                    return bVar;
                }
                if (b88 != 1) {
                    if (b88 == 2) {
                        p51.j.F(obj);
                        return b2Var;
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qVar4 = this.CG;
                p51.j.F(obj);
                this.CJ = null;
                this.CK = null;
                this.CG = null;
                this.CH = (byte) 2;
                if (qVar4.emit(obj, this) != bVar) {
                    return b2Var;
                }
                return bVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bq(p58.f fVar, p51.d dVar, byte b) {
        super(3, fVar);
        this.CF = b;
        this.CL = dVar;
    }
}
