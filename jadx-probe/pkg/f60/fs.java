package f60;

/* JADX INFO: loaded from: classes.dex */
public final class fs implements fv {
    public final boolean CF;
    public final fk CG;

    public /* synthetic */ fs(fk fkVar, int i) {
        this((i & 2) != 0 ? null : fkVar, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs)) {
            return false;
        }
        fs fsVar = (fs) obj;
        return this.CF == fsVar.CF && this.CG == fsVar.CG;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.CF) * 31;
        fk fkVar = this.CG;
        return iHashCode + (fkVar != null ? fkVar.hashCode() : 0);
    }

    public fs(fk fkVar, boolean z) {
        this.CF = z;
        this.CG = fkVar;
    }
}
