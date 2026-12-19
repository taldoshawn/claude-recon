package e32;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d54.b66;
import d98.sm;

/* JADX INFO: loaded from: classes.dex */
public abstract class lp {
    public static final h9.b7 B = new h9.b7(new e22.k((byte) 19), (byte) 0);
    public static final h9.b7 C = new h9.b7(new e22.k((byte) 20), (byte) 0);
    public static final h9.b7 D = new h9.b7(new e22.k((byte) 21), (byte) 0);
    public static final h9.b7 F = new h9.b7(new c26.b5((byte) 13), (byte) 0);
    public static final h9.b7 G = new h9.b7(new e22.k((byte) 22), (byte) 0);

    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    public static final void B(mg mgVar, j6.w wVar, j6.w wVar2, m3.cf cfVar, p69.b bVar, h9.m mVar, int i, int i24) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(923513139);
        int iGL = g51.d.GL(bfVar, bVar, i, i24, g51.d.HG(bfVar, cfVar, i, i24, g51.d.BN(bfVar, wVar2, i, i24, g51.d.V(bfVar, wVar, i, g51.d.F(bfVar, mgVar, i, i)))));
        if (g51.d.J8(bfVar, iGL)) {
            bfVar.C6();
            int i39 = i & 1;
            h9.bs bsVar = h9.l.B;
            if (i39 == 0 || bfVar.BC()) {
                if ((i24 & 8) != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == bsVar) {
                        objBV = h0.ct.B0(bfVar);
                    }
                    cfVar = (m3.cf) objBV;
                    iGL &= -7169;
                }
                if ((i24 & 16) != 0) {
                    bVar = (p69.b) g51.r.B(bfVar, new bq((byte) 12));
                }
            } else {
                bfVar.C4();
                if ((i24 & 8) != 0) {
                    iGL &= -7169;
                }
            }
            bfVar.B0();
            k51.d0 d0VarBT = k51.l.BT(bfVar);
            boolean zD = g51.r.D(iGL, 4);
            Object objBV2 = bfVar.BV();
            if (zD || objBV2 == bsVar) {
                objBV2 = Boolean.valueOf(p70.q.H(cfVar.B, Boolean.TRUE));
                bfVar.CQ(objBV2);
            }
            boolean zBooleanValue = ((Boolean) objBV2).booleanValue();
            int i100 = iGL & 14;
            h9.j.J(mgVar, (p69.g) g51.r.C(bfVar, bfVar.M(zBooleanValue) | g51.r.D(iGL, 16388) | bfVar.L(d0VarBT), new d55.jz(zBooleanValue, (Object) mgVar, (Object) bVar, (Object) d0VarBT, (byte) 8)), bfVar);
            if (((iGL & 7168) ^ 3072) <= 2048 || !bfVar.N(cfVar)) {
                z = (iGL & 3072) == 2048;
            }
            g51.h.B(bfVar, k1.d.N(wVar2, (p69.g) g51.r.C(bfVar, z, new d37.hr(cfVar, (byte) 10))), e4.z.D(j6.c.CF, false));
            if (mgVar != null) {
                bfVar.CD(-902155467);
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = ll.CG;
                    bfVar.CQ(objBV3);
                }
                g4.L(mgVar, k51.l.X(l8.bd.C(j6.s.CF, p51.b2.B, (PointerInputEventHandler) objBV3).TS(wVar), d0VarBT, h10.l.D(bfVar), null, bfVar, 0, 4), null, bfVar, i100);
            } else {
                bfVar.CD(2098082293);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.bv((byte) 9, i, i24, (Object) mgVar, (Object) wVar, (Object) wVar2, (Object) cfVar, (Object) bVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0132  */
    public static final void C(final l4 l4Var, final k1.b2 b2Var, boolean z, final j6.w wVar, final m3.cf cfVar, final h9.c6 c6Var, final boolean z8, final i9.d dVar, h9.m mVar, int i) {
        final boolean z10;
        final boolean zD;
        final boolean zBooleanValue;
        f3.l lVarBF;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-976918396);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(l4Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(b2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.L(wVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= (32768 & i) == 0 ? bfVar.L(cfVar) : bfVar.N(cfVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar.L(c6Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= bfVar.M(z8) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i24 |= bfVar.N(dVar) ? 8388608 : 4194304;
        }
        if (bfVar.C1((4793491 & i24) != 4793490, i24 & 1)) {
            if (l4Var != null) {
                bfVar.CD(-676530906);
                c6Var.setValue(l4Var);
                k67.d6.C(bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-676446338);
                bfVar.Z(false);
            }
            p69.g gVar = (p69.g) bfVar.Q(C);
            h9.bs bsVar = h9.l.B;
            if (gVar == null) {
                bfVar.CD(-676402164);
                bfVar.Z(false);
            } else {
                bfVar.CD(-676402163);
                boolean z11 = c6Var.getValue() != null;
                boolean zL = bfVar.L(gVar) | bfVar.M(z11);
                Object objBV = bfVar.BV();
                if (zL || objBV == bsVar) {
                    objBV = new lk(gVar, z11);
                    bfVar.CQ(objBV);
                }
                h9.j.R((p69.b) objBV, bfVar);
                bfVar.Z(false);
            }
            Object value = c6Var.getValue();
            if (z8) {
                value = null;
            }
            final l4 l4Var2 = (l4) value;
            if (l4Var2 != null) {
                z10 = l4Var2.B;
            }
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(null);
                bfVar.CQ(objBV2);
            }
            final h9.c6 c6Var2 = (h9.c6) objBV2;
            h9.b0 b0Var = k47.bt.B;
            f3.c cVar = ((k47.bs) bfVar.Q(b0Var)).CG;
            if (z10) {
                bfVar.CD(1779311026);
                zD = ((k47.bs) bfVar.Q(b0Var)).D();
                bfVar.Z(false);
            } else {
                bfVar.CD(-675931805);
                bfVar.Z(false);
                zD = false;
            }
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.BH(null);
                bfVar.CQ(objBV3);
            }
            final h9.c6 c6Var3 = (h9.c6) objBV3;
            if (zD) {
                bfVar.CD(1779320045);
                zBooleanValue = ((Boolean) ((p69.b) bfVar.Q(g87.l.B)).invoke()).booleanValue();
                bfVar.Z(false);
            } else {
                bfVar.CD(-675652216);
                bfVar.Z(false);
                zBooleanValue = false;
            }
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = h0.ct.B0(bfVar);
            }
            final m3.cf cfVar2 = (m3.cf) objBV4;
            h9.c6 c6VarBS = h9.j.BS(Boolean.valueOf(l4Var == null), bfVar);
            if (zBooleanValue) {
                bfVar.CD(1779326221);
                lVarBF = f04.dp.BF(bfVar);
            } else {
                bfVar.CD(1779327433);
                j93.b4.B.getClass();
                lVarBF = j93.b3.N;
            }
            bfVar.Z(false);
            boolean zM = bfVar.M(zD) | bfVar.L(cVar) | bfVar.L(lVarBF);
            Object objBV5 = bfVar.BV();
            if (zM || objBV5 == bsVar) {
                h9.c6 c6Var4 = c6Var3;
                if (!zD) {
                    c6Var4 = null;
                }
                objBV5 = new rk(cVar, lVarBF, c6Var2, c6Var4, cfVar2, c6VarBS);
                bfVar.CQ(objBV5);
            }
            final rk rkVar = (rk) objBV5;
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = h9.dl.C(new dn(c6Var2, (byte) 6));
                bfVar.CQ(objBV6);
            }
            final h9.dq dqVar = (h9.dq) objBV6;
            final k51.d0 d0VarBT = k51.l.BT(bfVar);
            Object objBV7 = bfVar.BV();
            Object obj = objBV7;
            if (objBV7 == bsVar) {
                m3.cf cfVar3 = new m3.cf();
                boolean z12 = false;
                if (l4Var != null && z) {
                    z12 = true;
                }
                cfVar3.B = Boolean.valueOf(z12);
                bfVar.CQ(cfVar3);
                obj = cfVar3;
            }
            final m3.cf cfVar4 = (m3.cf) obj;
            final k61.h hVarBJ = k26.h.BJ(bfVar);
            final l4.c cVar2 = (l4.c) bfVar.Q(m4.cm.M);
            bfVar.CD(1779351044);
            Object objQ = bfVar.Q(D);
            if (!k67.bc_.M(bfVar)) {
                objQ = null;
            }
            p69.b bVar = (p69.b) objQ;
            bfVar.Z(false);
            final j6.w wVarB = j6.s.CF;
            if (bVar == null || l4Var == null || !((Boolean) bVar.invoke()).booleanValue()) {
                bfVar.CD(1779368524);
            } else {
                bfVar.CD(1779365131);
                Object objBV8 = bfVar.BV();
                if (objBV8 == bsVar) {
                    objBV8 = new k51.fx(6);
                    bfVar.CQ(objBV8);
                }
                wVarB = k51.ft.B(wVarB, (k51.fx) objBV8, bVar);
            }
            bfVar.Z(false);
            k65.c6.C(i9.k.G(-1884962451, new p69.l() { // from class: e32.ld
                @Override // p69.l
                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    final d2.dr drVar = (d2.dr) obj2;
                    j6.w wVar2 = (j6.w) obj3;
                    h9.m mVar2 = (h9.m) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    int i39 = iIntValue;
                    if ((iIntValue & 6) == 0) {
                        i39 = (((h9.bf) mVar2).L(drVar) ? 4 : 2) | iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i39 |= ((h9.bf) mVar2).L(wVar2) ? 32 : 16;
                    }
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((i39 & 147) != 146, i39 & 1)) {
                        j6.w wVarH = e4.dn.H(wVar.TS(wVarB).TS(wVar2), 1.0f);
                        m3.cf cfVar5 = cfVar2;
                        boolean zN = bfVar2.N(cfVar5);
                        final rk rkVar2 = rkVar;
                        boolean zN2 = zN | bfVar2.N(rkVar2);
                        Object objBV9 = bfVar2.BV();
                        h9.bs bsVar2 = h9.l.B;
                        if (zN2 || objBV9 == bsVar2) {
                            objBV9 = new e00.cv(cfVar5, rkVar2, (byte) 23);
                            bfVar2.CQ(objBV9);
                        }
                        j6.w wVarV = m1.x.V(wVarH, (p69.g) objBV9);
                        final m3.cf cfVar6 = cfVar4;
                        boolean zN3 = bfVar2.N(cfVar6);
                        Object objBV10 = bfVar2.BV();
                        if (zN3 || objBV10 == bsVar2) {
                            objBV10 = new d47.dd(cfVar6, (byte) 4);
                            bfVar2.CQ(objBV10);
                        }
                        j6.w wVarN = k1.d.N(wVarV, (p69.g) objBV10);
                        j6.m mVar3 = j6.c.CN;
                        g51.h.B(bfVar2, wVarN, e4.z.D(mVar3, false));
                        final boolean z13 = zD;
                        final h9.c6 c6Var5 = c6Var3;
                        final h9.c6 c6Var6 = c6Var2;
                        if (z13) {
                            bfVar2.CD(1213329998);
                            final d5.b5 b5VarB = g87.h.B(bfVar2);
                            j93.b3 b3Var = j93.b4.B;
                            final long j = j93.b4.B(bfVar2).DG;
                            final long jN = k3.k.N(f04.dp.BB(bfVar2), f04.dp.B9(bfVar2));
                            k3.x xVar = b5VarB.C;
                            k3.c3 c3Var = xVar instanceof k3.c3 ? (k3.c3) xVar : null;
                            long jB = c3Var != null ? c3Var.CF : k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0);
                            if (jB == 16) {
                                jB = j;
                            }
                            final long jN2 = k3.k.N(jB, j93.b4.B(bfVar2).B.BK());
                            j6.w wVarW = drVar.W(e4.b3.B.C(j6.s.CF), 2.0f, new d2.dj(drVar, (byte) 0));
                            boolean zN4 = ((i39 & 14) == 4) | bfVar2.N(rkVar2);
                            final boolean z14 = zBooleanValue;
                            boolean zM2 = zN4 | bfVar2.M(z14) | bfVar2.L(b5VarB) | bfVar2.K(jN2) | bfVar2.K(jN) | bfVar2.K(j);
                            Object objBV11 = bfVar2.BV();
                            if (zM2 || objBV11 == bsVar2) {
                                objBV11 = new p69.g() { // from class: e32.lf
                                    @Override // p69.g
                                    public final Object invoke(Object obj6) {
                                        k0.k kVar = (k0.k) obj6;
                                        h9.dq dqVar2 = (h9.dq) c6Var5.getValue();
                                        final Float f = dqVar2 != null ? (Float) dqVar2.getValue() : null;
                                        k2.f fVar = (k2.f) c6Var6.getValue();
                                        if (fVar == null || f == null || !drVar.G()) {
                                            return kVar.F(new e29.v((byte) 20));
                                        }
                                        final k2.g gVarD = rkVar2.D(fVar, Float.valueOf(Float.intBitsToFloat((int) (kVar.CF.J() & 4294967295L))), kVar, f.floatValue());
                                        final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(gVarD.B)) << 32) | (((long) Float.floatToRawIntBits(gVarD.C)) & 4294967295L);
                                        final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(gVarD.D())) << 32) | (((long) Float.floatToRawIntBits(gVarD.C())) & 4294967295L);
                                        float fFloor = (float) Math.floor(Float.intBitsToFloat((int) (gVarD.G >> 32)));
                                        f3.l lVar = f3.n.B;
                                        f3.k kVar2 = new f3.k(fFloor);
                                        f3.l lVar2 = new f3.l(kVar2, kVar2, kVar2, kVar2);
                                        j93.b4.F.getClass();
                                        final d71.jz jzVarH = g87.f.H(kVar, lVar2, j93.b2.F, jFloatToRawIntBits2, true);
                                        final boolean z15 = z14;
                                        final d71.jz jzVarH2 = z15 ? null : g87.f.H(kVar, lVar2, j93.b2.D, jFloatToRawIntBits2, true);
                                        final k3.l lVarB = k3.p.B();
                                        k3.l.G(lVarB, gVarD);
                                        final d5.b5 b5Var = b5VarB;
                                        final long j30 = jN2;
                                        final long j60 = jN;
                                        final long j68 = j;
                                        return kVar.F(new p69.g() { // from class: e32.lh
                                            @Override // p69.g
                                            public final Object invoke(Object obj7) {
                                                k3.l lVar3 = lVarB;
                                                Float f22 = f;
                                                long j90 = jFloatToRawIntBits;
                                                d71.jz jzVar = jzVarH;
                                                k6.h hVar = (k6.h) obj7;
                                                j7.c cVarDG = hVar.DG();
                                                long jS = cVarDG.S();
                                                cVarDG.L().B();
                                                try {
                                                    ((k6.d) cVarDG.CG).B(lVar3, 0);
                                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j90 >> 32));
                                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j90 & 4294967295L));
                                                    ((k6.d) hVar.DG().CG).J(fIntBitsToFloat, fIntBitsToFloat2);
                                                    try {
                                                        jzVar.invoke(hVar, Float.valueOf(1.0f - f22.floatValue()));
                                                        p69.j jVar = jzVarH2;
                                                        if (jVar != null) {
                                                            jVar.invoke(hVar, f22);
                                                        }
                                                        ((k6.d) hVar.DG().CG).J(-fIntBitsToFloat, -fIntBitsToFloat2);
                                                        d37.b5.B1(cVarDG, jS);
                                                        d5.b5 b5Var2 = b5Var;
                                                        float f59 = b5Var2.B;
                                                        boolean z16 = z15;
                                                        k2.g gVar2 = gVarD;
                                                        if (z16) {
                                                            float fCeil = (float) Math.ceil(hVar.D9(o6.p.V(f59, 1.0f, f22.floatValue())));
                                                            long jX = k3.k.X(j30, j60, f22.floatValue());
                                                            float f83 = fCeil / 2.0f;
                                                            long jM = k2.d.M(j90, (((long) Float.floatToRawIntBits(f83)) << 32) | (((long) Float.floatToRawIntBits(f83)) & 4294967295L));
                                                            float fD = gVar2.D() - fCeil;
                                                            float fC = gVar2.C() - fCeil;
                                                            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fD);
                                                            long jFloatToRawIntBits4 = ((long) Float.floatToRawIntBits(fC)) & 4294967295L;
                                                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (gVar2.G >> 32)) - f83;
                                                            k6.h.BZ(hVar, jX, jM, jFloatToRawIntBits4 | (jFloatToRawIntBits3 << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L), new k6.m(fCeil, 0.0f, 0, 0, null, 30), 0.0f, 224);
                                                        } else {
                                                            float fD9 = hVar.D9(o6.p.V(f59, 0.0f, f22.floatValue()));
                                                            if (fD9 < 1.0f) {
                                                                fD9 = 1.0f;
                                                            }
                                                            k3.x xVar2 = b5Var2.C;
                                                            k3.c3 c3Var2 = xVar2 instanceof k3.c3 ? (k3.c3) xVar2 : null;
                                                            k6.h.BZ(hVar, k3.k.X(c3Var2 != null ? c3Var2.CF : k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0), j68, f22.floatValue()), j90, jFloatToRawIntBits2, gVar2.G, new k6.m(fD9, 0.0f, 0, 0, null, 30), 0.0f, 224);
                                                        }
                                                        return p51.b2.B;
                                                    } catch (Throwable th) {
                                                        ((k6.d) hVar.DG().CG).J(-fIntBitsToFloat, -fIntBitsToFloat2);
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    d37.b5.B1(cVarDG, jS);
                                                    throw th2;
                                                }
                                            }
                                        });
                                    }
                                };
                                bfVar2.CQ(objBV11);
                            }
                            e4.z.B(k0.l.H(wVarW, (p69.g) objBV11), bfVar2, 0);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(1216898191);
                            bfVar2.Z(false);
                        }
                        Boolean boolValueOf = Boolean.valueOf(l4Var != null);
                        final boolean z15 = z10;
                        boolean zM3 = bfVar2.M(z15);
                        boolean z16 = z8;
                        boolean zM4 = zM3 | bfVar2.M(z16);
                        final k61.cc ccVar = hVarBJ;
                        boolean zL2 = zM4 | bfVar2.L(ccVar);
                        Object objBV12 = bfVar2.BV();
                        if (zL2 || objBV12 == bsVar2) {
                            objBV12 = new ch(z15, z16, ccVar);
                            bfVar2.CQ(objBV12);
                        }
                        final h9.c6 c6Var7 = c6Var;
                        final l4 l4Var3 = l4Var2;
                        final l4.c cVar3 = cVar2;
                        final k51.d0 d0Var = d0VarBT;
                        final k1.b2 b2Var2 = b2Var;
                        final m3.cf cfVar7 = cfVar;
                        final h9.dq dqVar2 = dqVar;
                        final i9.d dVar2 = dVar;
                        d2.r.B(1600512, 34, bfVar2, mVar3, null, boolValueOf, "composer slot", (p69.g) objBV12, null, i9.k.G(-1059171914, new p69.l() { // from class: e32.lg
                            /* JADX WARN: Code duplicated, block: B:101:0x0224  */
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
                            public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                                j6.w wVarB2;
                                boolean z17;
                                j6.w wVarX;
                                d2.cd cdVarK;
                                d2.dn dnVar;
                                j6.w wVarC;
                                j6.w wVarJ;
                                Object objL;
                                d2.v vVar = (d2.v) obj6;
                                Boolean bool = (Boolean) obj7;
                                final boolean zBooleanValue2 = bool.booleanValue();
                                h9.m mVar4 = (h9.m) obj8;
                                int iIntValue2 = ((Integer) obj9).intValue();
                                int i100 = iIntValue2;
                                if ((iIntValue2 & 6) == 0) {
                                    i100 = ((iIntValue2 & 8) == 0 ? ((h9.bf) mVar4).L(vVar) : ((h9.bf) mVar4).N(vVar) ? 4 : 2) | iIntValue2;
                                }
                                if ((iIntValue2 & 48) == 0) {
                                    i100 |= ((h9.bf) mVar4).M(zBooleanValue2) ? 32 : 16;
                                }
                                h9.bf bfVar3 = (h9.bf) mVar4;
                                if (bfVar3.C1((i100 & 147) != 146, i100 & 1)) {
                                    d2.bh bhVar = vVar.B;
                                    Object value2 = bhVar.C().D.getValue();
                                    d2.bx bxVar = d2.bx.CG;
                                    boolean z18 = value2 != bxVar;
                                    boolean z19 = bhVar.C().B.D() != bhVar.C().D.getValue();
                                    final boolean z20 = z15;
                                    h9.bs bsVar3 = h9.l.B;
                                    if (z20) {
                                        bfVar3.CD(1334477803);
                                        d3.d5 d5VarC = bhVar.C();
                                        d3.dc dcVar = d3.h.M;
                                        boolean zL3 = d5VarC.L();
                                        d3.d8 d8Var = d5VarC.B;
                                        if (zL3) {
                                            objL = d2.fn.L(bfVar3, 1666827533, false, d8Var);
                                        } else {
                                            bfVar3.CD(1666573488);
                                            boolean zL4 = bfVar3.L(d5VarC);
                                            objL = bfVar3.BV();
                                            if (zL4 || objL == bsVar3) {
                                                j4.l lVarB = j4.k.B();
                                                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                                                j4.l lVarC = j4.k.C(lVarB);
                                                try {
                                                    objL = d8Var.D();
                                                    j4.k.F(lVarB, lVarC, gVarG);
                                                    bfVar3.CQ(objL);
                                                } catch (Throwable th) {
                                                    j4.k.F(lVarB, lVarC, gVarG);
                                                    throw th;
                                                }
                                            }
                                            bfVar3.Z(false);
                                        }
                                        d2.bx bxVar2 = (d2.bx) objL;
                                        bfVar3.CD(225683986);
                                        float f = (bxVar2 == bxVar) != zBooleanValue2 ? 0.0f : 1.0f;
                                        bfVar3.Z(false);
                                        Float fValueOf = Float.valueOf(f);
                                        boolean zL5 = bfVar3.L(d5VarC);
                                        Object objBV13 = bfVar3.BV();
                                        if (zL5 || objBV13 == bsVar3) {
                                            objBV13 = h9.dl.C(new sm(d5VarC, (byte) 4));
                                            bfVar3.CQ(objBV13);
                                        }
                                        d2.bx bxVar3 = (d2.bx) ((h9.dq) objBV13).getValue();
                                        bfVar3.CD(225683986);
                                        float f22 = (bxVar3 == bxVar) != zBooleanValue2 ? 0.0f : 1.0f;
                                        bfVar3.Z(false);
                                        Float fValueOf2 = Float.valueOf(f22);
                                        boolean zL6 = bfVar3.L(d5VarC);
                                        Object objBV14 = bfVar3.BV();
                                        if (zL6 || objBV14 == bsVar3) {
                                            objBV14 = h9.dl.C(new sm(d5VarC, (byte) 5));
                                            bfVar3.CQ(objBV14);
                                        }
                                        bfVar3.CD(63684580);
                                        d3.d9 d9VarB7 = d3.h.B7(350, 0, j93.cp.Q, 2);
                                        bfVar3.Z(false);
                                        d3.d2 d2VarW = d3.h.W(d5VarC, fValueOf, fValueOf2, d9VarB7, dcVar, bfVar3, 196608);
                                        boolean zL7 = bfVar3.L(d2VarW);
                                        Object objBV15 = bfVar3.BV();
                                        if (zL7 || objBV15 == bsVar3) {
                                            objBV15 = new d54.m(c6Var5, d2VarW, (byte) 6);
                                            bfVar3.CQ(objBV15);
                                        }
                                        h9.j.R((p69.b) objBV15, bfVar3);
                                        bfVar3.Z(false);
                                    } else {
                                        bfVar3.CD(1334878540);
                                        bfVar3.Z(false);
                                    }
                                    Boolean boolValueOf2 = Boolean.valueOf(z19);
                                    int i101 = i100 & 112;
                                    boolean zM5 = (i101 == 32) | bfVar3.M(z19);
                                    h9.c6 c6Var8 = c6Var7;
                                    boolean zL8 = zM5 | bfVar3.L(c6Var8);
                                    Object objBV16 = bfVar3.BV();
                                    if (zL8 || objBV16 == bsVar3) {
                                        objBV16 = new b66(zBooleanValue2, z19, c6Var8, c6Var6, (p58.f) null);
                                        bfVar3.CQ(objBV16);
                                    }
                                    h9.j.P(bool, boolValueOf2, (p69.j) objBV16, bfVar3);
                                    final boolean z21 = !z18;
                                    j6.w wVarR = j6.s.CF;
                                    if (z18) {
                                        bfVar3.CD(43076878);
                                        Object objBV17 = bfVar3.BV();
                                        if (objBV17 == bsVar3) {
                                            objBV17 = new fq((byte) 19);
                                            bfVar3.CQ(objBV17);
                                        }
                                        wVarB2 = n1.x.B(wVarR, (p69.g) objBV17);
                                        bfVar3.Z(false);
                                    } else {
                                        bfVar3.CD(43076126);
                                        bfVar3.Z(false);
                                        wVarB2 = wVarR;
                                    }
                                    l4 l4Var4 = l4Var3;
                                    Object obj10 = null;
                                    if (zBooleanValue2 && l4Var4 != null) {
                                        obj10 = l4Var4.C;
                                    }
                                    boolean zM6 = bfVar3.M(z18) | bfVar3.L(obj10);
                                    Object objBV18 = bfVar3.BV();
                                    if (zM6 || objBV18 == bsVar3) {
                                        Object obj11 = cfVar6.B;
                                        Boolean bool2 = Boolean.TRUE;
                                        if (!p70.q.H(obj11, bool2)) {
                                            m3.cf cfVar8 = cfVar7;
                                            z17 = cfVar8 != null ? p70.q.H(cfVar8.B, bool2) : false;
                                        }
                                        objBV18 = Boolean.valueOf(z17);
                                        bfVar3.CQ(objBV18);
                                    }
                                    final boolean zBooleanValue3 = ((Boolean) objBV18).booleanValue();
                                    Boolean boolValueOf3 = Boolean.valueOf(z21);
                                    boolean zM7 = bfVar3.M(z21) | bfVar3.M(zBooleanValue3);
                                    final l4.c cVar4 = cVar3;
                                    boolean zN5 = zM7 | bfVar3.N(cVar4) | bfVar3.M(z20);
                                    final k61.cc ccVar2 = ccVar;
                                    boolean zL9 = zN5 | bfVar3.L(ccVar2);
                                    boolean z22 = i101 == 32;
                                    final k51.d0 d0Var2 = d0Var;
                                    boolean zL10 = bfVar3.L(d0Var2) | zL9 | z22;
                                    final k1.b2 b2Var3 = b2Var2;
                                    boolean zL11 = zL10 | bfVar3.L(b2Var3);
                                    Object objBV19 = bfVar3.BV();
                                    if (zL11 || objBV19 == bsVar3) {
                                        objBV19 = new p69.g() { // from class: e32.lj
                                            @Override // p69.g
                                            public final Object invoke(Object obj12) {
                                                if (z21 && zBooleanValue3 && cVar4.B() == 2 && (!z20 || !ccVar2.BD())) {
                                                    if (zBooleanValue2) {
                                                        d0Var2.D();
                                                    } else {
                                                        k51.l.C6(b2Var3);
                                                    }
                                                }
                                                return new ln();
                                            }
                                        };
                                        bfVar3.CQ(objBV19);
                                    }
                                    h9.j.H(boolValueOf3, obj10, (p69.g) objBV19, bfVar3);
                                    if (zBooleanValue2) {
                                        bfVar3.CD(43120241);
                                        wVarX = k51.l.X(wVarR, d0Var2, h10.l.D(bfVar3), null, bfVar3, 6, 4);
                                        bfVar3.Z(false);
                                    } else {
                                        bfVar3.CD(43122270);
                                        bfVar3.Z(false);
                                        wVarX = wVarR;
                                    }
                                    d2.dr drVar2 = drVar;
                                    if (!zBooleanValue2 || z20) {
                                        bfVar3.CD(1337141168);
                                        d2.dq dqVarP = drVar2.P("composer surface", bfVar3, 6);
                                        d2.cc ccVar3 = d2.cc.C;
                                        if (z20) {
                                            bfVar3.CD(43147759);
                                            Object objBV20 = bfVar3.BV();
                                            if (objBV20 == bsVar3) {
                                                objBV20 = new d3.bc_((byte) 1);
                                                bfVar3.CQ(objBV20);
                                            }
                                            cdVarK = d2.c5.K(d3.h.B7(350, 0, (d3.b8) objBV20, 2), 0.0f, 2);
                                            bfVar3.Z(false);
                                        } else {
                                            bfVar3.CD(43151194);
                                            bfVar3.Z(false);
                                            cdVarK = d2.cd.C;
                                        }
                                        Object objBV21 = bfVar3.BV();
                                        if (objBV21 == bsVar3) {
                                            objBV21 = new d2.df((byte) 1);
                                            bfVar3.CQ(objBV21);
                                        }
                                        d2.bn bnVar = (d2.bn) objBV21;
                                        if (zBooleanValue2) {
                                            d2.cs csVar = d2.dn.B;
                                            m1.z zVar = m1.b0.CJ;
                                            j6.m mVar5 = j6.c.CG;
                                            csVar.getClass();
                                            d0.bt btVar = d2.f3.D;
                                            Object objJ = btVar.J(zVar);
                                            if (objJ == null) {
                                                objJ = new d0.bt();
                                                btVar.Q(zVar, objJ);
                                            }
                                            d0.bt btVar2 = (d0.bt) objJ;
                                            Object objJ2 = btVar2.J(mVar5);
                                            if (objJ2 == null) {
                                                objJ2 = new d2.d0(mVar5);
                                                btVar2.Q(mVar5, objJ2);
                                            }
                                            dnVar = (d2.d0) objJ2;
                                        } else {
                                            d2.dn.B.getClass();
                                            dnVar = d2.cs.C;
                                        }
                                        wVarC = d2.dr.C(drVar2, wVarR, dqVarP, vVar, ccVar3, cdVarK, bnVar, dnVar, z18 ? 1.0f : 0.0f, rkVar2, 192);
                                        bfVar3.Z(false);
                                    } else {
                                        bfVar3.CD(1337045564);
                                        bfVar3.Z(false);
                                        wVarC = wVarR;
                                    }
                                    p69.g gVar2 = (p69.g) bfVar3.Q(lp.B);
                                    if (gVar2 == null || z18) {
                                        gVar2 = null;
                                    }
                                    boolean zL12 = bfVar3.L(gVar2);
                                    Object objBV22 = bfVar3.BV();
                                    if (zL12 || objBV22 == bsVar3) {
                                        objBV22 = new d3.cr(gVar2, (byte) 15);
                                        bfVar3.CQ(objBV22);
                                    }
                                    h9.j.J(gVar2, (p69.g) objBV22, bfVar3);
                                    float f59 = lv.G;
                                    j6.w wVarB9 = e4.q.B9(wVarR, f59, f59, f59, lv.H);
                                    if (zBooleanValue2) {
                                        bfVar3.CD(43191796);
                                        wVarJ = k47.b9.J(wVarR, z20, bfVar3, 0);
                                        bfVar3.Z(false);
                                    } else {
                                        bfVar3.CD(43193918);
                                        bfVar3.Z(false);
                                        wVarJ = wVarR;
                                    }
                                    j6.w wVarTS = wVarB9.TS(wVarJ);
                                    if (gVar2 != null) {
                                        wVarR = m1.x.R(wVarR, gVar2);
                                    }
                                    j6.w wVarTS2 = e4.dn.B4(wVarTS.TS(wVarR).TS(wVarC).TS(wVarB2), 0.0f, d98.fq.B((Number) bfVar3.Q(j93.d2.B), 768.0f, 0.0f), 1).TS(wVarX);
                                    Object objBV23 = bfVar3.BV();
                                    if (objBV23 == bsVar3) {
                                        objBV23 = new lq(drVar2, vVar);
                                        bfVar3.CQ(objBV23);
                                    }
                                    lq lqVar = (lq) objBV23;
                                    h9.b7 b7Var = lv.D;
                                    boolean z23 = false;
                                    if (z13 && z19 && (!z18 || ((Boolean) dqVar2.getValue()).booleanValue())) {
                                        z23 = true;
                                    }
                                    h9.cs csVarB = b7Var.B(Boolean.valueOf(z23));
                                    h9.cs csVarB2 = lp.G.B(lqVar);
                                    h9.cs csVarB3 = lp.F.B(Boolean.valueOf(z21));
                                    h9.b7 b7Var2 = k51.g4.B;
                                    if (!zBooleanValue2) {
                                        d0Var2 = null;
                                    }
                                    h9.j.D(new h9.cs[]{csVarB, csVarB2, csVarB3, b7Var2.B(d0Var2)}, i9.k.G(-1749715722, new d50.cw(zBooleanValue2, l4Var4, dVar2, wVarTS2), bfVar3), bfVar3, 48);
                                } else {
                                    bfVar3.C4();
                                }
                                return p51.b2.B;
                            }
                        }, bfVar2));
                        bfVar2.Z(true);
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 6);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b6(l4Var, b2Var, z, wVar, cfVar, c6Var, z8, dVar, i);
        }
    }
}
