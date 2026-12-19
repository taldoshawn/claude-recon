package d28;

import c70.wq;
import q13.cm;

/* JADX INFO: loaded from: classes.dex */
public final class v implements t {
    public final i22.k B;

    public v(i22.k kVar) {
        this.B = kVar;
    }

    public final Object C(String str, String str2, b2 b2Var, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/chat_conversations/{chat}/share");
        mVar.N("organization", str);
        mVar.N("chat", str2);
        mVar.K(b2Var, b06.l.C2());
        return this.B.C(mVar.C(), q69.c.BK(), fVar);
    }

    public final Object D(String str, String str2, boolean z, String str3, g51.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CK, "organizations/{organization}/share/{snapshot}");
        mVar.N("organization", str);
        mVar.N("snapshot", str2);
        if (z) {
            mVar.S("finish_in_background", "true");
        }
        if (str3 == null) {
            str3 = null;
        }
        mVar.S("chat_conversation_uuid", str3);
        return this.B.C(mVar.C(), cm.C, fVar);
    }

    public final Object F(String str, String str2, String str3, boolean z, boolean z8, boolean z10, d20.k kVar) {
        x.c cVarB;
        x.b bVarB;
        Object objH = kVar.CH;
        p51.j.F(objH);
        if (kVar.CJ) {
            z10 = kVar.CG;
        } else {
            i22.m mVar = new i22.m(i22.bh.CF, "organizations/{organization}/chat_snapshots/{snapshot}");
            mVar.N("organization", str);
            mVar.N("snapshot", str2);
            mVar.S("rendering_mode", str3);
            mVar.R("render_all_mobile_tools", Boolean.valueOf(z));
            Boolean bool = Boolean.TRUE;
            mVar.R("renders_source_card", z8 ? bool : null);
            mVar.R("renders_tally_table_bars", z8 ? bool : null);
            mVar.R("renders_access_pages", z10 ? bool : null);
            mVar.R("renders_question_answers", bool);
            i22.n nVarC = mVar.C();
            g51.n nVarBF = l60.f.BF();
            g51.n nVarBR = q67.f.BR();
            kVar.CG = z10;
            kVar.CJ = true;
            i22.k kVar2 = this.B;
            objH = kVar2.H(nVarC, nVarBR, new i22.f(kVar2, nVarC, nVarBF, (byte) 0), new c62.b2(kVar2, kVar, (byte) 26));
            p59.b bVar = p59.b.CF;
            if (objH == bVar) {
                return bVar;
            }
        }
        d27.p pVar = (d27.p) objH;
        d27.g gVar = pVar.B;
        x xVar = (x) pVar.C;
        s sVarB = (xVar == null || (cVarB = xVar.B()) == null || (bVarB = cVarB.B()) == null) ? null : bVarB.B();
        if (!z10) {
            sVarB = null;
        }
        return new d27.p(gVar, sVarB);
    }

    public final Object G(String str, String str2, p58.f fVar) {
        return this.B.C(wq.K(new i22.m(i22.bh.CF, "organizations/{organization}/chat_conversations/{chat}/latest"), "organization", str, "chat", str2), l60.d.B8(), fVar);
    }
}
