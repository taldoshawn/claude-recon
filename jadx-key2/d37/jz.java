package d37;

import f16.w3;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jz implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.cf CG;

    public /* synthetic */ jz(h9.cf cfVar, byte b) {
        this.CF = b;
        this.CG = cfVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.cf cfVar = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(cfVar.N() > 0);
            case 1:
                b5.X(1, cfVar);
                return b2Var;
            case 2:
                b5.X(1, cfVar);
                return b2Var;
            case 3:
                return Integer.valueOf(cfVar.N());
            case 4:
                b5.X(1, cfVar);
                return b2Var;
            case 5:
                b5.X(1, cfVar);
                return b2Var;
            case 6:
                b5.X(1, cfVar);
                return b2Var;
            case 7:
                b5.X(1, cfVar);
                return b2Var;
            case 8:
                b5.X(1, cfVar);
                return b2Var;
            case 9:
                return Integer.valueOf(cfVar.N());
            case 10:
                return Integer.valueOf(cfVar.N());
            case 11:
                return Integer.valueOf(cfVar.N());
            case 12:
                float f = w3.B;
                return Integer.valueOf(cfVar.N());
            case 13:
                return Integer.valueOf(cfVar.N());
            case 14:
                b5.X(1, cfVar);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                b5.X(1, cfVar);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                b5.X(1, cfVar);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                b5.X(1, cfVar);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                b5.X(1, cfVar);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                b5.X(1, cfVar);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return (String) f44.bq.B.get(cfVar.N());
            case 21:
                return Integer.valueOf(cfVar.N());
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return Boolean.valueOf(cfVar.N() > 0);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return Integer.valueOf(cfVar.N());
            case 24:
                return Integer.valueOf(cfVar.N());
            case 25:
                return Integer.valueOf(cfVar.N());
            case 26:
                return Integer.valueOf(cfVar.N());
            case 27:
                return Boolean.valueOf(cfVar.N() != 0);
            case 28:
                b5.X(1, cfVar);
                return b2Var;
            default:
                return Integer.valueOf(cfVar.N());
        }
    }
}
