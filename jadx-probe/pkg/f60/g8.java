package f60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class g8 {
    public static final g8 CF;
    public static final g8 CG;
    public static final g8 CH;
    public static final g8 CJ;
    public static final /* synthetic */ g8[] CK;

    static {
        g8 g8Var = new g8("NONE", 0);
        CF = g8Var;
        g8 g8Var2 = new g8("AVAILABLE", 1);
        CG = g8Var2;
        g8 g8Var3 = new g8("LOADING", 2);
        CH = g8Var3;
        g8 g8Var4 = new g8("UNAVAILABLE", 3);
        CJ = g8Var4;
        CK = new g8[]{g8Var, g8Var2, g8Var3, g8Var4};
    }

    public static g8[] values() {
        return (g8[]) CK.clone();
    }
}
