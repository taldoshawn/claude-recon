package c17;

import android.graphics.Path;
import android.graphics.RectF;
import c61.cc0;
import c61.ch6;
import d54.bc7;
import d71.m9;
import f04.fh;
import f16.c38;
import f27.bw;
import f4.bz;
import f88.kt;
import g8.bn;
import g8.bp;
import j78.c0;
import java.util.ArrayList;
import java.util.List;
import k3.bv;
import k3.bx;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bc_ implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ long CG;

    public /* synthetic */ bc_(f94.bc_ bc_Var, long j) {
        this.CF = (byte) 25;
        this.CG = j;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x05b5  */
    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        boolean z;
        cc0 cc0VarN;
        byte b = this.CF;
        o6.r rVar = o6.r.CG;
        long j = this.CG;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                b87.d dVarGX = ((b87.b) obj).GX("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
                try {
                    dVarGX.B6(1, j);
                    int iB3 = q33.k.B3(dVarGX, "id");
                    int iB4 = q33.k.B3(dVarGX, "state");
                    int iB5 = q33.k.B3(dVarGX, "worker_class_name");
                    int iB6 = q33.k.B3(dVarGX, "input_merger_class_name");
                    int iB7 = q33.k.B3(dVarGX, "input");
                    int iB8 = q33.k.B3(dVarGX, "output");
                    int iB9 = q33.k.B3(dVarGX, "initial_delay");
                    int iB10 = q33.k.B3(dVarGX, "interval_duration");
                    int iB11 = q33.k.B3(dVarGX, "flex_duration");
                    int iB12 = q33.k.B3(dVarGX, "run_attempt_count");
                    int iB13 = q33.k.B3(dVarGX, "backoff_policy");
                    int iB14 = q33.k.B3(dVarGX, "backoff_delay_duration");
                    int iB15 = q33.k.B3(dVarGX, "last_enqueue_time");
                    int iB16 = q33.k.B3(dVarGX, "minimum_retention_duration");
                    int iB17 = q33.k.B3(dVarGX, "schedule_requested_at");
                    int iB18 = q33.k.B3(dVarGX, "run_in_foreground");
                    int iB19 = q33.k.B3(dVarGX, "out_of_quota_policy");
                    int iB20 = q33.k.B3(dVarGX, "period_count");
                    int iB21 = q33.k.B3(dVarGX, "generation");
                    int iB22 = q33.k.B3(dVarGX, "next_schedule_time_override");
                    int iB23 = q33.k.B3(dVarGX, "next_schedule_time_override_generation");
                    int iB24 = q33.k.B3(dVarGX, "stop_reason");
                    int iB25 = q33.k.B3(dVarGX, "trace_tag");
                    int iB26 = q33.k.B3(dVarGX, "backoff_on_system_interruptions");
                    int iB27 = q33.k.B3(dVarGX, "required_network_type");
                    int iB28 = q33.k.B3(dVarGX, "required_network_request");
                    int iB29 = q33.k.B3(dVarGX, "requires_charging");
                    int iB30 = q33.k.B3(dVarGX, "requires_device_idle");
                    int iB31 = q33.k.B3(dVarGX, "requires_battery_not_low");
                    int iB32 = q33.k.B3(dVarGX, "requires_storage_not_low");
                    int iB33 = q33.k.B3(dVarGX, "trigger_content_update_delay");
                    int iB34 = q33.k.B3(dVarGX, "trigger_max_content_delay");
                    int iB35 = q33.k.B3(dVarGX, "content_uri_triggers");
                    ArrayList arrayList = new ArrayList();
                    while (dVarGX.GS()) {
                        String strFX = dVarGX.FX(iB3);
                        c08.bc_ bc_VarBL = f81.b9.BL((int) dVarGX.getLong(iB4));
                        String strFX2 = dVarGX.FX(iB5);
                        String strFX3 = dVarGX.FX(iB6);
                        byte[] blob = dVarGX.getBlob(iB7);
                        c08.h hVar = c08.h.C;
                        c08.h hVarB0 = q33.k.B0(blob);
                        c08.h hVarB1 = q33.k.B0(dVarGX.getBlob(iB8));
                        long j30 = dVarGX.getLong(iB9);
                        long j60 = dVarGX.getLong(iB10);
                        long j68 = dVarGX.getLong(iB11);
                        int i = (int) dVarGX.getLong(iB12);
                        int iBH = f81.b9.BH((int) dVarGX.getLong(iB13));
                        long j90 = dVarGX.getLong(iB14);
                        long j100 = dVarGX.getLong(iB15);
                        long j101 = dVarGX.getLong(iB16);
                        long j102 = dVarGX.getLong(iB17);
                        boolean z8 = ((int) dVarGX.getLong(iB18)) != 0;
                        int iBK = f81.b9.BK((int) dVarGX.getLong(iB19));
                        int i24 = (int) dVarGX.getLong(iB20);
                        int i39 = (int) dVarGX.getLong(iB21);
                        long j103 = dVarGX.getLong(iB22);
                        int i100 = (int) dVarGX.getLong(iB23);
                        int i101 = (int) dVarGX.getLong(iB24);
                        String strFX4 = dVarGX.isNull(iB25) ? null : dVarGX.FX(iB25);
                        Integer numValueOf = dVarGX.isNull(iB26) ? null : Integer.valueOf((int) dVarGX.getLong(iB26));
                        Boolean boolValueOf = numValueOf != null ? Boolean.valueOf(numValueOf.intValue() != 0) : null;
                        int iBJ = f81.b9.BJ((int) dVarGX.getLong(iB27));
                        c18.f fVarCG = f81.b9.CG(dVarGX.getBlob(iB28));
                        boolean z10 = ((int) dVarGX.getLong(iB29)) != 0;
                        boolean z11 = ((int) dVarGX.getLong(iB30)) != 0;
                        boolean z12 = ((int) dVarGX.getLong(iB31)) != 0;
                        boolean z13 = true;
                        if (((int) dVarGX.getLong(iB32)) == 0) {
                            z13 = false;
                        }
                        arrayList.add(new z(strFX, bc_VarBL, strFX2, strFX3, hVarB0, hVarB1, j30, j60, j68, new c08.d(fVarCG, iBJ, z10, z11, z12, z13, dVarGX.getLong(iB33), dVarGX.getLong(iB34), f81.b9.R(dVarGX.getBlob(iB35))), i, iBH, j90, j100, j101, j102, z8, iBK, i24, i39, j103, i100, i101, strFX4, boolValueOf));
                        break;
                    }
                    return arrayList;
                } finally {
                    dVarGX.close();
                }
            case 1:
                bx bxVar = (bx) obj;
                bxVar.X(Float.intBitsToFloat((int) (j >> 32)));
                bxVar.Z(Float.intBitsToFloat((int) (j & 4294967295L)));
                bxVar.B5(k3.k.J(0.0f, 0.0f));
                return b2Var;
            case 2:
                k0.k kVar = (k0.k) obj;
                return kVar.F(new b63.b(new bv(p52.v.T(new k3.b1(j), new k3.b1(0L)), null, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (kVar.CF.J() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (kVar.CF.J() & 4294967295L)))) & 4294967295L), Float.intBitsToFloat((int) (kVar.CF.J() & 4294967295L)) * 0.6f, 0), (byte) 26));
            case 3:
                k6.f fVar = (k6.f) obj;
                fVar.F1();
                k6.h.CR(fVar, this.CG, fVar.D9(4.0f), k2.d.M(fVar.DQ(), (((long) Float.floatToRawIntBits(-fVar.D9(9.0f))) & 4294967295L) | (((long) Float.floatToRawIntBits(fVar.D9(9.0f))) << 32)), 0.0f, null, 0, 120);
                return b2Var;
            case 4:
                k6.h hVar2 = (k6.h) obj;
                float fD9 = hVar2.D9(m9.C);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(-fD9)) << 32);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar2.J() >> 32)) + (2.0f * fD9))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar2.J() & 4294967295L)) + fD9)) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (hVar2.J() & 4294967295L)) / hVar2.D9(m9.D);
                if (fIntBitsToFloat > 1.0f) {
                    fIntBitsToFloat = 1.0f;
                }
                k6.h.DJ(hVar2, this.CG, jFloatToRawIntBits, jFloatToRawIntBits2, fIntBitsToFloat, null, null, 0, 112);
                return b2Var;
            case 5:
                c61.h hVar3 = ((ch6) obj).CK;
                if (hVar3 != null && (cc0VarN = hVar3.N()) != null) {
                    z = cc0VarN.F() == j;
                }
                return Boolean.valueOf(z);
            case 6:
                k6.h hVar4 = (k6.h) obj;
                float fCeil = (float) Math.ceil(hVar4.D9(1.0f));
                k6.h.DJ(hVar4, this.CG, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar4.J() & 4294967295L)) - fCeil)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32), (((long) Float.floatToRawIntBits(fCeil)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar4.J() >> 32)))) << 32), 0.0f, null, null, 0, 120);
                return b2Var;
            case 7:
                k0.k kVar2 = (k0.k) obj;
                float fB = kVar2.B() * 1.0f;
                return kVar2.F(new d96.b(this.CG, (k2.h.H(kVar2.CF.J()) / 2.0f) - (fB / 2.0f), (Object) new k6.m(fB, 0.0f, 0, 0, c0.B2(new float[]{kVar2.B() * 4.0f, kVar2.B() * 2.0f}), 14), (byte) 1));
            case 8:
                k6.h hVar5 = (k6.h) obj;
                float fIntBitsToFloat2 = hVar5.getLayoutDirection() == rVar ? Float.intBitsToFloat((int) (hVar5.J() >> 32)) - hVar5.D9(12.0f) : hVar5.D9(12.0f);
                k6.h.F2(hVar5, this.CG, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar5.J() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32), hVar5.D9(1.0f), 0, null, 496);
                return b2Var;
            case 9:
                return Boolean.valueOf(j - ((Long) obj).longValue() >= 60000);
            case 10:
                k6.h hVar6 = (k6.h) obj;
                k6.h.F2(hVar6, this.CG, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar6.J() >> 32)) * 0.75f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar6.J() & 4294967295L)) * 0.25f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar6.J() >> 32)) * 0.25f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar6.J() & 4294967295L)) * 0.75f)) & 4294967295L), hVar6.D9(1.5f), 0, null, 496);
                return b2Var;
            case 11:
                k0.k kVar3 = (k0.k) obj;
                float fB2 = c38.L * kVar3.B();
                float f = c38.M;
                return kVar3.F(new d96.b(this.CG, fB2, (Object) c0.B2(new float[]{kVar3.B() * f, f * kVar3.B()}), (byte) 2));
            case 12:
                k6.h hVar7 = (k6.h) obj;
                float fD10 = hVar7.D9(2.0f);
                k6.h.DJ(hVar7, this.CG, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(hVar7.getLayoutDirection() == o6.r.CF ? 0.0f : Float.intBitsToFloat((int) (hVar7.J() >> 32)) - fD10)) << 32), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar7.J() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fD10)) << 32), 0.0f, null, null, 0, 120);
                return b2Var;
            case 13:
                k0.k kVar4 = (k0.k) obj;
                float fB3 = kVar4.B() * 4.0f;
                float f22 = -fB3;
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f22)) << 32) | (((long) Float.floatToRawIntBits(f22)) & 4294967295L);
                float f59 = fB3 * 2.0f;
                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (kVar4.CF.J() >> 32)) + f59)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (kVar4.CF.J() & 4294967295L)) + f59)) & 4294967295L);
                float fB4 = kVar4.B() * 10.0f;
                return kVar4.F(new f20.b8(this.CG, jFloatToRawIntBits3, jFloatToRawIntBits4, (((long) Float.floatToRawIntBits(fB4)) << 32) | (((long) Float.floatToRawIntBits(fB4)) & 4294967295L), new k6.m(kVar4.B() * 2.0f, 0.0f, 0, 0, null, 30), (byte) 0));
            case 14:
                k6.h hVar8 = (k6.h) obj;
                float fD11 = hVar8.D9(1.25f);
                float fH = ((k2.h.H(hVar8.J()) / 2.0f) - hVar8.D9(1.0f)) - fD11;
                for (int i102 = 0; i102 < 8; i102++) {
                    double d = (((double) i102) * 6.283185307179586d) / 8.0d;
                    k6.h.CR(hVar8, this.CG, fD11, k2.d.M(hVar8.DQ(), (((long) Float.floatToRawIntBits(((float) Math.cos(d)) * fH)) << 32) | (((long) Float.floatToRawIntBits(((float) Math.sin(d)) * fH)) & 4294967295L)), 0.0f, null, 0, 120);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                k6.h.DJ((k6.h) obj, this.CG, 0L, 0L, 0.0f, null, null, 0, 126);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                k0.k kVar5 = (k0.k) obj;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (kVar5.CF.J() >> 32)) / 2.0f;
                return kVar5.G(new bc7(fIntBitsToFloat3, (Object) fh.B5(kVar5, fIntBitsToFloat3), (Object) new k3.s(j, 5), (byte) 4));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((n1.b9) obj).B(bp.B, new bn(bz.CF, this.CG, 2, true));
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                k6.f fVar2 = (k6.f) obj;
                fVar2.F1();
                k6.h.F2(fVar2, this.CG, 0L, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar2.J() >> 32)))) << 32), 0.0f, 0, null, 504);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                k6.f fVar3 = (k6.f) obj;
                fVar3.F1();
                k6.h.F2(fVar3, this.CG, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar3.J() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar3.J() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar3.J() & 4294967295L)))) & 4294967295L), 0.0f, 0, null, 504);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return Boolean.valueOf(((h26.d) obj).B38() == j);
            case 21:
                k6.h hVar9 = (k6.h) obj;
                float fIntBitsToFloat4 = hVar9.getLayoutDirection() != rVar ? 0.0f : Float.intBitsToFloat((int) (hVar9.J() >> 32)) - 1.0f;
                float fD12 = hVar9.D9(8.0f);
                k6.h.DJ(hVar9, this.CG, (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) << 32) | (((long) Float.floatToRawIntBits(fD12)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar9.J() & 4294967295L)) - (fD12 * 2.0f))) & 4294967295L) | (((long) Float.floatToRawIntBits(1.0f)) << 32), 0.0f, null, null, 0, 120);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                k0.k kVar6 = (k0.k) obj;
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (kVar6.CF.J() >> 32)) / 12.0f;
                k6.m mVar = new k6.m(kVar6.B() * 1.5f, 0.0f, 1, 0, null, 26);
                float f83 = mVar.B / 2.0f;
                k3.l lVarB = k3.p.B();
                lVarB.M(f83, Float.intBitsToFloat((int) (kVar6.CF.J() & 4294967295L)) - f83);
                float f100 = 1.5f * fIntBitsToFloat5;
                float fIntBitsToFloat6 = (Float.intBitsToFloat((int) (kVar6.CF.J() >> 32)) * 2.0f) - (3.0f * f83);
                float f101 = fIntBitsToFloat5 * 20.0f;
                RectF rectF = lVarB.C;
                if (rectF == null) {
                    rectF = new RectF();
                    lVarB.C = rectF;
                }
                rectF.set(f83, f100, fIntBitsToFloat6, f101);
                Path path = lVarB.B;
                RectF rectF2 = lVarB.C;
                rectF2.getClass();
                path.arcTo(rectF2, 180.0f, 90.0f, false);
                return kVar6.F(new bw(lVarB, this.CG, mVar, (byte) 1));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                k6.h hVar10 = (k6.h) obj;
                k6.h.F2(hVar10, this.CG, 0L, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar10.J() >> 32)))) << 32), 0.0f, 0, null, 504);
                return b2Var;
            case 24:
                Long l = ((kt) obj).CK;
                return Boolean.valueOf((l != null ? l.longValue() : 0L) >= j);
            case 25:
                f94.bc_.DD((g04.bf) obj, j);
                return b2Var;
            case 26:
                k6.h hVar11 = (k6.h) obj;
                k6.h.DJ(hVar11, this.CG, 0L, k2.h.B(hVar11.J(), 0.0f, 1.0f, 1), 0.0f, null, null, 0, 122);
                return b2Var;
            case 27:
                List list = (List) obj;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    Object obj3 = g42.bd.B;
                    if (!g42.bd.Q((p4.b3) obj2, j)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() >= list.size()) {
                    return null;
                }
                return arrayList2;
            case 28:
                k6.h hVar12 = (k6.h) obj;
                k6.h.CR(hVar12, this.CG, Math.max(hVar12.D9(16.0f), k2.h.H(hVar12.J()) / 2.0f), 0L, 0.0f, null, 0, 124);
                return b2Var;
            default:
                k6.h hVar13 = (k6.h) obj;
                boolean z14 = hVar13.getLayoutDirection() == rVar;
                float fIntBitsToFloat7 = z14 ? 0.0f : Float.intBitsToFloat((int) (hVar13.J() >> 32));
                float f102 = z14 ? 1.0f : -1.0f;
                float fD13 = hVar13.D9(1.5f);
                for (int i103 = 1; i103 < 4; i103++) {
                    float fIntBitsToFloat8 = (Float.intBitsToFloat((int) (hVar13.J() >> 32)) * i103) / 3.0f;
                    k6.h.F2(hVar13, this.CG, (((long) Float.floatToRawIntBits((f102 * fIntBitsToFloat8) + fIntBitsToFloat7)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar13.J() & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat7)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar13.J() & 4294967295L)) - fIntBitsToFloat8)) & 4294967295L), fD13, 1, null, 480);
                }
                return b2Var;
        }
    }

    public /* synthetic */ bc_(long j, byte b) {
        this.CF = b;
        this.CG = j;
    }
}
