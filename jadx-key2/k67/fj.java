package k67;

import d98.cw6;
import f16.dj3;

/* JADX INFO: loaded from: classes6.dex */
public abstract class fj {
    public static final long B;
    public static final long C;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.MILLISECONDS;
        B = p80.l.W(600, mVar);
        C = p80.l.W(1500, mVar);
    }

    public static final void B(h9.c6 c6Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1522449637);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(c6Var) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            boolean zS = bc_.S(bfVar);
            boolean zM = bfVar.M(zS) | ((i24 & 14) == 4);
            Object objBV = bfVar.BV();
            if (zM || objBV == h9.l.B) {
                objBV = new cw6(c6Var, zS, (byte) 27);
                bfVar.CQ(objBV);
            }
            h9.j.R((p69.b) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dj3((byte) 3, i, c6Var);
        }
    }

    public static final void C(h9.c6 c6Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1639342396);
        int iF = g51.d.F(bfVar, c6Var, i, i);
        if (g51.d.J9(bfVar, iF)) {
            boolean zS = bc_.S(bfVar);
            fl flVarBB = bc_.BB(bfVar);
            h9.j.L(bfVar, Boolean.valueOf(zS), (p69.j) g51.r.C(bfVar, bfVar.M(zS) | bfVar.L(flVarBB) | g51.r.D(iF, 4), new j78.fb(zS, (Object) c6Var, (Object) flVarBB, (byte) 10)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dj3((byte) 2, i, c6Var);
        }
    }

    public static final h9.c6 D(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
        h9.c6 c6VarF = F(bfVar);
        h9.dq dqVarB9 = bc_.B9(bfVar);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        h9.j.P(lifecycle, dqVarB9, (p69.j) g51.r.C(bfVar, bfVar.N(lifecycle) | bfVar.L(c6VarF) | bfVar.L(dqVarB9), new fh((Object) lifecycle, (Object) c6Var, (Object) c6VarF, (Object) dqVarB9, (byte) 0)), bfVar);
        return c6Var;
    }

    public static final h9.c6 F(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        B(c6Var, bfVar, 6);
        return c6Var;
    }

    public static final h9.c6 G(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        C(c6Var, bfVar, 6);
        return c6Var;
    }
}
