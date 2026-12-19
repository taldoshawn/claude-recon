package c84;

import c70.wq;
import d71.p7;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c {
    public final i22.k B;

    public f(i22.k kVar) {
        this.B = kVar;
    }

    public static i22.n D(String str, String str2, String str3, h hVar, p7 p7Var) {
        i22.m mVar = new i22.m(i22.bh.CG, str);
        mVar.N("organization", str2);
        mVar.N("chat", str3);
        mVar.H("Accept", "text/event-stream");
        mVar.K(hVar, io.sentry.config.b.BH());
        p7Var.invoke(mVar);
        return mVar.C();
    }

    public final Object F(String str, String str2, p69.g gVar, c72.b9 b9Var) {
        p70.b7 b7Var;
        Object objN = b9Var.CH;
        p51.j.F(objN);
        if (b9Var.CJ) {
            b7Var = (p70.b7) b9Var.CK;
            gVar = (p69.g) b9Var.CG;
        } else {
            i22.n nVarK = wq.K(new i22.m(i22.bh.CK, "organizations/{organization}/chat_conversations/{chat}"), "organization", str, "chat", str2);
            b7Var = new p70.b7();
            b7Var.CF = p52.bc_.CF;
            q13.cm cmVar = q13.cm.C;
            d dVar = new d(b7Var, (byte) 0);
            b9Var.CG = gVar;
            b9Var.CK = b7Var;
            b9Var.CJ = true;
            i22.k kVar = this.B;
            objN = kVar.N(0, nVarK, new h29.l(kVar, dVar, nVarK, cmVar, (byte) 12), b9Var);
            p59.b bVar = p59.b.CF;
            if (objN == bVar) {
                return bVar;
            }
        }
        gVar.invoke(b7Var.CF);
        return objN;
    }

    public final Object G(String str, String str2, p58.f fVar) {
        return this.B.C(wq.K(new i22.m(i22.bh.CF, "organizations/{organization}/chat_conversations/{chat}/serving"), "organization", str, "chat", str2), j82.g.BL(), fVar);
    }

    public final Object H(String str, d4 d4Var, g51.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/chat_conversations/move_many");
        mVar.N("organization", str);
        mVar.K(d4Var, h45.b3.B2());
        return this.B.C(mVar.C(), h45.b7.B0(), fVar);
    }

    public final Object J(String str, String str2, dm dmVar, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/chat_conversations/{chat}/tool_approval");
        mVar.N("organization", str);
        mVar.N("chat", str2);
        mVar.K(dmVar, j69.h.B4());
        return this.B.C(mVar.C(), q13.cm.C, fVar);
    }

    public final Object K(String str, String str2, dn dnVar, p60.l lVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/chat_conversations/{chat}/tool_result");
        mVar.N("organization", str);
        mVar.N("chat", str2);
        mVar.K(dnVar, j69.l.B4());
        return this.B.C(mVar.C(), q13.cm.C, lVar);
    }

    public final Object L(String str, String str2, g51.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization_uuid}/conversation/search/v2");
        mVar.N("organization_uuid", str);
        mVar.K(new bs(p79.x.F8(str2, y3.c.INVALID_OWNERSHIP)), l60.d.B3());
        mVar.B0 = true;
        return this.B.C(mVar.C(), l60.f.B6(), fVar);
    }

    public final Object M(String str, String str2, dj djVar, g51.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/chat_conversations/{chat}/read_state");
        mVar.N("organization", str);
        mVar.N("chat", str2);
        mVar.K(new dk(djVar), i45.c.B6());
        return this.B.C(mVar.C(), io.sentry.config.b.BJ(), fVar);
    }

    public final Object N(String str, String str2, g5 g5Var, g51.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/chat_conversations/{chat}/stop_response");
        mVar.N("organization", str);
        mVar.N("chat", str2);
        mVar.K(g5Var, l60.d.B4());
        if (g5Var.B38() != null) {
            mVar.B0 = true;
        }
        return this.B.C(mVar.C(), q13.cm.C, fVar);
    }

    public final Object P(String str, String str2, gf gfVar, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CH, "organizations/{organization}/chat_conversations/{chat}");
        mVar.N("organization", str);
        mVar.N("chat", str2);
        mVar.K(gfVar, q69.c.BC());
        return this.B.C(mVar.C(), q13.cm.C, fVar);
    }
}
