package k67;

import d54.bn1;
import d98.tq;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b7 {
    public static final h9.b7 B = new h9.b7(new k65.c5((byte) 7), (byte) 0);
    public static final float C = 280.0f;

    public static final k2.f B(k2.f fVar, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        long jB = ((m4.dt) bfVar.Q(m4.cm.X)).B();
        float fD9 = ((o6.d) bfVar.Q(m4.cm.H)).D9(C);
        if (p72.c.D(fVar.D - fVar.B) != ((int) (jB >> 32)) || Math.min(fVar.C, ((int) (jB & 4294967295L)) - fVar.F) < fD9) {
            return null;
        }
        return fVar;
    }

    public static final e4.f2 C(e4.f2 f2Var, p69.g gVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(546796156);
        int i39 = i24 & 1;
        h9.bs bsVar = h9.l.B;
        if (i39 != 0) {
            Object objBV = bfVar.BV();
            if (objBV == bsVar) {
                objBV = b5.CF;
                bfVar.CQ(objBV);
            }
            gVar = (p69.g) ((p70.m) objBV);
        }
        k2.f fVar = (k2.f) bfVar.Q(B);
        if (fVar == null) {
            bfVar.Z(false);
            return f2Var;
        }
        int iB = (int) (((m4.dt) bfVar.Q(m4.cm.X)).B() & 4294967295L);
        e4.dz dzVarV = bc_.V(bfVar);
        e4.dz dzVarW = bc_.W(bfVar);
        d9 d9Var = (d9) bfVar.Q(dd.B);
        boolean zL = bfVar.L(d9Var) | bfVar.L(f2Var) | bfVar.L(fVar) | bfVar.J(iB) | bfVar.L(dzVarV) | bfVar.L(dzVarW);
        boolean z = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(gVar)) && (i & 48) != 32) {
            z = false;
        }
        boolean z8 = z | zL;
        Object objBV2 = bfVar.BV();
        if (z8 || objBV2 == bsVar) {
            objBV2 = new b6(f2Var, d9Var, dzVarW, dzVarV, iB, fVar, gVar);
            bfVar.CQ(objBV2);
        }
        b6 b6Var = (b6) objBV2;
        bfVar.Z(false);
        return b6Var;
    }

    public static final j6.w D(p69.l lVar, h9.bf bfVar, int i) {
        bfVar.CD(-1968345281);
        k2.f fVar = (k2.f) bfVar.Q(B);
        j6.s sVar = j6.s.CF;
        if (fVar == null) {
            bfVar.Z(false);
            return sVar;
        }
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h0.ct.M(0, bfVar);
        }
        h9.cf cfVar = (h9.cf) objBV;
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = new bn1(cfVar, (byte) 15);
            bfVar.CQ(objBV2);
        }
        j6.w wVarR = m1.x.R(sVar, (p69.g) objBV2);
        boolean zL = bfVar.L(fVar);
        boolean z = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(lVar)) && (i & 48) != 32) {
            z = false;
        }
        boolean z8 = z | zL;
        Object objBV3 = bfVar.BV();
        if (z8 || objBV3 == bsVar) {
            objBV3 = new tq(fVar, lVar, cfVar, (byte) 17);
            bfVar.CQ(objBV3);
        }
        j6.w wVarP = m1.x.P(wVarR, (p69.k) objBV3);
        bfVar.Z(false);
        return wVarP;
    }
}
