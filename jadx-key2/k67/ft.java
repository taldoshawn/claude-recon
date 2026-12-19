package k67;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class ft {
    public static final ft CF;
    public static final ft CG;
    public static final ft CH;
    public static final /* synthetic */ ft[] CJ;

    static {
        ft ftVar = new ft("Shown", 0);
        CF = ftVar;
        ft ftVar2 = new ft("Hidden", 1);
        CG = ftVar2;
        ft ftVar3 = new ft("HiddenWithPhoneBarsBack", 2);
        CH = ftVar3;
        CJ = new ft[]{ftVar, ftVar2, ftVar3};
    }

    public static ft[] values() {
        return (ft[]) CJ.clone();
    }
}
