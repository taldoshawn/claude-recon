package d27;

/* JADX INFO: loaded from: classes.dex */
public final class f implements g {
    public final int CF;
    public final Object CG;

    public f(int i, Object obj) {
        this.CF = i;
        this.CG = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.CF == fVar.CF && p70.q.H(this.CG, fVar.CG);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.CF) * 31;
        Object obj = this.CG;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }
}
