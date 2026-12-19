package g86;

/* JADX INFO: loaded from: classes5.dex */
final class fr extends m3.bt {
    public final float CF;
    public final float CG;

    public fr(float f, float f22) {
        this.CF = f;
        this.CG = f22;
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
        if (!(obj instanceof fr)) {
            return false;
        }
        fr frVar = (fr) obj;
        return o6.h.F(this.CF, frVar.CF) && o6.h.F(this.CG, frVar.CG);
    }

    public final int hashCode() {
        return (Float.hashCode(this.CF) * 31) + Float.hashCode(this.CG);
    }

    @Override // m3.bt
    public final void update(j6.v vVar) {
        fs fsVar = (fs) vVar;
        fsVar.K3 = this.CF;
        fsVar.K4 = this.CG;
    }
}
