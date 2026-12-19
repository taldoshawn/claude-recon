package d08;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class cg {
    public static final cg CF;
    public static final cg CG;
    public static final cg CH;
    public static final cg CJ;
    public static final /* synthetic */ cg[] CK;
    public static final /* synthetic */ p61.c CL;

    static {
        cg cgVar = new cg("ALLOW", 0);
        CF = cgVar;
        cg cgVar2 = new cg("ASK", 1);
        CG = cgVar2;
        cg cgVar3 = new cg("ALWAYS_ASK", 2);
        CH = cgVar3;
        cg cgVar4 = new cg("BLOCKED", 3);
        CJ = cgVar4;
        cg[] cgVarArr = {cgVar, cgVar2, cgVar3, cgVar4};
        CK = cgVarArr;
        CL = new p61.c(cgVarArr);
    }

    public static cg[] values() {
        return (cg[]) CK.clone();
    }
}
