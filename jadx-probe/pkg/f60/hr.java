package f60;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 f60.hr[], still in use, count: 1, list:
  (r0v2 f60.hr[]) from 0x0020: CONSTRUCTOR (r0v2 f60.hr[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class hr {
    NOT_ENABLED("cowork_session_not_enabled"),
    CREDENTIAL_CANNOT_OPEN("cowork_session_credential_cannot_open");

    public static final /* synthetic */ p61.c CK;
    public final String CF;

    static {
        CK = new p61.c(hrVarArr);
    }

    public hr(String str) {
        super(str, i);
        this.CF = str;
    }

    public static hr[] values() {
        return (hr[]) CJ.clone();
    }
}
