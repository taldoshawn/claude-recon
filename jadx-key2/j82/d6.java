package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class d6 {
    public static final d6 CF;
    public static final d6 CG;
    public static final d6 CH;
    public static final d6 CJ;
    public static final /* synthetic */ d6[] CK;

    static {
        d6 d6Var = new d6("Idle", 0);
        CF = d6Var;
        d6 d6Var2 = new d6("Requesting", 1);
        CG = d6Var2;
        d6 d6Var3 = new d6("InTheScreens", 2);
        CH = d6Var3;
        d6 d6Var4 = new d6("Failed", 3);
        CJ = d6Var4;
        CK = new d6[]{d6Var, d6Var2, d6Var3, d6Var4};
    }

    public static d6[] values() {
        return (d6[]) CK.clone();
    }
}
