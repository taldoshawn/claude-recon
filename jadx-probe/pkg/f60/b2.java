package f60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class b2 {
    public static final b2 CF;
    public static final b2 CG;
    public static final b2 CH;
    public static final /* synthetic */ b2[] CJ;

    static {
        b2 b2Var = new b2("DONE", 0);
        CF = b2Var;
        b2 b2Var2 = new b2("FAULTED", 1);
        CG = b2Var2;
        b2 b2Var3 = new b2("PARENT_MISSING", 2);
        CH = b2Var3;
        CJ = new b2[]{b2Var, b2Var2, b2Var3};
    }

    public static b2[] values() {
        return (b2[]) CJ.clone();
    }
}
