package p93;

/* JADX INFO: loaded from: classes.dex */
public final class d6 implements ch {
    public final ch CF;
    public final p69.j CG;

    public d6(ch chVar, p69.j jVar) {
        this.CF = chVar;
        this.CG = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p93.p
    public final Object B(q qVar, p58.f fVar) {
        d5 d5Var;
        if (fVar instanceof d5) {
            d5Var = (d5) fVar;
            int i = d5Var.CH;
            if ((i & Integer.MIN_VALUE) != 0) {
                d5Var.CH = i - Integer.MIN_VALUE;
            } else {
                d5Var = new d5(this, fVar);
            }
        } else {
            d5Var = new d5(this, fVar);
        }
        Object obj = d5Var.CF;
        int i24 = d5Var.CH;
        if (i24 == 0) {
            p51.j.F(obj);
            d4 d4Var = new d4(qVar, this.CG);
            d5Var.CH = 1;
            Object objB = this.CF.B(d4Var, d5Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p51.j.F(obj);
        }
        o80.k.N();
        return null;
    }
}
