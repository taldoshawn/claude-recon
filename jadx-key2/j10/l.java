package j10;

import d54.ss;
import j18.bq5;
import j18.cb8;
import j18.cb9;
import j18.cc0;
import j18.cc3;
import j18.cg9;
import j18.cm2;
import j18.cm4;
import j18.dp7;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ l(byte b) {
        this.CF = b;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:143:0x0216  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        Object[] objArr;
        cc0.b bVar;
        String str;
        d27.d dVar;
        boolean z = false;
        zH = false;
        zH = false;
        zH = false;
        boolean zH = false;
        z = false;
        boolean z8 = false;
        z = false;
        z = false;
        switch (this.CF) {
            case 0:
                return m.B9((q14.b4) obj, "ruleContent");
            case 1:
                return Boolean.FALSE;
            case 2:
                return new cg9();
            case 3:
                d27.d dVar2 = (d27.d) obj;
                int iN = d26.g.N(dVar2);
                if (iN == -1) {
                    o80.k.X();
                    return null;
                }
                if (iN != 0) {
                    Throwable th = ((d27.c) dVar2).B;
                    if (!g59.q.Q(th) || g59.q.M(th)) {
                        objArr = false;
                    } else {
                        objArr = true;
                    }
                } else {
                    int i = ((d27.b) dVar2).CF;
                    if (i == 408 || i >= 500) {
                        objArr = true;
                    } else {
                        objArr = false;
                    }
                }
                if (objArr == true) {
                    z = true;
                } else if (dVar2 instanceof d27.b) {
                    d27.b bVar2 = (d27.b) dVar2;
                    if (bVar2.CF == 429 && bVar2.CG.D() == null) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                String str2 = (String) entry.getKey();
                q14.n nVar = (q14.n) entry.getValue();
                if (nVar instanceof q14.b9) {
                    if (((q14.b9) nVar).B().length() + str2.length() <= 256) {
                        z8 = true;
                    }
                }
                return Boolean.valueOf(z8);
            case 5:
                return ss.N("\u2068", (String) obj, "\u2069");
            case 6:
                int i24 = hj.F;
                return Boolean.FALSE;
            case 7:
                return ((dp7) obj).CF;
            case 8:
                return Boolean.TRUE;
            case 9:
                return h05.b.BS((i22.bl) obj);
            case 10:
                cc3 cc3Var = (cc3) obj;
                return m5.L(cc3Var) ? cc3Var : new cg9();
            case 11:
                cc3 cc3Var2 = (cc3) obj;
                if (cc3Var2 instanceof cb9) {
                    zH = m.Z((cb9) cc3Var2);
                } else if (cc3Var2 instanceof cb8) {
                    zH = j18.c1.B.H(((cb8) cc3Var2).C);
                } else if ((cc3Var2 instanceof cc0) && (bVar = ((cc0) cc3Var2).D) != null && (str = bVar.B) != null && j18.c1.B.H(str)) {
                    zH = true;
                }
                return Boolean.valueOf(!zH);
            case 12:
                return g1.D((cc3) obj);
            case 13:
                return q14.p.D((String) obj).toString();
            case 14:
                d27.g gVar = (d27.g) obj;
                d27.d dVar3 = gVar instanceof d27.d ? (d27.d) gVar : null;
                if (dVar3 != null) {
                    return j69.h.P(dVar3);
                }
                return null;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d27.g gVar2 = (d27.g) obj;
                d27.d dVar4 = gVar2 instanceof d27.d ? (d27.d) gVar2 : null;
                if (dVar4 != null) {
                    return j69.h.P(dVar4);
                }
                return null;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                cm4 cm4Var = (cm4) obj;
                cm2 cm2Var = cm4Var instanceof cm2 ? (cm2) cm4Var : null;
                if (cm2Var == null || (dVar = cm2Var.C) == null) {
                    return null;
                }
                return j69.h.P(dVar);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((i58.p) obj).B.clear();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((i58.p) obj).B.clear();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((Float) obj).getClass();
                return p51.b2.B;
            case 21:
                ((Float) obj).getClass();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return Integer.valueOf(((h42.d) obj).B41() + 1);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                String str3 = (String) obj;
                return Integer.valueOf(p79.x.F2(str3, '.', str3).length());
            case 24:
                return (String) obj;
            case 25:
                char cIntValue = (char) ((((Integer) obj).intValue() * 64) + 55295);
                return cIntValue + "\udffe" + cIntValue + "\udfff";
            case 26:
                String strC1 = p79.b5.C1(((p79.q) obj).getValue(), "\r\n", "\n", false);
                int i39 = 0;
                for (int i100 = 0; i100 < strC1.length(); i100++) {
                    char cCharAt = strC1.charAt(i100);
                    if (cCharAt == '\n' || cCharAt == '\r') {
                        i39++;
                    }
                }
                if (i39 > 2) {
                    i39 = 2;
                }
                String strC0 = p79.b5.C0("\n", i39);
                return strC0.length() == 0 ? " " : strC0;
            case 27:
                c92.h hVar = c92.k.B;
                c92.k.B((c92.j) obj, "ProjectMessage.Body.MessageRouted.messageIds", null);
                return p51.b2.B;
            case 28:
                bq5 bq5Var = (bq5) obj;
                List list = bq5Var.BB;
                if (list == null) {
                    return null;
                }
                List listDC = p52.b2.DC(list);
                Map map = bq5Var.J;
                if (map == null) {
                    map = p52.bb.CF;
                }
                if (listDC.equals(p52.b2.DC(map.keySet()))) {
                    return list;
                }
                c92.h hVar2 = c92.k.B;
                c92.k.B(c92.j.CJ, "RequiresActionDetails.server_row_order.keysDoNotMatchInput", null);
                return null;
            default:
                bq5 bq5Var2 = (bq5) obj;
                String str4 = bq5Var2.T;
                if (bq5Var2.Q != null) {
                    return str4;
                }
                return null;
        }
    }

    public /* synthetic */ l(Object obj, byte b) {
        this.CF = b;
    }
}
