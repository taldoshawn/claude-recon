package d27;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {
    public final int CF;
    public final com.anthropic.claude.api.errors.b CG;
    public final p80.j CH;
    public final b0 CJ;

    public b(int i, com.anthropic.claude.api.errors.b bVar, p80.j jVar, b0 b0Var) {
        this.CF = i;
        this.CG = bVar;
        this.CH = jVar;
        this.CJ = b0Var;
    }

    public static b B(b bVar, int i) {
        return new b(i, bVar.CG, bVar.CH, bVar.CJ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.CF == bVar.CF && p70.q.H(this.CG, bVar.CG) && p70.q.H(this.CH, bVar.CH) && p70.q.H(this.CJ, bVar.CJ);
    }

    public final int hashCode() {
        int iHashCode = ((Integer.hashCode(this.CF) * 31) + this.CG.hashCode()) * 31;
        p80.j jVar = this.CH;
        int iHashCode2 = ((jVar != null ? Long.hashCode(jVar.CF) : 0) + iHashCode) * 31;
        this.CJ.getClass();
        return iHashCode2;
    }

    public final String toString() {
        return "Error(code=" + this.CF + ", error=" + this.CG + ")";
    }

    public b(int i, com.anthropic.claude.api.errors.b bVar, p80.j jVar, int i24) {
        this(i, bVar, (i24 & 4) != 0 ? null : jVar, b0.B);
    }
}
