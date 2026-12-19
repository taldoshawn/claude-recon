package d37;

import d54.bp7;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;

    public /* synthetic */ r(h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CG;
        switch (b) {
            case 0:
                return (g74.b1) ((p69.b) c6Var.getValue()).invoke();
            case 1:
                Boolean bool = (Boolean) c6Var.getValue();
                bool.getClass();
                return bool;
            case 2:
                p51.p pVar = com.anthropic.claude.app.p.B;
                return (h0.jh) ((p69.b) c6Var.getValue()).invoke();
            case 3:
                c6Var.setValue(null);
                return b2Var;
            case 4:
                Boolean bool2 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool2.getClass();
                return bool2;
            case 5:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case 6:
                Boolean bool3 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool3.getClass();
                return bool3;
            case 7:
                return (bp7) c6Var.getValue();
            case 8:
                return (bp7) c6Var.getValue();
            case 9:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 10:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 11:
                h48.ff ffVar = (h48.ff) c6Var.getValue();
                if (ffVar != null) {
                    j4.l lVarB = j4.k.B();
                    p69.g gVarG = lVarB != null ? lVarB.G() : null;
                    j4.l lVarC = j4.k.C(lVarB);
                    try {
                        int iG = ffVar.G();
                        float fFloatValue = ((Number) ffVar.D.G()).floatValue();
                        boolean z8 = ((float) (iG - (fFloatValue != 0.0f ? p72.c.D(((float) ffVar.G()) * fFloatValue) : 0))) > ffVar.F * 0.75f;
                        j4.k.F(lVarB, lVarC, gVarG);
                        z = z8;
                    } catch (Throwable th) {
                        j4.k.F(lVarB, lVarC, gVarG);
                        throw th;
                    }
                }
                return Boolean.valueOf(z);
            case 12:
                return d54.kl.BD((Iterable) ((p69.b) c6Var.getValue()).invoke());
            case 13:
                Boolean bool4 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool4.getClass();
                return bool4;
            case 14:
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                c6Var.setValue(Boolean.FALSE);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                Boolean bool5 = (Boolean) c6Var.getValue();
                bool5.booleanValue();
                return bool5;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                Boolean bool6 = (Boolean) c6Var.getValue();
                bool6.getClass();
                return bool6;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                Boolean bool7 = (Boolean) c6Var.getValue();
                bool7.getClass();
                return bool7;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                Boolean bool8 = (Boolean) c6Var.getValue();
                bool8.getClass();
                return bool8;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 21:
                Boolean bool9 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool9.getClass();
                return bool9;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return (l07.h) ((p69.b) c6Var.getValue()).invoke();
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                Boolean bool10 = (Boolean) c6Var.getValue();
                bool10.getClass();
                return bool10;
            case 24:
                return (String) ((p69.b) c6Var.getValue()).invoke();
            case 25:
                return (String) ((p69.b) c6Var.getValue()).invoke();
            case 26:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 27:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 28:
                Boolean bool11 = (Boolean) ((p69.b) c6Var.getValue()).invoke();
                bool11.getClass();
                return bool11;
            default:
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
        }
    }
}
