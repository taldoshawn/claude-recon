package d71;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import f16.tq;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lv implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.k CG;

    public /* synthetic */ lv(p69.k kVar, byte b) {
        this.CF = b;
        this.CG = kVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        e4.b7 b7Var = e4.b7.B;
        e4.dh dhVar = e4.dh.B;
        j6.s sVar = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.k kVar = this.CG;
        byte b44 = 27;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    kVar.invoke(new h14.fw(h14.g1.H, 0.0f, 30), mVar, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar2, sVar, e4.dc.B(e4.q.B, j6.c.JZ, mVar2, 48));
                    kVar.invoke(dhVar, mVar2, 6);
                    ((h9.bf) mVar2).Z(true);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 2:
                ((Integer) obj2).getClass();
                h9.bf bfVar = (h9.bf) ((h9.m) obj);
                bfVar.CD(2065972258);
                if (kVar == null) {
                    bfVar.CD(498199729);
                    bfVar.Z(false);
                    b2Var = null;
                } else {
                    bfVar.CD(1124449616);
                    j6.w wVarB = k56.dq.B(sVar, bfVar);
                    e4.d3 d3Var = h01.b5.B;
                    h0.ct.B3(0, kVar, e4.q.B7(wVarB, 16.0f, 12.0f), bfVar, false);
                }
                bfVar.Z(false);
                return b2Var;
            case 3:
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    h9.bf bfVar2 = (h9.bf) mVar3;
                    if (kVar == null) {
                        bfVar2.CD(-133689863);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(272782088);
                        j6.w wVarB0 = e4.q.B0(e4.q.X(h11.b1.N(sVar, bfVar2)));
                        Object objBV = bfVar2.BV();
                        if (objBV == h9.l.B) {
                            objBV = tq.CJ;
                            bfVar2.CQ(objBV);
                        }
                        h0.ct.B3(0, kVar, l8.bd.C(wVarB0, b2Var, (PointerInputEventHandler) objBV), bfVar2, false);
                    }
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 4:
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    kVar.invoke(sVar, mVar4, 6);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
            case 5:
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    kVar.invoke(dhVar, mVar5, 0);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 6:
                h9.m mVar6 = (h9.m) obj;
                if (g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar6, sVar, e4.dc.B(e4.q.B, j6.c.JX, mVar6, 0));
                    kVar.invoke(dhVar, mVar6, 6);
                    ((h9.bf) mVar6).Z(true);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var;
            case 7:
                h9.m mVar7 = (h9.m) obj;
                if (g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    kVar.invoke(h14.t.B, mVar7, 6);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var;
            case 8:
                h9.m mVar8 = (h9.m) obj;
                if (g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    kVar.invoke(h14.fw.B(h23.bz.B, 0.0f, 0.0f, 27), mVar8, 0);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var;
            case 9:
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    kVar.invoke(b7Var, mVar9, 0);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var;
            case 10:
                h85.bn bnVarF = ((h85.d6) obj).F((h85.l) obj2);
                return new h85.bn(bnVarF.B, bnVarF.C, bnVarF.D, bnVarF.F, new g82.c6(kVar, bnVarF, b44));
            case 11:
                e6.b1.D((e6.b1) obj, "connectors-load-failure", null, new i9.d(1199808519, new lt(kVar, (byte) 14), true), 2);
                return b2Var;
            case 12:
                h9.m mVar10 = (h9.m) obj;
                if (g51.d.J9(mVar10, ((Integer) obj2).intValue())) {
                    kVar.invoke(Boolean.TRUE, mVar10, 6);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var;
            default:
                h9.m mVar11 = (h9.m) obj;
                if (g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar11, sVar, e4.b5.B(e4.q.D, j6.c.K1, mVar11, 0));
                    kVar.invoke(b7Var, mVar11, 6);
                    ((h9.bf) mVar11).Z(true);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return b2Var;
        }
    }
}
