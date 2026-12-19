package e32;

/* JADX INFO: loaded from: classes.dex */
public final class nt extends p2 implements nm {
    public final ns B;
    public final String C;
    public final m6 D;

    public nt(ns nsVar, String str, m6 m6Var) {
        this.B = nsVar;
        this.C = str;
        this.D = m6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nt)) {
            return false;
        }
        nt ntVar = (nt) obj;
        return this.B.equals(ntVar.B) && p70.q.H(this.C, ntVar.C) && p70.q.H(this.D, ntVar.D);
    }

    public final int hashCode() {
        int iHashCode = this.B.hashCode() * 31;
        String str = this.C;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        m6 m6Var = this.D;
        return iHashCode2 + (m6Var != null ? m6Var.hashCode() : 0);
    }
}
