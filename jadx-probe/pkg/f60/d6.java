package f60;

/* JADX INFO: loaded from: classes5.dex */
public final class d6 implements d8 {
    public final f88.cw CF;
    public final boolean CG;

    public d6(f88.cw cwVar, boolean z) {
        this.CF = cwVar;
        this.CG = z;
    }

    public final f88.cw B() {
        return this.CF;
    }

    public final boolean C() {
        return this.CG;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d6)) {
            return false;
        }
        d6 d6Var = (d6) obj;
        return p70.q.H(this.CF, d6Var.CF) && this.CG == d6Var.CG;
    }

    public final int hashCode() {
        return (this.CF.hashCode() * 31) + Boolean.hashCode(this.CG);
    }

    public /* synthetic */ d6(f88.cw cwVar) {
        this(cwVar, false);
    }
}
