package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class g3 {
    public static final g3 CF;
    public static final g3 CG;
    public static final g3 CH;
    public static final g3 CJ;
    public static final /* synthetic */ g3[] CK;

    static {
        g3 g3Var = new g3("Success", 0);
        CF = g3Var;
        g3 g3Var2 = new g3("Exit", 1);
        CG = g3Var2;
        g3 g3Var3 = new g3("NotSaid", 2);
        CH = g3Var3;
        g3 g3Var4 = new g3("ClosedByTheSystem", 3);
        CJ = g3Var4;
        CK = new g3[]{g3Var, g3Var2, g3Var3, g3Var4};
    }

    public static g3[] values() {
        return (g3[]) CK.clone();
    }
}
