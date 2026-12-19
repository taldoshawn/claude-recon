package f60;

import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class fk {
    public static final Set CF;
    public static final fk CG;
    public static final fk CH;
    public static final fk CJ;
    public static final fk CK;
    public static final fk CL;
    public static final fk CM;
    public static final /* synthetic */ fk[] CN;

    static {
        fk fkVar = new fk("NOT_FOUND", 0);
        CG = fkVar;
        fk fkVar2 = new fk("REFUSED", 1);
        CH = fkVar2;
        fk fkVar3 = new fk("FREE_PLAN_PROJECT_LIMIT", 2);
        CJ = fkVar3;
        fk fkVar4 = new fk("REGION_UNAVAILABLE", 3);
        CK = fkVar4;
        fk fkVar5 = new fk("OFFLINE", 4);
        CL = fkVar5;
        fk fkVar6 = new fk("UNKNOWN", 5);
        CM = fkVar6;
        CN = new fk[]{fkVar, fkVar2, fkVar3, fkVar4, fkVar5, fkVar6};
        CF = p52.t.D9(new Integer[]{401, 429});
    }

    public static fk[] values() {
        return (fk[]) CN.clone();
    }
}
