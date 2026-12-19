package j82;

import d09.s6;

/* JADX INFO: loaded from: classes6.dex */
public final class dj implements dl {
    public final s6 B;
    public final g3 C;
    public final boolean D;
    public final boolean F;

    public dj(s6 s6Var, g3 g3Var, boolean z, boolean z8) {
        this.B = s6Var;
        this.C = g3Var;
        this.D = z;
        this.F = z8;
    }

    @Override // j82.dl
    public final g3 B() {
        return this.C;
    }

    public /* synthetic */ dj(s6 s6Var, int i) {
        this(s6Var, null, (i & 4) == 0, false);
    }
}
