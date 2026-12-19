package e32;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class mk {
    public final j63.n B;
    public final List C;

    public mk(j63.n nVar, List list) {
        this.B = nVar;
        this.C = list;
    }

    public final j63.n B() {
        return this.B;
    }

    public final boolean C(List list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (this.C.contains((kk) it.next())) {
                return true;
            }
        }
        return false;
    }
}
