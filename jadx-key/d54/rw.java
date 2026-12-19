package d54;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rw extends p70.s {
    public final /* synthetic */ byte CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw(Object obj, byte b) {
        super(obj, e59.j.class, "inTheRunBefore", "getInTheRunBefore()Z", 0);
        this.CG = b;
        switch (b) {
            case 2:
                super(obj, h9.c6.class, "value", "getValue()Ljava/lang/Object;", 0);
                break;
            case 3:
                super(obj, h9.c6.class, "value", "getValue()Ljava/lang/Object;", 0);
                break;
            case 4:
                super(obj, d98.mm.class, "selfStartRequested", "getSelfStartRequested()Z", 0);
                break;
            case 5:
                super(obj, d98.mm.class, "selfStartPlanSheetWaitBegan", "getSelfStartPlanSheetWaitBegan()Ljava/lang/Long;", 0);
                break;
            case 6:
                super(obj, h9.cf.class, "intValue", "getIntValue()I", 0);
                break;
            case 7:
                super(obj, h9.cf.class, "intValue", "getIntValue()I", 0);
                break;
            case 8:
                super(obj, h9.cf.class, "intValue", "getIntValue()I", 0);
                break;
            case 9:
                super(obj, h9.cf.class, "intValue", "getIntValue()I", 0);
                break;
            case 21:
                super(obj, h76.bm.class, "conditions", "getConditions()Lcom/anthropic/claude/login/attestation/AttestationConditions;", 0);
                break;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                super(obj, k56.nm.class, "isTopResumed", "isTopResumed()Z", 0);
                break;
            case 29:
                super(obj, g56.b9.class, "lastAccountId", "getLastAccountId-eBcHIug()Ljava/lang/String;", 0);
                break;
            default:
                break;
        }
    }

    @Override // p70.s
    public final void F(Object obj) {
        switch (this.CG) {
            case 0:
                ((e59.j) this.receiver).C = ((Boolean) obj).booleanValue();
                break;
            case 1:
                ((d69.cw) this.receiver).B.setValue((Boolean) obj);
                break;
            case 2:
                ((h9.c6) this.receiver).setValue(obj);
                break;
            case 3:
                ((h9.c6) this.receiver).setValue(obj);
                break;
            case 4:
                ((d98.mm) this.receiver).SW.setValue((Boolean) obj);
                break;
            case 5:
                ((d98.mm) this.receiver).SZ = (Long) obj;
                break;
            case 6:
                ((h9.cf) this.receiver).P(((Number) obj).intValue());
                break;
            case 7:
                ((h9.cf) this.receiver).P(((Number) obj).intValue());
                break;
            case 8:
                ((h9.cf) this.receiver).P(((Number) obj).intValue());
                break;
            case 9:
                ((h9.cf) this.receiver).P(((Number) obj).intValue());
                break;
            case 10:
                ((d98.mm) this.receiver).SW.setValue((Boolean) obj);
                break;
            case 11:
                ((d98.mm) this.receiver).SZ = (Long) obj;
                break;
            case 12:
                ((h9.c6) this.receiver).setValue(obj);
                break;
            case 13:
                ((f26.b6) this.receiver).CM.setValue((String) obj);
                break;
            case 14:
                ((f26.b6) this.receiver).CK.setValue((String) obj);
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((f99.b) this.receiver).B(((Number) obj).intValue());
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((f99.b) this.receiver).B(((Number) obj).intValue());
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((d89.l1) this.receiver).F(((Boolean) obj).booleanValue());
                break;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((f91.b1) this.receiver).P((f91.bs) obj);
                break;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((g90.b9) this.receiver).W.setValue((Boolean) obj);
                break;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((m3.cf) this.receiver).B = obj;
                break;
            case 21:
                ((h76.bm) this.receiver).F = (h76.h) obj;
                break;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((h9.c6) this.receiver).setValue(obj);
                break;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((k56.nm) this.receiver).B.setValue((Boolean) obj);
                break;
            case 24:
                ((j01.cb) this.receiver).D.setValue((j02.v) obj);
                break;
            case 25:
                ((i99.bt) this.receiver).DZ.setValue((Boolean) obj);
                break;
            case 26:
                ((j49.r) this.receiver).B = ((Boolean) obj).booleanValue();
                break;
            case 27:
                ((h9.cf) this.receiver).P(((Number) obj).intValue());
                break;
            case 28:
                ((h9.c6) this.receiver).setValue(obj);
                break;
            default:
                ((g56.b9) this.receiver).C3(((k32.c) obj).B);
                break;
        }
    }

    @Override // p70.s, p77.f
    public final Object get() {
        switch (this.CG) {
            case 0:
                return Boolean.valueOf(((e59.j) this.receiver).C);
            case 1:
                Boolean bool = (Boolean) ((d69.cw) this.receiver).B.getValue();
                bool.getClass();
                return bool;
            case 2:
                return ((h9.c6) this.receiver).getValue();
            case 3:
                return ((h9.c6) this.receiver).getValue();
            case 4:
                Boolean bool2 = (Boolean) ((d98.mm) this.receiver).SW.getValue();
                bool2.booleanValue();
                return bool2;
            case 5:
                return ((d98.mm) this.receiver).SZ;
            case 6:
                return Integer.valueOf(((h9.cf) this.receiver).N());
            case 7:
                return Integer.valueOf(((h9.cf) this.receiver).N());
            case 8:
                return Integer.valueOf(((h9.cf) this.receiver).N());
            case 9:
                return Integer.valueOf(((h9.cf) this.receiver).N());
            case 10:
                Boolean bool3 = (Boolean) ((d98.mm) this.receiver).SW.getValue();
                bool3.booleanValue();
                return bool3;
            case 11:
                return ((d98.mm) this.receiver).SZ;
            case 12:
                return ((h9.c6) this.receiver).getValue();
            case 13:
                return (String) ((f26.b6) this.receiver).CM.getValue();
            case 14:
                return (String) ((f26.b6) this.receiver).CK.getValue();
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return Integer.valueOf(((f99.b) this.receiver).C.N());
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Integer.valueOf(((f99.b) this.receiver).C.N());
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                Boolean bool4 = (Boolean) ((d89.l1) this.receiver).W.B().getValue();
                bool4.booleanValue();
                return bool4;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return ((f91.b1) this.receiver).B5;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                Boolean bool5 = (Boolean) ((g90.b9) this.receiver).W.getValue();
                bool5.getClass();
                return bool5;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return ((m3.cf) this.receiver).B;
            case 21:
                return ((h76.bm) this.receiver).F;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return ((h9.c6) this.receiver).getValue();
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return Boolean.valueOf(((k56.nm) this.receiver).B());
            case 24:
                return (j02.v) ((j01.cb) this.receiver).D.getValue();
            case 25:
                Boolean bool6 = (Boolean) ((i99.bt) this.receiver).DZ.getValue();
                bool6.booleanValue();
                return bool6;
            case 26:
                return Boolean.valueOf(((j49.r) this.receiver).B);
            case 27:
                return Integer.valueOf(((h9.cf) this.receiver).N());
            case 28:
                return ((h9.c6) this.receiver).getValue();
            default:
                String strR = ((g56.b9) this.receiver).R();
                if (strR != null) {
                    return new k32.c(strR);
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rw(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.CG = b;
    }
}
