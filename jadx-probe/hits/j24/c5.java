package j24;

import d54.xd;
import d72.jn;
import d72.k1;
import e4.dn;
import f44.fs;
import f44.q2;
import g86.ds;
import g90.gt;
import h0.jh;
import h0.kt;
import h48.db;
import i97.hz;
import i97.kf;
import i97.p6;
import i97.p7;
import i97.p8;
import i97.p9;
import i97.pb;
import i97.pd;
import i97.pf;
import i97.ph;
import i97.pv;
import i97.w7;
import i97.xr;
import i97.xs;
import i98.f0;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c5 {
    public static final long B;
    public static final /* synthetic */ int C = 0;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(1, p80.m.SECONDS);
    }

    public static final void B(p69.b bVar, String str, boolean z, String str2, p69.b bVar2, h9.m mVar, int i, int i24) {
        String strC9;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-363137383);
        int iGJ = g51.d.GJ(bfVar, bVar2, i, g51.d.C5(bfVar, str2, i, i24, g51.d.BP(bfVar, z, i, i24, g51.d.B5(bfVar, str, i, i24, g51.d.G5(bfVar, bVar, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            if ((i24 & 2) != 0) {
                str = null;
            }
            if ((i24 & 4) != 0) {
                z = false;
            }
            if ((i24 & 8) != 0) {
                str2 = null;
            }
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14187a, bfVar);
            if (str2 == null) {
                bfVar.CD(-1082657750);
                int i39 = R.string._0_resource_name_obfuscated_res_0x7f141879;
                if (z) {
                    i39 = R.string._0_resource_name_obfuscated_res_0x7f1418be;
                }
                strC9 = p52.b2.C9(p52.t.C0(new String[]{str, g35.f.S(i39, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141878, bfVar)}), " ", null, null, null, 62);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1082663361);
                bfVar.Z(false);
                strC9 = str2;
            }
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1418b0, bfVar);
            g86.bn bnVar = g86.bn.CH;
            j6.w wVarB9 = g90.d2.B9(j6.s.CF, true, (p69.g) g51.r.C(bfVar, false, new bj(c6Var, (byte) 2)));
            i9.d dVar = i90.l.C;
            if (dVar == null) {
                dVar = new i9.d(-1515481746, new j16.c6((byte) 11), false);
                i90.l.C = dVar;
            }
            if (!((Boolean) c6Var.getValue()).booleanValue()) {
                dVar = null;
            }
            g90.d2.R(strS, strC9, strS2, bnVar, bVar2, bVar, null, null, null, false, false, null, null, dVar, true, strS, wVarB9, false, null, false, false, bfVar, (57344 & iGJ) | 3072 | ((iGJ << 15) & 458752), 196608, 0, 3956672);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e29.c1(bVar, str, z, str2, bVar2, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x0148  */
    /* JADX WARN: Code duplicated, block: B:84:0x0164  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ce  */
    public static final void C(final ph phVar, final String str, final String str2, final p80.n nVar, final boolean z, final boolean z8, final boolean z10, final kf kfVar, final boolean z11, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, h9.m mVar, final int i, final int i24, final int i39) {
        int i100;
        boolean z12;
        boolean z13;
        boolean z14;
        String str3;
        p77.b bVar4;
        boolean z15;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1891331254);
        int iH3 = g51.d.H3(bfVar, bVar, i, i39, g51.d.FN(bfVar, z11, i, i39, g51.d.HW(bfVar, kfVar, i, i39, g51.d.DN(bfVar, z10, i, i39, g51.d.CV(bfVar, z8, i, g51.d.CC(bfVar, z, i, g51.d.GF(bfVar, nVar, i, g51.d.BB(bfVar, str2, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, phVar, i, i))))))))));
        int i101 = i39 & 1024;
        if (i101 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 = i24 | (bfVar.N(bVar2) ? 4 : 2);
            }
        }
        if ((i24 & 48) == 0) {
            i100 |= bfVar.N(bVar3) ? 32 : 16;
        }
        if ((306783379 & iH3) == 306783378) {
            z12 = (i100 & 19) != 18;
        }
        if (bfVar.C1(z12, iH3 & 1)) {
            if ((i39 & 64) != 0) {
                z10 = false;
            }
            if ((i39 & 256) != 0) {
                z11 = false;
            }
            byte b = 4;
            if ((i39 & 512) != 0) {
                bVar = (p69.b) g51.r.C(bfVar, false, new bb(b));
            }
            if (i101 != 0) {
                bVar2 = (p69.b) g51.r.C(bfVar, false, new bb((byte) 5));
            }
            boolean zD = g51.r.D(iH3, 4);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                objBV = h9.j.BH(null);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            kf kfVar2 = (kf) c6Var.getValue();
            if (kfVar2 != null) {
                bfVar.CD(-1026123427);
                F(kfVar2, (p69.g) g51.r.C(bfVar, bfVar.L(c6Var) | g51.r.D(i100, 36), new i79.b4(bVar3, bVar2, c6Var, (byte) 28)), bfVar, 0);
                bfVar.Z(false);
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b44 = 0;
                    ctVarB5.F = new p69.j() { // from class: j24.bx
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i102 = i24;
                            int i103 = i;
                            switch (b56) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i103 | 1);
                                    int iC3 = h9.j.C2(i102);
                                    c5.C(phVar, str, str2, nVar, z, z8, z10, kfVar, z11, bVar, bVar2, bVar3, (h9.m) obj, iC2, iC3, i39);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i103 | 1);
                                    int iC5 = h9.j.C2(i102);
                                    c5.C(phVar, str, str2, nVar, z, z8, z10, kfVar, z11, bVar, bVar2, bVar3, (h9.m) obj, iC4, iC5, i39);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC6 = h9.j.C2(i103 | 1);
                                    int iC7 = h9.j.C2(i102);
                                    c5.C(phVar, str, str2, nVar, z, z8, z10, kfVar, z11, bVar, bVar2, bVar3, (h9.m) obj, iC6, iC7, i39);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            bfVar.CD(-1026123428);
            bfVar.Z(false);
            if (z10) {
                z13 = p70.q.H(phVar.H(), pb.CH);
            }
            if (!phVar.J() && !z13) {
                h9.ct ctVarB6 = bfVar.B5();
                if (ctVarB6 != null) {
                    final byte b56 = 1;
                    ctVarB6.F = new p69.j() { // from class: j24.bx
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b510 = b56;
                            p51.b2 b2Var = p51.b2.B;
                            int i102 = i24;
                            int i103 = i;
                            switch (b510) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i103 | 1);
                                    int iC3 = h9.j.C2(i102);
                                    c5.C(phVar, str, str2, nVar, z, z8, z10, kfVar, z11, bVar, bVar2, bVar3, (h9.m) obj, iC2, iC3, i39);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i103 | 1);
                                    int iC5 = h9.j.C2(i102);
                                    c5.C(phVar, str, str2, nVar, z, z8, z10, kfVar, z11, bVar, bVar2, bVar3, (h9.m) obj, iC4, iC5, i39);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC6 = h9.j.C2(i103 | 1);
                                    int iC7 = h9.j.C2(i102);
                                    c5.C(phVar, str, str2, nVar, z, z8, z10, kfVar, z11, bVar, bVar2, bVar3, (h9.m) obj, iC6, iC7, i39);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            pf pfVarH = phVar.H();
            p6 p6Var = pfVarH instanceof p6 ? (p6) pfVarH : null;
            pf pfVarH2 = phVar.H();
            if (pfVarH2 == null) {
                z14 = false;
            } else if (pfVarH2 instanceof p6) {
                z14 = ((p6) pfVarH2).JZ;
            } else if (pfVarH2 instanceof p8) {
                z14 = ((p8) pfVarH2).B;
            } else if (pfVarH2 instanceof p9) {
                z14 = ((p9) pfVarH2).B;
            } else if (pfVarH2 instanceof pd) {
                z14 = ((pd) pfVarH2).JZ;
            } else {
                z14 = false;
            }
            if (kfVar != null) {
                String str4 = kfVar.C;
                str3 = str4;
                if (str4 == null || z14 || phVar.D()) {
                    str3 = null;
                } else {
                    if (M(p6Var != null ? p6Var.JX : null)) {
                        str3 = null;
                    }
                }
            } else {
                str3 = null;
            }
            pv pvVar = p6Var != null ? p6Var.JX : null;
            boolean zD2 = phVar.D();
            int i102 = 0;
            Class cls = null;
            int i103 = 0;
            if (phVar.D()) {
                bfVar.CD(-1025395175);
                bVar4 = (p70.m) g51.r.C(bfVar, g51.r.D(iH3, 4), new j01.b1(i102, phVar, cls, "", "e3cbbb8f5e64", i103, (byte) 18));
                bfVar.Z(false);
            } else {
                bfVar.CD(-1025370468);
                bVar4 = (p70.m) g51.r.C(bfVar, g51.r.D(iH3, 4), new j01.b1(i102, phVar, cls, "", "087e135db7ec", i103, (byte) 19));
                bfVar.Z(false);
            }
            boolean zBooleanValue = ((Boolean) phVar.T.getValue()).booleanValue();
            if (z11) {
                z15 = z14 ? false : true;
            }
            p69.b bVar5 = (p69.b) bVar4;
            boolean zD3 = g51.r.D(iH3, 536870912) | bfVar.L(c6Var);
            boolean z16 = true;
            if ((29360128 & iH3) != 8388608 && ((16777216 & iH3) == 0 || !bfVar.N(kfVar))) {
                z16 = false;
            }
            boolean z17 = z13;
            H(pvVar, zD2, bVar5, str, str2, nVar, p6Var, z14, zBooleanValue, z, z13, z8, 0L, str3, (p69.b) g51.r.C(bfVar, z16 | zD3 | g51.r.D(iH3, 4), new bp((Object) bVar, (Object) kfVar, (Object) phVar, (Object) c6Var, (byte) 1)), z15, false, (p69.b) g51.r.C(bfVar, g51.r.D(iH3, 4) | bfVar.M(z17) | g51.r.D(i100, 32), new i98.c7((Object) phVar, z17, (Object) bVar3, (byte) 3)), bfVar, ((iH3 << 6) & 523264) | ((iH3 << 15) & 1879048192), (iH3 >> 12) & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB7 = bfVar.B5();
        if (ctVarB7 != null) {
            final byte b78 = 2;
            ctVarB7.F = new p69.j() { // from class: j24.bx
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i104 = i24;
                    int i105 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i105 | 1);
                            int iC3 = h9.j.C2(i104);
                            c5.C(phVar, str, str2, nVar, z, z8, z10, kfVar, z11, bVar, bVar2, bVar3, (h9.m) obj, iC2, iC3, i39);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i105 | 1);
                            int iC5 = h9.j.C2(i104);
                            c5.C(phVar, str, str2, nVar, z, z8, z10, kfVar, z11, bVar, bVar2, bVar3, (h9.m) obj, iC4, iC5, i39);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC6 = h9.j.C2(i105 | 1);
                            int iC7 = h9.j.C2(i104);
                            c5.C(phVar, str, str2, nVar, z, z8, z10, kfVar, z11, bVar, bVar2, bVar3, (h9.m) obj, iC6, iC7, i39);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0080  */
    public static final void D(ph phVar, boolean z, String str, boolean z8, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-804544843);
        int iGM = g51.d.GM(bfVar, bVar2, i, g51.d.GJ(bfVar, bVar, i, g51.d.C6(bfVar, z8, i, 0, g51.d.BB(bfVar, str, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, phVar, i, i))))));
        if (g51.d.J5(bfVar, iGM)) {
            k56.q.F(null, bfVar, 0, 1);
            bfVar.CD(-73470671);
            k56.q.G(bfVar, 0);
            bfVar.Z(false);
            g16.b2 b2VarB = g17.b.B(bfVar);
            boolean zD = g51.r.D(iGM, 4);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                xr xrVar = (xr) b2VarB.J(xr.class, null);
                if (xrVar != null) {
                    objBV = xrVar.R;
                    xrVar.R = null;
                    if (objBV == null || p80.j.J(p80.p.B.B().F(xrVar.S), xs.B) >= 0) {
                        objBV = null;
                    }
                } else {
                    objBV = null;
                }
                bfVar.CQ(objBV);
            }
            kf kfVar = (kf) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var = (h9.c6) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV3);
            }
            h9.c6 c6Var2 = (h9.c6) objBV3;
            h9.j.J(phVar, (p69.g) g51.r.C(bfVar, g51.r.D(iGM, 36), new q2((Object) phVar, z, (Object) c6Var2, (byte) 28)), bfVar);
            h9.j.L(bfVar, phVar, (p69.j) g51.r.C(bfVar, g51.r.D(iGM, 131076), new w7((Object) bVar2, (Object) phVar, (Object) c6Var, (Object) c6Var2, (byte) 14)));
            C(phVar, bh.Q(bfVar), str, null, z, z8, true, kfVar, false, (p69.b) g51.r.C(bfVar, false, new b7(c6Var, (byte) 13)), null, (p69.b) g51.r.C(bfVar, g51.r.D(iGM, 16384), new f31.cc(bVar, c6Var, (byte) 24)), bfVar, (iGM & 896) | (iGM & 14) | 806882304 | ((iGM << 9) & 57344) | ((iGM << 6) & 458752), 0, 1280);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.cl(phVar, z, str, z8, bVar, bVar2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006c  */
    public static final void F(final kf kfVar, final p69.g gVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(615478487);
        int iG7 = g51.d.G7(bfVar, gVar, i, g51.d.H4(bfVar, kfVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            g16.b2 b2VarB = g17.b.B(bfVar);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142166, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142165, bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            final byte b = 0;
            if (((Boolean) c6Var.getValue()).booleanValue()) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: j24.bz
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            p69.g gVar2 = gVar;
                            kf kfVar2 = kfVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    c5.F(kfVar2, gVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    c5.F(kfVar2, gVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                String str = kfVar.C;
                boolean zN = bfVar.N(b2VarB);
                if ((iG7 & 14) != 4) {
                    z = false;
                    if ((iG7 & 8) != 0 && bfVar.N(kfVar)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                d3.Z(str, (p69.b) g51.r.C(bfVar, bfVar.L(strS) | z | zN | bfVar.L(strS2) | g51.r.D(iG7, 32), new db(b2VarB, kfVar, c6Var, strS, strS2, gVar)), (p69.b) g51.r.C(bfVar, g51.r.D(iG7, 32), new j20.b5(gVar, (byte) 14)), bfVar, 0);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: j24.bz
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    p69.g gVar2 = gVar;
                    kf kfVar2 = kfVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            c5.F(kfVar2, gVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            c5.F(kfVar2, gVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void G(int i, h9.m mVar, String str, p69.b bVar, p69.b bVar2, boolean z, boolean z8) {
        n4.bs bsVarB;
        long jBQ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2141385737);
        int iGJ = g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, bVar, i, g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f142172, new Object[]{str}, bfVar);
            if (z8) {
                bfVar.CD(-582349850);
                j93.b3 b3Var = j93.b4.B;
                bsVarB = n4.bs.B(j93.b4.D(bfVar).W.B.N, 0L, 0L, null, null, null, null, 0L, null, o5.n.D, 0, 0, 0L, null, null, null, 0, 0, 16773119);
            } else {
                bfVar.CD(-582347329);
                j93.b3 b3Var2 = j93.b4.B;
                bsVarB = j93.b4.D(bfVar).W.B.P;
            }
            bfVar.Z(false);
            if (z || z8) {
                bfVar.CD(-582345052);
                jBQ = j93.b4.B(bfVar).B.BQ();
            } else {
                bfVar.CD(-582343839);
                jBQ = j93.b4.B(bfVar).B.BW();
            }
            bfVar.Z(false);
            kt.C(strT, dn.B6(dn.M(k56.cr.N(g90.d2.B9(dn.H(j6.s.CF, 1.0f), true, (p69.g) g51.r.C(bfVar, g51.r.D(iGJ, 2048), new j01.bg(bVar, (byte) 3))), !z, null, new n1.r(0), null, bVar2, 10), 48.0f, 0.0f, 2), null, 3), jBQ, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVarB, bfVar, 0, 0, 131064);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f0(str, z, z8, bVar, bVar2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:61:0x015c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169  */
    /* JADX WARN: Code duplicated, block: B:69:0x0171  */
    /* JADX WARN: Code duplicated, block: B:70:0x017b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0197 A[PHI: r0 r1
      0x0197: PHI (r0v35 int) = (r0v32 int), (r0v39 int) binds: [B:81:0x01d5, B:72:0x0195] A[DONT_GENERATE, DONT_INLINE]
      0x0197: PHI (r1v10 int) = (r1v9 int), (r1v12 int) binds: [B:81:0x01d5, B:72:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x019c  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01eb  */
    public static final void H(final pv pvVar, final boolean z, final p69.b bVar, final String str, final String str2, final p80.n nVar, final p6 p6Var, final boolean z8, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final long j, final String str3, final p69.b bVar2, final boolean z14, final boolean z15, final p69.b bVar3, h9.m mVar, final int i, final int i24) {
        boolean z16;
        int i39;
        final fs fsVarN;
        final boolean z17;
        String strT;
        int i100;
        int i101;
        final boolean z18;
        String strS;
        String strC9;
        Integer num;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1019713728);
        int iG4 = g51.d.G4(bfVar, z11, i, 69632, g51.d.FN(bfVar, z10, i, 69632, g51.d.F0(bfVar, z8, i, 69632, g51.d.HS(bfVar, p6Var, i, 69632, g51.d.GP(bfVar, nVar, i, 69632, g51.d.CN(bfVar, str2, i, 69632, g51.d.C5(bfVar, str, i, 69632, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, pvVar, i, i))))))))));
        int i102 = i24;
        if ((i24 & 6) == 0) {
            i102 = (bfVar.M(z12) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i102 |= bfVar.M(z13) ? 32 : 16;
        }
        int i103 = i102 | 384;
        if ((i24 & 3072) == 0) {
            i103 |= bfVar.L(str3) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i103 |= bfVar.N(bVar2) ? 16384 : 8192;
        }
        if ((196608 & i24) == 0) {
            i103 |= bfVar.M(z14) ? 131072 : 65536;
        }
        if ((1572864 & i24) == 0) {
            i103 |= 524288;
        }
        int iGT = g51.d.GT(bfVar, bVar3, i24, i103);
        if ((306783379 & iG4) == 306783378) {
            z16 = (4793491 & iGT) != 4793490;
        }
        if (bfVar.C1(z16, iG4 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                z15 = Q(bfVar);
                i39 = (-3670017) & iGT;
                j = B;
            } else {
                bfVar.C4();
                i39 = iGT & (-3670017);
            }
            bfVar.B0();
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            final h9.c6 c6Var = (h9.c6) objBV;
            final p51.k kVar = new p51.k(Boolean.valueOf(z), Boolean.valueOf(z12));
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(null);
                bfVar.CQ(objBV2);
            }
            final h9.c6 c6Var2 = (h9.c6) objBV2;
            if (z11) {
                bfVar.CD(-692318030);
                fsVarN = N(pvVar, str, str2, nVar, p6Var, z10, z14, z13, z15, bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(13093181);
                bfVar.Z(false);
                fsVarN = null;
            }
            if (z13) {
                z17 = z11;
            }
            if (fsVarN != null) {
                String str4 = fsVarN.C;
                strT = str4;
                if (str4 == null) {
                    strT = null;
                    if (z17) {
                        bfVar.CD(-692311044);
                        if (str == null) {
                            bfVar.CD(125440399);
                            bfVar.Z(false);
                        } else {
                            bfVar.CD(125440400);
                            strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1418ce, new Object[]{str}, bfVar);
                            bfVar.Z(false);
                        }
                        i100 = 1666616803;
                        i101 = R.string._0_resource_name_obfuscated_res_0x7f1418cd;
                        if (strT == null) {
                            strT = d37.b5.Q(bfVar, i100, i101, bfVar, false);
                        } else {
                            bfVar.CD(1666614075);
                            bfVar.Z(false);
                        }
                    } else {
                        bfVar.CD(-692309960);
                        if (str == null) {
                            bfVar.CD(1739522704);
                            bfVar.Z(false);
                        } else {
                            bfVar.CD(1739522705);
                            strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1418b1, new Object[]{str}, bfVar);
                            bfVar.Z(false);
                        }
                        i100 = 1580136404;
                        i101 = R.string._0_resource_name_obfuscated_res_0x7f14216a;
                        if (strT != null) {
                            bfVar.CD(1580133924);
                            bfVar.Z(false);
                        } else {
                            strT = d37.b5.Q(bfVar, i100, i101, bfVar, false);
                        }
                    }
                    bfVar.Z(false);
                }
            } else {
                strT = null;
                if (z17) {
                    bfVar.CD(-692311044);
                    if (str == null) {
                        bfVar.CD(125440399);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(125440400);
                        strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1418ce, new Object[]{str}, bfVar);
                        bfVar.Z(false);
                    }
                    i100 = 1666616803;
                    i101 = R.string._0_resource_name_obfuscated_res_0x7f1418cd;
                    if (strT == null) {
                        strT = d37.b5.Q(bfVar, i100, i101, bfVar, false);
                    } else {
                        bfVar.CD(1666614075);
                        bfVar.Z(false);
                    }
                } else {
                    bfVar.CD(-692309960);
                    if (str == null) {
                        bfVar.CD(1739522704);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1739522705);
                        strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1418b1, new Object[]{str}, bfVar);
                        bfVar.Z(false);
                    }
                    i100 = 1580136404;
                    i101 = R.string._0_resource_name_obfuscated_res_0x7f14216a;
                    if (strT != null) {
                        bfVar.CD(1580133924);
                        bfVar.Z(false);
                    } else {
                        strT = d37.b5.Q(bfVar, i100, i101, bfVar, false);
                    }
                }
                bfVar.Z(false);
            }
            if (fsVarN != null) {
                z18 = M(pvVar);
            }
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1418c9, bfVar);
            if (!z17) {
                strS2 = null;
            }
            if (z) {
                bfVar.CD(-692301068);
                int i104 = R.string._0_resource_name_obfuscated_res_0x7f1418af;
                if (z11) {
                    i104 = R.string._0_resource_name_obfuscated_res_0x7f14187a;
                }
                strS = g35.f.S(i104, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-692297272);
                bfVar.Z(false);
                strS = strT;
            }
            if (z) {
                bfVar.CD(-692287184);
                int i105 = R.string._0_resource_name_obfuscated_res_0x7f141879;
                if (z17) {
                    i105 = R.string._0_resource_name_obfuscated_res_0x7f1418be;
                }
                String strS3 = g35.f.S(i105, bfVar);
                if (!z11) {
                    strS3 = null;
                }
                String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1418ad, bfVar);
                if (z8 || z18) {
                    strS4 = null;
                }
                strC9 = p52.b2.C9(p52.t.C0(new String[]{strS3, strS4}), " ", null, null, null, 62);
                if (strC9.length() == 0) {
                    strC9 = null;
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-692274540);
                String strC10 = fsVarN != null ? fsVarN.D : null;
                if (strC10 == null) {
                    bfVar.CD(13995654);
                    if (p6Var == null) {
                        bfVar.CD(13995653);
                        bfVar.Z(false);
                        strC10 = null;
                    } else {
                        bfVar.CD(13995654);
                        strC10 = R(p6Var, str2, z10, z17, bfVar, ((iG4 >> 9) & 112) | ((iG4 >> 18) & 896), 0);
                        bfVar.Z(false);
                    }
                } else {
                    bfVar.CD(-692285963);
                }
                bfVar.Z(false);
                if (strC10 == null) {
                    bfVar.CD(-692275535);
                    String strS5 = S(pvVar, str2, z17, bfVar, 8);
                    int i106 = R.string._0_resource_name_obfuscated_res_0x7f1418a4;
                    if (z17) {
                        i106 = R.string._0_resource_name_obfuscated_res_0x7f1418bd;
                    }
                    String strS6 = g35.f.S(i106, bfVar);
                    if (pvVar != null && (num = pvVar.B) != null && num.intValue() == 0 && pvVar.D != null) {
                        strS6 = null;
                    }
                    strC10 = p52.b2.C9(p52.t.C0(new String[]{strS5, strS6}), " ", null, null, null, 62);
                } else {
                    bfVar.CD(-692285703);
                }
                bfVar.Z(false);
                strC9 = p52.b2.C9(p52.t.C0(new String[]{strC10, strS2}), "\n\n", null, null, null, 62);
                bfVar.Z(false);
            }
            i9.d dVarG = i9.k.G(1349943438, new k1((Object) str3, z12, z13, (Object) bVar2, (Object) c6Var, (byte) 18), bfVar);
            if (str3 == null && !((Boolean) c6Var.getValue()).booleanValue()) {
                dVarG = null;
            }
            i9.d dVarG2 = i9.k.G(-62835559, new e24.b((Object) kVar, j, (Object) c6Var2, (byte) 11), bfVar);
            if (z && z11) {
                strT = d37.b5.Q(bfVar, -692251759, R.string._0_resource_name_obfuscated_res_0x7f14187a, bfVar, false);
            } else {
                bfVar.CD(-692250040);
                bfVar.Z(false);
            }
            g90.d2.C(bVar3, strS, null, strC9, false, null, dVarG, 0, dVarG2, strT, false, null, null, i9.k.G(1443025159, new p69.j() { // from class: j24.c0
                /* JADX WARN: Code duplicated, block: B:23:0x0074  */
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    String strQ;
                    boolean z19;
                    h9.m mVar2 = (h9.m) obj;
                    if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                        gt.B(mVar2, 0);
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        p51.k kVar2 = kVar;
                        bfVar2.C8(-527252791, kVar2);
                        boolean z20 = z;
                        if (z20) {
                            bfVar2.CD(-527249985);
                            boolean z21 = z11;
                            int i107 = R.string._0_resource_name_obfuscated_res_0x7f1418ae;
                            if (z21) {
                                i107 = R.string._0_resource_name_obfuscated_res_0x7f1418b0;
                            }
                            strQ = g35.f.S(i107, bfVar2);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(835268265);
                            fs fsVar = fsVarN;
                            if (fsVar == null || (strQ = fsVar.F) == null) {
                                boolean z22 = z17;
                                int i108 = -527242494;
                                int i109 = R.string._0_resource_name_obfuscated_res_0x7f142169;
                                if (z22) {
                                    i108 = -527244295;
                                    i109 = R.string._0_resource_name_obfuscated_res_0x7f141882;
                                }
                                strQ = d37.b5.Q(bfVar2, i108, i109, bfVar2, false);
                            }
                            bfVar2.Z(false);
                        }
                        if (p70.q.H((p51.k) c6Var2.getValue(), kVar2)) {
                            z19 = z12;
                        }
                        ds.B(strQ, z19, null, false, null, (z20 || z18) ? g86.bn.CH : g86.bj.CH, null, null, null, g90.d2.B9(j6.s.CF, true, (p69.g) g51.r.C(bfVar2, false, new bj(c6Var, (byte) 3))), 0, null, null, false, bVar, bfVar2, 0, 0, 31708);
                        bfVar2.Z(false);
                        g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b5, bfVar2), null, false, null, g86.bp.CH, null, null, null, null, 0, null, null, null, bVar3, bfVar2, 24576, 0, 8174);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((i39 >> 21) & 14) | 100663296, 3072, 7348);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: j24.c1
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    c5.H(pvVar, z, bVar, str, str2, nVar, p6Var, z8, z10, z11, z12, z13, j, str3, bVar2, z14, z15, bVar3, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    public static final void J(ph phVar, String str, p80.n nVar, boolean z, boolean z8, h9.m mVar, int i, int i24) {
        boolean z10;
        fs fsVarN;
        b63.q qVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(999057718);
        int iCJ = g51.d.CJ(bfVar, z8, i, i24, g51.d.C6(bfVar, z, i, i24, g51.d.GD(bfVar, nVar, i, i24, g51.d.B5(bfVar, str, i, i24, g51.d.F(bfVar, phVar, i, i)))));
        if (g51.d.J8(bfVar, iCJ)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 2) != 0) {
                    str = null;
                }
                if ((i24 & 4) != 0) {
                    nVar = null;
                }
                if ((i24 & 8) != 0) {
                    z = false;
                }
                z8 = P(phVar, bfVar, iCJ & 14);
            } else {
                bfVar.C4();
            }
            int i39 = (-57345) & iCJ;
            bfVar.B0();
            if (z) {
                z10 = phVar.G();
            }
            boolean zQ = Q(bfVar);
            int i100 = R.string._0_resource_name_obfuscated_res_0x7f14189b;
            if (!zQ) {
                i100 = R.string._0_resource_name_obfuscated_res_0x7f141884;
                if (z8) {
                    i100 = R.string._0_resource_name_obfuscated_res_0x7f1418bf;
                }
            }
            int i101 = R.string._0_resource_name_obfuscated_res_0x7f1418b7;
            if (!z10) {
                i101 = R.string._0_resource_name_obfuscated_res_0x7f1418ab;
                if (z) {
                    i101 = i100;
                }
            }
            String strS = g35.f.S(i101, bfVar);
            pf pfVarH = phVar.H();
            p6 p6Var = pfVarH instanceof p6 ? (p6) pfVarH : null;
            if (z) {
                bfVar.CD(-1978181054);
                fsVarN = N(p6Var != null ? p6Var.JX : null, null, str, nVar, p6Var, false, false, z8, Q(bfVar), bfVar, 64);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1193929913);
                bfVar.Z(false);
                fsVarN = null;
            }
            if (z) {
                bfVar.CD(-1978174435);
                String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141885, bfVar);
                if (z10) {
                    strS2 = null;
                }
                if (z10) {
                    i100 = R.string._0_resource_name_obfuscated_res_0x7f1418b7;
                }
                String strS3 = g35.f.S(i100, bfVar);
                boolean zG = phVar.G();
                int i102 = R.string._0_resource_name_obfuscated_res_0x7f14188c;
                if (zG) {
                    i102 = R.string._0_resource_name_obfuscated_res_0x7f1418ba;
                }
                String strS4 = g35.f.S(i102, bfVar);
                String strS5 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1418bb, bfVar);
                boolean zG2 = phVar.G();
                int i103 = R.string._0_resource_name_obfuscated_res_0x7f14187b;
                if (zG2) {
                    i103 = R.string._0_resource_name_obfuscated_res_0x7f14187c;
                }
                String strS6 = g35.f.S(i103, bfVar);
                String strS7 = fsVarN != null ? fsVarN.F : null;
                if (strS7 == null) {
                    bfVar.CD(-1978157400);
                    strS7 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141882, bfVar);
                    if (!z8) {
                        strS7 = null;
                    }
                } else {
                    bfVar.CD(-1978159601);
                }
                bfVar.Z(false);
                boolean z11 = !M(p6Var != null ? p6Var.JX : null);
                String strS8 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1418cf, bfVar);
                if (!z8) {
                    strS8 = null;
                }
                qVar = new b63.q(strS2, strS3, strS4, strS5, strS6, strS7, z11, strS8);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1193175993);
                bfVar.Z(false);
                qVar = null;
            }
            i9.d dVar = i90.l.D;
            if (dVar == null) {
                dVar = new i9.d(-633625797, new h95.j((byte) 25), false);
                i90.l.D = dVar;
            }
            i94.cs.B3(phVar, dVar, strS, qVar, new e71.br(z, str, z10, fsVarN, z8), bfVar, (i39 & 14) | 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jn(phVar, str, nVar, z, z8, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006b  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    public static final void K(ph phVar, jh jhVar, boolean z, String str, String str2, p80.n nVar, boolean z8, boolean z10, boolean z11, p69.b bVar, p69.b bVar2, h9.m mVar, int i, int i24, int i39) {
        boolean z12;
        int i100;
        kf kfVar;
        Integer num;
        String strS;
        String strP;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1692102982);
        int iH3 = g51.d.H3(bfVar, bVar, i, i39, g51.d.FH(bfVar, z11, i, i39, g51.d.F5(bfVar, z10, i, i39, g51.d.DN(bfVar, z8, i, i39, g51.d.GP(bfVar, nVar, i, i39, g51.d.CN(bfVar, str2, i, i39, g51.d.C5(bfVar, str, i, i39, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, jhVar, i, g51.d.F(bfVar, phVar, i, i))))))))));
        int i101 = i24;
        if ((i24 & 6) == 0) {
            i101 = i24 | (bfVar.N(bVar2) ? 4 : 2);
        }
        if ((306783379 & iH3) == 306783378) {
            z12 = (i101 & 3) != 2;
        }
        if (bfVar.C1(z12, iH3 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i39 & 8) != 0) {
                    str = null;
                }
                if ((i39 & 16) != 0) {
                    str2 = null;
                }
                if ((i39 & 32) != 0) {
                    nVar = null;
                }
                if ((i39 & 64) != 0) {
                    z8 = false;
                }
                if ((i39 & 128) != 0) {
                    z10 = false;
                }
                z11 = P(phVar, bfVar, iH3 & 14);
                i100 = iH3 & (-234881025);
                if ((i39 & 512) != 0) {
                    bVar = (p69.b) g51.r.C(bfVar, false, new bb((byte) 3));
                }
            } else {
                bfVar.C4();
                i100 = iH3 & (-234881025);
            }
            bfVar.B0();
            g16.b2 b2VarB = g17.b.B(bfVar);
            byte b = 4;
            boolean zD = g51.r.D(i100, 4);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                xr xrVar = (xr) b2VarB.J(xr.class, null);
                if (xrVar != null) {
                    kfVar = xrVar.R;
                    xrVar.R = null;
                    if (kfVar == null || p80.j.J(p80.p.B.B().F(xrVar.S), xs.B) >= 0) {
                        kfVar = null;
                    }
                } else {
                    kfVar = null;
                }
                if (!z) {
                    kfVar = null;
                }
                objBV = h9.j.BH(kfVar);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            boolean zD2 = g51.r.D(i100, 4);
            Object objBV2 = bfVar.BV();
            if (zD2 || objBV2 == bsVar) {
                objBV2 = Boolean.valueOf(phVar.B7);
                bfVar.CQ(objBV2);
            }
            boolean zBooleanValue = ((Boolean) objBV2).booleanValue();
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.B0(bfVar);
                bfVar.CQ(objBV3);
            }
            p90.b8 b8Var = (p90.b8) objBV3;
            z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
            int i102 = i100 & 14;
            h9.j.J(phVar, (p69.g) g51.r.C(bfVar, g51.r.D(i100, 1048580) | g51.r.D(i100, 256), new xd(phVar, z8, z, b)), bfVar);
            pf pfVarH = phVar.H();
            p7 p7Var = pfVarH instanceof p7 ? (p7) pfVarH : null;
            if (p7Var == null || (num = p7Var.B) == null || num.intValue() <= 0) {
                num = null;
            }
            if (!z8) {
                strS = d37.b5.Q(bfVar, 1681684438, R.string._0_resource_name_obfuscated_res_0x7f1418a8, bfVar, false);
            } else if (phVar.G()) {
                bfVar.CD(1681687526);
                int i103 = R.string._0_resource_name_obfuscated_res_0x7f1418b6;
                if (z11) {
                    i103 = R.string._0_resource_name_obfuscated_res_0x7f1418cc;
                }
                strS = g35.f.S(i103, bfVar);
                bfVar.Z(false);
            } else if (((Boolean) phVar.B1.getValue()).booleanValue()) {
                bfVar.CD(1681692078);
                int i104 = R.string._0_resource_name_obfuscated_res_0x7f14188a;
                if (z11) {
                    i104 = R.string._0_resource_name_obfuscated_res_0x7f1418c4;
                }
                strS = g35.f.S(i104, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1681696338);
                int i105 = R.string._0_resource_name_obfuscated_res_0x7f14188b;
                if (z11) {
                    i105 = R.string._0_resource_name_obfuscated_res_0x7f1418c5;
                }
                strS = g35.f.S(i105, bfVar);
                bfVar.Z(false);
            }
            if (num == null || !z8) {
                num = null;
            }
            if (num == null) {
                bfVar.CD(593165175);
                bfVar.Z(false);
                strP = null;
            } else {
                bfVar.CD(593165176);
                int iIntValue = num.intValue();
                int i106 = R.plurals._0_resource_name_obfuscated_res_0x7f12013c;
                if (z11) {
                    i106 = R.plurals._0_resource_name_obfuscated_res_0x7f120150;
                }
                strP = g35.f.P(i106, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, bfVar);
                bfVar.Z(false);
            }
            boolean z13 = z10;
            i94.cs.B2(phVar, (p69.j) g51.r.C(bfVar, bfVar.N(b2VarB) | g51.r.D(i100, 4) | bfVar.M(zBooleanValue) | bfVar.L(c6Var) | g51.r.D(i100, 8388640) | bfVar.L(strS) | bfVar.L(strP), new c4(b2VarB, phVar, zBooleanValue, z13, jhVar, strS, strP, c6Var)), bfVar, i102);
            int i107 = i100 >> 6;
            C(phVar, str, str2, nVar, z8, z11, false, (kf) c6Var.getValue(), z13, null, (p69.b) g51.r.C(bfVar, bfVar.N(b8Var) | bfVar.N(lifecycle) | g51.r.D(i101, 4), new j20.b7(b8Var, lifecycle, bVar2, b)), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var) | g51.r.D(i100, 536870912), new f31.cc(bVar, c6Var, (byte) 25)), bfVar, (i107 & 112) | i102 | (i107 & 896) | (i107 & 7168) | (i107 & 57344) | ((i100 << 3) & 234881024), 0, 576);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i74.l(phVar, jhVar, z, str, str2, nVar, z8, z10, z11, bVar, bVar2, i, i24, i39);
        }
    }

    public static final boolean M(pv pvVar) {
        Integer num;
        Integer num2;
        return (pvVar == null || (num = pvVar.B) == null || num.intValue() != 0 || (num2 = pvVar.D) == null || num2.intValue() != 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fa  */
    public static final fs N(pv pvVar, String str, String str2, p80.n nVar, p6 p6Var, boolean z, boolean z8, boolean z10, boolean z11, h9.m mVar, int i) {
        Integer num;
        Integer num2;
        String strD3;
        String strN;
        String strN2;
        fs fsVar;
        boolean z12;
        String strT;
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-533345380);
        if ((i & 64) != 0) {
            z8 = false;
        }
        if (pvVar == null || (num = pvVar.B) == null || (num.intValue() == 0 && pvVar.D == null)) {
            num = null;
        }
        if (num != null && num.intValue() == 0 && !M(pvVar)) {
            bfVar.Z(false);
            return null;
        }
        String strS = null;
        if (p6Var == null) {
            bfVar.CD(-1807725217);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1807725216);
            if (p6Var.JZ) {
                bfVar.CD(541896910);
                strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141883, bfVar);
                if (!z) {
                    strS = null;
                }
                bfVar.Z(false);
            } else {
                int i39 = p6Var.K0;
                if (i39 == 1) {
                    bfVar.CD(541902084);
                    strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1418ac, bfVar);
                    Integer num3 = p6Var.JX.B;
                    if (num3 != null && num3.intValue() == 0) {
                        strS = null;
                    }
                    bfVar.Z(false);
                } else if (i39 == 2) {
                    bfVar.CD(541908057);
                    strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1418a9, bfVar);
                    if (!p6Var.K1) {
                        strS = null;
                    }
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-380672761);
                    bfVar.Z(false);
                }
            }
            bfVar.Z(false);
        }
        if (M(pvVar)) {
            bfVar.CD(-1807621955);
            if (z10) {
                z12 = z8;
            }
            if (str == null) {
                bfVar.CD(-1807457563);
                strT = null;
            } else {
                bfVar.CD(-1807457562);
                int i100 = R.string._0_resource_name_obfuscated_res_0x7f1418b9;
                if (z10) {
                    i100 = R.string._0_resource_name_obfuscated_res_0x7f1418ce;
                }
                strT = g35.f.T(i100, new Object[]{str}, bfVar);
            }
            bfVar.Z(false);
            if (strT == null) {
                bfVar.CD(-1443773981);
                if (z12) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1418a3;
                    if (!z11) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f1418cb;
                        if (!z12) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f141898;
                            if (!z8) {
                                i24 = R.string._0_resource_name_obfuscated_res_0x7f1418b8;
                                if (z10) {
                                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1418cd;
                                }
                            }
                        }
                    }
                } else {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1418cb;
                    if (!z12) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f141898;
                        if (!z8) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f1418b8;
                            if (z10) {
                                i24 = R.string._0_resource_name_obfuscated_res_0x7f1418cd;
                            }
                        }
                    }
                }
                strT = g35.f.S(i24, bfVar);
            } else {
                bfVar.CD(-1443778507);
            }
            bfVar.Z(false);
            int i101 = R.string._0_resource_name_obfuscated_res_0x7f1418ca;
            if (!z10) {
                i101 = R.string._0_resource_name_obfuscated_res_0x7f1418b4;
                if (z8) {
                    i101 = R.string._0_resource_name_obfuscated_res_0x7f141897;
                }
            }
            fsVar = new fs(strT, p52.b2.C9(p52.t.C0(new String[]{strS, g35.f.S(i101, bfVar)}), " ", null, null, null, 62), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1418b5, bfVar), (byte) 6);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1806690746);
            bfVar.Z(false);
            String strP = null;
            if (z11 && num == null) {
                bfVar.CD(-1806622887);
                if (str == null) {
                    bfVar.CD(-1806611728);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1806611727);
                    strP = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f14189f, new Object[]{str}, bfVar);
                    bfVar.Z(false);
                }
                if (strP == null) {
                    strP = d37.b5.Q(bfVar, -1443748286, R.string._0_resource_name_obfuscated_res_0x7f14189e, bfVar, false);
                } else {
                    bfVar.CD(-1443751479);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else if (z11 && num != null) {
                bfVar.CD(-1806405980);
                if (str == null) {
                    bfVar.CD(-1806397580);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1806397579);
                    boolean zB39 = pvVar.B39();
                    int i102 = R.plurals._0_resource_name_obfuscated_res_0x7f12013f;
                    if (zB39) {
                        i102 = R.plurals._0_resource_name_obfuscated_res_0x7f120141;
                    }
                    strP = g35.f.P(i102, num.intValue(), new Object[]{num, str}, bfVar);
                    bfVar.Z(false);
                }
                if (strP == null) {
                    bfVar.CD(-1443738437);
                    boolean zB310 = pvVar.B39();
                    int i103 = R.plurals._0_resource_name_obfuscated_res_0x7f12013e;
                    if (zB310) {
                        i103 = R.plurals._0_resource_name_obfuscated_res_0x7f120140;
                    }
                    strP = g35.f.P(i103, num.intValue(), new Object[]{num}, bfVar);
                } else {
                    bfVar.CD(-1443744482);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            } else if (num == null) {
                bfVar.CD(-1806032430);
                if (str == null) {
                    bfVar.CD(-1806022821);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1806022820);
                    int i104 = R.string._0_resource_name_obfuscated_res_0x7f141889;
                    if (z10) {
                        i104 = R.string._0_resource_name_obfuscated_res_0x7f1418c3;
                    }
                    strP = g35.f.T(i104, new Object[]{str}, bfVar);
                    bfVar.Z(false);
                }
                if (strP == null) {
                    bfVar.CD(-1443727596);
                    int i105 = R.string._0_resource_name_obfuscated_res_0x7f141888;
                    if (z10) {
                        i105 = R.string._0_resource_name_obfuscated_res_0x7f1418c2;
                    }
                    strP = g35.f.S(i105, bfVar);
                } else {
                    bfVar.CD(-1443732432);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1805741650);
                if (str == null) {
                    bfVar.CD(-1805732103);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1805732102);
                    int i106 = R.plurals._0_resource_name_obfuscated_res_0x7f12013b;
                    if (z10) {
                        i106 = R.plurals._0_resource_name_obfuscated_res_0x7f12014f;
                    }
                    strP = g35.f.P(i106, num.intValue(), new Object[]{num, str}, bfVar);
                    bfVar.Z(false);
                }
                if (strP == null) {
                    bfVar.CD(-1443718154);
                    int i107 = R.plurals._0_resource_name_obfuscated_res_0x7f12013a;
                    if (z10) {
                        i107 = R.plurals._0_resource_name_obfuscated_res_0x7f12014e;
                    }
                    strP = g35.f.P(i107, num.intValue(), new Object[]{num}, bfVar);
                } else {
                    bfVar.CD(-1443723052);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            }
            if (num != null) {
                num2 = num;
                if (z11) {
                    num2 = null;
                }
            } else {
                num2 = null;
            }
            if (num2 == null) {
                bfVar.CD(-1805371976);
                bfVar.Z(false);
                strN = null;
            } else {
                bfVar.CD(-1805371975);
                int iIntValue = num2.intValue();
                if (nVar == null) {
                    bfVar.CD(-825469540);
                    bfVar.Z(false);
                    strD3 = null;
                } else {
                    bfVar.CD(-825469539);
                    strD3 = j77.ck.D3(nVar, k55.p.B(bfVar), bfVar);
                    bfVar.Z(false);
                }
                if (str2 != null && strD3 != null) {
                    bfVar.CD(-1412097493);
                    if (z10) {
                        bfVar.CD(-1412097197);
                        strN = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f12014c, iIntValue, new Object[]{k33.b0.B(str2), strD3}, bfVar);
                    } else {
                        bfVar.CD(-1412093711);
                        strN = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120137, iIntValue, new Object[]{k33.b0.B(str2), strD3}, bfVar);
                    }
                    bfVar.Z(false);
                    bfVar.Z(false);
                } else if (str2 != null) {
                    bfVar.CD(-1412089519);
                    if (z10) {
                        bfVar.CD(-1412089226);
                        strN = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f12014d, iIntValue, new Object[]{k33.b0.B(str2)}, bfVar);
                    } else {
                        bfVar.CD(-1412085644);
                        strN = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120138, iIntValue, new Object[]{k33.b0.B(str2)}, bfVar);
                    }
                    bfVar.Z(false);
                    bfVar.Z(false);
                } else if (strD3 != null) {
                    bfVar.CD(-1412081518);
                    int i108 = R.plurals._0_resource_name_obfuscated_res_0x7f120136;
                    if (z10) {
                        i108 = R.plurals._0_resource_name_obfuscated_res_0x7f12014b;
                    }
                    strN = g35.f.P(i108, iIntValue, new Object[]{strD3}, bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1412076703);
                    int i109 = R.plurals._0_resource_name_obfuscated_res_0x7f120135;
                    if (z10) {
                        i109 = R.plurals._0_resource_name_obfuscated_res_0x7f12014a;
                    }
                    strN = g35.f.N(i109, iIntValue, bfVar);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            if (strN == null) {
                strN = d37.b5.Q(bfVar, -1443709552, R.string._0_resource_name_obfuscated_res_0x7f141880, bfVar, false);
            } else {
                bfVar.CD(-1443712125);
                bfVar.Z(false);
            }
            if (num == null) {
                bfVar.CD(-1805252905);
                bfVar.Z(false);
                strN2 = null;
            } else {
                bfVar.CD(-1805252904);
                int iIntValue2 = num.intValue();
                boolean zB311 = pvVar.B39();
                int i110 = R.plurals._0_resource_name_obfuscated_res_0x7f120133;
                if (zB311) {
                    i110 = R.plurals._0_resource_name_obfuscated_res_0x7f120139;
                }
                strN2 = g35.f.N(i110, iIntValue2, bfVar);
                bfVar.Z(false);
            }
            if (strN2 == null) {
                strN2 = d37.b5.Q(bfVar, -1443702691, R.string._0_resource_name_obfuscated_res_0x7f14187f, bfVar, false);
            } else {
                bfVar.CD(-1443707403);
                bfVar.Z(false);
            }
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141881, bfVar);
            if (z && !z10) {
                strS2 = null;
            }
            fsVar = new fs(strP, p52.b2.C9(p52.t.C0(new String[]{strS, strN, strN2, strS2}), " ", null, null, null, 62), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141882, bfVar), (byte) 6);
        }
        bfVar.Z(false);
        return fsVar;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    public static final boolean P(ph phVar, h9.m mVar, int i) {
        boolean z;
        g21.k kVar = (g21.k) g17.b.B(mVar).J(g21.k.class, null);
        if (kVar != null) {
            z = new hz(kVar, 6).B();
        }
        boolean z8 = true;
        if ((((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(phVar)) && (i & 6) != 4) {
            z8 = false;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (z8 || objBV == h9.l.B) {
            objBV = Boolean.valueOf(z);
            bfVar.CQ(objBV);
        }
        return ((Boolean) objBV).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    public static final boolean Q(h9.m mVar) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1254061454);
        if (((Boolean) bfVar.Q(m4.cz.B)).booleanValue()) {
            bfVar.Z(false);
            return false;
        }
        g16.b2 b2VarB = g17.b.B(bfVar);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            g21.k kVar = (g21.k) b2VarB.J(g21.k.class, null);
            if (kVar != null) {
                z = new hz(kVar, 6).J();
            }
            objBV = Boolean.valueOf(z);
            bfVar.CQ(objBV);
        }
        boolean zBooleanValue = ((Boolean) objBV).booleanValue();
        bfVar.Z(false);
        return zBooleanValue;
    }

    public static final String R(p6 p6Var, String str, boolean z, boolean z8, h9.m mVar, int i, int i24) {
        String strP;
        String strS;
        String strS2;
        pv pvVar = p6Var.JX;
        if ((i24 & 4) != 0) {
            z = false;
        }
        if ((i24 & 8) != 0) {
            z8 = false;
        }
        Integer num = pvVar.B;
        if (num == null || num.intValue() <= 0) {
            num = null;
        }
        if (p6Var.JZ) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-84522647);
            if (z) {
                bfVar.CD(-84522106);
                int i39 = R.string._0_resource_name_obfuscated_res_0x7f1418aa;
                if (z8) {
                    i39 = R.string._0_resource_name_obfuscated_res_0x7f141883;
                }
                strS2 = g35.f.S(i39, bfVar) + " " + S(pvVar, str, z8, bfVar, 8);
            } else {
                bfVar.CD(-84516819);
                strS2 = S(pvVar, str, z8, bfVar, 8);
            }
            bfVar.Z(false);
            bfVar.Z(false);
            return strS2;
        }
        int i100 = p6Var.K0;
        if (i100 == 1) {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(-84512668);
            Integer num2 = pvVar.B;
            if (num2 == null || num2.intValue() != 0) {
                bfVar2.CD(-84510033);
                strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1418ac, bfVar2) + " " + S(pvVar, str, z8, bfVar2, 8);
            } else {
                bfVar2.CD(-84511635);
                strS = S(pvVar, str, z8, bfVar2, 8);
            }
            bfVar2.Z(false);
            bfVar2.Z(false);
            return strS;
        }
        if (i100 != 2) {
            h9.bf bfVar3 = (h9.bf) mVar;
            bfVar3.CD(1675347482);
            bfVar3.Z(false);
            return null;
        }
        if (num == null || !p6Var.K1) {
            h9.bf bfVar4 = (h9.bf) mVar;
            bfVar4.CD(-84501971);
            String strS3 = S(pvVar, str, z8, bfVar4, 8);
            bfVar4.Z(false);
            return strS3;
        }
        h9.bf bfVar5 = (h9.bf) mVar;
        bfVar5.CD(1675470925);
        if (str == null) {
            bfVar5.CD(1675475419);
            strP = null;
        } else {
            bfVar5.CD(1675475420);
            int i101 = R.plurals._0_resource_name_obfuscated_res_0x7f120143;
            if (z8) {
                i101 = R.plurals._0_resource_name_obfuscated_res_0x7f120148;
            }
            strP = g35.f.P(i101, num.intValue(), new Object[]{num, k33.b0.B(str)}, bfVar5);
        }
        bfVar5.Z(false);
        if (strP == null) {
            bfVar5.CD(-84494489);
            strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120142, num.intValue(), new Object[]{num}, bfVar5);
        } else {
            bfVar5.CD(-84499883);
        }
        bfVar5.Z(false);
        bfVar5.Z(false);
        return strP;
    }

    public static final String S(pv pvVar, String str, boolean z, h9.m mVar, int i) {
        Integer num;
        String strP;
        int i24;
        String strT;
        if ((i & 4) != 0) {
            z = false;
        }
        boolean zQ = Q(mVar);
        if (pvVar == null || (num = pvVar.B) == null || (num.intValue() == 0 && pvVar.D == null)) {
            num = null;
        }
        if (num == null) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(556648740);
            if (zQ) {
                strT = d37.b5.Q(bfVar, 556648932, R.string._0_resource_name_obfuscated_res_0x7f141880, bfVar, false);
            } else {
                bfVar.CD(76313833);
                if (str == null) {
                    bfVar.CD(76316839);
                    strT = null;
                } else {
                    bfVar.CD(76316840);
                    if (z) {
                        bfVar.CD(-833829260);
                        strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1418c7, new Object[]{k33.b0.B(str)}, bfVar);
                    } else {
                        bfVar.CD(-833826313);
                        strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1418a6, new Object[]{k33.b0.B(str)}, bfVar);
                    }
                    bfVar.Z(false);
                }
                bfVar.Z(false);
                if (strT == null) {
                    bfVar.CD(556657668);
                    int i39 = R.string._0_resource_name_obfuscated_res_0x7f1418a5;
                    if (z) {
                        i39 = R.string._0_resource_name_obfuscated_res_0x7f1418c6;
                    }
                    strT = g35.f.S(i39, bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(556651065);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            bfVar.Z(false);
            return strT;
        }
        if (num.intValue() == 0) {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(556661885);
            Integer num2 = pvVar.D;
            if ((num2 != null ? num2.intValue() : 0) > 0) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f1418b2;
                if (z) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1418d0;
                }
            } else {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f1418a7;
                if (z) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1418c8;
                }
            }
            String strS = g35.f.S(i24, bfVar2);
            bfVar2.Z(false);
            return strS;
        }
        h9.bf bfVar3 = (h9.bf) mVar;
        bfVar3.CD(556672058);
        if (zQ) {
            strP = d37.b5.Q(bfVar3, 556672228, R.string._0_resource_name_obfuscated_res_0x7f141880, bfVar3, false);
        } else {
            bfVar3.CD(77036691);
            if (str == null) {
                bfVar3.CD(77039635);
                strP = null;
            } else {
                bfVar3.CD(77039636);
                if (z) {
                    bfVar3.CD(-855919822);
                    strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120152, num.intValue(), new Object[]{num, k33.b0.B(str)}, bfVar3);
                } else {
                    bfVar3.CD(-855916555);
                    strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120145, num.intValue(), new Object[]{num, k33.b0.B(str)}, bfVar3);
                }
                bfVar3.Z(false);
            }
            bfVar3.Z(false);
            if (strP == null) {
                bfVar3.CD(556681606);
                int i100 = R.plurals._0_resource_name_obfuscated_res_0x7f120144;
                if (z) {
                    i100 = R.plurals._0_resource_name_obfuscated_res_0x7f120151;
                }
                strP = g35.f.P(i100, num.intValue(), new Object[]{num}, bfVar3);
                bfVar3.Z(false);
            } else {
                bfVar3.CD(556674383);
                bfVar3.Z(false);
            }
            bfVar3.Z(false);
        }
        bfVar3.Z(false);
        return strP;
    }
}
