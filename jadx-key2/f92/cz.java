package f92;

import d71.j7;
import d98.dq3;
import f16.b63;
import f62.jj;
import f62.jk;
import f62.jl;
import f62.jm;
import k09.pc;

/* JADX INFO: loaded from: classes5.dex */
public final class cz extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ d0 CK;
    public final /* synthetic */ cx CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz(d0 d0Var, cx cxVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = d0Var;
        this.CL = cxVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        cx cxVar = this.CL;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                d0 d0Var = this.CK;
                return d0Var.B0(cxVar, new b63(d0Var, this, (byte) 5)) == bVar ? bVar : b2Var;
            default:
                d0 d0Var2 = this.CK;
                cj cjVar = (cj) d0Var2.CF;
                String str = cxVar.B;
                p51.j.F(obj);
                if (!this.CJ) {
                    jm jmVar = d0Var2.CH;
                    l88.cr crVar = new l88.cr((Object) str, (Object) cxVar.C, (Object) cxVar.D, (Object) cxVar.G, (Object) k26.h.B3(cjVar.D), (Object) ((f98.l) cjVar.G.G).H, (byte) 23);
                    this.CJ = true;
                    e48.bh bhVar = (e48.bh) jmVar;
                    bhVar.getClass();
                    obj = bhVar.D(crVar, new dq3(bhVar, this, (byte) 24));
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                jl jlVar = (jl) obj;
                if (jlVar == null) {
                    o80.k.X();
                    return null;
                }
                boolean z = false;
                boolean z8 = false;
                if (jlVar instanceof jj) {
                    ((cj) d0Var2.CF).L(new j7(d0Var2, str, ((jj) jlVar).CF, z, z8, false));
                    return b2Var;
                }
                jk jkVar = (jk) jlVar;
                d0Var2.B1(str, new pc(12, jkVar.B, !jkVar.C, false, false), p52.b9.CF);
                return b2Var;
        }
    }
}
