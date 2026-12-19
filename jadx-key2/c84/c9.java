package c84;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c9 {
    public static final String a = "com.anthropic.claude.api.chat.GenerateChatTitleRequest\nmessage_content\nrecent_titles\nc:T:[T";
    public final String B;
    public final List C = p52.b9.CF;

    public c9(String str) {
        this.B = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c9)) {
            return false;
        }
        c9 c9Var = (c9) obj;
        return p70.q.H(this.B, c9Var.B) && p70.q.H(this.C, c9Var.C);
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + this.C.hashCode();
    }
}
