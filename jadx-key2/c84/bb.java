package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class bb {
    public static final bb CF;
    public static final bb CG;
    public static final bb CH;
    public static final /* synthetic */ bb[] CJ;
    public static final String a = "com.anthropic.claude.api.chat.ChatReadAction\nREAD_ACTION_MARK_READ\nREAD_ACTION_MARK_UNREAD\n=\nE";

    static {
        bb bbVar = new bb("MARK_READ", 0);
        CF = bbVar;
        bb bbVar2 = new bb("MARK_UNREAD", 1);
        CG = bbVar2;
        bb bbVar3 = new bb("UNKNOWN", 2);
        CH = bbVar3;
        CJ = new bb[]{bbVar, bbVar2, bbVar3};
    }

    public static bb[] values() {
        return (bb[]) CJ.clone();
    }
}
