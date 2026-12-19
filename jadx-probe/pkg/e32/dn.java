package e32;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dn implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;

    public /* synthetic */ dn(h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x013f  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(ft.R(c6Var));
            case 1:
                Boolean bool = (Boolean) c6Var.getValue();
                bool.getClass();
                return bool;
            case 2:
                k61.cm cmVarQ = ((k61.cc) c6Var.getValue()).Q();
                if (cmVarQ != null) {
                    z = ((k61.cc) c6Var.getValue()).C(cmVarQ) ? false : true;
                }
                return Boolean.valueOf(!z);
            case 3:
                return Boolean.valueOf(ft.R(c6Var));
            case 4:
                p69.b bVar = (p69.b) c6Var.getValue();
                if (bVar != null) {
                    return (n4.bn) bVar.invoke();
                }
                return null;
            case 5:
                p69.b bVar2 = (p69.b) c6Var.getValue();
                if (bVar2 != null) {
                    return (n4.bn) bVar2.invoke();
                }
                return null;
            case 6:
                return Boolean.valueOf(c6Var.getValue() != null);
            case 7:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case 8:
                return (List) ((p69.b) c6Var.getValue()).invoke();
            case 9:
                Boolean bool2 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool2.getClass();
                return bool2;
            case 10:
                Boolean bool3 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool3.getClass();
                return bool3;
            case 11:
                return Integer.valueOf(((Number) ((p69.b) c6Var.getValue()).invoke()).intValue());
            case 12:
                ((p69.g) c6Var.getValue()).invoke(null);
                return b2Var;
            case 13:
                Boolean bool4 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool4.getClass();
                return bool4;
            case 14:
                Boolean bool5 = (Boolean) c6Var.getValue();
                bool5.getClass();
                return bool5;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return (e4.cz) c6Var.getValue();
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                c6Var.setValue(null);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                c6Var.setValue(null);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                Boolean bool6 = (Boolean) c6Var.getValue();
                bool6.getClass();
                return bool6;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((k61.b8) c6Var.getValue()).D(k61.b7.CF);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return (o6.h) ((p69.b) c6Var.getValue()).invoke();
            case 21:
                Boolean bool7 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool7.getClass();
                return bool7;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                c6Var.setValue(null);
                return b2Var;
            case 24:
                return (f04.cr) c6Var.getValue();
            case 25:
                c6Var.setValue(null);
                return b2Var;
            case 26:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case 27:
                Boolean bool8 = (Boolean) c6Var.getValue();
                bool8.booleanValue();
                return bool8;
            case 28:
                return (f04.cp) c6Var.getValue();
            default:
                if (c6Var != null) {
                    return (List) c6Var.getValue();
                }
                return null;
        }
    }
}
