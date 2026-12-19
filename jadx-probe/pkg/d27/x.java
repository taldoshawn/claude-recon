package d27;

import i05.fj;
import p51.b2;
import p90.b8;
import p90.b9;
import p90.bf;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public boolean CK;
    public final /* synthetic */ p69.g CL;
    public final /* synthetic */ p69.g CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(p69.g gVar, p69.g gVar2, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = gVar;
        this.CM = gVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CJ;
        Object lVar = b2.B;
        p69.g gVar = this.CL;
        p69.g gVar2 = this.CM;
        p59.b bVar = p59.b.CF;
        byte b44 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        byte b56 = 3;
        switch (b) {
            case 0:
                b8 b8Var = (b8) this.CH;
                p51.j.F(obj);
                if (!this.CK) {
                    bf bfVarM = b9.M(b8Var, null, 4, new c86.s(gVar, b56), 1);
                    int i = 2;
                    bf bfVarM2 = b9.M(b8Var, null, 0, new v(gVar2, b9.M(b8Var, null, 4, new w(b44, i, objArr3 == true ? 1 : 0), 1)), 3);
                    p58.k kVar = this.CG;
                    kVar.getClass();
                    p99.h hVar = new p99.h(kVar);
                    hVar.J(bfVarM.BL(), new t(objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0));
                    hVar.J(bfVarM2.BL(), new com.anthropic.claude.api.result.b(2, null));
                    this.CH = b8Var;
                    this.CK = true;
                    obj = p99.h.F(hVar, this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                b9.S(b8Var.CG());
                return obj;
            case 1:
                b8 b8Var2 = (b8) this.CH;
                p51.j.F(obj);
                if (!this.CK) {
                    p90.b0 b0VarC = b9.C();
                    b9.BF(b8Var2, null, 0, new fj(gVar, b0VarC, (byte) 0), 3);
                    b9.BF(b8Var2, null, 0, new fj(gVar2, b0VarC, (byte) 1), 3);
                    this.CH = b8Var2;
                    this.CK = true;
                    if (b0VarC.V(this) == bVar) {
                        return bVar;
                    }
                }
                b9.S(b8Var2.CG());
                return lVar;
            default:
                try {
                    if (this.CK) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        this.CH = null;
                        this.CK = true;
                        if (gVar2.invoke(this) == bVar) {
                            return bVar;
                        }
                    }
                    break;
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                Throwable thB = p51.m.B(lVar);
                if (thB != null) {
                    gVar.invoke(thB);
                }
                return new p51.m(lVar);
        }
    }
}
