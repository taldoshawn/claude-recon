package d37;

import d68.lj;
import d72.rs;

/* JADX INFO: loaded from: classes.dex */
public final class js extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js(e81.f7 f7Var, rs rsVar) {
        super(1, null);
        this.CH = (byte) 4;
        this.CL = f7Var;
        this.CK = rsVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b3  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean z;
        c78.bz bzVar;
        c78.cx cxVar;
        d27.f fVar;
        i94.c7 c7VarF;
        i94.d0 d0Var;
        boolean z8;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CL;
        Object obj3 = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!((f16.ct) obj3).C()) {
                    e81.f7 f7Var = (e81.f7) obj2;
                    gd gdVar = new gd(f7Var, (byte) 3);
                    jr jrVar = new jr(f7Var, (byte) 0);
                    this.CJ = true;
                    int i = jn.C;
                    obj = jn.C(gdVar, jrVar, new bh((p58.f) this, (byte) 17));
                    if (obj == bVar) {
                        return bVar;
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return i05.cs.Z((p69.g) obj3, (p69.g) obj2, this) == bVar ? bVar : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p69.j jVar = (p69.j) obj3;
                String strB1 = k26.h.B1((k26.g) obj2);
                k32.f5 f5Var = strB1 != null ? new k32.f5(strB1) : null;
                this.CJ = true;
                return jVar.invoke(f5Var, this) == bVar ? bVar : b2Var;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                p90.b4 b4VarC = ((g12.j) obj3).C();
                d70.bp bpVar = new d70.bp((lj) obj2, (byte) 0);
                this.CJ = true;
                Object objBX = p90.b9.BX(b4VarC, bpVar, this);
                return objBX == bVar ? bVar : objBX;
            case 4:
                p51.j.F(obj);
                if (!this.CJ) {
                    e81.f7 f7Var2 = (e81.f7) obj2;
                    this.CJ = true;
                    Object objB0 = f7Var2.BW.B0(new d07.c((Object) f7Var2, (byte) 25), this);
                    if (objB0 != bVar) {
                        objB0 = b2Var;
                    }
                    if (objB0 == bVar) {
                        return bVar;
                    }
                }
                ((rs) obj3).K();
                return b2Var;
            case 5:
                p69.b bVar2 = (p69.b) obj3;
                p51.j.F(obj);
                boolean z10 = true;
                if (this.CJ) {
                    ((Boolean) obj).getClass();
                    if (p70.q.H(((p69.b) obj2).invoke(), Boolean.TRUE)) {
                        z10 = false;
                    }
                } else if (((Boolean) bVar2.invoke()).booleanValue()) {
                    p93.cg cgVarBX = h9.j.BX(bVar2);
                    h48.g2 g2Var = new h48.g2((byte) 8);
                    this.CJ = true;
                    obj = p93.v.B7(cgVarBX, g2Var, this);
                    if (obj == bVar) {
                        return bVar;
                    }
                    ((Boolean) obj).getClass();
                    if (p70.q.H(((p69.b) obj2).invoke(), Boolean.TRUE)) {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
            case 6:
                p51.j.F(obj);
                if (!this.CJ) {
                    c82.b bVar3 = (c82.b) ((p51.p) obj3).getValue();
                    this.CJ = true;
                    obj = bVar3.B(this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                d27.f fVar2 = obj instanceof d27.f ? (d27.f) obj : null;
                if (fVar2 == null || (bzVar = (c78.bz) fVar2.CG) == null || (cxVar = bzVar.C) == null) {
                    return null;
                }
                h81.bb bbVar = h81.bb.JX;
                return new h81.bg(h02.b7.B8(cxVar, (q14.c) obj2), h02.b7.BW(cxVar));
            case 7:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objB = ((g66.l) ((i23.f) ((f75.q) obj3).CH).invoke(new k32.dg(((g19.w) ((g19.x) obj2)).CG))).B(g66.d.CG, new g66.d[0], this);
                return objB == bVar ? bVar : objB;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    if (obj instanceof d27.f) {
                        fVar = (d27.f) obj;
                    } else {
                        fVar = null;
                    }
                    c7VarF = null;
                    if (fVar != null) {
                        c7VarF = d0Var.F();
                    }
                    if (c7VarF == i94.c7.CF) {
                    }
                } else {
                    g21.g.C.getClass();
                    if (g21.p.N((g21.k) obj3, g21.g.M())) {
                        i94.br brVar = (i94.br) ((p51.p) obj2).getValue();
                        this.CJ = true;
                        obj = ((i94.bs) brVar).C(this);
                        if (obj == bVar) {
                            return bVar;
                        }
                        if (obj instanceof d27.f) {
                            fVar = (d27.f) obj;
                        } else {
                            fVar = null;
                        }
                        c7VarF = null;
                        if (fVar != null && (d0Var = (i94.d0) fVar.CG) != null) {
                            c7VarF = d0Var.F();
                        }
                        z8 = c7VarF == i94.c7.CF;
                    }
                }
                return Boolean.valueOf(z8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ js(Object obj, Object obj2, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = obj;
        this.CL = obj2;
    }
}
