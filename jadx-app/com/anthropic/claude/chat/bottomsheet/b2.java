package com.anthropic.claude.chat.bottomsheet;

import c70.pk;
import c70.pr;
import com.anthropic.claude.chat.bottomsheet.ChatScreenArtifactSheetDestination;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d37.kl;
import d54.b49;
import d54.l5;
import d54.ss;
import d54.wt;
import d54.x7;
import d71.jt;
import d72.ns;
import d72.nt;
import d72.nv;
import d98.b12;
import d98.b15;
import d98.b66;
import d98.bb5;
import d98.bb9;
import d98.bg6;
import d98.bw2;
import d98.c56;
import d98.df5;
import d98.ds6;
import d98.gg;
import d98.gs;
import d98.vj;
import d98.zk;
import d98.zr;
import e92.fm;
import e92.hm;
import h14.g1;
import h14.h8;
import h34.fw;
import h34.hr;
import h34.kq;
import k67.gj;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class b2 {
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    public static final void B(l08.j jVar, boolean z, boolean z8, h9.m mVar, int i, int i24) {
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1179551179);
        int iBP = g51.d.BP(bfVar, z8, i, i24, g51.d.B6(bfVar, z, i, i24, g51.d.H4(bfVar, jVar, i, i)));
        if (g51.d.JF(bfVar, iBP)) {
            if ((i24 & 2) != 0) {
                z = false;
            }
            if ((i24 & 4) != 0) {
                z8 = true;
            }
            boolean zBD = f89.t.BD(bfVar);
            boolean z11 = j77.ck.CM(jVar) instanceof ChatScreenArtifactSheetDestination.ViewArtifact;
            if (z8 && ((((Boolean) bfVar.Q(l07.j.F)).booleanValue() || z) && zBD)) {
                z10 = z11;
            }
            boolean z12 = true;
            if ((iBP & 14) != 4 && ((iBP & 8) == 0 || !bfVar.N(jVar))) {
                z12 = false;
            }
            f93.h.B((p69.b) g51.r.C(bfVar, z12, new d45.cr(jVar, (byte) 12)), z10, bfVar, 0, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.cw(jVar, z, z8, i, i24, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:242:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:257:0x034f  */
    /* JADX WARN: Code duplicated, block: B:283:0x044a  */
    /* JADX WARN: Code duplicated, block: B:329:0x0561  */
    /* JADX WARN: Code duplicated, block: B:357:0x0616  */
    /* JADX WARN: Code duplicated, block: B:386:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:397:0x072c  */
    /* JADX WARN: Code duplicated, block: B:403:0x0743  */
    /* JADX WARN: Code duplicated, block: B:411:0x076b  */
    /* JADX WARN: Code duplicated, block: B:416:0x077d  */
    /* JADX WARN: Code duplicated, block: B:424:0x0794  */
    /* JADX WARN: Code duplicated, block: B:435:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:439:0x07be  */
    /* JADX WARN: Code duplicated, block: B:448:0x07d0  */
    public static final void C(final bg6 bg6Var, final p69.b bVar, final d77.c7 c7Var, final e00.bb bbVar, final l08.j jVar, final l08.j jVar2, final l08.j jVar3, final p69.b bVar2, final h99.f fVar, final boolean z, final boolean z8, final hm hmVar, final boolean z10, final p69.b bVar3, final p69.b bVar4, final p69.g gVar, final p69.b bVar5, final p69.g gVar2, final p69.j jVar4, final boolean z11, final p69.j jVar5, final p69.g gVar3, final p70.x xVar, final k65.b bVar6, final p69.b bVar7, final p69.b bVar8, final boolean z12, final b76.v vVar, final p69.b bVar9, final p69.j jVar6, final p69.b bVar10, final p69.b bVar11, final p69.j jVar7, final p69.b bVar12, final p69.g gVar4, final p69.g gVar5, h9.m mVar, final int i, final int i24, final int i39, final int i100) {
        boolean z13;
        boolean z14;
        j6.w wVarS;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        final boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1856255163);
        int i101 = i;
        if ((i & 6) == 0) {
            i101 = i | (bfVar.L(bg6Var) ? 4 : 2);
        }
        if ((i & 48) == 0) {
            i101 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i101 |= bfVar.L(c7Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i101 |= bfVar.L(bbVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i101 |= (32768 & i) == 0 ? bfVar.L(jVar) : bfVar.N(jVar) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i101 |= (i & 262144) == 0 ? bfVar.L(jVar2) : bfVar.N(jVar2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i101 |= (i & 2097152) == 0 ? bfVar.L(jVar3) : bfVar.N(jVar3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i101 |= bfVar.N(bVar2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i101 |= (i & 134217728) == 0 ? bfVar.L(fVar) : bfVar.N(fVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i101 |= bfVar.M(z) ? 536870912 : 268435456;
        }
        int i102 = i24;
        if ((i24 & 6) == 0) {
            i102 = i24 | (bfVar.M(z8) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i102 |= bfVar.L(hmVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i102 |= bfVar.M(z10) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i102 |= bfVar.N(bVar3) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i102 |= bfVar.N(bVar4) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i102 |= bfVar.N(gVar) ? 131072 : 65536;
        }
        if ((i24 & 1572864) == 0) {
            i102 |= bfVar.N(bVar5) ? 1048576 : 524288;
        }
        if ((i24 & 12582912) == 0) {
            i102 |= bfVar.N(gVar2) ? 8388608 : 4194304;
        }
        if ((i24 & 100663296) == 0) {
            i102 |= bfVar.N(jVar4) ? 67108864 : 33554432;
        }
        if ((i24 & 805306368) == 0) {
            i102 |= bfVar.M(z11) ? 536870912 : 268435456;
        }
        int i103 = i39;
        if ((i39 & 6) == 0) {
            i103 = i39 | (bfVar.N(jVar5) ? 4 : 2);
        }
        if ((i39 & 48) == 0) {
            i103 |= bfVar.N(gVar3) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            i103 |= bfVar.N(xVar) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i103 |= bfVar.L(bVar6) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i103 |= bfVar.N(bVar7) ? 16384 : 8192;
        }
        if ((i39 & 196608) == 0) {
            i103 |= bfVar.N(bVar8) ? 131072 : 65536;
        }
        if ((i39 & 1572864) == 0) {
            i103 |= bfVar.M(z12) ? 1048576 : 524288;
        }
        if ((i39 & 12582912) == 0) {
            i103 |= bfVar.L(vVar) ? 8388608 : 4194304;
        }
        if ((i39 & 100663296) == 0) {
            i103 |= bfVar.N(bVar9) ? 67108864 : 33554432;
        }
        if ((i39 & 805306368) == 0) {
            i103 |= bfVar.N(jVar6) ? 536870912 : 268435456;
        }
        int i104 = i100;
        if ((i100 & 6) == 0) {
            i104 = i100 | (bfVar.N(bVar10) ? 4 : 2);
        }
        if ((i100 & 48) == 0) {
            i104 |= bfVar.N(bVar11) ? 32 : 16;
        }
        if ((i100 & 384) == 0) {
            i104 |= bfVar.N(jVar7) ? 256 : 128;
        }
        if ((i100 & 3072) == 0) {
            i104 |= bfVar.N(bVar12) ? 2048 : 1024;
        }
        if ((i100 & 24576) == 0) {
            i104 |= bfVar.N(gVar4) ? 16384 : 8192;
        }
        if ((i100 & 196608) == 0) {
            i104 |= bfVar.N(gVar5) ? 131072 : 65536;
        }
        if ((i101 & 306783379) == 306783378 && (i102 & 306783379) == 306783378 && (i103 & 306783379) == 306783378) {
            z13 = (i104 & 74899) != 74898;
        }
        if (bfVar.C1(z13, i101 & 1)) {
            final c68.b1 b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
            if (bfVar.Q(gs.B) != null) {
                o80.k.T();
                return;
            }
            bfVar.CD(1146625817);
            bfVar.Z(false);
            boolean zH = p70.q.H(l01.b.K(jVar2), ChatScreenArtifactSheetDestination.Closed.INSTANCE);
            Object[] objArr = new Object[0];
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new vj((byte) 23);
                bfVar.CQ(objBV);
            }
            final h9.c6 c6Var = (h9.c6) j3.b.H(objArr, (p69.b) objBV, bfVar, 48);
            final k65.b9 b9Var = (k65.b9) bfVar.Q(k65.b3.B);
            j93.b3 b3Var = j93.b4.B;
            final d3.ck ckVarD = j93.b4.C(bfVar).D();
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(null);
                bfVar.CQ(objBV2);
            }
            final h9.c6 c6Var2 = (h9.c6) objBV2;
            if (((Boolean) c6Var.getValue()).booleanValue()) {
                z14 = zH ? false : true;
            }
            final j6.w wVar = j6.s.CF;
            j6.w wVarH = k68.h.H(androidx.compose.ui.platform.b.B(wVar, "chat.artifact_sheet.scrim"), bbVar);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new e00.ck(c6Var2, (byte) 3);
                bfVar.CQ(objBV3);
            }
            j6.w wVarB = h11.bl.B(wVarH, (p69.b) objBV3, bfVar, 48, 0);
            k65.w wVar2 = (k65.w) c6Var2.getValue();
            if (wVar2 == null) {
                bfVar.CD(-1986934233);
                bfVar.Z(false);
                wVarS = null;
            } else {
                bfVar.CD(-1986934232);
                boolean zL = bfVar.L(wVar2);
                Object objBV4 = bfVar.BV();
                if (zL || objBV4 == bsVar) {
                    objBV4 = new e00.d1(wVar2, (byte) 0);
                    bfVar.CQ(objBV4);
                }
                wVarS = k3.k.S(wVar, (p69.g) objBV4);
                bfVar.Z(false);
            }
            if (wVarS == null) {
                wVarS = wVar;
            }
            boolean z26 = false;
            f89.t.J(wVarB.TS(wVarS), null, z14, bfVar, 0, 4);
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV5);
            }
            final h9.c6 c6Var3 = (h9.c6) objBV5;
            final p69.g gVarG = bh.G(bfVar);
            final d77.d dVarC5 = f81.b9.C5("chat.artifact_sheet", h47.d.BK((String) bg6Var.B.CM, bg6Var.C), d98.cz.B0((l01.bd) bfVar.Q(l01.bf.B)).C, null, bfVar, 6, 8);
            int i105 = (i101 >> 15) & 14;
            int i106 = i105 | ((i101 << 3) & 112);
            bfVar.CD(763888979);
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = new e00.hm();
                bfVar.CQ(objBV6);
            }
            final e00.hm hmVar2 = (e00.hm) objBV6;
            d7.B(jVar2, bg6Var, hmVar2, bfVar, i106 & 126);
            bfVar.Z(false);
            h9.c6 c6VarBS = h9.j.BS(gVar2, bfVar);
            final h9.c6 c6VarBS2 = h9.j.BS(jVar4, bfVar);
            final h9.c6 c6VarBS3 = h9.j.BS(Boolean.valueOf(z11), bfVar);
            if ((458752 & i101) != 131072) {
                z15 = false;
                if ((i101 & 262144) != 0 && bfVar.L(jVar2)) {
                    z15 = true;
                }
            } else {
                z15 = true;
            }
            Object objBV7 = bfVar.BV();
            if (z15 || objBV7 == bsVar) {
                objBV7 = new b12(jVar2, c6VarBS, c6Var2, z26, (byte) 20);
                bfVar.CQ(objBV7);
            }
            final p69.b bVar13 = (p69.b) objBV7;
            int i107 = i101 & 14;
            boolean zL2 = (i107 == 4) | bfVar.L(bVar13);
            Object objBV8 = bfVar.BV();
            if (zL2 || objBV8 == bsVar) {
                objBV8 = new bb5(bg6Var, bVar13, (byte) 18);
                bfVar.CQ(objBV8);
            }
            final p69.b bVar14 = (p69.b) objBV8;
            final k65.bs bsVarF = k65.bm.F(bfVar);
            h9.c6 c6VarBS4 = h9.j.BS(bVar5, bfVar);
            Object objBV9 = bfVar.BV();
            if (objBV9 == bsVar) {
                objBV9 = h9.dl.C(new e00.ck(c6VarBS4, (byte) 4));
                bfVar.CQ(objBV9);
            }
            final h9.dq dqVar = (h9.dq) objBV9;
            boolean zL3 = bfVar.L((ChatScreenArtifactSheetDestination) l01.b.K(jVar2));
            Object objBV10 = bfVar.BV();
            if (zL3 || objBV10 == bsVar) {
                objBV10 = h0.ct.B0(bfVar);
            }
            final m3.cf cfVar = (m3.cf) objBV10;
            Object objBV11 = bfVar.BV();
            if (objBV11 == bsVar) {
                objBV11 = new k51.bp();
                bfVar.CQ(objBV11);
            }
            final k51.bp bpVar = (k51.bp) objBV11;
            bfVar.C8(-1449464908, l01.b.K(jVar2));
            Object objBV12 = bfVar.BV();
            if (objBV12 == bsVar) {
                objBV12 = new c26.b5((byte) 13);
                bfVar.CQ(objBV12);
            }
            p69.b bVar15 = (p69.b) objBV12;
            boolean zN = bfVar.N(cfVar);
            Object objBV13 = bfVar.BV();
            if (zN || objBV13 == bsVar) {
                objBV13 = new b15(cfVar, (byte) 19);
                bfVar.CQ(objBV13);
            }
            p69.b bVar16 = (p69.b) objBV13;
            boolean zL4 = bfVar.L(c6VarBS4);
            Object objBV14 = bfVar.BV();
            if (zL4 || objBV14 == bsVar) {
                objBV14 = new e00.ck(c6VarBS4, (byte) 0);
                bfVar.CQ(objBV14);
            }
            final k51.bg bgVarBL = k51.l.BL(z8, bVar15, bVar16, false, (p69.b) objBV14, bfVar, (i102 & 14) | 48, 8);
            bfVar.Z(false);
            boolean zL5 = bfVar.L((ChatScreenArtifactSheetDestination) l01.b.K(jVar2)) | ((3670016 & i103) == 1048576);
            Object objBV15 = bfVar.BV();
            e92.g gVar6 = e92.g.CJ;
            if (zL5 || objBV15 == bsVar) {
                if (!z12 && !zH) {
                    z16 = vVar.BC() == gVar6;
                }
                objBV15 = Boolean.valueOf(z16);
                bfVar.CQ(objBV15);
            }
            boolean zBooleanValue = ((Boolean) objBV15).booleanValue();
            bfVar.CD(-526400237);
            if (zBooleanValue) {
                k61.h hVarBJ = k26.h.BJ(bfVar);
                Object objBV16 = bfVar.BV();
                if (objBV16 == bsVar) {
                    objBV16 = Boolean.valueOf(hVarBJ.BD());
                    bfVar.CQ(objBV16);
                }
                if (((Boolean) objBV16).booleanValue()) {
                    h9.c6 c6VarBS5 = h9.j.BS(bfVar.Q(m4.cm.X), bfVar);
                    p69.b bVarC1 = k51.l.C1(bfVar);
                    Object objBV17 = bfVar.BV();
                    if (objBV17 == bsVar) {
                        objBV17 = ss.R(bfVar);
                    }
                    k61.cp cpVar = (k61.cp) objBV17;
                    Object objBV18 = bfVar.BV();
                    if (objBV18 == bsVar) {
                        objBV18 = h0.ct.B0(bfVar);
                    }
                    m3.cf cfVar2 = (m3.cf) objBV18;
                    boolean zL6 = bfVar.L(bVarC1) | bfVar.L(hVarBJ) | bfVar.L(c6VarBS5) | bfVar.N(cfVar2) | bfVar.N(cpVar);
                    Object objBV19 = bfVar.BV();
                    if (zL6 || objBV19 == bsVar) {
                        objBV19 = new gg(hVarBJ, cfVar2, cpVar, bVarC1, c6VarBS5);
                        bfVar.CQ(objBV19);
                    }
                    h9.j.L(bfVar, p51.b2.B, (p69.j) objBV19);
                    Object objBV20 = bfVar.BV();
                    if (objBV20 == bsVar) {
                        objBV20 = k61.cn.B(wVar, cpVar).TS(new d6(cfVar2));
                        bfVar.CQ(objBV20);
                    }
                    wVar = (j6.w) objBV20;
                    bfVar.Z(false);
                } else {
                    bfVar.Z(false);
                }
            } else {
                bfVar.Z(false);
            }
            if (!z8) {
                z17 = z10 ? false : true;
            }
            final h9.c6 c6VarBS6 = h9.j.BS(Boolean.valueOf(z17), bfVar);
            final i9.d dVarG = i9.k.G(-1812530933, new p69.k() { // from class: e00.cl
                /* JADX WARN: Code duplicated, block: B:28:0x0078  */
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    k65.bs bsVar2;
                    l43.q qVarG;
                    final h14.gw gwVar = (h14.gw) obj;
                    h9.m mVar2 = (h9.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((h9.bf) mVar2).J(gwVar.ordinal()) ? 4 : 2;
                    }
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((iIntValue & 19) != 18, iIntValue & 1)) {
                        boolean z27 = z8;
                        h14.gw gwVar2 = h14.gw.CF;
                        final boolean z28 = false;
                        if (gwVar == gwVar2 && !z27 && !z10) {
                            z28 = true;
                        }
                        j6.w wVarD = h14.h8.D(z28, bfVar2);
                        k65.bs bsVar3 = bsVarF;
                        final k65.bs bsVar4 = bsVar3;
                        h14.gw gwVar3 = h14.gw.CG;
                        if (bsVar3 == null || gwVar != gwVar3 || !((Boolean) dqVar.getValue()).booleanValue()) {
                            bsVar4 = null;
                        }
                        if (bsVar4 != null) {
                            bsVar2 = bsVar4;
                            if (!((Boolean) bVar7.invoke()).booleanValue()) {
                                bsVar2 = null;
                            }
                        } else {
                            bsVar2 = null;
                        }
                        final l08.j jVar8 = jVar2;
                        final k65.b bVar17 = bVar6;
                        h9.bs bsVar5 = h9.l.B;
                        if (gwVar == gwVar3) {
                            bfVar2.CD(-779177087);
                            com.anthropic.claude.chat.bottomsheet.b2.B(jVar8, false, false, bfVar2, 0, 6);
                            h11.bm bmVar = (h11.bm) bfVar2.Q(h11.bl.B);
                            float f = bmVar != null ? bmVar.G : 0.0f;
                            boolean zL7 = bfVar2.L(bVar17) | bfVar2.H(f);
                            Object objBV21 = bfVar2.BV();
                            if (zL7 || objBV21 == bsVar5) {
                                objBV21 = new cn(bVar17, f, (byte) 0);
                                bfVar2.CQ(objBV21);
                            }
                            h9.j.R((p69.b) objBV21, bfVar2);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-779002185);
                            bfVar2.Z(false);
                        }
                        final bg6 bg6Var2 = bg6Var;
                        boolean z29 = false;
                        if (gwVar == gwVar2 && !z27 && ((ChatScreenModalBottomSheetDestination) bg6Var2.B3.getValue()) != null && (l01.b.K(jVar8) instanceof ChatScreenArtifactSheetDestination.ViewArtifact) && !(j77.ck.CM(jVar8) instanceof ChatScreenArtifactSheetDestination.ViewArtifact)) {
                            z29 = true;
                        }
                        final p69.b bVar18 = bVar13;
                        l01.b.B(z29, bVar18, bfVar2, 0);
                        final h9.c6 c6Var4 = c6VarBS6;
                        final k65.b9 b9Var2 = b9Var;
                        final h9.c6 c6Var5 = c6Var2;
                        if (gwVar == gwVar2) {
                            bfVar2.CD(-778245971);
                            boolean zL8 = bfVar2.L(c6Var4) | bfVar2.L(b9Var2);
                            d3.bf bfVar3 = ckVarD;
                            boolean zN2 = zL8 | bfVar2.N(bfVar3);
                            Object objBV22 = bfVar2.BV();
                            if (zN2 || objBV22 == bsVar5) {
                                objBV22 = new cp(b9Var2, bfVar3, c6Var4, c6Var5, (byte) 0);
                                bfVar2.CQ(objBV22);
                            }
                            qVarG = l43.s.G(null, (p69.l) objBV22, 3);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-777614253);
                            bfVar2.Z(false);
                            qVarG = null;
                        }
                        j6.w wVarD2 = j6.s.CF;
                        j6.w wVarF = e4.dn.F(wVarD2, 1.0f);
                        p69.g gVar7 = gVar3;
                        boolean zL9 = bfVar2.L(gVar7);
                        Object objBV23 = bfVar2.BV();
                        final h9.c6 c6Var6 = c6Var3;
                        if (zL9 || objBV23 == bsVar5) {
                            objBV23 = new cm(gVar7, c6Var6, (byte) 1);
                            bfVar2.CQ(objBV23);
                        }
                        j6.w wVarTS = k1.d.N(wVarF, (p69.g) objBV23).TS(wVarD);
                        if (bsVar2 != null) {
                            bfVar2.CD(1914588086);
                            h14.g1 g1Var = h14.g1.B;
                            wVarD2 = bsVar2.B(bVar17, h14.g1.L(bfVar2), bfVar2);
                            bfVar2.Z(false);
                        } else if (gwVar == gwVar2 && bVar17.F()) {
                            bfVar2.CD(1914592197);
                            wVarD2 = k65.bm.D(wVarD2, bVar17, bfVar2, 6);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(1914593939);
                            bfVar2.Z(false);
                        }
                        j6.w wVarTS2 = wVarTS.TS(wVarD2);
                        Object objBV24 = bfVar2.BV();
                        if (objBV24 == bsVar5) {
                            objBV24 = new cq((byte) 0);
                            bfVar2.CQ(objBV24);
                        }
                        final k51.bg bgVar = bgVarBL;
                        final p69.b bVar19 = bVar3;
                        final boolean z30 = z;
                        final j6.w wVar3 = wVar;
                        final bb bbVar2 = bbVar;
                        final p69.b bVar20 = bVar5;
                        final p69.j jVar9 = jVar5;
                        final p69.g gVar8 = gVar;
                        final c68.b1 b1Var2 = b1Var;
                        final p69.g gVar9 = gVarG;
                        final p69.b bVar21 = bVar;
                        final d77.c7 c7Var2 = c7Var;
                        final hm hmVar3 = hmVar2;
                        final k51.bp bpVar2 = bpVar;
                        final h9.c6 c6Var7 = c6Var;
                        final p69.b bVar22 = bVar8;
                        final m3.cf cfVar3 = cfVar;
                        final h9.c6 c6Var8 = c6VarBS3;
                        final l08.j jVar10 = jVar;
                        final p69.b bVar23 = bVar14;
                        final h9.c6 c6Var9 = c6VarBS2;
                        final p69.b bVar24 = bVar2;
                        final l08.j jVar11 = jVar3;
                        final p69.b bVar25 = bVar4;
                        final h99.f fVar2 = fVar;
                        final d77.d dVar = dVarC5;
                        i36.bj.J(jVar8, "chat.artifact_sheet", wVarTS2, qVarG, (p69.g) objBV24, i9.k.G(2038208930, new p69.l() { // from class: e00.cr
                            /* JADX WARN: Code duplicated, block: B:105:0x0201  */
                            /* JADX WARN: Code duplicated, block: B:208:0x05cb  */
                            /* JADX WARN: Code duplicated, block: B:231:0x0660  */
                            /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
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
                            @Override // p69.l
                            public final Object invoke(Object obj4, Object obj5, Object obj6, Object obj7) {
                                final k51.bg bgVar2;
                                j6.w wVarD3;
                                j6.w wVarL;
                                d77.d1 d1Var;
                                final d77.cz cxVar;
                                boolean z31;
                                final d77.g4 g4VarB;
                                boolean z32;
                                d78.m mVarCD;
                                k65.b9 b9Var3;
                                d2.bh bhVar = (d2.bh) obj4;
                                final ChatScreenArtifactSheetDestination chatScreenArtifactSheetDestination = (ChatScreenArtifactSheetDestination) obj5;
                                h9.m mVar3 = (h9.m) obj6;
                                int iIntValue2 = ((Integer) obj7).intValue();
                                int i108 = iIntValue2;
                                if ((iIntValue2 & 6) == 0) {
                                    i108 = ((iIntValue2 & 8) == 0 ? ((h9.bf) mVar3).L(bhVar) : ((h9.bf) mVar3).N(bhVar) ? 4 : 2) | iIntValue2;
                                }
                                if ((iIntValue2 & 48) == 0) {
                                    i108 |= (iIntValue2 & 64) == 0 ? ((h9.bf) mVar3).L(chatScreenArtifactSheetDestination) : ((h9.bf) mVar3).N(chatScreenArtifactSheetDestination) ? 32 : 16;
                                }
                                h9.bf bfVar4 = (h9.bf) mVar3;
                                boolean zC1 = bfVar4.C1((i108 & 147) != 146, i108 & 1);
                                p51.b2 b2Var = p51.b2.B;
                                if (!zC1) {
                                    bfVar4.C4();
                                    return b2Var;
                                }
                                boolean z33 = bhVar.C().D.getValue() == d2.bx.CH;
                                boolean z34 = chatScreenArtifactSheetDestination instanceof ChatScreenArtifactSheetDestination.Closed;
                                h9.c6 c6Var10 = c6Var7;
                                char c = 0;
                                if (z34) {
                                    bfVar4.CD(-1965077358);
                                    bfVar4.Z(false);
                                    if (!z33) {
                                        c6Var10.setValue(Boolean.FALSE);
                                    }
                                    return b2Var;
                                }
                                bfVar4.CD(-1964571314);
                                Object objBV25 = bfVar4.BV();
                                h9.bs bsVar6 = h9.l.B;
                                if (objBV25 == bsVar6) {
                                    objBV25 = h0.ct.B0(bfVar4);
                                }
                                m3.cf cfVar4 = (m3.cf) objBV25;
                                final l08.j jVar12 = jVar8;
                                if (!p70.q.H(l01.b.K(jVar12), chatScreenArtifactSheetDestination)) {
                                    if (!((Boolean) c6Var4.getValue()).booleanValue()) {
                                        cfVar4.B = Boolean.TRUE;
                                    }
                                    if (p70.q.H(cfVar4.B, Boolean.TRUE)) {
                                        bfVar4.Z(false);
                                        return b2Var;
                                    }
                                }
                                boolean zH2 = p70.q.H(l01.b.K(jVar12), chatScreenArtifactSheetDestination);
                                k51.bg bgVar3 = bgVar;
                                final h14.gw gwVar4 = gwVar;
                                h14.gw gwVar5 = h14.gw.CG;
                                if (zH2) {
                                    bgVar2 = bgVar3;
                                    if (gwVar4 != gwVar5) {
                                        bgVar2 = null;
                                    }
                                } else {
                                    bgVar2 = null;
                                }
                                boolean z35 = z28;
                                if (z35 && p70.q.H(l01.b.K(jVar12), chatScreenArtifactSheetDestination)) {
                                    bfVar4.CD(213747825);
                                    bgVar3.B(bfVar4, 0);
                                } else {
                                    bfVar4.CD(-1963737600);
                                }
                                bfVar4.Z(false);
                                if (!z33) {
                                    c6Var10.setValue(Boolean.valueOf(z35));
                                }
                                if (gwVar4 == gwVar5) {
                                    bfVar4.CD(213752516);
                                    p69.b bVar26 = bVar19;
                                    boolean zL10 = bfVar4.L(bVar26);
                                    Object objBV26 = bfVar4.BV();
                                    if (zL10 || objBV26 == bsVar6) {
                                        objBV26 = new c13.g(bVar26, (byte) 14);
                                        bfVar4.CQ(objBV26);
                                    }
                                    h9.j.R((p69.b) objBV26, bfVar4);
                                } else {
                                    bfVar4.CD(-1963573920);
                                }
                                bfVar4.Z(false);
                                Object objBV27 = bfVar4.BV();
                                if (objBV27 == bsVar6) {
                                    objBV27 = null;
                                    if (z35 && (j77.ck.CM(jVar12) instanceof ChatScreenArtifactSheetDestination.Closed) && (b9Var3 = b9Var2) != null) {
                                        objBV27 = b9Var3.C();
                                    }
                                    bfVar4.CQ(objBV27);
                                }
                                k65.w wVar4 = (k65.w) objBV27;
                                if (wVar4 != null) {
                                    bfVar4.CD(-1963345357);
                                    boolean z36 = false;
                                    if (p70.q.H(l01.b.K(jVar12), chatScreenArtifactSheetDestination) && z35) {
                                        z36 = true;
                                    }
                                    boolean zN3 = bfVar4.N(jVar12);
                                    Object objBV28 = bfVar4.BV();
                                    if (zN3 || objBV28 == bsVar6) {
                                        objBV28 = new b49(jVar12, (byte) 2);
                                        bfVar4.CQ(objBV28);
                                    }
                                    com.anthropic.claude.chat.bottomsheet.b2.F(bhVar, wVar4, z36, (p69.b) objBV28, bfVar4, (i108 & 14) | 48);
                                    Object objBV29 = bfVar4.BV();
                                    if (objBV29 == bsVar6) {
                                        objBV29 = new cv(wVar4, c6Var5, (byte) 0);
                                        bfVar4.CQ(objBV29);
                                    }
                                    h9.j.J(wVar4, (p69.g) objBV29, bfVar4);
                                    bfVar4.Z(false);
                                } else {
                                    bfVar4.CD(-1962994592);
                                    bfVar4.Z(false);
                                }
                                h14.gw gwVar6 = h14.gw.CF;
                                j6.w wVarTS3 = j6.s.CF;
                                boolean z37 = z30;
                                d77.c7 c7Var3 = c7Var2;
                                if (gwVar4 != gwVar6) {
                                    bfVar4.CD(213775658);
                                    bfVar4.Z(false);
                                } else {
                                    j6.w wVar5 = wVar3;
                                    bb bbVar3 = bbVar2;
                                    if (z37) {
                                        bfVar4.CD(213777649);
                                        bfVar4.Z(false);
                                        wVarTS3 = k68.h.F(wVar5, bbVar3, 2);
                                    } else {
                                        bfVar4.CD(213791811);
                                        j6.w wVarTS4 = wVar5.TS(new h7(bbVar3));
                                        if (wVar4 != null) {
                                            wVarD3 = wVarTS3;
                                            if (!wVar4.B1()) {
                                                wVarD3 = k68.h.D(wVarTS3, bbVar3, h14.g1.C, true);
                                            }
                                        } else {
                                            wVarD3 = k68.h.D(wVarTS3, bbVar3, h14.g1.C, true);
                                        }
                                        j6.w wVarTS5 = wVarTS4.TS(wVarD3);
                                        if (wVar4 == null) {
                                            bfVar4.CD(-1962376360);
                                            bfVar4.Z(false);
                                            wVarL = null;
                                        } else {
                                            bfVar4.CD(-1962376359);
                                            h14.g1 g1Var2 = h14.g1.B;
                                            long jL = h14.g1.L(bfVar4);
                                            j93.b3 b3Var2 = j93.b4.B;
                                            long j = j93.b4.B(bfVar4).C5;
                                            boolean zL11 = bfVar4.L(c7Var3);
                                            Object objBV30 = bfVar4.BV();
                                            if (zL11 || objBV30 == bsVar6) {
                                                objBV30 = new c56(c7Var3, (byte) 14);
                                                bfVar4.CQ(objBV30);
                                            }
                                            wVarL = k65.b3.L(k65.b3.F(wVarTS3, wVar4, jL, j, 44.0f, (p69.b) ((p70.m) objBV30)), wVar4);
                                            bfVar4.Z(false);
                                        }
                                        if (wVarL == null) {
                                            wVarL = wVarTS3;
                                        }
                                        wVarTS3 = wVarTS5.TS(wVarL);
                                        bfVar4.Z(false);
                                    }
                                }
                                bfVar4.C8(213806141, Boolean.valueOf(p70.q.H(l01.b.K(jVar12), chatScreenArtifactSheetDestination)));
                                p69.b bVar27 = bVar20;
                                boolean zL12 = bfVar4.L(bVar27);
                                final p69.b bVar28 = bVar18;
                                boolean zL13 = zL12 | bfVar4.L(bVar28);
                                Object objBV31 = bfVar4.BV();
                                if (zL13 || objBV31 == bsVar6) {
                                    objBV31 = new x7(bVar27, bVar28, (byte) 4);
                                    bfVar4.CQ(objBV31);
                                }
                                k56.dl.B((p69.b) objBV31, bfVar4, 0);
                                bfVar4.Z(false);
                                boolean z38 = gwVar4 == gwVar5;
                                ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact = (ChatScreenArtifactSheetDestination.ViewArtifact) chatScreenArtifactSheetDestination;
                                Object objBV32 = bfVar4.BV();
                                h9.c6 c6Var11 = c6Var6;
                                if (objBV32 == bsVar6) {
                                    objBV32 = new ck(c6Var11, (byte) 2);
                                    bfVar4.CQ(objBV32);
                                }
                                int i109 = (i108 >> 3) & 14;
                                final bg6 bg6Var3 = bg6Var2;
                                final d77.h hVarL = com.anthropic.claude.chat.bottomsheet.b2.L(viewArtifact, bg6Var3, z38, z35, jVar9, gVar8, b1Var2, jVar12, (p69.b) objBV32, gVar9, false, bfVar4, 100663304 | i109, 1024);
                                e64.w wVar6 = bg6Var3.D;
                                final d77.m mVarPF = hVarL.PF();
                                d77.d1 d1Var2 = (d77.d1) bVar27.invoke();
                                if (d1Var2 == null) {
                                    bfVar4.CD(-1959984958);
                                    bfVar4.Z(false);
                                    d1Var = null;
                                } else {
                                    bfVar4.CD(-1959984957);
                                    k65.bs bsVar7 = bsVar4;
                                    if (bsVar7 == null || d1Var2.B) {
                                        d1Var = d1Var2;
                                    } else {
                                        boolean zL14 = bfVar4.L(d1Var2) | bfVar4.L(bsVar7);
                                        Object objBV33 = bfVar4.BV();
                                        if (zL14 || objBV33 == bsVar6) {
                                            p69.b bVar29 = bVar22;
                                            k65.b bVar30 = bVar17;
                                            objBV33 = d77.d1.B38(d1Var2, new b12((Object) bVar29, (Object) bsVar7, (Object) bVar30, (byte) 18), new c56(bVar30, (byte) 13), null, new bb5(d1Var2, bVar30, (byte) 15), 19);
                                            bfVar4.CQ(objBV33);
                                        }
                                        d1Var = (d77.d1) objBV33;
                                    }
                                    bfVar4.Z(false);
                                }
                                boolean zL15 = bfVar4.L(d1Var) | bfVar4.L(hVarL);
                                Object objBV34 = bfVar4.BV();
                                if (zL15 || objBV34 == bsVar6) {
                                    objBV34 = d1Var != null ? d77.d1.B38(d1Var, null, null, null, new b66((Object) d1Var, c6Var11, (Object) cfVar3, (Object) hVarL, (byte) 3), 31) : null;
                                    bfVar4.CQ(objBV34);
                                }
                                final d77.d1 d1Var3 = (d77.d1) objBV34;
                                if (z37) {
                                    bfVar4.CD(-1958357550);
                                    bfVar4.Z(false);
                                    cxVar = d77.cw.CH;
                                } else {
                                    bfVar4.CD(-1958269975);
                                    boolean z39 = false;
                                    if (!d77.dv.B2(bfVar4) && d1Var2 == null) {
                                        z39 = true;
                                    }
                                    cxVar = new d77.cx(z39, bVar21, c7Var3);
                                    bfVar4.Z(false);
                                }
                                d77.m.b bVar31 = mVarPF instanceof d77.m.b ? (d77.m.b) mVarPF : null;
                                q41.bf bfVarT = bVar31 != null ? wVar6.K9.T(bVar31.F()) : null;
                                final k51.bp bpVar3 = bpVar2;
                                if (bVar31 != null && bfVarT != null) {
                                    bfVar4.CD(-1957773231);
                                    h9.j.P(hVarL, bVar31.F(), (p69.j) g51.r.C(bfVar4, bfVar4.L(hVarL), new j4(hVarL)), bfVar4);
                                    d98.dg dgVar = (d98.dg) bfVar4.Q(d98.dh.B);
                                    q41.bf bfVarT2 = wVar6.K9.T(bVar31.F());
                                    h34.ks ksVar = bfVarT2 != null ? new h34.ks(bfVarT2) : null;
                                    boolean zL16 = bfVar4.L(dgVar) | bfVar4.L(bVar31) | bfVar4.L(ksVar);
                                    Object objBV35 = bfVar4.BV();
                                    if (zL16 || objBV35 == bsVar6) {
                                        objBV35 = ksVar != null ? lr.B(dgVar, bVar31, ksVar) : null;
                                        bfVar4.CQ(objBV35);
                                    }
                                    g92.t tVar = (g92.t) objBV35;
                                    boolean zL17 = bfVar4.L(bVar31.F()) | bfVar4.L(bg6Var3);
                                    Object objBV36 = bfVar4.BV();
                                    byte b = 2;
                                    if (zL17 || objBV36 == bsVar6) {
                                        objBV36 = ns.CB(wVar6, bVar31.F(), ns.BR(bVar31.F()), new c5(bg6Var3, b));
                                        bfVar4.CQ(objBV36);
                                    }
                                    lq lqVar = (lq) objBV36;
                                    d74.bm.B3(bg6Var3, lqVar, (p69.b) g51.r.C(bfVar4, bfVar4.N(lqVar), new c3(lqVar, (byte) 2)), bfVar4, 0);
                                    p69.l lVarCV = j77.ck.CV(bfVar4);
                                    Object objBV37 = bfVar4.BV();
                                    if (objBV37 == bsVar6) {
                                        objBV37 = h9.j.B0(bfVar4);
                                        bfVar4.CQ(objBV37);
                                    }
                                    p90.b8 b8Var = (p90.b8) objBV37;
                                    h35.c2 c2Var = new h35.c2(62, (p69.b) g51.r.C(bfVar4, bfVar4.N(b8Var) | bfVar4.N(lVarCV) | bfVar4.N(bfVarT) | bfVar4.L(bg6Var3), new gd(b8Var, lVarCV, bfVarT, bg6Var3, (byte) 1)), false);
                                    h35.c1 c1VarCT = d74.bm.CT(lqVar);
                                    d77.c0 c0VarPN = hVarL.PN();
                                    Object obj8 = (p70.m) g51.r.C(bfVar4, bfVar4.N(c0VarPN), new j5(c0VarPN));
                                    p69.b bVar32 = (p69.b) g51.r.C(bfVar4, bfVar4.L(hVarL), new d77.f(hVarL, (byte) 21));
                                    pr prVarB = bg6Var3.B();
                                    boolean zL18 = bfVar4.L(bfVarT) | bfVar4.J(prVarB.ordinal()) | bfVar4.L(tVar) | bfVar4.L(c2Var) | bfVar4.L(c1VarCT) | bfVar4.L(bg6Var3) | bfVar4.L(obj8) | bfVar4.L(bVar32);
                                    Object objBV38 = bfVar4.BV();
                                    if (zL18 || objBV38 == bsVar6) {
                                        objBV38 = new j1(bfVarT, prVarB, tVar, c2Var, c1VarCT, bg6Var3.W, (p69.b) obj8, bVar32);
                                        bfVar4.CQ(objBV38);
                                    }
                                    j1 j1Var = (j1) objBV38;
                                    j7 j7VarF = com.anthropic.claude.chat.bottomsheet.d7.F(viewArtifact.B, bg6Var3, bfVar4);
                                    boolean zL19 = bfVar4.L(bg6Var3) | bfVar4.L(bVar31);
                                    Object objBV39 = bfVar4.BV();
                                    if (zL19 || objBV39 == bsVar6) {
                                        objBV39 = new bb5(bg6Var3, bVar31, (byte) 16);
                                        bfVar4.CQ(objBV39);
                                    }
                                    p69.b bVar33 = (p69.b) objBV39;
                                    String fileName = bVar31.F().getFileName();
                                    d77.c0 c0VarPN2 = hVarL.PN();
                                    boolean zN4 = bfVar4.N(c0VarPN2);
                                    Object objBV40 = bfVar4.BV();
                                    if (zN4 || objBV40 == bsVar6) {
                                        objBV40 = new zk(c0VarPN2, (byte) 19, c);
                                        bfVar4.CQ(objBV40);
                                    }
                                    com.anthropic.claude.chat.bottomsheet.d7.D(j1Var, j7VarF, hmVar3, bVar33, fileName, gwVar4, cxVar, bVar28, (p69.g) ((p70.m) objBV40), d1Var3, bgVar2, bpVar3, wVarTS3, bfVar4, 8, 48);
                                    bfVar4.Z(false);
                                    bfVar4.Z(false);
                                    return b2Var;
                                }
                                bfVar4.CD(-1956620992);
                                bfVar4.Z(false);
                                final boolean z40 = false;
                                if (((Boolean) c6Var8.getValue()).booleanValue() && !((Boolean) bg6Var3.N.invoke()).booleanValue()) {
                                    z40 = true;
                                }
                                int i110 = i108 & 112;
                                if (i110 != 32) {
                                    z31 = false;
                                    if ((i108 & 64) != 0 && bfVar4.L(chatScreenArtifactSheetDestination)) {
                                        z31 = true;
                                    }
                                } else {
                                    z31 = true;
                                }
                                Object objBV41 = bfVar4.BV();
                                if (z31 || objBV41 == bsVar6) {
                                    objBV41 = h0.ct.B0(bfVar4);
                                }
                                final m3.cf cfVar5 = (m3.cf) objBV41;
                                com.anthropic.claude.chat.bottomsheet.b2.D(viewArtifact, hVarL, bg6Var3, jVar12, cfVar5, z40, bfVar4, i109 | 32776);
                                final p69.g gVarK = com.anthropic.claude.chat.bottomsheet.b2.K(bg6Var3, bVar31, hVarL, bfVar4);
                                if (bVar31 == null) {
                                    bfVar4.CD(-1955840940);
                                    bfVar4.Z(false);
                                    g4VarB = null;
                                } else {
                                    bfVar4.CD(-1955840939);
                                    g4VarB = lv.B(bg6Var3, bVar31, bfVar4);
                                    bfVar4.Z(false);
                                }
                                d98.dg dgVar2 = (d98.dg) bfVar4.Q(d98.dh.B);
                                boolean zL20 = bfVar4.L(dgVar2) | bfVar4.L(mVarPF);
                                Object objBV42 = bfVar4.BV();
                                if (zL20 || objBV42 == bsVar6) {
                                    objBV42 = h9.dl.C(new bb5(dgVar2, mVarPF, (byte) 17));
                                    bfVar4.CQ(objBV42);
                                }
                                final h9.dq dqVar2 = (h9.dq) objBV42;
                                h9.b7 b7Var = d78.n.B;
                                d78.m mVar4 = (d78.m) bfVar4.Q(b7Var);
                                if (mVar4 == null) {
                                    bfVar4.CD(-1955327549);
                                    bfVar4.Z(false);
                                    mVarCD = null;
                                } else {
                                    bfVar4.CD(214019582);
                                    boolean zN5 = bfVar4.N(jVar12);
                                    if (i110 != 32) {
                                        z32 = false;
                                        if ((i108 & 64) != 0 && bfVar4.N(chatScreenArtifactSheetDestination)) {
                                            z32 = true;
                                        }
                                    } else {
                                        z32 = true;
                                    }
                                    boolean z41 = z32 | zN5;
                                    Object objBV43 = bfVar4.BV();
                                    if (z41 || objBV43 == bsVar6) {
                                        objBV43 = new bb5(jVar12, chatScreenArtifactSheetDestination, (byte) 14);
                                        bfVar4.CQ(objBV43);
                                    }
                                    mVarCD = ns.CD(mVar4, (p69.b) objBV43);
                                    bfVar4.Z(false);
                                }
                                h9.cs csVarB = b7Var.B(mVarCD);
                                final l08.j jVar13 = jVar10;
                                final p69.b bVar34 = bVar23;
                                final h9.c6 c6Var12 = c6Var9;
                                final p69.b bVar35 = bVar24;
                                final l08.j jVar14 = jVar11;
                                final p69.b bVar36 = bVar25;
                                final h99.f fVar3 = fVar2;
                                final d77.d dVar2 = dVar;
                                final j6.w wVar7 = wVarTS3;
                                h9.j.C(csVarB, i9.k.G(-561719421, new p69.j() { // from class: e00.ct
                                    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
                                    @Override // p69.j
                                    public final Object invoke(Object obj9, Object obj10) {
                                        boolean z42;
                                        h9.m mVar5 = (h9.m) obj9;
                                        if (g51.d.J9(mVar5, ((Integer) obj10).intValue())) {
                                            bg6 bg6Var4 = bg6Var3;
                                            if (!((Boolean) bg6Var4.P.invoke()).booleanValue()) {
                                                d77.m mVar6 = mVarPF;
                                                if (!bg6Var4.D(mVar6)) {
                                                    z42 = bg6Var4.D.S(mVar6);
                                                }
                                            }
                                            boolean zBooleanValue2 = ((Boolean) bg6Var4.R.invoke()).booleanValue();
                                            d77.h hVar = hVarL;
                                            d77.c0 c0VarPN3 = hVar.PN();
                                            h9.bf bfVar5 = (h9.bf) mVar5;
                                            p77.b bVar37 = (p70.m) g51.r.C(bfVar5, bfVar5.N(c0VarPN3), new zk(c0VarPN3, (byte) 20, (char) 0));
                                            p69.g gVar10 = (p69.g) dqVar2.getValue();
                                            l08.j jVar15 = jVar13;
                                            p69.g gVar11 = (p69.g) g51.r.C(bfVar5, bfVar5.N(jVar15), new d56.br(jVar15, (byte) 3));
                                            ChatScreenArtifactSheetDestination chatScreenArtifactSheetDestination2 = chatScreenArtifactSheetDestination;
                                            boolean zN6 = bfVar5.N(chatScreenArtifactSheetDestination2) | bfVar5.L(hVar);
                                            l08.j jVar16 = jVar12;
                                            boolean zN7 = zN6 | bfVar5.N(jVar16);
                                            h9.c6 c6Var13 = c6Var12;
                                            boolean zL21 = zN7 | bfVar5.L(c6Var13);
                                            p69.b bVar38 = bVar35;
                                            boolean zL22 = zL21 | bfVar5.L(bVar38) | bfVar5.L(bg6Var4);
                                            l08.j jVar17 = jVar14;
                                            boolean zN8 = zL22 | bfVar5.N(jVar17);
                                            m3.cf cfVar6 = cfVar5;
                                            boolean zN9 = zN8 | bfVar5.N(cfVar6);
                                            boolean z43 = z40;
                                            d77.dv.C(hVar, z42, zBooleanValue2, gVar11, bVar28, bVar34, (p69.b) g51.r.C(bfVar5, zN9 | bfVar5.M(z43), new bs(chatScreenArtifactSheetDestination2, hVar, jVar16, bVar38, bg6Var4, jVar17, cfVar6, z43, c6Var13, (byte) 1)), bVar36, fVar3, dVar2, gVarK, gwVar4, cxVar, (p69.g) bVar37, wVar7, d1Var3, g4VarB, gVar10, bgVar2, bpVar3, null, bfVar5, 134217728, 805306368, 0);
                                        } else {
                                            ((h9.bf) mVar5).C4();
                                        }
                                        return p51.b2.B;
                                    }
                                }, bfVar4), bfVar4, 56);
                                bfVar4.Z(false);
                                return b2Var;
                            }
                        }, bfVar2), bfVar2, 221232, 0);
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar);
            Object objBV21 = bfVar.BV();
            if (objBV21 == bsVar) {
                objBV21 = new fm();
                bfVar.CQ(objBV21);
            }
            final fm fmVar = (fm) objBV21;
            int i108 = i104 & 14;
            boolean zL7 = bfVar.L(c6VarBS4) | (i108 == 4);
            Object objBV22 = bfVar.BV();
            if (zL7 || objBV22 == bsVar) {
                objBV22 = new d48.c2(c6VarBS4, bVar10, (byte) 1);
                bfVar.CQ(objBV22);
            }
            final p69.b bVar17 = (p69.b) objBV22;
            Object objBV23 = bfVar.BV();
            if (objBV23 == bsVar) {
                objBV23 = new c56(0, fmVar, null, "", "1071dabfe6ef", 0, (byte) 12);
                bfVar.CQ(objBV23);
            }
            p69.b bVar18 = (p69.b) ((p70.m) objBV23);
            boolean z27 = (i108 == 4) | ((i104 & 112) == 32);
            Object objBV24 = bfVar.BV();
            if (z27 || objBV24 == bsVar) {
                objBV24 = new b12((Object) bVar11, (Object) bVar10, dqVar, (byte) 19);
                bfVar.CQ(objBV24);
            }
            p69.b bVar19 = (p69.b) objBV24;
            int i109 = i103 >> 18;
            int i110 = i103 >> 9;
            int i111 = (i109 & 896) | i105 | (i109 & 112) | (i110 & 7168);
            h9.cf cfVar3 = (h9.cf) vVar.CF;
            if (z12) {
                z18 = l01.b.K(jVar2) instanceof ChatScreenArtifactSheetDestination.ViewArtifact;
            }
            boolean z28 = false;
            if (z18) {
                bfVar.CD(1693994716);
                z28 = ((p69.b) bfVar.Q(h8.B)).invoke() != null;
                bfVar.Z(false);
            } else {
                bfVar.CD(974229881);
                bfVar.Z(false);
            }
            if (z18) {
                z19 = ((Boolean) bVar9.invoke()).booleanValue();
            }
            e92.g gVarBC = vVar.BC();
            if (z18 && gVarBC == gVar6) {
                z20 = ((Boolean) bVar18.invoke()).booleanValue();
            }
            final String str = ((l51.b) jVar2.CG.getValue()).B.D;
            Object objBV25 = bfVar.BV();
            if (objBV25 == bsVar) {
                objBV25 = new Object[1];
                bfVar.CQ(objBV25);
            }
            final Object[] objArr2 = (Object[]) objBV25;
            Object obj = objArr2[0];
            if (obj != null) {
                z21 = obj.equals(str);
            }
            if (z18 && z21) {
                z22 = ((Boolean) bVar19.invoke()).booleanValue();
            }
            Object objBV26 = bfVar.BV();
            Object obj2 = objBV26;
            if (objBV26 == bsVar) {
                boolean[] zArr = {false};
                bfVar.CQ(zArr);
                obj2 = zArr;
            }
            final boolean[] zArr2 = (boolean[]) obj2;
            if (zArr2[0]) {
                z23 = z22 ? false : true;
            }
            Object objBV27 = bfVar.BV();
            Object obj3 = objBV27;
            if (objBV27 == bsVar) {
                int[] iArr = {cfVar3.N()};
                bfVar.CQ(iArr);
                obj3 = iArr;
            }
            final int[] iArr2 = (int[]) obj3;
            boolean z29 = cfVar3.N() != iArr2[0];
            if (!z23) {
                z24 = z29;
            }
            if (gVarBC == gVar6) {
                z25 = z24 ? false : true;
            }
            if (z18) {
                e92.g gVar7 = e92.g.CH;
                if (!z22 || (gVarBC != gVar7 && gVarBC != gVar6)) {
                    if (z25 && z20) {
                        gVarBC = gVar6;
                    } else {
                        gVarBC = gVar7;
                        if (!z28) {
                            if (z25 || !z19) {
                                gVarBC = gVar6;
                            } else {
                                gVarBC = e92.g.CG;
                            }
                        }
                    }
                }
            } else {
                gVarBC = e92.g.CF;
            }
            boolean zN2 = bfVar.N(iArr2);
            boolean z30 = true;
            if ((((i111 & 112) ^ 48) <= 32 || !bfVar.L(vVar)) && (i111 & 48) != 32) {
                z30 = false;
            }
            boolean zJ = bfVar.J(gVarBC.ordinal()) | bfVar.N(objArr2) | z30 | zN2 | bfVar.L(str) | bfVar.N(zArr2) | bfVar.M(z22);
            Object objBV28 = bfVar.BV();
            if (zJ || objBV28 == bsVar) {
                final e92.g gVar8 = gVarBC;
                objBV28 = new p69.b() { // from class: e00.cs
                    @Override // p69.b
                    public final Object invoke() {
                        b76.v vVar2 = vVar;
                        iArr2[0] = ((h9.cf) vVar2.CF).N();
                        objArr2[0] = str;
                        zArr2[0] = z22;
                        ((h9.cj) vVar2.CG).setValue(gVar8);
                        return p51.b2.B;
                    }
                };
                bfVar.CQ(objBV28);
            }
            h9.j.R((p69.b) objBV28, bfVar);
            Object objK = l01.b.K(jVar2);
            ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact = objK instanceof ChatScreenArtifactSheetDestination.ViewArtifact ? (ChatScreenArtifactSheetDestination.ViewArtifact) objK : null;
            final e92.g gVar9 = gVarBC;
            e00.bc_.B(bg6Var, viewArtifact != null ? viewArtifact.B : null, xVar, i9.k.G(2022729179, new p69.j() { // from class: e00.cx
                @Override // p69.j
                public final Object invoke(Object obj4, Object obj5) {
                    h9.m mVar2 = (h9.m) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                        boolean z31 = z12;
                        l08.j jVar8 = jVar2;
                        if (z31) {
                            bfVar2.CD(733893558);
                            h9.c6 c6Var4 = c6Var;
                            boolean zL8 = bfVar2.L(c6Var4);
                            e92.g gVar10 = gVar9;
                            boolean zJ2 = zL8 | bfVar2.J(gVar10.ordinal());
                            p69.b bVar20 = bVar3;
                            boolean zL9 = zJ2 | bfVar2.L(bVar20);
                            Object objBV29 = bfVar2.BV();
                            h9.bs bsVar2 = h9.l.B;
                            if (zL9 || objBV29 == bsVar2) {
                                objBV29 = new b12((Object) gVar10, (Object) bVar20, (Object) c6Var4, (byte) 17);
                                bfVar2.CQ(objBV29);
                            }
                            h9.j.R((p69.b) objBV29, bfVar2);
                            int iN = ((h9.cf) vVar.CF).N();
                            boolean zBooleanValue2 = ((Boolean) c6VarBS3.getValue()).booleanValue();
                            p69.g gVar11 = gVar3;
                            boolean zL10 = bfVar2.L(gVar11);
                            Object objBV30 = bfVar2.BV();
                            h9.c6 c6Var5 = c6Var3;
                            if (zL10 || objBV30 == bsVar2) {
                                objBV30 = new cm(gVar11, c6Var5, (byte) 0);
                                bfVar2.CQ(objBV30);
                            }
                            p69.g gVar12 = (p69.g) objBV30;
                            Object objBV31 = bfVar2.BV();
                            if (objBV31 == bsVar2) {
                                objBV31 = new ck(c6Var5, (byte) 1);
                                bfVar2.CQ(objBV31);
                            }
                            p69.b bVar21 = (p69.b) objBV31;
                            Object objBV32 = bfVar2.BV();
                            if (objBV32 == bsVar2) {
                                objBV32 = new zk(fmVar, (byte) 18);
                                bfVar2.CQ(objBV32);
                            }
                            com.anthropic.claude.chat.bottomsheet.l.B(jVar8, gVar10, iN, bg6Var, jVar, jVar3, bVar2, fVar, dVarC5, jVar6, gVar2, bVar14, jVar4, zBooleanValue2, jVar5, gVar12, bVar21, gVarG, bVar4, gVar, bVar17, jVar7, bVar12, gVar4, gVar5, bVar11, (p69.g) ((p70.m) objBV32), b1Var, bfVar2, 16777216, 1572864, 0);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(735844078);
                            h14.h8.B(z8 ? null : (ChatScreenArtifactSheetDestination) l01.b.K(jVar8), bVar13, hmVar, bpVar, z10, dVarG, bfVar2, 199680, 0);
                            bfVar2.Z(false);
                        }
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, i107 | 3072 | (i103 & 896));
            g1 g1Var = g1.B;
            k65.bm.B(bVar6, g1.L(bfVar), bfVar, i110 & 14);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: e00.d0
                @Override // p69.j
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    int iC4 = h9.j.C2(i39);
                    int iC5 = h9.j.C2(i100);
                    com.anthropic.claude.chat.bottomsheet.b2.C(bg6Var, bVar, c7Var, bbVar, jVar, jVar2, jVar3, bVar2, fVar, z, z8, hmVar, z10, bVar3, bVar4, gVar, bVar5, gVar2, jVar4, z11, jVar5, gVar3, xVar, bVar6, bVar7, bVar8, z12, vVar, bVar9, jVar6, bVar10, bVar11, jVar7, bVar12, gVar4, gVar5, (h9.m) obj4, iC2, iC3, iC4, iC5);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    public static final void D(ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact, d77.h hVar, bg6 bg6Var, l08.j jVar, m3.cf cfVar, boolean z, h9.m mVar, int i) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        e64.w wVar = bg6Var.D;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-159960778);
        int iCV = g51.d.CV(bfVar, z, i, g51.d.HJ(bfVar, cfVar, i, g51.d.HF(bfVar, jVar, i, g51.d.BB(bfVar, bg6Var, i, g51.d.V(bfVar, hVar, i, g51.d.H4(bfVar, viewArtifact, i, i))))));
        if (g51.d.J5(bfVar, iCV)) {
            d77.m mVarPF = hVar.PF();
            d77.m.b bVar = mVarPF instanceof d77.m.b ? (d77.m.b) mVarPF : null;
            Object objP2 = hVar.P2();
            if (objP2 == null) {
                objP2 = null;
                if (bVar != null) {
                    objP2 = wVar.K9.T(bVar.F());
                }
            }
            if ((bVar != null ? bVar.H() : null) != d77.dw.CG && ((Boolean) wVar.K0.invoke()).booleanValue() && !wVar.S(mVarPF)) {
                z8 = bg6Var.D(mVarPF) ? false : true;
            }
            if (!(viewArtifact.B instanceof d77.m.b)) {
                z10 = ((Boolean) bg6Var.N.invoke()).booleanValue();
            }
            if ((57344 & iCV) != 16384) {
                z11 = false;
                if ((32768 & iCV) != 0 && bfVar.N(cfVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            if ((iCV & 7168) != 2048) {
                z12 = false;
                if ((iCV & 4096) != 0 && bfVar.N(jVar)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            boolean z14 = z11 | z12;
            if ((iCV & 14) != 4) {
                z13 = false;
                if ((iCV & 8) != 0 && bfVar.N(viewArtifact)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            nt.F(objP2, z8, z10, (p69.b) g51.r.C(bfVar, z13 | z14 | g51.r.D(iCV, 131104), new wt(cfVar, jVar, viewArtifact, hVar, z, (byte) 7)), bfVar, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.f((Object) viewArtifact, (Object) hVar, (Object) bg6Var, (Object) jVar, (Object) cfVar, z, i, (byte) 10);
        }
    }

    public static final void F(d2.bh bhVar, k65.w wVar, boolean z, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1135855664);
        int iGF = g51.d.GF(bfVar, bVar, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, wVar, i, g51.d.H4(bfVar, bhVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            boolean z8 = bhVar.C().D.getValue() != d2.bx.CG;
            h9.j.P(wVar, Boolean.valueOf(z8), (p69.j) g51.r.C(bfVar, bfVar.M(z8) | g51.r.D(iGF, 32), new d98.fb(z8, (Object) wVar, (byte) 1)), bfVar);
            h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iGF, 288), new jt(z, wVar, (byte) 1)), bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            boolean zD = g51.r.D(iGF, 32);
            Object objBV2 = bfVar.BV();
            if (zD || objBV2 == bsVar) {
                objBV2 = k28.b.B(false, new e00.cz(wVar, (byte) 0), new df5(b8Var, wVar, (byte) 14), new df5(wVar, bVar, (byte) 15), 7);
                bfVar.CQ(objBV2);
            }
            l54.b bVar2 = (l54.b) objBV2;
            l54.g gVarF = ((l01.bd) bfVar.Q(l01.bf.B)).B.F();
            if (z) {
                bfVar.CD(-1770421643);
                h9.j.H(gVarF, bVar2, (p69.g) g51.r.C(bfVar, bfVar.N(gVarF) | bfVar.N(bVar2), new zr(gVarF, bVar2, (byte) 25)), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1770270766);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf((Object) bhVar, (Object) wVar, z, (Object) bVar, i, (byte) 8);
        }
    }

    public static final void G(p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-94465327);
        if (g51.d.J6(bfVar, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, "artifact_preview_screen_view", i, i)))) {
            l01.bd bdVar = (l01.bd) bfVar.Q(l01.bf.B);
            if (((Boolean) bdVar.C.get("artifact_preview_screen_view")) == null) {
                l56.f lifecycle = bdVar.B.getLifecycle();
                lifecycle.G(new e00.d2(lifecycle, bVar));
                bdVar.C.put("artifact_preview_screen_view", Boolean.TRUE);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.v(bVar, false, i, (byte) 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    public static Object H(boolean z, boolean z8, kl klVar, p69.g gVar, p69.g gVar2, d70.t tVar) {
        p51.j.F(tVar.CJ);
        byte b = tVar.CK;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            if (z8) {
                return "sheet_open";
            }
            if (!z) {
                return null;
            }
            tVar.CL = gVar;
            tVar.CM = gVar2;
            tVar.CG = z;
            tVar.CH = z8;
            tVar.CK = (byte) 1;
            if (klVar.invoke(tVar) != bVar) {
            }
            return bVar;
        }
        z8 = tVar.CH;
        if (b == 1) {
            z = tVar.CG;
            gVar2 = (p69.g) tVar.CM;
            gVar = (p69.g) tVar.CL;
        } else {
            if (b != 2) {
                return "has_artifacts";
            }
            z = tVar.CG;
            gVar2 = (p69.g) tVar.CM;
        }
        tVar.CL = null;
        tVar.CM = null;
        tVar.CG = z;
        tVar.CH = z8;
        tVar.CK = (byte) 3;
        if (gVar2.invoke(tVar) != bVar) {
            return bVar;
        }
        return "has_artifacts";
        tVar.CL = null;
        tVar.CM = gVar2;
        tVar.CG = z;
        tVar.CH = z8;
        tVar.CK = (byte) 2;
        if (gVar.invoke(tVar) != bVar) {
            tVar.CL = null;
            tVar.CM = null;
            tVar.CG = z;
            tVar.CH = z8;
            tVar.CK = (byte) 3;
            if (gVar2.invoke(tVar) != bVar) {
                return "has_artifacts";
            }
        }
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0136  */
    public static final void J(ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact, d77.h hVar, l08.j jVar, p69.j jVar2, p69.b bVar, bg6 bg6Var, l08.j jVar3, m3.cf cfVar, boolean z) {
        e64.w wVar = bg6Var.D;
        p92.b2 b2Var = bg6Var.F;
        boolean z8 = false;
        if (!p70.q.H(l01.b.K(jVar), viewArtifact) && !p70.q.H(cfVar.B, Boolean.TRUE)) {
            z8 = true;
        }
        if (z8 && p70.q.H(l01.b.K(jVar), ChatScreenArtifactSheetDestination.Closed.INSTANCE)) {
            return;
        }
        boolean zB = hVar.PN().B();
        int iOrdinal = ((bw2) jVar2.invoke(viewArtifact, Boolean.valueOf(zB))).ordinal();
        if (iOrdinal == 0) {
            d77.m mVarPF = hVar.PF();
            ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination = viewArtifact.C;
            pk pkVarPJ = hVar.PJ();
            if (pkVarPJ == null) {
                pkVarPJ = viewArtifact.D;
            }
            boolean zBooleanValue = ((Boolean) bVar.invoke()).booleanValue();
            boolean zPS = hVar.PS();
            boolean zPR = hVar.PR();
            boolean z10 = mVarPF instanceof d77.m.b;
            d77.m.b bVar2 = z10 ? (d77.m.b) mVarPF : null;
            d77.dw dwVarH = bVar2 != null ? bVar2.H() : null;
            if (dwVarH == null || dwVarH.ordinal() != 1) {
                if (z10) {
                    d77.m.b bVar3 = (d77.m.b) mVarPF;
                    if (wVar.K9.R.get(bVar3.F()) instanceof d77.dc) {
                        if (pkVarPJ == null) {
                            int iW = d79.c6.W(bVar3.F());
                            if (iW == -1) {
                                o80.k.X();
                                return;
                            }
                            pkVarPJ = iW != 0 ? pk.ASSISTANT_MESSAGE_FILE : pk.WIGGLE_PRESENT_FILES;
                        }
                        if (!z8) {
                            if (zPS) {
                                d73.h hVarF = bVar3.F();
                                boolean z11 = false;
                                if (!zPR && hr.B(bVar3.F().getFileName())) {
                                    z11 = true;
                                }
                                Object obj = wVar.K9.R.get(hVarF);
                                d77.dc dcVar = obj instanceof d77.dc ? (d77.dc) obj : null;
                                int i = R.string._0_resource_name_obfuscated_res_0x7f141180;
                                if (dcVar != null && dcVar.B38()) {
                                    i = R.string._0_resource_name_obfuscated_res_0x7f141189;
                                }
                                d50.b7 b7Var = new d50.b7(wVar, hVarF, pkVarPJ, z11, i, (byte) 1);
                                e64.j jVar4 = new e64.j(wVar, hVarF, pkVarPJ, z11, b7Var, i);
                                fw fwVarM = wVar.M();
                                e64.z zVar = fwVarM instanceof e64.z ? (e64.z) fwVarM : null;
                                if (((kq) wVar.KG).BH != null || zVar == null) {
                                    jVar4.invoke();
                                } else {
                                    p90.b9.BF(wVar.CG, null, 0, new e54.cr(zVar, jVar4, b7Var, (byte) 10), 3);
                                }
                            } else {
                                b2Var.G(wVar.C(mVarPF));
                            }
                        }
                    } else {
                        b2Var.G(wVar.C(mVarPF));
                    }
                } else {
                    b2Var.G(wVar.C(mVarPF));
                }
            } else if (zB) {
                b2Var.G(wVar.C(mVarPF));
            } else if (!z8 && zBooleanValue && chatScreenModalBottomSheetDestination != null) {
                jVar3.H(new d98.cr((byte) 3), new d51.q(chatScreenModalBottomSheetDestination, (byte) 1));
            }
        } else if (iOrdinal == 2) {
            b2Var.G(wVar.C(hVar.PF()));
        }
        jVar.H(new d81.q((byte) 22), new b7.h(viewArtifact, z, (byte) 12));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    public static final p69.g K(bg6 bg6Var, d77.m.b bVar, d77.h hVar, h9.bf bfVar) {
        p69.g gVar;
        boolean zM = bfVar.M(((Boolean) bg6Var.M.invoke()).booleanValue()) | bfVar.L(bg6Var) | bfVar.L(bVar != null ? bVar.F() : null);
        Object objBV = bfVar.BV();
        byte b = 1;
        if (zM || objBV == h9.l.B) {
            d73.h hVarF = bVar != null ? bVar.F() : null;
            if (hVarF != null) {
                objBV = bg6Var.D.B6(hVarF) ? new e00.c5(bg6Var, b) : null;
            }
            bfVar.CQ(objBV);
        }
        p69.g gVar2 = (p69.g) objBV;
        p69.g gVar3 = (p69.g) g51.r.C(bfVar, bfVar.L(hVar) | bfVar.L(bg6Var) | bfVar.L(bVar), new e0.cv(hVar, bg6Var, bVar, (byte) 8));
        d77.dw dwVarH = bVar != null ? bVar.H() : null;
        if (dwVarH != null && dwVarH.ordinal() == 1) {
            bfVar.CD(-746829311);
            bfVar.Z(false);
            return gVar3;
        }
        bfVar.CD(-1676796426);
        if (gVar2 == null) {
            bfVar.CD(-1676796427);
            bfVar.Z(false);
            gVar = null;
        } else {
            bfVar.CD(-1676796426);
            gVar = (p69.g) g51.r.C(bfVar, bfVar.L(hVar) | bfVar.L(bg6Var) | bfVar.L(gVar2), new e0.cv(hVar, bg6Var, gVar2, (byte) 9));
            bfVar.Z(false);
        }
        bfVar.Z(false);
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x0197  */
    public static final d77.h L(ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact, bg6 bg6Var, boolean z, boolean z8, p69.j jVar, p69.g gVar, c68.b1 b1Var, l08.j jVar2, p69.b bVar, p69.g gVar2, boolean z10, h9.bf bfVar, int i, int i24) {
        d73.h hVarF;
        boolean z11;
        boolean z12;
        d77.d2 d2VarPH;
        e64.w wVar = bg6Var.D;
        if ((i24 & 1024) != 0) {
            z10 = false;
        }
        int i39 = i & 14;
        int i100 = i & 112;
        d77.h hVarB = d77.k.B(viewArtifact.B, (String) bg6Var.B.CM, wVar, bg6Var.J, viewArtifact.G, bfVar, 0);
        final d77.c0 c0VarPN = hVarB.PN();
        gj.B(new p70.x(c0VarPN) { // from class: com.anthropic.claude.chat.bottomsheet.t
            @Override // p77.f
            public final Object get() {
                return Boolean.valueOf(((d77.c0) this.receiver).C());
            }
        }, bfVar, 0);
        d77.m mVarPF = hVarB.PF();
        h9.c6 c6VarK = bb9.K((l01.bd) bfVar.Q(l01.bf.B));
        if (((Boolean) c6VarK.getValue()).booleanValue() || !wVar.R(mVarPF)) {
            bfVar.CD(-634490606);
        } else {
            bfVar.CD(-1128847491);
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(c6VarK), new ds6(c6VarK, (byte) 8)), bfVar);
        }
        bfVar.Z(false);
        boolean zL = bfVar.L(mVarPF);
        int i101 = i100 ^ 48;
        boolean z13 = true;
        if ((i101 <= 32 || !bfVar.L(bg6Var)) && (i & 48) != 32) {
            z13 = false;
        }
        h9.j.L(bfVar, mVarPF, (p69.j) g51.r.C(bfVar, z13 | zL, new v(mVarPF, bg6Var)));
        boolean z14 = mVarPF instanceof d77.m.b;
        d77.m.b bVar2 = z14 ? (d77.m.b) mVarPF : null;
        if (bVar2 == null || (hVarF = bVar2.F()) == null || !z) {
            hVarF = null;
        }
        bh.D(bg6Var, hVarF, bfVar, i100);
        int i102 = i39 ^ 6;
        boolean z15 = true;
        if ((i102 <= 4 || !bfVar.N(viewArtifact)) && (i & 6) != 4) {
            z15 = false;
        }
        if (i101 <= 32 || !bfVar.L(bg6Var)) {
            z11 = (i & 48) == 32;
        }
        boolean z16 = z11 | z15;
        Object objBV = bfVar.BV();
        if (z16 || objBV == h9.l.B) {
            objBV = new b1(viewArtifact, bg6Var);
            bfVar.CQ(objBV);
        }
        b09.t tVarBQ = nv.BQ((p69.b) objBV, bfVar);
        h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
        h9.c6 c6VarBS2 = h9.j.BS(gVar2, bfVar);
        Object[] objArr = {viewArtifact.B, Boolean.valueOf(z), Boolean.valueOf(z8), Boolean.valueOf(z10), hVarB, tVarBQ};
        boolean z17 = true;
        if ((i102 <= 4 || !bfVar.N(viewArtifact)) && (i & 6) != 4) {
            z17 = false;
        }
        boolean z18 = true;
        if ((i101 <= 32 || !bfVar.L(bg6Var)) && (i & 48) != 32) {
            z18 = false;
        }
        boolean zL2 = bfVar.L(c6VarBS) | bfVar.L(hVarB) | z18 | z17;
        boolean z19 = true;
        if ((((29360128 & i) ^ 12582912) <= 8388608 || !bfVar.N(jVar2)) && (i & 12582912) != 8388608) {
            z19 = false;
        }
        boolean zL3 = zL2 | z19 | bfVar.L(c6VarBS2);
        boolean z20 = true;
        if ((((i & 7168) ^ 3072) <= 2048 || !bfVar.M(z8)) && (i & 3072) != 2048) {
            z20 = false;
        }
        boolean zN = bfVar.N(tVarBQ) | bfVar.M(z10) | z20 | zL3;
        int i103 = (i & 896) ^ 384;
        if (i103 <= 256 || !bfVar.M(z)) {
            z12 = (i & 384) == 256;
        }
        h9.j.Q(objArr, (p69.j) g51.r.C(bfVar, z12 | zN, new x(viewArtifact, z8, z10, bg6Var, tVarBQ, z, hVarB, c6VarBS, jVar2, c6VarBS2)), bfVar);
        h9.j.L(bfVar, hVarB, (p69.j) g51.r.C(bfVar, ((i102 > 4 && bfVar.N(viewArtifact)) || (i & 6) == 4) | bfVar.L(hVarB) | ((((57344 & i) ^ 24576) > 16384 && bfVar.L(jVar)) || (i & 24576) == 16384), new b0(hVarB, jVar, viewArtifact)));
        if ((z || z8) && hVarB.PL() > 0 && ((Boolean) wVar.K0.invoke()).booleanValue() && !wVar.S(mVarPF)) {
            bfVar.CD(-631015258);
            boolean zL4 = bfVar.L(hVarB);
            boolean z21 = true;
            if ((i103 <= 256 || !bfVar.M(z)) && (i & 384) != 256) {
                z21 = false;
            }
            h9.j.R((p69.b) g51.r.C(bfVar, z21 | zL4, new b72.g(hVarB, z, (byte) 18)), bfVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(-630942222);
            bfVar.Z(false);
        }
        if (z && (viewArtifact.B instanceof d77.m.c)) {
            bfVar.CD(-630847238);
            boolean z22 = true;
            if ((((458752 & i) ^ 196608) <= 131072 || !bfVar.L(gVar)) && (196608 & i) != 131072) {
                z22 = false;
            }
            h9.j.J(hVarB, (p69.g) g51.r.C(bfVar, bfVar.L(hVarB) | z22, new zr(gVar, hVarB, (byte) 26)), bfVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(-630670414);
            bfVar.Z(false);
        }
        boolean z23 = true;
        if ((((3670016 & i) ^ 1572864) <= 1048576 || !bfVar.N(b1Var)) && (i & 1572864) != 1048576) {
            z23 = false;
        }
        G((p69.b) g51.r.C(bfVar, z23, new l5(b1Var, (byte) 5)), bfVar, 6);
        d77.m.b bVar3 = z14 ? (d77.m.b) mVarPF : null;
        if (bVar3 == null || (d2VarPH = bVar3.D()) == null) {
            d2VarPH = hVarB.PH();
        }
        if (d2VarPH == null) {
            bfVar.CD(-630200765);
            bfVar.Z(false);
            return hVarB;
        }
        bfVar.CD(-630200764);
        h35.b7.S(bg6Var.F(false, null), d2VarPH.B38(), d2VarPH.B39(), null, bfVar, 0);
        bfVar.Z(false);
        return hVarB;
    }
}
