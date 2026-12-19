package d08;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c9 {
    public static final c9 CF;
    public static final c9 CG;
    public static final c9 CH;
    public static final /* synthetic */ c9[] CJ;
    public static final String a = "com.anthropic.claude.api.mcp.McpToolApprovalOption\n^\n^\nperChat\nE";

    static {
        c9 c9Var = new c9("ONCE", 0);
        CF = c9Var;
        c9 c9Var2 = new c9("ALWAYS", 1);
        CG = c9Var2;
        c9 c9Var3 = new c9("PER_CHAT", 2);
        CH = c9Var3;
        CJ = new c9[]{c9Var, c9Var2, c9Var3};
    }

    public static c9[] values() {
        return (c9[]) CJ.clone();
    }
}
