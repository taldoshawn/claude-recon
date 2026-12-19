package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c8 {
    public static final c8 CF;
    public static final c8 CG;
    public static final c8 CH;
    public static final c8 CJ;
    public static final c8 CK;
    public static final /* synthetic */ c8[] CL;
    public static final String a = "com.anthropic.claude.api.chat.FailureKind\ne";

    static {
        c8 c8Var = new c8("GENERIC", 0);
        CF = c8Var;
        c8 c8Var2 = new c8("OVERLOADED", 1);
        CG = c8Var2;
        c8 c8Var3 = new c8("SERVER_ERROR", 2);
        CH = c8Var3;
        c8 c8Var4 = new c8("CONTENT_FILTER_BLOCKED", 3);
        CJ = c8Var4;
        c8 c8Var5 = new c8("MODEL_NOT_AVAILABLE", 4);
        CK = c8Var5;
        CL = new c8[]{c8Var, c8Var2, c8Var3, c8Var4, c8Var5};
    }

    public static c8[] values() {
        return (c8[]) CL.clone();
    }
}
