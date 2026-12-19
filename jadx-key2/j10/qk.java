package j10;

/* JADX INFO: loaded from: classes5.dex */
public final class qk extends g51.c {
    public static final String a = "com.anthropic.claude.sessions.api.ThreadImportRequest\nsource\nnew_channel\nc:Mn?M";
    public final b B;
    public final j18.r2 C;

    public static final class b extends g51.c {
        public static final String a = "com.anthropic.claude.sessions.api.ThreadImportRequest.Source\ntype\nconversation_id\nsession_id\nc:Tn?Tn?T";
        public final String B;
        public final String C;
        public final String D;

        public b(int i, String str, String str2, String str3) {
            str2 = (i & 2) != 0 ? null : str2;
            str3 = (i & 4) != 0 ? null : str3;
            this.B = str;
            this.C = str2;
            this.D = str3;
        }
    }

    public qk(b bVar, j18.r2 r2Var) {
        this.B = bVar;
        this.C = r2Var;
    }
}
