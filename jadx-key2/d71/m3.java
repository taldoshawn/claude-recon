package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class m3 implements g82.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ i9.d CH;

    public /* synthetic */ m3(boolean z, i9.d dVar, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = dVar;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        byte b = this.CF;
        i9.d dVar = this.CH;
        boolean z = this.CG;
        switch (b) {
            case 0:
                h9.bf bfVar = (h9.bf) mVar;
                bfVar.CG(-1040994844);
                if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
                    q6.C(z, dVar, bfVar, 48);
                } else {
                    bfVar.C4();
                }
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new d45.c0(this, i, (byte) 15);
                }
                break;
            default:
                h9.bf bfVar2 = (h9.bf) mVar;
                bfVar2.CG(-1086712984);
                int i24 = i;
                if ((i & 6) == 0) {
                    i24 = (bfVar2.L(this) ? 4 : 2) | i;
                }
                if (bfVar2.C1((i24 & 3) != 2, i24 & 1)) {
                    j6.w wVarB5 = j6.s.CF;
                    if (z) {
                        wVarB5 = e4.q.B5(wVarB5, h14.g1.H);
                    }
                    g51.h.B(bfVar2, wVarB5, e4.z.D(j6.c.CF, false));
                    dVar.invoke(Boolean.TRUE, bfVar2, 54);
                    bfVar2.Z(true);
                } else {
                    bfVar2.C4();
                }
                h9.ct ctVarB6 = bfVar2.B5();
                if (ctVarB6 != null) {
                    ctVarB6.F = new i79.cs(this, i, (byte) 8);
                }
                break;
        }
    }
}
