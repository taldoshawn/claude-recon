package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p9 implements p69.k {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ p51.d CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ p9(p69.b bVar, m3.cf cfVar, pf pfVar, boolean z) {
        this.CH = bVar;
        this.CJ = cfVar;
        this.CK = pfVar;
        this.CG = z;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p52.bb bbVar = p52.bb.CF;
        Object obj4 = this.CK;
        Object obj5 = this.CJ;
        p51.d dVar = this.CH;
        switch (b) {
            case 0:
                m3.cf cfVar = (m3.cf) obj5;
                pf pfVar = (pf) obj4;
                m1.cc ccVar = (m1.cc) obj;
                m1.d2 d2VarBM = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                int i = d2VarBM.CG;
                int iIntValue = ((Number) ((p69.b) dVar).invoke()).intValue();
                if (i > iIntValue) {
                    i = iIntValue;
                }
                if (i < 0) {
                    i = 0;
                }
                if (!ccVar.BP() || cfVar.B == null) {
                    Integer num = (Integer) cfVar.B;
                    int iIntValue2 = i;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    }
                    j4.l lVarB = j4.k.B();
                    p69.g gVarG = lVarB != null ? lVarB.G() : null;
                    j4.l lVarC = j4.k.C(lVarB);
                    if (this.CG) {
                        try {
                            h9.cf cfVar2 = pfVar.B;
                            h9.cf cfVar3 = pfVar.D;
                            if (i < cfVar2.N() && i == iIntValue2 && iIntValue2 != pfVar.C.N()) {
                                cfVar3.P((pfVar.B.N() - i) + cfVar3.N());
                            }
                        } catch (Throwable th) {
                            j4.k.F(lVarB, lVarC, gVarG);
                            throw th;
                        }
                    }
                    j4.k.F(lVarB, lVarC, gVarG);
                    pfVar.B.P(i);
                    pfVar.C.P(iIntValue2);
                    break;
                }
                if (ccVar.BP()) {
                    cfVar.B = Integer.valueOf(i);
                }
                return ccVar.C7(d2VarBM.CF, d2VarBM.CG, bbVar, new d98.ck(d2VarBM, (byte) 8));
            default:
                final k61.cc ccVar2 = (k61.cc) obj5;
                final h9.c5 c5Var = (h9.c5) obj4;
                m1.cc ccVar3 = (m1.cc) obj;
                final m1.d2 d2VarBM2 = ((m1.c6) obj2).BM(o6.c.C(0, o6.b.M(((o6.b) obj3).B), 0, 0, 13));
                final float fC4 = m90.jk.C4(1.0f, 0.86f, ((Number) ((p69.g) dVar).invoke(ccVar3)).floatValue());
                int i24 = d2VarBM2.CF;
                int iD = p72.c.D(d2VarBM2.CG * fC4);
                final boolean z = this.CG;
                return ccVar3.C7(i24, iD, bbVar, new p69.g() { // from class: h75.ld
                    @Override // p69.g
                    public final Object invoke(Object obj6) {
                        final float f = fC4;
                        final k61.cc ccVar4 = ccVar2;
                        final boolean z8 = z;
                        final h9.c5 c5Var2 = c5Var;
                        m1.d1.B5((m1.d1) obj6, d2VarBM2, 0, 0, new p69.g() { // from class: h75.lf
                            @Override // p69.g
                            public final Object invoke(Object obj7) {
                                k3.bx bxVar = (k3.bx) obj7;
                                float f22 = f;
                                bxVar.X(f22);
                                bxVar.Z(f22);
                                if (!ccVar4.BD()) {
                                    bxVar.D(p76.v.J(1.0f - (c5Var2.C() / (bxVar.K7.B() * lj.D)), 0.01f, 1.0f));
                                }
                                bxVar.B5(k3.k.J(z8 ? 1.0f : 0.0f, 0.0f));
                                return p51.b2.B;
                            }
                        }, 4);
                        return p51.b2.B;
                    }
                });
        }
    }

    public /* synthetic */ p9(p69.g gVar, k61.h hVar, boolean z, h9.c5 c5Var) {
        this.CH = gVar;
        this.CJ = hVar;
        this.CG = z;
        this.CK = c5Var;
    }
}
