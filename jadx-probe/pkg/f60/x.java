package f60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static final x CF;
    public static final x CG;
    public static final x CH;
    public static final /* synthetic */ x[] CJ;

    static {
        x xVar = new x("CACHE", 0);
        CF = xVar;
        x xVar2 = new x("PICTURE", 1);
        CG = xVar2;
        x xVar3 = new x("NETWORK", 2);
        CH = xVar3;
        CJ = new x[]{xVar, xVar2, xVar3};
    }

    public static x[] values() {
        return (x[]) CJ.clone();
    }
}
