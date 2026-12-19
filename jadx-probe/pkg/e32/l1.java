package e32;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class l1 {
    public static final l1 CF;
    public static final l1 CG;
    public static final l1 CH;
    public static final /* synthetic */ l1[] CJ;

    static {
        l1 l1Var = new l1("Toolbar", 0);
        CF = l1Var;
        l1 l1Var2 = new l1("TapDictation", 1);
        CG = l1Var2;
        l1 l1Var3 = new l1("HoldDictation", 2);
        CH = l1Var3;
        CJ = new l1[]{l1Var, l1Var2, l1Var3};
    }

    public static l1[] values() {
        return (l1[]) CJ.clone();
    }
}
