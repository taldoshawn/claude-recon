package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class hh implements hl {
    public final hf CF;

    public hh(hf hfVar) {
        this.CF = hfVar;
    }

    public final hf B() {
        return this.CF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hh) && this.CF == ((hh) obj).CF;
    }

    public final int hashCode() {
        hf hfVar = this.CF;
        if (hfVar == null) {
            return 0;
        }
        return hfVar.hashCode();
    }

    public /* synthetic */ hh() {
        this(null);
    }
}
