package d71;

import f36.bh5;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lz implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ long CJ;

    public /* synthetic */ lz(long j, boolean z, i9.d dVar) {
        this.CF = (byte) 1;
        this.CG = dVar;
        this.CH = z;
        this.CJ = j;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        boolean z = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.CG;
        long j = this.CJ;
        switch (b) {
            case 0:
                i9.d dVar = (i9.d) obj4;
                j6.w wVar = (j6.w) obj;
                h9.m mVar = (h9.m) obj2;
                if (!d54.dz.G((Integer) obj3, mVar, wVar, mVar)) {
                    ((h9.bf) mVar).C4();
                } else {
                    j93.d8.C(z, i9.k.G(1456685149, new m0(j, dVar, wVar), mVar), mVar, 48);
                }
                break;
            case 1:
                i9.d dVar2 = (i9.d) obj4;
                e4.dg dgVar = (e4.dg) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar2, dgVar, iIntValue, iIntValue);
                if (!g51.d.J6(mVar2, iF)) {
                    ((h9.bf) mVar2).C4();
                } else {
                    int i = iF & 14;
                    dVar2.invoke(dgVar, mVar2, Integer.valueOf(i));
                    d2.r.N(dgVar, this.CH, null, null, null, null, i9.k.G(24364097, new bh5(j, (byte) 2), mVar2), mVar2, i | 1572864, 30);
                }
                break;
            default:
                h6.t tVar = (h6.t) obj4;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar = (h9.bf) mVar3;
                if (!bfVar.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    bfVar.C4();
                } else {
                    d2.r.R(Boolean.valueOf(z), null, h0.fz.T(3, bfVar), null, i9.k.G(-2064098104, new e32.r2(j, tVar), bfVar), bfVar, 24576, 10);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ lz(boolean z, long j, Object obj, byte b) {
        this.CF = b;
        this.CH = z;
        this.CJ = j;
        this.CG = obj;
    }
}
