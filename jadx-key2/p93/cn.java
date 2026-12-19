package p93;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class cn {
    public static final cn CF;
    public static final cn CG;
    public static final cn CH;
    public static final /* synthetic */ cn[] CJ;

    static {
        cn cnVar = new cn("START", 0);
        CF = cnVar;
        cn cnVar2 = new cn("STOP", 1);
        CG = cnVar2;
        cn cnVar3 = new cn("STOP_AND_RESET_REPLAY_CACHE", 2);
        CH = cnVar3;
        CJ = new cn[]{cnVar, cnVar2, cnVar3};
    }

    public static cn[] values() {
        return (cn[]) CJ.clone();
    }
}
