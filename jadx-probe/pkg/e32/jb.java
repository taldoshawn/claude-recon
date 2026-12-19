package e32;

import d54.bj8;
import f16.d08;
import f34.sf;
import j84.bc7;

/* JADX INFO: loaded from: classes3.dex */
public final class jb extends p60.d {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public Object CH;
    public byte CJ;
    public Object CK;
    public Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jb(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CL = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CH = obj;
                return ((k0) this.CL).X0(false, null, this);
            case 1:
                this.CH = obj;
                return ((e56.p) this.CL).BG(null, null, false, this);
            case 2:
                this.CH = obj;
                return ((e81.bt) this.CL).N(null, false, this);
            case 3:
                this.CH = obj;
                return ((e81.f7) this.CL).B6(null, false, this);
            case 4:
                this.CH = obj;
                return ((b01.c) this.CL).BX(false, this);
            case 5:
                this.CH = obj;
                return ((d08) this.CL).P3(false, this);
            case 6:
                this.CH = obj;
                return ((f31.k8) this.CL).Q(false, this);
            case 7:
                this.CH = obj;
                return ((f34.d0) this.CL).C9(false, this);
            case 8:
                this.CH = obj;
                return ((sf) this.CL).D(null, null, this);
            case 9:
                this.CH = obj;
                return ((f41.jt) this.CL).P3(false, this);
            case 10:
                this.CH = obj;
                return g25.bj.B(false, null, this);
            case 11:
                this.CH = obj;
                return ((g66.l) this.CL).P(false, this);
            case 12:
                this.CH = obj;
                return ((h43.bj) this.CL).BG(null, null, false, this);
            case 13:
                this.CH = obj;
                return ((h45.n) this.CL).B(false, this);
            case 14:
                this.CH = obj;
                return ((h81.b5) this.CL).C(null, null, this);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                this.CH = obj;
                return ((h83.g) this.CL).J(null, this);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                this.CH = obj;
                return ((b06.f) this.CL).BF(null, false, this);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                this.CH = obj;
                return ((h91.d4) this.CL).H(false, this);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                this.CH = obj;
                return ((i62.bj) this.CL).BM(null, false, this);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                this.CH = obj;
                return ((i82.b1) this.CL).QH(null, false, this);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                this.CK = obj;
                return ((i97.hb) this.CL).D(null, null, null, null, null, false, null, this);
            case 21:
                this.CH = obj;
                return ((j10.l6) this.CL).X(null, false, this);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                this.CH = obj;
                return ((j11.cs) this.CL).B5(this);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                this.CH = obj;
                return ((j78.f5) this.CL).Q(null, false, this);
            case 24:
                this.CH = obj;
                return ((bc7) this.CL).G(null, null, this);
            case 25:
                this.CH = obj;
                return ((k73.b3) this.CL).D(null, null, this);
            case 26:
                this.CH = obj;
                return ((bj8) this.CL).F(false, this);
            case 27:
                this.CH = obj;
                return ((k92.c) this.CL).F(null, this);
            case 28:
                this.CH = obj;
                return ((l11.k) this.CL).C(false, this);
            default:
                this.CH = obj;
                return ((l19.h1) this.CL).R(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jb(p58.f fVar) {
        super(fVar);
        this.CF = (byte) 10;
    }
}
