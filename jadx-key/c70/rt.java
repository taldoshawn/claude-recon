package c70;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 c70.rt[], still in use, count: 1, list:
  (r0v1 c70.rt[]) from 0x005c: CONSTRUCTOR (r0v1 c70.rt[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class rt {
    UNSPECIFIED("unspecified"),
    OTHER("other"),
    /* JADX INFO: Fake field, exist only in values array */
    JSON("application/json"),
    /* JADX INFO: Fake field, exist only in values array */
    HTML("text/html"),
    /* JADX INFO: Fake field, exist only in values array */
    PLAIN_TEXT("text/plain"),
    /* JADX INFO: Fake field, exist only in values array */
    EVENT_STREAM("text/event-stream"),
    /* JADX INFO: Fake field, exist only in values array */
    XML("application/xml"),
    /* JADX INFO: Fake field, exist only in values array */
    PROTO("application/proto");

    public static final /* synthetic */ p61.c CK;
    public final String CF;

    static {
        CK = new p61.c(rtVarArr);
    }

    public rt(String str) {
        super(str, i);
        this.CF = str;
    }

    public static rt[] values() {
        return (rt[]) CJ.clone();
    }
}
