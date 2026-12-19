package p92;

/* JADX INFO: loaded from: classes2.dex */
public final class t {
    public static final s C = new s();
    public final Object B;

    public /* synthetic */ t(Object obj) {
        this.B = obj;
    }

    public static final Throwable B(Object obj) {
        r rVar = obj instanceof r ? (r) obj : null;
        if (rVar != null) {
            return rVar.B;
        }
        return null;
    }

    public static final Object C(Object obj) {
        if (obj instanceof s) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            return p70.q.H(this.B, ((t) obj).B);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.B;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.B;
        if (obj instanceof r) {
            return ((r) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
