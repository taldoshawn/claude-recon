package k67;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cv {
    public static final LinkedHashMap B = new LinkedHashMap();

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static final ct B(m4.dl dlVar, h9.m mVar, int i) {
        boolean z;
        if (((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(dlVar)) {
            z = (i & 6) == 4;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (z || objBV == bsVar) {
            objBV = new ct(dlVar);
            bfVar.CQ(objBV);
        }
        ct ctVar = (ct) objBV;
        boolean zN = bfVar.N(ctVar);
        Object objBV2 = bfVar.BV();
        if (zN || objBV2 == bsVar) {
            objBV2 = new k59.fj(ctVar, (byte) 16);
            bfVar.CQ(objBV2);
        }
        h9.j.J(ctVar, (p69.g) objBV2, bfVar);
        return ctVar;
    }
}
