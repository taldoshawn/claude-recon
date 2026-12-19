package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class c6 {
    public static final c6 CF;
    public static final c6 CG;
    public static final c6 CH;
    public static final /* synthetic */ c6[] CJ;

    static {
        c6 c6Var = new c6("Waits", 0);
        CF = c6Var;
        c6 c6Var2 = new c6("MayBeFinished", 1);
        CG = c6Var2;
        c6 c6Var3 = new c6("IsOver", 2);
        CH = c6Var3;
        CJ = new c6[]{c6Var, c6Var2, c6Var3};
    }

    public static c6[] values() {
        return (c6[]) CJ.clone();
    }
}
