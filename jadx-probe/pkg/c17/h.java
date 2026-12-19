package c17;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public final String B;
    public final Long C;

    public h(Long l, String str) {
        this.B = str;
        this.C = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.B.equals(hVar.B) && this.C.equals(hVar.C);
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + this.C.hashCode();
    }

    public final String toString() {
        return "Preference(key=" + this.B + ", value=" + this.C + ")";
    }
}
