package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class d3 {
    public static final d3 CF;
    public static final d3 CG;
    public static final d3 CH;
    public static final d3 CJ;
    public static final /* synthetic */ d3[] CK;

    static {
        d3 d3Var = new d3("NotOffered", 0);
        CF = d3Var;
        d3 d3Var2 = new d3("Offered", 1);
        CG = d3Var2;
        d3 d3Var3 = new d3("Out", 2);
        CH = d3Var3;
        d3 d3Var4 = new d3("TryAgain", 3);
        CJ = d3Var4;
        CK = new d3[]{d3Var, d3Var2, d3Var3, d3Var4};
    }

    public static d3[] values() {
        return (d3[]) CK.clone();
    }
}
