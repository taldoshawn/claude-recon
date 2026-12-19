package f4;

/* JADX INFO: loaded from: classes2.dex */
public final class cc {
    public static final cc C = new cc(63, null);
    public final p69.g B;

    public cc(int i, p69.g gVar) {
        this.B = (i & 1) != 0 ? null : gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cc) {
            return this.B == ((cc) obj).B;
        }
        return false;
    }

    public final int hashCode() {
        p69.g gVar = this.B;
        return (gVar != null ? gVar.hashCode() : 0) * 28629151;
    }
}
