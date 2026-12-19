package com.anthropic.claude.chat.bottomsheet.options;

import b7.b1;
import com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination;
import d08.bx;
import d08.c7;
import d2.bt;
import d37.bn;
import d37.hl;
import d44.dn;
import d44.fh;
import d47.bd;
import d54.b49;
import d54.ss;
import d54.z7;
import d55.g0;
import d55.gn;
import d72.kq;
import d72.n5;
import d72.nr;
import d72.p1;
import d72.rf;
import d74.bm;
import d89.g5;
import d98.b15;
import d98.bs7;
import d98.c40;
import d98.ds6;
import d98.fq;
import d98.g4;
import d98.hk;
import d98.q8;
import d98.tt;
import d98.zs;
import e00.c1;
import e00.fc;
import e00.fm;
import e00.fr;
import e00.fw;
import e00.g8;
import e04.b4;
import e04.b5;
import e04.v;
import e32.k0;
import e32.k3;
import e32.t;
import e4.z;
import e62.f;
import e62.m;
import e73.r;
import e92.b6;
import e92.f8;
import e92.hg;
import f04.f2;
import f53.bg;
import f53.c8;
import f53.cw;
import f88.d3;
import f88.dz;
import f88.kz;
import f88.l0;
import g12.s;
import g16.b2;
import g51.h;
import g74.p;
import h03.bw;
import h14.d9;
import h14.dq;
import h14.dv;
import h14.f4;
import h14.fx;
import h14.fz;
import h14.h3;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cj;
import h9.ct;
import h9.l;
import j6.w;
import j93.cq;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import k08.bk;
import k32.cz;
import k51.bz;
import k51.c0;
import org.chromium.net.R;
import p52.b9;
import p69.g;
import p69.j;
import p69.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    /* JADX WARN: Code duplicated, block: B:215:0x0275  */
    /* JADX WARN: Code duplicated, block: B:230:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:241:0x0305  */
    /* JADX WARN: Code duplicated, block: B:247:0x0313  */
    public static final void B(final m mVar, final f fVar, final r rVar, final p69.b bVar, final p69.b bVar2, final k kVar, final p69.b bVar3, final p69.b bVar4, final p69.b bVar5, final j jVar, final s sVar, final p69.b bVar6, final b15 b15Var, final p69.b bVar7, final p69.b bVar8, final q8 q8Var, final hk hkVar, final String str, final bt btVar, final g gVar, final g gVar2, final k0 k0Var, final t tVar, final h3 h3Var, final p69.b bVar9, final f52.g gVar3, final p69.b bVar10, final bn bnVar, final g gVar4, final g gVar5, final i9.d dVar, final w wVar, final e04.d dVar2, h9.m mVar2, final int i, final int i24, final int i39, final int i100) {
        boolean z;
        int i101;
        boolean z8;
        boolean z10;
        boolean z11;
        bf bfVar = (bf) mVar2;
        bfVar.CG(1723090174);
        int i102 = i;
        if ((i & 6) == 0) {
            i102 = (bfVar.L(mVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i102 |= bfVar.L(fVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i102 |= bfVar.L(rVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i102 |= bfVar.N(bVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i102 |= bfVar.N(bVar2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i102 |= bfVar.N(kVar) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i102 |= bfVar.N(bVar3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i102 |= bfVar.N(bVar4) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i102 |= bfVar.N(bVar5) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i102 |= bfVar.N(jVar) ? 536870912 : 268435456;
        }
        int i103 = i24;
        if ((i24 & 6) == 0) {
            i103 = i24 | (bfVar.L(sVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i103 |= bfVar.N(bVar6) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i103 |= bfVar.N(b15Var) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i103 |= bfVar.N(bVar7) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i103 |= bfVar.N(bVar8) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i103 |= bfVar.N(q8Var) ? 131072 : 65536;
        }
        if ((i24 & 1572864) == 0) {
            i103 |= bfVar.N(hkVar) ? 1048576 : 524288;
        }
        if ((i24 & 12582912) == 0) {
            i103 |= bfVar.L(str) ? 8388608 : 4194304;
        }
        if ((i24 & 100663296) == 0) {
            i103 |= bfVar.N(btVar) ? 67108864 : 33554432;
        }
        if ((i24 & 805306368) == 0) {
            i103 |= bfVar.N(gVar) ? 536870912 : 268435456;
        }
        int i104 = i39;
        if ((i39 & 6) == 0) {
            i104 = i39 | (bfVar.N(gVar2) ? 4 : 2);
        }
        if ((i39 & 48) == 0) {
            i104 |= (i39 & 64) == 0 ? bfVar.L(k0Var) : bfVar.N(k0Var) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            i104 |= (i39 & 512) == 0 ? bfVar.L(tVar) : bfVar.N(tVar) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i104 |= (i39 & 4096) == 0 ? bfVar.L(h3Var) : bfVar.N(h3Var) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i104 |= bfVar.N(bVar9) ? 16384 : 8192;
        }
        if ((i39 & 196608) == 0) {
            i104 |= (262144 & i39) == 0 ? bfVar.L(gVar3) : bfVar.N(gVar3) ? 131072 : 65536;
        }
        if ((i39 & 1572864) == 0) {
            i104 |= bfVar.N(bVar10) ? 1048576 : 524288;
        }
        if ((i39 & 12582912) == 0) {
            i104 |= bfVar.N(bnVar) ? 8388608 : 4194304;
        }
        if ((i39 & 100663296) == 0) {
            i104 |= bfVar.N(gVar4) ? 67108864 : 33554432;
        }
        if ((i39 & 805306368) == 0) {
            i104 |= bfVar.N(gVar5) ? 536870912 : 268435456;
        }
        int i105 = i100;
        if ((i100 & 6) == 0) {
            i105 = i100 | (bfVar.N(dVar) ? 4 : 2);
        }
        int i106 = i105 | 48;
        if ((i100 & 384) == 0) {
            i106 = i105 | 176;
        }
        if ((i102 & 306783379) == 306783378 && (i103 & 306783379) == 306783378 && (i104 & 306783379) == 306783378) {
            z = (i106 & 147) != 146;
        }
        if (bfVar.C1(z, i102 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                dVar2 = b5.B(new kq(mVar, m.class, "listsChatOnlyConnectors", "getListsChatOnlyConnectors()Z", 0, (byte) 15), bfVar);
                i101 = i106 & (-897);
                wVar = j6.s.CF;
            } else {
                bfVar.C4();
                i101 = i106 & (-897);
            }
            bfVar.B0();
            final p69.b bVar11 = (p69.b) bfVar.Q(p.C);
            e04.d dVar3 = dVar2;
            boolean zN = bfVar.N(dVar3) | bfVar.L(bVar11);
            int i107 = i104 & 7168;
            if (i107 != 2048) {
                z8 = false;
                if ((i104 & 4096) != 0 && bfVar.N(h3Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z12 = z8 | zN;
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (z12 || objBV == bsVar) {
                objBV = new tt(dVar3, bVar11, h3Var, (byte) 11);
                bfVar.CQ(objBV);
            }
            final g gVar6 = (g) objBV;
            final b4 b4Var = (b4) g17.b.C(b4.class, bfVar);
            if ((i104 & 112) != 32) {
                z10 = false;
                if ((i104 & 64) != 0 && bfVar.N(k0Var)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            if (i107 != 2048) {
                z11 = false;
                if ((i104 & 4096) != 0 && bfVar.N(h3Var)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            boolean zN2 = ((i103 & 112) == 32) | bfVar.N(dVar3) | z11 | z10;
            Object objBV2 = bfVar.BV();
            if (zN2 || objBV2 == bsVar) {
                objBV2 = new bt(k0Var, h3Var, dVar3, bVar6, (byte) 26);
                bfVar.CQ(objBV2);
            }
            final j jVar2 = (j) objBV2;
            b2 b2VarB = g17.b.B(bfVar);
            boolean zL = bfVar.L(b2VarB);
            Object objBV3 = bfVar.BV();
            if (zL || objBV3 == bsVar) {
                objBV3 = (i87.d) b2VarB.J(i87.d.class, null);
                bfVar.CQ(objBV3);
            }
            final i87.d dVar4 = (i87.d) objBV3;
            final e09.k kVarC4 = b0.c.C4(bfVar);
            final e09.l lVar = (e09.l) g17.b.C(e09.l.class, bfVar);
            boolean zBooleanValue = ((Boolean) bfVar.Q(cq.B)).booleanValue();
            p92.k kVar2 = dVar3.K2;
            boolean zM = bfVar.M(zBooleanValue);
            boolean z13 = true;
            if (i107 != 2048 && ((i104 & 4096) == 0 || !bfVar.N(h3Var))) {
                z13 = false;
            }
            boolean z14 = z13 | zM;
            Object objBV4 = bfVar.BV();
            if (z14 || objBV4 == bsVar) {
                objBV4 = new b1(zBooleanValue, (Object) h3Var, (byte) 9);
                bfVar.CQ(objBV4);
            }
            final e04.d dVar5 = dVar2;
            dq.G(h3Var, wVar, null, false, false, 0.0f, bVar9, kVar2, (g) objBV4, null, false, new k() { // from class: e04.r
                /* JADX WARN: Code duplicated, block: B:112:0x0560  */
                /* JADX WARN: Code duplicated, block: B:128:0x05c3  */
                /* JADX WARN: Code duplicated, block: B:167:0x06b3  */
                /* JADX WARN: Code duplicated, block: B:78:0x03a2  */
                /* JADX WARN: Code duplicated, block: B:80:0x03b6  */
                /* JADX WARN: Code duplicated, block: B:81:0x03c0  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r14v27 */
                /* JADX WARN: Type inference failed for: r14v6, types: [byte] */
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
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    String strB;
                    l79.k kVarC;
                    g82.m mVar3;
                    Object next;
                    Object next2;
                    l0 l0VarB38;
                    d79.bs bsVar2;
                    String strB38;
                    e89.l lVar2;
                    String strC7;
                    String strF;
                    boolean zH;
                    d dVar6 = dVar5;
                    p92.k kVar3 = dVar6.K2;
                    k3 k3Var = dVar6.CL;
                    bk bkVar = dVar6.CM;
                    ChatOptionsBottomSheetDestination chatOptionsBottomSheetDestination = (ChatOptionsBottomSheetDestination) obj;
                    int iIntValue = ((Integer) obj3).intValue();
                    bf bfVar2 = (bf) ((h9.m) obj2);
                    bfVar2.CD(2089661736);
                    l01.m.G((p69.g) g51.r.C(bfVar2, bfVar2.N(dVar6), new x(dVar6, (byte) 0)), bfVar2, 0);
                    h3 h3Var2 = h3Var;
                    if (!(h3Var2.G() instanceof ChatOptionsBottomSheetDestination.McpPromptTemplate)) {
                        dVar6.KB.setValue(null);
                        dVar6.KC.clear();
                    }
                    boolean z15 = chatOptionsBottomSheetDestination instanceof ChatOptionsBottomSheetDestination.Connectors;
                    e62.m mVar4 = mVar;
                    if ((z15 || (chatOptionsBottomSheetDestination instanceof ChatOptionsBottomSheetDestination.McpServerTools) || (chatOptionsBottomSheetDestination instanceof ChatOptionsBottomSheetDestination.McpToolPermission) || (chatOptionsBottomSheetDestination instanceof ChatOptionsBottomSheetDestination.McpSetAllToolsPermission)) && !((f8) mVar4.B.CL).B(dz.KB)) {
                        fx fxVar = new fx();
                        bfVar2.B4();
                        return fxVar;
                    }
                    int iP = zs.P(chatOptionsBottomSheetDestination);
                    b9 b9Var = b9.CF;
                    e73.r rVar2 = rVar;
                    e62.f fVar2 = fVar;
                    p69.g gVar7 = gVar5;
                    i87.d dVar7 = dVar4;
                    p69.b bVar12 = bVar6;
                    p69.j jVar3 = jVar2;
                    g12.s sVar2 = sVar;
                    k0 k0Var2 = k0Var;
                    p69.b bVar13 = bVar;
                    hk hkVar2 = hkVar;
                    q8 q8Var2 = q8Var;
                    p69.b bVar14 = bVar3;
                    p69.b bVar15 = bVar5;
                    e09.l lVar3 = lVar;
                    f52.g gVar8 = gVar3;
                    p69.g gVar9 = gVar6;
                    p69.b bVar16 = bVar10;
                    p51.b2 b2Var = p51.b2.B;
                    d29.n nVar = 0;
                    i9.d dVarG = null;
                    p69.j jVarBQ = null;
                    Object d9Var = null;
                    switch (iP) {
                        case 0:
                            bfVar2.CD(1857732469);
                            bfVar2.B4();
                            break;
                        case 1:
                            bfVar2.CD(1857879131);
                            boolean zN3 = bfVar2.N(dVar6);
                            p69.b bVar17 = bVar8;
                            l01.b.D((p69.g) g51.r.C(bfVar2, zN3 | bfVar2.L(bVar17) | bfVar2.L(rVar2), new g5((Object) dVar6, (Object) bVar17, (Object) rVar2, (byte) 4)), bfVar2, 0);
                            dVar.invoke(bfVar2, 0);
                            if (bVar17.invoke() == e05.b.CN) {
                                strB = ss.M(bfVar2, -1879699372, R.string._0_resource_name_obfuscated_res_0x7f140bfc, bfVar2);
                            } else {
                                bfVar2.CD(-1879697783);
                                strB = e05.d.B((e05.b) bVar17.invoke(), bfVar2);
                                bfVar2.B4();
                            }
                            d9Var = new d9(strB, 0, null, null, null, null, null, false, false, false, null, false, null, null, true, i9.k.G(-684273942, new f(mVar4, fVar2, rVar2, bVar13, bVar14, bVar4, bVar15, str, bVar12, bVar7, bVar17, q8Var2, hkVar2, btVar, gVar, gVar2, k0Var2, tVar, dVar6, h3Var2, bVar16), bfVar2), 131070);
                            bfVar2.B4();
                            break;
                        case 2:
                            bfVar2.CD(-1879649805);
                            d9Var = (fz) bnVar.invoke(bfVar2, 0);
                            bfVar2.B4();
                            break;
                        case 3:
                            bfVar2.CD(-1879644503);
                            if (((e93.b1) rVar2.B).C()) {
                                bfVar2.CD(1860661536);
                                d9Var = e93.q.H(rVar2, (p69.g) g51.r.C(bfVar2, bfVar2.N(h3Var2), new fc(h3Var2, (byte) 2)), bfVar2);
                                bfVar2.B4();
                            } else {
                                bfVar2.CD(1860576782);
                                bfVar2.B4();
                                d9Var = new fx();
                            }
                            bfVar2.B4();
                            break;
                        case 4:
                            bfVar2.CD(-1879633201);
                            if (((e93.b1) rVar2.B).C()) {
                                bfVar2.CD(1861011898);
                                ChatOptionsBottomSheetDestination.TagValues tagValues = (ChatOptionsBottomSheetDestination.TagValues) chatOptionsBottomSheetDestination;
                                String strB39 = tagValues.B38();
                                String name = tagValues.getName();
                                String strC8 = tagValues.C7();
                                boolean zN4 = bfVar2.N(h3Var2);
                                boolean z16 = true;
                                if ((((iIntValue & 14) ^ 6) <= 4 || !bfVar2.N(chatOptionsBottomSheetDestination)) && (iIntValue & 6) != 4) {
                                    z16 = false;
                                }
                                d9Var = e93.q.G(rVar2, strB39, name, strC8, (p69.b) g51.r.C(bfVar2, z16 | zN4, new n(h3Var2, chatOptionsBottomSheetDestination, (byte) 2)), bfVar2);
                                bfVar2.B4();
                            } else {
                                bfVar2.CD(1860926958);
                                bfVar2.B4();
                                d9Var = new fx();
                            }
                            bfVar2.B4();
                            break;
                        case 5:
                            bfVar2.CD(-1879621047);
                            p69.g gVar10 = (p69.g) g51.r.C(bfVar2, bfVar2.N(h3Var2) | bfVar2.L(gVar7), new p(h3Var2, gVar7, (byte) 0));
                            if (dVar7 == null) {
                                bfVar2.CD(1861615963);
                                bfVar2.B4();
                                kVarC = null;
                            } else {
                                bfVar2.CD(1861615964);
                                boolean zN5 = bfVar2.N(h3Var2);
                                int i108 = (iIntValue & 14) ^ 6;
                                boolean z17 = true;
                                if ((i108 <= 4 || !bfVar2.N(chatOptionsBottomSheetDestination)) && (iIntValue & 6) != 4) {
                                    z17 = false;
                                }
                                p69.b bVar18 = (p69.b) g51.r.C(bfVar2, z17 | zN5, new n(h3Var2, chatOptionsBottomSheetDestination, (byte) 3));
                                boolean zN6 = bfVar2.N(h3Var2);
                                boolean z18 = true;
                                if ((i108 <= 4 || !bfVar2.N(chatOptionsBottomSheetDestination)) && (iIntValue & 6) != 4) {
                                    z18 = false;
                                }
                                kVarC = ((i74.x) dVar7).C(bVar18, (p69.b) g51.r.C(bfVar2, bfVar2.L(bVar16) | z18 | zN6, new q(bVar16, h3Var2, chatOptionsBottomSheetDestination, nVar)), bfVar2, 0);
                                bfVar2.B4();
                            }
                            d9Var = rf.C4(fVar2, dVar6, gVar10, kVarC, bfVar2);
                            bfVar2.B4();
                            break;
                        case 6:
                            bfVar2.CD(1862177591);
                            Object objS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141303, bfVar2);
                            if (dVar7 == null) {
                                bfVar2.CD(1862283300);
                                bfVar2.B4();
                            } else {
                                bfVar2.CD(-1879588995);
                                boolean z19 = mVar4.B() != null;
                                boolean zN7 = bfVar2.N(h3Var2) | bfVar2.N(dVar6) | bfVar2.L(fVar2) | bfVar2.L(gVar7) | bfVar2.L(objS);
                                boolean z20 = true;
                                if ((((iIntValue & 14) ^ 6) <= 4 || !bfVar2.N(chatOptionsBottomSheetDestination)) && (iIntValue & 6) != 4) {
                                    z20 = false;
                                }
                                d9Var = ((i74.x) dVar7).B(h3Var2, chatOptionsBottomSheetDestination, z19, (p69.g) g51.r.C(bfVar2, z20 | zN7, new fh(dVar6, fVar2, gVar7, objS, h3Var2, chatOptionsBottomSheetDestination, (byte) 13)), bfVar2, (iIntValue << 3) & 112);
                                bfVar2.B4();
                            }
                            if (d9Var == null) {
                                d9Var = new fx();
                            }
                            bfVar2.B4();
                            break;
                        case 7:
                            bfVar2.CD(-1879566619);
                            if (((Boolean) bVar12.invoke()).booleanValue() || !b4Var.B()) {
                                bfVar2.CD(1863003214);
                                bfVar2.B4();
                                d9Var = new fx();
                            } else {
                                bfVar2.CD(1863099004);
                                d9Var = new d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a28, bfVar2), 0, null, null, null, null, null, false, false, false, null, false, null, null, false, i9.k.G(1443877836, new bs7(gVar4, h3Var2, (byte) 20), bfVar2), 262014);
                                bfVar2.B4();
                            }
                            bfVar2.B4();
                            break;
                        case 8:
                            bfVar2.CD(-1879539552);
                            if (k3Var.D()) {
                                bfVar2.CD(1863931354);
                                d9Var = d73.l.CB(dVar6, (p69.g) g51.r.C(bfVar2, bfVar2.L(jVar3), new hl(jVar3, (byte) 5)), (p69.g) g51.r.C(bfVar2, bfVar2.N(h3Var2), new fc(h3Var2, (byte) 4)), (p69.b) g51.r.C(bfVar2, bfVar2.N(dVar6) | bfVar2.L(bVar12), new fm(dVar6, bVar12, (byte) 13)), bfVar2);
                                bfVar2.B4();
                            } else {
                                bfVar2.CD(1863835502);
                                bfVar2.B4();
                                d9Var = new fx();
                            }
                            bfVar2.B4();
                            break;
                        case 9:
                            bfVar2.CD(1864973915);
                            if (k3Var.D()) {
                                Iterator it = dVar6.NZ().iterator();
                                do {
                                    next = null;
                                    if (it.hasNext()) {
                                        next = it.next();
                                    }
                                    nVar = (d29.n) next;
                                } while (!p70.q.H(((d29.n) next).B, ((ChatOptionsBottomSheetDestination.SkillDetail) chatOptionsBottomSheetDestination).B38()));
                                nVar = (d29.n) next;
                            }
                            if (nVar == 0) {
                                bfVar2.CD(1865072743);
                                if (!(k3Var.D() && dVar6.P2()) && p70.q.H(h3Var2.G(), chatOptionsBottomSheetDestination)) {
                                    bfVar2.CD(-1879486749);
                                    boolean zN8 = bfVar2.N(h3Var2);
                                    boolean z21 = true;
                                    if ((((iIntValue & 14) ^ 6) <= 4 || !bfVar2.N(chatOptionsBottomSheetDestination)) && (iIntValue & 6) != 4) {
                                        z21 = false;
                                    }
                                    h9.j.L(bfVar2, b2Var, (p69.j) g51.r.C(bfVar2, z21 | zN8, new z(h3Var2, chatOptionsBottomSheetDestination, (byte) 0)));
                                } else {
                                    bfVar2.CD(1865509626);
                                }
                                bfVar2.B4();
                                bfVar2.B4();
                            } else {
                                bfVar2.CD(1865634649);
                                e12.g gVarC2 = d73.p.C2(((ChatOptionsBottomSheetDestination.SkillDetail) chatOptionsBottomSheetDestination).B38(), nVar, bfVar2);
                                c6 c6Var = (c6) j3.b.H(new Object[0], (p69.b) g51.r.B(bfVar2, new fw((byte) 9)), bfVar2, 48);
                                boolean zP1 = gVarC2.P1();
                                if (gVarC2.P0() || gVarC2.NZ()) {
                                    bfVar2.CD(1865974471);
                                    mVar3 = new g82.m(3, (Object) null, i9.k.G(-616368007, new d99.d(gVarC2, h3Var2, chatOptionsBottomSheetDestination, c6Var, false, (byte) 10), bfVar2));
                                    bfVar2.B4();
                                } else {
                                    bfVar2.CD(1866492574);
                                    bfVar2.B4();
                                    mVar3 = null;
                                }
                                d9Var = bm.CR(nVar, zP1, mVar3, (p69.b) g51.r.C(bfVar2, bfVar2.L(jVar3) | bfVar2.L(nVar), new fm(jVar3, nVar, (byte) 14)), i9.k.G(1897259470, new gn((Object) chatOptionsBottomSheetDestination, (Object) dVar6, (Object) bVar12, (Object) gVarC2, (Object) nVar, (Object) c6Var, (Object) h3Var2, (byte) 4), bfVar2), bfVar2);
                                bfVar2.B4();
                            }
                            bfVar2.B4();
                            break;
                        case 10:
                            bfVar2.CD(1868433887);
                            d29.n nVar2 = null;
                            if (k3Var.D()) {
                                Iterator it2 = dVar6.NZ().iterator();
                                do {
                                    next2 = null;
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                    }
                                    nVar2 = (d29.n) next2;
                                } while (!p70.q.H(((d29.n) next2).B, ((ChatOptionsBottomSheetDestination.SkillEdit) chatOptionsBottomSheetDestination).B38()));
                                nVar2 = (d29.n) next2;
                            }
                            if (nVar2 == null) {
                                bfVar2.CD(1868516192);
                                if (!(k3Var.D() && dVar6.P2()) && p70.q.H(h3Var2.G(), chatOptionsBottomSheetDestination)) {
                                    bfVar2.CD(-1879379421);
                                    boolean zN9 = bfVar2.N(h3Var2);
                                    boolean z22 = true;
                                    if ((((iIntValue & 14) ^ 6) <= 4 || !bfVar2.N(chatOptionsBottomSheetDestination)) && (iIntValue & 6) != 4) {
                                        z22 = false;
                                    }
                                    h9.j.L(bfVar2, b2Var, (p69.j) g51.r.C(bfVar2, z22 | zN9, new z(h3Var2, chatOptionsBottomSheetDestination, (byte) 1)));
                                } else {
                                    bfVar2.CD(1868836794);
                                }
                                bfVar2.B4();
                                bfVar2.B4();
                            } else {
                                bfVar2.CD(1868978340);
                                e12.w wVarBX = d75.j.BX(((ChatOptionsBottomSheetDestination.SkillEdit) chatOptionsBottomSheetDestination).B38(), nVar2, b15Var, bfVar2);
                                Object objP0 = wVarBX.P0();
                                p69.b bVar19 = (p69.b) g51.r.C(bfVar2, bfVar2.N(objP0), new b49(objP0, false, (byte) 3));
                                Object objP1 = wVarBX.P0();
                                Object objBK = dv.BK(h3Var2, chatOptionsBottomSheetDestination, bVar19, (p69.b) ((p70.m) g51.r.C(bfVar2, bfVar2.N(objP1), new fr(objP1))), null, bfVar2, (iIntValue << 3) & 112, 16);
                                d9Var = n5.CL(nVar2, wVarBX, (p69.b) g51.r.C(bfVar2, bfVar2.L(objBK) | bfVar2.N(wVarBX), new fm(objBK, wVarBX, (byte) 12)), i9.k.G(2049695199, new d89.bt((Object) wVarBX, (Object) h3Var2, (Object) dVar6, (Object) chatOptionsBottomSheetDestination, (byte) 4), bfVar2), i9.k.G(1981924013, new c40(objBK, (byte) 9), bfVar2), bfVar2);
                                bfVar2.B4();
                            }
                            bfVar2.B4();
                            break;
                        case 11:
                            bfVar2.CD(1872021486);
                            l01.b.D((p69.g) g51.r.C(bfVar2, bfVar2.N(dVar6) | bfVar2.L(sVar2), new d50.dq(dVar6, sVar2, (byte) 17)), bfVar2, 0);
                            l01.b.C("account-mcp-tools", (p69.g) g51.r.C(bfVar2, bfVar2.L(mVar4), new z7(mVar4, (byte) 11)), bfVar2, 6);
                            l01.m.G((p69.g) g51.r.C(bfVar2, bfVar2.N(dVar6), new x(dVar6, (byte) 1)), bfVar2, 0);
                            l01.m.G((p69.g) g51.r.C(bfVar2, bfVar2.N(dVar6) | bfVar2.L(sVar2), new d39.l(sVar2, dVar6, (byte) 5)), bfVar2, 0);
                            bz bzVarK = c0.K(bfVar2);
                            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141035, bfVar2);
                            d9Var = new d9(strS, 0, null, new b1(strS, bzVarK, nVar), null, new com.anthropic.claude.chat.bottomsheet.options.c(dVar6, h3Var2, bVar11), null, false, false, false, null, false, null, null, true, i9.k.G(-1975715741, new g0((Object) mVar4, (Object) k0Var2, (Object) sVar2, (Object) dVar6, (Object) h3Var2, (Object) gVar8, (Object) bzVarK, (byte) 7), bfVar2), 130902);
                            bfVar2.B4();
                            break;
                        case 12:
                            bfVar2.CD(1874730886);
                            ChatOptionsBottomSheetDestination.AddFromMcpServer addFromMcpServer = (ChatOptionsBottomSheetDestination.AddFromMcpServer) chatOptionsBottomSheetDestination;
                            d08.c6 c6Var2 = (d08.c6) bkVar.R().get(cz.B(addFromMcpServer.B38()));
                            if (c6Var2 == null) {
                                bfVar2.CD(1874807022);
                                bfVar2.B4();
                            } else {
                                List list = (List) ((cj) sVar2.CH).getValue();
                                if (list == null) {
                                    list = b9Var;
                                }
                                if (bx.BB(c6Var2, list)) {
                                    bfVar2.CD(1874917599);
                                    bfVar2.B4();
                                    d9Var = new fx();
                                } else {
                                    bfVar2.CD(1875163863);
                                    String strB310 = addFromMcpServer.B38();
                                    l01.b.D((p69.g) g51.r.C(bfVar2, bfVar2.L(sVar2) | bfVar2.N(dVar6) | bfVar2.L(strB310), new g5((Object) sVar2, (Object) dVar6, strB310, (byte) 5)), bfVar2, 0);
                                    d9Var = new d9(g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140bf0, new Object[]{f2.D9(bx.BJ(c6Var2), bfVar2)}, bfVar2), 0, null, null, null, null, null, false, false, false, null, false, null, null, false, i9.k.G(1479247752, new bd((Object) k0Var2, (Object) dVar6, (Object) h3Var2, (Object) strB310, (byte) 27), bfVar2), 262014);
                                    bfVar2.B4();
                                }
                            }
                            bfVar2.B4();
                            break;
                        case 13:
                            bfVar2.CD(1876185437);
                            ChatOptionsBottomSheetDestination.McpPromptTemplate mcpPromptTemplate = (ChatOptionsBottomSheetDestination.McpPromptTemplate) chatOptionsBottomSheetDestination;
                            d08.bz bzVarP0 = dVar6.P0(mcpPromptTemplate.B39(), mcpPromptTemplate.B38());
                            if (bzVarP0 == null) {
                                bzVarP0 = null;
                            } else {
                                d08.c6 c6Var3 = (d08.c6) bkVar.R().get(cz.B(mcpPromptTemplate.B39()));
                                if (c6Var3 != null) {
                                    List list2 = (List) ((cj) sVar2.CH).getValue();
                                    if (list2 == null) {
                                        list2 = b9Var;
                                    }
                                    if (bx.BB(c6Var3, list2)) {
                                        bzVarP0 = null;
                                    }
                                }
                            }
                            d9Var = e08.r.B(mcpPromptTemplate, bzVarP0, k0Var2, dVar6, h3Var2, bfVar2, (iIntValue & 14) | 4608);
                            bfVar2.B4();
                            break;
                        case 14:
                            bfVar2.CD(1876648236);
                            hg hgVar = (hg) bVar13.invoke();
                            if (hgVar == null || hgVar.HL()) {
                                bfVar2.CD(1876708593);
                                bfVar2.B4();
                                d9Var = new fx();
                            } else {
                                bfVar2.CD(1876971101);
                                String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140c19, bfVar2);
                                Object objBV5 = bfVar2.BV();
                                Object obj4 = objBV5;
                                if (objBV5 == h9.l.B) {
                                    e92.hl hlVar = hgVar instanceof e92.hl ? (e92.hl) hgVar : null;
                                    kz kzVarD = null;
                                    if (hlVar != null && (l0VarB38 = hlVar.B38()) != null) {
                                        kzVarD = l0VarB38.D();
                                    }
                                    Object objValueOf = Boolean.valueOf(kzVarD == kz.CJ);
                                    bfVar2.CQ(objValueOf);
                                    obj4 = objValueOf;
                                }
                                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                                int iB1 = zs.B1(hgVar);
                                if (iB1 == 0) {
                                    jVarBQ = p1.BQ();
                                } else if (iB1 != 1) {
                                    o80.k.X();
                                    return null;
                                }
                                d9Var = new d9(strS2, 0, null, null, jVarBQ, null, null, false, zBooleanValue2, false, null, false, null, null, true, i9.k.G(297832074, new bd((Object) hgVar, (Object) bVar2, (Object) h3Var2, (Object) kVar, (byte) 28), bfVar2), 130798);
                                bfVar2.B4();
                            }
                            bfVar2.B4();
                            break;
                        case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                            bfVar2.CD(1878438641);
                            e89.m mVar5 = (e89.m) hkVar2.invoke(bfVar2, 0);
                            ArrayList arrayListCZ = p52.b2.CZ((Collection) q8Var2.invoke(bfVar2, 0), p52.v.V(mVar5));
                            int size = arrayListCZ.size();
                            int i109 = 0;
                            do {
                                Object obj5 = null;
                                if (i109 < size) {
                                    obj5 = arrayListCZ.get(i109);
                                    i109++;
                                    ((e89.m) obj5).getClass();
                                }
                                e89.m mVar6 = (e89.m) obj5;
                                bsVar2 = mVar6 != null ? mVar6.F : null;
                                ChatOptionsBottomSheetDestination.ModuleRowPage moduleRowPage = (ChatOptionsBottomSheetDestination.ModuleRowPage) chatOptionsBottomSheetDestination;
                                strB38 = moduleRowPage.B38();
                                lVar2 = null;
                                if (strB38 != null && bsVar2 != null) {
                                    lVar2 = (e89.l) ((LinkedHashMap) bsVar2.C5()).get(strB38);
                                }
                                if (bsVar2 != null || (moduleRowPage.B38() != null && lVar2 == null)) {
                                    bfVar2.CD(1878740767);
                                    bfVar2.B4();
                                    d9Var = new fx();
                                } else {
                                    bfVar2.CD(1879047481);
                                    if (lVar2 == null || (strC7 = lVar2.B()) == null) {
                                        strC7 = bsVar2.C7();
                                    }
                                    d9Var = new d9(strC7, 0, null, new b2((Object) strC7, (Object) mVar6, (Object) mVar5, (Object) h3Var2, (byte) 0), null, null, null, false, false, false, null, false, null, null, true, i9.k.G(-292875765, new bd((Object) lVar2, (Object) chatOptionsBottomSheetDestination, (Object) h3Var2, (Object) bsVar2, (byte) 29), bfVar2), 130934);
                                    bfVar2.B4();
                                }
                                bfVar2.B4();
                                break;
                            } while (!p70.q.H("launch_option", ((ChatOptionsBottomSheetDestination.ModuleRowPage) chatOptionsBottomSheetDestination).PX()));
                            e89.m mVar7 = (e89.m) obj5;
                            if (mVar7 != null) {
                            }
                            ChatOptionsBottomSheetDestination.ModuleRowPage moduleRowPage2 = (ChatOptionsBottomSheetDestination.ModuleRowPage) chatOptionsBottomSheetDestination;
                            strB38 = moduleRowPage2.B38();
                            lVar2 = null;
                            if (strB38 != null) {
                                lVar2 = (e89.l) ((LinkedHashMap) bsVar2.C5()).get(strB38);
                            }
                            if (bsVar2 != null) {
                                bfVar2.CD(1878740767);
                                bfVar2.B4();
                                d9Var = new fx();
                            } else {
                                bfVar2.CD(1878740767);
                                bfVar2.B4();
                                d9Var = new fx();
                            }
                            bfVar2.B4();
                            break;
                        case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                            bfVar2.CD(1881007549);
                            b6 b6Var = (b6) bVar14.invoke();
                            if (b6Var == null || !((Boolean) b6Var.K.getValue()).booleanValue()) {
                                b6Var = null;
                            }
                            if (b6Var == null) {
                                bfVar2.CD(1881085483);
                                bfVar2.B4();
                                d9Var = new fx();
                            } else {
                                bfVar2.CD(1881313674);
                                d9Var = new d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1410fc, bfVar2), 0, null, null, null, null, null, false, false, false, null, false, null, null, true, i9.k.G(-883583604, new c1((Object) b6Var, (Object) h3Var2, (Object) chatOptionsBottomSheetDestination, (byte) 17), bfVar2), 131070);
                                bfVar2.B4();
                            }
                            bfVar2.B4();
                            break;
                        case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                            bfVar2.CD(1882169522);
                            d3 d3Var = (d3) bVar15.invoke();
                            String description = d3Var != null ? d3Var.getDescription() : null;
                            if (description == null) {
                                bfVar2.CD(1882271326);
                                bfVar2.B4();
                                d9Var = new fx();
                            } else {
                                bfVar2.CD(1882527541);
                                l01.b.C("no-linked-computer", (p69.g) g51.r.C(bfVar2, bfVar2.N(dVar6), new b3(dVar6, (byte) 0)), bfVar2, 6);
                                d9Var = new d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1410fc, bfVar2), 0, null, null, null, null, null, false, false, false, null, false, null, null, false, i9.k.G(-1474291443, new d65.b1(description, (Object) d3Var, (Object) lVar3, (Object) jVar, (Object) h3Var2, (byte) 12), bfVar2), 262142);
                                bfVar2.B4();
                            }
                            bfVar2.B4();
                            break;
                        case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                            bfVar2.CD(-1878891379);
                            g21.k kVar4 = lVar3.B;
                            g4.C.getClass();
                            if (g21.p.N(kVar4, g4.L())) {
                                bfVar2.CD(1884017029);
                                d9Var = nr.BQ(kVarC4, p70.q.H(h3Var2.G(), chatOptionsBottomSheetDestination), bfVar2, 0);
                                bfVar2.B4();
                            } else {
                                bfVar2.CD(1883934414);
                                bfVar2.B4();
                                d9Var = new fx();
                            }
                            bfVar2.B4();
                            break;
                        case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                            bfVar2.CD(1884261340);
                            ChatOptionsBottomSheetDestination.McpServerTools mcpServerTools = (ChatOptionsBottomSheetDestination.McpServerTools) chatOptionsBottomSheetDestination;
                            d08.c6 c6Var4 = (d08.c6) bkVar.R().get(cz.B(mcpServerTools.B38()));
                            if (p70.q.H(chatOptionsBottomSheetDestination, h3Var2.M())) {
                                bfVar2.CD(1884545021);
                                l01.b.C("account-mcp-tools", (p69.g) g51.r.C(bfVar2, bfVar2.L(sVar2) | bfVar2.L(mVar4), new d50.dq(sVar2, mVar4, (byte) 18)), bfVar2, 6);
                                bfVar2.B4();
                            } else {
                                bfVar2.CD(1884757402);
                                bfVar2.B4();
                            }
                            if (c6Var4 == null) {
                                bfVar2.CD(1884805235);
                                bfVar2.B4();
                                if (dVar6.CM.Q().C()) {
                                    d9Var = new fx();
                                }
                            } else if (p70.q.H(c6Var4.G, Boolean.FALSE)) {
                                cz czVar = (cz) dVar6.K8.getValue();
                                String str2 = czVar != null ? czVar.B : null;
                                if (str2 != null ? p70.q.H(str2, mcpServerTools.B38()) : false) {
                                    bfVar2.CD(1885158604);
                                    bfVar2.B4();
                                    d9Var = new fx();
                                } else {
                                    bfVar2.CD(1885389120);
                                    String strD9 = f2.D9(bx.BJ(c6Var4), bfVar2);
                                    strF = cw.F(c6Var4, bfVar2);
                                    if (strF == null) {
                                        bfVar2.CD(1885536617);
                                        bfVar2.B4();
                                    } else {
                                        bfVar2.CD(1885536618);
                                        dVarG = i9.k.G(-1307502337, new g8(strF, (byte) 3), bfVar2);
                                        bfVar2.B4();
                                    }
                                    d9Var = new d9(strD9, 0, null, null, dVarG, new b1(c6Var4, dVar6, (byte) 1), null, false, false, false, null, false, null, null, true, i9.k.G(-550634746, new g(mVar4, dVar6, h3Var2, chatOptionsBottomSheetDestination, (byte) 0), bfVar2), 130894);
                                    bfVar2.B4();
                                }
                            } else {
                                bfVar2.CD(1885389120);
                                String strD10 = f2.D9(bx.BJ(c6Var4), bfVar2);
                                strF = cw.F(c6Var4, bfVar2);
                                if (strF == null) {
                                    bfVar2.CD(1885536617);
                                    bfVar2.B4();
                                } else {
                                    bfVar2.CD(1885536618);
                                    dVarG = i9.k.G(-1307502337, new g8(strF, (byte) 3), bfVar2);
                                    bfVar2.B4();
                                }
                                d9Var = new d9(strD10, 0, null, null, dVarG, new b1(c6Var4, dVar6, (byte) 1), null, false, false, false, null, false, null, null, true, i9.k.G(-550634746, new g(mVar4, dVar6, h3Var2, chatOptionsBottomSheetDestination, (byte) 0), bfVar2), 130894);
                                bfVar2.B4();
                            }
                            bfVar2.B4();
                            break;
                        case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                            bfVar2.CD(1886353282);
                            ChatOptionsBottomSheetDestination.McpToolPermission mcpToolPermission = (ChatOptionsBottomSheetDestination.McpToolPermission) chatOptionsBottomSheetDestination;
                            d08.c6 c6Var5 = (d08.c6) bkVar.R().get(cz.B(mcpToolPermission.B38()));
                            c7 c7Var = null;
                            if (c6Var5 != null) {
                                ArrayList arrayListQ = bx.Q(c6Var5);
                                int size2 = arrayListQ.size();
                                int i110 = 0;
                                do {
                                    Object obj6 = null;
                                    if (i110 < size2) {
                                        obj6 = arrayListQ.get(i110);
                                        i110++;
                                        String str3 = ((c7) obj6).H;
                                        String strB311 = mcpToolPermission.B39();
                                        zH = false;
                                        if (str3 != null) {
                                            zH = p70.q.H(str3, strB311);
                                        }
                                    }
                                    c7Var = (c7) obj6;
                                } while (!zH);
                                c7Var = (c7) obj6;
                            }
                            if (c7Var == null) {
                                bfVar2.CD(1886524526);
                                bfVar2.B4();
                            } else {
                                bfVar2.CD(1886618084);
                                d9Var = new d9(bx.K(c7Var), 0, null, new g82.n(new h(c6Var5, c7Var, nVar)), null, null, null, false, false, false, null, false, null, null, false, i9.k.G(1528589605, new c1((Object) c7Var, (Object) mVar4, (Object) h3Var2, (byte) 18), bfVar2), 262134);
                                bfVar2.B4();
                            }
                            bfVar2.B4();
                            break;
                        case 21:
                            bfVar2.CD(1888154165);
                            d08.c6 c6Var6 = (d08.c6) bkVar.R().get(cz.B(((ChatOptionsBottomSheetDestination.McpSetAllToolsPermission) chatOptionsBottomSheetDestination).B38()));
                            if (c6Var6 == null) {
                                bfVar2.CD(1888235726);
                                bfVar2.B4();
                            } else {
                                bfVar2.CD(1888317101);
                                d9Var = new d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141700, bfVar2), 0, null, null, i9.k.G(687511914, new j(c6Var6, nVar), bfVar2), null, null, false, false, false, null, false, null, null, false, i9.k.G(937881766, new g(c6Var6, mVar4, chatOptionsBottomSheetDestination, h3Var2), bfVar2), 262126);
                                bfVar2.B4();
                            }
                            bfVar2.B4();
                            break;
                        case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                            bfVar2.CD(1889463698);
                            c8 c8VarBT = f07.l.BT(kVar3, bfVar2, 0);
                            d9Var = new d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140ffb, bfVar2), 0, null, null, null, new g82.n(new k(c8VarBT, nVar)), null, false, false, false, null, false, null, null, true, i9.k.G(596469891, new l(c8VarBT, h3Var2, nVar), bfVar2), 130910);
                            bfVar2.B4();
                            break;
                        case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                            bfVar2.CD(-1878676188);
                            d08.x xVarB38 = ((ChatOptionsBottomSheetDestination.ConnectorDirectoryDetail) chatOptionsBottomSheetDestination).B38();
                            p69.j jVar4 = (p69.j) g51.r.C(bfVar2, bfVar2.N(h3Var2), new m(h3Var2, (byte) 0));
                            boolean zN10 = bfVar2.N(h3Var2);
                            boolean z23 = true;
                            if ((((iIntValue & 14) ^ 6) <= 4 || !bfVar2.N(chatOptionsBottomSheetDestination)) && (iIntValue & 6) != 4) {
                                z23 = false;
                            }
                            d9Var = bg.B4(xVarB38, kVar3, gVar8, gVar9, jVar4, (p69.b) g51.r.C(bfVar2, z23 | zN10, new n(h3Var2, chatOptionsBottomSheetDestination, (byte) 0)), bfVar2);
                            bfVar2.B4();
                            break;
                        case 24:
                            bfVar2.CD(1891168636);
                            String strM0 = ((ChatOptionsBottomSheetDestination.ConnectorDirectoryDetailById) chatOptionsBottomSheetDestination).M0();
                            boolean z24 = !p70.q.H(chatOptionsBottomSheetDestination, h3Var2.M());
                            p69.j jVar5 = (p69.j) g51.r.C(bfVar2, bfVar2.N(h3Var2), new m(h3Var2, (byte) 1));
                            boolean zN11 = bfVar2.N(h3Var2);
                            boolean z25 = true;
                            if ((((iIntValue & 14) ^ 6) <= 4 || !bfVar2.N(chatOptionsBottomSheetDestination)) && (iIntValue & 6) != 4) {
                                z25 = false;
                            }
                            d9Var = f07.t.BT(strM0, kVar3, gVar8, gVar9, jVar5, z24, (p69.b) g51.r.C(bfVar2, z25 | zN11, new n(h3Var2, chatOptionsBottomSheetDestination, (byte) 1)), bfVar2, 512);
                            bfVar2.B4();
                            break;
                        case 25:
                            bfVar2.CD(-1878636853);
                            ChatOptionsBottomSheetDestination.ConnectorDirectoryNames connectorDirectoryNames = (ChatOptionsBottomSheetDestination.ConnectorDirectoryNames) chatOptionsBottomSheetDestination;
                            d9Var = f07.b3.Z(connectorDirectoryNames.B38(), connectorDirectoryNames.B39(), bfVar2);
                            bfVar2.B4();
                            break;
                        case 26:
                            bfVar2.CD(-1878632277);
                            d9Var = bg.B1(chatOptionsBottomSheetDestination, ((ChatOptionsBottomSheetDestination.ConnectorAccountKind) chatOptionsBottomSheetDestination).B38(), h3Var2, gVar8, gVar9, bfVar2, (iIntValue & 14) | 4104);
                            bfVar2.B4();
                            break;
                        default:
                            throw fq.R(-1879703689, bfVar2);
                    }
                    bfVar2.B4();
                    return d9Var;
                }
            }, bfVar, ((i104 >> 9) & 14) | (i101 & 112) | ((i104 << 6) & 3670016), 0, 1596);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j() { // from class: e04.t
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    int iC4 = h9.j.C2(i39);
                    int iC5 = h9.j.C2(i100);
                    com.anthropic.claude.chat.bottomsheet.options.d.B(mVar, fVar, rVar, bVar, bVar2, kVar, bVar3, bVar4, bVar5, jVar, sVar, bVar6, b15Var, bVar7, bVar8, q8Var, hkVar, str, btVar, gVar, gVar2, k0Var, tVar, h3Var, bVar9, gVar3, bVar10, bnVar, gVar4, gVar5, dVar, wVar, dVar2, (h9.m) obj, iC2, iC3, iC4, iC5);
                    return p51.b2.B;
                }
            };
        }
    }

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
    public static final void C(p69.b bVar, p69.b bVar2, boolean z, h9.m mVar, int i) {
        p69.b bVar3;
        bf bfVar = (bf) mVar;
        bfVar.CG(-100205138);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.G(bfVar, z, i, i))))) {
            c6 c6Var = (c6) j3.b.H(new Object[0], (p69.b) g51.r.B(bfVar, new fw((byte) 8)), bfVar, 48);
            h.B(bfVar, j6.s.CF, z.D(j6.c.CF, false));
            g98.d dVar = g98.d.F.C;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140bee, bfVar);
            if (z) {
                bfVar.CD(-584260421);
                bVar3 = (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new ds6(c6Var, (byte) 26));
                bfVar.Z(false);
            } else {
                bfVar.CD(-584203939);
                bfVar.Z(false);
                bVar3 = bVar;
            }
            f4.B.F(dVar, strS, null, null, false, null, null, null, null, null, null, bVar3, bfVar, 0, 384, 2044);
            bw.B(((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new ds6(c6Var, (byte) 27)), new dn(bVar, bVar2, (byte) 3), null, 0L, null, null, null, null, 0.0f, false, false, false, null, null, bfVar, 0, 0, 131064);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new v(z, bVar, bVar2, i, (byte) 0);
        }
    }
}
