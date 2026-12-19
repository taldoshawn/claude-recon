package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static final v CF;
    public static final v CG;
    public static final /* synthetic */ v[] CH;
    public static final String a = "com.anthropic.claude.api.chat.ChatLiveStatus\n^\n=\nE";

    static {
        v vVar = new v("RUNNING", 0);
        CF = vVar;
        v vVar2 = new v("UNKNOWN", 1);
        CG = vVar2;
        CH = new v[]{vVar, vVar2};
    }

    public static v[] values() {
        return (v[]) CH.clone();
    }
}
