package k67;

import k51.kt;

/* JADX INFO: loaded from: classes.dex */
public abstract class ds {
    public static final h9.b7 B = new h9.b7(new dk((byte) 7), (byte) 1);

    public static final void B(h9.m mVar, int i) {
        h9.ct ctVarB5;
        k58.b4 b4Var;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1458890918);
        if (bfVar.C1(i != 0, i & 1)) {
            dr drVar = (dr) bfVar.Q(B);
            if (drVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    b4Var = new k58.b4(i, (byte) 9);
                }
            } else {
                h9.j.J(drVar, (p69.g) g51.r.C(bfVar, bfVar.L(drVar), new kt(drVar, (byte) 25)), bfVar);
            }
            ctVarB5.F = b4Var;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            b4Var = new k58.b4(i, (byte) 10);
            ctVarB5.F = b4Var;
        }
    }
}
