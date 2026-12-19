package com.anthropic.claude.chat.bottomsheet;

import d98.ds6;
import d98.mm;

/* JADX INFO: loaded from: classes4.dex */
public final class ff extends g51.f implements p69.j {
    public h9.c6 CH;
    public boolean CJ;
    public final /* synthetic */ mm CK;
    public final /* synthetic */ ChatScreenModalBottomSheetDestination.PreviewProjectDocument CL;
    public final /* synthetic */ h9.c6 CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(mm mmVar, ChatScreenModalBottomSheetDestination.PreviewProjectDocument previewProjectDocument, h9.c6 c6Var) {
        super(2, null);
        this.CK = mmVar;
        this.CL = previewProjectDocument;
        this.CM = c6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        h9.c6 c6Var;
        Object blVar;
        p51.j.F(obj);
        boolean z = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var2 = this.CM;
        if (z) {
            c6Var = this.CH;
        } else {
            if (!p70.q.H((h36.bn) c6Var2.getValue(), h36.bk.CH)) {
                return b2Var;
            }
            ChatScreenModalBottomSheetDestination.PreviewProjectDocument previewProjectDocument = this.CL;
            String str = previewProjectDocument.B;
            String str2 = previewProjectDocument.C;
            this.CH = c6Var2;
            this.CJ = true;
            mm mmVar = this.CK;
            e62.p pVar = mmVar.KC;
            String str3 = mmVar.CK.F;
            pVar.getClass();
            obj = pVar.B(str3, str, str2, new e62.n(pVar, this, (byte) 0));
            p59.b bVar = p59.b.CF;
            c6Var = c6Var2;
            if (obj == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) obj;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof d27.f) {
            blVar = new h36.bm((String) ((d27.f) gVar).CG);
        } else {
            d27.d dVar = (d27.d) gVar;
            if (d27.n.S(dVar) || d27.n.N(dVar) || d27.n.P(dVar)) {
                blVar = new h36.bl(null);
            } else {
                blVar = d27.n.K(dVar) ? new h36.bl(d27.n.G(dVar)) : new h36.bj(new ds6(c6Var2, (byte) 21));
            }
        }
        c6Var.setValue(blVar);
        return b2Var;
    }
}
