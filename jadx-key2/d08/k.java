package d08;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final k CF;
    public static final k CG;
    public static final k CH;
    public static final k CJ;
    public static final k CK;
    public static final k CL;
    public static final k CM;
    public static final /* synthetic */ k[] CN;
    public static final String a = "com.anthropic.claude.api.mcp.CaiMcpFlag\n^\n^\n^\n^\n^\n^\n^\nE";

    static {
        k kVar = new k("UNKNOWN", 0);
        CF = kVar;
        k kVar2 = new k("AUTO_ACCEPT_PERMISSIONS", 1);
        CG = kVar2;
        k kVar3 = new k("HIDE_TOOL_CHROME_IN_CHAT", 2);
        CH = kVar3;
        k kVar4 = new k("HIDE_FROM_CONNECTORS_LIST", 3);
        CJ = kVar4;
        k kVar5 = new k("SESSION_AUTHENTICATED", 4);
        CK = kVar5;
        k kVar6 = new k("NATIVE_SURFACE", 5);
        CL = kVar6;
        k kVar7 = new k("CHAT_ONLY", 6);
        CM = kVar7;
        CN = new k[]{kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7};
    }

    public static k[] values() {
        return (k[]) CN.clone();
    }
}
