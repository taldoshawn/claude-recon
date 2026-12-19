package e32;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 e32.k9[], still in use, count: 1, list:
  (r0v2 e32.k9[]) from 0x0034: CONSTRUCTOR (r0v2 e32.k9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class k9 {
    /* JADX INFO: Fake field, exist only in values array */
    AddToChat(new k56.pd(210453397504L, 14, false), 21),
    /* JADX INFO: Fake field, exist only in values array */
    SelectModel(new k56.pd(240518168576L, 12, true), 20);

    public static final /* synthetic */ p61.c CJ;
    public final k56.pd CF;
    public final int CG;

    static {
        CJ = new p61.c(k9VarArr);
    }

    public k9(k56.pd pdVar, int i) {
        super(str, i);
        this.CF = pdVar;
        this.CG = i;
    }

    public static k9[] values() {
        return (k9[]) CH.clone();
    }
}
