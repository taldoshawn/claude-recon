package k67;

import d71.qm;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gq {
    public static final n4.bp B = new n4.bp(new n4.bh(0, 0, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0, (o5.b) null, (o5.s) null, (o1.c) null, 0, o5.n.D, (k3.c0) null, 61439), j93.cg.B, 12);

    public static final n4.bh B(h9.m mVar) {
        j93.b3 b3Var = j93.b4.B;
        return new n4.bh(j93.b4.B(mVar).B.BW(), 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, o5.n.D, (k3.c0) null, 61438);
    }

    public static final n4.bp C() {
        return B;
    }

    public static final j6.w D(j6.w wVar, String str, p69.b bVar) {
        return n1.x.C(wVar, false, new qm(str, bVar, (byte) 12));
    }

    public static final j6.w F(j6.w wVar, n4.l lVar) {
        n4.v vVarB;
        String str = lVar.CG;
        n4.j jVar = (n4.j) p52.b2.D9(lVar.B(str.length()));
        return (jVar == null || (vVarB = ((n4.t) jVar.B).B()) == null) ? wVar : D(wVar, str.substring(jVar.C, jVar.D), new k59.bg(vVarB, jVar, (byte) 14));
    }

    public static final n4.l G(n4.l lVar, Map map, n4.bp bpVar) {
        n4.h hVar = new n4.h();
        hVar.L(lVar);
        for (n4.j jVar : lVar.G("link", 0, hVar.CF.length())) {
            p69.b bVar = (p69.b) map.get(jVar.B);
            if (bVar != null) {
                hVar.B(new n4.r((String) jVar.B, bpVar, new e86.m(bVar, (byte) 10)), jVar.C, jVar.D);
            }
        }
        return hVar.T();
    }
}
