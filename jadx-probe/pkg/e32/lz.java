package e32;

/* JADX INFO: loaded from: classes.dex */
public final class lz {
    public final String B;
    public final k26.s C;

    public lz(String str, k26.s sVar) {
        this.B = str;
        this.C = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz)) {
            return false;
        }
        lz lzVar = (lz) obj;
        return p70.q.H(this.B, lzVar.B) && p70.q.H(this.C, lzVar.C);
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + this.C.hashCode();
    }
}
