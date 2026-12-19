package f92;

import d37.k6;

/* JADX INFO: loaded from: classes5.dex */
public final class f1 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ f3 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f1(f3 f3Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = f3Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        f3 f3Var = this.CK;
        byte b44 = 1;
        byte b56 = 0;
        byte b78 = 4;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                m06.d dVar = (m06.d) ((cj) f3Var.CF).G.D;
                this.CJ = true;
                Object objBP = dVar.BP(this);
                return objBP == bVar ? bVar : objBP;
            case 1:
                cj cjVar = (cj) f3Var.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    k6 k6Var = new k6(p90.b9.M(cjVar.P, null, 4, new f1(f3Var, b56), 1), (byte) 6);
                    this.CJ = true;
                    obj = p90.b9.C1(30L, k6Var, this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                cjVar.L(new f0(f3Var, p70.q.H(obj, Boolean.TRUE)));
                return b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                k58.bd bdVarB2 = p93.v.B2(g10.b.F(new dx(f3Var, (byte) 3)), 1);
                f2 f2Var = new f2(f3Var, b56);
                this.CJ = true;
                return bdVarB2.B(f2Var, this) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                k58.bd bdVarB3 = p93.v.B2(g10.b.F(new dx(f3Var, b78)), 1);
                f2 f2Var2 = new f2(f3Var, b44);
                this.CJ = true;
                return bdVarB3.B(f2Var2, this) == bVar ? bVar : b2Var;
        }
    }
}
