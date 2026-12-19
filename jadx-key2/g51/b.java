package g51;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public final transient int CF;
    public final transient String CG;

    public b(int i, String str) {
        this.CF = i;
        this.CG = str;
    }

    public final boolean equals(Object obj) {
        return obj != null && obj.getClass() == getClass();
    }

    public final int hashCode() {
        return this.CF;
    }

    public String toString() {
        return String.valueOf(this.CG);
    }
}
