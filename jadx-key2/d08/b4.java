package d08;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class b4 {
    public static final b4 CF;
    public static final b4 CG;
    public static final b4 CH;
    public static final /* synthetic */ b4[] CJ;
    public static final String a = "com.anthropic.claude.api.mcp.DirectoryServerVerifiedTier\n^\n^\n^\n=\nE";

    static {
        b4 b4Var = new b4("ANTHROPIC", 0);
        CF = b4Var;
        b4 b4Var2 = new b4("PARTNER", 1);
        CG = b4Var2;
        b4 b4Var3 = new b4("COMMUNITY", 2);
        b4 b4Var4 = new b4("UNKNOWN", 3);
        CH = b4Var4;
        CJ = new b4[]{b4Var, b4Var2, b4Var3, b4Var4};
    }

    public static b4[] values() {
        return (b4[]) CJ.clone();
    }
}
