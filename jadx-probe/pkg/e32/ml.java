package e32;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ml {
    public final List B;
    public final c63.d C;

    public ml(List list, c63.d dVar) {
        this.B = list;
        this.C = dVar;
    }

    public final ArrayList B() {
        List list = this.B;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((mk) it.next()).B());
        }
        c63.d dVar = this.C;
        Iterable iterable = dVar != null ? (ArrayList) dVar.CF : null;
        if (iterable == null) {
            iterable = p52.b9.CF;
        }
        return p52.b2.CZ(arrayList, iterable);
    }

    public ml() {
        this(p52.b9.CF, null);
    }
}
