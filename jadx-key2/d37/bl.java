package d37;

import k56.nd;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bl implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ i9.d CG;

    public /* synthetic */ bl(i9.d dVar, byte b) {
        this.CF = b;
        this.CG = dVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        k51.dx dxVar = m3.g.D;
        k51.dx dxVar2 = m3.g.H;
        k51.dx dxVar3 = m3.g.F;
        k51.dx dxVar4 = m3.g.G;
        m19.d dVar = m3.b9.L4;
        j6.s sVar = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        i9.d dVar2 = this.CG;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (!bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar.C4();
                } else {
                    l2.B(bfVar, 0);
                    dVar2.invoke(bfVar, 0);
                }
                break;
            case 1:
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else {
                    e32.k7.M(true, dVar2, mVar2, 6);
                }
                break;
            case 2:
                h9.m mVar3 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar2 = (h9.bf) mVar3;
                if (!bfVar2.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    bfVar2.C4();
                } else {
                    dVar2.invoke(bfVar2, 0);
                }
                break;
            case 3:
                h9.m mVar4 = (h9.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                h9.bf bfVar3 = (h9.bf) mVar4;
                if (!bfVar3.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    bfVar3.C4();
                } else {
                    dVar2.invoke(sVar, bfVar3, 6);
                }
                break;
            case 4:
                h9.m mVar5 = (h9.m) obj;
                if (!g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar5).C4();
                } else {
                    m4.dc.B(g90.gf.B, dVar2, mVar5, 0);
                }
                break;
            case 5:
                h9.m mVar6 = (h9.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                h9.bf bfVar4 = (h9.bf) mVar6;
                if (!bfVar4.C1((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    bfVar4.C4();
                } else {
                    com.anthropic.claude.design.draganddrop.b.B(dVar2, bfVar4, 0);
                }
                break;
            case 6:
                h9.m mVar7 = (h9.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                h9.bf bfVar5 = (h9.bf) mVar7;
                if (!bfVar5.C1((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    bfVar5.C4();
                } else {
                    e4.df dfVarB = e4.dc.B(e4.q.C, j6.c.JZ, bfVar5, 54);
                    int iHashCode = Long.hashCode(bfVar5.BV);
                    i9.j jVarS = bfVar5.S();
                    j6.w wVarD = j6.b.D(bfVar5, sVar);
                    m3.h.JN.getClass();
                    bfVar5.CJ();
                    if (bfVar5.BT) {
                        bfVar5.R(dVar);
                    } else {
                        bfVar5.CT();
                    }
                    h9.j.BW(bfVar5, dfVarB, dxVar4);
                    h9.j.BW(bfVar5, jVarS, dxVar3);
                    h9.j.BW(bfVar5, Integer.valueOf(iHashCode), dxVar2);
                    h9.j.BR(bfVar5);
                    h9.j.BW(bfVar5, wVarD, dxVar);
                    e8.l.B4(6, dVar2, e4.dh.B, bfVar5, true);
                }
                break;
            case 7:
                h9.m mVar8 = (h9.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                h9.bf bfVar6 = (h9.bf) mVar8;
                if (!bfVar6.C1((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    bfVar6.C4();
                } else {
                    dVar2.invoke(h14.gw.CF, bfVar6, 6);
                }
                break;
            case 8:
                h9.m mVar9 = (h9.m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                h9.bf bfVar7 = (h9.bf) mVar9;
                if (!bfVar7.C1((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    bfVar7.C4();
                } else {
                    k56.cr.B(dVar2, bfVar7, 0);
                }
                break;
            case 9:
                h9.m mVar10 = (h9.m) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                h9.bf bfVar8 = (h9.bf) mVar10;
                if (!bfVar8.C1((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    bfVar8.C4();
                } else {
                    g04.b.G(dVar2, bfVar8, 0);
                }
                break;
            case 10:
                h9.m mVar11 = (h9.m) obj;
                if (!g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar11).C4();
                } else {
                    dVar2.invoke(mVar11, 0);
                }
                break;
            case 11:
                h9.m mVar12 = (h9.m) obj;
                if (!g51.d.J9(mVar12, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar12).C4();
                } else {
                    j6.w wVarQ = m1.x.Q(sVar, "Container");
                    m1.c7 c7VarD = e4.z.D(j6.c.CF, true);
                    h9.bf bfVar9 = (h9.bf) mVar12;
                    int iHashCode2 = Long.hashCode(bfVar9.BV);
                    i9.j jVarS2 = bfVar9.S();
                    j6.w wVarD2 = j6.b.D(bfVar9, wVarQ);
                    m3.h.JN.getClass();
                    bfVar9.CJ();
                    if (bfVar9.BT) {
                        bfVar9.R(dVar);
                    } else {
                        bfVar9.CT();
                    }
                    h9.j.BW(bfVar9, c7VarD, dxVar4);
                    h9.j.BW(bfVar9, jVarS2, dxVar3);
                    h9.j.BW(bfVar9, Integer.valueOf(iHashCode2), dxVar2);
                    h9.j.BR(bfVar9);
                    h9.j.BW(bfVar9, wVarD2, dxVar);
                    d98.fq.W(0, dVar2, bfVar9, true);
                }
                break;
            case 12:
                h9.m mVar13 = (h9.m) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                h9.bf bfVar10 = (h9.bf) mVar13;
                if (!bfVar10.C1((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    bfVar10.C4();
                } else {
                    g51.h.B(bfVar10, k56.cr.B2(nd.M(sVar), bfVar10).TS(g92.bm.CF), e4.z.D(j6.c.CF, true));
                    e4.q.F(k61.bg.C(e4.dn.Q(sVar, 0.0f)), bfVar10);
                    dVar2.invoke(bfVar10, 0);
                    bfVar10.Z(true);
                }
                break;
            case 13:
                h9.m mVar14 = (h9.m) obj;
                if (!g51.d.J9(mVar14, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar14).C4();
                } else {
                    dVar2.invoke(sVar, mVar14, 54);
                }
                break;
            default:
                h9.m mVar15 = (h9.m) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                h9.bf bfVar11 = (h9.bf) mVar15;
                if (!bfVar11.C1((iIntValue10 & 3) != 2, iIntValue10 & 1)) {
                    bfVar11.C4();
                } else {
                    dVar2.invoke(bfVar11, 0);
                }
                break;
        }
        return b2Var;
    }
}
