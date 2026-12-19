package f92;

import c61.b94;
import c61.cx4;
import c61.cx6;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes5.dex */
public final class c2 implements f67.d {
    public final cj CF;
    public boolean CH;
    public long CJ;
    public boolean CK;
    public boolean CL;
    public boolean CM;
    public boolean CN;
    public int CP;
    public int JX;
    public boolean JZ;
    public boolean K0;
    public boolean K1;
    public final e98.bn K2;
    public final p93.d1 CG = p93.v.D(Boolean.TRUE);
    public final d54.d1 K3 = g10.b.F(new c0(this, 6));

    public c2(cj cjVar) {
        this.CF = cjVar;
        this.K2 = new e98.bn(cjVar);
    }

    public final void B() {
        if (J() && this.K0) {
            this.K2.Z();
            this.K0 = false;
            R();
        }
    }

    public final Object C(String str, c1 c1Var) {
        p51.j.F(c1Var.CG);
        if (!c1Var.CJ) {
            c1Var.CJ = true;
            Serializable serializableQ = Q(str, false, new c1(this, c1Var, (byte) 4));
            p59.b bVar = p59.b.CF;
            if (serializableQ == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public final boolean D() {
        Boolean bool;
        try {
            bool = (Boolean) this.CF.H.Z.invoke();
        } catch (Exception e) {
            m.F(e, "flag");
            bool = null;
        }
        return !p70.q.H(bool, Boolean.FALSE);
    }

    public final boolean F() {
        return this.JZ && this.CP == 0 && D();
    }

    @Override // f67.d
    public final Object G(String str, p58.f fVar) {
        return C(str, new c1(this, fVar, (byte) 0));
    }

    @Override // f67.d
    public final p93.p H() {
        return this.K3;
    }

    public final boolean J() {
        return ((Boolean) this.CG.getValue()).booleanValue();
    }

    @Override // f67.d
    public final Object K(String str, e89.bl blVar) {
        return P(str, new c1(this, blVar, (byte) 3));
    }

    public final boolean L() {
        return J() && !F();
    }

    public final void M(c1 c1Var) {
        Object obj = c1Var.CG;
        boolean z = c1Var.CJ;
        cj cjVar = this.CF;
        try {
            if (z) {
                p51.j.F(obj);
                throw new KotlinNothingValueException();
            }
            p51.j.F(obj);
            cjVar.L(new c0(this, (byte) 3));
            c1Var.CJ = true;
            p90.b9.N(c1Var);
        } catch (Throwable th) {
            cjVar.L(new c0(this, (byte) 4));
            throw th;
        }
    }

    public final void N(c1 c1Var) {
        Object obj = c1Var.CG;
        boolean z = c1Var.CJ;
        cj cjVar = this.CF;
        try {
            if (z) {
                p51.j.F(obj);
                throw new KotlinNothingValueException();
            }
            p51.j.F(obj);
            cjVar.L(new c0(this, (byte) 1));
            c1Var.CJ = true;
            p90.b9.N(c1Var);
        } catch (Throwable th) {
            cjVar.L(new c0(this, (byte) 2));
            throw th;
        }
    }

    public final Object P(String str, c1 c1Var) {
        Object objQ = c1Var.CG;
        p51.j.F(objQ);
        if (!c1Var.CJ) {
            c1Var.CJ = true;
            objQ = Q(str, true, new c1(this, c1Var, (byte) 4));
            Object obj = p59.b.CF;
            if (objQ == obj) {
                return obj;
            }
        }
        cx6 cx6Var = (cx6) objQ;
        if (cx6Var == null) {
            return g12.m.CH;
        }
        int i = cx6Var.CJ;
        if (i <= 0) {
            return g12.p.CH;
        }
        p80.h hVar = p80.j.CG;
        return new g12.n(p80.l.W(i, p80.m.SECONDS));
    }

    public final Serializable Q(String str, boolean z, c1 c1Var) {
        Object objBX = c1Var.CG;
        boolean z8 = c1Var.CJ;
        cj cjVar = this.CF;
        try {
            if (z8) {
                p51.j.F(objBX);
            } else {
                p51.j.F(objBX);
                cjVar.L(new e77.bh((Object) this, z, (byte) 29));
                cx4 cx4Var = new cx4(k26.h.B3(cjVar.D), str, !z, (b94) null, 56);
                i27.n nVar = i27.n.CH;
                f52.b0 b0Var = new f52.b0((Object) this, (Object) cx4Var, (byte) 24);
                c1Var.CJ = true;
                objBX = p90.b9.BX(nVar, b0Var, c1Var);
                p59.b bVar = p59.b.CF;
                if (objBX == bVar) {
                    return bVar;
                }
            }
            i28.g gVar = (i28.g) objBX;
            byte b = -1;
            if (gVar != null) {
                b = 0;
                if (!(gVar instanceof i28.f)) {
                    b = -2;
                    if (gVar instanceof i28.d) {
                        b = 1;
                    }
                }
            }
            if (b == -1) {
                throw new NoWhenBranchMatchedException();
            }
            if (b != 0) {
                throw ((i28.d) gVar).B;
            }
            Object obj = ((i28.f) gVar).B;
            this.CN = false;
            return (cx6) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            if (!this.CN) {
                f60.b1.C(cjVar.J(), "hub viewer report failed", g04.b.BH("error", e14));
            }
            this.CN = true;
            return null;
        }
    }

    public final void R() {
        if (J() && F()) {
            this.K2.BK(p80.j.P(g12.v.L), new c0(this, (byte) 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00e2  */
    public final void S() {
        long j;
        cj cjVar = this.CF;
        f3 f3Var = cjVar.B8;
        ct ctVar = cjVar.B2;
        boolean z = false;
        if (!J() && (this.K1 || (ctVar.T() && !((Boolean) cjVar.H.S.invoke()).booleanValue()))) {
            z = true;
        }
        this.K1 = z;
        if (this.CL || z) {
            j = 0;
        } else {
            if (!ctVar.T() && (!this.CK || !J() || (this.K0 && (this.CJ == 0 || D())))) {
                gf gfVarJ = cjVar.J();
                boolean z8 = false;
                if ((q33.k.BB(q33.k.B6(gfVarJ)) || gfVarJ.J().D()) && (J() || cjVar.N.L3 == 1 || (f3Var.B5() && !this.K0))) {
                    z8 = true;
                }
                if (!gfVarJ.B() && this.JX <= 0 && ((!((Boolean) gfVarJ.BS.getValue()).booleanValue() || (this.CJ != 0 && J())) && (((this.CJ == 0 && (!this.CK || !this.CH)) || !f3Var.BC()) && ((gfVarJ.D().isEmpty() || (this.CJ == 0 && cjVar.G.B)) && (this.CJ == 0 || !z8))))) {
                    j = 0;
                }
            }
            j = 3;
            if (this.CM) {
                j = 2;
            }
        }
        long j30 = this.CJ;
        if (j == j30) {
            return;
        }
        if (j30 == 0) {
            if (f3Var.L2 != 1) {
                if (f3Var.BC()) {
                    f3Var.L2 = 1;
                    gf gfVar = (gf) f3Var.CG;
                    f60.fc fcVarDD = gfVar.B.DD();
                    if (fcVarDD == null) {
                        fcVarDD = null;
                    } else if (fcVarDD.F == null) {
                        fcVarDD = f60.fc.B(fcVarDD, ((p80.x) ((b64.q) ((cj) f3Var.CF).G.H).CJ).B(), null, null, 14);
                    }
                    gfVar.C6(fcVarDD);
                }
                f3Var.BG();
            }
            B();
        }
        this.CJ = j;
        this.CH = false;
        this.CK = true;
        cjVar.M(new s(j, 6, m.B));
    }
}
