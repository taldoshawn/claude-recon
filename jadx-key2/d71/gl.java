package d71;

import j84.c98;
import p51.b2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gl implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ float CG;

    public /* synthetic */ gl(float f, byte b) {
        this.CF = b;
        this.CG = f;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        float f = this.CG;
        switch (b) {
            case 0:
                k3.bx bxVar = (k3.bx) obj;
                bxVar.X(f);
                bxVar.Z(f);
                bxVar.B5(k3.k.J(0.0f, 0.0f));
                return b2Var;
            case 1:
                k3.bx bxVar2 = (k3.bx) obj;
                bxVar2.X(f);
                bxVar2.Z(f);
                bxVar2.B5(k3.k.J(0.0f, 0.0f));
                return b2Var;
            case 2:
                k3.bx bxVar3 = (k3.bx) obj;
                bxVar3.X(f);
                bxVar3.Z(f);
                bxVar3.B5(k3.k.J(0.0f, 0.0f));
                return b2Var;
            case 3:
                k6.f fVar = (k6.f) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.J() & 4294967295L)) + fVar.D9(f);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.J() >> 32));
                j7.c cVarDG = fVar.DG();
                long jS = cVarDG.S();
                cVarDG.L().B();
                try {
                    ((k6.d) cVarDG.CG).C(0.0f, 0.0f, fIntBitsToFloat2, fIntBitsToFloat, 1);
                    fVar.F1();
                    return b2Var;
                } finally {
                    d37.b5.B1(cVarDG, jS);
                }
            case 4:
                k3.bx bxVar4 = (k3.bx) obj;
                float f22 = 1.0f - (f * 2.0f);
                if (f22 < 0.0f) {
                    f22 = 0.0f;
                }
                bxVar4.D(f22);
                return b2Var;
            case 5:
                ((k3.bx) obj).D(f);
                return b2Var;
            case 6:
                k3.bx bxVar5 = (k3.bx) obj;
                if (f < 0.01f) {
                    f = 0.01f;
                }
                bxVar5.D(f);
                return b2Var;
            case 7:
                ((k3.bx) obj).D(f);
                return b2Var;
            case 8:
                float F = (o6.k.F(((o6.k) obj).B) - 32.0f) + 0.0f;
                e91.d dVar = e91.d.JX;
                return new e91.d(((o6.h) p76.v.G(new o6.h((dVar.B * f) + 0.0f), new o6.h(F))).CF, (dVar.C * f) + 0.0f, ((o6.h) p76.v.G(new o6.h((dVar.D * f) + 0.0f), new o6.h(F))).CF);
            case 9:
                f91.b6 b6Var = (f91.b6) obj;
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    f91.bq bqVarC = b6Var.C();
                    j4.k.F(lVarB, lVarC, gVarG);
                    if (!(bqVarC instanceof f91.bg)) {
                        f = 0.0f;
                    }
                    return new o6.h(f);
                } catch (Throwable th) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th;
                }
            case 10:
                k0.k kVar = (k0.k) obj;
                float fMin = Math.min(kVar.B() * f, Float.intBitsToFloat((int) (kVar.CF.J() >> 32)));
                o6.r layoutDirection = kVar.CF.getLayoutDirection();
                k0.h hVar = kVar.CF;
                return layoutDirection == o6.r.CF ? new k2.f(0.0f, 0.0f, fMin, Float.intBitsToFloat((int) (hVar.J() & 4294967295L))) : new k2.f(Float.intBitsToFloat((int) (hVar.J() >> 32)) - fMin, 0.0f, Float.intBitsToFloat((int) (kVar.CF.J() >> 32)), Float.intBitsToFloat((int) (kVar.CF.J() & 4294967295L)));
            case 11:
                k0.k kVar2 = (k0.k) obj;
                float fB = f * kVar2.B();
                float f59 = -fB;
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f59)) << 32) | (((long) Float.floatToRawIntBits(f59)) & 4294967295L);
                float f83 = fB * 2.0f;
                final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (kVar2.CF.J() >> 32)) + f83)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (kVar2.CF.J() & 4294967295L)) + f83)) & 4294967295L);
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)) / 2.0f;
                final long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
                return kVar2.F(new p69.g() { // from class: g83.d
                    @Override // p69.g
                    public final Object invoke(Object obj2) {
                        k6.h.BZ((k6.h) obj2, -72057594037927936L, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, null, 0.0f, 112);
                        return b2.B;
                    }
                });
            case 12:
                n1.b9 b9Var = (n1.b9) obj;
                n1.b6.BX(b9Var);
                n1.b6.BZ(b9Var, f);
                return b2Var;
            case 13:
                return Boolean.valueOf(o6.h.D(o6.k.F(((o6.k) obj).B), f) >= 0);
            case 14:
                ((k3.bx) obj).D(Math.abs(f));
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return Boolean.valueOf(o6.h.D(o6.k.D(((o6.k) obj).B), f) >= 0);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Boolean.valueOf(o6.h.D(o6.k.D(((o6.k) obj).B), (f * 900.0f) + 0.0f) >= 0);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                m1.bh bhVar = (m1.bh) obj;
                return Boolean.valueOf(c98.C8(m1.x.H(bhVar, true), m1.x.H(bhVar, false), f));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                m1.bh bhVar2 = (m1.bh) obj;
                return Boolean.valueOf(c98.C8(m1.x.H(bhVar2, true), m1.x.H(bhVar2, false), f));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Boolean.valueOf(o6.h.D(o6.k.D(((o6.k) obj).B), f) >= 0);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((k3.bx) obj).D(f);
                return b2Var;
            case 21:
                k3.bx bxVar6 = (k3.bx) obj;
                float f100 = (f * 3.0f) - 2.0f;
                if (f100 < 0.0f) {
                    f100 = 0.0f;
                }
                bxVar6.D(f100);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return Float.valueOf(((Float) obj).floatValue() + f);
            default:
                o6.h hVar2 = (o6.h) obj;
                float fMin2 = Math.min((f / 2.0f) + 0.0f + 360.0f + 0.0f, (hVar2.CF / 2.0f) + 0.0f);
                return new p76.k(new o6.h(fMin2), new o6.h((hVar2.CF - fMin2) + 0.0f));
        }
    }
}
