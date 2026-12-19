package e32;

import com.anthropic.claude.db.ClaudeDatabase;
import d98.bg5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fm extends p70.n implements p69.b {
    public final /* synthetic */ byte CF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm(Object obj, byte b) {
        super(0, obj, null, "", "edc5a67dfe8f", 0);
        this.CF = b;
        switch (b) {
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                super(0, obj, null, "", "45b0a7627bdc", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    /* JADX WARN: Code duplicated, block: B:67:0x0192  */
    /* JADX WARN: Code duplicated, block: B:98:0x0246  */
    @Override // p69.b
    public final Object invoke() {
        String strQ6;
        boolean z;
        boolean zC;
        boolean zG;
        switch (this.CF) {
            case 0:
                j77.dl dlVar = (j77.dl) this.receiver;
                int iOrdinal = dlVar.P9().ordinal();
                if (iOrdinal == 1 ? j77.f6.BX(dlVar.KV) : iOrdinal != 2) {
                    strQ6 = null;
                } else {
                    strQ6 = dlVar.Q6();
                    if (p79.x.D1(strQ6)) {
                        strQ6 = null;
                    }
                }
                if (strQ6 != null) {
                    dlVar.KK = dlVar.KJ;
                }
                dlVar.P0("dismissed", null, strQ6 != null ? new j77.dg(strQ6) : j77.dd.CH);
                return strQ6;
            case 1:
                return ((j77.d8) ((j77.dl) this.receiver).KS.getValue()).C();
            case 2:
                return Long.valueOf(((g62.c) this.receiver).B());
            case 3:
                ((k0) this.receiver).Q0();
                return p51.b2.B;
            case 4:
                k0 k0Var = (k0) this.receiver;
                String string = p79.x.FG(k0Var.BC6()).toString();
                List listW = k0Var.RN().W();
                ArrayList arrayList = new ArrayList(p52.b3.B5(listW, 10));
                Iterator it = listW.iterator();
                while (it.hasNext()) {
                    arrayList.add(((bn) it.next()).B17());
                }
                return new e37.h(string, arrayList);
            case 5:
                g21.k kVar = ((e37.d6) this.receiver).B;
                boolean z8 = false;
                if (kVar != null) {
                    k2.C.getClass();
                    if (!g21.p.N(kVar, k2.Z())) {
                        z8 = true;
                    }
                }
                return Boolean.valueOf(!z8);
            case 6:
                e37.bb bbVar = (e37.bb) this.receiver;
                if (bbVar.CG(e37.bn.CH) == null) {
                    z = bbVar.K;
                }
                return Boolean.valueOf(z);
            case 7:
                ((k53.f) this.receiver).B();
                return p51.b2.B;
            case 8:
                ((p90.bp) this.receiver).B();
                return p51.b2.B;
            case 9:
                return Long.valueOf(((g62.c) this.receiver).B());
            case 10:
                e48.c1 c1Var = (e48.c1) this.receiver;
                Boolean bool = (Boolean) c1Var.BS.getValue();
                if (bool != null) {
                    zC = bool.booleanValue();
                } else {
                    g21.k kVar2 = c1Var.G.B;
                    d98.fj.C.getClass();
                    zC = g21.p.C(kVar2, d98.fj.Q());
                    c1Var.BS.setValue(Boolean.valueOf(zC));
                }
                return Boolean.valueOf(zC);
            case 11:
                ((d98.mm) this.receiver).B03();
                return p51.b2.B;
            case 12:
                ((d98.mm) this.receiver).PS.setValue(Boolean.TRUE);
                return p51.b2.B;
            case 13:
                g21.k kVar3 = ((bg5) this.receiver).B;
                d98.dn.C.getClass();
                g21.p.C(kVar3, d98.dn.N());
                return p51.b2.B;
            case 14:
                return Boolean.valueOf(e54.d7.G((d98.mm) this.receiver));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((d98.mm) this.receiver).B03();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((k73.gl) this.receiver).R();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g21.k kVar4 = (g21.k) this.receiver;
                e56.s.C.getClass();
                return Boolean.valueOf(p70.q.H(g21.p.J(kVar4, e56.s.J(), q13.c5.B, null), "on"));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((f09.cc) this.receiver).F(false);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Long.valueOf(((g62.c) this.receiver).D());
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((ClaudeDatabase) this.receiver).B();
                return p51.b2.B;
            case 21:
                return Long.valueOf(((g62.c) this.receiver).D());
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((f81.b3) this.receiver).D();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return (Boolean) ((p77.f) this.receiver).get();
            case 24:
                return Long.valueOf(((g62.c) this.receiver).B());
            case 25:
                e81.f7 f7Var = (e81.f7) this.receiver;
                f7Var.getClass();
                List listT = p52.v.T(d21.bn.CF, d21.bn.CH, d21.bn.CJ, d21.bn.CK, d21.bn.CM);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listT) {
                    int iOrdinal2 = ((d21.bn) obj).ordinal();
                    if (iOrdinal2 != 4) {
                        zG = iOrdinal2 == 6 ? f7Var.P.G() : true;
                    }
                    if (zG) {
                        arrayList2.add(obj);
                    }
                }
                return arrayList2;
            case 26:
                ((f04.bl) this.receiver).P();
                return p51.b2.B;
            case 27:
                return ((e92.bj) this.receiver).W();
            case 28:
                return ((e92.bj) this.receiver).W();
            default:
                return ((e92.bj) this.receiver).W();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fm(int i, Object obj, Class cls, String str, String str2, int i24, byte b) {
        super(i, obj, cls, str, str2, i24);
        this.CF = b;
    }
}
