package f89;

/* JADX INFO: loaded from: classes.dex */
public final class z {
    public final String B;
    public final x C;

    public z(String str, x xVar) {
        this.B = str;
        this.C = xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return p70.q.H(this.B, zVar.B) && this.C == zVar.C;
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + this.C.hashCode();
    }
}
