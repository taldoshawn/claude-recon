package f60;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 f60.hs[], still in use, count: 1, list:
  (r0v1 f60.hs[]) from 0x004a: CONSTRUCTOR (r0v1 f60.hs[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class hs {
    /* JADX INFO: Fake field, exist only in values array */
    SESSIONS_OFF("sessions_off"),
    /* JADX INFO: Fake field, exist only in values array */
    KIND_UNKNOWN("kind_unknown"),
    COWORK_SESSION("cowork_session"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_SERVED_HERE("not_served_here"),
    COMPLIANCE_RESTRICTED("compliance_restricted"),
    OTHER("other");

    public static final /* synthetic */ p61.c CL;
    public final String CF;

    static {
        CL = new p61.c(hsVarArr);
    }

    public hs(String str) {
        super(str, i);
        this.CF = str;
    }

    public static hs[] values() {
        return (hs[]) CK.clone();
    }
}
