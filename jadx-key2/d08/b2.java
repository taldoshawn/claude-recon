package d08;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class b2 {
    public static final b2 CF;
    public static final /* synthetic */ b2[] CG;
    public static final String a = "com.anthropic.claude.api.mcp.DirectoryServerType\n^\n^\nE";

    static {
        b2 b2Var = new b2("REMOTE", 0);
        CF = b2Var;
        CG = new b2[]{b2Var, new b2("LOCAL", 1)};
    }

    public static b2[] values() {
        return (b2[]) CG.clone();
    }
}
