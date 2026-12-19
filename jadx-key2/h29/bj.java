package h29;

import h34.jn;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bj implements p69.b {
    public final /* synthetic */ byte CF;

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                return h9.j.BH(Boolean.FALSE);
            case 1:
                return bp.CH;
            case 2:
                return b2Var;
            case 3:
                return h9.j.BH(Boolean.FALSE);
            case 4:
                return new g3.w((String) null, 3);
            case 5:
                return new k51.c8();
            case 6:
                return h9.j.BH(Boolean.FALSE);
            case 7:
            case 8:
            case 9:
                return b2Var;
            case 10:
                return null;
            case 11:
            case 12:
            case 13:
                return b2Var;
            case 14:
                return "";
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return jn.CF;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
            case 21:
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return b2Var;
            case 24:
                return new h36.bx();
            case 25:
                return new h36.bx();
            case 26:
                return b2Var;
            case 27:
                return h9.j.BH(Boolean.FALSE);
            case 28:
                return h9.j.BH(Boolean.FALSE);
            default:
                return b2Var;
        }
    }

    public /* synthetic */ bj(byte b) {
        this.CF = b;
    }
}
