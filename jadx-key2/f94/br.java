package f94;

/* JADX INFO: loaded from: classes5.dex */
public final class br implements c7 {
    public final String CF;

    public br(String str) {
        this.CF = str;
    }

    public final String B() {
        return this.CF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof br) && p70.q.H(this.CF, ((br) obj).CF);
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }

    public /* synthetic */ br(String str, int i) {
        this(str);
    }
}
