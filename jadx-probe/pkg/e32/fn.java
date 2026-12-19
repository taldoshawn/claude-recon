package e32;

import d98.bg5;
import d98.bh9;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fn extends p70.x {
    public final /* synthetic */ byte CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn(Object obj) {
        super(obj, f09.cc.class, "isGoingBackToNewChat", "isGoingBackToNewChat()Z", 0);
        this.CG = (byte) 11;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0234  */
    @Override // p77.f
    public final Object get() {
        boolean z = false;
        switch (this.CG) {
            case 0:
                j77.dl dlVar = (j77.dl) this.receiver;
                if (!dlVar.PJ()) {
                    g21.k kVar = dlVar.CK.G.B;
                    j73.bh.C.getClass();
                    z = g21.p.N(kVar, j73.bh.B4()) ? false : true;
                }
                return Boolean.valueOf(z);
            case 1:
                j77.dl dlVar2 = (j77.dl) this.receiver;
                if (dlVar2.PG() && !dlVar2.PK() && !dlVar2.PC() && !dlVar2.P7()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                return Boolean.valueOf(((j77.dl) this.receiver).PF());
            case 3:
                j77.dl dlVar3 = (j77.dl) this.receiver;
                if (dlVar3.PG() && !dlVar3.P7()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                g21.k kVar2 = ((j73.j) this.receiver).B;
                j73.bh.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar2, j73.bh.S()));
            case 5:
                return ((l7) this.receiver).C();
            case 6:
                return (Set) ((bh9) this.receiver).CD.getValue();
            case 7:
                g21.k kVar3 = ((bg5) this.receiver).B;
                d98.dn.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar3, d98.dn.N()));
            case 8:
                return Boolean.valueOf(((d98.gq) this.receiver).B());
            case 9:
                return Boolean.valueOf(((d98.mm) this.receiver).SP());
            case 10:
                d98.mm mmVar = (d98.mm) this.receiver;
                if (mmVar.X3.M() && mmVar.T5() && !mmVar.SP()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                Boolean bool = (Boolean) ((f09.cc) this.receiver).H.getValue();
                bool.getClass();
                return bool;
            case 12:
                return Boolean.valueOf(((g66.bg) this.receiver).K());
            case 13:
                return Boolean.valueOf(((f86.q) this.receiver).B());
            case 14:
                g21.k kVar4 = ((f86.q) this.receiver).B;
                f86.c.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar4, f86.c.L()));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return Boolean.valueOf(!((f16.fz) this.receiver).J.B(d01.c.WORDS_ON_DEVICE));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g21.k kVar5 = ((e93.k) this.receiver).B;
                e93.j.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar5, e93.j.J()));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.valueOf(((g69.k) ((g69.b) this.receiver)).B());
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return Boolean.valueOf(((g69.k) ((g69.b) this.receiver)).B());
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Boolean.valueOf(g30.g.N(((g30.c) ((g30.h) this.receiver)).B));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return Boolean.valueOf(((f73.h) this.receiver).G());
            case 21:
                return Boolean.valueOf(((f86.k) this.receiver).G());
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return Boolean.valueOf(g36.s.H((g36.r) this.receiver));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return ((p51.h) this.receiver).getValue();
            case 24:
                j92.m mVar = (j92.m) this.receiver;
                if (mVar.C) {
                    List list = mVar.D;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((Boolean) ((p69.b) it.next()).invoke()).booleanValue()) {
                            }
                        }
                        z = true;
                    } else {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 25:
                return ((h9.dq) this.receiver).getValue();
            case 26:
                return Boolean.valueOf(((c72.bb) this.receiver).C());
            case 27:
                return (Boolean) ((h34.h) ((h34.cc) this.receiver)).H.invoke();
            case 28:
                return Boolean.valueOf(((g66.bg) this.receiver).M());
            default:
                g21.k kVar6 = ((h34.f7) this.receiver).B;
                h34.g1.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar6, h34.g1.L()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fn(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.CG = b;
    }
}
