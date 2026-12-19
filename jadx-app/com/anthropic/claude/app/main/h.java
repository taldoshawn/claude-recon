package com.anthropic.claude.app.main;

import c67.bq;
import c78.ds;
import d2.bb;
import d37.bg;
import d38.g9;
import d44.dl;
import d44.fl;
import d44.g2;
import d45.cf;
import d45.cr;
import d48.x;
import g56.b9;
import g66.b3;
import g66.b4;
import h75.lp;
import h80.b1;
import h9.bf;
import h9.ct;
import j6.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k32.dg;
import org.chromium.net.R;
import p51.b2;
import p52.bs;
import p93.cg;
import p93.d1;
import p93.v;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    public static final void B(MainAppScreens.LoggedIn loggedIn, b4 b4Var, l08.j jVar, g56.d dVar, d45.g gVar, boolean z, p69.b bVar, p69.g gVar2, h9.m mVar, int i) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        bf bfVar = (bf) mVar;
        bfVar.CG(-2112885787);
        int iGT = g51.d.GT(bfVar, gVar2, i, g51.d.GQ(bfVar, bVar, i, g51.d.CV(bfVar, z, i, g51.d.HJ(bfVar, gVar, i, g51.d.HF(bfVar, dVar, i, g51.d.HB(bfVar, jVar, i, g51.d.H7(bfVar, b4Var, i, g51.d.H4(bfVar, loggedIn, i, i))))))));
        if (g51.d.JB(bfVar, iGT)) {
            g9 g9Var = (g9) g17.b.C(g9.class, bfVar);
            String str = b4Var.B;
            if ((iGT & 896) != 256) {
                z8 = false;
                if ((iGT & 512) != 0 && bfVar.N(jVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            if ((iGT & 14) != 4) {
                z10 = false;
                if ((iGT & 8) != 0 && bfVar.N(loggedIn)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean zD = z8 | z10 | g51.r.D(iGT, 1179648);
            if ((57344 & iGT) != 16384) {
                z11 = false;
                if ((32768 & iGT) != 0 && bfVar.N(gVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            boolean zD2 = zD | z11 | g51.r.D(iGT, 8388608);
            if ((iGT & 112) != 32) {
                z12 = false;
                if ((iGT & 64) != 0 && bfVar.N(b4Var)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            boolean z14 = zD2 | z12;
            if ((iGT & 7168) != 2048) {
                int i24 = iGT & 4096;
                z13 = false;
                if (i24 != 0 && bfVar.N(dVar)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            h9.j.L(bfVar, str, (p69.j) g51.r.C(bfVar, bfVar.N(g9Var) | z13 | z14, new b(z, gVar, gVar2, b4Var, jVar, dVar, g9Var, loggedIn, bVar)));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dl(loggedIn, b4Var, jVar, dVar, gVar, z, bVar, gVar2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    public static final void C(MainAppScreens.LoggedIn loggedIn, l08.j jVar, lp lpVar, w wVar, h9.m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(1811856869);
        int iH7 = g51.d.H7(bfVar, jVar, i, g51.d.H4(bfVar, loggedIn, i, i));
        if ((i & 384) == 0) {
            iH7 |= bfVar.J(lpVar != null ? lpVar.ordinal() : -1) ? 256 : 128;
        }
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, iH7);
        if (g51.d.JC(bfVar, iC5)) {
            cf.N(wVar, (iC5 >> 9) & 14, bfVar, 0);
            if ((iC5 & 112) != 32) {
                z = false;
                if ((iC5 & 64) != 0 && bfVar.N(jVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = true;
            if ((iC5 & 14) != 4 && ((iC5 & 8) == 0 || !bfVar.N(loggedIn))) {
                z8 = false;
            }
            h9.j.L(bfVar, b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(iC5, 256) | z8 | z, new c(jVar, loggedIn, lpVar)));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg((Object) loggedIn, (Object) jVar, (Object) lpVar, (Object) wVar, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0055  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    public static final void D(MainAppScreens.LoggedIn loggedIn, b4 b4Var, l08.j jVar, g56.d dVar, d45.g gVar, p69.g gVar2, w wVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        bf bfVar = (bf) mVar;
        bfVar.CG(251828451);
        int iDM = g51.d.DM(bfVar, wVar, i, 0, g51.d.GM(bfVar, gVar2, i, g51.d.HJ(bfVar, gVar, i, g51.d.HF(bfVar, dVar, i, g51.d.HB(bfVar, jVar, i, g51.d.H7(bfVar, b4Var, i, g51.d.H4(bfVar, loggedIn, i, i)))))));
        if (g51.d.JD(bfVar, iDM)) {
            g9 g9Var = (g9) g17.b.C(g9.class, bfVar);
            cf.N(wVar, (iDM >> 18) & 14, bfVar, 0);
            String str = b4Var != null ? b4Var.B : null;
            if ((iDM & 896) != 256) {
                z = false;
                if ((iDM & 512) != 0 && bfVar.N(jVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            if ((iDM & 14) != 4) {
                z8 = false;
                if ((iDM & 8) != 0 && bfVar.N(loggedIn)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z12 = z | z8;
            if ((57344 & iDM) != 16384) {
                z10 = false;
                if ((32768 & iDM) != 0 && bfVar.N(gVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean zD = z12 | z10 | g51.r.D(iDM, 131072);
            if ((iDM & 7168) != 2048) {
                z11 = false;
                if ((iDM & 4096) != 0 && bfVar.N(dVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            boolean zN = zD | z11 | bfVar.N(g9Var);
            boolean z13 = true;
            if ((iDM & 112) != 32 && ((iDM & 64) == 0 || !bfVar.N(b4Var))) {
                z13 = false;
            }
            h9.j.L(bfVar, str, (p69.j) g51.r.C(bfVar, zN | z13, new d(jVar, loggedIn, gVar, gVar2, dVar, g9Var, b4Var)));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bb((byte) 2, i, wVar, (Object) loggedIn, (Object) b4Var, (Object) jVar, (Object) dVar, (Object) gVar, (Object) gVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:42:0x0112  */
    /* JADX WARN: Code duplicated, block: B:49:0x012c  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b  */
    /* JADX WARN: Code duplicated, block: B:63:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0171  */
    /* JADX WARN: Code duplicated, block: B:77:0x0183  */
    public static final void F(final MainAppScreens.LoggedIn loggedIn, final boolean z, final l08.j jVar, final g67.w wVar, final g53.m mVar, final Object obj, final b9 b9Var, final g56.d dVar, final b1 b1Var, final d45.g gVar, final d47.l lVar, final k64.n nVar, final x xVar, final p69.b bVar, final p69.g gVar2, final w wVar2, h9.m mVar2, final int i, final int i24) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        bf bfVar = (bf) mVar2;
        bfVar.CG(-372428842);
        int iJ1 = g51.d.J1(bfVar, gVar, i, g51.d.GX(bfVar, b1Var, i, g51.d.HT(bfVar, dVar, i, g51.d.GQ(bfVar, b9Var, i, g51.d.GM(bfVar, obj, i, g51.d.HJ(bfVar, mVar, i, g51.d.HF(bfVar, wVar, i, g51.d.HB(bfVar, jVar, i, g51.d.W(bfVar, z, i, g51.d.H4(bfVar, loggedIn, i, i))))))))));
        int iGJ = g51.d.GJ(bfVar, gVar2, i24, g51.d.GF(bfVar, bVar, i24, g51.d.HB(bfVar, xVar, i24, g51.d.H7(bfVar, nVar, i24, g51.d.H4(bfVar, lVar, i24, i24)))));
        if ((196608 & i24) == 0) {
            iGJ |= bfVar.L(wVar2) ? 131072 : 65536;
        }
        if (bfVar.C1(((306783379 & iJ1) == 306783378 && (74899 & iGJ) == 74898) ? false : true, iJ1 & 1)) {
            g9 g9Var = (g9) g17.b.C(g9.class, bfVar);
            p69.j jVar2 = (p69.j) g51.r.C(bfVar, g51.r.D(iGJ, 2048), new f(bVar));
            b2 b2Var = b2.B;
            h9.j.L(bfVar, b2Var, jVar2);
            cf.N(wVar2, (iGJ >> 15) & 14, bfVar, 0);
            if (z) {
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: d47.b
                        @Override // p69.j
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b44 = b;
                            p51.b2 b2Var2 = p51.b2.B;
                            int i39 = i24;
                            int i100 = i;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iC2 = h9.j.C2(i100 | 1);
                                    int iC3 = h9.j.C2(i39);
                                    com.anthropic.claude.app.main.h.F(loggedIn, z, jVar, wVar, mVar, obj, b9Var, dVar, b1Var, gVar, lVar, nVar, xVar, bVar, gVar2, wVar2, (h9.m) obj2, iC2, iC3);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iC4 = h9.j.C2(i100 | 1);
                                    int iC5 = h9.j.C2(i39);
                                    com.anthropic.claude.app.main.h.F(loggedIn, z, jVar, wVar, mVar, obj, b9Var, dVar, b1Var, gVar, lVar, nVar, xVar, bVar, gVar2, wVar2, (h9.m) obj2, iC4, iC5);
                                    break;
                            }
                            return b2Var2;
                        }
                    };
                    return;
                }
                return;
            }
            if ((iJ1 & 896) != 256) {
                z8 = false;
                if ((iJ1 & 512) != 0 && bfVar.N(jVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            if ((iJ1 & 14) != 4) {
                z10 = false;
                if ((iJ1 & 8) != 0 && bfVar.N(loggedIn)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean z17 = z8 | z10;
            if ((57344 & iJ1) != 16384) {
                z11 = false;
                if ((32768 & iJ1) != 0 && bfVar.N(mVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            boolean zN = z17 | z11 | bfVar.N(obj);
            if ((iJ1 & 7168) != 2048) {
                z12 = false;
                if ((iJ1 & 4096) != 0 && bfVar.N(wVar)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            boolean zN2 = bfVar.N(b1Var) | bfVar.N(b9Var) | z12 | zN;
            if ((1879048192 & iJ1) != 536870912) {
                z13 = false;
                if ((1073741824 & iJ1) != 0 && bfVar.N(gVar)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            boolean z18 = zN2 | z13;
            if ((iGJ & 896) != 256) {
                z14 = false;
                if ((iGJ & 512) != 0 && bfVar.N(xVar)) {
                    z14 = true;
                }
            } else {
                z14 = true;
            }
            boolean z19 = z18 | z14;
            if ((iGJ & 112) != 32) {
                z15 = false;
                if ((iGJ & 64) != 0 && bfVar.N(nVar)) {
                    z15 = true;
                }
            } else {
                z15 = true;
            }
            boolean z20 = z19 | z15;
            if ((iGJ & 14) != 4) {
                z16 = false;
                if ((iGJ & 8) != 0 && bfVar.N(lVar)) {
                    z16 = true;
                }
            } else {
                z16 = true;
            }
            boolean z21 = z20 | z16;
            boolean z22 = true;
            if ((29360128 & iJ1) != 8388608 && ((iJ1 & 16777216) == 0 || !bfVar.N(dVar))) {
                z22 = false;
            }
            h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.N(g9Var) | z22 | z21 | g51.r.D(iGJ, 16384), new g(jVar, loggedIn, wVar, b9Var, b1Var, gVar, xVar, lVar, mVar, dVar, g9Var, gVar2, obj, nVar)));
        } else {
            bfVar.C4();
        }
        ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: d47.b
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b410 = b44;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i39 = i24;
                    int i100 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            int iC3 = h9.j.C2(i39);
                            com.anthropic.claude.app.main.h.F(loggedIn, z, jVar, wVar, mVar, obj, b9Var, dVar, b1Var, gVar, lVar, nVar, xVar, bVar, gVar2, wVar2, (h9.m) obj2, iC2, iC3);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iC4 = h9.j.C2(i100 | 1);
                            int iC5 = h9.j.C2(i39);
                            com.anthropic.claude.app.main.h.F(loggedIn, z, jVar, wVar, mVar, obj, b9Var, dVar, b1Var, gVar, lVar, nVar, xVar, bVar, gVar2, wVar2, (h9.m) obj2, iC4, iC5);
                            break;
                    }
                    return b2Var2;
                }
            };
        }
    }

    public static Object G(l08.j jVar, MainAppScreens mainAppScreens, bq bqVar) {
        p51.j.F(bqVar.CG);
        if (!bqVar.CH) {
            cg cgVarBX = h9.j.BX(new cr(jVar, (byte) 2));
            d47.d dVar = new d47.d(mainAppScreens, (byte) 0);
            bqVar.CH = true;
            Object objB7 = v.B7(cgVarBX, dVar, bqVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        return b2.B;
    }

    public static final String H(g56.d dVar, String str, g9 g9Var) {
        String strF = g9Var.F(str);
        return strF == null ? ((g56.bb) dVar).B(str).D() : strF;
    }

    public static final ds J(g53.m mVar, String str, String str2, c78.j jVar) {
        g53.f fVar;
        if (!mVar.BB(jVar.B, str2)) {
            String str3 = jVar.B;
            g16.b9 b9Var = g16.b9.H;
            b9Var.getClass();
            String str4 = "UserScope:" + str3 + ":" + str2;
            synchronized (mVar.V) {
                g16.b4 b4VarN = mVar.B.N(b9Var, str4);
                if (b4VarN == null) {
                    b4VarN = null;
                }
                fVar = b4VarN != null ? new g53.f(b4VarN) : null;
            }
            if ((fVar != null ? fVar.B : null) == null) {
                g16.b2 b2VarB7 = mVar.B7(jVar.B);
                List listB0 = b2VarB7 != null ? ((g67.h) b2VarB7.G(g67.h.class, null)).B0(jVar) : null;
                if (listB0 == null) {
                    listB0 = p52.b9.CF;
                }
                ds dsVarB = b3.B(jVar, str);
                if (dsVarB != null && listB0.contains(new dg(dsVarB.B))) {
                    return dsVarB;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (r3 == r4) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object K(g53.m r6, java.lang.String r7, java.lang.String r8, d47.f r9) {
        /*
            java.lang.Object r3 = r9.CH
            byte r0 = r9.CJ
            p59.b r4 = p59.b.CF
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L16
            java.lang.String r8 = r9.CG
            if (r0 == r2) goto L12
            p51.j.F(r3)
            return r3
        L12:
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L58
            goto L3e
        L16:
            p51.j.F(r3)
            g16.b2 r6 = r6.B7(r7)
            if (r6 == 0) goto L5a
            java.lang.Class<g12.j> r0 = g12.j.class
            java.lang.Object r0 = r6.G(r0, r1)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L58
            g12.j r0 = (g12.j) r0     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L58
            p90.b4 r5 = r0.B()     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L58
            d38.g2 r3 = new d38.g2     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L58
            r0 = 8
            r3.<init>(r6, r0)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L58
            r9.CG = r8     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L58
            r9.CJ = r2     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L58
            java.lang.Object r3 = p90.b9.BX(r5, r3, r9)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L58
            if (r3 != r4) goto L3e
            goto L56
        L3d:
            r3 = 0
        L3e:
            d38.f8 r3 = (d38.f8) r3
            if (r3 == 0) goto L5a
            r9.CG = r1
            r0 = 2
            r9.CJ = r0
            d38.br r3 = (d38.br) r3
            d37.bh r0 = new d37.bh
            r1 = 18
            r0.<init>(r3, r9, r1)
            java.lang.Object r0 = r3.R(r8, r0)
            if (r0 != r4) goto L57
        L56:
            return r4
        L57:
            return r0
        L58:
            r0 = move-exception
            throw r0
        L5a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.app.main.h.K(g53.m, java.lang.String, java.lang.String, d47.f):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public static final void L(k64.n nVar, g56.d dVar, String str, lp lpVar) {
        p51.k kVar;
        if (lpVar == null) {
            kVar = new p51.k(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1413b2), k64.k.CF);
        } else {
            int iOrdinal = lpVar.ordinal();
            k64.k kVar2 = k64.k.CG;
            if (iOrdinal == 0) {
                kVar = new p51.k(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f141541), kVar2);
            } else if (iOrdinal == 1) {
                kVar = new p51.k(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14153f), kVar2);
            } else if (iOrdinal != 3) {
                kVar = new p51.k(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f141540), kVar2);
            } else {
                kVar = new p51.k(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f141541), kVar2);
            }
        }
        int i = ((g35.h) kVar.CF).B;
        k64.k kVar3 = (k64.k) kVar.CG;
        k64.n nVarF = nVar.F();
        String strB = ((g56.bb) dVar).B(str).B();
        if (strB != null) {
            str = strB;
        }
        j78.cf.CK(nVarF, i, p52.v.S(str), kVar3, null, false, 24);
    }

    public static final String M(String str, String str2, b4 b4Var, LinkedHashSet linkedHashSet, p69.g gVar) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSet) {
            if (!((Boolean) gVar.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        Set setDZ = p52.b2.DZ(arrayList);
        if (str2 != null && ((Boolean) gVar.invoke(new k32.c(str2))).booleanValue()) {
            Iterator it = bs.B5(setDZ, new k32.c(str)).iterator();
            Object next = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    String str3 = ((k32.c) next).B;
                    do {
                        Object next2 = it.next();
                        String str4 = ((k32.c) next2).B;
                        if (str3.compareTo(str4) > 0) {
                            next = next2;
                            str3 = str4;
                        }
                    } while (it.hasNext());
                }
            }
            k32.c cVar = (k32.c) next;
            str2 = null;
            if (cVar != null) {
                str2 = cVar.B;
            }
        }
        if (b4Var != null) {
            k32.c cVar2 = new k32.c(((k32.c) b4Var.C).B);
            String str5 = cVar2.B;
            if (p70.q.H(str5, str) || !z7.d.B5(str5, setDZ)) {
                cVar2 = null;
            }
            String str6 = cVar2 != null ? cVar2.B : null;
            if (str6 != null) {
                return str6;
            }
        }
        String str7 = null;
        if (str2 != null) {
            k32.c cVar3 = new k32.c(str2);
            if (p70.q.H(cVar3.B, str)) {
                cVar3 = null;
            }
            if (cVar3 != null) {
                str7 = cVar3.B;
            }
        }
        if (str7 != null) {
            return str7;
        }
        if (b4Var == null) {
            return null;
        }
        if (!p70.q.H(((k32.c) b4Var.C).B, str)) {
            b4Var = null;
        }
        if (b4Var == null) {
            return null;
        }
        k32.c cVar4 = (k32.c) b4Var.D;
        String str8 = cVar4 != null ? cVar4.B : null;
        if (str8 == null) {
            return null;
        }
        k32.c cVar5 = new k32.c(str8);
        String str9 = cVar5.B;
        if (p70.q.H(str9, str) || !z7.d.B5(str9, setDZ)) {
            cVar5 = null;
        }
        if (cVar5 != null) {
            return cVar5.B;
        }
        return null;
    }

    public static MainAppScreens.LoggedIn N(g56.d dVar, String str, g9 g9Var) {
        return new MainAppScreens.LoggedIn(str, H(dVar, str, g9Var), c67.p.CP, 0);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    public static final g35.h P(x xVar, String str) {
        c48.m mVar;
        Object value;
        fl flVar;
        int iN = xVar.N();
        int i = 0;
        if (str != null) {
            g2 g2VarK = xVar.K();
            String strM = g2VarK.M();
            if (strM != null) {
                k32.c cVar = new k32.c(strM);
                if (p70.q.H(cVar.B, str)) {
                    cVar = null;
                }
                String str2 = cVar != null ? cVar.B : null;
                if (str2 != null) {
                    d1 d1Var = g2VarK.L.D;
                    do {
                        value = d1Var.getValue();
                        flVar = (fl) value;
                        if (flVar != null) {
                            String strB39 = flVar.B39();
                            if (strB39 != null ? strB39.equals(str2) : false) {
                                flVar = null;
                            }
                        } else {
                            flVar = null;
                        }
                    } while (!d1Var.P(value, flVar));
                    g2.F(g2VarK, null, str2, 1);
                    mVar = g2VarK.B3;
                    g2VarK.B3 = null;
                } else {
                    g2VarK.J(str);
                    mVar = null;
                }
            } else {
                g2VarK.J(str);
                mVar = null;
            }
            if (mVar != null) {
                i = 2;
                if (mVar.CF) {
                    i = 1;
                }
            }
        }
        if (iN != 0 && i != 0) {
            return new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142367);
        }
        if (iN == 0) {
            iN = i;
        }
        if (iN == 0) {
            return null;
        }
        int i24 = R.string._0_resource_name_obfuscated_res_0x7f14237f;
        if (iN == 1) {
            i24 = R.string._0_resource_name_obfuscated_res_0x7f14235b;
        }
        return new g35.h(i24);
    }
}
