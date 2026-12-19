package d71;

import c70.tv;
import com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination;
import d54.ss;
import f36.zg;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mj implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.j CG;

    public /* synthetic */ mj(zg zgVar, p69.j jVar) {
        this.CF = (byte) 16;
        this.CG = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x04ac  */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        g92.t tVar;
        boolean z;
        p51.b2 b2Var;
        byte b = this.CF;
        tv tvVar = tv.LONG_PRESS;
        tv tvVar2 = tv.SHARE_BUTTON;
        e4.dh dhVar = e4.dh.B;
        j6.s sVar = j6.s.CF;
        p51.b2 b2Var2 = p51.b2.B;
        p69.j jVar = this.CG;
        List list = null;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar, d54.dz.C(j6.c.CJ, false, mVar, e4.dn.M(sVar, 48.0f, 0.0f, 2), 0));
                    ((h9.bf) mVar).Z(true);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var2;
            case 1:
                ((Integer) obj2).intValue();
                h9.bf bfVar = (h9.bf) ((h9.m) obj);
                bfVar.CD(-1740282402);
                if (jVar == null) {
                    bfVar.CD(-202799781);
                } else {
                    list = (List) ss.G(bfVar, -1669109914, 0, jVar, bfVar);
                }
                bfVar.Z(false);
                if (list == null) {
                    list = p52.b9.CF;
                }
                bfVar.Z(false);
                return list;
            case 2:
                ((Integer) obj2).getClass();
                h9.bf bfVar2 = (h9.bf) ((h9.m) obj);
                bfVar2.CD(-1861642753);
                if (jVar == null) {
                    bfVar2.CD(713504346);
                    tVar = null;
                } else {
                    tVar = (g92.t) ss.G(bfVar2, 1962678919, 0, jVar, bfVar2);
                }
                bfVar2.Z(false);
                h14.g1 g1Var = h14.g1.B;
                j6.w wVarC = g92.b2.C(j6.s.CF, tVar, true, h14.g1.T(bfVar2, 6), bfVar2, 0);
                k58.f5 f5Var = (k58.f5) bfVar2.Q(k58.f6.B);
                if (f5Var != null) {
                    z = ((d54.fc) f5Var).R.F();
                }
                if (z == (bfVar2.Q(l07.j.C) != null)) {
                    bfVar2.CD(1962692766);
                    wVarC = qp.H(wVarC, bfVar2, 0, 1);
                } else {
                    bfVar2.CD(1962693923);
                }
                bfVar2.Z(false);
                bfVar2.Z(false);
                return wVarC;
            case 3:
                String str = ((h33.b) obj).CF;
                String strF8 = p79.x.F8((String) obj2, 1024);
                if (p79.x.D1(strF8)) {
                    strF8 = null;
                }
                jVar.invoke(str, strF8);
                return b2Var2;
            case 4:
                k09.lq lqVar = (k09.lq) obj;
                if (((k22.l) obj2).ordinal() != 0) {
                    tvVar = tvVar2;
                }
                jVar.invoke(lqVar, tvVar);
                return b2Var2;
            case 5:
                e65.c6 c6Var = (e65.c6) obj;
                String str2 = (String) obj2;
                return jVar.invoke(c6Var, str2) != null ? new CollapsedToolsSheetDestination.StepTask(c6Var, str2) : new CollapsedToolsSheetDestination.ToolContent(c6Var, str2);
            case 6:
                k09.lq lqVar2 = (k09.lq) obj;
                if (((k22.l) obj2).ordinal() != 0) {
                    tvVar = tvVar2;
                }
                jVar.invoke(lqVar2, tvVar);
                return b2Var2;
            case 7:
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar2, d54.dz.C(j6.c.CF, false, mVar2, e4.q.BB(j6.s.CF, 8.0f, 0.0f, 0.0f, 0.0f, 14), 0));
                    ((h9.bf) mVar2).Z(true);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var2;
            case 8:
                ((Integer) obj2).getClass();
                h9.bf bfVar3 = (h9.bf) ((h9.m) obj);
                float fBX = (((o6.h) ss.G(bfVar3, 1124211231, 0, jVar, bfVar3)).CF - d72.p1.BX(bfVar3)) + 0.0f;
                bfVar3.Z(false);
                return new o6.h(fBX);
            case 9:
                k09.lq lqVar3 = (k09.lq) obj;
                ((Boolean) obj2).booleanValue();
                jVar.invoke(lqVar3.B, Boolean.valueOf(lqVar3.J));
                return b2Var2;
            case 10:
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar3, 0);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var2;
            case 11:
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar4, 0);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var2;
            case 12:
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar5, 0);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var2;
            case 13:
                h9.m mVar6 = (h9.m) obj;
                if (g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    h9.bf bfVar4 = (h9.bf) mVar6;
                    if (jVar == null) {
                        bfVar4.CD(1278401919);
                    } else {
                        d2.fn.R(bfVar4, -1621329214, 0, jVar, bfVar4);
                    }
                    bfVar4.Z(false);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var2;
            case 14:
                h9.m mVar7 = (h9.m) obj;
                if (g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar7, sVar, e4.dc.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.JZ, mVar7, 54));
                    h9.bf bfVar5 = (h9.bf) mVar7;
                    if (jVar != null) {
                        bfVar5.CD(729421200);
                        g51.h.B(mVar7, sVar, e4.dc.B(e4.q.B, j6.c.JX, mVar7, 0));
                        jVar.invoke(mVar7, 0);
                        bfVar5.Z(true);
                    } else {
                        bfVar5.CD(1137235137);
                    }
                    bfVar5.Z(false);
                    g98.d dVar = g98.d.F.BQ;
                    j93.b3 b3Var = j93.b4.B;
                    g98.j.C(dVar, null, g98.l.CH, j93.b4.D(mVar7).W.B.N, null, j93.b4.B(mVar7).B.BQ(), mVar7, 432, 16);
                    ((h9.bf) mVar7).Z(true);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                String strBM = (String) obj;
                f44.p7 p7Var = (f44.p7) obj2;
                if (strBM.length() > 2000) {
                    strBM = k67.bc_.BM(strBM, 2000);
                    p7Var = f44.p7.CG;
                }
                return (String) jVar.invoke(strBM, p7Var);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((Integer) obj2).getClass();
                h9.bf bfVar6 = (h9.bf) ((h9.m) obj);
                float f = ((o6.h) ss.G(bfVar6, -1981055172, 0, jVar, bfVar6)).CF;
                bfVar6.CD(-627361264);
                o6.d dVar2 = (o6.d) bfVar6.Q(m4.cm.H);
                float fW = e52.gk.W(dVar2.D1(dVar2.BX(f) + (dVar2.BX(d98.h4.B) * 2)), bfVar6);
                bfVar6.Z(false);
                bfVar6.Z(false);
                return new o6.h(fW);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h9.m mVar8 = (h9.m) obj;
                if (g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar8, sVar, e4.dc.B(new e4.m(h14.g1.V, true, new f62.bs((byte) 9)), j6.c.JZ, mVar8, 48));
                    h9.bf bfVar7 = (h9.bf) mVar8;
                    if (jVar == null) {
                        bfVar7.CD(1411576967);
                    } else {
                        bfVar7.CD(1292460730);
                        jVar.invoke(mVar8, 0);
                    }
                    bfVar7.Z(false);
                    h23.b2.D(null, 0, mVar8, 0, 3);
                    ((h9.bf) mVar8).Z(true);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    float f22 = k47.b1.B;
                    f44.dn.J(this.CG, e4.q.D(0.0f, 0.0f, 0.0f, 8.0f, 7), true, null, null, mVar9, 384, 24);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                h9.m mVar10 = (h9.m) obj;
                if (g51.d.J9(mVar10, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar10, 0);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                h9.m mVar11 = (h9.m) obj;
                if (g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar11, sVar, e4.dc.B(e4.q.B, j6.c.JX, mVar11, 0));
                    g82.br.D(dhVar, i9.k.G(1768361499, new d74.l(jVar, (byte) 21), mVar11), mVar11, 54);
                    ((h9.bf) mVar11).Z(true);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return b2Var2;
            case 21:
                h9.m mVar12 = (h9.m) obj;
                if (g51.d.J9(mVar12, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar12, d54.dz.C(j6.c.CF, false, mVar12, g82.fl.B(sVar, mVar12, 6, 1), 0));
                    ((h9.bf) mVar12).Z(true);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                h9.m mVar13 = (h9.m) obj;
                if (g51.d.J9(mVar13, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar13, sVar, e4.dc.B(e4.q.B, j6.c.JX, mVar13, 0));
                    g82.br.D(dhVar, i9.k.G(1382900705, new d74.l(jVar, (byte) 24), mVar13), mVar13, 54);
                    ((h9.bf) mVar13).Z(true);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return b2Var2;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                h9.m mVar14 = (h9.m) obj;
                if (g51.d.J9(mVar14, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar14, d54.dz.C(j6.c.CF, false, mVar14, g82.fl.B(sVar, mVar14, 6, 1), 0));
                    ((h9.bf) mVar14).Z(true);
                } else {
                    ((h9.bf) mVar14).C4();
                }
                return b2Var2;
            case 24:
                h9.m mVar15 = (h9.m) obj;
                if (g51.d.J9(mVar15, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar15, d54.dz.C(j6.c.CF, true, mVar15, k67.d3.B(sVar, mVar15), 0));
                    ((h9.bf) mVar15).Z(true);
                } else {
                    ((h9.bf) mVar15).C4();
                }
                return b2Var2;
            case 25:
                h9.m mVar16 = (h9.m) obj;
                if (g51.d.J9(mVar16, ((Integer) obj2).intValue())) {
                    h9.bf bfVar8 = (h9.bf) mVar16;
                    p69.k kVar = (p69.k) bfVar8.Q(g82.g.B);
                    if (kVar == null) {
                        bfVar8.CD(-1922114471);
                        bfVar8.Z(false);
                        b2Var = null;
                    } else {
                        bfVar8.CD(630732968);
                        kVar.invoke(jVar, bfVar8, 0);
                        bfVar8.Z(false);
                        b2Var = b2Var2;
                    }
                    if (b2Var == null) {
                        bfVar8.CD(630733634);
                        jVar.invoke(bfVar8, 0);
                    } else {
                        bfVar8.CD(630732084);
                    }
                    bfVar8.Z(false);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return b2Var2;
            case 26:
                h9.m mVar17 = (h9.m) obj;
                if (g51.d.J9(mVar17, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar17, 0);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return b2Var2;
            case 27:
                h9.m mVar18 = (h9.m) obj;
                if (g51.d.J9(mVar18, ((Integer) obj2).intValue())) {
                    h9.j.C(g86.fb.B.B(Boolean.TRUE), jVar, mVar18, 8);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return b2Var2;
            case 28:
                h9.m mVar19 = (h9.m) obj;
                if (g51.d.J9(mVar19, ((Integer) obj2).intValue())) {
                    h0.kt.B(g90.bh.B(mVar19), jVar, mVar19, 0);
                } else {
                    ((h9.bf) mVar19).C4();
                }
                return b2Var2;
            default:
                h9.m mVar20 = (h9.m) obj;
                if (g51.d.J9(mVar20, ((Integer) obj2).intValue())) {
                    jVar.invoke(mVar20, 0);
                } else {
                    ((h9.bf) mVar20).C4();
                }
                return b2Var2;
        }
    }

    public /* synthetic */ mj(p69.j jVar, byte b) {
        this.CF = b;
        this.CG = jVar;
    }
}
