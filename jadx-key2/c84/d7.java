package c84;

/* JADX INFO: loaded from: classes5.dex */
public final class d7 extends g51.c {
    public static final String a = "com.anthropic.claude.api.chat.MovedToProject\nproject_id\nthread_id\nc:Vàá:T";
    public final String B;
    public final String C;

    public d7(String str, String str2) {
        this.B = str;
        this.C = str2;
    }

    public final d7 B38() {
        String str = this.B;
        k32.cm cmVar = k32.cm.B;
        String strF = k32.cm.F(str, "chan");
        if (strF == null) {
            strF = null;
        }
        String str2 = null;
        if (strF != null) {
            k32.f2 f2Var = new k32.f2(strF);
            if (!p70.q.H(f2Var.B, str)) {
                f2Var = null;
            }
            if (f2Var != null) {
                str2 = f2Var.B;
            }
        }
        if (str2 != null) {
            return this;
        }
        c92.h hVar = c92.k.B;
        c92.k.B(c92.j.CJ, "MovedToProject.project_id", null);
        return null;
    }

    public final String B39() {
        return this.B;
    }

    public final String B40() {
        return this.C;
    }

    public /* synthetic */ d7(String str, String str2, int i) {
        this(str, str2);
    }
}
