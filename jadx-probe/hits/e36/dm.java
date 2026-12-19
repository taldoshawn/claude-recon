package e36;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import c70.t1;
import c70.vh;
import d2.fn;
import d37.hw;
import d37.k0;
import d37.l4;
import d54.bn4;
import d54.ss;
import d54.vs;
import d54.vz;
import d54.z7;
import d55.f2;
import d55.fc;
import d55.lq;
import d55.m7;
import d71.f1;
import d71.pj;
import d72.kj;
import d72.mf;
import d72.mk;
import d72.n5;
import d72.nh;
import d89.l7;
import d98.c40;
import d98.lf;
import d98.st;
import e00.fs;
import e00.g8;
import e00.j9;
import e00.l2;
import e32.gf;
import e32.lv;
import e32.nl;
import e32.pg;
import h0.kt;
import j77.f6;
import j77.f7;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k56.h5;
import k56.h7;
import k67.f0;
import k67.fq;
import k67.gq;
import m90.kb;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dm {
    public static final c4 B = new c4(true, true, new c26.b5((byte) 13));
    public static final c4 C = new c4(true, true, new d37.db(26));
    public static volatile i9.d D;
    public static volatile i9.d F;

    public static final void B(c78.d dVar, j6.w wVar, p69.g gVar, h9.m mVar, int i, int i24) {
        cm cmVar;
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1185385906);
        int iGD = g51.d.GD(bfVar, gVar, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, dVar, i, i)));
        if (g51.d.JF(bfVar, iGD)) {
            if ((i24 & 4) != 0) {
                gVar = (p69.g) g51.r.C(bfVar, false, new e33.b2((byte) 3));
            }
            m4.dm dmVarB = k54.w.B(bfVar);
            String str = dVar.C;
            g98.d dVar2 = g98.d.F.GP;
            String str2 = dVar.D;
            c78.f fVar = dVar.F;
            if (fVar == null) {
                bfVar.CD(610785998);
                bfVar.Z(false);
                cmVar = null;
            } else {
                bfVar.CD(610785999);
                cmVar = new cm(fVar.B, g86.bn.CH, (Boolean) null, (p69.b) g51.r.C(bfVar, g51.r.D(iGD, 256) | bfVar.L(fVar) | bfVar.N(dmVarB), new e04.q(gVar, fVar, dmVarB, (byte) 27)), 12);
                bfVar.Z(false);
            }
            List listV = p52.v.V(cmVar);
            String str3 = dVar.G;
            if (str3 == null) {
                bfVar.CD(611138127);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(611138128);
                dVarG = i9.k.G(1132243370, new g8(str3, (byte) 11), bfVar);
                bfVar.Z(false);
            }
            F(str, dVar2, str2, listV, 3, wVar, dVarG, bfVar, ((iGD << 12) & 458752) | 28672, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new pj((Object) dVar, (Object) wVar, (Object) gVar, i, i24, (byte) 12);
        }
    }

    public static final void B0(c92.b5 b5Var, dt dtVar, p69.b bVar, c68.b1 b1Var, long j, h9.m mVar, int i) {
        int i24;
        d14.b bVarB39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1657561954);
        int iCG = g51.d.CG(bfVar, j, i, 24, g51.d.HG(bfVar, b1Var, i, 24, g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, dtVar, i, g51.d.F(bfVar, b5Var, i, i)))));
        if (g51.d.J8(bfVar, iCG)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                j = ((g62.c) g17.b.C(g62.c.class, bfVar)).D();
                i24 = iCG & (-64513);
            } else {
                bfVar.C4();
                i24 = iCG & (-64513);
            }
            bfVar.B0();
            k61.h hVarBJ = k26.h.BJ(bfVar);
            String strBH = BH(b5Var, bfVar);
            String strBG = BG(b5Var, j, bfVar, i24 & 14, 0);
            d14.h hVar = b5Var.H;
            String str = null;
            if (hVar != null && (bVarB39 = dtVar.B39(hVar, 1, b1Var)) != null) {
                str = bVarB39.B;
            }
            String strC9 = p52.b2.C9(p52.t.C0(new String[]{strBH, strBG, str}), "\n", null, null, null, 62);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(i24, 256) | bfVar.L(hVarBJ) | bfVar.L(strC9), new bf(bVar, hVarBJ, strC9)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f1(b5Var, dtVar, bVar, b1Var, j, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    public static final void B1(final d14.b bVar, final int i, final dt dtVar, final c68.b1 b1Var, final vh vhVar, final cb cbVar, final String str, final p69.b bVar2, final boolean z, h9.m mVar, final int i24, final int i39) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-724710625);
        int iF = g51.d.F(bfVar, bVar, i24, i24);
        if ((i24 & 48) == 0) {
            iF |= bfVar.J(fn.X(i)) ? 32 : 16;
        }
        int iHF = g51.d.HF(bfVar, b1Var, i24, g51.d.HB(bfVar, dtVar, i24, iF));
        if ((i24 & 24576) == 0) {
            int i100 = 8192;
            if ((i39 & 16) == 0) {
                if (bfVar.J(vhVar != null ? vhVar.ordinal() : -1)) {
                    i100 = 16384;
                }
            }
            iHF |= i100;
        }
        int iFN = g51.d.FN(bfVar, z, i24, i39, g51.d.GW(bfVar, bVar2, i24, i39, g51.d.DM(bfVar, str, i24, i39, g51.d.D5(bfVar, cbVar, i24, i39, iHF))));
        if (g51.d.J7(bfVar, iFN)) {
            bfVar.C6();
            if ((i24 & 1) == 0 || bfVar.BC()) {
                if ((i39 & 16) != 0) {
                    vhVar = BF(i);
                    iFN &= -57345;
                }
                if ((i39 & 32) != 0) {
                    cbVar = null;
                }
                if ((i39 & 64) != 0) {
                    str = null;
                }
                if ((i39 & 128) != 0) {
                    bVar2 = (p69.b) g51.r.C(bfVar, false, new d37.db((byte) 26));
                }
                if ((i39 & 256) != 0) {
                    z = false;
                }
            } else {
                bfVar.C4();
                if ((i39 & 16) != 0) {
                    iFN &= -57345;
                }
            }
            bfVar.B0();
            p69.b bVarB40 = dtVar.B40(bVar.C, vhVar, b1Var, z, bVar.N, bVar.K);
            if (bVarB40 == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: e36.d7
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i101 = i24;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i101 | 1);
                                    dm.B1(bVar, i, dtVar, b1Var, vhVar, cbVar, str, bVar2, z, (h9.m) obj, iC2, i39);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i101 | 1);
                                    dm.B1(bVar, i, dtVar, b1Var, vhVar, cbVar, str, bVar2, z, (h9.m) obj, iC3, i39);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            boolean zD = g51.r.D(iFN, 8388612) | g51.r.D(iFN, 1048608);
            if ((iFN & 7168) != 2048) {
                z8 = false;
                if ((iFN & 4096) != 0 && bfVar.N(b1Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            p69.b bVar3 = (p69.b) g51.r.C(bfVar, z8 | zD | bfVar.L(bVarB40), new lq((Object) bVar2, (Object) bVar, (Object) str, i, (Object) bVarB40, (Object) b1Var, (byte) 2));
            if (cbVar != null) {
                bfVar.CD(948142524);
                int i101 = (iFN >> 15) & 14;
                cb cbVar2 = cbVar;
                c2.B(cbVar2, false, bVar3, bfVar, i101, 2);
                c2.F(cbVar2, bfVar, i101);
                bfVar.Z(false);
            } else {
                bfVar.CD(948253287);
                g86.w.C(bVar.B, null, false, null, g86.br.CH, g86.b6.H, null, null, null, 0, null, null, null, bVar3, bfVar, 221184, 0, 8142);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: e36.d7
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i102 = i24;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i102 | 1);
                            dm.B1(bVar, i, dtVar, b1Var, vhVar, cbVar, str, bVar2, z, (h9.m) obj, iC2, i39);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i102 | 1);
                            dm.B1(bVar, i, dtVar, b1Var, vhVar, cbVar, str, bVar2, z, (h9.m) obj, iC3, i39);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void B2(d14.h hVar, p69.g gVar, p69.g gVar2, boolean z, Object obj, p69.g gVar3, p69.g gVar4, boolean z8, bg bgVar, h9.m mVar, int i, int i24) {
        p69.b bVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(74019333);
        int iFM = g51.d.FM(bfVar, bgVar, i, i24, g51.d.F5(bfVar, z8, i, i24, g51.d.GS(bfVar, gVar4, i, i24, g51.d.GP(bfVar, gVar3, i, i24, g51.d.GK(bfVar, obj, i, i24, g51.d.C6(bfVar, z, i, i24, g51.d.GB(bfVar, gVar2, i, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, hVar, i, i)))))))));
        if (g51.d.J7(bfVar, iFM)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 8) != 0) {
                    z = true;
                }
                if ((i24 & 16) != 0) {
                    obj = hVar.C();
                    iFM &= -57345;
                }
                if ((i24 & 32) != 0) {
                    gVar3 = (p69.g) g51.r.C(bfVar, false, new e33.b2((byte) 10));
                }
                if ((i24 & 64) != 0) {
                    gVar4 = (p69.g) g51.r.C(bfVar, false, new e33.b2((byte) 11));
                }
                if ((i24 & 128) != 0) {
                    z8 = false;
                }
                if ((i24 & 256) != 0) {
                    bgVar = null;
                }
            } else {
                bfVar.C4();
                if ((i24 & 16) != 0) {
                    iFM &= -57345;
                }
            }
            bfVar.B0();
            String str = hVar.B;
            String str2 = hVar.C;
            d14.b bVar2 = hVar.D;
            d14.f fVar = bVar2 != null ? bVar2.C : null;
            boolean zJ = bfVar.J(fVar != null ? fVar.ordinal() : -1) | g51.r.D(iFM, 1048608);
            Object objBV = bfVar.BV();
            if (zJ || objBV == h9.l.B) {
                objBV = null;
                if (fVar != null && (bVar = (p69.b) gVar.invoke(fVar)) != null) {
                    objBV = new b9((Object) gVar4, (Object) fVar, (Object) bVar, (byte) 2);
                }
                bfVar.CQ(objBV);
            }
            p69.b bVar3 = (p69.b) objBV;
            boolean z10 = false;
            if (bVar2 != null && bVar2.B.length() > 0 && bVar3 != null) {
                z10 = true;
            }
            bm bmVar = (bm) bfVar.Q(bp.B);
            f07.bs.C(obj, Boolean.valueOf(z10), (p69.g) g51.r.C(bfVar, bfVar.N(bmVar) | g51.r.D(iFM, 131072) | bfVar.M(z10), new f2((Object) bmVar, (Object) gVar3, z10, (byte) 3)), bfVar, (iFM >> 12) & 14);
            if (z8 && (str != null || bVar2 != null)) {
                bfVar.CD(1792843332);
                String str3 = bVar2 != null ? bVar2.B : null;
                if (!z10) {
                    str3 = null;
                }
                B5(str, (p69.b) g51.r.C(bfVar, false, new b0((byte) 1)), (p69.b) g51.r.C(bfVar, g51.r.D(iFM, 256) | bfVar.M(z10), new d64.bq(gVar2, z10, (byte) 5)), null, null, str2, false, null, null, (str3 == null || bVar3 == null) ? p52.b9.CF : p52.v.S(new cm(str3, (g86.bt) null, (Boolean) null, bVar3, 14)), 0, false, null, false, null, 0, false, false, bfVar, 48, 0, 261592);
                bfVar.Z(false);
            } else if (z8) {
                bfVar.CD(1793376935);
                if (str2 != null) {
                    bfVar.CD(1793407377);
                    j77.b8.D(null, 0L, i9.k.G(1302358534, new bk(str2, gVar2, z10), bfVar), bfVar, 384, 3);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1793787933);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-1881797321);
                String str4 = bVar2 != null ? bVar2.B : null;
                if (!z10) {
                    str4 = null;
                }
                p69.b bVar4 = (p69.b) g51.r.C(bfVar, g51.r.D(iFM, 256) | bfVar.M(z10), new d64.bq(gVar2, z10, (byte) 6));
                bg bgVar2 = null;
                if (bgVar != null && bVar2 != null && bVar2.C == d14.f.CK && !bVar2.D.isEmpty()) {
                    bgVar2 = bgVar;
                }
                M(str, str2, str4, bVar3, bVar4, z, bgVar2, bfVar, (iFM << 6) & 458752);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.dh(hVar, gVar, gVar2, z, obj, gVar3, gVar4, z8, bgVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    public static final void B3(bg bgVar, p69.b bVar, h9.m mVar, int i) {
        String str;
        j08.t tVar = bgVar.JZ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1139295627);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, bgVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            d14.b bVar2 = bgVar.JX;
            String str2 = bVar2.H;
            if (str2 != null) {
                str = tVar == j08.t.CG ? str2 : null;
                if (str == null) {
                    str = bVar2.B;
                }
            } else {
                str = bVar2.B;
            }
            boolean z = tVar == j08.t.CF;
            boolean z8 = tVar == null;
            g86.b6 b6Var = g86.b6.H;
            j6.w wVarC = j6.s.CF;
            if (str2 == null || bVar2.G != null) {
                bfVar.CD(1925102711);
                bfVar.Z(false);
            } else {
                bfVar.CD(1925017926);
                wVarC = n1.x.C(wVarC, false, (p69.g) g51.r.C(bfVar, false, new e33.b2((byte) 12)));
                bfVar.Z(false);
            }
            g86.ds.B(str, z, wVarC, z8, null, g86.br.CH, b6Var, null, null, null, 0, null, null, false, bVar, bfVar, 1769472, (iG7 << 12) & 458752, 32656);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.b1(bgVar, bVar, i, (byte) 25);
        }
    }

    public static final void B4(d14.h hVar, List list, int i, dt dtVar, c68.b1 b1Var, p69.b bVar, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1282851448);
        int iH7 = g51.d.H7(bfVar, list, i24, g51.d.F(bfVar, hVar, i24, i24));
        if ((i24 & 384) == 0) {
            iH7 |= bfVar.J(fn.X(i)) ? 256 : 128;
        }
        if (g51.d.J5(bfVar, g51.d.GM(bfVar, bVar, i24, g51.d.HJ(bfVar, b1Var, i24, g51.d.HF(bfVar, dtVar, i24, iH7))))) {
            vh vhVarBF = BF(i);
            if (vhVarBF == null) {
                vhVarBF = null;
            } else {
                d14.b bVar2 = hVar.D;
                if ((bVar2 != null ? bVar2.C : null) != d14.f.CG) {
                    vhVarBF = vh.LIMIT_NOTICE_BUTTONS;
                }
            }
            g86.cl.F(null, 0.0f, false, false, null, 0, 0.0f, false, null, i9.k.G(-286577670, new d37.ch(list, i, dtVar, b1Var, vhVarBF, bVar, hVar), bfVar), bfVar, 0, 6, 1023);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new l7(hVar, list, i, dtVar, b1Var, bVar, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x023f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0133  */
    public static final void B5(final String str, final p69.b bVar, final p69.b bVar2, final j6.w wVar, final g98.d dVar, final String str2, final boolean z, final List list, final p69.j jVar, List list2, final int i, final boolean z8, final String str3, final boolean z10, final Boolean bool, final int i24, final boolean z11, final boolean z12, h9.m mVar, final int i39, final int i100, final int i101) {
        int i102;
        boolean z13;
        List list3;
        n4.l lVarJ;
        final boolean z14;
        final j6.w wVarD;
        String strC9;
        n4.bs bsVar;
        final n4.bs bsVarBF;
        float f;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1047217046);
        int iJ3 = g51.d.J3(bfVar, list2, i39, i101, g51.d.H0(bfVar, jVar, i39, i101, g51.d.HW(bfVar, list, i39, i101, g51.d.DN(bfVar, z, i39, i101, g51.d.D5(bfVar, str2, i39, i101, g51.d.CN(bfVar, dVar, i39, i101, g51.d.C5(bfVar, wVar, i39, i101, g51.d.GB(bfVar, bVar2, i39, g51.d.G7(bfVar, bVar, i39, g51.d.F(bfVar, str, i39, i39))))))))));
        int i103 = i101 & 1024;
        if (i103 != 0) {
            i102 = i100 | 6;
        } else {
            i102 = i100;
            if ((i100 & 6) == 0) {
                i102 = i100 | (bfVar.J(i != 0 ? fn.X(i) : -1) ? 4 : 2);
            }
        }
        int i104 = i101 & 2048;
        if (i104 != 0) {
            i102 |= 48;
        } else if ((i100 & 48) == 0) {
            i102 |= bfVar.M(z8) ? 32 : 16;
        }
        int i105 = i101 & 4096;
        if (i105 != 0) {
            i102 |= 384;
        } else if ((i100 & 384) == 0) {
            i102 |= bfVar.L(str3) ? 256 : 128;
        }
        int i106 = i101 & 8192;
        if (i106 != 0) {
            i102 |= 3072;
        } else if ((i100 & 3072) == 0) {
            i102 |= bfVar.M(z10) ? 2048 : 1024;
        }
        int i107 = i101 & 16384;
        if (i107 != 0) {
            i102 |= 24576;
        } else if ((i100 & 24576) == 0) {
            i102 |= bfVar.L(bool) ? 16384 : 8192;
        }
        int i108 = 32768 & i101;
        if (i108 != 0) {
            i102 |= 196608;
        } else if ((i100 & 196608) == 0) {
            i102 |= bfVar.J(i24 != 0 ? fn.X(i24) : -1) ? 131072 : 65536;
        }
        int i109 = 65536 & i101;
        if (i109 != 0) {
            i102 |= 1572864;
        } else if ((i100 & 1572864) == 0) {
            i102 |= bfVar.M(z11) ? 1048576 : 524288;
        }
        int i110 = 131072 & i101;
        int i111 = 12582912;
        if (i110 != 0) {
            i102 |= i111;
        } else if ((i100 & 12582912) == 0) {
            i111 = 4194304;
            if (bfVar.M(z12)) {
                i111 = 8388608;
            }
            i102 |= i111;
        }
        if ((iJ3 & 306783379) == 306783378) {
            z13 = (4793491 & i102) != 4793490;
        }
        if (bfVar.C1(z13, iJ3 & 1)) {
            int i112 = i101 & 8;
            j6.s sVar = j6.s.CF;
            if (i112 != 0) {
                wVar = sVar;
            }
            if ((i101 & 16) != 0) {
                dVar = null;
            }
            if ((i101 & 64) != 0) {
                z = false;
            }
            int i113 = i101 & 128;
            list3 = p52.b9.CF;
            if (i113 != 0) {
                list = list3;
            }
            if ((i101 & 256) != 0) {
                jVar = null;
            }
            if ((i101 & 512) == 0) {
                list3 = list2;
            }
            if (i103 != 0) {
                i = 1;
            }
            if (i104 != 0) {
                z8 = true;
            }
            if (i105 != 0) {
                str3 = null;
            }
            if (i106 != 0) {
                z10 = true;
            }
            if (i107 != 0) {
                bool = null;
            }
            if (i108 != 0) {
                i24 = 1;
            }
            if (i109 != 0) {
                z11 = true;
            }
            if (i110 != 0) {
                z12 = false;
            }
            bm bmVar = (bm) bfVar.Q(bp.B);
            h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.N(bmVar) | bfVar.L(c6VarBS), new cg(bmVar, c6VarBS, (byte) 2)));
            byte b = 0;
            if (str2 == null) {
                bfVar.CD(-997780144);
                bfVar.Z(false);
                lVarJ = null;
            } else {
                bfVar.CD(-997780143);
                if (z) {
                    bfVar.CD(1000313348);
                    bfVar.Z(false);
                    lVarJ = new n4.l(str2);
                } else {
                    bfVar.CD(1000314191);
                    lVarJ = h95.w.J(str2, e41.l.B, null, null, bfVar, 0, 12);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            d5.dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            d5.dl dlVarB1 = d5.t.B0(0, bfVar, 0, 1);
            Object objBV = bfVar.BV();
            h9.bs bsVar2 = h9.l.B;
            if (objBV == bsVar2) {
                objBV = h9.dl.C(new d51.c4(dlVarB1, (byte) 8));
                bfVar.CQ(objBV);
            }
            final h9.dq dqVar = (h9.dq) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar2) {
                objBV2 = h9.dl.C(new cq(dlVarB0, dqVar, b));
                bfVar.CQ(objBV2);
            }
            final h9.dq dqVar2 = (h9.dq) objBV2;
            if (!list.isEmpty()) {
                z14 = ((Boolean) dqVar2.getValue()).booleanValue();
            }
            final n4.v vVarB0 = k54.g.B0(bfVar);
            List list4 = list;
            h9.c6 c6VarBS2 = h9.j.BS(list4, bfVar);
            boolean zJ = bfVar.J(list.size());
            Object objBV3 = bfVar.BV();
            Object obj = objBV3;
            if (zJ || objBV3 == bsVar2) {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i114 = 0; i114 < size; i114++) {
                    arrayList.add(new cv(i114, c6VarBS2));
                }
                bfVar.CQ(arrayList);
                obj = arrayList;
            }
            final List list5 = (List) obj;
            final n4.l lVarBQ = lVarJ;
            if (!z14) {
                lVarBQ = BQ(lVarJ, list4, vVarB0, list5);
            }
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412c6, bfVar);
            d4 d4Var = (d4) p52.b2.D9(list);
            if (d4Var == null || (lVarJ != null && lVarJ.H(0, lVarJ.CG.length()))) {
                d4Var = null;
            }
            if (d4Var == null) {
                bfVar.CD(-996395095);
                bfVar.Z(false);
                wVarD = null;
            } else {
                bfVar.CD(-996395094);
                if (!(d4Var instanceof d3)) {
                    strS = d4Var.L();
                }
                wVarD = gq.D(sVar, strS, (p69.b) g51.r.C(bfVar, bfVar.N(d4Var) | bfVar.N(vVarB0), new gf(d4Var, vVarB0, (byte) 16)));
                bfVar.Z(false);
            }
            if (wVarD == null) {
                wVarD = sVar;
            }
            final d5 d5VarBJ = BJ(i24, bfVar);
            if (z12) {
                List listC0 = p52.t.C0(new String[]{str, lVarJ != null ? lVarJ.CG : null});
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((cm) it.next()).B);
                }
                strC9 = p52.b2.C9(p52.b2.CZ(listC0, arrayList2), " ", null, null, null, 62);
            } else {
                strC9 = str;
                if (str == null) {
                    strC9 = null;
                    if (lVarJ != null) {
                        strC9 = lVarJ.CG;
                    }
                }
            }
            if (str != null) {
                bfVar.CD(1353352990);
                j93.b3 b3Var = j93.b4.B;
                bsVar = j93.b4.D(bfVar).W.B.P;
            } else {
                bfVar.CD(1353354298);
                j93.b3 b3Var2 = j93.b4.B;
                bsVar = j93.b4.D(bfVar).W.B.N;
            }
            bfVar.Z(false);
            final n4.bs bsVarBF2 = fq.BF(bsVar);
            if (str != null) {
                bfVar.CD(1353357966);
                bsVarBF = fq.BF(j93.b4.D(bfVar).W.B.R);
                bfVar.Z(false);
            } else {
                bfVar.CD(1353358915);
                bfVar.Z(false);
                bsVarBF = bsVarBF2;
            }
            long j = str != null ? d5VarBJ.D : d5VarBJ.C;
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar2) {
                objBV4 = h9.j.BH(new o6.q(0L));
                bfVar.CQ(objBV4);
            }
            final h9.c6 c6Var = (h9.c6) objBV4;
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar2) {
                objBV5 = h0.ct.M(0, bfVar);
            }
            final h9.cf cfVar = (h9.cf) objBV5;
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar2) {
                objBV6 = h0.ct.M(0, bfVar);
            }
            final h9.cf cfVar2 = (h9.cf) objBV6;
            final o6.h hVar = new o6.h(j93.d9.B(bsVarBF2, bfVar));
            if (str == null) {
                hVar = null;
            }
            Object objBV7 = bfVar.BV();
            if (objBV7 == bsVar2) {
                objBV7 = m1.x.P(sVar, new l4(c6Var, (byte) 2));
                bfVar.CQ(objBV7);
            }
            final j6.w wVar2 = (j6.w) objBV7;
            j6.w wVarC = n1.x.C(e4.dn.H(wVar, 1.0f), false, (p69.g) g51.r.C(bfVar, bfVar.L(strC9) | g51.r.D(i102, 1048576), new d56.b3(strC9, z11, (byte) 6)));
            long j30 = d5VarBJ.B;
            j93.b4.B.getClass();
            j6.w wVarK = d5.t.K(wVarC, j30, j93.b3.L);
            boolean zL = bfVar.L(dlVarB0) | g51.r.D(iJ3, 4);
            Object objBV8 = bfVar.BV();
            if (zL || objBV8 == bsVar2) {
                objBV8 = new d1(c6Var, str, dlVarB0, cfVar2, cfVar);
                bfVar.CQ(objBV8);
            }
            g51.h.B(bfVar, wVarK, (m1.c7) objBV8);
            float fB = j93.d9.B(bsVarBF2, bfVar) + 16.0f + 0.0f;
            float f22 = 4.0f;
            if (!z14) {
                f22 = 16.0f;
                if (list3.isEmpty()) {
                    f22 = 0.0f;
                }
            }
            e4.d3 d3Var = new e4.d3(12.0f, 12.0f, 12.0f, 12.0f);
            if (z14) {
                bfVar.CD(-1811906111);
                bfVar.Z(false);
                f = 0.0f;
            } else if (list3.isEmpty()) {
                bfVar.CD(-1811900327);
                bfVar.Z(false);
                f = 12.0f;
            } else {
                bfVar.CD(-1811901998);
                f = ((o6.h) h0.ct.BB(0.0f, new o6.h((16.0f - g86.b9.F(g86.b6.H, bfVar, 6)) + 0.0f))).CF;
                bfVar.Z(false);
            }
            e4.d3 d3VarD = e4.q.D(0.0f, 12.0f, 0.0f, f, 5);
            final g98.d dVar2 = dVar;
            final int i115 = i24;
            final long j60 = j;
            final p69.j jVar2 = jVar;
            i9.d dVarG = i9.k.G(696833109, new p69.k() { // from class: e36.cw
                @Override // p69.k
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    h9.m mVar2 = (h9.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                        g51.h.B(bfVar2, m1.x.P(j6.s.CF, (p69.k) g51.r.C(bfVar2, false, new cr(c6Var, cfVar, (byte) 0))), e4.dc.B(e4.q.B, j6.c.JZ, bfVar2, 48));
                        g98.d dVar3 = dVar2;
                        g98.d dVarF = null;
                        if (dVar3 != null) {
                            dVarF = g98.b3.F(dVar3, i115 == 3);
                        }
                        bfVar2.CD(-1883062783);
                        final d5 d5Var = d5VarBJ;
                        long j68 = d5Var.C;
                        if (j68 == 16) {
                            j68 = ((k3.b1) bfVar2.Q(h0.bw.B)).B;
                        }
                        bfVar2.Z(false);
                        final String str4 = str;
                        final j6.w wVar3 = wVar2;
                        final n4.bs bsVar3 = bsVarBF2;
                        final n4.l lVar = lVarBQ;
                        final boolean z15 = z14;
                        final j6.w wVar4 = wVarD;
                        final long j90 = j60;
                        final n4.bs bsVar4 = bsVarBF;
                        final p69.j jVar3 = jVar2;
                        final h9.cf cfVar3 = cfVar2;
                        final h9.dq dqVar3 = dqVar2;
                        j77.b8.G(e4.dh.B, dVarF, j68, hVar, i9.k.G(-559515977, new p69.k() { // from class: e36.cs
                            @Override // p69.k
                            public final Object invoke(Object obj5, Object obj6, Object obj7) {
                                e4.dg dgVar = (e4.dg) obj5;
                                h9.m mVar3 = (h9.m) obj6;
                                if (fc.S((Integer) obj7, mVar3, dgVar, mVar3)) {
                                    e4.m mVar4 = new e4.m(4.0f, true, new f62.bs((byte) 9));
                                    j6.w wVar5 = j6.s.CF;
                                    g51.h.B(mVar3, dgVar.C(wVar5, 1.0f, true), e4.b5.B(mVar4, j6.c.K1, mVar3, 6));
                                    String str5 = str4;
                                    d5 d5Var2 = d5Var;
                                    j6.w wVar6 = wVar3;
                                    if (str5 != null) {
                                        h9.bf bfVar3 = (h9.bf) mVar3;
                                        bfVar3.CD(146110892);
                                        fq.B(new n4.l(str5), bsVar3, n1.x.C(pg.D(e4.dn.H(m1.x.P(wVar5, (p69.k) g51.r.C(mVar3, false, new ct(cfVar3, (byte) 0))), 1.0f).TS(wVar6), mVar3, 0), false, (p69.g) g51.r.C(mVar3, false, new e33.b2((byte) 16))), d5Var2.C, null, mVar3, 0, 16);
                                        bfVar3.Z(false);
                                    } else {
                                        h9.bf bfVar4 = (h9.bf) mVar3;
                                        bfVar4.CD(147075829);
                                        bfVar4.Z(false);
                                    }
                                    n4.l lVar2 = lVar;
                                    if (lVar2 != null) {
                                        h9.bf bfVar5 = (h9.bf) mVar3;
                                        bfVar5.CD(147172890);
                                        boolean z16 = true;
                                        if (str5 == null || ((Boolean) dqVar3.getValue()).booleanValue() || lVar2.H(0, lVar2.CG.length())) {
                                            bfVar5.CD(147494783);
                                            bfVar5.Z(false);
                                        } else {
                                            bfVar5.CD(-549428224);
                                            z16 = bfVar5.Q(m4.cm.N) == o6.r.CG;
                                            bfVar5.Z(false);
                                        }
                                        if (!z16) {
                                            wVar6 = wVar5;
                                        }
                                        if (!z15) {
                                            wVar5 = wVar4;
                                        }
                                        k51.l.K(lVar2, wVar6.TS(wVar5), j90, bsVar4, null, null, mVar3, 0, 48);
                                        bfVar5.Z(false);
                                    } else {
                                        h9.bf bfVar6 = (h9.bf) mVar3;
                                        bfVar6.CD(148121397);
                                        bfVar6.Z(false);
                                    }
                                    p69.j jVar4 = jVar3;
                                    if (jVar4 != null) {
                                        h9.bf bfVar7 = (h9.bf) mVar3;
                                        bfVar7.CD(-549409374);
                                        h9.j.C(e8.l.L(d5Var2.D, h0.bw.B), jVar4, mVar3, 8);
                                        bfVar7.Z(false);
                                    } else {
                                        h9.bf bfVar8 = (h9.bf) mVar3;
                                        bfVar8.CD(148260277);
                                        bfVar8.Z(false);
                                    }
                                    ((h9.bf) mVar3).Z(true);
                                } else {
                                    ((h9.bf) mVar3).C4();
                                }
                                return p51.b2.B;
                            }
                        }, bfVar2), bfVar2, 24582, 0);
                        bfVar2.Z(true);
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar);
            final boolean z15 = z14;
            final List list6 = list;
            final List list7 = list3;
            final int i116 = i;
            nh.B1(fB, dVarG, null, d3Var, d3VarD, 16.0f, 0.0f, 0.0f, f22, dlVarB0, dlVarB1, i9.k.G(-58748404, new p69.k() { // from class: e36.cx
                @Override // p69.k
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    h9.m mVar2 = (h9.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                        e4.m mVar3 = new e4.m(16.0f, true, new f62.bs((byte) 9));
                        j6.w wVar3 = j6.s.CF;
                        g51.h.B(bfVar2, e4.dn.H(wVar3, 1.0f), e4.b5.B(mVar3, j6.c.K1, bfVar2, 6));
                        boolean z16 = z15;
                        j6.w wVar4 = wVar2;
                        if (z16) {
                            bfVar2.CD(1939517848);
                            n4.l lVarBQ2 = dm.BQ(null, list6, vVarB0, list5);
                            if (lVarBQ2 == null) {
                                bfVar2.CD(-4488855);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(-4488854);
                                k51.l.K(lVarBQ2, wVar4.TS(wVarD), j60, bsVarBF, null, null, bfVar2, 0, 48);
                                bfVar2.Z(false);
                            }
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-4342100);
                            bfVar2.Z(false);
                        }
                        List list8 = list7;
                        if (list8.isEmpty()) {
                            bfVar2.CD(-2852116);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-4085079);
                            i9.d dVarG2 = i9.k.G(-1805690209, new kj(list8, (byte) 5), bfVar2);
                            if (((Boolean) dqVar.getValue()).booleanValue()) {
                                wVar3 = wVar4;
                            }
                            g51.h.B(bfVar2, wVar3, e4.z.D(j6.c.CF, false));
                            if (fn.X(i116) != 0) {
                                bfVar2.CD(46232980);
                                g86.cl.F(null, 8.0f, false, false, null, 0, 0.0f, false, null, dVarG2, bfVar2, 48, 6, 1021);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(46227949);
                                g86.cl.G(null, 8.0f, false, false, 0, dVarG2, bfVar2, 196656, 29);
                                bfVar2.Z(false);
                            }
                            bfVar2.Z(true);
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(true);
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 199728, 48, 196);
            g51.h.B(bfVar, sVar, e4.z.D(j6.c.CF, false));
            if (z8) {
                bfVar.CD(2095734462);
                int i117 = i102 << 3;
                L(bVar2, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, false, new e33.b2((byte) 17))), str3, d5VarBJ.D, z10, bool, g86.b7.H, bfVar, ((iJ3 >> 6) & 14) | 1572864 | (i102 & 896) | (57344 & i117) | (i117 & 458752), 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(2096347177);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
            list3 = list2;
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final List list8 = list3;
            ctVarB5.F = new p69.j() { // from class: e36.cz
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iC2 = h9.j.C2(i39 | 1);
                    int iC3 = h9.j.C2(i100);
                    dm.B5(str, bVar, bVar2, wVar, dVar, str2, z, list, jVar, list8, i, z8, str3, z10, bool, i24, z11, z12, (h9.m) obj2, iC2, iC3, i101);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    public static final void B6(final d14.h hVar, final int i, final dt dtVar, final c68.b1 b1Var, final String str, h9.m mVar, final int i24, final int i39) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1509241696);
        int iF = g51.d.F(bfVar, hVar, i24, i24);
        if ((i24 & 48) == 0) {
            iF |= bfVar.J(fn.X(i)) ? 32 : 16;
        }
        int iCN = g51.d.CN(bfVar, str, i24, i39, g51.d.HF(bfVar, b1Var, i24, g51.d.HB(bfVar, dtVar, i24, iF)));
        if (g51.d.J8(bfVar, iCN)) {
            if ((i39 & 16) != 0) {
                str = null;
            }
            d14.b bVarB39 = hVar != null ? dtVar.B39(hVar, i, b1Var) : null;
            if (bVarB39 != null) {
                bfVar.CD(2102082917);
                B1(bVarB39, i, dtVar, b1Var, null, null, str, null, false, bfVar, (iCN & 8176) | ((iCN << 6) & 3670016), 432);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: e36.d9
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i100 = i24;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i100 | 1);
                                dm.B6(hVar, i, dtVar, b1Var, str, (h9.m) obj, iC2, i39);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i100 | 1);
                                dm.B6(hVar, i, dtVar, b1Var, str, (h9.m) obj, iC3, i39);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(2102172290);
                bfVar.Z(false);
                int iOrdinal = dtVar.JX.ordinal();
                if (iOrdinal == 1 || iOrdinal == 2) {
                    bfVar.CD(-1317657820);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1317655760);
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14275c, bfVar);
                    g86.b6 b6Var = g86.b6.H;
                    if ((iCN & 7168) != 2048) {
                        z = false;
                        if ((iCN & 4096) != 0 && bfVar.N(b1Var)) {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                    boolean zD = z | g51.r.D(iCN, 32);
                    boolean z8 = true;
                    if ((iCN & 896) != 256 && ((iCN & 512) == 0 || !bfVar.N(dtVar))) {
                        z8 = false;
                    }
                    g86.w.C(strS, null, false, null, g86.br.CH, b6Var, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar, z8 | zD, new k0((Object) b1Var, i, (Object) dtVar, (byte) 10)), bfVar, 221184, 0, 8142);
                    bfVar.Z(false);
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: e36.d9
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i100 = i24;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            dm.B6(hVar, i, dtVar, b1Var, str, (h9.m) obj, iC2, i39);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i100 | 1);
                            dm.B6(hVar, i, dtVar, b1Var, str, (h9.m) obj, iC3, i39);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x029c  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:63:0x016a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0210  */
    /* JADX WARN: Code duplicated, block: B:9:0x0062  */
    public static final void B7(final c92.b7 b7Var, final dt dtVar, final c68.b1 b1Var, final p69.b bVar, final bg bgVar, final p69.g gVar, final c7 c7Var, p69.b bVar2, final p69.b bVar3, p69.b bVar4, long j, h9.m mVar, int i, int i24) {
        boolean z;
        d14.n nVar;
        List list;
        d14.f fVar;
        d14.f fVar2;
        d14.n nVar2;
        boolean z8;
        final d14.n nVar3;
        final d14.b bVar5;
        d14.f fVar3;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1489231997);
        int iH3 = g51.d.H3(bfVar, bVar4, i, 1024, g51.d.GZ(bfVar, bVar3, i, 1024, g51.d.GW(bfVar, bVar2, i, 1024, g51.d.DM(bfVar, c7Var, i, 1024, g51.d.GP(bfVar, gVar, i, 1024, g51.d.CN(bfVar, bgVar, i, 1024, g51.d.GH(bfVar, bVar, i, 1024, g51.d.HB(bfVar, b1Var, i, g51.d.H7(bfVar, dtVar, i, g51.d.H4(bfVar, b7Var, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | 2;
        }
        if ((306783379 & iH3) == 306783378) {
            z = (i39 & 3) != 2;
        }
        if (bfVar.C1(z, iH3 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                j = ((g62.c) g17.b.C(g62.c.class, bfVar)).D();
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            final d14.h hVarCD = b7Var.CD();
            final int iBK = BK(b7Var);
            ArrayList arrayList = new ArrayList();
            p52.d dVar = new p52.d(d14.f.CP, (byte) 0);
            while (dVar.hasNext()) {
                Object next = dVar.next();
                if (dt.B41(dtVar, (d14.f) next, BF(iBK), b1Var, null, null, 56) != null) {
                    arrayList.add(next);
                }
            }
            boolean zL = bfVar.L(hVarCD) | bfVar.L(arrayList);
            Object objBV = bfVar.BV();
            d14.l lVar = d14.l.CF;
            h9.bs bsVar = h9.l.B;
            Object obj = objBV;
            if (zL || objBV == bsVar) {
                ArrayList arrayList2 = null;
                if (hVarCD != null) {
                    d14.b bVar6 = hVarCD.D;
                    if (bVar6 != null && (nVar = bVar6.J) != null) {
                        if (nVar.F != lVar) {
                            nVar = null;
                        }
                        if (nVar != null && (list = nVar.G) != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : list) {
                                d14.j jVar = (d14.j) obj2;
                                if (!p79.x.D1(jVar.C.B) && arrayList.contains(jVar.C.C)) {
                                    arrayList3.add(obj2);
                                }
                            }
                            HashSet hashSet = new HashSet();
                            arrayList2 = new ArrayList();
                            int size = arrayList3.size();
                            int i100 = 0;
                            while (i100 < size) {
                                Object obj3 = arrayList3.get(i100);
                                i100++;
                                if (hashSet.add(((d14.j) obj3).B)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            if (arrayList2.size() < 2 || arrayList2.isEmpty()) {
                                arrayList2 = null;
                                break;
                            }
                            int size2 = arrayList2.size();
                            int i101 = 0;
                            do {
                                if (i101 >= size2) {
                                    arrayList2 = null;
                                    break;
                                }
                                Object obj4 = arrayList2.get(i101);
                                i101++;
                                fVar = ((d14.j) obj4).C.C;
                                d14.b bVar7 = hVarCD.D;
                                fVar2 = null;
                                if (bVar7 != null) {
                                    fVar2 = bVar7.C;
                                }
                            } while (fVar != fVar2);
                        } else {
                            arrayList2 = null;
                            break;
                        }
                    } else {
                        arrayList2 = null;
                        break;
                    }
                }
                bfVar.CQ(arrayList2);
                obj = arrayList2;
            }
            final List list2 = (List) obj;
            boolean zL2 = bfVar.L(hVarCD) | bfVar.L(arrayList);
            Object objBV2 = bfVar.BV();
            Object obj5 = objBV2;
            if (zL2 || objBV2 == bsVar) {
                d14.n nVar4 = null;
                if (hVarCD != null) {
                    d14.b bVar8 = hVarCD.D;
                    if (bVar8 == null) {
                        nVar4 = null;
                    } else {
                        if (bVar8.C == d14.f.CK) {
                            bVar8 = null;
                        }
                        if (bVar8 == null || (nVar2 = bVar8.J) == null) {
                            nVar4 = null;
                        } else {
                            if (nVar2.F == lVar || p79.x.D1(nVar2.B)) {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                List list3 = nVar2.G;
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj6 : list3) {
                                    d14.j jVar2 = (d14.j) obj6;
                                    if (!p79.x.D1(jVar2.C.B) && arrayList.contains(jVar2.C.C)) {
                                        arrayList4.add(obj6);
                                    }
                                }
                                HashSet hashSet2 = new HashSet();
                                ArrayList arrayList5 = new ArrayList();
                                int size3 = arrayList4.size();
                                int i102 = 0;
                                while (i102 < size3) {
                                    Object obj7 = arrayList4.get(i102);
                                    i102++;
                                    if (hashSet2.add(((d14.j) obj7).B)) {
                                        arrayList5.add(obj7);
                                    }
                                }
                                d14.n nVar5 = new d14.n(nVar2.B, nVar2.C, nVar2.D, nVar2.F, arrayList5);
                                int size4 = nVar5.G.size();
                                nVar4 = nVar5;
                                if (size4 < 2) {
                                    nVar4 = null;
                                }
                            } else {
                                nVar4 = null;
                            }
                        }
                    }
                }
                bfVar.CQ(nVar4);
                obj5 = nVar4;
            }
            final d14.n nVar6 = (d14.n) obj5;
            final List list4 = null;
            if (list2 != null && !((Boolean) bVar3.invoke()).booleanValue() && hVarCD != null) {
                ArrayList arrayList6 = new ArrayList();
                for (Object obj8 : list2) {
                    d14.f fVar4 = ((d14.j) obj8).C.C;
                    d14.b bVar9 = hVarCD.D;
                    if (fVar4 != (bVar9 != null ? bVar9.C : null)) {
                        arrayList6.add(obj8);
                    }
                }
                if (arrayList6.isEmpty()) {
                    list4 = list2;
                    break;
                }
                int size5 = arrayList6.size();
                int i103 = 0;
                while (true) {
                    if (i103 >= size5) {
                        list4 = list2;
                        break;
                    }
                    Object obj9 = arrayList6.get(i103);
                    i103++;
                    int iOrdinal = ((d14.j) obj9).C.C.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1 && dtVar.K4 == null) {
                            break;
                        }
                    } else {
                        if (dtVar.K3 == null) {
                            break;
                        }
                    }
                }
            }
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.BH(null);
                bfVar.CQ(objBV3);
            }
            final h9.c6 c6Var = (h9.c6) objBV3;
            if (nVar6 != null) {
                z8 = ((Boolean) bVar4.invoke()).booleanValue();
            }
            if (nVar6 == null || z8) {
                nVar3 = null;
            } else {
                nVar3 = nVar6;
                if (((t1) c6Var.getValue()) == null && ((Boolean) bVar2.invoke()).booleanValue()) {
                    nVar3 = null;
                }
            }
            h9.j.L(bfVar, Boolean.valueOf(z8), (p69.j) g51.r.C(bfVar, bfVar.M(z8), new bn4(z8, c6Var, (byte) 6)));
            if (hVarCD != null) {
                bfVar.CD(-1299144120);
                boolean z11 = dtVar.K2 != null;
                if (arrayList.contains(d14.f.CG)) {
                    z10 = nVar6 == null;
                }
                J(hVarCD, iBK, b1Var, z11, z10, bfVar, iH3 & 896);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1298993243);
                bfVar.Z(false);
            }
            final String strBH = BH(b7Var, bfVar);
            final i9.d dVarG = i9.k.G(-1002372693, new e05.j((Object) b7Var, j, (byte) 1), bfVar);
            final long j30 = j;
            final i9.d dVarG2 = i9.k.G(2087321997, new p69.j() { // from class: e36.d8
                /* JADX WARN: Code duplicated, block: B:37:0x00db  */
                /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
                /* JADX WARN: Code duplicated, block: B:59:0x00ff A[EDGE_INSN: B:59:0x00ff->B:44:0x00ff BREAK  A[LOOP:1: B:38:0x00e1->B:62:0x00e1], SYNTHETIC] */
                @Override // p69.j
                public final Object invoke(Object obj10, Object obj11) {
                    String strC;
                    d14.b bVar10;
                    d14.n nVar7;
                    Iterator it;
                    Object next2;
                    d14.j jVar3;
                    d14.b bVar11;
                    Object next3;
                    List list5;
                    h9.m mVar2 = (h9.m) obj10;
                    if (g51.d.J9(mVar2, ((Integer) obj11).intValue())) {
                        d14.n nVar8 = nVar3;
                        int i104 = iBK;
                        dt dtVar2 = dtVar;
                        c68.b1 b1Var2 = b1Var;
                        if (nVar8 != null) {
                            h9.bf bfVar2 = (h9.bf) mVar2;
                            bfVar2.CD(166713686);
                            h9.c6 c6Var2 = c6Var;
                            dm.P(b7Var, nVar8, (t1) c6Var2.getValue(), (p69.g) g51.r.C(bfVar2, false, new e12.d(c6Var2, (byte) 15)), i104, dtVar2, b1Var2, j30, bfVar2, 3072);
                            bfVar2.Z(false);
                        } else {
                            d14.h hVar = hVarCD;
                            if (hVar == null || (list5 = list4) == null) {
                                bg bgVar2 = bgVar;
                                if (bgVar2 != null) {
                                    h9.bf bfVar3 = (h9.bf) mVar2;
                                    bfVar3.CD(166723460);
                                    p69.g gVar2 = gVar;
                                    dm.B3(bgVar2, (p69.b) g51.r.C(bfVar3, bfVar3.L(gVar2) | bfVar3.L(bgVar2), new dd(gVar2, bgVar2, (byte) 0)), bfVar3, 0);
                                    bfVar3.Z(false);
                                } else {
                                    h9.bf bfVar4 = (h9.bf) mVar2;
                                    bfVar4.CD(166727073);
                                    if (nVar6 != null) {
                                        strC = e19.cr.H(i104).concat("_options");
                                    } else {
                                        String str = null;
                                        if (hVar != null && (bVar10 = hVar.D) != null && (nVar7 = bVar10.J) != null) {
                                            if (nVar7.F != d14.l.CF) {
                                                nVar7 = null;
                                            }
                                            if (nVar7 != null) {
                                                List list6 = list2;
                                                if (list6 != null) {
                                                    Iterator it2 = list6.iterator();
                                                    do {
                                                        next3 = null;
                                                        if (!it2.hasNext()) {
                                                            break;
                                                        }
                                                        next3 = it2.next();
                                                    } while (((d14.j) next3).C.C != bVar10.C);
                                                    jVar3 = (d14.j) next3;
                                                    if (jVar3 == null) {
                                                        it = nVar7.G.iterator();
                                                        while (true) {
                                                            next2 = null;
                                                            if (it.hasNext()) {
                                                                break;
                                                            }
                                                            next2 = it.next();
                                                            bVar11 = ((d14.j) next2).C;
                                                            if (bVar11.C != bVar10.C && !p79.x.D1(bVar11.B)) {
                                                                break;
                                                            }
                                                        }
                                                        jVar3 = (d14.j) next2;
                                                    }
                                                } else {
                                                    it = nVar7.G.iterator();
                                                    while (true) {
                                                        next2 = null;
                                                        if (it.hasNext()) {
                                                            break;
                                                            break;
                                                        }
                                                        next2 = it.next();
                                                        bVar11 = ((d14.j) next2).C;
                                                        if (bVar11.C != bVar10.C) {
                                                        }
                                                    }
                                                    jVar3 = (d14.j) next2;
                                                }
                                                str = jVar3 != null ? jVar3.B : null;
                                                if (str == null) {
                                                    str = "";
                                                }
                                            }
                                        }
                                        strC = null;
                                        if (str != null) {
                                            strC = e19.cr.C(i104, str);
                                        }
                                    }
                                    dm.B6(hVar, i104, dtVar2, b1Var2, strC, bfVar4, 0, 0);
                                    bfVar4.Z(false);
                                }
                            } else {
                                h9.bf bfVar5 = (h9.bf) mVar2;
                                bfVar5.CD(166719616);
                                dm.B4(hVar, list5, i104, dtVar2, b1Var2, bVar3, bfVar5, 0);
                                bfVar5.Z(false);
                            }
                        }
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar);
            if (hVarCD == null || (bVar5 = hVarCD.D) == null || list2 != null || nVar6 != null || (fVar3 = bVar5.C) != d14.f.CF || !arrayList.contains(fVar3)) {
                bVar5 = null;
            }
            final List list5 = list4;
            final long j60 = j;
            j77.b8.D(null, 0L, i9.k.G(412232826, new p69.k() { // from class: e36.db
                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // p69.k
                public final Object invoke(Object obj10, Object obj11, Object obj12) {
                    e4.dg dgVar = (e4.dg) obj10;
                    h9.m mVar2 = (h9.m) obj11;
                    if (fc.S((Integer) obj12, mVar2, dgVar, mVar2)) {
                        d14.b bVar10 = bVar5;
                        c7 c7Var2 = c7Var;
                        if (bVar10 == null) {
                            if (c7Var2 == null) {
                                c7Var2 = null;
                            } else if (!(c7Var2 instanceof c3) && (c7Var2 instanceof bq)) {
                                bq bqVar = (bq) c7Var2;
                                boolean z12 = bqVar.J;
                                boolean z13 = bqVar.F;
                                if (z12) {
                                    c7Var2 = z13 ? dm.B : dm.C;
                                } else if (z13) {
                                    c7Var2 = c3.CH;
                                } else {
                                    c7Var2 = null;
                                }
                            }
                        }
                        c2.G(c7Var2, b7Var, j60, dgVar.C(j6.s.CF, 1.0f, true), i9.k.G(2026600427, new df(bVar10, list5, strBH, bVar, dVarG2, dVarG, iBK, dtVar, b1Var), mVar2), mVar2, 24576);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 384, 3);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dc(b7Var, dtVar, b1Var, bVar, bgVar, gVar, c7Var, bVar2, bVar3, bVar4, j, i, i24);
        }
    }

    public static final void B8(String str, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-956924963);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            bm bmVar = (bm) bfVar.Q(bp.B);
            h9.c6 c6VarBS = h9.j.BS(str, bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(bVar, bfVar);
            h9.c6 c6VarBS3 = h9.j.BS(bVar2, bfVar);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.N(bmVar) | bfVar.L(c6VarBS2) | bfVar.L(hVarBJ) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS), new d51.b9(bmVar, c6VarBS2, hVarBJ, c6VarBS3, c6VarBS, (byte) 8)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d44.s(str, bVar, bVar2, i, (byte) 3);
        }
    }

    public static final void B9(String str, List list, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-959519837);
        int iGM = g51.d.GM(bfVar, bVar4, i, g51.d.GJ(bfVar, bVar3, i, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, list, i, g51.d.F(bfVar, str, i, i))))));
        if (g51.d.J5(bfVar, iGM)) {
            int i24 = iGM >> 6;
            B8(str, bVar2, bVar3, bfVar, (iGM & 14) | (i24 & 112) | (i24 & 896));
            B5(null, bVar, bVar4, null, null, str, true, null, null, list, 2, false, null, false, null, 0, false, false, bfVar, ((iGM >> 3) & 112) | 1572870 | ((iGM >> 9) & 896) | ((iGM << 15) & 458752) | ((iGM << 24) & 1879048192), 1572870, 194968);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.ch(str, list, bVar, bVar2, bVar3, bVar4, i);
        }
    }

    public static final void BB(String str, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-491026899);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, str, i, i))) {
            f04.f2.H(null, null, 2, i9.k.G(-1847380453, new g8(str, (byte) 13), bfVar), bfVar, 3456, 3);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d56.c3(str, i, (byte) 7);
        }
    }

    public static final void BC(ds dsVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1117768067);
        int iF = g51.d.F(bfVar, dsVar, i, i);
        if (g51.d.J9(bfVar, iF)) {
            f07.bs.F((p69.g) g51.r.C(bfVar, g51.r.D(iF, 4), new z7(dsVar, (byte) 17)), bfVar);
            k34.b bVar = (k34.b) bfVar.Q(k34.c.B);
            int iOrdinal = bVar.ordinal();
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f140be8;
            if (iOrdinal != 0) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f142288;
            }
            n4.l lVarB = f0.B(new g35.l(i24), bfVar, 0);
            p69.b bVar2 = dsVar.B;
            if (bVar2 != null) {
                bfVar.CD(547333386);
                boolean zL = bfVar.L(lVarB) | bfVar.L(bVar2);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    Map mapSingletonMap = Collections.singletonMap("new_project", bVar2);
                    mapSingletonMap.getClass();
                    objBV = gq.G(lVarB, mapSingletonMap, gq.B);
                    bfVar.CQ(objBV);
                }
                lVarB = (n4.l) objBV;
            } else {
                bfVar.CD(433300747);
            }
            bfVar.Z(false);
            j77.b8.D(null, 0L, i9.k.G(-313518234, new d65.b1((Object) dsVar, (Object) bVar2, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1417cc, bfVar), (Object) lVarB, (Object) bVar, (byte) 16), bfVar), bfVar, 384, 3);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fs(dsVar, i, (byte) 16);
        }
    }

    public static final void BD(d14.h hVar, g66.b7 b7Var, c68.b1 b1Var, p69.b bVar, int i, p69.b bVar2, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1049115607);
        int iF = g51.d.F(bfVar, hVar, i24, i24);
        if ((i24 & 48) == 0) {
            iF |= bfVar.J(b7Var.ordinal()) ? 32 : 16;
        }
        int iGF = g51.d.GF(bfVar, bVar, i24, g51.d.HB(bfVar, b1Var, i24, iF));
        if ((i24 & 24576) == 0) {
            iGF |= bfVar.J(fn.X(i)) ? 16384 : 8192;
        }
        int iGP = g51.d.GP(bfVar, bVar2, i24, 0, iGF);
        if (g51.d.J5(bfVar, iGP)) {
            B6(hVar, i, new dt(b7Var, bVar, null, bVar2, null, null, null, 500), b1Var, null, bfVar, ((iGP << 3) & 7168) | (iGP & 14) | ((iGP >> 9) & 112), 16);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new l7(hVar, b7Var, b1Var, bVar, i, bVar2, i24);
        }
    }

    public static final vh BF(int i) {
        int iX = fn.X(i);
        if (iX == 0) {
            return vh.APPROACHING_LIMIT_NOTICE;
        }
        if (iX == 1) {
            return vh.CREDITS_EXCEEDED_NOTICE;
        }
        if (iX != 2) {
            return null;
        }
        return vh.WITHIN_LIMIT_NOTICE;
    }

    public static final String BG(c92.b7 b7Var, long j, h9.m mVar, int i, int i24) {
        String str;
        if ((i24 & 2) != 0) {
            j = ((g62.c) g17.b.C(g62.c.class, mVar)).D();
        }
        p80.n nVarG = c92.bb.G(b7Var);
        d14.h hVarCD = b7Var.CD();
        if (hVarCD != null && (str = hVarCD.C) != null) {
            return str;
        }
        if (nVarG != null) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(1245307147);
            String strBM = BM(nVarG, j, bfVar, i & 112, 0);
            bfVar.Z(false);
            return strBM;
        }
        if (b7Var.N0() == null && (b7Var instanceof c92.b6) && p70.q.H(((c92.b6) b7Var).C, Boolean.TRUE)) {
            h9.bf bfVar2 = (h9.bf) mVar;
            return d37.b5.Q(bfVar2, 1245311967, R.string._0_resource_name_obfuscated_res_0x7f141b46, bfVar2, false);
        }
        h9.bf bfVar3 = (h9.bf) mVar;
        return d37.b5.Q(bfVar3, 1245314331, R.string._0_resource_name_obfuscated_res_0x7f141b45, bfVar3, false);
    }

    public static final String BH(c92.b7 b7Var, h9.m mVar) {
        String strQ;
        d14.h hVarCD = b7Var.CD();
        String str = hVarCD != null ? hVarCD.B : null;
        h9.bf bfVar = (h9.bf) mVar;
        if (str != null) {
            bfVar.CD(1513348611);
            bfVar.Z(false);
            return str;
        }
        bfVar.CD(1513349448);
        if (b7Var instanceof c92.b5) {
            bfVar.CD(1408745610);
            Integer num = ((c92.b5) b7Var).C;
            if (num == null || num.intValue() <= 0) {
                num = null;
            }
            if (num == null) {
                bfVar.CD(1408782406);
                bfVar.Z(false);
                strQ = null;
            } else {
                bfVar.CD(1408782407);
                int iIntValue = num.intValue();
                strQ = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f12016d, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, bfVar);
                bfVar.Z(false);
            }
            if (strQ == null) {
                strQ = d37.b5.Q(bfVar, 1430920913, R.string._0_resource_name_obfuscated_res_0x7f141b40, bfVar, false);
            } else {
                bfVar.CD(1430916728);
                bfVar.Z(false);
            }
            bfVar.Z(false);
        } else {
            bfVar.CD(1430923691);
            boolean zH = p70.q.H(((c92.b6) b7Var).C, Boolean.TRUE);
            int i = R.string._0_resource_name_obfuscated_res_0x7f141b42;
            int i24 = 1409067173;
            if (zH) {
                i = R.string._0_resource_name_obfuscated_res_0x7f141b41;
                i24 = 1408994943;
            }
            strQ = d37.b5.Q(bfVar, i24, i, bfVar, false);
            bfVar.Z(false);
        }
        bfVar.Z(false);
        return strQ;
    }

    public static final d5 BJ(int i, h9.m mVar) {
        long jB6;
        int iX = fn.X(i);
        if (iX != 0) {
            if (iX != 1) {
                h9.bf bfVar = (h9.bf) mVar;
                bfVar.CD(288921204);
                j93.b3 b3Var = j93.b4.B;
                d5 d5Var = new d5(j93.b4.B(bfVar).B.DL(), j93.b4.B(bfVar).B.M(), j93.b4.B(bfVar).B.M());
                bfVar.Z(false);
                return d5Var;
            }
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(288914103);
            j93.b3 b3Var2 = j93.b4.B;
            d5 d5Var2 = new d5(j93.b4.B(bfVar2).B.D7(), j93.b4.B(bfVar2).B.CG(), j93.b4.B(bfVar2).B.CG());
            bfVar2.Z(false);
            return d5Var2;
        }
        h9.bf bfVar3 = (h9.bf) mVar;
        bfVar3.CD(288904921);
        if (((Boolean) bfVar3.Q(g99.h.B)).booleanValue()) {
            bfVar3.CD(288908044);
            jB6 = f04.dp.B6(bfVar3);
        } else {
            bfVar3.CD(288909108);
            j93.b3 b3Var3 = j93.b4.B;
            jB6 = j93.b4.B(bfVar3).CB;
        }
        bfVar3.Z(false);
        long jB = k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0);
        j93.b3 b3Var4 = j93.b4.B;
        d5 d5Var3 = new d5(jB6, jB, j93.b4.B(bfVar3).B.BQ());
        bfVar3.Z(false);
        return d5Var3;
    }

    public static final int BK(c92.b7 b7Var) {
        boolean z;
        c92.x xVar;
        c92.bk bkVarN0 = b7Var.N0();
        if (bkVarN0 == null || (xVar = bkVarN0.B) == null) {
            z = b7Var instanceof c92.b6;
        } else {
            z = false;
            if (xVar == c92.x.CF) {
                z = true;
            }
        }
        return z ? 2 : 1;
    }

    public static final dn BL(p80.n nVar, long j, h9.m mVar) {
        k55.b2 b2VarCH = f6.CH(mVar);
        k55.j jVarBV = j78.k.BV(mVar, 0, 1);
        q02.b3 b3VarF = jVarBV.F();
        q02.z zVarBD = kb.BD(nVar, b3VarF);
        LocalDateTime localDateTime = zVarBD.CF;
        p80.n nVar2 = p80.n.CH;
        q02.s sVarB = kb.BD(p80.h.B(j), b3VarF).B();
        boolean z = !zVarBD.B().equals(sVarB);
        DayOfWeek dayOfWeek = localDateTime.getDayOfWeek();
        dayOfWeek.getClass();
        String strC0 = f7.C0((q02.n) q02.n.CH.get(dayOfWeek.getValue() - 1), false, false, mVar, 0, 6);
        if (q02.t.B(sVarB, zVarBD.B()) >= 7) {
            strC0 = jVarBV.B(nVar, 10);
        }
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(zVarBD) | bfVar.M(z) | bfVar.L(b2VarCH) | bfVar.L(strC0);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new dn(z, strC0, b2VarCH.B(localDateTime.getHour(), localDateTime.getMinute()));
            bfVar.CQ(objBV);
        }
        return (dn) objBV;
    }

    public static final String BM(p80.n nVar, long j, h9.m mVar, int i, int i24) {
        if ((i24 & 2) != 0) {
            j = ((g62.c) g17.b.C(g62.c.class, mVar)).D();
        }
        dn dnVarBL = BL(nVar, j, mVar);
        if (dnVarBL.B) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(1330879087);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141b44, new Object[]{dnVarBL.C, dnVarBL.D}, bfVar);
            bfVar.Z(false);
            return strT;
        }
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CD(1330978814);
        String strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141b43, new Object[]{dnVarBL.D}, bfVar2);
        bfVar2.Z(false);
        return strT2;
    }

    public static final d5.b5 BN(h9.m mVar) {
        j93.b3 b3Var = j93.b4.B;
        return d5.t.B(2.0f, j93.b4.B(mVar).B.F());
    }

    public static final String BP(p80.n nVar, h9.m mVar, int i) {
        return g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1427a6, new Object[]{p79.x.DH(BM(nVar, ((g62.c) g17.b.C(g62.c.class, mVar)).D(), mVar, i & 126, 0), ".")}, mVar);
    }

    public static final n4.l BQ(n4.l lVar, List list, n4.v vVar, List list2) {
        if (list.isEmpty()) {
            return lVar;
        }
        n4.bp bpVar = gq.B;
        n4.h hVar = new n4.h();
        if (lVar != null) {
            hVar.L(lVar);
        }
        int i = 0;
        for (Object obj : list) {
            int i24 = i + 1;
            if (i < 0) {
                p52.v.B3();
                throw null;
            }
            d4 d4Var = (d4) obj;
            if (hVar.CF.length() > 0) {
                hVar.K(" ");
            }
            if (d4Var == null) {
                o80.k.X();
                return null;
            }
            int iQ = hVar.Q(d4Var instanceof d2 ? new n4.r(z7.d.R("description-link-", i), bpVar, (n4.v) list2.get(i)) : new n4.s(((d3) d4Var).C, bpVar, vVar));
            try {
                hVar.K(d4Var.L());
                hVar.P(iQ);
                i = i24;
            } catch (Throwable th) {
                hVar.P(iQ);
                throw th;
            }
        }
        return hVar.T();
    }

    public static final void C(String str, String str2, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1094008569);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))) {
            j77.b8.D(null, 0L, i9.k.G(-1395844042, new v(str, str2, bVar, (byte) 0), bfVar), bfVar, 384, 3);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new w(str, str2, bVar, i, (byte) 0);
        }
    }

    public static final void D(String str, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1422191137);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            g86.w.C(str, null, false, null, g86.br.CH, g86.b6.H, null, null, null, 0, null, null, null, bVar, bfVar, (iG7 & 14) | 221184, (iG7 << 6) & 7168, 8142);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d77.f6(str, bVar, i, (byte) 3);
        }
    }

    public static final void F(String str, g98.d dVar, String str2, List list, int i, j6.w wVar, p69.j jVar, h9.m mVar, int i24, int i39) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(607258469);
        int iHF = g51.d.HF(bfVar, list, i24, g51.d.BB(bfVar, str2, i24, g51.d.V(bfVar, dVar, i24, g51.d.F(bfVar, str, i24, i24))));
        if ((i24 & 24576) == 0) {
            iHF |= bfVar.J(fn.X(i)) ? 16384 : 8192;
        }
        if (g51.d.JD(bfVar, g51.d.GS(bfVar, jVar, i24, i39, g51.d.D5(bfVar, wVar, i24, i39, iHF)))) {
            if ((i39 & 64) != 0) {
                jVar = null;
            }
            g51.h.B(bfVar, e4.dn.H(wVar, 1.0f), e4.z.D(j6.c.CN, false));
            lv.C(new e4.d3(12.0f, 12.0f, 12.0f, 12.0f), null, i9.k.G(1461843182, new m(str, dVar, str2, jVar, list, i), bfVar), bfVar, 390, 2);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new n(str, dVar, str2, list, i, wVar, jVar, i24, i39);
        }
    }

    public static final void G(final d00.b5 b5Var, final p69.g gVar, final p69.g gVar2, final p69.g gVar3, final p69.b bVar, final j6.w wVar, final boolean z, final p69.g gVar4, h9.m mVar, final int i) {
        final byte b;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1573795105);
        int iGW = g51.d.GW(bfVar, gVar4, i, 32, g51.d.DN(bfVar, z, i, 32, g51.d.D5(bfVar, wVar, i, 32, g51.d.GJ(bfVar, bVar, i, g51.d.GF(bfVar, gVar3, i, g51.d.GB(bfVar, gVar2, i, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, b5Var, i, i))))))));
        if (g51.d.JB(bfVar, iGW)) {
            d00.bx bxVar = b5Var.G;
            d00.q qVar = bxVar instanceof d00.q ? (d00.q) bxVar : null;
            wVar = j6.s.CF;
            if (qVar == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b44 = 0;
                    ctVarB5.F = new p69.j() { // from class: e36.cn
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            switch (b56) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i24 | 1);
                                    dm.G(b5Var, gVar, gVar2, gVar3, bVar, wVar, z, gVar4, (h9.m) obj, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i24 | 1);
                                    dm.G(b5Var, gVar, gVar2, gVar3, bVar, wVar, z, gVar4, (h9.m) obj, iC3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i24 | 1);
                                    dm.G(b5Var, gVar, gVar2, gVar3, bVar, wVar, z, gVar4, (h9.m) obj, iC4);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            d00.c8 c8Var = b5Var.D;
            if (c8Var == null) {
                c8Var = d00.c8.CM;
            }
            final byte b56 = 0;
            int i24 = iGW >> 6;
            p69.g gVarBS = h02.bk.BS(b5Var, c8Var, bVar, null, null, null, (p69.b) g51.r.C(bfVar, g51.r.D(iGW, 2052), new p69.b() { // from class: e36.cp
                @Override // p69.b
                public final Object invoke() {
                    byte b78 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    d00.b5 b5Var2 = b5Var;
                    p69.g gVar5 = gVar3;
                    switch (b78) {
                        case 0:
                            gVar5.invoke(b5Var2.B);
                            break;
                        case 1:
                            gVar5.invoke(b5Var2.B);
                            break;
                        default:
                            gVar5.invoke(b5Var2.B);
                            break;
                    }
                    return b2Var;
                }
            }), bfVar, (iGW & 14) | (i24 & 896), 120);
            bm bmVar = (bm) bfVar.Q(bp.B);
            h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
            h9.j.L(bfVar, Boolean.valueOf(z), (p69.j) g51.r.C(bfVar, g51.r.D(iGW, 1048576) | bfVar.N(bmVar) | bfVar.L(c6VarBS) | g51.r.D(iGW, 4), new hw(z, (Object) bmVar, (Object) b5Var, c6VarBS, (byte) 11)));
            bfVar.CD(588637275);
            List list = qVar.F;
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            Iterator it = list.iterator();
            while (true) {
                b = 2;
                if (!it.hasNext()) {
                    break;
                }
                d00.bq bqVar = (d00.bq) it.next();
                String str = bqVar.C;
                d00.br brVar = bqVar.B;
                arrayList.add(new cm(str, brVar.ordinal() != 2 ? h02.g.C3(brVar) : g86.br.CH, (Boolean) null, (p69.b) g51.r.C(bfVar, bfVar.L(bqVar) | g51.r.D(iGW, 260) | g51.r.D(iGW, 8388608) | bfVar.L(gVarBS), new d77.bd(bqVar, gVar2, b5Var, gVar4, gVarBS, (byte) 23)), 12));
            }
            bfVar.Z(false);
            if (gVar4 != null && (qVar.B == null || qVar.C == null)) {
                final byte b78 = 1;
                if (arrayList.size() <= 1) {
                    bfVar.CD(1068513039);
                    String str2 = b5Var.B;
                    String str3 = qVar.B;
                    if (str3 == null) {
                        bfVar.CD(1068625073);
                        String str4 = qVar.C;
                        if (str4 == null) {
                            bfVar.CD(1068625072);
                            bfVar.Z(false);
                            str3 = null;
                        } else {
                            bfVar.CD(1068625073);
                            str3 = h95.w.J(str4, null, null, null, bfVar, 0, 14).CG;
                            bfVar.Z(false);
                        }
                    } else {
                        bfVar.CD(588659927);
                    }
                    bfVar.Z(false);
                    cm cmVar = (cm) p52.b2.C3(arrayList);
                    p69.b bVar2 = (p69.b) g51.r.C(bfVar, g51.r.D(iGW, 260), new p69.b() { // from class: e36.cp
                        @Override // p69.b
                        public final Object invoke() {
                            byte b710 = b78;
                            p51.b2 b2Var = p51.b2.B;
                            d00.b5 b5Var2 = b5Var;
                            p69.g gVar5 = gVar2;
                            switch (b710) {
                                case 0:
                                    gVar5.invoke(b5Var2.B);
                                    break;
                                case 1:
                                    gVar5.invoke(b5Var2.B);
                                    break;
                                default:
                                    gVar5.invoke(b5Var2.B);
                                    break;
                            }
                            return b2Var;
                        }
                    });
                    if (!qVar.B38()) {
                        bVar2 = null;
                    }
                    cl.B(new cc(str2, str3, null, cmVar, bVar2, (p69.b) g51.r.C(bfVar, false, new b0((byte) 12)), null, null, null, qVar.K.ordinal() == 0 ? 1 : 3, null, null, null, null, null, null, false, 2096576), g98.d.F.B(qVar.D), true, wVar, bfVar, (i24 & 7168) | 384);
                    bfVar.Z(false);
                    h9.ct ctVarB6 = bfVar.B5();
                    if (ctVarB6 != null) {
                        final byte b88 = 1;
                        ctVarB6.F = new p69.j() { // from class: e36.cn
                            @Override // p69.j
                            public final Object invoke(Object obj, Object obj2) {
                                byte b510 = b88;
                                p51.b2 b2Var = p51.b2.B;
                                int i210 = i;
                                switch (b510) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iC2 = h9.j.C2(i210 | 1);
                                        dm.G(b5Var, gVar, gVar2, gVar3, bVar, wVar, z, gVar4, (h9.m) obj, iC2);
                                        break;
                                    case 1:
                                        ((Integer) obj2).getClass();
                                        int iC3 = h9.j.C2(i210 | 1);
                                        dm.G(b5Var, gVar, gVar2, gVar3, bVar, wVar, z, gVar4, (h9.m) obj, iC3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iC4 = h9.j.C2(i210 | 1);
                                        dm.G(b5Var, gVar, gVar2, gVar3, bVar, wVar, z, gVar4, (h9.m) obj, iC4);
                                        break;
                                }
                                return b2Var;
                            }
                        };
                        return;
                    }
                    return;
                }
            }
            bfVar.CD(1069053121);
            bfVar.Z(false);
            B5(qVar.B, (p69.b) g51.r.C(bfVar, false, new b0((byte) 13)), (p69.b) g51.r.C(bfVar, g51.r.D(iGW, 260), new p69.b() { // from class: e36.cp
                @Override // p69.b
                public final Object invoke() {
                    byte b710 = b;
                    p51.b2 b2Var = p51.b2.B;
                    d00.b5 b5Var2 = b5Var;
                    p69.g gVar5 = gVar2;
                    switch (b710) {
                        case 0:
                            gVar5.invoke(b5Var2.B);
                            break;
                        case 1:
                            gVar5.invoke(b5Var2.B);
                            break;
                        default:
                            gVar5.invoke(b5Var2.B);
                            break;
                    }
                    return b2Var;
                }
            }), wVar, g98.d.F.B(qVar.D), qVar.C, false, null, null, arrayList, 0, qVar.B38(), null, false, null, qVar.K.ordinal() == 0 ? 1 : 3, false, false, bfVar, (i24 & 7168) | 48, 0, 226752);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB7 = bfVar.B5();
        if (ctVarB7 != null) {
            final byte b100 = 2;
            ctVarB7.F = new p69.j() { // from class: e36.cn
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b100;
                    p51.b2 b2Var = p51.b2.B;
                    int i210 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i210 | 1);
                            dm.G(b5Var, gVar, gVar2, gVar3, bVar, wVar, z, gVar4, (h9.m) obj, iC2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i210 | 1);
                            dm.G(b5Var, gVar, gVar2, gVar3, bVar, wVar, z, gVar4, (h9.m) obj, iC3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i210 | 1);
                            dm.G(b5Var, gVar, gVar2, gVar3, bVar, wVar, z, gVar4, (h9.m) obj, iC4);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f4  */
    public static final void H(c86.b3 b3Var, p69.j jVar, String str, j6.w wVar, p90.b8 b8Var, p69.b bVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        c89.b4 b4Var;
        boolean zBQ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(949217112);
        int iGP = g51.d.GP(bfVar, bVar, i, 8, g51.d.HL(bfVar, b8Var, i, 8, g51.d.C5(bfVar, wVar, i, 8, g51.d.BB(bfVar, str, i, g51.d.G7(bfVar, jVar, i, g51.d.F(bfVar, b3Var, i, i))))));
        if (g51.d.J5(bfVar, iGP)) {
            c89.w wVar2 = b3Var.B;
            c89.x xVar = b3Var.C;
            j08.g gVar = (j08.g) bfVar.Q(j08.h.B);
            byte b = 0;
            if (bVar == null || (b4Var = wVar2.J) == null) {
                bfVar.CD(62901739);
                bfVar.Z(false);
            } else {
                String str2 = b4Var.C;
                Set set = i07.c.B;
                if (g28.n.D(str2)) {
                    String strJ = g28.n.J(str2);
                    zBQ = true;
                    if (!p70.q.H(strJ, "/customize/memory/apps")) {
                        if (p70.q.H(strJ, "/settings/capabilities")) {
                            zBQ = p52.b2.BQ(i07.c.B, g65.m.B5(str2, "highlight"));
                        } else {
                            zBQ = false;
                        }
                    }
                } else {
                    zBQ = false;
                }
                if (zBQ) {
                    bfVar.CD(1664597034);
                    String str3 = wVar2.B;
                    i07.b bVar2 = (i07.b) g17.b.C(i07.b.class, bfVar);
                    h9.j.L(bfVar, str3, (p69.j) g51.r.C(bfVar, bfVar.L(bVar2), new r(bVar2, b)));
                    d10.j jVar2 = (d10.j) bVar2.D.getValue();
                    b = (jVar2 != null ? jVar2.B40() : null) != null ? (byte) 1 : (byte) 0;
                    bfVar.Z(false);
                } else {
                    bfVar.CD(62901739);
                    bfVar.Z(false);
                }
            }
            p69.b bVar3 = b != 0 ? bVar : null;
            bfVar.C8(1664604836, wVar2.B);
            String str4 = wVar2.C;
            if (str4 == null) {
                str4 = null;
            }
            String str5 = wVar2.D;
            boolean z10 = xVar != null;
            if (str != null) {
                z = false;
                if (xVar != null && xVar.H) {
                    z = true;
                }
            } else {
                z = true;
            }
            if (xVar != null) {
                z8 = p70.q.H(xVar.B, str);
            }
            String str6 = xVar != null ? xVar.C : null;
            c89.b4 b4Var2 = wVar2.J;
            Object d2Var = null;
            if (b4Var2 == null) {
                bfVar.CD(63842934);
                bfVar.Z(false);
            } else {
                bfVar.CD(63842935);
                d2Var = bVar3 != null ? new d2(b4Var2.B, bVar3) : null;
                if (d2Var == null) {
                    bfVar.CD(1184042677);
                    d2Var = null;
                    if (b8Var == null) {
                        bfVar.CD(1184042676);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1184042677);
                        String str7 = b4Var2.D;
                        if (str7 == null) {
                            str7 = b4Var2.C;
                        }
                        d00.d1 d1VarD = k.D(str7);
                        if (d1VarD == null) {
                            bfVar.CD(201790827);
                            bfVar.Z(false);
                        } else {
                            bfVar.CD(201790828);
                            d2Var = new d2(b4Var2.B, (p69.b) g51.r.C(bfVar, bfVar.N(b8Var) | bfVar.N(gVar) | bfVar.L(d1VarD), new e04.q(b8Var, gVar, d1VarD, (byte) 28)));
                            bfVar.Z(false);
                        }
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                } else {
                    bfVar.CD(38188291);
                    bfVar.Z(false);
                }
                if (d2Var == null) {
                    d2Var = new d3(b4Var2.B, b4Var2.C);
                }
                bfVar.Z(false);
            }
            List listV = p52.v.V(d2Var);
            bfVar.CD(1664646448);
            List<c89.x> list = b3Var.D;
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            for (c89.x xVar2 : list) {
                arrayList.add(new d2(xVar2.C, (p69.b) g51.r.C(bfVar, g51.r.D(iGP, 32) | bfVar.L(wVar2) | bfVar.L(xVar2), new q(jVar, wVar2, xVar2, (byte) 0))));
            }
            bfVar.Z(false);
            ArrayList arrayListCZ = p52.b2.CZ(listV, arrayList);
            bfVar.CD(1664653044);
            List<c89.x> list2 = b3Var.F;
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
            for (c89.x xVar3 : list2) {
                String str8 = xVar3.C;
                g86.bt btVar = xVar3.F.ordinal() != 0 ? g86.br.CH : g86.bn.CH;
                Boolean boolValueOf = Boolean.valueOf(p70.q.H(xVar3.B, str));
                boolean z11 = true;
                if (str != null) {
                    z11 = false;
                }
                arrayList2.add(new cm(str8, btVar, boolValueOf, z11, (p69.b) g51.r.C(bfVar, g51.r.D(iGP, 32) | bfVar.L(wVar2) | bfVar.L(xVar3), new q(jVar, wVar2, xVar3, (byte) 1))));
            }
            bfVar.Z(false);
            wVar = j6.s.CF;
            B5(str4, (p69.b) g51.r.C(bfVar, false, new e32.bq((byte) 24)), (p69.b) g51.r.C(bfVar, bfVar.L(xVar) | g51.r.D(iGP, 32) | bfVar.L(wVar2), new q(wVar2, xVar, jVar)), wVar, null, str5, true, arrayListCZ, null, arrayList2, 2, z10, str6, z, Boolean.valueOf(z8), 0, false, false, bfVar, (iGP & 7168) | 1572912, 6, 229648);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.ch((Object) b3Var, (Object) jVar, (Object) str, (Object) wVar, (Object) b8Var, bVar, i, (byte) 15);
        }
    }

    public static final void J(final d14.h hVar, final int i, final c68.b1 b1Var, final boolean z, final boolean z8, h9.m mVar, final int i24) {
        h9.ct ctVarB5;
        p69.j jVar;
        String str;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(522367535);
        int iF = g51.d.F(bfVar, hVar, i24, i24);
        if ((i24 & 48) == 0) {
            iF |= bfVar.J(fn.X(i)) ? 32 : 16;
        }
        int iCC = g51.d.CC(bfVar, z8, i24, g51.d.BV(bfVar, z, i24, g51.d.HB(bfVar, b1Var, i24, iF)));
        if (g51.d.J8(bfVar, iCC)) {
            d14.b bVar = hVar.D;
            if ((bVar != null ? bVar.C : null) != d14.f.CG) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: e36.dg
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i24;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                dm.J(hVar, i, b1Var, z, z8, (h9.m) obj, iC2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                dm.J(hVar, i, b1Var, z, z8, (h9.m) obj, iC3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i39 | 1);
                                dm.J(hVar, i, b1Var, z, z8, (h9.m) obj, iC4);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                if (z) {
                    bfVar.CD(1185399315);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1184972631);
                    String strC = hVar.C();
                    switch (i) {
                        case 1:
                            str = "CHAT_INPUT_APPROACHING";
                            break;
                        case 2:
                            str = "CHAT_INPUT_EXCEEDED";
                            break;
                        case 3:
                            str = "CHAT_INPUT_WITHIN_LIMIT";
                            break;
                        case 4:
                            str = "CCR_APPROACHING";
                            break;
                        case 5:
                            str = "CCR_EXCEEDED";
                            break;
                        case 6:
                            str = "VOICE";
                            break;
                        case 7:
                            str = "VOICE_CHAT_LIMIT";
                            break;
                        default:
                            throw null;
                    }
                    f07.bs.C(strC, str, (p69.g) g51.r.C(bfVar, g51.r.D(iCC, 32), new dl(i)), bfVar, 0);
                    bfVar.Z(false);
                }
                vh vhVarBF = BF(i);
                if (vhVarBF == null) {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b44 = 1;
                    jVar = new p69.j() { // from class: e36.dg
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b410 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i24;
                            switch (b410) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i39 | 1);
                                    dm.J(hVar, i, b1Var, z, z8, (h9.m) obj, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i39 | 1);
                                    dm.J(hVar, i, b1Var, z, z8, (h9.m) obj, iC3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i39 | 1);
                                    dm.J(hVar, i, b1Var, z, z8, (h9.m) obj, iC4);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    String strC2 = hVar.C();
                    String strName = vhVarBF.name();
                    Boolean boolValueOf = Boolean.valueOf(z8);
                    boolean z10 = true;
                    if ((iCC & 896) != 256 && ((iCC & 512) == 0 || !bfVar.N(b1Var))) {
                        z10 = false;
                    }
                    f07.bs.B(strC2, strName, boolValueOf, (p69.g) g51.r.C(bfVar, bfVar.J(vhVarBF.ordinal()) | z10 | g51.r.D(iCC, 16384), new lf(b1Var, vhVarBF, z8)), bfVar, (iCC >> 6) & 896);
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 2;
            jVar = new p69.j() { // from class: e36.dg
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i24;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            dm.J(hVar, i, b1Var, z, z8, (h9.m) obj, iC2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            dm.J(hVar, i, b1Var, z, z8, (h9.m) obj, iC3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i39 | 1);
                            dm.J(hVar, i, b1Var, z, z8, (h9.m) obj, iC4);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void K(List list, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2075536711);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.B6(bfVar, false, i, 0, g51.d.H4(bfVar, list, i, i)));
        byte b = 1;
        if (g51.d.JF(bfVar, iBN)) {
            h9.c6 c6Var = (h9.c6) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, g51.r.D(iBN, 32), new e32.bq((byte) 29)), bfVar, 0);
            g51.h.B(bfVar, j6.s.CF, e4.z.D(j6.c.CF, false));
            j77.b8.F(g98.d.F.DL, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412bf, bfVar), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new e32.r(c6Var, (byte) 7)), wVar, false, 0L, null, null, bfVar, (iBN << 3) & 7168, 240);
            h03.bw.B(((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new e32.r(c6Var, (byte) 8)), new kj(list, (byte) 4), null, 0L, null, null, null, null, 0.0f, false, false, false, null, null, bfVar, 0, 0, 131064);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e33.q(list, wVar, i, b);
        }
    }

    public static final void L(p69.b bVar, j6.w wVar, String str, long j, boolean z, Boolean bool, g86.b8 b8Var, h9.m mVar, int i, int i24) {
        String strQ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1437201026);
        int iDM = g51.d.DM(bfVar, b8Var, i, i24, g51.d.D5(bfVar, bool, i, i24, g51.d.CP(bfVar, z, i, i24, g51.d.BZ(bfVar, j, i, i24, g51.d.BN(bfVar, str, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.G5(bfVar, bVar, i, i)))))));
        if (g51.d.JD(bfVar, iDM)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 2) != 0) {
                    wVar = j6.s.CF;
                }
                if ((i24 & 4) != 0) {
                    str = null;
                }
                if ((i24 & 8) != 0) {
                    j93.b3 b3Var = j93.b4.B;
                    j = j93.b4.B(bfVar).B.BQ();
                    iDM &= -7169;
                }
                if ((i24 & 16) != 0) {
                    z = true;
                }
                if ((i24 & 32) != 0) {
                    bool = null;
                }
                if ((i24 & 64) != 0) {
                    b8Var = g86.b6.H;
                }
            } else {
                bfVar.C4();
                if ((i24 & 8) != 0) {
                    iDM &= -7169;
                }
            }
            bfVar.B0();
            g98.d dVar = g98.d.F.LB;
            if (str == null) {
                strQ = d37.b5.Q(bfVar, -1829268119, R.string._0_resource_name_obfuscated_res_0x7f1412b8, bfVar, false);
            } else {
                bfVar.CD(-1829268801);
                bfVar.Z(false);
                strQ = str;
            }
            int i39 = iDM << 6;
            int i100 = (i39 & 458752) | (i39 & 8064) | (57344 & iDM);
            int i101 = iDM << 3;
            j77.b8.F(dVar, strQ, bVar, wVar, z, j, bool, b8Var, bfVar, i100 | (3670016 & i101) | (i101 & 29360128), 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e52.c3(bVar, wVar, str, j, z, bool, b8Var, i, i24);
        }
    }

    public static final void M(String str, String str2, String str3, p69.b bVar, p69.b bVar2, boolean z, bg bgVar, h9.m mVar, int i) {
        n4.l lVarJ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-281158530);
        if (g51.d.JD(bfVar, g51.d.DM(bfVar, bgVar, i, 0, g51.d.CV(bfVar, z, i, g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))))))) {
            if (str2 == null) {
                bfVar.CD(-807294695);
                bfVar.Z(false);
                lVarJ = null;
            } else {
                bfVar.CD(-807294694);
                lVarJ = h95.w.J(str2, e41.l.B, null, null, bfVar, 0, 12);
                bfVar.Z(false);
            }
            i9.d dVarG = i9.k.G(-1164709273, new d45.c4(lVarJ, (byte) 2), bfVar);
            i9.d dVarG2 = null;
            if (bVar == null) {
                bfVar.CD(-806864353);
                bfVar.Z(false);
            } else if (bgVar != null) {
                bfVar.CD(-806825633);
                dVarG2 = i9.k.G(-658291959, new e00.cc(bgVar, bVar, (byte) 29), bfVar);
                bfVar.Z(false);
            } else if (str3 != null) {
                bfVar.CD(-806722403);
                dVarG2 = i9.k.G(103589352, new d72.f1(str3, bVar, (byte) 4), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-806452673);
                bfVar.Z(false);
            }
            j77.b8.D(null, 0L, i9.k.G(-757480287, new d44.dq(dVarG2, bVar2, str, dVarG, z), bfVar), bfVar, 384, 3);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.t(str, str2, str3, bVar, bVar2, z, bgVar, i);
        }
    }

    public static final void N(int i, int i24, h9.m mVar, i9.d dVar, j6.w wVar, String str, p69.b bVar, p69.j jVar, boolean z) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1116677341);
        int iGM = g51.d.GM(bfVar, dVar, i, g51.d.CP(bfVar, z, i, i24, g51.d.C5(bfVar, wVar, i, i24, g51.d.GB(bfVar, jVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))));
        if (g51.d.J5(bfVar, iGM)) {
            if ((i24 & 16) != 0) {
                z = false;
            }
            int i39 = iGM >> 3;
            S(i9.k.G(-790801667, new l2(str, dVar, bVar, (byte) 9), bfVar), jVar, wVar, z, bfVar, (i39 & 7168) | (i39 & 112) | 6 | (i39 & 896));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dk(str, bVar, jVar, wVar, z, dVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    public static final void P(final c92.b7 b7Var, final d14.n nVar, final t1 t1Var, final p69.g gVar, final int i, final dt dtVar, final c68.b1 b1Var, final long j, h9.m mVar, final int i24) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(26917192);
        int iV = g51.d.V(bfVar, nVar, i24, g51.d.H4(bfVar, b7Var, i24, i24));
        if ((i24 & 384) == 0) {
            iV |= bfVar.J(t1Var != null ? t1Var.ordinal() : -1) ? 256 : 128;
        }
        int iGF = g51.d.GF(bfVar, gVar, i24, iV);
        if ((i24 & 24576) == 0) {
            iGF |= bfVar.J(fn.X(i)) ? 16384 : 8192;
        }
        int iDR = g51.d.DR(bfVar, j, i24, g51.d.HQ(bfVar, b1Var, i24, g51.d.HM(bfVar, dtVar, i24, iGF)));
        if (g51.d.JB(bfVar, iDR)) {
            String str = nVar.B;
            g86.b6 b6Var = g86.b6.H;
            boolean zD = g51.r.D(iDR, 16384);
            if ((3670016 & iDR) != 1048576) {
                z = false;
                if ((2097152 & iDR) != 0 && bfVar.N(b1Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            String strBM = null;
            g86.w.C(str, null, false, null, g86.br.CH, b6Var, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar, g51.r.D(iDR, 2048) | z | zD, new k0(i, (Object) b1Var, (Object) gVar, (byte) 9)), bfVar, 221184, 0, 8142);
            if (t1Var == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: e36.dh
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i24;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i39 | 1);
                                    dm.P(b7Var, nVar, t1Var, gVar, i, dtVar, b1Var, j, (h9.m) obj, iC2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i39 | 1);
                                    dm.P(b7Var, nVar, t1Var, gVar, i, dtVar, b1Var, j, (h9.m) obj, iC3);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            List<d14.j> list = nVar.G;
            ArrayList arrayList = new ArrayList();
            for (d14.j jVar : list) {
                d14.b bVar = jVar.C;
                p69.b bVarB41 = dt.B41(dtVar, bVar.C, vh.LIMIT_OPTIONS, b1Var, null, bVar.K, 24);
                p51.k kVar = bVarB41 != null ? new p51.k(jVar.B, bVarB41) : null;
                if (kVar != null) {
                    arrayList.add(kVar);
                }
            }
            Map mapBQ = p52.bk.BQ(arrayList);
            p80.n nVarG = c92.bb.G(b7Var);
            if (nVarG == null || nVarG.K() <= j) {
                nVarG = null;
            }
            k55.j jVarBV = j78.k.BV(bfVar, 0, 1);
            String strB = nVarG != null ? jVarBV.B(nVarG, 4) : null;
            String strB2 = nVarG != null ? jVarBV.B(nVarG, 1) : null;
            if (nVarG == null) {
                bfVar.CD(-1267239982);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1267239981);
                strBM = BM(nVarG, j, bfVar, (iDR >> 18) & 112, 0);
                bfVar.Z(false);
            }
            int i39 = iDR << 3;
            b8.D(nVar, mapBQ, i, t1Var, strB, strB2, strBM, b1Var, (p69.b) g51.r.C(bfVar, g51.r.D(iDR, 2048), new st(gVar, (byte) 27)), bfVar, ((iDR >> 3) & 14) | ((iDR >> 6) & 896) | (i39 & 7168) | (i39 & 29360128));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: e36.dh
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i310 = i24;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i310 | 1);
                            dm.P(b7Var, nVar, t1Var, gVar, i, dtVar, b1Var, j, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i310 | 1);
                            dm.P(b7Var, nVar, t1Var, gVar, i, dtVar, b1Var, j, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void Q(String str, j6.w wVar, i9.d dVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1100373762);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, dVar, i, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, str, i, i))))) {
            int i39 = i24 & 2;
            j6.s sVar = j6.s.CF;
            if (i39 != 0) {
                wVar = sVar;
            }
            byte b = 6;
            g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(2.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            if (str == null) {
                bfVar.CD(734257392);
                bfVar.Z(false);
            } else {
                bfVar.CD(734257393);
                j93.b3 b3Var = j93.b4.B;
                kt.C(str, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, false, new e33.b2((byte) 19))), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.S, bfVar, 0, 0, 131068);
                bfVar.Z(false);
            }
            j93.b3 b3Var2 = j93.b4.B;
            kt.B(n4.bs.B(j93.b4.D(bfVar).W.B.V, j93.b4.B(bfVar).B.BQ(), 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214), i9.k.G(-548395657, new d48.c5(dVar, b), bfVar), bfVar, 48);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dj(str, wVar, dVar, i, i24, (byte) 0);
        }
    }

    public static final void R(d14.h hVar, dt dtVar, c68.b1 b1Var, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-104518905);
        int iGH = g51.d.GH(bfVar, bVar, i, 0, g51.d.HB(bfVar, b1Var, i, g51.d.H7(bfVar, dtVar, i, g51.d.F(bfVar, hVar, i, i))));
        if (g51.d.JC(bfVar, iGH)) {
            d14.b bVarB39 = dtVar.B39(hVar, 3, b1Var);
            boolean z = (bVarB39 != null ? bVarB39.C : null) == d14.f.CG;
            String strC = hVar.C();
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z8 = true;
            if ((iGH & 896) != 256 && ((iGH & 512) == 0 || !bfVar.N(b1Var))) {
                z8 = false;
            }
            f07.bs.C(strC, boolValueOf, (p69.g) g51.r.C(bfVar, bfVar.M(z) | z8, new d07.c(b1Var, z)), bfVar, 0);
            j77.b8.D(null, 0L, i9.k.G(-1985591484, new e04.g(hVar, bVar, i9.k.G(-309403625, new l2(bVarB39, dtVar, b1Var, (byte) 8), bfVar), i9.k.G(16760245, new c40((Object) hVar, (byte) 22), bfVar), (byte) 7), bfVar), bfVar, 384, 3);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e16.c((Object) hVar, (Object) dtVar, (Object) b1Var, (Object) bVar, i, (byte) 8);
        }
    }

    public static final void S(i9.d dVar, p69.j jVar, j6.w wVar, boolean z, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(324081892);
        int iC6 = g51.d.C6(bfVar, z, i, 0, g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, jVar, i, g51.d.G5(bfVar, dVar, i, i))));
        if (g51.d.JC(bfVar, iC6)) {
            byte b = 6;
            g51.h.B(bfVar, n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, false, new e33.b2(b))), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            dVar.invoke(bfVar, Integer.valueOf(iC6 & 14));
            j6.s sVar = j6.s.CF;
            float f = 8.0f;
            if (z) {
                bfVar.CD(711558444);
                g51.h.B(bfVar, m1.x.P(sVar, new vz(f, b)), e4.z.D(j6.c.CF, false));
                h0.ct.B2((iC6 >> 3) & 14, jVar, bfVar, true, false);
            } else {
                bfVar.CD(711668091);
                g86.cl.G(m1.x.P(sVar, new vz(f, b)), 0.0f, false, false, 0, jVar, bfVar, (iC6 << 12) & 458752, 30);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf(dVar, jVar, wVar, z, i);
        }
    }

    public static final void T(p69.j jVar, p69.j jVar2, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-424137642);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, jVar2, i, g51.d.G5(bfVar, jVar, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            j6.w wVarC = n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, false, new e33.b2((byte) 5)));
            bfVar.CD(425630712);
            float fV = ((o6.d) bfVar.Q(m4.cm.H)).V(j77.b8.B4(bfVar).B.D);
            bfVar.Z(false);
            f07.x.F(jVar2, wVarC, 2, 0.0f + (fV * 8.0f), 8.0f, 8.0f, j6.c.JZ, null, null, j6.c.K1, false, null, null, jVar, bfVar, ((iBN >> 3) & 14) | 806879616, (iBN << 9) & 7168, 7552);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j9((Object) jVar, (Object) jVar2, (Object) wVar, i, (byte) 23);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0086  */
    public static final void V(nl nlVar, p69.b bVar, p69.g gVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, p69.b bVar5, p69.b bVar6, h9.m mVar, int i) {
        boolean z;
        n4.l lVar;
        e41.v vVar;
        String str = nlVar.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1526099286);
        int iGT = g51.d.GT(bfVar, bVar6, i, g51.d.GQ(bfVar, bVar5, i, g51.d.GM(bfVar, bVar4, i, g51.d.GJ(bfVar, bVar3, i, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, gVar, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, nlVar, i, i))))))));
        if (g51.d.JB(bfVar, iGT)) {
            f07.bs.D(str, (p69.g) g51.r.C(bfVar, g51.r.D(iGT, 32), new mk(bVar, (byte) 6)), bfVar, 0);
            String str2 = nlVar.D;
            String str3 = nlVar.F;
            k26.bh bhVar = nlVar.G;
            String str4 = nlVar.K;
            String str5 = nlVar.L;
            boolean zD = g51.r.D(iGT, 256);
            if ((iGT & 14) != 4) {
                z = false;
                if ((iGT & 8) != 0 && bfVar.N(nlVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            p69.b bVar7 = (p69.b) g51.r.C(bfVar, z | zD, new gf(gVar, nlVar, (byte) 11));
            if (!nlVar.H) {
                bVar7 = null;
            }
            if (nlVar.M == null) {
                bfVar.CD(-1793702568);
                bfVar.Z(false);
                vVar = null;
            } else {
                bfVar.CD(-1793702567);
                int i24 = (iGT >> 12) & 896;
                boolean zL = bfVar.L(nlVar.D) | bfVar.L(str);
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                if (zL || objBV == bsVar) {
                    objBV = h9.j.BH(null);
                    bfVar.CQ(objBV);
                }
                h9.c6 c6Var = (h9.c6) objBV;
                Object objBV2 = bfVar.BV();
                if (objBV2 == bsVar) {
                    objBV2 = ss.R(bfVar);
                }
                k61.cp cpVar = (k61.cp) objBV2;
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = e8.l.B0(bfVar);
                }
                k1.b2 b2Var = (k1.b2) objBV3;
                k61.h hVarBJ = k26.h.BJ(bfVar);
                l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
                h5 h5Var = (h5) bfVar.Q(h7.F);
                h9.c6 c6VarBS = h9.j.BS(bfVar.Q(m4.cm.X), bfVar);
                String strS = g35.f.S(R.string.chat_refusal_request_access_sent, bfVar);
                j81.bf bfVarCF = n5.CF(bVar5, bfVar, (i24 >> 6) & 14);
                h9.j.L(bfVar, (e41.z) c6Var.getValue(), (p69.j) g51.r.C(bfVar, bfVar.L(c6Var) | bfVar.L(hVarBJ) | bfVar.L(c6VarBS) | bfVar.N(cpVar) | bfVar.L(strS), new d39.b4(b2Var, hVarBJ, cpVar, strS, c6Var, c6VarBS, (byte) 9)));
                e41.x xVar = (e41.x) bfVarCF.CG;
                p69.b bVar8 = (p69.b) g51.r.C(bfVar, bfVar.N(cVar) | bfVar.N(h5Var) | bfVar.L(hVarBJ) | bfVar.N(bfVarCF) | bfVar.L(strS) | bfVar.L(c6Var), new d47.bs(cVar, h5Var, hVarBJ, bfVarCF, strS, c6Var));
                if (xVar.ordinal() != 0) {
                    bfVar.CD(-1985630657);
                    lVar = new n4.l(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141775, bfVar));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1425548458);
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141774, bfVar);
                    n4.bp bpVar = gq.B;
                    h9.c6 c6VarBS2 = h9.j.BS(bVar8, bfVar);
                    boolean zL2 = bfVar.L(strS2) | bfVar.L(bpVar);
                    Object objBV4 = bfVar.BV();
                    if (zL2 || objBV4 == bsVar) {
                        n4.r rVar = new n4.r("request_access", bpVar, new e41.w(c6VarBS2, (byte) 0));
                        n4.h hVar = new n4.h();
                        int iQ = hVar.Q(rVar);
                        try {
                            hVar.K(strS2);
                            hVar.P(iQ);
                            objBV4 = hVar.T();
                            bfVar.CQ(objBV4);
                        } catch (Throwable th) {
                            hVar.P(iQ);
                            throw th;
                        }
                    }
                    lVar = (n4.l) objBV4;
                    bfVar.Z(false);
                }
                vVar = new e41.v(lVar, ((e41.z) c6Var.getValue()) != null, cpVar, b2Var);
                bfVar.Z(false);
            }
            W(str2, str3, bhVar, bVar7, bVar2, bVar3, str4, str5, bVar4, vVar, bVar6, nlVar.J, new k32.d5(str), null, bfVar, ((iGT << 3) & 516096) | ((iGT << 12) & 1879048192), (iGT >> 18) & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new m7((Object) nlVar, (Object) bVar, gVar, bVar2, (Object) bVar3, (Object) bVar4, (Object) bVar5, (Object) bVar6, i, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0395  */
    /* JADX WARN: Code duplicated, block: B:104:0x03be  */
    /* JADX WARN: Code duplicated, block: B:105:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:79:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x0303  */
    /* JADX WARN: Code duplicated, block: B:85:0x030d A[LOOP:0: B:83:0x0307->B:85:0x030d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0337  */
    /* JADX WARN: Code duplicated, block: B:93:0x033f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0342  */
    /* JADX WARN: Code duplicated, block: B:97:0x0346  */
    public static final void W(String str, String str2, k26.bh bhVar, p69.b bVar, p69.b bVar2, p69.b bVar3, String str3, String str4, p69.b bVar4, e41.v vVar, p69.b bVar5, boolean z, Object obj, c68.b1 b1Var, h9.m mVar, int i, int i24) {
        boolean z8;
        int i39;
        t tVar;
        n4.l lVar;
        Iterator it;
        Object next;
        n4.l lVar2;
        boolean z10;
        j6.w wVarB;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1919547287);
        byte b = 0;
        int iH3 = g51.d.H3(bfVar, bVar4, i, 16640, g51.d.FN(bfVar, false, i, 16640, g51.d.F4(bfVar, str4, i, 16640, g51.d.DM(bfVar, str3, i, 16640, g51.d.GM(bfVar, bVar3, i, g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, bhVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))))))));
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = (bfVar.L(vVar) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i100 |= bfVar.N(bVar5) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= bfVar.N(obj) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i100 |= 8192;
        }
        if ((306783379 & iH3) == 306783378) {
            z8 = (i100 & 9363) != 9362;
        }
        if (bfVar.C1(z8, iH3 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                i39 = i100 & (-57345);
            } else {
                bfVar.C4();
                i39 = i100 & (-57345);
            }
            bfVar.B0();
            m4.dm dmVar = (m4.dm) bfVar.Q(m4.cm.V);
            boolean zBZ = fq.BZ(400L, bfVar, 6);
            boolean zBZ2 = fq.BZ(500L, bfVar, 6);
            e4.m mVar2 = new e4.m(16.0f, true, new f62.bs((byte) 9));
            j6.s sVar = j6.s.CF;
            j6.w wVarH = e4.dn.H(sVar, 1.0f);
            j93.b3 b3Var = j93.b4.B;
            long j = j93.b4.B(bfVar).CB;
            j93.b4.B.getClass();
            j6.w wVarB6 = e4.q.B6(d5.t.K(wVarH, j, j93.b3.L), 16.0f);
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarB6, e4.b5.B(mVar2, kVar, bfVar, 6));
            g51.h.B(bfVar, sVar, e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), kVar, bfVar, 6));
            g51.h.B(bfVar, sVar, e4.dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
            kt.C(g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141776, new Object[]{str}, bfVar), n1.x.C(new e4.cj(1.0f, true), false, (p69.g) g51.r.C(bfVar, bfVar.M(zBZ), new d52.bj((byte) 13, zBZ))), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.P, bfVar, 0, 0, 131068);
            g98.c cVar = g98.d.F;
            c68.b1 b1Var2 = b1Var;
            t tVar2 = new t(cVar.S, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412df, bfVar), (p69.b) g51.r.C(bfVar, g51.r.D(iH3, 1048576) | bfVar.N(b1Var2) | bfVar.N(dmVar), new b9(str3, b1Var2, dmVar, b)));
            if (bVar2 == null) {
                bfVar.CD(-810930775);
                bfVar.Z(false);
                tVar = null;
            } else {
                bfVar.CD(-810930774);
                tVar = new t(cVar.F3, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140c50, bfVar), (p69.b) g51.r.C(bfVar, bfVar.N(b1Var2) | bfVar.L(bVar2), new vs(b1Var2, bVar2, (byte) 2)));
                bfVar.Z(false);
            }
            List listC0 = p52.t.C0(new t[]{tVar2, tVar, new t(cVar.LB, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141772, bfVar), bVar3)});
            j6.w wVarH2 = sVar;
            if (vVar != null) {
                wVarH2 = k1.d.H(sVar, vVar.F);
            }
            K(listC0, wVarH2, bfVar, (iH3 >> 21) & 112);
            bfVar.Z(true);
            n4.bp bpVar = gq.B;
            int i101 = ((i39 << 3) & 7168) | (i39 & 112) | ((i39 >> 3) & 896);
            bfVar.CD(-1762757773);
            boolean zL = bfVar.L(obj);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = h9.j.BH(null);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            if (z) {
                bfVar.Z(false);
            } else {
                if (bVar5 != null) {
                    bfVar.CD(-1793095785);
                    boolean zL2 = bfVar.L(c6Var);
                    boolean z11 = true;
                    if ((((i101 & 112) ^ 48) <= 32 || !bfVar.L(bVar5)) && (i101 & 48) != 32) {
                        z11 = false;
                    }
                    h9.j.R((p69.b) g51.r.C(bfVar, z11 | zL2, new j44.l(bVar5, c6Var, (byte) 12)), bfVar);
                } else {
                    bfVar.CD(248640111);
                }
                bfVar.Z(false);
                if (bVar5 == null && ((p69.b) c6Var.getValue()) == null) {
                    bfVar.Z(false);
                } else {
                    n4.l lVarB = f0.B(new g35.l(R.string._0_resource_name_obfuscated_res_0x7f141771), bfVar, 0);
                    boolean zL3 = bfVar.L(lVarB) | bfVar.L(bpVar);
                    Object objBV2 = bfVar.BV();
                    if (zL3 || objBV2 == bsVar) {
                        Map mapSingletonMap = Collections.singletonMap("settings", new k14.f(c6Var, (byte) 22));
                        mapSingletonMap.getClass();
                        objBV2 = gq.G(lVarB, mapSingletonMap, bpVar);
                        bfVar.CQ(objBV2);
                    }
                    lVar = (n4.l) objBV2;
                    bfVar.Z(false);
                }
                it = ((ArrayList) p52.t.C0(new n4.l[]{vVar != null ? vVar.B : null, lVar})).iterator();
                next = null;
                if (it.hasNext()) {
                    next = it.next();
                    while (it.hasNext()) {
                        next = ((n4.l) next).L(new n4.l(" ")).L((n4.l) it.next());
                    }
                }
                lVar2 = (n4.l) next;
                if (str2 != null && str4 == null && lVar2 == null) {
                    bfVar.CD(-820432353);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-821205958);
                    if (zBZ2) {
                        z10 = true;
                        if (vVar != null && vVar.C) {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    n4.l lVarB2 = e41.l.B(str2, str4, lVar2, bVar4, bfVar, ((iH3 >> 3) & 14) | ((iH3 >> 18) & 112) | ((iH3 >> 15) & 57344), 8);
                    j93.b3 b3Var2 = j93.b4.B;
                    n4.bs bsVar2 = j93.b4.D(bfVar).W.B.R;
                    long jBQ = j93.b4.B(bfVar).B.BQ();
                    j6.w wVarC = n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, bfVar.M(z10), new d52.bj((byte) 14, z10)));
                    wVarB = sVar;
                    if (vVar != null) {
                        wVarB = k61.cn.B(sVar, vVar.D);
                    }
                    k51.l.K(lVarB2, wVarC.TS(wVarB), jBQ, bsVar2, null, null, bfVar, 0, 48);
                    bfVar.Z(false);
                }
                k49.c.B(bhVar, null, null, null, 0L, 0, bfVar, (iH3 >> 6) & 14, 62);
                bfVar.Z(true);
                if (bVar != null) {
                    bfVar.CD(1103088020);
                    g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141773, bfVar), e4.dn.H(sVar, 1.0f), false, null, g86.br.CH, g86.b6.H, null, null, null, 0, null, null, null, bVar, bfVar, 221232, iH3 & 7168, 8140);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1103375669);
                    bfVar.Z(false);
                }
                bfVar.Z(true);
            }
            lVar = null;
            it = ((ArrayList) p52.t.C0(new n4.l[]{vVar != null ? vVar.B : null, lVar})).iterator();
            next = null;
            if (it.hasNext()) {
                next = it.next();
                while (it.hasNext()) {
                    next = ((n4.l) next).L(new n4.l(" ")).L((n4.l) it.next());
                }
            }
            lVar2 = (n4.l) next;
            if (str2 != null) {
                bfVar.CD(-821205958);
                if (zBZ2) {
                    z10 = true;
                    if (vVar != null) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                n4.l lVarB3 = e41.l.B(str2, str4, lVar2, bVar4, bfVar, ((iH3 >> 3) & 14) | ((iH3 >> 18) & 112) | ((iH3 >> 15) & 57344), 8);
                j93.b3 b3Var3 = j93.b4.B;
                n4.bs bsVar3 = j93.b4.D(bfVar).W.B.R;
                long jBQ2 = j93.b4.B(bfVar).B.BQ();
                j6.w wVarC2 = n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, bfVar.M(z10), new d52.bj((byte) 14, z10)));
                wVarB = sVar;
                if (vVar != null) {
                    wVarB = k61.cn.B(sVar, vVar.D);
                }
                k51.l.K(lVarB3, wVarC2.TS(wVarB), jBQ2, bsVar3, null, null, bfVar, 0, 48);
                bfVar.Z(false);
            } else {
                bfVar.CD(-821205958);
                if (zBZ2) {
                    z10 = true;
                    if (vVar != null) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                n4.l lVarB4 = e41.l.B(str2, str4, lVar2, bVar4, bfVar, ((iH3 >> 3) & 14) | ((iH3 >> 18) & 112) | ((iH3 >> 15) & 57344), 8);
                j93.b3 b3Var4 = j93.b4.B;
                n4.bs bsVar4 = j93.b4.D(bfVar).W.B.R;
                long jBQ3 = j93.b4.B(bfVar).B.BQ();
                j6.w wVarC3 = n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, bfVar.M(z10), new d52.bj((byte) 14, z10)));
                wVarB = sVar;
                if (vVar != null) {
                    wVarB = k61.cn.B(sVar, vVar.D);
                }
                k51.l.K(lVarB4, wVarC3.TS(wVarB), jBQ3, bsVar4, null, null, bfVar, 0, 48);
                bfVar.Z(false);
            }
            k49.c.B(bhVar, null, null, null, 0L, 0, bfVar, (iH3 >> 6) & 14, 62);
            bfVar.Z(true);
            if (bVar != null) {
                bfVar.CD(1103088020);
                g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141773, bfVar), e4.dn.H(sVar, 1.0f), false, null, g86.br.CH, g86.b6.H, null, null, null, 0, null, null, null, bVar, bfVar, 221232, iH3 & 7168, 8140);
                bfVar.Z(false);
            } else {
                bfVar.CD(1103375669);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new mf(str, str2, bhVar, bVar, bVar2, bVar3, str3, str4, bVar4, vVar, bVar5, z, obj, b1Var, i, i24);
        }
    }

    public static final void X(c92.b5 b5Var, dt dtVar, j6.w wVar, c68.b1 b1Var, long j, h9.m mVar, int i) {
        int i24;
        p51.k kVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1423698162);
        int iCG = g51.d.CG(bfVar, j, i, 24, g51.d.HG(bfVar, b1Var, i, 24, g51.d.BN(bfVar, wVar, i, 24, g51.d.H7(bfVar, dtVar, i, g51.d.F(bfVar, b5Var, i, i)))));
        if (g51.d.J8(bfVar, iCG)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                j = ((g62.c) g17.b.C(g62.c.class, bfVar)).D();
                i24 = iCG & (-64513);
            } else {
                bfVar.C4();
                i24 = iCG & (-64513);
            }
            bfVar.B0();
            d14.h hVar = b5Var.H;
            d14.b bVar = hVar != null ? hVar.D : null;
            p69.b bVarB41 = bVar != null ? dt.B41(dtVar, bVar.C, BF(1), b1Var, bVar.N, null, 40) : null;
            String strBH = BH(b5Var, bfVar);
            String strBG = BG(b5Var, j, bfVar, i24 & 14, 0);
            if (bVar == null || bVarB41 == null) {
                bfVar.CD(590464436);
                kVar = null;
            } else {
                bfVar.CD(590503868);
                kVar = new p51.k(bVar.B, (p69.b) g51.r.C(bfVar, bfVar.L(bVar) | bfVar.N(b1Var) | bfVar.L(bVarB41), new b9(bVar, bVarB41, b1Var)));
            }
            bfVar.Z(false);
            Z(strBH, strBG, kVar, wVar, bfVar, (i24 << 3) & 7168);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f1((Object) b5Var, (Object) dtVar, wVar, (Object) b1Var, j, i, (byte) 2);
        }
    }

    public static final void Z(String str, String str2, p51.k kVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-120672925);
        if (g51.d.JC(bfVar, g51.d.C5(bfVar, wVar, i, 0, g51.d.BB(bfVar, kVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))))) {
            j93.b3 b3Var = j93.b4.B;
            j93.b7 b7Var = j93.b4.D(bfVar).W.B;
            j93.x xVarB = j93.b4.B(bfVar);
            byte b = 9;
            e4.m mVar2 = new e4.m(4.0f, true, new f62.bs((byte) 9));
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = bd.CF;
                bfVar.CQ(objBV);
            }
            e4.h.B(n1.x.C(l8.bd.C(wVar, p51.b2.B, (PointerInputEventHandler) objBV), true, (p69.g) g51.r.C(bfVar, false, new e33.b2(b))).TS(k56.j9.B), mVar2, null, null, 0, 0, i9.k.G(184111240, new d65.b1(str, (Object) b7Var, (Object) xVarB, (Object) kVar, (Object) str2, (byte) 15), bfVar), bfVar, 1572912, 60);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e16.c((Object) str, (Object) str2, (Object) kVar, wVar, i, (byte) 7);
        }
    }
}
