package c84;

/* JADX INFO: loaded from: classes3.dex */
public final class fx implements g3 {
    public final String CF;

    public fx(String str) {
        this.CF = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof fx) && this.CF.equals(((fx) obj).CF);
        }
        return true;
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }
}
