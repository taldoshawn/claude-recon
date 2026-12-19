package d71;

/* JADX INFO: loaded from: classes5.dex */
public final class qv extends p60.l implements p69.k {
    public final /* synthetic */ byte CF;
    public byte CG;
    public /* synthetic */ p93.q CH;
    public /* synthetic */ boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qv(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CF = b;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p93.q qVar = (p93.q) obj;
        Boolean bool = (Boolean) obj2;
        int i = 3;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                qv qvVar = new qv((byte) 0, i, (p58.f) obj3);
                qvVar.CH = qVar;
                qvVar.CJ = zBooleanValue;
                return qvVar.invokeSuspend(b2Var);
            default:
                boolean zBooleanValue2 = bool.booleanValue();
                qv qvVar2 = new qv((byte) 1, i, (p58.f) obj3);
                qvVar2.CH = qVar;
                qvVar2.CJ = zBooleanValue2;
                return qvVar2.invokeSuspend(b2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Boolean bool;
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                p93.q qVar = this.CH;
                boolean z = this.CJ;
                p51.j.F(obj);
                byte b44 = this.CG;
                if (b44 != 0) {
                    if (b44 == 1) {
                        bool = Boolean.FALSE;
                        this.CH = null;
                        this.CJ = z;
                        this.CG = (byte) 2;
                        if (qVar.emit(bool, this) == bVar) {
                            return bVar;
                        }
                    }
                } else if (z) {
                    long j = qw.B;
                    this.CH = qVar;
                    this.CJ = z;
                    this.CG = (byte) 1;
                    if (p90.b9.W(j, this) == bVar) {
                        return bVar;
                    }
                    bool = Boolean.FALSE;
                    this.CH = null;
                    this.CJ = z;
                    this.CG = (byte) 2;
                    if (qVar.emit(bool, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            default:
                p93.q qVar2 = this.CH;
                boolean z8 = this.CJ;
                p51.j.F(obj);
                byte b56 = this.CG;
                if (b56 != 0) {
                    if (b56 == 1) {
                        this.CH = null;
                        this.CJ = z8;
                        this.CG = (byte) 2;
                        if (qVar2.emit(b2Var, this) == bVar) {
                            return bVar;
                        }
                    }
                } else if (z8) {
                    long j30 = f16.fq.Q;
                    this.CH = qVar2;
                    this.CJ = z8;
                    this.CG = (byte) 1;
                    if (p90.b9.W(j30, this) == bVar) {
                        return bVar;
                    }
                    this.CH = null;
                    this.CJ = z8;
                    this.CG = (byte) 2;
                    if (qVar2.emit(b2Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
        }
    }
}
