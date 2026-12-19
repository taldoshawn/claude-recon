package j10;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class d9 {
    public static final d9 CF;
    public static final d9 CG;
    public static final d9 CH;
    public static final d9 CJ;
    public static final d9 CK;
    public static final /* synthetic */ d9[] CL;

    static {
        d9 d9Var = new d9("Opens", 0);
        CF = d9Var;
        d9 d9Var2 = new d9("ClosedToOtherChats", 1);
        CG = d9Var2;
        d9 d9Var3 = new d9("Offline", 2);
        CH = d9Var3;
        d9 d9Var4 = new d9("NotFound", 3);
        CJ = d9Var4;
        d9 d9Var5 = new d9("Unknown", 4);
        CK = d9Var5;
        CL = new d9[]{d9Var, d9Var2, d9Var3, d9Var4, d9Var5};
    }

    public static d9[] values() {
        return (d9[]) CL.clone();
    }
}
