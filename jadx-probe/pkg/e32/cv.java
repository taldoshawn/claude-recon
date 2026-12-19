package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cv implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ j6.w CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    public /* synthetic */ cv(j6.w wVar, j6.w wVar2, j6.w wVar3, j6.w wVar4, boolean z, h0.kl klVar, h9.c6 c6Var, i9.d dVar) {
        this.CG = wVar;
        this.CJ = wVar2;
        this.CK = wVar3;
        this.CL = wVar4;
        this.CH = z;
        this.CM = klVar;
        this.CN = c6Var;
        this.CP = dVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CP;
        Object obj4 = this.CN;
        Object obj5 = this.CM;
        Object obj6 = this.CL;
        Object obj7 = this.CK;
        Object obj8 = this.CJ;
        j6.w wVar = this.CG;
        switch (b) {
            case 0:
                p69.j jVar = (p69.j) obj8;
                p69.k kVar = (p69.k) obj7;
                String str = (String) obj6;
                p69.b bVar = (p69.b) obj5;
                l8 l8Var = (l8) obj3;
                p69.b bVar2 = (p69.b) obj4;
                h9.m mVar = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (!bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar.C4();
                } else {
                    g51.h.B(bfVar, wVar, e4.z.D(j6.c.CF, false));
                    if (jVar != null) {
                        d2.fn.R(bfVar, -1696078658, 0, jVar, bfVar);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-1695982279);
                        i9.d dVarG = i9.k.G(-502426323, new e19.q(str, bVar, l8Var, this.CH, bVar2, (byte) 3), bfVar);
                        if (kVar != null) {
                            bfVar.CD(-1301607231);
                            kVar.invoke(dVarG, bfVar, 6);
                        } else {
                            bfVar.CD(-1301606159);
                            dVarG.invoke(bfVar, 6);
                        }
                        bfVar.Z(false);
                        bfVar.Z(false);
                    }
                    bfVar.Z(true);
                }
                break;
            default:
                j6.w wVar2 = (j6.w) obj8;
                j6.w wVar3 = (j6.w) obj7;
                j6.w wVar4 = (j6.w) obj6;
                h0.kl klVar = (h0.kl) obj5;
                h9.c6 c6Var = (h9.c6) obj4;
                i9.d dVar = (i9.d) obj3;
                h9.m mVar2 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar2 = (h9.bf) mVar2;
                if (!bfVar2.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    bfVar2.C4();
                } else {
                    j6.w wVarTS = wVar.TS(wVar2).TS(wVar3).TS(wVar4);
                    j6.w wVarG = j6.s.CF;
                    byte b44 = 1;
                    if (this.CH) {
                        bfVar2.CD(527087038);
                        long j = klVar.L;
                        Object objBV = bfVar2.BV();
                        if (objBV == h9.l.B) {
                            objBV = new dn(c6Var, (byte) 5);
                            bfVar2.CQ(objBV);
                        }
                        wVarG = k0.l.G(wVarG, new d89.dd((p69.b) objBV, j, b44));
                    } else {
                        bfVar2.CD(527089129);
                    }
                    bfVar2.Z(false);
                    dVar.invoke(bfVar2, d37.b5.L(j6.c.CF, true, bfVar2, wVarTS.TS(wVarG), 0));
                    bfVar2.Z(true);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ cv(j6.w wVar, p69.j jVar, p69.k kVar, String str, p69.b bVar, l8 l8Var, boolean z, p69.b bVar2) {
        this.CG = wVar;
        this.CJ = jVar;
        this.CK = kVar;
        this.CL = str;
        this.CM = bVar;
        this.CP = l8Var;
        this.CH = z;
        this.CN = bVar2;
    }
}
