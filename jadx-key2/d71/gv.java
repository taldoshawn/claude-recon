package d71;

import d54.st;
import f16.rx;
import j84.ck6;
import j84.cx2;
import j84.vg;

/* JADX INFO: loaded from: classes3.dex */
public final class gv extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ h9.c6 CK;
    public final /* synthetic */ h9.c6 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gv(boolean z, h9.c6 c6Var, h9.c6 c6Var2, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = z;
        this.CK = c6Var;
        this.CL = c6Var2;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CL;
        h9.c6 c6Var2 = this.CK;
        byte b44 = 1;
        p58.f fVar = null;
        switch (b) {
            case 0:
                p51.j.F(obj);
                boolean z = true;
                if (!this.CJ && (!((Boolean) c6Var2.getValue()).booleanValue() || !((Boolean) c6Var.getValue()).booleanValue())) {
                    z = false;
                }
                c6Var2.setValue(Boolean.valueOf(z));
                return b2Var;
            case 1:
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX = h9.j.BX(new d77.bh(c6Var2, (byte) 8));
                    k3 k3Var = new k3((byte) 26, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(cgVarBX, k3Var, this) == bVar) {
                        return bVar;
                    }
                }
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ && ((Boolean) c6Var2.getValue()).booleanValue()) {
                    c6Var2.setValue(Boolean.FALSE);
                    ((p69.b) c6Var.getValue()).invoke();
                }
                return b2Var;
            case 3:
                p51.j.F(obj);
                if (!this.CJ) {
                    if (!((Boolean) c6Var2.getValue()).booleanValue()) {
                        return b2Var;
                    }
                    long j = e30.b3.B;
                    this.CJ = true;
                    if (p90.b9.W(j, this) == bVar) {
                        return bVar;
                    }
                }
                c6Var.setValue(Boolean.TRUE);
                return b2Var;
            case 4:
                p51.j.F(obj);
                if (!this.CJ) {
                    d54.d1 d1VarF = g10.b.F(new e50.z(c6Var2, (byte) 10));
                    e51.d dVar = new e51.d((byte) 2, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(d1VarF, dVar, this) == bVar) {
                        return bVar;
                    }
                }
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 5:
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX2 = h9.j.BX(new rx(c6Var2, (byte) 28));
                    st stVar = new st(c6Var, (byte) 20);
                    this.CJ = true;
                    if (cgVarBX2.B(stVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 6:
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX3 = h9.j.BX(new g95.l(c6Var2, (byte) 16));
                    f44.gt gtVar = new f44.gt((byte) 25, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(cgVarBX3, gtVar, this) == bVar) {
                        return bVar;
                    }
                }
                ((p69.b) c6Var.getValue()).invoke();
                return b2Var;
            case 7:
                p51.j.F(obj);
                if (!this.CJ) {
                    k58.bd bdVarB2 = p93.v.B2(h9.j.BX(new j24.b7(c6Var2, (byte) 22)), 1);
                    h9.dn dnVar = new h9.dn(c6Var, (byte) 2);
                    this.CJ = true;
                    if (bdVarB2.B(dnVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 8:
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX4 = h9.j.BX(new vg(c6Var2, (byte) 9));
                    d68.kp kpVar = new d68.kp(c6Var, fVar, b44);
                    this.CJ = true;
                    if (p93.v.P(cgVarBX4, kpVar, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 9:
                p51.j.F(obj);
                if (!this.CJ) {
                    p93.cg cgVarBX5 = h9.j.BX(new h0.mb(c6Var2, c6Var, (byte) 15));
                    j84.p0 p0Var = new j84.p0((byte) 12, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(cgVarBX5, p0Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    c6Var2.setValue(Boolean.FALSE);
                } else if (((Boolean) c6Var2.getValue()).booleanValue()) {
                    d54.d1 d1VarF2 = g10.b.F(new cx2(c6Var, (byte) 23));
                    ck6 ck6Var = new ck6((byte) 25, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(d1VarF2, ck6Var, this) == bVar) {
                        return bVar;
                    }
                    c6Var2.setValue(Boolean.FALSE);
                }
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gv(h9.c6 c6Var, h9.c6 c6Var2, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = c6Var;
        this.CL = c6Var2;
    }
}
