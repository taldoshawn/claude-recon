package k67;

/* JADX INFO: loaded from: classes6.dex */
final class bd extends m3.bt {
    public final Object CF;
    public final f5 CG;

    public bd(Object obj, f5 f5Var) {
        this.CF = obj;
        this.CG = f5Var;
    }

    @Override // m3.bt
    public final j6.v create() {
        bf bfVar = new bf();
        bfVar.K3 = this.CF;
        bfVar.K4 = this.CG;
        return bfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bd) {
            bd bdVar = (bd) obj;
            return this.CF.equals(bdVar.CF) && this.CG == bdVar.CG;
        }
        return false;
    }

    public final int hashCode() {
        return (this.CF.hashCode() * 31) + this.CG.hashCode();
    }

    @Override // m3.bt
    public final void update(j6.v vVar) {
        bf bfVar = (bf) vVar;
        if (bfVar.K2) {
            f5 f5Var = bfVar.K4;
            f5Var.F.remove(bfVar);
            if (f5Var.T == bfVar) {
                f5Var.T = null;
                f5Var.F();
            }
        }
        bfVar.K3 = this.CF;
        f5 f5Var2 = this.CG;
        bfVar.K4 = f5Var2;
        if (bfVar.K2) {
            f5Var2.F.add(bfVar);
        }
    }
}
