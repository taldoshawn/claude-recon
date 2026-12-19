package d37;

import d98.b45;
import d98.cr4;
import d98.zr;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bf implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ h9.c6 CH;

    public /* synthetic */ bf(h9.c6 c6Var, p69.b bVar, byte b) {
        this.CF = b;
        this.CH = c6Var;
        this.CG = bVar;
    }

    @Override // p69.b
    public final Object invoke() {
        d69.b2 b2VarH;
        byte b = this.CF;
        boolean z = false;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CH;
        p69.b bVar = this.CG;
        switch (b) {
            case 0:
                if (!((Boolean) c6Var.getValue()).booleanValue()) {
                    c6Var.setValue(Boolean.TRUE);
                    bVar.invoke();
                }
                return b2Var;
            case 1:
                if (!((Boolean) c6Var.getValue()).booleanValue()) {
                    c6Var.setValue(Boolean.TRUE);
                    bVar.invoke();
                }
                return b2Var;
            case 2:
                c6Var.setValue(Boolean.TRUE);
                bVar.invoke();
                return b2Var;
            case 3:
                c6Var.setValue(bVar);
                return b2Var;
            case 4:
                c6Var.setValue(Boolean.FALSE);
                bVar.invoke();
                return b2Var;
            case 5:
                c6Var.setValue(Boolean.FALSE);
                bVar.invoke();
                return b2Var;
            case 6:
                return Boolean.valueOf(((Boolean) bVar.invoke()).booleanValue() || ((d71.q) c6Var.getValue()).F.B6() || ((b2VarH = ((d71.q) c6Var.getValue()).F.H()) != null && b2VarH.F) || ((d71.q) c6Var.getValue()).F.LL.N() > 0);
            case 7:
                c6Var.setValue(Boolean.TRUE);
                bVar.invoke();
                return b2Var;
            case 8:
                c6Var.setValue(Boolean.FALSE);
                bVar.invoke();
                return b2Var;
            case 9:
                c6Var.setValue(Boolean.TRUE);
                bVar.invoke();
                return b2Var;
            case 10:
                c6Var.setValue(Boolean.FALSE);
                bVar.invoke();
                return b2Var;
            case 11:
                int i = b45.D;
                return new cr4(new zr((cr4) c6Var.getValue(), bVar, (byte) 3));
            case 12:
                return Boolean.valueOf(((Boolean) c6Var.getValue()).booleanValue() || ((Boolean) bVar.invoke()).booleanValue());
            case 13:
                return Boolean.valueOf(((Boolean) bVar.invoke()).booleanValue() || ((Boolean) c6Var.getValue()).booleanValue());
            case 14:
                return Boolean.valueOf(((Boolean) c6Var.getValue()).booleanValue() || ((Boolean) bVar.invoke()).booleanValue());
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                if (((p69.b) c6Var.getValue()).invoke() == null) {
                    bVar.invoke();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                c6Var.setValue(null);
                bVar.invoke();
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                bVar.invoke();
                p69.b bVar2 = (p69.b) c6Var.getValue();
                if (bVar2 != null) {
                    bVar2.invoke();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                c6Var.setValue(Boolean.TRUE);
                if (bVar != null) {
                    bVar.invoke();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                c6Var.setValue(f02.g.CG);
                bVar.invoke();
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return Boolean.valueOf(((Boolean) c6Var.getValue()).booleanValue() || ((Boolean) bVar.invoke()).booleanValue());
            case 21:
                return Boolean.valueOf(((Boolean) c6Var.getValue()).booleanValue() || ((Boolean) bVar.invoke()).booleanValue());
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                if (!((Boolean) c6Var.getValue()).booleanValue() && bVar != null && ((Boolean) bVar.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                bVar.invoke();
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 24:
                boolean zBooleanValue = ((Boolean) c6Var.getValue()).booleanValue();
                c6Var.setValue(Boolean.valueOf(!zBooleanValue));
                if (!zBooleanValue) {
                    bVar.invoke();
                }
                return b2Var;
            case 25:
                c6Var.setValue(Boolean.FALSE);
                bVar.invoke();
                return b2Var;
            case 26:
                if (((Boolean) c6Var.getValue()).booleanValue() && ((Boolean) bVar.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 27:
                p69.b bVar3 = (p69.b) c6Var.getValue();
                if (bVar3 != null) {
                    bVar3.invoke();
                }
                bVar.invoke();
                return b2Var;
            case 28:
                if (!((l04.cp) c6Var.getValue()).D.isEmpty() || (bVar != null && ((Boolean) bVar.invoke()).booleanValue())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                c6Var.setValue(Boolean.FALSE);
                bVar.invoke();
                return b2Var;
        }
    }

    public /* synthetic */ bf(p69.b bVar, h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = bVar;
        this.CH = c6Var;
    }
}
