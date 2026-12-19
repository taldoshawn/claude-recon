package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 {
    public static final long F;
    public static final /* synthetic */ int G = 0;
    public final fl B;
    public final j29.bf C;
    public final j59.s D;

    static {
        p80.h hVar = p80.j.CG;
        F = p80.l.W(10, p80.m.SECONDS);
    }

    public g1(fl flVar, j29.bf bfVar, j59.s sVar) {
        this.B = flVar;
        this.C = bfVar;
        this.D = sVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    public final void B(h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1187398336);
        int iH4 = g51.d.H4(bfVar, this, i, i);
        if (g51.d.J9(bfVar, iH4)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = fq.CG;
                bfVar.CQ(objBV);
            }
            p69.j jVar = (p69.j) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = fq.CH;
                bfVar.CQ(objBV2);
            }
            this.B.B(this.C, jVar, (p69.j) objBV2, bfVar, 432);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.B0(bfVar);
                bfVar.CQ(objBV3);
            }
            p90.b8 b8Var = (p90.b8) objBV3;
            boolean zN = bfVar.N(b8Var);
            int i24 = iH4 & 14;
            byte b = 4;
            if (i24 != 4) {
                z = false;
                if ((iH4 & 8) != 0 && bfVar.N(this)) {
                    z = true;
                }
            } else {
                z = true;
            }
            h47.d.Q(this, null, (p69.g) g51.r.C(bfVar, z | zN, new d7(b8Var, this, b)), bfVar, i24, 2);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg(this, i, (byte) 3);
        }
    }
}
