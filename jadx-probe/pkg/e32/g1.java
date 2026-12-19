package e32;

/* JADX INFO: loaded from: classes.dex */
public final class g1 implements g3.n {
    public final /* synthetic */ String B;
    public final /* synthetic */ p69.g B0;
    public final /* synthetic */ String C;
    public final /* synthetic */ int D;
    public final /* synthetic */ String F;
    public final /* synthetic */ String G;
    public final /* synthetic */ h0.kl H;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ String K;
    public final /* synthetic */ h9.dq L;
    public final /* synthetic */ d5.dl M;
    public final /* synthetic */ byte N;
    public final /* synthetic */ p69.j P;
    public final /* synthetic */ k47.c8 Q;
    public final /* synthetic */ p69.b R;
    public final /* synthetic */ h9.c6 S;
    public final /* synthetic */ j6.w T;
    public final /* synthetic */ j6.w V;
    public final /* synthetic */ j6.w W;
    public final /* synthetic */ j6.w X;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: Multi-variable type inference failed */
    public g1(String str, String str2, int i, String str3, String str4, h0.kl klVar, boolean z, String str5, h9.dq dqVar, d5.dl dlVar, int i24, p69.j jVar, k47.c8 c8Var, p69.b bVar, h9.c6 c6Var, j6.w wVar, j6.w wVar2, j6.w wVar3, j6.w wVar4, boolean z8, p69.g gVar) {
        this.B = str;
        this.C = str2;
        this.D = i;
        this.F = str3;
        this.G = str4;
        this.H = klVar;
        this.J = z;
        this.K = str5;
        this.L = dqVar;
        this.M = dlVar;
        this.N = i24;
        this.P = jVar;
        this.Q = c8Var;
        this.R = bVar;
        this.S = c6Var;
        this.T = wVar;
        this.V = wVar2;
        this.W = wVar3;
        this.X = wVar4;
        this.Z = z8;
        this.B0 = gVar;
    }

    @Override // g3.n
    public final void B(p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-65745714);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(jVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(this) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            String str = this.B;
            h9.dq dqVar = this.L;
            boolean z = false;
            if (str != null && ((Boolean) dqVar.getValue()).booleanValue()) {
                z = true;
            }
            boolean zBooleanValue = ((Boolean) dqVar.getValue()).booleanValue();
            final h0.kl klVar = this.H;
            if (!zBooleanValue || z) {
                bfVar.CD(-124638572);
                bfVar.Z(false);
            } else {
                bfVar.CD(-125281202);
                String str2 = this.C;
                int i39 = this.D;
                String strBK = k67.bc_.BK(str2, i39);
                String str3 = this.F;
                String strBK2 = str3 != null ? k67.bc_.BK(str3, i39) : null;
                String str4 = this.G;
                String strBK3 = str4 != null ? k67.bc_.BK(str4, i39) : null;
                n4.bs bsVarB = n4.bs.B((n4.bs) bfVar.Q(h0.kt.B), klVar.B7, 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214);
                bfVar.CD(498957154);
                e84.t tVar = (e84.t) bfVar.Q(e84.z.B);
                j6.w wVarS = j6.s.CF;
                if (tVar != null) {
                    boolean zL = bfVar.L(tVar);
                    Object objBV = bfVar.BV();
                    if (zL || objBV == h9.l.B) {
                        objBV = new e54.z(tVar, (byte) 1);
                        bfVar.CQ(objBV);
                    }
                    wVarS = k3.k.S(wVarS, (p69.g) objBV);
                }
                bfVar.Z(false);
                k26.b0.M(strBK, bsVarB, wVarS, strBK2, strBK3, this.D, this.J, bfVar, 0, 0);
                bfVar.Z(false);
            }
            final i9.d dVar = (i9.d) jVar;
            final d5.dl dlVar = this.M;
            final byte b = this.N;
            final p69.j jVar2 = this.P;
            final k47.c8 c8Var = this.Q;
            final p69.b bVar = this.R;
            final String str5 = this.B;
            final h9.c6 c6Var = this.S;
            final j6.w wVar = this.T;
            final j6.w wVar2 = this.V;
            final j6.w wVar3 = this.W;
            final j6.w wVar4 = this.X;
            final boolean z8 = this.Z;
            final p69.g gVar = this.B0;
            final boolean z10 = z;
            i3.b.F(this.K, i9.k.G(-1466465900, new p69.j() { // from class: e32.fz
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    i9.d dVarG;
                    h9.m mVar2 = (h9.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                        Object objBV2 = bfVar2.BV();
                        h9.bs bsVar = h9.l.B;
                        h9.c6 c6Var2 = c6Var;
                        if (objBV2 == bsVar) {
                            objBV2 = new dn(c6Var2, (byte) 4);
                            bfVar2.CQ(objBV2);
                        }
                        j6.w wVar5 = wVar;
                        j6.w wVar6 = wVar2;
                        j6.w wVar7 = wVar3;
                        j6.w wVar8 = wVar4;
                        boolean z11 = z8;
                        h0.kl klVar2 = klVar;
                        k26.h.B((p69.b) objBV2, dlVar, b, jVar2, i9.k.G(2074289185, new cv(wVar5, wVar6, wVar7, wVar8, z11, klVar2, c6Var2, dVar), bfVar2), bfVar2, 24582);
                        String str6 = str5;
                        if (str6 == null) {
                            bfVar2.CD(922593311);
                            bfVar2.Z(false);
                            dVarG = null;
                        } else {
                            bfVar2.CD(922593312);
                            dVarG = i9.k.G(-382548192, new d37.bn(str6, klVar2, gVar, (byte) 26), bfVar2);
                            bfVar2.Z(false);
                        }
                        k47.c7.B(c8Var, z10, bVar, dVarG, bfVar2, 0);
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g0(this, (i9.d) jVar, i, (byte) 0);
        }
    }
}
