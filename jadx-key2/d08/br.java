package d08;

import java.util.LinkedHashMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 d08.br[], still in use, count: 1, list:
  (r0v1 d08.br[]) from 0x004e: CONSTRUCTOR (r3v3 p61.c) = (r0v1 d08.br[]) A[MD:(java.lang.Enum[]):void (m)] call: p61.c.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class br {
    /* JADX INFO: Fake field, exist only in values array */
    URL_CONFLICT("mcp_server_url_conflict"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_ALLOWED("mcp_additional_install_not_allowed"),
    /* JADX INFO: Fake field, exist only in values array */
    MANAGED_SIGN_IN_NOT_ALLOWED("mcp_managed_sign_in_not_allowed"),
    /* JADX INFO: Fake field, exist only in values array */
    LIMIT_REACHED("mcp_additional_install_limit"),
    /* JADX INFO: Fake field, exist only in values array */
    DIRECTORY_ONLY("mcp_additional_install_directory_only"),
    /* JADX INFO: Fake field, exist only in values array */
    UNAVAILABLE("mcp_additional_install_unavailable"),
    /* JADX INFO: Fake field, exist only in values array */
    PROVISIONING_CONFLICT("mcp_provisioning_conflict");

    public static final LinkedHashMap CG;
    public final String CF;

    static {
        p61.c cVar = new p61.c(brVarArr);
        int iB7 = p52.bl.B7(p52.b3.B5(cVar, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7 < 16 ? 16 : iB7);
        p52.d dVar = new p52.d(cVar, (byte) 0);
        while (dVar.hasNext()) {
            Object next = dVar.next();
            linkedHashMap.put(((br) next).CF, next);
        }
        CG = linkedHashMap;
    }

    public br(String str) {
        super(str, i);
        this.CF = str;
    }

    public static br[] values() {
        return (br[]) CH.clone();
    }
}
