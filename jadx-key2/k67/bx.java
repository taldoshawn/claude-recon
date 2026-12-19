package k67;

/* JADX INFO: loaded from: classes2.dex */
public final class bx implements c0 {
    public final String CF;

    public bx(String str) {
        this.CF = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bx) && p70.q.H(this.CF, ((bx) obj).CF);
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }
}
