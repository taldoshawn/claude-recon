package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ld implements p69.k {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;

    public /* synthetic */ ld(d68.fd fdVar, h14.gw gwVar, boolean z, h9.c6 c6Var, boolean z8, r5 r5Var, boolean z10, boolean z11, n6 n6Var) {
        this.CL = fdVar;
        this.CM = gwVar;
        this.CG = z;
        this.CN = c6Var;
        this.CH = z8;
        this.CP = r5Var;
        this.CJ = z10;
        this.CK = z11;
        this.JX = n6Var;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        h9.bf bfVar;
        h9.bf bfVar2;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.JX;
        Object obj5 = this.CP;
        Object obj6 = this.CN;
        Object obj7 = this.CM;
        Object obj8 = this.CL;
        switch (b) {
            case 0:
                d68.fd fdVar = (d68.fd) obj8;
                h14.gw gwVar = (h14.gw) obj7;
                h9.c6 c6Var = (h9.c6) obj6;
                r5 r5Var = (r5) obj5;
                n6 n6Var = (n6) obj4;
                j6.w wVar = (j6.w) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (!g51.d.J6(mVar, g51.d.F(mVar, wVar, iIntValue, iIntValue))) {
                    ((h9.bf) mVar).C4();
                } else {
                    h14.gw gwVar2 = h14.gw.CF;
                    if (fdVar == null || gwVar != gwVar2) {
                        bfVar = (h9.bf) mVar;
                        bfVar.CD(76947633);
                    } else {
                        bfVar = (h9.bf) mVar;
                        bfVar.CD(-690255812);
                        h9.j.L(bfVar, fdVar, (p69.j) g51.r.C(bfVar, bfVar.N(fdVar), new d38.b(fdVar, (byte) 22)));
                    }
                    bfVar.Z(false);
                    h9.b7 b7Var = g90.bg.B;
                    h9.bf bfVar3 = (h9.bf) mVar;
                    bfVar3.CD(-917243380);
                    f3.l lVarF = g90.bh.F(bfVar3);
                    if (!g90.bg.G(bfVar3)) {
                        lVarF = null;
                    }
                    bfVar3.Z(false);
                    h9.j.R((p69.b) g51.r.C(bfVar3, bfVar3.L(lVarF), new kj(lVarF, c6Var, (byte) 7)), bfVar3);
                    h9.b7 b7Var2 = k56.dl.B;
                    Object objQ = bfVar3.Q(b7Var2);
                    if (gwVar == gwVar2) {
                        objQ = null;
                    }
                    h9.j.D(new h9.cs[]{k67.r.B(this.CG, bfVar3, 0), b7Var2.B((k56.dh) objQ), d68.hf.C.B(fdVar)}, i9.k.G(109146705, new lk(gwVar, this.CH, r5Var, wVar, this.CJ, this.CK, n6Var), bfVar3), bfVar3, 48);
                }
                break;
            default:
                h14.h3 h3Var = (h14.h3) obj8;
                e6.b8 b8Var = (e6.b8) obj7;
                k09.m7 m7Var = (k09.m7) obj6;
                b59.bl blVar = (b59.bl) obj5;
                e15.b3 b3Var = (e15.b3) obj4;
                h14.fw fwVar = (h14.fw) obj;
                h9.m mVar2 = (h9.m) obj2;
                if (!d55.fc.V((Integer) obj3, mVar2, fwVar, mVar2)) {
                    ((h9.bf) mVar2).C4();
                } else {
                    boolean z = this.CG;
                    e4.d3 d3VarD = e4.q.D(0.0f, z ? 12.0f : fwVar.D, 0.0f, fwVar.C, 5);
                    j6.w wVarCD = j6.s.CF;
                    j6.w wVarH = e4.dn.H(wVarCD, 1.0f);
                    if (h3Var.J().G) {
                        bfVar2 = (h9.bf) mVar2;
                        bfVar2.CD(-1941342133);
                    } else {
                        bfVar2 = (h9.bf) mVar2;
                        bfVar2.CD(-1941341364);
                        wVarCD = h01.bv.CD(wVarCD, b8Var, 0.0f, bfVar2, 390);
                    }
                    bfVar2.Z(false);
                    j6.w wVarTS = wVarH.TS(wVarCD);
                    h9.bf bfVar4 = (h9.bf) mVar2;
                    boolean zL = bfVar4.L(m7Var) | bfVar4.M(z);
                    boolean z8 = this.CH;
                    boolean zM = zL | bfVar4.M(z8) | bfVar4.N(blVar) | bfVar4.L(b3Var);
                    boolean z10 = this.CJ;
                    boolean zM2 = zM | bfVar4.M(z10);
                    boolean z11 = this.CK;
                    h14.dv.F(wVarTS, b8Var, d3VarD, null, null, 0, 0, (p69.g) g51.r.C(bfVar4, bfVar4.M(z11) | zM2, new e15.t(blVar, b3Var, m7Var, z10, z, z8, z11)), bfVar4, 0, 120);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ ld(boolean z, h14.h3 h3Var, e6.b8 b8Var, k09.m7 m7Var, boolean z8, b59.bl blVar, e15.b3 b3Var, boolean z10, boolean z11) {
        this.CG = z;
        this.CL = h3Var;
        this.CM = b8Var;
        this.CN = m7Var;
        this.CH = z8;
        this.CP = blVar;
        this.JX = b3Var;
        this.CJ = z10;
        this.CK = z11;
    }
}
