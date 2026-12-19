package d37;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class gr {
    public static final gr CF;
    public static final gr CG;
    public static final gr CH;
    public static final /* synthetic */ gr[] CJ;

    static {
        gr grVar = new gr("ALLOWED", 0);
        CF = grVar;
        gr grVar2 = new gr("ASK", 1);
        CG = grVar2;
        gr grVar3 = new gr("BLOCKED", 2);
        CH = grVar3;
        CJ = new gr[]{grVar, grVar2, grVar3};
    }

    public static gr[] values() {
        return (gr[]) CJ.clone();
    }
}
