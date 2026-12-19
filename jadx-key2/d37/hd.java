package d37;

import d98.d82;
import f33.c15;
import i97.q7;

/* JADX INFO: loaded from: classes4.dex */
public final class hd extends p60.d {
    public final /* synthetic */ byte CF;
    public int CG;
    public /* synthetic */ Object CH;
    public byte CJ;
    public Object CK;
    public Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CL = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CH = obj;
                return ((hk) this.CL).C(null, 0, this);
            case 1:
                this.CH = obj;
                return d82.CC(null, this);
            case 2:
                this.CH = obj;
                return ((d40.j) this.CL).D(null, this);
            case 3:
                this.CH = obj;
                return ((f14.bj) this.CL).D(null, 0, this);
            case 4:
                this.CH = obj;
                ((f14.bj) this.CL).J(null, this);
                return p59.b.CF;
            case 5:
                this.CH = obj;
                return ((d89.fb) this.CL).BM(null, this);
            case 6:
                this.CH = obj;
                return ((c15) this.CL).D(null, null, this);
            case 7:
                this.CH = obj;
                return ((f34.kq) this.CL).Q(null, 0, this);
            case 8:
                this.CH = obj;
                return ((f41.j3) this.CL).NZ(null, null, null, this);
            case 9:
                this.CH = obj;
                return ((com.anthropic.claude.conversation.channel.f) this.CL).DD(null, 0, this);
            case 10:
                this.CH = obj;
                return ((h40.c1) this.CL).B(this);
            case 11:
                this.CH = obj;
                return ((i02.k) this.CL).C(null, this);
            case 12:
                this.CH = obj;
                return ((i62.bj) this.CL).BR(this);
            case 13:
                this.CH = obj;
                return ((i93.d4) this.CL).BB(null, this);
            case 14:
                this.CH = obj;
                return ((q7) this.CL).C(this);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                this.CH = obj;
                return ((j25.cl) this.CL).P(this);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                this.CH = obj;
                return ((j82.fk) this.CL).D(null, this);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                this.CH = obj;
                return ((j86.p) this.CL).S(this);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                this.CH = obj;
                return j88.cs.C(null, null, this);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                this.CH = obj;
                return j78.c0.CC(null, null, null, 0, null, null, this);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                this.CH = obj;
                return k65.cc.D(null, 0, this);
            default:
                this.CH = obj;
                return ((k73.ch) this.CL).J(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd(p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
    }
}
