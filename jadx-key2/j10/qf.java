package j10;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class qf {
    public static final qf CF;
    public static final qf CG;
    public static final qf CH;
    public static final qf CJ;
    public static final /* synthetic */ qf[] CK;

    static {
        qf qfVar = new qf("TAKEN_BACK", 0);
        CF = qfVar;
        qf qfVar2 = new qf("TOO_LATE", 1);
        CG = qfVar2;
        qf qfVar3 = new qf("UNKNOWN", 2);
        CH = qfVar3;
        qf qfVar4 = new qf("FAILED", 3);
        CJ = qfVar4;
        CK = new qf[]{qfVar, qfVar2, qfVar3, qfVar4};
    }

    public static qf[] values() {
        return (qf[]) CK.clone();
    }
}
