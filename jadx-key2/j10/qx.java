package j10;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 j10.qx[], still in use, count: 1, list:
  (r0v4 j10.qx[]) from 0x0032: CONSTRUCTOR (r0v4 j10.qx[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qx {
    /* JADX INFO: Fake field, exist only in values array */
    ADDED("added"),
    /* JADX INFO: Fake field, exist only in values array */
    CHANGED("changed"),
    REMOVED("removed"),
    /* JADX INFO: Fake field, exist only in values array */
    SYNC("sync");

    public static final /* synthetic */ p61.c CJ;
    public final String CF;

    static {
        CJ = new p61.c(qxVarArr);
    }

    public qx(String str) {
        super(str, i);
        this.CF = str;
    }

    public static qx[] values() {
        return (qx[]) CH.clone();
    }
}
