package e32;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class rq {
    public static final rq CF;
    public static final rq CG;
    public static final rq CH;
    public static final rq CJ;
    public static final /* synthetic */ rq[] CK;

    static {
        rq rqVar = new rq("Waiting", 0);
        CF = rqVar;
        rq rqVar2 = new rq("InTheAir", 1);
        CG = rqVar2;
        rq rqVar3 = new rq("InPlace", 2);
        CH = rqVar3;
        rq rqVar4 = new rq("Leaving", 3);
        CJ = rqVar4;
        CK = new rq[]{rqVar, rqVar2, rqVar3, rqVar4};
    }

    public static rq[] values() {
        return (rq[]) CK.clone();
    }
}
