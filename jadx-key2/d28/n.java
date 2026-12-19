package d28;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static final n CF;
    public static final /* synthetic */ n[] CG;
    public static final String a = "com.anthropic.claude.api.share.ChatShareBlockedReason\n^\n^\n^\n^\n^\n^\n^\n^\n^\n^\n^\nE";

    /* JADX INFO: Fake field, exist only in values array */
    n EF0;

    static {
        n nVar = new n("TEMPORARY_CONVERSATION", 0);
        n nVar2 = new n("LOCAL_FILES", 1);
        n nVar3 = new n("EMPTY_CONVERSATION", 2);
        n nVar4 = new n("DISABLED_BY_ORG", 3);
        n nVar5 = new n("CLAUDE_CODE", 4);
        n nVar6 = new n("CONNECTORS", 5);
        n nVar7 = new n("ADVANCED_RESEARCH", 6);
        n nVar8 = new n("CONTENT_UNAVAILABLE", 7);
        n nVar9 = new n("CANNOT_SHARE", 8);
        n nVar10 = new n("SHARING_UNAVAILABLE", 9);
        n nVar11 = new n("UNKNOWN", 10);
        CF = nVar11;
        CG = new n[]{nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7, nVar8, nVar9, nVar10, nVar11};
    }

    public static n[] values() {
        return (n[]) CG.clone();
    }
}
