package d71;

import d54.bj9;
import d54.ss;
import d54.wt;
import d54.xh;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h0 {
    public static final long B;
    public static final long C;
    public static final List D;
    public static final List F;
    public static final long G;
    public static final long H;
    public static final long J;
    public static final long K;
    public static final long L;
    public static final c79.fd M;
    public static final float N;
    public static final d37.db P;
    public static final d37.db Q;
    public static final c26.b5 R;
    public static final float S;
    public static final k3.b3 T;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        B = p80.l.W(1, mVar);
        C = p80.l.W(1, mVar);
        D = p52.v.T(new p80.j(p80.l.V(0.15d, mVar)), new p80.j(p80.l.V(0.35d, mVar)), new p80.j(p80.l.W(2, mVar)));
        F = p52.v.T(new p80.j(p80.l.V(0.5d, mVar)), new p80.j(p80.l.W(2, mVar)));
        G = p80.l.W(60, mVar);
        H = p80.l.W(5, mVar);
        J = p80.l.V(0.2d, mVar);
        K = p80.l.W(25, mVar);
        L = p80.l.W(2, mVar);
        M = new c79.fd();
        N = 1.0f;
        P = new d37.db((byte) 26);
        Q = new d37.db((byte) 26);
        R = new c26.b5((byte) 13);
        S = 420.0f;
        float[] fArrB1 = j77.c6.B1();
        j77.c6.BP(0.9f, fArrB1, 0.9f, 0.9f);
        T = new k3.b3(fArrB1);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:148:0x0244  */
    /* JADX WARN: Code duplicated, block: B:171:0x031f  */
    /* JADX WARN: Code duplicated, block: B:199:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:203:0x0406  */
    public static final void B(final String str, final String str2, final g98.d dVar, final r8 r8Var, final boolean z, final boolean z8, final p69.b bVar, final j6.w wVar, final p69.b bVar2, final g92.t tVar, final g95.b bVar3, final p69.b bVar4, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final k65.bw bwVar, final c79.fd fdVar, final k65.bz bzVar, final k65.bz bzVar2, final boolean z14, final Boolean bool, final p69.b bVar5, final q7 q7Var, final boolean z15, final p69.g gVar, final i9.d dVar2, h9.m mVar, final int i, final int i24, final int i39) {
        boolean z16;
        boolean z17;
        long jBD;
        k65.bd bdVarP;
        final boolean z18;
        h9.c6 c6VarF;
        k61.h hVarBJ;
        boolean z19;
        boolean z20;
        boolean z21 = r8Var.CL;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(700451947);
        int iBB = g51.d.BB(bfVar, dVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)));
        if ((i & 3072) == 0) {
            iBB |= bfVar.J(r8Var.ordinal()) ? 2048 : 1024;
        }
        int iJ3 = g51.d.J3(bfVar, tVar, i, 0, g51.d.H0(bfVar, bVar2, i, 0, g51.d.F4(bfVar, wVar, i, 0, g51.d.GQ(bfVar, bVar, i, g51.d.CV(bfVar, z8, i, g51.d.CC(bfVar, z, i, iBB))))));
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = ((i24 & 8) == 0 ? bfVar.L(bVar3) : bfVar.N(bVar3) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i100 |= bfVar.N(bVar4) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= bfVar.M(z10) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= bfVar.M(z11) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i100 |= bfVar.M(z12) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i100 |= bfVar.M(z13) ? 131072 : 65536;
        }
        if ((1572864 & i24) == 0) {
            i100 |= bfVar.L(bwVar) ? 1048576 : 524288;
        }
        if ((12582912 & i24) == 0) {
            i100 |= bfVar.L(fdVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i24) == 0) {
            i100 |= bfVar.L(bzVar) ? 67108864 : 33554432;
        }
        if ((805306368 & i24) == 0) {
            i100 |= bfVar.L(bzVar2) ? 536870912 : 268435456;
        }
        int i101 = i39;
        if ((i39 & 6) == 0) {
            i101 = i39 | (bfVar.M(z14) ? 4 : 2);
        }
        if ((i39 & 48) == 0) {
            i101 |= bfVar.L(bool) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            i101 |= bfVar.N(bVar5) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i101 |= bfVar.L(q7Var) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i101 |= bfVar.M(z15) ? 16384 : 8192;
        }
        if ((i39 & 196608) == 0) {
            i101 |= bfVar.N(gVar) ? 131072 : 65536;
        }
        int iGQ = g51.d.GQ(bfVar, dVar2, i39, i101);
        if ((iJ3 & 306783379) == 306783378 && (i100 & 306783379) == 306783378) {
            z16 = (iGQ & 599187) != 599186;
        }
        if (bfVar.C1(z16, iJ3 & 1)) {
            j93.b3 b3Var = j93.b4.B;
            j93.x xVarB = j93.b4.B(bfVar);
            c79.fd fdVar2 = null;
            if (fdVar == null) {
                bfVar.CD(-2080929496);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2080929495);
                if (z8 && z21) {
                    bfVar.CD(927460061);
                    z17 = !k67.bc_.BN(false, bfVar, 1);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1313507944);
                    bfVar.Z(false);
                    z17 = false;
                }
                fdVar2 = z17 ? fdVar : null;
                bfVar.Z(false);
            }
            k65.c0 c0Var = null;
            if (fdVar2 != null) {
                float f = fdVar2.B;
                if (bzVar2 == null) {
                    c0Var = new k65.c0(f, fdVar2.C, bzVar, null, 24);
                } else {
                    float f22 = bzVar2.B;
                    c0Var = new k65.c0(f * f22, fdVar2.C - ((f * bzVar2.C) * f22), bzVar2, null, 16);
                }
            }
            k65.bb bbVar = (k65.bb) bfVar.Q(k65.b3.C);
            if (bbVar == null || (c0Var == null && (!((Boolean) bbVar.C.invoke()).booleanValue() || r8Var == r8.Floating))) {
                bbVar = null;
            }
            int i102 = 1;
            if (z8) {
                if (r8Var == r8.Standing) {
                    i102 = 4;
                    if (z13) {
                        i102 = r8Var.CK;
                    }
                } else {
                    i102 = r8Var.CK;
                }
            }
            if (c0Var != null) {
                bfVar.CD(-2080285253);
                if (bbVar == null) {
                    bfVar.CD(-2080285254);
                    bfVar.Z(false);
                    bdVarP = null;
                } else {
                    bfVar.CD(-2080285253);
                    long jBC = g3.BC(bfVar);
                    long j = xVarB.DH;
                    bdVarP = k65.b3.P(bbVar, jBC, j, j, 16.0f, 0.0f, 5, null, null, null, c0Var, null, null, bfVar, 1769472, 0, 7040);
                    bfVar.Z(false);
                }
            } else {
                bfVar.CD(-2080111095);
                if (bbVar == null) {
                    bfVar.CD(-2080111096);
                    bfVar.Z(false);
                    bdVarP = null;
                } else {
                    bfVar.CD(-2080111095);
                    long jBC2 = g3.BC(bfVar);
                    if (z21) {
                        bfVar.CD(-815115552);
                        bfVar.Z(false);
                        jBD = xVarB.DH;
                    } else {
                        bfVar.CD(-815114973);
                        jBD = g3.BD(bfVar);
                        bfVar.Z(false);
                    }
                    long j30 = xVarB.DH;
                    j93.s sVar = xVarB.B;
                    float f59 = z21 ? 16.0f : 8.0f;
                    float fB = r8Var.B();
                    long jN = k3.k.N(sVar.B3(), sVar.BK());
                    h14.g1 g1Var = h14.g1.B;
                    bdVarP = k65.b3.P(bbVar, jBC2, jBD, j30, f59, fB, i102, bwVar, null, new k65.n(jN, 16.0f, h14.g1.L(bfVar), j93.b4.C(bfVar).D()), null, Boolean.valueOf(!z15), null, bfVar, (i100 << 3) & 29360128, 0, 5376);
                    bfVar.Z(false);
                }
            }
            bfVar.Z(false);
            if (c0Var != null) {
                z18 = bdVarP != null;
            }
            p69.b bVarF = k56.pf.F(bfVar);
            boolean zD = false;
            if (c0Var != null) {
                bfVar.CD(-1175453521);
                if (g3.C0(bfVar) && !((Boolean) bVarF.invoke()).booleanValue()) {
                    zD = true;
                }
            } else {
                bfVar.CD(-1175452167);
                if (z8) {
                    bfVar.CD(-1175451423);
                    zD = r8Var.D(bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-2079254508);
                    bfVar.Z(false);
                }
            }
            bfVar.Z(false);
            if (bdVarP == null) {
                bfVar.CD(-2079051082);
                bfVar.Z(false);
                c6VarF = null;
            } else {
                bfVar.CD(-2079051081);
                c6VarF = k67.fj.F(bfVar);
                bfVar.Z(false);
            }
            if (bdVarP == null) {
                bfVar.CD(-2078989640);
                bfVar.Z(false);
                hVarBJ = null;
            } else {
                bfVar.CD(-2078989639);
                hVarBJ = k26.h.BJ(bfVar);
                bfVar.Z(false);
            }
            p69.b bVar6 = (p69.b) g51.r.C(bfVar, bfVar.L(bdVarP) | bfVar.M(zD) | bfVar.L(c0Var) | bfVar.L(c6VarF) | bfVar.L(hVarBJ), new wt((Object) bdVarP, zD, (Object) c0Var, (Object) c6VarF, (Object) hVarBJ, (byte) 3));
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = e8.l.B0(bfVar);
            }
            final k1.b2 b2Var = (k1.b2) objBV;
            k12.f fVarBZ = k51.l.BZ(bVar, bfVar);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140bec, new Object[]{str}, bfVar);
            p69.b bVar7 = (p69.b) fVarBZ.CG;
            j6.w wVarH = k1.d.H(wVar.TS((j6.w) fVarBZ.CH), b2Var);
            boolean z22 = c0Var == null;
            if (zD) {
                z19 = c0Var == null;
            }
            if (!z15) {
                z20 = c0Var == null;
            }
            final k65.bd bdVar = bdVarP;
            final k65.c0 c0Var2 = c0Var;
            int i103 = i100 << 6;
            C(bdVarP, strT, bVar7, wVarH, bVar2, z22, z10, bVar6, z19, z20, gVar, tVar, bVar3, bVar4, i9.k.G(-794767802, new p69.l() { // from class: d71.gb
                @Override // p69.l
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    String strQ;
                    e4.b7 b7Var = (e4.b7) obj;
                    p69.b bVar8 = (p69.b) obj2;
                    h9.m mVar2 = (h9.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    int iG7 = g51.d.G7(mVar2, bVar8, iIntValue, g51.d.F(mVar2, b7Var, iIntValue, iIntValue));
                    if (g51.d.JF(mVar2, iG7)) {
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        Object objBV2 = bfVar2.BV();
                        h9.bs bsVar = h9.l.B;
                        Object obj5 = objBV2;
                        if (objBV2 == bsVar) {
                            d3.bw bwVar2 = new d3.bw(Boolean.valueOf(!z12));
                            bwVar2.L(Boolean.TRUE);
                            bfVar2.CQ(bwVar2);
                            obj5 = bwVar2;
                        }
                        d2.cc ccVarB = d2.c5.J(null, 0.01f, 1).B(d2.c5.G(null, j6.c.JX, false, null, 13));
                        final r8 r8Var2 = r8Var;
                        final boolean z23 = z8;
                        final k65.bd bdVar2 = bdVar;
                        final k65.c0 c0Var3 = c0Var2;
                        final g92.t tVar2 = tVar;
                        final Boolean bool2 = bool;
                        final q7 q7Var2 = q7Var;
                        final String str3 = str;
                        final g98.d dVar3 = dVar;
                        final boolean z24 = z;
                        final boolean z25 = z11;
                        final boolean z26 = z18;
                        final i9.d dVar4 = dVar2;
                        final k65.bz bzVar3 = bzVar2;
                        final k65.bz bzVar4 = bzVar;
                        final p69.b bVar9 = bVar5;
                        final k1.b2 b2Var2 = b2Var;
                        d2.r.K(b7Var, (d3.bw) obj5, null, ccVarB, null, null, i9.k.G(-1755718882, new p69.k() { // from class: d71.gj
                            @Override // p69.k
                            public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                h9.m mVar3 = (h9.m) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                h9.bf bfVar3 = (h9.bf) mVar3;
                                if (bfVar3.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                                    j6.s sVar2 = j6.s.CF;
                                    g51.h.B(bfVar3, e4.q.BB(sVar2, 8.0f, 8.0f, 8.0f, 0.0f, 8), e4.z.D(j6.c.CF, false));
                                    g98.d dVar5 = dVar3;
                                    boolean z27 = z24;
                                    boolean z28 = z25;
                                    boolean z29 = z23;
                                    i9.d dVarG = i9.k.G(1128733698, new d62.b9(dVar5, z27, z28, z29, (byte) 1), bfVar3);
                                    k65.c0 c0Var4 = c0Var3;
                                    k65.bz bzVar5 = c0Var4 != null ? c0Var4.D : null;
                                    boolean z30 = z26;
                                    if (!z30) {
                                        bzVar5 = null;
                                    }
                                    g3.P(r8Var2, z29, bdVar2, dVarG, sVar2, bzVar5, i9.k.G(-826903448, new d44.dj((Object) c0Var4, z30, (Object) dVar4, (Object) bzVar3, (Object) bzVar4, (byte) 2), bfVar3), bfVar3, 1600512);
                                    g92.t tVar3 = tVar2;
                                    if (tVar3 == null || !tVar3.LW()) {
                                        bfVar3.CD(497001118);
                                    } else {
                                        bfVar3.CD(2094240695);
                                        h02.m.B(e4.b3.B.B(sVar2, j6.c.CK), null, 0L, false, false, bfVar3, 0, 30);
                                    }
                                    bfVar3.Z(false);
                                    Boolean bool3 = bool2;
                                    q7 q7Var3 = bool3 != null ? new q7(bool3.booleanValue(), bVar9) : q7Var2;
                                    Object objBV3 = bfVar3.BV();
                                    h9.bs bsVar2 = h9.l.B;
                                    if (objBV3 == bsVar2) {
                                        objBV3 = h9.j.BH(Boolean.FALSE);
                                        bfVar3.CQ(objBV3);
                                    }
                                    h9.c6 c6Var = (h9.c6) objBV3;
                                    Object objBV4 = bfVar3.BV();
                                    if (objBV4 == bsVar2) {
                                        objBV4 = h0.ct.B0(bfVar3);
                                    }
                                    m3.cf cfVar = (m3.cf) objBV4;
                                    if (q7Var3 != null) {
                                        cfVar.B = q7Var3;
                                    }
                                    Object obj9 = cfVar.B;
                                    if (q7Var3 == null && !((Boolean) c6Var.getValue()).booleanValue()) {
                                        obj9 = null;
                                    }
                                    q7 q7Var4 = (q7) obj9;
                                    h9.j.L(bfVar3, Boolean.valueOf(q7Var3 == null), (p69.j) g51.r.C(bfVar3, bfVar3.L(q7Var3), new c76.f(q7Var3, b2Var2, c6Var, (byte) 7)));
                                    if (q7Var4 != null) {
                                        bfVar3.CD(497741832);
                                        boolean z31 = q7Var4.B;
                                        int i104 = R.string._0_resource_name_obfuscated_res_0x7f1400c3;
                                        if (z31) {
                                            i104 = R.string._0_resource_name_obfuscated_res_0x7f1400c5;
                                        }
                                        g86.r.H(h9.j.BS(Boolean.valueOf(((l4.c) bfVar3.Q(m4.cm.M)).B() == 1), bfVar3), i9.k.G(-2060228905, new d37.fn(q7Var4, g35.f.T(i104, new Object[]{str3}, bfVar3), c6Var, (byte) 12), bfVar3), bfVar3, 48);
                                        bfVar3.Z(false);
                                    } else {
                                        bfVar3.CD(498470270);
                                        bfVar3.Z(false);
                                    }
                                    bfVar3.Z(true);
                                } else {
                                    bfVar3.C4();
                                }
                                return p51.b2.B;
                            }
                        }, bfVar2), bfVar2, (iG7 & 14) | 1575936);
                        if (z24) {
                            strQ = d37.b5.Q(bfVar2, 732402656, R.string._0_resource_name_obfuscated_res_0x7f1400c6, bfVar2, false);
                        } else {
                            bfVar2.CD(732404650);
                            bfVar2.Z(false);
                            strQ = str2;
                        }
                        boolean zL = bfVar2.L(str3);
                        Object objBV3 = bfVar2.BV();
                        if (zL || objBV3 == bsVar) {
                            objBV3 = h0.ct.B0(bfVar2);
                        }
                        m3.cf cfVar = (m3.cf) objBV3;
                        if (z14) {
                            bfVar2.CD(732410903);
                            Integer num = (Integer) cfVar.B;
                            g1.B4(str3, strQ, bVar8, num != null ? num.intValue() : 2, 1, bfVar2, ((iG7 << 6) & 7168) | 196992);
                        } else {
                            bfVar2.CD(732414721);
                            h0.D(str3, strQ, e4.q.B7(j6.s.CF, 24.0f, 16.0f), 0, 0, (p69.g) g51.r.C(bfVar2, bfVar2.N(cfVar), new d37.hr(cfVar, (byte) 2)), bfVar2, 384, 24);
                        }
                        bfVar2.Z(false);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((iJ3 >> 12) & 57344) | ((i100 << 12) & 3670016), ((iGQ >> 15) & 14) | 24576 | ((iJ3 >> 24) & 112) | (i103 & 896) | (i103 & 7168));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d71.gc
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    int iC4 = h9.j.C2(i39);
                    h0.B(str, str2, dVar, r8Var, z, z8, bVar, wVar, bVar2, tVar, bVar3, bVar4, z10, z11, z12, z13, bwVar, fdVar, bzVar, bzVar2, z14, bool, bVar5, q7Var, z15, gVar, dVar2, (h9.m) obj, iC2, iC3, iC4);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x0195  */
    public static final void C(final k65.bd bdVar, final String str, final p69.b bVar, final j6.w wVar, final p69.b bVar2, final boolean z, final boolean z8, final p69.b bVar3, final boolean z10, final boolean z11, final p69.g gVar, final g92.t tVar, final g95.b bVar4, final p69.b bVar5, final i9.d dVar, h9.m mVar, final int i, final int i24) {
        boolean z12;
        k65.bd bdVarC9;
        e2.s sVar;
        d5.cc ccVarBW;
        k56.jc jcVarBJ;
        j6.w wVar2;
        j6.w wVar3;
        d5.cc ccVar;
        j6.w wVarB5;
        String strQ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1428244622);
        final byte b = 0;
        int iG4 = g51.d.G4(bfVar, z11, i, 0, g51.d.FN(bfVar, z10, i, 0, g51.d.GT(bfVar, bVar3, i, g51.d.DN(bfVar, z8, i, 0, g51.d.D6(bfVar, z, i, 0, g51.d.GL(bfVar, bVar2, i, 0, g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, bdVar, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | (bfVar.N(gVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i39 |= (i24 & 64) == 0 ? bfVar.L(tVar) : bfVar.N(tVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= (i24 & 512) == 0 ? bfVar.L(bVar4) : bfVar.N(bVar4) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i39 |= bfVar.N(bVar5) ? 2048 : 1024;
        }
        int iGJ = g51.d.GJ(bfVar, dVar, i24, i39);
        if ((306783379 & iG4) == 306783378) {
            z12 = (iGJ & 9363) != 9362;
        }
        if (bfVar.C1(z12, iG4 & 1)) {
            j93.b3 b3Var = j93.b4.B;
            j93.x xVarB = j93.b4.B(bfVar);
            k51.gg ggVar = (k51.gg) bfVar.Q(k51.gh.B);
            Object objBV = bfVar.BV();
            Object obj = h9.l.B;
            if (objBV == obj) {
                objBV = new k51.dk();
                bfVar.CQ(objBV);
            }
            k51.dk dkVar = (k51.dk) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == obj) {
                objBV2 = new k51.dk();
                bfVar.CQ(objBV2);
            }
            k51.dk dkVar2 = (k51.dk) objBV2;
            k65.bb bbVar = (k65.bb) bfVar.Q(k65.b3.C);
            j93.b4.B.getClass();
            f3.l lVar = j93.b3.N;
            if (bbVar == null) {
                bfVar.CD(-1404673311);
                bfVar.Z(false);
                bdVarC9 = null;
            } else {
                bfVar.CD(-1846427360);
                bdVarC9 = p6.f.C9(bbVar, xVarB.B.BK(), lVar, z11, bfVar, (iG4 >> 18) & 7168, 0);
                bfVar.Z(false);
            }
            final p69.b bVar6 = (p69.b) g51.r.C(bfVar, g51.r.D(iGJ, 4) | bfVar.L(bbVar) | g51.r.D(iG4, 8388612) | g51.r.D(iG4, 131072) | bfVar.L(bdVarC9) | g51.r.D(iG4, 67108864) | bfVar.N(dkVar2) | g51.r.D(iG4, 256), new xh(gVar, dkVar2, bVar, bbVar, bdVar, z, bdVarC9, bVar3, z10));
            Object objBV3 = bfVar.BV();
            if (objBV3 == obj) {
                objBV3 = d37.b5.D(bfVar);
            }
            e2.s sVar2 = (e2.s) objBV3;
            k65.bd bdVar2 = bdVarC9;
            if (bdVar != null) {
                bdVar2 = bdVar;
            }
            if (bdVar2 != null) {
                e2.t tVar2 = bdVar2.BD;
                sVar = tVar2;
                if (tVar2 == null) {
                    sVar = sVar2;
                }
            } else {
                sVar = sVar2;
            }
            if (bdVar2 != null) {
                bfVar.CD(-1846410334);
                bfVar.Z(false);
                ccVarBW = k56.cr.BW(false, 7);
            } else {
                bfVar.CD(-1846409003);
                ccVarBW = (d5.cc) bfVar.Q(d5.c7.B);
                bfVar.Z(false);
            }
            if (bVar2 == null) {
                bfVar.CD(-1404063634);
                bfVar.Z(false);
                jcVarBJ = null;
            } else {
                bfVar.CD(-1404063633);
                jcVarBJ = k56.h8.BJ(ccVarBW, bfVar, 0, 0);
                bfVar.Z(false);
            }
            final e71.br brVarD = g95.d.D(bVar4, bVar5);
            h03.cz czVarB5 = h03.c1.B5(bfVar);
            boolean zM = bfVar.M(brVarD != null);
            Object objBV4 = bfVar.BV();
            if (zM || objBV4 == obj) {
                objBV4 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV4);
            }
            h9.c6 c6Var = (h9.c6) objBV4;
            j6.w wVarH = e4.dn.H(wVar, 1.0f);
            j6.k kVar = j6.c.K1;
            j6.w wVarC = g92.b2.C(e4.dn.B4(e4.dn.BB(wVarH, kVar, 2), 0.0f, S, 1), tVar, bVar2 == null, 0.0f, bfVar, 4);
            j6.w wVarG = j6.s.CF;
            if (bdVar2 == null || (wVar2 = bdVar2.BF) == null) {
                wVar2 = wVarG;
            }
            j6.w wVarTS = wVarC.TS(wVar2);
            if (bdVarC9 == null || (wVar3 = bdVarC9.BK) == null) {
                wVar3 = wVarG;
            }
            e2.s sVar3 = sVar;
            j6.w wVarD = k51.cx.D(k56.k8.C(g87.f.C(wVarTS.TS(wVar3), lVar, false, xVarB.B.BK(), xVarB.DH, 0.0f, bfVar, 384, 16), z8, bfVar, (iG4 >> 15) & 112).TS(nf.C(dkVar2, bfVar)).TS(ggVar != null ? k51.ft.J(wVarG, ggVar, dkVar) : k51.ft.G(wVarG, null, 2)), lVar, sVar3, true, false, bfVar, 3072, 8);
            if (jcVarBJ == null || (ccVar = jcVarBJ.D) == null) {
                ccVar = ccVarBW;
            }
            j6.w wVarB = d5.c7.B(wVarD, sVar3, ccVar);
            if (brVarD != null) {
                bfVar.CD(-1846370483);
                wVarB5 = k56.h8.B5(wVarG, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new d56.k(c6Var, (byte) 26)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-1846369322);
                bfVar.Z(false);
                wVarB5 = wVarG;
            }
            j6.w wVarTS2 = wVarB.TS(wVarB5).TS(czVarB5.K);
            int i100 = iGJ >> 6;
            int i101 = i100 & 112;
            j6.w wVarB1 = h03.c1.B1(wVarTS2, bVar5, bfVar);
            p69.b bVar7 = (p69.b) g51.r.C(bfVar, bfVar.L(czVarB5) | bfVar.L(bVar6), new gd(czVarB5, bVar6, (byte) 0));
            p69.b bVarC = czVarB5.C(bVar2, null, bfVar, (iG4 >> 12) & 14, 6);
            if (bVar2 == null) {
                bfVar.CD(-1402561002);
                bfVar.Z(false);
                strQ = null;
            } else {
                strQ = d37.b5.Q(bfVar, -1402561001, R.string._0_resource_name_obfuscated_res_0x7f1412c2, bfVar, false);
            }
            j6.w wVarV = k56.h8.V(wVarB1, bVar7, bVarC, false, false, str, strQ, new n1.r(0), null, null, false, null, null, sVar, jcVarBJ, bfVar, (iG4 << 12) & 458752, 48, 7052);
            if (brVarD != null) {
                bfVar.CD(-1846349998);
                wVarG = k56.c8.G(wVarG, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new d56.k(c6Var, (byte) 27)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-1846348682);
                bfVar.Z(false);
            }
            g51.h.B(bfVar, wVarV.TS(wVarG), e4.b5.B(e4.q.D, kVar, bfVar, 0));
            if (brVarD != null) {
                bfVar.CD(291184448);
                h03.bw.B(((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new d56.k(c6Var, (byte) 28)), new p69.j() { // from class: d71.gf
                    @Override // p69.j
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b44 = b;
                        p69.b bVar8 = bVar6;
                        e71.br brVar = brVarD;
                        h9.m mVar2 = (h9.m) obj2;
                        ((Integer) obj3).getClass();
                        switch (b44) {
                            case 0:
                                h9.bf bfVar2 = (h9.bf) mVar2;
                                bfVar2.CD(-326825950);
                                List list = (List) brVar.invoke(bVar8, bfVar2, 0);
                                bfVar2.Z(false);
                                return list;
                            default:
                                h9.bf bfVar3 = (h9.bf) mVar2;
                                bfVar3.CD(273694250);
                                List list2 = (List) brVar.invoke(bVar8, bfVar3, 0);
                                bfVar3.Z(false);
                                return list2;
                        }
                    }
                }, null, 0L, null, null, null, null, 0.0f, false, false, false, null, null, bfVar, 0, 0, 131064);
            } else {
                bfVar.CD(436883242);
            }
            bfVar.Z(false);
            final byte b44 = 1;
            h03.c1.L(czVarB5, bVar5, brVarD != null ? new p69.j() { // from class: d71.gf
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b410 = b44;
                    p69.b bVar8 = bVar6;
                    e71.br brVar = brVarD;
                    h9.m mVar2 = (h9.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (b410) {
                        case 0:
                            h9.bf bfVar2 = (h9.bf) mVar2;
                            bfVar2.CD(-326825950);
                            List list = (List) brVar.invoke(bVar8, bfVar2, 0);
                            bfVar2.Z(false);
                            return list;
                        default:
                            h9.bf bfVar3 = (h9.bf) mVar2;
                            bfVar3.CD(273694250);
                            List list2 = (List) brVar.invoke(bVar8, bfVar3, 0);
                            bfVar3.Z(false);
                            return list2;
                    }
                }
            } : null, bfVar, i101, 0);
            dVar.invoke(e4.b7.B, bVar6, bfVar, Integer.valueOf((i100 & 896) | 6));
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d71.gg
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    h0.C(bdVar, str, bVar, wVar, bVar2, z, z8, bVar3, z10, z11, gVar, tVar, bVar4, bVar5, dVar, (h9.m) obj2, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void D(String str, String str2, j6.w wVar, int i, int i24, p69.g gVar, h9.m mVar, int i39, int i100) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-223422946);
        int iGP = g51.d.GP(bfVar, gVar, i39, i100, g51.d.CF(bfVar, i24, i39, i100, g51.d.C3(bfVar, i, i39, i100, g51.d.BN(bfVar, wVar, i39, i100, g51.d.V(bfVar, str2, i39, g51.d.F(bfVar, str, i39, i39))))));
        if (g51.d.J5(bfVar, iGP)) {
            bfVar.C6();
            if ((i39 & 1) == 0 || bfVar.BC()) {
                if ((i100 & 4) != 0) {
                    wVar = j6.s.CF;
                }
                if ((i100 & 8) != 0) {
                    i = 2;
                }
                if ((i100 & 16) != 0) {
                    iGP &= -57345;
                    i24 = i;
                }
                if ((i100 & 32) != 0) {
                    gVar = (p69.g) g51.r.C(bfVar, false, new fb((byte) 6));
                }
            } else {
                bfVar.C4();
                if ((i100 & 16) != 0) {
                    iGP &= -57345;
                }
            }
            bfVar.B0();
            g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(2.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            j93.b3 b3Var = j93.b4.B;
            int i101 = i;
            h0.kt.C(str, null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 2, false, i101, 0, (p69.g) g51.r.C(bfVar, g51.r.D(iGP, 131072), new b61.f(gVar, (byte) 11)), j93.b4.D(bfVar).W.B.Q, bfVar, iGP & 14, ((iGP << 3) & 57344) | 384, 45050);
            int i102 = i24;
            h0.kt.C(str2, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 2, false, i102, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, (iGP >> 3) & 14, (iGP & 57344) | 384, 110586);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new gk(str, str2, wVar, i, i24, gVar, i39, i100);
        }
    }

    public static final void F(d68.l0 l0Var, k3.b2 b2Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1839398738);
        int iV = g51.d.V(bfVar, b2Var, i, g51.d.H4(bfVar, l0Var, i, i));
        if (g51.d.J6(bfVar, iV)) {
            d5.t.H(l0Var.B, null, e4.dn.F(j6.s.CF, 1.0f), new j6.m(0.0f, (l0Var.C * 2.0f) - 1.0f), m1.b0.CJ, b2Var, bfVar, ((iV << 15) & 3670016) | 25008, 160);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bq((Object) l0Var, (Object) b2Var, i, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x027d  */
    /* JADX WARN: Code duplicated, block: B:191:0x032e  */
    /* JADX WARN: Code duplicated, block: B:220:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:241:0x046b  */
    /* JADX WARN: Code duplicated, block: B:246:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:250:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:284:0x0593  */
    /* JADX WARN: Code duplicated, block: B:323:0x068b  */
    /* JADX WARN: Code duplicated, block: B:346:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:389:0x0903  */
    /* JADX WARN: Code duplicated, block: B:433:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:445:0x0bd5  */
    /* JADX WARN: Code duplicated, block: B:468:0x0c4b  */
    /* JADX WARN: Code duplicated, block: B:480:0x0c87  */
    /* JADX WARN: Code duplicated, block: B:526:0x0d27  */
    /* JADX WARN: Code duplicated, block: B:538:0x0d4d  */
    public static final void G(final String str, final String str2, final k26.k kVar, final d68.l7 l7Var, final p69.b bVar, final j6.w wVar, final p69.b bVar2, final p69.b bVar3, final int i, final g92.t tVar, final p69.b bVar4, p69.b bVar5, final p69.b bVar6, final p69.g gVar, p69.b bVar7, final p69.g gVar2, final p69.b bVar8, final d68.bm bmVar, final p69.b bVar9, h9.m mVar, final int i24, final int i39, final int i100) {
        int i101;
        p69.b bVar10;
        p69.b bVar11;
        boolean z;
        j4.b1 b1Var;
        boolean zBooleanValue;
        d69.g gVar3;
        final boolean z8;
        c42.l lVarS;
        String str3;
        c37.g gVarF;
        boolean z10;
        boolean z11;
        boolean z12;
        k65.bw bwVarW;
        String strS;
        d68.fn fnVarF;
        final boolean z13;
        d68.j0 j0Var;
        d68.j0 j0VarF;
        boolean z14;
        boolean z15;
        boolean zBooleanValue2;
        boolean zX;
        c79.fd fdVar;
        boolean z16;
        r8 r8Var;
        boolean z17;
        boolean z18;
        g95.b bVarF;
        j4.b4 b4Var;
        boolean z19;
        d68.fq fqVar;
        q7 q7VarT;
        p69.b bVar12 = l7Var.J;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1075883556);
        int iGW = g51.d.GW(bfVar, bVar3, i24, i100, g51.d.GS(bfVar, bVar2, i24, i100, g51.d.D5(bfVar, wVar, i24, i100, g51.d.GJ(bfVar, bVar, i24, g51.d.BT(bfVar, l7Var, i24, g51.d.BB(bfVar, kVar, i24, g51.d.V(bfVar, str2, i24, g51.d.F(bfVar, str, i24, i24))))))));
        int i102 = i100 & 256;
        if (i102 != 0) {
            iGW |= 100663296;
        } else if ((i24 & 100663296) == 0) {
            iGW |= bfVar.J(i != 0 ? d2.fn.X(i) : -1) ? 67108864 : 33554432;
        }
        int iJ3 = g51.d.J3(bfVar, tVar, i24, i100, iGW);
        int i103 = i100 & 1024;
        if (i103 != 0) {
            i101 = i39 | 6;
        } else {
            i101 = i39;
            if ((i39 & 6) == 0) {
                i101 = i39 | (bfVar.N(bVar4) ? 4 : 2);
            }
        }
        int i104 = i100 & 2048;
        if (i104 != 0) {
            i101 |= 48;
        } else if ((i39 & 48) == 0) {
            i101 |= bfVar.N(bVar5) ? 32 : 16;
        }
        int i105 = i100 & 4096;
        if (i105 != 0) {
            i101 |= 384;
        } else if ((i39 & 384) == 0) {
            i101 |= bfVar.N(bVar6) ? 256 : 128;
        }
        int i106 = i100 & 8192;
        if (i106 != 0) {
            i101 |= 3072;
        } else if ((i39 & 3072) == 0) {
            i101 |= bfVar.N(gVar) ? 2048 : 1024;
        }
        int i107 = i100 & 16384;
        if (i107 != 0) {
            i101 |= 24576;
        } else if ((i39 & 24576) == 0) {
            i101 |= bfVar.N(bVar7) ? 16384 : 8192;
        }
        int i108 = 32768 & i100;
        if (i108 != 0) {
            i101 |= 196608;
        } else if ((i39 & 196608) == 0) {
            i101 |= bfVar.N(gVar2) ? 131072 : 65536;
        }
        int i109 = i100 & 65536;
        if (i109 != 0) {
            i101 |= 1572864;
        } else if ((i39 & 1572864) == 0) {
            i101 |= bfVar.N(bVar8) ? 1048576 : 524288;
        }
        int i110 = i100 & 131072;
        if (i110 != 0) {
            i101 |= 12582912;
        } else if ((i39 & 12582912) == 0) {
            i101 |= bfVar.L(bmVar) ? 8388608 : 4194304;
        }
        int i111 = i100 & 262144;
        int i112 = 100663296;
        if (i111 != 0) {
            i101 |= i112;
        } else if ((i39 & 100663296) == 0) {
            i112 = 33554432;
            if (bfVar.N(bVar9)) {
                i112 = 67108864;
            }
            i101 |= i112;
        }
        if (bfVar.C1(((306783379 & iJ3) == 306783378 && (38347923 & i101) == 38347922) ? false : true, iJ3 & 1)) {
            int i113 = i100 & 64;
            bVar11 = P;
            if (i113 != 0) {
                bVar2 = bVar11;
            }
            int i114 = i100 & 128;
            bVar10 = Q;
            if (i114 != 0) {
                bVar3 = bVar10;
            }
            if (i102 != 0) {
                i = 0;
            }
            if (i103 != 0) {
                bVar4 = (p69.b) g51.r.B(bfVar, new d65.b4((byte) 29));
            }
            if (i104 == 0) {
                bVar10 = bVar5;
            }
            if (i105 != 0) {
                bVar6 = R;
            }
            if (i106 != 0) {
                gVar = (p69.g) g51.r.B(bfVar, new fb((byte) 4));
            }
            if (i107 == 0) {
                bVar11 = bVar7;
            }
            if (i108 != 0) {
                gVar2 = (p69.g) g51.r.B(bfVar, new fb((byte) 5));
            }
            if (i109 != 0) {
                bVar8 = null;
            }
            if (i110 != 0) {
                bmVar = null;
            }
            byte b = 28;
            if (i111 != 0) {
                bVar9 = (p69.b) g51.r.B(bfVar, new d65.b4((byte) 28));
            }
            boolean zD = g51.r.D(iJ3, 2052);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    boolean zK = l7Var.K(str);
                    j4.k.F(lVarB, lVarC, gVarG);
                    objBV = Boolean.valueOf(zK);
                    bfVar.CQ(objBV);
                } catch (Throwable th) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th;
                }
            }
            boolean zBooleanValue3 = ((Boolean) objBV).booleanValue();
            k32.c2 c2VarB = k32.c2.B(str);
            boolean zD2 = g51.r.D(iJ3, 2052);
            Object objBV2 = bfVar.BV();
            if (zD2 || objBV2 == bsVar) {
                objBV2 = new d55.h2(l7Var, str, b);
                bfVar.CQ(objBV2);
            }
            h9.j.H(l7Var, c2VarB, (p69.g) objBV2, bfVar);
            j93.b3 b3Var = j93.b4.B;
            final boolean z20 = j93.b4.B(bfVar).C;
            boolean zD3 = g51.r.D(iJ3, 4);
            Object objBV3 = bfVar.BV();
            if (zD3 || objBV3 == bsVar) {
                objBV3 = h9.j.BH(null);
                bfVar.CQ(objBV3);
            }
            final h9.c6 c6Var = (h9.c6) objBV3;
            boolean zD4 = g51.r.D(iJ3, 2052) | bfVar.M(z20);
            Object objBV4 = bfVar.BV();
            if (zD4 || objBV4 == bsVar) {
                objBV4 = h9.dl.C(new d52.cn(l7Var, str, z20, c6Var, (byte) 12));
                bfVar.CQ(objBV4);
            }
            final h9.dq dqVar = (h9.dq) objBV4;
            boolean zQ = l7Var.Q(str, kVar);
            if (zQ) {
                z = l7Var.B(str);
            }
            d68.fq fqVar2 = l7Var.Q(str, kVar) ? (d68.fq) bVar12.invoke() : null;
            if (fqVar2 == null || (b1Var = fqVar2.P) == null || !z) {
                b1Var = null;
            }
            if (zQ) {
                bfVar.CD(1163117121);
                boolean zD5 = g51.r.D(iJ3, 1048576);
                Object objBV5 = bfVar.BV();
                if (zD5 || objBV5 == bsVar) {
                    objBV5 = g10.b.B(bVar2);
                    bfVar.CQ(objBV5);
                }
                zBooleanValue = ((Boolean) ((h9.dq) objBV5).getValue()).booleanValue();
                bfVar.B4();
            } else {
                bfVar.CD(1696893620);
                bfVar.B4();
                zBooleanValue = false;
            }
            if (b1Var == null || (gVar3 = (d69.g) b1Var.get(k32.c2.B(str))) == null || zBooleanValue) {
                gVar3 = null;
            }
            if (b1Var != null && zBooleanValue && b1Var.containsKey(k32.c2.B(str))) {
                bfVar.CD(1163120758);
                h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(b1Var) | g51.r.D(iJ3, 4), new d68.k5(b1Var, str, (byte) 18)), bfVar);
            } else {
                bfVar.CD(1697030118);
            }
            bfVar.B4();
            byte b44 = 0;
            if (z20) {
                z8 = p70.q.H(H(dqVar), l7Var.H().N(str, false));
            }
            boolean zD6 = g51.r.D(iJ3, 4);
            Object objBV6 = bfVar.BV();
            if (zD6 || objBV6 == bsVar) {
                objBV6 = h9.j.BH(null);
                bfVar.CQ(objBV6);
            }
            final h9.c6 c6Var2 = (h9.c6) objBV6;
            boolean zD7 = g51.r.D(iJ3, 4);
            Object objBV7 = bfVar.BV();
            if (zD7 || objBV7 == bsVar) {
                objBV7 = h9.j.BH(null);
                bfVar.CQ(objBV7);
            }
            final h9.c6 c6Var3 = (h9.c6) objBV7;
            String strH = H(dqVar);
            if (strH == null) {
                bfVar.CD(1697361414);
                bfVar.B4();
                lVarS = null;
            } else {
                bfVar.CD(1697361415);
                lVarS = k40.b5.S(strH, new Object[0], (p69.g) g51.r.C(bfVar, bfVar.L(strH) | bfVar.L(c6Var2), new g9(strH, c6Var2, b44)), bfVar, 4);
                bfVar.B4();
            }
            final c26.v vVar = (c26.v) g17.b.C(c26.v.class, bfVar);
            boolean zD8 = g51.r.D(iJ3, 4);
            Object objBV8 = bfVar.BV();
            if (zD8 || objBV8 == bsVar) {
                objBV8 = H(dqVar);
                if (objBV8 == null) {
                    objBV8 = null;
                } else {
                    if (((lVarS == null || (str3 = lVarS.G) == null || (gVarF = vVar.F()) == null) ? null : gVarF.B(new c37.d(str3))) == null) {
                        objBV8 = null;
                    }
                }
                bfVar.CQ(objBV8);
            }
            String str4 = (String) objBV8;
            boolean zD9 = g51.r.D(iJ3, 2052);
            Object objBV9 = bfVar.BV();
            if (zD9 || objBV9 == bsVar) {
                objBV9 = h9.dl.C(new d67.l((Object) l7Var, str, (Object) dqVar, (byte) 16));
                bfVar.CQ(objBV9);
            }
            h9.dq dqVar2 = (h9.dq) objBV9;
            boolean zD10 = g51.r.D(iJ3, 4);
            Object objBV10 = bfVar.BV();
            if (zD10 || objBV10 == bsVar) {
                objBV10 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV10);
            }
            h9.c6 c6Var4 = (h9.c6) objBV10;
            h9.j.P(l7Var, k32.c2.B(str), (p69.j) g51.r.C(bfVar, bfVar.L(dqVar2) | bfVar.L(c6Var4), new d64.t(dqVar2, c6Var4, (byte) 1)), bfVar);
            if (((Boolean) dqVar2.getValue()).booleanValue()) {
                z10 = true;
            } else {
                z10 = false;
                if (((Boolean) c6Var4.getValue()).booleanValue() && H(dqVar) != null && ((String) c6Var2.getValue()) == null && !p70.q.H(H(dqVar), (String) c6Var3.getValue())) {
                    z10 = true;
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z20);
            o6.q qVar = new o6.q(((m4.dt) bfVar.Q(m4.cm.X)).B());
            Float fValueOf = Float.valueOf(((o6.d) bfVar.Q(m4.cm.H)).D7());
            final p51.q qVar2 = new p51.q(boolValueOf, qVar, fValueOf);
            if (kVar == null) {
                z11 = l7Var.H().G(str);
            }
            if (z11) {
                z12 = l7Var.G();
            }
            boolean zD11 = g51.r.D(iJ3, 2052) | bfVar.L(qVar2) | bfVar.M(z12);
            Object objBV11 = bfVar.BV();
            if (zD11 || objBV11 == bsVar) {
                objBV11 = h9.dl.C(new d52.cn(z12, l7Var, str, qVar2, (byte) 13));
                bfVar.CQ(objBV11);
            }
            h9.dq dqVar3 = (h9.dq) objBV11;
            if (z12) {
                bfVar.CD(1163178521);
                bwVarW = W(J(dqVar3), (p69.g) g51.r.C(bfVar, g51.r.D(iJ3, 2052) | bfVar.L(qVar2), new d55.kv((Object) l7Var, (Object) str, (Object) qVar2, (byte) 15)), 0.0f, bfVar, 4);
                bfVar.B4();
            } else {
                bfVar.CD(1698891233);
                bfVar.B4();
                bwVarW = null;
            }
            h34.ds dsVarF = nf.F(str2, kVar, bfVar);
            if (i == 0) {
                bfVar.CD(1698976421);
                bfVar.B4();
                strS = null;
            } else {
                bfVar.CD(1698976422);
                strS = g35.f.S(Q(i), bfVar);
                bfVar.B4();
            }
            g74.b1 b1Var2 = (g74.b1) bfVar.Q(g74.p.B);
            boolean zL = bfVar.L(b1Var2) | g51.r.D(iJ3, 4);
            Object objBV12 = bfVar.BV();
            if (zL || objBV12 == bsVar) {
                objBV12 = new d68.fp(b1Var2, str);
                bfVar.CQ(objBV12);
            }
            final d68.fp fpVar = (d68.fp) objBV12;
            d68.fq fqVar3 = l7Var.Q(str, kVar) ? (d68.fq) bVar12.invoke() : null;
            if (fqVar3 == null || zBooleanValue) {
                fqVar3 = null;
            }
            if (fqVar3 == null || (fnVarF = fqVar3.F()) == null || fnVarF.B != fpVar) {
                fnVarF = null;
            }
            if (fnVarF != null) {
                d68.hb hbVar = fnVarF.C;
                if (hbVar.PP()) {
                    z13 = hbVar.PX();
                }
            }
            if (fqVar3 != null) {
                bfVar.CD(1163197606);
                h9.j.H(fqVar3, fpVar, (p69.g) g51.r.C(bfVar, bfVar.L(fqVar3) | bfVar.N(fpVar), new d55.h2(fqVar3, fpVar, (byte) 29)), bfVar);
            } else {
                bfVar.CD(1699458534);
            }
            bfVar.B4();
            if (z13) {
                bfVar.CD(1163200459);
                h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(fqVar3) | g51.r.D(iJ3, 4), new d68.kj(fqVar3, str, (byte) 1)), bfVar);
            } else {
                bfVar.CD(1699521030);
            }
            bfVar.B4();
            boolean z21 = z;
            final h9.c6 c6VarBS = h9.j.BS((p69.b) g51.r.C(bfVar, bfVar.M(z21) | g51.r.D(i101, 67108864), new d52.b9(z21, bVar9, (byte) 2)), bfVar);
            boolean zL2 = bfVar.L(fpVar);
            Object objBV13 = bfVar.BV();
            if (zL2 || objBV13 == bsVar) {
                objBV13 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV13);
            }
            final h9.c6 c6Var5 = (h9.c6) objBV13;
            final k7.c cVarB0 = k3.k.B0(bfVar);
            Object objBV14 = bfVar.BV();
            if (objBV14 == bsVar) {
                objBV14 = h9.j.B0(bfVar);
                bfVar.CQ(objBV14);
            }
            final p90.b8 b8Var = (p90.b8) objBV14;
            String strN = z ? l7Var.H().N(str, false) : H(dqVar);
            String strF2 = strN != null ? p79.x.F2(strN, '?', strN) : null;
            boolean z22 = gVar3 != null;
            boolean zD12 = g51.r.D(iJ3, 4) | bfVar.M(zBooleanValue) | bfVar.M(z20);
            Object objBV15 = bfVar.BV();
            Object obj = objBV15;
            if (zD12 || objBV15 == bsVar) {
                if (z22 && (j0VarF = l7Var.F(str)) != null && j0VarF.C == z20) {
                    String str5 = j0VarF.F;
                    j0Var = j0VarF;
                    if (str5 != null) {
                        j0Var = j0VarF;
                        if (!p70.q.H(str5, strF2)) {
                            j0Var = null;
                        }
                    }
                } else {
                    j0Var = null;
                }
                bfVar.CQ(j0Var);
                obj = j0Var;
            }
            d68.j0 j0Var2 = (d68.j0) obj;
            boolean zD13 = g51.r.D(iJ3, 4) | bfVar.M(zBooleanValue) | bfVar.M(z20);
            Object objBV16 = bfVar.BV();
            if (zD13 || objBV16 == bsVar) {
                objBV16 = h9.j.BH(j0Var2 != null ? j0Var2.B : null);
                bfVar.CQ(objBV16);
            }
            final h9.c6 c6Var6 = (h9.c6) objBV16;
            boolean zD14 = g51.r.D(iJ3, 4) | bfVar.M(zBooleanValue) | bfVar.M(z20);
            Object objBV17 = bfVar.BV();
            if (zD14 || objBV17 == bsVar) {
                objBV17 = h9.j.BH(j0Var2 != null ? j0Var2.D : null);
                bfVar.CQ(objBV17);
            }
            final h9.c6 c6Var7 = (h9.c6) objBV17;
            final k65.bz bzVarPN = fnVarF != null ? fnVarF.C.PN() : null;
            if (gVar3 != null) {
                z14 = gVar3.H;
            }
            final h9.c6 c6VarBS2 = h9.j.BS(Boolean.valueOf(z14), bfVar);
            final p69.b bVar13 = (p69.b) g51.r.C(bfVar, bfVar.L(c6VarBS2) | bfVar.L(c6Var6) | bfVar.L(c6Var7) | bfVar.L(bzVarPN), new c18.t(bzVarPN, c6VarBS2, c6Var6, c6Var7, (byte) 21));
            d69.g gVar4 = gVar3;
            if (z13 && gVar3 != null && gVar3.B38() && fnVarF.C.Q1()) {
                bfVar.CD(1701044928);
                z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
                Boolean boolValueOf2 = Boolean.valueOf(z20);
                String str6 = strF2;
                if (!z) {
                    str6 = null;
                }
                h9.j.M(fnVarF, bzVarPN, boolValueOf2, str6, (p69.j) g51.r.C(bfVar, bfVar.L(fqVar3) | bfVar.N(fnVarF) | bfVar.N(fpVar) | bfVar.N(lifecycle) | bfVar.L(c6VarBS2) | bfVar.L(c6Var6) | bfVar.N(cVarB0) | bfVar.L(c6Var7) | bfVar.L(bzVarPN) | bfVar.N(gVar3), new gn(gVar4, fqVar3, fnVarF, fpVar, lifecycle, cVarB0, bzVarPN, c6VarBS2, c6Var6, c6Var7)), bfVar);
                bfVar.B4();
            } else {
                bfVar.CD(1702004006);
                bfVar.B4();
            }
            boolean zD15 = g51.r.D(iJ3, 4);
            Object objBV18 = bfVar.BV();
            if (zD15 || objBV18 == bsVar) {
                objBV18 = h9.j.BH(null);
                bfVar.CQ(objBV18);
            }
            h9.c6 c6Var8 = (h9.c6) objBV18;
            h9.j.P(strF2, Boolean.valueOf(gVar3 == null), (p69.j) g51.r.C(bfVar, bfVar.N(gVar3) | bfVar.L(c6Var8) | bfVar.L(strF2) | bfVar.L(c6Var6) | bfVar.L(c6Var7), new d48.cm((Object) gVar4, (Object) strF2, (Object) c6Var8, (Object) c6Var6, (Object) c6Var7, (byte) 1)), bfVar);
            if (fqVar3 != null) {
                bfVar.CD(1163300439);
                h9.j.N(fqVar3, k32.c2.B(str), Boolean.valueOf(z20), (p69.j) g51.r.C(bfVar, bfVar.L(fqVar3) | g51.r.D(iJ3, 4) | bfVar.L(c6Var6) | g51.r.D(iJ3, 2048) | bfVar.L(c6Var7), new d47.cf((Object) fqVar3, str, (Object) l7Var, (Object) c6Var6, (Object) c6Var7, (byte) 2)), bfVar);
                bfVar.B4();
            } else {
                bfVar.CD(1702939462);
                bfVar.B4();
            }
            k3.bd bdVar = (k3.bd) c6Var6.getValue();
            if (bdVar == null || !z22 || !p70.q.H(M(c6Var8), strF2)) {
                bdVar = null;
            }
            if (l7Var.B(str)) {
                bfVar.CD(1163318640);
                h9.j.N(bdVar, Boolean.valueOf(z22), strF2, (p69.j) g51.r.C(bfVar, bfVar.N(bdVar) | bfVar.M(z22) | g51.r.D(iJ3, 2052) | bfVar.M(z20) | bfVar.L(c6Var7) | bfVar.L(strF2), new gp(bdVar, z22, l7Var, str, z20, strF2, c6Var7)), bfVar);
                bfVar.B4();
            } else {
                bfVar.CD(1703343206);
                bfVar.B4();
            }
            final k3.bd bdVar2 = (k3.bd) c6Var6.getValue();
            if (bdVar2 == null || !zQ) {
                bdVar2 = null;
            }
            if (z) {
                z15 = true;
                if (!z13 && bdVar2 == null) {
                    z15 = false;
                }
            } else {
                z15 = false;
            }
            if (z) {
                bfVar.CD(1163338433);
                boolean zD16 = g51.r.D(iJ3, 2048) | g51.r.D(i101, 256);
                Object objBV19 = bfVar.BV();
                if (zD16 || objBV19 == bsVar) {
                    objBV19 = g10.b.B(new d68.k5(bVar6, l7Var, (byte) 19));
                    bfVar.CQ(objBV19);
                }
                zBooleanValue2 = ((Boolean) ((h9.dq) objBV19).getValue()).booleanValue();
                bfVar.B4();
            } else {
                bfVar.CD(1703754292);
                bfVar.B4();
                zBooleanValue2 = false;
            }
            if (z && fqVar3 != null && (H(dqVar) == null || p70.q.H(H(dqVar), (String) c6Var3.getValue()))) {
                bfVar.CD(1684540838);
                bfVar.C8(1163341666, Boolean.valueOf(zBooleanValue2));
                zX = X(fqVar3, fpVar, z15, bVar3, bVar10, bfVar, ((iJ3 >> 12) & 7168) | ((i101 << 9) & 57344));
                bfVar.B1();
                bfVar.B4();
            } else {
                bfVar.CD(1703854515);
                bfVar.B4();
                zX = false;
            }
            if (!z || fqVar3 == null) {
                bfVar.CD(1705266694);
                bfVar.B4();
            } else {
                bfVar.CD(1704031809);
                boolean z23 = z15;
                h9.c6 c6VarBS3 = h9.j.BS((p69.b) g51.r.C(bfVar, bfVar.M(z23) | bfVar.L(fqVar3) | bfVar.N(fpVar), new gm(z23, fqVar3, fpVar, (byte) 0)), bfVar);
                d68.fq fqVar4 = fqVar3;
                h9.c6 c6VarBS4 = h9.j.BS((p69.b) g51.r.C(bfVar, bfVar.L(c6VarBS3) | bfVar.L(fqVar3) | g51.r.D(iJ3, 4) | g51.r.D(i101, 2048) | bfVar.L(b1Var2) | bfVar.N(fpVar), new d47.bs((Object) fqVar4, str, (Object) gVar, (Object) b1Var2, (Object) fpVar, (Object) c6VarBS3, (byte) 6)), bfVar);
                h9.c6 c6VarBS5 = h9.j.BS((p69.b) g51.r.C(bfVar, bfVar.L(fqVar3) | g51.r.D(iJ3, 4) | bfVar.L(b1Var2) | bfVar.N(fpVar) | g51.r.D(i101, 67108864), new c68.b2(fqVar4, str, b1Var2, fpVar, bVar9, (byte) 23)), bfVar);
                h9.j.L(bfVar, fpVar, (p69.j) g51.r.C(bfVar, bfVar.L(fqVar3) | bfVar.L(b1Var2) | bfVar.N(fpVar) | bfVar.L(c6VarBS5), new d40.l((Object) fqVar3, (Object) b1Var2, (Object) fpVar, (Object) c6VarBS5, (byte) 11)));
                boolean zD17 = g51.r.D(iJ3, 8388608);
                Object objBV20 = bfVar.BV();
                if (zD17 || objBV20 == bsVar) {
                    objBV20 = g10.b.B(bVar3);
                    bfVar.CQ(objBV20);
                }
                Boolean bool = (Boolean) ((h9.dq) objBV20).getValue();
                bool.getClass();
                h9.j.M(fpVar, Boolean.valueOf(z20), Boolean.valueOf(zBooleanValue2), bool, (p69.j) g51.r.C(bfVar, bfVar.L(fqVar3) | bfVar.N(fpVar) | bfVar.L(c6VarBS5) | bfVar.L(c6VarBS4) | bfVar.L(c6VarBS3), new d47.cf((Object) fqVar3, (Object) fpVar, (Object) c6VarBS5, (Object) c6VarBS4, (Object) c6VarBS3, (byte) 3)), bfVar);
                bfVar.B4();
            }
            if (!z || fqVar3 == null) {
                bfVar.CD(1706133702);
                bfVar.B4();
            } else {
                bfVar.CD(1705333189);
                h9.c6 c6VarBS6 = h9.j.BS(Boolean.valueOf(z15), bfVar);
                h9.c6 c6VarBS7 = h9.j.BS(gVar2, bfVar);
                h9.c6 c6VarW = f81.b9.W(((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle(), bfVar);
                h9.j.L(bfVar, fpVar, (p69.j) g51.r.C(bfVar, bfVar.L(fqVar3) | bfVar.L(b1Var2) | bfVar.N(fpVar) | bfVar.L(c6VarW) | g51.r.D(i101, 16384) | bfVar.L(c6VarBS6) | g51.r.D(iJ3, 4) | bfVar.L(c6VarBS7), new bj9(fqVar3, b1Var2, fpVar, bVar11, c6VarW, str, c6VarBS6, c6VarBS7)));
                bfVar.B4();
            }
            final k65.bz bzVarD = l7Var.D(str);
            if (z15) {
                bzVarD = null;
            }
            boolean zL3 = bfVar.L(fpVar);
            Object objBV21 = bfVar.BV();
            if (zL3 || objBV21 == bsVar) {
                objBV21 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV21);
            }
            final h9.c6 c6Var9 = (h9.c6) objBV21;
            if (gVar3 != null) {
                c79.fd fdVar2 = gVar3.D;
                fdVar = fdVar2;
                if (fdVar2 == null || bzVarD != null || (!z15 && !((Boolean) c6Var9.getValue()).booleanValue())) {
                    fdVar = null;
                }
            } else {
                fdVar = null;
            }
            p69.g gVar5 = (p69.g) bfVar.Q(nf.B);
            boolean zD18 = g51.r.D(iJ3, 4) | bfVar.L(gVar5);
            Object objBV22 = bfVar.BV();
            if (zD18 || objBV22 == bsVar) {
                objBV22 = h9.dl.C(new g5(gVar5, str, (byte) 0));
                bfVar.CQ(objBV22);
            }
            h9.dq dqVar4 = (h9.dq) objBV22;
            final k65.bz bzVarL = bzVarPN;
            if (!z13) {
                bzVarL = L(c6Var7);
            }
            if (bzVarL != null && fdVar != null) {
                z16 = l7Var.S(str, z15 ^ true, null) == null;
            }
            int i115 = iJ3 & 14;
            boolean zD19 = nf.D(str, bfVar, i115);
            String str7 = dsVarF.B;
            String str8 = dsVarF.C;
            if (str8.length() == 0) {
                str8 = null;
            }
            if (zD19) {
                strS = ss.M(bfVar, 1163443218, R.string._0_resource_name_obfuscated_res_0x7f1400bf, bfVar);
            } else {
                bfVar.CD(1163445094);
                bfVar.B4();
            }
            String strC9 = p52.b2.C9(p52.v.W(str8, strS), " · ", null, null, null, 62);
            g98.d dVar = dsVarF.D;
            if (p70.q.H(dVar, g98.d.F.JT)) {
                r8Var = r8.Floating;
            } else if (l7Var.M(str)) {
                r8Var = r8.StandingTall;
            } else {
                r8Var = l7Var.N(str) ? r8.FullBleed : r8.Standing;
            }
            if ((z10 || zX) && !z13 && bdVar2 == null) {
                z17 = zD19 ? false : true;
            }
            boolean zBooleanValue4 = ((Boolean) c6Var4.getValue()).booleanValue();
            if (z13 || bdVar2 != null) {
                z18 = true;
            } else {
                z18 = false;
                if (H(dqVar) != null && (((String) c6Var2.getValue()) != null || (p70.q.H(H(dqVar), str4) && !p70.q.H(H(dqVar), (String) c6Var3.getValue())))) {
                    z18 = true;
                }
            }
            g92.t tVar2 = zD19 ? null : tVar;
            if (bVar8 != null || zD19) {
                bfVar.CD(1708607873);
                bfVar.B4();
                bVarF = null;
            } else {
                bfVar.CD(1163494162);
                bVarF = d75.f.F(str, bmVar, bfVar, ((i101 >> 18) & 112) | i115);
                bfVar.B4();
            }
            p69.b bVar14 = zD19 ? null : bVar;
            boolean zN = N(dqVar4);
            boolean z24 = !z15;
            c79.fd fdVar3 = fdVar;
            if (fdVar == null) {
                fdVar3 = null;
                if (gVar3 != null && bzVarD == null && (z13 || bdVar2 != null || ((Boolean) c6Var9.getValue()).booleanValue())) {
                    fdVar3 = M;
                }
            }
            c79.fd fdVarS = l7Var.S(str, z24, fdVar3);
            if (!z16 && !z15 && ((((String) c6Var2.getValue()) != null || (!z13 && bdVar2 == null)) && ((z8 && fdVar == null) || H(dqVar) == null))) {
                fdVarS = null;
            }
            k65.bz bzVar = bzVarL;
            if (!z16) {
                bzVar = null;
            }
            if ((kVar == null && l7Var.B(str)) || (fqVar3 != null && (b4Var = fqVar3.R) != null && b4Var.contains(k32.c2.B(str)))) {
                z19 = fValueOf.floatValue() <= 1.3f;
            }
            Boolean boolValueOf3 = null;
            if (fnVarF != null) {
                d68.hb hbVar2 = fnVarF.C;
                boolean zQ0 = hbVar2.Q0();
                boolValueOf3 = Boolean.valueOf(zQ0);
                if (!z13 || (!zQ0 && !hbVar2.PH())) {
                    boolValueOf3 = null;
                }
            }
            if (fqVar3 != null) {
                fqVar = fqVar3;
                if (K(c6Var5)) {
                    fqVar = null;
                }
            } else {
                fqVar = null;
            }
            if (fqVar == null) {
                bfVar.CD(1709900697);
                bfVar.B4();
                q7VarT = null;
            } else {
                bfVar.CD(1709900698);
                q7VarT = T(fqVar, fpVar, bVar3, bVar4, bfVar, ((i101 << 9) & 7168) | ((iJ3 >> 15) & 896));
                bfVar.B4();
            }
            boolean z25 = z13;
            final boolean z26 = z13;
            final k3.bd bdVar3 = bdVar2;
            final k65.bz bzVar2 = bzVarPN;
            final boolean z27 = z22;
            final c42.l lVar = lVarS;
            final d68.fq fqVar5 = fqVar3;
            final d68.fn fnVar = fnVarF;
            B(str7, strC9, dVar, r8Var, z17, z18, (p69.b) g51.r.C(bfVar, bfVar.M(z25) | bfVar.N(b8Var) | bfVar.L(bVar13) | bfVar.L(c6Var6) | bfVar.N(cVarB0) | bfVar.L(c6Var7) | bfVar.L(bzVarPN) | bfVar.L(c6Var5) | g51.r.D(iJ3, 16384) | bfVar.M(z22) | bfVar.L(c6Var9) | bfVar.N(bdVar2), new p69.b() { // from class: d71.g6
                @Override // p69.b
                public final Object invoke() {
                    boolean z28 = z26;
                    p69.b bVar15 = bVar;
                    h9.c6 c6Var10 = c6Var5;
                    p51.b2 b2Var = p51.b2.B;
                    if (z28) {
                        p90.b9.BF(b8Var, null, 4, new gt(bVar13, cVarB0, bzVar2, bVar15, z27, c6Var6, c6Var7, c6Var10), 1);
                        return b2Var;
                    }
                    c6Var9.setValue(Boolean.valueOf(bdVar3 != null));
                    c6Var10.setValue(Boolean.TRUE);
                    bVar15.invoke();
                    return b2Var;
                }
            }), wVar, bVar8, tVar2, bVarF, bVar14, zN, zBooleanValue4, zBooleanValue3, z11, bwVarW, fdVarS, bzVarD, bzVar, z19, boolValueOf3, (p69.b) g51.r.C(bfVar, bfVar.N(fnVarF), new d64.dx(fnVarF, (byte) 9)), q7VarT, z13, (p69.g) g51.r.C(bfVar, bfVar.M(z25) | bfVar.L(bVar13) | bfVar.N(cVarB0), new d03.b0(z25, (Object) bVar13, (Object) cVarB0, (byte) 8)), i9.k.G(-863299601, new p69.m() { // from class: d71.g7
                /* JADX WARN: Code duplicated, block: B:21:0x0088  */
                /* JADX WARN: Code duplicated, block: B:34:0x013f  */
                /* JADX WARN: Code duplicated, block: B:45:0x0196  */
                @Override // p69.m
                public final Object X5(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    boolean z28;
                    float f;
                    j6.w wVarF;
                    j6.w wVarF2;
                    k3.b2 b2VarV;
                    boolean z29;
                    j6.w wVar2 = (j6.w) obj2;
                    j6.w wVar3 = (j6.w) obj3;
                    boolean zBooleanValue5 = ((Boolean) obj4).booleanValue();
                    h9.m mVar2 = (h9.m) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    m1.z zVar = m1.b0.CG;
                    if (g51.d.JC(mVar2, g51.d.BC(mVar2, zBooleanValue5, iIntValue, g51.d.V(mVar2, wVar3, iIntValue, g51.d.F(mVar2, wVar2, iIntValue, iIntValue))))) {
                        c42.l lVar2 = lVar;
                        byte b56 = 0;
                        if (lVar2 != null) {
                            h9.bf bfVar2 = (h9.bf) mVar2;
                            bfVar2.CD(-293936212);
                            j6.m mVar3 = bzVarD == null ? j6.c.CG : j6.c.CK;
                            boolean z30 = z8;
                            d68.l7 l7Var2 = l7Var;
                            String str9 = str;
                            if (z30) {
                                bfVar2.CD(-702197849);
                                c79.bl blVar = (c79.bl) d55.fc.H(str9, l7Var2.H().G);
                                if (blVar != null) {
                                    List listF = c79.bv.F();
                                    String strXG = blVar.XG();
                                    String lowerCase = null;
                                    if (strXG != null) {
                                        lowerCase = strXG.toLowerCase(Locale.ROOT);
                                        lowerCase.getClass();
                                    }
                                    if (p52.b2.BQ(listF, lowerCase)) {
                                        z29 = blVar.H2() == null;
                                    }
                                }
                                b2VarV = h0.V(z29, bfVar2, 0);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(-293236946);
                                bfVar2.Z(false);
                                b2VarV = null;
                            }
                            j6.w wVarF3 = e4.dn.F(wVar2, 1.0f);
                            h9.c6 c6Var10 = c6Var2;
                            p69.g gVar6 = (p69.g) g51.r.C(bfVar2, bfVar2.L(c6Var10) | bfVar2.L(l7Var2) | bfVar2.L(str9), new d55.kv((Object) l7Var2, (Object) str9, (Object) c6Var10, (byte) 13));
                            boolean z31 = z20;
                            boolean zM = bfVar2.M(z31) | bfVar2.M(z30);
                            h9.c6 c6Var11 = c6Var;
                            boolean zL4 = zM | bfVar2.L(c6Var11);
                            h9.dq dqVar5 = dqVar;
                            boolean zL5 = zL4 | bfVar2.L(dqVar5);
                            h9.c6 c6Var12 = c6Var3;
                            k40.b5.D(lVar2, null, wVarF3, vVar, null, null, null, gVar6, (p69.g) g51.r.C(bfVar2, zL5 | bfVar2.L(c6Var12), new d55.ht(z31, z30, (Object) dqVar5, (Object) c6Var11, (Object) c6Var12, (byte) 1)), mVar3, zVar, 0.0f, b2VarV, 0, false, bfVar2, 48, 48, 53488);
                            bfVar2.Z(false);
                        } else {
                            h9.bf bfVar3 = (h9.bf) mVar2;
                            bfVar3.CD(-293150765);
                            bfVar3.Z(false);
                        }
                        d68.fq fqVar6 = fqVar5;
                        if (fqVar6 != null) {
                            h9.bf bfVar4 = (h9.bf) mVar2;
                            bfVar4.CD(-293072521);
                            boolean z32 = z13;
                            d68.fn fnVar2 = fnVar;
                            p69.b bVar15 = bVar13;
                            if (z32 && fnVar2.C.Q0()) {
                                z28 = ((Boolean) bVar15.invoke()).booleanValue();
                            }
                            Object objBV23 = bfVar4.BV();
                            h9.bs bsVar2 = h9.l.B;
                            Object obj7 = objBV23;
                            if (objBV23 == bsVar2) {
                                h9.cj cjVarBH = h9.j.BH(Boolean.FALSE);
                                bfVar4.CQ(cjVarBH);
                                obj7 = cjVarBH;
                            }
                            h9.c6 c6Var13 = (h9.c6) obj7;
                            Boolean boolValueOf4 = Boolean.valueOf(z28);
                            h9.c6 c6Var14 = c6VarBS2;
                            Boolean bool2 = (Boolean) c6Var14.getValue();
                            bool2.booleanValue();
                            h9.j.P(boolValueOf4, bool2, (p69.j) g51.r.C(bfVar4, bfVar4.M(z28) | bfVar4.L(c6Var14), new gv(z28, c6Var13, c6Var14, b56)), bfVar4);
                            if (!z32 || z28) {
                                f = 0.0f;
                            } else {
                                f = 1.0f;
                                if (((Boolean) c6Var13.getValue()).booleanValue() && ((Boolean) bVar15.invoke()).booleanValue()) {
                                    f = 0.0f;
                                }
                            }
                            d3.j jVarC = d3.k.C(f, j93.cp.B2, 0.0f, null, bfVar4, 0, 28);
                            boolean zL6 = bfVar4.L(fqVar6);
                            d68.fp fpVar2 = fpVar;
                            boolean zL7 = bfVar4.L(fpVar2) | zL6;
                            Object objBV24 = bfVar4.BV();
                            j6.s sVar = j6.s.CF;
                            Object obj8 = objBV24;
                            if (zL7 || objBV24 == bsVar2) {
                                j6.w wVarS = m1.x.S(sVar, 100L, 100L, new d55.kv((Object) fpVar2, (Object) fqVar6, (Object) c6VarBS, (byte) 14));
                                bfVar4.CQ(wVarS);
                                obj8 = wVarS;
                            }
                            j6.w wVar4 = (j6.w) obj8;
                            k3.bd bdVar4 = bdVar2;
                            k65.bz bzVar3 = bzVarL;
                            byte b78 = 1;
                            boolean z33 = true;
                            boolean z34 = true;
                            boolean z35 = true;
                            boolean z36 = true;
                            if (bdVar4 != null) {
                                bfVar4.CD(-702154798);
                                k65.bz bzVar4 = (k65.bz) c6Var7.getValue();
                                if (p70.q.H(bzVar4, bzVar3) && zBooleanValue5) {
                                    wVarF2 = e4.dn.F(sVar, 1.0f);
                                } else {
                                    wVarF2 = e4.dn.F(wVar3, 1.0f);
                                    if (bzVar4 != null) {
                                        wVarF2 = m1.x.P(k0.l.F(wVarF2), new k47.d9(bzVar4, z34 ? 1 : 0, z33 ? 1 : 0));
                                    }
                                }
                                d5.t.H(bdVar4, null, wVarF2, null, zVar, null, bfVar4, 24624, 232);
                            } else {
                                bfVar4.CD(-291867117);
                            }
                            bfVar4.Z(false);
                            e4.z.B(e4.dn.F(wVar3, 1.0f).TS(wVar4), bfVar4, 0);
                            k65.bz bzVar5 = bzVarPN;
                            if (p70.q.H(bzVar5, bzVar3) && zBooleanValue5) {
                                wVarF = e4.dn.F(sVar, 1.0f);
                            } else {
                                wVarF = e4.dn.F(wVar3, 1.0f);
                                if (bzVar5 != null) {
                                    wVarF = m1.x.P(k0.l.F(wVarF), new k47.d9(bzVar5, z36 ? 1 : 0, z35 ? 1 : 0));
                                }
                            }
                            j6.w wVarJ = k0.l.J(k3.k.S(wVarF, (p69.g) g51.r.C(bfVar4, bfVar4.L(jVarC), new d52.cb(jVarC, (byte) 2))), new gh(cVarB0, (byte) 0));
                            float f22 = (int) (((o6.q) qVar2.CG).B >> 32);
                            float f59 = 1.0f;
                            if (bzVar5 != null) {
                                f59 = bzVar5.B;
                            }
                            g51.h.B(bfVar4, m1.x.P(wVarJ, new d64.br(p72.c.D(f22 * f59), b78)), e4.z.D(j6.c.CF, false));
                            i9.d dVar2 = fnVar2 != null ? fnVar2.D : null;
                            if (dVar2 == null) {
                                bfVar4.CD(-2139044165);
                            } else {
                                e8.l.B5(bfVar4, -1454474746, 0, dVar2, bfVar4);
                            }
                            bfVar4.Z(false);
                            bfVar4.Z(true);
                            bfVar4.Z(false);
                        } else {
                            h9.bf bfVar5 = (h9.bf) mVar2;
                            bfVar5.CD(-291508013);
                            bfVar5.Z(false);
                        }
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((iJ3 << 6) & 29360128) | ((i101 << 6) & 234881024), 0, 1572864);
        } else {
            bfVar.C4();
            bVar10 = bVar5;
            bVar11 = bVar7;
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final p69.b bVar15 = bVar10;
            final p69.b bVar16 = bVar11;
            ctVarB5.J(new p69.j() { // from class: d71.g8
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    h0.G(str, str2, kVar, l7Var, bVar, wVar, bVar2, bVar3, i, tVar, bVar4, bVar15, bVar6, gVar, bVar16, gVar2, bVar8, bmVar, bVar9, (h9.m) obj2, iC2, iC3, i100);
                    return p51.b2.B;
                }
            });
        }
    }

    public static final String H(h9.dq dqVar) {
        return (String) dqVar.getValue();
    }

    public static final d68.l0 J(h9.dq dqVar) {
        return (d68.l0) dqVar.getValue();
    }

    public static final boolean K(h9.c6 c6Var) {
        return ((Boolean) c6Var.getValue()).booleanValue();
    }

    public static final k65.bz L(h9.c6 c6Var) {
        return (k65.bz) c6Var.getValue();
    }

    public static final String M(h9.c6 c6Var) {
        return (String) c6Var.getValue();
    }

    public static final boolean N(h9.dq dqVar) {
        return ((Boolean) dqVar.getValue()).booleanValue();
    }

    public static final boolean P(k3.bd bdVar, int[] iArr, int i) {
        k3.bd.B(bdVar, iArr, 0, i, 0, 1, 106);
        p76.l lVarV = p76.v.V(p52.t.C6(iArr), 6);
        Iterator it = lVarV.iterator();
        p76.m mVar = (p76.m) it;
        if (!mVar.CH) {
            o80.k.B1();
            return false;
        }
        p52.bh bhVar = (p52.bh) it;
        int i24 = (iArr[bhVar.nextInt()] >> 8) & 255;
        while (mVar.CH) {
            int i39 = (iArr[bhVar.nextInt()] >> 8) & 255;
            if (i24 < i39) {
                i24 = i39;
            }
        }
        Iterator it2 = lVarV.iterator();
        p76.m mVar2 = (p76.m) it2;
        if (!mVar2.CH) {
            o80.k.B1();
            return false;
        }
        p52.bh bhVar2 = (p52.bh) it2;
        int i100 = (iArr[bhVar2.nextInt()] >> 8) & 255;
        while (mVar2.CH) {
            int i101 = (iArr[bhVar2.nextInt()] >> 8) & 255;
            if (i100 > i101) {
                i100 = i101;
            }
        }
        return i24 - i100 > 24;
    }

    public static final int Q(int i) {
        int iX = d2.fn.X(i);
        if (iX == 0) {
            return R.string._0_resource_name_obfuscated_res_0x7f140105;
        }
        if (iX != 1) {
            return iX != 2 ? R.string._0_resource_name_obfuscated_res_0x7f140108 : R.string._0_resource_name_obfuscated_res_0x7f140106;
        }
        return R.string._0_resource_name_obfuscated_res_0x7f140107;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    public static final k3.b2 R(boolean z, long j, h9.m mVar, int i) {
        boolean z8;
        j93.b3 b3Var = j93.b4.B;
        if (!j93.b4.B(mVar).C || !z) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-355372576);
            bfVar.Z(false);
            return null;
        }
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CD(-355423818);
        if (((i & 112) ^ 48) <= 32 || !bfVar2.K(j)) {
            z8 = (i & 48) == 32;
        }
        Object objBV = bfVar2.BV();
        if (z8 || objBV == h9.l.B) {
            float fK = k3.b1.K(j) - 1.0f;
            float fJ = k3.b1.J(j) - 1.0f;
            float fG = k3.b1.G(j) - 1.0f;
            objBV = new k3.b3(new float[]{(-0.574f) * fK, fK * 1.43f, fK * 0.144f, 0.0f, 255.0f, fJ * 0.426f, 0.43f * fJ, fJ * 0.144f, 0.0f, 255.0f, 0.426f * fG, 1.43f * fG, fG * (-0.856f), 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
            bfVar2.CQ(objBV);
        }
        k3.b2 b2Var = (k3.b2) objBV;
        bfVar2.Z(false);
        return b2Var;
    }

    public static Object S(k7.c cVar, c67.bq bqVar) {
        Object objV = bqVar.CG;
        try {
            if (bqVar.CH) {
                p51.j.F(objV);
            } else {
                p51.j.F(objV);
                bqVar.CH = true;
                objV = cVar.V(bqVar);
                p59.b bVar = p59.b.CF;
                if (objV == bVar) {
                    return bVar;
                }
            }
            return (k3.bd) objV;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:86:0x0138  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0149  */
    public static final q7 T(d68.fq fqVar, d68.fp fpVar, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1791825480);
        int i24 = (i & 14) ^ 6;
        if (i24 <= 4 || !bfVar.L(fqVar)) {
            z = (i & 6) == 4;
        }
        int i39 = (i & 112) ^ 48;
        if (i39 <= 32 || !bfVar.N(fpVar)) {
            z8 = (i & 48) == 32;
        }
        p69.b bVar3 = (p69.b) g51.r.C(bfVar, z8 | z, new d68.k8(fqVar, fpVar, (byte) 2));
        if (i39 <= 32 || !bfVar.L(fpVar)) {
            z10 = (i & 48) == 32;
        }
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (z10 || objBV == bsVar) {
            objBV = h0.ct.M(0, bfVar);
        }
        h9.cf cfVar = (h9.cf) objBV;
        if (i39 <= 32 || !bfVar.L(fpVar)) {
            z11 = (i & 48) == 32;
        }
        Object objBV2 = bfVar.BV();
        if (z11 || objBV2 == bsVar) {
            objBV2 = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV2);
        }
        h9.c6 c6Var = (h9.c6) objBV2;
        h9.j.P(fpVar, Integer.valueOf(cfVar.N()), (p69.j) g51.r.C(bfVar, ((i39 > 32 && bfVar.N(fpVar)) || (i & 48) == 32) | bfVar.L(c6Var) | bfVar.L(bVar3) | ((i24 > 4 && bfVar.L(fqVar)) || (i & 6) == 4), new d51.b9(bVar3, fqVar, fpVar, c6Var)), bfVar);
        boolean zContains = fqVar.T.contains(new k32.c2(fpVar.C));
        if (!zContains && !((Boolean) c6Var.getValue()).booleanValue()) {
            bfVar.Z(false);
            return null;
        }
        boolean z15 = false;
        if (fqVar.M.contains(fpVar) && !fqVar.C()) {
            z15 = true;
        }
        boolean z16 = (((i & 896) ^ 384) > 256 && bfVar.L(bVar)) || (i & 384) == 256;
        Object objBV3 = bfVar.BV();
        if (z16 || objBV3 == bsVar) {
            objBV3 = g10.b.B(bVar);
            bfVar.CQ(objBV3);
        }
        boolean zBooleanValue = ((Boolean) ((h9.dq) objBV3).getValue()).booleanValue();
        if (!z15 || !zBooleanValue) {
            bfVar.Z(false);
            return null;
        }
        boolean zM = bfVar.M(zContains);
        if (i24 <= 4 || !bfVar.L(fqVar)) {
            z12 = (i & 6) == 4;
        }
        boolean z17 = zM | z12;
        if (i39 <= 32 || !bfVar.N(fpVar)) {
            z13 = (i & 48) == 32;
        }
        boolean zL = bfVar.L(cfVar) | bfVar.L(c6Var) | z13 | z17 | bfVar.L(bVar3);
        if (((i & 7168) ^ 3072) <= 2048 || !bfVar.L(bVar2)) {
            z14 = (i & 3072) == 2048;
        }
        q7 q7Var = new q7(zContains, (p69.b) g51.r.C(bfVar, zL | z14, new d40.b(zContains, (Object) fqVar, (Object) fpVar, (Object) bVar3, (Object) bVar2, (Object) c6Var, (Object) cfVar, (byte) 2)));
        bfVar.Z(false);
        return q7Var;
    }

    public static final k3.b2 V(boolean z, h9.m mVar, int i) {
        k3.b2 b2VarR = R(z, g3.BC(mVar), mVar, i & 14);
        return b2VarR == null ? T : b2VarR;
    }

    public static final k65.bw W(d68.l0 l0Var, p69.g gVar, float f, h9.m mVar, int i) {
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        g12.j jVar = (g12.j) g17.b.C(g12.j.class, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        boolean zL = bfVar.L(l0Var) | bfVar.L(gVar) | bfVar.L(dVar) | bfVar.H(f);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new k65.bw(l0Var != null ? l0Var.B : null, l0Var != null ? l0Var.C : 0.0f, new gx(gVar, jVar, f, dVar));
            bfVar.CQ(objBV);
        }
        return (k65.bw) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final boolean X(d68.fq fqVar, d68.fp fpVar, boolean z, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean zBooleanValue;
        if (((57344 & i) ^ 24576) <= 16384 || !((h9.bf) mVar).L(bVar2)) {
            z8 = (i & 24576) == 16384;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (z8 || objBV == bsVar) {
            objBV = g10.b.B(bVar2);
            bfVar.CQ(objBV);
        }
        Boolean bool = (Boolean) ((h9.dq) objBV).getValue();
        boolean zBooleanValue2 = bool.booleanValue();
        int i24 = (i & 112) ^ 48;
        if (i24 <= 32 || !bfVar.L(fpVar)) {
            z10 = (i & 48) == 32;
        }
        if (((i & 896) ^ 384) <= 256 || !bfVar.M(z)) {
            z11 = (i & 384) == 256;
        }
        boolean zM = bfVar.M(zBooleanValue2) | z11 | z10;
        Object objBV2 = bfVar.BV();
        if (zM || objBV2 == bsVar) {
            objBV2 = h9.j.BH(Boolean.TRUE);
            bfVar.CQ(objBV2);
        }
        h9.c6 c6Var = (h9.c6) objBV2;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(fqVar)) {
            z12 = (i & 6) == 4;
        }
        if (i24 <= 32 || !bfVar.N(fpVar)) {
            z13 = (i & 48) == 32;
        }
        h9.j.N(fpVar, boolValueOf, bool, (p69.j) g51.r.C(bfVar, bfVar.M(zBooleanValue2) | z13 | z12 | bfVar.L(c6Var), new gz((Object) fqVar, (Object) fpVar, zBooleanValue2, (Object) c6Var, (byte) 0)), bfVar);
        if (((Boolean) c6Var.getValue()).booleanValue() && !z && !fqVar.T.contains(new k32.c2(fpVar.C))) {
            if (zBooleanValue2) {
                bfVar.CD(-852927930);
                bfVar.Z(false);
                zBooleanValue = true;
            } else {
                bfVar.CD(942319881);
                if (((i & 7168) ^ 3072) <= 2048 || !bfVar.L(bVar)) {
                    z14 = (i & 3072) == 2048;
                }
                Object objBV3 = bfVar.BV();
                if (z14 || objBV3 == bsVar) {
                    objBV3 = g10.b.B(bVar);
                    bfVar.CQ(objBV3);
                }
                zBooleanValue = ((Boolean) ((h9.dq) objBV3).getValue()).booleanValue();
                bfVar.Z(false);
            }
            if (zBooleanValue) {
                return true;
            }
        }
        return false;
    }
}
