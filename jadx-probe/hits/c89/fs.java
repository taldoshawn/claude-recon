package c89;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class fs {
    public static final fs CF;
    public static final fs CG;
    public static final /* synthetic */ fs[] CH;
    public static final String a = "com.anthropic.claude.api.chat.messages.WireSourceCard.Mark\nSOURCE_CARD_CREDIT_MARK_UNSPECIFIED\nSOURCE_CARD_CREDIT_MARK_DEMOCRACY_WORKS\nSOURCE_CARD_CREDIT_MARK_ELECTION_RESULTS\na logo that this build does not know\nE";

    static {
        fs fsVar = new fs("UNSPECIFIED", 0);
        CF = fsVar;
        fs fsVar2 = new fs("DEMOCRACY_WORKS", 1);
        fs fsVar3 = new fs("ELECTION_RESULTS", 2);
        fs fsVar4 = new fs("OTHER", 3);
        CG = fsVar4;
        CH = new fs[]{fsVar, fsVar2, fsVar3, fsVar4};
    }

    public static fs[] values() {
        return (fs[]) CH.clone();
    }
}
