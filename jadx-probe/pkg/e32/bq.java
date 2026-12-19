package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bq implements p69.b {
    public final /* synthetic */ byte CF;

    public /* synthetic */ bq(byte b) {
        this.CF = b;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return b2Var;
            case 6:
                return Float.valueOf(1.0f);
            case 7:
                return null;
            case 8:
            case 9:
                return b2Var;
            case 10:
                return Float.valueOf(Float.NaN);
            case 11:
            case 12:
                return b2Var;
            case 13:
                return null;
            case 14:
                return new p79.v("\r\n|[\r\u000b\f\u0085\u2028\u2029]");
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Float.valueOf(0.0f);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return null;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return h9.j.BH(Boolean.FALSE);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return null;
            case 21:
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
                return b2Var;
            default:
                return h9.j.BH(Boolean.FALSE);
        }
    }
}
