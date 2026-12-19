package f94;

import d2.fn;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements p {
    public final c CF;
    public final boolean CG;
    public final boolean CH;
    public final boolean CJ;

    public m(c cVar, boolean z, boolean z8, boolean z10) {
        this.CF = cVar;
        this.CG = z;
        this.CH = z8;
        this.CJ = z10;
    }

    public static m B(m mVar, c cVar, boolean z, boolean z8, int i) {
        if ((i & 1) != 0) {
            cVar = mVar.CF;
        }
        if ((i & 2) != 0) {
            z = mVar.CG;
        }
        if ((i & 4) != 0) {
            z8 = mVar.CH;
        }
        return new m(cVar, z, z8, (i & 8) != 0 ? mVar.CJ : true);
    }

    @Override // f94.p
    public final p CP(c cVar) {
        return B(this, cVar, false, false, 14);
    }

    @Override // f94.p
    public final c FQ() {
        return this.CF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return p70.q.H(this.CF, mVar.CF) && this.CG == mVar.CG && this.CH == mVar.CH && this.CJ == mVar.CJ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.CJ) + fn.J(fn.J(this.CF.hashCode() * 31, 31, this.CG), 31, this.CH);
    }
}
