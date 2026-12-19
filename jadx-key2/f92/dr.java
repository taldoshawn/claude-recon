package f92;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class dr {
    public final cj B;
    public final gb C;
    public final gf D;
    public List F;
    public long G;
    public boolean H;
    public Set J;
    public long K;
    public boolean L;

    public dr(cj cjVar, gb gbVar) {
        this.B = cjVar;
        this.C = gbVar;
        this.D = cjVar.J();
    }

    public final void B() {
        List list = this.F;
        if (list == null || !list.isEmpty()) {
            this.C.C();
        }
        this.F = p52.b9.CF;
    }
}
