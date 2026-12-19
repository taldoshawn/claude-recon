package e32;

/* JADX INFO: loaded from: classes.dex */
public final class f9 implements p93.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p93.cg CG;
    public final /* synthetic */ k0 CH;

    public /* synthetic */ f9(p93.cg cgVar, k0 k0Var, byte b) {
        this.CF = b;
        this.CG = cgVar;
        this.CH = k0Var;
    }

    @Override // p93.p
    public final Object B(p93.q qVar, p58.f fVar) {
        switch (this.CF) {
            case 0:
                return J(qVar, new d98.n5(this, fVar, (byte) 22));
            default:
                return K(qVar, new d98.n5(this, fVar, (byte) 28));
        }
    }

    public Object J(p93.q qVar, d98.n5 n5Var) {
        p51.j.F(n5Var.CG);
        if (!n5Var.CH) {
            f8 f8Var = new f8(qVar, this.CH, (byte) 0);
            n5Var.CH = true;
            Object objB = this.CG.B(f8Var, n5Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object K(p93.q qVar, d98.n5 n5Var) {
        p51.j.F(n5Var.CG);
        if (!n5Var.CH) {
            f8 f8Var = new f8(qVar, this.CH, (byte) 1);
            n5Var.CH = true;
            Object objB = this.CG.B(f8Var, n5Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
