package k67;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements e4.cz {
    public final e4.cz CF;
    public final e4.cz CG;

    public d0(e4.cz czVar, e4.cz czVar2) {
        this.CF = czVar;
        this.CG = czVar2;
    }

    @Override // e4.cz
    public final float G3(o6.r rVar) {
        return this.CF.G3(rVar) + this.CG.G3(rVar) + 0.0f;
    }

    @Override // e4.cz
    public final float GT() {
        return this.CF.GT() + this.CG.GT() + 0.0f;
    }

    @Override // e4.cz
    public final float JP(o6.r rVar) {
        return this.CF.JP(rVar) + this.CG.JP(rVar) + 0.0f;
    }

    @Override // e4.cz
    public final float X6() {
        return this.CF.X6() + this.CG.X6() + 0.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return p70.q.H(this.CF, d0Var.CF) && p70.q.H(this.CG, d0Var.CG);
    }

    public final int hashCode() {
        return (this.CF.hashCode() * 31) + this.CG.hashCode();
    }
}
