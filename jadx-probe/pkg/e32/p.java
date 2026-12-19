package e32;

import d54.bc7;
import j84.bn0;
import j84.bn1;
import j84.br4;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ float CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    public /* synthetic */ p(float f, p69.b bVar, p69.b bVar2, k61.h hVar, e6.b8 b8Var) {
        this.CF = (byte) 6;
        this.CG = f;
        this.CH = bVar;
        this.CJ = bVar2;
        this.CK = hVar;
        this.CL = b8Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) throws Throwable {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        float f = this.CG;
        Object obj2 = this.CL;
        Object obj3 = this.CK;
        Object obj4 = this.CH;
        Object obj5 = this.CJ;
        switch (b) {
            case 0:
                k2.f fVar = (k2.f) obj5;
                k3.h hVar = (k3.h) obj3;
                k3.bk bkVar = (k3.bk) obj2;
                k6.f fVar2 = (k6.f) obj;
                fVar2.F1();
                float fFloatValue = ((Number) ((d3.g) obj4).G()).floatValue();
                if (fFloatValue < 1.0f) {
                    float fC4 = m90.jk.C4(Float.intBitsToFloat((int) (fVar2.J() & 4294967295L)), -f, fFloatValue);
                    float f22 = fC4 + f;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar2.J() >> 32));
                    j7.c cVarDG = fVar2.DG();
                    long jS = cVarDG.S();
                    cVarDG.L().B();
                    try {
                        ((k6.d) cVarDG.CG).C(0.0f, 0.0f, fIntBitsToFloat, f22, 1);
                        fVar2.DG().L().D(fVar, hVar);
                        fVar2.F1();
                        ((k6.d) fVar2.DG().CG).J(0.0f, fC4);
                        try {
                            k6.h.DB(fVar2, bkVar, 0L, fVar.L(), 0.0f, null, 6, 58);
                            ((k6.d) fVar2.DG().CG).J(-0.0f, -fC4);
                            fVar2.DG().L().M();
                            d37.b5.B1(cVarDG, jS);
                        } catch (Throwable th) {
                            ((k6.d) fVar2.DG().CG).J(-0.0f, -fC4);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        d37.b5.B1(cVarDG, jS);
                        throw th2;
                    }
                }
                return b2Var;
            case 1:
                p90.b9.BF((p90.b8) obj4, null, 0, new h0.lp((h0.h) obj5, this.CG, ((Boolean) obj).booleanValue(), (h9.c6) obj3, (h9.c6) obj2, null), 3);
                return b2Var;
            case 2:
                p69.b bVar = (p69.b) obj4;
                h48.cp cpVar = (h48.cp) obj5;
                k3.l lVar = (k3.l) obj3;
                j93.x xVar = (j93.x) obj2;
                k6.f fVar3 = (k6.f) obj;
                float fD9 = fVar3.D9(h48.fj.D);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fD9)) << 32) | (((long) Float.floatToRawIntBits(fD9)) & 4294967295L);
                float fN = ((Number) bVar.invoke()).floatValue() != 1.0f ? cpVar.G.N() * cpVar.J.F() : 0.0f;
                int i = (int) (jFloatToRawIntBits >> 32);
                float fC5 = m90.jk.C4(fN, Float.intBitsToFloat((int) (fVar3.J() >> 32)) + Float.intBitsToFloat(i), ((Number) bVar.invoke()).floatValue());
                long jDQ = fVar3.DQ();
                j7.c cVarDG2 = fVar3.DG();
                long jS2 = cVarDG2.S();
                cVarDG2.L().B();
                try {
                    ((k6.d) cVarDG2.CG).H(f, 1.0f, jDQ);
                    try {
                        if (((Number) bVar.invoke()).floatValue() < 0.5f) {
                            lVar.R();
                            k3.l.G(lVar, f93.h.R(-Float.intBitsToFloat(i), 0.0f, fN, Float.intBitsToFloat((int) (fVar3.J() & 4294967295L)), jFloatToRawIntBits));
                            k6.h.C0(fVar3, lVar, xVar.CK, 2.0f * ((Number) bVar.invoke()).floatValue(), null, null, 0, 56);
                            j7.c cVarDG3 = fVar3.DG();
                            long jS3 = cVarDG3.S();
                            cVarDG3.L().B();
                            try {
                                ((k6.d) cVarDG3.CG).B(lVar, 0);
                                k6.h.BZ(fVar3, xVar.CK, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat(i))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i) + fC5)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar3.J() & 4294967295L)))) & 4294967295L), jFloatToRawIntBits, null, 0.0f, 240);
                                cVarDG3.L().M();
                                cVarDG3.B9(jS3);
                            } catch (Throwable th3) {
                                cVarDG3.L().M();
                                cVarDG3.B9(jS3);
                                throw th3;
                            }
                        } else {
                            k6.h.BZ(fVar3, xVar.CK, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat(i))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar3.J() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i) + fC5)) << 32), jFloatToRawIntBits, null, 0.0f, 240);
                        }
                        if (xVar.C) {
                            float f59 = -Float.intBitsToFloat(i);
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar3.J() >> 32)) - fC5;
                            ((k6.d) fVar3.DG().CG).F(f59, 0.0f, fIntBitsToFloat2, 0.0f);
                            try {
                                h48.fj.D(fVar3, xVar.DH, 1.0f);
                                ((k6.d) fVar3.DG().CG).F(-f59, -0.0f, -fIntBitsToFloat2, -0.0f);
                            } catch (Throwable th4) {
                                ((k6.d) fVar3.DG().CG).F(-f59, -0.0f, -fIntBitsToFloat2, -0.0f);
                                throw th4;
                            }
                        }
                        d37.b5.B1(cVarDG2, jS2);
                        float fIntBitsToFloat3 = f <= 0.0f ? Float.intBitsToFloat((int) (fVar3.J() >> 32)) - fC5 : 0.0f;
                        if (f <= 0.0f) {
                            fC5 = Float.intBitsToFloat((int) (fVar3.J() >> 32));
                        }
                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (fVar3.J() & 4294967295L));
                        j7.c cVarDG4 = fVar3.DG();
                        long jS4 = cVarDG4.S();
                        cVarDG4.L().B();
                        try {
                            ((k6.d) cVarDG4.CG).C(fIntBitsToFloat3, 0.0f, fC5, fIntBitsToFloat4, 1);
                            fVar3.F1();
                            return b2Var;
                        } finally {
                            d37.b5.B1(cVarDG4, jS4);
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        d37.b5.B1(cVarDG2, jS2);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
                break;
            case 3:
                p69.b bVar2 = (p69.b) obj4;
                j93.x xVar2 = (j93.x) obj5;
                k3.h hVar2 = (k3.h) obj3;
                h9.c6 c6Var = (h9.c6) obj2;
                k6.f fVar4 = (k6.f) obj;
                if (((Number) bVar2.invoke()).floatValue() == 1.0f) {
                    fVar4.F1();
                } else {
                    h48.fm fmVar = (h48.fm) c6Var.getValue();
                    float f83 = fmVar != null ? fmVar.C : 0.0f;
                    h48.fm fmVar2 = (h48.fm) c6Var.getValue();
                    float f100 = (fmVar2 != null ? fmVar2.D : 0) + f83;
                    float fFloatValue2 = ((Number) bVar2.invoke()).floatValue() * 4.0f;
                    if (fFloatValue2 > 1.0f) {
                        fFloatValue2 = 1.0f;
                    }
                    float f101 = fFloatValue2 * 2.0f;
                    float fFloatValue3 = ((((Number) bVar2.invoke()).floatValue() * 4.0f) - 1.0f) / 3.0f;
                    if (fFloatValue3 < 0.0f) {
                        fFloatValue3 = 0.0f;
                    }
                    float fD10 = fVar4.D9(h50.bb.C);
                    p76.f fVar5 = f > 0.0f ? new p76.f(0.0f, fD10) : new p76.f(Float.intBitsToFloat((int) (fVar4.J() >> 32)) - fD10, Float.intBitsToFloat((int) (fVar4.J() >> 32)));
                    long J = fVar4.J();
                    p76.f fVar6 = f > 0.0f ? new p76.f(fD10, Float.intBitsToFloat((int) (J >> 32))) : new p76.f(0.0f, Float.intBitsToFloat((int) (J >> 32)) - fD10);
                    long j = xVar2.CK;
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar4.J() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f100)) & 4294967295L);
                    float f102 = f101 - 1.0f;
                    if (f102 < 0.0f) {
                        f102 = 0.0f;
                    }
                    k6.h.DJ(fVar4, j, 0L, jFloatToRawIntBits2, f102, null, null, 0, 114);
                    h50.bb.M(fVar4, new k2.f(0.0f, 0.0f, Float.intBitsToFloat((int) (fVar4.J() >> 32)), f83), f101, hVar2);
                    h50.bb.M(fVar4, new k2.f(fVar5.CF, f83, fVar5.CG, f100), (2.0f * fFloatValue3) - 1.0f, hVar2);
                    float fD11 = fVar4.D9(h50.bb.B) * (-f) * (1.0f - fFloatValue3);
                    ((k6.d) fVar4.DG().CG).J(fD11, 0.0f);
                    try {
                        h50.bb.M(fVar4, new k2.f(fVar6.CF, f83, fVar6.CG, f100), f101, hVar2);
                        ((k6.d) fVar4.DG().CG).J(-fD11, -0.0f);
                        h50.bb.M(fVar4, new k2.f(0.0f, f100, Float.intBitsToFloat((int) (fVar4.J() >> 32)), Float.intBitsToFloat((int) (fVar4.J() & 4294967295L))), (((Number) bVar2.invoke()).floatValue() * 2.0f) - 1.0f, hVar2);
                    } catch (Throwable th7) {
                        ((k6.d) fVar4.DG().CG).J(-fD11, -0.0f);
                        throw th7;
                    }
                }
                return b2Var;
            case 4:
                Integer num = (Integer) obj;
                num.getClass();
                return h85.b3.BD((h85.b3) obj5, (h84.c) obj3, f, (h87.d) obj2, (h85.bn) ((bc7) obj4).invoke(num));
            case 5:
                p69.b bVar3 = (p69.b) obj5;
                e6.b8 b8Var = (e6.b8) obj3;
                p70.b7 b7Var = (p70.b7) obj2;
                m1.bh bhVar = (m1.bh) obj;
                if (((bn0) obj4).H((m1.bh) bVar3.invoke())) {
                    b7Var.CF = bhVar;
                } else {
                    br4.BP(b8Var, bhVar, (m1.bh) bVar3.invoke(), f, false);
                }
                return b2Var;
            case 6:
                p69.b bVar4 = (p69.b) obj4;
                p69.b bVar5 = (p69.b) obj5;
                k61.cc ccVar = (k61.cc) obj3;
                e6.b8 b8Var2 = (e6.b8) obj2;
                m1.bh bhVar2 = (m1.bh) obj;
                float fP = ((int) (bhVar2.P() & 4294967295L)) + f;
                m1.bh bhVar3 = (m1.bh) bVar4.invoke();
                if (fP <= (bhVar3 != null ? (int) (bhVar3.P() & 4294967295L) : 0) - ((Number) bVar5.invoke()).floatValue()) {
                    m1.bh bhVar4 = (m1.bh) bVar4.invoke();
                    k2.f fVarH = null;
                    if (bhVar4 != null) {
                        if (!bhVar4.H()) {
                            bhVar4 = null;
                        }
                        if (bhVar4 != null) {
                            fVarH = m1.x.H(bhVar4, true);
                        }
                    }
                    if (!bn1.B(ccVar, fVarH)) {
                        br4.BP(b8Var2, bhVar2, (m1.bh) bVar4.invoke(), f, true);
                    }
                }
                return b2Var;
            default:
                k2.f fVar7 = (k2.f) obj5;
                k3.bq bqVar = (k3.bq) obj4;
                k51.h7 h7Var = (k51.h7) obj3;
                k6.m mVar = (k6.m) obj2;
                k6.f fVar8 = (k6.f) obj;
                fVar8.F1();
                float f103 = f / 2.0f;
                float f104 = fVar7.B + f103;
                float f105 = fVar7.C + f103;
                ((k6.d) fVar8.DG().CG).J(f104, f105);
                try {
                    k3.k.Q(fVar8, bqVar, h7Var.C, mVar, 0, 52);
                    return b2Var;
                } finally {
                    ((k6.d) fVar8.DG().CG).J(-f104, -f105);
                }
        }
    }

    public /* synthetic */ p(k2.f fVar, float f, k3.bq bqVar, k51.h7 h7Var, k6.m mVar) {
        this.CF = (byte) 7;
        this.CJ = fVar;
        this.CG = f;
        this.CH = bqVar;
        this.CK = h7Var;
        this.CL = mVar;
    }

    public /* synthetic */ p(Object obj, float f, Object obj2, k3.h hVar, Object obj3, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = f;
        this.CJ = obj2;
        this.CK = hVar;
        this.CL = obj3;
    }

    public /* synthetic */ p(Object obj, Object obj2, float f, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = f;
        this.CK = obj3;
        this.CL = obj4;
    }

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, float f, Object obj4, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CG = f;
        this.CL = obj4;
    }
}
