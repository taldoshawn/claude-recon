package d71;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m0 implements p69.j {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ j6.w CG;
    public final /* synthetic */ long CH;
    public final /* synthetic */ i9.d CJ;

    public /* synthetic */ m0(long j, i9.d dVar, j6.w wVar) {
        this.CH = j;
        this.CJ = dVar;
        this.CG = wVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        i9.d dVar = this.CJ;
        long j = this.CH;
        j6.w wVar = this.CG;
        byte b44 = 0;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    h9.j.C(e8.l.L(j, m9.B), i9.k.G(1873380637, new m1(dVar, wVar, b44), mVar), mVar, 56);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return p51.b2.B;
            default:
                m1.dd ddVar = (m1.dd) obj;
                o6.b bVar = (o6.b) obj2;
                m1.d2 d2VarBM = ((m1.c6) p52.b2.C1(ddVar.CS("placeholder", new i9.d(-1016429252, new g82.x(d5.t.K(e4.dn.H(wVar, 1.0f), j, k3.k.C), ((m1.c6) p52.b2.C1(ddVar.CS("content", new i9.d(2065393986, new h02.bj(dVar, b44), true)))).BM(bVar.B), (byte) 18), true)))).BM(bVar.B);
                return ddVar.C7(d2VarBM.CF, d2VarBM.CG, p52.bb.CF, new f44.c6(d2VarBM, (byte) 25));
        }
    }

    public /* synthetic */ m0(j6.w wVar, long j, i9.d dVar) {
        this.CG = wVar;
        this.CH = j;
        this.CJ = dVar;
    }
}
