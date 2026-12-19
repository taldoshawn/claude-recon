package e32;

import d98.ct3;

/* JADX INFO: loaded from: classes.dex */
public final class js extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public boolean CH;
    public final /* synthetic */ Object CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ js(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CJ = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        Object obj2 = this.CJ;
        switch (b) {
            case 0:
                this.CG = obj;
                return ((jt) obj2).J(null, this);
            case 1:
                this.CG = obj;
                return ((d50.bm) obj2).M(null, this);
            case 2:
                this.CG = obj;
                return ((ct3) obj2).H(null, this);
            case 3:
                this.CG = obj;
                return ((d50.bm) obj2).W(null, this);
            case 4:
                this.CG = obj;
                return ((ct3) obj2).Q(null, this);
            case 5:
                this.CG = obj;
                return ((d50.bm) obj2).B2(null, this);
            case 6:
                this.CG = obj;
                return ((ct3) obj2).W(null, this);
            case 7:
                this.CG = obj;
                return ((d50.bm) obj2).B6(null, this);
            case 8:
                this.CG = obj;
                return ((ct3) obj2).B1(null, this);
            case 9:
                this.CG = obj;
                return ((d45.cc) obj2).L(null, this);
            case 10:
                this.CG = obj;
                return ((ct3) obj2).B4(null, this);
            case 11:
                this.CG = obj;
                return ((d50.bm) obj2).BB(null, this);
            case 12:
                this.CG = obj;
                return ((ct3) obj2).B6(null, this);
            case 13:
                this.CG = obj;
                return ((d47.d9) obj2).L(null, this);
            case 14:
                this.CG = obj;
                return ((d47.d9) obj2).V(null, this);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                this.CG = obj;
                return ((d50.bm) obj2).BD(null, this);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                this.CG = obj;
                return ((ct3) obj2).B7(null, this);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                this.CG = obj;
                return ((d50.bm) obj2).BG(null, this);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                this.CG = obj;
                return ((ct3) obj2).B8(null, this);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                this.CG = obj;
                return ((d50.bm) obj2).BH(null, this);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                this.CG = obj;
                return ((ct3) obj2).B9(null, this);
            case 21:
                this.CG = obj;
                return ((d54.d1) obj2).P(null, this);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                this.CG = obj;
                return ((f8) obj2).F(null, this);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                this.CG = obj;
                return ((jt) obj2).K(null, this);
            case 24:
                this.CG = obj;
                return ((c13.p) obj2).M(null, this);
            case 25:
                this.CG = obj;
                ((s5) obj2).C(null, null, this);
                return bVar;
            case 26:
                this.CG = obj;
                return ((d38.ck) obj2).Q(null, this);
            case 27:
                this.CG = obj;
                return ((ct3) obj2).BB(null, this);
            case 28:
                this.CG = obj;
                Object objZ = ((e37.bb) obj2).Z(this);
                return objZ != bVar ? new p51.m(objZ) : objZ;
            default:
                this.CG = obj;
                return ((d38.ck) obj2).B1(null, this);
        }
    }
}
