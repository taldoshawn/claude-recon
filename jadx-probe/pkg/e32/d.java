package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ n CG;

    public /* synthetic */ d(n nVar, byte b) {
        this.CF = b;
        this.CG = nVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        m1.bh bhVarF;
        k7.c cVarJ;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        n nVar = this.CG;
        switch (b) {
            case 0:
                nVar.T = (m1.bh) obj;
                return b2Var;
            case 1:
                nVar.V = (m1.bh) obj;
                return b2Var;
            case 2:
                k6.f fVar = (k6.f) obj;
                fVar.F1();
                j4.x xVar = nVar.J;
                for (int iR = p52.v.R(xVar); -1 < iR; iR--) {
                    rp rpVar = (rp) xVar.get(iR);
                    float fFloatValue = ((Number) rpVar.H().G()).floatValue();
                    m1.bh bhVarF2 = s.F(nVar.V);
                    if (bhVarF2 != null && (bhVarF = s.F(rpVar.L())) != null) {
                        k2.f fVarBV = bhVarF2.BV(bhVarF, false);
                        m1.bh bhVarF3 = s.F(nVar.T);
                        k2.f fVarBV2 = fVarBV;
                        if (bhVarF3 != null) {
                            fVarBV2 = bhVarF2.BV(bhVarF3, false);
                        }
                        k7.c cVarJ2 = rpVar.J();
                        if (cVarJ2 != null) {
                            float f = 1.0f - fFloatValue;
                            if (f < 0.0f) {
                                f = 0.0f;
                            }
                            float fPow = 1.0f - ((float) Math.pow(f, 1.7000000476837158d));
                            float f22 = fFloatValue / 0.08f;
                            if (f22 > 1.0f) {
                                f22 = 1.0f;
                            }
                            cVarJ2.K(f22);
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(m90.jk.C4(Float.intBitsToFloat((int) (fVarBV2.H() >> 32)), Float.intBitsToFloat((int) (fVarBV.H() >> 32)), fPow))) << 32) | (((long) Float.floatToRawIntBits(m90.jk.C4(fVarBV2.F - (fVarBV2.K() / 2.0f), Float.intBitsToFloat((int) (fVarBV.H() & 4294967295L)), fFloatValue))) & 4294967295L);
                            float fC4 = m90.jk.C4(fVarBV2.K() * 0.8f, fVarBV.F - fVarBV.C, fFloatValue);
                            float f59 = fFloatValue / 0.7f;
                            if (f59 > 1.0f) {
                                f59 = 1.0f;
                            }
                            s.C(fVar, cVarJ2, jFloatToRawIntBits, fC4, Float.valueOf(1.0f - f59));
                            float fFloatValue2 = ((Number) rpVar.F().G()).floatValue();
                            m1.bh bhVarF4 = s.F(rpVar.D());
                            if (bhVarF4 != null) {
                                k2.f fVarBV3 = bhVarF2.BV(bhVarF4, false);
                                k7.c cVarB = rpVar.B();
                                if (cVarB != null) {
                                    cVarB.K(fFloatValue2);
                                    s.C(fVar, cVarB, k2.d.L(k2.d.M(fVarBV3.H(), jFloatToRawIntBits), fVarBV.H()), m90.jk.C4(0.5f, 1.0f, fFloatValue2) * (fVarBV3.F - fVarBV3.C), null);
                                }
                            }
                        }
                    }
                }
                return b2Var;
            case 3:
                ((k3.bx) obj).H(((Number) nVar.G().G()).floatValue() < 1.0f);
                return b2Var;
            case 4:
                nVar.W = (m1.bh) obj;
                return b2Var;
            case 5:
                k6.f fVar2 = (k6.f) obj;
                fVar2.F1();
                j4.x xVar2 = nVar.K;
                int size = xVar2.size();
                for (int i = 0; i < size; i++) {
                    rp rpVar2 = (rp) xVar2.get(i);
                    float fFloatValue3 = ((Number) rpVar2.G().G()).floatValue();
                    d3.b1 b1Var = s.D;
                    float f83 = fFloatValue3 / 0.7f;
                    if (f83 > 1.0f) {
                        f83 = 1.0f;
                    }
                    float fB = b1Var.B(f83);
                    if (fB < 1.0f && (cVarJ = rpVar2.J()) != null) {
                        cVarJ.K(1.0f);
                        long jBB = f89.t.BB(rpVar2.K().H(), rpVar2.C().H(), fB);
                        k2.f fVarK = rpVar2.K();
                        float f100 = fVarK.F - fVarK.C;
                        float fD9 = fVar2.D9(s.F);
                        k2.f fVarK2 = rpVar2.K();
                        s.C(fVar2, cVarJ, jBB, m90.jk.C4(f100, (fD9 * (fVarK2.F - fVarK2.C)) / rpVar2.K().J(), fB), Float.valueOf(fB));
                    }
                    float f101 = (fFloatValue3 - 0.55f) / 0.45f;
                    if (f101 < 0.0f) {
                        f101 = 0.0f;
                    }
                    k7.c cVarB2 = rpVar2.B();
                    if (cVarB2 != null) {
                        long jH = rpVar2.C().H();
                        k2.f fVarC = rpVar2.C();
                        s.C(fVar2, cVarB2, jH, h0.ct.B9(f101, f101, 1.0f, fVarC.F - fVarC.C), null);
                    }
                }
                return b2Var;
            default:
                return new b7.f(nVar, (byte) 21);
        }
    }
}
