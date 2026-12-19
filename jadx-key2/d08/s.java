package d08;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static final s CF;
    public static final s CG;
    public static final s CH;
    public static final s CJ;
    public static final /* synthetic */ s[] CK;
    public static final String a = "com.anthropic.claude.api.mcp.ConnectorOrigin\n^\n^\n^\n^\nE";

    static {
        s sVar = new s("UNKNOWN", 0);
        CF = sVar;
        s sVar2 = new s("DIRECTORY", 1);
        CG = sVar2;
        s sVar3 = new s("CUSTOM", 2);
        CH = sVar3;
        s sVar4 = new s("ANTHROPIC", 3);
        CJ = sVar4;
        CK = new s[]{sVar, sVar2, sVar3, sVar4};
    }

    public static s[] values() {
        return (s[]) CK.clone();
    }
}
