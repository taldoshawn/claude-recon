package j10;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class pp {
    public static final pp CF;
    public static final pp CG;
    public static final pp CH;
    public static final /* synthetic */ pp[] CJ;

    static {
        pp ppVar = new pp("NEWEST", 0);
        CF = ppVar;
        pp ppVar2 = new pp("RELOAD", 1);
        CG = ppVar2;
        pp ppVar3 = new pp("OLDER", 2);
        CH = ppVar3;
        CJ = new pp[]{ppVar, ppVar2, ppVar3};
    }

    public static pp[] values() {
        return (pp[]) CJ.clone();
    }
}
