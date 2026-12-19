package f92;

import f88.k3;
import f88.kt;
import f88.tp;
import f88.tq;
import f88.ts;
import j18.ds2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dv implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ dv(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                ((f14.c4) obj).B();
                return b2Var;
            case 1:
                ((f14.c4) obj).D();
                return b2Var;
            case 2:
                List listM = ((bl) obj).M();
                ArrayList arrayList = new ArrayList(p52.b3.B5(listM, 10));
                Iterator it = listM.iterator();
                while (it.hasNext()) {
                    arrayList.add(new ds2((String) it.next()));
                }
                return arrayList;
            case 3:
                List listM2 = ((bl) obj).M();
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(listM2, 10));
                Iterator it2 = listM2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new k32.bp((String) it2.next()));
                }
                return p52.b2.DZ(arrayList2);
            case 4:
                bm bmVar = new bm();
                bmVar.M(4);
                bmVar.H((String) obj);
                return new s(0L, 40, bmVar.L());
            case 5:
                return Boolean.valueOf(((k3) obj).D == c84.d0.CG);
            case 6:
                return ((kt) obj).CN;
            case 7:
                g04.bf bfVar = (g04.bf) obj;
                if (f94.bd.M(bfVar)) {
                    f94.bd.P(bfVar);
                }
                return b2Var;
            case 8:
                ((g04.bf) obj).C(g04.bd.KR);
                throw null;
            case 9:
                g04.bf bfVar2 = (g04.bf) obj;
                bfVar2.B();
                f94.cl clVar = (f94.cl) bfVar2.C;
                if (clVar.G() instanceof f94.p) {
                    bfVar2.C(g04.bd.K0);
                    throw null;
                }
                bfVar2.B();
                if (clVar.D() == null) {
                    return b2Var;
                }
                bfVar2.C(g04.bd.K1);
                throw null;
            case 10:
                g04.bf bfVar3 = (g04.bf) obj;
                bfVar3.B();
                f94.cl clVar2 = (f94.cl) bfVar3.C;
                if (((f94.cn) clVar2.B0.getValue()) == null) {
                    f04.f2.C2(clVar2);
                }
                return b2Var;
            case 11:
                g04.bf bfVar4 = (g04.bf) obj;
                if (f94.bd.M(bfVar4)) {
                    f94.bd.P(bfVar4);
                }
                return b2Var;
            case 12:
                return Boolean.valueOf(p70.q.H(((k3) obj).C(), "user_canceled"));
            case 13:
                g04.bf bfVar5 = (g04.bf) obj;
                bfVar5.B();
                f94.cl clVar3 = (f94.cl) bfVar5.C;
                f60.fc fcVarDD = clVar3.B.DD();
                if (fcVarDD != null && fcVarDD.D == null) {
                    bfVar5.B();
                    clVar3.B.B7.setValue(f60.fc.B(fcVarDD, null, f60.b.D, null, 11));
                }
                return b2Var;
            case 14:
                g04.bf bfVar6 = (g04.bf) obj;
                bfVar6.B();
                ((f94.cl) bfVar6.C).K(false);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g59.b1 b1Var = g59.b1.B;
                g59.b1.K(g59.z.CH, "Failed to parse tool input JSON", new g59.b2[0], null, null, 56);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g04.bf bfVar7 = (g04.bf) obj;
                bfVar7.B();
                g04.h hVar = (g04.h) bfVar7.C;
                bfVar7.B();
                g04.b3 b3Var = bfVar7.F;
                kt ktVarDW = hVar.DW();
                Map.Entry entryL = g04.b8.L(hVar, ktVarDW != null ? ktVarDW.CG.B : null);
                if (entryL != null) {
                    ts tsVar = ((tp) entryL.getValue()).B;
                    tq tqVar = !(tsVar instanceof tq) ? null : (tq) tsVar;
                    if (tqVar != null) {
                        hVar.B3(hVar.BC().BB(entryL.getKey(), tp.B((tp) entryL.getValue(), tq.C(tqVar, null, b3Var.B, b3Var.F, b3Var.C, null, false, 113), null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -2, 65535)));
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.valueOf(d27.n.R((d27.d) obj, f94.b8.CF));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((g04.bf) obj).C(g04.bd.K8);
                throw null;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return f04.dp.B1((f88.dx) obj);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return f04.dp.B1((f88.dx) obj);
            case 21:
                return Boolean.valueOf(d27.n.R((d27.d) obj, f98.h.CF));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                n1.b6.L((n1.b9) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return Boolean.valueOf(((g00.c3) obj).G < 0);
            case 24:
                return Boolean.valueOf(((g00.c3) obj).G < 0);
            case 25:
                return new o6.h(0.0f);
            case 26:
                ((Long) obj).getClass();
                return b2Var;
            case 27:
                ((Long) obj).getClass();
                return b2Var;
            case 28:
                ((Long) obj).getClass();
                return b2Var;
            default:
                ((Long) obj).getClass();
                return b2Var;
        }
    }
}
