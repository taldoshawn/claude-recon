package j10;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class f5 {
    public static final f5 CF;
    public static final f5 CG;
    public static final f5 CH;
    public static final f5 CJ;
    public static final f5 CK;
    public static final f5 CL;
    public static final f5 CM;
    public static final f5 CN;
    public static final f5 CP;
    public static final f5 JX;
    public static final f5 JZ;
    public static final f5 K0;
    public static final /* synthetic */ f5[] K1;

    static {
        f5 f5Var = new f5("FORBIDDEN", 0);
        CF = f5Var;
        f5 f5Var2 = new f5("UNAVAILABLE", 1);
        CG = f5Var2;
        f5 f5Var3 = new f5("NETWORK_POLICY", 2);
        CH = f5Var3;
        f5 f5Var4 = new f5("HOST_INELIGIBLE", 3);
        CJ = f5Var4;
        f5 f5Var5 = new f5("REQUEST_GONE", 4);
        CK = f5Var5;
        f5 f5Var6 = new f5("REQUEST_EXPIRED", 5);
        CL = f5Var6;
        f5 f5Var7 = new f5("REQUEST_PAST_SCAN_LIMIT", 6);
        CM = f5Var7;
        f5 f5Var8 = new f5("REQUEST_SUPERSEDED", 7);
        CN = f5Var8;
        f5 f5Var9 = new f5("ENVIRONMENT_NOT_EDITABLE", 8);
        CP = f5Var9;
        f5 f5Var10 = new f5("PROFILE_SHARED", 9);
        JX = f5Var10;
        f5 f5Var11 = new f5("HOST_ALREADY_COVERED", 10);
        JZ = f5Var11;
        f5 f5Var12 = new f5("NOT_SAVEABLE", 11);
        K0 = f5Var12;
        K1 = new f5[]{f5Var, f5Var2, f5Var3, f5Var4, f5Var5, f5Var6, f5Var7, f5Var8, f5Var9, f5Var10, f5Var11, f5Var12};
    }

    public static f5[] values() {
        return (f5[]) K1.clone();
    }
}
