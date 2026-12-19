package k67;

/* JADX INFO: loaded from: classes6.dex */
final class f1 extends m3.bt {
    public final Object CF;
    public final f5 CG;

    public f1(Object obj, f5 f5Var) {
        this.CF = obj;
        this.CG = f5Var;
    }

    @Override // m3.bt
    public final j6.v create() {
        f2 f2Var = new f2();
        f2Var.K3 = this.CF;
        f2Var.K4 = this.CG;
        return f2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f1) {
            f1 f1Var = (f1) obj;
            return p70.q.H(this.CF, f1Var.CF) && this.CG == f1Var.CG;
        }
        return false;
    }

    public final int hashCode() {
        return (this.CF.hashCode() * 31) + this.CG.hashCode();
    }

    @Override // m3.bt
    public final void update(j6.v vVar) {
        f2 f2Var = (f2) vVar;
        if (f2Var.K2) {
            f2Var.K4.D(f2Var);
        }
        Object obj = this.CF;
        f2Var.K3 = obj;
        f5 f5Var = this.CG;
        f2Var.K4 = f5Var;
        if (f2Var.K2) {
            f5Var.D.put(obj, f2Var);
        }
    }
}
