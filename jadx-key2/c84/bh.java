package c84;

/* JADX INFO: loaded from: classes4.dex */
public final class bh extends g51.c {
    public static final String a = "com.anthropic.claude.api.chat.ChatTemporaryState\nuuid\nis_temporary\ncurrent_leaf_message_uuid\nc:VÊÉn?ZnVÈ?Ç";
    public final String B;
    public final Boolean C;
    public final String D;

    public final String B38() {
        return this.D;
    }

    public final boolean B39(String str) {
        return p70.q.H(this.C, Boolean.TRUE) && p79.b5.BX(this.B, str);
    }

    public final Boolean B40(String str) {
        Boolean bool = this.C;
        if (!p79.b5.BX(this.B, str)) {
            return null;
        }
        String str2 = this.D;
        if (str2 == null) {
            str2 = null;
        }
        if (str2 == null || p79.x.D1(str2)) {
            return null;
        }
        return bool;
    }
}
