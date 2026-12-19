package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class dn {
    public static final dn CF;
    public static final dn CG;
    public static final dn CH;
    public static final dn CJ;
    public static final dn CK;
    public static final dn CL;
    public static final /* synthetic */ dn[] CM;

    static {
        dn dnVar = new dn("None", 0);
        CF = dnVar;
        dn dnVar2 = new dn("Once", 1);
        CG = dnVar2;
        dn dnVar3 = new dn("AndAfterASecondLook", 2);
        CH = dnVar3;
        dn dnVar4 = new dn("AndAfterTwoLooks", 3);
        CJ = dnVar4;
        dn dnVar5 = new dn("LaterOnly", 4);
        CK = dnVar5;
        dn dnVar6 = new dn("WhenTheStatusEnds", 5);
        CL = dnVar6;
        CM = new dn[]{dnVar, dnVar2, dnVar3, dnVar4, dnVar5, dnVar6};
    }

    public static dn[] values() {
        return (dn[]) CM.clone();
    }
}
