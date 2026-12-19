package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class h2 extends g51.c {
    public static final String a = "com.anthropic.claude.app.RipplingGardenAction\nid\ntitle\ndestructive\nrole\nc:T:TzZn?T";
    public final String B;
    public final String C;
    public final boolean D;
    public final String F;

    public h2(String str, String str2, String str3, boolean z) {
        this.B = str;
        this.C = str2;
        this.D = z;
        this.F = str3;
    }

    public static h2 B38(h2 h2Var, String str) {
        return new h2(h2Var.B, str, h2Var.F, h2Var.D);
    }

    public final String B39() {
        return this.F;
    }

    public final String getId() {
        return this.B;
    }

    public final String getTitle() {
        return this.C;
    }
}
