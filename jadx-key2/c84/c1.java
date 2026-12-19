package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class c1 {
    public static final c1 CF;
    public static final c1 CG;
    public static final /* synthetic */ c1[] CH;
    public static final String a = "com.anthropic.claude.api.chat.CustomizationKind\nSKILL\nPLUGIN\nE";

    static {
        c1 c1Var = new c1("SKILL", 0);
        CF = c1Var;
        c1 c1Var2 = new c1("PLUGIN", 1);
        CG = c1Var2;
        CH = new c1[]{c1Var, c1Var2};
    }

    public static c1[] values() {
        return (c1[]) CH.clone();
    }
}
