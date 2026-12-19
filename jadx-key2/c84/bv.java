package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class bv {
    public static final bv CF;
    public static final bv CG;
    public static final bv CH;
    public static final bv CJ;
    public static final bv CK;
    public static final /* synthetic */ bv[] CL;
    public static final String a = "com.anthropic.claude.api.chat.ConversationUserAction\nCONVERSATION_USER_ACTION_STAR_CONVERSATION\nCONVERSATION_USER_ACTION_RENAME_CONVERSATION\nCONVERSATION_USER_ACTION_MOVE_TO_PROJECT\nCONVERSATION_USER_ACTION_DELETE_CONVERSATION\n=\nE";

    static {
        bv bvVar = new bv("STAR", 0);
        CF = bvVar;
        bv bvVar2 = new bv("RENAME", 1);
        CG = bvVar2;
        bv bvVar3 = new bv("MOVE_TO_PROJECT", 2);
        CH = bvVar3;
        bv bvVar4 = new bv("DELETE_CONVERSATION", 3);
        CJ = bvVar4;
        bv bvVar5 = new bv("UNKNOWN", 4);
        CK = bvVar5;
        CL = new bv[]{bvVar, bvVar2, bvVar3, bvVar4, bvVar5};
    }

    public static bv[] values() {
        return (bv[]) CL.clone();
    }
}
