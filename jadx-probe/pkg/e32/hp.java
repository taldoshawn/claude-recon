package e32;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class hp {
    public static final hp CF;
    public static final hp CG;
    public static final hp CH;
    public static final /* synthetic */ hp[] CJ;

    static {
        hp hpVar = new hp("NOT_SHOWN", 0);
        CF = hpVar;
        hp hpVar2 = new hp("UNCONFIRMED", 1);
        CG = hpVar2;
        hp hpVar3 = new hp("CONFIRMED", 2);
        CH = hpVar3;
        CJ = new hp[]{hpVar, hpVar2, hpVar3};
    }

    public static hp[] values() {
        return (hp[]) CJ.clone();
    }
}
