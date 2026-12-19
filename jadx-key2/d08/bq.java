package d08;

import com.anthropic.claude.core.telemetry.SilentException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class bq {
    public final AtomicReference B = new AtomicReference(p52.b9.CF);

    public final void B(String str, boolean z) {
        Iterator it = ((Iterable) this.B.get()).iterator();
        while (it.hasNext()) {
            try {
                ((p69.j) it.next()).invoke(new k32.cz(str), Boolean.valueOf(z));
            } catch (Exception e) {
                SilentException.B(new SilentException("A connector sign-in listener threw: ".concat(i3.b.B4(e))), g59.z.CG, null, 6);
            }
        }
    }
}
