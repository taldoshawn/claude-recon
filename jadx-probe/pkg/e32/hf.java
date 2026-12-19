package e32;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class hf {
    public static final hf CF;
    public static final hf CG;
    public static final hf CH;
    public static final /* synthetic */ hf[] CJ;

    static {
        hf hfVar = new hf("HAS_MESSAGE", 0);
        CF = hfVar;
        hf hfVar2 = new hf("LACKS_MESSAGE", 1);
        CG = hfVar2;
        hf hfVar3 = new hf("NO_ANSWER", 2);
        CH = hfVar3;
        CJ = new hf[]{hfVar, hfVar2, hfVar3};
    }

    public static hf[] values() {
        return (hf[]) CJ.clone();
    }
}
