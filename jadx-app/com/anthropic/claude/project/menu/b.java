package com.anthropic.claude.project.menu;

import d21.b8;
import d21.h;
import d23.bg;
import d51.cg;
import d54.ss;
import d98.bf4;
import d98.zs;
import e40.p;
import e50.c9;
import e50.cb;
import f41.k7;
import g51.r;
import h03.bw;
import h9.b7;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cf;
import h9.ct;
import h9.j;
import h9.l;
import i53.q;
import i54.cj;
import i75.cl;
import i79.b4;
import i81.c;
import i82.dn;
import i84.f;
import i84.k;
import i84.n;
import i9.d;
import i90.m;
import j6.s;
import j6.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k67.bc_;
import m1.cz;
import m1.d0;
import p51.b2;
import p52.b3;
import p52.b9;
import p52.v;
import p69.g;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final b7 B = new b7(new dn((byte) 8), (byte) 1);

    /* JADX WARN: Code duplicated, block: B:105:0x0134  */
    /* JADX WARN: Code duplicated, block: B:163:0x0217  */
    /* JADX WARN: Code duplicated, block: B:170:0x0225  */
    /* JADX WARN: Code duplicated, block: B:176:0x0231  */
    public static final void B(h hVar, p69.b bVar, g gVar, p69.b bVar2, w wVar, m mVar, String str, g gVar2, p69.b bVar3, p69.b bVar4, boolean z, p69.b bVar5, d dVar, h9.m mVar2, int i, int i24, int i39) {
        int i100;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        bf bfVar = (bf) mVar2;
        bfVar.CG(947473259);
        int i101 = i;
        if ((i & 6) == 0) {
            i101 = (bfVar.L(hVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i101 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i101 |= bfVar.N(gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i101 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        int i102 = i39 & 16;
        if (i102 != 0) {
            i101 |= 24576;
        } else if ((i & 24576) == 0) {
            i101 |= bfVar.L(wVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i101 |= bfVar.L(mVar) ? 131072 : 65536;
        }
        int i103 = i39 & 64;
        if (i103 != 0) {
            i101 |= 1572864;
        } else if ((1572864 & i) == 0) {
            i101 |= bfVar.L(str) ? 1048576 : 524288;
        }
        int i104 = i39 & 128;
        if (i104 != 0) {
            i101 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i101 |= bfVar.N(gVar2) ? 8388608 : 4194304;
        }
        int i105 = i39 & 256;
        if (i105 != 0) {
            i101 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i101 |= bfVar.N(bVar3) ? 67108864 : 33554432;
        }
        int i106 = i39 & 512;
        if (i106 != 0) {
            i101 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i101 |= bfVar.N(bVar4) ? 536870912 : 268435456;
        }
        int i107 = i39 & 1024;
        if (i107 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 = i24 | (bfVar.M(z) ? 4 : 2);
            }
        }
        int i108 = i39 & 2048;
        if (i108 != 0) {
            i100 |= 48;
        } else if ((i24 & 48) == 0) {
            i100 |= bfVar.N(bVar5) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= bfVar.N(dVar) ? 256 : 128;
        }
        if ((306783379 & i101) == 306783378) {
            z8 = (i100 & 147) != 146;
        }
        if (bfVar.C1(z8, i101 & 1)) {
            if (i102 != 0) {
                wVar = s.CF;
            }
            if (i103 != 0) {
                str = "";
            }
            Object obj = l.B;
            if (i104 != 0) {
                Object objBV = bfVar.BV();
                if (objBV == obj) {
                    objBV = new c((byte) 14);
                    bfVar.CQ(objBV);
                }
                gVar2 = (g) objBV;
            }
            if (i105 != 0) {
                Object objBV2 = bfVar.BV();
                if (objBV2 == obj) {
                    objBV2 = new dn((byte) 2);
                    bfVar.CQ(objBV2);
                }
                bVar3 = (p69.b) objBV2;
            }
            if (i106 != 0) {
                Object objBV3 = bfVar.BV();
                if (objBV3 == obj) {
                    objBV3 = new dn((byte) 3);
                    bfVar.CQ(objBV3);
                }
                bVar4 = (p69.b) objBV3;
            }
            if (i107 != 0) {
                z = true;
            }
            if (i108 != 0) {
                Object objBV4 = bfVar.BV();
                if (objBV4 == obj) {
                    objBV4 = new dn((byte) 4);
                    bfVar.CQ(objBV4);
                }
                bVar5 = (p69.b) objBV4;
            }
            Object objBV5 = bfVar.BV();
            if (objBV5 == obj) {
                objBV5 = j.BH(null);
                bfVar.CQ(objBV5);
            }
            c6 c6Var = (c6) objBV5;
            Object objBV6 = bfVar.BV();
            if (objBV6 == obj) {
                objBV6 = j.BH(Boolean.FALSE);
                bfVar.CQ(objBV6);
            }
            c6 c6Var2 = (c6) objBV6;
            boolean z13 = gVar != null;
            cb cbVarB = c9.B(bg.CG, hVar.B, bfVar);
            int i109 = i101 & 14;
            int i110 = 458752 & i101;
            boolean zM = (i109 == 4) | bfVar.M(z13) | ((i100 & 14) == 4) | (i110 == 131072) | bfVar.L(cbVarB);
            Object objBV7 = bfVar.BV();
            if (zM || objBV7 == obj) {
                boolean zB41 = hVar.B41();
                if (mVar != null) {
                    boolean z14 = mVar.B;
                    List list = hVar.W;
                    if (list != null) {
                        z12 = list.contains(b8.CN);
                    }
                    boolean z15 = mVar.C;
                    boolean z16 = hVar.F;
                    if (z14 && z12) {
                        z10 = true;
                        if (!z15 && z16) {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                if (mVar != null) {
                    boolean z17 = mVar.B;
                    boolean z18 = hVar.F;
                    if (z17) {
                        z11 = z18 ? false : true;
                    }
                }
                p53.d dVarP = v.P();
                dVarP.add(new i84.d(hVar.N));
                if (cbVarB != null && !b96.b.B2(hVar)) {
                    dVarP.add(new i84.g(cbVarB));
                }
                if (zB41) {
                    dVarP.add(i84.c.CF);
                }
                if (z10) {
                    dVarP.add(i84.c.CG);
                }
                if (z11) {
                    dVarP.add(f.CH);
                }
                if (z13 && zB41) {
                    dVarP.add(b96.b.B2(hVar) ? i84.h.CH : i84.c.CH);
                }
                if (z && hVar.B40()) {
                    dVarP.add(i84.c.CJ);
                }
                objBV7 = v.J(dVarP);
                bfVar.CQ(objBV7);
            }
            List list2 = (List) objBV7;
            bfVar.CD(-11228757);
            ArrayList arrayList = new ArrayList(b3.B5(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(g35.f.S(h02.g.BG((i84.j) it.next()), bfVar));
            }
            bfVar.Z(false);
            boolean zL = (i109 == 4) | bfVar.L(list2) | bfVar.L(arrayList) | ((i101 & 112) == 32) | ((i101 & 896) == 256) | (i110 == 131072) | ((i100 & 112) == 32);
            Object objBV8 = bfVar.BV();
            if (zL || objBV8 == obj) {
                f53.v vVar = new f53.v((Object) hVar, (Object) bVar, (Object) mVar, (Object) bVar5, gVar, (Object) c6Var, (byte) 14);
                objBV8 = new k(list2, k61.w.B6(list2, arrayList, new c((byte) 13), vVar), vVar);
                bfVar.CQ(objBV8);
            }
            Object obj2 = (k) objBV8;
            boolean z19 = true;
            if (((i84.c) zs.H(j6.c.CF, false, bfVar, wVar, c6Var)) == null && !((Boolean) c6Var2.getValue()).booleanValue()) {
                z19 = false;
            }
            dVar.invoke(obj2, Boolean.valueOf(z19), bfVar, Integer.valueOf(i100 & 896));
            i84.c cVar = (i84.c) c6Var.getValue();
            Object objBV9 = bfVar.BV();
            if (objBV9 == obj) {
                objBV9 = new cj(c6Var, (byte) 28);
                bfVar.CQ(objBV9);
            }
            p69.b bVar6 = (p69.b) objBV9;
            Object objBV10 = bfVar.BV();
            if (objBV10 == obj) {
                objBV10 = new q(c6Var2, (byte) 10);
                bfVar.CQ(objBV10);
            }
            int i111 = i101 >> 3;
            int i112 = i109 | 1769472 | (i111 & 112) | (i111 & 896) | ((i101 >> 6) & 7168);
            int i113 = i101 << 3;
            C(hVar, gVar, bVar2, mVar, cVar, bVar6, (g) objBV10, str, gVar2, bVar3, bVar4, bfVar, i112 | (29360128 & i113) | (234881024 & i113) | (i113 & 1879048192), (i101 >> 27) & 14);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p(hVar, bVar, gVar, bVar2, wVar, mVar, str, gVar2, bVar3, bVar4, z, bVar5, dVar, i, i24, i39);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006f  */
    public static final void C(final h hVar, final g gVar, final p69.b bVar, final m mVar, final i84.c cVar, final p69.b bVar2, final g gVar2, final String str, final g gVar3, final p69.b bVar3, final p69.b bVar4, h9.m mVar2, final int i, final int i24) {
        boolean z;
        ct ctVarB5;
        p69.j jVar;
        bf bfVar = (bf) mVar2;
        bfVar.CG(-364972638);
        int iBT = g51.d.BT(bfVar, mVar, i, g51.d.GB(bfVar, bVar, i, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, hVar, i, i))));
        if ((i & 24576) == 0) {
            iBT |= bfVar.J(cVar != null ? cVar.ordinal() : -1) ? 16384 : 8192;
        }
        int iH1 = g51.d.H1(bfVar, bVar3, i, g51.d.GX(bfVar, gVar3, i, g51.d.DS(bfVar, str, i, g51.d.GQ(bfVar, gVar2, i, g51.d.GM(bfVar, bVar2, i, iBT)))));
        int iG5 = g51.d.G5(bfVar, bVar4, i24, i24);
        if ((306783379 & iH1) == 306783378) {
            z = (iG5 & 3) != 2;
        }
        if (bfVar.C1(z, iH1 & 1)) {
            if (bc_.BD(cVar != null, bfVar)) {
                ProjectItemMenuDialogDestination.Dismissed dismissed = ProjectItemMenuDialogDestination.Dismissed.INSTANCE;
                String strN = ss.N(l01.b.L(p70.b8.B(ProjectItemMenuDialogDestination.class)), hVar.B, str);
                Object objBV = bfVar.BV();
                bs bsVar = l.B;
                if (objBV == bsVar) {
                    objBV = n.CF;
                    bfVar.CQ(objBV);
                }
                p69.b bVar5 = (p69.b) objBV;
                Object objBV2 = bfVar.BV();
                if (objBV2 == bsVar) {
                    objBV2 = new bf4(dismissed, (byte) 28);
                    bfVar.CQ(objBV2);
                }
                l08.j jVarBK = k28.b.BK(strN, true, bVar5, null, dismissed, (p69.b) objBV2, bfVar);
                cz czVar = (cz) bfVar.Q(d0.B);
                cf cfVar = (cf) bfVar.Q(B);
                if (cVar == null && p70.q.H(((l51.b) jVarBK.CG.getValue()).B.B, dismissed)) {
                    bfVar.CD(1958900192);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1958588828);
                    j.J(czVar, (g) r.C(bfVar, bfVar.L(czVar) | r.D(iH1, 1048576) | bfVar.L(cfVar), new b4(czVar, gVar2, cfVar, (byte) 1)), bfVar);
                    bfVar.Z(false);
                }
                j.L(bfVar, cVar, (p69.j) r.C(bfVar, r.D(iH1, 16384) | bfVar.N(jVarBK) | r.D(iH1, 131072), new k7((Object) cVar, (Object) jVarBK, (Object) bVar2, (byte) 27)));
                k26.b4.F(jVarBK, null, null, i9.k.G(1195462920, new cg((Object) hVar, r.C(bfVar, bfVar.N(jVarBK), new i75.d(jVarBK, (byte) 13)), (Object) bVar4, (Object) gVar3, (Object) bVar3, (Object) mVar, (Object) gVar, (Object) bVar, (byte) 11), bfVar), bfVar, 3072, 6);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: i84.l
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        b2 b2Var = b2.B;
                        int i39 = i24;
                        int i100 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).intValue();
                                int iC2 = h9.j.C2(i100 | 1);
                                int iC3 = h9.j.C2(i39);
                                com.anthropic.claude.project.menu.b.C(hVar, gVar, bVar, mVar, cVar, bVar2, gVar2, str, gVar3, bVar3, bVar4, (h9.m) obj, iC2, iC3);
                                break;
                            default:
                                ((Integer) obj2).intValue();
                                int iC4 = h9.j.C2(i100 | 1);
                                int iC5 = h9.j.C2(i39);
                                com.anthropic.claude.project.menu.b.C(hVar, gVar, bVar, mVar, cVar, bVar2, gVar2, str, gVar3, bVar3, bVar4, (h9.m) obj, iC4, iC5);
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
            jVar = new p69.j() { // from class: i84.l
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    b2 b2Var = b2.B;
                    int i39 = i24;
                    int i100 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).intValue();
                            int iC2 = h9.j.C2(i100 | 1);
                            int iC3 = h9.j.C2(i39);
                            com.anthropic.claude.project.menu.b.C(hVar, gVar, bVar, mVar, cVar, bVar2, gVar2, str, gVar3, bVar3, bVar4, (h9.m) obj, iC2, iC3);
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            int iC4 = h9.j.C2(i100 | 1);
                            int iC5 = h9.j.C2(i39);
                            com.anthropic.claude.project.menu.b.C(hVar, gVar, bVar, mVar, cVar, bVar2, gVar2, str, gVar3, bVar3, bVar4, (h9.m) obj, iC4, iC5);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void D(k kVar, boolean z, p69.b bVar, List list, h9.m mVar, int i, int i24) {
        bf bfVar;
        bf bfVar2 = (bf) mVar;
        bfVar2.CG(1210809377);
        List list2 = list;
        int iHH = g51.d.HH(bfVar2, list2, i, i24, g51.d.GB(bfVar2, bVar, i, g51.d.W(bfVar2, z, i, g51.d.F(bfVar2, kVar, i, i))));
        if (g51.d.JC(bfVar2, iHH)) {
            if ((i24 & 8) != 0) {
                list2 = b9.CF;
            }
            int i39 = iHH >> 3;
            bfVar = bfVar2;
            bw.B(z, bVar, new cl((Object) kVar, list2, (byte) 6), null, (((long) Float.floatToRawIntBits(-8.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), null, null, null, null, 0.0f, false, false, false, null, null, bfVar, (i39 & 14) | 24576 | (i39 & 112), 0, 131048);
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i62.cg((Object) kVar, z, bVar, (Object) list2, i, i24, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0181  */
    public static final void F(h hVar, boolean z, p69.b bVar, p69.b bVar2, g gVar, p69.b bVar3, w wVar, m mVar, String str, g gVar2, p69.b bVar4, p69.b bVar5, boolean z8, List list, p69.b bVar6, d dVar, h9.m mVar2, int i, int i24, int i39) {
        int i100;
        boolean z10;
        bf bfVar = (bf) mVar2;
        bfVar.CG(242705333);
        int i101 = i;
        if ((i & 6) == 0) {
            i101 = (bfVar.L(hVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i101 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i101 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i101 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i101 |= bfVar.N(gVar) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i101 |= bfVar.N(bVar3) ? 131072 : 65536;
        }
        int i102 = i39 & 64;
        if (i102 != 0) {
            i101 |= 1572864;
        } else if ((1572864 & i) == 0) {
            i101 |= bfVar.L(wVar) ? 1048576 : 524288;
        }
        int i103 = i39 & 128;
        if (i103 != 0) {
            i101 |= 12582912;
        } else if ((12582912 & i) == 0) {
            i101 |= bfVar.L(mVar) ? 8388608 : 4194304;
        }
        int i104 = i39 & 256;
        if (i104 != 0) {
            i101 |= 100663296;
        } else if ((100663296 & i) == 0) {
            i101 |= bfVar.L(str) ? 67108864 : 33554432;
        }
        int i105 = i39 & 512;
        if (i105 != 0) {
            i101 |= 805306368;
        } else if ((805306368 & i) == 0) {
            i101 |= bfVar.N(gVar2) ? 536870912 : 268435456;
        }
        int i106 = i39 & 1024;
        if (i106 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 = i24 | (bfVar.N(bVar4) ? 4 : 2);
            }
        }
        int i107 = i39 & 2048;
        if (i107 != 0) {
            i100 |= 48;
        } else if ((i24 & 48) == 0) {
            i100 |= bfVar.N(bVar5) ? 32 : 16;
        }
        int i108 = i39 & 4096;
        if (i108 != 0) {
            i100 |= 384;
        } else if ((i24 & 384) == 0) {
            i100 |= bfVar.M(z8) ? 256 : 128;
        }
        int i109 = i39 & 8192;
        if (i109 != 0) {
            i100 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i100 |= (i24 & 4096) == 0 ? bfVar.L(list) : bfVar.N(list) ? 2048 : 1024;
        }
        int i110 = i39 & 16384;
        if (i110 != 0) {
            i100 |= 24576;
        } else if ((i24 & 24576) == 0) {
            i100 |= bfVar.N(bVar6) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i100 |= bfVar.N(dVar) ? 131072 : 65536;
        }
        if ((306783379 & i101) == 306783378) {
            z10 = (74899 & i100) != 74898;
        }
        if (bfVar.C1(z10, i101 & 1)) {
            if (i102 != 0) {
                wVar = s.CF;
            }
            if (i103 != 0) {
                mVar = null;
            }
            if (i104 != 0) {
                str = "";
            }
            bs bsVar = l.B;
            if (i105 != 0) {
                Object objBV = bfVar.BV();
                if (objBV == bsVar) {
                    objBV = new c((byte) 12);
                    bfVar.CQ(objBV);
                }
                gVar2 = (g) objBV;
            }
            if (i106 != 0) {
                Object objBV2 = bfVar.BV();
                if (objBV2 == bsVar) {
                    objBV2 = new dn((byte) 5);
                    bfVar.CQ(objBV2);
                }
                bVar4 = (p69.b) objBV2;
            }
            if (i107 != 0) {
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = new dn((byte) 6);
                    bfVar.CQ(objBV3);
                }
                bVar5 = (p69.b) objBV3;
            }
            if (i108 != 0) {
                z8 = true;
            }
            if (i109 != 0) {
                list = b9.CF;
            }
            if (i110 != 0) {
                Object objBV4 = bfVar.BV();
                if (objBV4 == bsVar) {
                    objBV4 = new dn((byte) 7);
                    bfVar.CQ(objBV4);
                }
                bVar6 = (p69.b) objBV4;
            }
            int i111 = i101 & 14;
            int i112 = i101 >> 6;
            int i113 = i100 << 24;
            B(hVar, bVar2, gVar, bVar3, wVar, mVar, str, gVar2, bVar4, bVar5, z8, bVar6, i9.k.G(-448993349, new e02.j(dVar, list, z, bVar), bfVar), bfVar, i111 | (i112 & 112) | (i112 & 896) | (i112 & 7168) | (57344 & i112) | (458752 & i112) | (3670016 & i112) | (i112 & 29360128) | (234881024 & i113) | (i113 & 1879048192), ((i100 >> 6) & 14) | 384 | ((i100 >> 9) & 112), 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h07.b(hVar, z, bVar, bVar2, gVar, bVar3, wVar, mVar, str, gVar2, bVar4, bVar5, z8, list, bVar6, dVar, i, i24, i39);
        }
    }
}
