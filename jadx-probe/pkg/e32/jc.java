package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class jc extends p60.d {
    public final /* synthetic */ byte CF;
    public Object CG;
    public /* synthetic */ Object CH;
    public Object CJ;
    public byte CK;
    public Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CJ = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CH = obj;
                return ((k0) this.CJ).ZJ(null, null, this);
            case 1:
                this.CH = obj;
                return ((k0) this.CJ).BD9(null, false, false, null, 0L, this);
            case 2:
                this.CH = obj;
                return ((e37.bb) this.CJ).P(null, this);
            case 3:
                this.CH = obj;
                return ((e37.bb) this.CJ).S(null, this);
            case 4:
                this.CH = obj;
                return ((e37.bb) this.CJ).V(null, this);
            case 5:
                this.CH = obj;
                return ((e37.bb) this.CJ).W(null, this);
            case 6:
                this.CH = obj;
                return ((e38.k) this.CJ).D(null, this);
            case 7:
                this.CH = obj;
                return ((e38.cm) this.CJ).X(null, null, this);
            case 8:
                this.CH = obj;
                return ((e38.cm) this.CJ).CB(null, null, this);
            case 9:
                this.CH = obj;
                return ((e38.fk) this.CJ).R(null, null, this);
            case 10:
                this.CH = obj;
                return ((e38.gn) this.CJ).BM(null, this);
            case 11:
                this.CH = obj;
                return ((e38.gn) this.CJ).BN(null, this);
            case 12:
                this.CH = obj;
                return ((e38.gn) this.CJ).BZ(null, this);
            case 13:
                this.CH = obj;
                return ((e39.t) this.CJ).B(null, this);
            case 14:
                this.CH = obj;
                return ((e39.bk) this.CJ).C(this);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                this.CH = obj;
                return ((e48.b8) this.CJ).B(null, null, this);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                this.CH = obj;
                return ((e56.p) this.CJ).B7(null, null, this);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                this.CH = obj;
                return ((e56.p) this.CJ).BH(null, false, false, false, this);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                this.CH = obj;
                return ((e60.g) this.CJ).C(this);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                this.CH = obj;
                return ((e81.f) this.CJ).F(this);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                this.CH = obj;
                return ((e81.f7) this.CJ).CD(null, this);
            case 21:
                this.CH = obj;
                return ((e81.f7) this.CJ).CG(null, this);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                this.CH = obj;
                return ((e81.f7) this.CJ).DW(null, null, null, this);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                this.CH = obj;
                return ((e81.kn) this.CJ).Z(null, this);
            case 24:
                this.CH = obj;
                return ((e81.l0) this.CJ).C2(null, this);
            case 25:
                this.CH = obj;
                return ((e81.l0) this.CJ).C3(null, this);
            case 26:
                this.CH = obj;
                return ((e81.l0) this.CJ).C4(null, this);
            case 27:
                this.CH = obj;
                return ((e92.d3) this.CJ).G(null, null, this);
            case 28:
                this.CH = obj;
                return ((f14.bj) this.CJ).G(null, this);
            default:
                this.CH = obj;
                return f16.cm.D1(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc(p58.f fVar) {
        super(fVar);
        this.CF = (byte) 29;
    }
}
