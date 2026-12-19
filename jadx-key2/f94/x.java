package f94;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class x {
    public static final x CF;
    public static final x CG;
    public static final x CH;
    public static final /* synthetic */ x[] CJ;

    static {
        x xVar = new x("APPLIED", 0);
        CF = xVar;
        x xVar2 = new x("PREDATES_A_TURN", 1);
        CG = xVar2;
        x xVar3 = new x("NOT_APPLIED", 2);
        CH = xVar3;
        CJ = new x[]{xVar, xVar2, xVar3};
    }

    public static x[] values() {
        return (x[]) CJ.clone();
    }
}
