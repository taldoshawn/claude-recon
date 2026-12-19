package j10;

import d54.ss;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 j10.b5[], still in use, count: 1, list:
  (r0v3 j10.b5[]) from 0x0028: CONSTRUCTOR (r0v3 j10.b5[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes6.dex */
public final class b5 {
    GITHUB_WEBHOOK_ACTIVITY("github-webhook-activity"),
    /* JADX INFO: Fake field, exist only in values array */
    CI_MONITOR_EVENT("ci-monitor-event"),
    SUBSCRIBED_SIGNAL(null);

    public static final /* synthetic */ p61.c CL;
    public final String CF;
    public final String CG;

    static {
        CL = new p61.c(b5VarArr);
    }

    public b5(String str) {
        super(str, i);
        this.CF = str != null ? ss.N("<", str, ">") : null;
        this.CG = str != null ? ss.N("</", str, ">") : null;
    }

    public static b5[] values() {
        return (b5[]) CK.clone();
    }
}
