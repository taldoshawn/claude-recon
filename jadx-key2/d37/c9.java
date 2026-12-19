package d37;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c9 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;

    public /* synthetic */ c9(k58.q qVar, h9.c6 c6Var) {
        this.CF = (byte) 14;
        this.CG = c6Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CG;
        switch (b) {
            case 0:
                p51.p pVar = com.anthropic.claude.app.p.B;
                return (h0.jh) ((p69.b) c6Var.getValue()).invoke();
            case 1:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 2:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case 3:
                Boolean bool = (Boolean) c6Var.getValue();
                bool.booleanValue();
                return bool;
            case 4:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case 5:
                c6Var.setValue(null);
                return b2Var;
            case 6:
                c6Var.setValue(null);
                return b2Var;
            case 7:
                c6Var.setValue(null);
                return b2Var;
            case 8:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 9:
                Boolean bool2 = (Boolean) c6Var.getValue();
                bool2.booleanValue();
                return bool2;
            case 10:
                Boolean bool3 = (Boolean) c6Var.getValue();
                bool3.booleanValue();
                return bool3;
            case 11:
                j6.w wVar = d51.cb.B;
                Boolean bool4 = (Boolean) c6Var.getValue();
                bool4.booleanValue();
                return bool4;
            case 12:
                j6.w wVar2 = d51.cb.B;
                Boolean bool5 = (Boolean) c6Var.getValue();
                bool5.booleanValue();
                return bool5;
            case 13:
                return (String) c6Var.getValue();
            case 14:
                ((p69.g) c6Var.getValue()).invoke(new l04.fk("pewterTiles"));
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                Boolean bool6 = (Boolean) c6Var.getValue();
                bool6.getClass();
                return bool6;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 21:
                Boolean bool7 = (Boolean) c6Var.getValue();
                bool7.booleanValue();
                return bool7;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case 24:
                ((d54.gc) c6Var.getValue()).H.invoke(new c9(c6Var, (byte) 25));
                return Boolean.TRUE;
            case 25:
                ((d54.gc) c6Var.getValue()).D.invoke();
                return b2Var;
            case 26:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 27:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 28:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            default:
                return Boolean.valueOf(((d56.c) c6Var.getValue()) == d56.c.CF);
        }
    }

    public /* synthetic */ c9(h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = c6Var;
    }
}
