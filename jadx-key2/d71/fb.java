package d71;

import android.content.Context;
import android.content.ContextWrapper;
import d54.ss;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fb implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ fb(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        boolean z = false;
        switch (b) {
            case 0:
                return ((c79.b9) obj).B;
            case 1:
                n1.b6.BK((n1.b9) obj, 6);
                return b2Var;
            case 2:
                g86.bh bhVar = fs.B;
                return b2Var;
            case 3:
                return b2Var;
            case 4:
                ((Boolean) obj).getClass();
                return b2Var;
            case 5:
                ((Long) obj).getClass();
                return b2Var;
            case 6:
                ((Integer) obj).getClass();
                return b2Var;
            case 7:
                n1.b6.BD((n1.b9) obj, 0);
                return b2Var;
            case 8:
                n1.b6.BD((n1.b9) obj, 0);
                return b2Var;
            case 9:
                return Boolean.FALSE;
            case 10:
                ((Boolean) obj).getClass();
                return b2Var;
            case 11:
                h9.b7 b7Var = k9.B;
                return b2Var;
            case 12:
                ((Long) obj).getClass();
                return b2Var;
            case 13:
                String str = (String) obj;
                p61.c cVar = d68.w.CM;
                if (cVar == null || !cVar.isEmpty()) {
                    Iterator it = cVar.iterator();
                    while (it.hasNext()) {
                        if (p79.b5.BW(str, ".".concat(((d68.w) it.next()).CH), false)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 14:
                h9.b7 b7Var2 = m9.B;
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                n1.b6.BX((n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                n1.b6.L((n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                n1.b6.BX((n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                n1.b6.BZ((n1.b9) obj, -1.0f);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                Context context = (Context) obj;
                ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
                if (contextWrapper != null) {
                    return contextWrapper.getBaseContext();
                }
                return null;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                k3.bx bxVar = (k3.bx) obj;
                bxVar.X(0.5f);
                bxVar.Z(0.5f);
                bxVar.B5(k3.k.J(0.0f, 0.0f));
                return b2Var;
            case 21:
                return p79.b5.C1(((p79.q) obj).getValue(), "@", "\u2060@", false);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                h9.b7 b7Var3 = pq.B;
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return ss.N("a.includes('", ((d69.gf) obj).CF, "')");
            case 24:
                return ss.N("!a.includes('", ((d69.gf) obj).CF, "')");
            case 25:
                ((Long) obj).getClass();
                return b2Var;
            case 26:
                qt.F((k3.l) obj, qt.C(2, 0.49f, 0.0f, 1.5707964f, 0.0f, 20));
                return b2Var;
            case 27:
                qt.D((k3.l) obj, qt.C(4, 0.63f, 0.0f, 0.0f, 0.0f, 28));
                return b2Var;
            case 28:
                qt.D((k3.l) obj, qt.C(6, 0.73f, 0.0f, 0.0f, 0.0f, 28));
                return b2Var;
            default:
                qt.D((k3.l) obj, qt.C(10, 0.77f, 0.34f, 0.0f, 0.04f, 8));
                return b2Var;
        }
    }
}
