package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public byte CJ;
    public final /* synthetic */ n CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(n nVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        d3.g gVarG;
        Float f;
        d3.ck ckVar;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        n nVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                byte b44 = this.CJ;
                if (b44 != 0) {
                    if (b44 != 1) {
                        if (b44 == 2) {
                        }
                        nVar.X.setValue(Boolean.FALSE);
                        return b2Var;
                    }
                    gVarG = nVar.G();
                    f = new Float(0.0f);
                    ckVar = s.B;
                    this.CJ = (byte) 3;
                    if (d3.g.C(gVarG, f, ckVar, null, null, this, 12) == bVar) {
                        return bVar;
                    }
                    nVar.X.setValue(Boolean.FALSE);
                    return b2Var;
                }
                this.CJ = (byte) 1;
                obj = s.H(40, this);
                if (obj == bVar) {
                    return bVar;
                }
                long j = ((p80.j) obj).CF;
                this.CJ = (byte) 2;
                if (p90.b9.W(j, this) == bVar) {
                    return bVar;
                }
                gVarG = nVar.G();
                f = new Float(0.0f);
                ckVar = s.B;
                this.CJ = (byte) 3;
                if (d3.g.C(gVarG, f, ckVar, null, null, this, 12) == bVar) {
                    return bVar;
                }
                nVar.X.setValue(Boolean.FALSE);
                return b2Var;
            default:
                p51.j.F(obj);
                byte b56 = this.CJ;
                if (b56 != 0) {
                    if (b56 == 1) {
                    }
                    nVar.S.setValue(Boolean.FALSE);
                    return b2Var;
                }
                d3.d9 d9Var = s.G;
                int i = d9Var.CF + d9Var.CG;
                this.CJ = (byte) 1;
                obj = s.H(i, this);
                if (obj == bVar) {
                    return bVar;
                }
                long j30 = ((p80.j) obj).CF;
                this.CJ = (byte) 2;
                if (p90.b9.W(j30, this) == bVar) {
                    return bVar;
                }
                nVar.S.setValue(Boolean.FALSE);
                return b2Var;
        }
    }
}
