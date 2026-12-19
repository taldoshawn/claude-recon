package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lx implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ p69.j CH;

    public /* synthetic */ lx(byte b, String str, p69.j jVar) {
        this.CF = b;
        this.CG = str;
        this.CH = jVar;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        String str = this.CG;
        p51.b2 b2Var = p51.b2.B;
        p69.j jVar = this.CH;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (!bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                    bfVar.C4();
                } else {
                    h14.g1.B.B(0, 3072, 6, bfVar, null, this.CG);
                    jVar.invoke(bfVar, 0);
                }
                break;
            case 1:
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar2 = (h9.bf) mVar2;
                if (!bfVar2.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    bfVar2.C4();
                } else {
                    d77.dv.V(str, jVar, bfVar2, 0);
                }
                break;
            case 2:
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) mVar3;
                if (!bfVar3.C1((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    bfVar3.C4();
                } else {
                    d77.dv.V(str, jVar, bfVar3, 0);
                }
                break;
            case 3:
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) mVar4;
                if (!bfVar4.C1((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    bfVar4.C4();
                } else {
                    j93.b3 b3Var = j93.b4.B;
                    h0.kt.C(this.CG, n1.x.C(e4.q.B9(sVar, 18.0f, jVar == null ? 0.0f : 4.0f, 18.0f, 12.0f), false, (p69.g) g51.r.C(bfVar4, false, new e00.g3((byte) 1))), j93.b4.B(bfVar4).D4, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar4).W.B.S, bfVar4, 0, 0, 131064);
                }
                break;
            case 4:
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                h9.bf bfVar5 = (h9.bf) mVar5;
                if (!bfVar5.C1((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    bfVar5.C4();
                } else {
                    f25.b9.L(str, bfVar5, 0);
                    jVar.invoke(bfVar5, d37.b5.L(j6.c.CF, false, bfVar5, e4.q.B8(sVar, 16.0f, 0.0f, 2), 0));
                    bfVar5.Z(true);
                }
                break;
            default:
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                h9.bf bfVar6 = (h9.bf) mVar6;
                if (!bfVar6.C1((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    bfVar6.C4();
                } else {
                    g51.h.B(bfVar6, sVar, e4.dc.B(e4.q.B, j6.c.JX, bfVar6, 0));
                    if (str.length() > 0) {
                        bfVar6.CD(-250637597);
                        e4.q.F(e4.dn.B2(sVar, k16.c4.B), bfVar6);
                        bfVar6.Z(false);
                    } else {
                        bfVar6.CD(-250514589);
                        bfVar6.Z(false);
                    }
                    if (jVar == null) {
                        bfVar6.CD(-250480614);
                    } else {
                        d2.fn.R(bfVar6, -1255006009, 0, jVar, bfVar6);
                    }
                    bfVar6.Z(false);
                    bfVar6.Z(true);
                }
                break;
        }
        return b2Var;
    }
}
