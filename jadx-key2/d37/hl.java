package d37;

import c70.lt;
import c70.tv;
import d98.d40;
import e32.m5;
import f16.c40;
import f16.c41;
import f16.c42;
import f16.cl7;
import f33.cn8;
import f33.d09;
import f34.lb;
import java.util.List;
import k09.lq;
import k09.p5;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hl implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.j CG;

    public /* synthetic */ hl(p69.j jVar, byte b) {
        this.CF = b;
        this.CG = jVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.j jVar = this.CG;
        Object c40Var = null;
        switch (b) {
            case 0:
                jVar.invoke("claude-host-action", ((h2) obj).B);
                return b2Var;
            case 1:
                jVar.invoke((d71.b1) obj, Boolean.FALSE);
                return b2Var;
            case 2:
                l8.x xVar = (l8.x) obj;
                jVar.invoke(xVar, new k2.d(l8.m.S(xVar, false)));
                xVar.B();
                return b2Var;
            case 3:
                jVar.invoke((p5) obj, Boolean.FALSE);
                return b2Var;
            case 4:
                jVar.invoke((lq) obj, tv.LONG_PRESS);
                return b2Var;
            case 5:
                jVar.invoke((d29.n) obj, c70.g5.ADD_CONTEXT);
                return b2Var;
            case 6:
                jVar.invoke(m5.CG, (j77.dx) obj);
                return b2Var;
            case 7:
                jVar.invoke(m5.CF, (j77.dx) obj);
                return b2Var;
            case 8:
                c70.gv gvVar = (c70.gv) obj;
                if (jVar != null) {
                    jVar.invoke(gvVar, c70.gw.SCREEN_READER_ACTION);
                }
                return b2Var;
            case 9:
                jVar.invoke((d40) obj, c70.gs.RIGHT_CLICK);
                return b2Var;
            case 10:
                lq lqVar = (lq) obj;
                jVar.invoke(lqVar.B, Boolean.valueOf(lqVar.J));
                return b2Var;
            case 11:
                lq lqVar2 = (lq) obj;
                jVar.invoke(lqVar2.B, Boolean.valueOf(lqVar2.J));
                return b2Var;
            case 12:
                jVar.invoke((k2.d) obj, Boolean.TRUE);
                return b2Var;
            case 13:
                jVar.invoke((k2.d) obj, Boolean.FALSE);
                return b2Var;
            case 14:
                jVar.invoke((List) obj, c70.df.FILE);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                jVar.invoke((List) obj, c70.df.LIBRARY);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                jVar.invoke((List) obj, c70.df.LIBRARY_RECENT);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                jVar.invoke(cl7.CH, bool);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                jVar.invoke(lt.SEND_HOLD, (cn8) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                lb lbVar = (lb) obj;
                k32.f2 f2Var = new k32.f2(lbVar.JZ);
                String str = lbVar.K6;
                String str2 = lbVar.K3;
                String str3 = lbVar.K5;
                if (str != null) {
                    c40Var = new c41(str, str3, str2);
                } else if (str2 != null) {
                    c40Var = new c42(str2, str3);
                } else if (str3 != null) {
                    c40Var = new c40(str3);
                }
                jVar.invoke(f2Var, c40Var);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                jVar.invoke("limit_auto_continue", bool2);
                return b2Var;
            case 21:
                j10.b bVar = (j10.b) obj;
                String str4 = bVar.G;
                if (str4 != null) {
                    jVar.invoke(new k32.cp(str4), bVar.getFileName());
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                jVar.invoke((d09) obj, c70.jt.REPLIES_ROW);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                Integer num = (Integer) obj;
                num.intValue();
                return (p24.b0) jVar.invoke("timeline_failed_send_body", num);
            case 24:
                jVar.invoke((f45.ch) obj, f45.c5.CJ);
                return b2Var;
            case 25:
                jVar.invoke((f45.ch) obj, f45.c5.CK);
                return b2Var;
            case 26:
                jVar.invoke((f45.ch) obj, f45.c5.CH);
                return b2Var;
            case 27:
                jVar.invoke((f45.ch) obj, f45.c5.CF);
                return b2Var;
            case 28:
                jVar.invoke((f45.ch) obj, f45.c5.CG);
                return b2Var;
            default:
                f45.bs bsVar = (f45.bs) obj;
                jVar.invoke(new f45.g(f45.bs.B(bsVar, null, 3), bsVar.C(-1, "cable"), bsVar.C(1, "phone"), bsVar.C(1, "laptop"), bsVar.C(1, "spark")), bsVar);
                return b2Var;
        }
    }
}
