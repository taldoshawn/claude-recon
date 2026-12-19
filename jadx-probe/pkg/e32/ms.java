package e32;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ms {
    public static final ms CF;
    public static final ms CG;
    public static final ms CH;
    public static final ms CJ;
    public static final /* synthetic */ ms[] CK;

    static {
        ms msVar = new ms("Waiting", 0);
        CF = msVar;
        ms msVar2 = new ms("Holding", 1);
        CG = msVar2;
        ms msVar3 = new ms("Restoring", 2);
        CH = msVar3;
        ms msVar4 = new ms("Settled", 3);
        CJ = msVar4;
        CK = new ms[]{msVar, msVar2, msVar3, msVar4};
    }

    public static ms[] values() {
        return (ms[]) CK.clone();
    }
}
