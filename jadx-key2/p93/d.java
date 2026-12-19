package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends k {
    public final p69.j CL;

    public d(p69.j jVar, p58.k kVar, int i, int i24) {
        super(jVar, kVar, i, i24, (byte) 0);
        this.CL = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p93.k, p94.f
    public final Object K(p92.b0 b0Var, p58.f fVar) {
        c cVar;
        if (fVar instanceof c) {
            cVar = (c) fVar;
            int i = cVar.CJ;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.CJ = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, fVar);
            }
        } else {
            cVar = new c(this, fVar);
        }
        Object obj = cVar.CG;
        int i24 = cVar.CJ;
        if (i24 == 0) {
            p51.j.F(obj);
            cVar.CF = b0Var;
            cVar.CJ = 1;
            Object objK = super.K(b0Var, cVar);
            Object obj2 = p59.b.CF;
            if (objK == obj2) {
                return obj2;
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b0Var = cVar.CF;
            p51.j.F(obj);
        }
        if (((p92.z) b0Var).CK.B8()) {
            return p51.b2.B;
        }
        p99.d.Q("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // p93.k, p94.f
    public final p94.f L(p58.k kVar, int i, int i24) {
        return new d(this.CL, kVar, i, i24);
    }
}
