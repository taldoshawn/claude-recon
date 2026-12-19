package f60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class gr {
    public static final gr CF;
    public static final gr CG;
    public static final /* synthetic */ gr[] CH;

    static {
        gr grVar = new gr("RETRY", 0);
        CF = grVar;
        gr grVar2 = new gr("RELOAD", 1);
        CG = grVar2;
        CH = new gr[]{grVar, grVar2};
    }

    public static gr[] values() {
        return (gr[]) CH.clone();
    }
}
