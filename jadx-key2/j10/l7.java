package j10;

import d71.rd;

/* JADX INFO: loaded from: classes6.dex */
public final class l7 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public boolean CH;
    public final /* synthetic */ Object CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l7(Object obj, p58.f fVar, byte b) {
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
                return ((i82.c0) obj2).F(null, this);
            case 1:
                this.CG = obj;
                return ((nd) obj2).B(null, null, null, this);
            case 2:
                this.CG = obj;
                return ((ph) obj2).J(null, this);
            case 3:
                this.CG = obj;
                return ((rd) obj2).H(null, this);
            case 4:
                this.CG = obj;
                return ((pj) obj2).J(null, this);
            case 5:
                this.CG = obj;
                return ((h0.g9) obj2).B(null, this);
            case 6:
                this.CG = obj;
                return ((q8) obj2).C(null, this);
            case 7:
                this.CG = obj;
                return ((qd) obj2).F(null, this);
            case 8:
                this.CG = obj;
                return ((j11.bg) obj2).B(this);
            case 9:
                this.CG = obj;
                return ((j11.bj) obj2).W(null, this);
            case 10:
                this.CG = obj;
                return ((j11.cs) obj2).Z(this);
            case 11:
                this.CG = obj;
                return ((d40.k) obj2).Q(null, this);
            case 12:
                this.CG = obj;
                return ((f15.ns) obj2).J(null, this);
            case 13:
                this.CG = obj;
                return ((c17.b4) obj2).X(null, this);
            case 14:
                this.CG = obj;
                return ((i82.c0) obj2).P(null, this);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                this.CG = obj;
                return ((com.anthropic.claude.sessions.store.f) obj2).M(this);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                this.CG = obj;
                return ((j16.bn) obj2).D(this);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                this.CG = obj;
                return ((j19.j) obj2).C(this);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                this.CG = obj;
                return ((j19.p) obj2).G(this);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                this.CG = obj;
                ((j21.b) obj2).getClass();
                return j21.b.B(null, this);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                this.CG = obj;
                ((j24.m) obj2).NZ(this);
                return bVar;
            case 21:
                this.CG = obj;
                ((j24.t) obj2).NZ(this);
                return bVar;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                this.CG = obj;
                return ((j24.cx) obj2).B(0, this);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                this.CG = obj;
                return ((f4.bp) obj2).B(0, this);
            case 24:
                this.CG = obj;
                return ((j24.d4) obj2).G(this);
            case 25:
                this.CG = obj;
                return ((d45.cw) obj2).V(null, this);
            case 26:
                this.CG = obj;
                return ((i82.c0) obj2).W(null, this);
            case 27:
                this.CG = obj;
                return ((i82.h) obj2).L(null, this);
            case 28:
                this.CG = obj;
                return ((i82.c0) obj2).B2(null, this);
            default:
                this.CG = obj;
                return ((j25.bj) obj2).C(this);
        }
    }
}
