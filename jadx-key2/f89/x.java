package f89;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class x {
    public static final x CF;
    public static final x CG;
    public static final x CH;
    public static final x CJ;
    public static final /* synthetic */ x[] CK;

    static {
        x xVar = new x("NotTool", 0);
        CF = xVar;
        x xVar2 = new x("Thinking", 1);
        CG = xVar2;
        x xVar3 = new x("VisibleTool", 2);
        CH = xVar3;
        x xVar4 = new x("HiddenTool", 3);
        CJ = xVar4;
        CK = new x[]{xVar, xVar2, xVar3, xVar4};
    }

    public static x[] values() {
        return (x[]) CK.clone();
    }
}
