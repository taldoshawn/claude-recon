package d08;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class bj {
    public static final bj CF;
    public static final bj CG;
    public static final bj CH;
    public static final /* synthetic */ bj[] CJ;
    public static final String a = "com.anthropic.claude.api.mcp.McpAuthStatus\n^\n^\n^\n^\n^\n^\n^\nE";

    static {
        bj bjVar = new bj("UNKNOWN", 0);
        CF = bjVar;
        bj bjVar2 = new bj("NOT_REQUIRED", 1);
        bj bjVar3 = new bj("AUTHENTICATED", 2);
        CG = bjVar3;
        bj bjVar4 = new bj("AUTH_REQUIRED", 3);
        CH = bjVar4;
        CJ = new bj[]{bjVar, bjVar2, bjVar3, bjVar4, new bj("TOKEN_INVALID", 4), new bj("REFRESH_FAILED", 5), new bj("MANAGED_AUTH_FAILED", 6)};
    }

    public static bj[] values() {
        return (bj[]) CJ.clone();
    }
}
