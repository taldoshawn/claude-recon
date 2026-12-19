package d28;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final l CF;
    public static final l CG;
    public static final l CH;
    public static final l CJ;
    public static final /* synthetic */ l[] CK;
    public static final String a = "com.anthropic.claude.api.share.ChatShareAudience\n^\n^\n^\n^\nE";

    static {
        l lVar = new l("INVITE_ONLY", 0);
        CF = lVar;
        l lVar2 = new l("ORG", 1);
        CG = lVar2;
        l lVar3 = new l("PUBLIC", 2);
        CH = lVar3;
        l lVar4 = new l("UNKNOWN", 3);
        CJ = lVar4;
        CK = new l[]{lVar, lVar2, lVar3, lVar4};
    }

    public static l[] values() {
        return (l[]) CK.clone();
    }
}
