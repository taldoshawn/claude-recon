package f60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class jh {
    public static final jh CF;
    public static final jh CG;
    public static final jh CH;
    public static final /* synthetic */ jh[] CJ;

    static {
        jh jhVar = new jh("NONE", 0);
        CF = jhVar;
        jh jhVar2 = new jh("HELD", 1);
        CG = jhVar2;
        jh jhVar3 = new jh("ARRIVED", 2);
        CH = jhVar3;
        CJ = new jh[]{jhVar, jhVar2, jhVar3};
    }

    public static jh[] values() {
        return (jh[]) CJ.clone();
    }
}
