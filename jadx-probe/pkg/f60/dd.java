package f60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class dd {
    public static final dd CF;
    public static final dd CG;
    public static final dd CH;
    public static final dd CJ;
    public static final dd CK;
    public static final dd CL;
    public static final /* synthetic */ dd[] CM;

    static {
        dd ddVar = new dd("IDLE", 0);
        CF = ddVar;
        dd ddVar2 = new dd("RUNNING", 1);
        CG = ddVar2;
        dd ddVar3 = new dd("WAITING_FOR_INPUT", 2);
        CH = ddVar3;
        dd ddVar4 = new dd("RECOVERING", 3);
        CJ = ddVar4;
        dd ddVar5 = new dd("ERROR", 4);
        CK = ddVar5;
        dd ddVar6 = new dd("UNKNOWN", 5);
        CL = ddVar6;
        CM = new dd[]{ddVar, ddVar2, ddVar3, ddVar4, ddVar5, ddVar6};
    }

    public static dd[] values() {
        return (dd[]) CM.clone();
    }

    public final boolean B() {
        int iOrdinal = ordinal();
        return iOrdinal == 0 || iOrdinal == 4;
    }

    public final boolean D() {
        int iOrdinal = ordinal();
        return iOrdinal == 1 || iOrdinal == 2;
    }
}
