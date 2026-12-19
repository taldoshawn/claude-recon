package f60;

/* JADX INFO: loaded from: classes5.dex */
public final class d7 implements d8 {
    public final String CF;
    public final f88.cw CG;

    public d7(String str, f88.cw cwVar) {
        this.CF = str;
        this.CG = cwVar;
    }

    public final f88.cw B() {
        return this.CG;
    }

    public final String C() {
        return this.CF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d7)) {
            return false;
        }
        d7 d7Var = (d7) obj;
        return p70.q.H(this.CF, d7Var.CF) && p70.q.H(this.CG, d7Var.CG);
    }

    public final int hashCode() {
        int iHashCode = this.CF.hashCode() * 31;
        f88.cw cwVar = this.CG;
        return iHashCode + (cwVar != null ? cwVar.hashCode() : 0);
    }

    public /* synthetic */ d7(String str) {
        this(str, null);
    }
}
