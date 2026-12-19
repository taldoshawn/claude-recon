package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class dp {
    public static final dp CF;
    public static final dp CG;
    public static final dp CH;
    public static final dp CJ;
    public static final /* synthetic */ dp[] CK;

    static {
        dp dpVar = new dp("Person", 0);
        CF = dpVar;
        dp dpVar2 = new dp("SavesCancel", 1);
        CG = dpVar2;
        dp dpVar3 = new dp("App", 2);
        CH = dpVar3;
        dp dpVar4 = new dp("Answer", 3);
        CJ = dpVar4;
        CK = new dp[]{dpVar, dpVar2, dpVar3, dpVar4};
    }

    public static dp[] values() {
        return (dp[]) CK.clone();
    }
}
