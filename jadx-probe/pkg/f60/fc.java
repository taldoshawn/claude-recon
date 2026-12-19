package f60;

/* JADX INFO: loaded from: classes.dex */
public final class fc {
    public final p80.g B;
    public final boolean C;
    public final b D;
    public final g0 F;

    public fc(p80.g gVar, boolean z, b bVar, g0 g0Var) {
        this.B = gVar;
        this.C = z;
        this.D = bVar;
        this.F = g0Var;
    }

    public static fc B(fc fcVar, p80.g gVar, b bVar, g0 g0Var, int i) {
        if ((i & 1) != 0) {
            gVar = fcVar.B;
        }
        boolean z = fcVar.C;
        if ((i & 4) != 0) {
            bVar = fcVar.D;
        }
        if ((i & 8) != 0) {
            g0Var = fcVar.F;
        }
        return new fc(gVar, z, bVar, g0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc)) {
            return false;
        }
        fc fcVar = (fc) obj;
        return p70.q.H(this.B, fcVar.B) && this.C == fcVar.C && p70.q.H(this.D, fcVar.D) && p70.q.H(this.F, fcVar.F);
    }

    public final int hashCode() {
        int iJ = d2.fn.J(this.B.hashCode() * 31, 31, this.C);
        b bVar = this.D;
        int iHashCode = (iJ + (bVar != null ? bVar.hashCode() : 0)) * 31;
        g0 g0Var = this.F;
        return iHashCode + (g0Var != null ? g0Var.hashCode() : 0);
    }
}
