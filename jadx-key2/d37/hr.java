package d37;

import f16.vw;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hr implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ m3.cf CG;

    public /* synthetic */ hr(m3.cf cfVar, byte b) {
        this.CF = b;
        this.CG = cfVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        m1.bh bhVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        m3.cf cfVar = this.CG;
        switch (b) {
            case 0:
                String str = (String) obj;
                p69.j jVar = (p69.j) cfVar.B;
                if (jVar != null) {
                    jVar.invoke("claude-host-answer", "{\"word\":\"notify\",\"result\":\"" + str + "\"}");
                }
                return b2Var;
            case 1:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 2:
                Integer num = (Integer) obj;
                num.intValue();
                cfVar.B = num;
                return b2Var;
            case 3:
                cfVar.B = (n4.bn) obj;
                return b2Var;
            case 4:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 5:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 6:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 7:
                p51.k kVar = (p51.k) cfVar.B;
                if (kVar == null) {
                    return null;
                }
                Object obj2 = kVar.CF;
                m1.bh bhVar2 = (m1.bh) kVar.CG;
                if (!p70.q.H(obj2, obj) || !bhVar2.H() || ((int) (bhVar2.P() & 4294967295L)) <= 0) {
                    kVar = null;
                }
                if (kVar == null || (bhVar = (m1.bh) kVar.CG) == null) {
                    return null;
                }
                return Integer.valueOf(p72.c.D(Float.intBitsToFloat((int) (m1.x.W(bhVar) & 4294967295L))) + ((int) (bhVar.P() & 4294967295L)));
            case 8:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 9:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 10:
                cfVar.B = Boolean.valueOf(((k1.b6) obj).B());
                return b2Var;
            case 11:
                cfVar.B = (n4.bn) obj;
                return b2Var;
            case 12:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 13:
                cfVar.B = (n4.bn) obj;
                return b2Var;
            case 14:
                k1.t tVar = (k1.t) obj;
                k2.h hVar = (k2.h) cfVar.B;
                if (hVar != null) {
                    tVar.C(i3.b.Q(0L, hVar.B));
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new vw(cfVar, (byte) 0);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                cfVar.B = Boolean.valueOf(((k1.b6) obj).B());
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 21:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                cfVar.B = (p69.b) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                cfVar.B = (p69.b) obj;
                return b2Var;
            case 24:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 25:
                cfVar.B = (n4.bn) obj;
                return b2Var;
            case 26:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 27:
                cfVar.B = (m1.bh) obj;
                return b2Var;
            case 28:
                cfVar.B = Boolean.valueOf(((k1.b6) obj).B());
                return b2Var;
            default:
                cfVar.B = (m1.bh) obj;
                return b2Var;
        }
    }
}
