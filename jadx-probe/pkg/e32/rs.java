package e32;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class rs {
    public static final rs CF;
    public static final rs CG;
    public static final rs CH;
    public static final /* synthetic */ rs[] CJ;
    public static final String a = "com.anthropic.claude.chat.input.UnsentDraft\ne";

    static {
        rs rsVar = new rs("ScopeSlot", 0);
        CF = rsVar;
        rs rsVar2 = new rs("OwnId", 1);
        CG = rsVar2;
        rs rsVar3 = new rs("OwnFile", 2);
        CH = rsVar3;
        CJ = new rs[]{rsVar, rsVar2, rsVar3};
    }

    public static rs[] values() {
        return (rs[]) CJ.clone();
    }

    public final boolean B() {
        int iOrdinal = ordinal();
        return iOrdinal == 0 || iOrdinal == 2;
    }
}
