package com.anthropic.claude.chat.bottomsheet;

import com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d38.gp;
import d54.bp9;
import d54.t9;
import d71.kg;
import d72.n5;
import d72.nh;
import d72.nt;
import d72.nw;
import d98.b14;
import d98.bb2;
import d98.bf9;
import d98.bg6;
import d98.bs7;
import d98.c56;
import d98.c58;
import d98.df5;
import d98.dq8;
import d98.mm;
import d98.ws;
import d98.zk;
import d98.zr;
import d98.zs;
import e00.lg;
import e32.k0;
import e89.gj;
import e89.n3;
import e89.n4;
import e89.n6;
import e89.rl;
import e89.rm;
import e89.rp;
import e89.sj;
import e89.sz;
import e89.t1;
import e89.t5;
import e89.v8;
import e89.w0;
import e89.w2;
import e89.xt;
import e92.gt;
import f33.cd6;
import f33.cd8;
import f41.fx;
import f41.g8;
import f41.g9;
import f88.td;
import h14.h8;
import h14.j5;
import h14.j6;
import java.util.HashMap;
import k09.lq;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class bq {
    public static final ChatScreenModalBottomSheetDestination.ViewCollapsedTools B = new ChatScreenModalBottomSheetDestination.ViewCollapsedTools(p52.b9.CF, null, 14);

    /* JADX WARN: Code duplicated, block: B:152:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:198:0x030f  */
    /* JADX WARN: Code duplicated, block: B:216:0x036b  */
    public static final void B(final mm mmVar, final boolean z, final k0 k0Var, final l08.j jVar, final bb2 bb2Var, final p69.b bVar, final p69.b bVar2, final c58 c58Var, final e52.fd fdVar, final gt gtVar, final p69.g gVar, final p69.l lVar, final p25.bd bdVar, final p69.k kVar, final p69.g gVar2, final p69.g gVar3, final p69.b bVar3, final p69.g gVar4, final p69.b bVar4, final p69.b bVar5, final p69.b bVar6, final boolean z8, h9.m mVar, final int i, final int i24, final int i39) {
        boolean z10;
        h9.ct ctVarB5;
        p69.j jVar2;
        final g8 g8VarF;
        f34.g gVarF;
        lg lgVar;
        boolean z11;
        boolean z12;
        gj gjVar = mmVar.XB;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1464546091);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = (bfVar.L(mmVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i100 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i100 |= (i & 512) == 0 ? bfVar.L(k0Var) : bfVar.N(k0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i100 |= (i & 4096) == 0 ? bfVar.L(jVar) : bfVar.N(jVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i100 |= bfVar.L(bb2Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i100 |= bfVar.N(bVar) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i100 |= bfVar.N(bVar2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i100 |= bfVar.L(c58Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i100 |= bfVar.L(fdVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i100 |= bfVar.L(gtVar) ? 536870912 : 268435456;
        }
        int i101 = i24;
        if ((i24 & 6) == 0) {
            i101 = i24 | (bfVar.N(gVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i101 |= bfVar.N(lVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i101 |= (i24 & 512) == 0 ? bfVar.L(bdVar) : bfVar.N(bdVar) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i101 |= bfVar.N(kVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i101 |= bfVar.N(gVar2) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i101 |= bfVar.N(gVar3) ? 131072 : 65536;
        }
        if ((i24 & 1572864) == 0) {
            i101 |= bfVar.N(bVar3) ? 1048576 : 524288;
        }
        if ((i24 & 12582912) == 0) {
            i101 |= bfVar.N(gVar4) ? 8388608 : 4194304;
        }
        if ((i24 & 100663296) == 0) {
            i101 |= bfVar.N(bVar4) ? 67108864 : 33554432;
        }
        if ((i24 & 805306368) == 0) {
            i101 |= bfVar.N(bVar5) ? 536870912 : 268435456;
        }
        int i102 = i39;
        if ((i39 & 6) == 0) {
            i102 = i39 | (bfVar.N(bVar6) ? 4 : 2);
        }
        if ((i39 & 48) == 0) {
            i102 |= bfVar.M(z8) ? 32 : 16;
        }
        if ((i100 & 306783379) == 306783378 && (i101 & 306783379) == 306783378) {
            z10 = (i102 & 19) != 18;
        }
        if (bfVar.C1(z10, i100 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            final p90.b8 b8Var = (p90.b8) objBV;
            final g37.j jVar3 = (g37.j) g17.b.C(g37.j.class, bfVar);
            boolean z13 = (i101 & 112) == 32;
            Object objBV2 = bfVar.BV();
            if (z13 || objBV2 == bsVar) {
                objBV2 = lVar != null ? new e00.dx(lVar, (byte) 0) : null;
                bfVar.CQ(objBV2);
            }
            final p69.k kVar2 = (p69.k) objBV2;
            xt xtVar = gjVar.CN;
            if (xtVar == null) {
                bfVar.CD(-2011508602);
                bfVar.Z(false);
                g8VarF = null;
            } else {
                bfVar.CD(1320585947);
                g8VarF = ((g9) xtVar).F(bfVar);
                bfVar.Z(false);
            }
            v8 v8Var = gjVar.C3;
            if (v8Var == null) {
                bfVar.CD(-2011450043);
                bfVar.Z(false);
                gVarF = null;
            } else {
                bfVar.CD(1320587836);
                gVarF = ((fx) v8Var).F(bfVar);
                bfVar.Z(false);
            }
            if (gVarF == null) {
                bfVar.CD(-2011434388);
                bfVar.Z(false);
                lgVar = null;
            } else {
                bfVar.CD(-2011434387);
                boolean zL = bfVar.L(gVarF) | ((i100 & 14) == 4);
                Object objBV3 = bfVar.BV();
                if (zL || objBV3 == bsVar) {
                    objBV3 = new lg(gVarF, new b14(mmVar, (byte) 16), new b14(mmVar, (byte) 17));
                    bfVar.CQ(objBV3);
                }
                lgVar = (lg) objBV3;
                bfVar.Z(false);
            }
            final d77.d dVarC5 = f81.b9.C5("chat.modal_bottom_sheet", h47.d.BK(mmVar.RP, mmVar.NH.BT), d98.cz.B0((l01.bd) bfVar.Q(l01.bf.B)).C, null, bfVar, 6, 8);
            final lg lgVar2 = lgVar;
            int i103 = i101 >> 21;
            C(bb2Var, bVar4, bVar5, i9.k.G(-419287292, new p69.m() { // from class: e00.dv
                @Override // p69.m
                public final Object X5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    ChatScreenFileSheetDestination.SheetBesideTheChat sheetBesideTheChat = (ChatScreenFileSheetDestination.SheetBesideTheChat) obj;
                    l8 l8Var = (l8) obj2;
                    p69.b bVar7 = (p69.b) obj3;
                    h9.m mVar2 = (h9.m) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    int iGB = g51.d.GB(mVar2, bVar7, iIntValue, g51.d.H7(mVar2, l8Var, iIntValue, g51.d.H4(mVar2, sheetBesideTheChat, iIntValue, iIntValue)));
                    if (g51.d.JC(mVar2, iGB)) {
                        int iK = zs.K(sheetBesideTheChat);
                        boolean z14 = false;
                        if (iK == -1) {
                            throw d37.b5.W(791839944, false, (h9.bf) mVar2);
                        }
                        mm mmVar2 = mmVar;
                        if (iK != 0) {
                            h9.bf bfVar2 = (h9.bf) mVar2;
                            bfVar2.CD(791853109);
                            h9.j.C(k67.dq.C.B(bVar6), i9.k.G(-1418052763, new d48.c(sheetBesideTheChat, mmVar2, bVar4, bVar5, bVar7, z14, (byte) 18), bfVar2), bfVar2, 56);
                            bfVar2.Z(false);
                        } else {
                            h9.bf bfVar3 = (h9.bf) mVar2;
                            bfVar3.CD(791842778);
                            com.anthropic.claude.chat.bottomsheet.d2.B(((ChatScreenFileSheetDestination.ViewCollapsedTools) sheetBesideTheChat).B38(), mmVar2, jVar, bb2Var, c58Var, gVar, gVar4, kVar2, g8VarF, lgVar2, bdVar, dVarC5, b8Var, bVar7, l8Var, null, null, bfVar3, ((iGB << 3) & 7168) | ((iGB << 9) & 57344), 98304);
                            bfVar3.Z(false);
                        }
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((i100 >> 12) & 14) | 3072 | (i103 & 112) | (i103 & 896));
            int i104 = i100 & 7168;
            if (i104 != 2048) {
                z11 = false;
                if ((i100 & 4096) != 0 && bfVar.N(jVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            Object objBV4 = bfVar.BV();
            if (z11 || objBV4 == bsVar) {
                objBV4 = new d47.bx(jVar, (byte) 10);
                bfVar.CQ(objBV4);
            }
            int i105 = (i100 >> 9) & 14;
            if (k67.bc_.N(jVar, (p69.b) objBV4, bfVar)) {
                bfVar.CD(-2009579347);
                bfVar.Z(false);
                if (i104 != 2048) {
                    z12 = false;
                    if ((i100 & 4096) != 0 && bfVar.L(jVar)) {
                        z12 = true;
                    }
                } else {
                    z12 = true;
                }
                Object objBV5 = bfVar.BV();
                if (z12 || objBV5 == bsVar) {
                    objBV5 = new e00.bg();
                    bfVar.CQ(objBV5);
                }
                final e00.bg bgVar = (e00.bg) objBV5;
                boolean z14 = true;
                if (i104 != 2048 && ((i100 & 4096) == 0 || !bfVar.L(jVar))) {
                    z14 = false;
                }
                Object objBV6 = bfVar.BV();
                if (z14 || objBV6 == bsVar) {
                    objBV6 = h9.dl.C(new d47.bx(jVar, (byte) 11));
                    bfVar.CQ(objBV6);
                }
                h9.dq dqVar = (h9.dq) objBV6;
                Boolean bool = (Boolean) dqVar.getValue();
                bool.getClass();
                boolean zL2 = bfVar.L(dqVar) | bfVar.L(bgVar);
                Object objBV7 = bfVar.BV();
                if (zL2 || objBV7 == bsVar) {
                    objBV7 = new gp(bgVar, dqVar, (p58.f) null, (byte) 9);
                    bfVar.CQ(objBV7);
                }
                h9.j.L(bfVar, bool, (p69.j) objBV7);
                final j5 j5Var = (j5) bfVar.Q(j6.B);
                final boolean zBooleanValue = ((Boolean) bfVar.Q(l01.n.B)).booleanValue();
                i9.d dVarG = i9.k.G(-539485425, new p69.k() { // from class: e00.dw
                    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
                    @Override // p69.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        boolean z15;
                        final ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination = (ChatScreenModalBottomSheetDestination) obj;
                        h9.m mVar2 = (h9.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= (iIntValue & 8) == 0 ? ((h9.bf) mVar2).L(chatScreenModalBottomSheetDestination) : ((h9.bf) mVar2).N(chatScreenModalBottomSheetDestination) ? 4 : 2;
                        }
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        if (bfVar2.C1((iIntValue & 19) != 18, iIntValue & 1)) {
                            ChatScreenModalBottomSheetDestination.Closed closed = ChatScreenModalBottomSheetDestination.Closed.INSTANCE;
                            final l08.j jVar4 = jVar;
                            l01.bn.B(jVar4, closed, bfVar2, 48);
                            boolean zN = bfVar2.N(jVar4);
                            Object objBV8 = bfVar2.BV();
                            h9.bs bsVar2 = h9.l.B;
                            if (zN || objBV8 == bsVar2) {
                                objBV8 = new k74.b(jVar4, closed, (byte) 16);
                                bfVar2.CQ(objBV8);
                            }
                            final p69.b bVarD = l01.bn.D("rememberCloseThroughThisEntry", jVar4, closed, (p69.g) objBV8, bfVar2, 454);
                            boolean zBN = k67.bc_.BN(false, bfVar2, 1);
                            final p69.b bVarF = l01.bn.F(jVar4, closed, bfVar2);
                            final h14.j5 j5Var2 = j5Var;
                            boolean zL3 = bfVar2.L(j5Var2);
                            if ((iIntValue & 14) != 4) {
                                z15 = false;
                                if ((iIntValue & 8) != 0 && bfVar2.N(chatScreenModalBottomSheetDestination)) {
                                    z15 = true;
                                }
                            } else {
                                z15 = true;
                            }
                            boolean zL4 = bfVar2.L(bVarF) | z15 | zL3 | bfVar2.L(bVarD);
                            final bb2 bb2Var2 = bb2Var;
                            boolean zL5 = bfVar2.L(bb2Var2) | zL4;
                            final mm mmVar2 = mmVar;
                            boolean zL6 = zL5 | bfVar2.L(mmVar2) | bfVar2.N(jVar4) | bfVar2.M(zBN);
                            Object objBV9 = bfVar2.BV();
                            if (zL6 || objBV9 == bsVar2) {
                                objBV9 = new t9((Object) j5Var2, (Object) chatScreenModalBottomSheetDestination, bVarF, (Object) bVarD, (Object) bb2Var2, (Object) mmVar2, (Object) jVar4, zBN, (byte) 1);
                                bfVar2.CQ(objBV9);
                            }
                            final p69.b bVar7 = (p69.b) objBV9;
                            boolean zL7 = bfVar2.L(j5Var2) | bfVar2.L(bVarF) | bfVar2.N(jVar4);
                            Object objBV10 = bfVar2.BV();
                            if (zL7 || objBV10 == bsVar2) {
                                objBV10 = new ws(j5Var2, bVarF, jVar4, (byte) 24);
                                bfVar2.CQ(objBV10);
                            }
                            final p69.b bVar8 = (p69.b) objBV10;
                            p69.b bVar9 = (p69.b) bfVar2.Q(j93.br.C);
                            Object objBV11 = bfVar2.BV();
                            if (objBV11 == bsVar2) {
                                boolean z16 = false;
                                if ((chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.BackgroundTasks.INSTANCE) || chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.SessionDetails.INSTANCE)) && ((Boolean) bVar9.invoke()).booleanValue()) {
                                    z16 = true;
                                }
                                objBV11 = Boolean.valueOf(z16);
                                bfVar2.CQ(objBV11);
                            }
                            final boolean zBooleanValue2 = ((Boolean) objBV11).booleanValue();
                            final p69.g gVar5 = gVar2;
                            final p69.l lVar2 = lVar;
                            final c58 c58Var2 = c58Var;
                            final p69.g gVar6 = gVar;
                            final p69.g gVar7 = gVar4;
                            final p69.k kVar3 = kVar2;
                            final f41.g8 g8Var = g8VarF;
                            final lg lgVar3 = lgVar2;
                            final p25.bd bdVar2 = bdVar;
                            final d77.d dVar = dVarC5;
                            final p90.b8 b8Var2 = b8Var;
                            final p69.k kVar4 = kVar;
                            final e92.gt gtVar2 = gtVar;
                            final boolean z17 = z;
                            final e32.k0 k0Var2 = k0Var;
                            final p69.g gVar8 = gVar3;
                            final e52.fd fdVar2 = fdVar;
                            final g37.j jVar5 = jVar3;
                            final boolean z18 = zBooleanValue;
                            final p69.b bVar10 = bVar3;
                            final p69.b bVar11 = bVar;
                            final p69.b bVar12 = bVar2;
                            com.anthropic.claude.chat.bottomsheet.k.D(mmVar2, chatScreenModalBottomSheetDestination, z8, bgVar, i9.k.G(-841029762, new p69.j() { // from class: e00.dq
                                /* JADX WARN: Code duplicated, block: B:100:0x0363  */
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
                                @Override // p69.j
                                public final Object invoke(Object obj4, Object obj5) {
                                    p77.b bVar13;
                                    b16.b9 b9VarCT;
                                    h9.bf bfVar3;
                                    h9.bf bfVar4;
                                    p69.g gVar9;
                                    rl rlVarF;
                                    w0 w0VarFB;
                                    i9.d dVarG2;
                                    e52.f8 f8VarCC;
                                    h9.m mVar3 = (h9.m) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    h9.bf bfVar5 = (h9.bf) mVar3;
                                    boolean zC1 = bfVar5.C1((iIntValue2 & 3) != 2, iIntValue2 & 1);
                                    p51.b2 b2Var = p51.b2.B;
                                    if (zC1) {
                                        boolean z19 = zBooleanValue2;
                                        bb2 bb2Var3 = bb2Var2;
                                        p69.g gVar10 = gVar5;
                                        p69.l lVar3 = lVar2;
                                        p69.b bVar14 = bVarF;
                                        mm mmVar3 = mmVar2;
                                        l08.j jVar6 = jVar4;
                                        c58 c58Var3 = c58Var2;
                                        p69.g gVar11 = gVar6;
                                        p69.g gVar12 = gVar7;
                                        p69.k kVar5 = kVar3;
                                        f41.g8 g8Var2 = g8Var;
                                        lg lgVar4 = lgVar3;
                                        p25.bd bdVar3 = bdVar2;
                                        d77.d dVar2 = dVar;
                                        p90.b8 b8Var3 = b8Var2;
                                        ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination2 = chatScreenModalBottomSheetDestination;
                                        Object obj6 = h9.l.B;
                                        if (z19) {
                                            bfVar5.CD(1721616150);
                                            boolean zL8 = bfVar5.L(bb2Var3) | bfVar5.L(gVar10) | bfVar5.L(lVar3) | bfVar5.L(bVar14);
                                            Object objBV12 = bfVar5.BV();
                                            if (zL8 || objBV12 == obj6) {
                                                objBV12 = new kv(bb2Var3, gVar10, lVar3, bVar14);
                                                if (!chatScreenModalBottomSheetDestination2.equals(ChatScreenModalBottomSheetDestination.SessionDetails.INSTANCE)) {
                                                    objBV12 = null;
                                                }
                                                bfVar5.CQ(objBV12);
                                            }
                                            com.anthropic.claude.chat.bottomsheet.d2.B(com.anthropic.claude.chat.bottomsheet.bq.B, mmVar3, jVar6, bb2Var3, c58Var3, gVar11, gVar12, kVar5, g8Var2, lgVar4, bdVar3, dVar2, b8Var3, bVar14, null, chatScreenModalBottomSheetDestination2, (kv) objBV12, bfVar5, 0, 16384);
                                            bfVar5.Z(false);
                                            return b2Var;
                                        }
                                        bfVar5.CD(1722213892);
                                        bfVar5.Z(false);
                                        if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.Closed) {
                                            bfVar5.CD(1722314146);
                                            bfVar5.Z(false);
                                            return b2Var;
                                        }
                                        if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.VoiceFeedback) {
                                            bfVar5.CD(-775722896);
                                            ChatScreenModalBottomSheetDestination.VoiceFeedback voiceFeedback = (ChatScreenModalBottomSheetDestination.VoiceFeedback) chatScreenModalBottomSheetDestination2;
                                            com.anthropic.claude.chat.bottomsheet.bw.B(voiceFeedback, jVar6, mmVar3.BB7, mmVar3.XS(voiceFeedback.B), bfVar5, ChatScreenModalBottomSheetDestination.VoiceFeedback.JX | 512);
                                            bfVar5.Z(false);
                                            return b2Var;
                                        }
                                        if (!chatScreenModalBottomSheetDestination2.equals(ChatScreenModalBottomSheetDestination.VoiceSettings.INSTANCE) && !chatScreenModalBottomSheetDestination2.equals(ChatScreenModalBottomSheetDestination.PrivacySettings.INSTANCE)) {
                                            boolean z20 = chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.NotDelivered;
                                            e92.gt gtVar3 = gtVar2;
                                            if (z20) {
                                                bfVar5.CD(-775709147);
                                                ChatScreenModalBottomSheetDestination.NotDelivered notDelivered = (ChatScreenModalBottomSheetDestination.NotDelivered) chatScreenModalBottomSheetDestination2;
                                                boolean zL9 = bfVar5.L(notDelivered.B);
                                                Object objBV13 = bfVar5.BV();
                                                if (zL9 || objBV13 == obj6) {
                                                    h9.bs bsVar3 = h9.bs.CL;
                                                    fm fmVar = new fm(mmVar3, notDelivered, (byte) 6);
                                                    f75.q qVar = h9.dl.B;
                                                    objBV13 = new h9.b3(bsVar3, fmVar);
                                                    bfVar5.CQ(objBV13);
                                                }
                                                h9.dq dqVar2 = (h9.dq) objBV13;
                                                String str = notDelivered.B;
                                                HashMap map = gtVar3.B;
                                                k32.d5 d5Var = new k32.d5(str);
                                                Object jhVar = map.get(d5Var);
                                                if (jhVar == null) {
                                                    jhVar = new h0.jh();
                                                    map.put(d5Var, jhVar);
                                                }
                                                h0.jh jhVar2 = (h0.jh) jhVar;
                                                td tdVar = (td) dqVar2.getValue();
                                                e52.f8 f8VarB = null;
                                                if (tdVar != null && (f8VarCC = n5.CC(tdVar, notDelivered.B, c58Var3.B)) != null) {
                                                    c78.d dVarPV = mmVar3.PV();
                                                    f8VarB = e52.f8.B(f8VarCC, dVarPV != null ? dVarPV.G : null);
                                                }
                                                nh.W(f8VarB, mmVar3.Q2.K(), mmVar3.R7(), jhVar2, (p69.g) g51.r.C(bfVar5, bfVar5.L(gtVar3) | bfVar5.L(jhVar2), new fg(gtVar3, jhVar2, (byte) 6)), (p69.b) ((p70.m) g51.r.C(bfVar5, bfVar5.N(jVar6), new com.anthropic.claude.chat.bottomsheet.d8(0, jVar6, null, "", "c1bebb4ca5f4", 1))), bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.WaitingMessages) {
                                                bfVar5.CD(-775699614);
                                                h9.j.C(d81.bl.B.B(null), i9.k.G(2048813312, new d77.c4(mmVar3, jVar6, c58Var3, (byte) 25), bfVar5), bfVar5, 56);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SessionEdits) {
                                                bfVar5.CD(-775693009);
                                                ChatScreenModalBottomSheetDestination.SessionEdits sessionEdits = (ChatScreenModalBottomSheetDestination.SessionEdits) chatScreenModalBottomSheetDestination2;
                                                if (sessionEdits.B38()) {
                                                    bfVar5.CD(-775690585);
                                                    bfVar5.Z(false);
                                                } else {
                                                    bfVar5.CD(1723410709);
                                                    boolean zN2 = bfVar5.N(jVar6);
                                                    Object objBV14 = bfVar5.BV();
                                                    if (zN2 || objBV14 == obj6) {
                                                        objBV14 = new c56(0, jVar6, null, "", "c1bebb4ca5f4", 1, (byte) 18);
                                                        bfVar5.CQ(objBV14);
                                                    }
                                                    bfVar5.Z(false);
                                                    bVar14 = (p69.b) ((p70.m) objBV14);
                                                }
                                                boolean zN3 = bfVar5.N(jVar6);
                                                Object objBV15 = bfVar5.BV();
                                                if (zN3 || objBV15 == obj6) {
                                                    objBV15 = new c56(0, jVar6, null, "", "c1bebb4ca5f4", 1, (byte) 19);
                                                    bfVar5.CQ(objBV15);
                                                }
                                                com.anthropic.claude.chat.bottomsheet.cf.H(sessionEdits, mmVar3, bVar14, null, (p69.b) ((p70.m) objBV15), null, bfVar5, 0, 40);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.StartupChecklist) {
                                                bfVar5.CD(-775685960);
                                                ChatScreenModalBottomSheetDestination.StartupChecklist startupChecklist = (ChatScreenModalBottomSheetDestination.StartupChecklist) chatScreenModalBottomSheetDestination2;
                                                t5 t5Var = mmVar3.XB.C0;
                                                nt.F(t5Var, true, false, (p69.b) ((p70.m) g51.r.C(bfVar5, bfVar5.N(jVar6), new com.anthropic.claude.chat.bottomsheet.c4(0, jVar6, null, "", "c1bebb4ca5f4", 1))), bfVar5, 432);
                                                if (t5Var != null) {
                                                    bfVar5.CD(-1140130930);
                                                    nw.J(startupChecklist.B.B, (p69.b) ((p70.m) g51.r.C(bfVar5, bfVar5.N(jVar6), new com.anthropic.claude.chat.bottomsheet.c5(0, jVar6, null, "", "c1bebb4ca5f4", 1))), mmVar3.F3(), false, null, null, false, null, null, null, false, null, null, i9.k.G(2047512006, new bs7(t5Var, startupChecklist, (byte) 10), bfVar5), bfVar5, 0, 3072, 8184);
                                                    bfVar5.Z(false);
                                                } else {
                                                    bfVar5.CD(-1139861850);
                                                    bfVar5.Z(false);
                                                }
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SessionGitPills) {
                                                bfVar5.CD(-775681644);
                                                n6 n6Var = mmVar3.XB.B4;
                                                n3 n3Var = null;
                                                if (n6Var == null) {
                                                    bfVar5.CD(97836253);
                                                    bfVar5.Z(false);
                                                } else {
                                                    bfVar5.CD(-135391324);
                                                    boolean zL10 = bfVar5.L(gVar10);
                                                    Object objBV16 = bfVar5.BV();
                                                    if (zL10 || objBV16 == obj6) {
                                                        objBV16 = new n4(gVar10);
                                                        bfVar5.CQ(objBV16);
                                                    }
                                                    n4 n4Var = (n4) objBV16;
                                                    bfVar5.CD(1408592736);
                                                    f16.xt xtVarB9 = f41.cn.B9(((f41.dn) n6Var).CF, bfVar5);
                                                    if (xtVarB9 == null) {
                                                        bfVar5.Z(false);
                                                    } else {
                                                        if (xtVarB9.CJ.G().isEmpty()) {
                                                            xtVarB9 = null;
                                                        }
                                                        if (xtVarB9 != null) {
                                                            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14074a, bfVar5);
                                                            boolean zL11 = bfVar5.L(xtVarB9) | bfVar5.L(strS) | bfVar5.L(n4Var);
                                                            Object objBV17 = bfVar5.BV();
                                                            if (zL11 || objBV17 == obj6) {
                                                                p69.g gVar13 = n4Var.B;
                                                                objBV17 = new n3(new i9.d(1189080143, new f38.d(xtVarB9, gVar13 != null ? new f20.c8(gVar13, (byte) 26) : null, (byte) 2), true), strS);
                                                                bfVar5.CQ(objBV17);
                                                            }
                                                            n3Var = (n3) objBV17;
                                                            bfVar5.Z(false);
                                                        } else {
                                                            bfVar5.Z(false);
                                                        }
                                                    }
                                                    bfVar5.Z(false);
                                                }
                                                nt.F(n3Var, true, false, (p69.b) ((p70.m) g51.r.C(bfVar5, bfVar5.N(jVar6), new c56(0, jVar6, null, "", "c1bebb4ca5f4", 1, (byte) 29))), bfVar5, 432);
                                                if (n3Var != null) {
                                                    bfVar5.CD(98048480);
                                                    nw.J(n3Var.B, (p69.b) ((p70.m) g51.r.C(bfVar5, bfVar5.N(jVar6), new fr(0, jVar6, null, "", "c1bebb4ca5f4", 1, (byte) 0))), mmVar3.F3(), false, null, null, false, null, null, null, false, null, null, i9.k.G(1205439471, new bs7(n3Var, jVar6, (byte) 7), bfVar5), bfVar5, 0, 3072, 8184);
                                                    bfVar5.Z(false);
                                                } else {
                                                    bfVar5.CD(98291613);
                                                    bfVar5.Z(false);
                                                }
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.TitleSheet) {
                                                bfVar5.CD(-775677621);
                                                w2 w2Var = mmVar3.XB.C8;
                                                if (w2Var == null) {
                                                    bfVar5.CD(-1140749894);
                                                    bfVar5.Z(false);
                                                    w0VarFB = null;
                                                } else {
                                                    bfVar5.CD(-1422271705);
                                                    w0VarFB = w2Var.FB(bfVar5);
                                                    bfVar5.Z(false);
                                                }
                                                nt.F(w0VarFB, true, false, (p69.b) ((p70.m) g51.r.C(bfVar5, bfVar5.N(jVar6), new fr(0, jVar6, null, "", "c1bebb4ca5f4", 1, (byte) 6))), bfVar5, 432);
                                                if (w0VarFB != null) {
                                                    bfVar5.CD(-1140585996);
                                                    String str2 = w0VarFB.B;
                                                    p69.b bVar15 = (p69.b) ((p70.m) g51.r.C(bfVar5, bfVar5.N(jVar6), new fr(0, jVar6, null, "", "c1bebb4ca5f4", 1, (byte) 7)));
                                                    p69.k kVar6 = w0VarFB.D;
                                                    if (kVar6 == null) {
                                                        bfVar5.CD(-1140320358);
                                                        bfVar5.Z(false);
                                                        dVarG2 = null;
                                                    } else {
                                                        bfVar5.CD(-1140320357);
                                                        dVarG2 = i9.k.G(-160417486, new d71.lw((byte) 1, bVar14, kVar6), bfVar5);
                                                        bfVar5.Z(false);
                                                    }
                                                    nw.J(str2, bVar15, false, false, null, null, false, null, null, dVarG2, false, null, null, i9.k.G(-1869170102, new bs7(jVar6, w0VarFB, (byte) 9), bfVar5), bfVar5, 384, 3072, 7672);
                                                    bfVar5.Z(false);
                                                } else {
                                                    bfVar5.CD(-1140172766);
                                                    bfVar5.Z(false);
                                                }
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SessionDetails) {
                                                bfVar5.CD(-775673697);
                                                p69.b bVar16 = (p69.b) g51.r.C(bfVar5, bfVar5.L(jVar6), new d45.cr(jVar6, (byte) 18));
                                                boolean zL12 = bfVar5.L(mmVar3) | bfVar5.L(jVar6) | bfVar5.L(bb2Var3) | bfVar5.L(gVar10) | bfVar5.L(lVar3) | bfVar5.L(bVar14);
                                                Object objBV18 = bfVar5.BV();
                                                if (zL12 || objBV18 == obj6) {
                                                    zr zrVar = new zr(bVar16, jVar6, (byte) 29);
                                                    objBV18 = com.anthropic.claude.chat.bottomsheet.cf.V(mmVar3, new kv(bb2Var3, gVar10, lVar3, bVar14), zrVar, null, new dq8(zrVar, (byte) 8));
                                                    bfVar5.CQ(objBV18);
                                                }
                                                rm rmVar = (rm) objBV18;
                                                p69.b bVar17 = (p69.b) g51.r.C(bfVar5, bfVar5.L(bVar16) | bfVar5.L(bVar14), new d45.c1(bVar16, bVar14, (byte) 8));
                                                rp rpVar = mmVar3.XB.BS;
                                                if (rpVar == null) {
                                                    bfVar5.CD(-1530870936);
                                                    bfVar5.Z(false);
                                                    rlVarF = null;
                                                } else {
                                                    bfVar5.CD(-1711950919);
                                                    rlVarF = ((f41.c1) rpVar).F(rmVar, bfVar5);
                                                    bfVar5.Z(false);
                                                }
                                                nt.F(rlVarF, true, false, bVar14, bfVar5, 432);
                                                if (rlVarF != null) {
                                                    bfVar5.CD(-1530709673);
                                                    nw.J(rlVarF.B, bVar14, false, false, null, null, false, null, null, null, true, null, null, i9.k.G(-194600490, new fb(rlVarF, bVar17, (byte) 0), bfVar5), bfVar5, 384, 3078, 7160);
                                                    bfVar5.Z(false);
                                                } else {
                                                    bfVar5.CD(-1530372362);
                                                    bfVar5.Z(false);
                                                }
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            boolean z21 = chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SessionPictures;
                                            boolean z22 = z17;
                                            p69.b bVar18 = bVar7;
                                            e32.k0 k0Var3 = k0Var2;
                                            if (z21) {
                                                bfVar5.CD(-775667005);
                                                ChatScreenModalBottomSheetDestination.SessionPictures sessionPictures = (ChatScreenModalBottomSheetDestination.SessionPictures) chatScreenModalBottomSheetDestination2;
                                                sj sjVar = mmVar3.XB.BW;
                                                boolean zL13 = bfVar5.L(mmVar3) | bfVar5.M(z22);
                                                Object objBV19 = bfVar5.BV();
                                                if (zL13 || objBV19 == obj6) {
                                                    objBV19 = new ds(mmVar3, z22);
                                                    bfVar5.CQ(objBV19);
                                                }
                                                p69.b bVar19 = (p69.b) objBV19;
                                                Object obj7 = mmVar3.WM;
                                                boolean zL14 = bfVar5.L(obj7);
                                                Object objBV20 = bfVar5.BV();
                                                if (zL14 || objBV20 == obj6) {
                                                    objBV20 = new dz(2, obj7, null, "", "deb0277ac6c1", 0, (byte) 0);
                                                    bfVar5.CQ(objBV20);
                                                }
                                                p69.j jVar7 = (p69.j) ((p70.m) objBV20);
                                                if (sessionPictures.D) {
                                                    bVar18 = bVar14;
                                                }
                                                q09.d dVar3 = com.anthropic.claude.chat.bottomsheet.fl.B;
                                                bfVar5.CD(-822270241);
                                                if (!k0Var3.RX() || e32.k7.V(mmVar3.W6.F())) {
                                                    bfVar5.Z(false);
                                                    gVar9 = null;
                                                } else {
                                                    boolean zL15 = bfVar5.L(sessionPictures) | bfVar5.L(jVar6) | bfVar5.L(k0Var3);
                                                    Object objBV21 = bfVar5.BV();
                                                    if (zL15 || objBV21 == obj6) {
                                                        objBV21 = new e0.cv(jVar6, sessionPictures, k0Var3, (byte) 17);
                                                        bfVar5.CQ(objBV21);
                                                    }
                                                    gVar9 = (p69.g) objBV21;
                                                    bfVar5.Z(false);
                                                }
                                                com.anthropic.claude.chat.bottomsheet.br.B(sessionPictures, sjVar, bVar19, jVar7, bVar18, bVar14, gVar9, bfVar5, 8);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            int i106 = 1;
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SideChat) {
                                                bfVar5.CD(1724769532);
                                                t1 t1Var = mmVar3.XB.BZ;
                                                nt.F(t1Var, true, false, bVar14, bfVar5, 432);
                                                if (t1Var == null) {
                                                    bfVar5.CD(1725110128);
                                                } else {
                                                    bfVar5.CD(-775635279);
                                                    boolean zL16 = bfVar5.L(bVar18) | bfVar5.L(bVar14);
                                                    Object objBV22 = bfVar5.BV();
                                                    if (zL16 || objBV22 == obj6) {
                                                        objBV22 = new sz(bVar18, bVar14);
                                                        bfVar5.CQ(objBV22);
                                                    }
                                                    sz szVar = (sz) objBV22;
                                                    bfVar5.CD(1235895695);
                                                    f41.lf lfVar = ((f41.fd) t1Var).CF;
                                                    c70.lt ltVar = (c70.lt) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar5, bfVar5.L(lfVar), new f41.g(lfVar, (byte) 2)), bfVar5, 0);
                                                    boolean zBooleanValue3 = ((Boolean) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar5, bfVar5.L(lfVar), new f41.g(lfVar, (byte) 3)), bfVar5, 0)).booleanValue();
                                                    cd6 cd6Var = lfVar.JX;
                                                    cd8 cd8VarL = cd6Var.L();
                                                    if (cd8VarL != null && (cd6Var.M() || (lfVar.CG.CG.D() == null && lfVar.P0()))) {
                                                        bfVar5.CD(2109761203);
                                                        bfVar5.Z(false);
                                                        if (!cd6Var.K()) {
                                                            bfVar5.CD(-2010151674);
                                                            h9.j.L(bfVar5, b2Var, (p69.j) g51.r.C(bfVar5, bfVar5.L(lfVar), new f19.d8(lfVar, (byte) 19)));
                                                        } else {
                                                            bfVar5.CD(2109860403);
                                                        }
                                                        bfVar5.Z(false);
                                                        Object obj8 = (g74.n) g17.b.C(g74.n.class, bfVar5);
                                                        Object obj9 = (g74.b1) bfVar5.Q(g74.p.B);
                                                        cd6 cd6Var2 = lfVar.JX;
                                                        String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1423b8, bfVar5);
                                                        p69.b bVar20 = szVar.B;
                                                        f15.fc fcVar = lfVar.CN;
                                                        boolean zL17 = bfVar5.L(obj9) | bfVar5.L(obj8);
                                                        Object objBV23 = bfVar5.BV();
                                                        if (zL17 || objBV23 == obj6) {
                                                            objBV23 = new c62.b7(obj9, obj8, (byte) 1);
                                                            bfVar5.CQ(objBV23);
                                                        }
                                                        f07.b.H(cd6Var2, cd8VarL, ltVar, zBooleanValue3, strS2, bVar20, fcVar, (p69.g) objBV23, bfVar5, 0);
                                                    } else {
                                                        bfVar5.CD(2109585340);
                                                        h9.j.L(bfVar5, b2Var, (p69.j) g51.r.C(bfVar5, bfVar5.L(szVar), new f19.d8(szVar, (byte) 18)));
                                                        bfVar5.Z(false);
                                                    }
                                                    bfVar5.Z(false);
                                                }
                                                bfVar5.Z(false);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.BackgroundTasks) {
                                                bfVar5.CD(-775628619);
                                                e89.b9 b9Var = mmVar3.B01;
                                                if (b9Var == null) {
                                                    bfVar5.CD(1268382670);
                                                    h9.j.L(bfVar5, b2Var, (p69.j) g51.r.C(bfVar5, bfVar5.N(jVar6), new bf9(jVar6, (byte) 1)));
                                                    bfVar5.Z(false);
                                                } else {
                                                    bfVar5.CD(1268602026);
                                                    Class cls = null;
                                                    int i107 = 1;
                                                    nw.J(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b0c, bfVar5), bVar14, mmVar3.F3(), false, null, null, false, null, null, null, true, null, null, com.anthropic.claude.chat.bottomsheet.cf.Q(mmVar3, b9Var, (p69.g) ((p70.m) g51.r.C(bfVar5, bfVar5.L(jVar6), new zk(i106, jVar6, cls, "", "1944e514032e", i107, (byte) 26))), (p69.g) ((p70.m) g51.r.C(bfVar5, bfVar5.L(jVar6), new zk(i106, jVar6, cls, "", "c7ffc0f894b7", i107, (byte) 27))), bfVar5, 0), bfVar5, 0, 6, 7160);
                                                    bfVar5.Z(false);
                                                }
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.BackgroundTask) {
                                                bfVar5.CD(-775624423);
                                                b16.b9 b9VarP = com.anthropic.claude.chat.bottomsheet.cf.P((ChatScreenModalBottomSheetDestination.BackgroundTask) chatScreenModalBottomSheetDestination2, mmVar3, bfVar5);
                                                nt.F(b9VarP != null ? (String) b9VarP.CG : null, mmVar3.Q2.K(), mmVar3.R7(), bVar14, bfVar5, 0);
                                                if (b9VarP != null) {
                                                    bfVar5.CD(1727028731);
                                                    com.anthropic.claude.chat.bottomsheet.cf.B(b9VarP, mmVar3, bVar14, null, bfVar5, 0, 8);
                                                } else {
                                                    bfVar5.CD(1998333083);
                                                }
                                                bfVar5.Z(false);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2.equals(ChatScreenModalBottomSheetDestination.LinkedFile.INSTANCE)) {
                                                h9.bf bfVar6 = bfVar5;
                                                bfVar6.CD(-775620325);
                                                bfVar6.CD(-676341378);
                                                e89.jz jzVar = mmVar3.B03;
                                                if (jzVar == null) {
                                                    bfVar6.CD(-1194236643);
                                                    bfVar6.Z(false);
                                                    b9VarCT = null;
                                                } else {
                                                    bfVar6.CD(-1423997084);
                                                    b9VarCT = jzVar.CT(bfVar6);
                                                    bfVar6.Z(false);
                                                }
                                                nt.F(b9VarCT != null ? (String) b9VarCT.CG : null, mmVar3.Q2.K(), mmVar3.R7(), bVar14, bfVar6, 0);
                                                if (b9VarCT == null) {
                                                    bfVar6.Z(false);
                                                    bfVar4 = bfVar6;
                                                } else {
                                                    boolean zL18 = bfVar6.L(jzVar) | bfVar6.L(bVar14);
                                                    Object objBV24 = bfVar5.BV();
                                                    if (zL18 || objBV24 == obj6) {
                                                        objBV24 = new df5(jzVar, bVar14, (byte) 22);
                                                        bfVar6.CQ(objBV24);
                                                    }
                                                    p69.b bVar21 = (p69.b) objBV24;
                                                    if (jzVar.CS()) {
                                                        bfVar6.CD(-1193829457);
                                                        bg6 bg6Var = mmVar3.WM;
                                                        boolean zL19 = bfVar6.L(bg6Var) | bfVar6.M(z22) | bfVar6.L(bVar21);
                                                        Object objBV25 = bfVar5.BV();
                                                        if (zL19 || objBV25 == obj6) {
                                                            objBV25 = new e89.k0(new b7(bg6Var, z22, (byte) 1), bVar21, new dz(2, bg6Var, null, "", "deb0277ac6c1", 0, (byte) 1));
                                                            bfVar5.CQ(objBV25);
                                                        }
                                                        h9.bf bfVar7 = bfVar5;
                                                        jzVar.NF((e89.k0) objBV25, bfVar7, 0);
                                                        bfVar7.Z(false);
                                                        bfVar3 = bfVar7;
                                                    } else {
                                                        bfVar6.CD(-1193554177);
                                                        com.anthropic.claude.chat.bottomsheet.cf.B(b9VarCT, mmVar3, bVar21, h14.h9.CG, bfVar6, 3072, 0);
                                                        bfVar6.Z(false);
                                                        bfVar3 = bfVar6;
                                                    }
                                                    bfVar3.Z(false);
                                                    bfVar4 = bfVar3;
                                                }
                                                bfVar4.Z(false);
                                                return b2Var;
                                            }
                                            if (p70.q.H(chatScreenModalBottomSheetDestination2, ChatScreenModalBottomSheetDestination.SessionShare.INSTANCE)) {
                                                bfVar5.CD(-775616121);
                                                com.anthropic.claude.chat.bottomsheet.cf.J(mmVar3, jVar6, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.Usage) {
                                                bfVar5.CD(-775612647);
                                                com.anthropic.claude.chat.bottomsheet.cf.L((ChatScreenModalBottomSheetDestination.Usage) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, gVar8, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SessionStatus) {
                                                bfVar5.CD(-775608376);
                                                com.anthropic.claude.chat.bottomsheet.cf.K(mmVar3, jVar6, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.DebugDetails) {
                                                bfVar5.CD(-775604665);
                                                com.anthropic.claude.chat.bottomsheet.cf.F(mmVar3, jVar6, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ChannelEvent) {
                                                bfVar5.CD(-775600961);
                                                com.anthropic.claude.chat.bottomsheet.cf.C((ChatScreenModalBottomSheetDestination.ChannelEvent) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bVar14, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ChannelEvents) {
                                                bfVar5.CD(-775596469);
                                                com.anthropic.claude.chat.bottomsheet.cf.D((ChatScreenModalBottomSheetDestination.ChannelEvents) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bVar18, bfVar5, 8);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ReceivedMessage) {
                                                bfVar5.CD(-775591561);
                                                com.anthropic.claude.chat.bottomsheet.cf.G((ChatScreenModalBottomSheetDestination.ReceivedMessage) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PendingUploadNotDelivered) {
                                                bfVar5.CD(-775586907);
                                                com.anthropic.claude.chat.bottomsheet.d9.B(mmVar3, jVar6, fdVar2, gtVar3, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SelectText) {
                                                bfVar5.CD(-775581358);
                                                com.anthropic.claude.chat.bottomsheet.fl.L((ChatScreenModalBottomSheetDestination.SelectText) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.Feedback) {
                                                bfVar5.CD(-775577456);
                                                com.anthropic.claude.chat.bottomsheet.dl.C((ChatScreenModalBottomSheetDestination.Feedback) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ReplyFeedback) {
                                                bfVar5.CD(-775573451);
                                                com.anthropic.claude.chat.bottomsheet.dl.F((ChatScreenModalBottomSheetDestination.ReplyFeedback) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (p70.q.H(chatScreenModalBottomSheetDestination2, ChatScreenModalBottomSheetDestination.ConversationOutline.INSTANCE)) {
                                                bfVar5.CD(-775569188);
                                                com.anthropic.claude.chat.bottomsheet.dl.B(mmVar3, k0Var3, bVar14, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewImage) {
                                                bfVar5.CD(-775564789);
                                                com.anthropic.claude.chat.bottomsheet.fl.C((ChatScreenModalBottomSheetDestination.PreviewImage) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, z22, k0Var3, bVar18, bVar14, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewImages) {
                                                bfVar5.CD(-775558900);
                                                com.anthropic.claude.chat.bottomsheet.fl.D((ChatScreenModalBottomSheetDestination.PreviewImages) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, z22, k0Var3, bVar18, bVar14, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewReplyFiles) {
                                                bfVar5.CD(-775552866);
                                                com.anthropic.claude.chat.bottomsheet.fl.J((ChatScreenModalBottomSheetDestination.PreviewReplyFiles) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bb2Var3, k0Var3, bVar18, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            boolean z23 = chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.MarkupImage;
                                            g37.j jVar8 = jVar5;
                                            if (z23) {
                                                bfVar5.CD(-775547403);
                                                ChatScreenModalBottomSheetDestination.MarkupImage markupImage = (ChatScreenModalBottomSheetDestination.MarkupImage) chatScreenModalBottomSheetDestination2;
                                                if (markupImage.C) {
                                                    bfVar5.CD(1727927781);
                                                    boolean zN4 = bfVar5.N(jVar6);
                                                    Object objBV26 = bfVar5.BV();
                                                    if (zN4 || objBV26 == obj6) {
                                                        objBV26 = new c56(jVar6, (byte) 20);
                                                        bfVar5.CQ(objBV26);
                                                    }
                                                    bVar13 = (p70.m) objBV26;
                                                    bfVar5.Z(false);
                                                } else {
                                                    bfVar5.CD(1727963989);
                                                    boolean zN5 = bfVar5.N(jVar6);
                                                    Object objBV27 = bfVar5.BV();
                                                    if (zN5 || objBV27 == obj6) {
                                                        objBV27 = new c56(jVar6, false, (byte) 21);
                                                        bfVar5.CQ(objBV27);
                                                    }
                                                    bVar13 = (p70.m) objBV27;
                                                    bfVar5.Z(false);
                                                }
                                                com.anthropic.claude.chat.bottomsheet.fl.N(markupImage, k0Var3, mmVar3, jVar8, (p69.b) bVar13, bfVar5, 72);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewLocalImage) {
                                                bfVar5.CD(-775540080);
                                                com.anthropic.claude.chat.bottomsheet.fl.G((ChatScreenModalBottomSheetDestination.PreviewLocalImage) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, z22, k0Var3, bVar18, bVar14, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewDocument) {
                                                bfVar5.CD(-775534004);
                                                com.anthropic.claude.chat.bottomsheet.q.D((ChatScreenModalBottomSheetDestination.PreviewDocument) chatScreenModalBottomSheetDestination2, mmVar3.WM, bVar18, null, bfVar5, 0, 8);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewBlob) {
                                                bfVar5.CD(-775529176);
                                                com.anthropic.claude.chat.bottomsheet.q.B((ChatScreenModalBottomSheetDestination.PreviewBlob) chatScreenModalBottomSheetDestination2, mmVar3.WM, bVar18, bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewUnknownFile) {
                                                bfVar5.CD(-775524107);
                                                h36.b.X(((ChatScreenModalBottomSheetDestination.PreviewUnknownFile) chatScreenModalBottomSheetDestination2).B, mmVar3.WM.F(false, null), bVar18, bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewAttachment) {
                                                bfVar5.CD(-775514806);
                                                com.anthropic.claude.chat.bottomsheet.fl.B((ChatScreenModalBottomSheetDestination.PreviewAttachment) chatScreenModalBottomSheetDestination2, mmVar3, k0Var3, bVar18, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewSentAttachment) {
                                                bfVar5.CD(-775509717);
                                                com.anthropic.claude.chat.bottomsheet.fl.K((ChatScreenModalBottomSheetDestination.PreviewSentAttachment) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bVar18, bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewProjectDocument) {
                                                bfVar5.CD(-775504572);
                                                com.anthropic.claude.chat.bottomsheet.fl.H((ChatScreenModalBottomSheetDestination.PreviewProjectDocument) chatScreenModalBottomSheetDestination2, mmVar3, bVar18, bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewPdf) {
                                                bfVar5.CD(-775500025);
                                                com.anthropic.claude.chat.bottomsheet.q.J((ChatScreenModalBottomSheetDestination.PreviewPdf) chatScreenModalBottomSheetDestination2, mmVar3.WM, bVar18, bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewMedia) {
                                                bfVar5.CD(-775495279);
                                                com.anthropic.claude.chat.bottomsheet.q.G((ChatScreenModalBottomSheetDestination.PreviewMedia) chatScreenModalBottomSheetDestination2, mmVar3.WM, bVar18, jVar8, b8Var3, bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            boolean z24 = chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.PreviewLink;
                                            p69.b bVar22 = bVar8;
                                            if (z24) {
                                                bfVar5.CD(-775489303);
                                                com.anthropic.claude.chat.bottomsheet.fl.F((ChatScreenModalBottomSheetDestination.PreviewLink) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, b8Var3, bVar22, bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewSources) {
                                                bfVar5.CD(-775484574);
                                                com.anthropic.claude.chat.bottomsheet.f9.G((ChatScreenModalBottomSheetDestination.ViewSources) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bVar22, bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ReplyLabelHelp) {
                                                bfVar5.CD(-775479967);
                                                String str3 = ((ChatScreenModalBottomSheetDestination.ReplyLabelHelp) chatScreenModalBottomSheetDestination2).B;
                                                boolean zN6 = bfVar5.N(jVar6);
                                                Object objBV28 = bfVar5.BV();
                                                if (zN6 || objBV28 == obj6) {
                                                    objBV28 = new c56(jVar6, false, (byte) 22);
                                                    bfVar5.CQ(objBV28);
                                                }
                                                e52.fx.D(str3, (p69.b) ((p70.m) objBV28), bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewSkillInstructions) {
                                                bfVar5.CD(-775475171);
                                                com.anthropic.claude.chat.bottomsheet.f9.F((ChatScreenModalBottomSheetDestination.ViewSkillInstructions) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewCombinedSources) {
                                                bfVar5.CD(-775470565);
                                                com.anthropic.claude.chat.bottomsheet.f9.C((ChatScreenModalBottomSheetDestination.ViewCombinedSources) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewResearchDetails) {
                                                bfVar5.CD(-775466014);
                                                com.anthropic.claude.chat.bottomsheet.f9.D((ChatScreenModalBottomSheetDestination.ViewResearchDetails) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, b8Var3, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            boolean z25 = chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewAllOutputs;
                                            h14.j5 j5Var3 = j5Var2;
                                            boolean z26 = z18;
                                            if (z25) {
                                                bfVar5.CD(-775460879);
                                                com.anthropic.claude.chat.bottomsheet.bs.D(j5Var3, jVar6, z26, i9.k.G(123761264, new bp9(chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bb2Var3, lVar3, c58Var3, b8Var3, bVarD), bfVar5), bfVar5, 3072);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (p70.q.H(chatScreenModalBottomSheetDestination2, ChatScreenModalBottomSheetDestination.PublishedPages.INSTANCE)) {
                                                bfVar5.CD(-775450921);
                                                com.anthropic.claude.chat.bottomsheet.f9.B(mmVar3, jVar6, bb2Var3, kVar5, bVar18, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (p70.q.H(chatScreenModalBottomSheetDestination2, ChatScreenModalBottomSheetDestination.LinkedComputer.INSTANCE)) {
                                                bfVar5.CD(-775445753);
                                                com.anthropic.claude.chat.bottomsheet.dl.D(mmVar3, jVar6, bVar14, bVar10, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.Jobs) {
                                                bfVar5.CD(-775441329);
                                                nh.J(mmVar3, mmVar3.S0(), bVar14, bfVar5, 0);
                                                b4.H(com.anthropic.claude.chat.bottomsheet.f9.H(mmVar3), ((ChatScreenModalBottomSheetDestination.Jobs) chatScreenModalBottomSheetDestination2).B, bVar14, bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (p70.q.H(chatScreenModalBottomSheetDestination2, ChatScreenModalBottomSheetDestination.KoreanMerchantNotice.INSTANCE)) {
                                                bfVar5.CD(1731250950);
                                                boolean zN7 = bfVar5.N(jVar6);
                                                Object objBV29 = bfVar5.BV();
                                                if (zN7 || objBV29 == obj6) {
                                                    objBV29 = new c56(jVar6, false, (byte) 17);
                                                    bfVar5.CQ(objBV29);
                                                }
                                                i65.b.G((p69.b) ((p70.m) objBV29), bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.Share) {
                                                bfVar5.CD(-775432095);
                                                com.anthropic.claude.chat.bottomsheet.dl.G((ChatScreenModalBottomSheetDestination.Share) chatScreenModalBottomSheetDestination2, jVar6, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ToolApproval) {
                                                bfVar5.CD(-775428566);
                                                com.anthropic.claude.chat.bottomsheet.j.G((ChatScreenModalBottomSheetDestination.ToolApproval) chatScreenModalBottomSheetDestination2, mmVar3, z22, bVar14, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.VoiceWidgetMessage) {
                                                bfVar5.CD(-775423474);
                                                com.anthropic.claude.chat.bottomsheet.bw.F((ChatScreenModalBottomSheetDestination.VoiceWidgetMessage) chatScreenModalBottomSheetDestination2, jVar6, mmVar3.X3, com.anthropic.claude.chat.bottomsheet.j.H(chatScreenModalBottomSheetDestination2, mmVar3.WM, z22, bfVar5, 0), bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ServerToolApproval) {
                                                bfVar5.CD(-775415322);
                                                com.anthropic.claude.chat.bottomsheet.j.F((ChatScreenModalBottomSheetDestination.ServerToolApproval) chatScreenModalBottomSheetDestination2, mmVar3, bVar11, bVar12, z22, bVar14, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ApprovalDiffDetail) {
                                                bfVar5.CD(-775408483);
                                                com.anthropic.claude.chat.bottomsheet.j.B((ChatScreenModalBottomSheetDestination.ApprovalDiffDetail) chatScreenModalBottomSheetDestination2, mmVar3, bVar14, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.LocalToolApproval) {
                                                bfVar5.CD(-775403921);
                                                com.anthropic.claude.chat.bottomsheet.j.D((ChatScreenModalBottomSheetDestination.LocalToolApproval) chatScreenModalBottomSheetDestination2, mmVar3, z22, bVar14, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.CalendarsForCard) {
                                                bfVar5.CD(-775398834);
                                                com.anthropic.claude.chat.bottomsheet.j.C((ChatScreenModalBottomSheetDestination.CalendarsForCard) chatScreenModalBottomSheetDestination2, mmVar3, z22, bVar14, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewCollapsedTools) {
                                                bfVar5.CD(-775393067);
                                                com.anthropic.claude.chat.bottomsheet.bs.D(j5Var3, jVar6, z26, i9.k.G(-2110140271, new d68.k4(chatScreenModalBottomSheetDestination2, mmVar3, jVar6, bb2Var3, c58Var3, gVar11, gVar12, kVar5, g8Var2, lgVar4, bdVar3, dVar2, b8Var3, bVar14, bVar18), bfVar5), bfVar5, 3072);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.SshHelplines) {
                                                bfVar5.CD(-775379001);
                                                com.anthropic.claude.chat.bottomsheet.dl.H((ChatScreenModalBottomSheetDestination.SshHelplines) chatScreenModalBottomSheetDestination2, mmVar3, jVar6, z22, bfVar5);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            if (chatScreenModalBottomSheetDestination2 instanceof ChatScreenModalBottomSheetDestination.ViewCode) {
                                                bfVar5.CD(-775374442);
                                                com.anthropic.claude.chat.bottomsheet.fl.M((ChatScreenModalBottomSheetDestination.ViewCode) chatScreenModalBottomSheetDestination2, mmVar3, bVar18, bfVar5, 0);
                                                bfVar5.Z(false);
                                                return b2Var;
                                            }
                                            throw d37.b5.W(-775717164, false, bfVar5);
                                        }
                                        bfVar5.CD(-775714160);
                                        com.anthropic.claude.chat.bottomsheet.bw.C(chatScreenModalBottomSheetDestination2, jVar6, mmVar3.X3, kVar4, bfVar5, 0);
                                        bfVar5.Z(false);
                                        return b2Var;
                                    }
                                    bfVar5.C4();
                                    return b2Var;
                                }
                            }, bfVar2), bfVar2, ((iIntValue << 3) & 112) | 24576);
                        } else {
                            bfVar2.C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar);
                boolean zL3 = bfVar.L(j5Var);
                Object objBV8 = bfVar.BV();
                if (zL3 || objBV8 == bsVar) {
                    objBV8 = j77.c6.BC(new kg(j5Var, (byte) 29));
                    bfVar.CQ(objBV8);
                }
                l43.b0 b0Var = (l43.b0) objBV8;
                Object objBV9 = bfVar.BV();
                if (objBV9 == bsVar) {
                    objBV9 = new e00.cq((byte) 2);
                    bfVar.CQ(objBV9);
                }
                i36.bj.J(jVar, "chat.modal_bottom_sheet", null, b0Var, (p69.g) objBV9, i9.k.G(358519714, new e00.cp(bb2Var, mmVar, jVar, dVarG, (byte) 1), bfVar), bfVar, 221232 | i105, 4);
            } else {
                bfVar.CD(-2009648539);
                i36.bj.B(ChatScreenModalBottomSheetDestination.Closed.INSTANCE, bfVar, 6);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 1;
                jVar2 = new p69.j() { // from class: e00.dt
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i106 = i39;
                        int i107 = i24;
                        int i108 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i108 | 1);
                                int iC3 = h9.j.C2(i107);
                                int iC4 = h9.j.C2(i106);
                                com.anthropic.claude.chat.bottomsheet.bq.B(mmVar, z, k0Var, jVar, bb2Var, bVar, bVar2, c58Var, fdVar, gtVar, gVar, lVar, bdVar, kVar, gVar2, gVar3, bVar3, gVar4, bVar4, bVar5, bVar6, z8, (h9.m) obj, iC2, iC3, iC4);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC5 = h9.j.C2(i108 | 1);
                                int iC6 = h9.j.C2(i107);
                                int iC7 = h9.j.C2(i106);
                                com.anthropic.claude.chat.bottomsheet.bq.B(mmVar, z, k0Var, jVar, bb2Var, bVar, bVar2, c58Var, fdVar, gtVar, gVar, lVar, bdVar, kVar, gVar2, gVar3, bVar3, gVar4, bVar4, bVar5, bVar6, z8, (h9.m) obj, iC5, iC6, iC7);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar2;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 0;
            jVar2 = new p69.j() { // from class: e00.dt
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i106 = i39;
                    int i107 = i24;
                    int i108 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i108 | 1);
                            int iC3 = h9.j.C2(i107);
                            int iC4 = h9.j.C2(i106);
                            com.anthropic.claude.chat.bottomsheet.bq.B(mmVar, z, k0Var, jVar, bb2Var, bVar, bVar2, c58Var, fdVar, gtVar, gVar, lVar, bdVar, kVar, gVar2, gVar3, bVar3, gVar4, bVar4, bVar5, bVar6, z8, (h9.m) obj, iC2, iC3, iC4);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC5 = h9.j.C2(i108 | 1);
                            int iC6 = h9.j.C2(i107);
                            int iC7 = h9.j.C2(i106);
                            com.anthropic.claude.chat.bottomsheet.bq.B(mmVar, z, k0Var, jVar, bb2Var, bVar, bVar2, c58Var, fdVar, gtVar, gVar, lVar, bdVar, kVar, gVar2, gVar3, bVar3, gVar4, bVar4, bVar5, bVar6, z8, (h9.m) obj, iC5, iC6, iC7);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar2;
        }
    }

    public static final void C(final bb2 bb2Var, final p69.b bVar, final p69.b bVar2, final i9.d dVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(867938133);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(bb2Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(dVar) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            l39.b bVar3 = ((l51.b) bb2Var.C.CG.getValue()).B;
            Object obj = bVar3.B;
            ChatScreenFileSheetDestination.SheetBesideTheChat sheetBesideTheChat = obj instanceof ChatScreenFileSheetDestination.SheetBesideTheChat ? (ChatScreenFileSheetDestination.SheetBesideTheChat) obj : null;
            if (sheetBesideTheChat == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: e00.dp
                    @Override // p69.j
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                com.anthropic.claude.chat.bottomsheet.bq.C(bb2Var, bVar, bVar2, dVar, (h9.m) obj2, iC2);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                com.anthropic.claude.chat.bottomsheet.bq.C(bb2Var, bVar, bVar2, dVar, (h9.m) obj2, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
                h9.c6 c6VarBS2 = h9.j.BS(bVar2, bfVar);
                h9.c6 c6VarBS3 = h9.j.BS(bfVar.Q(h8.B), bfVar);
                bfVar.C8(864910320, bVar3.D);
                g51.h.B(bfVar, j6.s.CF, e4.z.D(j6.c.CF, false));
                l01.b.F(bVar3, i9.k.G(-246739200, new d45.cp(bb2Var, dVar, sheetBesideTheChat, c6VarBS3, c6VarBS, c6VarBS2), bfVar), bfVar, 48);
                bfVar.Z(true);
                bfVar.Z(false);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: e00.dp
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.chat.bottomsheet.bq.C(bb2Var, bVar, bVar2, dVar, (h9.m) obj2, iC2);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.chat.bottomsheet.bq.C(bb2Var, bVar, bVar2, dVar, (h9.m) obj2, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void D(m4.cg cgVar, lq lqVar, p90.b8 b8Var, p92.k kVar) {
        String strC = lqVar.C();
        if (strC != null) {
            p90.b9.BF(b8Var, null, 0, new e00.f0(cgVar, strC, kVar, (byte) 0), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    public static final p69.g F(l08.j jVar, mm mmVar, p69.b bVar, h9.m mVar, int i, int i24) {
        boolean z;
        boolean z8;
        if ((i24 & 4) != 0) {
            if (((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).N(jVar)) {
                z8 = (i & 6) == 4;
            }
            bVar = (p69.b) g51.r.C(mVar, z8, new d45.cr(jVar, (byte) 13));
        }
        g37.j jVar2 = (g37.j) g17.b.C(g37.j.class, mVar);
        m4.dm dmVarC = k54.v.C(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        p25.f fVar = (p25.f) bfVar.Q(p25.g.D);
        boolean zL = bfVar.L(jVar2);
        if (((i & 896) ^ 384) <= 256 || !bfVar.L(bVar)) {
            z = (i & 384) == 256;
        }
        boolean zL2 = bfVar.L(fVar) | bfVar.L(dmVarC) | z | zL;
        boolean z10 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(mmVar)) && (i & 48) != 32) {
            z10 = false;
        }
        return (p69.g) g51.r.C(bfVar, z10 | zL2, new d25.p(jVar2, bVar, dmVarC, fVar, mmVar, (byte) 24));
    }
}
