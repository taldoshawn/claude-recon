package c17;

/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public String B;
    public c08.bc_ C;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return p70.q.H(this.B, wVar.B) && this.C == wVar.C;
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + this.C.hashCode();
    }

    public final String toString() {
        return "IdAndState(id=" + this.B + ", state=" + this.C + ")";
    }
}
