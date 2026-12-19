package f4;

import f16.dj9;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bk implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g8.cq CG;

    public /* synthetic */ bk(g8.cq cqVar, byte b) {
        this.CF = b;
        this.CG = cqVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        m1.bh bhVarF;
        byte b = this.CF;
        g8.cq cqVar = this.CG;
        switch (b) {
            case 0:
                return new dj9(cqVar, (byte) 18);
            case 1:
                cqVar.B6();
                return p51.b2.B;
            default:
                m1.bh bhVar = (m1.bh) obj;
                k2.f fVarN = cqVar.N();
                cf cfVar = cqVar.F;
                if (cfVar == null || (bhVarF = cfVar.F()) == null) {
                    return null;
                }
                return g0.m.G(fVarN, bhVarF, bhVar);
        }
    }
}
