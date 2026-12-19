package d69;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class fs {
    public static final fs CF;
    public static final fs CG;
    public static final fs CH;
    public static final fs CJ;
    public static final fs CK;
    public static final fs CL;
    public static final /* synthetic */ fs[] CM;

    static {
        fs fsVar = new fs("Loading", 0);
        CF = fsVar;
        fs fsVar2 = new fs("Content", 1);
        CG = fsVar2;
        fs fsVar3 = new fs("Error", 2);
        CH = fsVar3;
        fs fsVar4 = new fs("Offline", 3);
        CJ = fsVar4;
        fs fsVar5 = new fs("SignInError", 4);
        CK = fsVar5;
        fs fsVar6 = new fs("Withheld", 5);
        CL = fsVar6;
        CM = new fs[]{fsVar, fsVar2, fsVar3, fsVar4, fsVar5, fsVar6};
    }

    public static fs[] values() {
        return (fs[]) CM.clone();
    }
}
