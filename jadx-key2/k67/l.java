package k67;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static final h9.b7 B = new h9.b7(new k65.c5((byte) 4), (byte) 0);

    public static final k B(e4.cz czVar, float f, h9.m mVar, int i, int i24) {
        if ((i24 & 2) != 0) {
            f = d98.fq.B((Number) ((h9.bf) mVar).Q(j93.d2.B), 768.0f, 0.0f);
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h0.ct.B0(bfVar);
        }
        m3.cf cfVar = (m3.cf) objBV;
        boolean z = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.L(czVar)) && (i & 6) != 4) {
            z = false;
        }
        boolean z8 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.H(f)) && (i & 48) != 32) {
            z8 = false;
        }
        boolean z10 = z | z8;
        boolean z11 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.L(null)) && (i & 384) != 256) {
            z11 = false;
        }
        boolean z12 = z11 | z10;
        Object objBV2 = bfVar.BV();
        if (z12 || objBV2 == bsVar) {
            objBV2 = new k(czVar, f, (k) cfVar.B);
            cfVar.B = objBV2;
            bfVar.CQ(objBV2);
        }
        return (k) objBV2;
    }
}
