package j10;

/* JADX INFO: loaded from: classes2.dex */
public final class lj implements lh {
    public final i22.k B;

    public lj(i22.k kVar) {
        this.B = kVar;
    }

    @Override // j10.lh
    public final Object CD(String str, int i, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions/{sessionId}/preview-status");
        mVar.N("sessionId", j77.z.C1(str));
        mVar.R("probe", Boolean.TRUE);
        mVar.P(new Integer(i), "port");
        return this.B.C(mVar.C(), i93.c4.C6(), fVar);
    }

    @Override // j10.lh
    public final Object FP(String str, int i, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/preview/{port}");
        mVar.N("sessionId", j77.z.C1(str));
        mVar.N("port", String.valueOf(i));
        mVar.K(new q14.b4(p52.bb.CF), q14.b4.Companion.serializer());
        mVar.P = true;
        return b1.B(this.B, mVar.C(), i93.bm.BW(), fVar);
    }
}
