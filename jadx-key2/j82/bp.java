package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class bp {
    public static final bp CF;
    public static final bp CG;
    public static final bp CH;
    public static final bp CJ;
    public static final bp CK;
    public static final bp CL;
    public static final bp CM;
    public static final bp CN;
    public static final /* synthetic */ bp[] CP;

    static {
        bp bpVar = new bp("NotOffered", 0);
        CF = bpVar;
        bp bpVar2 = new bp("Offered", 1);
        CG = bpVar2;
        bp bpVar3 = new bp("Waits", 2);
        CH = bpVar3;
        bp bpVar4 = new bp("Out", 3);
        CJ = bpVar4;
        bp bpVar5 = new bp("TryAgain", 4);
        CK = bpVar5;
        bp bpVar6 = new bp("Unheard", 5);
        CL = bpVar6;
        bp bpVar7 = new bp("Taken", 6);
        CM = bpVar7;
        bp bpVar8 = new bp("Over", 7);
        CN = bpVar8;
        CP = new bp[]{bpVar, bpVar2, bpVar3, bpVar4, bpVar5, bpVar6, bpVar7, bpVar8};
    }

    public static bp[] values() {
        return (bp[]) CP.clone();
    }
}
