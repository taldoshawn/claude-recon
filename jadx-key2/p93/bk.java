package p93;

/* JADX INFO: loaded from: classes7.dex */
public final class bk implements q {
    public final /* synthetic */ p70.b5 CF;
    public final /* synthetic */ byte CG;
    public final /* synthetic */ q CH;
    public final /* synthetic */ Object CJ;

    /* JADX WARN: Multi-variable type inference failed */
    public bk(p70.b5 b5Var, int i, q qVar, Object obj) {
        this.CF = b5Var;
        this.CG = i;
        this.CH = qVar;
        this.CJ = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        bj bjVar;
        if (fVar instanceof bj) {
            bjVar = (bj) fVar;
            int i = bjVar.CH;
            if ((i & Integer.MIN_VALUE) != 0) {
                bjVar.CH = i - Integer.MIN_VALUE;
            } else {
                bjVar = new bj(this, fVar);
            }
        } else {
            bjVar = new bj(this, fVar);
        }
        Object obj2 = bjVar.CF;
        int i24 = bjVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (i24 != 0) {
            if (i24 == 1) {
                p51.j.F(obj2);
                return b2Var;
            }
            if (i24 == 2) {
                p51.j.F(obj2);
                return b2Var;
            }
            p99.d.Q("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        p51.j.F(obj2);
        p70.b5 b5Var = this.CF;
        int i39 = b5Var.CF + 1;
        b5Var.CF = i39;
        p59.b bVar = p59.b.CF;
        byte b = this.CG;
        q qVar = this.CH;
        if (i39 < b) {
            bjVar.CH = 1;
            return qVar.emit(obj, bjVar) == bVar ? bVar : b2Var;
        }
        bjVar.CH = 2;
        v.B3(qVar, obj, this.CJ, bjVar);
        return bVar;
    }
}
