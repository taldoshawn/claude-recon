package k51;

/* JADX INFO: loaded from: classes2.dex */
final class fq extends m3.bt {
    public final fx CF;
    public final p69.b CG;

    public fq(fx fxVar, p69.b bVar) {
        this.CF = fxVar;
        this.CG = bVar;
    }

    @Override // m3.bt
    public final j6.v create() {
        fs fsVar = new fs();
        fsVar.K3 = this.CF;
        fsVar.K4 = this.CG;
        return fsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq)) {
            return false;
        }
        fq fqVar = (fq) obj;
        return p70.q.H(this.CF, fqVar.CF) && p70.q.H(this.CG, fqVar.CG);
    }

    public final int hashCode() {
        return (this.CF.hashCode() * 31) + this.CG.hashCode();
    }

    @Override // m3.bt
    public final void update(j6.v vVar) {
        fs fsVar = (fs) vVar;
        boolean zRemove = fsVar.K3.L.remove(fsVar);
        fx fxVar = this.CF;
        if (zRemove) {
            fxVar.L.add(fsVar);
        }
        fsVar.K3 = fxVar;
        fsVar.K4 = this.CG;
    }
}
