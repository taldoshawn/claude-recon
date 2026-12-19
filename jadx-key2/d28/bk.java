package d28;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class bk {
    public static final bk CF;
    public static final bk CG;
    public static final /* synthetic */ bk[] CH;
    public static final String a = "com.anthropic.claude.api.share.SharePersonStatus\n^\n^\n^\nE";

    static {
        bk bkVar = new bk("INVITED", 0);
        CF = bkVar;
        bk bkVar2 = new bk("VIEWED", 1);
        bk bkVar3 = new bk("UNKNOWN", 2);
        CG = bkVar3;
        CH = new bk[]{bkVar, bkVar2, bkVar3};
    }

    public static bk[] values() {
        return (bk[]) CH.clone();
    }
}
