package k95;

import java.util.ArrayList;
import java.util.List;
import m90.jm;

/* JADX INFO: loaded from: classes6.dex */
public final class ft extends p48.n {
    public static final fs CP = new fs(3, p70.b8.B(ft.class), null, 2, null, 0);
    public final fz CJ;
    public final List CK;
    public final List CL;
    public final List CM;
    public final List CN;

    public ft(fz fzVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, q41.p pVar) {
        super(CP, pVar);
        this.CJ = fzVar;
        this.CK = jm.Z(arrayList);
        this.CL = jm.Z(arrayList2);
        this.CM = jm.Z(arrayList3);
        this.CN = jm.Z(arrayList4);
    }

    public final List D() {
        return this.CM;
    }

    public final fz F() {
        return this.CJ;
    }

    public final List G() {
        return this.CK;
    }

    public final List H() {
        return this.CN;
    }

    public final List J() {
        return this.CL;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ft)) {
            return false;
        }
        ft ftVar = (ft) obj;
        return p70.q.H(C(), ftVar.C()) && this.CJ == ftVar.CJ && this.CK.equals(ftVar.CK) && this.CL.equals(ftVar.CL) && this.CM.equals(ftVar.CM) && this.CN.equals(ftVar.CN);
    }

    public final int hashCode() {
        int i = this.CH;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.CN.hashCode() + e8.l.G(e8.l.G(e8.l.G((this.CJ.hashCode() + (C().hashCode() * 37)) * 37, 37, this.CK), 37, this.CL), 37, this.CM);
        this.CH = iHashCode;
        return iHashCode;
    }
}
