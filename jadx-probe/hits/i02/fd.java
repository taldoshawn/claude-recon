package i02;

import android.app.Activity;
import android.content.Context;
import d54.xz;
import d55.lh;
import f36.b86;
import h34.j0;
import h34.kf;
import h34.kn;
import h34.l8;
import h75.j6;
import h75.kt;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import m90.jk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fd {
    public static final h9.b7 B = new h9.b7(new h93.br((byte) 7), (byte) 1);

    public static final void B(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(432114034);
        if (bfVar.C1(i != 0, i & 1)) {
            m1.cz czVar = (m1.cz) bfVar.Q(m1.d0.B);
            h9.j.J(czVar, (p69.g) g51.r.C(bfVar, bfVar.L(czVar), new d98.bw(czVar, (byte) 6)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h11.h(i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x010a  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:54:0x01db  */
    public static final void C(final String str, final fq fqVar, final i03.b6 b6Var, final i03.b bVar, final boolean z, final p69.b bVar2, final p69.j jVar, final j6.w wVar, final dc dcVar, final q14.c cVar, final g62.c cVar2, final d57.b3 b3Var, h9.m mVar, final int i, final int i24) {
        boolean z8;
        p69.j jVar2;
        h9.ct ctVarB5;
        int i39;
        boolean z10;
        boolean z11;
        boolean z12;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(424488583);
        int iH2 = g51.d.H2(bfVar, cVar, i, 3584, g51.d.J0(bfVar, dcVar, i, 3584, g51.d.F4(bfVar, wVar, i, 3584, g51.d.GQ(bfVar, jVar, i, g51.d.GM(bfVar, bVar2, i, g51.d.CC(bfVar, z, i, g51.d.HF(bfVar, bVar, i, g51.d.HB(bfVar, b6Var, i, g51.d.V(bfVar, fqVar, i, g51.d.F(bfVar, str, i, i))))))))));
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | 2;
        }
        if ((i24 & 48) == 0) {
            i100 |= 16;
        }
        if ((306783379 & iH2) == 306783378) {
            z8 = (i100 & 19) != 18;
        }
        if (bfVar.C1(z8, iH2 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                cVar = (q14.c) g17.b.C(q14.c.class, bfVar);
                i39 = iH2 & (-1879048193);
                cVar2 = (g62.c) g17.b.C(g62.c.class, bfVar);
                b3Var = (d57.b3) g17.b.C(d57.b3.class, bfVar);
            } else {
                bfVar.C4();
                i39 = iH2 & (-1879048193);
            }
            bfVar.B0();
            Object obj = fqVar.F.get(str);
            if (obj != null) {
                ((p52.s) fqVar.G.CG).remove(new bk(fqVar, str));
            } else {
                obj = null;
            }
            if (obj != null) {
                ft ftVar = (ft) obj;
                h hVarH = fg.H(bfVar);
                fg.B(ftVar.Z(), z, bfVar, (i39 >> 9) & 112);
                byte b = 0;
                hVarH.B(bfVar, 0);
                p69.j jVar3 = (p69.j) bfVar.Q(B);
                b3Var.getClass();
                boolean zL = bfVar.L("1.261211.51");
                Object objBV = bfVar.BV();
                Object obj2 = h9.l.B;
                if (zL || objBV == obj2) {
                    objBV = "claude-android/1.261211.51";
                    bfVar.CQ("claude-android/1.261211.51");
                }
                String str2 = (String) objBV;
                boolean zL2 = bfVar.L(str2);
                if ((i39 & 896) != 256) {
                    z10 = false;
                    if ((i39 & 512) != 0 && bfVar.L(b6Var)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                boolean z13 = zL2 | z10;
                if ((i39 & 7168) != 2048) {
                    z11 = false;
                    if ((i39 & 4096) != 0 && bfVar.L(bVar)) {
                        z11 = true;
                    }
                } else {
                    z11 = true;
                }
                boolean z14 = z11 | z13;
                Object objBV2 = bfVar.BV();
                if (z14 || objBV2 == obj2) {
                    objBV2 = new i03.f("mobile", cVar2.H(), str2, "fullscreen", p52.v.T("inline", "fullscreen"), bVar, fg.B, b6Var);
                    bfVar.CQ(objBV2);
                }
                i03.f fVar = (i03.f) objBV2;
                h9.c6 c6VarBS = h9.j.BS(fVar, bfVar);
                q14.c cVar3 = cVar;
                h9.j.L(bfVar, fVar, (p69.j) g51.r.C(bfVar, bfVar.L(ftVar) | bfVar.N(fVar) | bfVar.N(cVar3), new f2(ftVar, fVar, cVar3, b)));
                z9.b4 b4Var = (z9.b4) bfVar.Q(b00.b1.B);
                h9.j.H(b4Var, ftVar, (p69.g) g51.r.C(bfVar, g51.r.D(i39, 4) | bfVar.L(ftVar) | g51.r.D(i39, 32) | bfVar.N(cVar3) | bfVar.N(fVar) | bfVar.N(b4Var) | bfVar.L(c6VarBS), new xz(ftVar, fqVar, str, fVar, b4Var, cVar, c6VarBS)), bfVar);
                bfVar.C8(-88159228, str);
                r rVarL = h.L(ftVar, bfVar);
                boolean zD = g51.r.D(i39, 4) | bfVar.L(ftVar);
                int i101 = 234881024 & i39;
                if (i101 != 67108864) {
                    z12 = false;
                    if ((i39 & 134217728) != 0 && bfVar.N(dcVar)) {
                        z12 = true;
                    }
                } else {
                    z12 = true;
                }
                p69.b bVar3 = (p69.b) g51.r.C(bfVar, bfVar.N(hVarH) | z12 | zD | g51.r.D(i39, 1048576) | bfVar.N(jVar3) | g51.r.D(i39, 131104), new d44.cz(ftVar, dcVar, hVarH, jVar, jVar3, str, bVar2, fqVar));
                boolean zN = bfVar.N(rVarL) | bfVar.L(ftVar);
                boolean z15 = true;
                if (i101 != 67108864 && ((i39 & 134217728) == 0 || !bfVar.N(dcVar))) {
                    z15 = false;
                }
                hVarH.C(ftVar, rVarL, bVar3, (p69.b) g51.r.C(bfVar, z15 | zN | bfVar.N(hVarH), new h93.ck(rVarL, ftVar, dcVar, hVarH, (byte) 5)), null, wVar, bfVar, ((i39 >> 6) & 458752) | 24576);
                Q(ftVar, dcVar, bfVar, (i39 >> 21) & 112);
                bfVar.Z(false);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar2 = new p69.j() { // from class: i02.dz
                    @Override // p69.j
                    public final Object invoke(Object obj3, Object obj4) {
                        byte b56 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        int i102 = i24;
                        int i103 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj4).getClass();
                                int iC2 = h9.j.C2(i103 | 1);
                                int iC3 = h9.j.C2(i102);
                                fd.C(str, fqVar, b6Var, bVar, z, bVar2, jVar, wVar, dcVar, cVar, cVar2, b3Var, (h9.m) obj3, iC2, iC3);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                int iC4 = h9.j.C2(i103 | 1);
                                int iC5 = h9.j.C2(i102);
                                fd.C(str, fqVar, b6Var, bVar, z, bVar2, jVar, wVar, dcVar, cVar, cVar2, b3Var, (h9.m) obj3, iC4, iC5);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar2;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar2 = new p69.j() { // from class: i02.dz
                @Override // p69.j
                public final Object invoke(Object obj3, Object obj4) {
                    byte b510 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i102 = i24;
                    int i103 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iC2 = h9.j.C2(i103 | 1);
                            int iC3 = h9.j.C2(i102);
                            fd.C(str, fqVar, b6Var, bVar, z, bVar2, jVar, wVar, dcVar, cVar, cVar2, b3Var, (h9.m) obj3, iC2, iC3);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iC4 = h9.j.C2(i103 | 1);
                            int iC5 = h9.j.C2(i102);
                            fd.C(str, fqVar, b6Var, bVar, z, bVar2, jVar, wVar, dcVar, cVar, cVar2, b3Var, (h9.m) obj3, iC4, iC5);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar2;
        }
    }

    public static final void D(ft ftVar, q14.c cVar, i03.f fVar) {
        d7 d7VarZ = ftVar.Z();
        b64.q qVar = cVar.C;
        d7VarZ.BW("ui/notifications/host-context-changed", q14.p.P(q15.b1.B5(cVar, fVar, h01.bq.BW())));
        ftVar.B6(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:450:0x081b  */
    /* JADX WARN: Code duplicated, block: B:457:0x0834  */
    /* JADX WARN: Code duplicated, block: B:464:0x084d  */
    /* JADX WARN: Code duplicated, block: B:471:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:478:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:514:0x09e0  */
    /* JADX WARN: Code duplicated, block: B:521:0x09f3  */
    /* JADX WARN: Code duplicated, block: B:564:0x0c31  */
    /* JADX WARN: Code duplicated, block: B:584:0x0dca  */
    /* JADX WARN: Code duplicated, block: B:591:0x0ddf  */
    /* JADX WARN: Code duplicated, block: B:605:0x0e3e  */
    /* JADX WARN: Code duplicated, block: B:612:0x0e67  */
    /* JADX WARN: Code duplicated, block: B:619:0x0eca  */
    /* JADX WARN: Code duplicated, block: B:626:0x0edf  */
    /* JADX WARN: Code duplicated, block: B:640:0x0f4f  */
    public static final void F(final dp dpVar, final fq fqVar, final f48.n nVar, final int i, final i03.b6 b6Var, final p69.j jVar, final Integer num, final j6.w wVar, final p69.g gVar, final p69.k kVar, final boolean z, final Boolean bool, final p69.j jVar2, final p69.g gVar2, final List list, final p69.j jVar3, final p69.g gVar3, final c2 c2Var, final dc dcVar, final p69.j jVar4, final p69.b bVar, final p69.j jVar5, final p69.k kVar2, final p69.l lVar, final p69.l lVar2, final p69.j jVar6, final g62.c cVar, final q14.c cVar2, final d57.b3 b3Var, final boolean z8, final f48.l lVar3, final Boolean bool2, final boolean z10, final p69.b bVar2, final bh bhVar, h9.m mVar, final int i24, final int i39, final int i100, final int i101, final int i102, final int i103) {
        int i104;
        int i105;
        h9.ct ctVarB5;
        p69.j jVar7;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        ft ftVarR;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        Object objD;
        g62.c cVar3 = cVar;
        q14.c cVar4 = cVar2;
        p69.j jVar8 = jVar3;
        p69.k kVar3 = kVar;
        p69.l lVar4 = lVar2;
        dc dcVar2 = dcVar;
        Integer num2 = num;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1002999619);
        int iJ3 = g51.d.J3(bfVar, kVar, i24, i102, g51.d.H0(bfVar, gVar, i24, i102, g51.d.F4(bfVar, wVar, i24, i102, g51.d.DM(bfVar, num, i24, i102, g51.d.GM(bfVar, jVar, i24, g51.d.HJ(bfVar, b6Var, i24, g51.d.BR(bfVar, i, i24, g51.d.BB(bfVar, nVar, i24, g51.d.V(bfVar, fqVar, i24, g51.d.F(bfVar, dpVar, i24, i24))))))))));
        int i106 = i102 & 1024;
        if (i106 != 0) {
            i104 = i39 | 6;
        } else {
            i104 = i39;
            if ((i39 & 6) == 0) {
                i104 = i39 | (bfVar.M(z) ? 4 : 2);
            }
        }
        int i107 = i102 & 2048;
        if (i107 != 0) {
            i104 |= 48;
        } else if ((i39 & 48) == 0) {
            i104 |= bfVar.L(bool) ? 32 : 16;
        }
        int i108 = i102 & 4096;
        if (i108 != 0) {
            i104 |= 384;
        } else if ((i39 & 384) == 0) {
            i104 |= (i39 & 512) == 0 ? bfVar.L(jVar2) : bfVar.N(jVar2) ? 256 : 128;
        }
        int i109 = i102 & 8192;
        if (i109 != 0) {
            i104 |= 3072;
        } else if ((i39 & 3072) == 0) {
            i104 |= bfVar.N(gVar2) ? 2048 : 1024;
        }
        int i110 = i102 & 16384;
        if (i110 != 0) {
            i104 |= 24576;
        } else if ((i39 & 24576) == 0) {
            i104 |= (i39 & 32768) == 0 ? bfVar.L(list) : bfVar.N(list) ? 16384 : 8192;
        }
        int i111 = i102 & 32768;
        if (i111 != 0) {
            i104 |= 196608;
        } else if ((i39 & 196608) == 0) {
            i104 |= (i39 & 262144) == 0 ? bfVar.L(jVar3) : bfVar.N(jVar3) ? 131072 : 65536;
        }
        int i112 = 65536 & i102;
        if (i112 != 0) {
            i104 |= 1572864;
        } else if ((i39 & 1572864) == 0) {
            i104 |= bfVar.N(gVar3) ? 1048576 : 524288;
        }
        int i113 = i102 & 131072;
        if (i113 != 0) {
            i104 |= 12582912;
        } else if ((i39 & 12582912) == 0) {
            i104 |= (i39 & 16777216) == 0 ? bfVar.L(c2Var) : bfVar.N(c2Var) ? 8388608 : 4194304;
        }
        int i114 = i102 & 262144;
        if (i114 != 0) {
            i104 |= 100663296;
        } else if ((i39 & 100663296) == 0) {
            i104 |= (i39 & 134217728) == 0 ? bfVar.L(dcVar) : bfVar.N(dcVar) ? 67108864 : 33554432;
        }
        int i115 = i102 & 524288;
        if (i115 != 0) {
            i104 |= 805306368;
        } else if ((i39 & 805306368) == 0) {
            i104 |= bfVar.N(jVar4) ? 536870912 : 268435456;
        }
        int i116 = i102 & 1048576;
        if (i116 != 0) {
            i105 = i100 | 6;
        } else {
            i105 = i100;
            if ((i100 & 6) == 0) {
                i105 = i100 | (bfVar.N(bVar) ? 4 : 2);
            }
        }
        int i117 = i102 & 2097152;
        if (i117 != 0) {
            i105 |= 48;
        } else if ((i100 & 48) == 0) {
            i105 |= (i100 & 64) == 0 ? bfVar.L(jVar5) : bfVar.N(jVar5) ? 32 : 16;
        }
        int i118 = i102 & 4194304;
        if (i118 != 0) {
            i105 |= 384;
        } else if ((i100 & 384) == 0) {
            i105 |= bfVar.N(kVar2) ? 256 : 128;
        }
        int i119 = i102 & 8388608;
        if (i119 != 0) {
            i105 |= 3072;
        } else if ((i100 & 3072) == 0) {
            i105 |= bfVar.N(lVar) ? 2048 : 1024;
        }
        int i120 = i102 & 16777216;
        if (i120 != 0) {
            i105 |= 24576;
        } else if ((i100 & 24576) == 0) {
            i105 |= bfVar.N(lVar2) ? 16384 : 8192;
        }
        int i121 = i102 & 33554432;
        if (i121 != 0) {
            i105 |= 196608;
        } else if ((i100 & 196608) == 0) {
            i105 |= bfVar.N(jVar6) ? 131072 : 65536;
        }
        if ((i100 & 1572864) == 0) {
            int i122 = 524288;
            if ((i102 & 67108864) == 0) {
                if ((i100 & 2097152) == 0 ? bfVar.L(cVar) : bfVar.N(cVar)) {
                    i122 = 1048576;
                }
            }
            i105 |= i122;
        }
        if ((i100 & 12582912) == 0) {
            int i123 = 4194304;
            if ((i102 & 134217728) == 0 && bfVar.N(cVar2)) {
                i123 = 8388608;
            }
            i105 |= i123;
        }
        if ((i100 & 100663296) == 0) {
            int i124 = 33554432;
            if ((i102 & 268435456) == 0) {
                if ((i100 & 134217728) == 0 ? bfVar.L(b3Var) : bfVar.N(b3Var)) {
                    i124 = 67108864;
                }
            }
            i105 |= i124;
        }
        int i125 = i102 & 536870912;
        if (i125 != 0) {
            i105 |= 805306368;
        } else if ((i100 & 805306368) == 0) {
            i105 |= bfVar.M(z8) ? 536870912 : 268435456;
        }
        int i126 = i101;
        if ((i101 & 6) == 0) {
            int i127 = 2;
            if ((i102 & 1073741824) == 0 && bfVar.L(lVar3)) {
                i127 = 4;
            }
            i126 = i101 | i127;
        }
        int i128 = i103 & 1;
        if (i128 != 0) {
            i126 |= 48;
        } else if ((i101 & 48) == 0) {
            i126 |= !bfVar.L(bool2) ? 16 : 32;
        }
        int i129 = i103 & 2;
        if (i129 != 0) {
            i126 |= 384;
        } else if ((i101 & 384) == 0) {
            i126 |= !bfVar.M(z10) ? 128 : 256;
        }
        int i130 = i103 & 4;
        if (i130 != 0) {
            i126 |= 3072;
        } else if ((i101 & 3072) == 0) {
            i126 |= !bfVar.N(bVar2) ? 1024 : 2048;
        }
        int i131 = i103 & 8;
        if (i131 != 0) {
            i126 |= 24576;
        } else if ((i101 & 24576) == 0) {
            i126 |= !bfVar.L(bhVar) ? 8192 : 16384;
        }
        if (bfVar.C1(((iJ3 & 306783379) == 306783378 && (i104 & 306783379) == 306783378 && (i105 & 306783379) == 306783378 && (i126 & 9363) == 9362) ? false : true, iJ3 & 1)) {
            bfVar.C6();
            int i132 = i24 & 1;
            j6.s sVar = j6.s.CF;
            Object obj = h9.l.B;
            if (i132 == 0 || bfVar.BC()) {
                if ((i102 & 64) != 0) {
                    num2 = null;
                }
                if ((i102 & 128) != 0) {
                    wVar = sVar;
                }
                if ((i102 & 256) != 0) {
                    gVar = null;
                }
                if ((i102 & 512) != 0) {
                    kVar3 = null;
                }
                if (i106 != 0) {
                    z = false;
                }
                if (i107 != 0) {
                    bool = null;
                }
                if (i108 != 0) {
                    jVar2 = null;
                }
                if (i109 != 0) {
                    gVar2 = null;
                }
                if (i110 != 0) {
                    list = p52.v.T("inline", "fullscreen");
                }
                if (i111 != 0) {
                    jVar8 = null;
                }
                if (i112 != 0) {
                    gVar3 = null;
                }
                if (i113 != 0) {
                    c2Var = null;
                }
                if (i114 != 0) {
                    dcVar2 = null;
                }
                if (i115 != 0) {
                    jVar4 = null;
                }
                if (i116 != 0) {
                    bVar = null;
                }
                if (i117 != 0) {
                    jVar5 = null;
                }
                if (i118 != 0) {
                    kVar2 = null;
                }
                if (i119 != 0) {
                    lVar = null;
                }
                if (i120 != 0) {
                    lVar4 = null;
                }
                if (i121 != 0) {
                    jVar6 = null;
                }
                if ((i102 & 67108864) != 0) {
                    cVar3 = (g62.c) g17.b.C(g62.c.class, bfVar);
                    i105 &= -3670017;
                }
                if ((i102 & 134217728) != 0) {
                    cVar4 = (q14.c) g17.b.C(q14.c.class, bfVar);
                    i105 &= -29360129;
                }
                if ((i102 & 268435456) != 0) {
                    b3Var = (d57.b3) g17.b.C(d57.b3.class, bfVar);
                    i105 &= -234881025;
                }
                if (i125 != 0) {
                    z8 = false;
                }
                if ((i102 & 1073741824) != 0) {
                    lVar3 = f48.l.JX;
                    i126 &= -15;
                }
                if (i128 != 0) {
                    bool2 = null;
                }
                if (i129 != 0) {
                    z10 = false;
                }
                if (i130 != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == obj) {
                        objBV = new b7.m((byte) 27);
                        bfVar.CQ(objBV);
                    }
                    bVar2 = (p69.b) objBV;
                }
                if (i131 != 0) {
                    bhVar = null;
                }
            } else {
                bfVar.C4();
                if ((i102 & 67108864) != 0) {
                    i105 &= -3670017;
                }
                if ((i102 & 134217728) != 0) {
                    i105 &= -29360129;
                }
                if ((i102 & 268435456) != 0) {
                    i105 &= -234881025;
                }
                if ((i102 & 1073741824) != 0) {
                    i126 &= -15;
                }
            }
            bfVar.B0();
            final h hVarH = fg.H(bfVar);
            c2 c2Var2 = null;
            if (c2Var != null) {
                hVarH.getClass();
                c2Var2 = c2Var;
            }
            boolean zL = bfVar.L(dpVar.getId());
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == obj) {
                objBV2 = Boolean.valueOf(hVarH.F());
                bfVar.CQ(objBV2);
            }
            p69.l lVar5 = lVar4;
            num = num2;
            kVar = kVar3;
            jVar3 = jVar8;
            dcVar = dcVar2;
            lVar2 = lVar4;
            cVar = cVar3;
            cVar2 = cVar4;
            if (((Boolean) objBV2).booleanValue()) {
                bfVar.CD(-267697904);
                String id = dpVar.getId();
                boolean zD = g51.r.D(i105, 16384);
                Object objBV3 = bfVar.BV();
                if (zD || objBV3 == obj) {
                    objBV3 = new f9(lVar5, (byte) 0);
                    bfVar.CQ(objBV3);
                }
                h9.j.L(bfVar, id, (p69.j) objBV3);
                bfVar.B4();
                h9.ct ctVarB6 = bfVar.B5();
                if (ctVarB6 != null) {
                    final byte b = 3;
                    ctVarB6.J(new p69.j() { // from class: i02.dt
                        @Override // p69.j
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i133 = i101;
                            int i134 = i100;
                            int i135 = i39;
                            int i136 = i24;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iC2 = h9.j.C2(i136 | 1);
                                    int iC3 = h9.j.C2(i135);
                                    int iC4 = h9.j.C2(i134);
                                    int iC5 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC2, iC3, iC4, iC5, i102, i103);
                                    break;
                                case 1:
                                    ((Integer) obj3).getClass();
                                    int iC6 = h9.j.C2(i136 | 1);
                                    int iC7 = h9.j.C2(i135);
                                    int iC8 = h9.j.C2(i134);
                                    int iC9 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC6, iC7, iC8, iC9, i102, i103);
                                    break;
                                case 2:
                                    ((Integer) obj3).getClass();
                                    int iC10 = h9.j.C2(i136 | 1);
                                    int iC11 = h9.j.C2(i135);
                                    int iC12 = h9.j.C2(i134);
                                    int iC13 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC10, iC11, iC12, iC13, i102, i103);
                                    break;
                                case 3:
                                    ((Integer) obj3).intValue();
                                    int iC14 = h9.j.C2(i136 | 1);
                                    int iC15 = h9.j.C2(i135);
                                    int iC16 = h9.j.C2(i134);
                                    int iC17 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC14, iC15, iC16, iC17, i102, i103);
                                    break;
                                case 4:
                                    ((Integer) obj3).intValue();
                                    int iC18 = h9.j.C2(i136 | 1);
                                    int iC19 = h9.j.C2(i135);
                                    int iC20 = h9.j.C2(i134);
                                    int iC21 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC18, iC19, iC20, iC21, i102, i103);
                                    break;
                                case 5:
                                    ((Integer) obj3).intValue();
                                    int iC22 = h9.j.C2(i136 | 1);
                                    int iC23 = h9.j.C2(i135);
                                    int iC24 = h9.j.C2(i134);
                                    int iC25 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC22, iC23, iC24, iC25, i102, i103);
                                    break;
                                case 6:
                                    ((Integer) obj3).intValue();
                                    int iC26 = h9.j.C2(i136 | 1);
                                    int iC27 = h9.j.C2(i135);
                                    int iC28 = h9.j.C2(i134);
                                    int iC29 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC26, iC27, iC28, iC29, i102, i103);
                                    break;
                                case 7:
                                    ((Integer) obj3).getClass();
                                    int iC30 = h9.j.C2(i136 | 1);
                                    int iC31 = h9.j.C2(i135);
                                    int iC32 = h9.j.C2(i134);
                                    int iC33 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC30, iC31, iC32, iC33, i102, i103);
                                    break;
                                case 8:
                                    ((Integer) obj3).getClass();
                                    int iC34 = h9.j.C2(i136 | 1);
                                    int iC35 = h9.j.C2(i135);
                                    int iC36 = h9.j.C2(i134);
                                    int iC37 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC34, iC35, iC36, iC37, i102, i103);
                                    break;
                                case 9:
                                    ((Integer) obj3).getClass();
                                    int iC38 = h9.j.C2(i136 | 1);
                                    int iC39 = h9.j.C2(i135);
                                    int iC40 = h9.j.C2(i134);
                                    int iC41 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC38, iC39, iC40, iC41, i102, i103);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iC42 = h9.j.C2(i136 | 1);
                                    int iC43 = h9.j.C2(i135);
                                    int iC44 = h9.j.C2(i134);
                                    int iC45 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC42, iC43, iC44, iC45, i102, i103);
                                    break;
                            }
                            return b2Var;
                        }
                    });
                    return;
                }
                return;
            }
            bfVar.CD(-267523963);
            bfVar.B4();
            String strJ = hVarH.J();
            if (strJ != null) {
                bfVar.CD(-267274847);
                String id2 = dpVar.getId();
                boolean zD2 = g51.r.D(i105, 16384) | bfVar.L(strJ);
                Object objBV4 = bfVar.BV();
                if (zD2 || objBV4 == obj) {
                    objBV4 = new h35.f(lVar5, strJ, (byte) 23);
                    bfVar.CQ(objBV4);
                }
                h9.j.L(bfVar, id2, (p69.j) objBV4);
                bfVar.B4();
                h9.ct ctVarB7 = bfVar.B5();
                if (ctVarB7 != null) {
                    final byte b44 = 5;
                    ctVarB7.J(new p69.j() { // from class: i02.dt
                        @Override // p69.j
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b410 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i133 = i101;
                            int i134 = i100;
                            int i135 = i39;
                            int i136 = i24;
                            switch (b410) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iC2 = h9.j.C2(i136 | 1);
                                    int iC3 = h9.j.C2(i135);
                                    int iC4 = h9.j.C2(i134);
                                    int iC5 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC2, iC3, iC4, iC5, i102, i103);
                                    break;
                                case 1:
                                    ((Integer) obj3).getClass();
                                    int iC6 = h9.j.C2(i136 | 1);
                                    int iC7 = h9.j.C2(i135);
                                    int iC8 = h9.j.C2(i134);
                                    int iC9 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC6, iC7, iC8, iC9, i102, i103);
                                    break;
                                case 2:
                                    ((Integer) obj3).getClass();
                                    int iC10 = h9.j.C2(i136 | 1);
                                    int iC11 = h9.j.C2(i135);
                                    int iC12 = h9.j.C2(i134);
                                    int iC13 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC10, iC11, iC12, iC13, i102, i103);
                                    break;
                                case 3:
                                    ((Integer) obj3).intValue();
                                    int iC14 = h9.j.C2(i136 | 1);
                                    int iC15 = h9.j.C2(i135);
                                    int iC16 = h9.j.C2(i134);
                                    int iC17 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC14, iC15, iC16, iC17, i102, i103);
                                    break;
                                case 4:
                                    ((Integer) obj3).intValue();
                                    int iC18 = h9.j.C2(i136 | 1);
                                    int iC19 = h9.j.C2(i135);
                                    int iC20 = h9.j.C2(i134);
                                    int iC21 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC18, iC19, iC20, iC21, i102, i103);
                                    break;
                                case 5:
                                    ((Integer) obj3).intValue();
                                    int iC22 = h9.j.C2(i136 | 1);
                                    int iC23 = h9.j.C2(i135);
                                    int iC24 = h9.j.C2(i134);
                                    int iC25 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC22, iC23, iC24, iC25, i102, i103);
                                    break;
                                case 6:
                                    ((Integer) obj3).intValue();
                                    int iC26 = h9.j.C2(i136 | 1);
                                    int iC27 = h9.j.C2(i135);
                                    int iC28 = h9.j.C2(i134);
                                    int iC29 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC26, iC27, iC28, iC29, i102, i103);
                                    break;
                                case 7:
                                    ((Integer) obj3).getClass();
                                    int iC30 = h9.j.C2(i136 | 1);
                                    int iC31 = h9.j.C2(i135);
                                    int iC32 = h9.j.C2(i134);
                                    int iC33 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC30, iC31, iC32, iC33, i102, i103);
                                    break;
                                case 8:
                                    ((Integer) obj3).getClass();
                                    int iC34 = h9.j.C2(i136 | 1);
                                    int iC35 = h9.j.C2(i135);
                                    int iC36 = h9.j.C2(i134);
                                    int iC37 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC34, iC35, iC36, iC37, i102, i103);
                                    break;
                                case 9:
                                    ((Integer) obj3).getClass();
                                    int iC38 = h9.j.C2(i136 | 1);
                                    int iC39 = h9.j.C2(i135);
                                    int iC40 = h9.j.C2(i134);
                                    int iC41 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC38, iC39, iC40, iC41, i102, i103);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iC42 = h9.j.C2(i136 | 1);
                                    int iC43 = h9.j.C2(i135);
                                    int iC44 = h9.j.C2(i134);
                                    int iC45 = h9.j.C2(i133);
                                    fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC42, iC43, iC44, iC45, i102, i103);
                                    break;
                            }
                            return b2Var;
                        }
                    });
                    return;
                }
                return;
            }
            bfVar.CD(-267117243);
            bfVar.B4();
            k84.hn hnVarH = hVarH.H();
            boolean zL2 = bfVar.L(dpVar.getId());
            Object objBV5 = bfVar.BV();
            if (zL2 || objBV5 == obj) {
                objBV5 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV5);
            }
            h9.c6 c6Var = (h9.c6) objBV5;
            if (hnVarH.H() != k84.hm.CH) {
                boolean zN = N(c6Var);
                k84.hm hmVar = k84.hm.CG;
                if (!zN || hnVarH.H() != hmVar) {
                    bfVar.CD(-266333563);
                    bfVar.B4();
                    float fB = ((o6.d) bfVar.Q(m4.cm.H)).B();
                    final Integer numD = hVarH.D();
                    final int iV = bj.V(fB, h.N(bfVar), numD);
                    final z9.b4 b4Var = (z9.b4) bfVar.Q(b00.b1.B);
                    hVarH.B(bfVar, 0);
                    final p69.j jVar9 = (p69.j) bfVar.Q(B);
                    final String strB7 = f07.b5.B7(bfVar);
                    final g56.k kVarS = S(bfVar);
                    b3Var.getClass();
                    boolean zL3 = bfVar.L("1.261211.51");
                    Object objBV6 = bfVar.BV();
                    if (zL3 || objBV6 == obj) {
                        objBV6 = "claude-android/1.261211.51";
                        bfVar.CQ("claude-android/1.261211.51");
                    }
                    final String str = (String) objBV6;
                    if (dpVar.B49() != null && dpVar.B40() == null) {
                        bfVar.CD(-264775720);
                        String id3 = dpVar.getId();
                        boolean zD3 = g51.r.D(i105, 16384);
                        Object objBV7 = bfVar.BV();
                        if (zD3 || objBV7 == obj) {
                            objBV7 = new f9(lVar5, (byte) 1);
                            bfVar.CQ(objBV7);
                        }
                        h9.j.L(bfVar, id3, (p69.j) objBV7);
                        bfVar.B4();
                        h9.ct ctVarB8 = bfVar.B5();
                        if (ctVarB8 != null) {
                            final byte b56 = 7;
                            ctVarB8.J(new p69.j() { // from class: i02.dt
                                @Override // p69.j
                                public final Object invoke(Object obj2, Object obj3) {
                                    byte b410 = b56;
                                    p51.b2 b2Var = p51.b2.B;
                                    int i133 = i101;
                                    int i134 = i100;
                                    int i135 = i39;
                                    int i136 = i24;
                                    switch (b410) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iC2 = h9.j.C2(i136 | 1);
                                            int iC3 = h9.j.C2(i135);
                                            int iC4 = h9.j.C2(i134);
                                            int iC5 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC2, iC3, iC4, iC5, i102, i103);
                                            break;
                                        case 1:
                                            ((Integer) obj3).getClass();
                                            int iC6 = h9.j.C2(i136 | 1);
                                            int iC7 = h9.j.C2(i135);
                                            int iC8 = h9.j.C2(i134);
                                            int iC9 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC6, iC7, iC8, iC9, i102, i103);
                                            break;
                                        case 2:
                                            ((Integer) obj3).getClass();
                                            int iC10 = h9.j.C2(i136 | 1);
                                            int iC11 = h9.j.C2(i135);
                                            int iC12 = h9.j.C2(i134);
                                            int iC13 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC10, iC11, iC12, iC13, i102, i103);
                                            break;
                                        case 3:
                                            ((Integer) obj3).intValue();
                                            int iC14 = h9.j.C2(i136 | 1);
                                            int iC15 = h9.j.C2(i135);
                                            int iC16 = h9.j.C2(i134);
                                            int iC17 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC14, iC15, iC16, iC17, i102, i103);
                                            break;
                                        case 4:
                                            ((Integer) obj3).intValue();
                                            int iC18 = h9.j.C2(i136 | 1);
                                            int iC19 = h9.j.C2(i135);
                                            int iC20 = h9.j.C2(i134);
                                            int iC21 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC18, iC19, iC20, iC21, i102, i103);
                                            break;
                                        case 5:
                                            ((Integer) obj3).intValue();
                                            int iC22 = h9.j.C2(i136 | 1);
                                            int iC23 = h9.j.C2(i135);
                                            int iC24 = h9.j.C2(i134);
                                            int iC25 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC22, iC23, iC24, iC25, i102, i103);
                                            break;
                                        case 6:
                                            ((Integer) obj3).intValue();
                                            int iC26 = h9.j.C2(i136 | 1);
                                            int iC27 = h9.j.C2(i135);
                                            int iC28 = h9.j.C2(i134);
                                            int iC29 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC26, iC27, iC28, iC29, i102, i103);
                                            break;
                                        case 7:
                                            ((Integer) obj3).getClass();
                                            int iC30 = h9.j.C2(i136 | 1);
                                            int iC31 = h9.j.C2(i135);
                                            int iC32 = h9.j.C2(i134);
                                            int iC33 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC30, iC31, iC32, iC33, i102, i103);
                                            break;
                                        case 8:
                                            ((Integer) obj3).getClass();
                                            int iC34 = h9.j.C2(i136 | 1);
                                            int iC35 = h9.j.C2(i135);
                                            int iC36 = h9.j.C2(i134);
                                            int iC37 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC34, iC35, iC36, iC37, i102, i103);
                                            break;
                                        case 9:
                                            ((Integer) obj3).getClass();
                                            int iC38 = h9.j.C2(i136 | 1);
                                            int iC39 = h9.j.C2(i135);
                                            int iC40 = h9.j.C2(i134);
                                            int iC41 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC38, iC39, iC40, iC41, i102, i103);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iC42 = h9.j.C2(i136 | 1);
                                            int iC43 = h9.j.C2(i135);
                                            int iC44 = h9.j.C2(i134);
                                            int iC45 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC42, iC43, iC44, iC45, i102, i103);
                                            break;
                                    }
                                    return b2Var;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    bfVar.CD(-264455707);
                    bfVar.B4();
                    final cl clVar = (cl) g17.b.C(cl.class, bfVar);
                    final bp bpVar = (bp) g17.b.C(bp.class, bfVar);
                    final k08.bk bkVar = (k08.bk) g17.b.C(k08.bk.class, bfVar);
                    boolean zL4 = bfVar.L(dpVar.getId());
                    Object objBV8 = bfVar.BV();
                    if (zL4 || objBV8 == obj) {
                        objBV8 = h0.ct.B0(bfVar);
                    }
                    m3.cf cfVar = (m3.cf) objBV8;
                    boolean zL5 = bfVar.L(dpVar.getId());
                    Object objBV9 = bfVar.BV();
                    if (zL5 || objBV9 == obj) {
                        objBV9 = new k84.cl();
                        bfVar.CQ(objBV9);
                    }
                    final k84.cl clVar2 = (k84.cl) objBV9;
                    boolean zL6 = bfVar.L(b4Var);
                    Object objBV10 = bfVar.BV();
                    if (zL6 || objBV10 == obj) {
                        objBV10 = h9.j.BH(Boolean.valueOf(b4Var.getLifecycle().C().B(z9.w.CJ)));
                        bfVar.CQ(objBV10);
                    }
                    h9.c6 c6Var2 = (h9.c6) objBV10;
                    h47.d.W(b4Var, null, (p69.g) g51.r.C(bfVar, bfVar.L(c6Var2), new h48.cs(c6Var2, (byte) 17)), bfVar, 0, 2);
                    Integer num3 = num2;
                    if (fqVar.F.get(dpVar.getId()) == null && !M(c6Var2)) {
                        bfVar.CD(-262648500);
                        h9.j.L(bfVar, dpVar.getId(), (p69.j) g51.r.C(bfVar, g51.r.D(iJ3, 4), new f3(dpVar, (byte) 0)));
                        e4.z.B(e4.dn.K(e4.dn.H(wVar, 1.0f), L(cfVar, i, num3, iV)), bfVar, 0);
                        bfVar.B4();
                        h9.ct ctVarB9 = bfVar.B5();
                        if (ctVarB9 != null) {
                            final byte b78 = 8;
                            ctVarB9.J(new p69.j() { // from class: i02.dt
                                @Override // p69.j
                                public final Object invoke(Object obj2, Object obj3) {
                                    byte b410 = b78;
                                    p51.b2 b2Var = p51.b2.B;
                                    int i133 = i101;
                                    int i134 = i100;
                                    int i135 = i39;
                                    int i136 = i24;
                                    switch (b410) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iC2 = h9.j.C2(i136 | 1);
                                            int iC3 = h9.j.C2(i135);
                                            int iC4 = h9.j.C2(i134);
                                            int iC5 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC2, iC3, iC4, iC5, i102, i103);
                                            break;
                                        case 1:
                                            ((Integer) obj3).getClass();
                                            int iC6 = h9.j.C2(i136 | 1);
                                            int iC7 = h9.j.C2(i135);
                                            int iC8 = h9.j.C2(i134);
                                            int iC9 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC6, iC7, iC8, iC9, i102, i103);
                                            break;
                                        case 2:
                                            ((Integer) obj3).getClass();
                                            int iC10 = h9.j.C2(i136 | 1);
                                            int iC11 = h9.j.C2(i135);
                                            int iC12 = h9.j.C2(i134);
                                            int iC13 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC10, iC11, iC12, iC13, i102, i103);
                                            break;
                                        case 3:
                                            ((Integer) obj3).intValue();
                                            int iC14 = h9.j.C2(i136 | 1);
                                            int iC15 = h9.j.C2(i135);
                                            int iC16 = h9.j.C2(i134);
                                            int iC17 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC14, iC15, iC16, iC17, i102, i103);
                                            break;
                                        case 4:
                                            ((Integer) obj3).intValue();
                                            int iC18 = h9.j.C2(i136 | 1);
                                            int iC19 = h9.j.C2(i135);
                                            int iC20 = h9.j.C2(i134);
                                            int iC21 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC18, iC19, iC20, iC21, i102, i103);
                                            break;
                                        case 5:
                                            ((Integer) obj3).intValue();
                                            int iC22 = h9.j.C2(i136 | 1);
                                            int iC23 = h9.j.C2(i135);
                                            int iC24 = h9.j.C2(i134);
                                            int iC25 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC22, iC23, iC24, iC25, i102, i103);
                                            break;
                                        case 6:
                                            ((Integer) obj3).intValue();
                                            int iC26 = h9.j.C2(i136 | 1);
                                            int iC27 = h9.j.C2(i135);
                                            int iC28 = h9.j.C2(i134);
                                            int iC29 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC26, iC27, iC28, iC29, i102, i103);
                                            break;
                                        case 7:
                                            ((Integer) obj3).getClass();
                                            int iC30 = h9.j.C2(i136 | 1);
                                            int iC31 = h9.j.C2(i135);
                                            int iC32 = h9.j.C2(i134);
                                            int iC33 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC30, iC31, iC32, iC33, i102, i103);
                                            break;
                                        case 8:
                                            ((Integer) obj3).getClass();
                                            int iC34 = h9.j.C2(i136 | 1);
                                            int iC35 = h9.j.C2(i135);
                                            int iC36 = h9.j.C2(i134);
                                            int iC37 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC34, iC35, iC36, iC37, i102, i103);
                                            break;
                                        case 9:
                                            ((Integer) obj3).getClass();
                                            int iC38 = h9.j.C2(i136 | 1);
                                            int iC39 = h9.j.C2(i135);
                                            int iC40 = h9.j.C2(i134);
                                            int iC41 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC38, iC39, iC40, iC41, i102, i103);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iC42 = h9.j.C2(i136 | 1);
                                            int iC43 = h9.j.C2(i135);
                                            int iC44 = h9.j.C2(i134);
                                            int iC45 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC42, iC43, iC44, iC45, i102, i103);
                                            break;
                                    }
                                    return b2Var;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    bfVar.CD(-262409211);
                    bfVar.B4();
                    if (fqVar.F.get(dpVar.getId()) == null && !((Boolean) bVar2.invoke()).booleanValue()) {
                        bfVar.CD(-262328549);
                        h9.j.L(bfVar, dpVar.getId(), (p69.j) g51.r.C(bfVar, g51.r.D(iJ3, 4), new f3(dpVar, (byte) 1)));
                        e4.z.B(e4.dn.K(e4.dn.H(wVar, 1.0f), L(cfVar, i, num3, iV)), bfVar, 0);
                        bfVar.B4();
                        h9.ct ctVarB10 = bfVar.B5();
                        if (ctVarB10 != null) {
                            final byte b88 = 9;
                            ctVarB10.J(new p69.j() { // from class: i02.dt
                                @Override // p69.j
                                public final Object invoke(Object obj2, Object obj3) {
                                    byte b410 = b88;
                                    p51.b2 b2Var = p51.b2.B;
                                    int i133 = i101;
                                    int i134 = i100;
                                    int i135 = i39;
                                    int i136 = i24;
                                    switch (b410) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iC2 = h9.j.C2(i136 | 1);
                                            int iC3 = h9.j.C2(i135);
                                            int iC4 = h9.j.C2(i134);
                                            int iC5 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC2, iC3, iC4, iC5, i102, i103);
                                            break;
                                        case 1:
                                            ((Integer) obj3).getClass();
                                            int iC6 = h9.j.C2(i136 | 1);
                                            int iC7 = h9.j.C2(i135);
                                            int iC8 = h9.j.C2(i134);
                                            int iC9 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC6, iC7, iC8, iC9, i102, i103);
                                            break;
                                        case 2:
                                            ((Integer) obj3).getClass();
                                            int iC10 = h9.j.C2(i136 | 1);
                                            int iC11 = h9.j.C2(i135);
                                            int iC12 = h9.j.C2(i134);
                                            int iC13 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC10, iC11, iC12, iC13, i102, i103);
                                            break;
                                        case 3:
                                            ((Integer) obj3).intValue();
                                            int iC14 = h9.j.C2(i136 | 1);
                                            int iC15 = h9.j.C2(i135);
                                            int iC16 = h9.j.C2(i134);
                                            int iC17 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC14, iC15, iC16, iC17, i102, i103);
                                            break;
                                        case 4:
                                            ((Integer) obj3).intValue();
                                            int iC18 = h9.j.C2(i136 | 1);
                                            int iC19 = h9.j.C2(i135);
                                            int iC20 = h9.j.C2(i134);
                                            int iC21 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC18, iC19, iC20, iC21, i102, i103);
                                            break;
                                        case 5:
                                            ((Integer) obj3).intValue();
                                            int iC22 = h9.j.C2(i136 | 1);
                                            int iC23 = h9.j.C2(i135);
                                            int iC24 = h9.j.C2(i134);
                                            int iC25 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC22, iC23, iC24, iC25, i102, i103);
                                            break;
                                        case 6:
                                            ((Integer) obj3).intValue();
                                            int iC26 = h9.j.C2(i136 | 1);
                                            int iC27 = h9.j.C2(i135);
                                            int iC28 = h9.j.C2(i134);
                                            int iC29 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC26, iC27, iC28, iC29, i102, i103);
                                            break;
                                        case 7:
                                            ((Integer) obj3).getClass();
                                            int iC30 = h9.j.C2(i136 | 1);
                                            int iC31 = h9.j.C2(i135);
                                            int iC32 = h9.j.C2(i134);
                                            int iC33 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC30, iC31, iC32, iC33, i102, i103);
                                            break;
                                        case 8:
                                            ((Integer) obj3).getClass();
                                            int iC34 = h9.j.C2(i136 | 1);
                                            int iC35 = h9.j.C2(i135);
                                            int iC36 = h9.j.C2(i134);
                                            int iC37 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC34, iC35, iC36, iC37, i102, i103);
                                            break;
                                        case 9:
                                            ((Integer) obj3).getClass();
                                            int iC38 = h9.j.C2(i136 | 1);
                                            int iC39 = h9.j.C2(i135);
                                            int iC40 = h9.j.C2(i134);
                                            int iC41 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC38, iC39, iC40, iC41, i102, i103);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iC42 = h9.j.C2(i136 | 1);
                                            int iC43 = h9.j.C2(i135);
                                            int iC44 = h9.j.C2(i134);
                                            int iC45 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC42, iC43, iC44, iC45, i102, i103);
                                            break;
                                    }
                                    return b2Var;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    bfVar.CD(-262072923);
                    bfVar.B4();
                    if (hnVarH.H() == hmVar) {
                        bfVar.CD(-262000135);
                        h9.j.L(bfVar, dpVar.getId(), (p69.j) g51.r.C(bfVar, bfVar.N(hnVarH) | bfVar.L(c6Var), new h78.n(hnVarH, c6Var, (byte) 1)));
                        e4.z.B(e4.dn.K(e4.dn.H(wVar, 1.0f), L(cfVar, i, num3, iV)), bfVar, 0);
                        bfVar.B4();
                        h9.ct ctVarB11 = bfVar.B5();
                        if (ctVarB11 != null) {
                            final byte b100 = 10;
                            ctVarB11.J(new p69.j() { // from class: i02.dt
                                @Override // p69.j
                                public final Object invoke(Object obj2, Object obj3) {
                                    byte b410 = b100;
                                    p51.b2 b2Var = p51.b2.B;
                                    int i133 = i101;
                                    int i134 = i100;
                                    int i135 = i39;
                                    int i136 = i24;
                                    switch (b410) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iC2 = h9.j.C2(i136 | 1);
                                            int iC3 = h9.j.C2(i135);
                                            int iC4 = h9.j.C2(i134);
                                            int iC5 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC2, iC3, iC4, iC5, i102, i103);
                                            break;
                                        case 1:
                                            ((Integer) obj3).getClass();
                                            int iC6 = h9.j.C2(i136 | 1);
                                            int iC7 = h9.j.C2(i135);
                                            int iC8 = h9.j.C2(i134);
                                            int iC9 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC6, iC7, iC8, iC9, i102, i103);
                                            break;
                                        case 2:
                                            ((Integer) obj3).getClass();
                                            int iC10 = h9.j.C2(i136 | 1);
                                            int iC11 = h9.j.C2(i135);
                                            int iC12 = h9.j.C2(i134);
                                            int iC13 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC10, iC11, iC12, iC13, i102, i103);
                                            break;
                                        case 3:
                                            ((Integer) obj3).intValue();
                                            int iC14 = h9.j.C2(i136 | 1);
                                            int iC15 = h9.j.C2(i135);
                                            int iC16 = h9.j.C2(i134);
                                            int iC17 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC14, iC15, iC16, iC17, i102, i103);
                                            break;
                                        case 4:
                                            ((Integer) obj3).intValue();
                                            int iC18 = h9.j.C2(i136 | 1);
                                            int iC19 = h9.j.C2(i135);
                                            int iC20 = h9.j.C2(i134);
                                            int iC21 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC18, iC19, iC20, iC21, i102, i103);
                                            break;
                                        case 5:
                                            ((Integer) obj3).intValue();
                                            int iC22 = h9.j.C2(i136 | 1);
                                            int iC23 = h9.j.C2(i135);
                                            int iC24 = h9.j.C2(i134);
                                            int iC25 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC22, iC23, iC24, iC25, i102, i103);
                                            break;
                                        case 6:
                                            ((Integer) obj3).intValue();
                                            int iC26 = h9.j.C2(i136 | 1);
                                            int iC27 = h9.j.C2(i135);
                                            int iC28 = h9.j.C2(i134);
                                            int iC29 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC26, iC27, iC28, iC29, i102, i103);
                                            break;
                                        case 7:
                                            ((Integer) obj3).getClass();
                                            int iC30 = h9.j.C2(i136 | 1);
                                            int iC31 = h9.j.C2(i135);
                                            int iC32 = h9.j.C2(i134);
                                            int iC33 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC30, iC31, iC32, iC33, i102, i103);
                                            break;
                                        case 8:
                                            ((Integer) obj3).getClass();
                                            int iC34 = h9.j.C2(i136 | 1);
                                            int iC35 = h9.j.C2(i135);
                                            int iC36 = h9.j.C2(i134);
                                            int iC37 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC34, iC35, iC36, iC37, i102, i103);
                                            break;
                                        case 9:
                                            ((Integer) obj3).getClass();
                                            int iC38 = h9.j.C2(i136 | 1);
                                            int iC39 = h9.j.C2(i135);
                                            int iC40 = h9.j.C2(i134);
                                            int iC41 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC38, iC39, iC40, iC41, i102, i103);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iC42 = h9.j.C2(i136 | 1);
                                            int iC43 = h9.j.C2(i135);
                                            int iC44 = h9.j.C2(i134);
                                            int iC45 = h9.j.C2(i133);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj2, iC42, iC43, iC44, iC45, i102, i103);
                                            break;
                                    }
                                    return b2Var;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    bfVar.CD(-261804091);
                    bfVar.B4();
                    boolean zD4 = g51.r.D(iJ3, 4);
                    int i133 = (3670016 & i105) ^ 1572864;
                    if (i133 <= 1048576 || !bfVar.N(cVar3)) {
                        z11 = (i105 & 1572864) == 1048576;
                    }
                    boolean z26 = zD4 | z11;
                    int i134 = i104 & 458752;
                    if (i134 != 131072) {
                        z12 = false;
                        if ((i104 & 262144) != 0 && bfVar.N(jVar8)) {
                            z12 = true;
                        }
                    } else {
                        z12 = true;
                    }
                    boolean z27 = z26 | z12;
                    int i135 = 1879048192 & iJ3;
                    if (i135 != 536870912) {
                        z13 = false;
                        if ((iJ3 & 1073741824) != 0 && bfVar.N(kVar3)) {
                            z13 = true;
                        }
                    } else {
                        z13 = true;
                    }
                    boolean zL7 = bfVar.L(str) | bfVar.N(hVarH) | z13 | z27 | g51.r.D(i104, 4) | bfVar.N(bpVar) | bfVar.L(bkVar) | g51.r.D(i104, 1048576) | bfVar.N(c2Var2) | bfVar.N(jVar9) | bfVar.J(kVarS.ordinal()) | bfVar.L(strB7) | g51.r.D(i104, 32) | bfVar.J(iV);
                    int i136 = i104 & 57344;
                    if (i136 != 16384) {
                        z14 = false;
                        if ((i104 & 32768) != 0 && bfVar.N(list)) {
                            z14 = true;
                        }
                    } else {
                        z14 = true;
                    }
                    boolean z28 = zL7 | z14;
                    int i137 = iJ3 & 57344;
                    if (i137 != 16384) {
                        z15 = false;
                        if ((iJ3 & 32768) != 0 && bfVar.N(b6Var)) {
                            z15 = true;
                        }
                    } else {
                        z15 = true;
                    }
                    boolean zD5 = g51.r.D(iJ3, 256) | g51.r.D(i105, 536870912) | z15 | z28 | bfVar.N(cVar4);
                    boolean z29 = true;
                    if ((((i126 & 14) ^ 6) <= 4 || !bfVar.L(lVar3)) && (i126 & 6) != 4) {
                        z29 = false;
                    }
                    final g62.c cVar5 = cVar3;
                    final boolean z30 = z8;
                    final q14.c cVar6 = cVar4;
                    final f48.l lVar6 = lVar3;
                    final Boolean bool3 = bool2;
                    final boolean z31 = z10;
                    final List list2 = list;
                    final p69.j jVar10 = jVar8;
                    final p69.k kVar4 = kVar3;
                    final boolean z32 = z;
                    final Boolean bool4 = bool;
                    final p69.g gVar4 = gVar3;
                    final c2 c2Var3 = c2Var2;
                    p69.b bVar3 = (p69.b) g51.r.C(bfVar, g51.r.D(i126, 288) | z29 | zD5, new p69.b() { // from class: i02.f0
                        /* JADX WARN: Code duplicated, block: B:53:0x0232 A[Catch: all -> 0x0197, TryCatch #0 {all -> 0x0197, blocks: (B:28:0x0147, B:30:0x0186, B:32:0x018a, B:36:0x01aa, B:38:0x01e3, B:39:0x01e7, B:41:0x020d, B:48:0x0220, B:52:0x022d, B:62:0x024e, B:53:0x0232, B:55:0x0238, B:42:0x0210, B:44:0x0218, B:35:0x019a, B:29:0x0163), top: B:73:0x0145 }] */
                        /* JADX WARN: Code duplicated, block: B:55:0x0238 A[Catch: all -> 0x0197, TryCatch #0 {all -> 0x0197, blocks: (B:28:0x0147, B:30:0x0186, B:32:0x018a, B:36:0x01aa, B:38:0x01e3, B:39:0x01e7, B:41:0x020d, B:48:0x0220, B:52:0x022d, B:62:0x024e, B:53:0x0232, B:55:0x0238, B:42:0x0210, B:44:0x0218, B:35:0x019a, B:29:0x0163), top: B:73:0x0145 }] */
                        /* JADX WARN: Code duplicated, block: B:58:0x0242  */
                        /* JADX WARN: Code duplicated, block: B:61:0x024b  */
                        /* JADX WARN: Instruction removed from duplicated block: B:53:0x0232, please report this as an issue */
                        @Override // p69.b
                        public final Object invoke() throws Throwable {
                            p51.k kVar5;
                            fs fsVar;
                            p51.k kVar6;
                            Long l;
                            long jLongValue;
                            g62.c cVar7 = cVar5;
                            dp dpVar2 = dpVar;
                            h hVar = hVarH;
                            boolean z33 = z30;
                            q14.c cVar8 = cVar6;
                            f48.n nVar2 = nVar;
                            f48.l lVar7 = lVar6;
                            Boolean bool5 = bool3;
                            boolean z34 = z31;
                            int i138 = iV;
                            String str2 = str;
                            List list3 = list2;
                            i03.b6 b6Var2 = b6Var;
                            p69.j jVar11 = jVar10;
                            p69.k kVar7 = kVar4;
                            boolean z35 = z32;
                            bp bpVar2 = bpVar;
                            k08.bk bkVar2 = bkVar;
                            g56.k kVar8 = kVarS;
                            String str3 = strB7;
                            Boolean bool6 = bool4;
                            p69.g gVar5 = gVar4;
                            c2 c2Var4 = c2Var3;
                            p69.j jVar12 = jVar9;
                            g31.d dVar = g31.d.CG;
                            c48.m mVar2 = g31.l.B;
                            if (mVar2 != null && mVar2.H(dVar)) {
                                mVar2.J(dVar, "McpAppViewHost", "Creating new WebView holder for " + dpVar2.B);
                            }
                            h94.p pVar = new h94.p(0, cVar7, null, "", "6494c51b6f2e", 0, (byte) 24);
                            h94.p pVar2 = new h94.p(0, cVar7, null, "", "aa85cd815312", 0, (byte) 25);
                            h94.p pVar3 = new h94.p(0, cVar7, null, "", "7470168de58f", 0, (byte) 26);
                            gg ggVar = dpVar2.R;
                            gl glVarJ = ggVar != null ? fd.J(jVar11, kVar7, z35, bpVar2, dpVar2, bkVar2, kVar8, str3, bool6, gVar5, hVar, c2Var4, jVar12, ggVar, fd.H(cVar7, i138, str2, list3, b6Var2, 0)) : null;
                            d3 d3Var = z33 ? (d3) hVar.H.getValue() : null;
                            Context context = hVar.B;
                            k84.h6 h6Var = (k84.h6) hVar.F.getValue();
                            gq gqVar = (gq) hVar.G.getValue();
                            i00.v vVar = new i00.v(d3Var, (byte) 2);
                            long jM = h6Var.G() ? 0L : p76.v.M(lVar7.R, 0L, 10000L);
                            d1 d1Var = (d1) vVar.invoke();
                            if (d1Var == null) {
                                kVar5 = new p51.k(null, null);
                            } else if (d1Var instanceof d0) {
                                kVar5 = new p51.k(((d0) d1Var).B, null);
                            } else if (d1Var instanceof cx) {
                                cx cxVar = (cx) d1Var;
                                kVar5 = new p51.k(cxVar.B, cxVar.C);
                            } else {
                                kVar5 = new p51.k(null, ((cz) d1Var).B);
                            }
                            d2 d2Var = (d2) kVar5.CF;
                            g0 g0Var = (g0) kVar5.CG;
                            try {
                                if (d2Var != null) {
                                    ds dsVar = d2Var.C;
                                    dsVar.setBaseContext(context);
                                    d7 d7Var = d2Var.B;
                                    gk gkVar = d7Var.MM.H;
                                    gkVar.R = gkVar.B(gkVar.R);
                                    fsVar = new fs(d7Var, dsVar, d2Var.D, true);
                                } else {
                                    p90.d0 d0VarJ = p90.b9.J();
                                    p98.f fVar = p90.bm.B;
                                    p96.f fVarD = p90.b9.D(jk.C9(d0VarJ, p96.q.B.CK));
                                    ds dsVar2 = new ds(context);
                                    d7 d7VarB = gqVar.B(dsVar2, fVarD);
                                    d7VarB.setBackgroundColor(0);
                                    fsVar = new fs(d7VarB, dsVar2, fVarD, false);
                                }
                                d7 d7Var2 = fsVar.B;
                                if (glVarJ != null) {
                                    kVar6 = new p51.k(null, new f31.h4(glVarJ, (byte) 14));
                                } else {
                                    p90.b0 b0VarC = p90.b9.C();
                                    kVar6 = new p51.k(b0VarC, new j0(b0VarC, d7Var2, (byte) 21));
                                }
                                p90.z zVar = (p90.z) kVar6.CF;
                                p69.g gVar6 = (p69.g) kVar6.CG;
                                ft ftVar = new ft(d7Var2, fsVar.C, fsVar.D, cVar8, nVar2, pVar, pVar2, pVar3, fsVar.F, zVar, jM, lVar7.Z, new ct(d7Var2, (byte) 7), new h91.c5(d7Var2, lVar7, pVar2, (byte) 6));
                                if (glVarJ != null) {
                                    ftVar.W = glVarJ.C;
                                }
                                d7Var2.MM.L = new h99.c(ftVar, d7Var2, (byte) 7);
                                d7Var2.MQ = new kf(2, ftVar.X, null, "", "2244b77bbc8b", 0, (byte) 17);
                                try {
                                    if (p70.q.H(bool5, Boolean.TRUE)) {
                                        l = lVar7.J;
                                    } else if (p70.q.H(bool5, Boolean.FALSE)) {
                                        l = lVar7.H;
                                    } else {
                                        l = null;
                                        if (bool5 != null) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    if (l == null) {
                                        Long l52 = lVar7.G;
                                        jLongValue = l52 != null ? l52.longValue() : 30000L;
                                        if (jLongValue < 5000) {
                                            jLongValue = 30000;
                                        }
                                        if (jLongValue > 60000) {
                                            jLongValue = 60000;
                                        }
                                    } else {
                                        if (l.longValue() <= 0) {
                                            l = null;
                                        }
                                        if (l != null) {
                                            jLongValue = l.longValue();
                                        } else {
                                            Long l53 = lVar7.G;
                                            if (l53 != null) {
                                            }
                                            if (jLongValue < 5000) {
                                                jLongValue = 30000;
                                            }
                                            if (jLongValue > 60000) {
                                                jLongValue = 60000;
                                            }
                                        }
                                    }
                                    bb bbVar = new bb(jLongValue, pVar, zVar, 10000L);
                                    ftVar.BF = bbVar;
                                    d7Var2.BT(gVar6, bbVar, g0Var, new h94.p(0, ftVar, null, "", "165048b5f5b6", 0, (byte) 28), new f4(ftVar, (byte) 6), bool5, z34);
                                    return ftVar;
                                } catch (Throwable th) {
                                    th = th;
                                    if (g0Var != null) {
                                        g0Var.B();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    });
                    boolean zL8 = bfVar.L(dpVar.getId());
                    Object objBV11 = bfVar.BV();
                    if (zL8 || objBV11 == obj) {
                        objBV11 = h0.ct.B0(bfVar);
                    }
                    m3.cf cfVar2 = (m3.cf) objBV11;
                    try {
                        ftVarR = (cfVar2.B != null || (objD = fqVar.D(dpVar.getId(), bVar3)) == null) ? null : R(objD);
                    } catch (RuntimeException e) {
                        cfVar2.B = e;
                    }
                    Object obj2 = (RuntimeException) cfVar2.B;
                    if (obj2 != null) {
                        bfVar.CD(-257651827);
                        h9.j.L(bfVar, dpVar.getId(), (p69.j) g51.r.C(bfVar, g51.r.D(i105, 16384) | bfVar.N(obj2), new h35.f(lVar4, obj2, (byte) 22)));
                        bfVar.B4();
                        h9.ct ctVarB12 = bfVar.B5();
                        if (ctVarB12 != null) {
                            final byte b101 = 0;
                            ctVarB12.J(new p69.j() { // from class: i02.dt
                                @Override // p69.j
                                public final Object invoke(Object obj3, Object obj4) {
                                    byte b410 = b101;
                                    p51.b2 b2Var = p51.b2.B;
                                    int i138 = i101;
                                    int i139 = i100;
                                    int i1310 = i39;
                                    int i1311 = i24;
                                    switch (b410) {
                                        case 0:
                                            ((Integer) obj4).getClass();
                                            int iC2 = h9.j.C2(i1311 | 1);
                                            int iC3 = h9.j.C2(i1310);
                                            int iC4 = h9.j.C2(i139);
                                            int iC5 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC2, iC3, iC4, iC5, i102, i103);
                                            break;
                                        case 1:
                                            ((Integer) obj4).getClass();
                                            int iC6 = h9.j.C2(i1311 | 1);
                                            int iC7 = h9.j.C2(i1310);
                                            int iC8 = h9.j.C2(i139);
                                            int iC9 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC6, iC7, iC8, iC9, i102, i103);
                                            break;
                                        case 2:
                                            ((Integer) obj4).getClass();
                                            int iC10 = h9.j.C2(i1311 | 1);
                                            int iC11 = h9.j.C2(i1310);
                                            int iC12 = h9.j.C2(i139);
                                            int iC13 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC10, iC11, iC12, iC13, i102, i103);
                                            break;
                                        case 3:
                                            ((Integer) obj4).intValue();
                                            int iC14 = h9.j.C2(i1311 | 1);
                                            int iC15 = h9.j.C2(i1310);
                                            int iC16 = h9.j.C2(i139);
                                            int iC17 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC14, iC15, iC16, iC17, i102, i103);
                                            break;
                                        case 4:
                                            ((Integer) obj4).intValue();
                                            int iC18 = h9.j.C2(i1311 | 1);
                                            int iC19 = h9.j.C2(i1310);
                                            int iC20 = h9.j.C2(i139);
                                            int iC21 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC18, iC19, iC20, iC21, i102, i103);
                                            break;
                                        case 5:
                                            ((Integer) obj4).intValue();
                                            int iC22 = h9.j.C2(i1311 | 1);
                                            int iC23 = h9.j.C2(i1310);
                                            int iC24 = h9.j.C2(i139);
                                            int iC25 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC22, iC23, iC24, iC25, i102, i103);
                                            break;
                                        case 6:
                                            ((Integer) obj4).intValue();
                                            int iC26 = h9.j.C2(i1311 | 1);
                                            int iC27 = h9.j.C2(i1310);
                                            int iC28 = h9.j.C2(i139);
                                            int iC29 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC26, iC27, iC28, iC29, i102, i103);
                                            break;
                                        case 7:
                                            ((Integer) obj4).getClass();
                                            int iC30 = h9.j.C2(i1311 | 1);
                                            int iC31 = h9.j.C2(i1310);
                                            int iC32 = h9.j.C2(i139);
                                            int iC33 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC30, iC31, iC32, iC33, i102, i103);
                                            break;
                                        case 8:
                                            ((Integer) obj4).getClass();
                                            int iC34 = h9.j.C2(i1311 | 1);
                                            int iC35 = h9.j.C2(i1310);
                                            int iC36 = h9.j.C2(i139);
                                            int iC37 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC34, iC35, iC36, iC37, i102, i103);
                                            break;
                                        case 9:
                                            ((Integer) obj4).getClass();
                                            int iC38 = h9.j.C2(i1311 | 1);
                                            int iC39 = h9.j.C2(i1310);
                                            int iC40 = h9.j.C2(i139);
                                            int iC41 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC38, iC39, iC40, iC41, i102, i103);
                                            break;
                                        default:
                                            ((Integer) obj4).getClass();
                                            int iC42 = h9.j.C2(i1311 | 1);
                                            int iC43 = h9.j.C2(i1310);
                                            int iC44 = h9.j.C2(i139);
                                            int iC45 = h9.j.C2(i138);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC42, iC43, iC44, iC45, i102, i103);
                                            break;
                                    }
                                    return b2Var;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    bfVar.CD(-257651828);
                    bfVar.B4();
                    if (ftVarR == null) {
                        bfVar.CD(-257412445);
                        e4.z.B(e4.dn.K(e4.dn.H(wVar, 1.0f), L(cfVar, i, num2, iV)), bfVar, 0);
                        bfVar.B4();
                        ctVarB5 = bfVar.B5();
                        if (ctVarB5 == null) {
                            return;
                        }
                        final byte b102 = 1;
                        jVar7 = new p69.j() { // from class: i02.dt
                            @Override // p69.j
                            public final Object invoke(Object obj3, Object obj4) {
                                byte b410 = b102;
                                p51.b2 b2Var = p51.b2.B;
                                int i138 = i101;
                                int i139 = i100;
                                int i1310 = i39;
                                int i1311 = i24;
                                switch (b410) {
                                    case 0:
                                        ((Integer) obj4).getClass();
                                        int iC2 = h9.j.C2(i1311 | 1);
                                        int iC3 = h9.j.C2(i1310);
                                        int iC4 = h9.j.C2(i139);
                                        int iC5 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC2, iC3, iC4, iC5, i102, i103);
                                        break;
                                    case 1:
                                        ((Integer) obj4).getClass();
                                        int iC6 = h9.j.C2(i1311 | 1);
                                        int iC7 = h9.j.C2(i1310);
                                        int iC8 = h9.j.C2(i139);
                                        int iC9 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC6, iC7, iC8, iC9, i102, i103);
                                        break;
                                    case 2:
                                        ((Integer) obj4).getClass();
                                        int iC10 = h9.j.C2(i1311 | 1);
                                        int iC11 = h9.j.C2(i1310);
                                        int iC12 = h9.j.C2(i139);
                                        int iC13 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC10, iC11, iC12, iC13, i102, i103);
                                        break;
                                    case 3:
                                        ((Integer) obj4).intValue();
                                        int iC14 = h9.j.C2(i1311 | 1);
                                        int iC15 = h9.j.C2(i1310);
                                        int iC16 = h9.j.C2(i139);
                                        int iC17 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC14, iC15, iC16, iC17, i102, i103);
                                        break;
                                    case 4:
                                        ((Integer) obj4).intValue();
                                        int iC18 = h9.j.C2(i1311 | 1);
                                        int iC19 = h9.j.C2(i1310);
                                        int iC20 = h9.j.C2(i139);
                                        int iC21 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC18, iC19, iC20, iC21, i102, i103);
                                        break;
                                    case 5:
                                        ((Integer) obj4).intValue();
                                        int iC22 = h9.j.C2(i1311 | 1);
                                        int iC23 = h9.j.C2(i1310);
                                        int iC24 = h9.j.C2(i139);
                                        int iC25 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC22, iC23, iC24, iC25, i102, i103);
                                        break;
                                    case 6:
                                        ((Integer) obj4).intValue();
                                        int iC26 = h9.j.C2(i1311 | 1);
                                        int iC27 = h9.j.C2(i1310);
                                        int iC28 = h9.j.C2(i139);
                                        int iC29 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC26, iC27, iC28, iC29, i102, i103);
                                        break;
                                    case 7:
                                        ((Integer) obj4).getClass();
                                        int iC30 = h9.j.C2(i1311 | 1);
                                        int iC31 = h9.j.C2(i1310);
                                        int iC32 = h9.j.C2(i139);
                                        int iC33 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC30, iC31, iC32, iC33, i102, i103);
                                        break;
                                    case 8:
                                        ((Integer) obj4).getClass();
                                        int iC34 = h9.j.C2(i1311 | 1);
                                        int iC35 = h9.j.C2(i1310);
                                        int iC36 = h9.j.C2(i139);
                                        int iC37 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC34, iC35, iC36, iC37, i102, i103);
                                        break;
                                    case 9:
                                        ((Integer) obj4).getClass();
                                        int iC38 = h9.j.C2(i1311 | 1);
                                        int iC39 = h9.j.C2(i1310);
                                        int iC40 = h9.j.C2(i139);
                                        int iC41 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC38, iC39, iC40, iC41, i102, i103);
                                        break;
                                    default:
                                        ((Integer) obj4).getClass();
                                        int iC42 = h9.j.C2(i1311 | 1);
                                        int iC43 = h9.j.C2(i1310);
                                        int iC44 = h9.j.C2(i139);
                                        int iC45 = h9.j.C2(i138);
                                        fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC42, iC43, iC44, iC45, i102, i103);
                                        break;
                                }
                                return b2Var;
                            }
                        };
                    } else {
                        bfVar.CD(-257195259);
                        bfVar.B4();
                        ftVarR.J();
                        boolean zL9 = bfVar.L(str) | bfVar.J(ftVarR.H()) | bfVar.J(iV);
                        if (i137 != 16384) {
                            z16 = false;
                            if ((iJ3 & 32768) != 0 && bfVar.L(b6Var)) {
                                z16 = true;
                            }
                        } else {
                            z16 = true;
                        }
                        boolean z33 = zL9 | z16;
                        if (i136 != 16384) {
                            z17 = false;
                            if ((i104 & 32768) != 0 && bfVar.L(list)) {
                                z17 = true;
                            }
                        } else {
                            z17 = true;
                        }
                        boolean z34 = z17 | z33;
                        Object objBV12 = bfVar.BV();
                        if (z34 || objBV12 == obj) {
                            objBV12 = H(cVar3, iV, str, list2, b6Var, ftVarR.H());
                            bfVar.CQ(objBV12);
                        }
                        i03.f fVar = (i03.f) objBV12;
                        final r rVarL = h.L(ftVarR, bfVar);
                        boolean zL10 = bfVar.L(ftVarR);
                        Object objBV13 = bfVar.BV();
                        if (zL10 || objBV13 == obj) {
                            objBV13 = new h4(new dv(ftVarR, rVarL, fqVar, dpVar, (byte) 0));
                            bfVar.CQ(objBV13);
                        }
                        h9.j.H(b4Var, ftVarR, (p69.g) g51.r.C(bfVar, bfVar.L(ftVarR) | bfVar.N(rVarL) | g51.r.D(iJ3, 36) | bfVar.N(b4Var), new b86((Object) b4Var, (Object) ftVarR, (Object) rVarL, (Object) fqVar, (Object) dpVar, (byte) 25)), bfVar);
                        ft ftVar = ftVarR;
                        h9.j.Q(new Object[]{ftVarR, Boolean.valueOf(ftVarR.K().G()), Boolean.valueOf(ftVarR.P()), Boolean.valueOf(ftVarR.G() > 0), b4Var}, (p69.j) g51.r.C(bfVar, bfVar.L(ftVarR) | bfVar.N(b4Var) | g51.r.D(i105, 4) | g51.r.D(iJ3, 4) | bfVar.N(clVar) | g51.r.D(i104, 536870912), new d9(ftVar, b4Var, bVar, jVar4, dpVar, clVar, (byte) 1)), bfVar);
                        h9.j.M(ftVarR, Boolean.valueOf(ftVarR.S().G()), Boolean.valueOf(ftVarR.T()), b4Var, (p69.j) g51.r.C(bfVar, bfVar.L(ftVarR) | bfVar.N(b4Var) | g51.r.D(iJ3, 4) | bfVar.N(clVar), new l8((Object) ftVar, (Object) b4Var, (Object) dpVar, (Object) clVar, (byte) 13)), bfVar);
                        final p69.j jVar11 = jVar8;
                        h9.j.P(ftVarR, dpVar.B49(), (p69.j) g51.r.C(bfVar, g51.r.D(iJ3, 4) | bfVar.L(ftVarR) | (i134 == 131072 || ((i104 & 262144) != 0 && bfVar.N(jVar8))) | (i135 == 536870912 || ((iJ3 & 1073741824) != 0 && bfVar.N(kVar3))) | bfVar.N(hVarH) | g51.r.D(i104, 4) | bfVar.N(bpVar) | bfVar.L(bkVar) | g51.r.D(i104, 1048576) | bfVar.N(c2Var2) | bfVar.N(jVar9) | bfVar.J(kVarS.ordinal()) | bfVar.L(strB7) | g51.r.D(i104, 32) | bfVar.N(fVar), new f5(dpVar, ftVarR, fVar, jVar11, kVar4, z32, bpVar, bkVar, kVarS, strB7, bool4, gVar4, hVarH, c2Var2, jVar9)), bfVar);
                        int i138 = i105 & 112;
                        h9.j.L(bfVar, Boolean.valueOf(ftVarR.P()), (p69.j) g51.r.C(bfVar, bfVar.L(ftVarR) | g51.r.D(iJ3, 4) | bfVar.N(cVar4) | (i138 == 32 || ((i105 & 64) != 0 && bfVar.N(jVar5))) | bfVar.N(fVar), new kn(ftVar, dpVar, cVar4, jVar5, fVar, (byte) 7)));
                        Object objBS = h9.j.BS(dpVar.B48(), bfVar);
                        Boolean boolValueOf = Boolean.valueOf(ftVarR.P());
                        boolean zL11 = bfVar.L(ftVarR) | g51.r.D(i105, 2048);
                        if (i133 <= 1048576 || !bfVar.N(cVar3)) {
                            z18 = (i105 & 1572864) == 1048576;
                        }
                        h9.j.P(ftVarR, boolValueOf, (p69.j) g51.r.C(bfVar, bfVar.L(objBS) | zL11 | z18, new l8((Object) ftVar, (Object) lVar, (Object) cVar3, objBS, (byte) 14)), bfVar);
                        h9.j.N(dpVar.B41(), Boolean.valueOf(dpVar.B42()), Boolean.valueOf(ftVarR.N()), (p69.j) g51.r.C(bfVar, g51.r.D(iJ3, 4) | bfVar.L(ftVarR), new f8(dpVar, ftVarR, (byte) 0)), bfVar);
                        q14.c cVar7 = cVar4;
                        h9.j.L(bfVar, dpVar.B48(), (p69.j) g51.r.C(bfVar, (i138 == 32 || ((i105 & 64) != 0 && bfVar.N(jVar5))) | bfVar.L(ftVarR) | g51.r.D(iJ3, 4) | bfVar.N(cVar7), new l8((Object) ftVar, (Object) dpVar, (Object) jVar5, (Object) cVar4, (byte) 15)));
                        byte b103 = 1;
                        h9.j.P(fVar, Boolean.valueOf(ftVarR.B0()), (p69.j) g51.r.C(bfVar, bfVar.L(ftVarR) | bfVar.N(fVar) | bfVar.N(cVar7), new f2(ftVarR, fVar, cVar7, b103)), bfVar);
                        h9.j.P(dpVar.B45(), Boolean.valueOf(ftVarR.N()), (p69.j) g51.r.C(bfVar, g51.r.D(iJ3, 4) | bfVar.L(ftVarR), new f8(dpVar, ftVarR, b103)), bfVar);
                        float fW = W(ftVarR, i, num2, iV);
                        h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(cfVar) | bfVar.H(fW), new d54.g6((Object) cfVar, fW, (byte) 6)), bfVar);
                        if (ftVarR.B0()) {
                            bfVar.CD(-240972308);
                            e4.z.B(e4.dn.K(e4.dn.H(wVar, 1.0f), fW), bfVar, 0);
                            bfVar.B4();
                            ctVarB5 = bfVar.B5();
                            if (ctVarB5 == null) {
                                return;
                            }
                            final byte b104 = 2;
                            jVar7 = new p69.j() { // from class: i02.dt
                                @Override // p69.j
                                public final Object invoke(Object obj3, Object obj4) {
                                    byte b410 = b104;
                                    p51.b2 b2Var = p51.b2.B;
                                    int i139 = i101;
                                    int i1310 = i100;
                                    int i1311 = i39;
                                    int i1312 = i24;
                                    switch (b410) {
                                        case 0:
                                            ((Integer) obj4).getClass();
                                            int iC2 = h9.j.C2(i1312 | 1);
                                            int iC3 = h9.j.C2(i1311);
                                            int iC4 = h9.j.C2(i1310);
                                            int iC5 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC2, iC3, iC4, iC5, i102, i103);
                                            break;
                                        case 1:
                                            ((Integer) obj4).getClass();
                                            int iC6 = h9.j.C2(i1312 | 1);
                                            int iC7 = h9.j.C2(i1311);
                                            int iC8 = h9.j.C2(i1310);
                                            int iC9 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC6, iC7, iC8, iC9, i102, i103);
                                            break;
                                        case 2:
                                            ((Integer) obj4).getClass();
                                            int iC10 = h9.j.C2(i1312 | 1);
                                            int iC11 = h9.j.C2(i1311);
                                            int iC12 = h9.j.C2(i1310);
                                            int iC13 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC10, iC11, iC12, iC13, i102, i103);
                                            break;
                                        case 3:
                                            ((Integer) obj4).intValue();
                                            int iC14 = h9.j.C2(i1312 | 1);
                                            int iC15 = h9.j.C2(i1311);
                                            int iC16 = h9.j.C2(i1310);
                                            int iC17 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC14, iC15, iC16, iC17, i102, i103);
                                            break;
                                        case 4:
                                            ((Integer) obj4).intValue();
                                            int iC18 = h9.j.C2(i1312 | 1);
                                            int iC19 = h9.j.C2(i1311);
                                            int iC20 = h9.j.C2(i1310);
                                            int iC21 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC18, iC19, iC20, iC21, i102, i103);
                                            break;
                                        case 5:
                                            ((Integer) obj4).intValue();
                                            int iC22 = h9.j.C2(i1312 | 1);
                                            int iC23 = h9.j.C2(i1311);
                                            int iC24 = h9.j.C2(i1310);
                                            int iC25 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC22, iC23, iC24, iC25, i102, i103);
                                            break;
                                        case 6:
                                            ((Integer) obj4).intValue();
                                            int iC26 = h9.j.C2(i1312 | 1);
                                            int iC27 = h9.j.C2(i1311);
                                            int iC28 = h9.j.C2(i1310);
                                            int iC29 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC26, iC27, iC28, iC29, i102, i103);
                                            break;
                                        case 7:
                                            ((Integer) obj4).getClass();
                                            int iC30 = h9.j.C2(i1312 | 1);
                                            int iC31 = h9.j.C2(i1311);
                                            int iC32 = h9.j.C2(i1310);
                                            int iC33 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC30, iC31, iC32, iC33, i102, i103);
                                            break;
                                        case 8:
                                            ((Integer) obj4).getClass();
                                            int iC34 = h9.j.C2(i1312 | 1);
                                            int iC35 = h9.j.C2(i1311);
                                            int iC36 = h9.j.C2(i1310);
                                            int iC37 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC34, iC35, iC36, iC37, i102, i103);
                                            break;
                                        case 9:
                                            ((Integer) obj4).getClass();
                                            int iC38 = h9.j.C2(i1312 | 1);
                                            int iC39 = h9.j.C2(i1311);
                                            int iC40 = h9.j.C2(i1310);
                                            int iC41 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC38, iC39, iC40, iC41, i102, i103);
                                            break;
                                        default:
                                            ((Integer) obj4).getClass();
                                            int iC42 = h9.j.C2(i1312 | 1);
                                            int iC43 = h9.j.C2(i1311);
                                            int iC44 = h9.j.C2(i1310);
                                            int iC45 = h9.j.C2(i139);
                                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC42, iC43, iC44, iC45, i102, i103);
                                            break;
                                    }
                                    return b2Var;
                                }
                            };
                        } else {
                            bfVar.CD(-240640763);
                            bfVar.B4();
                            bfVar.C8(-1808653386, ftVarR);
                            bh bhVar2 = bhVar;
                            g51.h.B(bfVar, bj.H(bj.B2(hVarH.K(e4.dn.K(e4.dn.H(wVar, 1.0f), fW), fB), bhVar2, dpVar.getId()), bhVar2, dpVar.getId()), e4.z.D(j6.c.CF, false));
                            boolean zD6 = g51.r.D(i104, 4) | g51.r.D(iJ3, 36) | bfVar.N(b4Var) | bfVar.L(ftVarR);
                            if (i135 != 536870912) {
                                z19 = false;
                                if ((iJ3 & 1073741824) != 0 && bfVar.N(kVar3)) {
                                    z19 = true;
                                }
                            } else {
                                z19 = true;
                            }
                            boolean z35 = zD6 | z19;
                            if (i134 != 131072) {
                                z20 = false;
                                if ((i104 & 262144) != 0 && bfVar.N(jVar8)) {
                                    z20 = true;
                                }
                            } else {
                                z20 = true;
                            }
                            boolean zN2 = bfVar.N(clVar2) | bfVar.N(c2Var2) | z20 | z35 | g51.r.D(i104, 1048576) | g51.r.D(i105, 256) | bfVar.J(iV) | bfVar.L(numD) | g51.r.D(iJ3, 67239936) | bfVar.N(jVar9);
                            boolean z36 = true;
                            if ((i133 <= 1048576 || !bfVar.N(cVar3)) && (i105 & 1572864) != 1048576) {
                                z36 = false;
                            }
                            boolean zD7 = g51.r.D(i105, 16384) | z36 | zN2;
                            int i139 = i104 & 896;
                            if (i139 != 256) {
                                z21 = false;
                                if ((i104 & 512) != 0 && bfVar.N(jVar2)) {
                                    z21 = true;
                                }
                            } else {
                                z21 = true;
                            }
                            boolean zD8 = g51.r.D(i105, 131072) | g51.r.D(i104, 2048) | z21 | zD7 | bfVar.N(clVar);
                            int i140 = 234881024 & i104;
                            dc dcVar3 = dcVar2;
                            if (i140 != 67108864) {
                                z22 = false;
                                if ((i104 & 134217728) != 0 && bfVar.N(dcVar3)) {
                                    z22 = true;
                                }
                            } else {
                                z22 = true;
                            }
                            final ft ftVar2 = ftVarR;
                            final dc dcVar4 = dcVar2;
                            final boolean z37 = z;
                            final p69.k kVar5 = kVar3;
                            final c2 c2Var4 = c2Var2;
                            final p69.k kVar6 = kVar2;
                            final p69.j jVar12 = jVar2;
                            final p69.g gVar5 = gVar3;
                            final p69.g gVar6 = gVar;
                            final g62.c cVar8 = cVar3;
                            final p69.l lVar7 = lVar4;
                            final p69.g gVar7 = gVar2;
                            final p69.j jVar13 = jVar6;
                            p69.b bVar4 = (p69.b) g51.r.C(bfVar, bfVar.N(hVarH) | z22 | zD8, new p69.b() { // from class: i02.dw
                                @Override // p69.b
                                public final Object invoke() {
                                    fq fqVar2 = fqVar;
                                    dp dpVar2 = dpVar;
                                    z9.b4 b4Var2 = b4Var;
                                    ft ftVar3 = ftVar2;
                                    dc dcVar5 = dcVar4;
                                    h hVar = hVarH;
                                    boolean z38 = z37;
                                    p69.k kVar7 = kVar5;
                                    p69.j jVar14 = jVar11;
                                    c2 c2Var5 = c2Var4;
                                    p69.k kVar8 = kVar6;
                                    p69.j jVar15 = jVar;
                                    p69.j jVar16 = jVar9;
                                    p69.j jVar17 = jVar12;
                                    p69.g gVar8 = gVar5;
                                    int i141 = iV;
                                    Integer num4 = numD;
                                    p69.g gVar9 = gVar6;
                                    k84.cl clVar3 = clVar2;
                                    g62.c cVar9 = cVar8;
                                    p69.l lVar8 = lVar7;
                                    p69.g gVar10 = gVar7;
                                    p69.j jVar18 = jVar13;
                                    cl clVar4 = clVar;
                                    g31.d dVar = g31.d.CG;
                                    c48.m mVar2 = g31.l.B;
                                    if (mVar2 != null && mVar2.H(dVar)) {
                                        mVar2.J(dVar, "McpAppViewHost", "Attaching retained WebView for " + dpVar2.B);
                                    }
                                    String str2 = dpVar2.B;
                                    if (fqVar2.F.get(str2) != null) {
                                        ((p52.s) fqVar2.G.CG).remove(new bk(fqVar2, str2));
                                    }
                                    if (b4Var2.getLifecycle().C().B(z9.w.CJ)) {
                                        ftVar3.B.onResume();
                                    }
                                    ftVar3.B.BX(fd.G(ftVar3, z38, kVar7, jVar14, c2Var5, kVar8, jVar15, jVar16, jVar17, dpVar2, gVar8, fqVar2, i141, num4, gVar9, b4Var2, clVar3, cVar9, lVar8, gVar10, jVar18, clVar4));
                                    ftVar3.X.B(dcVar5, hVar.G());
                                    return p51.b2.B;
                                }
                            });
                            boolean zD9 = g51.r.D(i104, 4) | bfVar.N(rVarL) | bfVar.L(ftVarR);
                            if (i135 != 536870912) {
                                z23 = false;
                                if ((iJ3 & 1073741824) != 0 && bfVar.N(kVar3)) {
                                    z23 = true;
                                }
                            } else {
                                z23 = true;
                            }
                            boolean z38 = zD9 | z23;
                            if (i134 != 131072) {
                                z24 = false;
                                if ((i104 & 262144) != 0 && bfVar.N(jVar8)) {
                                    z24 = true;
                                }
                            } else {
                                z24 = true;
                            }
                            boolean zN3 = bfVar.N(clVar2) | g51.r.D(iJ3, 4) | z24 | z38 | bfVar.N(c2Var2) | g51.r.D(i104, 1048576) | g51.r.D(iJ3, 32) | g51.r.D(i105, 256) | bfVar.J(iV) | bfVar.L(numD) | g51.r.D(iJ3, 67239936) | bfVar.N(jVar9) | bfVar.N(b4Var);
                            boolean z39 = true;
                            if ((i133 <= 1048576 || !bfVar.N(cVar3)) && (i105 & 1572864) != 1048576) {
                                z39 = false;
                            }
                            boolean zD10 = zN3 | z39 | g51.r.D(i105, 16384);
                            if (i139 != 256) {
                                z25 = false;
                                if ((i104 & 512) != 0 && bfVar.N(jVar2)) {
                                    z25 = true;
                                }
                            } else {
                                z25 = true;
                            }
                            boolean zD11 = g51.r.D(i105, 131072) | g51.r.D(i104, 2048) | z25 | zD10 | bfVar.N(clVar);
                            final p69.g gVar8 = gVar3;
                            final p69.g gVar9 = gVar;
                            final g62.c cVar9 = cVar3;
                            final p69.g gVar10 = gVar2;
                            final p69.j jVar14 = jVar6;
                            final p69.l lVar8 = lVar4;
                            p69.b bVar5 = (p69.b) g51.r.C(bfVar, (i140 == 67108864 || ((i104 & 134217728) != 0 && bfVar.N(dcVar3))) | zD11 | bfVar.N(hVarH), new p69.b() { // from class: i02.dx
                                @Override // p69.b
                                public final Object invoke() {
                                    if (rVarL.B()) {
                                        ft ftVar3 = ftVar2;
                                        ftVar3.B.BX(fd.G(ftVar3, z37, kVar5, jVar11, c2Var4, kVar6, jVar, jVar9, jVar12, dpVar, gVar8, fqVar, iV, numD, gVar9, b4Var, clVar2, cVar9, lVar8, gVar10, jVar14, clVar));
                                        ftVar3.X.B(dcVar4, hVarH.G());
                                    }
                                    return p51.b2.B;
                                }
                            });
                            boolean zL12 = bfVar.L(dpVar.getId()) | g51.r.D(i126, 16384);
                            Object objBV14 = bfVar.BV();
                            if (zL12 || objBV14 == obj) {
                                objBV14 = bhVar != null ? new dr(bhVar, dpVar.getId()) : null;
                                bfVar.CQ(objBV14);
                            }
                            dr drVar = (dr) objBV14;
                            j6.w wVarV = m1.x.V(e4.dn.H(sVar, 1.0f), (p69.g) g51.r.C(bfVar, bfVar.H(fB) | bfVar.L(ftVarR), new d3.d3(fB, ftVarR, (byte) 15)));
                            int iG = ftVarR.G();
                            if (iG <= 0) {
                                iG = i;
                            }
                            if (iG <= iV) {
                                iV = iG;
                            }
                            hVarH.C(ftVar, rVarL, bVar4, bVar5, drVar, e4.dn.K(wVarV, iV), bfVar, 0);
                            bfVar.B2();
                            Q(ftVarR, dcVar3, bfVar, (i104 >> 21) & 112);
                            if (ftVarR.Z().BP()) {
                                bfVar.CD(-1808574394);
                                B(bfVar, 0);
                            } else {
                                bfVar.CD(-231222715);
                            }
                            bfVar.B4();
                            ft ftVar3 = ftVarR;
                            if (bhVar != null) {
                                bfVar.CD(-1808573144);
                                bj.B(bhVar, dpVar.getId(), ftVar3, rVarL, bfVar, (i126 >> 12) & 14);
                            } else {
                                bfVar.CD(-231120539);
                            }
                            bfVar.B4();
                            P(ftVarR, (p69.b) g51.r.C(bfVar, bfVar.L(ftVarR) | bfVar.N(rVarL) | g51.r.D(iJ3, 36), new dv(ftVar3, rVarL, fqVar, dpVar, (byte) 1)), bfVar, 0);
                            bfVar.B1();
                        }
                    }
                    ctVarB5.J(jVar7);
                }
            }
            bfVar.CD(-266508465);
            String id4 = dpVar.getId();
            boolean zD12 = g51.r.D(i105, 16384) | bfVar.N(hnVarH);
            Object objBV15 = bfVar.BV();
            if (zD12 || objBV15 == obj) {
                objBV15 = new h35.f(lVar5, hnVarH, (byte) 24);
                bfVar.CQ(objBV15);
            }
            h9.j.L(bfVar, id4, (p69.j) objBV15);
            bfVar.B4();
            h9.ct ctVarB13 = bfVar.B5();
            if (ctVarB13 != null) {
                final byte b105 = 6;
                ctVarB13.J(new p69.j() { // from class: i02.dt
                    @Override // p69.j
                    public final Object invoke(Object obj3, Object obj4) {
                        byte b410 = b105;
                        p51.b2 b2Var = p51.b2.B;
                        int i1310 = i101;
                        int i1311 = i100;
                        int i1312 = i39;
                        int i1313 = i24;
                        switch (b410) {
                            case 0:
                                ((Integer) obj4).getClass();
                                int iC2 = h9.j.C2(i1313 | 1);
                                int iC3 = h9.j.C2(i1312);
                                int iC4 = h9.j.C2(i1311);
                                int iC5 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC2, iC3, iC4, iC5, i102, i103);
                                break;
                            case 1:
                                ((Integer) obj4).getClass();
                                int iC6 = h9.j.C2(i1313 | 1);
                                int iC7 = h9.j.C2(i1312);
                                int iC8 = h9.j.C2(i1311);
                                int iC9 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC6, iC7, iC8, iC9, i102, i103);
                                break;
                            case 2:
                                ((Integer) obj4).getClass();
                                int iC10 = h9.j.C2(i1313 | 1);
                                int iC11 = h9.j.C2(i1312);
                                int iC12 = h9.j.C2(i1311);
                                int iC13 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC10, iC11, iC12, iC13, i102, i103);
                                break;
                            case 3:
                                ((Integer) obj4).intValue();
                                int iC14 = h9.j.C2(i1313 | 1);
                                int iC15 = h9.j.C2(i1312);
                                int iC16 = h9.j.C2(i1311);
                                int iC17 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC14, iC15, iC16, iC17, i102, i103);
                                break;
                            case 4:
                                ((Integer) obj4).intValue();
                                int iC18 = h9.j.C2(i1313 | 1);
                                int iC19 = h9.j.C2(i1312);
                                int iC20 = h9.j.C2(i1311);
                                int iC21 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC18, iC19, iC20, iC21, i102, i103);
                                break;
                            case 5:
                                ((Integer) obj4).intValue();
                                int iC22 = h9.j.C2(i1313 | 1);
                                int iC23 = h9.j.C2(i1312);
                                int iC24 = h9.j.C2(i1311);
                                int iC25 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC22, iC23, iC24, iC25, i102, i103);
                                break;
                            case 6:
                                ((Integer) obj4).intValue();
                                int iC26 = h9.j.C2(i1313 | 1);
                                int iC27 = h9.j.C2(i1312);
                                int iC28 = h9.j.C2(i1311);
                                int iC29 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC26, iC27, iC28, iC29, i102, i103);
                                break;
                            case 7:
                                ((Integer) obj4).getClass();
                                int iC30 = h9.j.C2(i1313 | 1);
                                int iC31 = h9.j.C2(i1312);
                                int iC32 = h9.j.C2(i1311);
                                int iC33 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC30, iC31, iC32, iC33, i102, i103);
                                break;
                            case 8:
                                ((Integer) obj4).getClass();
                                int iC34 = h9.j.C2(i1313 | 1);
                                int iC35 = h9.j.C2(i1312);
                                int iC36 = h9.j.C2(i1311);
                                int iC37 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC34, iC35, iC36, iC37, i102, i103);
                                break;
                            case 9:
                                ((Integer) obj4).getClass();
                                int iC38 = h9.j.C2(i1313 | 1);
                                int iC39 = h9.j.C2(i1312);
                                int iC40 = h9.j.C2(i1311);
                                int iC41 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC38, iC39, iC40, iC41, i102, i103);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                int iC42 = h9.j.C2(i1313 | 1);
                                int iC43 = h9.j.C2(i1312);
                                int iC44 = h9.j.C2(i1311);
                                int iC45 = h9.j.C2(i1310);
                                fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC42, iC43, iC44, iC45, i102, i103);
                                break;
                        }
                        return b2Var;
                    }
                });
                return;
            }
            return;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b106 = 4;
            jVar7 = new p69.j() { // from class: i02.dt
                @Override // p69.j
                public final Object invoke(Object obj3, Object obj4) {
                    byte b410 = b106;
                    p51.b2 b2Var = p51.b2.B;
                    int i1310 = i101;
                    int i1311 = i100;
                    int i1312 = i39;
                    int i1313 = i24;
                    switch (b410) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iC2 = h9.j.C2(i1313 | 1);
                            int iC3 = h9.j.C2(i1312);
                            int iC4 = h9.j.C2(i1311);
                            int iC5 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC2, iC3, iC4, iC5, i102, i103);
                            break;
                        case 1:
                            ((Integer) obj4).getClass();
                            int iC6 = h9.j.C2(i1313 | 1);
                            int iC7 = h9.j.C2(i1312);
                            int iC8 = h9.j.C2(i1311);
                            int iC9 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC6, iC7, iC8, iC9, i102, i103);
                            break;
                        case 2:
                            ((Integer) obj4).getClass();
                            int iC10 = h9.j.C2(i1313 | 1);
                            int iC11 = h9.j.C2(i1312);
                            int iC12 = h9.j.C2(i1311);
                            int iC13 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC10, iC11, iC12, iC13, i102, i103);
                            break;
                        case 3:
                            ((Integer) obj4).intValue();
                            int iC14 = h9.j.C2(i1313 | 1);
                            int iC15 = h9.j.C2(i1312);
                            int iC16 = h9.j.C2(i1311);
                            int iC17 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC14, iC15, iC16, iC17, i102, i103);
                            break;
                        case 4:
                            ((Integer) obj4).intValue();
                            int iC18 = h9.j.C2(i1313 | 1);
                            int iC19 = h9.j.C2(i1312);
                            int iC20 = h9.j.C2(i1311);
                            int iC21 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC18, iC19, iC20, iC21, i102, i103);
                            break;
                        case 5:
                            ((Integer) obj4).intValue();
                            int iC22 = h9.j.C2(i1313 | 1);
                            int iC23 = h9.j.C2(i1312);
                            int iC24 = h9.j.C2(i1311);
                            int iC25 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC22, iC23, iC24, iC25, i102, i103);
                            break;
                        case 6:
                            ((Integer) obj4).intValue();
                            int iC26 = h9.j.C2(i1313 | 1);
                            int iC27 = h9.j.C2(i1312);
                            int iC28 = h9.j.C2(i1311);
                            int iC29 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC26, iC27, iC28, iC29, i102, i103);
                            break;
                        case 7:
                            ((Integer) obj4).getClass();
                            int iC30 = h9.j.C2(i1313 | 1);
                            int iC31 = h9.j.C2(i1312);
                            int iC32 = h9.j.C2(i1311);
                            int iC33 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC30, iC31, iC32, iC33, i102, i103);
                            break;
                        case 8:
                            ((Integer) obj4).getClass();
                            int iC34 = h9.j.C2(i1313 | 1);
                            int iC35 = h9.j.C2(i1312);
                            int iC36 = h9.j.C2(i1311);
                            int iC37 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC34, iC35, iC36, iC37, i102, i103);
                            break;
                        case 9:
                            ((Integer) obj4).getClass();
                            int iC38 = h9.j.C2(i1313 | 1);
                            int iC39 = h9.j.C2(i1312);
                            int iC40 = h9.j.C2(i1311);
                            int iC41 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC38, iC39, iC40, iC41, i102, i103);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iC42 = h9.j.C2(i1313 | 1);
                            int iC43 = h9.j.C2(i1312);
                            int iC44 = h9.j.C2(i1311);
                            int iC45 = h9.j.C2(i1310);
                            fd.F(dpVar, fqVar, nVar, i, b6Var, jVar, num, wVar, gVar, kVar, z, bool, jVar2, gVar2, list, jVar3, gVar3, c2Var, dcVar, jVar4, bVar, jVar5, kVar2, lVar, lVar2, jVar6, cVar, cVar2, b3Var, z8, lVar3, bool2, z10, bVar2, bhVar, (h9.m) obj3, iC42, iC43, iC44, iC45, i102, i103);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.J(jVar7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    public static final bf G(ft ftVar, boolean z, p69.k kVar, p69.j jVar, c2 c2Var, p69.k kVar2, p69.j jVar2, p69.j jVar3, p69.j jVar4, dp dpVar, p69.g gVar, fq fqVar, int i, Integer num, p69.g gVar2, z9.b4 b4Var, k84.cl clVar, g62.c cVar, p69.l lVar, p69.g gVar3, p69.j jVar5, cl clVar2) {
        c2 c2Var2;
        h94.p pVar = new h94.p(ftVar, (byte) 23);
        h95.d dVar = new h95.d(ftVar, (byte) 13);
        h95.d dVar2 = new h95.d(ftVar, (byte) 14);
        p69.k pVar2 = kVar;
        if (z) {
            pVar2 = null;
            if (kVar != null) {
                pVar2 = new d65.p(kVar, (p58.f) null, (byte) 18);
            }
        }
        g32.b bVar = jVar != null ? new g32.b((Object) dpVar, (Object) jVar, false, (p58.f) null, (byte) 10) : null;
        f92.c5 c5Var = c2Var != null ? new f92.c5(c2Var, dpVar, (byte) 26) : null;
        fb fbVar = null;
        if (c2Var != null) {
            if (gVar != null) {
                c2Var2 = c2Var;
                if (!dpVar.B38()) {
                    c2Var2 = null;
                }
            } else {
                c2Var2 = null;
            }
            if (c2Var2 != null) {
                fbVar = new fb(c2Var2, dpVar, fqVar, null);
            }
        }
        return new bf(pVar, dVar, dVar2, new lh(ftVar, i, num, gVar2, (byte) 27), pVar2, jVar2, jVar3, new xz(b4Var, clVar, cVar, lVar, ftVar, fqVar, dpVar, (byte) 25), jVar4, new h99.c(ftVar, gVar3, (byte) 6), bVar, c5Var, fbVar, c2Var != null ? new kf(c2Var, (byte) 16) : null, kVar2 != null ? new j6(kVar2, ftVar, (byte) 8) : null, new f4.ct((Object) lVar, (Object) ftVar, (Object) fqVar, (Object) dpVar, (byte) 23), new b86((Object) ftVar, (Object) dpVar, (Object) jVar5, (Object) fqVar, (Object) clVar2, (byte) 26));
    }

    public static final i03.f H(g62.c cVar, int i, String str, List list, i03.b6 b6Var, int i24) {
        return new i03.f("mobile", cVar.H(), str, "inline", list, i24 > 0 ? new i03.b(Integer.valueOf(i24), null, Integer.valueOf(i), 6) : null, fg.B, b6Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    public static final gl J(p69.j jVar, p69.k kVar, boolean z, bp bpVar, dp dpVar, k08.bk bkVar, g56.k kVar2, String str, Boolean bool, p69.g gVar, h hVar, c2 c2Var, p69.j jVar2, gg ggVar, i03.f fVar) {
        boolean z8;
        String strB39;
        String strJ6;
        String strB40;
        String strW2;
        String strB47 = dpVar.B47();
        d08.c6 c6VarJ = strB47 != null ? bkVar.J(strB47) : null;
        bpVar.getClass();
        List list = c6VarJ != null ? c6VarJ.Q : null;
        if (list != null && !list.isEmpty()) {
            g21.k kVar3 = bpVar.B;
            gx.C.getClass();
            z8 = g21.p.C(kVar3, gx.J());
        }
        p53.d dVarP = p52.v.P();
        dVarP.add(c22.z.CG);
        if (jVar != null) {
            dVarP.add(c22.z.CF);
        }
        if (kVar != null) {
            dVarP.add(c22.z.CH);
        }
        if (z) {
            dVarP.add(c22.z.CK);
        }
        if (z8) {
            dVarP.add(c22.z.CL);
        }
        p53.d dVarJ = p52.v.J(dVarP);
        c6 c6VarB = ggVar.B();
        if (c6VarB == null) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.C("[McpAppSession] use_sdk=on handoff=none", new g59.b2[0], "Log");
        } else if (c6VarB.C() == null) {
            g59.b1 b1Var2 = g59.b1.B;
            g59.b1.C("[McpAppSession] use_sdk=on handoff=record_only", new g59.b2[0], "Log");
        } else if (c6VarB.F().ordinal() != 0) {
            g59.b1 b1Var3 = g59.b1.B;
            g59.b1.C("[McpAppSession] use_sdk=on handoff=bootstrap_refetched", new g59.b2[0], "Log");
        } else {
            g59.b1 b1Var4 = g59.b1.B;
            g59.b1.C("[McpAppSession] use_sdk=on handoff=bootstrap_cached", new g59.b2[0], "Log");
        }
        String strB41 = dpVar.B40();
        if (strB41 == null) {
            strB41 = null;
        }
        if (strB41 == null) {
            strB41 = "";
        }
        String strB48 = dpVar.B47();
        if (strB48 == null) {
            strB48 = null;
        }
        String str2 = strB48 != null ? strB48 : "";
        String strB46 = dpVar.B46();
        String strB310 = dpVar.B39();
        ArrayList arrayListCZ = p52.b2.CZ(dVarJ, p52.t.C0(new c22.z[]{gVar != null ? c22.z.CJ : null, c2Var != null ? c22.z.CM : null, c2Var != null ? c22.z.JX : null, (gVar == null || !dpVar.B38() || c2Var == null || !c2Var.B()) ? null : c22.z.CN, jVar2 != null ? c22.z.CP : null}));
        String strQS = dpVar.QS();
        String strB43 = dpVar.B43();
        String strB42 = fVar.B40();
        List listB38 = fVar.B38();
        if (listB38 == null) {
            listB38 = p52.b9.CF;
        }
        i03.b bVarB39 = fVar.B39();
        c22.m mVar = null;
        if (bVarB39 != null) {
            Integer numB40 = bVarB39.B40();
            Double dValueOf = numB40 != null ? Double.valueOf(numB40.intValue()) : null;
            Integer numB38 = bVarB39.B38();
            Double dValueOf2 = numB38 != null ? Double.valueOf(numB38.intValue()) : null;
            Integer numB39 = bVarB39.B39();
            mVar = new c22.m(dValueOf, dValueOf2, numB39 != null ? Double.valueOf(numB39.intValue()) : null);
        }
        i03.b6 b6VarB41 = fVar.B41();
        c22.k kVar4 = new c22.k(strB42, listB38, mVar, b6VarB41 != null ? new c22.bp(Double.valueOf(b6VarB41.B41()), Double.valueOf(b6VarB41.B38()), Double.valueOf(b6VarB41.B39()), Double.valueOf(b6VarB41.B40())) : null, str, kVar2.ordinal() == 1 ? "system" : null);
        c6 c6VarB2 = ggVar.B();
        c22.b1 b1Var5 = null;
        if (c6VarB2 != null) {
            b1Var5 = new c22.b1(new c22.b9(c6VarB2.D(), c6VarB2.G().B3()), c6VarB2.B());
            f11.b4 b4VarC = c6VarB2.C();
            cp cpVarB = b4VarC != null ? b4VarC.B() : null;
            int iB0 = kt.B0(cpVarB);
            if (iB0 != -1) {
                b1Var5 = iB0 != 0 ? c22.b1.B38(b1Var5, ((cn) cpVarB).B(), null, 11) : c22.b1.B38(b1Var5, null, ((cm) cpVarB).B(), 7);
            }
        }
        cc ccVarB44 = dpVar.B44();
        if (ccVarB44 == null || (strB39 = ccVarB44.B39()) == null) {
            strB39 = null;
        }
        cc ccVarB45 = dpVar.B44();
        if (ccVarB45 == null || (strJ6 = ccVarB45.J6()) == null) {
            strJ6 = null;
        }
        cc ccVarB46 = dpVar.B44();
        if (ccVarB46 == null || (strB40 = ccVarB46.B40()) == null) {
            strB40 = null;
        }
        cc ccVarB47 = dpVar.B44();
        if (ccVarB47 == null || (strW2 = ccVarB47.W2()) == null) {
            strW2 = null;
        }
        return new gl(new c22.bc_(strB41, str2, strB46, strB310, arrayListCZ, strQS, strB43, kVar4, b1Var5, bool, strB39, strJ6, strB40, strW2), gVar);
    }

    public static final void K(dp dpVar, cl clVar) {
        c6 c6VarB;
        f11.b4 b4VarC;
        String strB47;
        gg ggVarB49 = dpVar.B49();
        if (ggVarB49 == null || (c6VarB = ggVarB49.B()) == null || (b4VarC = c6VarB.C()) == null || !b4VarC.C() || (strB47 = dpVar.B47()) == null) {
            return;
        }
        clVar.B(strB47);
    }

    public static final float L(m3.cf cfVar, int i, Integer num, int i24) {
        o6.h hVar = (o6.h) cfVar.B;
        return hVar != null ? hVar.CF : W(null, i, num, i24);
    }

    public static final boolean M(h9.c6 c6Var) {
        return ((Boolean) c6Var.getValue()).booleanValue();
    }

    public static final boolean N(h9.c6 c6Var) {
        return ((Boolean) c6Var.getValue()).booleanValue();
    }

    public static final void P(ft ftVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-103249089);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, ftVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            h9.j.L(bfVar, Integer.valueOf(ftVar.L()), (p69.j) g51.r.C(bfVar, g51.r.D(iG7, 32), new h43.b9(bVar, (byte) 4)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h48.fx(ftVar, bVar, i, (byte) 14);
        }
    }

    public static final void Q(ft ftVar, dc dcVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-40332320);
        if (g51.d.J6(bfVar, g51.d.H7(bfVar, dcVar, i, g51.d.F(bfVar, ftVar, i, i)))) {
            df dfVarD = ftVar.V().D(dcVar);
            if (dfVarD == null) {
                bfVar.CD(1050810198);
            } else {
                bfVar.CD(1050810199);
                bfVar.C8(-1078359411, dfVarD);
                p69.k kVarB = dcVar != null ? dcVar.B() : null;
                if (kVarB == null) {
                    bfVar.CD(930618669);
                } else {
                    bfVar.CD(-1078358700);
                    ((i9.d) kVarB).invoke(dfVarD, bfVar, 8);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h48.fx(ftVar, dcVar, i, (byte) 15);
        }
    }

    public static final ft R(Object obj) {
        return (ft) obj;
    }

    public static final g56.k S(h9.m mVar) {
        g56.k kVarN;
        h9.bf bfVar = (h9.bf) mVar;
        g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
        boolean zL = bfVar.L(b2Var);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = (g56.bg) b2Var.J(g56.bg.class, null);
            bfVar.CQ(objBV);
        }
        g56.bg bgVar = (g56.bg) objBV;
        return (bgVar == null || (kVarN = ((g56.b9) bgVar).N()) == null) ? g56.k.DEFAULT : kVarN;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    public static final h9.cs T(o98.d dVar, p69.b bVar, h9.m mVar) {
        boolean z;
        Activity activity;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1689267450);
        g16.b2 b2VarB = g17.b.B(bfVar);
        boolean zL = bfVar.L(b2VarB);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            objBV = (bp) b2VarB.J(bp.class, null);
            bfVar.CQ(objBV);
        }
        bp bpVar = (bp) objBV;
        p51.h hVar = null;
        if (bpVar != null) {
            boolean zL2 = bfVar.L(bpVar);
            Object objBV2 = bfVar.BV();
            if (zL2 || objBV2 == bsVar) {
                g21.k kVar = bpVar.B;
                gx.C.getClass();
                if (!g21.p.N(kVar, gx.S())) {
                    z = ((b86) dVar.CF) != null;
                }
                objBV2 = Boolean.valueOf(z);
                bfVar.CQ(objBV2);
            }
            if (((Boolean) objBV2).booleanValue() && (activity = (Activity) bfVar.Q(b7.s.B)) != null) {
                boolean zL3 = bfVar.L(b2VarB);
                Object objBV3 = bfVar.BV();
                if (zL3 || objBV3 == bsVar) {
                    objBV3 = (k38.x) b2VarB.J(k38.x.class, null);
                    bfVar.CQ(objBV3);
                }
                k38.x xVar = (k38.x) objBV3;
                if (xVar != null) {
                    h9.c6 c6VarBS = h9.j.BS(((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle(), bfVar);
                    boolean zL4 = bfVar.L(b2VarB);
                    Object objBV4 = bfVar.BV();
                    if (zL4 || objBV4 == bsVar) {
                        objBV4 = ((k64.n) b2VarB.G(k64.n.class, null)).F();
                        bfVar.CQ(objBV4);
                    }
                    k64.n nVar = (k64.n) objBV4;
                    boolean zN = bfVar.N(nVar) | bfVar.N(dVar);
                    Object objBV5 = bfVar.BV();
                    if (zN || objBV5 == bsVar) {
                        objBV5 = new h4.bw(nVar, dVar, (byte) 15);
                        bfVar.CQ(objBV5);
                    }
                    k38.bc_ bc_VarBD = k26.b0.BD((p69.g) objBV5, bfVar);
                    boolean zL5 = bfVar.L(b2VarB) | bfVar.L(dVar) | bfVar.L(bVar) | bfVar.L(bc_VarBD);
                    Object objBV6 = bfVar.BV();
                    if (zL5 || objBV6 == bsVar) {
                        objBV6 = new ff(new e58.bl(bVar, xVar, dVar, c6VarBS, (byte) 21), bpVar, ((g12.j) b2VarB.G(g12.j.class, null)).C(), dVar, bc_VarBD, ((g69.k) ((g69.b) b2VarB.G(g69.b.class, null))).B() ? (g25.k) b2VarB.G(g25.k.class, null) : (g25.m) b2VarB.G(g25.m.class, null), (g12.z) b2VarB.G(g12.z.class, null));
                        bfVar.CQ(objBV6);
                    }
                    p69.j jVar = (p69.j) objBV6;
                    boolean zL6 = bfVar.L(activity) | bfVar.L(jVar);
                    Object objBV7 = bfVar.BV();
                    if (zL6 || objBV7 == bsVar) {
                        objBV7 = p51.j.D(new i01.g(jVar, activity, (byte) 2));
                        bfVar.CQ(objBV7);
                    }
                    hVar = (p51.h) objBV7;
                }
            }
        }
        bfVar.Z(false);
        boolean zL7 = bfVar.L(hVar);
        Object objBV8 = bfVar.BV();
        if (zL7 || objBV8 == bsVar) {
            objBV8 = B.D(new d44.cx(hVar, (byte) 2));
            bfVar.CQ(objBV8);
        }
        return (h9.cs) objBV8;
    }

    public static final void V(fq fqVar, String str, ft ftVar, boolean z) {
        ftVar.V().B(null, null);
        ftVar.Z().BR();
        bj.Q(ftVar.Z());
        ftVar.Z().onPause();
        ftVar.Z().BX(bf.B38(ftVar.Z().BN(), null, null, null, null, null, 131007));
        bj.G(ftVar);
        ftVar.B1();
        if (fqVar.F.get(str) == ftVar) {
            ((p52.s) fqVar.G.CG).remove(new bk(fqVar, str));
            ((p52.s) fqVar.G.CG).addLast(new bk(fqVar, str));
            if (!z) {
                fqVar.G.C1();
            }
        }
        ftVar.B2();
    }

    public static final float W(ft ftVar, int i, Integer num, int i24) {
        int iG = ftVar != null ? ftVar.G() : 0;
        int iR = ftVar != null ? ftVar.R() : 0;
        Integer numValueOf = null;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue > i24) {
                iIntValue = i24;
            }
            numValueOf = Integer.valueOf(iIntValue);
        }
        if (numValueOf == null || iR >= numValueOf.intValue()) {
            if (iG > 0) {
                i = iG;
            }
            if (i <= i24) {
                i24 = i;
            }
        } else {
            i24 = numValueOf.intValue();
        }
        return i24;
    }
}
