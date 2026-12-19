package f92;

import f60.hr;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f4 {
    public static final Set B = p52.t.D9(new String[]{"cowork_presented_session_unavailable", "feature_not_available", "chat_only_access"});

    public static final hr B(dl dlVar) {
        Object next;
        String str;
        p51.k kVar;
        p52.d dVar = new p52.d(hr.CK, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            }
            next = dVar.next();
            str = ((hr) next).CF;
            kVar = dlVar.G;
        } while (!str.equals(kVar != null ? (String) kVar.CF : null));
        return (hr) next;
    }
}
