package com.anthropic.claude.chat.bottomsheet;

import c70.ph;
import c70.pt;
import c70.sm;
import com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d55.lm;
import d72.nv;
import d98.bb1;
import d98.bb2;
import d98.bg5;
import d98.bg6;
import d98.df5;
import d98.dq8;
import d98.v6;
import d98.xj;
import d98.zk;
import d98.zr;
import d98.zs;
import e81.jh;
import h14.h8;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class bh {
    public static final void B(final bg6 bg6Var, final bb2 bb2Var, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        l08.j jVar2 = bb2Var.C;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1503853787);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(bg6Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(bb2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(bVar3) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            boolean z = (i24 & 112) == 32;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (z || objBV == bsVar) {
                objBV = new v6(bb2Var, (byte) 8);
                bfVar.CQ(objBV);
            }
            if (k67.bc_.N(jVar2, (p69.b) objBV, bfVar)) {
                bfVar.CD(-503490499);
                bfVar.Z(false);
                final jh jhVar = (jh) g17.b.C(jh.class, bfVar);
                final c68.b1 b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                final p69.b bVar4 = (p69.b) bfVar.Q(h8.B);
                final p69.g gVarG = G(bfVar);
                final k51.bk bkVar = (k51.bk) bfVar.Q(k51.bl.B);
                final l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
                final h9.c6 c6VarBS = h9.j.BS(Boolean.valueOf(k67.bc_.M(bfVar)), bfVar);
                final m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
                Object objBV2 = bfVar.BV();
                if (objBV2 == bsVar) {
                    objBV2 = new e00.cq((byte) 1);
                    bfVar.CQ(objBV2);
                }
                i36.bj.J(jVar2, "chat.file_sheet", null, null, (p69.g) objBV2, i9.k.G(-1483615726, new p69.l() { // from class: e00.d7
                    /* JADX WARN: Code duplicated, block: B:118:0x043e  */
                    /* JADX WARN: Code duplicated, block: B:126:0x0576  */
                    /* JADX WARN: Code duplicated, block: B:141:0x05ed  */
                    /* JADX WARN: Code duplicated, block: B:160:0x0659  */
                    /* JADX WARN: Code duplicated, block: B:71:0x02ed  */
                    /* JADX WARN: Code duplicated, block: B:86:0x036f  */
                    @Override // p69.l
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        h9.cj cjVarB7;
                        String strF;
                        boolean z8;
                        boolean z10;
                        boolean z11;
                        h35.c2 c2VarD;
                        h35.c2 c2VarD2;
                        g92.t tVarX;
                        boolean z12;
                        boolean z13;
                        boolean z14;
                        ChatScreenFileSheetDestination chatScreenFileSheetDestination = (ChatScreenFileSheetDestination) obj2;
                        h9.m mVar2 = (h9.m) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        int iH7 = g51.d.H7(mVar2, chatScreenFileSheetDestination, iIntValue, iIntValue);
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        if (bfVar2.C1((iH7 & 145) != 144, iH7 & 1)) {
                            bb2 bb2Var2 = bb2Var;
                            l08.j jVar3 = bb2Var2.C;
                            ChatScreenFileSheetDestination.Closed closed = ChatScreenFileSheetDestination.Closed.INSTANCE;
                            l01.bn.B(jVar3, closed, bfVar2, 48);
                            if (chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.OpenFile) {
                                bfVar2.CD(174458865);
                                cjVarB7 = k67.bc_.B7(bfVar2);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(1113293387);
                                bfVar2.Z(false);
                                cjVarB7 = null;
                            }
                            l4.c cVar2 = cVar;
                            p69.b bVar5 = (p69.b) g51.r.C(bfVar2, bfVar2.N(cVar2) | bfVar2.L(cjVarB7), new d8(cVar2, cjVarB7, (byte) 0));
                            h9.c6 c6Var = c6VarBS;
                            p69.b bVar6 = (p69.b) g51.r.C(bfVar2, bfVar2.L(c6Var) | bfVar2.L(bVar5), new d37.bf(bVar5, c6Var, (byte) 14));
                            p69.b bVar7 = bVar;
                            p69.b bVar8 = (p69.b) g51.r.C(bfVar2, bfVar2.L(bVar7) | bfVar2.L(bb2Var2), new bb1((byte) 3, bb2Var2, bVar7));
                            bg6 bg6Var2 = bg6Var;
                            c68.b1 b1Var2 = b1Var;
                            p69.b bVar9 = bVar2;
                            p69.b bVar10 = bVar3;
                            d93.h hVar = new d93.h(bg6Var2, b1Var2, bVar9, bb2Var2, bVar10, (byte) 1);
                            if (chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.SentPdf) {
                                strF = ((ChatScreenFileSheetDestination.SentPdf) chatScreenFileSheetDestination).B38().B38().B;
                            } else if (chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.SentBlob) {
                                strF = ((ChatScreenFileSheetDestination.SentBlob) chatScreenFileSheetDestination).B38().BW().B38();
                            } else {
                                if (chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.OfficeFile) {
                                    String strB38 = ((ChatScreenFileSheetDestination.OfficeFile) chatScreenFileSheetDestination).BW().B38();
                                    k32.cp cpVarB = strB38 != null ? k32.cp.B(strB38) : null;
                                    if (!com.anthropic.claude.chat.bottomsheet.b8.C(chatScreenFileSheetDestination)) {
                                        cpVarB = null;
                                    }
                                    if (cpVarB != null) {
                                        strF = cpVarB.F();
                                    }
                                } else if (!chatScreenFileSheetDestination.equals(closed) && !(chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.TextFile) && !(chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.Pdf) && !(chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.Media) && !(chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.SheetBesideTheChat)) {
                                    o80.k.X();
                                    return null;
                                }
                                strF = null;
                            }
                            p69.b bVar11 = bVar4;
                            if (strF == null) {
                                bfVar2.CD(1114496776);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(1114496777);
                                boolean zH = bb2Var2.H(bVar11);
                                d73.b4 b4Var = new d73.b4(56, (String) bg6Var2.B.CM, strF, "", null);
                                if (!zH) {
                                    b4Var = null;
                                }
                                com.anthropic.claude.chat.bottomsheet.bh.D(bg6Var2, b4Var, bfVar2, 0);
                                bfVar2.Z(false);
                            }
                            int iL = zs.L(chatScreenFileSheetDestination);
                            j6.s sVar = j6.s.CF;
                            k51.bk bkVar2 = bkVar;
                            e81.jh jhVar2 = jhVar;
                            p69.g gVar = gVarG;
                            h9.bs bsVar2 = h9.l.B;
                            switch (iL) {
                                case 0:
                                case 1:
                                    bfVar2.CD(174510486);
                                    bfVar2.Z(false);
                                    break;
                                case 2:
                                    bfVar2.CD(1115110081);
                                    int i39 = iH7 & 112;
                                    if (i39 != 32) {
                                        z8 = false;
                                        if ((iH7 & 64) != 0 && bfVar2.N(chatScreenFileSheetDestination)) {
                                            z8 = true;
                                        }
                                    } else {
                                        z8 = true;
                                    }
                                    p69.g gVar2 = (p69.g) g51.r.C(bfVar2, z8, new dq8(chatScreenFileSheetDestination, (byte) 7));
                                    l01.bd bdVar = (l01.bd) bfVar2.Q(l01.bf.B);
                                    boolean zL = bfVar2.L(gVar2);
                                    Object objBV3 = bfVar2.BV();
                                    if (zL || objBV3 == bsVar2) {
                                        objBV3 = new xj(gVar2, (byte) 1);
                                        bfVar2.CQ(objBV3);
                                    }
                                    com.anthropic.claude.chat.bottomsheet.dq dqVar = (com.anthropic.claude.chat.bottomsheet.dq) l01.b.Q(p70.b8.B(com.anthropic.claude.chat.bottomsheet.ds.class), l01.b.L(p70.b8.B(com.anthropic.claude.chat.bottomsheet.ds.class)), null, (p69.g) objBV3, bfVar2, 4);
                                    l58.n nVarD = bdVar.B.D();
                                    boolean zN = bfVar2.N(dqVar) | bfVar2.N(bdVar);
                                    Object objBV4 = bfVar2.BV();
                                    if (zN || objBV4 == bsVar2) {
                                        objBV4 = new d37.hz(dqVar, bdVar, (byte) 26);
                                        bfVar2.CQ(objBV4);
                                    }
                                    h9.j.H(dqVar, nVarD, (p69.g) objBV4, bfVar2);
                                    com.anthropic.claude.chat.bottomsheet.ds dsVar = (com.anthropic.claude.chat.bottomsheet.ds) dqVar;
                                    if (i39 != 32) {
                                        z10 = false;
                                        if ((iH7 & 64) != 0 && bfVar2.N(chatScreenFileSheetDestination)) {
                                            z10 = true;
                                        }
                                    } else {
                                        z10 = true;
                                    }
                                    boolean zL2 = bfVar2.L(bg6Var2) | z10;
                                    Object objBV5 = bfVar2.BV();
                                    if (zL2 || objBV5 == bsVar2) {
                                        objBV5 = new d9(chatScreenFileSheetDestination, bg6Var2, (byte) 0);
                                        bfVar2.CQ(objBV5);
                                    }
                                    b09.t tVarBQ = nv.BQ((p69.b) objBV5, bfVar2);
                                    boolean zL3 = bfVar2.L(dsVar);
                                    Object objBV6 = bfVar2.BV();
                                    if (zL3 || objBV6 == bsVar2) {
                                        objBV6 = h9.j.BH(Boolean.FALSE);
                                        bfVar2.CQ(objBV6);
                                    }
                                    h9.c6 c6Var2 = (h9.c6) objBV6;
                                    h35.c3 c3Var = bb2Var2.W;
                                    ChatScreenFileSheetDestination.TextFile textFile = (ChatScreenFileSheetDestination.TextFile) dsVar.C();
                                    boolean zH2 = bb2Var2.H(bVar11);
                                    d73.h hVarB39 = textFile.B39();
                                    if (hVarB39 == null || !zH2) {
                                        hVarB39 = null;
                                    }
                                    com.anthropic.claude.chat.bottomsheet.bh.D(bg6Var2, hVarB39, bfVar2, 0);
                                    bg5 bg5Var = bg6Var2.G;
                                    h36.bz bzVarCN = d74.bm.CN(bg6Var2, ((ChatScreenFileSheetDestination.TextFile) dsVar.B()).B39(), bfVar2, 0);
                                    Boolean boolValueOf = Boolean.valueOf(zH2);
                                    if (i39 != 32) {
                                        z11 = false;
                                        if ((iH7 & 64) != 0 && bfVar2.N(chatScreenFileSheetDestination)) {
                                            z11 = true;
                                        }
                                    } else {
                                        z11 = true;
                                    }
                                    h9.j.M(chatScreenFileSheetDestination, boolValueOf, dsVar, tVarBQ, (p69.j) g51.r.C(bfVar2, bfVar2.N(dsVar) | z11 | bfVar2.L(bg6Var2) | bfVar2.L(c6Var2) | bfVar2.L(c3Var) | bfVar2.L(bVar5) | bfVar2.N(bkVar2) | bfVar2.N(jhVar2) | bfVar2.L(bb2Var2) | bfVar2.L(gVar) | bfVar2.M(zH2) | bfVar2.N(tVarBQ), new com.anthropic.claude.chat.bottomsheet.bg(chatScreenFileSheetDestination, zH2, bg6Var2, tVarBQ, dsVar, c3Var, bVar5, bkVar2, c6Var2, jhVar2, bb2Var2, gVar)), bfVar2);
                                    com.anthropic.claude.chat.bottomsheet.bh.C(dsVar, bg6Var2, bfVar2, 0);
                                    k26.bb bbVarBW = textFile.BW();
                                    e81.h3 h3VarF = bg6Var2.F(textFile.VZ(), textFile.HX());
                                    boolean z15 = bg6Var2.H;
                                    String strB = textFile.B39() != null ? bg5Var.B(textFile.BW()) : null;
                                    ChatScreenFileSheetDestination.TextFile textFile2 = (ChatScreenFileSheetDestination.TextFile) chatScreenFileSheetDestination;
                                    h35.bp bpVarF = com.anthropic.claude.chat.bottomsheet.bh.F(bg5Var.F, textFile2.BW().getKey(), (l07.f) chatScreenFileSheetDestination, textFile2.B39(), bg6Var2, b1Var2, bVar9, c3Var, bVar10, bfVar2, ((iH7 << 3) & 896) | 8, 512);
                                    h36.c5 c5Var = new h36.c5(bzVarCN);
                                    d73.h hVarB310 = ((ChatScreenFileSheetDestination.TextFile) dsVar.B()).B39();
                                    if (hVarB310 == null) {
                                        bfVar2.CD(1120169435);
                                        bfVar2.Z(false);
                                        c2VarD = null;
                                    } else {
                                        bfVar2.CD(1120169436);
                                        c2VarD = lv.D(bg6Var2, hVarB310, ((ChatScreenFileSheetDestination.TextFile) dsVar.B()).VZ(), pt.TEXT, null, bfVar2, 3072, 16);
                                        bfVar2.Z(false);
                                    }
                                    d73.h hVarB311 = ((ChatScreenFileSheetDestination.TextFile) dsVar.B()).B39();
                                    if (hVarB311 == null) {
                                        bfVar2.CD(1120343221);
                                        bfVar2.Z(false);
                                        c2VarD2 = null;
                                    } else {
                                        bfVar2.CD(1120343222);
                                        c2VarD2 = lv.D(bg6Var2, hVarB311, ((ChatScreenFileSheetDestination.TextFile) dsVar.B()).VZ(), pt.NO_PREVIEW, null, bfVar2, 3072, 16);
                                        bfVar2.Z(false);
                                    }
                                    d73.h hVarB = com.anthropic.claude.chat.bottomsheet.n.B(dsVar);
                                    if (hVarB == null) {
                                        bfVar2.CD(1120520014);
                                        tVarX = null;
                                    } else {
                                        bfVar2.CD(1120520015);
                                        tVarX = com.anthropic.claude.chat.bottomsheet.q.X(hVarB, ph.ASSISTANT_MESSAGE_FILE_TEXT_PREVIEW, bfVar2, 48);
                                    }
                                    bfVar2.Z(false);
                                    h36.b.L(bbVarBW, h3VarF, h34.w.CG, (p69.b) g51.r.C(bfVar2, bfVar2.L(bVar7) | bfVar2.L(bb2Var2), new bb1((byte) 4, bb2Var2, bVar7)), k1.d.N(sVar, (p69.g) g51.r.C(bfVar2, bfVar2.L(c6Var2), new d77.bj(c6Var2, (byte) 25))), z15, strB, bpVarF, c5Var, c2VarD, c2VarD2, null, null, tVarX, null, (p69.g) ((p70.m) g51.r.C(bfVar2, bfVar2.N(dsVar), new zk(dsVar, (byte) 22))), !dsVar.D(), bfVar2, 384, 0, 22528);
                                    bfVar2.Z(false);
                                    break;
                                case 3:
                                    bfVar2.CD(1121514123);
                                    p69.j jVarBK = h36.b.BK(jhVar2, bfVar2);
                                    int i100 = iH7 & 112;
                                    if (i100 != 32) {
                                        z12 = false;
                                        if ((iH7 & 64) != 0 && bfVar2.N(chatScreenFileSheetDestination)) {
                                            z12 = true;
                                        }
                                    } else {
                                        z12 = true;
                                    }
                                    p69.g gVar3 = (p69.g) g51.r.C(bfVar2, bfVar2.L(jVarBK) | z12 | bfVar2.L(bg6Var2), new e0.cv(chatScreenFileSheetDestination, jVarBK, bg6Var2, (byte) 10));
                                    l01.bd bdVar2 = (l01.bd) bfVar2.Q(l01.bf.B);
                                    boolean zL4 = bfVar2.L(gVar3);
                                    Object objBV7 = bfVar2.BV();
                                    if (zL4 || objBV7 == bsVar2) {
                                        objBV7 = new xj(gVar3, (byte) 2);
                                        bfVar2.CQ(objBV7);
                                    }
                                    com.anthropic.claude.chat.bottomsheet.dq dqVar2 = (com.anthropic.claude.chat.bottomsheet.dq) l01.b.Q(p70.b8.B(com.anthropic.claude.chat.bottomsheet.dr.class), l01.b.L(p70.b8.B(com.anthropic.claude.chat.bottomsheet.dr.class)), null, (p69.g) objBV7, bfVar2, 4);
                                    l58.n nVarD2 = bdVar2.B.D();
                                    boolean zN2 = bfVar2.N(dqVar2) | bfVar2.N(bdVar2);
                                    Object objBV8 = bfVar2.BV();
                                    if (zN2 || objBV8 == bsVar2) {
                                        objBV8 = new d37.hz(dqVar2, bdVar2, (byte) 26);
                                        bfVar2.CQ(objBV8);
                                    }
                                    h9.j.H(dqVar2, nVarD2, (p69.g) objBV8, bfVar2);
                                    com.anthropic.claude.chat.bottomsheet.dr drVar = (com.anthropic.claude.chat.bottomsheet.dr) dqVar2;
                                    if (i100 != 32) {
                                        z13 = false;
                                        if ((iH7 & 64) != 0 && bfVar2.N(chatScreenFileSheetDestination)) {
                                            z13 = true;
                                        }
                                    } else {
                                        z13 = true;
                                    }
                                    boolean zL5 = bfVar2.L(bg6Var2) | z13;
                                    Object objBV9 = bfVar2.BV();
                                    if (zL5 || objBV9 == bsVar2) {
                                        objBV9 = new d9(chatScreenFileSheetDestination, bg6Var2, (byte) 1);
                                        bfVar2.CQ(objBV9);
                                    }
                                    b09.t tVarBQ2 = nv.BQ((p69.b) objBV9, bfVar2);
                                    boolean zL6 = bfVar2.L(drVar);
                                    Object objBV10 = bfVar2.BV();
                                    if (zL6 || objBV10 == bsVar2) {
                                        objBV10 = h9.j.BH(Boolean.FALSE);
                                        bfVar2.CQ(objBV10);
                                    }
                                    h9.c6 c6Var3 = (h9.c6) objBV10;
                                    boolean zL7 = bfVar2.L(drVar);
                                    Object objBV11 = bfVar2.BV();
                                    if (zL7 || objBV11 == bsVar2) {
                                        objBV11 = h9.j.BH(Boolean.FALSE);
                                        bfVar2.CQ(objBV11);
                                    }
                                    h9.c6 c6Var4 = (h9.c6) objBV11;
                                    boolean zL8 = bfVar2.L(drVar);
                                    Object objBV12 = bfVar2.BV();
                                    if (zL8 || objBV12 == bsVar2) {
                                        objBV12 = h9.j.BH(new c72.c3((byte) 16));
                                        bfVar2.CQ(objBV12);
                                    }
                                    h9.c6 c6Var5 = (h9.c6) objBV12;
                                    boolean zL9 = bfVar2.L(drVar);
                                    Object objBV13 = bfVar2.BV();
                                    if (zL9 || objBV13 == bsVar2) {
                                        objBV13 = h9.j.BH(new d99.c((byte) 18));
                                        bfVar2.CQ(objBV13);
                                    }
                                    h9.c6 c6Var6 = (h9.c6) objBV13;
                                    h35.c3 c3Var2 = bb2Var2.W;
                                    ChatScreenFileSheetDestination.OfficeFile officeFile = (ChatScreenFileSheetDestination.OfficeFile) drVar.C();
                                    h9.j.R((p69.b) g51.r.C(bfVar2, bfVar2.N(drVar) | bfVar2.N(officeFile), new df5(drVar, officeFile, (byte) 18)), bfVar2);
                                    boolean zH3 = bb2Var2.H(bVar11);
                                    d73.h hVarB38 = officeFile.B38();
                                    if (hVarB38 == null || !zH3) {
                                        hVarB38 = null;
                                    }
                                    com.anthropic.claude.chat.bottomsheet.bh.D(bg6Var2, hVarB38, bfVar2, 0);
                                    Boolean boolValueOf2 = Boolean.valueOf(zH3);
                                    if (i100 != 32) {
                                        z14 = false;
                                        if ((iH7 & 64) != 0 && bfVar2.N(chatScreenFileSheetDestination)) {
                                            z14 = true;
                                        }
                                    } else {
                                        z14 = true;
                                    }
                                    boolean zN3 = bfVar2.N(drVar) | z14 | bfVar2.L(bg6Var2) | bfVar2.L(c6Var4) | bfVar2.L(c6Var5) | bfVar2.L(c6Var3) | bfVar2.L(bVar6);
                                    m4.dt dtVar2 = dtVar;
                                    h9.j.M(chatScreenFileSheetDestination, boolValueOf2, drVar, tVarBQ2, (p69.j) g51.r.C(bfVar2, zN3 | bfVar2.L(dtVar2) | bfVar2.L(c3Var2) | bfVar2.L(bVar5) | bfVar2.L(c6Var6) | bfVar2.N(bkVar2) | bfVar2.N(jhVar2) | bfVar2.L(bb2Var2) | bfVar2.L(gVar) | bfVar2.M(zH3) | bfVar2.N(tVarBQ2), new com.anthropic.claude.chat.bottomsheet.bc_(chatScreenFileSheetDestination, zH3, bg6Var2, tVarBQ2, drVar, bVar6, dtVar2, c3Var2, bVar5, bkVar2, c6Var4, c6Var5, c6Var3, c6Var6, jhVar2, bb2Var2, gVar)), bfVar2);
                                    com.anthropic.claude.chat.bottomsheet.bh.C(drVar, bg6Var2, bfVar2, 0);
                                    com.anthropic.claude.chat.bottomsheet.q.C(com.anthropic.claude.chat.bottomsheet.m.B(officeFile), bg6Var2, (p69.b) g51.r.C(bfVar2, bfVar2.L(bVar7) | bfVar2.L(bb2Var2), new bb1((byte) 1, bb2Var2, bVar7)), k1.d.N(sVar, (p69.g) g51.r.C(bfVar2, bfVar2.L(c6Var3), new d77.bj(c6Var3, (byte) 22))), !drVar.D(), k1.d.N(sVar, (p69.g) g51.r.C(bfVar2, bfVar2.L(c6Var4), new d77.bj(c6Var4, (byte) 26))), (p69.g) g51.r.C(bfVar2, bfVar2.L(c6Var5), new d77.bj(c6Var5, (byte) 23)), (p69.g) g51.r.C(bfVar2, bfVar2.L(c6Var6), new d77.bj(c6Var6, (byte) 24)), new c27.b0((Object) bg6Var2, (Object) chatScreenFileSheetDestination, (Object) b1Var2, (Object) bVar9, (Object) c3Var2, (Object) bVar10, (byte) 12), bfVar2, 24576, 0);
                                    bfVar2.Z(false);
                                    break;
                                case 4:
                                    bfVar2.CD(1128677758);
                                    boolean zH4 = bb2Var2.H(bVar11);
                                    ChatScreenFileSheetDestination.Pdf pdf = (ChatScreenFileSheetDestination.Pdf) chatScreenFileSheetDestination;
                                    d73.h hVarBW = pdf.BW();
                                    if (!zH4) {
                                        hVarBW = null;
                                    }
                                    com.anthropic.claude.chat.bottomsheet.bh.D(bg6Var2, hVarBW, bfVar2, 0);
                                    com.anthropic.claude.chat.bottomsheet.q.K(com.anthropic.claude.chat.bottomsheet.r.B(pdf), bg6Var2, (p69.b) g51.r.C(bfVar2, bfVar2.L(bVar7) | bfVar2.L(bb2Var2), new bb1((byte) 2, bb2Var2, bVar7)), com.anthropic.claude.chat.bottomsheet.q.V(com.anthropic.claude.chat.bottomsheet.r.B(pdf), bg6Var2, bfVar2, 0), com.anthropic.claude.chat.bottomsheet.bh.F(bg6Var2.G.F, pdf.BW().HP(((g66.bg) bg6Var2.B.CG).F), (l07.f) chatScreenFileSheetDestination, pdf.BW(), bg6Var2, b1Var2, bVar9, bb2Var2.W, bVar10, bfVar2, 805306376 | ((iH7 << 3) & 896), 0), bfVar2, 200704, 0);
                                    bfVar2.Z(false);
                                    break;
                                case 5:
                                    bfVar2.CD(1129728720);
                                    ChatScreenFileSheetDestination.Media media = (ChatScreenFileSheetDestination.Media) chatScreenFileSheetDestination;
                                    d73.h hVarBW2 = media.B38().BW();
                                    d73.h hVar2 = hVarBW2;
                                    if (bVar11.invoke() == null) {
                                        hVar2 = null;
                                    }
                                    com.anthropic.claude.chat.bottomsheet.bh.D(bg6Var2, hVar2, bfVar2, 0);
                                    ChatScreenModalBottomSheetDestination.PreviewMedia previewMediaB38 = media.B38();
                                    g37.j jVar4 = (g37.j) g17.b.C(g37.j.class, bfVar2);
                                    Object objBV14 = bfVar2.BV();
                                    if (objBV14 == bsVar2) {
                                        objBV14 = h9.j.B0(bfVar2);
                                        bfVar2.CQ(objBV14);
                                    }
                                    j81.bf bfVarT = com.anthropic.claude.chat.bottomsheet.q.T(media.B38(), bg6Var2, bfVar2, 0);
                                    h35.c3 c3Var3 = bb2Var2.W;
                                    int i101 = ChatScreenFileSheetDestination.Media.JX;
                                    com.anthropic.claude.chat.bottomsheet.q.H(previewMediaB38, bg6Var2, bVar8, jVar4, (p90.b8) objBV14, bfVarT, com.anthropic.claude.chat.bottomsheet.bh.F(bg6Var2.G.G, hVarBW2.HP(((g66.bg) bg6Var2.B.CG).F), (l07.f) chatScreenFileSheetDestination, hVarBW2, bg6Var2, b1Var2, bVar9, c3Var3, bVar10, bfVar2, 805306376 | ((iH7 << 3) & 896), 0), bfVar2, 262144);
                                    bfVar2.Z(false);
                                    break;
                                case 6:
                                    bfVar2.CD(175016087);
                                    com.anthropic.claude.chat.bottomsheet.q.D(((ChatScreenFileSheetDestination.SentPdf) chatScreenFileSheetDestination).B38(), bg6Var2, bVar8, new d77.c4(hVar, bg6Var2, chatScreenFileSheetDestination, (byte) 24), bfVar2, 0, 0);
                                    bfVar2.Z(false);
                                    break;
                                case 7:
                                    bfVar2.CD(175024642);
                                    com.anthropic.claude.chat.bottomsheet.q.C(com.anthropic.claude.chat.bottomsheet.m.C(((ChatScreenFileSheetDestination.SentBlob) chatScreenFileSheetDestination).B38()), bg6Var2, bVar8, null, false, null, null, null, new c1((Object) hVar, bg6Var2, (Object) chatScreenFileSheetDestination, (byte) 4), bfVar2, 0, 504);
                                    bfVar2.Z(false);
                                    break;
                                default:
                                    throw d37.b5.W(174523010, false, bfVar2);
                            }
                        } else {
                            bfVar2.C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar), bfVar, 221232, 12);
            } else {
                bfVar.CD(-503552964);
                i36.bj.B(ChatScreenFileSheetDestination.Closed.INSTANCE, bfVar, 6);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: e00.d5
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).intValue();
                                int iC2 = h9.j.C2(i39 | 1);
                                com.anthropic.claude.chat.bottomsheet.bh.B(bg6Var, bb2Var, bVar, bVar2, bVar3, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).intValue();
                                int iC3 = h9.j.C2(i39 | 1);
                                com.anthropic.claude.chat.bottomsheet.bh.B(bg6Var, bb2Var, bVar, bVar2, bVar3, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: e00.d5
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).intValue();
                            int iC2 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.chat.bottomsheet.bh.B(bg6Var, bb2Var, bVar, bVar2, bVar3, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            int iC3 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.chat.bottomsheet.bh.B(bg6Var, bb2Var, bVar, bVar2, bVar3, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void C(final dq dqVar, final bg6 bg6Var, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1962472272);
        if (g51.d.J6(bfVar, g51.d.V(bfVar, bg6Var, i, g51.d.H4(bfVar, dqVar, i, i)))) {
            ChatScreenFileSheetDestination.OpenFile openFileG = dqVar.G();
            if (openFileG == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: e00.d6
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        bg6 bg6Var2 = bg6Var;
                        com.anthropic.claude.chat.bottomsheet.dq dqVar2 = dqVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                com.anthropic.claude.chat.bottomsheet.bh.C(dqVar2, bg6Var2, mVar2, h9.j.C2(i24 | 1));
                                break;
                            case 1:
                                com.anthropic.claude.chat.bottomsheet.bh.C(dqVar2, bg6Var2, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                com.anthropic.claude.chat.bottomsheet.bh.C(dqVar2, bg6Var2, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                String strB38 = openFileG.BW().B38();
                if (strB38 == null) {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b44 = 1;
                    jVar = new p69.j() { // from class: e00.d6
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b410 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            bg6 bg6Var2 = bg6Var;
                            com.anthropic.claude.chat.bottomsheet.dq dqVar2 = dqVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b410) {
                                case 0:
                                    com.anthropic.claude.chat.bottomsheet.bh.C(dqVar2, bg6Var2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                case 1:
                                    com.anthropic.claude.chat.bottomsheet.bh.C(dqVar2, bg6Var2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.chat.bottomsheet.bh.C(dqVar2, bg6Var2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    h35.b7.S(bg6Var.F(openFileG.VZ(), openFileG.HX()), strB38, "blob", null, bfVar, 384);
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 2;
            jVar = new p69.j() { // from class: e00.d6
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    bg6 bg6Var2 = bg6Var;
                    com.anthropic.claude.chat.bottomsheet.dq dqVar2 = dqVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.chat.bottomsheet.bh.C(dqVar2, bg6Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        case 1:
                            com.anthropic.claude.chat.bottomsheet.bh.C(dqVar2, bg6Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            com.anthropic.claude.chat.bottomsheet.bh.C(dqVar2, bg6Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void D(bg6 bg6Var, d73.h hVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1301815576);
        int iV = g51.d.V(bfVar, bg6Var, i, g51.d.F(bfVar, hVar, i, i));
        if (g51.d.J6(bfVar, iV)) {
            h9.j.J(hVar, (p69.g) g51.r.C(bfVar, g51.r.D(iV, 36), new zr(hVar, bg6Var, (byte) 28)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.b1(hVar, bg6Var, i, (byte) 1);
        }
    }

    public static final h35.bp F(h35.bd bdVar, String str, l07.f fVar, d73.h hVar, bg6 bg6Var, c68.b1 b1Var, p69.b bVar, h35.c3 c3Var, p69.b bVar2, h9.bf bfVar, int i, int i24) {
        h23.bl blVarD;
        Boolean bool = Boolean.TRUE;
        if ((i24 & 512) != 0) {
            bool = null;
        }
        h35.bg bgVar = new h35.bg("chat", str);
        sm smVar = bg6Var.J;
        boolean z = true;
        if ((((i & 7168) ^ 3072) <= 2048 || !bfVar.L(hVar)) && (i & 3072) != 2048) {
            z = false;
        }
        p69.b bVar3 = (p69.b) g51.r.C(bfVar, z, new e00.c7(hVar, (byte) 1));
        boolean z8 = true;
        if ((((458752 & i) ^ 196608) <= 131072 || !bfVar.N(b1Var)) && (i & 196608) != 131072) {
            z8 = false;
        }
        h35.bk bkVarBF = h35.b7.BF(bdVar, bgVar, fVar, smVar, bVar3, (p69.g) g51.r.C(bfVar, z8, new d48.dd(b1Var, (byte) 6)), null, bVar, bool, c3Var, bfVar, (i & 1879048192) | (i & 14) | 8 | (i & 896) | ((i << 3) & 29360128), 320);
        p69.b bVar4 = (p69.b) bVar2.invoke();
        if (bVar4 == null) {
            bfVar.CD(1751382730);
            blVarD = null;
        } else {
            bfVar.CD(1751382731);
            blVarD = l.D(bVar4, bfVar);
        }
        bfVar.Z(false);
        return h35.b7.BZ(bkVarBF, blVarD);
    }

    public static final p69.g G(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h9.j.BH(null);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        p51.k kVar = (p51.k) c6Var.getValue();
        if (kVar == null) {
            bfVar.CD(939518623);
            bfVar.Z(false);
        } else {
            bfVar.CD(939518624);
            int iIntValue = ((Number) kVar.CF).intValue();
            String str = (String) kVar.CG;
            k61.h hVarBJ = k26.h.BJ(bfVar);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141358, new Object[]{str}, bfVar);
            Integer numValueOf = Integer.valueOf(iIntValue);
            boolean zL = bfVar.L(hVarBJ) | bfVar.L(strT);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new lm(hVarBJ, strT, (byte) 1);
                bfVar.CQ(objBV2);
            }
            h9.j.L(bfVar, numValueOf, (p69.j) objBV2);
            bfVar.Z(false);
        }
        Object objBV3 = bfVar.BV();
        if (objBV3 == bsVar) {
            objBV3 = new d37.bq(c6Var, (byte) 21);
            bfVar.CQ(objBV3);
        }
        return (p69.g) objBV3;
    }
}
