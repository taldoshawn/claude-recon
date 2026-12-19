package j10;

import j18.xw;

/* JADX INFO: loaded from: classes6.dex */
public final class g5 implements g4 {
    public final i22.k B;

    public g5(i22.k kVar) {
        this.B = kVar;
    }

    public final Object B(String str, boolean z, String str2, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/hosted-memory/status");
        mVar.P = true;
        mVar.R = true;
        mVar.S("environment_id", str);
        mVar.R("has_repository", Boolean.valueOf(z));
        mVar.S("style", "switch");
        mVar.S("style", "notice");
        mVar.S("style", "list");
        mVar.S("remembered_option_id", str2);
        return b1.B(this.B, mVar.C(), g51.p.B(xw.class), fVar);
    }
}
