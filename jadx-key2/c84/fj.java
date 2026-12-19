package c84;

/* JADX INFO: loaded from: classes.dex */
public final class fj extends g51.c {
    public static final String a = "com.anthropic.claude.api.chat.StepsMark\nmarked\nopening_message_id\nreply_has_words\nfile_preview\nCzZnVÈ?ÇzZn?#0";
    public final boolean B;
    public final String C;
    public final boolean D;
    public final String F;
    public boolean JX;
    public boolean JZ;
    public boolean K0;

    public /* synthetic */ fj(String str, String str2, boolean z, int i, boolean z8, boolean z10) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z8, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z10, (i & 32) == 0, false);
    }

    public static fj B38(fj fjVar, String str, boolean z, boolean z8, int i) {
        boolean z10 = fjVar.B;
        String str2 = fjVar.C;
        boolean z11 = fjVar.D;
        if ((i & 8) != 0) {
            str = fjVar.F;
        }
        boolean z12 = fjVar.JX;
        if ((i & 32) != 0) {
            z = fjVar.JZ;
        }
        if ((i & 64) != 0) {
            z8 = fjVar.K0;
        }
        fjVar.getClass();
        return new fj(z10, str2, z11, str, z12, z, z8);
    }

    public static Object a(int i, Object obj) {
        if (i != -1) {
            return new c77.h();
        }
        fj fjVar = (fj) obj;
        fjVar.JX = false;
        fjVar.JZ = false;
        fjVar.K0 = false;
        return null;
    }

    @Override // g51.c
    public final Object B37() {
        Boolean boolValueOf = Boolean.valueOf(this.B);
        String str = this.C;
        return new Object[]{boolValueOf, str != null ? new k32.d5(str) : null, Boolean.valueOf(this.D), this.F, Boolean.valueOf(this.JX), Boolean.valueOf(this.JZ), Boolean.valueOf(this.K0)};
    }

    public final String toString() {
        return "██";
    }

    public fj(boolean z, String str, boolean z8, String str2, boolean z10, boolean z11, boolean z12) {
        this.B = z;
        this.C = str;
        this.D = z8;
        this.F = str2;
        this.JX = z10;
        this.JZ = z11;
        this.K0 = z12;
    }
}
