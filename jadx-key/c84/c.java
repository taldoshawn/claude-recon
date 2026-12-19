package c84;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    static Object B(c cVar, String str, i22.cc ccVar, List list, boolean z, String str2, g51.g gVar, int i) {
        if ((i & 32) != 0) {
            str2 = null;
        }
        i22.k kVar = ((f) cVar).B;
        i22.m mVar = new i22.m(i22.bh.CG, "{organization}/upload");
        mVar.N("organization", str);
        if (z) {
            mVar.S("store_as_is_over_page_limit", "true");
        }
        if (str2 != null) {
            mVar.S("upload_for", "chat_message");
            mVar.S("chat_conversation_uuid", str2);
        }
        mVar.L(p52.b2.CZ(p52.v.S(ccVar), list));
        mVar.B0 = true;
        i22.n nVarC = mVar.C();
        cq.D0.getClass();
        return kVar.C(nVarC, g51.p.C(cq.class), gVar);
    }

    static Object C(c cVar, String str, String str2, Boolean bool, Long l, boolean z, p69.g gVar, p58.f fVar, int i) {
        boolean z8 = (i & 8) != 0;
        if ((i & 16) != 0) {
            bool = null;
        }
        if ((i & 64) != 0) {
            l = null;
        }
        if ((i & 128) != 0) {
            z = false;
        }
        if ((i & 512) != 0) {
            gVar = null;
        }
        f fVar2 = (f) cVar;
        i22.m mVar = new i22.m(i22.bh.CF, "organizations/{organization}/chat_conversations/{chat}");
        mVar.N("organization", str);
        mVar.N("chat", str2);
        mVar.S("rendering_mode", f5.MESSAGES.B());
        mVar.R("render_all_mobile_tools", Boolean.valueOf(z8));
        mVar.R("return_dangling_human_message", bool);
        mVar.R("include_extracted_content", false);
        mVar.Q(l, "max_response_bytes");
        Boolean bool2 = Boolean.TRUE;
        if (!z) {
            bool2 = null;
        }
        mVar.R("renders_source_card", bool2);
        return fVar2.B.C(mVar.C(), gVar != null ? new cz(gVar) : j69.h.B3(), fVar);
    }
}
