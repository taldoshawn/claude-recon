package e32;

/* JADX INFO: loaded from: classes.dex */
public final class hm {
    public final e37.j B;
    public final hl C;

    public hm(e37.j jVar, hl hlVar) {
        this.B = jVar;
        this.C = hlVar;
    }

    public final hf B() {
        hl hlVar = this.C;
        hh hhVar = hlVar instanceof hh ? (hh) hlVar : null;
        if (hhVar != null) {
            return hhVar.B();
        }
        return null;
    }

    public final String C() {
        String str = this.B.P;
        if (str == null) {
            return null;
        }
        k32.bp bpVar = new k32.bp(str);
        if (!(this.C instanceof hh)) {
            bpVar = null;
        }
        if (bpVar != null) {
            return bpVar.B;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm)) {
            return false;
        }
        hm hmVar = (hm) obj;
        return p70.q.H(this.B, hmVar.B) && this.C.equals(hmVar.C);
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + this.C.hashCode();
    }
}
