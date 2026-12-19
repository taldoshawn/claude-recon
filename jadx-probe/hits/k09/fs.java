package k09;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class fs {
    public static final fs CF;
    public static final fs CG;
    public static final /* synthetic */ fs[] CH;
    public static final String a = "com.anthropic.claude.tool.model.EventCreateV1InputNewEventsItemNudgesItemMethod\n^\n^\n^\n^\n^\nE";

    static {
        fs fsVar = new fs("FALLBACK", 0);
        CF = fsVar;
        fs fsVar2 = new fs("NOTIFICATION", 1);
        fs fsVar3 = new fs("EMAIL", 2);
        CG = fsVar3;
        CH = new fs[]{fsVar, fsVar2, fsVar3, new fs("SMS", 3), new fs("ALARM", 4)};
    }

    public static fs[] values() {
        return (fs[]) CH.clone();
    }
}
