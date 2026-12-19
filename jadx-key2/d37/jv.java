package d37;

import d98.zd;
import f16.w3;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jv implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.cf CG;

    public /* synthetic */ jv(h9.cf cfVar, byte b) {
        this.CF = b;
        this.CG = cfVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.cf cfVar = this.CG;
        switch (b) {
            case 0:
                cfVar.P(((Integer) obj).intValue());
                return b2Var;
            case 1:
                cfVar.P(((Integer) obj).intValue());
                return b2Var;
            case 2:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 3:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 4:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 5:
                return new zd(cfVar, (byte) 0);
            case 6:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 7:
                cfVar.P(((Integer) obj).intValue());
                return b2Var;
            case 8:
                m1.bh bhVar = (m1.bh) obj;
                int iD = p72.c.D((((int) (m1.x.M(bhVar).P() & 4294967295L)) - Float.intBitsToFloat((int) (bhVar.BT(0L) & 4294967295L))) - ((int) (bhVar.P() & 4294967295L)));
                if (iD < 0) {
                    iD = 0;
                }
                cfVar.P(iD);
                return b2Var;
            case 9:
                cfVar.P(((n4.bn) obj).C.H);
                return b2Var;
            case 10:
                ((Long) obj).longValue();
                int iN = cfVar.N() - 64;
                if (iN < 0) {
                    iN = 0;
                }
                cfVar.P(iN);
                return b2Var;
            case 11:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 12:
                cfVar.P((int) (((o6.q) obj).B >> 32));
                return b2Var;
            case 13:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 14:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                int i = (int) (((o6.q) obj).B & 4294967295L);
                float f = w3.B;
                cfVar.P(i);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                cfVar.P((int) (((o6.q) obj).B >> 32));
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 21:
                cfVar.P(Math.max(cfVar.N(), (int) (((o6.q) obj).B & 4294967295L)));
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                n4.bn bnVar = (n4.bn) obj;
                cfVar.P(bnVar.C.H <= 1 ? (int) (bnVar.D & 4294967295L) : 0);
                return b2Var;
            case 24:
                int iN2 = (cfVar.N() - ((o6.d) obj).BX(14.0f)) / 2;
                if (iN2 < 0) {
                    iN2 = 0;
                }
                return new o6.m(((long) iN2) & 4294967295L);
            case 25:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 26:
                cfVar.P(p72.c.D(Float.intBitsToFloat((int) (m1.x.W((m1.bh) obj) & 4294967295L))));
                return b2Var;
            case 27:
                cfVar.P((int) (((o6.q) obj).B & 4294967295L));
                return b2Var;
            case 28:
                b5.X(1, cfVar);
                return b2Var;
            default:
                cfVar.P(cfVar.N() + 1);
                return new g94.h();
        }
    }
}
