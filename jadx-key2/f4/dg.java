package f4;

/* JADX INFO: loaded from: classes2.dex */
public final class dg implements m1.bn {
    public final d3 CF;
    public final int CG;
    public final n9.bb CH;
    public final p69.b CJ;

    public dg(d3 d3Var, int i, n9.bb bbVar, p69.b bVar) {
        this.CF = d3Var;
        this.CG = i;
        this.CH = bbVar;
        this.CJ = bVar;
    }

    @Override // m1.bn
    public final m1.c8 BR(m1.cc ccVar, m1.c6 c6Var, long j) {
        m1.d2 d2VarBM = c6Var.BM(o6.b.C(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(d2VarBM.CG, o6.b.L(j));
        return ccVar.C7(d2VarBM.CF, iMin, p52.bb.CF, new d44.d(this, d2VarBM, iMin, (byte) 21));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dg) {
            dg dgVar = (dg) obj;
            if (this.CF == dgVar.CF && this.CG == dgVar.CG && this.CH.equals(dgVar.CH) && p70.q.H(this.CJ, dgVar.CJ)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.CJ.hashCode() + ((this.CH.hashCode() + c68.p.B1(this.CG, this.CF.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.CF + ", cursorOffset=" + this.CG + ", transformedText=" + this.CH + ", textLayoutResultProvider=" + this.CJ + ")";
    }
}
