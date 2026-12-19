package e76;

import c84.f5;
import d72.nr;
import g66.bg;
import i22.bh;
import q14.b9;

/* JADX INFO: loaded from: classes.dex */
public final class b4 {
    public final i22.k B;
    public final bg C;

    public b4(i22.k kVar, bg bgVar) {
        this.B = kVar;
        this.C = bgVar;
    }

    public final Object B(String str, e73.c cVar) {
        String strB;
        Object objC = cVar.CG;
        p51.j.F(objC);
        if (cVar.CH) {
            str = (String) cVar.CJ;
        } else {
            i22.m mVar = new i22.m(bh.CF, "organizations/{organization}/chat_conversations/{chat}");
            mVar.N("organization", this.C.F);
            mVar.N("chat", str);
            mVar.S("rendering_mode", f5.RAW.B());
            mVar.S("consistency", "strong");
            mVar.S("bodies", "window");
            mVar.P(new Integer(1), "bodies_limit");
            mVar.R("render_all_tools", Boolean.TRUE);
            mVar.R("include_extracted_content", Boolean.FALSE);
            mVar.Q(new Long(2097152L), "max_response_bytes");
            mVar.H("Cache-Control", "no-cache, no-store");
            mVar.R = true;
            i22.n nVarC = mVar.C();
            g51.n nVarC3 = nr.C3();
            cVar.CJ = str;
            cVar.CH = true;
            objC = this.B.C(nVarC, nVarC3, cVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        b3 b3Var = (b3) d27.n.Z((d27.g) objC);
        if (b3Var == null || !p79.b5.BX(b3Var.D(), str) || !p70.q.H(b3Var.F(), q14.p.B(Boolean.FALSE)) || (strB = b3Var.B()) == null) {
            return null;
        }
        if (p79.x.D1(strB)) {
            strB = null;
        }
        if (strB == null) {
            return null;
        }
        q14.n nVarC2 = b3Var.C();
        b9 b9Var = nVarC2 instanceof b9 ? (b9) nVarC2 : null;
        Boolean boolH = null;
        if (b9Var != null) {
            if (b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null) {
                boolH = q14.p.H(b9Var);
            }
        }
        return new b2(strB, boolH);
    }
}
