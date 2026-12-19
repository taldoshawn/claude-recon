package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class bh extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public boolean CH;
    public Object CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(b04.f fVar, d38.dl dlVar) {
        super(dlVar);
        this.CF = (byte) 19;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CG = obj;
                return ((f) this.CJ).F(this);
            case 1:
                this.CG = obj;
                return ((c6) this.CJ).NZ(0L, this);
            case 2:
                this.CG = obj;
                return dl.F(null, null, this);
            case 3:
                this.CG = obj;
                return ((ff) this.CJ).J(null, this);
            case 4:
                this.CG = obj;
                return ((c17.b3) this.CJ).D(null, this);
            case 5:
                this.CG = obj;
                return ((fg) this.CJ).J(null, this);
            case 6:
                this.CG = obj;
                return ((c17.b3) this.CJ).L(null, this);
            case 7:
                this.CG = obj;
                return ((fg) this.CJ).M(null, this);
            case 8:
                this.CG = obj;
                return ((c17.b3) this.CJ).Q(null, this);
            case 9:
                this.CG = obj;
                return ((ff) this.CJ).B1(null, this);
            case 10:
                this.CG = obj;
                return ((c17.b3) this.CJ).V(null, this);
            case 11:
                this.CG = obj;
                return ((c67.bf) this.CJ).K(null, this);
            case 12:
                this.CG = obj;
                return ((c72.bd) this.CJ).F(null, this);
            case 13:
                this.CG = obj;
                return ((hb) this.CJ).J(null, this);
            case 14:
                this.CG = obj;
                return ((c17.b3) this.CJ).B0(null, this);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                this.CG = obj;
                return ((hx) this.CJ).J(null, this);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                this.CG = obj;
                return ((c17.b3) this.CJ).B4(null, this);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                this.CG = obj;
                return jn.C(null, null, this);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                this.CG = obj;
                return ((d38.br) this.CJ).R(null, this);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                this.CG = obj;
                return b04.f.BN(null, null, null, this);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                this.CG = obj;
                return ((d38.dw) this.CJ).B(this);
            case 21:
                this.CG = obj;
                return ((d38.f7) this.CJ).B(0L, this);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                this.CG = obj;
                return ((d38.gv) this.CJ).K(null, null, null, false, this);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                this.CG = obj;
                ((d39.n) this.CJ).getClass();
                return d39.n.B(null, this);
            case 24:
                this.CG = obj;
                return ((d39.s) this.CJ).B(null, this);
            case 25:
                this.CG = obj;
                return ((d40.k) this.CJ).J(null, this);
            case 26:
                this.CG = obj;
                return ((d40.j) this.CJ).F(null, this);
            case 27:
                this.CG = obj;
                return ((d38.ck) this.CJ).K(null, this);
            case 28:
                this.CG = obj;
                return ((c17.b3) this.CJ).B8(null, this);
            default:
                this.CG = obj;
                return ((d40.b0) this.CJ).B(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bh(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CJ = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bh(p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
    }
}
