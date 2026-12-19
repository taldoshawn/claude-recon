package d08;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class cb {
    public static final cb CF;
    public static final cb CG;
    public static final cb CH;
    public static final /* synthetic */ cb[] CJ;
    public static final String a = "com.anthropic.claude.api.mcp.McpToolMaxPermission\n^\n^\n^\n^\nE";

    static {
        cb cbVar = new cb("UNKNOWN", 0);
        CF = cbVar;
        cb cbVar2 = new cb("ALLOW", 1);
        CG = cbVar2;
        cb cbVar3 = new cb("ASK", 2);
        cb cbVar4 = new cb("BLOCKED", 3);
        CH = cbVar4;
        CJ = new cb[]{cbVar, cbVar2, cbVar3, cbVar4};
    }

    public static cb[] values() {
        return (cb[]) CJ.clone();
    }
}
