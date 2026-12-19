package e32;

import d98.b15;
import d98.bn5;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static final d3.ck B = new d3.ck(1.0f, 480.0f, Float.valueOf(0.002f));
    public static final d3.ck C;
    public static final d3.b1 D;
    public static final float F;
    public static final d3.d9 G;
    public static final d3.ck H;
    public static final d3.ck J;
    public static final long K;
    public static final float L;

    static {
        Float fValueOf = Float.valueOf(0.001f);
        C = new d3.ck(0.92f, 330.0f, fValueOf);
        D = new d3.b1(0.3f, 0.0f, 0.5f, 1.0f);
        F = 16.0f;
        G = new d3.d9(280, 125, j93.cp.P);
        H = new d3.ck(1.0f, 60.0f, fValueOf);
        J = new d3.ck(1.0f, 600.0f, Float.valueOf(5.0E-4f));
        p80.h hVar = p80.j.CG;
        K = p80.l.W(2, p80.m.SECONDS);
        L = 28.0f;
    }

    public static final float B(e38.bh bhVar, float f) {
        int iB5 = e19.cr.B5(bhVar);
        if (iB5 == -1) {
            o80.k.X();
            return 0.0f;
        }
        if (iB5 == 0) {
            return 1.0f;
        }
        e38.bf bfVar = (e38.bf) bhVar;
        if (bfVar.BN() != null) {
            return 0.0f;
        }
        if (!bfVar.T3()) {
            return 1.0f;
        }
        Float fSV = bfVar.SV();
        if (fSV != null) {
            return m90.jk.C4(0.14f, 0.78f, fSV.floatValue());
        }
        Float fValueOf = Float.valueOf(f);
        if (0.14f > f || f > 0.78f) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        return 0.14f;
    }

    public static final void C(k6.f fVar, k7.c cVar, long j, float f, Float f22) {
        long j30 = cVar.B0;
        int i = (int) (j30 & 4294967295L);
        if (i == 0) {
            return;
        }
        if (f22 != null) {
            cVar.P(m90.jk.C4(fVar.D9(16.0f), Math.min((int) (j30 >> 32), i) / 2.0f, f22.floatValue()), 0L, 9205357640488583168L);
            cVar.L(true);
        }
        long jP = o6.p.P(j30);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (jP >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jP & 4294967295L))) & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        ((k6.d) fVar.DG().CG).J(fIntBitsToFloat, fIntBitsToFloat2);
        float f59 = f / i;
        try {
            j7.c cVarDG = fVar.DG();
            long jS = cVarDG.S();
            cVarDG.L().B();
            try {
                ((k6.d) cVarDG.CG).H(f59, f59, jFloatToRawIntBits);
                k26.b0.S(fVar, cVar);
                cVarDG.L().M();
                cVarDG.B9(jS);
                ((k6.d) fVar.DG().CG).J(-fIntBitsToFloat, -fIntBitsToFloat2);
            } catch (Throwable th) {
                cVarDG.L().M();
                cVarDG.B9(jS);
                throw th;
            }
        } catch (Throwable th2) {
            ((k6.d) fVar.DG().CG).J(-fIntBitsToFloat, -fIntBitsToFloat2);
            throw th2;
        }
    }

    public static final void D(k6.f fVar, k7.c cVar, boolean z, float f, float f22) {
        if (cVar == null) {
            fVar.F1();
            return;
        }
        fVar.DM(o6.p.B2(fVar.J()), cVar, new d2.ct(fVar, (byte) 3));
        if (z) {
            cVar.L(false);
            cVar.K(f);
            long jDQ = fVar.DQ();
            j7.c cVarDG = fVar.DG();
            long jS = cVarDG.S();
            cVarDG.L().B();
            try {
                ((k6.d) cVarDG.CG).H(f22, f22, jDQ);
                k26.b0.S(fVar, cVar);
            } finally {
                d37.b5.B1(cVarDG, jS);
            }
        }
    }

    public static final m1.bh F(m1.bh bhVar) {
        if (bhVar == null || !bhVar.H()) {
            return null;
        }
        return bhVar;
    }

    public static final n G(List list, p69.b bVar, p69.b bVar2, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h9.j.B0(bfVar);
            bfVar.CQ(objBV);
        }
        p90.b8 b8Var = (p90.b8) objBV;
        k3.b9 b9Var = (k3.b9) bfVar.Q(m4.cm.G);
        h9.c6 c6VarBS = h9.j.BS(k61.b9.B(bfVar), bfVar);
        h9.c6 c6VarBS2 = h9.j.BS(bVar2, bfVar);
        z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
        boolean zL = bfVar.L(lifecycle);
        Object objBV2 = bfVar.BV();
        if (zL || objBV2 == bsVar) {
            objBV2 = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV2);
        }
        h9.c6 c6Var = (h9.c6) objBV2;
        boolean zL2 = bfVar.L(lifecycle);
        Object objBV3 = bfVar.BV();
        if (zL2 || objBV3 == bsVar) {
            objBV3 = h9.j.BH(Boolean.TRUE);
            bfVar.CQ(objBV3);
        }
        h9.c6 c6Var2 = (h9.c6) objBV3;
        boolean zL3 = bfVar.L(c6Var2) | bfVar.N(lifecycle) | bfVar.L(c6Var);
        Object objBV4 = bfVar.BV();
        if (zL3 || objBV4 == bsVar) {
            objBV4 = new bn5(lifecycle, c6Var, c6Var2, null, (byte) 5);
            bfVar.CQ(objBV4);
        }
        h9.j.L(bfVar, lifecycle, (p69.j) objBV4);
        boolean zL4 = bfVar.L(b8Var) | bfVar.L(b9Var) | bfVar.L(lifecycle);
        Object objBV5 = bfVar.BV();
        if (zL4 || objBV5 == bsVar) {
            objBV5 = new n(b8Var, b9Var, new d78.z(c6Var, c6VarBS2, (byte) 2), new e00.ck(c6VarBS, (byte) 18));
            bfVar.CQ(objBV5);
        }
        n nVar = (n) objBV5;
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            nVar.F(list, new e19.bf(lifecycle, bVar, c6Var2, (byte) 7));
            j4.k.F(lVarB, lVarC, gVarG);
            boolean zL5 = bfVar.L(nVar);
            Object objBV6 = bfVar.BV();
            if (zL5 || objBV6 == bsVar) {
                objBV6 = new b15(nVar, (byte) 28);
                bfVar.CQ(objBV6);
            }
            h9.j.R((p69.b) objBV6, bfVar);
            boolean zL6 = bfVar.L(nVar);
            Object objBV7 = bfVar.BV();
            if (zL6 || objBV7 == bsVar) {
                objBV7 = new d(nVar, (byte) 6);
                bfVar.CQ(objBV7);
            }
            h9.j.J(nVar, (p69.g) objBV7, bfVar);
            return nVar;
        } catch (Throwable th) {
            j4.k.F(lVarB, lVarC, gVarG);
            throw th;
        }
    }

    public static final p80.j H(int i, p58.f fVar) {
        p80.h hVar = p80.j.CG;
        return new p80.j(p80.j.B3(p80.l.W(i, p80.m.MILLISECONDS), k26.b0.V((j6.x) fVar.getContext().F0(j6.c.K4))));
    }

    public static final float[] J(float f, float f22) {
        return new float[]{0.15f * f, 0.275f * f, 0.075f * f, 0.0f, f * f22 * 0.5f * 255.0f};
    }
}
