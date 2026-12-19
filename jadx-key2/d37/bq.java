package d37;

import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.router.model.Destination;
import com.anthropic.router.model.Overlay;
import d54.b97;
import d54.bd9;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bq implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;

    public /* synthetic */ bq(h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = c6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        String url;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CG;
        Object[] objArr = 0;
        byte b44 = 1;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                c6Var.setValue(bool);
                return b2Var;
            case 1:
                f3 f3VarF = dh.F((String) obj, null, false, new c77.f((byte) 5));
                f0 f0Var = !(f3VarF instanceof f0) ? null : (f0) f3VarF;
                boolean zH = false;
                if (f0Var != null && (url = f0Var.getUrl()) != null && !f04.fx.BV(url)) {
                    j1 j1Var = (j1) c6Var.getValue();
                    if (j1Var != null) {
                        zH = p70.q.H(j1Var.B, url);
                    } else {
                        c6Var.setValue(new j1(url, true));
                        zH = true;
                    }
                }
                return Boolean.valueOf(zH);
            case 2:
                return (p69.g) ((p69.g) c6Var.getValue()).invoke((l04.fd) obj);
            case 3:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                ((p69.g) c6Var.getValue()).invoke(bool2);
                return b2Var;
            case 4:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                ((p69.g) c6Var.getValue()).invoke(bool3);
                return b2Var;
            case 5:
                return new d47.cd(c6Var, objArr == true ? 1 : 0);
            case 6:
                c6Var.setValue(new k2.d(m1.x.H((m1.bh) obj, true).M()));
                return b2Var;
            case 7:
                Boolean bool4 = (Boolean) ((p69.g) c6Var.getValue()).invoke((ClaudeAppOverlay.ShellPlacedViewer) obj);
                bool4.getClass();
                return bool4;
            case 8:
                return (o6.h) ((p69.b) c6Var.getValue()).invoke();
            case 9:
                boolean z = ((Number) ((d3.g) obj).G()).floatValue() > 0.0f;
                bd9 bd9Var = b97.B;
                c6Var.setValue(Boolean.valueOf(z));
                return b2Var;
            case 10:
                ((p69.g) c6Var.getValue()).invoke((String) obj);
                return b2Var;
            case 11:
                c26.b5 b5Var = d68.kz.B;
                return (d68.gl) ((p69.g) c6Var.getValue()).invoke((d68.gl) obj);
            case 12:
                c6Var.setValue(Boolean.valueOf(!((Boolean) obj).booleanValue()));
                return b2Var;
            case 13:
                Boolean bool5 = (Boolean) obj;
                bool5.getClass();
                Boolean bool6 = (Boolean) ((p69.g) c6Var.getValue()).invoke(bool5);
                bool6.getClass();
                return bool6;
            case 14:
                b5.B3((k1.b6) obj, c6Var);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                Destination destination = (Destination) obj;
                p69.g gVar = (p69.g) c6Var.getValue();
                if (gVar != null) {
                    gVar.invoke(destination);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new d47.cd(c6Var, b44);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                Overlay overlay = (Overlay) obj;
                p69.g gVar2 = (p69.g) c6Var.getValue();
                if (gVar2 != null) {
                    gVar2.invoke(overlay);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((p69.g) c6Var.getValue()).invoke((p80.n) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                c6Var.setValue((o6.q) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                if (c6Var != null) {
                    c6Var.setValue(Boolean.FALSE);
                }
                return b2Var;
            case 21:
                String str = (String) obj;
                p51.k kVar = (p51.k) c6Var.getValue();
                c6Var.setValue(new p51.k(Integer.valueOf((kVar != null ? ((Number) kVar.CF).intValue() : 0) + 1), str));
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                Boolean bool7 = (Boolean) obj;
                bool7.booleanValue();
                c6Var.setValue(bool7);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                Boolean bool8 = (Boolean) obj;
                bool8.booleanValue();
                c6Var.setValue(bool8);
                return b2Var;
            case 24:
                Overlay overlay2 = (Overlay) obj;
                p69.g gVar3 = (p69.g) c6Var.getValue();
                if (gVar3 != null) {
                    gVar3.invoke(overlay2);
                }
                return b2Var;
            case 25:
                Boolean bool9 = (Boolean) obj;
                bool9.booleanValue();
                c6Var.setValue(bool9);
                return b2Var;
            case 26:
                Boolean bool10 = (Boolean) obj;
                bool10.booleanValue();
                c6Var.setValue(bool10);
                return b2Var;
            case 27:
                c6Var.setValue(Boolean.valueOf(!((Boolean) obj).booleanValue()));
                return b2Var;
            case 28:
                return new d65.v(c6Var, (byte) 6);
            default:
                b5.B3((k1.b6) obj, c6Var);
                return b2Var;
        }
    }
}
