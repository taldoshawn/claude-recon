package e32;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;

    public /* synthetic */ r(h9.c6 c6Var, byte b) {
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
                d3.ck ckVar = s.B;
                return (e38.bh) c6Var.getValue();
            case 1:
                p69.b bVar = (p69.b) c6Var.getValue();
                if (bVar != null) {
                    bVar.invoke();
                }
                return b2Var;
            case 2:
                p69.b bVar2 = (p69.b) c6Var.getValue();
                if (bVar2 != null) {
                    bVar2.invoke();
                }
                return b2Var;
            case 3:
                Boolean bool = (Boolean) c6Var.getValue();
                bool.booleanValue();
                return bool;
            case 4:
                Boolean bool2 = (Boolean) c6Var.getValue();
                bool2.getClass();
                return bool2;
            case 5:
                c6Var.setValue(null);
                return b2Var;
            case 6:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 7:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 8:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case 9:
                p69.b bVar3 = (p69.b) c6Var.getValue();
                if (bVar3 != null) {
                    bVar3.invoke();
                }
                return b2Var;
            case 10:
                c6Var.setValue(null);
                return b2Var;
            case 11:
                if (!((Boolean) c6Var.getValue()).booleanValue()) {
                    c6Var.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 12:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 13:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 14:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                List list = e36.c2.B;
                return (p69.g) c6Var.getValue();
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                Boolean bool3 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool3.getClass();
                return bool3;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 21:
                c6Var.setValue(null);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                c6Var.setValue(null);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return (m4.dt) c6Var.getValue();
            case 24:
                Boolean bool4 = (Boolean) c6Var.getValue();
                bool4.booleanValue();
                return bool4;
            case 25:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case 26:
                c6Var.setValue(e50.v.CF);
                return b2Var;
            case 27:
                c6Var.setValue(e50.v.CG);
                return b2Var;
            case 28:
                c6Var.setValue(e50.v.CH);
                return b2Var;
            default:
                Boolean bool5 = (Boolean) c6Var.getValue();
                bool5.booleanValue();
                return bool5;
        }
    }
}
