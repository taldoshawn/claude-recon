package c84;

/* JADX INFO: loaded from: classes3.dex */
public final class dm extends g51.c {
    public static final k32.d1 H = null;
    public static final String a = "com.anthropic.claude.api.chat.RecordToolApprovalRequest\ntool_use_id\nis_approved\napproval_key\napproval_option\nparams\nc:Véê:ZnVm5?#0n?Mn?M";
    public final String B;
    public final boolean C;
    public final String D;
    public final d08.c9 F;
    public final b G;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class b extends g51.c {
        public static final String a = "com.anthropic.claude.api.chat.RecordToolApprovalRequest.Params\nonce_lasts_shown\ncard\ncn?Zn?T";
        public final Boolean B;
        public final String C;

        public b(int i) {
            Boolean bool = (i & 1) != 0 ? null : Boolean.TRUE;
            String str = (i & 2) == 0 ? "builtin_tool_card_phone_v2" : null;
            this.B = bool;
            this.C = str;
        }
    }

    public dm(String str, boolean z, String str2, d08.c9 c9Var, b bVar) {
        this.B = str;
        this.C = z;
        this.D = str2;
        this.F = c9Var;
        this.G = bVar;
    }

    public static Object a(int i, Object obj) {
        return k32.d0.B;
    }

    public /* synthetic */ dm(String str, boolean z, String str2, d08.c9 c9Var, b bVar, int i) {
        this(str, z, str2, c9Var, bVar);
    }
}
