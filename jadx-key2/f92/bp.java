package f92;

import f88.mb;
import f88.mc;

/* JADX INFO: loaded from: classes5.dex */
public abstract class bp {
    public static final mb.c.f B(bl blVar) {
        int iP = blVar.P();
        if (iP == 0) {
            return new mb.c.f(mc.CG, (int) blVar.G());
        }
        if (iP != 1) {
            return iP != 2 ? new mb.c.f(mc.CF, 0) : new mb.c.f(mc.CJ, 0);
        }
        return new mb.c.f(mc.CH, 0);
    }
}
