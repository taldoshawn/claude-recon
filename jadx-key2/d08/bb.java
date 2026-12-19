package d08;

/* JADX INFO: loaded from: classes.dex */
public final class bb {
    public final i22.k B;
    public final i22.c5 C;
    public final String D;

    public bb(i22.k kVar, i22.c5 c5Var, String str) {
        this.B = kVar;
        this.C = c5Var;
        this.D = str;
    }

    public static Object D(bb bbVar, String str, String str2, String str3, String str4, String str5, Boolean bool, boolean z, String str6, p58.f fVar) {
        i22.k kVar = bbVar.B;
        i22.m mVar = new i22.m(i22.bh.CF, "organizations/{organization}/mcp/start-auth/{server}");
        if (z) {
            mVar.R = true;
        }
        mVar.N("organization", str);
        mVar.N("server", str2);
        mVar.S("product_surface", "claude-mobile");
        mVar.S("response_format", "json");
        mVar.S("client_attempt_id", str3);
        if (str4 == null) {
            str4 = null;
        }
        mVar.S("conversation_uuid", str4);
        if (str5 == null) {
            str5 = null;
        }
        mVar.S("tool_use_id", str5);
        mVar.R("after_auth_rejection", bool);
        mVar.S("desktop_finish", str6);
        mVar.P = true;
        return kVar.C(mVar.C(), j69.h.B5(), fVar);
    }

    public final Object B(String str, v vVar, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/mcp/remote_servers");
        mVar.N("organization", str);
        mVar.K(vVar, c00.h.B6());
        mVar.P = true;
        return this.B.C(mVar.C(), d89.cn.BJ(), fVar);
    }

    public final Object C(String str, String str2, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, e8.l.B8(this.D, "/{slugOrId}"));
        mVar.N("slugOrId", str);
        mVar.S("visibility", str2);
        return this.B.C(mVar.C(), h45.b3.B9(), fVar);
    }
}
