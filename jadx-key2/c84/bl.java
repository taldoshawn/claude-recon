package c84;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class bl {
    public static final bl CF;
    public static final bl CG;
    public static final /* synthetic */ bl[] CH;
    public static final String a = "com.anthropic.claude.api.chat.ChatUnavailableAction\nCONVERSATION_USER_ACTION_REGENERATE\nCONVERSATION_USER_ACTION_EDIT_MESSAGE\nCONVERSATION_USER_ACTION_SEND_MESSAGE\nCONVERSATION_USER_ACTION_SEND_ATTACHMENTS\nCONVERSATION_USER_ACTION_UPDATE_CONVERSATION_SETTINGS\nCONVERSATION_USER_ACTION_SUBMIT_CLIENT_TOOL_RESULT\nCONVERSATION_USER_ACTION_SET_RESEARCH_MODE\nCONVERSATION_USER_ACTION_SET_WEB_SEARCH\nCONVERSATION_USER_ACTION_START_VOICE_CONVERSATION\nCONVERSATION_USER_ACTION_BRANCH_FROM_EARLIER_TURN\nCONVERSATION_USER_ACTION_STAR_CONVERSATION\nCONVERSATION_USER_ACTION_RENAME_CONVERSATION\nCONVERSATION_USER_ACTION_MOVE_TO_PROJECT\nCONVERSATION_USER_ACTION_DELETE_CONVERSATION\nCONVERSATION_USER_ACTION_ARCHIVE_CONVERSATION\nCONVERSATION_USER_ACTION_SHARE_CONVERSATION\nCONVERSATION_USER_ACTION_SHARE_ARTIFACT\nCONVERSATION_USER_ACTION_SELECT_MODEL\nCONVERSATION_USER_ACTION_MESSAGE_FEEDBACK\nCONVERSATION_USER_ACTION_SET_CONNECTORS\nCONVERSATION_USER_ACTION_SEND_OUT_OF_CONTEXT_FILES\nCONVERSATION_USER_ACTION_BIND_DEVICE\nCONVERSATION_USER_ACTION_SET_CHAT_ONLY_CONNECTORS\n=\nE";

    /* JADX INFO: Fake field, exist only in values array */
    bl EF24;

    static {
        bl blVar = new bl("REGENERATE", 0);
        bl blVar2 = new bl("EDIT_MESSAGE", 1);
        bl blVar3 = new bl("SEND_MESSAGE", 2);
        bl blVar4 = new bl("SEND_ATTACHMENTS", 3);
        CF = blVar4;
        bl blVar5 = new bl("UPDATE_CONVERSATION_SETTINGS", 4);
        bl blVar6 = new bl("SUBMIT_CLIENT_TOOL_RESULT", 5);
        bl blVar7 = new bl("SET_RESEARCH_MODE", 6);
        bl blVar8 = new bl("SET_WEB_SEARCH", 7);
        bl blVar9 = new bl("START_VOICE_CONVERSATION", 8);
        bl blVar10 = new bl("BRANCH_FROM_EARLIER_TURN", 9);
        bl blVar11 = new bl("STAR_CONVERSATION", 10);
        bl blVar12 = new bl("RENAME_CONVERSATION", 11);
        bl blVar13 = new bl("MOVE_TO_PROJECT", 12);
        bl blVar14 = new bl("DELETE_CONVERSATION", 13);
        bl blVar15 = new bl("ARCHIVE_CONVERSATION", 14);
        bl blVar16 = new bl("SHARE_CONVERSATION", 15);
        bl blVar17 = new bl("SHARE_ARTIFACT", 16);
        bl blVar18 = new bl("SELECT_MODEL", 17);
        bl blVar19 = new bl("MESSAGE_FEEDBACK", 18);
        bl blVar20 = new bl("SET_CONNECTORS", 19);
        bl blVar21 = new bl("SEND_OUT_OF_CONTEXT_FILES", 20);
        bl blVar22 = new bl("BIND_DEVICE", 21);
        bl blVar23 = new bl("SET_CHAT_ONLY_CONNECTORS", 22);
        bl blVar24 = new bl("UNKNOWN", 23);
        CG = blVar24;
        CH = new bl[]{blVar, blVar2, blVar3, blVar4, blVar5, blVar6, blVar7, blVar8, blVar9, blVar10, blVar11, blVar12, blVar13, blVar14, blVar15, blVar16, blVar17, blVar18, blVar19, blVar20, blVar21, blVar22, blVar23, blVar24};
    }

    public static bl[] values() {
        return (bl[]) CH.clone();
    }
}
