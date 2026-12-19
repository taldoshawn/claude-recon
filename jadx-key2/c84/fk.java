package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class fk {
    public static final fk CF;
    public static final fk CG;
    public static final fk CH;
    public static final fk CJ;
    public static final /* synthetic */ fk[] CK;
    public static final /* synthetic */ p61.c CL;

    static {
        fk fkVar = new fk("NONE", 0);
        CF = fkVar;
        fk fkVar2 = new fk("MARKED", 1);
        CG = fkVar2;
        fk fkVar3 = new fk("UNMARKED", 2);
        CH = fkVar3;
        fk fkVar4 = new fk("UNSETTLED", 3);
        CJ = fkVar4;
        fk[] fkVarArr = {fkVar, fkVar2, fkVar3, fkVar4};
        CK = fkVarArr;
        CL = new p61.c(fkVarArr);
    }

    public static fk[] values() {
        return (fk[]) CK.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "██";
    }
}
