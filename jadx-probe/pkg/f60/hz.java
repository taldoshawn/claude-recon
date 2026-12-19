package f60;

/* JADX INFO: loaded from: classes4.dex */
public final class hz implements j1 {
    public final Object CF;

    public hz(Object obj) {
        this.CF = obj;
    }

    public final Object B() {
        return this.CF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hz) && p70.q.H(this.CF, ((hz) obj).CF);
    }

    public final int hashCode() {
        Object obj = this.CF;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
