package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class d4 implements q {
    public final q CF;
    public final p69.j CG;

    public d4(q qVar, p69.j jVar) {
        this.CF = qVar;
        this.CG = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(p58.f fVar) throws Throwable {
        d3 d3Var;
        p94.x xVar;
        if (fVar instanceof d3) {
            d3Var = (d3) fVar;
            int i = d3Var.CJ;
            if ((i & Integer.MIN_VALUE) != 0) {
                d3Var.CJ = i - Integer.MIN_VALUE;
            } else {
                d3Var = new d3(this, fVar);
            }
        } else {
            d3Var = new d3(this, fVar);
        }
        Object obj = d3Var.CG;
        int i24 = d3Var.CJ;
        p51.b2 b2Var = p51.b2.B;
        q qVar = this.CF;
        p59.b bVar = p59.b.CF;
        if (i24 != 0) {
            if (i24 != 1) {
                if (i24 == 2) {
                    p51.j.F(obj);
                    return b2Var;
                }
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xVar = d3Var.CF;
            try {
                p51.j.F(obj);
                xVar.releaseIntercepted();
                if (qVar instanceof d4) {
                    d3Var.CF = null;
                    d3Var.CJ = 2;
                    if (((d4) qVar).B(d3Var) == bVar) {
                    }
                }
                return b2Var;
            } catch (Throwable th) {
                th = th;
                xVar.releaseIntercepted();
                throw th;
            }
        }
        p51.j.F(obj);
        xVar = new p94.x(qVar, d3Var.getContext());
        try {
            p69.j jVar = this.CG;
            d3Var.CF = xVar;
            d3Var.CJ = 1;
            if (jVar.invoke(xVar, d3Var) != bVar) {
                xVar.releaseIntercepted();
                if (qVar instanceof d4) {
                    d3Var.CF = null;
                    d3Var.CJ = 2;
                    if (((d4) qVar).B(d3Var) == bVar) {
                    }
                }
                return b2Var;
            }
        } catch (Throwable th2) {
            th = th2;
            xVar.releaseIntercepted();
            throw th;
        }
        return bVar;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        return this.CF.emit(obj, fVar);
    }
}
