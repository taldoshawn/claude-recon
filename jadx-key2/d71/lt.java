package d71;

import f16.c23;
import f36.zf;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lt implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.k CG;

    public /* synthetic */ lt(p69.k kVar, byte b) {
        this.CF = b;
        this.CG = kVar;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        h23.bn bnVar = h23.bn.CH;
        j6.w wVar = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.k kVar = this.CG;
        byte b44 = 2;
        byte b56 = 1;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                    kVar.invoke(e4.dn.F(wVar, 1.0f), bfVar, 6);
                } else {
                    bfVar.C4();
                }
                return b2Var;
            case 1:
                e4.b7 b7Var = (e4.b7) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar2, g51.d.F(mVar2, b7Var, iIntValue2, iIntValue2))) {
                    kVar.invoke(e4.dn.H(b7Var.C(wVar, 1.0f, true), 1.0f), mVar2, 0);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 2:
                h14.fw fwVar = (h14.fw) obj;
                h9.m mVar3 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar3, fwVar, mVar3)) {
                    h9.j.D((h9.cs[]) Arrays.copyOf(f44.ll.BH(mVar3), 4), i9.k.G(1731269028, new lp(kVar, fwVar, b56), mVar3), mVar3, 48);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 3:
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                h9.bf bfVar2 = (h9.bf) mVar4;
                if (bfVar2.C1((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    kVar.invoke(h14.fw.H, bfVar2, 0);
                } else {
                    bfVar2.C4();
                }
                return b2Var;
            case 4:
                e6.d dVar = (e6.d) obj;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar5, dVar, iIntValue4, iIntValue4);
                if (g51.d.J6(mVar5, iF)) {
                    g51.h.B(mVar5, zf.B(dVar, mVar5), e4.b5.B(e4.q.D, j6.c.K1, mVar5, 0));
                    kVar.invoke(dVar, mVar5, Integer.valueOf(iF & 14));
                    ((h9.bf) mVar5).Z(true);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 5:
                List list = (List) obj2;
                Integer num = (Integer) obj3;
                num.intValue();
                kVar.invoke(((f33.rd) obj).ordinal() != 0 ? c23.CG : c23.CF, list, num);
                return b2Var;
            case 6:
                p69.j jVar = (p69.j) obj;
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar6, jVar, iIntValue5, iIntValue5);
                if (g51.d.J6(mVar6, iG5)) {
                    k56.q.F(k56.ln.CH, mVar6, 6, 0);
                    kVar.invoke(jVar, mVar6, Integer.valueOf(iG5 & 14));
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var;
            case 7:
                h14.fw fwVar2 = (h14.fw) obj;
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((h9.bf) mVar7).L(fwVar2) ? 4 : 2;
                }
                h9.bf bfVar3 = (h9.bf) mVar7;
                if (bfVar3.C1((iIntValue6 & 19) != 18, iIntValue6 & 1)) {
                    h9.j.C(h14.hd.B.B(null), i9.k.G(651797429, new lp(kVar, fwVar2, b44), bfVar3), bfVar3, 56);
                } else {
                    bfVar3.C4();
                }
                return b2Var;
            case 8:
                p69.j jVar2 = (p69.j) obj;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                int iG6 = g51.d.G5(mVar8, jVar2, iIntValue7, iIntValue7);
                if (g51.d.J6(mVar8, iG6)) {
                    h23.cl.N(kVar, bnVar, jVar2, mVar8, ((iG6 << 6) & 896) | 48);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var;
            case 9:
                p69.j jVar3 = (p69.j) obj;
                h9.m mVar9 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                int iG7 = g51.d.G5(mVar9, jVar3, iIntValue8, iIntValue8);
                if (g51.d.J6(mVar9, iG7)) {
                    h23.cl.N(kVar, h23.bn.CJ, jVar3, mVar9, ((iG7 << 6) & 896) | 48);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var;
            case 10:
                p69.j jVar4 = (p69.j) obj;
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                int iG8 = g51.d.G5(mVar10, jVar4, iIntValue9, iIntValue9);
                if (g51.d.J6(mVar10, iG8)) {
                    h23.cl.N(kVar, bnVar, jVar4, mVar10, ((iG8 << 6) & 896) | 48);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var;
            case 11:
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) mVar11;
                if (bfVar4.C1((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    kVar.invoke(e4.q.B5(k56.dq.B(e4.q.BB(j6.s.CF, 0.0f, 0.0f, 0.0f, 16.0f, 7), bfVar4), h01.z.B), bfVar4, 0);
                } else {
                    bfVar4.C4();
                }
                return b2Var;
            case 12:
                e7.q qVar = (e7.q) obj;
                h9.m mVar12 = (h9.m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar12, g51.d.F(mVar12, qVar, iIntValue11, iIntValue11))) {
                    h9.bf bfVar5 = (h9.bf) mVar12;
                    Object objBV = bfVar5.BV();
                    if (objBV == h9.l.B) {
                        objBV = new i82.c9(qVar);
                        bfVar5.CQ(objBV);
                    }
                    kVar.invoke((i82.c9) objBV, bfVar5, 6);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return b2Var;
            case 13:
                e4.b4 b4Var = (e4.b4) obj;
                h9.m mVar13 = (h9.m) obj2;
                if (b05.dg.V((Integer) obj3, mVar13, b4Var, mVar13)) {
                    String str = (String) kVar.invoke(Integer.valueOf(o6.b.M(b4Var.C)), mVar13, 0);
                    float f = h13.q.B;
                    n4.bs bsVarH = h13.q.H(mVar13);
                    j93.b3 b3Var = j93.b4.B;
                    h0.kt.C(str, n1.x.C(wVar, false, (p69.g) g51.r.C(mVar13, false, new j24.k((byte) 10))), j93.b4.B(mVar13).B.M(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVarH, mVar13, 0, 0, 131064);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return b2Var;
            case 14:
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                h9.bf bfVar6 = (h9.bf) mVar14;
                if (!bfVar6.C1((iIntValue12 & 17) != 16, iIntValue12 & 1)) {
                    bfVar6.C4();
                } else if (kVar == null) {
                    bfVar6.CD(777769516);
                    bfVar6.Z(false);
                } else {
                    bfVar6.CD(1964751989);
                    h0.ct.B3(0, kVar, e4.q.B8(wVar, h12.c.B, 0.0f, 2), bfVar6, false);
                }
                return b2Var;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ((Integer) obj3).getClass();
                h9.bf bfVar7 = (h9.bf) ((h9.m) obj2);
                bfVar7.CD(1271566975);
                if (zBooleanValue) {
                    bfVar7.CD(-2089815438);
                    wVar = (j6.w) kVar.invoke("rowDetails.firstStop", bfVar7, 6);
                } else {
                    bfVar7.CD(-2089814649);
                }
                bfVar7.Z(false);
                bfVar7.Z(false);
                return wVar;
        }
    }
}
