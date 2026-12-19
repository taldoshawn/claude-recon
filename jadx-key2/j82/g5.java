package j82;

import d09.t8;

/* JADX INFO: loaded from: classes5.dex */
public final class g5 extends g51.c implements g7 {
    public final String JX;
    public final g3 JZ;
    public final boolean K0;
    public final g4 K1;

    public g5(String str, g3 g3Var, boolean z, g4 g4Var) {
        this.JX = str;
        this.JZ = g3Var;
        this.K0 = z;
        this.K1 = g4Var;
    }

    @Override // g51.c
    public final Object B37() {
        String str = this.JX;
        t8 t8Var = str != null ? new t8(str) : null;
        g3 g3Var = this.JZ;
        return new Object[]{t8Var, g3Var != null ? Integer.valueOf(g3Var.ordinal() + 1) : null, Boolean.valueOf(this.K0), this.K1};
    }

    public final String toString() {
        return "ScreensEnd.Closed";
    }

    public /* synthetic */ g5(String str, g3 g3Var, g4 g4Var, int i) {
        this(str, g3Var, false, (i & 8) != 0 ? null : g4Var);
    }
}
