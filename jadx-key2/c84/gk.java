package c84;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gk implements gg {
    public final i22.k B;

    public gk(i22.k kVar) {
        this.B = kVar;
    }

    public final Object B(String str, String str2, String str3, c63.c cVar) {
        Object objC = cVar.CG;
        p51.j.F(objC);
        if (!cVar.CH) {
            i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/dust/chat_continuations");
            mVar.N("organization", str);
            mVar.R = true;
            p80.h hVar = p80.j.CG;
            mVar.G(p80.l.W(10, p80.m.SECONDS));
            mVar.K(new gj(str2, str3), b4.b.BF());
            i22.n nVarC = mVar.C();
            q13.g gVar = new q13.g(b06.l.BV(), (byte) 0);
            cVar.CH = true;
            objC = this.B.C(nVarC, gVar, cVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        Collection<gh> collection = (List) d27.n.Z((d27.g) objC);
        if (collection == null) {
            collection = p52.b9.CF;
        }
        boolean z = false;
        if (!collection.isEmpty()) {
            for (gh ghVar : collection) {
                if (p70.q.H(ghVar.C(), "voice_offer") && p70.q.H(ghVar.B(), "show")) {
                    z = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
