package e87;

import c70.cg;
import c70.gx;
import c70.h0;
import d89.cn;
import e86.bn;
import e86.bp;
import e86.bq;
import e86.br;
import h9.bs;
import h9.cj;
import h9.dl;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public final p90.b8 B;
    public final d28.t C;
    public final c68.b1 D;
    public final c72.bb F;
    public final String G;
    public final String H;
    public final int J;
    public final b1 K;
    public final e76.l L;
    public final p92.k M;
    public final p92.k N;
    public final h9.b3 P;
    public String Q;
    public final cj R;
    public final h9.b3 S;
    public final cj T;

    public j(p90.b8 b8Var, d28.t tVar, c68.b1 b1Var, c72.bb bbVar, String str, String str2, int i, b1 b1Var2, e76.l lVar, p92.k kVar, p92.k kVar2) {
        this.B = b8Var;
        this.C = tVar;
        this.D = b1Var;
        this.F = bbVar;
        this.G = str;
        this.H = str2;
        this.J = i;
        this.K = b1Var2;
        this.L = lVar;
        this.M = kVar;
        this.N = kVar2;
        bs bsVar = bs.CL;
        e86.b5 b5Var = new e86.b5(this, (byte) 2);
        f75.q qVar = dl.B;
        this.P = new h9.b3(bsVar, b5Var);
        this.R = h9.j.BH(null);
        this.S = dl.C(new e86.b5(this, (byte) 3));
        this.T = h9.j.BH(null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0119  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c6, code lost:
    
        if (r10.N(r0, r15) != r9) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0137, code lost:
    
        if (r10.N(r11, r15) != r9) goto L63;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0073, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x009f, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum B(d27.d r12, java.lang.String r13, boolean r14, e87.d r15) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e87.j.B(d27.d, java.lang.String, boolean, e87.d):java.lang.Enum");
    }

    public final boolean C() {
        if (L() || J()) {
            return false;
        }
        b3 b3VarL = this.K.L();
        List list = b3VarL != null ? b3VarL.JZ : null;
        if (list == null) {
            list = p52.b9.CF;
        }
        return !list.isEmpty();
    }

    public final bc_ D() {
        return (bc_) this.T.getValue();
    }

    public final bp F() {
        br brVarK = this.K.K();
        if (brVarK instanceof bp) {
            return (bp) brVarK;
        }
        return null;
    }

    public final boolean G() {
        d28.b bVarH;
        if (J() || (bVarH = this.K.H()) == null) {
            return false;
        }
        return bVarH.F || bVarH.D || bVarH.C;
    }

    public final bn H() {
        d28.l lVar;
        if (!K()) {
            return (bn) this.S.getValue();
        }
        bp bpVarF = F();
        if (bpVarF == null || (lVar = bpVarF.D) == null) {
            return null;
        }
        return d74.x.C2(lVar);
    }

    public final boolean J() {
        b1 b1Var = this.K;
        b3 b3VarL = b1Var.L();
        if ((b3VarL != null ? b3VarL.K3 : null) != null) {
            return true;
        }
        b3 b3VarL2 = b1Var.L();
        return b3VarL2 != null && b3VarL2.JX.equals(bq.CH) && b3VarL2.JZ.isEmpty();
    }

    public final boolean K() {
        return F() != null;
    }

    public final boolean L() {
        return D() != null;
    }

    public final void M(String str) {
        if (K()) {
            if (this.K.H() != null) {
                bp bpVarF = F();
                String str2 = bpVarF != null ? bpVarF.B : null;
                boolean zEquals = false;
                if (str2 == null) {
                    if (str == null) {
                        zEquals = true;
                    }
                } else if (str != null) {
                    zEquals = str2.equals(str);
                }
                if (zEquals) {
                    return;
                }
            }
            p90.b9.BF(this.B, null, 4, new g(this, (byte) 1), 1);
        }
    }

    public final Object N(d27.g gVar, String str, boolean z, boolean z8, h hVar) {
        int i;
        Object objB = hVar.CJ;
        p51.j.F(objB);
        byte b = 0;
        if (hVar.CK) {
            z8 = hVar.CH;
            z = hVar.CG;
            str = (String) hVar.CM;
            gVar = (d27.g) hVar.CL;
        } else {
            if (gVar == null) {
                o80.k.X();
                return null;
            }
            if (gVar instanceof d27.f) {
                d28.b0 b0Var = (d28.b0) ((d27.f) gVar).CG;
                return new bp(b0Var.B, b0Var.J, b0Var.H);
            }
            hVar.CL = gVar;
            hVar.CM = str;
            hVar.CG = z;
            hVar.CH = z8;
            hVar.CK = true;
            objB = B((d27.d) gVar, str, false, new d(this, hVar, b));
            Object obj = p59.b.CF;
            if (objB == obj) {
                return obj;
            }
        }
        c cVar = (c) objB;
        if (cVar != c.CF) {
            this.R.setValue(null);
            this.Q = null;
        }
        if (z8) {
            d27.d dVar = (d27.d) gVar;
            if ((dVar instanceof d27.b) && 400 <= (i = ((d27.b) dVar).CF) && i < 500 && i != 429 && K()) {
                bp bpVarF = F();
                String str2 = bpVarF != null ? bpVarF.B : null;
                boolean zEquals = false;
                if (str2 == null) {
                    if (str == null) {
                        zEquals = true;
                    }
                } else if (str != null) {
                    zEquals = str2.equals(str);
                }
                if (zEquals) {
                    p90.b9.BF(this.B, null, 4, new g(this, (byte) 4), 1);
                }
            }
        }
        if (cVar != c.CH && cVar != c.CJ) {
            if (cVar == c.CG) {
                d27.d dVar2 = (d27.d) gVar;
                if ((dVar2 instanceof d27.b) && p70.q.H(((d27.b) dVar2).CG.D(), "share_not_live")) {
                    return null;
                }
            }
            if (z) {
                c68.m.H(this.D, new gx(this.H, new Integer(this.J), cn.P((d27.d) gVar), 3));
            }
        }
        return null;
    }

    public final void P(bc_ bc_Var) {
        this.T.setValue(bc_Var);
    }

    public final void Q(bn bnVar, boolean z) {
        if (C()) {
            boolean zK = K();
            b6 b8Var = zK ? new b8(bnVar) : new b4(bnVar);
            bp bpVarF = F();
            String str = bpVarF != null ? bpVarF.B : null;
            P(b8Var);
            p90.b9.BF(this.B, null, 0, new e36.cj(zK, this, bnVar, str, z, b8Var), 3);
        }
    }

    public final void R(h0 h0Var, h0 h0Var2) {
        c68.m.H(this.D, new cg(this.H, (Object) Integer.valueOf(this.J), (Object) h0Var, (Enum) h0Var2, 3, (byte) 4));
    }
}
