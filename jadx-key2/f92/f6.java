package f92;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class f6 {
    public static final f6 CF;
    public static final f6 CG;
    public static final f6 CH;
    public static final f6 CJ;
    public static final /* synthetic */ f6[] CK;

    static {
        f6 f6Var = new f6("STALE", 0);
        CF = f6Var;
        f6 f6Var2 = new f6("RESUMED", 1);
        CG = f6Var2;
        f6 f6Var3 = new f6("RETIRED", 2);
        CH = f6Var3;
        f6 f6Var4 = new f6("REATTACHING", 3);
        CJ = f6Var4;
        CK = new f6[]{f6Var, f6Var2, f6Var3, f6Var4};
    }

    public static f6[] values() {
        return (f6[]) CK.clone();
    }
}
