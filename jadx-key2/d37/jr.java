package d37;

import c70.vh;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d54.v4;
import d98.b76;
import d98.bg2;
import d98.mm;
import f44.ll;
import f44.p7;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jr extends p70.b implements p69.g {
    public final /* synthetic */ byte CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr(Object obj, byte b) {
        super(1, 0, obj, "2f8b7dcf69ac");
        this.CM = b;
        switch (b) {
            case 6:
                super(1, 1, obj, "9b67b1753438");
                break;
            case 11:
                super(1, 0, obj, "d5a5a0bee065");
                break;
            case 12:
                super(1, 8, obj, "01d307bdafc2");
                break;
            case 13:
                super(1, 8, obj, "b4254873ce12");
                break;
            case 24:
                super(1, 0, obj, "1da83c562ed6");
                break;
            case 28:
                super(1, 8, obj, "4f8816002d0d");
                break;
            default:
                break;
        }
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        Object value;
        g68.m mVar;
        byte b = this.CM;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CF;
        byte b44 = 5;
        switch (b) {
            case 0:
                return e81.f7.F5((e81.f7) obj2, (p58.f) obj);
            case 1:
                d56.c1 c1Var = (d56.c1) obj2;
                c1Var.getClass();
                String strC5 = h02.c.C5((String) obj);
                if (!strC5.equals(c1Var.NZ())) {
                    c1Var.JZ = strC5.length() < c1Var.NZ().length();
                    c1Var.JX.setValue(strC5);
                    new v4(0, c1Var, null, "", "72fc58f1d369", 0, (byte) 24).invoke();
                }
                return b2Var;
            case 2:
                int i = d68.hb.MJ;
                ((d68.hb) obj2).QB((Boolean) obj, true);
                return b2Var;
            case 3:
                int i24 = d68.hb.MJ;
                ((d68.hb) obj2).QB((Boolean) obj, true);
                return b2Var;
            case 4:
                int i39 = d68.hb.MJ;
                ((d68.hb) obj2).QB((Boolean) obj, true);
                return b2Var;
            case 5:
                ((d72.jg) obj2).QN((d72.d5) obj, false);
                return b2Var;
            case 6:
                ((l08.j) obj2).H(new b76((byte) 10), new bg2((ChatScreenModalBottomSheetDestination) obj, (byte) 0));
                return b2Var;
            case 7:
                ((e56.b3) obj2).DQ(((Boolean) obj).booleanValue());
                return b2Var;
            case 8:
                ((e56.b3) obj2).DQ(((Boolean) obj).booleanValue());
                return b2Var;
            case 9:
                e32.k0 k0Var = (e32.k0) obj2;
                p90.b9.BF(k0Var.CF, null, 0, new e28.w(k0Var, (e32.bn) obj, b44), 3);
                return b2Var;
            case 10:
                e32.k0 k0Var2 = (e32.k0) obj2;
                p90.b9.BF(k0Var2.CF, null, 0, new e28.w(k0Var2, (e32.bn) obj, b44), 3);
                return b2Var;
            case 11:
                ((mm) obj2).ZT((String) obj, false);
                return b2Var;
            case 12:
                ((p92.p) obj2).G((k42.t) obj);
                return b2Var;
            case 13:
                ((List) obj2).add((e65.c5) obj);
                return b2Var;
            case 14:
                return Boolean.valueOf(((e99.t) obj2).V(((l6.d) obj).B, false));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                f14.c5 c5Var = (f14.c5) obj2;
                int i100 = f14.c5.D;
                c5Var.getClass();
                return new f14.c4(c5Var, (p90.b8) obj, false);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                c68.m.H((c68.b1) obj2, (c70.p) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                c68.m.H((c68.b1) obj2, (c70.p) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((i63.b) obj2).B((vh) obj, true);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((k67.c8) obj2).K((p69.g) obj, new k63.ct((byte) 13), new k63.ct((byte) 14));
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return ll.BZ((p69.j) obj2, (String) obj, p7.CG);
            case 21:
                d20.h hVar = (d20.h) obj;
                p93.d1 d1Var = ((g68.l) obj2).B;
                do {
                    value = d1Var.getValue();
                    mVar = (g68.m) value;
                } while (!d1Var.P(value, new g68.m(hVar, mVar != null ? mVar.B38() : false, null)));
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((p92.b2) obj2).G((k42.t) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                Object objB = ((f1.d) obj2).B(null, (p58.f) obj);
                return objB == p59.b.CF ? objB : b2Var;
            case 24:
                return f62.bj.F((f62.bj) obj2, (f78.b6) obj);
            case 25:
                ((HashSet) obj2).add((m1.bh) obj);
                return b2Var;
            case 26:
                ((g4.cl) obj2).FX(((n9.m) obj).B);
                return b2Var;
            case 27:
                ((h50.cl) obj2).C((h50.h) obj, true);
                return b2Var;
            case 28:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                i05.k kVarF = ((i05.l) obj2).F();
                i05.f fVar = !(kVarF instanceof i05.f) ? null : (i05.f) kVarF;
                if (fVar != null) {
                    i06.q qVar = fVar.CF;
                    if (!qVar.H) {
                        qVar.B.CF.W(qVar.C, qVar.F, zBooleanValue);
                    }
                }
                return b2Var;
            default:
                ((i46.bp) obj2).D((c70.p) obj);
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jr(Object obj, boolean z, byte b) {
        super(1, 8, obj, "c4bdc69f8f7d");
        this.CM = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jr(int i, Object obj, String str, int i24, byte b) {
        super(i, i24, obj, str);
        this.CM = b;
    }
}
