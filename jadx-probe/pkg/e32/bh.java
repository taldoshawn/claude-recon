package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bh implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.g CG;
    public final /* synthetic */ int CH;

    public /* synthetic */ bh(int i, p69.g gVar) {
        this.CF = (byte) 0;
        this.CH = i;
        this.CG = gVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        p69.g gVar = this.CG;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    h9.bf bfVar = (h9.bf) mVar;
                    Object objBV = bfVar.BV();
                    h9.bs bsVar = h9.l.B;
                    if (objBV == bsVar) {
                        objBV = h0.ct.M(i, bfVar);
                    }
                    h9.cf cfVar = (h9.cf) objBV;
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = h9.j.BH(gVar);
                        bfVar.CQ(objBV2);
                    }
                    h9.c6 c6Var = (h9.c6) objBV2;
                    if (i > 0) {
                        cfVar.P(i);
                        c6Var.setValue(gVar);
                    }
                    d72.nw.H(cfVar.N(), 384, 0, bfVar, e4.q.BB(j6.s.CF, 8.0f, 0.0f, 0.0f, 0.0f, 14), (p69.g) c6Var.getValue());
                }
                break;
            case 1:
                ((Integer) obj2).intValue();
                k56.cr.C(gVar, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                k56.cr.C(gVar, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 3:
                ((Integer) obj2).intValue();
                l01.b.D(gVar, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                l01.b.D(gVar, (h9.m) obj, h9.j.C2(i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                l01.m.G(gVar, (h9.m) obj, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }

    public /* synthetic */ bh(p69.g gVar, int i, byte b) {
        this.CF = b;
        this.CG = gVar;
        this.CH = i;
    }
}
