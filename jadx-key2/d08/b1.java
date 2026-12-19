package d08;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 d08.b1[], still in use, count: 1, list:
  (r0v5 d08.b1[]) from 0x0040: CONSTRUCTOR (r0v5 d08.b1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class b1 {
    Default("default"),
    /* JADX INFO: Fake field, exist only in values array */
    Popular("popular"),
    Trending("trending"),
    New("new"),
    /* JADX INFO: Fake field, exist only in values array */
    Alphabetical("alphabetical");

    public static final /* synthetic */ p61.c CL;
    public final String CF;

    static {
        CL = new p61.c(b1VarArr);
    }

    public b1(String str) {
        super(str, i);
        this.CF = str;
    }

    public static b1[] values() {
        return (b1[]) CK.clone();
    }
}
