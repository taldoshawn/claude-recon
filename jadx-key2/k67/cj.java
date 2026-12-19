package k67;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class cj {
    public static final h9.b7 B = new h9.b7(new k65.c5((byte) 8), (byte) 1);

    public static final e4.f2 B(e4.f2 f2Var, h9.m mVar, int i, int i24) {
        if ((i24 & 1) != 0) {
            f2Var = (e4.f2) ((h9.bf) mVar).Q(B);
        }
        WeakHashMap weakHashMap = e4.f4.B4;
        e4.f2 f2Var2 = e4.cx.F(mVar).D;
        if (f2Var == null) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-508048671);
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(1430375730);
            boolean zL = bfVar2.L(f2Var2);
            boolean z = true;
            if ((((i & 14) ^ 6) <= 4 || !bfVar2.L(f2Var)) && (i & 6) != 4) {
                z = false;
            }
            boolean z8 = z | zL;
            Object objBV = bfVar2.BV();
            if (z8 || objBV == h9.l.B) {
                objBV = new e4.ds(f2Var2, f2Var);
                bfVar2.CQ(objBV);
            }
            f2Var2 = (e4.f2) objBV;
            bfVar2.Z(false);
        }
        return b7.C(f2Var2, null, mVar, 0, 1);
    }
}
