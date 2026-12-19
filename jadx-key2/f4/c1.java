package f4;

import d55.lh;

/* JADX INFO: loaded from: classes2.dex */
public final class c1 implements m1.bn {
    public final d3 CF;
    public final int CG;
    public final n9.bb CH;
    public final p69.b CJ;

    public c1(d3 d3Var, int i, n9.bb bbVar, p69.b bVar) {
        this.CF = d3Var;
        this.CG = i;
        this.CH = bbVar;
        this.CJ = bVar;
    }

    @Override // m1.bn
    public final m1.c8 BR(m1.cc ccVar, m1.c6 c6Var, long j) {
        long jC = j;
        if (c6Var.BJ(o6.b.L(j)) >= o6.b.M(j)) {
            jC = o6.b.C(j, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        m1.d2 d2VarBM = c6Var.BM(jC);
        int iMin = Math.min(d2VarBM.CF, o6.b.M(j));
        return ccVar.C7(iMin, d2VarBM.CG, p52.bb.CF, new lh(this, ccVar, d2VarBM, iMin, (byte) 10));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c1) {
            c1 c1Var = (c1) obj;
            if (this.CF == c1Var.CF && this.CG == c1Var.CG && this.CH.equals(c1Var.CH) && p70.q.H(this.CJ, c1Var.CJ)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.CJ.hashCode() + ((this.CH.hashCode() + c68.p.B1(this.CG, this.CF.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.CF + ", cursorOffset=" + this.CG + ", transformedText=" + this.CH + ", textLayoutResultProvider=" + this.CJ + ")";
    }
}
