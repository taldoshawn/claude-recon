package d71;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gq implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;

    public /* synthetic */ gq(h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = c6Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CG;
        switch (b) {
            case 0:
                List list = h0.D;
                Boolean bool = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool.getClass();
                return bool;
            case 1:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case 2:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 3:
                return (d69.j) c6Var.getValue();
            case 4:
                return (d68.h9) c6Var.getValue();
            case 5:
                return (d68.h9) c6Var.getValue();
            case 6:
                h9.b7 b7Var = k9.B;
                Boolean bool2 = (Boolean) c6Var.getValue();
                bool2.booleanValue();
                return bool2;
            case 7:
                return (p69.j) c6Var.getValue();
            case 8:
                k3.b1 b1Var = (k3.b1) c6Var.getValue();
                if (b1Var != null) {
                    return Boolean.valueOf(h14.f8.B(b1Var.B));
                }
                return null;
            case 9:
                Boolean bool3 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool3.getClass();
                return bool3;
            case 10:
                Boolean bool4 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool4.getClass();
                return bool4;
            case 11:
                c6Var.setValue(Boolean.valueOf(!((Boolean) c6Var.getValue()).booleanValue()));
                return b2Var;
            case 12:
                Boolean bool5 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool5.getClass();
                return bool5;
            case 13:
                Boolean bool6 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool6.getClass();
                return bool6;
            case 14:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                Boolean bool7 = (Boolean) c6Var.getValue();
                bool7.booleanValue();
                return bool7;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                Boolean bool8 = (Boolean) c6Var.getValue();
                bool8.booleanValue();
                return bool8;
            case 21:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                Boolean bool9 = (Boolean) c6Var.getValue();
                bool9.booleanValue();
                return bool9;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 24:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case 25:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 26:
                return (e4.cz) c6Var.getValue();
            case 27:
                Boolean bool10 = (Boolean) c6Var.getValue();
                bool10.getClass();
                return bool10;
            case 28:
                return (d77.bc_) ((p69.b) c6Var.getValue()).invoke();
            default:
                return (d73.b) c6Var.getValue();
        }
    }
}
