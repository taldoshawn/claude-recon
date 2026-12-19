package j82;

import d09.s7;
import d09.s8;

/* JADX INFO: loaded from: classes6.dex */
public final class dm {
    public final s8 B;
    public final p80.t C;
    public final String D;
    public final String F;
    public final dq G;
    public final h9.cj H = h9.j.BH(dw.CF);
    public p90.bf J;
    public boolean K;

    public dm(s8 s8Var, p80.t tVar, String str, String str2, dq dqVar) {
        this.B = s8Var;
        this.C = tVar;
        this.D = str;
        this.F = str2;
        this.G = dqVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final int B() {
        cx cxVar;
        int iOrdinal = this.B.F.F.ordinal();
        if (iOrdinal == 0) {
            cxVar = cv.CH;
        } else if (iOrdinal == 1) {
            cxVar = cw.CH;
        } else if (iOrdinal != 3) {
            cxVar = ct.CH;
        } else {
            cxVar = cv.CH;
        }
        return j77.f6.BN(cxVar);
    }

    public final boolean C() {
        return this.B.F.F == s7.CH;
    }
}
