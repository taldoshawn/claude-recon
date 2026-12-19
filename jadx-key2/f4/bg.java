package f4;

import android.app.ActivityManager;
import android.content.Intent;
import c70.n5;
import c70.nh;
import com.anthropic.claude.deeplink.CallWindowActivity;
import f16.b09;
import f16.z9;
import f41.gb;
import f41.h1;
import f41.l0;
import h75.m3;
import i82.dt;
import k32.dn;
import k32.f5;
import k58.f0;

/* JADX INFO: loaded from: classes2.dex */
public final class bg implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ bg(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x019f  */
    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj = this.CG;
        Object obj2 = this.CH;
        switch (b) {
            case 0:
                ((p69.b) obj).invoke();
                d8.c.C((d8.p) obj2);
                return b2Var;
            case 1:
                String str = ((l0) obj).B;
                String str2 = null;
                if (str != null) {
                    f5 f5Var = new f5(str);
                    h1 h1Var = (h1) obj2;
                    if (h1Var.C.F()) {
                        g21.k kVar = h1Var.B;
                        gb.C.getClass();
                        if (!g21.p.C(kVar, gb.K())) {
                            f5Var = null;
                        }
                    } else {
                        f5Var = null;
                    }
                    if (f5Var != null) {
                        str2 = f5Var.B;
                    }
                }
                if (str2 != null) {
                    return new f5(str2);
                }
                return null;
            case 2:
                String str3 = (String) obj;
                String strB3 = null;
                if (str3 != null) {
                    k32.d9 d9Var = new k32.d9(str3);
                    if (!p70.q.H(((b09) obj2).T(d9Var.B), z9.CH)) {
                        d9Var = null;
                    }
                    String str4 = d9Var != null ? d9Var.B : null;
                    if (str4 != null) {
                        strB3 = k26.h.B3(new k26.d(str4, true));
                    }
                }
                if (strB3 != null) {
                    return new k32.c7(strB3);
                }
                return null;
            case 3:
                ((f91.b6) obj).K = (Object[]) obj2;
                return b2Var;
            case 4:
                CallWindowActivity callWindowActivity = (CallWindowActivity) obj;
                int i = CallWindowActivity.CH;
                ((CallWindowActivity.b) callWindowActivity.CF.getValue()).C = true;
                if (!CallWindowActivity.L()) {
                    Intent intent = callWindowActivity.getIntent();
                    intent.getClass();
                    callWindowActivity.H(intent, (ActivityManager.AppTask) obj2);
                }
                return b2Var;
            case 5:
                c68.m.H(((m3) obj).CN, new nh((n5) obj2, (byte) 0));
                return b2Var;
            case 6:
                ((p69.g) obj).invoke((i54.b) obj2);
                return b2Var;
            case 7:
                ((p69.g) obj).invoke(((i55.c) obj2).JX);
                return b2Var;
            case 8:
                e81.bc_ bc_Var = (e81.bc_) ((e81.b9) obj2);
                ((p69.j) obj).invoke(bc_Var.JZ, new f5(bc_Var.JX));
                return b2Var;
            case 9:
                ((p69.g) obj).invoke((i79.cp) obj2);
                return b2Var;
            case 10:
                ((p69.b) obj).invoke();
                ((d51.ch) obj2).invoke();
                return b2Var;
            case 11:
                f0 f0Var = ((dt) obj).C;
                i82.d5 d5Var = (i82.d5) ((i82.d8) obj2);
                String str5 = d5Var.B.B;
                if (!d5Var.D) {
                    str5 = null;
                }
                f0Var.F = str5;
                return b2Var;
            case 12:
                dn dnVar = new dn((String) obj);
                i88.ck ckVar = (i88.ck) obj2;
                String str6 = dnVar.B;
                if (ckVar.K.C(str6) == null || ckVar.B6(str6)) {
                    dnVar = null;
                }
                String str7 = dnVar != null ? dnVar.B : null;
                if (str7 != null) {
                    return new dn(str7);
                }
                return null;
            case 13:
                h9.c6 c6Var = (h9.c6) obj2;
                String str8 = ((j29.d) obj).B;
                c6Var.setValue(str8 != null ? new g25.v(str8) : null);
                return b2Var;
            case 14:
                ((p69.g) obj).invoke((j29.g) obj2);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((j10.d) obj).invoke((j34.g) obj2);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((h39.t) obj).invoke((j34.g) obj2);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((p69.g) obj).invoke(((p32.l) obj2).B);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                j47.f fVar = (j47.f) obj;
                c78.c0 c0Var = (c78.c0) obj2;
                if (fVar.B() == j47.d.CF) {
                    fVar.G.setValue(c0Var);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                j51.k kVar2 = (j51.k) obj;
                if (kVar2.P2() == null) {
                    kVar2.K2.setValue((d28.b1) obj2);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((j62.q) obj).invoke((j62.b5) obj2);
                return b2Var;
            case 21:
                ((p69.g) obj).invoke((e81.b7) obj2);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((j59.s) obj).invoke(new k32.bp(((e81.b7) obj2).CF.B));
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((p69.g) obj).invoke((d08.c7) obj2);
                return b2Var;
            default:
                h9.c6 c6Var2 = (h9.c6) obj2;
                String str9 = ((d08.c7) obj).H;
                if (str9 == null) {
                    str9 = null;
                }
                c6Var2.setValue(str9);
                return b2Var;
        }
    }
}
