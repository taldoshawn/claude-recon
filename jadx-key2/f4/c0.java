package f4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 {
    public static final c0 CF;
    public static final c0 CG;
    public static final c0 CH;
    public static final /* synthetic */ c0[] CJ;

    static {
        c0 c0Var = new c0("None", 0);
        CF = c0Var;
        c0 c0Var2 = new c0("Selection", 1);
        CG = c0Var2;
        c0 c0Var3 = new c0("Cursor", 2);
        CH = c0Var3;
        CJ = new c0[]{c0Var, c0Var2, c0Var3};
    }

    public static c0[] values() {
        return (c0[]) CJ.clone();
    }
}
