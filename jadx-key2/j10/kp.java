package j10;

import j18.cc0;
import j18.dj2;
import j18.dj3;
import j18.dj4;
import j18.dj6;
import j18.dj8;
import j18.dj9;

/* JADX INFO: loaded from: classes6.dex */
public final class kp extends g51.f implements p69.j {
    public final /* synthetic */ cc0.b CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(cc0.b bVar) {
        super(2, null);
        this.CH = bVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object lVar;
        p51.j.F(obj);
        cc0.b bVar = this.CH;
        dj3 dj3Var = dj3.CH;
        if (!bVar.B42()) {
            return dj6.CH;
        }
        q14.n nVar = bVar.G;
        if (nVar != null) {
            c92.j jVar = c92.j.CJ;
            q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
            if (b4Var != null && b4Var.containsKey("response")) {
                try {
                    q14.w wVar = dj8.B;
                    g51.n nVarB = g51.p.B(dj9.class);
                    wVar.getClass();
                    lVar = (dj9) q15.b1.B0(wVar, nVar, nVarB, null);
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                Throwable thB = p51.m.B(lVar);
                if (thB != null) {
                    c92.h hVar = c92.k.B;
                    c68.p.Z(thB, jVar, "SideQuestionReply");
                    return dj3Var;
                }
                dj9 dj9Var = (dj9) lVar;
                String str = dj9Var.B;
                if (str == null) {
                    return dj4.CH;
                }
                if (dj9Var.C || p79.x.D1(str)) {
                    return dj3Var;
                }
                dj9.b bVar2 = dj9Var.D;
                return new dj2(str, bVar2 != null ? bVar2.B : null);
            }
            c92.h hVar2 = c92.k.B;
            c92.k.B(jVar, "SideQuestionReply.response", null);
        }
        return dj3Var;
    }
}
