package n94;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class fs implements o83.d {
    static final fs B = new fs();
    private static final o83.c C;
    private static final o83.c D;

    static {
        q qVarN = n31.c.N(1);
        HashMap map = new HashMap();
        map.put(qVarN.annotationType(), qVarN);
        C = new o83.c("confidence", n31.c.M(map));
        q qVarN2 = n31.c.N(2);
        HashMap map2 = new HashMap();
        map2.put(qVarN2.annotationType(), qVarN2);
        D = new o83.c("languageCode", n31.c.M(map2));
    }

    private fs() {
    }

    @Override // o83.b
    public final /* synthetic */ void B(Object obj, Object obj2) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
