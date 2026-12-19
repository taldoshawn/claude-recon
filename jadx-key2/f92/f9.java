package f92;

import f88.hp;
import java.util.HashSet;

/* JADX INFO: loaded from: classes5.dex */
public final class f9 {
    public final cj B;
    public String B0;
    public boolean B1;
    public boolean B2;
    public boolean B3;
    public final gf C;
    public f6 D;
    public final e98.bn F;
    public boolean G;
    public boolean H;
    public boolean J;
    public boolean K;
    public l79.k L;
    public boolean M;
    public boolean P;
    public dl Q;
    public hp S;
    public f60.g8 T;
    public boolean V;
    public String W;
    public l79.k X;
    public f60.g8 Z;
    public final l79.k N = new l79.k((Object) null, (Object) null, false, (byte) 13);
    public final HashSet R = new HashSet();

    public f9(cj cjVar) {
        this.B = cjVar;
        this.C = cjVar.J();
        this.F = new e98.bn(cjVar);
        f60.g8 g8Var = f60.g8.CF;
        this.T = g8Var;
        this.Z = g8Var;
    }

    public final void B(f6 f6Var) {
        H(f6Var);
        this.G = false;
        this.F.BK(30000L, new f67.v(this, (byte) 26));
    }

    public final d51.bl C() {
        return this.B.B8.CP;
    }

    public final boolean D() {
        cj cjVar = this.B;
        int i = cjVar.B8.L2;
        if (i == 4 || i == 5) {
            return true;
        }
        Object objInvoke = cjVar.H.B.invoke();
        g36.k kVar = objInvoke instanceof g36.k ? (g36.k) objInvoke : null;
        return (kVar != null ? kVar.CF : null) == g36.v.CF;
    }

    public final void F(Integer num, String str, boolean z) {
        gf gfVar = this.C;
        h9.cj cjVar = gfVar.C9;
        g04.f fVar = gfVar.B;
        cj cjVar2 = this.B;
        f3 f3Var = cjVar2.B8;
        if (this.D == f6.CH && z && !f3Var.BB()) {
            H(f6.CJ);
            this.V = false;
            cjVar2.M(new s(3L, 120, m.B));
            J();
        } else if (fVar.D() == f60.g8.CG || (z && this.B3)) {
            l79.k kVar = new l79.k(num, str, z, (byte) 13);
            this.M = false;
            if (!f3Var.B6() || this.L == this.N) {
                this.X = kVar;
            } else {
                G(kVar);
            }
            J();
        }
        if (fVar.D() != f60.g8.CH) {
            f60.g6 g6Var = (f60.g6) cjVar.getValue();
            cjVar.setValue(f60.g6.B(g6Var, null, g6Var.C + 1, 13));
        }
    }

    public final void G(l79.k kVar) {
        l79.k kVar2 = this.N;
        if (kVar != kVar2 && C().N) {
            this.X = kVar;
            G(kVar2);
            return;
        }
        String str = (String) kVar.CJ;
        this.W = str;
        this.L = kVar;
        Integer num = (Integer) kVar.CH;
        if (str == null) {
            str = null;
        }
        bm bmVar = new bm();
        bmVar.M(num == null ? 0 : 1);
        if (num != null) {
            bmVar.D(num.intValue());
        }
        bmVar.G(str);
        f88.g6.H(11, 0L, bmVar.L(), this.B);
        if (this.T == f60.g8.CH || C().G) {
            return;
        }
        this.L = null;
    }

    public final void H(f6 f6Var) {
        if (f6Var != this.D) {
            f60.b1.C(this.C, "hub paging view", g04.b.BC("is", f6Var != null ? g04.b.B1(f6Var) : new g59.m("good")));
        }
        this.D = f6Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    public final void J() {
        boolean z;
        boolean z8;
        l79.k kVar;
        gf gfVar = this.C;
        g04.f fVar = gfVar.B;
        h9.cj cjVar = gfVar.C9;
        cj cjVar2 = this.B;
        f3 f3Var = cjVar2.B8;
        boolean zB6 = f3Var.B6();
        g7 g7Var = f3Var.CJ;
        l79.k kVar2 = this.N;
        f60.g8 g8VarD = f60.g8.CJ;
        f60.g8 g8Var = f60.g8.CG;
        boolean z10 = true;
        if (zB6) {
            if (this.L == kVar2) {
                K();
            }
            if (this.L != kVar2) {
                l79.k kVar3 = this.X;
                this.X = null;
                if (kVar3 != null) {
                    if (!kVar3.CG || this.T != g8Var) {
                        kVar3 = null;
                    }
                    if (kVar3 != null) {
                        G(kVar3);
                    }
                }
            }
            K();
        } else if (this.Z == g8Var && !this.B3 && g7Var.L == null) {
            if (!f3Var.BB()) {
                z = f3Var.B3();
            }
            byte b = 5;
            if (this.B1) {
                if (this.X != null) {
                    if (!z) {
                        z8 = D();
                    }
                    String str = this.B0;
                    if (str != null) {
                        this.B3 = true;
                        p90.b9.BF(cjVar2.P, null, 0, new f36.g9(this, str, z8, b), 3);
                    }
                }
            } else if (z) {
                this.Z = g8VarD;
            } else if (D()) {
                if (this.B2) {
                    String str2 = this.B0;
                    if (str2 != null) {
                        this.B3 = true;
                        p90.b9.BF(cjVar2.P, null, 0, new f36.g9(this, str2, z10, b), 3);
                    }
                } else {
                    this.Z = g8VarD;
                }
            }
        }
        f6 f6Var = this.D;
        f6 f6Var2 = f6.CH;
        f60.g8 g8Var2 = f60.g8.CH;
        if (f6Var != f6Var2) {
            if (f6Var == null && this.L == kVar2 && this.X == null) {
                g8VarD = g8Var;
            } else if (f6Var != null || this.L != null) {
                g8VarD = g8Var2;
            } else if (f3Var.B6() && C().G) {
                g8VarD = fVar.D();
                if (g8VarD == g8Var2) {
                    g8VarD = null;
                }
                if (g8VarD == null) {
                    g8VarD = g8Var;
                }
            } else if (f3Var.B6()) {
                f60.g8 g8Var3 = this.T;
                if (g8Var3 != f60.g8.CF || !this.J) {
                    g8VarD = g8Var3;
                }
            } else if ((g7Var.L == null || g7Var.H) && (g8VarD = this.Z) == g8Var && (this.B3 || ((kVar = this.X) != null && kVar.CG))) {
                g8VarD = g8Var2;
            }
        }
        if (fVar.D() == g8Var2 && g8VarD != g8Var2) {
            int i = ((f60.g6) cjVar.getValue()).C + 1;
            boolean z11 = this.V;
            String str3 = this.W;
            String str4 = null;
            if (str3 != null) {
                k32.d5 d5Var = new k32.d5(str3);
                String str5 = d5Var.B;
                if (!this.P || d98.fq.B4(gfVar.BL().B, str5)) {
                    d5Var = null;
                }
                if (d5Var != null) {
                    str4 = d5Var.B;
                }
            }
            cjVar.setValue(new f60.g6(null, i, z11, str4, 1));
        } else if (g8VarD == g8Var2) {
            cjVar.setValue(new f60.g6(null, ((f60.g6) cjVar.getValue()).C, false, null, 13));
        }
        fVar.P(g8VarD);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    public final void K() {
        f6 f6Var;
        boolean z;
        cj cjVar = this.B;
        f3 f3Var = cjVar.B8;
        boolean zL = f3Var.CH.L();
        hp hpVar = this.S;
        f60.g8 g8Var = f60.g8.CH;
        if (hpVar != null) {
            if (this.T == g8Var) {
                hpVar = null;
            }
            if (hpVar != null) {
                this.R.remove(hpVar);
                this.S = null;
                this.L = null;
            }
        }
        l79.k kVar = this.L;
        l79.k kVar2 = this.N;
        if (kVar == kVar2) {
            kVar = null;
        }
        boolean zBB = f3Var.BB();
        f6 f6Var2 = f6.CH;
        f60.g8 g8Var2 = f60.g8.CG;
        if (zBB) {
            if (this.D != null) {
                H(f6Var2);
            }
            boolean z8 = true;
            if (!this.V && kVar == null) {
                z8 = false;
            }
            this.V = z8;
            this.L = null;
        } else if (this.T != g8Var) {
            if (C().G || !((f6Var = this.D) == null || this.T == g8Var2 || !this.J || f6Var == f6.CJ)) {
                f6 f6Var3 = this.D;
                f6 f6Var4 = f6.CF;
                f6 f6Var5 = f6.CG;
                if (f6Var3 == f6Var4 && zL && (this.G || this.H)) {
                    cjVar.M(new s(7L, 120, m.B));
                    B(f6Var5);
                } else if (f6Var3 == f6Var5 && zL && this.G && this.H) {
                    B(f6Var5);
                } else if (f6Var3 == f6Var5 && zL && this.G) {
                    H(f6Var2);
                    this.L = null;
                }
            } else {
                if (this.T != g8Var2 || this.M) {
                    z = false;
                } else {
                    z = true;
                    if (f6Var != null && !this.K) {
                        z = false;
                    }
                }
                H(null);
                this.L = null;
                this.F.Z();
                if (kVar != null) {
                    this.V = this.J;
                }
                if (kVar != null && z) {
                    this.M = ((b19.f) cjVar.T.CJ.CG) == null;
                    G(kVar);
                }
            }
        }
        if (C().N && this.T == g8Var2 && this.L == null && !f3Var.BB()) {
            G(kVar2);
        }
        this.K = false;
        if (zL) {
            this.H = false;
        }
    }
}
