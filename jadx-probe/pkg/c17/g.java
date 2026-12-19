package c17;

import androidx.work.impl.WorkDatabase;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final WorkDatabase B;
    public final f C = new f();

    public g(WorkDatabase workDatabase) {
        this.B = workDatabase;
    }

    public final List B(String str) {
        return (List) f81.b9.BX(this.B, true, false, new c(str, (byte) 0));
    }
}
