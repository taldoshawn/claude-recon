package d71;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m1 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ j6.w CG;
    public final /* synthetic */ i9.d CH;

    public /* synthetic */ m1(i9.d dVar, j6.w wVar, byte b) {
        this.CF = b;
        this.CH = dVar;
        this.CG = wVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        i9.d dVar = this.CH;
        j6.w wVar = this.CG;
        byte b44 = 0;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    dVar.invoke(wVar, mVar, 0);
                }
                break;
            case 1:
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else {
                    dVar.invoke(mVar2, d54.dz.C(j6.c.CF, false, mVar2, wVar, 0));
                    ((h9.bf) mVar2).Z(true);
                }
                break;
            case 2:
                h9.m mVar3 = (h9.m) obj;
                if (!g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar3).C4();
                } else {
                    dVar.invoke(wVar, mVar3, 0);
                }
                break;
            case 3:
                h9.m mVar4 = (h9.m) obj;
                if (!g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar4).C4();
                } else {
                    dVar.invoke(wVar, mVar4, 0);
                }
                break;
            case 4:
                h9.m mVar5 = (h9.m) obj;
                if (!g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar5).C4();
                } else {
                    g51.h.B(mVar5, e4.q.B6(g99.h.M(e4.dn.H(wVar, 1.0f), null, 0L, 0L, mVar5, 0, 7), 20.0f), e4.b5.B(new e4.m(16.0f, true, new f62.bs((byte) 9)), j6.c.K1, mVar5, 0));
                    dVar.invoke(e4.b7.B, mVar5, 6);
                    ((h9.bf) mVar5).Z(true);
                }
                break;
            case 5:
                h9.m mVar6 = (h9.m) obj;
                if (!g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar6).C4();
                } else {
                    j93.b3 b3Var = j93.b4.B;
                    g86.fk.C(j93.b4.B(mVar6).B.BK(), null, i9.k.G(1741106687, new h14.x(dVar, wVar, b44), mVar6), mVar6, 384, 2);
                }
                break;
            case 6:
                h9.m mVar7 = (h9.m) obj;
                if (!g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar7).C4();
                } else {
                    dVar.invoke(wVar, mVar7, 6);
                }
                break;
            case 7:
                h9.m mVar8 = (h9.m) obj;
                if (!g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar8).C4();
                } else {
                    if (wVar == null) {
                        wVar = j6.s.CF;
                    }
                    dVar.invoke(mVar8, d54.dz.C(j6.c.CF, false, mVar8, wVar, 0));
                    ((h9.bf) mVar8).Z(true);
                }
                break;
            case 8:
                h9.m mVar9 = (h9.m) obj;
                if (!g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar9).C4();
                } else {
                    dVar.invoke(wVar, mVar9, 0);
                }
                break;
            default:
                h9.m mVar10 = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar = (h9.bf) mVar10;
                if (!bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar.C4();
                } else {
                    m1.c7 c7VarD = e4.z.D(j6.c.CF, true);
                    int iHashCode = Long.hashCode(bfVar.BV);
                    i9.j jVarS = bfVar.S();
                    j6.w wVarD = j6.b.D(bfVar, wVar);
                    m3.h.JN.getClass();
                    bfVar.CJ();
                    if (bfVar.BT) {
                        bfVar.R(m3.b9.L4);
                    } else {
                        bfVar.CT();
                    }
                    h9.j.BW(bfVar, c7VarD, m3.g.G);
                    h9.j.BW(bfVar, jVarS, m3.g.F);
                    h9.j.BW(bfVar, Integer.valueOf(iHashCode), m3.g.H);
                    h9.j.BR(bfVar);
                    h9.j.BW(bfVar, wVarD, m3.g.D);
                    d98.fq.W(0, dVar, bfVar, true);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ m1(j6.w wVar, i9.d dVar, byte b) {
        this.CF = b;
        this.CG = wVar;
        this.CH = dVar;
    }
}
