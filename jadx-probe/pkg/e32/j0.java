package e32;

import d54.v5;
import d98.dq3;

/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ k0 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(k0 k0Var, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = k0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        k0 k0Var = this.CK;
        p58.f fVar = null;
        byte b44 = 1;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return k0Var.B56(new c67.bg(k0Var, this, (byte) 17)) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                gx gxVarRJ = k0Var.RJ();
                if (gxVarRJ != null && gxVarRJ.NZ()) {
                    return b2Var;
                }
                e37.c6 c6Var = k0Var.KZ;
                String str = k0Var.S0().C;
                this.CJ = true;
                c6Var.getClass();
                return c6Var.B9(str, new e37.c5(c6Var, this, b44)) == bVar ? bVar : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                e37.bw bwVar = k0Var.KF;
                String strTQ = k0Var.TQ();
                c3 c3Var = c3.CL;
                this.CJ = true;
                return bwVar.G(strTQ, c3Var, this) == bVar ? bVar : b2Var;
            case 3:
                p51.j.F(obj);
                if (!this.CJ) {
                    e37.bw bwVar2 = k0Var.KF;
                    e37.br brVarB10 = k0.B10(k0Var);
                    this.CJ = true;
                    e37.bb bbVar = bwVar2.B;
                    obj = bbVar != null ? p90.b9.BX(bbVar.C.C(), new v5((Object) bbVar, (Object) brVarB10, fVar, (byte) 8), this) : null;
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                return Boolean.valueOf(obj != null);
            case 4:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return k0Var.R8(null, true, new dq3(k0Var, this, (byte) 10)) == bVar ? bVar : b2Var;
            case 5:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return k0Var.B58(new hz(k0Var, this, (byte) 6)) == bVar ? bVar : b2Var;
            case 6:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                e37.bw bwVar3 = k0Var.KF;
                String strTQ2 = k0Var.TQ();
                this.CJ = true;
                e37.bb bbVar2 = bwVar3.B;
                Object objBK = null;
                if (bbVar2 != null && (objBK = bbVar2.BK(strTQ2, new dq3(bbVar2, this, (byte) 13))) != bVar) {
                    objBK = b2Var;
                }
                return objBK == bVar ? bVar : b2Var;
            default:
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        this.CJ = true;
                        if (k0Var.B48(this) == bVar) {
                            return bVar;
                        }
                    }
                    k0Var.B83(false);
                    return b2Var;
                } catch (Throwable th) {
                    k0Var.B83(false);
                    throw th;
                }
        }
    }
}
