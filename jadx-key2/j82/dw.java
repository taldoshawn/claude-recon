package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class dw {
    public static final dw CF;
    public static final dw CG;
    public static final dw CH;
    public static final /* synthetic */ dw[] CJ;

    static {
        dw dwVar = new dw("TokenWaits", 0);
        CF = dwVar;
        dw dwVar2 = new dw("ScreensOpen", 1);
        CG = dwVar2;
        dw dwVar3 = new dw("EndCountsAsLost", 2);
        CH = dwVar3;
        CJ = new dw[]{dwVar, dwVar2, dwVar3};
    }

    public static dw[] values() {
        return (dw[]) CJ.clone();
    }
}
