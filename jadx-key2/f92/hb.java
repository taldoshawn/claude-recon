package f92;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class hb {
    public static final hb CF;
    public static final hb CG;
    public static final hb CH;
    public static final hb CJ;
    public static final hb CK;
    public static final hb CL;
    public static final /* synthetic */ hb[] CM;

    static {
        hb hbVar = new hb("APPLIED", 0);
        CF = hbVar;
        hb hbVar2 = new hb("FOUND_NOTHING", 1);
        CG = hbVar2;
        hb hbVar3 = new hb("SHOWN", 2);
        CH = hbVar3;
        hb hbVar4 = new hb("REFUSED", 3);
        CJ = hbVar4;
        hb hbVar5 = new hb("GIVEN_UP", 4);
        CK = hbVar5;
        hb hbVar6 = new hb("NEVER_MADE", 5);
        CL = hbVar6;
        CM = new hb[]{hbVar, hbVar2, hbVar3, hbVar4, hbVar5, hbVar6};
    }

    public static hb[] values() {
        return (hb[]) CM.clone();
    }
}
