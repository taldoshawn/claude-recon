package f60;

/* JADX INFO: loaded from: classes5.dex */
public final class h7 implements hb {
    public final String CF;

    public h7(String str) {
        this.CF = str;
    }

    public final String B() {
        return this.CF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h7) && p70.q.H(this.CF, ((h7) obj).CF);
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }

    public /* synthetic */ h7(String str, int i) {
        this(str);
    }
}
