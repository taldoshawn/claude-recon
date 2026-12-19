package f4;

import d98.fq;

/* JADX INFO: loaded from: classes.dex */
public final class d5 extends j6.v implements m3.j, m3.b1 {
    public n4.bs K3;
    public int K4;
    public int K5;
    public boolean K6;
    public boolean K7;
    public g4.bc_ K8;
    public boolean K9;
    public int KB;
    public int KC;
    public int KD;
    public n4.bs KF;
    public n8.bf KG;
    public Object KH;

    @Override // m3.k
    public final void BJ() {
        this.KF = n4.bg.N(this.K3, m3.d.W(this).KJ);
        this.K9 = true;
        m3.d.W(this).BR();
    }

    @Override // m3.b1
    public final m1.c8 BR(m1.cc ccVar, m1.c6 c6Var, long j) {
        long jC;
        n8.bf bfVar = this.KG;
        if (bfVar == null) {
            throw fq.Q("Font resolution state is not set.");
        }
        FP(bfVar.getValue());
        if (this.K6) {
            float fB = this.K8.B();
            int iBX = ccVar.BX(fB);
            int iM = this.K7 ? Integer.MAX_VALUE : o6.b.M(j);
            int i = this.KB;
            if (i > iM) {
                i = iM;
            }
            int i24 = iBX;
            if (o6.h.F(fB, 0.0f)) {
                i24 = this.KC;
            }
            if (o6.h.F(fB, 0.0f)) {
                iBX = this.KD;
            }
            jC = o6.c.B(i, iM, i24, iBX);
        } else {
            jC = o6.c.C(this.KB, 0, p76.v.K(this.KC, o6.b.N(j), o6.b.L(j)), p76.v.K(this.KD, o6.b.N(j), o6.b.L(j)), 2);
        }
        m1.d2 d2VarBM = c6Var.BM(o6.c.G(j, jC));
        return ccVar.C7(d2VarBM.CF, d2VarBM.CG, p52.bb.CF, new d98.ck(d2VarBM, (byte) 13));
    }

    @Override // j6.v
    public final boolean F6() {
        return false;
    }

    @Override // m3.b1
    public final int F7(m1.b9 b9Var, m1.c6 c6Var, int i) {
        n8.bf bfVar = this.KG;
        if (bfVar == null) {
            throw fq.Q("Font resolution state is not set.");
        }
        FP(bfVar.getValue());
        int i24 = this.KC;
        int i39 = this.KD;
        if (i24 == i39) {
            return i39;
        }
        int iC = c6Var.C(i);
        int i100 = this.KC;
        int i101 = this.KD;
        if (iC < i100) {
            iC = i100;
        }
        return iC > i101 ? i101 : iC;
    }

    @Override // j6.v
    public final void FB() {
        n8.n nVar = (n8.n) m3.d.F(this, m4.cm.K);
        n4.bs bsVarN = n4.bg.N(this.K3, m3.d.W(this).KJ);
        this.KF = bsVarN;
        FQ(nVar, bsVarN);
        this.K9 = true;
    }

    @Override // j6.v
    public final void FC() {
        this.KF = null;
        this.KG = null;
        this.KH = null;
        this.K9 = false;
    }

    @Override // m3.b1
    public final int FF(m1.b9 b9Var, m1.c6 c6Var, int i) {
        n8.bf bfVar = this.KG;
        if (bfVar == null) {
            throw fq.Q("Font resolution state is not set.");
        }
        FP(bfVar.getValue());
        int i24 = this.KC;
        if (i24 == this.KD) {
            return i24;
        }
        int iB3 = c6Var.B3(i);
        int i39 = this.KC;
        int i100 = this.KD;
        if (iB3 < i39) {
            iB3 = i39;
        }
        return iB3 > i100 ? i100 : iB3;
    }

    public final void FP(Object obj) {
        int i;
        if (!p70.q.H(obj, this.KH)) {
            this.KH = obj;
            this.K9 = true;
        }
        if (this.K9) {
            int i24 = 3;
            if (this.K4 == 1 && ((i = this.K5) == 1 || i == Integer.MAX_VALUE)) {
                i24 = 1;
            }
            n4.bs bsVar = this.KF;
            if (bsVar == null) {
                throw fq.Q("Resolved style is not set.");
            }
            n4.b bVarC = cv.C(n4.bs.B(bsVar, 0L, 0L, null, null, null, null, 0L, null, null, 0, 1, 0L, null, null, null, 0, 0, 16711679), m3.d.W(this).KH, (n8.n) m3.d.F(this, m4.cm.K), (o1.c) m3.d.F(this, m4.cm.P), i24, i24 > 1);
            if (i24 == 1) {
                int iS = c8.S(bVarC.H);
                this.KC = iS;
                if (this.K5 != 1) {
                    iS = Integer.MAX_VALUE;
                }
                this.KD = iS;
            } else {
                float fG = bVarC.G(0);
                float fG2 = bVarC.G(1);
                float fG3 = bVarC.G(2);
                this.KC = c8.T(fG, fG2, fG3, this.K4);
                this.KD = c8.T(fG, fG2, fG3, this.K5);
            }
            this.KB = c8.S(bVarC.B.JZ.D());
            this.K9 = false;
        }
    }

    public final void FQ(n8.n nVar, n4.bs bsVar) {
        n4.bh bhVar = bsVar.B;
        n8.p pVar = bhVar.J;
        n8.b2 b2Var = bhVar.F;
        if (b2Var == null) {
            b2Var = n8.b2.CL;
        }
        n8.v vVar = bhVar.G;
        int i = vVar != null ? vVar.B : 0;
        n8.w wVar = bhVar.H;
        this.KG = ((n8.q) nVar).D(pVar, b2Var, i, wVar != null ? wVar.B : 65535);
    }

    @Override // m3.k, m3.cd
    public final void G() {
        this.K9 = true;
        m3.d.W(this).BR();
    }
}
