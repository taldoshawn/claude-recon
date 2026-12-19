package com.anthropic.claude.chat.bottomsheet;

import c84.g6;
import d72.nh;
import d72.nt;
import d98.bb2;
import d98.bg6;
import d98.d05;
import d98.d07;
import d98.ds6;
import d98.lf;
import d98.m9;
import d98.mm;
import d98.zv;
import e00.fm;
import e00.fw;
import e00.gd;
import e00.jd;
import e00.l3;
import e00.l4;
import e00.l5;
import e00.lw;
import e00.lx;
import e32.k0;
import e32.k7;
import e89.qs;
import h34.g9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k09.lq;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fl {
    public static final q09.d B = q10.b.C(g51.p.B(c84.cr.class));

    public static final void B(ChatScreenModalBottomSheetDestination.PreviewAttachment previewAttachment, mm mmVar, k0 k0Var, p69.b bVar, h9.bf bfVar) {
        Object next;
        Iterator it = k0Var.TG().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!((e32.bn) next).B.B17().D().equals(previewAttachment.B));
        e32.bn bnVar = (e32.bn) next;
        g6 g6Var = null;
        if (bnVar != null) {
            e38.bq bqVar = bnVar.B;
            e38.b7 b7Var = bqVar instanceof e38.b7 ? (e38.b7) bqVar : null;
            if (b7Var != null) {
                g6Var = b7Var.JZ;
            }
        }
        h9.j.L(bfVar, g6Var, (p69.j) g51.r.C(bfVar, bfVar.L(g6Var) | bfVar.L(bVar), new fd(g6Var, bVar)));
        if (g6Var == null) {
            bfVar.CD(-828472458);
            bfVar.Z(false);
        } else {
            bfVar.CD(-828705981);
            h36.b.K(g6Var, g6Var.C, mmVar.WM.F(false, null), bVar, null, bfVar, 0, 16);
            bfVar.Z(false);
        }
    }

    public static final void C(ChatScreenModalBottomSheetDestination.PreviewImage previewImage, mm mmVar, l08.j jVar, boolean z, k0 k0Var, p69.b bVar, p69.b bVar2, h9.bf bfVar) {
        p69.g gVar;
        g9 g9Var = (g9) g17.b.C(g9.class, bfVar);
        boolean zL = bfVar.L(previewImage);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = p52.v.S(previewImage.B38());
            bfVar.CQ(objBV);
        }
        List list = (List) objBV;
        boolean z8 = previewImage.F;
        if (!k0Var.RX() || k7.V(mmVar.W6.F())) {
            bfVar.CD(906364662);
            bfVar.Z(false);
            gVar = null;
        } else {
            bfVar.CD(906136596);
            gVar = (p69.g) g51.r.C(bfVar, bfVar.N(jVar) | bfVar.N(previewImage) | bfVar.N(k0Var), new e0.cv(jVar, previewImage, k0Var, (byte) 16));
            bfVar.Z(false);
        }
        q.F(list, 0, z8, z, gVar, mmVar.WM, bVar, bVar2, g9Var, bfVar, 48);
    }

    public static final void D(ChatScreenModalBottomSheetDestination.PreviewImages previewImages, mm mmVar, l08.j jVar, boolean z, k0 k0Var, p69.b bVar, p69.b bVar2, h9.bf bfVar) {
        p69.g gVar;
        g9 g9Var = (g9) g17.b.C(g9.class, bfVar);
        List list = previewImages.B;
        int i = previewImages.C;
        if (!k0Var.RX() || k7.V(mmVar.W6.F())) {
            bfVar.CD(-2017573874);
            bfVar.Z(false);
            gVar = null;
        } else {
            bfVar.CD(-2017813472);
            boolean zN = bfVar.N(jVar) | bfVar.N(previewImages) | bfVar.N(k0Var);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new e0.cv(jVar, previewImages, k0Var, (byte) 15);
                bfVar.CQ(objBV);
            }
            gVar = (p69.g) objBV;
            bfVar.Z(false);
        }
        q.F(list, i, false, z, gVar, mmVar.WM, bVar, bVar2, g9Var, bfVar, 384);
    }

    public static final void F(ChatScreenModalBottomSheetDestination.PreviewLink previewLink, mm mmVar, l08.j jVar, p90.b8 b8Var, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        m4.cg cgVar = (m4.cg) bfVar.Q(m4.cm.F);
        int i24 = i & 112;
        p69.g gVarF = bq.F(jVar, mmVar, null, bfVar, ((i >> 6) & 14) | i24, 4);
        lq lqVar = previewLink.B;
        String str = previewLink.C;
        if (str == null) {
            str = lqVar.B;
        }
        lq lqVarB = lq.B(lqVar, str, null, null, null, 254);
        boolean zN = bfVar.N(cgVar) | bfVar.L(lqVarB);
        boolean z = true;
        if ((((i & 7168) ^ 3072) <= 2048 || !bfVar.N(b8Var)) && (i & 3072) != 2048) {
            z = false;
        }
        boolean z8 = zN | z;
        int i39 = i24 ^ 48;
        boolean z10 = true;
        if ((i39 <= 32 || !bfVar.L(mmVar)) && (i & 48) != 32) {
            z10 = false;
        }
        byte b = 1;
        p69.b bVar2 = (p69.b) g51.r.C(bfVar, z10 | z8, new l3(cgVar, lqVarB, b8Var, mmVar, b));
        boolean z11 = true;
        if ((i39 <= 32 || !bfVar.L(mmVar)) && (i & 48) != 32) {
            z11 = false;
        }
        d73.l.B1(lqVarB, bVar2, (p69.b) g51.r.C(bfVar, bfVar.L(lqVarB) | z11, new l4(mmVar, lqVarB, b)), (p69.b) g51.r.C(bfVar, bfVar.L(gVarF) | bfVar.L(lqVarB), new l5(gVarF, lqVarB, (byte) 1)), bVar, bfVar, 57344 & i);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:41:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b9  */
    public static final void G(ChatScreenModalBottomSheetDestination.PreviewLocalImage previewLocalImage, mm mmVar, l08.j jVar, boolean z, k0 k0Var, p69.b bVar, p69.b bVar2, h9.bf bfVar) {
        p69.b bVar3;
        boolean z8;
        d3 d3Var;
        boolean z10;
        boolean z11;
        f0.d dVarD = f0.bd.D(previewLocalImage.C, (p69.b) g51.r.C(bfVar, bfVar.N(previewLocalImage), new e00.g6(previewLocalImage, (byte) 4)), bfVar, 0, 2);
        bfVar.CD(1531976617);
        List list = previewLocalImage.B;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i24 = i + 1;
            if (i < 0) {
                p52.v.B3();
                throw null;
            }
            ChatScreenModalBottomSheetDestination.PreviewLocalImage.b bVar4 = (ChatScreenModalBottomSheetDestination.PreviewLocalImage.b) obj;
            bfVar.C8(1474365759, bVar4.C);
            c84.cs csVarQ = bVar4.F;
            if (csVarQ == null) {
                bfVar.CD(1474370485);
                csVarQ = Q(k0Var, bVar4.D, bfVar);
            } else {
                bfVar.CD(1474369710);
            }
            bfVar.Z(false);
            p69.b bVar5 = (p69.b) g51.r.C(bfVar, bfVar.J(i) | bfVar.L(dVarD), new d93.bh(i, dVarD));
            bfVar.CD(1979309730);
            String str = bVar4.D;
            if (str == null) {
                bfVar.Z(false);
                d3Var = null;
            } else {
                d3Var = (d3) h9.j.BM(null, str, csVarQ, (p69.j) g51.r.C(bfVar, bfVar.L(bVar5) | bfVar.N(k0Var) | bfVar.L(str) | bfVar.L(csVarQ) | bfVar.N(bVar4), new fk(bVar5, k0Var, str, csVarQ, bVar4)), bfVar, 6).getValue();
                bfVar.Z(false);
            }
            String str2 = bVar4.B;
            if (str2 == null) {
                bfVar.CD(-1538926471);
                bfVar.Z(false);
                str2 = null;
            } else {
                bfVar.CD(-1538926470);
                String strR = R(k0Var, bVar4.D, str2, bfVar, 8);
                if (strR != null) {
                    str2 = strR;
                }
                bfVar.Z(false);
            }
            String str3 = bVar4.C;
            if (d3Var == null || !d3Var.C) {
                z10 = false;
                if (bVar4.F != null && !bVar4.G) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            if (bVar4.B == null || (d3Var != null && d3Var.D)) {
                z11 = true;
            } else {
                z11 = false;
                if (bVar4.F != null && !bVar4.G) {
                    z11 = true;
                }
            }
            jd jdVar = new jd(str2, str3, csVarQ, z10, z11);
            ChatScreenModalBottomSheetDestination.MarkupImage markupImage = null;
            if (d3Var != null) {
                markupImage = d3Var.B;
            }
            p51.k kVar = new p51.k(jdVar, markupImage);
            bfVar.Z(false);
            arrayList.add(kVar);
            i = i24;
        }
        bfVar.Z(false);
        p51.k kVarB7 = p52.b3.B7(arrayList);
        Object obj2 = (List) kVarB7.CF;
        Object obj3 = (ChatScreenModalBottomSheetDestination.MarkupImage) ((List) kVarB7.CG).get(((h9.cf) dVarD.G.CH).N());
        boolean zL = bfVar.L(obj2);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            bfVar.CQ(obj2);
            objBV = obj2;
        }
        List list2 = (List) objBV;
        if (obj3 == null) {
            bfVar.CD(247862968);
            bfVar.Z(false);
            bVar3 = null;
        } else {
            bfVar.CD(247862969);
            bVar3 = (p69.b) g51.r.C(bfVar, bfVar.N(obj3) | bfVar.N(jVar) | bfVar.N(previewLocalImage) | bfVar.N(k0Var), new gd(jVar, previewLocalImage, k0Var, obj3, (byte) 4));
            bfVar.Z(false);
        }
        String str4 = k0Var.S0().C;
        bg6 bg6Var = mmVar.WM;
        g9 g9Var = (g9) g17.b.C(g9.class, bfVar);
        if (!previewLocalImage.D) {
            z8 = mmVar.WM.C(z);
        }
        if (!previewLocalImage.D) {
            bVar2 = bVar;
        }
        d73.p.T(list2, dVarD, bVar3, str4, bg6Var, g9Var, z8, bVar2, null, bfVar, 0);
    }

    public static final void H(ChatScreenModalBottomSheetDestination.PreviewProjectDocument previewProjectDocument, mm mmVar, p69.b bVar, h9.m mVar, int i) {
        h9.c6 c6Var = (h9.c6) l01.b.P((p69.b) g51.r.C(mVar, false, new fw((byte) 6)), mVar);
        h36.bn bnVar = (h36.bn) c6Var.getValue();
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(c6Var);
        boolean z = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(mmVar)) && (i & 48) != 32) {
            z = false;
        }
        boolean z8 = zL | z;
        boolean z10 = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.N(previewProjectDocument)) && (i & 6) != 4) {
            z10 = false;
        }
        h9.j.L(mVar, bnVar, (p69.j) g51.r.C(mVar, z10 | z8, new ff(mmVar, previewProjectDocument, c6Var)));
        j78.bj.W((p69.b) g51.r.C(mVar, bfVar.L(c6Var), new ds6(c6Var, (byte) 18)), (p69.b) g51.r.C(mVar, bfVar.L(c6Var), new ds6(c6Var, (byte) 19)), (p69.b) g51.r.C(mVar, bfVar.L(c6Var), new ds6(c6Var, (byte) 20)), mVar, 0);
        h36.b.S(previewProjectDocument.D, (h36.bn) c6Var.getValue(), mmVar.WM.F(false, null), bVar, null, null, null, null, mVar, (i << 3) & 7168, 240);
    }

    public static final void J(ChatScreenModalBottomSheetDestination.PreviewReplyFiles previewReplyFiles, mm mmVar, l08.j jVar, bb2 bb2Var, k0 k0Var, p69.b bVar, h9.bf bfVar) {
        p69.g gVar;
        g9 g9Var = (g9) g17.b.C(g9.class, bfVar);
        p69.g gVar2 = (p69.g) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.N(jVar) | bfVar.L(bb2Var), new lx(mmVar, jVar, bb2Var, (byte) 0));
        if (!k0Var.RX() || k7.V(mmVar.W6.F())) {
            bfVar.CD(-341468937);
            bfVar.Z(false);
            gVar = null;
        } else {
            bfVar.CD(-341703730);
            gVar = (p69.g) g51.r.C(bfVar, bfVar.N(jVar) | bfVar.N(previewReplyFiles) | bfVar.N(k0Var), new e0.cv(jVar, previewReplyFiles, k0Var, (byte) 18));
            bfVar.Z(false);
        }
        q.L(previewReplyFiles, gVar, mmVar.WM, bVar, (p69.j) g51.r.C(bfVar, bfVar.N(jVar) | bfVar.N(previewReplyFiles) | bfVar.L(bVar) | bfVar.L(gVar2) | bfVar.L(mmVar), new d48.c(jVar, previewReplyFiles, bVar, gVar2, mmVar, false, (byte) 23)), gVar2, g9Var, bfVar, 8);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    public static final void K(ChatScreenModalBottomSheetDestination.PreviewSentAttachment previewSentAttachment, mm mmVar, l08.j jVar, p69.b bVar, h9.m mVar, int i) {
        ChatScreenModalBottomSheetDestination previewSentAttachment2;
        String str;
        List list;
        int i24 = i >> 3;
        d07 d07VarBZ = nh.BZ(mmVar, previewSentAttachment.B, mVar, i24 & 14);
        d05 d05Var = d07VarBZ instanceof d05 ? (d05) d07VarBZ : null;
        g6 g6Var = null;
        if (d05Var != null && (list = d05Var.P) != null) {
            g6Var = (g6) p52.b2.C4(list, previewSentAttachment.C);
        }
        h36.d dVarBH = h36.b.BH(g6Var != null ? g6Var.G : null, mVar, 0);
        if (g6Var == null) {
            String str2 = previewSentAttachment.D;
            if (str2 == null) {
                str2 = "";
            }
            g6Var = new g6(str2, 0, "", null, null, 113);
            if (d05Var != null) {
                dVarBH.getClass();
                String str3 = dVarBH.CH;
                if (str3 == null || str3.length() == 0) {
                    g6Var = null;
                }
            } else {
                g6Var = null;
            }
        }
        nh.J(mmVar, g6Var, bVar, mVar, i24 & 910);
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140c17, mVar);
        if (g6Var != null) {
            String str4 = g6Var.G;
            dVarBH.getClass();
            g6 g6Var2 = null;
            if ((str4 == null || str4.length() == 0) && ((str = dVarBH.CH) == null || str.length() == 0)) {
                g6Var2 = g6Var;
            }
            if (g6Var2 != null) {
                String str5 = previewSentAttachment.B;
                int i39 = previewSentAttachment.C;
                boolean zF3 = mmVar.F3();
                c84.cl clVarB1 = b96.b.B1(g6Var2);
                if (clVarB1 == null || (previewSentAttachment2 = bp.B(clVarB1, strS, zF3)) == null) {
                    previewSentAttachment2 = new ChatScreenModalBottomSheetDestination.PreviewSentAttachment(str5, i39, g6Var2.C);
                    if (!d74.bm.BX(g6Var2)) {
                        previewSentAttachment2 = null;
                    }
                }
            } else {
                previewSentAttachment2 = null;
            }
        } else {
            previewSentAttachment2 = null;
        }
        if (previewSentAttachment2 == null) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(893236670);
            h36.b.K(g6Var, previewSentAttachment.D, mmVar.WM.F(false, null), bVar, dVarBH, bfVar, (i & 7168) | 32768, 0);
            bfVar.Z(false);
            return;
        }
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CD(892881224);
        Boolean bool = (Boolean) bfVar2.Q(l01.n.C);
        boolean zBooleanValue = bool.booleanValue();
        boolean zM = bfVar2.M(zBooleanValue);
        boolean z = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar2.N(jVar)) && (i & 384) != 256) {
            z = false;
        }
        boolean z8 = zM | z;
        boolean z10 = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar2.N(previewSentAttachment)) && (i & 6) != 4) {
            z10 = false;
        }
        h9.j.P(previewSentAttachment2, bool, (p69.j) g51.r.C(bfVar2, bfVar2.N(previewSentAttachment2) | z10 | z8, new fg(zBooleanValue, jVar, previewSentAttachment, previewSentAttachment2)), bfVar2);
        bfVar2.Z(false);
    }

    public static final void L(ChatScreenModalBottomSheetDestination.SelectText selectText, mm mmVar, l08.j jVar, h9.bf bfVar) {
        d07 d07VarBZ = nh.BZ(mmVar, selectText.B, bfVar, 0);
        nh.J(mmVar, d07VarBZ, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new fh(0, jVar, null, "", "c1bebb4ca5f4", 1))), bfVar, 0);
        d75.j.T(d07VarBZ, !mmVar.Q2.K(), mmVar.F3(), (p69.b) g51.r.C(bfVar, bfVar.N(jVar), new d45.cr(jVar, (byte) 28)), (p69.b) g51.r.C(bfVar, bfVar.N(jVar), new d45.cr(jVar, (byte) 29)), bfVar, 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    public static final void M(ChatScreenModalBottomSheetDestination.ViewCode viewCode, mm mmVar, p69.b bVar, h9.m mVar, int i) {
        qs qsVar;
        boolean z;
        String str = viewCode.B;
        String str2 = viewCode.C;
        boolean zF3 = mmVar.F3();
        d45.bx bxVar = mmVar.ZQ;
        if (bxVar == null) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(729082035);
            bfVar.Z(false);
            qsVar = null;
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(-1361954546);
            qsVar = (qs) bxVar.invoke(bfVar2, 0);
            bfVar2.Z(false);
        }
        if (qsVar != null) {
            z = qsVar.K5 && h96.f.H(viewCode.C);
        }
        nt.B4(str, str2, zF3, bVar, z, mVar, (i << 3) & 7168, 0);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x0152  */
    public static final void N(ChatScreenModalBottomSheetDestination.MarkupImage markupImage, k0 k0Var, mm mmVar, g37.j jVar, p69.b bVar, h9.m mVar, int i) {
        p51.k kVar;
        String strD;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1562847382);
        int iGJ = g51.d.GJ(bfVar, bVar, i, g51.d.GF(bfVar, jVar, i, g51.d.BB(bfVar, mmVar, i, g51.d.H7(bfVar, k0Var, i, g51.d.H4(bfVar, markupImage, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            int i24 = iGJ >> 3;
            int i39 = (i24 & 14) | 8;
            c84.cs csVarQ = Q(k0Var, markupImage.D, bfVar);
            e00.dm dmVar = markupImage.B;
            if (dmVar instanceof e00.dj) {
                bfVar.CD(-1340417904);
                e00.dj djVar = (e00.dj) dmVar;
                String strR = R(k0Var, markupImage.D, djVar.B, bfVar, i39);
                e00.dg dgVar = null;
                if (csVarQ != null) {
                    c84.cs csVar = strR == null ? csVarQ : null;
                    if (csVar != null) {
                        dgVar = new e00.dg(zv.BX(csVar).B51(k0Var.S0().C));
                    }
                }
                if (strR == null) {
                    strR = djVar.B;
                }
                kVar = new p51.k(new e00.dj(strR), dgVar);
                bfVar.Z(false);
            } else {
                if (!(dmVar instanceof e00.dg) && !(dmVar instanceof e00.dk) && !p70.q.H(dmVar, e00.dh.INSTANCE) && !(dmVar instanceof e00.dl)) {
                    throw d37.b5.W(1342230775, false, bfVar);
                }
                bfVar.CD(1342268279);
                bfVar.Z(false);
                kVar = new p51.k(dmVar, null);
            }
            e00.dm dmVar2 = (e00.dm) kVar.CF;
            e00.dg dgVar2 = (e00.dg) kVar.CG;
            g35.j jVarB = g35.k.B(bfVar);
            h51.q qVarP = P(dmVar2, jVar, mmVar);
            String fileName = dmVar2.getFileName();
            if (fileName != null) {
                strD = g25.bg.D(fileName, "application/octet-stream");
                if (!p79.b5.C5(strD, "image/", false)) {
                    strD = null;
                }
            } else {
                strD = null;
            }
            h51.q qVarP2 = dgVar2 != null ? P(dgVar2, jVar, mmVar) : null;
            String strD2 = null;
            if (dgVar2 != null) {
                strD2 = g25.bg.D(dgVar2.getFileName(), "application/octet-stream");
                if (!p79.b5.C5(strD2, "image/", false)) {
                    strD2 = null;
                }
            }
            String str = markupImage.H;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b9f, bfVar);
            List list = h51.v.B;
            h51.t tVar = (h51.t) l01.b.Q(p70.b8.B(h51.t.class), null, null, (p69.g) g51.r.C(bfVar, false, new h48.d1((byte) 22)), bfVar, 6);
            l58.n nVarD = ((l01.bd) bfVar.Q(l01.bf.B)).B.D();
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(tVar) | bfVar.N(nVarD), new h50.c7(tVar, nVarD, (byte) 2)), bfVar);
            if ((iGJ & 112) != 32) {
                z = false;
                if ((iGJ & 64) != 0 && bfVar.N(k0Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = true;
            if ((iGJ & 14) != 4 && ((iGJ & 8) == 0 || !bfVar.N(markupImage))) {
                z8 = false;
            }
            h02.g.Q(qVarP, strS, (p69.k) g51.r.C(bfVar, bfVar.L(csVarQ) | z8 | z | bfVar.N(dmVar2) | bfVar.L(jVarB), new fj(k0Var, markupImage, csVarQ, dmVar2, jVarB, null)), bVar, tVar, null, strD, qVarP2, strD2, str, null, null, bfVar, i24 & 7168, 0, 3104);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d48.d(i, (Object) markupImage, (Object) k0Var, (Object) mmVar, (Object) jVar, (Object) bVar, (byte) 26);
        }
    }

    public static final h51.q P(e00.dm dmVar, g37.j jVar, mm mmVar) {
        if (dmVar instanceof e00.dj) {
            return new h51.n(((e00.dj) dmVar).B);
        }
        if (dmVar instanceof e00.dg) {
            return new h51.p(f89.t.BP(jVar, ((e00.dg) dmVar).B.HP(mmVar.CK.F)));
        }
        boolean z = false;
        if (dmVar instanceof e00.dk) {
            return new h51.m(((e00.dk) dmVar).B, new lf(mmVar, dmVar, z, (byte) 12));
        }
        if (p70.q.H(dmVar, e00.dh.INSTANCE)) {
            String str = mmVar.RZ().S1;
            return new h51.m(Integer.valueOf(str != null ? str.hashCode() : 0), new m9(mmVar, (byte) 6));
        }
        if (dmVar instanceof e00.dl) {
            return new h51.k(((e00.dl) dmVar).B);
        }
        o80.k.X();
        return null;
    }

    public static final c84.cs Q(k0 k0Var, String str, h9.m mVar) {
        h9.c6 c6VarBG = i93.bm.BG(new Object[0], B, (p69.b) g51.r.C(mVar, false, new fw((byte) 5)), mVar);
        e32.bn bnVarS = S(k0Var, str);
        e38.bq bqVar = bnVarS != null ? bnVarS.B : null;
        e38.bg bgVar = bqVar instanceof e38.bg ? (e38.bg) bqVar : null;
        c84.cs csVar = bgVar != null ? bgVar.C : null;
        h9.bf bfVar = (h9.bf) mVar;
        h9.j.R((p69.b) g51.r.C(mVar, bfVar.L(c6VarBG) | bfVar.L(csVar), new fm(csVar, c6VarBG, (byte) 10)), mVar);
        return csVar == null ? (c84.cs) c6VarBG.getValue() : csVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final String R(k0 k0Var, String str, String str2, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        if (((i & 112) ^ 48) <= 32 || !((h9.bf) mVar).L(str)) {
            z = (i & 48) == 32;
        }
        if (((i & 896) ^ 384) <= 256 || !((h9.bf) mVar).L(str2)) {
            z8 = (i & 384) == 256;
        }
        boolean z10 = z8 | z;
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (z10 || objBV == h9.l.B) {
            objBV = new String[1];
            bfVar.CQ(objBV);
        }
        String[] strArr = (String[]) objBV;
        String strD6 = strArr[0];
        if (strD6 == null) {
            e32.bn bnVarS = S(k0Var, str);
            e38.bq bqVar = bnVarS != null ? bnVarS.B : null;
            e38.bh bhVar = bqVar instanceof e38.bh ? (e38.bh) bqVar : null;
            if (bhVar == null || (strD6 = bhVar.D6()) == null) {
                strD6 = null;
            }
        }
        h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(strArr) | bfVar.L(strD6), new lw(strArr, strD6, (byte) 0)), bfVar);
        return strD6;
    }

    public static final e32.bn S(k0 k0Var, String str) {
        Object next;
        if (str == null) {
            return null;
        }
        Iterator it = k0Var.TG().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!((e32.bn) next).B.B17().D().equals(str));
        return (e32.bn) next;
    }
}
