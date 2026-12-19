package k67;

import j84.bw6;

/* JADX INFO: loaded from: classes.dex */
public abstract class gj {
    public static final h9.b7 B = new h9.b7(new dk((byte) 14), (byte) 1);

    public static final void B(p69.b bVar, h9.m mVar, int i) {
        h9.ct ctVarB5;
        bw6 bw6Var;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1769270191);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, bVar, i, i))) {
            h9.cf cfVar = (h9.cf) bfVar.Q(B);
            if (cfVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    bw6Var = new bw6((byte) 4, i, bVar);
                }
            } else if (((Boolean) bVar.invoke()).booleanValue()) {
                bfVar.CD(-489471786);
                h9.j.J(cfVar, (p69.g) g51.r.C(bfVar, bfVar.L(cfVar), new j56.t(cfVar, (byte) 29)), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-489353583);
                bfVar.Z(false);
            }
            ctVarB5.F = bw6Var;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            bw6Var = new bw6((byte) 5, i, bVar);
            ctVarB5.F = bw6Var;
        }
    }
}
