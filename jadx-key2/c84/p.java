package c84;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends g51.c {
    public static final k32.bk F = null;
    public static final String a = "com.anthropic.claude.api.chat.ChatFeedback\ntype\nreason\nuuid\nc:?#0n?TnVm3?#1";
    public final r B;
    public final String C;
    public final String D;

    public /* synthetic */ p(r rVar, String str, int i) {
        this(rVar, (i & 2) != 0 ? null : str, (String) null);
    }

    public static p B38(p pVar, String str, String str2, int i) {
        r rVar = pVar.B;
        if ((i & 2) != 0) {
            str = pVar.C;
        }
        if ((i & 4) != 0) {
            str2 = pVar.D;
        }
        pVar.getClass();
        return new p(rVar, str, str2);
    }

    public static Object a(int i, Object obj) {
        return i != 0 ? k32.bj.B : s.F;
    }

    public final r B39() {
        return this.B;
    }

    public final String BV() {
        return this.C;
    }

    public p(r rVar, String str, String str2) {
        this.B = rVar;
        this.C = str;
        this.D = str2;
    }
}
