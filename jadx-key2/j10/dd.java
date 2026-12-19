package j10;

import j18.b16;
import j18.zc;
import j18.zs;

/* JADX INFO: loaded from: classes6.dex */
public final class dd implements gj {
    public final i22.k B;

    public dd(i22.k kVar) {
        this.B = kVar;
    }

    public final Object B(String str, Integer num, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/notifications");
        mVar.S("cursor", str);
        mVar.P(num, "limit");
        return this.B.C(mVar.C(), g51.p.B(zc.class), fVar);
    }

    public final Object C(String str, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/notifications/mark_seen");
        mVar.K(new zs(str), g51.p.B(zs.class));
        return this.B.C(mVar.C(), q13.cm.C, fVar);
    }

    public final Object D(p58.f fVar) {
        return this.B.C(new i22.m(i22.bh.CF, "v1/code/notifications/summary").C(), g51.p.B(b16.class), fVar);
    }
}
