package f60;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 {
    public final boolean B;
    public final long C;
    public final d27.d D;
    public final String F;

    public g0(boolean z, long j, d27.d dVar, String str) {
        this.B = z;
        this.C = j;
        this.D = dVar;
        this.F = str;
    }

    public final String B() {
        return this.F;
    }

    public final long C() {
        return this.C;
    }

    public final d27.d D() {
        return this.D;
    }

    public final boolean F() {
        return this.B;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0030  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (this.B != g0Var.B || this.C != g0Var.C || !p70.q.H(this.D, g0Var.D)) {
            return false;
        }
        String str = g0Var.F;
        String str2 = this.F;
        if (str2 == null) {
            zEquals = true;
            if (str != null) {
                zEquals = false;
            }
        } else if (str != null) {
            zEquals = str2.equals(str);
        } else {
            zEquals = false;
        }
        return zEquals;
    }

    public final int hashCode() {
        int iH = d2.fn.H(Boolean.hashCode(this.B) * 31, 31, this.C);
        d27.d dVar = this.D;
        int iHashCode = (iH + (dVar != null ? dVar.hashCode() : 0)) * 31;
        String str = this.F;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public /* synthetic */ g0(boolean z, long j, d27.d dVar, int i) {
        this(z, j, (i & 4) != 0 ? null : dVar, (String) null);
    }

    public /* synthetic */ g0(long j, d27.d dVar, String str) {
        this(false, j, dVar, str);
    }
}
