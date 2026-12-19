package e32;

/* JADX INFO: loaded from: classes.dex */
public final class nc extends p2 implements ng {
    public final c78.d B;

    public nc(c78.d dVar) {
        this.B = dVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof nc) && this.B.equals(((nc) obj).B);
        }
        return true;
    }

    public final int hashCode() {
        return this.B.hashCode();
    }
}
