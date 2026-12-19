package d71;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class nd implements p69.l {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;

    public /* synthetic */ nd(h34.ds dsVar, p69.b bVar, nm nmVar, boolean z, k26.k kVar, k51.dk dkVar, String str, p69.g gVar, d68.bm bmVar, String str2, String str3) {
        this.CH = dsVar;
        this.CJ = bVar;
        this.CK = nmVar;
        this.CG = z;
        this.CL = kVar;
        this.CM = dkVar;
        this.CN = str;
        this.JZ = gVar;
        this.K0 = bmVar;
        this.CP = str2;
        this.JX = str3;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0168  */
    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        k26.j jVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj5 = this.K0;
        Object obj6 = this.JZ;
        Object obj7 = this.JX;
        Object obj8 = this.CP;
        Object obj9 = this.CN;
        boolean z = this.CG;
        Object obj10 = this.CM;
        Object obj11 = this.CL;
        Object obj12 = this.CK;
        Object obj13 = this.CJ;
        Object obj14 = this.CH;
        switch (b) {
            case 0:
                h34.ds dsVar = (h34.ds) obj14;
                p69.b bVar = (p69.b) obj13;
                nm nmVar = (nm) obj12;
                k26.k kVar = (k26.k) obj11;
                k51.dk dkVar = (k51.dk) obj10;
                String str = (String) obj9;
                p69.g gVar = (p69.g) obj6;
                d68.bm bmVar = (d68.bm) obj5;
                String str2 = (String) obj8;
                String str3 = (String) obj7;
                j6.w wVar = (j6.w) obj;
                g92.t tVar = (g92.t) obj2;
                h9.m mVar = (h9.m) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if (!g51.d.JF(mVar, g51.d.H7(mVar, tVar, iIntValue, g51.d.F(mVar, wVar, iIntValue, iIntValue)))) {
                    ((h9.bf) mVar).C4();
                } else {
                    g98.d dVar = dsVar.D;
                    if (!z && !(nmVar instanceof nj)) {
                        bVar = null;
                    }
                    if (!(nmVar instanceof nj) || z) {
                        i = 2;
                    } else {
                        i = 1;
                        if (tVar != null && tVar.LW()) {
                            i = 2;
                        }
                    }
                    boolean z8 = !z;
                    j93.t tVarG = null;
                    if (kVar != null && (jVar = kVar.D) != null) {
                        tVarG = nf.G(jVar);
                    }
                    int i24 = kVar != null ? 1 : Integer.MAX_VALUE;
                    j6.w wVarC = g92.b2.C(wVar.TS(nf.C(dkVar, mVar)), tVar, true, 0.0f, mVar, 4);
                    h9.bf bfVar = (h9.bf) mVar;
                    g95.d.B(str2, str3, dVar, bVar, wVarC, null, null, null, null, i, null, null, tVarG, i24, null, null, null, null, null, null, false, b4.CF, null, null, (p69.b) g51.r.C(bfVar, bfVar.L(str != null ? new k32.c2(str) : null) | bfVar.L(gVar), new g5(str, gVar, (byte) 2)), z8, d75.f.F(str, bmVar, bfVar, 0), true, bfVar, 0, 0, 12582912, 14667232);
                }
                break;
            default:
                j6.w wVar2 = (j6.w) obj14;
                k59.b6 b6Var = (k59.b6) obj13;
                k59.fq fqVar = (k59.fq) obj12;
                List list = (List) obj11;
                k41.n nVar = (k41.n) obj10;
                i9.d dVar2 = (i9.d) obj9;
                p69.m mVar2 = (p69.m) obj8;
                d3.bf bfVar2 = (d3.bf) obj7;
                k59.bm bmVar2 = (k59.bm) obj6;
                k58.b3 b3Var = (k58.b3) obj5;
                k59.jv jvVar = (k59.jv) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                h9.m mVar3 = (h9.m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                int iW = g51.d.W(mVar3, zBooleanValue, iIntValue2, g51.d.H4(mVar3, jvVar, iIntValue2, iIntValue2));
                if (!g51.d.JF(mVar3, iW)) {
                    ((h9.bf) mVar3).C4();
                } else {
                    k59.gs gsVar = jvVar.K;
                    int size = jvVar.C.size();
                    j6.w wVar3 = j6.s.CF;
                    if (size > 1 || gsVar != null) {
                        h9.bf bfVar3 = (h9.bf) mVar3;
                        bfVar3.CD(1614460534);
                        j6.w wVarF = e4.dn.F(wVar2, 1.0f);
                        if (gsVar != null) {
                            wVar3 = k59.d0.C;
                        }
                        g51.h.B(bfVar3, wVarF.TS(wVar3), e4.z.D(j6.c.CF, false));
                        h9.b7 b7Var = k58.x.H;
                        if (!z) {
                            nVar = null;
                        }
                        h9.j.C(b7Var.B(nVar), i9.k.G(1693990337, new k59.gz(dVar2, gsVar, jvVar, zBooleanValue, (byte) 1), bfVar3), bfVar3, 56);
                        bfVar3.Z(true);
                        bfVar3.Z(false);
                    } else if (!jvVar.C(1, b6Var)) {
                        h9.bf bfVar4 = (h9.bf) mVar3;
                        bfVar4.CD(1616669408);
                        bfVar4.Z(false);
                    } else {
                        h9.bf bfVar5 = (h9.bf) mVar3;
                        bfVar5.CD(1615084719);
                        k59.gl glVarC = k59.gn.C(fqVar, k59.cn.CH, true, zBooleanValue, bfVar5, ((iW << 6) & 7168) | 440);
                        k1.b2 b2Var2 = (k1.b2) list.get(1);
                        Object objBV = bfVar5.BV();
                        if (objBV == h9.l.B) {
                            objBV = e8.l.B0(bfVar5);
                        }
                        k1.b2 b2Var3 = (k1.b2) objBV;
                        if (!zBooleanValue) {
                            b2Var2 = b2Var3;
                        }
                        k59.j.R(0, 390, bfVar5, i9.k.G(-416905082, new j49.bx((Object) glVarC, zBooleanValue, (Object) mVar2, (Object) jvVar, (Object) bfVar2, (Object) bmVar2, (Object) b3Var, (byte) 10), bfVar5), k1.d.H(wVar3, b2Var2).TS(glVarC.B));
                        bfVar5.Z(false);
                    }
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ nd(j6.w wVar, k59.b6 b6Var, k59.fq fqVar, List list, k41.n nVar, boolean z, i9.d dVar, p69.m mVar, d3.bf bfVar, k59.bm bmVar, k58.b3 b3Var) {
        this.CH = wVar;
        this.CJ = b6Var;
        this.CK = fqVar;
        this.CL = list;
        this.CM = nVar;
        this.CG = z;
        this.CN = dVar;
        this.CP = mVar;
        this.JX = bfVar;
        this.JZ = bmVar;
        this.K0 = b3Var;
    }
}
