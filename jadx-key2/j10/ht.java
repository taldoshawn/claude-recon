package j10;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class ht {
    public static final ht CF;
    public static final ht CG;
    public static final ht CH;
    public static final ht CJ;
    public static final /* synthetic */ ht[] CK;

    static {
        ht htVar = new ht("STOPPED", 0);
        CF = htVar;
        ht htVar2 = new ht("DELIVERING", 1);
        CG = htVar2;
        ht htVar3 = new ht("NOT_TAKEN", 2);
        CH = htVar3;
        ht htVar4 = new ht("FAILED", 3);
        CJ = htVar4;
        CK = new ht[]{htVar, htVar2, htVar3, htVar4};
    }

    public static ht[] values() {
        return (ht[]) CK.clone();
    }
}
