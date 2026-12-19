package com.anthropic.claude.app.main.loggedin;

import b00.q;
import b7.b2;
import c68.b1;
import com.anthropic.claude.app.main.loggedin.BootstrapScreen;
import com.anthropic.claude.app.main.loggedin.LoggedInScreens;
import d2.f1;
import d3.br;
import d37.b5;
import d37.bt;
import d37.cw;
import d37.db;
import d37.f9;
import d38.cl;
import d38.dm;
import d38.f4;
import d38.ff;
import d47.bh;
import d48.b4;
import d48.bm;
import d48.bn;
import d48.bp;
import d48.bw;
import d48.c2;
import d48.c3;
import d48.c4;
import d48.c5;
import d48.c9;
import d48.ch;
import d48.cr;
import d48.d6;
import d48.df;
import d48.x;
import d51.cz;
import d51.d1;
import d54.ld;
import d98.bl6;
import g51.r;
import g66.bg;
import h01.bl;
import h11.cd;
import h14.h0;
import h9.b0;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cs;
import h9.ct;
import i05.d9;
import i36.bj;
import j20.bd;
import j6.w;
import j63.bb;
import j93.b3;
import j93.b7;
import j93.cq;
import j93.d8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k32.dg;
import k51.gc;
import k56.fq;
import k56.h5;
import k56.h7;
import k56.hf;
import k56.jf;
import k56.pq;
import k61.bv;
import k63.d7;
import k67.bc_;
import k67.g8;
import l43.s;
import p52.v;
import p78.t;
import p90.b8;
import p90.b9;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    /* JADX WARN: Code duplicated, block: B:11:0x0056  */
    public static final void B(i9.d dVar, h9.m mVar, int i) {
        boolean zBN;
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1221119739);
        byte b = 0;
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, dVar, i, i))) {
            b4 b4Var = (b4) g17.b.C(b4.class, bfVar);
            if (((Boolean) bfVar.Q(cd.B)).booleanValue()) {
                bfVar.CD(-969992538);
                zBN = bc_.BN(false, bfVar, 1);
                bfVar.Z(false);
            } else {
                bfVar.CD(-4996369);
                bfVar.Z(false);
                zBN = false;
            }
            if (zBN) {
                g21.k kVar = b4Var.B;
                g21.g.C.getClass();
                z = g21.p.N(kVar, g21.g.K());
            }
            d8.B(false, null, i9.k.G(-150247197, new c3(z, dVar, b), bfVar), bfVar, 384, 3);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c4(dVar, i, (byte) 0);
        }
    }

    public static final void C(boolean z, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-2077586494);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            b3 b3Var = j93.b4.B;
            b7 b7Var = j93.b4.D(bfVar).W.B;
            p90.b4 b4VarC = ((g12.j) g17.b.C(g12.j.class, bfVar)).C();
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            b8 b8Var = (b8) objBV;
            boolean zL = bfVar.L(b7Var);
            Object objBV2 = bfVar.BV();
            byte b = 0;
            Object obj = objBV2;
            if (zL || objBV2 == bsVar) {
                List listS = v.S(b7Var.H);
                if (!z) {
                    b9.BF(b8Var, b4VarC, 0, new c9(listS, b), 2);
                }
                bfVar.CQ(listS);
                obj = listS;
            }
            List list = (List) obj;
            if (z) {
                bfVar.CD(599181868);
                boolean zN = bfVar.N(b4VarC) | bfVar.N(list);
                Object objBV3 = bfVar.BV();
                if (zN || objBV3 == bsVar) {
                    objBV3 = new c63.j(b4VarC, list, (p58.f) null, (byte) 22);
                    bfVar.CQ(objBV3);
                }
                h9.j.L(bfVar, list, (p69.j) objBV3);
            } else {
                bfVar.CD(1394839840);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.v(z, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    public static final void D(BootstrapScreen bootstrapScreen, g66.b4 b4Var, l08.j jVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(-108188003);
        int iHB = g51.d.HB(bfVar, jVar, i, g51.d.H7(bfVar, b4Var, i, g51.d.H4(bfVar, bootstrapScreen, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            String str = b4Var.B;
            if ((iHB & 896) != 256) {
                z = false;
                if ((iHB & 512) != 0 && bfVar.N(jVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            if ((iHB & 14) != 4) {
                z8 = false;
                if ((iHB & 8) != 0 && bfVar.N(bootstrapScreen)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z10 = z | z8;
            boolean z11 = true;
            if ((iHB & 112) != 32 && ((iHB & 64) == 0 || !bfVar.N(b4Var))) {
                z11 = false;
            }
            h9.j.L(bfVar, str, (p69.j) r.C(bfVar, z11 | z10, new c(jVar, bootstrapScreen, b4Var)));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new q((Object) bootstrapScreen, (Object) b4Var, (Object) jVar, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c6  */
    public static final void F(p69.b bVar, d48.b7 b7Var, i14.f fVar, com.anthropic.claude.logout.c cVar, g62.c cVar2, h9.m mVar, int i) {
        int i24;
        boolean z;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(997767016);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= (i & 64) == 0 ? bfVar.L(b7Var) : bfVar.N(b7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= 128;
        }
        if ((i & 3072) == 0) {
            i39 |= 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= 8192;
        }
        if (bfVar.C1((i39 & 9363) != 9362, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                fVar = (i14.f) g17.b.C(i14.f.class, bfVar);
                cVar = (com.anthropic.claude.logout.c) g17.b.C(com.anthropic.claude.logout.c.class, bfVar);
                cVar2 = (g62.c) g17.b.C(g62.c.class, bfVar);
                i24 = (-65409) & i39;
            } else {
                bfVar.C4();
                i24 = (-65409) & i39;
            }
            bfVar.B0();
            c6 c6VarBS = h9.j.BS(bVar, bfVar);
            boolean zL = bfVar.L(c6VarBS);
            int i100 = i24 & 112;
            if (i100 != 32) {
                z = false;
                if ((i24 & 64) != 0 && bfVar.N(b7Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z10 = z | zL;
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (z10 || objBV == bsVar) {
                objBV = new b2(b7Var, c6VarBS, (byte) 26);
                bfVar.CQ(objBV);
            }
            h9.j.J(b7Var, (p69.g) objBV, bfVar);
            boolean zN = bfVar.N(fVar);
            if (i100 != 32) {
                z8 = false;
                if ((i24 & 64) != 0 && bfVar.N(b7Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean zN2 = bfVar.N(cVar) | bfVar.L(c6VarBS) | z8 | zN | bfVar.N(cVar2);
            Object objBV2 = bfVar.BV();
            if (zN2 || objBV2 == bsVar) {
                objBV2 = new d48.cd((Object) fVar, (Object) b7Var, (Object) cVar2, (Object) c6VarBS, (Object) cVar, (p58.f) null, (byte) 0);
                bfVar.CQ(objBV2);
            }
            h9.j.L(bfVar, fVar, (p69.j) objBV2);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.h(i, (Object) bVar, (Object) b7Var, (Object) fVar, (Object) cVar, (Object) cVar2, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:96:0x016d  */
    public static final void G(String str, c67.p pVar, p69.b bVar, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final p69.b bVar5, final p69.b bVar6, final p69.g gVar, final p69.b bVar7, final w wVar, h9.m mVar, int i, int i24) {
        boolean z;
        BootstrapScreen.Bootstrapped bootstrapped;
        bf bfVar = (bf) mVar;
        bfVar.CG(1332564295);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(str != null ? new dg(str) : null) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.J(pVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= bfVar.N(bVar3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= bfVar.N(bVar4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i39 |= bfVar.N(bVar5) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i39 |= bfVar.N(bVar6) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i39 |= bfVar.N(gVar) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i39 |= bfVar.N(bVar7) ? 536870912 : 268435456;
        }
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.L(wVar) ? 4 : 2);
        }
        if ((306783379 & i39) == 306783378) {
            z = (i100 & 3) != 2;
        }
        if (bfVar.C1(z, i39 & 1)) {
            final d48.b7 b7Var = (d48.b7) g17.b.C(d48.b7.class, bfVar);
            final bb bbVar = (bb) g17.b.C(bb.class, bfVar);
            final g69.j jVar = (g69.j) g17.b.C(g69.j.class, bfVar);
            final String str2 = ((k32.c) g17.b.C(k32.c.class, bfVar)).B;
            final g53.m mVar2 = (g53.m) g17.b.C(g53.m.class, bfVar);
            final g67.h hVar = (g67.h) g17.b.C(g67.h.class, bfVar);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new bm();
                bfVar.CQ(objBV);
            }
            final bm bmVar = (bm) objBV;
            d45.r rVar = (d45.r) g17.b.C(d45.r.class, bfVar);
            Object objBV2 = bfVar.BV();
            Object obj = objBV2;
            if (objBV2 == bsVar) {
                BootstrapScreen.Bootstrapped bootstrapped2 = null;
                if (str != null) {
                    String str3 = new dg(str).B;
                    d45.q qVar = rVar.D;
                    if (qVar == null || (bootstrapped = qVar.F) == null) {
                        bootstrapped2 = null;
                    } else {
                        boolean zH = p70.q.H(bootstrapped.B, str3);
                        BootstrapScreen.Bootstrapped bootstrapped3 = bootstrapped;
                        if (!zH) {
                            bootstrapped3 = null;
                        }
                        if (bootstrapped3 != null) {
                            d45.q qVar2 = rVar.D;
                            bootstrapped2 = bootstrapped3;
                            if (qVar2 != null) {
                                qVar2.B();
                                bootstrapped2 = bootstrapped3;
                            }
                        } else {
                            bootstrapped2 = null;
                        }
                    }
                }
                bfVar.CQ(bootstrapped2);
                obj = bootstrapped2;
            }
            BootstrapScreen.Bootstrapped bootstrapped4 = (BootstrapScreen.Bootstrapped) obj;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = b5.G(bootstrapped4 != null, bfVar);
            }
            final c6 c6Var = (c6) objBV3;
            boolean z8 = (i39 & 896) == 256;
            Object objBV4 = bfVar.BV();
            if (z8 || objBV4 == bsVar) {
                objBV4 = new c2(c6Var, bVar, (byte) 0);
                bfVar.CQ(objBV4);
            }
            final p69.b bVar8 = (p69.b) objBV4;
            boolean zN = ((i39 & 112) == 32) | bfVar.N(jVar) | bfVar.N(bootstrapped4) | ((i39 & 14) == 4);
            Object objBV5 = bfVar.BV();
            if (zN || objBV5 == bsVar) {
                objBV5 = new br(bootstrapped4, str, pVar, jVar, (byte) 6);
                bfVar.CQ(objBV5);
            }
            p69.b bVar9 = (p69.b) objBV5;
            String strL = l01.b.L(p70.b8.B(BootstrapScreen.class));
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = ch.CG;
                bfVar.CQ(objBV6);
            }
            final l08.j jVarBK = k28.b.BK(strL, true, (p69.b) objBV6, null, null, bVar9, bfVar);
            bj.V(jVarBK, null, bfVar, 0, 3);
            boolean zN2 = bfVar.N(jVarBK) | bfVar.N(b7Var);
            Object objBV7 = bfVar.BV();
            if (zN2 || objBV7 == bsVar) {
                objBV7 = new d(jVarBK, b7Var);
                bfVar.CQ(objBV7);
            }
            F((p69.b) objBV7, b7Var, null, null, null, bfVar, 64);
            k26.b4.F(jVarBK, null, null, i9.k.G(-181901822, new p69.l() { // from class: d48.c8
                /* JADX WARN: Code duplicated, block: B:38:0x012a  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v47 */
                /* JADX WARN: Type inference failed for: r11v1, types: [com.anthropic.claude.app.main.loggedin.BootstrapScreen] */
                /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.Object] */
                /* JADX WARN: Type inference failed for: r1v24 */
                /* JADX WARN: Type inference failed for: r1v54, types: [h9.bf] */
                /* JADX WARN: Type inference failed for: r8v2, types: [h9.bf, h9.m] */
                /* JADX WARN: Type inference failed for: r9v1, types: [com.anthropic.claude.app.main.loggedin.BootstrapScreen, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r9v2, types: [com.anthropic.claude.app.main.loggedin.BootstrapScreen$NeedsBootstrap] */
                /* JADX WARN: Type inference failed for: r9v3 */
                /* JADX WARN: Type inference failed for: r9v4, types: [com.anthropic.claude.app.main.loggedin.BootstrapScreen, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r9v5 */
                /* JADX WARN: Type inference failed for: r9v6 */
                @Override // p69.l
                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    ?? r10;
                    g53.f fVar;
                    g16.b2 b2Var;
                    g53.f fVar2;
                    boolean z10;
                    p51.b2 b2Var2 = p51.b2.B;
                    final g69.j jVar2 = jVar;
                    final l08.j jVar3 = jVarBK;
                    final g53.m mVar3 = mVar2;
                    final String str4 = str2;
                    final b7 b7Var2 = b7Var;
                    g67.h hVar2 = hVar;
                    p69.b bVar10 = bVar4;
                    final p69.b bVar11 = bVar8;
                    final j63.bb bbVar2 = bbVar;
                    final p69.g gVar2 = gVar;
                    final bm bmVar2 = bmVar;
                    final p69.b bVar12 = bVar2;
                    final p69.b bVar13 = bVar3;
                    final j6.w wVar2 = wVar;
                    h9.c6 c6Var2 = c6Var;
                    p69.b bVar14 = bVar5;
                    p69.b bVar15 = bVar6;
                    p69.b bVar16 = bVar7;
                    ?? needsBootstrap = (BootstrapScreen) obj3;
                    h9.m mVar4 = (h9.m) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    if ((iIntValue & 48) == 0) {
                        ?? r2 = (h9.bf) mVar4;
                        iIntValue |= (iIntValue & 64) == 0 ? r2.L(needsBootstrap) : r2.N(needsBootstrap) ? 32 : 16;
                    }
                    ?? r11 = (h9.bf) mVar4;
                    if (!r11.C1((iIntValue & 145) != 144, iIntValue & 1)) {
                        r11.C4();
                        return b2Var2;
                    }
                    Object objBV8 = r11.BV();
                    Object obj6 = h9.l.B;
                    if (objBV8 == obj6) {
                        objBV8 = new d47.cg((byte) 28);
                        r11.CQ(objBV8);
                    }
                    dl dlVar = (dl) l01.b.Q(p70.b8.B(dl.class), l01.b.L(p70.b8.B(dl.class)), null, (p69.g) objBV8, r11, 4);
                    g16.b2 b2Var3 = (g16.b2) r11.Q(g17.b.B);
                    String strKV = needsBootstrap.KV();
                    if (strKV == null) {
                        r11.CD(1212087348);
                        r11.Z(false);
                    } else {
                        r11.CD(1212087349);
                        d45.cf.K(strKV, bbVar2, hVar2, r11, 64, 0);
                        r11.Z(false);
                    }
                    g66.b4 b4VarD = jVar2.D(needsBootstrap.GW());
                    if (b4VarD != null) {
                        r11.CD(1212296506);
                        String str5 = ((k32.dg) b4VarD.C).B;
                        String strKV2 = needsBootstrap.KV();
                        if (!(strKV2 != null ? p70.q.H(str5, strKV2) : false)) {
                            r11.CD(1212354166);
                            com.anthropic.claude.app.main.loggedin.m.D(needsBootstrap, b4VarD, jVar3, r11, (iIntValue >> 3) & 14);
                            r11.Z(false);
                            r11.Z(false);
                            return b2Var2;
                        }
                        r11.CD(1212486784);
                        r11.Z(false);
                        if ((iIntValue & 112) != 32) {
                            z10 = false;
                            if ((iIntValue & 64) != 0 && r11.N(needsBootstrap)) {
                                z10 = true;
                            }
                        } else {
                            z10 = true;
                        }
                        boolean zN3 = r11.N(b4VarD) | z10;
                        Object objBV9 = r11.BV();
                        if (zN3 || objBV9 == obj6) {
                            objBV9 = new d47.bh(needsBootstrap, b4VarD, (byte) 16);
                            r11.CQ(objBV9);
                        }
                        h9.j.R((p69.b) objBV9, r11);
                        r11.Z(false);
                    } else {
                        r11.CD(1212671296);
                        r11.Z(false);
                    }
                    if (needsBootstrap instanceof BootstrapScreen.Bootstrapped) {
                        g16.b bVar17 = g16.b.H;
                        bVar17.getClass();
                        String strConcat = "AccountScope:".concat(str4);
                        synchronized (mVar3.V) {
                            g16.b4 b4VarN = mVar3.B.N(bVar17, strConcat);
                            if (b4VarN == null) {
                                b4VarN = null;
                            }
                            fVar = b4VarN != null ? new g53.f(b4VarN) : null;
                        }
                        g16.b2 b2Var4 = fVar != null ? fVar.B : null;
                        if (b2Var4 == null) {
                            b2Var4 = null;
                        }
                        if (b2Var4 == b2Var3 && (b2Var = dlVar.CF) != null) {
                            BootstrapScreen.Bootstrapped bootstrapped5 = (BootstrapScreen.Bootstrapped) needsBootstrap;
                            String str6 = bootstrapped5.B;
                            g16.b9 b9Var = g16.b9.H;
                            b9Var.getClass();
                            String str7 = "UserScope:" + str4 + ":" + str6;
                            synchronized (mVar3.V) {
                                g16.b4 b4VarN2 = mVar3.B.N(b9Var, str7);
                                if (b4VarN2 == null) {
                                    b4VarN2 = null;
                                }
                                fVar2 = b4VarN2 != null ? new g53.f(b4VarN2) : null;
                            }
                            g16.b2 b2Var5 = fVar2 != null ? fVar2.B : null;
                            if (b2Var5 == null) {
                                b2Var5 = null;
                            }
                            if (b2Var != b2Var5) {
                                r11.CD(1213164506);
                                com.anthropic.claude.app.main.loggedin.m.M(bootstrapped5, jVar2.B(), jVar3, r11, ((iIntValue >> 3) & 14) | 8);
                                r11.Z(false);
                                return b2Var2;
                            }
                        }
                    }
                    r11.CD(1213293280);
                    r11.Z(false);
                    if (needsBootstrap instanceof BootstrapScreen.NeedsBootstrap) {
                        r11.CD(1286079790);
                        r11.Z(false);
                        r10 = needsBootstrap;
                    } else {
                        r11.CD(1213849792);
                        BootstrapScreen.Bootstrapped bootstrapped6 = (BootstrapScreen.Bootstrapped) needsBootstrap;
                        String str8 = bootstrapped6.B;
                        b7Var2.getClass();
                        h9.bs bsVar2 = h9.bs.CL;
                        d47.bh bhVar = new d47.bh(b7Var2, str8, (byte) 11);
                        f75.q qVar3 = h9.dl.B;
                        h9.b3 b3Var = new h9.b3(bsVar2, bhVar);
                        boolean zContains = hVar2.D.C().contains(new k32.dg(bootstrapped6.B));
                        boolean zL = r11.L(bootstrapped6.B);
                        Object objBV10 = r11.BV();
                        if (zL || objBV10 == obj6) {
                            objBV10 = Boolean.valueOf(zContains);
                            r11.CQ(objBV10);
                        }
                        boolean zBooleanValue = ((Boolean) objBV10).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) b3Var.getValue()).booleanValue();
                        boolean z11 = dlVar.CF != null;
                        if (!zBooleanValue2 || (!z11 && zBooleanValue && zContains)) {
                            g59.b1 b1Var = g59.b1.B;
                            g59.b1.C("Bootstrapped screen needs reinit", new g59.b2[0], "Log");
                            needsBootstrap = new BootstrapScreen.NeedsBootstrap(bootstrapped6.B, bootstrapped6.C);
                            needsBootstrap.CF = bootstrapped6.CF;
                        }
                        r11.Z(false);
                        r10 = needsBootstrap;
                    }
                    if (r10 instanceof BootstrapScreen.NeedsBootstrap) {
                        r11.CD(1215322416);
                        x xVar = (x) g17.b.C(x.class, r11);
                        String str9 = ((BootstrapScreen.NeedsBootstrap) r10).B;
                        xVar.getClass();
                        r11.CD(1230047913);
                        if (str9 != null) {
                            r11.CD(960042118);
                            cz.J(str4, str9, null, r11, 0);
                        } else {
                            r11.CD(-303406791);
                        }
                        r11.Z(false);
                        r11.Z(false);
                        final ?? r12 = r10;
                        g45.b9.C(3126, r11, i9.k.G(513603071, new p69.j() { // from class: d48.bq
                            @Override // p69.j
                            public final Object invoke(Object obj7, Object obj8) {
                                h9.m mVar5 = (h9.m) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                h9.bf bfVar2 = (h9.bf) mVar5;
                                if (bfVar2.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                    BootstrapScreen bootstrapScreen = r12;
                                    String str10 = ((BootstrapScreen.NeedsBootstrap) bootstrapScreen).B;
                                    boolean zN4 = bfVar2.N(bootstrapScreen);
                                    b7 b7Var3 = b7Var2;
                                    boolean zN5 = zN4 | bfVar2.N(b7Var3);
                                    p69.g gVar3 = gVar2;
                                    boolean zL2 = zN5 | bfVar2.L(gVar3);
                                    p69.b bVar18 = bVar11;
                                    boolean zL3 = zL2 | bfVar2.L(bVar18);
                                    bm bmVar3 = bmVar2;
                                    boolean zN6 = zL3 | bfVar2.N(bmVar3);
                                    l08.j jVar4 = jVar3;
                                    boolean zN7 = zN6 | bfVar2.N(jVar4);
                                    g69.j jVar5 = jVar2;
                                    boolean zN8 = zN7 | bfVar2.N(jVar5);
                                    Object objBV11 = bfVar2.BV();
                                    h9.bs bsVar3 = h9.l.B;
                                    if (zN8 || objBV11 == bsVar3) {
                                        objBV11 = new com.anthropic.claude.app.main.loggedin.f(bootstrapScreen, b7Var3, gVar3, bVar18, bmVar3, jVar4, jVar5);
                                        bfVar2.CQ(objBV11);
                                    }
                                    p69.g gVar4 = (p69.g) objBV11;
                                    boolean zN9 = bfVar2.N(bmVar3) | bfVar2.N(bootstrapScreen);
                                    p69.b bVar19 = bVar12;
                                    boolean zL4 = zN9 | bfVar2.L(bVar19);
                                    j63.bb bbVar3 = bbVar2;
                                    boolean zN10 = zL4 | bfVar2.N(bbVar3) | bfVar2.N(jVar4) | bfVar2.N(jVar5);
                                    String str11 = str4;
                                    boolean zL5 = zN10 | bfVar2.L(str11);
                                    g53.m mVar6 = mVar3;
                                    boolean zN11 = bfVar2.N(mVar6) | zL5;
                                    Object objBV12 = bfVar2.BV();
                                    if (zN11 || objBV12 == bsVar3) {
                                        objBV12 = new com.anthropic.claude.app.main.loggedin.g(bmVar3, bootstrapScreen, bVar19, bbVar3, jVar4, jVar5, str11, mVar6);
                                        bfVar2.CQ(objBV12);
                                    }
                                    p69.g gVar5 = (p69.g) objBV12;
                                    boolean zN12 = bfVar2.N(bbVar3) | bfVar2.N(jVar4) | bfVar2.N(bootstrapScreen) | bfVar2.L(str11) | bfVar2.N(jVar5) | bfVar2.N(mVar6);
                                    Object objBV13 = bfVar2.BV();
                                    if (zN12 || objBV13 == bsVar3) {
                                        objBV13 = new com.anthropic.claude.app.main.loggedin.h(bbVar3, jVar4, bootstrapScreen, str11, jVar5, mVar6);
                                        bfVar2.CQ(objBV13);
                                    }
                                    d45.cf.F(str10, gVar4, gVar5, (p69.g) objBV13, bVar19, bVar13, bVar18, wVar2, null, null, 0.0f, bfVar2, 0, 0, 1792);
                                } else {
                                    bfVar2.C4();
                                }
                                return p51.b2.B;
                            }
                        }, r11), null, "LoadingApp");
                        r11.Z(false);
                        return b2Var2;
                    }
                    r11.CD(1218772654);
                    boolean zL2 = r11.L(bVar10) | r11.L(bVar11);
                    Object objBV11 = r11.BV();
                    if (zL2 || objBV11 == obj6) {
                        objBV11 = new c72.l(bVar10, c6Var2, bVar11, null, (byte) 2);
                        r11.CQ(objBV11);
                    }
                    h9.j.L(r11, b2Var2, (p69.j) objBV11);
                    String str10 = ((BootstrapScreen.Bootstrapped) r10).B;
                    g66.bh bhVar2 = (g66.bh) g17.b.C(g66.bh.class, r11);
                    boolean zL3 = r11.L(bhVar2) | r11.L(str10);
                    Object objBV12 = r11.BV();
                    if (zL3 || objBV12 == obj6) {
                        objBV12 = (g66.bg) d37.b5.N(str10, bhVar2.B);
                        r11.CQ(objBV12);
                    }
                    g66.bg bgVar = (g66.bg) objBV12;
                    boolean zN4 = r11.N(jVar3) | r11.N(r10) | r11.N(jVar2);
                    Object objBV13 = r11.BV();
                    if (zN4 || objBV13 == obj6) {
                        objBV13 = new com.anthropic.claude.app.main.loggedin.j(jVar3, r10, jVar2);
                        r11.CQ(objBV13);
                    }
                    com.anthropic.claude.app.main.loggedin.m.R(bgVar, (p69.g) objBV13, i9.k.G(-1308277517, new d44.cv(bVar14, dlVar, (Object) r10, bVar15, bVar16, bVar13, wVar2, (byte) 1), r11), r11, 384);
                    r11.Z(false);
                    return b2Var2;
                }
            }, bfVar), bfVar, 3072, 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.ct(str, pVar, bVar, bVar2, bVar3, bVar4, bVar5, bVar6, gVar, bVar7, wVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    public static final void H(final c67.p pVar, final p69.g gVar, final p69.b bVar, final w wVar, bg bgVar, h80.c3 c3Var, com.anthropic.claude.logout.c cVar, df dfVar, g21.k kVar, i36.b7 b7Var, dm dmVar, cz czVar, g33.n nVar, g56.b9 b9Var, g67.w wVar2, b1 b1Var, d51.h hVar, h9.m mVar, int i, int i24) {
        boolean z;
        bg bgVar2 = bgVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-283795402);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.J(pVar.ordinal()) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.L(wVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= 8192;
        }
        if ((i & 196608) == 0) {
            i39 |= 65536;
        }
        if ((i & 1572864) == 0) {
            i39 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i39 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i39 |= 33554432;
        }
        if ((805306368 & i) == 0) {
            i39 |= 268435456;
        }
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | 2;
        }
        if ((i24 & 48) == 0) {
            i100 |= 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= 1024;
        }
        if ((i24 & 24576) == 0) {
            i100 |= 8192;
        }
        if ((196608 & i24) == 0) {
            i100 |= 65536;
        }
        if ((i24 & 1572864) == 0) {
            i100 |= 524288;
        }
        if ((306783379 & i39) == 306783378) {
            z = (i100 & 599187) != 599186;
        }
        if (bfVar.C1(z, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                bgVar2 = (bg) g17.b.C(bg.class, bfVar);
                c3Var = (h80.c3) g17.b.C(h80.c3.class, bfVar);
                cVar = (com.anthropic.claude.logout.c) g17.b.C(com.anthropic.claude.logout.c.class, bfVar);
                dfVar = (df) g17.b.C(df.class, bfVar);
                kVar = (g21.k) g17.b.C(g21.k.class, bfVar);
                b7Var = (i36.b7) g17.b.C(i36.b7.class, bfVar);
                dmVar = (dm) g17.b.C(dm.class, bfVar);
                czVar = (cz) g17.b.C(cz.class, bfVar);
                nVar = (g33.n) g17.b.C(g33.n.class, bfVar);
                b9Var = (g56.b9) g17.b.C(g56.b9.class, bfVar);
                wVar2 = (g67.w) g17.b.C(g67.w.class, bfVar);
                b1Var = (b1) g17.b.C(b1.class, bfVar);
                hVar = (d51.h) g17.b.C(d51.h.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            final b8 b8Var = (b8) objBV;
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            boolean zL = bfVar.L(b2Var);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new d37.d(b2Var, (byte) 2);
                bfVar.CQ(objBV2);
            }
            p69.g gVar2 = (p69.g) objBV2;
            cz czVar2 = czVar;
            boolean zL2 = bfVar.L(bgVar2.D) | bfVar.L(czVar2) | bfVar.L(bgVar2.F);
            Object objBV3 = bfVar.BV();
            if (zL2 || objBV3 == bsVar) {
                objBV3 = new d1(czVar2, new d37.m(nVar, b9Var, bgVar2, wVar2, b1Var, (byte) 1));
                bfVar.CQ(objBV3);
            }
            final cz czVar3 = (cz) objBV3;
            g21.k kVar2 = kVar;
            boolean zN = bfVar.N(kVar2) | bfVar.L(bgVar2) | bfVar.N(b1Var) | bfVar.N(czVar2) | bfVar.L(gVar2) | bfVar.N(b8Var) | bfVar.N(hVar);
            Object objBV4 = bfVar.BV();
            if (zN || objBV4 == bsVar) {
                objBV4 = new cw(kVar2, bgVar2, b1Var, czVar, gVar2, b8Var, hVar, (byte) 1);
                bfVar.CQ(objBV4);
            }
            p69.b bVar2 = (p69.b) objBV4;
            String strL = l01.b.L(p70.b8.B(LoggedInScreens.class));
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = ch.CH;
                bfVar.CQ(objBV5);
            }
            final l08.j jVarBK = k28.b.BK(strL, true, (p69.b) objBV5, null, null, bVar2, bfVar);
            byte b = 0;
            bj.V(jVarBK, null, bfVar, 0, 3);
            boolean zN2 = bfVar.N(jVarBK) | bfVar.L(bgVar2) | bfVar.N(kVar2);
            Object objBV6 = bfVar.BV();
            if (zN2 || objBV6 == bsVar) {
                objBV6 = new b00.j((Object) jVarBK, (Object) bgVar2, (Object) kVar2, (byte) 14);
                bfVar.CQ(objBV6);
            }
            l01.b.Q(p70.b8.B(d48.p.class), l01.b.L(p70.b8.B(d48.p.class)), null, (p69.g) objBV6, bfVar, 4);
            boolean z8 = !p70.q.H(l01.b.K(jVarBK), LoggedInScreens.ClaudeApp.INSTANCE);
            Boolean boolValueOf = Boolean.valueOf(z8);
            dm dmVar2 = dmVar;
            boolean zN3 = bfVar.N(dmVar2) | bfVar.M(z8);
            Object objBV7 = bfVar.BV();
            if (zN3 || objBV7 == bsVar) {
                objBV7 = new b7.b1((Object) dmVar2, z8, (byte) 2);
                bfVar.CQ(objBV7);
            }
            h47.d.Q(boolValueOf, null, (p69.g) objBV7, bfVar, 0, 2);
            N(null, null, bfVar, 0);
            Object[] objArr = new Object[0];
            Object objBV8 = bfVar.BV();
            if (objBV8 == bsVar) {
                objBV8 = new db((byte) 25);
                bfVar.CQ(objBV8);
            }
            final c6 c6Var = (c6) j3.b.H(objArr, (p69.b) objBV8, bfVar, 48);
            Object objBV9 = bfVar.BV();
            if (objBV9 == bsVar) {
                objBV9 = new bw(b);
                bfVar.CQ(objBV9);
            }
            final h80.c3 c3Var2 = c3Var;
            final i36.b7 b7Var2 = b7Var;
            final bg bgVar3 = bgVar2;
            final g21.k kVar3 = kVar;
            final com.anthropic.claude.logout.c cVar2 = cVar;
            final df dfVar2 = dfVar;
            k26.b4.F(jVarBK, null, s.G(null, (p69.l) objBV9, 3), i9.k.G(-397217941, new p69.l() { // from class: d48.bx
                @Override // p69.l
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    LoggedInScreens loggedInScreens = (LoggedInScreens) obj2;
                    h9.m mVar2 = (h9.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= (iIntValue & 64) == 0 ? ((h9.bf) mVar2).L(loggedInScreens) : ((h9.bf) mVar2).N(loggedInScreens) ? 32 : 16;
                    }
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    boolean zC1 = bfVar2.C1((iIntValue & 145) != 144, iIntValue & 1);
                    p51.b2 b2Var2 = p51.b2.B;
                    if (!zC1) {
                        bfVar2.C4();
                        return b2Var2;
                    }
                    LoggedInScreens.AccountVerification accountVerification = LoggedInScreens.AccountVerification.INSTANCE;
                    byte b44 = 0;
                    boolean z10 = false;
                    if (loggedInScreens.equals(accountVerification) || loggedInScreens.equals(LoggedInScreens.Onboarding.INSTANCE) || loggedInScreens.equals(LoggedInScreens.PlansAfterReturn.INSTANCE) || loggedInScreens.equals(LoggedInScreens.AgeVerification.INSTANCE)) {
                        bfVar2.CD(525658008);
                        g45.b8.C(bfVar2, 6);
                        bfVar2.Z(false);
                    } else {
                        if (!loggedInScreens.equals(LoggedInScreens.ClaudeApp.INSTANCE)) {
                            throw d37.b5.W(525649123, false, bfVar2);
                        }
                        bfVar2.CD(525662319);
                        bfVar2.Z(false);
                    }
                    boolean zEquals = loggedInScreens.equals(accountVerification);
                    l08.j jVar = jVarBK;
                    h80.c3 c3Var3 = c3Var2;
                    p90.b8 b8Var2 = b8Var;
                    j6.w wVar3 = wVar;
                    g66.bg bgVar4 = bgVar3;
                    g21.k kVar4 = kVar3;
                    if (zEquals) {
                        bfVar2.CD(525665911);
                        com.anthropic.claude.app.main.loggedin.m.B(i9.k.G(-1435770681, new d45.cp(c3Var3, b8Var2, bgVar4, kVar4, jVar, wVar3), bfVar2), bfVar2, 6);
                        bfVar2.Z(false);
                        return b2Var2;
                    }
                    boolean zEquals2 = loggedInScreens.equals(LoggedInScreens.Onboarding.INSTANCE);
                    h9.c6 c6Var2 = c6Var;
                    h9.bs bsVar2 = h9.l.B;
                    if (zEquals2 || loggedInScreens.equals(LoggedInScreens.PlansAfterReturn.INSTANCE)) {
                        bfVar2.CD(525698977);
                        h9.b7 b7Var3 = j93.d8.F;
                        j93.b3 b3Var = j93.b4.B;
                        j93.b9 b9VarD = j93.b4.D(bfVar2);
                        if (b9VarD.J.B != 1) {
                            b9VarD = b9VarD.G(1, 2);
                        }
                        h9.cs csVarB = b7Var3.B(b9VarD);
                        h9.b7 b7Var4 = h01.bw.B;
                        Object objBV10 = bfVar2.BV();
                        if (objBV10 == bsVar2) {
                            objBV10 = new d37.db((byte) 26);
                            bfVar2.CQ(objBV10);
                        }
                        h9.j.D(new h9.cs[]{csVarB, b7Var4.B((p69.b) objBV10)}, i9.k.G(-1444736173, new c0(loggedInScreens, bgVar4, kVar4, c6Var2, jVar, pVar, wVar3, c3Var3, cVar2, gVar, czVar3, (byte) 0), bfVar2), bfVar2, 48);
                        bfVar2.Z(false);
                        return b2Var2;
                    }
                    if (!loggedInScreens.equals(LoggedInScreens.AgeVerification.INSTANCE)) {
                        if (!loggedInScreens.equals(LoggedInScreens.ClaudeApp.INSTANCE)) {
                            throw d37.b5.W(525666748, false, bfVar2);
                        }
                        bfVar2.CD(-881521997);
                        g45.b9.C(3126, bfVar2, i9.k.G(-483543583, new c1(dfVar2, bVar, wVar3, b44), bfVar2), null, "ClaudeApp");
                        boolean zL3 = bfVar2.L(c6Var2);
                        i36.b7 b7Var5 = b7Var2;
                        boolean zN4 = zL3 | bfVar2.N(b7Var5);
                        Object objBV11 = bfVar2.BV();
                        Object obj5 = objBV11;
                        if (zN4 || objBV11 == bsVar2) {
                            c69.g gVar3 = new c69.g(c6Var2, b7Var5, z10 ? 1 : 0, (byte) 7);
                            bfVar2.CQ(gVar3);
                            obj5 = gVar3;
                        }
                        h9.j.L(bfVar2, b2Var2, (p69.j) obj5);
                        bfVar2.Z(false);
                        return b2Var2;
                    }
                    bfVar2.CD(525739296);
                    boolean zN5 = bfVar2.N(jVar);
                    Object objBV12 = bfVar2.BV();
                    Object obj6 = objBV12;
                    if (zN5 || objBV12 == bsVar2) {
                        d47.bx bxVar = new d47.bx(jVar, (byte) 2);
                        bfVar2.CQ(bxVar);
                        obj6 = bxVar;
                    }
                    p69.b bVar3 = (p69.b) obj6;
                    boolean zN6 = bfVar2.N(b8Var2) | bfVar2.N(c3Var3);
                    Object objBV13 = bfVar2.BV();
                    Object obj7 = objBV13;
                    if (zN6 || objBV13 == bsVar2) {
                        d47.bh bhVar = new d47.bh(b8Var2, c3Var3, (byte) 13);
                        bfVar2.CQ(bhVar);
                        obj7 = bhVar;
                    }
                    q67.f.C(0, bfVar2, wVar3, bVar3, (p69.b) obj7);
                    bfVar2.Z(false);
                    return b2Var2;
                }
            }, bfVar), bfVar, 3072, 2);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bl6(pVar, gVar, bVar, wVar, bgVar2, c3Var, cVar, dfVar, kVar, b7Var, dmVar, czVar, nVar, b9Var, wVar2, b1Var, hVar, i, i24);
        }
    }

    public static final void J(g12.j jVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1304145427);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                jVar = (g12.j) g17.b.C(g12.j.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            bfVar.CD(-846692020);
            g16.b2 b2VarB = g17.b.B(bfVar);
            boolean zL = bfVar.L(b2VarB);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = (f4) b2VarB.J(f4.class, null);
                bfVar.CQ(objBV);
            }
            f4 f4Var = (f4) objBV;
            bfVar.Z(false);
            boolean zN = bfVar.N(f4Var) | bfVar.N(jVar);
            Object objBV2 = bfVar.BV();
            if (zN || objBV2 == bsVar) {
                objBV2 = new c63.j(f4Var, jVar, (p58.f) null, (byte) 23);
                bfVar.CQ(objBV2);
            }
            h9.j.L(bfVar, f4Var, (p69.j) objBV2);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.c(jVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cf  */
    public static final void K(i9.d dVar, h9.m mVar, int i) {
        boolean zBooleanValue;
        Object next;
        bf bfVar = (bf) mVar;
        bfVar.CG(1018971023);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | (bfVar.N(dVar) ? 4 : 2);
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            final b4 b4Var = (b4) g17.b.C(b4.class, bfVar);
            g21.k kVar = (g21.k) g17.b.C(g21.k.class, bfVar);
            b1 b1Var = (b1) g17.b.C(b1.class, bfVar);
            x xVar = (x) g17.b.C(x.class, bfVar);
            f86.k kVar2 = (f86.k) g17.b.C(f86.k.class, bfVar);
            final byte b = 0;
            if (((g20.b) g17.b.C(g20.b.class, bfVar)).B(d01.c.WORDS_ON_DEVICE)) {
                bfVar.CD(-662623789);
            } else {
                bfVar.CD(-21375767);
                k56.q.C(0, 1, false, bfVar);
            }
            bfVar.Z(false);
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            boolean zL = bfVar.L(b2Var);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = (j58.b) b2Var.J(j58.b.class, null);
                bfVar.CQ(objBV);
            }
            j58.b bVar = (j58.b) objBV;
            int i39 = 0;
            if (bVar != null) {
                j22.v vVar = (j22.v) bVar;
                j22.s sVar = vVar.B;
                g21.k kVar3 = sVar.B;
                bd.C.getClass();
                if (g21.p.N(kVar3, bd.X())) {
                    j22.r rVarB = vVar.B();
                    if (rVarB == null || (i39 = rVarB.CG) == 0) {
                        i39 = 2;
                        if (!sVar.C.C()) {
                            i39 = 1;
                        }
                    }
                } else {
                    i39 = 1;
                }
            }
            h5 h5Var = (h5) bfVar.Q(h7.F);
            final boolean zBooleanValue2 = ((Boolean) bfVar.Q(cq.B)).booleanValue();
            if (zBooleanValue2) {
                bfVar.CD(-662196831);
                bfVar.Z(false);
                zBooleanValue = false;
            } else {
                bfVar.CD(-21360850);
                boolean zL2 = bfVar.L(b4Var);
                Object objBV2 = bfVar.BV();
                if (zL2 || objBV2 == bsVar) {
                    objBV2 = new j3.n(new b76.bg((byte) 8), new b66.f(b4Var, (byte) 18));
                    bfVar.CQ(objBV2);
                }
                p70.b2 b2Var2 = new p70.b2();
                bfVar.C8(1135504850, "expressiveTopBar");
                zBooleanValue = ((Boolean) j3.b.G(new Object[]{b4Var}, (j3.m) objBV2, new bh(b4Var, b2Var2, (byte) 15), bfVar, 0)).booleanValue();
                bfVar.Z(false);
                if (zBooleanValue) {
                    bfVar.CD(1135509353);
                    Object objBV3 = bfVar.BV();
                    if (objBV3 == bsVar) {
                        objBV3 = Boolean.valueOf(b2Var2.CF);
                        bfVar.CQ(objBV3);
                    }
                    C(((Boolean) objBV3).booleanValue(), bfVar, 6);
                } else {
                    bfVar.CD(841104432);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            }
            boolean zF = kVar2.F();
            k34.b bVar2 = k34.b.Chat;
            k34.b bVar3 = k34.b.Session;
            k34.b bVar4 = bVar3;
            if (!zF) {
                bVar4 = bVar2;
            }
            h9.b7 b7Var = d8.F;
            b3 b3Var = j93.b4.B;
            j93.b9 b9VarD = j93.b4.D(bfVar);
            if (i39 != 0) {
                j93.b9 b9VarG = b9VarD;
                if (b9VarD.J.B != i39) {
                    b9VarG = b9VarD.G(i39, 2);
                }
                if (b9VarG != null) {
                    b9VarD = b9VarG;
                }
            }
            cs csVarB = b7Var.B(b9VarD);
            cs csVarB2 = k34.c.B.B(bVar4);
            cs csVarB3 = k34.c.C.B(bVar4);
            b0 b0Var = k34.c.D;
            k34.b bVar5 = bVar3;
            if (!kVar2.G()) {
                bVar5 = bVar2;
            }
            cs csVarB4 = b0Var.B(bVar5);
            b0 b0Var2 = k34.c.F;
            if (kVar2.G()) {
                g21.k kVar4 = kVar2.B;
                f86.c.C.getClass();
                if (g21.p.C(kVar4, f86.c.S()) || !kVar2.F()) {
                    bVar3 = bVar2;
                }
            } else {
                bVar3 = bVar2;
            }
            cs csVarB5 = b0Var2.B(bVar3);
            h9.b7 b7Var2 = bl.C;
            boolean zL3 = bfVar.L(b1Var);
            Object objBV4 = bfVar.BV();
            if (zL3 || objBV4 == bsVar) {
                objBV4 = new d48.c6(b1Var, b);
                bfVar.CQ(objBV4);
            }
            cs csVarB6 = b7Var2.B((p69.g) objBV4);
            h9.b7 b7Var3 = hf.B;
            boolean zL4 = bfVar.L(b2Var);
            Object objBV5 = bfVar.BV();
            if (zL4 || objBV5 == bsVar) {
                objBV5 = (ld) b2Var.J(ld.class, null);
                bfVar.CQ(objBV5);
            }
            cs csVarB7 = b7Var3.B((ld) objBV5);
            h9.b7 b7Var4 = bv.B;
            boolean zL5 = bfVar.L(b2Var);
            Object objBV6 = bfVar.BV();
            if (zL5 || objBV6 == bsVar) {
                objBV6 = (j21.d) b2Var.J(j21.d.class, null);
                bfVar.CQ(objBV6);
            }
            j21.d dVar2 = (j21.d) objBV6;
            boolean z = false;
            if (dVar2 != null && dVar2.B.B5()) {
                b06.f fVar = ((j21.b) dVar2.C.getValue()).D;
                p77.h hVar = j21.b.G[0];
                if (fVar.B9()) {
                    z = true;
                }
            }
            cs csVarB8 = b7Var4.B(Boolean.valueOf(z));
            h9.b7 b7Var5 = g92.b2.B;
            Boolean bool = Boolean.TRUE;
            cs csVarB9 = b7Var5.B(bool);
            cs csVarB10 = h16.bf.B.B(bool);
            cs csVarB11 = gc.D.B(bool);
            h9.b7 b7Var6 = h0.B;
            boolean zL6 = bfVar.L(b4Var);
            Object objBV7 = bfVar.BV();
            if (zL6 || objBV7 == bsVar) {
                objBV7 = new d48.b3(b4Var, (byte) 16);
                bfVar.CQ(objBV7);
            }
            cs csVarB12 = b7Var6.B((p69.b) objBV7);
            h9.b7 b7Var7 = g92.h.D;
            boolean zL7 = bfVar.L(b4Var);
            Object objBV8 = bfVar.BV();
            if (zL7 || objBV8 == bsVar) {
                objBV8 = new d48.b3(b4Var, (byte) 17);
                bfVar.CQ(objBV8);
            }
            cs csVarB13 = b7Var7.B((p69.b) objBV8);
            h9.b7 b7Var8 = g8.C;
            boolean zL8 = bfVar.L(b4Var);
            Object objBV9 = bfVar.BV();
            if (zL8 || objBV9 == bsVar) {
                objBV9 = new d48.b3(b4Var, (byte) 18);
                bfVar.CQ(objBV9);
            }
            cs csVarB14 = b7Var8.B((p69.b) objBV9);
            h9.b7 b7Var9 = i05.db.B;
            boolean zL9 = bfVar.L(kVar);
            Object objBV10 = bfVar.BV();
            if (zL9 || objBV10 == bsVar) {
                objBV10 = new d9(kVar);
                bfVar.CQ(objBV10);
            }
            cs csVarB15 = b7Var9.B((d9) objBV10);
            h9.b7 b7Var10 = h01.bw.C;
            boolean zL10 = bfVar.L(b4Var) | bfVar.M(zBooleanValue2);
            Object objBV11 = bfVar.BV();
            if (zL10 || objBV11 == bsVar) {
                objBV11 = new p69.b() { // from class: d48.c7
                    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
                    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
                    @Override // p69.b
                    public final Object invoke() {
                        boolean z8;
                        boolean z10;
                        byte b44 = b;
                        b4 b4Var2 = b4Var;
                        boolean z11 = zBooleanValue2;
                        switch (b44) {
                            case 0:
                                if (!z11) {
                                    z8 = ((Boolean) b4Var2.G.getValue()).booleanValue();
                                }
                                return Boolean.valueOf(z8);
                            default:
                                if (!z11) {
                                    g21.k kVar5 = b4Var2.B;
                                    d47.b3.C.getClass();
                                    z10 = g21.p.C(kVar5, d47.b3.X());
                                }
                                return Boolean.valueOf(z10);
                        }
                    }
                };
                bfVar.CQ(objBV11);
            }
            cs csVarB16 = b7Var10.B((p69.b) objBV11);
            cs csVarB17 = fq.C.B(bool);
            cs csVarB18 = cd.B.B(Boolean.valueOf(zBooleanValue));
            cs csVarB19 = j93.br.D.B(Boolean.valueOf(zBooleanValue));
            g21.k kVar5 = b4Var.B;
            d47.b3.C.getClass();
            d6 d6Var = null;
            if (g21.p.N(kVar5, d47.b3.B3())) {
                bfVar.CD(-21298739);
                bfVar.CD(117400828);
                c72.bb bbVar = (c72.bb) g17.b.C(c72.bb.class, bfVar);
                g16.b2 b2VarB = g17.b.B(bfVar);
                boolean zL11 = bfVar.L(b2VarB);
                Object objBV12 = bfVar.BV();
                if (zL11 || objBV12 == bsVar) {
                    Iterator it = t.BZ(b2VarB, new cr((byte) 17)).iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        } else {
                            next = it.next();
                        }
                    } while (((g16.b4) ((g16.b2) next)).M != g16.b9.H);
                    g16.b2 b2Var3 = (g16.b2) next;
                    objBV12 = b2Var3 != null ? (bg) b2Var3.J(bg.class, null) : null;
                    bfVar.CQ(objBV12);
                }
                bg bgVar = (bg) objBV12;
                if (bgVar == null) {
                    bfVar.Z(false);
                } else {
                    c6 c6VarW = f81.b9.W(((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle(), bfVar);
                    p69.b bVarBF = bc_.BF(bfVar);
                    boolean zL12 = bfVar.L(bbVar) | bfVar.L(bgVar) | bfVar.L(c6VarW) | bfVar.L(bVarBF);
                    Object objBV13 = bfVar.BV();
                    if (zL12 || objBV13 == bsVar) {
                        objBV13 = new d6(bbVar, new c72.b3(bgVar.D, bgVar.F), c6VarW, bVarBF);
                        bfVar.CQ(objBV13);
                    }
                    d6Var = (d6) objBV13;
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-660226002);
                bfVar.Z(false);
            }
            h9.b7 b7Var11 = g32.s.D;
            Object objBV14 = bfVar.BV();
            if (objBV14 == bsVar) {
                objBV14 = h9.j.B0(bfVar);
                bfVar.CQ(objBV14);
            }
            b8 b8Var = (b8) objBV14;
            h9.b7 b7Var12 = g32.s.D;
            boolean zL13 = bfVar.L(d6Var);
            Object objBV15 = bfVar.BV();
            if (zL13 || objBV15 == bsVar) {
                objBV15 = d6Var != null ? new g32.n(new g12.s(d6Var, b8Var)) : null;
                bfVar.CQ(objBV15);
            }
            cs csVarB20 = b7Var12.B((g32.n) objBV15);
            h9.b7 b7Var13 = g86.dm.B;
            boolean zL14 = bfVar.L(b4Var);
            Object objBV16 = bfVar.BV();
            if (zL14 || objBV16 == bsVar) {
                objBV16 = new d48.b3(b4Var, (byte) 19);
                bfVar.CQ(objBV16);
            }
            cs csVarB21 = b7Var13.B((p69.b) objBV16);
            h9.b7 b7Var14 = g87.h.C;
            boolean zL15 = bfVar.L(b4Var);
            Object objBV17 = bfVar.BV();
            if (zL15 || objBV17 == bsVar) {
                objBV17 = new d48.b3(b4Var, (byte) 20);
                bfVar.CQ(objBV17);
            }
            cs csVarB22 = b7Var14.B((p69.b) objBV17);
            h9.b7 b7Var15 = g87.h.B;
            boolean zL16 = bfVar.L(b4Var);
            Object objBV18 = bfVar.BV();
            if (zL16 || objBV18 == bsVar) {
                objBV18 = new d48.b3(b4Var, (byte) 21);
                bfVar.CQ(objBV18);
            }
            cs csVarB23 = b7Var15.B((p69.b) objBV18);
            h9.b7 b7Var16 = bl.B;
            boolean zL17 = bfVar.L(b4Var) | bfVar.L(h5Var);
            Object objBV19 = bfVar.BV();
            byte b44 = 14;
            if (zL17 || objBV19 == bsVar) {
                objBV19 = new bh(b4Var, h5Var, b44);
                bfVar.CQ(objBV19);
            }
            cs csVarB24 = b7Var16.B((p69.b) objBV19);
            h9.b7 b7Var17 = jf.B;
            boolean zL18 = bfVar.L(b4Var) | bfVar.M(zBooleanValue2);
            Object objBV20 = bfVar.BV();
            if (zL18 || objBV20 == bsVar) {
                final byte b56 = 1;
                objBV20 = new p69.b() { // from class: d48.c7
                    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
                    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
                    @Override // p69.b
                    public final Object invoke() {
                        boolean z8;
                        boolean z10;
                        byte b410 = b56;
                        b4 b4Var2 = b4Var;
                        boolean z11 = zBooleanValue2;
                        switch (b410) {
                            case 0:
                                if (!z11) {
                                    z8 = ((Boolean) b4Var2.G.getValue()).booleanValue();
                                }
                                return Boolean.valueOf(z8);
                            default:
                                if (!z11) {
                                    g21.k kVar6 = b4Var2.B;
                                    d47.b3.C.getClass();
                                    z10 = g21.p.C(kVar6, d47.b3.X());
                                }
                                return Boolean.valueOf(z10);
                        }
                    }
                };
                bfVar.CQ(objBV20);
            }
            cs csVarB25 = b7Var17.B((p69.b) objBV20);
            h9.b7 b7Var18 = k49.d.B;
            boolean zL19 = bfVar.L(b4Var);
            Object objBV21 = bfVar.BV();
            if (zL19 || objBV21 == bsVar) {
                objBV21 = new d48.b3(b4Var, (byte) 10);
                bfVar.CQ(objBV21);
            }
            cs csVarB26 = b7Var18.B((p69.b) objBV21);
            h9.b7 b7Var19 = jf.C;
            boolean zL20 = bfVar.L(b4Var);
            Object objBV22 = bfVar.BV();
            if (zL20 || objBV22 == bsVar) {
                objBV22 = new c68.j(p51.j.D(new d48.b3(b4Var, (byte) 11)), p51.h.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 5);
                bfVar.CQ(objBV22);
            }
            cs csVarB27 = b7Var19.B((p77.f) objBV22);
            h9.b7 b7Var20 = g87.l.B;
            boolean zL21 = bfVar.L(b4Var);
            Object objBV23 = bfVar.BV();
            if (zL21 || objBV23 == bsVar) {
                objBV23 = new c68.j(p51.j.D(new d48.b3(b4Var, (byte) 12)), p51.h.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 6);
                bfVar.CQ(objBV23);
            }
            cs csVarB28 = b7Var20.B((p77.f) objBV23);
            h9.b7 b7Var21 = h01.bw.B;
            boolean zL22 = bfVar.L(b4Var);
            Object objBV24 = bfVar.BV();
            if (zL22 || objBV24 == bsVar) {
                objBV24 = new d48.b3(b4Var, (byte) 13);
                bfVar.CQ(objBV24);
            }
            cs csVarB29 = b7Var21.B((p69.b) objBV24);
            h9.b7 b7Var22 = pq.B;
            boolean zL23 = bfVar.L(b4Var);
            Object objBV25 = bfVar.BV();
            if (zL23 || objBV25 == bsVar) {
                objBV25 = new d48.b3(b4Var, (byte) 14);
                bfVar.CQ(objBV25);
            }
            cs csVarB30 = b7Var22.B((p69.b) objBV25);
            h9.b7 b7Var23 = d7.B;
            boolean zL24 = bfVar.L(b4Var);
            Object objBV26 = bfVar.BV();
            if (zL24 || objBV26 == bsVar) {
                objBV26 = new d48.b3(b4Var, (byte) 15);
                bfVar.CQ(objBV26);
            }
            h9.j.D(new cs[]{csVarB, csVarB2, csVarB3, csVarB4, csVarB5, csVarB6, csVarB7, csVarB8, csVarB9, csVarB10, csVarB11, csVarB12, csVarB13, csVarB14, csVarB15, csVarB16, csVarB17, csVarB18, csVarB19, csVarB20, csVarB21, csVarB22, csVarB23, csVarB24, csVarB25, csVarB26, csVarB27, csVarB28, csVarB29, csVarB30, b7Var23.B((p69.b) objBV26)}, i9.k.G(1770911823, new bp(xVar, dVar, (byte) 2), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f1(dVar, i, (byte) 3);
        }
    }

    public static final void L(i9.d dVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(600727521);
        byte b = 1;
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, dVar, i, i))) {
            K(i9.k.G(1373426976, new c5(dVar, b), bfVar), bfVar, 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c4(dVar, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    public static final void M(BootstrapScreen.Bootstrapped bootstrapped, g66.b4 b4Var, l08.j jVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1188728467);
        int iHB = g51.d.HB(bfVar, jVar, i, g51.d.H7(bfVar, b4Var, i, g51.d.H4(bfVar, bootstrapped, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            String str = b4Var != null ? b4Var.B : null;
            if ((iHB & 896) != 256) {
                z = false;
                if ((iHB & 512) != 0 && bfVar.N(jVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            if ((iHB & 14) != 4) {
                z8 = false;
                if ((iHB & 8) != 0 && bfVar.N(bootstrapped)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z10 = z | z8;
            boolean z11 = true;
            if ((iHB & 112) != 32 && ((iHB & 64) == 0 || !bfVar.N(b4Var))) {
                z11 = false;
            }
            h9.j.L(bfVar, str, (p69.j) r.C(bfVar, z11 | z10, new l(jVar, bootstrapped, b4Var)));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new q((Object) bootstrapped, (Object) b4Var, (Object) jVar, i, (byte) 4);
        }
    }

    public static final void N(cl clVar, g12.j jVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1993300992);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        if ((i & 48) == 0) {
            i24 |= 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                clVar = (cl) g17.b.C(cl.class, bfVar);
                jVar = (g12.j) g17.b.C(g12.j.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            boolean zN = bfVar.N(clVar) | bfVar.N(jVar);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new b2(clVar, jVar, (byte) 27);
                bfVar.CQ(objBV);
            }
            l01.b.Q(p70.b8.B(bn.class), l01.b.L(p70.b8.B(bn.class)), null, (p69.g) objBV, bfVar, 4);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.cw(clVar, jVar, i, (byte) 11);
        }
    }

    public static final void P(ff ffVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1916186642);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | 2;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                ffVar = (ff) g17.b.C(ff.class, bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            boolean zN = bfVar.N(ffVar);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new c73.b(ffVar, null, (byte) 13);
                bfVar.CQ(objBV);
            }
            h9.j.L(bfVar, ffVar, (p69.j) objBV);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.bm(ffVar, i, (byte) 7);
        }
    }

    public static final void Q(h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-65158235);
        if (bfVar.C1(i != 0, i & 1)) {
            g16.b2 b2VarB = g17.b.B(bfVar);
            boolean zN = bfVar.N(b2VarB);
            Object objBV = bfVar.BV();
            if (zN || objBV == h9.l.B) {
                objBV = new bt(b2VarB, null, (byte) 1);
                bfVar.CQ(objBV);
            }
            h9.j.L(bfVar, b2VarB, (p69.j) objBV);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b7.b7(i, (byte) 9);
        }
    }

    public static final void R(bg bgVar, p69.g gVar, i9.d dVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1323192555);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(bgVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(dVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            g56.b9 b9Var = (g56.b9) g17.b.C(g56.b9.class, bfVar);
            g67.bv bvVar = (g67.bv) g17.b.C(g67.bv.class, bfVar);
            g67.h hVar = (g67.h) g17.b.C(g67.h.class, bfVar);
            g33.n nVar = (g33.n) g17.b.C(g33.n.class, bfVar);
            k32.c cVar = new k32.c(bgVar.D);
            boolean zN = bfVar.N(bvVar) | bfVar.N(nVar) | bfVar.N(b9Var) | ((i24 & 14) == 4) | bfVar.L(hVar);
            Object objBV = bfVar.BV();
            byte b = 0;
            if (zN || objBV == h9.l.B) {
                objBV = new d48.cl(nVar, b9Var, bgVar, hVar, bvVar, null, b);
                bfVar.CQ(objBV);
            }
            h9.j.P(b9Var, cVar, (p69.j) objBV, bfVar);
            g53.t.G(new g53.q(bgVar.D, bgVar.F), bgVar, null, null, i9.k.G(1528452688, new d48.bs(bgVar, gVar, hVar, b9Var, nVar, dVar, (byte) 0), bfVar), bfVar, ((i24 << 3) & 112) | 24576, 12);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.k((byte) 8, i, (Object) bgVar, (Object) dVar, gVar);
        }
    }

    public static final g66.b4 S(String str, String str2, g69.j jVar, g53.m mVar) {
        g66.b4 b4Var = new g66.b4(new dg(str), jVar.B.B().D(), null);
        jVar.D.setValue(b4Var);
        jVar.F();
        synchronized (mVar.V) {
            try {
                Set setKeySet = mVar.Q.keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : setKeySet) {
                    if (obj instanceof g53.q) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    g53.q qVar = (g53.q) obj2;
                    if (p70.q.H(qVar.CF, str2) && !p70.q.H(qVar.CG, str)) {
                        arrayList2.add(obj2);
                    }
                }
                int size2 = arrayList2.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj3 = arrayList2.get(i24);
                    i24++;
                    mVar.W((g53.q) obj3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b4Var;
    }

    public static final int T(c67.p pVar, p69.b bVar, bg bgVar, f9 f9Var, g53.m mVar, c67.p pVar2) {
        boolean zBooleanValue = ((Boolean) bVar.invoke()).booleanValue();
        if (pVar.F()) {
            return 2;
        }
        if ((pVar2 != null && pVar2.F()) || zBooleanValue) {
            return 2;
        }
        if (p.C(bgVar, f9Var)) {
            return 1;
        }
        if (!mVar.B0(bgVar.D, bgVar.F).isEmpty()) {
            return 2;
        }
        if (pVar == c67.p.CP) {
            return 3;
        }
        if (pVar2 == null) {
            return pVar.B() ? 5 : 4;
        }
        return pVar2.D() ? 5 : 4;
    }
}
