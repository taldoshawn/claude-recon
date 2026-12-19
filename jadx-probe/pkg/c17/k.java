package c17;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final WorkDatabase B;
    public final j C = new j(0);

    public k(WorkDatabase workDatabase) {
        this.B = workDatabase;
    }

    public final Long B(String str) {
        return (Long) f81.b9.BX(this.B, true, false, new c(str, (byte) 1));
    }
}
