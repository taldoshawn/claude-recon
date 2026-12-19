package f60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final w CF;
    public static final w CG;
    public static final w CH;
    public static final /* synthetic */ w[] CJ;

    static {
        w wVar = new w("RECONNECTING", 0);
        CF = wVar;
        w wVar2 = new w("LOST", 1);
        CG = wVar2;
        w wVar3 = new w("RETRYING", 2);
        CH = wVar3;
        CJ = new w[]{wVar, wVar2, wVar3};
    }

    public static w[] values() {
        return (w[]) CJ.clone();
    }
}
