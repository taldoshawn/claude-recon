package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class dj {
    public static final dj CF;
    public static final dj CG;
    public static final /* synthetic */ dj[] CH;
    public static final String a = "com.anthropic.claude.api.chat.ReadState\n^\n^\nE";

    static {
        dj djVar = new dj("READ", 0);
        CF = djVar;
        dj djVar2 = new dj("UNREAD", 1);
        CG = djVar2;
        CH = new dj[]{djVar, djVar2};
    }

    public static dj[] values() {
        return (dj[]) CH.clone();
    }
}
