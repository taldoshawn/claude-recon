package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 {
    public static final b0 CF;
    public static final b0 CG;
    public static final b0 CH;
    public static final /* synthetic */ b0[] CJ;
    public static final String a = "com.anthropic.claude.api.chat.ChatNeedsInputKind\n^\n^\n=\nE";

    static {
        b0 b0Var = new b0("PERMISSION", 0);
        CF = b0Var;
        b0 b0Var2 = new b0("QUESTION", 1);
        CG = b0Var2;
        b0 b0Var3 = new b0("UNKNOWN", 2);
        CH = b0Var3;
        CJ = new b0[]{b0Var, b0Var2, b0Var3};
    }

    public static b0[] values() {
        return (b0[]) CJ.clone();
    }
}
