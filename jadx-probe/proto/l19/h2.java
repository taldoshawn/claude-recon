package l19;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h2 {
    public static final long B;
    public static final long C;
    public static final Set D;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        B = p80.l.W(2, mVar);
        C = p80.l.W(10, mVar);
        D = p52.t.D9(new String[]{"content_block_stop", "message_delta", "message_stop"});
    }

    public static final l09.d B(l20.b6.b bVar) {
        Object next;
        String str = bVar.C;
        String str2 = null;
        if (str != null) {
            Iterator it = bVar.D.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!p70.q.H(((l20.b6.c) next).B, str));
            l20.b6.c cVar = (l20.b6.c) next;
            if (cVar != null) {
                str2 = cVar.C;
            }
        }
        if (str2 == null && bVar.B == null) {
            return null;
        }
        return new l09.d(str2, bVar.B);
    }
}
