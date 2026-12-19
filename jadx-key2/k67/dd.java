package k67;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dd {
    public static final h9.b7 B = new h9.b7(new k65.c5((byte) 26), (byte) 1);
    public static final h9.b7 C = new h9.b7(new k65.c5((byte) 27), (byte) 1);

    public static final void B(h9.w wVar, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1431549233);
        int iG7 = g51.d.G7(bfVar, dVar, i, g51.d.F(bfVar, wVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            d9 d9Var = (d9) bfVar.Q(B);
            p69.l lVarB9 = (p69.l) bfVar.Q(C);
            if (lVarB9 == null) {
                lVarB9 = fq.B9();
            }
            lVarB9.invoke(wVar, i9.k.G(406882601, new k60.d(d9Var, dVar, (byte) 5), bfVar), bfVar, Integer.valueOf((iG7 & 14) | 48));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k21.c(wVar, dVar, i, (byte) 21);
        }
    }

    public static final h9.b7 C() {
        return B;
    }

    public static final j6.w D(j6.w wVar, h9.m mVar) {
        WeakHashMap weakHashMap = e4.f4.B4;
        return e4.q.BM(wVar, new e4.b(e4.cx.F(mVar).G, (e4.f2) ((h9.bf) mVar).Q(B)));
    }

    public static final h9.cs F(d9 d9Var, h9.m mVar) {
        cq cqVar = cq.C;
        boolean zL = ((h9.bf) mVar).L(d9Var);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new k59.fj(d9Var, (byte) 19);
            bfVar.CQ(objBV);
        }
        return bc_.B2(B, d9Var, cqVar, (p69.g) objBV, bfVar, 390);
    }
}
