package d37;

import com.anthropic.claude.conversation.cache.ConversationCacheDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jq implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p51.p CG;

    public /* synthetic */ jq(p51.p pVar, byte b) {
        this.CF = b;
        this.CG = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p51.p pVar = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(((i33.bx) pVar.getValue()).J());
            case 1:
                return Boolean.valueOf(((j11.bk) ((j11.c7) pVar.getValue())).F());
            case 2:
                return Boolean.valueOf(((g67.bn) pVar.getValue()).L());
            case 3:
                return Boolean.valueOf(((i33.bx) pVar.getValue()).P());
            case 4:
                ((h56.c) pVar.getValue()).B.setValue(null);
                return b2Var;
            case 5:
                return Boolean.valueOf(((e58.bc_) pVar.getValue()).B());
            case 6:
                g21.k kVar = ((e58.bc_) pVar.getValue()).B;
                e58.bb.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar, e58.bb.J()));
            case 7:
                return ((d55.r) pVar.getValue()).C();
            case 8:
                return Boolean.valueOf(((f16.fz) pVar.getValue()).B7());
            case 9:
                return Boolean.valueOf(!((d94.bd) pVar.getValue()).B.D());
            case 10:
                return Boolean.valueOf(((f16.f0) pVar.getValue()).D());
            case 11:
                g21.k kVar2 = ((f16.fz) pVar.getValue()).B;
                f16.cw.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar2, f16.cw.CR()));
            case 12:
                return Boolean.valueOf(g36.s.H((g36.r) pVar.getValue()));
            case 13:
                return Boolean.valueOf(((f34.d0) pVar.getValue()).B4());
            case 14:
                return Boolean.valueOf(((f34.d0) pVar.getValue()).B5());
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return Boolean.valueOf(((j11.bk) ((j11.c7) pVar.getValue())).F());
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return ((g73.b) pVar.getValue()).B().D();
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.valueOf(((j11.bk) ((j11.c7) pVar.getValue())).F());
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                Boolean bool = (Boolean) ((f16.f0) pVar.getValue()).K.getValue();
                bool.getClass();
                return bool;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                j78.cf.CK((k64.n) pVar.getValue(), R.string._0_resource_name_obfuscated_res_0x7f141a67, null, k64.k.CG, null, false, 26);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g21.k kVar3 = ((f16.fz) pVar.getValue()).B;
                f16.cw.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar3, f16.cw.DH()));
            case 21:
                List list = ((g67.h) pVar.getValue()).G().J;
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new k32.dg(((c78.df) it.next()).B.B));
                }
                return arrayList;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                List list2 = (List) ((g67.h) pVar.getValue()).V.getValue();
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new k32.dg(((c78.ds) it2.next()).B));
                }
                return arrayList2;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return ((g67.h) pVar.getValue()).D.C();
            case 24:
                return ((g79.d) pVar.getValue()).B("thread_notify_card");
            case 25:
                return ((ConversationCacheDatabase) pVar.getValue()).M();
            case 26:
                g21.t tVar = (g21.t) pVar.getValue();
                h81.bf.C.getClass();
                return Boolean.valueOf(tVar.M(g21.p.K(h81.bf.J())) != null);
            case 27:
                k84.h6 h6Var = (k84.h6) pVar.getValue();
                if (h6Var.K || h6Var.N) {
                    z = h6Var.P ? false : true;
                }
                return Boolean.valueOf(z);
            case 28:
                return (k84.h6) pVar.getValue();
            default:
                g37.v vVar = (g37.v) pVar.getValue();
                vVar.getClass();
                return Boolean.valueOf(((i17.p) vVar).R() instanceof g37.z);
        }
    }
}
