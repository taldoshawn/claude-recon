package f92;

import d98.bb5;
import f88.jm;

/* JADX INFO: loaded from: classes5.dex */
public final class f8 implements f78.b2 {
    public final /* synthetic */ f9 B;
    public final /* synthetic */ d37.bd C;
    public final /* synthetic */ f78.b2 D;

    public f8(f9 f9Var, d37.bd bdVar, f78.b2 b2Var) {
        this.B = f9Var;
        this.C = bdVar;
        this.D = b2Var;
    }

    @Override // f78.b2
    public final Object B(jm jmVar, p58.f fVar) {
        return K(jmVar, new f7(this, fVar, (byte) 2));
    }

    @Override // f78.b2
    public final Object D(jm jmVar, p58.f fVar) {
        return H(jmVar, new f7(this, fVar, (byte) 0));
    }

    @Override // f78.b2
    public final Object F(jm jmVar, p58.f fVar) {
        return J(jmVar, new f7(this, fVar, (byte) 1));
    }

    public final Object G(jm jmVar, f44.dp dpVar) {
        p51.j.F(dpVar.CG);
        boolean z = dpVar.CH;
        f9 f9Var = this.B;
        if (z) {
            jmVar = (jm) dpVar.CJ;
        } else {
            p93.d1 d1Var = f9Var.B.B8.CH.CG;
            f44.gt gtVar = new f44.gt((byte) 7, 2, null);
            dpVar.CJ = jmVar;
            dpVar.CH = true;
            Object objB7 = p93.v.B7(d1Var, gtVar, dpVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        if (((Boolean) ((bb5) f9Var.B.G.K).invoke()).booleanValue()) {
            return Boolean.TRUE;
        }
        this.C.invoke();
        f9Var.B.L(new f91.bv(f9Var, jmVar, (byte) 22));
        return Boolean.FALSE;
    }

    public final Object H(jm jmVar, f7 f7Var) {
        Object objG = f7Var.CH;
        p51.j.F(objG);
        byte b = f7Var.CK;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            f7Var.CG = jmVar;
            f7Var.CK = (byte) 1;
            objG = G(jmVar, new f44.dp(this, f7Var, (byte) 26));
            if (objG != bVar) {
            }
        }
        jmVar = f7Var.CG;
        if (b != 1) {
            return objG;
        }
        if (!((Boolean) objG).booleanValue()) {
            return Boolean.FALSE;
        }
        f7Var.CG = null;
        f7Var.CK = (byte) 2;
        Object objD = this.D.D(jmVar, f7Var);
        return objD == bVar ? bVar : objD;
    }

    public final Object J(jm jmVar, f7 f7Var) {
        Object objG = f7Var.CH;
        p51.j.F(objG);
        byte b = f7Var.CK;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            f7Var.CG = jmVar;
            f7Var.CK = (byte) 1;
            objG = G(jmVar, new f44.dp(this, f7Var, (byte) 26));
            if (objG != bVar) {
            }
        }
        jmVar = f7Var.CG;
        if (b != 1) {
            return objG;
        }
        if (!((Boolean) objG).booleanValue()) {
            return Boolean.FALSE;
        }
        f7Var.CG = null;
        f7Var.CK = (byte) 2;
        Object objF = this.D.F(jmVar, f7Var);
        return objF == bVar ? bVar : objF;
    }

    public final Object K(jm jmVar, f7 f7Var) {
        Object objG = f7Var.CH;
        p51.j.F(objG);
        byte b = f7Var.CK;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            f7Var.CG = jmVar;
            f7Var.CK = (byte) 1;
            objG = G(jmVar, new f44.dp(this, f7Var, (byte) 26));
            if (objG != bVar) {
            }
        }
        jmVar = f7Var.CG;
        if (b != 1) {
            return objG;
        }
        if (!((Boolean) objG).booleanValue()) {
            m00.d.J("not shown");
            return null;
        }
        f7Var.CG = null;
        f7Var.CK = (byte) 2;
        Object objB = this.D.B(jmVar, f7Var);
        return objB == bVar ? bVar : objB;
    }
}
