package d37;

/* JADX INFO: loaded from: classes.dex */
public final class gx {
    public final c84.c B;
    public final g66.bg C;

    public gx(c84.c cVar, g66.bg bgVar) {
        this.B = cVar;
        this.C = bgVar;
    }

    public final Object B(String str, c62.bf bfVar) {
        Object objC = bfVar.CG;
        p51.j.F(objC);
        if (!bfVar.CH) {
            String str2 = this.C.F;
            bfVar.CH = true;
            i22.k kVar = ((c84.f) this.B).B;
            i22.m mVar = new i22.m(i22.bh.CF, "organizations/{organization}/chat_conversations/{chat}/serving");
            mVar.N("organization", str2);
            mVar.N("chat", str);
            mVar.S("for", "report");
            mVar.R = true;
            mVar.H("Cache-Control", "no-cache, no-store");
            objC = kVar.C(mVar.C(), g51.p.B(c84.bd.class), bfVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        if (gVar != null) {
            return Boolean.valueOf(gVar instanceof d27.f ? p70.q.H(((c84.bd) ((d27.f) gVar).CG).B, Boolean.FALSE) : d27.n.L((d27.d) gVar));
        }
        o80.k.X();
        return null;
    }
}
