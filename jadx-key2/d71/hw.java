package d71;

import d54.ss;
import d72.s4;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class hw {
    public static final h9.b7 B = new h9.b7(new h6((byte) 2), (byte) 0);
    public static final h9.b7 C = new h9.b7(new h6((byte) 3), (byte) 1);
    public static final long D;
    public static final c77.f F;
    public static final float G;
    public static final long H;
    public static final long J;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.MILLISECONDS;
        D = p80.l.W(400, mVar);
        F = new c77.f((byte) 26);
        G = 96.0f;
        p80.m mVar2 = p80.m.SECONDS;
        H = p80.l.W(2, mVar2);
        p80.l.W(25, mVar2);
        p80.l.W(30, mVar2);
        p80.l.W(15, mVar2);
        J = p80.l.W(500, mVar);
    }

    public static final void B(j6.w wVar, p69.b bVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-659130654);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.J(d2.fn.X(i)) ? 4 : 2) | i24;
        }
        int iGB = g51.d.GB(bfVar, bVar, i24, g51.d.B5(bfVar, wVar, i24, 0, i39));
        if (g51.d.JF(bfVar, iGB)) {
            j6.w wVarH = e4.dn.H(wVar, 1.0f);
            j93.b3 b3Var = j93.b4.B;
            g51.h.B(bfVar, e4.q.B8(d5.t.K(wVarH, j93.b4.B(bfVar).B.BC(), k3.k.C), 16.0f, 0.0f, 2), e4.dc.B(e4.q.G, j6.c.JZ, bfVar, 54));
            int iX = d2.fn.X(i);
            int i100 = R.string._0_resource_name_obfuscated_res_0x7f1402a9;
            if (iX != 0) {
                i100 = R.string._0_resource_name_obfuscated_res_0x7f1402a8;
            }
            h0.kt.C(g35.f.S(i100, bfVar), e4.q.B8(new e4.cj(1.0f, false), 0.0f, 8.0f, 1), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131064);
            if (i == 1) {
                bfVar.CD(1188999901);
                g86.cl.J((iGB >> 6) & 14, 54, bfVar, null, null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1402a7, bfVar), bVar, false, false);
            } else {
                bfVar.CD(-1795594372);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hm(i, i24, wVar, bVar);
        }
    }

    public static final void C(q4 q4Var, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(62342926);
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, q4Var, i, i))) {
            if (k67.bc_.S(bfVar)) {
                bfVar.CD(-217987656);
                z = !((k67.d9) bfVar.Q(k67.dd.B)).G();
                bfVar.Z(false);
            } else {
                bfVar.CD(1832318493);
                bfVar.Z(false);
                z = false;
            }
            boolean zC = ((m4.dt) bfVar.Q(m4.cm.X)).C();
            h9.j.P(Boolean.valueOf(z), Boolean.valueOf(zC), (p69.j) g51.r.C(bfVar, bfVar.M(zC) | bfVar.N(q4Var) | bfVar.M(z), new hr(zC, q4Var, z)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.c0(q4Var, i, (byte) 12);
        }
    }

    public static final void D(final d69.f0 f0Var, final boolean z, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-334808468);
        final byte b = 0;
        if (!g51.d.J6(bfVar, g51.d.B6(bfVar, z, i, 0, g51.d.F(bfVar, f0Var, i, i)))) {
            bfVar.C4();
            ctVarB5 = bfVar.B5();
            if (ctVarB5 == null) {
                return;
            }
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d71.hp
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b56 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    boolean z8 = z;
                    d69.f0 f0Var2 = f0Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b56) {
                        case 0:
                            hw.D(f0Var2, z8, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            hw.D(f0Var2, z8, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        } else {
            if (bfVar.Q(d68.t.C) != null) {
                o80.k.T();
                return;
            }
            ctVarB5 = bfVar.B5();
            if (ctVarB5 == null) {
                return;
            } else {
                jVar = new p69.j() { // from class: d71.hp
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        boolean z8 = z;
                        d69.f0 f0Var2 = f0Var;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b56) {
                            case 0:
                                hw.D(f0Var2, z8, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                hw.D(f0Var2, z8, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            }
        }
        ctVarB5.F = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x024f  */
    /* JADX WARN: Code duplicated, block: B:159:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:183:0x0477  */
    /* JADX WARN: Code duplicated, block: B:222:0x0563  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114  */
    /* JADX WARN: Code duplicated, block: B:89:0x0201  */
    public static final void F(final d68.fc fcVar, final d68.c8 c8Var, final q qVar, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final int i, final p69.b bVar5, final p69.g gVar, final d69.db dbVar, final d69.fq fqVar, final p69.g gVar2, final List list, final d69.f8 f8Var, final b09.t tVar, final l88.cr crVar, final b2 b2Var, final d69.c cVar, final d68.gm gmVar, final b2 b2Var2, final s4 s4Var, final p69.b bVar6, final p69.g gVar3, final i9.d dVar, h9.m mVar, final int i24, final int i39, final int i100) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        l07.h hVar;
        boolean z12;
        k3.b1 b1Var;
        k65.bd bdVar;
        Set set = qVar.C;
        d69.f0 f0Var = qVar.F;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(435532307);
        int iH1 = g51.d.H1(bfVar, gVar, i24, g51.d.GX(bfVar, bVar5, i24, g51.d.DQ(bfVar, i, i24, g51.d.GQ(bfVar, bVar4, i24, g51.d.GM(bfVar, bVar3, i24, g51.d.GJ(bfVar, bVar2, i24, g51.d.GF(bfVar, bVar, i24, g51.d.HB(bfVar, qVar, i24, g51.d.H7(bfVar, c8Var, i24, g51.d.H4(bfVar, fcVar, i24, i24))))))))));
        int iHX = g51.d.HX(bfVar, cVar, i39, g51.d.HT(bfVar, b2Var, i39, g51.d.DB(bfVar, crVar, i39, g51.d.CT(bfVar, tVar, i39, g51.d.CB(bfVar, f8Var, i39, g51.d.HF(bfVar, list, i39, g51.d.GB(bfVar, gVar2, i39, g51.d.V(bfVar, fqVar, i39, g51.d.F(bfVar, dbVar, i39, i39)))))))));
        if ((805306368 & i39) == 0) {
            iHX |= bfVar.J(gmVar != null ? gmVar.ordinal() : -1) ? 536870912 : 268435456;
        }
        int i101 = i100;
        if ((i100 & 6) == 0) {
            i101 = ((i100 & 8) == 0 ? bfVar.L(b2Var2) : bfVar.N(b2Var2) ? 4 : 2) | i100;
        }
        if ((i100 & 48) == 0) {
            i101 |= (i100 & 64) == 0 ? bfVar.L(s4Var) : bfVar.N(s4Var) ? 32 : 16;
        }
        if ((i100 & 384) == 0) {
            i101 |= bfVar.N(bVar6) ? 256 : 128;
        }
        if ((i100 & 3072) == 0) {
            i101 |= bfVar.N(gVar3) ? 2048 : 1024;
        }
        int iGJ = g51.d.GJ(bfVar, dVar, i100, i101);
        if ((iH1 & 306783379) == 306783378 && (iHX & 306783379) == 306783378) {
            z = (iGJ & 9363) != 9362;
        }
        if (bfVar.C1(z, iH1 & 1)) {
            d69.f7 f7VarC1 = crVar != null ? crVar.C1() : null;
            byte b = 0;
            if (crVar != null) {
                bfVar.CD(-151740652);
                d69.f7 f7Var = f7VarC1;
                if (bVar6 != null && f0Var.P()) {
                    f7Var = null;
                }
                h47.d.P(crVar, f7Var, null, (p69.g) g51.r.C(bfVar, g51.r.D(iHX, 1048576) | bfVar.L(f7Var), new hq(crVar, f7Var, b)), bfVar, (iHX >> 18) & 14);
                bfVar.Z(false);
            } else {
                bfVar.CD(-151499441);
                bfVar.Z(false);
            }
            h9.c6 c6Var = (h9.c6) j3.b.H(new Object[]{fcVar.C.JX}, (p69.b) g51.r.C(bfVar, false, new h6((byte) 4)), bfVar, 48);
            h9.c6 c6VarW = f81.b9.W(((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle(), bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new nn();
                bfVar.CQ(objBV);
            }
            nn nnVar = (nn) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new nq();
                bfVar.CQ(objBV2);
            }
            nq nqVar = (nq) objBV2;
            k65.b9 b9Var = (k65.b9) bfVar.Q(k65.b3.B);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                if (b9Var == null || (bdVar = b9Var.C) == null || (b1Var = bdVar.W) == null || !b9Var.B()) {
                    b1Var = null;
                }
                objBV3 = h9.j.BH(b1Var);
                bfVar.CQ(objBV3);
            }
            h9.c6 c6Var2 = (h9.c6) objBV3;
            Object value = c6Var2.getValue();
            p51.b2 b2Var3 = p51.b2.B;
            if (value != null) {
                bfVar.CD(1934793230);
                if ((iH1 & 896) != 256) {
                    z12 = false;
                    if ((iH1 & 512) != 0 && bfVar.N(qVar)) {
                        z12 = true;
                    }
                } else {
                    z12 = true;
                }
                h9.j.L(bfVar, b2Var3, (p69.j) g51.r.C(bfVar, z12, new d37.c0(c6Var2, qVar, (byte) 7)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-150772305);
                bfVar.Z(false);
            }
            j93.b3 b3Var = j93.b4.B;
            boolean z13 = j93.b4.B(bfVar).C;
            Integer num = fcVar.F;
            k3.b1 b1Var2 = null;
            if (num != null) {
                if (z13) {
                    num = null;
                }
                if (num != null) {
                    b1Var2 = new k3.b1(((long) num.intValue()) << 32);
                }
            }
            int i102 = iH1 & 896;
            if (i102 != 256) {
                z8 = false;
                if ((iH1 & 512) != 0 && bfVar.L(qVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean zD = g51.r.D(iH1, 8388608) | z8;
            Object objBV4 = bfVar.BV();
            if (zD || objBV4 == bsVar) {
                objBV4 = d37.b5.G(f0Var.S() != null, bfVar);
            }
            h9.c6 c6Var3 = (h9.c6) objBV4;
            if (((Boolean) c6Var3.getValue()).booleanValue()) {
                bfVar.CD(-149566033);
                bfVar.Z(false);
            } else {
                bfVar.CD(1934817634);
                h9.j.L(bfVar, c6Var3, (p69.j) g51.r.C(bfVar, (i102 == 256 || ((iH1 & 512) != 0 && bfVar.N(qVar))) | bfVar.L(b1Var2) | bfVar.L(c6Var3), new ht(c6Var2, b1Var2, c6Var3, qVar)));
                bfVar.Z(false);
            }
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = new q4();
                bfVar.CQ(objBV5);
            }
            q4 q4Var = (q4) objBV5;
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = ss.R(bfVar);
            }
            k61.cp cpVar = (k61.cp) objBV6;
            boolean zM = k67.bc_.M(bfVar);
            boolean z14 = true;
            if (((Boolean) k67.bc_.B7(bfVar).getValue()).booleanValue()) {
                bfVar.CD(-149204553);
                bfVar.Z(false);
            } else {
                bfVar.CD(1934849883);
                z14 = bfVar.Q(d68.t.B) != null;
                bfVar.Z(false);
            }
            Object objBV7 = bfVar.BV();
            if (objBV7 == bsVar) {
                objBV7 = d37.b5.F(bfVar);
            }
            n6 n6Var = new n6(fcVar, c8Var, qVar, bVar, bVar2, bVar3, bVar4, i, bVar5, gVar, set.contains(d68.bg.Report) ? dbVar : null, fqVar, gVar2, list, f8Var, tVar, crVar, f7VarC1, bVar6, b2Var, nnVar, cVar, (h0.jh) objBV7, c6VarW, c6Var3, c6Var2, b1Var2, q4Var, zM, z14, b2Var2, s4Var, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new gq(c6Var, (byte) 2)), cpVar);
            h9.cs csVarB = g92.b2.C.B(Boolean.valueOf(cVar != null));
            h9.b7 b7Var = g92.b2.G;
            g92.b9 b9Var2 = cVar != null ? cVar.D : null;
            if (b9Var2 == null) {
                bfVar.CD(1934921274);
                b9Var2 = (g92.b9) bfVar.Q(b7Var);
            } else {
                bfVar.CD(1934919817);
            }
            bfVar.Z(false);
            h9.cs csVarB2 = b7Var.B(b9Var2);
            h9.b7 b7Var2 = qp.B;
            if (i102 != 256) {
                int i103 = iH1 & 512;
                z10 = false;
                if (i103 != 0 && bfVar.L(qVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            Object objBV8 = bfVar.BV();
            if (z10 || objBV8 == bsVar) {
                objBV8 = new qk(new d68.fx(qVar, (byte) 6), 1);
                bfVar.CQ(objBV8);
            }
            int i104 = 48;
            h9.j.D(new h9.cs[]{csVarB, csVarB2, b7Var2.B((qk) objBV8), rm.C.B(qVar.B)}, i9.k.G(-67336493, new d45.cq(qVar, gmVar, nqVar, dVar, n6Var, fqVar, false, (byte) 6), bfVar), bfVar, 48);
            h9.cs csVarB3 = h14.h8.C.B(null);
            h9.b7 b7Var3 = h14.f8.B;
            boolean zD2 = g51.r.D(iGJ, 2048) | bfVar.N(n6Var);
            Object objBV9 = bfVar.BV();
            if (zD2 || objBV9 == bsVar) {
                objBV9 = new d38.gf(gVar3, n6Var, (byte) 5);
                bfVar.CQ(objBV9);
            }
            h9.cs[] csVarArr = {csVarB3, b7Var3.B((p69.b) objBV9)};
            if (fqVar != null) {
                bfVar.CD(-146064242);
                bfVar.CD(1934952439);
                d68.gm gmVar2 = com.anthropic.claude.artifact.frame.ui.p.L(set.contains(d68.bg.CommentDraftReveal), bfVar) ? gmVar : null;
                bfVar.Z(false);
                boolean z15 = qVar.V != null;
                int i105 = ((iHX >> 3) & 14) | 3072;
                d64.df dfVarK = fqVar.K();
                p69.b bVar7 = (p69.b) bfVar.Q(d68.jb.B);
                Object nrVar = nt.CH;
                if (gmVar2 != null) {
                    int iOrdinal = gmVar2.ordinal();
                    boolean z16 = true;
                    if (iOrdinal == 1) {
                        bfVar.CD(499224777);
                        boolean zL = bfVar.L(dfVarK);
                        Object objBV10 = bfVar.BV();
                        if (zL || objBV10 == bsVar) {
                            if (bVar7 != null && z15) {
                                z11 = fqVar.T ? false : true;
                            }
                            objBV10 = d37.b5.G(z11, bfVar);
                        }
                        h9.c6 c6Var4 = (h9.c6) objBV10;
                        boolean zN = bfVar.N(dfVarK);
                        boolean z17 = true;
                        if ((((i105 & 14) ^ 6) <= 4 || !bfVar.L(fqVar)) && (i105 & 6) != 4) {
                            z17 = false;
                        }
                        h9.j.L(bfVar, dfVarK, (p69.j) g51.r.C(bfVar, bfVar.L(c6Var4) | z17 | zN | bfVar.L(bVar7), new d50.br(dfVarK, fqVar, bVar7, c6Var4)));
                        if (!((Boolean) c6Var4.getValue()).booleanValue()) {
                            nrVar = ns.CH;
                        }
                        bfVar.Z(false);
                    } else if (iOrdinal == 2) {
                        bfVar.CD(498896115);
                        if ((((i105 & 14) ^ 6) <= 4 || !bfVar.L(fqVar)) && (i105 & 6) != 4) {
                            z16 = false;
                        }
                        h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(dfVarK) | z16, new dd(fqVar, dfVarK, (byte) 0)), bfVar);
                        if (dfVarK == null && ((Boolean) fqVar.V.getValue()).booleanValue()) {
                            bfVar.CD(16097407);
                            h9.j.L(bfVar, b2Var3, (p69.j) g51.r.C(bfVar, bfVar.L(bVar7), new d37.b6(bVar7, (byte) 16)));
                        } else {
                            bfVar.CD(499057098);
                        }
                        bfVar.Z(false);
                        if (bVar7 != null) {
                            nrVar = new nr(nqVar);
                        }
                        bfVar.Z(false);
                    } else if (iOrdinal != 3) {
                        bfVar.CD(499894470);
                        boolean z18 = true;
                        if ((((i105 & 14) ^ 6) > 4 || !bfVar.L(fqVar)) && (i105 & 6) != 4) {
                        }
                        h9.j.R((p69.b) g51.r.C(bfVar, z18, new d69.fk(fqVar, (byte) 2)), bfVar);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(498734140);
                        if (dfVarK == null) {
                            bfVar.CD(498740773);
                            bfVar.Z(false);
                            hVar = null;
                        } else {
                            bfVar.CD(498740774);
                            hVar = (l07.h) ((p69.b) bfVar.Q(h14.h8.B)).invoke();
                            bfVar.Z(false);
                        }
                        if (hVar != null) {
                            nrVar = new nr(hVar);
                        }
                        bfVar.Z(false);
                    }
                } else {
                    bfVar.CD(499894470);
                    boolean z19 = true;
                    z19 = ((i105 & 14) ^ 6) > 4 ? false : false;
                    h9.j.R((p69.b) g51.r.C(bfVar, z19, new d69.fk(fqVar, (byte) 2)), bfVar);
                    bfVar.Z(false);
                }
                i104 = 48;
                h9.j.D((h9.cs[]) Arrays.copyOf(csVarArr, 2), i9.k.G(581781287, new d37.fn(fqVar, qVar, nrVar, (byte) 15), bfVar), bfVar, 48);
                bfVar.Z(false);
            } else {
                bfVar.CD(-145632753);
                bfVar.Z(false);
            }
            int i106 = i104;
            if (f8Var != null) {
                bfVar.CD(-145597847);
                h9.j.D((h9.cs[]) Arrays.copyOf(csVarArr, 2), i9.k.G(1102349928, new b63.g(f8Var, (byte) 16), bfVar), bfVar, i106);
                bfVar.Z(false);
            } else {
                bfVar.CD(-145499825);
                bfVar.Z(false);
            }
            if (s4Var == null || !((Boolean) c6Var.getValue()).booleanValue()) {
                bfVar.CD(-145346065);
            } else {
                bfVar.CD(1934970812);
                s4Var.B(fcVar.C.JX, Q(f0Var.B3(), fcVar.B, bfVar), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new gq(c6Var, (byte) 1)), bfVar, (iGJ << 6) & 7168);
            }
            bfVar.Z(false);
            if (dbVar != null) {
                bfVar.CD(-145316305);
                h9.j.D((h9.cs[]) Arrays.copyOf(csVarArr, 2), i9.k.G(2143487210, new d37.fn(dbVar, fcVar, qVar, (byte) 14), bfVar), bfVar, i106);
                bfVar.Z(false);
            } else {
                bfVar.CD(-145193297);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d71.hj
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    int iC4 = h9.j.C2(i100);
                    hw.F(fcVar, c8Var, qVar, bVar, bVar2, bVar3, bVar4, i, bVar5, gVar, dbVar, fqVar, gVar2, list, f8Var, tVar, crVar, b2Var, cVar, gmVar, b2Var2, s4Var, bVar6, gVar3, dVar, (h9.m) obj, iC2, iC3, iC4);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void G(q4 q4Var, d69.f0 f0Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-738130729);
        e4.b3 b3Var = e4.b3.B;
        if (g51.d.JF(bfVar, g51.d.BB(bfVar, f0Var, i, g51.d.G7(bfVar, q4Var, i, g51.d.F(bfVar, b3Var, i, i))))) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = new h14.hf();
                bfVar.CQ(objBV);
            }
            h14.hf hfVar = (h14.hf) objBV;
            j6.s sVar = j6.s.CF;
            e4.q.F(h14.hj.C(sVar, false, hfVar, 1), bfVar);
            if (q4Var.B() || f0Var.B8(d69.n.CL)) {
                bfVar.CD(580428212);
                e4.q.F(h14.hj.C(e4.q.BB(b3Var.C(sVar), 0.0f, ((o6.h) h0.ct.BB(G, new o6.h(((o6.d) bfVar.Q(m4.cm.H)).D1(hfVar.C.N())))).CF, 0.0f, 0.0f, 13), false, null, 3), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(580604075);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bq((Object) q4Var, (Object) f0Var, i, (byte) 24);
        }
    }

    public static final void H(q qVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-56504705);
        e4.b3 b3Var = e4.b3.B;
        byte b = 1;
        if (g51.d.J6(bfVar, g51.d.H7(bfVar, qVar, i, g51.d.F(bfVar, b3Var, i, i)))) {
            d69.g1 g1Var = qVar.B;
            d69.f0 f0Var = qVar.F;
            if (g1Var.R() != d69.fs.CG || f0Var.B5() || f0Var.B6()) {
                bfVar.CD(295749315);
                bfVar.Z(false);
                z = false;
            } else {
                bfVar.CD(1533560914);
                z = !k67.bc_.S(bfVar);
                bfVar.Z(false);
            }
            if (z) {
                bfVar.CD(1533561663);
                e4.q.F(k56.cr.C6(e4.dn.K(e4.dn.H(b3Var.B(j6.s.CF, j6.c.CN), 1.0f), 136.0f)), bfVar);
            } else {
                bfVar.CD(295863555);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d68.jz(qVar, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    public static final void J(d69.g1 g1Var, int i, p69.j jVar, p69.b bVar, h9.m mVar, int i24) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1347879679);
        int iGF = g51.d.GF(bfVar, bVar, i24, g51.d.HB(bfVar, jVar, i24, g51.d.S(bfVar, i, i24, g51.d.F(bfVar, g1Var, i24, i24))));
        if (g51.d.JC(bfVar, iGF)) {
            boolean zD = g51.r.D(iGF, 4);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                objBV = Integer.valueOf(i);
                bfVar.CQ(objBV);
            }
            if (i != ((Number) objBV).intValue()) {
                bfVar.CD(-1767741964);
                Integer numValueOf = Integer.valueOf(i);
                if ((iGF & 896) != 256) {
                    z = false;
                    if ((iGF & 512) != 0 && bfVar.N(jVar)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                h9.j.P(g1Var, numValueOf, (p69.j) g51.r.C(bfVar, g51.r.D(iGF, 2048) | z, new d69.fp((Object) jVar, (Object) bVar, (byte) 7)), bfVar);
            } else {
                bfVar.CD(1034624899);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hn((Object) g1Var, i, (Object) jVar, (Object) bVar, i24, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c4  */
    public static final void K(q qVar, nn nnVar, j6.w wVar, i9.d dVar, h9.m mVar, int i) {
        d69.bj bjVar;
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1268318764);
        int iGF = g51.d.GF(bfVar, dVar, i, g51.d.BB(bfVar, wVar, i, g51.d.V(bfVar, nnVar, i, g51.d.H4(bfVar, qVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            int i39 = 0;
            g51.h.B(bfVar, wVar, e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            j6.s sVar = j6.s.CF;
            byte b = 1;
            dVar.invoke(e4.dn.H(sVar, 1.0f).TS(new e4.cj(1.0f, true)), bfVar, Integer.valueOf((iGF >> 6) & 112));
            d69.g1 g1Var = qVar.B;
            d69.f0 f0Var = qVar.F;
            h9.cj cjVar = f0Var.LG;
            h9.cj cjVar2 = f0Var.LD;
            if (g1Var.M0.contains(d68.bg.Header) && g1Var.BB()) {
                bfVar.CD(-857675270);
                if (((d69.bj) cjVar2.getValue()) == null && !((Boolean) cjVar.getValue()).booleanValue() && g1Var.B4()) {
                    bfVar.CD(-857625360);
                    h9.j.L(bfVar, f0Var, (p69.j) g51.r.C(bfVar, bfVar.L(f0Var), new d69.dz(f0Var, b)));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-857475444);
                    bfVar.Z(false);
                }
                if (((Boolean) cjVar.getValue()).booleanValue()) {
                    i24 = 1;
                    if (((d69.bj) cjVar2.getValue()) != null) {
                        bjVar = (d69.bj) cjVar2.getValue();
                        i24 = 0;
                        if (bjVar != null) {
                            i24 = bjVar.JX;
                        }
                    }
                } else {
                    bjVar = (d69.bj) cjVar2.getValue();
                    i24 = 0;
                    if (bjVar != null) {
                        i24 = bjVar.JX;
                    }
                }
                if (i24 == 0 || ((i24 == 1 && ((Boolean) f0Var.LH.getValue()).booleanValue()) || f0Var.B5())) {
                    i24 = 0;
                }
                if (i24 == 0) {
                    bfVar.CD(-857442058);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-857442057);
                    h9.j.J(nnVar, (p69.g) g51.r.C(bfVar, g51.r.D(iGF, 32), new d6(nnVar, (byte) 5)), bfVar);
                    B(m1.x.V(sVar, (p69.g) g51.r.C(bfVar, g51.r.D(iGF, 32), new d6(nnVar, (byte) 6))), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(f0Var), new d62.v(0, f0Var, null, "", "f3ebf1a806d6", i39, (byte) 29))), bfVar, i24, 0);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-857227444);
                bfVar.Z(false);
            }
            if (bfVar.Q(d68.t.B) != null) {
                o80.k.T();
                return;
            }
            h0.ct.B4(bfVar, -857170653, false, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.bg((Object) qVar, (Object) nnVar, (Object) wVar, (Object) dVar, i, (byte) 19);
        }
    }

    public static final void L(q qVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-506504346);
        if (g51.d.J9(bfVar, g51.d.H4(bfVar, qVar, i, i))) {
            d69.g1 g1Var = qVar.B;
            if (qVar.F.B5()) {
                bfVar.CD(-1419367734);
                bfVar.Z(false);
            } else if (g1Var.T()) {
                bfVar.CD(-1419366346);
                if (g1Var.V()) {
                    bfVar.CD(-1419365447);
                    g32.s.D(bfVar, 0);
                } else {
                    bfVar.CD(-1050637636);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            } else if (((d69.b8) g1Var.LV.getValue()) == d69.b8.CJ) {
                bfVar.CD(-1419362697);
                g32.s.C(g32.t.CK, bfVar, 6, 0);
                bfVar.Z(false);
            } else if (g1Var.B2() == d69.gk.CJ || g1Var.B2() == d69.gk.CH) {
                bfVar.CD(-1419357892);
                g32.s.C(null, bfVar, 0, 1);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1050394596);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d68.jz(qVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public static final void M(d69.g1 g1Var, boolean z, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(738030358);
        byte b = 0;
        if (g51.d.J6(bfVar, g51.d.W(bfVar, z, i, g51.d.F(bfVar, g1Var, i, i)))) {
            if (!g1Var.B9()) {
                z8 = z;
            }
            qp.C(z8, bfVar, 0);
            d69.fs fsVarR = g1Var.R();
            d69.fs fsVar = d69.fs.CG;
            if (fsVarR == fsVar || (!g1Var.B9() && g1Var.Z())) {
                bfVar.CD(577579980);
                qp.B(bfVar, 0);
            } else {
                bfVar.CD(725131340);
            }
            bfVar.Z(false);
            qk qkVar = (qk) bfVar.Q(qp.B);
            if (g1Var.R() != fsVar || g1Var.T()) {
                bfVar.CD(725302956);
            } else {
                bfVar.CD(577584896);
                h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(qkVar), new d64.dx(qkVar, (byte) 10)), bfVar);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hl(g1Var, z, i, b);
        }
    }

    public static final void N(d69.fq fqVar, h9.cj cjVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(442507742);
        int iV = g51.d.V(bfVar, cjVar, i, g51.d.F(bfVar, fqVar, i, i));
        if (g51.d.J6(bfVar, iV)) {
            h9.c6 c6VarG = k67.fj.G(bfVar);
            boolean zM = k67.bc_.M(bfVar);
            p69.b bVarBC = k51.l.BC(bfVar);
            k51.bk bkVar = (k51.bk) bfVar.Q(k51.bl.B);
            l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
            h9.j.K(new Object[]{fqVar, Boolean.valueOf(zM), cjVar, bVarBC, bkVar, cVar}, (p69.g) g51.r.C(bfVar, g51.r.D(iV, 4) | bfVar.M(zM) | g51.r.D(iV, 32) | bfVar.L(bVarBC) | bfVar.N(bkVar) | bfVar.N(cVar), new hk((Object) fqVar, zM, (Object) cjVar, (Object) bVarBC, (Object) bkVar, (Object) cVar, (byte) 0)), bfVar);
            h9.j.P(fqVar, c6VarG, (p69.j) g51.r.C(bfVar, bfVar.L(c6VarG) | g51.r.D(iV, 4), new d69.fp(c6VarG, fqVar)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bq((Object) fqVar, (Object) cjVar, i, (byte) 23);
        }
    }

    public static final boolean P(d69.f0 f0Var) {
        d69.b bVarF = f0Var.F();
        if (bVarF == null) {
            return false;
        }
        if (!((Boolean) f0Var.CF.invoke()).booleanValue() || !((Set) f0Var.CK.get()).contains(d68.bg.Permissions)) {
            bVarF = null;
        }
        return (bVarF == null || !bVarF.K4 || f0Var.B5()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    public static final String Q(d69.f6 f6Var, String str, h9.m mVar) {
        String str2;
        String strB;
        Object obj;
        if (!f6Var.equals(d69.f4.CH)) {
            str = null;
            if (!f6Var.equals(d69.f5.CH)) {
                if (!(f6Var instanceof d69.f3)) {
                    o80.k.X();
                    return null;
                }
                str = ((d69.f3) f6Var).B;
            }
        }
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(str);
        Object objBV = bfVar.BV();
        if (zL) {
            if (str != null) {
                str2 = null;
            } else {
                str2 = null;
            }
            bfVar.CQ(str2);
            obj = str2;
        } else {
            obj = objBV;
            if (objBV == h9.l.B) {
                if (str != null || (strB = k33.h.B(str)) == null) {
                    str2 = null;
                } else {
                    boolean zH = k33.t.H(strB);
                    str2 = strB;
                    if (zH) {
                        str2 = null;
                    }
                }
                bfVar.CQ(str2);
                obj = str2;
            }
        }
        return (String) obj;
    }

    public static final String R(d69.f6 f6Var, String str, h9.m mVar, int i) {
        String strQ = Q(f6Var, str, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        if (strQ != null) {
            bfVar.CD(-1342721179);
            bfVar.Z(false);
            return strQ;
        }
        bfVar.CD(-1342720683);
        boolean zEquals = f6Var.equals(d69.f4.CH);
        int i24 = R.string._0_resource_name_obfuscated_res_0x7f1403a5;
        if (zEquals) {
            i24 = R.string._0_resource_name_obfuscated_res_0x7f1403a6;
        }
        String strS = g35.f.S(i24, bfVar);
        bfVar.Z(false);
        return strS;
    }
}
