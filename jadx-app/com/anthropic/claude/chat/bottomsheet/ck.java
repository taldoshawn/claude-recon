package com.anthropic.claude.chat.bottomsheet;

import com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination;
import d2.fn;
import d38.gf;
import d54.ss;
import d71.mj;
import d71.p7;
import d71.p8;
import d71.rk;
import d72.nw;
import d98.bf4;
import d98.bm0;
import d98.bs7;
import d98.bw3;
import d98.bw4;
import d98.bx6;
import d98.bx7;
import d98.c40;
import d98.cj1;
import d98.dq8;
import d98.fq;
import d98.x7;
import d98.zk;
import e00.fm;
import e00.ft;
import e00.fv;
import e00.fw;
import e00.g2;
import e00.g6;
import e00.gd;
import e00.gg;
import e00.gh;
import e00.gj;
import e00.h1;
import e00.h2;
import e00.k7;
import e00.l8;
import e00.ld;
import e00.lf;
import e00.lg;
import e00.m4;
import e89.sb;
import e89.v4;
import e89.v5;
import e89.v6;
import e89.vn;
import f16.db4;
import f44.lk;
import f44.ll;
import f44.lv;
import f88.jz;
import h0.jh;
import h14.fx;
import h14.fz;
import h14.g1;
import h14.gz;
import h14.h3;
import h14.h8;
import h14.h9;
import h14.j7;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ck {
    public static final d99.c B = new d99.c((byte) 28);

    /* JADX WARN: Code duplicated, block: B:118:0x019e  */
    /* JADX WARN: Code duplicated, block: B:187:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:192:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:234:0x0409  */
    /* JADX WARN: Code duplicated, block: B:250:0x044e  */
    /* JADX WARN: Code duplicated, block: B:322:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:373:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:404:0x085b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v36, types: [p69.j] */
    /* JADX WARN: Type inference failed for: r85v0, types: [java.lang.Object, p69.j] */
    /* JADX WARN: Type inference failed for: r85v1, types: [p69.j] */
    /* JADX WARN: Type inference failed for: r85v2 */
    /* JADX WARN: Type inference failed for: r85v3, types: [i9.d] */
    /* JADX WARN: Type inference failed for: r85v4, types: [i9.d] */
    /* JADX WARN: Type inference failed for: r85v5 */
    /* JADX WARN: Type inference failed for: r85v6 */
    /* JADX WARN: Type inference failed for: r85v7 */
    /* JADX WARN: Type inference failed for: r85v8 */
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
    public static final void B(List list, p69.b bVar, gj gjVar, String str, p69.j jVar, e65.c6 c6Var, boolean z, p69.g gVar, p69.g gVar2, p69.g gVar3, p69.b bVar2, p69.b bVar3, p69.g gVar4, p69.b bVar4, p25.bd bdVar, p23.b8 b8Var, boolean z8, p69.j jVar2, p69.b bVar5, l8 l8Var, lf lfVar, fc fcVar, h9.m mVar, int i, int i24, int i39, int i100) {
        int i101;
        int i102;
        boolean z10;
        ?? r85;
        boolean z11;
        boolean z12;
        gg ggVar;
        boolean z13;
        boolean z14;
        p83.g gVar5;
        boolean z15;
        h14.f7 f7VarG;
        p69.g gVar6;
        p69.g gVar7;
        boolean z16;
        String strD;
        h14.c9 c9VarG;
        j7 j7VarB;
        boolean z17;
        boolean z18;
        l08.j jVar3;
        l51.b bVar6;
        boolean z19;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-818395842);
        int iH3 = g51.d.H3(bfVar, gVar3, i, i100, g51.d.H0(bfVar, gVar2, i, i100, g51.d.GW(bfVar, gVar, i, i100, g51.d.DN(bfVar, z, i, i100, g51.d.D5(bfVar, c6Var, i, i100, g51.d.GJ(bfVar, jVar, i, g51.d.BT(bfVar, str, i, g51.d.HB(bfVar, gjVar, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, list, i, i))))))))));
        int i103 = i100 & 1024;
        if (i103 != 0) {
            i101 = i24 | 6;
        } else {
            i101 = i24;
            if ((i24 & 6) == 0) {
                i101 = i24 | (bfVar.N(bVar2) ? 4 : 2);
            }
        }
        int i104 = i100 & 2048;
        if (i104 != 0) {
            i101 |= 48;
        } else if ((i24 & 48) == 0) {
            i101 |= bfVar.N(bVar3) ? 32 : 16;
        }
        int i105 = i100 & 4096;
        if (i105 != 0) {
            i101 |= 384;
        } else if ((i24 & 384) == 0) {
            i101 |= bfVar.N(gVar4) ? 256 : 128;
        }
        int i106 = i100 & 8192;
        if (i106 != 0) {
            i101 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i101 |= bfVar.N(bVar4) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            int i107 = 8192;
            if ((i100 & 16384) == 0) {
                if ((32768 & i24) == 0 ? bfVar.L(bdVar) : bfVar.N(bdVar)) {
                    i107 = 16384;
                }
            }
            i101 |= i107;
        }
        if ((196608 & i24) == 0) {
            i101 |= bfVar.J(b8Var.ordinal()) ? 131072 : 65536;
        }
        int i108 = 65536 & i100;
        if (i108 != 0) {
            i101 |= 1572864;
        } else if ((i24 & 1572864) == 0) {
            i101 |= bfVar.M(z8) ? 1048576 : 524288;
        }
        int i109 = 131072 & i100;
        if (i109 != 0) {
            i101 |= 12582912;
        } else if ((i24 & 12582912) == 0) {
            i101 |= bfVar.N(jVar2) ? 8388608 : 4194304;
        }
        int i110 = 262144 & i100;
        if (i110 != 0) {
            i101 |= 100663296;
        } else if ((i24 & 100663296) == 0) {
            i101 |= bfVar.N(bVar5) ? 67108864 : 33554432;
        }
        int i111 = 524288 & i100;
        int i112 = 805306368;
        if (i111 != 0) {
            i101 |= i112;
        } else if ((i24 & 805306368) == 0) {
            i112 = 268435456;
            if ((i24 & 1073741824) == 0 ? bfVar.L(l8Var) : bfVar.N(l8Var)) {
                i112 = 536870912;
            }
            i101 |= i112;
        }
        int i113 = 1048576 & i100;
        if (i113 != 0) {
            i102 = i39 | 6;
        } else {
            i102 = i39;
            if ((i39 & 6) == 0) {
                i102 = i39 | (bfVar.L(lfVar) ? 4 : 2);
            }
        }
        int i114 = i100 & 2097152;
        if (i114 != 0) {
            i102 |= 48;
        } else if ((i39 & 48) == 0) {
            i102 |= bfVar.L(fcVar) ? 32 : 16;
        }
        if ((iH3 & 306783379) == 306783378 && (i101 & 306783379) == 306783378) {
            z10 = (i102 & 19) != 18;
        }
        if (bfVar.C1(z10, iH3 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i100 & 32) != 0) {
                    c6Var = null;
                }
                if ((i100 & 64) != 0) {
                    z = false;
                }
                if ((i100 & 512) != 0) {
                    gVar3 = (p69.g) g51.r.C(bfVar, false, new d99.c((byte) 25));
                }
                if (i103 != 0) {
                    bVar2 = (p69.b) g51.r.C(bfVar, false, new cj1((byte) 28));
                }
                if (i104 != 0) {
                    bVar3 = (p69.b) g51.r.C(bfVar, false, new cj1((byte) 29));
                }
                if (i105 != 0) {
                    gVar4 = (p69.g) g51.r.C(bfVar, false, new d99.c((byte) 26));
                }
                if (i106 != 0) {
                    bVar4 = (p69.b) g51.r.C(bfVar, false, new fw((byte) 0));
                }
                if ((i100 & 16384) != 0) {
                    bdVar = (p25.bd) bfVar.Q(p25.bf.C);
                    i101 &= -57345;
                }
                if (i108 != 0) {
                    z8 = false;
                }
                if (i109 != 0 && (jVar2 = h2.B) == 0) {
                    jVar2 = new i9.d(2104166952, new h1((byte) 3), false);
                    h2.B = jVar2;
                }
                if (i110 != 0) {
                    bVar5 = null;
                }
                if (i111 != 0) {
                    l8Var = null;
                }
                if (i113 != 0) {
                    lfVar = null;
                }
                if (i114 != 0) {
                    fcVar = null;
                }
            } else {
                bfVar.C4();
                if ((i100 & 16384) != 0) {
                    i101 &= -57345;
                }
            }
            bfVar.B0();
            fc fcVar2 = fcVar;
            boolean z20 = (fcVar != null ? fcVar2.B : null) == null;
            ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination = fcVar != null ? fcVar2.B : null;
            ChatScreenModalBottomSheetDestination.SessionDetails sessionDetails = ChatScreenModalBottomSheetDestination.SessionDetails.INSTANCE;
            boolean zH = p70.q.H(chatScreenModalBottomSheetDestination, sessionDetails);
            Object objBV = bfVar.BV();
            Object obj = h9.l.B;
            if (objBV == obj) {
                objBV = h0.ct.B0(bfVar);
            }
            m3.cf cfVar = (m3.cf) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == obj) {
                objBV2 = h0.ct.B0(bfVar);
            }
            m3.cf cfVar2 = (m3.cf) objBV2;
            p69.b bVar7 = (p69.b) bfVar.Q(h8.B);
            CollapsedToolsSheetDestination.Dismissed dismissed = CollapsedToolsSheetDestination.Dismissed.INSTANCE;
            h9 h9Var = zH ? g1.G : h9.CF;
            int i115 = iH3 & 896;
            if (i115 != 256) {
                z11 = false;
                if ((iH3 & 512) != 0 && bfVar.N(gjVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            p69.g gVar8 = (p69.g) g51.r.C(bfVar, bfVar.N(cfVar2) | z11, new e00.fg(gjVar, cfVar2, (byte) 1));
            if (!z20) {
                z12 = p70.q.H(fcVar2.B, sessionDetails);
            }
            d65.b1 b1Var = new d65.b1((Object) cfVar, (Object) cfVar2, (Object) fcVar2, (Object) l8Var, (Object) bVar7, (byte) 8);
            fm fmVar = new fm(bVar, lfVar, (byte) 1);
            gz gzVar = gz.CG;
            String strL = l01.b.L(p70.b8.B(CollapsedToolsSheetDestination.class));
            Object objBV3 = bfVar.BV();
            if (objBV3 == obj) {
                objBV3 = e00.bk.CL;
                bfVar.CQ(objBV3);
            }
            p69.b bVar8 = (p69.b) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == obj) {
                objBV4 = e00.bk.CM;
                bfVar.CQ(objBV4);
            }
            p69.b bVar9 = (p69.b) objBV4;
            Object objBV5 = bfVar.BV();
            if (objBV5 == obj) {
                objBV5 = new bf4(dismissed, (byte) 5);
                bfVar.CQ(objBV5);
            }
            l08.j jVarBK = k28.b.BK(strL, true, bVar9, null, dismissed, (p69.b) objBV5, bfVar);
            b1Var.invoke(jVarBK, bfVar, 8);
            h14.b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV6 = bfVar.BV();
            if (zN || objBV6 == obj) {
                objBV6 = new d99.bc_(b4VarBM, jVarBK, dismissed, (byte) 3);
                bfVar.CQ(objBV6);
            }
            p69.b bVar10 = (p69.b) objBV6;
            Object objM = e8.l.M(-685644005, false, bfVar);
            if (objM == obj) {
                objM = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar3 = (h9.cf) objM;
            Object objBV7 = bfVar.BV();
            if (objBV7 == obj) {
                objBV7 = h9.j.BH(null);
                bfVar.CQ(objBV7);
            }
            h9.c6 c6Var2 = (h9.c6) objBV7;
            boolean zL = bfVar.L(bVar10) | bfVar.L(null);
            Object objBV8 = bfVar.BV();
            if (zL || objBV8 == obj) {
                objBV8 = new d37.b8(bVar10, (byte) 5);
                bfVar.CQ(objBV8);
            }
            byte b = 0;
            g04.b.J(c6Var2, strL, jVarBK, cfVar3, h9Var, null, gzVar, gVar8, z12, bVar8, null, b4VarBM, (p69.b) objBV8, new gf(bVar10, fmVar, (byte) 18), bfVar, 3590, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV9 = bfVar.BV();
            if (zL2 || objBV9 == obj) {
                objBV9 = new h3(jVarBK, c6Var2, cfVar3, b4VarBM, bVar10);
                bfVar.CQ(objBV9);
            }
            h3 h3Var = (h3) objBV9;
            ld ldVar = (ld) cfVar2.B;
            if (gjVar instanceof gg) {
                bfVar.CD(1703088031);
                int i116 = ldVar != null ? ldVar.JZ : 0;
                Boolean boolValueOf = ldVar != null ? Boolean.valueOf(ldVar.JX.isEmpty()) : null;
                if (i115 != 256) {
                    z19 = false;
                    if ((iH3 & 512) != 0 && bfVar.L(gjVar)) {
                        z19 = true;
                    }
                } else {
                    z19 = true;
                }
                boolean zJ = bfVar.J(i116 != 0 ? fn.X(i116) : -1) | z19 | bfVar.L(boolValueOf);
                Object objBV10 = bfVar.BV();
                if (zJ || objBV10 == obj) {
                    objBV10 = J((gg) gjVar, ldVar);
                    bfVar.CQ(objBV10);
                }
                ggVar = (gg) objBV10;
                bfVar.Z(false);
            } else {
                if (!gjVar.equals(gh.CH)) {
                    throw d37.b5.W(-499252563, false, bfVar);
                }
                bfVar.CD(1703228863);
                bfVar.Z(false);
                ggVar = null;
            }
            if (ggVar != null) {
                z13 = ggVar.K4;
            }
            p69.j jVar4 = ggVar != null ? ggVar.KF : null;
            if (jVar4 == null) {
                bfVar.CD(1703391924);
                jVar4 = (p69.j) g51.r.C(bfVar, false, new d81.q((byte) 23));
            } else {
                bfVar.CD(-499242256);
            }
            bfVar.Z(false);
            p69.g gVar9 = ggVar != null ? ggVar.KG : null;
            if (gVar9 == null) {
                bfVar.CD(1703469052);
                gVar9 = (p69.g) g51.r.C(bfVar, false, new d99.c((byte) 27));
            } else {
                bfVar.CD(-499239644);
            }
            bfVar.Z(false);
            p69.g gVar10 = ggVar != null ? ggVar.KH : null;
            if (gVar10 == null) {
                bfVar.CD(1703538492);
                gVar10 = (p69.g) g51.r.C(bfVar, false, new d99.c((byte) 27));
            } else {
                bfVar.CD(-499237404);
            }
            bfVar.Z(false);
            boolean z21 = (ggVar != null ? ggVar.KJ : null) != null;
            boolean z22 = (ggVar != null ? ggVar.KR : null) != null;
            p69.j jVar5 = (p69.j) g51.r.C(bfVar, g51.r.D(iH3, 16384), new mj(jVar, (byte) 4));
            lf lfVar2 = lfVar;
            if (l8Var == null) {
                bfVar.CD(-499220654);
                if (z8) {
                    bfVar.CD(-499219415);
                    if (z8) {
                        if (lfVar == null || !lfVar2.B.J()) {
                            if (fcVar != null && (jVar3 = fcVar.G) != null && (bVar6 = (l51.b) jVar3.CG.getValue()) != null) {
                                j06.j jVar6 = bVar6.D;
                                if (!jVar6.isEmpty()) {
                                    p52.d dVar = new p52.d(jVar6, (byte) 0);
                                    while (true) {
                                        if (dVar.hasNext()) {
                                            if (((l39.b) dVar.next()).B instanceof CollapsedToolsSheetDestination.HostPage) {
                                            }
                                        }
                                    }
                                }
                            }
                            z18 = false;
                        }
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z17 = !k67.bc_.BD(z18, bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1704068556);
                    bfVar.Z(false);
                    z17 = false;
                }
                G(h3Var, z17, bfVar, 0);
            } else {
                bfVar.CD(1704171140);
            }
            bfVar.Z(false);
            if (lfVar == null) {
                bfVar.CD(1704191289);
                bfVar.Z(false);
            } else {
                bfVar.CD(1704191290);
                lfVar2.B.B(h3Var, CollapsedToolsSheetDestination.Viewer.INSTANCE, lfVar2.C, bVar, bfVar, ((iH3 << 6) & 7168) | 48);
                bfVar.Z(false);
            }
            l8 l8Var2 = l8Var;
            if ((1879048192 & i101) != 536870912) {
                z14 = false;
                if ((i101 & 1073741824) != 0 && bfVar.L(l8Var2)) {
                    z14 = true;
                }
            } else {
                z14 = true;
            }
            boolean zL3 = z14 | bfVar.L(h3Var);
            Object objBV11 = bfVar.BV();
            if (zL3 || objBV11 == obj) {
                objBV11 = l8Var != null ? l8Var2.B : new e00.g1(h3Var, (byte) 0);
                bfVar.CQ(objBV11);
            }
            p69.b bVar11 = (p69.b) objBV11;
            p69.j jVar7 = (p69.j) g51.r.C(bfVar, bfVar.N(ggVar) | bfVar.L(jVar4), new e00.cc(ggVar, jVar4, (byte) 4));
            lg lgVar = ggVar != null ? ggVar.KD : null;
            if (lgVar == null) {
                bfVar.CD(1705027266);
                bfVar.Z(false);
                gVar5 = null;
            } else {
                bfVar.CD(1705027267);
                boolean zL4 = bfVar.L(lgVar);
                Object objBV12 = bfVar.BV();
                if (zL4 || objBV12 == obj) {
                    objBV12 = h9.dl.C(new g6(lgVar, (byte) 0));
                    bfVar.CQ(objBV12);
                }
                gVar5 = (p83.g) ((h9.dq) objBV12).getValue();
                bfVar.Z(false);
            }
            if (gVar5 == null) {
                gVar5 = p88.c.CJ;
            }
            p69.j jVar8 = (p69.j) g51.r.C(bfVar, bfVar.L(jVar7), new mj(jVar7, (byte) 5));
            p69.g gVar11 = (p69.g) g51.r.C(bfVar, bfVar.M(z21) | bfVar.M(z22) | bfVar.L(gVar5) | bfVar.L(jVar8), new p7(z21, z22, gVar5, jVar8, (byte) 1));
            int i117 = i102;
            if (fcVar != null) {
                bfVar.CD(1706721169);
                h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(i117, 32) | bfVar.N(cfVar) | bfVar.L(jVar8) | bfVar.L(jVar4), new gd(fcVar, cfVar, jVar8, jVar4, b)), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1706893188);
                bfVar.Z(false);
            }
            int i118 = iH3 & 14;
            boolean zL5 = (i118 == 4 || ((iH3 & 8) != 0 && bfVar.L(list))) | bfVar.L(ldVar != null ? ldVar.JX : null);
            Object objBV13 = bfVar.BV();
            if (zL5 || objBV13 == obj) {
                Iterable iterable = ldVar != null ? ldVar.JX : null;
                if (iterable == null) {
                    iterable = p52.b9.CF;
                }
                objBV13 = p52.b2.CZ(list, iterable);
                bfVar.CQ(objBV13);
            }
            List list2 = (List) objBV13;
            boolean zN2 = bfVar.N(h3Var) | g51.r.D(i117, 32);
            if (i118 != 4) {
                z15 = false;
                if ((iH3 & 8) != 0 && bfVar.N(list)) {
                    z15 = true;
                }
            } else {
                z15 = true;
            }
            l01.b.D((p69.g) g51.r.C(bfVar, zN2 | z15 | bfVar.N(ggVar) | g51.r.D(iH3, 131072) | bfVar.L(gVar11) | g51.r.D(iH3, 1048576) | bfVar.L(jVar8) | bfVar.L(jVar4), new cg(h3Var, fcVar, list, ggVar, c6Var, gVar11, z, jVar8, jVar4)), bfVar, 0);
            if (p70.q.H(h3Var.M(), CollapsedToolsSheetDestination.Summary.INSTANCE)) {
                bfVar.CD(-499079698);
                h0.ct.B1((i101 >> 21) & 14, jVar2, bfVar, false);
            } else {
                bfVar.CD(1708413924);
                bfVar.Z(false);
            }
            g35.j jVarB = g35.k.B(bfVar);
            if (z20) {
                bfVar.CD(-499076464);
                g1 g1Var = g1.B;
                f7VarG = g1.G(j93.b4.B(bfVar).B.BK(), 0L, 0L, bfVar, 24576, 14);
                bfVar.Z(false);
            } else {
                bfVar.CD(-499075258);
                g1 g1Var2 = g1.B;
                f7VarG = g1.G(0L, 0L, 0L, bfVar, 24576, 15);
                bfVar.Z(false);
            }
            bx6 bx6Var = (bx6) bfVar.Q(bx7.B);
            if (ggVar == null) {
                bfVar.CD(1708978495);
                bfVar.Z(false);
                gVar6 = null;
            } else {
                bfVar.CD(1709043472);
                boolean zL6 = bfVar.L(h3Var) | bfVar.L(bVar11) | g51.r.D(i117, 4) | bfVar.L(ggVar) | bfVar.M(z21) | bfVar.M(z22) | bfVar.L(gVar5) | bfVar.L(bx6Var);
                Object objBV14 = bfVar.BV();
                if (zL6 || objBV14 == obj) {
                    objBV14 = new e00.gf(z21, z22, gVar5, gVar11, bx6Var, lfVar, bVar11, ggVar, h3Var);
                    bfVar.CQ(objBV14);
                }
                gVar6 = (p69.g) objBV14;
                bfVar.Z(false);
            }
            bw3 bw3Var = (bw3) bfVar.Q(bw4.B);
            if (ggVar == null) {
                bfVar.CD(-498990137);
                bfVar.Z(false);
                gVar7 = B;
            } else {
                bfVar.CD(1711199832);
                boolean zL7 = bfVar.L(bw3Var);
                Object objBV15 = bfVar.BV();
                if (zL7 || objBV15 == obj) {
                    objBV15 = new dq8(bw3Var, (byte) 9);
                    bfVar.CQ(objBV15);
                }
                gVar7 = (p69.g) objBV15;
                bfVar.Z(false);
            }
            if (i118 != 4) {
                z16 = false;
                if ((iH3 & 8) != 0 && bfVar.L(list)) {
                    z16 = true;
                }
            } else {
                z16 = true;
            }
            boolean zL8 = bfVar.L(jVarB) | z16;
            Object objBV16 = bfVar.BV();
            Object obj2 = objBV16;
            if (zL8 || objBV16 == obj) {
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    List<Object> list3 = (List) it.next();
                    ArrayList arrayList2 = new ArrayList(p52.b3.B5(list3, 10));
                    for (Object objB : list3) {
                        if (objB instanceof e55.b6) {
                            e55.b6 b6Var = (e55.b6) objB;
                            e65.ch chVar = b6Var.CF;
                            e65.bm bmVar = chVar instanceof e65.bm ? (e65.bm) chVar : null;
                            if (bmVar != null && (strD = b6Var.CJ) != null) {
                                String str2 = bmVar.CK;
                                if (str2 != null) {
                                    strD = ((g35.b) jVarB).D(R.string._0_resource_name_obfuscated_res_0x7f140f7a, str2, strD);
                                }
                                objB = e55.b6.B(b6Var, e65.bm.B(bmVar, null, null, strD, null, null, null, null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, false, 1073741807), null, null, null, 14);
                            }
                        }
                        arrayList2.add(objB);
                    }
                    arrayList.add(arrayList2);
                }
                bfVar.CQ(arrayList);
                obj2 = arrayList;
            }
            ft ftVar = new ft(ldVar, lfVar, h3Var, fcVar, ggVar, str, jVar4, list2, zH, jVar7, gVar9, gVar10, jVarB, gVar3, z13, l8Var, (List) obj2, gVar6, z21, gVar5, gVar7, gVar4, bVar3, f7VarG, z22, gVar, gVar2, bVar4, jVar5, b8Var, bdVar, bVar2, jVar);
            if (l8Var == null) {
                bfVar.CD(1755351241);
                if (p70.q.H(h3Var.G(), CollapsedToolsSheetDestination.Viewer.INSTANCE)) {
                    bfVar.CD(-497559514);
                    g1 g1Var3 = g1.B;
                    f7VarG = g1.G(0L, 0L, 0L, bfVar, 24576, 15);
                } else {
                    bfVar.CD(-497559063);
                }
                bfVar.Z(false);
                jh jhVarJ = null;
                if (lfVar != null && (c9VarG = lfVar.B.G()) != null && (j7VarB = c9VarG.B()) != null) {
                    jhVarJ = j7VarB.J();
                }
                h14.dq.G(h3Var, null, f7VarG, false, false, 0.0f, bVar5, null, null, jhVarJ, zH, ftVar, bfVar, (i101 >> 6) & 3670016, 0, 442);
                bfVar.Z(false);
                r85 = jVar2;
            } else {
                bfVar.CD(1755754923);
                Object obj3 = cfVar.B;
                if (obj3 == null) {
                    p99.d.Q("Required value was null.");
                    return;
                } else {
                    fb.B((l08.j) obj3, l8Var, bVar, ftVar, bfVar, ((i101 >> 24) & 112) | ((iH3 << 3) & 896));
                    bfVar.Z(false);
                    r85 = jVar2;
                }
            }
        } else {
            bfVar.C4();
            r85 = jVar2;
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fv(list, bVar, gjVar, str, jVar, c6Var, z, gVar, gVar2, gVar3, bVar2, bVar3, gVar4, bVar4, bdVar, b8Var, z8, (p69.j) r85, bVar5, l8Var, lfVar, fcVar, i, i24, i39, i100);
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:147:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:197:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:204:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:223:0x0451  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:252:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:266:0x0501  */
    /* JADX WARN: Code duplicated, block: B:279:0x0563  */
    /* JADX WARN: Code duplicated, block: B:292:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:298:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:460:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:495:0x0ad1  */
    /* JADX WARN: Code duplicated, block: B:518:0x0ba2  */
    /* JADX WARN: Code duplicated, block: B:540:0x0c5a  */
    /* JADX WARN: Code duplicated, block: B:553:0x0cb8  */
    /* JADX WARN: Code duplicated, block: B:65:0x015e  */
    /* JADX WARN: Code duplicated, block: B:73:0x017c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v191 */
    /* JADX WARN: Type inference failed for: r0v192, types: [f41.g8] */
    /* JADX WARN: Type inference failed for: r0v339, types: [d71.h7] */
    /* JADX WARN: Type inference failed for: r0v344, types: [h14.j5] */
    /* JADX WARN: Type inference failed for: r0v36, types: [f44.lk] */
    /* JADX WARN: Type inference failed for: r0v366 */
    /* JADX WARN: Type inference failed for: r0v369 */
    /* JADX WARN: Type inference failed for: r0v76, types: [f44.lk] */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83, types: [e92.kd] */
    /* JADX WARN: Type inference failed for: r0v88, types: [f44.lk] */
    /* JADX WARN: Type inference failed for: r13v4, types: [f34.g] */
    /* JADX WARN: Type inference failed for: r15v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55, types: [p69.m] */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r3v107 */
    /* JADX WARN: Type inference failed for: r3v108, types: [f16.bh6] */
    /* JADX WARN: Type inference failed for: r3v114 */
    /* JADX WARN: Type inference failed for: r3v117 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85, types: [p69.k] */
    /* JADX WARN: Type inference failed for: r6v13, types: [f34.g] */
    /* JADX WARN: Type inference failed for: r6v14, types: [f34.g] */
    /* JADX WARN: Type inference failed for: r6v16, types: [f34.g] */
    /* JADX WARN: Type inference failed for: r75v1, types: [h9.bf, h9.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v16, types: [f44.lk] */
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
    public static final fz C(ld ldVar, lf lfVar, final h3 h3Var, fc fcVar, gg ggVar, String str, p69.j jVar, List list, boolean z, p69.j jVar2, p69.g gVar, p69.g gVar2, g35.j jVar3, p69.g gVar3, boolean z8, l8 l8Var, List list2, p69.g gVar4, boolean z10, p83.g gVar5, p69.g gVar6, p69.g gVar7, p69.b bVar, h14.f7 f7Var, boolean z11, p69.g gVar8, p69.g gVar9, p69.b bVar2, p69.j jVar4, p23.b8 b8Var, p25.bd bdVar, p69.b bVar3, p69.j jVar5, final CollapsedToolsSheetDestination collapsedToolsSheetDestination, h9.m mVar, int i) {
        boolean z12;
        Object obj;
        boolean z13;
        List list3;
        p69.b bVar4;
        h14.d9 d9Var;
        boolean z14;
        boolean z15;
        jz jzVar;
        p83.f fVar;
        p83.f fVar2;
        String strC0;
        boolean z16;
        e55.b7 b7Var;
        Object next;
        boolean z17;
        String strV;
        boolean z18;
        boolean z19;
        boolean z20;
        String str2;
        boolean z21;
        boolean z22;
        g82.s sVar;
        boolean z23;
        i9.d dVarG;
        i9.d dVarG2;
        boolean z24;
        p69.g gVar10;
        boolean z25;
        boolean z26;
        String strV2;
        fz fzVarC;
        fz fxVar;
        fz fzVarF;
        h14.d9 d9VarG;
        h14.d9 d9VarCN;
        ?? r75 = (h9.bf) mVar;
        r75.CD(-1763410348);
        if (ldVar != null && !ldVar.K0 && !(collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.HostPage)) {
            r75.B4();
            return null;
        }
        int i24 = (i & 14) ^ 6;
        boolean z27 = true;
        if ((i24 <= 4 || !r75.L(collapsedToolsSheetDestination)) && (i & 6) != 4) {
            z27 = false;
        }
        Object objBV = r75.BV();
        h9.bs bsVar = h9.l.B;
        Object obj2 = objBV;
        if (z27 || objBV == bsVar) {
            if (z && ggVar != null) {
                z12 = ggVar.L1 != 4;
            }
            Boolean boolValueOf = Boolean.valueOf(z12);
            r75.CQ(boolValueOf);
            obj2 = boolValueOf;
        }
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (p70.q.H(collapsedToolsSheetDestination, CollapsedToolsSheetDestination.Dismissed.INSTANCE)) {
            r75.CD(-2011975447);
            r75.B4();
            d9Var = null;
        } else {
            if (p70.q.H(collapsedToolsSheetDestination, CollapsedToolsSheetDestination.Viewer.INSTANCE)) {
                r75.CD(-2011912733);
                if (lfVar == null) {
                    r75.CD(1874763885);
                    r75.B4();
                    fzVarF = new fx();
                } else {
                    r75.CD(1874765401);
                    fzVarF = lfVar.B.F(h3Var, collapsedToolsSheetDestination, r75, (i << 3) & 112);
                    r75.B4();
                }
                r75.B4();
                r75.B4();
                return fzVarF;
            }
            if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.HostPage) {
                r75.CD(-2011715635);
                if (fcVar == null) {
                    r75.CD(1874770221);
                    r75.B4();
                    fxVar = new fx();
                } else {
                    r75.CD(1874771542);
                    fxVar = (fz) fcVar.D.invoke(fcVar, ((CollapsedToolsSheetDestination.HostPage) collapsedToolsSheetDestination).B, r75, 0);
                    r75.B4();
                }
                r75.B4();
                r75.B4();
                return fxVar;
            }
            if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.ProductPage) {
                r75.CD(-2011520986);
                ?? B2 = fcVar != null ? fcVar.B() : 0;
                if (B2 == 0) {
                    r75.CD(1874778061);
                    r75.B4();
                    fzVarC = new fx();
                } else {
                    r75.CD(1874780132);
                    String str3 = ((CollapsedToolsSheetDestination.ProductPage) collapsedToolsSheetDestination).B;
                    Object objBV2 = r75.BV();
                    Object obj3 = objBV2;
                    if (objBV2 == bsVar) {
                        ch chVar = ch.CF;
                        r75.CQ(chVar);
                        obj3 = chVar;
                    }
                    fzVarC = B2.C(str3, (p69.g) ((p70.m) obj3), h3Var, r75);
                    r75.B4();
                }
                r75.B4();
                r75.B4();
                return fzVarC;
            }
            Object obj4 = null;
            boolean z28 = false;
            jzVar = null;
            jzVar = null;
            jz jzVar2 = null;
            String str4 = null;
            if (p70.q.H(collapsedToolsSheetDestination, CollapsedToolsSheetDestination.Summary.INSTANCE)) {
                r75.CD(-2011137423);
                boolean zBooleanValue2 = ((Boolean) k67.bc_.B7(r75).getValue()).booleanValue();
                if (ggVar != null && !zBooleanValue2) {
                    z25 = ((Boolean) ggVar.K7.invoke()).booleanValue();
                }
                if (str == null) {
                    r75.CD(-2010833531);
                    r75.B4();
                    strV2 = null;
                } else {
                    r75.CD(1874797052);
                    if (ggVar != null) {
                        z26 = ggVar.K2;
                    }
                    strV2 = e94.t.V(str, z26, r75, 0);
                    r75.B4();
                }
                if (strV2 == null) {
                    strV2 = ss.M(r75, 1874798476, R.string._0_resource_name_obfuscated_res_0x7f140f7b, r75);
                } else {
                    r75.CD(1874796895);
                    r75.B4();
                }
                d9Var = new h14.d9(strV2, 0, null, null, null, null, null, false, false, false, null, false, null, null, false, i9.k.G(1817083847, new p8(z25, (Object) l8Var, (Object) ggVar, (Object) list2, (Object) gVar4, z10, (Object) gVar5, (Object) gVar6, (byte) 3), r75), 262014);
                r75.B4();
            } else if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.ToolContent) {
                r75.CD(-2007987358);
                CollapsedToolsSheetDestination.ToolContent toolContent = (CollapsedToolsSheetDestination.ToolContent) collapsedToolsSheetDestination;
                e65.bm bmVar = (e65.bm) jVar.invoke(toolContent.B, toolContent.C);
                if (bmVar == null) {
                    fx fxVar2 = new fx();
                    r75.B4();
                    r75.B4();
                    return fxVar2;
                }
                boolean zL = r75.L(bmVar.M()) | r75.L(ggVar);
                Object objBV3 = r75.BV();
                if (zL || objBV3 == bsVar) {
                    if (ggVar == null || (objBV3 = (p83.f) ggVar.KP.invoke(bmVar)) == null) {
                        objBV3 = p84.k.CG;
                    }
                    r75.CQ(objBV3);
                }
                p83.f fVar3 = (p83.f) objBV3;
                e65.bz bzVar = bmVar.KF;
                if (bzVar == null || bzVar.D) {
                    bzVar = null;
                }
                String strN = bmVar.N();
                e71.dq dqVar = null;
                if (strN != null) {
                    k32.fm fmVarB = k32.fm.B(strN);
                    if (bzVar != null) {
                        fmVarB = null;
                    }
                    String str5 = fmVarB != null ? fmVarB.B : null;
                    if (str5 != null) {
                        String str6 = k32.fm.B(str5).B;
                        if (ggVar != null && (gVar10 = ggVar.KW) != null) {
                            dqVar = (e71.dq) gVar10.invoke(k32.fm.B(str6));
                        }
                    }
                }
                List listD = bmVar.D();
                String strN2 = bmVar.N();
                if (strN2 != null) {
                    k32.fm fmVarB2 = k32.fm.B(strN2);
                    if ((ggVar != null ? ggVar.K9 : null) == null || !bmVar.Q()) {
                        fmVarB2 = null;
                    }
                    if (fmVarB2 != null) {
                        str4 = fmVarB2.B;
                    }
                }
                p69.b bVar5 = null;
                if (str4 == null) {
                    r75.CD(-2008000131);
                    r75.B4();
                } else {
                    r75.CD(-2008000130);
                    c70.g6 g6VarC4 = d74.bm.C4(bmVar);
                    if (g6VarC4 == null) {
                        r75.CD(1382060090);
                        r75.B4();
                    } else {
                        r75.CD(1382060091);
                        boolean zN = r75.N(h3Var) | r75.L(gVar7) | r75.J(g6VarC4.ordinal());
                        if (i24 <= 4 || !r75.N(collapsedToolsSheetDestination)) {
                            z16 = (i & 6) == 4;
                        }
                        bVar5 = (p69.b) g51.r.C(r75, z16 | zN | r75.L(str4), new d77.bd(gVar7, g6VarC4, h3Var, collapsedToolsSheetDestination, str4, (byte) 16));
                        r75.B4();
                    }
                    r75.B4();
                }
                if (bVar5 == null) {
                    r75.CD(-2007585412);
                    io.sentry.internal.debugmeta.d dVarF = m4.F(bmVar);
                    if (dVarF == null) {
                        dVarF = null;
                    } else if ((ggVar != null ? ggVar.KB : null) == null) {
                        dVarF = null;
                    }
                    if (dVarF == null) {
                        r75.CD(-2007585413);
                        r75.B4();
                        bVar5 = null;
                    } else {
                        r75.CD(-2007585412);
                        boolean zN2 = r75.N(h3Var);
                        boolean z29 = true;
                        if ((i24 <= 4 || !r75.N(collapsedToolsSheetDestination)) && (i & 6) != 4) {
                            z29 = false;
                        }
                        boolean z30 = z29 | zN2;
                        final byte b = 2;
                        bVar5 = (p69.b) g51.r.C(r75, z30, new p69.b() { // from class: e00.g0
                            @Override // p69.b
                            public final Object invoke() {
                                byte b44 = b;
                                p51.b2 b2Var = p51.b2.B;
                                CollapsedToolsSheetDestination collapsedToolsSheetDestination2 = collapsedToolsSheetDestination;
                                h14.h3 h3Var2 = h3Var;
                                switch (b44) {
                                    case 0:
                                        h3Var2.W(collapsedToolsSheetDestination2);
                                        break;
                                    case 1:
                                        h3Var2.W(collapsedToolsSheetDestination2);
                                        break;
                                    case 2:
                                        CollapsedToolsSheetDestination.ToolContent toolContent2 = (CollapsedToolsSheetDestination.ToolContent) collapsedToolsSheetDestination2;
                                        h3Var2.X(new CollapsedToolsSheetDestination.WholeFile(toolContent2.B, toolContent2.C));
                                        break;
                                    default:
                                        CollapsedToolsSheetDestination.StepTask stepTask = (CollapsedToolsSheetDestination.StepTask) collapsedToolsSheetDestination2;
                                        h3Var2.X(new CollapsedToolsSheetDestination.TaskList(stepTask.B, stepTask.C));
                                        break;
                                }
                                return b2Var;
                            }
                        });
                        r75.B4();
                    }
                } else {
                    r75.CD(1874885896);
                }
                r75.B4();
                boolean zL2 = r75.L(bmVar.getId()) | r75.L(list);
                Object objBV4 = r75.BV();
                if (zL2 || objBV4 == bsVar) {
                    Iterator it = list.iterator();
                    do {
                        b7Var = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Iterator it2 = ((List) it.next()).iterator();
                        do {
                            next = null;
                            if (!it2.hasNext()) {
                                break;
                            }
                            next = it2.next();
                        } while (!p70.q.H(((e55.b7) next).getId(), bmVar.getId()));
                        b7Var = (e55.b7) next;
                    } while (b7Var == null);
                    objBV4 = b7Var instanceof e55.b6 ? (e55.b6) b7Var : null;
                    r75.CQ(objBV4);
                }
                e55.b6 b6Var = (e55.b6) objBV4;
                boolean zL3 = r75.L(b6Var);
                Object objBV5 = r75.BV();
                List list4 = p52.b9.CF;
                Object obj5 = objBV5;
                if (zL3 || objBV5 == bsVar) {
                    List list5 = b6Var != null ? b6Var.CG : null;
                    if (list5 == null) {
                        list5 = list4;
                    }
                    List listS = p52.v.S(list5);
                    r75.CQ(listS);
                    obj5 = listS;
                }
                List list6 = (List) obj5;
                String str7 = b6Var != null ? b6Var.CJ : null;
                if (str7 == null) {
                    r75.CD(-2006928027);
                    r75.B4();
                    strV = null;
                } else {
                    r75.CD(1874923036);
                    if (ggVar != null) {
                        z17 = ggVar.K2;
                    }
                    strV = e94.t.V(str7, z17, r75, 0);
                    r75.B4();
                }
                if (ggVar != null && ggVar.B38()) {
                    z18 = bmVar.Q() ? false : true;
                }
                List listQ = e94.t.Q(list6, z18, false, r75, 384);
                HashSet hashSetP = e94.t.P(listQ, r75, 0);
                String strN3 = bmVar.N();
                e89.r rVar = null;
                if (strN3 == null) {
                    r75.CD(-2006568644);
                    r75.B4();
                } else {
                    r75.CD(-2006568643);
                    ?? r2 = ggVar != null ? ggVar.KX : 0;
                    if (r2 == 0) {
                        r75.CD(-1579270888);
                        r75.B4();
                    } else {
                        r75.CD(-882228215);
                        k32.fm fmVarB3 = k32.fm.B(strN3);
                        f88.b3 b3Var = bmVar.KB;
                        String str8 = b3Var != null ? b3Var.R : null;
                        if (l8Var == null) {
                            h14.g6 g6VarJ = h3Var.J();
                            if (g6VarJ.G) {
                                z19 = true;
                            } else {
                                g6VarJ.F();
                                h14.c1 c1Var = g6VarJ.Q;
                                z19 = false;
                                if (c1Var != null && !c1Var.F()) {
                                    z19 = true;
                                }
                            }
                        } else {
                            z19 = true;
                        }
                        rVar = (e89.r) r2.X5(fmVarB3, str8, Boolean.valueOf(z19), r75, 0);
                        r75.B4();
                    }
                    r75.B4();
                }
                boolean zL4 = r75.L(rVar != null ? rVar.C : null) | r75.L(b6Var);
                Object objBV6 = r75.BV();
                Object obj6 = objBV6;
                if (zL4 || objBV6 == bsVar) {
                    List list7 = b6Var != null ? b6Var.CH : null;
                    if (list7 == null) {
                        list7 = list4;
                    }
                    List list8 = rVar != null ? rVar.C : null;
                    if (list8 != null) {
                        list4 = list8;
                    }
                    ArrayList arrayListB = e00.b6.B(list7, list4, listQ.size());
                    r75.CQ(arrayListB);
                    obj6 = arrayListB;
                }
                List list9 = (List) obj6;
                r75.CD(1874950775);
                i9.d dVar = rVar != null ? (i9.d) rVar.D.CF : null;
                if (rVar == null || !rVar.B) {
                    z20 = list9.isEmpty() ? false : true;
                }
                if (!k67.bc_.BD(z20, r75)) {
                    dVar = null;
                }
                r75.B4();
                ?? r6 = ggVar != null ? ggVar.K3 : 0;
                if (r6 == 0) {
                    r75.CD(-2005815716);
                    r75.B4();
                    str2 = null;
                } else {
                    r75.CD(-2005815715);
                    r75.C8(568825607, toolContent.B);
                    str2 = (String) r6.invoke(e16.h.K(bmVar), r75, 0);
                    r75.B1();
                    r75.B4();
                }
                String string = toolContent.toString();
                String strC1 = nw.C0(bmVar, r75);
                if (ggVar != null) {
                    z21 = ggVar.K2;
                }
                db4 db4VarBW = ll.BW(string, strC1, z21, r75, 0);
                ?? r10 = (lk) db4VarBW.CF;
                if (str2 == null) {
                    r75.CD(-2005525773);
                    r75.B4();
                    str2 = null;
                } else {
                    r75.CD(-2005525772);
                    if (r10 == 0) {
                        r75.CD(1241285325);
                        r75.B4();
                    } else {
                        r75.CD(1241285842);
                        str2 = (String) r10.C("status", str2, (p69.j) g51.r.B(r75, new d81.q((byte) 27)), r75, 390);
                        r75.B4();
                    }
                    r75.B4();
                }
                boolean zBD = k26.h.BJ(r75).BD();
                if (bmVar.K0 != null) {
                    z22 = bmVar.SS() == null;
                }
                boolean zBD2 = k67.bc_.BD(z22, r75);
                k51.bz bzVarK = k51.c0.K(r75);
                String str9 = (String) db4VarBW.CG;
                if (str9 == null) {
                    r75.CD(-2004664531);
                    r75.B4();
                    sVar = null;
                } else {
                    r75.CD(-2004664530);
                    sVar = new g82.s(12, (i9.d) null, k51.c0.D(j6.s.CF, bzVarK, new k51.bz[0], r75, 6), str9);
                    r75.B4();
                }
                p69.j jVar6 = (p69.j) db4VarBW.CH;
                g82.m mVar2 = jVar6 != null ? new g82.m(3, (Object) null, jVar6) : null;
                Object objBV7 = r75.BV();
                Object obj7 = objBV7;
                if (objBV7 == bsVar) {
                    if (z22) {
                        z24 = zBD ? false : true;
                    }
                    Boolean boolValueOf2 = Boolean.valueOf(z24);
                    r75.CQ(boolValueOf2);
                    obj7 = boolValueOf2;
                }
                if (!((Boolean) obj7).booleanValue()) {
                    z23 = zBooleanValue;
                }
                if (str2 == null) {
                    r75.CD(-2004307504);
                    r75.B4();
                    dVarG = null;
                } else {
                    r75.CD(-2004307503);
                    dVarG = i9.k.G(2012158891, new d52.b6(str2, (byte) 29), r75);
                    r75.B4();
                }
                p69.k kVar = rVar != null ? (p69.k) rVar.D.CG : null;
                if (kVar == null) {
                    r75.CD(-2004064867);
                    r75.B4();
                    dVarG2 = null;
                } else {
                    r75.CD(-2004064866);
                    dVarG2 = i9.k.G(-1344348163, new bm0(kVar, (byte) 1), r75);
                    r75.B4();
                }
                d9Var = new h14.d9(str9, 0, null, sVar, dVarG, mVar2, null, false, z23, false, null, false, null, dVarG2, false, i9.k.G(-1442138522, new g2((lk) r10, bmVar, list9, dqVar, bzVarK, bVar, ggVar, f7Var, z8, dVar, fVar3, bzVar, collapsedToolsSheetDestination, z11, l8Var, bVar5, gVar8, gVar9, bVar2, hashSetP, gVar4, z10, gVar5, gVar6, jVar4, strV, listQ, listD, rVar, zBD, zBD2, z22, z), r75), 196166);
                r75.B4();
            } else {
                byte b44 = 4;
                final ?? r15 = 0;
                r15 = 0;
                if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.WholeStep) {
                    r75.CD(-1983591133);
                    boolean zL5 = r75.L(list);
                    boolean z31 = true;
                    if ((i24 <= 4 || !r75.L(collapsedToolsSheetDestination)) && (i & 6) != 4) {
                        z31 = false;
                    }
                    boolean z32 = z31 | zL5;
                    Object objBV8 = r75.BV();
                    Object obj8 = objBV8;
                    if (z32 || objBV8 == bsVar) {
                        CollapsedToolsSheetDestination.WholeStep wholeStep = (CollapsedToolsSheetDestination.WholeStep) collapsedToolsSheetDestination;
                        e65.br brVarB7 = d74.x.B7(p52.b3.B6(list), wholeStep.B, wholeStep.D);
                        r75.CQ(brVarB7);
                        obj8 = brVarB7;
                    }
                    e65.br brVar = (e65.br) obj8;
                    CollapsedToolsSheetDestination.WholeStep wholeStep2 = (CollapsedToolsSheetDestination.WholeStep) collapsedToolsSheetDestination;
                    e65.bm bmVar2 = (e65.bm) jVar.invoke(wholeStep2.B, wholeStep2.D);
                    if (bmVar2 == null) {
                        r75.CD(-1983379807);
                        r75.B4();
                        strC0 = null;
                    } else {
                        r75.CD(1875682656);
                        strC0 = nw.C0(bmVar2, r75);
                        r75.B4();
                    }
                    if (strC0 == null) {
                        r75.CD(-1983356060);
                        if (brVar == null) {
                            r75.CD(-1983356061);
                            r75.B4();
                            strC0 = null;
                        } else {
                            r75.CD(1875683422);
                            strC0 = e55.cp.Q(brVar, r75);
                            r75.B4();
                        }
                    } else {
                        r75.CD(1875680601);
                    }
                    r75.B4();
                    ?? r7 = ggVar != null ? ggVar.K9 : 0;
                    if (strC0 == null || r7 == 0) {
                        fx fxVar3 = new fx();
                        r75.B4();
                        r75.B4();
                        return fxVar3;
                    }
                    d79.bs bsVarB = r7.B(wholeStep2.C, strC0, r75);
                    String str10 = (String) bsVarB.CF;
                    p69.j jVar7 = (p69.j) bsVarB.CG;
                    d9Var = new h14.d9(str10, 0, null, null, null, jVar7 != null ? new g82.m(3, (Object) null, jVar7) : null, null, false, z, false, null, false, null, null, false, i9.k.G(-406393595, new d48.f(bsVarB, (byte) 26), r75), 261726);
                    r75.B4();
                } else if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.WholeFile) {
                    r75.CD(-1982576689);
                    CollapsedToolsSheetDestination.WholeFile wholeFile = (CollapsedToolsSheetDestination.WholeFile) collapsedToolsSheetDestination;
                    e65.bm bmVar3 = (e65.bm) jVar.invoke(wholeFile.B, wholeFile.C);
                    io.sentry.internal.debugmeta.d dVarF2 = bmVar3 != null ? m4.F(bmVar3) : null;
                    f60.d1 d1Var = ggVar != null ? ggVar.KB : null;
                    if (dVarF2 == null || d1Var == null) {
                        fx fxVar4 = new fx();
                        r75.B4();
                        r75.B4();
                        return fxVar4;
                    }
                    d9Var = new h14.d9(nw.C0(bmVar3, r75), 0, null, null, null, null, null, false, false, false, null, false, null, null, false, i9.k.G(629351332, new bs7(m4.G((String) dVarF2.CG, d1Var, r75), dVarF2, (byte) 12), r75), 262014);
                    r75.B4();
                } else {
                    final byte b56 = 3;
                    if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.StepTask) {
                        r75.CD(-1981851165);
                        lg lgVar = ggVar != null ? ggVar.KD : null;
                        CollapsedToolsSheetDestination.StepTask stepTask = (CollapsedToolsSheetDestination.StepTask) collapsedToolsSheetDestination;
                        jz jzVar3 = (jz) jVar2.invoke(stepTask.B, stepTask.C);
                        if (lgVar == null || jzVar3 == null) {
                            fx fxVar5 = new fx();
                            r75.B4();
                            r75.B4();
                            return fxVar5;
                        }
                        boolean zBooleanValue3 = ((Boolean) lgVar.D.invoke()).booleanValue();
                        ?? r11 = lgVar.B;
                        boolean zL6 = r75.L(jzVar3) | r75.M(zBooleanValue3);
                        boolean z33 = true;
                        if ((i24 <= 4 || !r75.L(collapsedToolsSheetDestination)) && (i & 6) != 4) {
                            z33 = false;
                        }
                        boolean z34 = z33 | zL6;
                        Object objBV9 = r75.BV();
                        Object obj9 = objBV9;
                        if (z34 || objBV9 == bsVar) {
                            v6 v6Var = new v6(jzVar3, zBooleanValue3, new p69.b() { // from class: e00.g0
                                @Override // p69.b
                                public final Object invoke() {
                                    byte b410 = b56;
                                    p51.b2 b2Var = p51.b2.B;
                                    CollapsedToolsSheetDestination collapsedToolsSheetDestination2 = collapsedToolsSheetDestination;
                                    h14.h3 h3Var2 = h3Var;
                                    switch (b410) {
                                        case 0:
                                            h3Var2.W(collapsedToolsSheetDestination2);
                                            break;
                                        case 1:
                                            h3Var2.W(collapsedToolsSheetDestination2);
                                            break;
                                        case 2:
                                            CollapsedToolsSheetDestination.ToolContent toolContent2 = (CollapsedToolsSheetDestination.ToolContent) collapsedToolsSheetDestination2;
                                            h3Var2.X(new CollapsedToolsSheetDestination.WholeFile(toolContent2.B, toolContent2.C));
                                            break;
                                        default:
                                            CollapsedToolsSheetDestination.StepTask stepTask2 = (CollapsedToolsSheetDestination.StepTask) collapsedToolsSheetDestination2;
                                            h3Var2.X(new CollapsedToolsSheetDestination.TaskList(stepTask2.B, stepTask2.C));
                                            break;
                                    }
                                    return b2Var;
                                }
                            });
                            r75.CQ(v6Var);
                            obj9 = v6Var;
                        }
                        d9Var = H(r11.BS((v6) obj9, r75), r75);
                        r75.B4();
                    } else if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.TaskList) {
                        r75.CD(-1981057627);
                        lg lgVar2 = ggVar != null ? ggVar.KD : null;
                        CollapsedToolsSheetDestination.TaskList taskList = (CollapsedToolsSheetDestination.TaskList) collapsedToolsSheetDestination;
                        jz jzVar4 = (jz) jVar2.invoke(taskList.B, taskList.C);
                        if (lgVar2 == null || jzVar4 == null) {
                            fx fxVar6 = new fx();
                            r75.B4();
                            r75.B4();
                            return fxVar6;
                        }
                        p83.f fVar4 = (p83.f) lgVar2.C.invoke();
                        boolean zBooleanValue4 = ((Boolean) lgVar2.D.invoke()).booleanValue();
                        ?? r13 = lgVar2.B;
                        boolean zM = r75.M(zBooleanValue4) | r75.L(fVar4) | r75.L(jzVar4);
                        boolean z35 = true;
                        if ((i24 <= 4 || !r75.L(collapsedToolsSheetDestination)) && (i & 6) != 4) {
                            z35 = false;
                        }
                        boolean z36 = z35 | zM;
                        Object objBV10 = r75.BV();
                        Object obj10 = objBV10;
                        if (z36 || objBV10 == bsVar) {
                            Set<Map.Entry> setEntrySet = f04.f0.D8(fVar4).entrySet();
                            LinkedHashMap linkedHashMap = new LinkedHashMap(p76.v.B(p52.bl.B7(p52.b3.B5(setEntrySet, 10)), 16));
                            for (Map.Entry entry : setEntrySet) {
                                p51.k kVarG = p51.j.G((jz) entry.getValue(), k32.fm.B(((k32.fm) entry.getKey()).B));
                                linkedHashMap.put(kVarG.CF, kVarG.CG);
                            }
                            v4 v4Var = new v4(fVar4, jzVar4, zBooleanValue4, new e00.fg(jzVar4, linkedHashMap, (byte) 3), new d25.p(linkedHashMap, jzVar4, h3Var, collapsedToolsSheetDestination, new d99.c((byte) 29), (byte) 25));
                            r75.CQ(v4Var);
                            obj10 = v4Var;
                        }
                        d9Var = H(r13.BR((v4) obj10, r75), r75);
                        r75.B4();
                    } else if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.ListedTaskPage) {
                        r75.CD(-1978563398);
                        lg lgVar3 = ggVar != null ? ggVar.KD : null;
                        if (lgVar3 != null) {
                            CollapsedToolsSheetDestination.ListedTaskPage listedTaskPage = (CollapsedToolsSheetDestination.ListedTaskPage) collapsedToolsSheetDestination;
                            lg lgVar4 = lgVar3;
                            if (jVar2.invoke(listedTaskPage.B, listedTaskPage.D) == null) {
                                lgVar4 = null;
                            }
                            if (lgVar4 != null && (fVar2 = (p83.f) lgVar4.C.invoke()) != null) {
                                jzVar2 = (jz) f04.f0.D8(fVar2).get(k32.fm.B(listedTaskPage.C));
                            }
                        }
                        if (lgVar3 == null || jzVar2 == null) {
                            fx fxVar7 = new fx();
                            r75.B4();
                            r75.B4();
                            return fxVar7;
                        }
                        boolean zBooleanValue5 = ((Boolean) lgVar3.D.invoke()).booleanValue();
                        ?? r12 = lgVar3.B;
                        boolean zL7 = r75.L(jzVar2) | r75.M(zBooleanValue5);
                        boolean z37 = true;
                        if ((i24 <= 4 || !r75.L(collapsedToolsSheetDestination)) && (i & 6) != 4) {
                            z37 = false;
                        }
                        boolean z38 = z37 | zL7;
                        Object objBV11 = r75.BV();
                        Object obj11 = objBV11;
                        if (z38 || objBV11 == bsVar) {
                            v6 v6Var2 = new v6(jzVar2, zBooleanValue5, new p69.b() { // from class: e00.g0
                                @Override // p69.b
                                public final Object invoke() {
                                    byte b410 = r15;
                                    p51.b2 b2Var = p51.b2.B;
                                    CollapsedToolsSheetDestination collapsedToolsSheetDestination2 = collapsedToolsSheetDestination;
                                    h14.h3 h3Var2 = h3Var;
                                    switch (b410) {
                                        case 0:
                                            h3Var2.W(collapsedToolsSheetDestination2);
                                            break;
                                        case 1:
                                            h3Var2.W(collapsedToolsSheetDestination2);
                                            break;
                                        case 2:
                                            CollapsedToolsSheetDestination.ToolContent toolContent2 = (CollapsedToolsSheetDestination.ToolContent) collapsedToolsSheetDestination2;
                                            h3Var2.X(new CollapsedToolsSheetDestination.WholeFile(toolContent2.B, toolContent2.C));
                                            break;
                                        default:
                                            CollapsedToolsSheetDestination.StepTask stepTask2 = (CollapsedToolsSheetDestination.StepTask) collapsedToolsSheetDestination2;
                                            h3Var2.X(new CollapsedToolsSheetDestination.TaskList(stepTask2.B, stepTask2.C));
                                            break;
                                    }
                                    return b2Var;
                                }
                            });
                            r75.CQ(v6Var2);
                            obj11 = v6Var2;
                        }
                        d9Var = H(r12.BS((v6) obj11, r75), r75);
                        r75.B4();
                    } else if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.ListedTaskPageById) {
                        r75.CD(-1977795187);
                        lg lgVar5 = ggVar != null ? ggVar.KD : null;
                        if (lgVar5 != null) {
                            CollapsedToolsSheetDestination.ListedTaskPageById listedTaskPageById = (CollapsedToolsSheetDestination.ListedTaskPageById) collapsedToolsSheetDestination;
                            lg lgVar6 = lgVar5;
                            if (jVar2.invoke(listedTaskPageById.B, listedTaskPageById.F) == null) {
                                lgVar6 = null;
                            }
                            if (lgVar6 == null || (fVar = (p83.f) lgVar6.C.invoke()) == null) {
                                jzVar = null;
                            } else {
                                Iterator it3 = fVar.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        if (!z28) {
                                            break;
                                        }
                                        break;
                                    }
                                    Object next2 = it3.next();
                                    if (p70.q.H(((jz) next2).K3, listedTaskPageById.C)) {
                                        obj4 = next2;
                                        if (!z28) {
                                            z28 = true;
                                        }
                                    }
                                    obj4 = null;
                                    break;
                                }
                                jzVar = (jz) obj4;
                                if (jzVar == null || jzVar.JX.hashCode() != listedTaskPageById.D) {
                                    jzVar = null;
                                }
                            }
                        } else {
                            jzVar = null;
                        }
                        if (lgVar5 == null || jzVar == null) {
                            fx fxVar8 = new fx();
                            r75.B4();
                            r75.B4();
                            return fxVar8;
                        }
                        boolean zBooleanValue6 = ((Boolean) lgVar5.D.invoke()).booleanValue();
                        ?? r14 = lgVar5.B;
                        boolean zL8 = r75.L(jzVar) | r75.M(zBooleanValue6);
                        boolean z39 = true;
                        if ((i24 <= 4 || !r75.L(collapsedToolsSheetDestination)) && (i & 6) != 4) {
                            z39 = false;
                        }
                        boolean z40 = z39 | zL8;
                        Object objBV12 = r75.BV();
                        Object obj12 = objBV12;
                        if (z40 || objBV12 == bsVar) {
                            final byte b78 = 1;
                            v6 v6Var3 = new v6(jzVar, zBooleanValue6, new p69.b() { // from class: e00.g0
                                @Override // p69.b
                                public final Object invoke() {
                                    byte b410 = b78;
                                    p51.b2 b2Var = p51.b2.B;
                                    CollapsedToolsSheetDestination collapsedToolsSheetDestination2 = collapsedToolsSheetDestination;
                                    h14.h3 h3Var2 = h3Var;
                                    switch (b410) {
                                        case 0:
                                            h3Var2.W(collapsedToolsSheetDestination2);
                                            break;
                                        case 1:
                                            h3Var2.W(collapsedToolsSheetDestination2);
                                            break;
                                        case 2:
                                            CollapsedToolsSheetDestination.ToolContent toolContent2 = (CollapsedToolsSheetDestination.ToolContent) collapsedToolsSheetDestination2;
                                            h3Var2.X(new CollapsedToolsSheetDestination.WholeFile(toolContent2.B, toolContent2.C));
                                            break;
                                        default:
                                            CollapsedToolsSheetDestination.StepTask stepTask2 = (CollapsedToolsSheetDestination.StepTask) collapsedToolsSheetDestination2;
                                            h3Var2.X(new CollapsedToolsSheetDestination.TaskList(stepTask2.B, stepTask2.C));
                                            break;
                                    }
                                    return b2Var;
                                }
                            });
                            r75.CQ(v6Var3);
                            obj12 = v6Var3;
                        }
                        d9Var = H(r14.BS((v6) obj12, r75), r75);
                        r75.B4();
                    } else if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.Thinking) {
                        r75.CD(-1976645335);
                        ?? r16 = ggVar != null ? ggVar.L0 : 0;
                        if (r16 == 0) {
                            r75.CD(-1976655287);
                        } else {
                            r75.CD(1875899576);
                            r16.C(((CollapsedToolsSheetDestination.Thinking) collapsedToolsSheetDestination).B, r75, 0);
                        }
                        r75.B4();
                        CollapsedToolsSheetDestination.Thinking thinking = (CollapsedToolsSheetDestination.Thinking) collapsedToolsSheetDestination;
                        e65.c1 c1Var2 = (e65.c1) gVar.invoke(thinking.B);
                        if (c1Var2 == null) {
                            fx fxVar9 = new fx();
                            r75.B4();
                            r75.B4();
                            return fxVar9;
                        }
                        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140d10, r75);
                        String string2 = thinking.toString();
                        if (ggVar != null) {
                            z15 = ggVar.K2;
                        }
                        ?? r17 = (lk) ll.BW(string2, strS, z15, r75, 0).CF;
                        if (r17 == 0) {
                            r75.CD(1875913755);
                            r75.B4();
                        } else {
                            r75.CD(1875914372);
                            c1Var2 = (e65.c1) r17.C("thought", c1Var2, (p69.j) g51.r.B(r75, new d81.q((byte) 24)), r75, 390);
                            r75.B4();
                        }
                        d9Var = new h14.d9(strS, 0, null, null, null, K(r17, i9.k.G(-815791122, new d48.c((Object) ggVar, (Object) collapsedToolsSheetDestination, (Object) strS, (Object) c1Var2, (Object) f7Var, (byte) 19), r75)), null, false, zBooleanValue, false, null, false, null, null, false, i9.k.G(1244467760, new bs7(c1Var2, b8Var, (byte) 11), r75), 261726);
                        r75.B4();
                    } else if (collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.Narration) {
                        r75.CD(-1975175749);
                        CollapsedToolsSheetDestination.Narration narration = (CollapsedToolsSheetDestination.Narration) collapsedToolsSheetDestination;
                        e65.c0 c0Var = (e65.c0) gVar2.invoke(narration.B);
                        if (c0Var == null) {
                            fx fxVar10 = new fx();
                            r75.B4();
                            r75.B4();
                            return fxVar10;
                        }
                        boolean zN3 = r75.N(ggVar);
                        boolean z41 = true;
                        if ((i24 <= 4 || !r75.N(collapsedToolsSheetDestination)) && (i & 6) != 4) {
                            z41 = false;
                        }
                        byte b88 = 6;
                        l01.b.C("narration_opened", (p69.g) g51.r.C(r75, r75.L(c0Var) | z41 | zN3, new cj(ggVar, collapsedToolsSheetDestination, c0Var)), r75, 6);
                        String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f77, r75);
                        String string3 = narration.toString();
                        if (ggVar != null) {
                            z14 = ggVar.K2;
                        }
                        ?? r18 = (lk) ll.BW(string3, strS2, z14, r75, 0).CF;
                        if (r18 == 0) {
                            r75.CD(1875963483);
                            r75.B4();
                        } else {
                            r75.CD(-1974583339);
                            Object objBV13 = r75.BV();
                            Object obj13 = objBV13;
                            if (objBV13 == bsVar) {
                                h95.b9 b9Var = new h95.b9(new zk(new h95.c(), (byte) 28), null, 6);
                                r75.CQ(b9Var);
                                obj13 = b9Var;
                            }
                            h95.b9 b9Var2 = (h95.b9) obj13;
                            c0Var = (e65.c0) r18.C("note", c0Var, (p69.j) g51.r.C(r75, r75.N(b9Var2), new c40(b9Var2, b44)), r75, 6);
                            r75.B4();
                        }
                        d9Var = new h14.d9(strS2, 0, null, null, null, K(r18, i9.k.G(219953805, new d48.c((Object) ggVar, (Object) collapsedToolsSheetDestination, (Object) strS2, (Object) c0Var, (Object) f7Var, (byte) 20), r75)), null, false, zBooleanValue, false, null, false, null, null, false, i9.k.G(-2014754609, new e00.c1(c0Var, bdVar, b8Var, b88), r75), 261726);
                        r75.B4();
                    } else {
                        if (!(collapsedToolsSheetDestination instanceof CollapsedToolsSheetDestination.Sources)) {
                            throw fq.R(1874800770, r75);
                        }
                        r75.CD(-1973401030);
                        boolean zL9 = r75.L(list);
                        boolean z42 = true;
                        if ((i24 <= 4 || !r75.L(collapsedToolsSheetDestination)) && (i & 6) != 4) {
                            z42 = false;
                        }
                        boolean z43 = z42 | zL9;
                        Object objBV14 = r75.BV();
                        if (z43) {
                            CollapsedToolsSheetDestination.Sources sources = (CollapsedToolsSheetDestination.Sources) collapsedToolsSheetDestination;
                            e65.br brVarB8 = d74.x.B7(p52.b3.B6(list), sources.B, sources.C);
                            r75.CQ(brVarB8);
                            obj = brVarB8;
                        } else {
                            obj = objBV14;
                            if (objBV14 == bsVar) {
                                CollapsedToolsSheetDestination.Sources sources2 = (CollapsedToolsSheetDestination.Sources) collapsedToolsSheetDestination;
                                e65.br brVarB9 = d74.x.B7(p52.b3.B6(list), sources2.B, sources2.C);
                                r75.CQ(brVarB9);
                                obj = brVarB9;
                            }
                        }
                        e65.br brVar2 = (e65.br) obj;
                        if (brVar2 == null) {
                            fx fxVar11 = new fx();
                            r75.B4();
                            r75.B4();
                            return fxVar11;
                        }
                        boolean zL10 = r75.L(brVar2.CK) | r75.L(jVar3);
                        Object objBV15 = r75.BV();
                        Object obj14 = objBV15;
                        if (zL10 || objBV15 == bsVar) {
                            ArrayList arrayListZ = k09.cc.Z(d74.x.BF(brVar2), f89.p.Q(jVar3));
                            r75.CQ(arrayListZ);
                            obj14 = arrayListZ;
                        }
                        List list10 = (List) obj14;
                        String string4 = ((CollapsedToolsSheetDestination.Sources) collapsedToolsSheetDestination).toString();
                        String strQ = e55.cp.Q(brVar2, r75);
                        if (ggVar != null) {
                            z13 = ggVar.K2;
                        }
                        db4 db4VarBW2 = ll.BW(string4, strQ, z13, r75, 0);
                        ?? r19 = (lk) db4VarBW2.CF;
                        if (r19 == 0) {
                            r75.CD(1876024859);
                            r75.B4();
                            list3 = list10;
                        } else {
                            r75.CD(1876025495);
                            list3 = (List) r19.C("sources", list10, (p69.j) g51.r.B(r75, new d81.q((byte) 25)), r75, 390);
                            r75.B4();
                        }
                        String str11 = brVar2.JX;
                        if (str11 == null) {
                            r75.CD(-1972528908);
                            r75.B4();
                            str11 = null;
                        } else {
                            r75.CD(-1972528907);
                            if (r19 == 0) {
                                r75.CD(818228877);
                                r75.B4();
                            } else {
                                r75.CD(818229393);
                                str11 = (String) r19.C("query", str11, (p69.j) g51.r.B(r75, new d81.q((byte) 26)), r75, 390);
                                r75.B4();
                            }
                            r75.B4();
                        }
                        l01.b.D((p69.g) g51.r.C(r75, r75.L(gVar3) | r75.N(list10), new d50.dq(gVar3, list10, (byte) 16)), r75, 0);
                        String strD = brVar2.D();
                        if (strD != null) {
                            k32.fm fmVarB4 = k32.fm.B(strD);
                            if ((ggVar != null ? ggVar.K9 : null) == null || !brVar2.Q() || brVar2.MM() || brVar2.VK()) {
                                fmVarB4 = null;
                            }
                            if (fmVarB4 != null) {
                                r15 = fmVarB4.B;
                            }
                        }
                        if (r15 == 0) {
                            r75.CD(-1972025251);
                            r75.B4();
                            bVar4 = null;
                        } else {
                            r75.CD(-1972025250);
                            boolean zL11 = r75.L(gVar7) | r75.N(h3Var);
                            boolean z44 = true;
                            if ((i24 <= 4 || !r75.N(collapsedToolsSheetDestination)) && (i & 6) != 4) {
                                z44 = false;
                            }
                            bVar4 = (p69.b) g51.r.C(r75, r75.L(r15) | z44 | zL11, new rk(gVar7, h3Var, collapsedToolsSheetDestination, r15, (byte) 29));
                            r75.B4();
                        }
                        String str12 = (String) db4VarBW2.CG;
                        p69.j jVar8 = (p69.j) db4VarBW2.CH;
                        d9Var = new h14.d9(str12, 0, null, null, null, jVar8 != null ? new g82.m(3, (Object) null, jVar8) : null, null, false, zBooleanValue, false, null, false, null, null, false, i9.k.G(-979009682, new x7(list3, bVar3, gVar9, gVar8, jVar5, str11, bVar4, brVar2, ggVar, jVar4), r75), 261726);
                        r75.B4();
                    }
                }
            }
        }
        if (d9Var == null) {
            r75.CD(-1969370287);
            r75.B4();
            d9VarG = null;
        } else {
            r75.CD(1876134576);
            d9VarG = e00.bc_.G(d9Var, z8, r75);
            r75.B4();
        }
        if (d9VarG == null) {
            r75.CD(-1969309806);
            r75.B4();
            d9VarCN = null;
        } else {
            r75.CD(1876136527);
            d9VarCN = lv.CN(d9VarG, r75);
            r75.B4();
        }
        r75.B4();
        return d9VarCN;
    }

    public static final void D(e6.b1 b1Var, p70.b5 b5Var, List list, p69.j jVar, String str, e89.q qVar, Set set, p69.g gVar, boolean z, p83.g gVar2, gg ggVar, p69.g gVar3, p69.l lVar, h14.fw fwVar, List list2, int i) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            k7 k7Var = (k7) it.next();
            e89.q qVar2 = k7Var.B;
            F(b5Var, list, jVar, str, qVar, b1Var, set, gVar, z, gVar2, ggVar, gVar3, k7Var.C);
            if (qVar2 != null) {
                e6.b1.D(b1Var, qVar2.JX, null, new i9.d(1965710394, new e00.c1((Object) lVar, (Object) qVar2, (Object) fwVar, (byte) 12), true), 2);
            }
        }
        F(b5Var, list, jVar, str, qVar, b1Var, set, gVar, z, gVar2, ggVar, gVar3, i);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    public static final void F(p70.b5 b5Var, List list, p69.j jVar, String str, e89.q qVar, e6.b1 b1Var, Set set, p69.g gVar, boolean z, p83.g gVar2, gg ggVar, p69.g gVar3, int i) {
        boolean z8;
        int iK = p76.v.K(i, b5Var.CF, list.size());
        List listSubList = list.subList(b5Var.CF, iK);
        float f = 0.0f;
        if (b5Var.CF == 0 && jVar != null && str == null && qVar == null) {
            f = 12.0f;
        }
        p69.l lVar = ggVar != null ? ggVar.K5 : null;
        p69.l lVar2 = ggVar != null ? ggVar.K6 : null;
        p69.l lVar3 = ggVar != null ? ggVar.KC : null;
        sb sbVar = ggVar != null ? ggVar.KR : null;
        vn vnVar = ggVar != null ? ggVar.KZ : null;
        if (ggVar != null) {
            z8 = ggVar.K2;
        }
        e94.t.T(b1Var, listSubList, set, gVar, z, gVar2, lVar, lVar2, lVar3, gVar3, sbVar, vnVar, z8, f);
        b5Var.CF = iK;
    }

    public static final void G(h3 h3Var, boolean z, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-47162589);
        int iW = g51.d.W(bfVar, z, i, g51.d.H4(bfVar, h3Var, i, i));
        if (g51.d.J6(bfVar, iW)) {
            if (z) {
                bfVar.CD(1921395421);
                z8 = !((Boolean) bfVar.Q(l01.n.C)).booleanValue();
                bfVar.Z(false);
            } else {
                bfVar.CD(-566282856);
                bfVar.Z(false);
                z8 = false;
            }
            h3Var.C(z8, bfVar, (iW << 3) & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.fz(h3Var, z, i, (byte) 0);
        }
    }

    public static final h14.d9 H(v5 v5Var, h9.m mVar) {
        String str = v5Var.B;
        p69.j jVar = v5Var.C;
        return new h14.d9(str, 0, null, null, null, jVar != null ? new g82.m(3, (Object) null, jVar) : null, null, false, false, false, null, false, null, null, true, i9.k.G(-1163020830, new d48.f(v5Var, (byte) 27), mVar), 130910);
    }

    public static final gg J(gg ggVar, ld ldVar) {
        if (ldVar == null || ldVar.JX.isEmpty()) {
            return ggVar;
        }
        return new gg(ggVar.JX, ldVar.JZ, ggVar.JZ, ggVar.K0, ggVar.K1, ggVar.K2, ggVar.K3, ggVar.K4, ggVar.K5, ggVar.K6, ggVar.K7, ggVar.K8, ggVar.K9, ggVar.KB, ggVar.KC, ggVar.KD, ggVar.KF, ggVar.KG, ggVar.KH, ggVar.KJ, ggVar.KK, ggVar.KL, ggVar.KM, ggVar.KN, ggVar.KP, ggVar.KQ, ggVar.KR, ggVar.KS, ggVar.KT, ggVar.KV, ggVar.KW, ggVar.KX, ggVar.KZ, ggVar.L0);
    }

    public static final g82.m K(lk lkVar, i9.d dVar) {
        return lkVar == null ? new g82.m(3, (Object) null, dVar) : new g82.m(3, (Object) null, new i9.d(-1951244793, new e00.cc(lkVar, dVar), true));
    }
}
