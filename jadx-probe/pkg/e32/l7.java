package e32;

/* JADX INFO: loaded from: classes.dex */
public final class l7 {
    public final l5 B;
    public final l5 C;
    public final j73.c D;
    public static final /* synthetic */ p77.h[] G = {new p70.t(l7.class, "record", "getRecord()Ljava/lang/String;", 0)};
    public static final l6 F = new l6();
    public static final byte H = 8;
    public static final t5.d J = new t5.d("chat_composer_resting_input");

    public l7(j73.c cVar, l5 l5Var, l5 l5Var2) {
        this.B = l5Var;
        this.C = l5Var2;
        this.D = cVar;
    }

    public final String B() {
        return (String) this.D.B(this, G[0]);
    }

    public final qg C() {
        if (!((Boolean) this.B.invoke()).booleanValue()) {
            return qd.CH;
        }
        if (p70.q.H(B(), "voice")) {
            return qb.CH;
        }
        return (p70.q.H(B(), "text") || ((Boolean) this.C.invoke()).booleanValue()) ? qc.CH : qf.CH;
    }
}
