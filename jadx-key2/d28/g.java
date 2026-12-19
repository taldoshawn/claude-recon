package d28;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final g CF;
    public static final /* synthetic */ g[] CG;
    public static final String a = "com.anthropic.claude.api.share.ChatShareAccessRequestStatus\n^\n^\n^\nE";

    /* JADX INFO: Fake field, exist only in values array */
    g EF3;

    static {
        g gVar = new g("AVAILABLE", 0);
        g gVar2 = new g("PENDING", 1);
        g gVar3 = new g("UNAVAILABLE", 2);
        CF = gVar3;
        CG = new g[]{gVar, gVar2, gVar3};
    }

    public static g[] values() {
        return (g[]) CG.clone();
    }
}
