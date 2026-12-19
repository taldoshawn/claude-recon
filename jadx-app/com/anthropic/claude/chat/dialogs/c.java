package com.anthropic.claude.chat.dialogs;

import com.anthropic.claude.chat.dialogs.ChatScreenDialog;
import d37.b5;
import d47.bx;
import d54.s4;
import d54.sl;
import d55.lg;
import d56.br;
import d68.fs;
import d72.rt;
import d73.b3;
import d74.bm;
import d74.x;
import d89.kh;
import d98.b26;
import d98.b45;
import d98.b50;
import d98.bf9;
import d98.bt6;
import d98.ch4;
import d98.dp4;
import d98.mm;
import d98.pd;
import e00.cj;
import e00.dz;
import e00.fg;
import e00.gd;
import e00.jg;
import e00.kq;
import e19.c5;
import e19.cd;
import e19.w;
import e23.n;
import e92.fr;
import e92.jw;
import g51.d;
import g51.r;
import g86.bn;
import g90.d2;
import h34.h2;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import h9.l;
import h9.m;
import i9.k;
import k26.b4;
import k26.bl;
import k32.bp;
import k32.fq;
import k56.mn;
import k67.bc_;
import l08.j;
import org.chromium.net.R;
import p51.b2;
import p69.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:121:0x016a  */
    public static final void B(final b50 b50Var, final mm mmVar, final j jVar, final p69.b bVar, final p69.b bVar2, final g gVar, final g gVar2, final p69.b bVar3, final g gVar3, final g gVar4, final fr frVar, final p69.j jVar2, final g gVar5, final boolean z, final g gVar6, final g gVar7, final d63.c cVar, m mVar, final int i, final int i24, final int i39) {
        boolean z8;
        ct ctVarB5;
        p69.j jVar3;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1644981831);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = (bfVar.L(b50Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i100 |= bfVar.L(mmVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i100 |= (i & 512) == 0 ? bfVar.L(jVar) : bfVar.N(jVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i100 |= bfVar.N(bVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i100 |= bfVar.N(bVar2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i100 |= bfVar.N(gVar) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i100 |= bfVar.N(gVar2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i100 |= bfVar.N(bVar3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i100 |= bfVar.N(gVar3) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i100 |= bfVar.N(gVar4) ? 536870912 : 268435456;
        }
        int i101 = i24;
        if ((i24 & 6) == 0) {
            i101 = i24 | (bfVar.L(frVar) ? 4 : 2);
        }
        int i102 = i39 & 2048;
        if (i102 != 0) {
            i101 |= 48;
        } else if ((i24 & 48) == 0) {
            i101 |= bfVar.N(jVar2) ? 32 : 16;
        }
        int i103 = i39 & 4096;
        if (i103 != 0) {
            i101 |= 384;
        } else if ((i24 & 384) == 0) {
            i101 |= bfVar.N(gVar5) ? 256 : 128;
        }
        int i104 = i39 & 8192;
        if (i104 != 0) {
            i101 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i101 |= bfVar.M(z) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i101 |= bfVar.N(gVar6) ? 16384 : 8192;
        }
        int i105 = i39 & 32768;
        if (i105 != 0) {
            i101 |= 196608;
        } else if ((i24 & 196608) == 0) {
            i101 |= bfVar.N(gVar7) ? 131072 : 65536;
        }
        if ((i24 & 1572864) == 0) {
            i101 |= 524288;
        }
        if ((306783379 & i100) == 306783378) {
            z8 = (i101 & 599187) != 599186;
        }
        if (bfVar.C1(z8, i100 & 1)) {
            bfVar.C6();
            int i106 = i & 1;
            bs bsVar = l.B;
            if (i106 == 0 || bfVar.BC()) {
                if (i102 != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == bsVar) {
                        objBV = new w((byte) 2);
                        bfVar.CQ(objBV);
                    }
                    jVar2 = (p69.j) objBV;
                }
                if (i103 != 0) {
                    gVar5 = null;
                }
                if (i104 != 0) {
                    z = false;
                }
                if (i105 != 0) {
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = new e22.c((byte) 10);
                        bfVar.CQ(objBV2);
                    }
                    gVar7 = (g) objBV2;
                }
                cVar = (d63.c) g17.b.C(d63.c.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            boolean z10 = true;
            if ((i100 & 896) != 256 && ((i100 & 512) == 0 || !bfVar.N(jVar))) {
                z10 = false;
            }
            Object objBV3 = bfVar.BV();
            if (z10 || objBV3 == bsVar) {
                objBV3 = new bx(jVar, (byte) 12);
                bfVar.CQ(objBV3);
            }
            int i107 = (i100 >> 6) & 14;
            if (bc_.N(jVar, (p69.b) objBV3, bfVar)) {
                final p69.j jVar4 = jVar2;
                final g gVar8 = gVar5;
                final g gVar9 = gVar7;
                final d63.c cVar2 = cVar;
                final boolean z11 = z;
                b4.F(jVar, null, null, k.G(-2041727036, new p69.l() { // from class: e23.h
                    /* JADX WARN: Code duplicated, block: B:53:0x01e9  */
                    /* JADX WARN: Code duplicated, block: B:60:0x0215  */
                    /* JADX WARN: Code duplicated, block: B:70:0x0259  */
                    /* JADX WARN: Code duplicated, block: B:82:0x02fa  */
                    @Override // p69.l
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        p69.b bVar4;
                        boolean z12;
                        boolean z13;
                        boolean z14;
                        boolean z15;
                        ChatScreenDialog chatScreenDialog = (ChatScreenDialog) obj2;
                        h9.m mVar2 = (h9.m) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        int iH7 = g51.d.H7(mVar2, chatScreenDialog, iIntValue, iIntValue);
                        bf bfVar2 = (bf) mVar2;
                        boolean zC1 = bfVar2.C1((iH7 & 145) != 144, iH7 & 1);
                        b2 b2Var = b2.B;
                        if (!zC1) {
                            bfVar2.C4();
                            return b2Var;
                        }
                        byte b = 0;
                        if (chatScreenDialog.equals(ChatScreenDialog.Dismissed.INSTANCE)) {
                            bfVar2.CD(236793916);
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        boolean zEquals = chatScreenDialog.equals(ChatScreenDialog.Rename.INSTANCE);
                        mm mmVar2 = mmVar;
                        b50 b50Var2 = b50Var;
                        l08.j jVar5 = jVar;
                        byte b44 = 7;
                        byte b56 = 5;
                        if (zEquals) {
                            bfVar2.CD(236851018);
                            if (mmVar2.NH.B instanceof k26.c) {
                                bfVar2.CD(236906787);
                                String strC = b50Var2.C();
                                c84.j jVarQH = mmVar2.QH();
                                e51.j.G(e51.j.Q(strC, jVarQH != null ? jVarQH.getName() : null, bfVar2, 0), (p69.g) g51.r.C(bfVar2, bfVar2.N(jVar5), new br(jVar5, b44)), (p69.b) g51.r.C(bfVar2, bfVar2.N(jVar5), new b(jVar5, (byte) 2)), null, null, null, null, null, bfVar2, 0, 248);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(237218647);
                                com.anthropic.claude.chat.dialogs.c.C(mmVar2, (p69.b) g51.r.C(bfVar2, bfVar2.N(jVar5), new b(jVar5, (byte) 5)), bfVar2, 0);
                                bfVar2.Z(false);
                            }
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        byte b78 = 6;
                        if (chatScreenDialog.equals(ChatScreenDialog.Delete.INSTANCE)) {
                            bfVar2.CD(237396680);
                            e51.b bVarM = e51.j.M(b50Var2.C(), !((Boolean) mmVar2.T7.getValue()).booleanValue(), bfVar2, 0, 0);
                            fq fqVar = (fq) mmVar2.B26.getValue();
                            e51.j.C(bVarM, (fqVar != null ? fqVar.G() : null) != null, (p69.b) g51.r.C(bfVar2, bfVar2.N(jVar5), new b(jVar5, (byte) 6)), (p69.b) g51.r.C(bfVar2, bfVar2.N(jVar5), new b(jVar5, (byte) 7)), e51.j.N(p52.v.B1(new bp(b50Var2.C())), true, bVarM.M8(), bfVar2, 48), null, bfVar2, 0, 32);
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        if (chatScreenDialog.equals(ChatScreenDialog.VoiceShortcut.INSTANCE)) {
                            bfVar2.CD(238211701);
                            boolean zN = bfVar2.N(jVar5);
                            p69.b bVar5 = bVar;
                            bm.BM((p69.b) g51.r.C(bfVar2, zN | bfVar2.L(bVar5), new d(jVar5, bVar5, b)), (p69.b) g51.r.C(bfVar2, bfVar2.N(jVar5), new b(jVar5, (byte) 8)), bfVar2, 0);
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        boolean z16 = chatScreenDialog instanceof ChatScreenDialog.EndIncognitoChat;
                        bs bsVar2 = h9.l.B;
                        if (z16) {
                            bfVar2.CD(230721822);
                            ChatScreenDialog.EndIncognitoChat endIncognitoChat = (ChatScreenDialog.EndIncognitoChat) chatScreenDialog;
                            com.anthropic.claude.chat.dialogs.b bVarB40 = endIncognitoChat.B40();
                            fr frVar2 = frVar;
                            com.anthropic.claude.chat.dialogs.b bVar6 = com.anthropic.claude.chat.dialogs.b.CH;
                            bfVar2.C8(700439583, Integer.valueOf(bVarB40 == bVar6 ? frVar2.C.N() : -1));
                            boolean zB = mn.B(bfVar2);
                            c6 c6VarBS = h9.j.BS(gVar3, bfVar2);
                            c6 c6VarBS2 = h9.j.BS(jVar4, bfVar2);
                            Object objBV4 = bfVar2.BV();
                            if (objBV4 == bsVar2) {
                                objBV4 = endIncognitoChat.B40() == bVar6 ? frVar2.B() : null;
                                bfVar2.CQ(objBV4);
                            }
                            bt6 bt6Var = (bt6) objBV4;
                            boolean zL = bfVar2.L(c6VarBS);
                            int i108 = iH7 & 112;
                            if (i108 != 32) {
                                z12 = false;
                                if ((iH7 & 64) != 0 && bfVar2.N(chatScreenDialog)) {
                                    z12 = true;
                                }
                            } else {
                                z12 = true;
                            }
                            p69.b bVar7 = (p69.b) g51.r.C(bfVar2, bfVar2.L(frVar2) | z12 | zL | bfVar2.N(bt6Var), new gd(chatScreenDialog, frVar2, bt6Var, c6VarBS, (byte) 9));
                            if (i108 != 32) {
                                z13 = false;
                                if ((iH7 & 64) != 0 && bfVar2.N(chatScreenDialog)) {
                                    z13 = true;
                                }
                            } else {
                                z13 = true;
                            }
                            p69.g gVar10 = (p69.g) g51.r.C(bfVar2, bfVar2.L(c6VarBS2) | z13 | bfVar2.N(bt6Var) | bfVar2.L(frVar2), new cj((Object) chatScreenDialog, (Object) bt6Var, (Object) c6VarBS2, (Object) frVar2, (byte) 16));
                            Object objBV5 = bfVar2.BV();
                            if (objBV5 == bsVar2) {
                                objBV5 = h9.j.BH(Boolean.FALSE);
                                bfVar2.CQ(objBV5);
                            }
                            c6 c6Var = (c6) objBV5;
                            if (i108 != 32) {
                                z14 = false;
                                if ((iH7 & 64) != 0 && bfVar2.N(chatScreenDialog)) {
                                    z14 = true;
                                }
                            } else {
                                z14 = true;
                            }
                            byte b88 = 1;
                            p69.g gVar11 = (p69.g) g51.r.C(bfVar2, bfVar2.L(frVar2) | z14 | bfVar2.N(bt6Var) | bfVar2.N(jVar5), new e16.j(chatScreenDialog, frVar2, bt6Var, jVar5, c6Var, b88));
                            h9.j.L(bfVar2, b2Var, (p69.j) g51.r.C(bfVar2, bfVar2.L(bVar7) | bfVar2.L(gVar11) | bfVar2.L(gVar10), new ch4((Object) gVar11, (Object) bVar7, (Object) gVar10, (byte) 10)));
                            h9.j.J(b2Var, (p69.g) g51.r.C(bfVar2, bfVar2.N(bt6Var) | bfVar2.L(frVar2), new e21.k(bt6Var, frVar2, c6Var, b88)), bfVar2);
                            if (zB) {
                                bfVar2.CD(241105613);
                                bl blVarB39 = endIncognitoChat.B39();
                                int iB38 = endIncognitoChat.B38();
                                Object objBV6 = bfVar2.BV();
                                if (objBV6 == bsVar2) {
                                    objBV6 = Boolean.valueOf(pd.M(mmVar2));
                                    bfVar2.CQ(objBV6);
                                }
                                boolean zBooleanValue = ((Boolean) objBV6).booleanValue();
                                boolean zL2 = bfVar2.L(gVar10) | bfVar2.L(gVar11) | bfVar2.L(bVar7);
                                if (i108 != 32) {
                                    z15 = false;
                                    if ((iH7 & 64) != 0 && bfVar2.N(chatScreenDialog)) {
                                        z15 = true;
                                    }
                                } else {
                                    z15 = true;
                                }
                                boolean zN2 = bfVar2.N(bt6Var) | z15 | zL2 | bfVar2.L(frVar2);
                                p69.g gVar12 = gVar4;
                                rt.K((p69.b) g51.r.C(bfVar2, zN2 | bfVar2.L(gVar12), new sl((Object) gVar11, (Object) gVar10, (Object) chatScreenDialog, (Object) bt6Var, (Object) frVar2, bVar7, (Object) gVar12, (byte) 7)), (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar11) | bfVar2.L(gVar10), new j(gVar11, gVar10, (byte) 0)), blVarB39, iB38, false, zBooleanValue, bfVar2, 196608, 16);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(241908606);
                                bfVar2.Z(false);
                            }
                            bfVar2.Z(false);
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        if (chatScreenDialog.equals(ChatScreenDialog.SaveIncognitoChat.INSTANCE)) {
                            bfVar2.CD(241984432);
                            boolean zN3 = bfVar2.N(jVar5);
                            p69.g gVar13 = gVar8;
                            boolean zL3 = zN3 | bfVar2.L(gVar13);
                            Object objBV7 = bfVar2.BV();
                            if (zL3 || objBV7 == bsVar2) {
                                objBV7 = new kq(jVar5, gVar13, (byte) 3);
                                bfVar2.CQ(objBV7);
                            }
                            d73.p.B0(0, mmVar2, bfVar2, (p69.b) g51.r.C(bfVar2, bfVar2.N(jVar5), new b(jVar5, (byte) 0)), (p69.g) objBV7);
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        if (chatScreenDialog.equals(ChatScreenDialog.MoveVoiceCallHere.INSTANCE)) {
                            bfVar2.CD(242419889);
                            c6 c6VarBS3 = h9.j.BS(bVar2, bfVar2);
                            c6 c6VarBS4 = h9.j.BS(gVar2, bfVar2);
                            Object objBV8 = bfVar2.BV();
                            if (objBV8 == bsVar2) {
                                bp bpVar = (bp) ((p69.b) c6VarBS3.getValue()).invoke();
                                String str = bpVar != null ? bpVar.B : null;
                                objBV8 = str != null ? new bp(str) : null;
                                bfVar2.CQ(objBV8);
                            }
                            bp bpVar2 = (bp) objBV8;
                            String str2 = bpVar2 != null ? bpVar2.B : null;
                            if (str2 == null) {
                                bfVar2.CD(242748644);
                                h9.j.L(bfVar2, b2Var, (p69.j) g51.r.C(bfVar2, bfVar2.N(jVar5), new bf9(jVar5, (byte) 4)));
                                bfVar2.Z(false);
                                bfVar2.Z(false);
                                return b2Var;
                            }
                            Object objM = e8.l.M(242865886, false, bfVar2);
                            if (objM == bsVar2) {
                                objM = h9.j.BH(Boolean.FALSE);
                                bfVar2.CQ(objM);
                            }
                            p69.g gVar14 = (p69.g) g51.r.C(bfVar2, bfVar2.N(jVar5), new fg((Object) jVar5, objM, (byte) 19));
                            p69.g gVar15 = gVar;
                            f07.bs.F((p69.g) g51.r.C(bfVar2, bfVar2.L(gVar15), new k(gVar15, str2, (byte) 0)), bfVar2);
                            h9.j.L(bfVar2, b2Var, (p69.j) g51.r.C(bfVar2, bfVar2.L(c6VarBS3) | bfVar2.L(gVar14) | bfVar2.L(c6VarBS4), new b26(gVar14, c6VarBS3, str2, c6VarBS4)));
                            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142892, bfVar2);
                            boolean zEquals2 = str2.equals(mmVar2.RP);
                            int i109 = R.string._0_resource_name_obfuscated_res_0x7f142890;
                            if (zEquals2) {
                                i109 = R.string._0_resource_name_obfuscated_res_0x7f14288f;
                            }
                            String strS2 = g35.f.S(i109, bfVar2);
                            String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14288a, bfVar2);
                            boolean zL4 = bfVar2.L(gVar14);
                            p69.b bVar8 = bVar3;
                            d2.R(strS, strS2, strS3, bn.CH, (p69.b) g51.r.C(bfVar2, zL4 | bfVar2.L(bVar8), new kh(gVar14, bVar8, (byte) 6)), (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar14) | bfVar2.L(c6VarBS4), new s4(gVar14, c6VarBS4, b56)), null, (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar14) | bfVar2.L(c6VarBS4), new s4(gVar14, c6VarBS4, b78)), null, false, false, null, null, null, false, null, null, false, null, false, false, bfVar2, 3072, 0, 0, 4194112);
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        if (chatScreenDialog.equals(ChatScreenDialog.StopResearch.INSTANCE)) {
                            bfVar2.CD(244424783);
                            x.T((p69.b) g51.r.C(bfVar2, bfVar2.L(mmVar2) | bfVar2.N(jVar5), new c(mmVar2, jVar5, b)), (p69.b) g51.r.C(bfVar2, bfVar2.N(jVar5), new b(jVar5, (byte) 1)), bfVar2, 0);
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        if (chatScreenDialog.equals(ChatScreenDialog.Unasked.INSTANCE)) {
                            bfVar2.CD(244754933);
                            dp4 dp4VarBG = b45.BG(bfVar2);
                            if (dp4VarBG == null) {
                                bfVar2.CD(244754932);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(700631981);
                                boolean zN4 = bfVar2.N(jVar5);
                                p69.g gVar16 = gVar9;
                                ((d43.f) dp4VarBG).B((p69.g) g51.r.C(bfVar2, zN4 | bfVar2.L(gVar16), new fg((byte) 20, (Object) jVar5, gVar16)), bfVar2, 0);
                                bfVar2.Z(false);
                            }
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        if (!(chatScreenDialog instanceof ChatScreenDialog.ShareArtifact)) {
                            throw b5.W(700383529, false, bfVar2);
                        }
                        bfVar2.CD(244967407);
                        ChatScreenDialog.ShareArtifact shareArtifact = (ChatScreenDialog.ShareArtifact) chatScreenDialog;
                        d63.b bVarB = cVar2.B(mmVar2.RP, new b3(shareArtifact.B38().B38()));
                        if (bVarB != null) {
                            bfVar2.CD(245104737);
                            d68.fr frVarB = fs.B(bfVar2, 0, 1);
                            boolean zL5 = bfVar2.L(frVarB) | bfVar2.L(mmVar2);
                            boolean z17 = z11;
                            boolean zN5 = bfVar2.N(jVar5) | zL5 | bfVar2.M(z17) | bfVar2.N(bVarB);
                            Object objBV9 = bfVar2.BV();
                            if (zN5 || objBV9 == bsVar2) {
                                objBV9 = new m(frVarB, mmVar2, z17, bVarB, jVar5);
                                bfVar2.CQ(objBV9);
                            }
                            p69.j jVar6 = (p69.j) objBV9;
                            d67.m mVar3 = new d67.m(shareArtifact.B38().B39(), bVarB.B38(), bVarB.F2(), mmVar2.RP, shareArtifact.B38().B41(), shareArtifact.B38().BW(), shareArtifact.B38().B42());
                            if (!frVarB.L) {
                                jVar6 = null;
                            }
                            d73.h hVarBW = shareArtifact.B38().BW();
                            if (hVarBW == null || !shareArtifact.B38().B40()) {
                                hVarBW = null;
                            }
                            if (hVarBW == null) {
                                bfVar2.CD(246294919);
                                bfVar2.Z(false);
                                bVar4 = null;
                            } else {
                                bfVar2.CD(246294920);
                                e64.w wVar = mmVar2.R6;
                                p69.b bVar9 = (p69.b) g51.r.C(bfVar2, bfVar2.N(jVar5), new b(jVar5, (byte) 3));
                                d73.h hVar = hVarBW;
                                p69.b bVarB2 = h2.B((p69.b) g51.r.C(bfVar2, bfVar2.L(wVar) | bfVar2.L(hVarBW) | bfVar2.L(bVar9), new e04.q(wVar, hVar, bVar9, false, (byte) 14)), bfVar2, 0);
                                bVar4 = (p69.b) g51.r.C(bfVar2, bfVar2.L(wVar) | bfVar2.L(hVarBW) | bfVar2.L(bVarB2) | bfVar2.L(bVar9), new gd(wVar, hVar, bVarB2, bVar9, (byte) 10));
                                bfVar2.Z(false);
                            }
                            p69.g gVar17 = gVar6;
                            io.sentry.config.b.M(mVar3, jVar6, bVar4, (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar17) | bfVar2.N(bVarB), new c5((Object) gVar17, (Object) bVarB, (byte) 10)), (p69.b) g51.r.C(bfVar2, bfVar2.N(jVar5), new b(jVar5, (byte) 4)), bfVar2, 0);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(246562233);
                            h9.j.L(bfVar2, b2Var, (p69.j) g51.r.C(bfVar2, bfVar2.N(jVar5), new bf9(jVar5, b56)));
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(false);
                        return b2Var;
                    }
                }, bfVar), bfVar, i107 | 3072, 6);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar3 = new p69.j() { // from class: e23.g
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        b2 b2Var = b2.B;
                        int i108 = i24;
                        int i109 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i109 | 1);
                                int iC3 = h9.j.C2(i108);
                                com.anthropic.claude.chat.dialogs.c.B(b50Var, mmVar, jVar, bVar, bVar2, gVar, gVar2, bVar3, gVar3, gVar4, frVar, jVar2, gVar5, z, gVar6, gVar7, cVar, (h9.m) obj, iC2, iC3, i39);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i109 | 1);
                                int iC5 = h9.j.C2(i108);
                                com.anthropic.claude.chat.dialogs.c.B(b50Var, mmVar, jVar, bVar, bVar2, gVar, gVar2, bVar3, gVar3, gVar4, frVar, jVar2, gVar5, z, gVar6, gVar7, cVar, (h9.m) obj, iC4, iC5, i39);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar3;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar3 = new p69.j() { // from class: e23.g
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    b2 b2Var = b2.B;
                    int i108 = i24;
                    int i109 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i109 | 1);
                            int iC3 = h9.j.C2(i108);
                            com.anthropic.claude.chat.dialogs.c.B(b50Var, mmVar, jVar, bVar, bVar2, gVar, gVar2, bVar3, gVar3, gVar4, frVar, jVar2, gVar5, z, gVar6, gVar7, cVar, (h9.m) obj, iC2, iC3, i39);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i109 | 1);
                            int iC5 = h9.j.C2(i108);
                            com.anthropic.claude.chat.dialogs.c.B(b50Var, mmVar, jVar, bVar, bVar2, gVar, gVar2, bVar3, gVar3, gVar4, frVar, jVar2, gVar5, z, gVar6, gVar7, cVar, (h9.m) obj, iC4, iC5, i39);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void C(final mm mmVar, final p69.b bVar, m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(1002175810);
        int iG7 = d.G7(bfVar, bVar, i, d.F(bfVar, mmVar, i, i));
        if (d.J6(bfVar, iG7)) {
            jw jwVar = mmVar.ZT;
            b2 b2Var = b2.B;
            final byte b = 0;
            if (jwVar == null) {
                bfVar.CD(1502038758);
                ctVarB5 = d26.g.D(b2Var, (p69.j) r.C(bfVar, r.D(iG7, 32), new jg(bVar, (byte) 3)), bfVar, false);
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: e23.f
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            b2 b2Var2 = b2.B;
                            int i24 = i;
                            p69.b bVar2 = bVar;
                            mm mmVar2 = mmVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b44) {
                                case 0:
                                    com.anthropic.claude.chat.dialogs.c.C(mmVar2, bVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.chat.dialogs.c.C(mmVar2, bVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var2;
                        }
                    };
                }
            } else {
                bfVar.CD(1502156000);
                bfVar.Z(false);
                e89.pd pdVar = (e89.pd) jwVar.B.invoke(bfVar, 0);
                byte b44 = 4;
                boolean zD = r.D(iG7, 4);
                Object objBV = bfVar.BV();
                if (zD || objBV == l.B) {
                    String strB40 = pdVar.B40();
                    if (!((Boolean) jwVar.G.getValue()).booleanValue()) {
                        z = strB40 != null;
                    }
                    objBV = Boolean.valueOf(z);
                    bfVar.CQ(objBV);
                }
                if (((Boolean) objBV).booleanValue()) {
                    bfVar.CD(1502448981);
                    e51.j.G(e51.j.P(mmVar.NH.B, pdVar.B40(), (p69.j) ((p70.m) r.C(bfVar, bfVar.L(jwVar), new dz(jwVar, (byte) 6))), bfVar), (g) r.C(bfVar, r.D(iG7, 32), new lg(bVar, (byte) 22)), bVar, null, pdVar.getTitle(), pdVar.B38(), pdVar.B39(), pdVar.B41(), bfVar, (iG7 << 3) & 896, 8);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1503025085);
                    h9.j.L(bfVar, b2Var, (p69.j) r.C(bfVar, r.D(iG7, 32), new jg(bVar, b44)));
                    bfVar.Z(false);
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar = new p69.j() { // from class: e23.f
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    b2 b2Var2 = b2.B;
                    int i24 = i;
                    p69.b bVar2 = bVar;
                    mm mmVar2 = mmVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.chat.dialogs.c.C(mmVar2, bVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            com.anthropic.claude.chat.dialogs.c.C(mmVar2, bVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var2;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void D(j jVar) {
        jVar.H(new n((byte) 0), new cd(new ChatScreenDialog[]{ChatScreenDialog.Dismissed.INSTANCE}, (byte) 2));
    }
}
