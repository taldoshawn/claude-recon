package f92;

import f88.kt;
import f88.ls;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gj implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ gm CG;

    public /* synthetic */ gj(gm gmVar, byte b) {
        this.CF = b;
        this.CG = gmVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        gm gmVar = this.CG;
        switch (b) {
            case 0:
                gmVar.K3 = false;
                break;
            default:
                gf gfVar = (gf) gmVar.CG;
                kt ktVarDW = gfVar.B.DW();
                byte b44 = 1;
                if ((ktVarDW != null ? ktVarDW.CN : null) != ls.CH) {
                    g04.b8.BG(gfVar, gmVar.JX, true);
                } else {
                    gmVar.K2.BK(5000L, new gj(gmVar, b44));
                }
                break;
        }
        return b2Var;
    }
}
