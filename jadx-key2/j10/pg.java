package j10;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class pg {
    public static final pg CF;
    public static final pg CG;
    public static final pg CH;
    public static final pg CJ;
    public static final /* synthetic */ pg[] CK;

    static {
        pg pgVar = new pg("WHOLE", 0);
        CF = pgVar;
        pg pgVar2 = new pg("TOO_LARGE", 1);
        CG = pgVar2;
        pg pgVar3 = new pg("MISSING", 2);
        CH = pgVar3;
        pg pgVar4 = new pg("FAILED", 3);
        CJ = pgVar4;
        CK = new pg[]{pgVar, pgVar2, pgVar3, pgVar4};
    }

    public static pg[] values() {
        return (pg[]) CK.clone();
    }
}
