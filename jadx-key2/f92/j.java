package f92;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    public static final j CF;
    public static final j CG;
    public static final j CH;
    public static final j CJ;
    public static final j CK;
    public static final /* synthetic */ j[] CL;

    static {
        j jVar = new j("STAGED", 0);
        CF = jVar;
        j jVar2 = new j("CARRIED", 1);
        CG = jVar2;
        j jVar3 = new j("SENT", 2);
        CH = jVar3;
        j jVar4 = new j("ENDED", 3);
        CJ = jVar4;
        j jVar5 = new j("APPLIED", 4);
        CK = jVar5;
        CL = new j[]{jVar, jVar2, jVar3, jVar4, jVar5};
    }

    public static j[] values() {
        return (j[]) CL.clone();
    }
}
