package e86;

import c70.wq;
import d38.gw;

/* JADX INFO: loaded from: classes4.dex */
public final class b2 extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ b3 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b2(b3 b3Var, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = b3Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        b3 b3Var = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                d28.t tVar = b3Var.CL;
                String str = b3Var.CK.F;
                String str2 = b3Var.CH;
                this.CJ = true;
                Object objC = ((d28.v) tVar).B.C(wq.K(new i22.m(i22.bh.CG, "organizations/{organization}/chat_conversations/{chat}/share"), "organization", str, "chat", str2), g51.p.B(d28.b0.class), this);
                return objC == bVar ? bVar : objC;
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    b3Var.getClass();
                    if (b3Var.NZ(true, new gw(b3Var, this, (byte) 11)) == bVar) {
                        return bVar;
                    }
                }
                return p51.b2.B;
        }
    }
}
