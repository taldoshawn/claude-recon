package e12;

import e00.fs;
import e00.g3;
import h0.kt;
import h14.fc;
import h14.g1;
import h9.bf;
import h9.c6;
import h9.ct;
import k51.bz;
import k51.c0;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements g82.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ c6 CH;

    public /* synthetic */ n(String str, c6 c6Var, byte b) {
        this.CF = b;
        this.CG = str;
        this.CH = c6Var;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        j6.w wVarG;
        byte b = this.CF;
        c6 c6Var = this.CH;
        j6.w wVar = j6.s.CF;
        switch (b) {
            case 0:
                bf bfVar = (bf) mVar;
                bfVar.CG(1559772219);
                if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
                    byte b44 = g1.X;
                    kt.C(this.CG, n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, false, new g3((byte) 24))), 0L, null, 0L, null, null, 0L, null, null, 0L, b44, false, 2, 0, (p69.g) g51.r.C(bfVar, bfVar.L(c6Var), new d(c6Var, (byte) 1)), null, bfVar, 0, 24576, 176124);
                } else {
                    bfVar.C4();
                }
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new fs(this, i, (byte) 9);
                }
                break;
            default:
                bf bfVar2 = (bf) mVar;
                bfVar2.CG(1081638309);
                if (g51.d.J9(bfVar2, g51.d.F(bfVar2, this, i, i))) {
                    g1 g1Var = g1.B;
                    bz bzVar = (bz) c6Var.getValue();
                    if (bzVar == null) {
                        bfVar2.CD(-2052698979);
                        bfVar2.Z(false);
                        wVarG = null;
                    } else {
                        bfVar2.CD(-2052698978);
                        wVarG = c0.G(c0.D(wVar, bzVar, new bz[0], bfVar2, 6), bzVar, bfVar2, 0);
                        bfVar2.Z(false);
                    }
                    if (wVarG != null) {
                        wVar = wVarG;
                    }
                    g1Var.C(0, 3072, 4, bfVar2, wVar, this.CG);
                } else {
                    bfVar2.C4();
                }
                ct ctVarB6 = bfVar2.B5();
                if (ctVarB6 != null) {
                    ctVarB6.F = new fc(this, i, (byte) 22);
                }
                break;
        }
    }
}
