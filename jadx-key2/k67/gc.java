package k67;

import android.app.Activity;
import d54.b66;

/* JADX INFO: loaded from: classes.dex */
public abstract class gc {
    public static final long B;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(500, p80.m.MILLISECONDS);
    }

    public static final k2.f B(h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-1487575590);
        boolean z = (i24 & 1) == 0;
        Activity activity = (Activity) bfVar.Q(b7.s.B);
        if (activity == null) {
            bfVar.Z(false);
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zN = bfVar.N(activity);
        boolean z8 = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.M(z)) && (i & 6) != 4) {
            z8 = false;
        }
        boolean z10 = z8 | zN;
        Object objBV = bfVar.BV();
        if (z10 || objBV == h9.l.B) {
            objBV = new b66(activity, z, (p58.f) null, (byte) 16);
            bfVar.CQ(objBV);
        }
        k2.f fVar = (k2.f) h9.j.BM(null, activity, boolValueOf, (p69.j) objBV, bfVar, ((i << 6) & 896) | 6).getValue();
        bfVar.Z(false);
        return fVar;
    }
}
