package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class d5 {
    public static final d5 CF;
    public static final d5 CG;
    public static final d5 CH;
    public static final d5 CJ;
    public static final d5 CK;
    public static final d5 CL;
    public static final d5 CM;
    public static final d5 CN;
    public static final d5 CP;
    public static final d5 JX;
    public static final /* synthetic */ d5[] JZ;

    static {
        d5 d5Var = new d5("Completed", 0);
        CF = d5Var;
        d5 d5Var2 = new d5("StoppedByPerson", 1);
        CG = d5Var2;
        d5 d5Var3 = new d5("KeptEveryBank", 2);
        CH = d5Var3;
        d5 d5Var4 = new d5("NotFinished", 3);
        CJ = d5Var4;
        d5 d5Var5 = new d5("TemporaryProblem", 4);
        CK = d5Var5;
        d5 d5Var6 = new d5("BankLimit", 5);
        CL = d5Var6;
        d5 d5Var7 = new d5("Other", 6);
        CM = d5Var7;
        d5 d5Var8 = new d5("DifferentLogin", 7);
        CN = d5Var8;
        d5 d5Var9 = new d5("CouldNotCheck", 8);
        CP = d5Var9;
        d5 d5Var10 = new d5("RanOut", 9);
        JX = d5Var10;
        JZ = new d5[]{d5Var, d5Var2, d5Var3, d5Var4, d5Var5, d5Var6, d5Var7, d5Var8, d5Var9, d5Var10};
    }

    public static d5[] values() {
        return (d5[]) JZ.clone();
    }
}
