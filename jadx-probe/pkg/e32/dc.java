package e32;

import com.anthropic.router.model.Overlay;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dc implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;

    public /* synthetic */ dc(h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x011d  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CG;
        switch (b) {
            case 0:
                return new d47.cd(c6Var, (byte) 2);
            case 1:
                return new d47.cd(c6Var, (byte) 3);
            case 2:
                d37.b5.B3((k1.b6) obj, c6Var);
                return b2Var;
            case 3:
                ((k3.bx) obj).D(p70.q.H((Boolean) c6Var.getValue(), Boolean.TRUE) ? 0.0f : 1.0f);
                return b2Var;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                c6Var.setValue(bool);
                return b2Var;
            case 5:
                List list = ((l8.l) obj).B;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((l8.x) it.next()).K()) {
                        }
                    }
                    c6Var.setValue(Boolean.FALSE);
                } else {
                    c6Var.setValue(Boolean.FALSE);
                }
                return b2Var;
            case 6:
                k1.b2 b2Var2 = (k1.b2) obj;
                k51.bk bkVar = (k51.bk) c6Var.getValue();
                if (bkVar != null) {
                    bkVar.D(b2Var2);
                }
                return b2Var;
            case 7:
                Overlay overlay = (Overlay) obj;
                p69.g gVar = (p69.g) c6Var.getValue();
                if (gVar != null) {
                    gVar.invoke(overlay);
                }
                return b2Var;
            case 8:
                String str = (String) obj;
                e89.pq pqVar = (e89.pq) c6Var.getValue();
                if (pqVar != null) {
                    z = ((Boolean) pqVar.F().invoke(str)).booleanValue();
                }
                return Boolean.valueOf(z);
            case 9:
                return new d47.cd(c6Var, (byte) 4);
            case 10:
                ((p69.g) c6Var.getValue()).invoke(Integer.valueOf((int) (((o6.q) obj).B & 4294967295L)));
                return b2Var;
            case 11:
                c6Var.setValue((f04.cr) obj);
                return b2Var;
            case 12:
                ((p69.g) c6Var.getValue()).invoke((String) obj);
                return b2Var;
            case 13:
                g7.w wVar = (g7.w) obj;
                c6Var.setValue(wVar.F() ? wVar.D() : wVar.C());
                return b2Var;
            case 14:
                List list2 = (List) obj;
                if (c6Var != null) {
                    c6Var.setValue(list2);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g53.d dVar = (g53.d) obj;
                if (((g53.d) c6Var.getValue()) != g53.d.CG) {
                    c6Var.setValue(dVar);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                d37.b5.B3((k1.b6) obj, c6Var);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return (h11.bm) c6Var.getValue();
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                d37.b5.B3((k1.b6) obj, c6Var);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                c6Var.setValue(bool2);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                k42.t tVar = (k42.t) obj;
                p92.p pVar = (p92.p) c6Var.getValue();
                if (pVar != null) {
                    pVar.G(tVar);
                }
                return b2Var;
            case 21:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                p69.g gVar2 = (p69.g) c6Var.getValue();
                if (gVar2 != null) {
                    gVar2.invoke(bool3);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                d37.b5.B3((k1.b6) obj, c6Var);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                d37.b5.B7((k1.b6) obj, c6Var);
                return b2Var;
            case 24:
                ((p69.g) c6Var.getValue()).invoke((h75.ch) obj);
                return b2Var;
            case 25:
                n1.b9 b9Var = (n1.b9) obj;
                if (((Boolean) c6Var.getValue()).booleanValue()) {
                    n1.b6.M(b9Var);
                }
                return b2Var;
            case 26:
                c6Var.setValue((m1.bh) obj);
                return b2Var;
            case 27:
                c6Var.setValue(Boolean.valueOf(((Float) obj).floatValue() >= 0.5f));
                return b2Var;
            case 28:
                return new d47.cd(c6Var, (byte) 5);
            default:
                ((p69.g) c6Var.getValue()).invoke((k38.b2) obj);
                return b2Var;
        }
    }
}
