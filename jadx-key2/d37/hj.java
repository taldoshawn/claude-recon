package d37;

import com.anthropic.claude.madewidget.appwidget.MadeWidgetWorker;
import f16.cr6;
import i97.v5;
import i97.vm;
import j10.l6;

/* JADX INFO: loaded from: classes4.dex */
public final class hj extends p60.d {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ Object CH;
    public byte CJ;
    public Object CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hj(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CK = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CH = obj;
                return ((hk) this.CK).H(false, this);
            case 1:
                this.CH = obj;
                return ((d40.j) this.CK).Q(false, this);
            case 2:
                this.CH = obj;
                return ((e32.k0) this.CK).PK(this);
            case 3:
                this.CH = obj;
                return ((f16.h1) this.CK).R7(null, null, false, this);
            case 4:
                this.CH = obj;
                return ((cr6) this.CK).P2(null, this);
            case 5:
                this.CH = obj;
                return ((f34.d0) this.CK).BR(false, this);
            case 6:
                this.CH = obj;
                return ((com.anthropic.claude.code.remote.stores.b) this.CK).BZ(false, this);
            case 7:
                this.CH = obj;
                return ((f72.b6) this.CK).B(null, false, null, null, null, this);
            case 8:
                this.CH = obj;
                return ((f94.bc_) this.CK).D1(this);
            case 9:
                this.CH = obj;
                return ((g82.fj) this.CK).B(false, this);
            case 10:
                this.CH = obj;
                return h01.bz.BZ(null, false, this);
            case 11:
                this.CH = obj;
                return ((MadeWidgetWorker) this.CK).L(this);
            case 12:
                this.CH = obj;
                return ((f80.d) this.CK).BV(false, this);
            case 13:
                this.CH = obj;
                return ((f34.dq) this.CK).M(false, this);
            case 14:
                this.CH = obj;
                return ((com.anthropic.claude.project.details.custominstructions.g) this.CK).P1(false, this);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                this.CH = obj;
                return ((i97.l4) this.CK).J(null, false, this);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                this.CH = obj;
                return ((v5) this.CK).P(null, null, false, false, false, this);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                this.CH = obj;
                return ((vm) this.CK).B1(false, this);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                this.CH = obj;
                return ((l6) this.CK).V(false, null, null, this);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                this.CH = obj;
                return ((k89.bh) this.CK).B(false, this);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                this.CH = obj;
                return ((k92.c9) this.CK).B(false, this);
            default:
                this.CH = obj;
                return ((com.anthropic.voice.internal.readaloud.h) this.CK).B2(false, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hj(p58.f fVar) {
        super(fVar);
        this.CF = (byte) 10;
    }
}
