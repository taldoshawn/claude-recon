package k67;

/* JADX INFO: loaded from: classes.dex */
public final class gk implements f4.cp {
    public final long CF;
    public final float CG;
    public final int CH;

    public gk(float f, int i, long j) {
        this.CF = j;
        this.CG = f;
        this.CH = i;
    }

    @Override // f4.cp
    public final long PN(g7.d dVar, long j, n4.l lVar) {
        long j30 = this.CF;
        float fH = dVar.C(j, j30).C.B.H();
        if (fH > o6.b.M(j)) {
            long jBD = dVar.BD(dVar.C4(j30) * this.CG);
            long jBD2 = dVar.BD((dVar.C4(j30) * o6.b.M(j)) / fH);
            while (true) {
                o6.p.J(jBD2, jBD);
                if (Float.compare(o6.t.D(jBD2), o6.t.D(jBD)) <= 0 || dVar.C(j, jBD2).C.B.H() <= o6.b.M(j)) {
                    break;
                }
                jBD2 = o6.p.W(4294967296L, o6.t.D(jBD2) - 0.25f);
            }
            o6.p.J(jBD2, jBD);
            if (Float.compare(o6.t.D(jBD2), o6.t.D(jBD)) > 0) {
                return jBD2;
            }
            if (d2.fn.X(this.CH) == 0 || dVar.C(j, jBD).C.B.H() <= o6.b.M(j)) {
                return jBD;
            }
        }
        return j30;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gk)) {
            return false;
        }
        gk gkVar = (gk) obj;
        return o6.t.B(this.CF, gkVar.CF) && Float.compare(this.CG, gkVar.CG) == 0 && this.CH == gkVar.CH;
    }

    @Override // f4.cp
    public final int hashCode() {
        return d2.fn.X(this.CH) + d2.fn.G(Long.hashCode(this.CF) * 31, this.CG, 31);
    }

    public final String toString() {
        String strD = p70.b8.B(gk.class).D();
        return strD == null ? "" : strD;
    }
}
