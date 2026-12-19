package i22;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public interface bl extends bm {
    default Long B() {
        String strD = D("Content-Length");
        if (strD != null) {
            return p79.b5.C9(strD, 10);
        }
        return null;
    }

    default Set F() {
        return p52.bc_.CF;
    }

    q41.n F2();
}
