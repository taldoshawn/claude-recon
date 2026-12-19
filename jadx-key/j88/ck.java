package j88;

import j83.xc;

/* JADX INFO: loaded from: classes2.dex */
public final class ck implements g {
    public final i22.k B;
    public final g66.bg C;

    public ck(i22.k kVar, g66.bg bgVar) {
        this.B = kVar;
        this.C = bgVar;
    }

    public final Enum B(String str, String str2, xc xcVar) {
        Object objC = xcVar.CG;
        p51.j.F(objC);
        if (xcVar.CH) {
            str = (String) xcVar.CJ;
        } else {
            i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/chat_conversations");
            mVar.N("organization", this.C.F);
            mVar.K(new b7(str, str2), bl.BN());
            mVar.B0 = true;
            p80.h hVar = p80.j.CG;
            mVar.G(p80.l.W(20, p80.m.SECONDS));
            i22.n nVarC = mVar.C();
            g51.n nVarBM = bl.BM();
            xcVar.CJ = str;
            xcVar.CH = true;
            objC = this.B.C(nVarC, nVarBM, xcVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        p90.b9.X(xcVar.getContext());
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            if (!d27.n.S((d27.d) gVar)) {
                return b5.CH;
            }
        } else if (((b6) ((d27.f) gVar).CG).B(str)) {
            return b5.CF;
        }
        return b5.CG;
    }
}
