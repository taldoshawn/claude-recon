package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h6 implements p69.b {
    public final /* synthetic */ byte CF;

    public /* synthetic */ h6(byte b) {
        this.CF = b;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = 17;
        switch (this.CF) {
            case 0:
                return p51.b2.B;
            case 1:
                return p51.b2.B;
            case 2:
                return null;
            case 3:
                i9.d dVar = g3.F;
                if (dVar != null) {
                    return dVar;
                }
                i9.d dVar2 = new i9.d(1942786947, new d37.cr((byte) 18), false);
                g3.F = dVar2;
                return dVar2;
            case 4:
                return h9.j.BH(Boolean.FALSE);
            case 5:
                return null;
            case 6:
                return p51.b2.B;
            case 7:
                return null;
            case 8:
                return new fb((byte) 22);
            case 9:
                return null;
            case 10:
                return b61.q.F();
            case 11:
                return 0;
            case 12:
                return null;
            case 13:
                return p51.b2.B;
            case 14:
                return new c26.b5((byte) 13);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return new c13.p(Boolean.TRUE, b);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new c13.p(Boolean.TRUE, b);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return null;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return 205;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return new d72.q0(null, 0, new p51.k(0, 0));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return p51.b2.B;
            case 21:
                return k51.bc_.CF;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return h9.j.BH(Boolean.FALSE);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return h9.j.BH(Boolean.FALSE);
            case 24:
                return p51.b2.B;
            case 25:
                return h9.j.BH(null);
            case 26:
                return h9.j.BH(Boolean.FALSE);
            case 27:
                return h9.j.BH(Boolean.FALSE);
            case 28:
                return h9.j.BH(null);
            default:
                return new h9.cf(0);
        }
    }
}
