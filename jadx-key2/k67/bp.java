package k67;

/* JADX INFO: loaded from: classes2.dex */
final class bp extends m3.bt {
    public final float CF;
    public final e4.cz CG;

    public bp(float f, e4.cz czVar) {
        this.CF = f;
        this.CG = czVar;
    }

    @Override // m3.bt
    public final j6.v create() {
        bq bqVar = new bq();
        bqVar.K3 = this.CF;
        bqVar.K4 = this.CG;
        return bqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp)) {
            return false;
        }
        bp bpVar = (bp) obj;
        return o6.h.F(this.CF, bpVar.CF) && p70.q.H(this.CG, bpVar.CG);
    }

    public final int hashCode() {
        return (Float.hashCode(this.CF) * 31) + this.CG.hashCode();
    }

    @Override // m3.bt
    public final void update(j6.v vVar) {
        bq bqVar = (bq) vVar;
        bqVar.K3 = this.CF;
        bqVar.K4 = this.CG;
    }
}
