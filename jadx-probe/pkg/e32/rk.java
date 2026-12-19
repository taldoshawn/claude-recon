package e32;

/* JADX INFO: loaded from: classes.dex */
public final class rk implements d2.dk {
    public final k3.c1 B;
    public final k3.c1 C;
    public final h9.c6 D;
    public final h9.dq F;
    public final m3.cf G;
    public final h9.c6 H;
    public final k3.l J = k3.p.B();
    public p51.k K;

    public rk(f3.c cVar, f3.l lVar, h9.c6 c6Var, h9.c6 c6Var2, m3.cf cfVar, h9.c6 c6Var3) {
        this.B = cVar;
        this.C = lVar;
        this.D = c6Var;
        this.F = c6Var2;
        this.G = cfVar;
        this.H = c6Var3;
    }

    @Override // d2.dk
    public final k3.l B(d2.dq dqVar, k2.f fVar, o6.r rVar, o6.d dVar) {
        this.D.setValue(fVar);
        h9.dq dqVar2 = this.F;
        if ((dqVar2 != null ? (h9.dq) dqVar2.getValue() : null) != null) {
            this.K = new p51.k(fVar, dVar);
            C();
            return this.J;
        }
        k3.l lVarB = k3.p.B();
        k3.k.L(lVarB, this.B.K3(fVar.L(), rVar, dVar));
        lVarB.V(fVar.M());
        return lVarB;
    }

    public final void C() {
        h9.dq dqVar;
        p51.k kVar = this.K;
        if (kVar != null) {
            k2.f fVar = (k2.f) kVar.CF;
            o6.d dVar = (o6.d) kVar.CG;
            j4.l lVarB = j4.k.B();
            p69.g gVarG = lVarB != null ? lVarB.G() : null;
            j4.l lVarC = j4.k.C(lVarB);
            try {
                h9.dq dqVar2 = this.F;
                Float f = null;
                if (dqVar2 != null && (dqVar = (h9.dq) dqVar2.getValue()) != null) {
                    f = (Float) dqVar.getValue();
                }
                j4.k.F(lVarB, lVarC, gVarG);
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    k3.l lVar = this.J;
                    lVar.R();
                    Integer num = (Integer) this.G.B;
                    k3.l.G(lVar, D(fVar, num != null ? Float.valueOf(num.intValue()) : null, dVar, fFloatValue));
                }
            } catch (Throwable th) {
                j4.k.F(lVarB, lVarC, gVarG);
                throw th;
            }
        }
    }

    public final k2.g D(k2.f fVar, Float f, o6.d dVar, float f22) {
        f3.d dVar2;
        f3.d dVar3;
        if (f != null) {
            float fFloatValue = f.floatValue();
            boolean zBooleanValue = ((Boolean) this.H.getValue()).booleanValue();
            float fBX = fFloatValue - dVar.BX(lv.H);
            if (zBooleanValue) {
                fBX = Math.min(fVar.F, fBX);
            }
            float f59 = fVar.C;
            if (fBX >= f59) {
                f59 = fBX;
            }
            fVar = k2.f.C(fVar, 0.0f, 0.0f, 0.0f, f59, 7);
        }
        long jL = fVar.L();
        k3.c1 c1Var = this.B;
        f3.l lVar = c1Var instanceof f3.l ? (f3.l) c1Var : null;
        float F = 0.0f;
        if (lVar != null && (dVar3 = lVar.CF) != null) {
            F = dVar3.F(jL, dVar);
        }
        long jL2 = fVar.L();
        k3.c1 c1Var2 = this.C;
        f3.l lVar2 = !(c1Var2 instanceof f3.l) ? null : (f3.l) c1Var2;
        float F2 = 0.0f;
        if (lVar2 != null && (dVar2 = lVar2.CF) != null) {
            F2 = dVar2.F(jL2, dVar);
        }
        float f83 = f22 * 3.0f;
        if (f83 > 1.0f) {
            f83 = 1.0f;
        }
        float fC4 = m90.jk.C4(F, F2, f83);
        float fH = k2.h.H(fVar.L()) / 2.0f;
        if (fC4 > fH) {
            fC4 = fH;
        }
        return f93.h.S(fVar, (((long) Float.floatToRawIntBits(fC4)) << 32) | (((long) Float.floatToRawIntBits(fC4)) & 4294967295L));
    }
}
