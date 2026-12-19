package d28;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 d28.bd[], still in use, count: 1, list:
  (r0v5 d28.bd[]) from 0x003a: CONSTRUCTOR (r0v5 d28.bd[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes5.dex */
public final class bd {
    /* JADX INFO: Fake field, exist only in values array */
    NOT_ENABLED("feedback_not_enabled"),
    /* JADX INFO: Fake field, exist only in values array */
    ORG_FEEDBACK_DISABLED("org_feedback_disabled"),
    /* JADX INFO: Fake field, exist only in values array */
    ORG_FEEDBACK_CHECK_UNAVAILABLE("org_feedback_check_unavailable"),
    /* JADX INFO: Fake field, exist only in values array */
    PERSIST_DENIED("feedback_persist_denied"),
    /* JADX INFO: Fake field, exist only in values array */
    COMPLIANCE_RESTRICTED("compliance_restricted");

    public static final /* synthetic */ p61.c CH;
    public final String CF;

    static {
        CH = new p61.c(bdVarArr);
    }

    public bd(String str) {
        super(str, i);
        this.CF = str;
    }

    public static bd[] values() {
        return (bd[]) CG.clone();
    }
}
