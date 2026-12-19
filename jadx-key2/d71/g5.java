package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g5 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ p69.g CH;

    public /* synthetic */ g5(String str, p69.g gVar, byte b) {
        this.CF = b;
        this.CG = str;
        this.CH = gVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        String str = this.CG;
        p69.g gVar = this.CH;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) gVar.invoke(new k32.c2(str));
                bool.booleanValue();
                return bool;
            case 1:
                boolean z = false;
                if (str != null && ((Boolean) gVar.invoke(k32.c2.B(str))).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                boolean z8 = false;
                if (str != null && ((Boolean) gVar.invoke(k32.c2.B(str))).booleanValue()) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 3:
                gVar.invoke(new k32.c2(str));
                return b2Var;
            case 4:
                gVar.invoke(new k32.b5(str));
                return b2Var;
            case 5:
                gVar.invoke(new k32.b5(str));
                return b2Var;
            case 6:
                gVar.invoke(new k32.b5(str));
                return b2Var;
            case 7:
                return (p24.b0) gVar.invoke(str);
            case 8:
                gVar.invoke(str);
                return b2Var;
            case 9:
                gVar.invoke(str);
                return b2Var;
            case 10:
                gVar.invoke(d74.bm.CD(str));
                return b2Var;
            case 11:
                gVar.invoke(str);
                return b2Var;
            case 12:
                gVar.invoke(str);
                return b2Var;
            case 13:
                gVar.invoke(d74.bm.CD(str));
                return b2Var;
            case 14:
                gVar.invoke(str);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                gVar.invoke(new k32.c2(str));
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                gVar.invoke(str);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                gVar.invoke(str);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                gVar.invoke(str);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                gVar.invoke(str);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                gVar.invoke(str);
                return b2Var;
            case 21:
                gVar.invoke(new k32.b9(str));
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                gVar.invoke(new k32.b9(str));
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return d98.fq.F(str, gVar);
            case 24:
                gVar.invoke(str);
                return b2Var;
            case 25:
                gVar.invoke(new k32.dn(str));
                return b2Var;
            case 26:
                gVar.invoke(str);
                return b2Var;
            case 27:
                gVar.invoke(str);
                return b2Var;
            case 28:
                gVar.invoke(str);
                return b2Var;
            default:
                gVar.invoke(str);
                return b2Var;
        }
    }

    public /* synthetic */ g5(p69.g gVar, String str, byte b) {
        this.CF = b;
        this.CH = gVar;
        this.CG = str;
    }
}
