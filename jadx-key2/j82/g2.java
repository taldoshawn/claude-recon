package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class g2 {
    public static final g2 CF;
    public static final g2 CG;
    public static final g2 CH;
    public static final /* synthetic */ g2[] CJ;

    static {
        g2 g2Var = new g2("Yes", 0);
        CF = g2Var;
        g2 g2Var2 = new g2("No", 1);
        CG = g2Var2;
        g2 g2Var3 = new g2("ToldItsEnding", 2);
        CH = g2Var3;
        CJ = new g2[]{g2Var, g2Var2, g2Var3};
    }

    public static g2[] values() {
        return (g2[]) CJ.clone();
    }
}
