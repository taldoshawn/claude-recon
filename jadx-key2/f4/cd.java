package f4;

import d2.fn;

/* JADX INFO: loaded from: classes.dex */
public final class cd {
    public static final cd J = new cd(0, (Boolean) null, 0, 0, (Boolean) null, 127);
    public final int B;
    public final Boolean C;
    public final int D;
    public final int F;
    public final Boolean G;
    public final o1.c H;

    public /* synthetic */ cd(int i, Boolean bool, int i24, int i39, Boolean bool2, int i100) {
        this((i100 & 1) != 0 ? -1 : i, (i100 & 2) != 0 ? null : bool, (i100 & 4) != 0 ? 0 : i24, (i100 & 8) != 0 ? -1 : i39, (i100 & 32) != 0 ? null : bool2, (o1.c) null);
    }

    public static cd B(cd cdVar, int i) {
        Boolean bool = Boolean.TRUE;
        int i24 = (i & 1) != 0 ? cdVar.B : 3;
        if ((i & 2) != 0) {
            bool = cdVar.C;
        }
        int i39 = cdVar.D;
        int i100 = (i & 8) != 0 ? cdVar.F : 7;
        cdVar.getClass();
        cdVar.getClass();
        return new cd(i24, bool, i39, i100, (Boolean) null, (o1.c) null);
    }

    public final cd C(cd cdVar) {
        if (cdVar == null || cdVar.F() || cdVar.equals(this)) {
            return this;
        }
        if (F()) {
            return cdVar;
        }
        int i = this.B;
        n9.p pVar = new n9.p(i);
        if (i == -1) {
            pVar = null;
        }
        int i24 = pVar != null ? pVar.B : cdVar.B;
        Boolean bool = this.C;
        if (bool == null) {
            bool = cdVar.C;
        }
        int i39 = this.D;
        n9.q qVar = new n9.q(i39);
        if (i39 == 0) {
            qVar = null;
        }
        int i100 = qVar != null ? qVar.B : cdVar.D;
        int i101 = this.F;
        n9.m mVar = new n9.m(i101);
        if (i101 == -1) {
            mVar = null;
        }
        int i102 = mVar != null ? mVar.B : cdVar.F;
        Boolean bool2 = this.G;
        if (bool2 == null) {
            bool2 = cdVar.G;
        }
        o1.c cVar = this.H;
        if (cVar == null) {
            cVar = cdVar.H;
        }
        return new cd(i24, bool, i100, i102, bool2, cVar);
    }

    public final int D() {
        int i = this.F;
        n9.m mVar = new n9.m(i);
        if (i == -1) {
            mVar = null;
        }
        if (mVar != null) {
            return mVar.B;
        }
        return 1;
    }

    public final boolean F() {
        return this.B == -1 && this.C == null && this.D == 0 && this.F == -1 && this.G == null && this.H == null;
    }

    public final n9.n G(boolean z) {
        int i = this.B;
        n9.p pVar = new n9.p(i);
        if (i == -1) {
            pVar = null;
        }
        int i24 = pVar != null ? pVar.B : 0;
        Boolean bool = this.C;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        int i39 = this.D;
        n9.q qVar = new n9.q(i39);
        if (i39 == 0) {
            qVar = null;
        }
        int i100 = qVar != null ? qVar.B : 1;
        int iD = D();
        o1.c cVar = this.H;
        if (cVar == null) {
            cVar = o1.c.CH;
        }
        return new n9.n(z, i24, zBooleanValue, i100, iD, cVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd)) {
            return false;
        }
        cd cdVar = (cd) obj;
        return this.B == cdVar.B && p70.q.H(this.C, cdVar.C) && this.D == cdVar.D && this.F == cdVar.F && p70.q.H(this.G, cdVar.G) && p70.q.H(this.H, cdVar.H);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.B) * 31;
        Boolean bool = this.C;
        int iB1 = c68.p.B1(this.F, c68.p.B1(this.D, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.G;
        int iHashCode2 = (iB1 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        o1.c cVar = this.H;
        return iHashCode2 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        String strB = n9.p.B(this.B);
        String strB2 = n9.q.B(this.D);
        String strB3 = n9.m.B(this.F);
        StringBuilder sb = new StringBuilder("KeyboardOptions(capitalization=");
        sb.append(strB);
        sb.append(", autoCorrectEnabled=");
        sb.append(this.C);
        sb.append(", keyboardType=");
        fn.T(sb, strB2, ", imeAction=", strB3, ", platformImeOptions=nullshowKeyboardOnFocus=");
        sb.append(this.G);
        sb.append(", hintLocales=");
        sb.append(this.H);
        sb.append(")");
        return sb.toString();
    }

    public cd(int i, Boolean bool, int i24, int i39, Boolean bool2, o1.c cVar) {
        this.B = i;
        this.C = bool;
        this.D = i24;
        this.F = i39;
        this.G = bool2;
        this.H = cVar;
    }
}
