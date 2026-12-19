package e30;

import c70.wq;
import c84.bx;
import c84.c0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends g51.g implements p69.j {
    public boolean CJ;
    public final /* synthetic */ c84.c CK;
    public final /* synthetic */ g66.bg CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(c84.c cVar, g66.bg bgVar) {
        super(2, null);
        this.CK = cVar;
        this.CL = bgVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        int i;
        bx bxVar = (bx) this.CH;
        p51.j.F(obj);
        if (!this.CJ) {
            String str = this.CL.F;
            this.CH = null;
            this.CJ = true;
            i22.k kVar = ((c84.f) this.CK).B;
            i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/chat_conversations");
            mVar.N("organization", str);
            mVar.K(bxVar, q67.f.BJ());
            obj = kVar.C(mVar.C(), q69.c.BB(), this);
            p59.b bVar = p59.b.CF;
            if (obj == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) obj;
        int iR = wq.R(gVar);
        if (iR == -1) {
            o80.k.X();
            return null;
        }
        if (iR != 0) {
            return (iR != 1 || 400 > (i = ((d27.b) gVar).CF) || i >= 500) ? v.CH : t.CH;
        }
        return new s(((c0) ((d27.f) gVar).CG).B38().B38());
    }
}
