package com.anthropic.claude.chat.bottomsheet;

import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d37.hl;
import d44.h3;
import d54.wt;
import d71.rk;
import d72.nt;
import d72.rt;
import d89.kh;
import d98.bd1;
import d98.bg6;
import d98.c60;
import d98.mm;
import d98.qg;
import d98.st;
import f88.gq;
import f88.gr;
import f88.gs;
import f88.gw;
import f88.hj;
import f88.hn;
import f88.hq;
import h14.gz;
import java.util.ArrayList;
import java.util.Set;
import k09.m7;
import k09.nf;
import k09.pz;
import k67.fq;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j {
    public static final void B(ChatScreenModalBottomSheetDestination.ApprovalDiffDetail approvalDiffDetail, mm mmVar, p69.b bVar, h9.bf bfVar) {
        hn hnVarT = mmVar.B54.T(approvalDiffDetail.B);
        gw gwVar = hnVarT != null ? hnVarT.B5 : null;
        gr grVar = gwVar instanceof gr ? (gr) gwVar : null;
        if (grVar == null) {
            bfVar.CD(1879585255);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.L(bVar), new b(bVar)));
            bfVar.Z(false);
        } else {
            bfVar.CD(1879643504);
            nt.C(grVar, bVar, bfVar, 0);
            bfVar.Z(false);
        }
    }

    public static final void C(ChatScreenModalBottomSheetDestination.CalendarsForCard calendarsForCard, mm mmVar, boolean z, p69.b bVar, h9.bf bfVar) {
        p69.b bVar2;
        bfVar.CD(1143519277);
        hq hqVarQ = mmVar.B54.Q(calendarsForCard.B);
        if (hqVarQ == null) {
            bfVar.CD(-1097439662);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.L(bVar), new c(bVar)));
            bfVar.Z(false);
            bfVar.Z(false);
            return;
        }
        bfVar.CD(-1097375275);
        bfVar.Z(false);
        d08.c9 c9Var = calendarsForCard.D;
        if (c9Var == null) {
            bfVar.CD(-1097211565);
            bfVar.Z(false);
            bVar2 = null;
        } else {
            bfVar.CD(-1097211564);
            bVar2 = (p69.b) g51.r.C(bfVar, bfVar.N(hqVarQ) | bfVar.N(calendarsForCard) | bfVar.L(mmVar) | bfVar.J(c9Var.ordinal()), new rk(hqVarQ, calendarsForCard, mmVar, c9Var, (byte) 26));
            bfVar.Z(false);
        }
        com.anthropic.claude.chat.bottomsheet.tool.approval.appuse.d.B(bVar2, bVar, H(calendarsForCard, mmVar.WM, z, bfVar, 0), (p69.b) g51.r.C(bfVar, bfVar.L(mmVar), new qg(mmVar, (byte) 13)), bfVar, 0);
        bfVar.Z(false);
    }

    public static final void D(final ChatScreenModalBottomSheetDestination.LocalToolApproval localToolApproval, final mm mmVar, boolean z, p69.b bVar, h9.bf bfVar) {
        bfVar.CD(-531201817);
        final byte b = 0;
        p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.N(localToolApproval) | bfVar.L(mmVar), new p69.b() { // from class: e00.b8
            @Override // p69.b
            public final Object invoke() {
                boolean zM;
                byte b44 = b;
                mm mmVar2 = mmVar;
                ChatScreenModalBottomSheetDestination.LocalToolApproval localToolApproval2 = localToolApproval;
                switch (b44) {
                    case 0:
                        if (localToolApproval2.H) {
                            zM = mmVar2.X3.M();
                        } else {
                            bd1 bd1Var = mmVar2.B54;
                            String str = localToolApproval2.F;
                            p83.f<f88.hr> fVarC5 = ((e92.f8) bd1Var.B.CL).G().C5();
                            if (fVarC5 == null || !fVarC5.isEmpty()) {
                                for (f88.hr hrVar : fVarC5) {
                                    if (hrVar instanceof f88.hq) {
                                        boolean zH = p70.q.H(((f88.hq) hrVar).C, str);
                                        zM = true;
                                        if (zH) {
                                        }
                                    }
                                }
                                zM = false;
                            } else {
                                zM = false;
                            }
                        }
                        return Boolean.valueOf(zM);
                    default:
                        boolean z8 = true;
                        if (!localToolApproval2.H) {
                            bd1 bd1Var2 = mmVar2.B54;
                            String str2 = localToolApproval2.F;
                            h9.cj cjVar = bd1Var2.BK;
                            if (((Set) cjVar.getValue()).contains(k32.fm.B(str2))) {
                                z8 = false;
                            } else {
                                cjVar.setValue(p52.bs.B9((Set) cjVar.getValue(), k32.fm.B(str2)));
                            }
                        }
                        return Boolean.valueOf(z8);
                }
            }
        });
        if (((Boolean) bVar2.invoke()).booleanValue()) {
            bfVar.CD(1921977883);
            bfVar.Z(false);
            g46.d dVar = (g46.d) g17.b.C(g46.d.class, bfVar);
            final byte b44 = 1;
            Object obj = (p69.b) g51.r.C(bfVar, bfVar.N(localToolApproval) | bfVar.L(mmVar), new p69.b() { // from class: e00.b8
                @Override // p69.b
                public final Object invoke() {
                    boolean zM;
                    byte b410 = b44;
                    mm mmVar2 = mmVar;
                    ChatScreenModalBottomSheetDestination.LocalToolApproval localToolApproval2 = localToolApproval;
                    switch (b410) {
                        case 0:
                            if (localToolApproval2.H) {
                                zM = mmVar2.X3.M();
                            } else {
                                bd1 bd1Var = mmVar2.B54;
                                String str = localToolApproval2.F;
                                p83.f<f88.hr> fVarC5 = ((e92.f8) bd1Var.B.CL).G().C5();
                                if (fVarC5 == null || !fVarC5.isEmpty()) {
                                    for (f88.hr hrVar : fVarC5) {
                                        if (hrVar instanceof f88.hq) {
                                            boolean zH = p70.q.H(((f88.hq) hrVar).C, str);
                                            zM = true;
                                            if (zH) {
                                            }
                                        }
                                    }
                                    zM = false;
                                } else {
                                    zM = false;
                                }
                            }
                            return Boolean.valueOf(zM);
                        default:
                            boolean z8 = true;
                            if (!localToolApproval2.H) {
                                bd1 bd1Var2 = mmVar2.B54;
                                String str2 = localToolApproval2.F;
                                h9.cj cjVar = bd1Var2.BK;
                                if (((Set) cjVar.getValue()).contains(k32.fm.B(str2))) {
                                    z8 = false;
                                } else {
                                    cjVar.setValue(p52.bs.B9((Set) cjVar.getValue(), k32.fm.B(str2)));
                                }
                            }
                            return Boolean.valueOf(z8);
                    }
                }
            });
            p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.L(obj) | bfVar.L(mmVar) | bfVar.N(localToolApproval), new e0.cv(obj, mmVar, localToolApproval, (byte) 3));
            p69.g gVar2 = (p69.g) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.N(localToolApproval) | bfVar.L(bVar) | bfVar.L(obj), new h3((Object) mmVar, (Object) localToolApproval, bVar, obj, (byte) 28));
            m7 m7Var = localToolApproval.D;
            boolean zC5 = fq.C5(false, bfVar, 1);
            com.anthropic.claude.chat.bottomsheet.tool.approval.appuse.d.F(m7Var, dVar, (p69.b) g51.r.C(bfVar, bfVar.L(gVar) | bfVar.L(bVar), new kh(gVar, bVar, (byte) 2)), (p69.b) g51.r.C(bfVar, bfVar.L(gVar) | bfVar.L(bVar), new kh(gVar, bVar, (byte) 3)), (p69.b) g51.r.C(bfVar, bfVar.L(gVar) | bfVar.L(bVar), new kh(gVar, bVar, (byte) 4)), (p69.b) g51.r.C(bfVar, bfVar.L(gVar2), new st(gVar2, (byte) 15)), (p69.b) g51.r.C(bfVar, bfVar.L(gVar2), new st(gVar2, (byte) 16)), H(localToolApproval, mmVar.WM, z, bfVar, 0), (p69.b) g51.r.C(bfVar, bfVar.L(mmVar), new qg(mmVar, (byte) 12)), zC5, false, bfVar, 0, 6);
        } else {
            bfVar.CD(1921545433);
            h9.j.L(bfVar, bVar, (p69.j) g51.r.C(bfVar, bfVar.L(bVar2) | bfVar.N(localToolApproval) | bfVar.L(bVar), new d(localToolApproval, bVar, bVar2)));
            bfVar.Z(false);
        }
        bfVar.Z(false);
    }

    public static final void F(ChatScreenModalBottomSheetDestination.ServerToolApproval serverToolApproval, mm mmVar, p69.b bVar, p69.b bVar2, boolean z, p69.b bVar3, h9.bf bfVar) {
        hn hnVarT;
        boolean z8;
        i9.d dVarG;
        hj hjVarB50;
        e92.f8 f8Var = mmVar.PZ;
        bg6 bg6Var = mmVar.WM;
        bd1 bd1Var = mmVar.B54;
        bfVar.CD(-619350447);
        boolean z10 = serverToolApproval.C;
        Object obj = h9.l.B;
        if (z10) {
            bfVar.CD(1804685377);
            Object obj2 = serverToolApproval.B;
            boolean zL = bfVar.L(obj2);
            Object objBV = bfVar.BV();
            if (zL || objBV == obj) {
                objBV = new hn[1];
                bfVar.CQ(objBV);
            }
            hn[] hnVarArr = (hn[]) objBV;
            hn hnVar = (hn) bd1Var.B4.getValue();
            if (hnVar != null) {
                if (!p70.q.H(hnVar.B, obj2)) {
                    hnVar = null;
                }
                if (hnVar != null) {
                    hnVarArr[0] = hnVar;
                }
            }
            hnVarT = hnVarArr[0];
            bfVar.Z(false);
        } else {
            bfVar.CD(1804687891);
            bfVar.Z(false);
            hnVarT = bd1Var.T(serverToolApproval.B);
        }
        if (hnVarT == null) {
            bfVar.CD(110814007);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.N(serverToolApproval) | bfVar.L(bVar3), new f(serverToolApproval, bVar3)));
            bfVar.Z(false);
        } else {
            bfVar.CD(111254207);
            hn hnVar2 = hnVarT;
            p69.j jVar = (p69.j) g51.r.C(bfVar, bfVar.N(serverToolApproval) | bfVar.L(mmVar) | bfVar.L(hnVarT) | bfVar.L(bVar3), new d99.d(serverToolApproval, mmVar, hnVar2, bVar3, (byte) 1));
            if (hnVarT.B42()) {
                bfVar.CD(112106924);
                z8 = false;
                com.anthropic.claude.chat.approval.c.B(hnVarT, (p69.b) g51.r.C(bfVar, bfVar.L(jVar), new c60(jVar, (byte) 5)), (p69.b) g51.r.C(bfVar, bfVar.L(jVar), new c60(jVar, (byte) 6)), bVar3, H(serverToolApproval, bg6Var, z, bfVar, 0), bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(112725312);
                boolean z11 = false;
                if (!serverToolApproval.C && ((((Boolean) bd1Var.T.invoke()).booleanValue() && !((Boolean) bVar.invoke()).booleanValue()) || !bd1Var.B1(hnVarT))) {
                    z11 = true;
                }
                p69.b bVar4 = (p69.b) g51.r.C(bfVar, bfVar.M(z11) | bfVar.L(mmVar) | bfVar.L(hnVarT) | bfVar.L(bVar2) | bfVar.L(bVar3), new wt(z11, mmVar, hnVar2, bVar2, bVar3));
                gz gzVarH = H(serverToolApproval, bg6Var, z, bfVar, 0);
                b09.t tVarV = e19.cg.V(mmVar, hnVarT, bfVar);
                if (tVarV != null) {
                    bfVar.CD(113320388);
                    d99.q.F((d99.b0) tVarV.CF, (String) tVarV.CG, (String) tVarV.CH, (String) tVarV.CJ, z11, gzVarH, bVar4, bfVar, 0);
                    bfVar.Z(false);
                    bfVar.Z(false);
                    bfVar.Z(false);
                    bfVar.Z(false);
                    return;
                }
                bfVar.CD(113486641);
                bfVar.Z(false);
                gw gwVar = hnVarT.B5;
                gs gsVar = gwVar instanceof gs ? (gs) gwVar : null;
                if (gsVar == null || !f8Var.C().KZ) {
                    gsVar = null;
                }
                hn hnVarB38 = hnVarT.B38();
                if (!hnVarB38.B45()) {
                    hnVarB38 = null;
                }
                boolean zL2 = bfVar.L(hnVarB38);
                Object objBV2 = bfVar.BV();
                if (zL2 || objBV2 == obj) {
                    objBV2 = Long.valueOf(p74.f.CG.M());
                    bfVar.CQ(objBV2);
                }
                long jLongValue = ((Number) objBV2).longValue();
                String strX = bd1Var.X(hnVarT);
                bfVar.CD(1804798927);
                ArrayList arrayListR = bd1Var.R(hnVarT);
                if (!j78.c0.BX(bfVar)) {
                    ArrayList arrayList = new ArrayList();
                    int size = arrayListR.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayListR.get(i);
                        i++;
                        if (!p70.q.H(((gq) obj3).B, pz.B)) {
                            arrayList.add(obj3);
                        }
                    }
                    arrayListR = arrayList;
                }
                z8 = false;
                bfVar.Z(false);
                if (serverToolApproval.C) {
                    bfVar.CD(1804804261);
                    f07.bs.D(hnVarT.B, (p69.g) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.L(hnVarT) | bfVar.N(arrayListR), new g(mmVar, hnVarT, arrayListR)), bfVar, 0);
                } else {
                    bfVar.CD(114499473);
                }
                bfVar.Z(false);
                if (hnVarT.B45()) {
                    strX = strX + "#" + jLongValue;
                }
                nf nfVarW = bd1Var.W(hnVarT);
                p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.L(jVar), new hl(jVar, (byte) 3));
                if (gsVar == null) {
                    bfVar.CD(115007562);
                    bfVar.Z(false);
                    dVarG = null;
                } else {
                    bfVar.CD(115007563);
                    dVarG = i9.k.G(-2033268126, new d48.f(gsVar, (byte) 24), bfVar);
                    bfVar.Z(false);
                }
                boolean z12 = false;
                if (!serverToolApproval.C) {
                    int i24 = f8Var.C().M6;
                    if (e19.cg.W(mmVar, hnVarT)) {
                        i24 = 2;
                    }
                    if (rt.BS(hnVarT, i24, gsVar != null || ((hjVarB50 = hnVarT.B50()) != null && hjVarB50.B40()))) {
                        z12 = true;
                    }
                }
                rt.S(hnVarT, strX, nfVarW, arrayListR, gVar, bVar4, z11, gzVarH, dVarG, z12, bfVar, 0, 0);
                bfVar.Z(false);
            }
            bfVar.Z(z8);
        }
        bfVar.Z(false);
    }

    public static final void G(ChatScreenModalBottomSheetDestination.ToolApproval toolApproval, mm mmVar, boolean z, p69.b bVar, h9.bf bfVar) {
        boolean zBX;
        if (toolApproval.K) {
            bfVar.CD(-385738237);
            zBX = j78.c0.BX(bfVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(927017778);
            bfVar.Z(false);
            zBX = false;
        }
        f07.bs.D(toolApproval.F, (p69.g) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.N(toolApproval) | bfVar.M(zBX), new h(mmVar, toolApproval, zBX)), bfVar, 0);
        j77.f7.K(toolApproval.F, toolApproval.D, toolApproval.C, toolApproval.H, zBX, toolApproval.J, (p69.g) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.N(toolApproval) | bfVar.L(bVar), new e0.cv(mmVar, toolApproval, bVar, (byte) 4)), bVar, H(toolApproval, mmVar.WM, z, bfVar, 8), bfVar, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final gz H(ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination, bg6 bg6Var, boolean z, h9.bf bfVar, int i) {
        boolean z8;
        Object[] objArr = {chatScreenModalBottomSheetDestination};
        if (((i & 112) ^ 48) <= 32 || !bfVar.L(bg6Var)) {
            z8 = (i & 48) == 32;
        }
        boolean z10 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.M(z)) && (i & 384) != 256) {
            z10 = false;
        }
        return (gz) j3.b.H(objArr, (p69.b) g51.r.C(bfVar, z10 | z8, new e00.b7(bg6Var, z, (byte) 0)), bfVar, 0);
    }
}
