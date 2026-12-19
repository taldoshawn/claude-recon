package f60;

/* JADX INFO: loaded from: classes.dex */
public final class fr implements fv {
    public final x CF;
    public final boolean CG;

    public fr(x xVar, boolean z) {
        this.CF = xVar;
        this.CG = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fr)) {
            return false;
        }
        fr frVar = (fr) obj;
        return this.CF == frVar.CF && this.CG == frVar.CG;
    }

    public final int hashCode() {
        x xVar = this.CF;
        return ((xVar != null ? xVar.hashCode() : 0) * 31) + Boolean.hashCode(this.CG);
    }
}
