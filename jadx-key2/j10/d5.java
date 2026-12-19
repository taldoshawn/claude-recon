package j10;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class d5 {
    public static final d5 CF;
    public static final d5 CG;
    public static final d5 CH;
    public static final /* synthetic */ d5[] CJ;

    static {
        d5 d5Var = new d5("STORED", 0);
        CF = d5Var;
        d5 d5Var2 = new d5("NONE", 1);
        CG = d5Var2;
        d5 d5Var3 = new d5("FAILED", 2);
        CH = d5Var3;
        CJ = new d5[]{d5Var, d5Var2, d5Var3};
    }

    public static d5[] values() {
        return (d5[]) CJ.clone();
    }
}
