package d71;

/* JADX INFO: loaded from: classes3.dex */
public abstract class jb {
    public static final g16.b0 B;

    static {
        g16.b0.B.getClass();
        B = g16.z.B("artifact_pages_network");
    }

    public static final void B(d69.g1 g1Var, int i, int i24, k84.hn hnVar, p69.b bVar, p69.g gVar, h9.m mVar, int i39) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1136715290);
        int iGM = g51.d.GM(bfVar, gVar, i39, g51.d.GJ(bfVar, bVar, i39, g51.d.HF(bfVar, hnVar, i39, g51.d.B8(bfVar, i24, i39, g51.d.S(bfVar, i, i39, g51.d.F(bfVar, g1Var, i39, i39))))));
        if (g51.d.J5(bfVar, iGM)) {
            h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iGM, 36), new d38.bl((Object) g1Var, i, (byte) 5)), bfVar);
            if (g1Var.B0()) {
                bfVar.CD(-1931479997);
                d69.fs fsVarR = g1Var.R();
                Integer numValueOf = Integer.valueOf(i24);
                Boolean bool = (Boolean) g1Var.MB.getValue();
                bool.getClass();
                h47.d.X(new Object[]{fsVarR, numValueOf, bool, Boolean.valueOf(g1Var.X())}, null, (p69.g) g51.r.C(bfVar, g51.r.D(iGM, 260) | g51.r.D(iGM, 147456), new d55.lh((Object) g1Var, i24, (Object) gVar, (Object) bVar, (byte) 2)), bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1930952408);
                bfVar.Z(false);
            }
            int i100 = k84.hn.F;
            D(g1Var, hnVar, i24, bVar, bfVar, ((iGM >> 3) & 7168) | (iGM & 14) | 64 | ((iGM >> 6) & 112) | (iGM & 896));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j4(g1Var, i, i24, hnVar, bVar, gVar, i39);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2  */
    public static final void C(d69.g1 g1Var, d69.f0 f0Var, d68.jq jqVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1569842589);
        int iHB = g51.d.HB(bfVar, jqVar, i, g51.d.V(bfVar, f0Var, i, g51.d.F(bfVar, g1Var, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            if (k67.bc_.P(bfVar)) {
                bfVar.CD(718452923);
                bfVar.Z(false);
                z = true;
            } else {
                bfVar.CD(-1085202059);
                if (((Boolean) jqVar.L.getValue()).booleanValue()) {
                    bfVar.CD(-1085201222);
                    z = !k67.bc_.Q(bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(718501723);
                    bfVar.Z(false);
                    z = false;
                }
                bfVar.Z(false);
            }
            boolean zB4 = f0Var.B4();
            d69.b bVarF = f0Var.F();
            if (bVarF != null) {
                z8 = bVarF.KD ? false : true;
            }
            d69.f6 f6VarB3 = f0Var.B3();
            d69.f3 f3Var = f6VarB3 instanceof d69.f3 ? (d69.f3) f6VarB3 : null;
            String str = f3Var != null ? f3Var.B : null;
            boolean zD = g51.r.D(iHB, 4);
            int i24 = iHB & 896;
            if (i24 != 256) {
                z10 = false;
                if ((iHB & 512) != 0 && bfVar.N(jqVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.M(z) | bfVar.M(zB4) | z10 | zD | bfVar.M(z8) | bfVar.L(str), new j7(g1Var, jqVar, zB4, z8, str, z)), bfVar);
            Boolean boolValueOf = Boolean.valueOf(f0Var.W());
            if (i24 != 256) {
                z11 = false;
                if ((iHB & 512) != 0 && bfVar.N(jqVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            p69.j jVar = (p69.j) g51.r.C(bfVar, g51.r.D(iHB, 4) | z11, new d37.hg(jqVar, g1Var, (byte) 12));
            int i39 = d68.jq.T;
            h9.j.N(g1Var, jqVar, boolValueOf, jVar, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((Object) g1Var, (Object) f0Var, (Object) jqVar, i, (byte) 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    public static final void D(final d69.g1 g1Var, final k84.hn hnVar, final int i, final p69.b bVar, h9.m mVar, final int i24) {
        p69.j jVar;
        h9.ct ctVarB5;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1541505245);
        int iGF = g51.d.GF(bfVar, bVar, i24, g51.d.B8(bfVar, i, i24, g51.d.H7(bfVar, hnVar, i24, g51.d.F(bfVar, g1Var, i24, i24))));
        if (g51.d.JC(bfVar, iGF)) {
            if (g1Var.R() == d69.fs.CL && hnVar.G()) {
                Integer numValueOf = Integer.valueOf(i);
                boolean zD = g51.r.D(iGF, 260);
                if ((iGF & 112) != 32) {
                    z = false;
                    if ((iGF & 64) != 0 && bfVar.N(hnVar)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                h47.d.W(numValueOf, null, (p69.g) g51.r.C(bfVar, z | zD | g51.r.D(iGF, 2048), new d55.lh((Object) g1Var, i, (Object) hnVar, (Object) bVar, (byte) 3)), bfVar, (iGF >> 6) & 14, 2);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d71.j5
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i24;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                jb.D(g1Var, hnVar, i, bVar, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                jb.D(g1Var, hnVar, i, bVar, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d71.j5
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i24;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            jb.D(g1Var, hnVar, i, bVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            jb.D(g1Var, hnVar, i, bVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void F(p69.b bVar, d69.g1 g1Var, d69.f0 f0Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(770261478);
        int iBB = g51.d.BB(bfVar, f0Var, i, g51.d.V(bfVar, g1Var, i, g51.d.G5(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            h9.j.P(f0Var, g1Var, (p69.j) g51.r.C(bfVar, g51.r.D(iBB, 32) | g51.r.D(iBB, 260), new d67.v(bVar, f0Var, g1Var, (byte) 12)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((Object) bVar, (Object) g1Var, (Object) f0Var, i, (byte) 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    public static final void G(final d69.g1 g1Var, final p69.b bVar, final j83.h0 h0Var, h9.m mVar, final int i) {
        boolean z;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-212744195);
        int iHB = g51.d.HB(bfVar, h0Var, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, g1Var, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            boolean zD = g51.r.D(iHB, 4);
            int i24 = iHB & 896;
            if (i24 != 256) {
                z = false;
                if ((iHB & 512) != 0 && bfVar.L(h0Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z10 = z | zD;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (z10 || objBV == bsVar) {
                g1Var.LS = h0Var != null ? h0Var : null;
                bfVar.CQ(p51.b2.B);
            }
            if (i24 != 256) {
                z8 = false;
                if ((iHB & 512) != 0 && bfVar.L(h0Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean zD2 = g51.r.D(iHB, 32) | z8;
            Object objBV2 = bfVar.BV();
            if (zD2 || objBV2 == bsVar) {
                objBV2 = bVar;
                if (h0Var != null) {
                    objBV2 = new j2(h0Var, bVar);
                }
                bfVar.CQ(objBV2);
            }
            p69.b bVar2 = (p69.b) objBV2;
            if (bVar2 == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: d71.j6
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            j83.h0 h0Var2 = h0Var;
                            p69.b bVar3 = bVar;
                            d69.g1 g1Var2 = g1Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    jb.G(g1Var2, bVar3, h0Var2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                default:
                                    jb.G(g1Var2, bVar3, h0Var2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            boolean zL = bfVar.L(bVar2);
            boolean z11 = true;
            if (i24 != 256 && ((iHB & 512) == 0 || !bfVar.N(h0Var))) {
                z11 = false;
            }
            h9.j.P(g1Var, bVar2, (p69.j) g51.r.C(bfVar, g51.r.D(iHB, 4) | z11 | zL, new d67.v(bVar2, h0Var, g1Var, (byte) 13)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: d71.j6
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    j83.h0 h0Var2 = h0Var;
                    p69.b bVar3 = bVar;
                    d69.g1 g1Var2 = g1Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            jb.G(g1Var2, bVar3, h0Var2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            jb.G(g1Var2, bVar3, h0Var2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final boolean H(d69.c7 c7Var, d69.bp bpVar) {
        return bpVar.C() || (c7Var.B() instanceof d69.c3);
    }
}
