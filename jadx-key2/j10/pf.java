package j10;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class pf {
    public static final long D;
    public static final long F;
    public final g62.c B;
    public final AtomicReference C = new AtomicReference(p52.bb.CF);

    static {
        p80.h hVar = p80.j.CG;
        long jW = p80.l.W(30, p80.m.MINUTES);
        D = jW;
        F = p80.j.B2(jW, jW);
    }

    public pf(g62.c cVar) {
        this.B = cVar;
    }

    public final boolean B(String str, String str2) {
        Map mapB39;
        pd pdVar = (pd) e8.l.N(j77.z.C1(str), (Map) this.C.get());
        return (pdVar == null || (mapB39 = pdVar.B39()) == null || !mapB39.containsKey(str2)) ? false : true;
    }

    public final boolean C(String str, String str2) {
        p80.n nVarB40;
        if (B(str, str2)) {
            return true;
        }
        pd pdVar = (pd) e8.l.N(j77.z.C1(str), (Map) this.C.get());
        return (pdVar == null || (nVarB40 = pdVar.B40()) == null || this.B.F().compareTo(nVarB40) >= 0) ? false : true;
    }
}
