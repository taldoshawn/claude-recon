package j10;

import d54.ss;
import j18.f36;

/* JADX INFO: loaded from: classes.dex */
public final class dj implements dh {
    public final dk B;
    public final String C;

    public dj(dk dkVar, String str) {
        this.B = dkVar;
        this.C = str;
    }

    public final Object B(String str, p58.f fVar) {
        String strN = str != null ? ss.N("\"", str, "\"") : null;
        i22.k kVar = this.B.B;
        i22.m mVar = new i22.m(i22.bh.CF, "api/claude_code/organizations/{organizationId}/user_settings");
        mVar.N("organizationId", this.C);
        if (strN != null) {
            mVar.H("If-None-Match", strN);
        }
        return kVar.C(mVar.C(), g51.p.B(f36.class), fVar);
    }
}
