package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class cg implements p, f {
    public final p69.j CF;

    public cg(p69.j jVar) {
        this.CF = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p93.p
    public final Object B(q qVar, p58.f fVar) {
        b bVar;
        p94.x xVar;
        if (fVar instanceof b) {
            bVar = (b) fVar;
            int i = bVar.CJ;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.CJ = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, fVar);
            }
        } else {
            bVar = new b(this, fVar);
        }
        Object obj = bVar.CG;
        int i24 = bVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (i24 != 0) {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xVar = bVar.CF;
            try {
                p51.j.F(obj);
                xVar.releaseIntercepted();
                return b2Var;
            } catch (Throwable th) {
                th = th;
                xVar.releaseIntercepted();
                throw th;
            }
        }
        p51.j.F(obj);
        xVar = new p94.x(qVar, bVar.getContext());
        try {
            bVar.CF = xVar;
            bVar.CJ = 1;
            try {
                Object objInvoke = this.CF.invoke(xVar, bVar);
                p59.b bVar2 = p59.b.CF;
                if (objInvoke != bVar2) {
                    objInvoke = b2Var;
                }
                if (objInvoke == bVar2) {
                    return bVar2;
                }
                xVar.releaseIntercepted();
                return b2Var;
            } catch (Throwable th2) {
                th = th2;
                xVar.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
