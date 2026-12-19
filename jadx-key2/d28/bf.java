package d28;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 d28.bf[], still in use, count: 1, list:
  (r0v4 d28.bf[]) from 0x0030: CONSTRUCTOR (r0v4 d28.bf[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes4.dex */
public final class bf {
    /* JADX INFO: Fake field, exist only in values array */
    ORG_SHARING_DISABLED("org_sharing_disabled"),
    /* JADX INFO: Fake field, exist only in values array */
    ORG_SHARING_CHECK_UNAVAILABLE("org_sharing_check_unavailable"),
    /* JADX INFO: Fake field, exist only in values array */
    COMPLIANCE_RESTRICTED("compliance_restricted"),
    /* JADX INFO: Fake field, exist only in values array */
    SESSION_CLAIM_MISMATCH("session_claim_mismatch");

    public static final /* synthetic */ p61.c CH;
    public final String CF;

    static {
        CH = new p61.c(bfVarArr);
    }

    public bf(String str) {
        super(str, i);
        this.CF = str;
    }

    public static bf[] values() {
        return (bf[]) CG.clone();
    }
}
