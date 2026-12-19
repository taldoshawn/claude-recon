package f4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class bz {
    public static final bz CF;
    public static final bz CG;
    public static final bz CH;
    public static final /* synthetic */ bz[] CJ;

    static {
        bz bzVar = new bz("Cursor", 0);
        CF = bzVar;
        bz bzVar2 = new bz("SelectionStart", 1);
        CG = bzVar2;
        bz bzVar3 = new bz("SelectionEnd", 2);
        CH = bzVar3;
        CJ = new bz[]{bzVar, bzVar2, bzVar3};
    }

    public static bz[] values() {
        return (bz[]) CJ.clone();
    }
}
