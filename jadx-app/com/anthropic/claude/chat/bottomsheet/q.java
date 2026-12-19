package com.anthropic.claude.chat.bottomsheet;

import c70.ph;
import c70.pk;
import d54.j7;
import d54.wl;
import d71.kx;
import d72.k6;
import d72.n3;
import d72.ns;
import d72.nx;
import d72.p1;
import d98.bb9;
import d98.bg6;
import d98.br7;
import d98.bw3;
import d98.bw4;
import d98.ch4;
import d98.cj1;
import d98.d82;
import d98.df5;
import d98.lg;
import d98.zk;
import d98.zr;
import e00.lq;
import e81.h3;
import e81.jh;
import h34.g9;
import h34.mw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q {
    public static final h35.c1 B = new h35.c1((p69.b) new cj1((byte) 23), 0, false, 14);

    public static final void B(ChatScreenModalBottomSheetDestination.PreviewBlob previewBlob, bg6 bg6Var, p69.b bVar, h9.m mVar, int i) {
        C(m.C(previewBlob), bg6Var, bVar, null, false, null, null, null, new d77.cl((byte) 18), mVar, i & 1008, 504);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    public static final void C(e00.c0 c0Var, bg6 bg6Var, p69.b bVar, j6.w wVar, boolean z, j6.w wVar2, p69.g gVar, p69.g gVar2, p69.k kVar, h9.m mVar, int i, int i24) {
        g92.t tVarW;
        g92.t tVarX;
        String str;
        e00.c0 c0Var2 = c0Var;
        c09.b6 b6Var = bg6Var.B;
        int i39 = i24 & 8;
        j6.w wVar3 = j6.s.CF;
        if (i39 != 0) {
            wVar = wVar3;
        }
        boolean z8 = (i24 & 16) == 0;
        if ((i24 & 32) != 0) {
            z = true;
        }
        if ((i24 & 64) == 0) {
            wVar3 = wVar2;
        }
        if ((i24 & 128) != 0) {
            gVar = (p69.g) g51.r.C(mVar, false, new d99.c((byte) 14));
        }
        if ((i24 & 256) != 0) {
            gVar2 = (p69.g) g51.r.C(mVar, false, new d99.c((byte) 15));
        }
        jh jhVar = (jh) g17.b.C(jh.class, mVar);
        k26.bb bbVar = c0Var2.JX;
        h34.w wVar4 = c0Var2.JZ;
        h34.w wVar5 = h34.w.CF;
        h34.w wVar6 = h34.w.CH;
        if (wVar4 == wVar6 && (str = bbVar.B) != null && jhVar.D.C.contains(k32.cp.B(str))) {
            c0Var2 = new e00.c0(bbVar, wVar5, c0Var2.K0, c0Var2.K1, c0Var2.K2);
        }
        h34.w wVar7 = c0Var2.JZ;
        k26.bb bbVar2 = c0Var2.JX;
        d73.h hVar = c0Var2.K2;
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L((String) b6Var.CM) | bfVar.L(c0Var2);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            String str2 = bbVar2.B;
            objBV = (hVar != null || str2 == null) ? null : new br7(str2, bbVar2.C, bbVar2.D, bbVar2.F, null, c0Var2.K1, null, null, null, null, null, false, null, 8144).B51((String) b6Var.CM);
            bfVar.CQ(objBV);
        }
        d73.h hVar2 = (d73.h) objBV;
        d73.h hVar3 = hVar2;
        if (wVar7 != wVar5) {
            hVar3 = null;
        }
        if (wVar7 != wVar6) {
            hVar2 = null;
        }
        d73.h hVar4 = hVar3;
        if (hVar3 == null) {
            if (hVar2 != null) {
                g21.k kVar2 = bg6Var.G.B;
                d98.dn.C.getClass();
                hVar4 = hVar2;
                if (!g21.p.C(kVar2, d98.dn.W())) {
                    hVar4 = null;
                }
            } else {
                hVar4 = null;
            }
        }
        String str3 = bbVar2.B;
        String str4 = null;
        if (str3 != null) {
            k32.cp cpVar = new k32.cp(str3);
            if (hVar3 == null && hVar2 == null) {
                cpVar = null;
            }
            if (cpVar != null) {
                str4 = cpVar.B;
            }
        }
        if (str4 == null) {
            bfVar.CD(-341302634);
            bfVar.Z(false);
            tVarW = null;
        } else {
            bfVar.CD(-341302633);
            tVarW = W(str4, bfVar);
            bfVar.Z(false);
        }
        d73.h hVar5 = c0Var2.K2;
        if (hVar5 == null || wVar7 == wVar6) {
            hVar5 = null;
        }
        if (hVar5 == null) {
            bfVar.CD(-341216392);
            bfVar.Z(false);
            tVarX = null;
        } else {
            bfVar.CD(-341216391);
            tVarX = X(hVar5, ph.ASSISTANT_MESSAGE_FILE_TEXT_PREVIEW, bfVar, 48);
            bfVar.Z(false);
        }
        if (tVarX == null) {
            tVarX = null;
            if (tVarW != null && !mw.D(bbVar2.C, wVar7)) {
                tVarX = tVarW;
            }
        }
        M(bg6Var, bbVar2.C, bVar, i9.k.G(-392104814, new kx(bg6Var, c0Var2, bbVar2, hVar, hVar3, hVar2, hVar4, bVar, wVar, z8, z, wVar3, gVar, gVar2, kVar, tVarX, tVarW), bfVar), bfVar, ((i >> 3) & 14) | 3072 | (i & 896));
    }

    public static final void D(ChatScreenModalBottomSheetDestination.PreviewDocument previewDocument, bg6 bg6Var, p69.b bVar, d77.c4 c4Var, h9.m mVar, int i, int i24) {
        g92.t tVarW;
        c09.b6 b6Var = bg6Var.B;
        if ((i24 & 8) != 0) {
            c4Var = null;
        }
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(previewDocument.B) | bfVar.L((String) b6Var.CM);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = d82.P(previewDocument.B, (String) b6Var.CM);
            bfVar.CQ(objBV);
        }
        d73.h hVar = (d73.h) objBV;
        c84.cn cnVar = previewDocument.B;
        byte b = 0;
        h3 h3VarF = bg6Var.F(false, null);
        e00.c1 c1Var = hVar != null ? new e00.c1(bg6Var, hVar, previewDocument, b) : null;
        h36.c5 c5Var = new h36.c5(d74.bm.CN(bg6Var, hVar, bfVar, (i >> 3) & 14));
        if (hVar == null) {
            bfVar.CD(2000654476);
            tVarW = null;
        } else {
            bfVar.CD(2000654477);
            tVarW = W(previewDocument.B.B, bfVar);
        }
        bfVar.Z(false);
        h36.b.N(cnVar, h3VarF, bVar, null, c1Var, c5Var, tVarW, c4Var, bfVar, (i & 896) | ((i << 12) & 29360128));
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    public static final void F(List list, int i, boolean z, boolean z8, p69.g gVar, bg6 bg6Var, p69.b bVar, p69.b bVar2, g9 g9Var, h9.m mVar, int i24) {
        boolean z10;
        p69.g gVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1593340352);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = ((i24 & 8) == 0 ? bfVar.L(list) : bfVar.N(list) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.J(i) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i39 |= bfVar.M(z8) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i39 |= bfVar.N(gVar) ? 16384 : 8192;
        }
        if ((196608 & i24) == 0) {
            i39 |= bfVar.L(bg6Var) ? 131072 : 65536;
        }
        if ((1572864 & i24) == 0) {
            i39 |= bfVar.N(bVar) ? 1048576 : 524288;
        }
        if ((12582912 & i24) == 0) {
            i39 |= bfVar.N(bVar2) ? 8388608 : 4194304;
        }
        if ((100663296 & i24) == 0) {
            i39 |= (134217728 & i24) == 0 ? bfVar.L(g9Var) : bfVar.N(g9Var) ? 67108864 : 33554432;
        }
        if (bfVar.C1((38347923 & i39) != 38347922, i39 & 1)) {
            int i100 = i39 & 14;
            LinkedHashMap linkedHashMapS = S(list, bfVar);
            if (i100 != 4) {
                z10 = false;
                if ((i39 & 8) != 0 && bfVar.L(list)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean zL = z10 | bfVar.L(linkedHashMapS);
            Object objBV = bfVar.BV();
            Object obj = h9.l.B;
            Object obj2 = objBV;
            if (zL || objBV == obj) {
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ChatScreenModalBottomSheetDestination.b bVar3 = (ChatScreenModalBottomSheetDestination.b) it.next();
                    arrayList.add(P(bVar3, (g92.t) linkedHashMapS.get(bVar3), bg6Var));
                }
                bfVar.CQ(arrayList);
                obj2 = arrayList;
            }
            List list2 = (List) obj2;
            b16.b9 b9VarR = R(list, bg6Var, g9Var, bfVar, ((i39 >> 12) & 112) | i100 | ((i39 >> 18) & 896));
            h3 h3VarF = bg6Var.F(false, null);
            boolean zC = bg6Var.C(z8);
            p69.g gVar3 = (p69.g) b9VarR.CK;
            p69.b bVar4 = bVar2;
            if (!z) {
                bVar4 = bVar;
            }
            if (gVar == null) {
                bfVar.CD(-774939489);
                bfVar.Z(false);
                gVar2 = null;
            } else {
                bfVar.CD(-774939488);
                boolean zL2 = bfVar.L(b9VarR) | bfVar.L(gVar);
                Object objBV2 = bfVar.BV();
                if (zL2 || objBV2 == obj) {
                    objBV2 = new zr(b9VarR, gVar, (byte) 21);
                    bfVar.CQ(objBV2);
                }
                gVar2 = (p69.g) objBV2;
                bfVar.Z(false);
            }
            p69.g gVar4 = (p69.g) b9VarR.CG;
            boolean z11 = b9VarR.CF;
            h0.jh jhVar = (h0.jh) b9VarR.CL;
            p69.g gVar5 = (p69.g) b9VarR.CJ;
            boolean z12 = (458752 & i39) == 131072;
            Object objBV3 = bfVar.BV();
            if (z12 || objBV3 == obj) {
                objBV3 = new e00.c2(bg6Var, (byte) 0);
                bfVar.CQ(objBV3);
            }
            h41.v.M(list2, i, h3VarF, zC, gVar3, bVar4, bVar2, null, (p69.b) objBV3, z, gVar2, gVar4, z11, jhVar, gVar5, bfVar, (i39 & 112) | ((i39 >> 3) & 3670016) | ((i39 << 21) & 1879048192), 0, 128);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k6(list, i, z, z8, gVar, bg6Var, bVar, bVar2, g9Var, i24);
        }
    }

    public static final void G(ChatScreenModalBottomSheetDestination.PreviewMedia previewMedia, bg6 bg6Var, p69.b bVar, g37.j jVar, p90.b8 b8Var, h9.m mVar, int i) {
        h35.bp bpVarBF;
        j81.bf bfVarT = T(previewMedia, bg6Var, mVar, i & 126);
        h35.bd bdVar = bg6Var.G.G;
        boolean z = previewMedia.D;
        String strHP = previewMedia.B.HP(((g66.bg) bg6Var.B.CG).F);
        d73.h hVar = previewMedia.B;
        c68.b1 b1Var = (c68.b1) g17.b.C(c68.b1.class, mVar);
        if (z) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-658800456);
            bpVarBF = h35.b7.BF(bdVar, new h35.bg("chat", strHP), null, bg6Var.J, (p69.b) g51.r.C(bfVar, bfVar.L(hVar), new e00.c7(hVar, (byte) 0)), (p69.g) g51.r.C(bfVar, bfVar.N(b1Var), new d48.dd(b1Var, (byte) 5)), null, null, Boolean.FALSE, null, bfVar, 805306760, 1472);
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(-658870175);
            bfVar2.Z(false);
            bpVarBF = new h35.bm(null);
        }
        H(previewMedia, bg6Var, bVar, jVar, b8Var, bfVarT, bpVarBF, mVar, i & 65534);
    }

    public static final void H(ChatScreenModalBottomSheetDestination.PreviewMedia previewMedia, bg6 bg6Var, p69.b bVar, g37.j jVar, p90.b8 b8Var, j81.bf bfVar, h35.bp bpVar, h9.m mVar, int i) {
        d73.h hVar = previewMedia.B;
        h3 h3VarF = bg6Var.F(false, null);
        d73.b4 b4Var = hVar instanceof d73.b4 ? (d73.b4) hVar : null;
        h36.b.B5(h3VarF, b4Var != null ? b4Var.C : null, "blob", mVar, 384);
        h9.bf bfVar2 = (h9.bf) mVar;
        Object objBV = bfVar2.BV();
        if (objBV == h9.l.B) {
            objBV = d37.b5.F(bfVar2);
        }
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14117f, bfVar2);
        lq lqVar = (lq) bfVar.CH;
        int i24 = (i >> 3) & 14;
        d74.bm.B3(bg6Var, lqVar, (p69.b) g51.r.C(bfVar2, bfVar2.N(lqVar), new e00.c3(lqVar, (byte) 0)), bfVar2, i24);
        M(bg6Var, hVar.getFileName(), bVar, i9.k.G(-1699203453, new e00.c4(jVar, hVar, bg6Var, lqVar, bfVar, h3VarF, previewMedia, b8Var, strS, bVar, (h0.jh) objBV, bpVar), bfVar2), bfVar2, i24 | 3072 | (i & 896));
    }

    public static final void J(ChatScreenModalBottomSheetDestination.PreviewPdf previewPdf, bg6 bg6Var, p69.b bVar, h9.m mVar, int i) {
        boolean z = previewPdf.B;
        d73.h hVar = previewPdf.C;
        K(new e00.cg(hVar, z), bg6Var, bVar, V(new e00.cg(hVar, z), bg6Var, mVar, i & 112), null, mVar, i & 1008, 48);
    }

    public static final void K(e00.cg cgVar, bg6 bg6Var, p69.b bVar, j81.bf bfVar, h35.bp bpVar, h9.m mVar, int i, int i24) {
        g92.t tVarX;
        if ((i24 & 16) != 0) {
            bpVar = new h35.bm(null);
        }
        boolean z = (i24 & 32) == 0;
        h3 h3VarF = bg6Var.F(false, null);
        d73.h hVar = cgVar.C;
        d73.b4 b4Var = hVar instanceof d73.b4 ? (d73.b4) hVar : null;
        h36.b.B5(h3VarF, b4Var != null ? b4Var.C : null, "document", mVar, 384);
        h9.bf bfVar2 = (h9.bf) mVar;
        Object objBV = bfVar2.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = d37.b5.F(bfVar2);
        }
        h0.jh jhVar = (h0.jh) objBV;
        lq lqVar = (lq) bfVar.CH;
        d74.bm.B3(bg6Var, lqVar, (p69.b) g51.r.C(bfVar2, bfVar2.N(lqVar), new e00.c3(lqVar, (byte) 1)), bfVar2, (i >> 3) & 14);
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14117f, bfVar2);
        Object objBV2 = bfVar2.BV();
        if (objBV2 == bsVar) {
            objBV2 = h9.j.B0(bfVar2);
            bfVar2.CQ(objBV2);
        }
        p90.b8 b8Var = (p90.b8) objBV2;
        String strHP = cgVar.C.HP(((g66.bg) bg6Var.B.CG).F);
        String fileName = cgVar.C.getFileName();
        boolean z8 = cgVar.B;
        boolean z10 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar2.L(bg6Var)) && (i & 48) != 32) {
            z10 = false;
        }
        boolean z11 = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar2.L(cgVar)) && (i & 6) != 4) {
            z11 = false;
        }
        boolean zL = bfVar2.L(strS) | bfVar2.N(b8Var) | z11 | z10;
        boolean z12 = true;
        if ((((i & 458752) ^ 196608) <= 131072 || !bfVar2.M(z)) && (i & 196608) != 131072) {
            z12 = false;
        }
        p69.b bVar2 = (p69.b) g51.r.C(bfVar2, zL | z12, new wl((Object) bg6Var, (Object) cgVar, (Object) b8Var, (Object) jhVar, (Object) strS, z, (byte) 3));
        h35.c1 c1VarCT = d74.bm.CT(lqVar);
        h35.c2 c2Var = (h35.c2) bfVar.CG;
        if (cgVar.B) {
            bfVar2.CD(-757055004);
            tVarX = X(cgVar.C, ph.ASSISTANT_MESSAGE_FILE_PDF_VIEWER, bfVar2, 48);
            bfVar2.Z(false);
        } else {
            bfVar2.CD(-1993770311);
            bfVar2.Z(false);
            tVarX = null;
        }
        h01.bm.V(strHP, fileName, z8, bVar2, bVar, null, jhVar, c1VarCT, c2Var, tVarX, null, bpVar, null, bfVar2, 1572864 | ((i << 6) & 57344), (i >> 9) & 112, 5152);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    public static final void L(ChatScreenModalBottomSheetDestination.PreviewReplyFiles previewReplyFiles, p69.g gVar, bg6 bg6Var, p69.b bVar, p69.j jVar, p69.g gVar2, g9 g9Var, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        h35.cn clVar;
        p69.g gVar3;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-203830154);
        int iHQ = g51.d.HQ(bfVar, g9Var, i, g51.d.GM(bfVar, gVar2, i, g51.d.GJ(bfVar, jVar, i, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, bg6Var, i, g51.d.G7(bfVar, gVar, i, g51.d.H4(bfVar, previewReplyFiles, i, i)))))));
        if (g51.d.JD(bfVar, iHQ)) {
            int i24 = iHQ & 14;
            if (i24 != 4) {
                z = false;
                if ((iHQ & 8) != 0 && bfVar.L(previewReplyFiles)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object objBV = bfVar.BV();
            Object obj = h9.l.B;
            Object obj2 = objBV;
            if (z || objBV == obj) {
                List list = previewReplyFiles.B;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (obj3 instanceof bk) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                int size = arrayList.size();
                int i39 = 0;
                while (i39 < size) {
                    Object obj4 = arrayList.get(i39);
                    i39++;
                    arrayList2.add(((bk) obj4).B);
                }
                bfVar.CQ(arrayList2);
                obj2 = arrayList2;
            }
            List list2 = (List) obj2;
            LinkedHashMap linkedHashMapS = S(list2, bfVar);
            if (i24 != 4) {
                z8 = false;
                if ((iHQ & 8) != 0 && bfVar.L(previewReplyFiles)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean zL = bfVar.L(linkedHashMapS) | z8;
            Object objBV2 = bfVar.BV();
            Object obj5 = objBV2;
            if (zL || objBV2 == obj) {
                List<bl> list3 = previewReplyFiles.B;
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(list3, 10));
                for (bl blVar : list3) {
                    if (blVar == null) {
                        o80.k.X();
                        return;
                    }
                    if (blVar instanceof bk) {
                        ChatScreenModalBottomSheetDestination.b bVar2 = ((bk) blVar).B;
                        clVar = new h35.cm(P(bVar2, (g92.t) linkedHashMapS.get(bVar2), bg6Var));
                    } else {
                        clVar = new h35.cl(((bj) blVar).B.B45());
                    }
                    arrayList3.add(clVar);
                }
                bfVar.CQ(arrayList3);
                obj5 = arrayList3;
            }
            List list4 = (List) obj5;
            b16.b9 b9VarR = R(list2, bg6Var, g9Var, bfVar, ((iHQ >> 3) & 112) | ((iHQ >> 12) & 896));
            bw3 bw3Var = (bw3) bfVar.Q(bw4.B);
            int i100 = previewReplyFiles.C;
            h3 h3VarF = bg6Var.F(false, null);
            p69.g gVar4 = (p69.g) b9VarR.CK;
            if (gVar == null) {
                bfVar.CD(780895037);
                bfVar.Z(false);
                gVar3 = null;
            } else {
                bfVar.CD(780895038);
                gVar3 = (p69.g) g51.r.C(bfVar, bfVar.L(b9VarR) | bfVar.L(gVar) | bfVar.N(list2), new e0.cv(b9VarR, gVar, list2, (byte) 7));
                bfVar.Z(false);
            }
            h41.v.C(list4, i100, h3VarF, gVar4, bVar, gVar3, (p69.g) b9VarR.CG, b9VarR.CF, (h0.jh) b9VarR.CL, null, (p69.g) b9VarR.CJ, i9.k.G(-678621856, new c27.b0((Object) previewReplyFiles, (Object) bg6Var, (Object) jVar, (Object) bVar, (Object) bw3Var, (Object) gVar2, (byte) 9), bfVar), bfVar, (iHQ << 3) & 57344, 48, 512);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.bb((byte) 13, i, (Object) previewReplyFiles, (Object) gVar, (Object) bg6Var, (Object) bVar, (Object) jVar, (Object) gVar2, (Object) g9Var);
        }
    }

    public static final void M(final bg6 bg6Var, final String str, final p69.b bVar, final i9.d dVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(384426343);
        int iGF = g51.d.GF(bfVar, dVar, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, bg6Var, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            p69.g gVar = (p69.g) g51.r.C(bfVar, g51.r.D(iGF, 4), new e00.c5(bg6Var, (byte) 0));
            e00.cf cfVar = (e00.cf) l01.b.Q(p70.b8.B(e00.cf.class), l01.b.L(p70.b8.B(e00.cf.class)), null, gVar, bfVar, 4);
            p90.b0 b0Var = cfVar.CG;
            h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
            h9.j.L(bfVar, b0Var, (p69.j) g51.r.C(bfVar, bfVar.N(b0Var) | g51.r.D(iGF, 4) | bfVar.L(c6VarBS), new ch4((Object) b0Var, (Object) bg6Var, (Object) c6VarBS, (byte) 2)));
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = Boolean.valueOf(b0Var.S());
                bfVar.CQ(objBV);
            }
            if (((Boolean) objBV).booleanValue()) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: e00.c6
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.chat.bottomsheet.q.M(bg6Var, str, bVar, dVar, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.chat.bottomsheet.q.M(bg6Var, str, bVar, dVar, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                p1.V(cfVar.CF, i9.k.G(-1964377894, new d48.c((Object) bg6Var.B1, (p69.b) g51.r.C(bfVar, bfVar.N(b0Var), new j7(b0Var, (byte) 1)), (Object) str, (p51.d) dVar, (Object) b0Var, (byte) 16), bfVar), bfVar, 48);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: e00.c6
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i24 | 1);
                            com.anthropic.claude.chat.bottomsheet.q.M(bg6Var, str, bVar, dVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i24 | 1);
                            com.anthropic.claude.chat.bottomsheet.q.M(bg6Var, str, bVar, dVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void N(br7 br7Var, d73.h hVar, h35.bl blVar, bg6 bg6Var, h35.c2 c2Var, h35.c2 c2Var2, p69.b bVar, h9.m mVar, int i) {
        g92.t tVarX;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1865976416);
        int iGQ = g51.d.GQ(bfVar, bVar, i, g51.d.CT(bfVar, c2Var2, i, g51.d.CB(bfVar, c2Var, i, g51.d.BT(bfVar, bg6Var, i, g51.d.BB(bfVar, blVar, i, g51.d.V(bfVar, hVar, i, g51.d.F(bfVar, br7Var, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            boolean zD = g51.r.D(iGQ, 4);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                objBV = br7Var.B38(hVar);
                bfVar.CQ(objBV);
            }
            k26.bb bbVar = (k26.bb) objBV;
            boolean zL = bfVar.L(bbVar);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = d98.dm.F(bg6Var, bbVar);
                bfVar.CQ(objBV2);
            }
            h34.w wVar = (h34.w) objBV2;
            h3 h3VarF = bg6Var.F(((Boolean) bg6Var.M.invoke()).booleanValue(), br7Var.H);
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, false, new cj1((byte) 24));
            String strB = bg6Var.G.B(bbVar);
            h36.c5 c5Var = new h36.c5(d74.bm.CN(bg6Var, hVar, bfVar, ((iGQ >> 9) & 14) | (iGQ & 112)));
            if (wVar == h34.w.CH) {
                bfVar.CD(-457333763);
                bfVar.Z(false);
                tVarX = null;
            } else {
                bfVar.CD(-2092962277);
                tVarX = X(hVar, ph.ASSISTANT_MESSAGE_FILE_TEXT_PREVIEW, bfVar, ((iGQ >> 3) & 14) | 48);
                bfVar.Z(false);
            }
            int i24 = iGQ << 15;
            h36.b.L(bbVar, h3VarF, wVar, bVar2, null, false, strB, blVar, c5Var, c2Var, c2Var2, bVar, null, tVarX, null, null, false, bfVar, (29360128 & i24) | 3072 | (i24 & 1879048192), (iGQ >> 15) & 126, 118832);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.bb((byte) 14, i, (Object) br7Var, (Object) hVar, (Object) blVar, (Object) bg6Var, (Object) c2Var, (Object) c2Var2, (Object) bVar);
        }
    }

    public static final h35.ct P(ChatScreenModalBottomSheetDestination.b bVar, g92.t tVar, bg6 bg6Var) {
        c84.cc ccVarB9;
        c84.cc ccVar = bVar.B;
        String str = bVar.C;
        String str2 = bVar.F;
        boolean z = nx.C2(bVar.D) != null;
        e00.df dfVar = bVar.D;
        e00.dd ddVar = dfVar instanceof e00.dd ? (e00.dd) dfVar : null;
        if (ddVar == null || (ccVarB9 = h35.b7.B9(bVar.B, g25.b3.B(ddVar.B.C), null)) == null) {
            d73.h hVarD = bp.D(bVar.D);
            ccVarB9 = null;
            if (hVarD != null) {
                ccVarB9 = h35.b7.B9(new c84.cc(hVarD.HP(((g66.bg) bg6Var.B.CG).F), null, null, null, 14), hVarD.getFileName(), bVar.G);
            }
        }
        d73.h hVarD2 = bp.D(bVar.D);
        c84.cc ccVar2 = null;
        if (hVarD2 != null) {
            String str3 = ((g66.bg) bg6Var.B.CG).F;
            int i = bb9.C;
            if (!(hVarD2 instanceof d73.b4)) {
                p51.p pVar = d03.b7.B;
                if (!p70.q.H(d03.b7.F(hVarD2.HP(str3)), "organizations/{organization}/files/{file}/contents")) {
                    hVarD2 = null;
                }
            }
            if (hVarD2 != null) {
                ccVar2 = new c84.cc(hVarD2.HP(((g66.bg) bg6Var.B.CG).F), null, null, null, 14);
            }
        }
        return new h35.ct(ccVar, str, str2, z, tVar, ccVarB9, ccVar2, 32);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    public static final e00.ch Q(bg6 bg6Var, g9 g9Var, h0.jh jhVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h9.j.B0(bfVar);
            bfVar.CQ(objBV);
        }
        p90.b8 b8Var = (p90.b8) objBV;
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(bg6Var)) {
            z = (i & 6) == 4;
        }
        if (((i & 112) ^ 48) <= 32 || !bfVar.L(g9Var)) {
            z8 = (i & 48) == 32;
        }
        boolean z11 = z | z8;
        if (((i & 896) ^ 384) <= 256 || !bfVar.L(jhVar)) {
            z10 = (i & 384) == 256;
        }
        boolean z12 = z10 | z11;
        Object objBV2 = bfVar.BV();
        if (z12 || objBV2 == bsVar) {
            objBV2 = new e00.ch(b8Var, g9Var, new e00.c2(bg6Var, (byte) 1), new e00.c2(bg6Var, (byte) 2), jhVar);
            bfVar.CQ(objBV2);
        }
        return (e00.ch) objBV2;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0207  */
    /* JADX WARN: Code duplicated, block: B:137:0x026d  */
    /* JADX WARN: Code duplicated, block: B:144:0x027e  */
    /* JADX WARN: Code duplicated, block: B:30:0x008b A[EDGE_INSN: B:30:0x008b->B:31:0x008c BREAK  A[LOOP:3: B:22:0x0070->B:28:0x0084]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:67:0x0125  */
    /* JADX WARN: Code duplicated, block: B:76:0x0167  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public static final b16.b9 R(List list, bg6 bg6Var, g9 g9Var, h9.m mVar, int i) {
        boolean z;
        String strHP;
        boolean z8;
        boolean z10;
        boolean z11;
        lq lqVar;
        k26.b8 b8Var;
        e00.ch chVar;
        boolean z12;
        p69.g gVar;
        boolean z13;
        boolean z14;
        int i24 = (i & 14) ^ 6;
        if (i24 <= 4 || !((h9.bf) mVar).L(list)) {
            z = (i & 6) == 4;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        Object obj = objBV;
        if (z || objBV == bsVar) {
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ChatScreenModalBottomSheetDestination.b bVar = (ChatScreenModalBottomSheetDestination.b) it.next();
                d73.h hVarD = bp.D(bVar.D);
                if (hVarD == null) {
                    strHP = bVar.B.B;
                    if (!p79.b5.C5(strHP, "/", false)) {
                        strHP = null;
                        break;
                    }
                    int i39 = 0;
                    if (!p79.b5.C5(strHP, "//", false)) {
                        while (true) {
                            if (i39 >= strHP.length()) {
                                k26.b8.B(strHP);
                                break;
                            }
                            char cCharAt = strHP.charAt(i39);
                            if (cCharAt == '\\' || Character.isISOControl(cCharAt)) {
                                strHP = null;
                                break;
                            }
                            i39++;
                        }
                    } else {
                        strHP = null;
                        break;
                    }
                } else {
                    strHP = hVarD.HP(((g66.bg) bg6Var.B.CG).F);
                }
                k26.b8 b8Var2 = null;
                if (strHP != null) {
                    b8Var2 = new k26.b8(strHP);
                }
                arrayList.add(b8Var2);
            }
            bfVar.CQ(arrayList);
            obj = arrayList;
        }
        List list2 = (List) obj;
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = d37.b5.F(bfVar);
        }
        h0.jh jhVar = (h0.jh) objBV2;
        int i100 = i >> 3;
        int i101 = i100 & 14;
        e00.ch chVarQ = Q(bg6Var, g9Var, jhVar, bfVar, (i100 & 112) | i101 | 384);
        int i102 = (i & 112) ^ 48;
        if (i102 <= 32 || !bfVar.L(bg6Var)) {
            z8 = (i & 48) == 32;
        }
        Object objBV3 = bfVar.BV();
        if (z8 || objBV3 == bsVar) {
            objBV3 = new zr(bg6Var, jhVar, (byte) 23);
            bfVar.CQ(objBV3);
        }
        h9.j.H(bg6Var, jhVar, (p69.g) objBV3, bfVar);
        h35.d5 d5VarBN = h35.b7.BN(bfVar);
        boolean zN = bfVar.N(d5VarBN);
        Object objBV4 = bfVar.BV();
        if (zN || objBV4 == bsVar) {
            objBV4 = new c72.c9((Object) d5VarBN, (Object) jhVar, (p58.f) null, (byte) 16);
            bfVar.CQ(objBV4);
        }
        h9.j.P(d5VarBN, jhVar, (p69.j) objBV4, bfVar);
        boolean zL = bfVar.L(d5VarBN);
        if (i24 <= 4 || !bfVar.L(list)) {
            z10 = (i & 6) == 4;
        }
        boolean z15 = zL | z10;
        if (i102 <= 32 || !bfVar.L(bg6Var)) {
            z11 = (i & 48) == 32;
        }
        boolean z16 = z11 | z15;
        Object objBV5 = bfVar.BV();
        Object obj2 = objBV5;
        if (z16 || objBV5 == bsVar) {
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ChatScreenModalBottomSheetDestination.b bVar2 = (ChatScreenModalBottomSheetDestination.b) it2.next();
                e64.w wVar = bg6Var.D;
                e00.df dfVar = bVar2.D;
                zk zkVar = new zk(1, d5VarBN, null, "", "1ac82f1f332e", 0, (byte) 16);
                p51.k kVarC2 = nx.C2(dfVar);
                if (kVarC2 == null) {
                    lqVar = null;
                } else {
                    d73.h hVar = (d73.h) kVarC2.CF;
                    pk pkVar = (pk) kVarC2.CG;
                    boolean z17 = (dfVar == null || !((dfVar instanceof e00.db) || (dfVar instanceof e00.dc))) ? false : hVar instanceof d73.b5;
                    if (wVar.N() || !z17) {
                        lqVar = new lq(wVar, hVar, pkVar, zkVar);
                    } else {
                        lqVar = null;
                    }
                }
                arrayList2.add(lqVar);
            }
            bfVar.CQ(arrayList2);
            obj2 = arrayList2;
        }
        List list3 = (List) obj2;
        boolean zN2 = bfVar.N(list3);
        Object objBV6 = bfVar.BV();
        if (zN2 || objBV6 == bsVar) {
            objBV6 = new d52.c6(list3, (byte) 9);
            bfVar.CQ(objBV6);
        }
        d74.bm.B3(bg6Var, list3, (p69.b) objBV6, bfVar, i101);
        if (list2 != null && list2.isEmpty()) {
            chVar = null;
            break;
        }
        Iterator it3 = list2.iterator();
        do {
            if (!it3.hasNext()) {
                chVar = null;
                break;
            }
            b8Var = (k26.b8) it3.next();
            chVar = chVarQ;
        } while ((b8Var != null ? b8Var.B : null) == null);
        if (chVar == null) {
            bfVar.CD(204500054);
            bfVar.Z(false);
            gVar = null;
        } else {
            bfVar.CD(204500055);
            boolean zN3 = bfVar.N(list2) | bfVar.L(chVar);
            if (i24 <= 4 || !bfVar.N(list)) {
                z12 = (i & 6) == 4;
            }
            boolean z18 = zN3 | z12;
            Object objBV7 = bfVar.BV();
            if (z18 || objBV7 == bsVar) {
                objBV7 = new e0.cv(list2, chVar, list, (byte) 6);
                bfVar.CQ(objBV7);
            }
            gVar = (p69.g) objBV7;
            bfVar.Z(false);
        }
        boolean zBooleanValue = ((Boolean) chVarQ.H.getValue()).booleanValue();
        boolean zL2 = bfVar.L(chVarQ) | bfVar.N(d5VarBN);
        Object objBV8 = bfVar.BV();
        if (zL2 || objBV8 == bsVar) {
            objBV8 = new df5(chVarQ, d5VarBN, (byte) 13);
            bfVar.CQ(objBV8);
        }
        p69.b bVar3 = (p69.b) objBV8;
        boolean zN4 = bfVar.N(list3);
        Object objBV9 = bfVar.BV();
        if (zN4 || objBV9 == bsVar) {
            objBV9 = new d06.v(list3, (byte) 5);
            bfVar.CQ(objBV9);
        }
        p69.g gVar2 = (p69.g) objBV9;
        if (i102 <= 32 || !bfVar.L(bg6Var)) {
            z13 = (i & 48) == 32;
        }
        if (i24 <= 4 || !bfVar.N(list)) {
            z14 = (i & 6) == 4;
        }
        boolean z19 = z14 | z13;
        Object objBV10 = bfVar.BV();
        if (z19 || objBV10 == bsVar) {
            objBV10 = new zr(bg6Var, list, (byte) 24);
            bfVar.CQ(objBV10);
        }
        return new b16.b9(gVar, zBooleanValue, bVar3, gVar2, (p69.g) objBV10, jhVar);
    }

    public static final LinkedHashMap S(List list, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-93290313);
        int iB7 = p52.bl.B7(p52.b3.B5(list, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        for (Object obj : list) {
            ChatScreenModalBottomSheetDestination.b bVar = (ChatScreenModalBottomSheetDestination.b) obj;
            e00.df dfVar = bVar.D;
            g92.t tVarB = null;
            if (dfVar == null) {
                bfVar.CD(1614279243);
                bfVar.Z(false);
            } else {
                boolean z = dfVar instanceof e00.db;
                h9.bs bsVar = h9.l.B;
                if (z) {
                    bfVar.CD(1613909414);
                    String str = bVar.F;
                    if (str == null) {
                        bfVar.CD(1613909413);
                    } else {
                        bfVar.CD(1613909414);
                        k32.cp cpVar = new k32.cp(str);
                        boolean zL = bfVar.L(str);
                        Object objBV = bfVar.BV();
                        if (zL || objBV == bsVar) {
                            objBV = new lg(str, (byte) 18);
                            bfVar.CQ(objBV);
                        }
                        tVarB = d98.dh.B(cpVar, null, (p69.g) objBV, bfVar, 2);
                    }
                    bfVar.Z(false);
                    bfVar.Z(false);
                } else if (dfVar instanceof e00.dd) {
                    bfVar.CD(-2026143753);
                    tVarB = X(((e00.dd) dfVar).B, ph.IMAGE_PREVIEW, bfVar, 48);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1614177688);
                    String str2 = bVar.F;
                    if (str2 == null) {
                        bfVar.CD(1614177687);
                    } else {
                        bfVar.CD(1614177688);
                        k32.cp cpVar2 = new k32.cp(str2);
                        boolean zL2 = bfVar.L(str2);
                        Object objBV2 = bfVar.BV();
                        if (zL2 || objBV2 == bsVar) {
                            objBV2 = new lg(str2, (byte) 19);
                            bfVar.CQ(objBV2);
                        }
                        tVarB = d98.dh.B(cpVar2, null, (p69.g) objBV2, bfVar, 2);
                    }
                    bfVar.Z(false);
                    bfVar.Z(false);
                }
            }
            linkedHashMap.put(obj, tVarB);
        }
        bfVar.Z(false);
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final j81.bf T(ChatScreenModalBottomSheetDestination.PreviewMedia previewMedia, bg6 bg6Var, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        Object[] objArr = {previewMedia, bg6Var};
        int i24 = (i & 112) ^ 48;
        if (i24 <= 32 || !((h9.bf) mVar).L(bg6Var)) {
            z = (i & 48) == 32;
        }
        int i39 = (i & 14) ^ 6;
        if (i39 <= 4 || !((h9.bf) mVar).N(previewMedia)) {
            z8 = (i & 6) == 4;
        }
        h35.c2 c2VarBM = h35.b7.BM(objArr, (p69.j) g51.r.C(mVar, z8 | z, new n3(bg6Var, previewMedia, (byte) 28)), mVar);
        h35.d5 d5VarBN = h35.b7.BN(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(d5VarBN);
        if (i39 <= 4 || !bfVar.L(previewMedia)) {
            z10 = (i & 6) == 4;
        }
        boolean z11 = zL | z10;
        boolean z12 = true;
        if ((i24 <= 32 || !bfVar.L(bg6Var)) && (i & 48) != 32) {
            z12 = false;
        }
        boolean z13 = z12 | z11;
        Object objBV = bfVar.BV();
        if (z13 || objBV == h9.l.B) {
            objBV = new lq(bg6Var.D, previewMedia.B, previewMedia.C, new p(1, d5VarBN, null, "", "1ac82f1f332e", 0));
            bfVar.CQ(objBV);
        }
        return new j81.bf(c2VarBM, (lq) objBV, (byte) 24);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final j81.bf V(e00.cg cgVar, bg6 bg6Var, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        Object[] objArr = {cgVar, bg6Var};
        int i24 = (i & 112) ^ 48;
        if (i24 <= 32 || !((h9.bf) mVar).L(bg6Var)) {
            z = (i & 48) == 32;
        }
        int i39 = (i & 14) ^ 6;
        if (i39 <= 4 || !((h9.bf) mVar).L(cgVar)) {
            z8 = (i & 6) == 4;
        }
        h35.c2 c2VarBM = h35.b7.BM(objArr, (p69.j) g51.r.C(mVar, z8 | z, new n3(bg6Var, cgVar, (byte) 29)), mVar);
        h35.d5 d5VarBN = h35.b7.BN(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(d5VarBN);
        if (i39 <= 4 || !bfVar.L(cgVar)) {
            z10 = (i & 6) == 4;
        }
        boolean z11 = zL | z10;
        boolean z12 = true;
        if ((i24 <= 32 || !bfVar.L(bg6Var)) && (i & 48) != 32) {
            z12 = false;
        }
        boolean z13 = z12 | z11;
        Object objBV = bfVar.BV();
        if (z13 || objBV == h9.l.B) {
            e64.w wVar = bg6Var.D;
            d73.h hVar = cgVar.C;
            objBV = new lq(wVar, hVar, ns.BQ(hVar), new zk(1, d5VarBN, null, "", "1ac82f1f332e", 0, (byte) 17));
            bfVar.CQ(objBV);
        }
        return new j81.bf(c2VarBM, (lq) objBV, (byte) 24);
    }

    public static final g92.t W(String str, h9.m mVar) {
        return d98.dh.B(new k32.cp(str), null, (p69.g) g51.r.C(mVar, ((h9.bf) mVar).L(str), new lg(str, (byte) 17)), mVar, 2);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static final g92.t X(d73.h hVar, ph phVar, h9.m mVar, int i) {
        boolean z;
        if (((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(hVar)) {
            z = (i & 6) == 4;
        }
        boolean z8 = true;
        if (((i & 112) ^ 48) > 32) {
            if (!((h9.bf) mVar).J(phVar.ordinal())) {
                if ((i & 48) != 32) {
                    z8 = false;
                }
            }
        } else if ((i & 48) != 32) {
            z8 = false;
        }
        return d98.dh.B(hVar, phVar, (p69.g) g51.r.C(mVar, z8 | z, new zr(hVar, phVar, (byte) 22)), mVar, 0);
    }
}
