package d37;

import c70.ml;

/* JADX INFO: loaded from: classes.dex */
public abstract class dt {
    public static final i9.d B;

    static {
        i9.d dVar = gm.F;
        if (dVar == null) {
            dVar = new i9.d(-505588331, new cq((byte) 0), false);
            gm.F = dVar;
        }
        B = dVar;
    }

    public static final void B(p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1906648382);
        int iG5 = g51.d.G5(bfVar, bVar, i, i);
        boolean z = false;
        byte b = 1;
        if (g51.d.J9(bfVar, iG5)) {
            h9.c6 c6Var = (h9.c6) j3.b.H(new Object[0], (p69.b) g51.r.B(bfVar, new c72.c3((byte) 10)), bfVar, 48);
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new c9(c6Var, (byte) 1));
            i9.d dVar = gm.D;
            if (dVar == null) {
                dVar = new i9.d(926774071, new cr((byte) 0), false);
                gm.D = dVar;
            }
            i93.h.T(bVar, bVar2, null, dVar, bfVar, (iG5 & 14) | 3072);
            if (((Boolean) c6Var.getValue()).booleanValue()) {
                bfVar.CD(19978248);
                i33.q.D((p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new c9(c6Var, (byte) 2)), ml.SETTINGS, null, null, null, bfVar, 48);
                bfVar.Z(false);
            } else {
                bfVar.CD(20128164);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new v(bVar, z, i, b);
        }
    }
}
