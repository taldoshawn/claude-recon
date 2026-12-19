package c84;

/* JADX INFO: loaded from: classes5.dex */
public final class db extends g51.c {
    public static final String a = "com.anthropic.claude.api.chat.ProjectReference\nuuid\nname\nc:VÏÐ:T";
    public final String B;
    public final String C;

    public db(String str, String str2) {
        this.B = str;
        this.C = str2;
    }

    public static db B38(db dbVar, String str) {
        String str2 = dbVar.B;
        dbVar.getClass();
        return new db(str2, str);
    }

    public final String B39() {
        return this.B;
    }

    public final String getName() {
        return this.C;
    }

    public /* synthetic */ db(String str, String str2, int i) {
        this(str, str2);
    }
}
