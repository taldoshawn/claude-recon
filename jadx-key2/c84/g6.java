package c84;

/* JADX INFO: loaded from: classes.dex */
public final class g6 extends g51.c {
    public static final String a = "com.anthropic.claude.api.chat.TextAttachment\nid\nfile_name\nfile_size\nfile_type\nextracted_content\nlabel_line\nclient_from_device\ncnVÔ?Ë:T:I:TeTNn?TNzZ";
    public final String B;
    public final String C;
    public final int D;
    public final String F;
    public final String G;
    public final String H;
    public final boolean J;

    public /* synthetic */ g6(String str, int i, String str2, String str3, String str4, int i24) {
        this(null, str, i, str2, (i24 & 16) != 0 ? "" : str3, (i24 & 32) != 0 ? null : str4, false);
    }

    public static g6 B38(g6 g6Var, String str, String str2, String str3, String str4, boolean z, int i) {
        if ((i & 1) != 0) {
            str = g6Var.B;
        }
        if ((i & 2) != 0) {
            str2 = g6Var.C;
        }
        int i24 = g6Var.D;
        if ((i & 8) != 0) {
            str3 = g6Var.F;
        }
        if ((i & 16) != 0) {
            str4 = g6Var.G;
        }
        String str5 = (i & 32) != 0 ? g6Var.H : null;
        if ((i & 64) != 0) {
            z = g6Var.J;
        }
        g6Var.getClass();
        return new g6(str, str2, i24, str3, str4, str5, z);
    }

    public g6(String str, String str2, int i, String str3, String str4, String str5, boolean z) {
        this.B = str;
        this.C = str2;
        this.D = i;
        this.F = str3;
        this.G = str4;
        this.H = str5;
        this.J = z;
    }
}
