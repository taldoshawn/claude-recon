package f94;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bx implements bm {
    public final List CF;
    public final String CG;
    public final Long CH;

    public bx(Long l, String str, List list) {
        this.CF = list;
        this.CG = str;
        this.CH = l;
    }

    public final String B() {
        return this.CG;
    }

    public final List C() {
        return this.CF;
    }

    public final Long D() {
        return this.CH;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx)) {
            return false;
        }
        bx bxVar = (bx) obj;
        return p70.q.H(this.CF, bxVar.CF) && p70.q.H(this.CG, bxVar.CG) && p70.q.H(this.CH, bxVar.CH);
    }

    public final int hashCode() {
        int iF = e8.l.F(this.CF.hashCode() * 31, 31, this.CG);
        Long l = this.CH;
        return iF + (l != null ? l.hashCode() : 0);
    }
}
