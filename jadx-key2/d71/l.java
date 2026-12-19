package d71;

import d98.bn1;
import d98.dq4;
import f33.bb3;
import f33.dl5;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends p60.d {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ Object CH;
    public boolean CJ;
    public Object CK;
    public Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CL = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CH = obj;
                return q.R(null, false, this);
            case 1:
                this.CH = obj;
                return ((bn1) this.CL).L(null, false, this);
            case 2:
                this.CH = obj;
                return ((dq4) this.CL).J(null, null, false, this);
            case 3:
                this.CH = obj;
                return e67.s.B4(null, null, null, null, false, false, null, this);
            case 4:
                this.CH = obj;
                return ((e92.cj) this.CL).G(null, false, this);
            case 5:
                this.CH = obj;
                return ((bb3) this.CL).BB(null, false, this);
            case 6:
                this.CH = obj;
                return ((dl5) this.CL).G(null, this);
            case 7:
                this.CH = obj;
                return ((com.anthropic.claude.code.remote.stores.b) this.CL).B5(null, false, this);
            case 8:
                this.CH = obj;
                return ((com.anthropic.claude.connector.auth.c) this.CL).BJ(null, false, this);
            case 9:
                this.CH = obj;
                return ((f62.dm) this.CL).F4(null, false, this);
            case 10:
                this.CH = obj;
                return ((c09.b6) this.CL).BC(null, false, this);
            case 11:
                this.CH = obj;
                return ((f89.m) this.CL).N(null, false, this);
            case 12:
                this.CH = obj;
                return ((h75.fx) this.CL).K(null, null, null, null, false, false, this);
            case 13:
                this.CH = obj;
                return ((i33.bx) this.CL).X(false, null, null, null, null, this);
            case 14:
                this.CH = obj;
                return ((i49.b) this.CL).J(null, null, false, this);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                this.CH = obj;
                return ((i62.bj) this.CL).BK(null, false, this);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                this.CH = obj;
                return ((i97.j7) this.CL).C(null, false, this);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                this.CH = obj;
                return ((i97.ph) this.CL).Q(null, false, this);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                this.CH = obj;
                return ((j16.c7) this.CL).B(null, null, null, null, false, null, this);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                this.CH = obj;
                return ((j20.f) this.CL).C(false, null, this);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                this.CH = obj;
                return ((j56.b5) this.CL).C(false, this);
            default:
                this.CH = obj;
                return ((j82.cj) this.CL).W(null, null, false, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar, k1 k1Var) {
        super(k1Var);
        this.CF = (byte) 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p58.f fVar) {
        super(fVar);
        this.CF = (byte) 3;
    }
}
