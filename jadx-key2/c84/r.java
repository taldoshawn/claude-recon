package c84;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 c84.r[], still in use, count: 1, list:
  (r0v1 c84.r[]) from 0x009c: CONSTRUCTOR (r0v1 c84.r[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class r {
    UPVOTE("upvote"),
    FLAG("flag"),
    FLAG_BUG("flag/bug"),
    FLAG_HARMFUL("flag/harmful"),
    FLAG_REFUSAL("flag/refusal"),
    FLAG_FILE("flag/file"),
    FLAG_INSTRUCTIONS("flag/instructions"),
    FLAG_FACTS("flag/facts"),
    FLAG_INCOMPLETE("flag/incomplete"),
    FLAG_MEMORY("flag/memory"),
    FLAG_SAFETY_CLASSIFIER_FALSE_POSITIVE("sc/false_positive"),
    FLAG_OTHER("flag/other");

    public static final /* synthetic */ p61.c K3;
    public static final String a = "com.anthropic.claude.api.chat.ChatFeedbackType\n^\n^\nflag/bug\nflag/harmful\nflag/refusal\nflag/file\nflag/instructions\nflag/facts\nflag/incomplete\nflag/memory\nsc/false_positive\nflag/other\nE";
    public final String CF;

    static {
        K3 = new p61.c(rVarArr);
    }

    public r(String str) {
        super(str, i);
        this.CF = str;
    }

    public static r[] values() {
        return (r[]) K2.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.CF;
    }
}
