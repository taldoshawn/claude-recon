package com.anthropic.claude.chat.menu;

import c70.gv;
import c84.bb;
import c84.db;
import c84.m;
import d37.b5;
import d37.dr;
import d37.hl;
import d44.fb;
import d45.c1;
import d54.ss;
import d55.lq;
import d64.cl;
import d71.f0;
import d72.nr;
import d89.kh;
import d98.bf4;
import e00.gb;
import e00.gd;
import e32.gf;
import e36.b0;
import e38.dv;
import e50.bt;
import e50.bz;
import e50.c0;
import e50.r;
import e50.v;
import e81.dm;
import e81.f7;
import g16.b2;
import g35.k;
import g51.d;
import h03.bw;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import h9.l;
import i36.bj;
import i85.bg;
import i88.bv;
import i88.h;
import j6.s;
import j6.w;
import java.util.ArrayList;
import java.util.List;
import k26.b4;
import k32.bp;
import k32.cm;
import k32.dn;
import k32.fq;
import k56.j0;
import k67.bc_;
import l01.bn;
import m1.cz;
import m1.d0;
import org.chromium.net.R;
import p52.b9;
import p69.g;
import p69.j;
import p70.b8;
import p70.q;
import p92.p;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:177:0x0207  */
    /* JADX WARN: Code duplicated, block: B:227:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:271:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:293:0x041f  */
    public static final void B(final m mVar, final boolean z, final p69.b bVar, final p69.b bVar2, final g gVar, final p69.b bVar3, final p69.b bVar4, final p69.b bVar5, final w wVar, final v vVar, final boolean z8, final String str, final g gVar2, final p69.b bVar6, final p69.b bVar7, final p69.b bVar8, final j jVar, final j jVar2, final g gVar3, final p pVar, final j jVar3, final boolean z10, h9.m mVar2, final int i, final int i24, final int i39, final int i100) {
        int i101;
        int i102;
        boolean z11;
        ct ctVarB5;
        j jVar4;
        boolean z12;
        boolean z13;
        boolean z14;
        bf bfVar = (bf) mVar2;
        bfVar.CG(148275498);
        int i103 = i;
        if ((i & 6) == 0) {
            i103 = (bfVar.L(mVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i103 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i103 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i103 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i103 |= bfVar.N(gVar) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i103 |= bfVar.N(bVar3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i103 |= bfVar.N(bVar4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i103 |= bfVar.N(bVar5) ? 8388608 : 4194304;
        }
        int i104 = i103 | 100663296;
        int i105 = i100 & 512;
        if (i105 != 0) {
            i104 = 905969664 | i103;
        } else if ((i & 805306368) == 0) {
            i104 |= bfVar.J(vVar != null ? vVar.ordinal() : -1) ? 536870912 : 268435456;
        }
        int i106 = i100 & 1024;
        if (i106 != 0) {
            i101 = i24 | 6;
        } else {
            i101 = i24;
            if ((i24 & 6) == 0) {
                i101 = i24 | (bfVar.M(z8) ? 4 : 2);
            }
        }
        int i107 = i100 & 2048;
        if (i107 != 0) {
            i101 |= 48;
        } else if ((i24 & 48) == 0) {
            i101 |= bfVar.L(str) ? 32 : 16;
        }
        int i108 = i100 & 4096;
        if (i108 != 0) {
            i101 |= 384;
        } else if ((i24 & 384) == 0) {
            i101 |= bfVar.N(gVar2) ? 256 : 128;
        }
        int i109 = i100 & 8192;
        if (i109 != 0) {
            i101 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i101 |= bfVar.N(bVar6) ? 2048 : 1024;
        }
        int i110 = i100 & 16384;
        if (i110 != 0) {
            i101 |= 24576;
        } else if ((i24 & 24576) == 0) {
            i101 |= bfVar.N(bVar7) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            int i111 = 65536;
            if ((i100 & 32768) == 0 && bfVar.N(bVar8)) {
                i111 = 131072;
            }
            i101 |= i111;
        }
        int i112 = i100 & 65536;
        if (i112 != 0) {
            i101 |= 1572864;
        } else if ((i24 & 1572864) == 0) {
            i101 |= bfVar.N(jVar) ? 1048576 : 524288;
        }
        int i113 = i100 & 131072;
        if (i113 != 0) {
            i101 |= 12582912;
        } else if ((i24 & 12582912) == 0) {
            i101 |= bfVar.N(jVar2) ? 8388608 : 4194304;
        }
        int i114 = i100 & 262144;
        if (i114 != 0) {
            i101 |= 100663296;
        } else if ((i24 & 100663296) == 0) {
            i101 |= bfVar.N(gVar3) ? 67108864 : 33554432;
        }
        if ((i24 & 805306368) == 0) {
            i101 |= (i24 & 1073741824) == 0 ? bfVar.L(pVar) : bfVar.N(pVar) ? 536870912 : 268435456;
        }
        int i115 = i100 & 1048576;
        if (i115 != 0) {
            i102 = i39 | 6;
        } else {
            i102 = i39;
            if ((i39 & 6) == 0) {
                i102 = i39 | (bfVar.N(jVar3) ? 4 : 2);
            }
        }
        int i116 = i100 & 2097152;
        if (i116 != 0) {
            i102 |= 48;
        } else if ((i39 & 48) == 0) {
            i102 |= bfVar.M(z10) ? 32 : 16;
        }
        if ((i104 & 306783379) == 306783378 && (i101 & 306783379) == 306783378) {
            z11 = (i102 & 19) != 18;
        }
        if (bfVar.C1(z11, i104 & 1)) {
            bfVar.C6();
            int i117 = i & 1;
            bs bsVar = l.B;
            if (i117 == 0 || bfVar.BC()) {
                if (i105 != 0) {
                    vVar = null;
                }
                if (i106 != 0) {
                    z8 = true;
                }
                if (i107 != 0) {
                    str = "";
                }
                byte b = 28;
                if (i108 != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == bsVar) {
                        objBV = new dv(b);
                        bfVar.CQ(objBV);
                    }
                    gVar2 = (g) objBV;
                }
                if (i109 != 0) {
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = new b0((byte) 27);
                        bfVar.CQ(objBV2);
                    }
                    bVar6 = (p69.b) objBV2;
                }
                if (i110 != 0) {
                    Object objBV3 = bfVar.BV();
                    if (objBV3 == bsVar) {
                        objBV3 = new b0((byte) 28);
                        bfVar.CQ(objBV3);
                    }
                    bVar7 = (p69.b) objBV3;
                }
                if ((i100 & 32768) != 0) {
                    i101 &= -458753;
                    bVar8 = bVar5;
                }
                if (i112 != 0) {
                    jVar = null;
                }
                if (i113 != 0) {
                    jVar2 = null;
                }
                if (i114 != 0) {
                    gVar3 = null;
                }
                if (i115 != 0) {
                    jVar3 = null;
                }
                wVar = s.CF;
                if (i116 != 0) {
                    z10 = true;
                }
            } else {
                bfVar.C4();
                if ((i100 & 32768) != 0) {
                    i101 &= -458753;
                }
            }
            bfVar.B0();
            if (!z) {
                z12 = vVar != null;
            }
            if (bc_.BD(z12, bfVar)) {
                ChatItemMenuDialogDestination.Dismissed dismissed = ChatItemMenuDialogDestination.Dismissed.INSTANCE;
                String strN = ss.N(l01.b.L(b8.B(ChatItemMenuDialogDestination.class)), str, mVar.B);
                Object objBV4 = bfVar.BV();
                if (objBV4 == bsVar) {
                    objBV4 = e50.s.CF;
                    bfVar.CQ(objBV4);
                }
                p69.b bVar9 = (p69.b) objBV4;
                Object objBV5 = bfVar.BV();
                if (objBV5 == bsVar) {
                    objBV5 = new bf4(dismissed, (byte) 11);
                    bfVar.CQ(objBV5);
                }
                final l08.j jVarBK = k28.b.BK(strN, true, bVar9, null, dismissed, (p69.b) objBV5, bfVar);
                byte b44 = 3;
                bj.V(jVarBK, null, bfVar, 0, 3);
                boolean zH = q.H(((l51.b) jVarBK.CG.getValue()).B.B, dismissed);
                boolean z15 = !zH;
                if (!z && vVar == null && zH) {
                    bfVar.CD(2052192728);
                } else {
                    bfVar.CD(758935775);
                    D(bfVar, 0);
                }
                bfVar.Z(false);
                if (gVar3 != null) {
                    bfVar.CD(2052237120);
                    c6 c6VarBS = h9.j.BS(gVar3, bfVar);
                    Boolean boolValueOf = Boolean.valueOf(z15);
                    boolean zL = bfVar.L(c6VarBS) | bfVar.M(z15);
                    Object objBV6 = bfVar.BV();
                    if (zL || objBV6 == bsVar) {
                        objBV6 = new f0(z15, c6VarBS, b44);
                        bfVar.CQ(objBV6);
                    }
                    h9.j.J(boolValueOf, (g) objBV6, bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(2052567704);
                    bfVar.Z(false);
                }
                final i73.c cVar = (i73.c) g17.b.C(i73.c.class, bfVar);
                final f7 f7Var = (f7) g17.b.C(f7.class, bfVar);
                c0 c0VarC2 = nr.C2(bfVar);
                int i118 = ((k34.b) bfVar.Q(k34.c.B)).CN;
                c6 c6VarBS2 = h9.j.BS(k.B(bfVar), bfVar);
                boolean zL2 = bfVar.L(c0VarC2) | ((i104 & 14) == 4);
                boolean z16 = true;
                if ((((458752 & i101) ^ 196608) <= 131072 || !bfVar.L(bVar8)) && (i101 & 196608) != 131072) {
                    z16 = false;
                }
                boolean z17 = zL2 | z16;
                if ((i101 & 1879048192) != 536870912) {
                    z13 = false;
                    if ((i101 & 1073741824) != 0 && bfVar.N(pVar)) {
                        z13 = true;
                    }
                } else {
                    z13 = true;
                }
                boolean zJ = z13 | z17 | bfVar.J(i118);
                Object objBV7 = bfVar.BV();
                if (zJ || objBV7 == bsVar) {
                    objBV7 = new fb((Object) c0VarC2, (Object) mVar, (Object) bVar8, (Object) pVar, i118, (byte) 3);
                    bfVar.CQ(objBV7);
                }
                final p69.b bVar10 = (p69.b) objBV7;
                final boolean z18 = mVar.K != null;
                boolean zN = bfVar.N(jVarBK) | ((i104 & 1879048192) == 536870912) | ((i104 & 896) == 256);
                Object objBV8 = bfVar.BV();
                v vVar2 = vVar;
                if (zN || objBV8 == bsVar) {
                    objBV8 = new b(vVar2, jVarBK, bVar);
                    bfVar.CQ(objBV8);
                }
                h9.j.L(bfVar, vVar2, (j) objBV8);
                if (z) {
                    z14 = zH;
                }
                final j jVar5 = jVar3;
                final boolean z19 = z10;
                final p69.b bVar11 = bVar7;
                final j jVar6 = jVar;
                final boolean z20 = z8;
                final g gVar4 = gVar2;
                final j jVar7 = jVar2;
                final p69.b bVar12 = bVar6;
                bw.B(z14, bVar, new j() { // from class: e50.q
                    /* JADX WARN: Code duplicated, block: B:133:0x0430  */
                    /* JADX WARN: Code duplicated, block: B:57:0x017c  */
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        List list;
                        List listB;
                        List listD0;
                        g35.h hVar;
                        String str2;
                        p69.j jVar8;
                        ((Integer) obj2).getClass();
                        h9.bf bfVar2 = (h9.bf) ((h9.m) obj);
                        bfVar2.CD(-33726929);
                        p69.j jVar9 = jVar5;
                        if (jVar9 == null) {
                            bfVar2.CD(263447338);
                            bfVar2.Z(false);
                            list = null;
                        } else {
                            list = (List) ss.G(bfVar2, 1948160951, 0, jVar9, bfVar2);
                            bfVar2.Z(false);
                        }
                        if (list != null && !z19) {
                            bfVar2.Z(false);
                            return list;
                        }
                        h9.b7 b7Var = bt.B;
                        bs bsVar2 = (bs) bfVar2.Q(b7Var);
                        c84.m mVar3 = mVar;
                        if (bsVar2 == null) {
                            bfVar2.CD(263595983);
                            bfVar2.Z(false);
                            listB = null;
                        } else {
                            bfVar2.CD(1948165746);
                            listB = bsVar2.B(new k26.c(mVar3.B), bfVar2, 0);
                            bfVar2.Z(false);
                        }
                        p52.b9 b9Var = p52.b9.CF;
                        if (listB == null) {
                            listB = b9Var;
                        }
                        ArrayList arrayListS = h03.c1.S(listB, bVar11);
                        if (list == null) {
                            bfVar2.CD(263689851);
                            bfVar2.Z(false);
                            listD0 = null;
                        } else {
                            bfVar2.CD(1948168774);
                            listD0 = p52.b2.D0(list, new h03.bh(null, h0.br.G(24, bfVar2), false, 11));
                            bfVar2.Z(false);
                        }
                        if (listD0 == null) {
                            listD0 = b9Var;
                        }
                        ArrayList arrayListCZ = p52.b2.CZ(listD0, arrayListS);
                        p53.d dVarP = p52.v.P();
                        String str3 = mVar3.W;
                        fq fqVar = str3 != null ? new fq(str3) : null;
                        if (!mVar3.C()) {
                            fqVar = null;
                        }
                        String str4 = fqVar != null ? fqVar.B : null;
                        p69.j jVar10 = jVar7;
                        byte b56 = 20;
                        if (str4 == null || (jVar8 = jVar6) == null) {
                            bfVar2.CD(704401265);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(704251349);
                            g98.d dVar = b4.B;
                            dVarP.add(b4.J(new e36.b9(jVar10, gv.OPEN_SCHEDULE, (p69.b) g51.r.C(bfVar2, bfVar2.L(jVar8) | bfVar2.L(new fq(str4)) | bfVar2.L(mVar3), new e36.b9((Object) jVar8, str4, (Object) mVar3, (byte) 19)), b56), bfVar2));
                            bfVar2.Z(false);
                        }
                        Object objBV9 = bfVar2.BV();
                        if (objBV9 == h9.l.B) {
                            objBV9 = mVar3.Z;
                            bfVar2.CQ(objBV9);
                        }
                        c84.bb bbVar = (c84.bb) objBV9;
                        if (com.anthropic.claude.chat.menu.c.H(mVar3)) {
                            bfVar2.CD(704561566);
                            boolean z21 = mVar3.J;
                            e36.b9 b9Var2 = new e36.b9(jVar10, z21 ? gv.UNPIN : gv.PIN, bVar2, b56);
                            g98.d dVar2 = b4.B;
                            dVarP.add(b4.K(z21, false, (p69.g) g51.r.C(bfVar2, bfVar2.L(b9Var2), new e31.n(b9Var2, b56)), bfVar2, 196608, 14));
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(704764337);
                            bfVar2.Z(false);
                        }
                        if (bbVar == null) {
                            hVar = null;
                        } else {
                            int iOrdinal = bbVar.ordinal();
                            if (iOrdinal == 0) {
                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140bb8);
                            } else if (iOrdinal == 1) {
                                hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140bb9);
                            } else {
                                hVar = null;
                            }
                        }
                        if (hVar == null) {
                            bfVar2.CD(704812944);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(704812945);
                            String strS = g35.f.S(hVar.B, bfVar2);
                            g98.d dVar3 = bbVar == c84.bb.CF ? g98.d.F.T6 : g98.d.F.T7;
                            f7 f7Var2 = f7Var;
                            boolean zN2 = bfVar2.N(f7Var2) | bfVar2.L(mVar3);
                            p92.p pVar2 = pVar;
                            boolean zN3 = zN2 | bfVar2.N(pVar2);
                            p69.b bVar13 = bVar12;
                            dVarP.add(new h03.bg(strS, dVar3, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar2, zN3 | bfVar2.L(bVar13), new d77.bd(f7Var2, bbVar, mVar3, pVar2, bVar13)), 4194300));
                            bfVar2.Z(false);
                        }
                        List list2 = mVar3.X;
                        if (list2 == null) {
                            list2 = b9Var;
                        }
                        boolean zContains = list2.contains(c84.bv.CG);
                        l08.j jVar11 = jVarBK;
                        if (zContains) {
                            bfVar2.CD(705389297);
                        } else {
                            bfVar2.CD(-392891781);
                            g98.d dVar4 = b4.B;
                            dVarP.add(h03.bg.B38(b4.M(false, new e36.b9((Object) jVar10, (Object) gv.RENAME, g51.r.C(bfVar2, bfVar2.N(jVar11), new e23.b(jVar11, (byte) 9)), (byte) 20), bfVar2, 3072, 3), null, null, null, null, 8388095));
                        }
                        bfVar2.Z(false);
                        i85.bg bgVarK = com.anthropic.claude.chat.menu.c.K(mVar3, bfVar2);
                        boolean z22 = z20;
                        if (bgVarK == null || !z22) {
                            bgVarK = null;
                        }
                        i73.c cVar2 = cVar;
                        gv gvVar = gv.ADD_TO_PROJECT;
                        h03.bj bjVar = h03.bj.CH;
                        if (bgVarK != null) {
                            bfVar2.CD(705521915);
                            dVarP.add(bjVar);
                            g98.d dVar5 = b4.B;
                            dVarP.add(b4.H(new e36.b9((Object) jVar10, (Object) gvVar, g51.r.C(bfVar2, bfVar2.L(bgVarK) | bfVar2.L(mVar3), new gf(bgVarK, mVar3, (byte) 29)), (byte) 20), bfVar2));
                            bfVar2.Z(false);
                        } else {
                            boolean z23 = z18;
                            if (((i88.d) cVar2).C(z23) && mVar3.D(c84.bv.CH)) {
                                bfVar2.CD(705807332);
                                if (z22 || z23) {
                                    dVarP.add(bjVar);
                                }
                                if (z22) {
                                    bfVar2.CD(705914561);
                                    if (z23) {
                                        gvVar = gv.CHANGE_PROJECT;
                                    }
                                    g98.d dVar6 = b4.B;
                                    dVarP.add(h03.bg.B38(b4.C(z23, new e36.b9((Object) jVar10, (Object) gvVar, g51.r.C(bfVar2, bfVar2.N(jVar11), new e23.b(jVar11, (byte) 10)), (byte) 20), bfVar2), null, null, null, null, 8388095));
                                    bfVar2.Z(false);
                                } else {
                                    bfVar2.CD(706206705);
                                    bfVar2.Z(false);
                                }
                                if (z23) {
                                    bfVar2.CD(706253639);
                                    p69.g gVar5 = gVar4;
                                    boolean zL3 = bfVar2.L(gVar5);
                                    p69.b bVar14 = bVar10;
                                    dVarP.add(b4.L(new e36.b9((Object) jVar10, (Object) gv.REMOVE_FROM_PROJECT, g51.r.C(bfVar2, zL3 | bfVar2.L(bVar14), new kh(gVar5, bVar14, (byte) 7)), (byte) 20), bfVar2));
                                    bfVar2.Z(false);
                                } else {
                                    bfVar2.CD(706570769);
                                    bfVar2.Z(false);
                                }
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(706588625);
                                bfVar2.Z(false);
                            }
                        }
                        h03.bg bgVarC0 = h02.bn.C0(bfVar2);
                        p69.b bVar15 = bVar;
                        if (bgVarC0 == null) {
                            bfVar2.CD(706624801);
                        } else {
                            bfVar2.CD(706624802);
                            dVarP.add(h03.bg.B38(h03.bg.B38(bgVarC0, null, null, null, (p69.b) g51.r.C(bfVar2, bfVar2.L(bVar15) | bfVar2.L(bgVarC0), new f(bVar15, bgVarC0, (byte) 0)), 4194303), null, null, null, null, 8388095));
                        }
                        bfVar2.Z(false);
                        byte b78 = 20;
                        if (bVar4 == null || !mVar3.D(c84.bv.CJ)) {
                            bfVar2.CD(707082641);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(706770316);
                            boolean z24 = true;
                            if (com.anthropic.claude.chat.menu.c.G(mVar3)) {
                                bfVar2.CD(706792842);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(-392841484);
                                z24 = bfVar2.Q(b7Var) != null;
                                bfVar2.Z(false);
                            }
                            boolean z25 = true;
                            if (z24) {
                                bfVar2.CD(706789246);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(-392840238);
                                z25 = bfVar2.Q(j0.C) != null;
                                bfVar2.Z(false);
                            }
                            if (z25) {
                                dVarP.add(bjVar);
                            }
                            g98.d dVar7 = b4.B;
                            dVarP.add(h03.bg.B38(b4.D(false, new e36.b9(jVar10, gv.DELETE, (p69.b) g51.r.C(bfVar2, bfVar2.N(jVar11), new e23.b(jVar11, (byte) 11)), b78), bfVar2, 1), null, null, null, null, 8388095));
                            bfVar2.Z(false);
                        }
                        db dbVar = mVar3.L;
                        if (dbVar != null) {
                            String str5 = dbVar.C;
                            str2 = str5;
                            if (str5 == null || !((Boolean) ((i88.d) cVar2).D.J.getValue()).booleanValue()) {
                                str2 = null;
                            }
                        } else {
                            str2 = null;
                        }
                        if (str2 == null) {
                            bfVar2.CD(707174121);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(707174122);
                            dVarP.add(new h03.bh(null, h0.br.G(24, bfVar2), false, 11));
                            boolean zL4 = bfVar2.L(mVar3);
                            p69.g gVar6 = gVar;
                            p69.b bVar16 = (p69.b) g51.r.C(bfVar2, zL4 | bfVar2.L(gVar6), new g(mVar3, gVar6));
                            gv gvVar2 = gv.OPEN_PROJECT;
                            dVarP.add(new h03.bg(str2, g98.d.F.J1, false, null, false, gvVar2, null, null, 0, null, false, null, 2, 0, null, null, new e36.b9(jVar10, gvVar2, bVar16, b78), 4063196));
                            bfVar2.Z(false);
                        }
                        ArrayList arrayListCZ2 = p52.b2.CZ(arrayListCZ, h03.c1.Q(p52.v.J(dVarP), bVar15));
                        bfVar2.Z(false);
                        return arrayListCZ2;
                    }
                }, null, (((long) Float.floatToRawIntBits(-8.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), null, null, null, null, 0.0f, false, false, true, wVar, null, bfVar, ((i104 >> 3) & 112) | 24576, ((i104 >> 12) & 57344) | 3072, 106472);
                b4.F(jVarBK, null, null, i9.k.G(317110947, new r(mVar, jVarBK, bVar3, bVar4, bVar, bVar5, gVar2, jVar2, bVar10, pVar, c6VarBS2), bfVar), bfVar, 3072, 6);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b56 = 0;
                jVar4 = new j() { // from class: e50.p
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b78 = b56;
                        p51.b2 b2Var = p51.b2.B;
                        int i119 = i39;
                        int i120 = i24;
                        int i121 = i;
                        switch (b78) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i121 | 1);
                                int iC3 = h9.j.C2(i120);
                                int iC4 = h9.j.C2(i119);
                                com.anthropic.claude.chat.menu.c.B(mVar, z, bVar, bVar2, gVar, bVar3, bVar4, bVar5, wVar, vVar, z8, str, gVar2, bVar6, bVar7, bVar8, jVar, jVar2, gVar3, pVar, jVar3, z10, (h9.m) obj, iC2, iC3, iC4, i100);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC5 = h9.j.C2(i121 | 1);
                                int iC6 = h9.j.C2(i120);
                                int iC7 = h9.j.C2(i119);
                                com.anthropic.claude.chat.menu.c.B(mVar, z, bVar, bVar2, gVar, bVar3, bVar4, bVar5, wVar, vVar, z8, str, gVar2, bVar6, bVar7, bVar8, jVar, jVar2, gVar3, pVar, jVar3, z10, (h9.m) obj, iC5, iC6, iC7, i100);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar4;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b78 = 1;
            jVar4 = new j() { // from class: e50.p
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b710 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i119 = i39;
                    int i120 = i24;
                    int i121 = i;
                    switch (b710) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i121 | 1);
                            int iC3 = h9.j.C2(i120);
                            int iC4 = h9.j.C2(i119);
                            com.anthropic.claude.chat.menu.c.B(mVar, z, bVar, bVar2, gVar, bVar3, bVar4, bVar5, wVar, vVar, z8, str, gVar2, bVar6, bVar7, bVar8, jVar, jVar2, gVar3, pVar, jVar3, z10, (h9.m) obj, iC2, iC3, iC4, i100);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC5 = h9.j.C2(i121 | 1);
                            int iC6 = h9.j.C2(i120);
                            int iC7 = h9.j.C2(i119);
                            com.anthropic.claude.chat.menu.c.B(mVar, z, bVar, bVar2, gVar, bVar3, bVar4, bVar5, wVar, vVar, z8, str, gVar2, bVar6, bVar7, bVar8, jVar, jVar2, gVar3, pVar, jVar3, z10, (h9.m) obj, iC5, iC6, iC7, i100);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007f  */
    public static final void C(String str, String str2, boolean z, String str3, l08.j jVar, ChatItemMenuDialogDestination chatItemMenuDialogDestination, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, g gVar, p69.b bVar5, g gVar2, h9.m mVar, int i, int i24) {
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(1541372546);
        int iBC = d.BC(bfVar, z, i, d.V(bfVar, str2, i, d.F(bfVar, str, i, i)));
        if ((i & 3072) == 0) {
            iBC |= bfVar.L(str3 != null ? new dn(str3) : null) ? 2048 : 1024;
        }
        int iH1 = d.H1(bfVar, bVar4, i, d.GX(bfVar, bVar3, i, d.GT(bfVar, bVar2, i, d.GQ(bfVar, bVar, i, d.HM(bfVar, chatItemMenuDialogDestination, i, d.HJ(bfVar, jVar, i, iBC))))));
        int iGB = d.GB(bfVar, gVar2, i24, d.G7(bfVar, bVar5, i24, d.G5(bfVar, gVar, i24, i24)));
        if ((306783379 & iH1) == 306783378) {
            z8 = (iGB & 147) != 146;
        }
        if (bfVar.C1(z8, iH1 & 1)) {
            ChatItemMenuDialogDestination.Dismissed dismissed = ChatItemMenuDialogDestination.Dismissed.INSTANCE;
            if (chatItemMenuDialogDestination.equals(dismissed)) {
                bfVar.CD(1534741694);
                bfVar.Z(false);
            } else if (chatItemMenuDialogDestination.equals(ChatItemMenuDialogDestination.Rename.INSTANCE)) {
                bfVar.CD(1534804500);
                e51.j.G(e51.j.Q(str, str2, bfVar, iH1 & 126), (g) g51.r.C(bfVar, g51.r.D(iGB, 4) | g51.r.D(iH1, 67108864), new gb(gVar, bVar3, (byte) 3)), bVar3, bVar, null, null, null, null, bfVar, ((iH1 >> 18) & 896) | ((iH1 >> 9) & 7168), 240);
                bfVar.Z(false);
            } else {
                byte b = 1;
                if (chatItemMenuDialogDestination.equals(ChatItemMenuDialogDestination.Delete.INSTANCE)) {
                    bfVar.CD(1535225604);
                    e51.b bVarM = e51.j.M(str, false, bfVar, iH1 & 14, 2);
                    Object objBV = bfVar.BV();
                    if (objBV == l.B) {
                        bfVar.CQ(str2);
                        objBV = str2;
                    }
                    e51.j.C(bVarM, z, (p69.b) g51.r.C(bfVar, g51.r.D(iH1, 75497472), new c1(bVar3, bVar2, (byte) 10)), bVar3, e51.j.N(p52.v.B1(new bp(str)), true, bVarM.M8(), bfVar, 48), (String) objBV, bfVar, ((iH1 >> 15) & 7168) | ((iH1 >> 3) & 112) | 196608, 0);
                    bfVar.Z(false);
                } else {
                    if (!chatItemMenuDialogDestination.equals(ChatItemMenuDialogDestination.ChangeProject.INSTANCE)) {
                        throw b5.W(-504681547, false, bfVar);
                    }
                    bfVar.CD(1535985538);
                    bn.B(jVar, dismissed, bfVar, ((iH1 >> 12) & 14) | 48);
                    ((i87.v) ((i73.b) g17.b.C(i73.b.class, bfVar))).B(p52.v.B1(new bp(str)), str3, (p69.b) g51.r.C(bfVar, g51.r.D(iH1, 67108864) | g51.r.D(iGB, 36), new d44.c(bVar3, gVar, bVar5, b)), (p69.b) g51.r.C(bfVar, g51.r.D(iGB, 4), new e46.k(gVar, b)), (g) g51.r.C(bfVar, g51.r.D(iGB, 256) | g51.r.D(iH1, 603979776), new e21.k(gVar2, bVar3, bVar4, (byte) 11)), bVar3, bn.G(bfVar), bfVar, ((iH1 >> 9) & 458752) | ((iH1 >> 6) & 112));
                    bfVar.Z(false);
                }
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cl(str, str2, z, str3, jVar, chatItemMenuDialogDestination, bVar, bVar2, bVar3, bVar4, gVar, bVar5, gVar2, i, i24);
        }
    }

    public static final void D(h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-971133406);
        if (bfVar.C1(i != 0, i & 1)) {
            cz czVar = (cz) bfVar.Q(d0.B);
            h9.j.J(czVar, (g) g51.r.C(bfVar, bfVar.L(czVar), new d98.bw(czVar, (byte) 2)), bfVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dr(i, (byte) 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:75:0x0196  */
    /* JADX WARN: Type inference failed for: r10v0, types: [e50.j] */
    public static final e50.b F(final m mVar, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final j jVar, final p69.b bVar4, final p69.b bVar5, final g gVar, final j jVar2, final p pVar, boolean z, h9.m mVar2, int i) {
        i73.c cVar;
        final b2 b2VarB;
        final c0 c0VarC2;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        bs bsVar = l.B;
        final g35.j jVarB = k.B(mVar2);
        if (g16.q.C == null) {
            bf bfVar = (bf) mVar2;
            bfVar.CD(-1026321439);
            bfVar.Z(false);
            cVar = null;
        } else {
            bf bfVar2 = (bf) mVar2;
            bfVar2.CD(-864390796);
            b2 b2Var = (b2) bfVar2.Q(g17.b.B);
            boolean zN = bfVar2.N(b2Var);
            Object objBV = bfVar2.BV();
            if (zN || objBV == bsVar) {
                objBV = new d43.k(b2Var, (byte) 7);
                bfVar2.CQ(objBV);
            }
            cVar = ((e50.c1) l01.b.Q(b8.B(e50.c1.class), l01.b.L(b8.B(e50.c1.class)), null, (g) objBV, bfVar2, 4)).CG;
            bfVar2.Z(false);
        }
        bz bzVar = null;
        if (cVar != null) {
            boolean z13 = mVar.K != null;
            i88.d dVar = (i88.d) cVar;
            bv bvVar = dVar.D;
            if (((Boolean) (z13 ? bvVar.G : dVar.J).getValue()).booleanValue()) {
                z10 = mVar.D(c84.bv.CH);
            }
            if (z10) {
                z11 = z13;
            }
            if (mVar.L != null) {
                z12 = ((Boolean) bvVar.K.getValue()).booleanValue();
            }
            bzVar = new bz(cVar, z10, z11, z12);
        }
        int i24 = i & 14;
        final bg bgVarK = K(mVar, mVar2);
        if (mVar.Z == null) {
            bf bfVar3 = (bf) mVar2;
            bfVar3.CD(-1137393176);
            bfVar3.Z(false);
            b2VarB = null;
        } else {
            bf bfVar4 = (bf) mVar2;
            bfVar4.CD(-590879099);
            b2VarB = g17.b.B(bfVar4);
            bfVar4.Z(false);
        }
        if (bzVar == null || !bzVar.D || bVar5 == null) {
            bf bfVar5 = (bf) mVar2;
            bfVar5.CD(-1137227512);
            bfVar5.Z(false);
            c0VarC2 = null;
        } else {
            bf bfVar6 = (bf) mVar2;
            bfVar6.CD(-590875430);
            c0VarC2 = nr.C2(bfVar6);
            bfVar6.Z(false);
        }
        bf bfVar7 = (bf) mVar2;
        final int i39 = ((k34.b) bfVar7.Q(k34.c.B)).CN;
        Object objQ = bfVar7.Q(bt.B);
        if (z) {
            objQ = null;
        }
        final e50.bs bsVar2 = (e50.bs) objQ;
        boolean z14 = true;
        if (((i24 ^ 6) <= 4 || !bfVar7.L(mVar)) && (i & 6) != 4) {
            z14 = false;
        }
        boolean zJ = bfVar7.J(i39) | bfVar7.L(bsVar2) | z14 | bfVar7.L(jVarB) | bfVar7.L(bzVar) | bfVar7.L(bgVarK) | bfVar7.L(b2VarB) | bfVar7.L(c0VarC2);
        boolean z15 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar7.L(bVar)) && (i & 48) != 32) {
            z15 = false;
        }
        boolean z16 = zJ | z15;
        boolean z17 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar7.L(bVar2)) && (i & 384) != 256) {
            z17 = false;
        }
        boolean z18 = z16 | z17;
        if (((i & 7168) ^ 3072) <= 2048 || !bfVar7.L(bVar3)) {
            z8 = (i & 3072) == 2048;
        }
        boolean z19 = z18 | z8;
        boolean z20 = true;
        if ((((57344 & i) ^ 24576) <= 16384 || !bfVar7.L(jVar)) && (i & 24576) != 16384) {
            z20 = false;
        }
        boolean z21 = z19 | z20;
        boolean z22 = true;
        if ((((458752 & i) ^ 196608) <= 131072 || !bfVar7.L(bVar4)) && (i & 196608) != 131072) {
            z22 = false;
        }
        boolean z23 = z21 | z22;
        boolean z24 = true;
        if ((((i & 3670016) ^ 1572864) <= 1048576 || !bfVar7.L(bVar5)) && (i & 1572864) != 1048576) {
            z24 = false;
        }
        boolean z25 = z23 | z24;
        boolean z26 = true;
        if ((((i & 29360128) ^ 12582912) <= 8388608 || !bfVar7.L(gVar)) && (i & 12582912) != 8388608) {
            z26 = false;
        }
        boolean z27 = z25 | z26;
        boolean z28 = true;
        if ((((i & 234881024) ^ 100663296) <= 67108864 || !bfVar7.L(jVar2)) && (i & 100663296) != 67108864) {
            z28 = false;
        }
        boolean z29 = z27 | z28;
        boolean z30 = true;
        if ((((i & 1879048192) ^ 805306368) <= 536870912 || !bfVar7.L(pVar)) && (i & 805306368) != 536870912) {
            z30 = false;
        }
        boolean z31 = z30 | z29;
        Object objBV2 = bfVar7.BV();
        if (z31 || objBV2 == bsVar) {
            final bz bzVar2 = bzVar;
            objBV2 = new e50.b(new p69.b() { // from class: e50.j
                /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
                @Override // p69.b
                public final Object invoke() {
                    g35.h hVar;
                    p69.g gVar2;
                    c0 c0Var;
                    p69.b bVar6;
                    g16.b2 b2Var2;
                    p69.j jVar3;
                    n1.k kVar;
                    final hl hlVar = new hl(jVar2, (byte) 8);
                    c84.m mVar3 = mVar;
                    final boolean z32 = mVar3.J;
                    String str = mVar3.K;
                    final boolean z33 = str != null;
                    String str2 = mVar3.W;
                    fq fqVar = str2 != null ? new fq(str2) : null;
                    if (!mVar3.C()) {
                        fqVar = null;
                    }
                    String str3 = fqVar != null ? fqVar.B : null;
                    db dbVar = mVar3.L;
                    String str4 = dbVar != null ? dbVar.C : null;
                    p53.d dVarP = p52.v.P();
                    bs bsVar3 = bsVar2;
                    if (bsVar3 != null && (kVar = (n1.k) bsVar3.B.invoke(new k26.c(mVar3.B), new e36.b0((byte) 29))) != null) {
                        dVarP.add(kVar);
                    }
                    g35.j jVar4 = jVarB;
                    if (str3 != null && (jVar3 = jVar) != null) {
                        dVarP.add(new n1.k(((g35.b) jVar4).C(R.string._0_resource_name_obfuscated_res_0x7f140cef), new gd(hlVar, jVar3, str3, mVar3)));
                    }
                    if (com.anthropic.claude.chat.menu.c.H(mVar3)) {
                        int i100 = R.string._0_resource_name_obfuscated_res_0x7f140cde;
                        if (z32) {
                            i100 = R.string._0_resource_name_obfuscated_res_0x7f140d1b;
                        }
                        String strC = ((g35.b) jVar4).C(i100);
                        final p69.b bVar7 = bVar2;
                        final byte b = 0;
                        dVarP.add(new n1.k(strC, new p69.b() { // from class: e50.n
                            @Override // p69.b
                            public final Object invoke() {
                                byte b44 = b;
                                p69.b bVar8 = bVar7;
                                boolean z34 = z32;
                                hl hlVar2 = hlVar;
                                switch (b44) {
                                    case 0:
                                        hlVar2.invoke(z34 ? gv.UNPIN : gv.PIN);
                                        bVar8.invoke();
                                        return Boolean.TRUE;
                                    default:
                                        hlVar2.invoke(z34 ? gv.CHANGE_PROJECT : gv.ADD_TO_PROJECT);
                                        bVar8.invoke();
                                        return p51.b2.B;
                                }
                            }
                        }));
                    }
                    c84.bb bbVar = mVar3.Z;
                    final byte b44 = 1;
                    if (bbVar == null) {
                        hVar = null;
                    } else {
                        int iOrdinal = bbVar.ordinal();
                        if (iOrdinal == 0) {
                            hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140bb8);
                        } else if (iOrdinal == 1) {
                            hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140bb9);
                        } else {
                            hVar = null;
                        }
                    }
                    p92.p pVar2 = pVar;
                    if (hVar != null && (b2Var2 = b2VarB) != null) {
                        dVarP.add(new n1.k(((g35.b) jVar4).C(hVar.B), new gd(b2Var2, bbVar, mVar3, pVar2, (byte) 24)));
                    }
                    List list = mVar3.X;
                    if (list == null) {
                        list = p52.b9.CF;
                    }
                    if (!list.contains(c84.bv.CG)) {
                        String strC2 = ((g35.b) jVar4).C(R.string._0_resource_name_obfuscated_res_0x7f140c5b);
                        final p69.b bVar8 = bVar;
                        dVarP.add(new n1.k(strC2, new p69.b() { // from class: e50.l
                            @Override // p69.b
                            public final Object invoke() {
                                byte b56 = b44;
                                p69.b bVar9 = bVar8;
                                hl hlVar2 = hlVar;
                                switch (b56) {
                                    case 0:
                                        hlVar2.invoke(gv.DELETE);
                                        bVar9.invoke();
                                        break;
                                    default:
                                        hlVar2.invoke(gv.RENAME);
                                        bVar9.invoke();
                                        break;
                                }
                                return Boolean.TRUE;
                            }
                        }));
                    }
                    i85.bg bgVar = bgVarK;
                    final p69.b bVar9 = bVar4;
                    final bz bzVar3 = bzVar2;
                    if (bgVar != null && bVar9 != null) {
                        dVarP.add(new n1.k(((g35.b) jVar4).C(R.string._0_resource_name_obfuscated_res_0x7f14177a), new e36.b9((Object) hlVar, (Object) bgVar, (Object) mVar3, (byte) 22)));
                    } else if (bzVar3 != null && bzVar3.C && bVar9 != null) {
                        int i101 = R.string._0_resource_name_obfuscated_res_0x7f140b00;
                        if (z33) {
                            i101 = R.string._0_resource_name_obfuscated_res_0x7f140b0f;
                        }
                        dVarP.add(new n1.k(((g35.b) jVar4).C(i101), new d45.c1(new b72.g((Object) bzVar3, z33, (byte) 24), new p69.b() { // from class: e50.n
                            @Override // p69.b
                            public final Object invoke() {
                                byte b410 = b44;
                                p69.b bVar10 = bVar9;
                                boolean z34 = z33;
                                hl hlVar2 = hlVar;
                                switch (b410) {
                                    case 0:
                                        hlVar2.invoke(z34 ? gv.UNPIN : gv.PIN);
                                        bVar10.invoke();
                                        return Boolean.TRUE;
                                    default:
                                        hlVar2.invoke(z34 ? gv.CHANGE_PROJECT : gv.ADD_TO_PROJECT);
                                        bVar10.invoke();
                                        return p51.b2.B;
                                }
                            }
                        }, (byte) 11)));
                    }
                    if (bzVar3 != null && (c0Var = c0VarC2) != null && (bVar6 = bVar5) != null) {
                        dVarP.add(new n1.k(((g35.b) jVar4).C(R.string._0_resource_name_obfuscated_res_0x7f140c59), new d45.c1(new p69.b() { // from class: e50.m
                            @Override // p69.b
                            public final Object invoke() {
                                byte b56 = b44;
                                bz bzVar4 = bzVar3;
                                switch (b56) {
                                    case 0:
                                        Boolean bool = (Boolean) ((i88.d) bzVar4.B).D.J.getValue();
                                        bool.booleanValue();
                                        return bool;
                                    default:
                                        return Boolean.valueOf(((i88.d) bzVar4.B).C(true));
                                }
                            }
                        }, new lq(hlVar, c0Var, mVar3, bVar6, pVar2, i39), (byte) 11)));
                    }
                    final byte b56 = 0;
                    if (mVar3.D(c84.bv.CJ)) {
                        String strC3 = ((g35.b) jVar4).C(R.string._0_resource_name_obfuscated_res_0x7f140b23);
                        final p69.b bVar10 = bVar3;
                        dVarP.add(new n1.k(strC3, new p69.b() { // from class: e50.l
                            @Override // p69.b
                            public final Object invoke() {
                                byte b510 = b56;
                                p69.b bVar11 = bVar10;
                                hl hlVar2 = hlVar;
                                switch (b510) {
                                    case 0:
                                        hlVar2.invoke(gv.DELETE);
                                        bVar11.invoke();
                                        break;
                                    default:
                                        hlVar2.invoke(gv.RENAME);
                                        bVar11.invoke();
                                        break;
                                }
                                return Boolean.TRUE;
                            }
                        }));
                    }
                    if (bzVar3 != null && bzVar3.F && str4 != null && str != null && (gVar2 = gVar) != null) {
                        dVarP.add(new n1.k(((g35.b) jVar4).D(R.string._0_resource_name_obfuscated_res_0x7f140bed, str4), new d45.c1(new p69.b() { // from class: e50.m
                            @Override // p69.b
                            public final Object invoke() {
                                byte b510 = b56;
                                bz bzVar4 = bzVar3;
                                switch (b510) {
                                    case 0:
                                        Boolean bool = (Boolean) ((i88.d) bzVar4.B).D.J.getValue();
                                        bool.booleanValue();
                                        return bool;
                                    default:
                                        return Boolean.valueOf(((i88.d) bzVar4.B).C(true));
                                }
                            }
                        }, new e36.b9((Object) hlVar, (Object) gVar2, str, (byte) 21), (byte) 11)));
                    }
                    return p52.v.J(dVarP);
                }
            });
            bfVar7.CQ(objBV2);
        }
        return (e50.b) objBV2;
    }

    public static final boolean G(m mVar) {
        List list = mVar.X;
        if (list == null) {
            list = b9.CF;
        }
        return (list.contains(c84.bv.CG) && !H(mVar) && !mVar.D(c84.bv.CH) && mVar.L == null && mVar.Z == null) ? false : true;
    }

    public static final boolean H(m mVar) {
        return mVar.D(c84.bv.CF) || mVar.J;
    }

    public static final void J(f7 f7Var, bb bbVar, String str, p pVar) {
        e50.k kVar = new e50.k(pVar, (byte) 0);
        f7Var.getClass();
        p90.b9.BF(f7Var.X, null, 0, new dm(f7Var, str, bbVar == bb.CG, kVar, bbVar), 3);
    }

    public static final bg K(m mVar, h9.m mVar2) {
        bg bgVar = (bg) ((bf) mVar2).Q(i73.k.B);
        if (bgVar != null && mVar.K == null && mVar.D(c84.bv.CH)) {
            String str = mVar.B;
            g21.k kVar = bgVar.CL;
            i72.b.C.getClass();
            if (g21.p.N(kVar, i72.b.L()) && ((h) bgVar.CM.getValue()).D() && !((f16.f0) bgVar.CG.G(f16.f0.class, null)).C()) {
                String strH = cm.H(str);
                if (strH == null) {
                    strH = null;
                }
                if (strH != null) {
                    return bgVar;
                }
            }
        }
        return null;
    }
}
