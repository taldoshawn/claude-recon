package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f0 implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ h9.dq CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;

    public /* synthetic */ f0(h75.j1 j1Var, h75.g7 g7Var, h75.ln lnVar, h75.lp lpVar, g94.w wVar, boolean z, boolean z8, e4.f fVar, d3.j jVar, i9.d dVar) {
        this.CK = j1Var;
        this.CL = g7Var;
        this.CM = lnVar;
        this.CN = lpVar;
        this.CP = wVar;
        this.CG = z;
        this.CH = z8;
        this.JX = fVar;
        this.CJ = jVar;
        this.JZ = dVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        h9.bs bsVar = h9.l.B;
        Object obj3 = this.JZ;
        Object obj4 = this.JX;
        Object obj5 = this.CP;
        Object obj6 = this.CN;
        Object obj7 = this.CM;
        Object obj8 = this.CL;
        Object obj9 = this.CK;
        switch (b) {
            case 0:
                k67.q qVar = (k67.q) obj9;
                e33.b bVar = (e33.b) obj8;
                k47.c0 c0Var = (k47.c0) obj7;
                k47.bb bbVar = (k47.bb) obj6;
                k0 k0Var = (k0) obj5;
                h9.c6 c6Var = (h9.c6) obj4;
                h9.c6 c6Var2 = (h9.c6) obj3;
                ((Integer) obj2).getClass();
                h9.bf bfVar = (h9.bf) ((h9.m) obj);
                bfVar.CD(248987831);
                boolean zL = bfVar.L(qVar) | bfVar.L(bVar);
                Object objBV = bfVar.BV();
                if (zL || objBV == bsVar) {
                    objBV = new e27.c(bVar, qVar, (byte) 7);
                    bfVar.CQ(objBV);
                }
                k47.c4 c4VarW = ft.W(c0Var, bbVar, this.CG, k0Var, c6Var, this.CH, this.CJ, c6Var2, null, (p69.b) objBV, bfVar, 0, 3);
                bfVar.Z(false);
                return c4VarW;
            default:
                h75.j1 j1Var = (h75.j1) obj9;
                h75.g7 g7Var = (h75.g7) obj8;
                h75.ln lnVar = (h75.ln) obj7;
                h75.lp lpVar = (h75.lp) obj6;
                g94.w wVar = (g94.w) obj5;
                e4.f2 f2Var = (e4.f2) obj4;
                i9.d dVar = (i9.d) obj3;
                h9.m mVar = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar2 = (h9.bf) mVar;
                if (!bfVar2.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar2.C4();
                } else if (j1Var != null) {
                    bfVar2.CD(-1228846624);
                    int iZ = h75.bc_.Z(lnVar);
                    boolean z = !this.CG;
                    boolean z8 = this.CH;
                    boolean zM = bfVar2.M(z8) | bfVar2.L(f2Var);
                    Object objBV2 = bfVar2.BV();
                    if (zM || objBV2 == bsVar) {
                        objBV2 = new b7.b1(z8, (Object) f2Var, (byte) 17);
                        bfVar2.CQ(objBV2);
                    }
                    h75.bc_.D(j1Var, g7Var, iZ, lpVar, wVar, z, (p69.g) objBV2, bfVar2, 32768);
                    bfVar2.Z(false);
                } else {
                    bfVar2.CD(-1228490062);
                    h75.bc_.J(g7Var, ((Number) this.CJ.getValue()).floatValue(), null, lpVar != null, i9.k.G(-1668513051, new h75.p(dVar), bfVar2), true, true, h75.bc_.Z(lnVar), false, bfVar2, 1794048, 516);
                    bfVar2.Z(false);
                }
                return p51.b2.B;
        }
    }

    public /* synthetic */ f0(k67.q qVar, e33.b bVar, k47.c0 c0Var, k47.bb bbVar, boolean z, k0 k0Var, h9.c6 c6Var, boolean z8, h9.dq dqVar, h9.c6 c6Var2) {
        this.CK = qVar;
        this.CL = bVar;
        this.CM = c0Var;
        this.CN = bbVar;
        this.CG = z;
        this.CP = k0Var;
        this.JX = c6Var;
        this.CH = z8;
        this.CJ = dqVar;
        this.JZ = c6Var2;
    }
}
