package c17;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class bg {
    public final WorkDatabase B;
    public final j C = new j(4);

    public bg(WorkDatabase workDatabase) {
        this.B = workDatabase;
    }

    public final void B(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            f81.b9.BX(this.B, false, true, new b7.b2(this, new bf((String) it.next(), str), (byte) 9));
        }
    }
}
