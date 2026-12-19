package com.anthropic.claude.settings;

import c70.pf;
import com.anthropic.claude.core.logging.UntrackedDestination;
import com.anthropic.claude.settings.SettingsAppScreen;
import d08.x;
import d37.db;
import d37.gb;
import d54.fz;
import d54.ss;
import d71.dm;
import d89.fk;
import d98.cw6;
import d98.p5;
import e00.fv;
import f16.c68;
import f52.bc_;
import f53.bg;
import f53.c8;
import f53.c9;
import g51.p;
import g51.r;
import g82.fq;
import g82.fs;
import h0.ct;
import h2.bs;
import h34.kg;
import h9.bf;
import h9.c6;
import h9.cs;
import h9.m;
import i02.hn;
import i33.bl;
import i36.bj;
import i93.bm;
import i93.c4;
import i94.bw;
import i94.c2;
import i94.ch;
import i98.dq;
import j03.n;
import j18.bf5;
import j18.hj;
import j20.b1;
import j20.b5;
import j20.b7;
import j20.bh;
import j20.c0;
import j20.c1;
import j20.c3;
import j20.c7;
import j24.d3;
import j25.f7;
import j42.b6;
import j49.gx;
import j6.w;
import j77.b0;
import j77.z;
import j82.fw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import k51.gc;
import k56.cr;
import k61.cn;
import k61.cp;
import k73.f2;
import k73.f4;
import k73.f6;
import k73.gd;
import l01.bd;
import l01.bt;
import l01.s;
import l01.t;
import l04.b4;
import l04.fl;
import m3.cf;
import m4.cm;
import m4.dt;
import p51.k;
import p51.q;
import p52.b2;
import p52.b3;
import p52.b9;
import p52.v;
import p69.l;
import p70.b8;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {
    public static final SettingsAppScreen.SettingsScreen B = new SettingsAppScreen.SettingsScreen();
    public static final fw C;

    static {
        h50.d dVar = new h50.d((byte) 13);
        k kVar = new k(new h50.d((byte) 14), new h50.d((byte) 15));
        Object obj = kVar.CF;
        Object obj2 = kVar.CG;
        q qVar = new q(obj, obj2, obj2);
        fw fwVar = new fw();
        fwVar.CF = dVar;
        fwVar.CG = kVar;
        fwVar.CH = qVar;
        C = fwVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:187:0x021e  */
    /* JADX WARN: Code duplicated, block: B:247:0x0343  */
    /* JADX WARN: Code duplicated, block: B:290:0x040a  */
    /* JADX WARN: Code duplicated, block: B:384:0x0646  */
    /* JADX WARN: Code duplicated, block: B:414:0x0708  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r22v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r44v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r77v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r77v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r77v2 */
    /* JADX WARN: Type inference failed for: r77v3 */
    /* JADX WARN: Type inference failed for: r77v4 */
    /* JADX WARN: Type inference failed for: r77v5 */
    /* JADX WARN: Type inference failed for: r77v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [h9.bf, h9.m] */
    public static final void B(final bs bsVar, h1.d dVar, final k41.c cVar, final p69.g gVar, final p69.g gVar2, final p69.b bVar, final p69.g gVar3, final p69.j jVar, final p69.b bVar2, final p69.g gVar4, c3 c3Var, c0 c0Var, final l lVar, final p69.k kVar, boolean z, p69.k kVar2, List list, boolean z8, l03.c cVar2, j20.c cVar3, p69.b bVar3, p69.b bVar4, m mVar, int i, int i24, int i39, int i100) {
        int i101;
        int i102;
        boolean z10;
        ?? r77;
        boolean z11;
        boolean z12;
        final f52.g gVarC;
        boolean z13;
        bh bhVar;
        Object next;
        boolean z14;
        Object objPrevious;
        int i103;
        p69.b bVar5 = bVar4;
        ?? r10 = (bf) mVar;
        r10.CG(524021343);
        int i104 = i;
        if ((i & 6) == 0) {
            i104 = (r10.L(bsVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            if ((i100 & 2) == 0) {
                i103 = r10.L(dVar) ? 32 : 16;
            }
            i104 |= i103;
        }
        if ((i & 384) == 0) {
            i104 |= (i & 512) == 0 ? r10.L(cVar) : r10.N(cVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i104 |= r10.N(gVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i104 |= r10.N(gVar2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i104 |= r10.N(bVar) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i104 |= r10.N(gVar3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i104 |= r10.N(jVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i104 |= r10.N(bVar2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i104 |= r10.N(gVar4) ? 536870912 : 268435456;
        }
        int i105 = i100 & 1024;
        if (i105 != 0) {
            i101 = i24 | 6;
        } else {
            i101 = i24;
            if ((i24 & 6) == 0) {
                i101 = i24 | ((i24 & 8) == 0 ? r10.L(c3Var) : r10.N(c3Var) ? 4 : 2);
            }
        }
        int i106 = i100 & 2048;
        if (i106 != 0) {
            i101 |= 48;
        } else if ((i24 & 48) == 0) {
            i101 |= (i24 & 64) == 0 ? r10.L(c0Var) : r10.N(c0Var) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i101 |= r10.N(lVar) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i101 |= r10.N(kVar) ? 2048 : 1024;
        }
        int i107 = i100 & 16384;
        if (i107 != 0) {
            i101 |= 24576;
        } else if ((i24 & 24576) == 0) {
            i101 |= r10.M(z) ? 16384 : 8192;
        }
        int i108 = i100 & 32768;
        if (i108 != 0) {
            i101 |= 196608;
        } else if ((i24 & 196608) == 0) {
            i101 |= r10.N(kVar2) ? 131072 : 65536;
        }
        int i109 = i100 & 65536;
        if (i109 != 0) {
            i101 |= 1572864;
        } else if ((i24 & 1572864) == 0) {
            i101 |= (i24 & 2097152) == 0 ? r10.L(list) : r10.N(list) ? 1048576 : 524288;
        }
        if ((i24 & 12582912) == 0) {
            int i110 = 4194304;
            if ((i100 & 131072) == 0 && r10.M(z8)) {
                i110 = 8388608;
            }
            i101 |= i110;
        }
        int i111 = i100 & 262144;
        if (i111 != 0) {
            i101 |= 100663296;
        } else if ((i24 & 100663296) == 0) {
            i101 |= r10.L(cVar2) ? 67108864 : 33554432;
        }
        int i112 = i100 & 524288;
        if (i112 != 0) {
            i101 |= 805306368;
        } else if ((i24 & 805306368) == 0) {
            i101 |= r10.L(cVar3) ? 536870912 : 268435456;
        }
        int i113 = i100 & 1048576;
        if (i113 != 0) {
            i102 = i39 | 6;
        } else {
            i102 = i39;
            if ((i39 & 6) == 0) {
                i102 = i39 | (r10.N(bVar3) ? 4 : 2);
            }
        }
        int i114 = i100 & 2097152;
        if (i114 != 0) {
            i102 |= 48;
        } else if ((i39 & 48) == 0) {
            i102 |= r10.N(bVar5) ? 32 : 16;
        }
        if ((i104 & 306783379) == 306783378 && (i101 & 306783379) == 306783378) {
            z10 = (i102 & 19) != 18;
        }
        if (r10.C1(z10, i104 & 1)) {
            r10.C6();
            int i115 = i & 1;
            ?? arrayList = b9.CF;
            Object obj = h9.l.B;
            if (i115 == 0 || r10.BC()) {
                if ((i100 & 2) != 0) {
                    dVar = k26.h.L(r10);
                }
                if (i105 != 0) {
                    c3Var = null;
                }
                if (i106 != 0) {
                    c0Var = null;
                }
                if (i107 != 0) {
                    z = false;
                }
                if (i108 != 0) {
                    kVar2 = null;
                }
                if (i109 != 0) {
                    list = arrayList;
                }
                if ((i100 & 131072) != 0) {
                    i101 &= -29360129;
                    z8 = false;
                }
                if (i111 != 0) {
                    cVar2 = null;
                }
                if (i112 != 0) {
                    cVar3 = null;
                }
                if (i113 != 0) {
                    Object objBV = r10.BV();
                    if (objBV == obj) {
                        objBV = new db((byte) 26);
                        r10.CQ(objBV);
                    }
                    bVar3 = (p69.b) objBV;
                }
                if (i114 != 0) {
                    Object objBV2 = r10.BV();
                    if (objBV2 == obj) {
                        objBV2 = new hj((byte) 16);
                        r10.CQ(objBV2);
                    }
                    bVar5 = (p69.b) objBV2;
                }
            } else {
                r10.C4();
                if ((i100 & 131072) != 0) {
                    i101 &= -29360129;
                }
            }
            r10.B0();
            final l05.c cVarJ = J(bsVar);
            bd bdVar = (bd) r10.Q(l01.bf.B);
            boolean zL = r10.L(bdVar);
            Object objBV3 = r10.BV();
            if (zL || objBV3 == obj) {
                objBV3 = h.K(bdVar, cVarJ);
                r10.CQ(objBV3);
            }
            final l06.b bVar6 = (l06.b) objBV3;
            final s sVar = (s) r10.Q(t.B);
            boolean zN = r10.N(bVar6) | r10.N(sVar);
            Object objBV4 = r10.BV();
            if (zN || objBV4 == obj) {
                objBV4 = new n((Object) bVar6, (Object) sVar, (byte) 12);
                r10.CQ(objBV4);
            }
            h9.j.R((p69.b) objBV4, r10);
            l05.b bVarB38 = (l05.b) bVar6.CG.getValue();
            p58.f fVar = null;
            Object[] objArr = new Object[0];
            Object objBV5 = r10.BV();
            if (objBV5 == obj) {
                objBV5 = new hj((byte) 17);
                r10.CQ(objBV5);
            }
            final c6 c6Var = (c6) j3.b.H(objArr, (p69.b) objBV5, r10, 48);
            k61.h hVarBJ = k26.h.BJ(r10);
            if (!z.B9(cVarJ) || z.B9(bVarB38.K1)) {
                r10.CD(-1081717600);
                r10.Z(false);
                z11 = false;
            } else {
                r10.CD(1073484501);
                z11 = !gc.F(r10);
                r10.Z(false);
            }
            if (z11) {
                z12 = hVarBJ.BD() ? false : true;
            }
            l05.c cVar4 = bVarB38.K1;
            l05.c cVar5 = bVarB38.K1;
            List list2 = bVarB38.JX;
            List list3 = bVarB38.JZ;
            boolean zJ = r10.J(cVar4.ordinal()) | r10.J(cVarJ.ordinal());
            Object objBV6 = r10.BV();
            if (zJ || objBV6 == obj) {
                objBV6 = h.B;
                if (z12) {
                    List list4 = (List) c6Var.getValue();
                    List list5 = ((l05.b) bVar6.CG.getValue()).JZ;
                    l39.b bVar7 = (l39.b) b2.C3(list5);
                    if (bVar7 != null) {
                        Object obj2 = bVar7.B;
                        SettingsAppScreen.ProfileScreen profileScreen = obj2 instanceof SettingsAppScreen.ProfileScreen ? (SettingsAppScreen.ProfileScreen) obj2 : null;
                        if (profileScreen == null || !profileScreen.B || list4.contains(bVar7.D)) {
                            bVar7 = null;
                        }
                        if (bVar7 != null) {
                            Object obj3 = bVar7.C;
                            int i116 = 0;
                            if (!list5.isEmpty()) {
                                Iterator it = list5.iterator();
                                while (it.hasNext()) {
                                    if (p70.q.H(((l39.b) it.next()).B, bVar7.B) && (i116 = i116 + 1) < 0) {
                                        v.B2();
                                        throw null;
                                    }
                                }
                            }
                            if (i116 <= 1) {
                                bd bdVar2 = (bd) obj3;
                                if (bdVar2.B.B().C(j20.m.CH) == null || bt.D(bdVar2)) {
                                    objBV6 = null;
                                } else if (bdVar2.B.B().C(j20.n.CH) != null) {
                                    l39.b bVar8 = (l39.b) b2.C4(list5, 1);
                                    if (!b2.BQ(list4, bVar8 != null ? bVar8.D : null)) {
                                        objBV6 = null;
                                    }
                                }
                            } else {
                                objBV6 = null;
                            }
                        } else {
                            objBV6 = null;
                        }
                    } else {
                        objBV6 = null;
                    }
                } else {
                    objBV6 = null;
                }
                r10.CQ(objBV6);
            }
            SettingsAppScreen settingsAppScreen = (SettingsAppScreen) objBV6;
            if (!z.B9(cVarJ) && z.B9(cVar5) && !list3.isEmpty()) {
                bVarB38 = l05.b.B38(bVarB38, null, null, cVarJ, 7);
            } else if (settingsAppScreen != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : list3) {
                    if (!p70.q.H(((l39.b) obj4).B, settingsAppScreen)) {
                        arrayList2.add(obj4);
                    }
                }
                bVarB38 = l05.b.B38(bVarB38, null, arrayList2, null, 13);
            }
            boolean zL2 = r10.L(bdVar);
            Object objBV7 = r10.BV();
            if (zL2 || objBV7 == obj) {
                objBV7 = v.S(new l39.b(B, "list beside", bdVar));
                r10.CQ(objBV7);
            }
            List list6 = (List) objBV7;
            if (list2.isEmpty() && !z.B9(cVarJ)) {
                bVarB38 = l05.b.B38(bVarB38, list6, null, null, 14);
            }
            Object objBV8 = r10.BV();
            if (objBV8 == obj) {
                objBV8 = h9.j.BH(null);
                r10.CQ(objBV8);
            }
            c6 c6Var2 = (c6) objBV8;
            boolean zN2 = r10.N(bVarB38) | r10.L(c6Var);
            Object objBV9 = r10.BV();
            if (zN2 || objBV9 == obj) {
                objBV9 = new b7((Object) bVarB38, (Object) c6Var2, (Object) c6Var, (byte) 0);
                r10.CQ(objBV9);
            }
            h9.j.R((p69.b) objBV9, r10);
            boolean zN3 = r10.N(bVar6) | r10.N(settingsAppScreen) | r10.J(cVarJ.ordinal());
            Object objBV10 = r10.BV();
            if (zN3 || objBV10 == obj) {
                objBV10 = new dq(bVar6, cVarJ, settingsAppScreen, (byte) 9);
                r10.CQ(objBV10);
            }
            h9.j.N(bVar6, cVarJ, cVar5, (p69.j) objBV10, r10);
            fk fkVar = cVar2 != null ? cVar2.F : null;
            boolean zN4 = r10.N(bVar6) | r10.L(fkVar);
            Object objBV11 = r10.BV();
            if (zN4 || objBV11 == obj) {
                objBV11 = new h35.n(bVar6, fkVar, fVar, (byte) 11);
                r10.CQ(objBV11);
            }
            h9.j.P(bVar6, fkVar, (p69.j) objBV11, r10);
            if (cVar3 == null) {
                r10.CD(1073557735);
                bj.G(bVar6, r10, 0);
            } else {
                r10.CD(-1079410141);
            }
            r10.Z(false);
            ArrayList arrayList3 = new ArrayList(b3.B5(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList3.add((SettingsAppScreen) ((l39.b) it2.next()).B);
            }
            if (list2.isEmpty()) {
                r10.CD(1073563183);
                SettingsAppScreen.ProfileScreen profileScreen2 = h.B;
                g32.j jVar2 = null;
                if (b2.CF(arrayList3) instanceof UntrackedDestination) {
                    ListIterator listIterator = arrayList3.listIterator(arrayList3.size());
                    do {
                        objPrevious = null;
                        if (!listIterator.hasPrevious()) {
                            break;
                        } else {
                            objPrevious = listIterator.previous();
                        }
                    } while (((SettingsAppScreen) objPrevious) instanceof UntrackedDestination);
                    jVar2 = (SettingsAppScreen) objPrevious;
                    if (jVar2 == null) {
                        jVar2 = SettingsAppScreen.CapabilitiesScreen.INSTANCE;
                    }
                }
                if (jVar2 == null) {
                    r10.CD(-1079279694);
                    r10.Z(false);
                } else {
                    r10.CD(-1079279693);
                    bj.D(jVar2, null, r10, 0, 2);
                    r10.Z(false);
                }
            } else {
                r10.CD(-1079233565);
            }
            r10.Z(false);
            int i117 = i101 >> 27;
            g16.b2 b2Var = (g16.b2) r10.Q(g17.b.B);
            boolean zN5 = r10.N(b2Var);
            j20.c cVar6 = cVar3;
            boolean z15 = true;
            if ((((i117 & 14) ^ 6) <= 4 || !r10.N(cVar6)) && (i117 & 6) != 4) {
                z15 = false;
            }
            final c7 c7Var = (c7) l01.b.Q(b8.B(c7.class), l01.b.L(b8.B(c7.class)), null, (p69.g) r.C(r10, z15 | zN5, new j10.d((Object) b2Var, (Object) cVar6, (byte) 16)), r10, 4);
            if (cVar3 == null) {
                r10.CD(1073580372);
                gVarC = bc_.C((com.anthropic.claude.connector.auth.c) g17.b.C(com.anthropic.claude.connector.auth.c.class, r10), ((k12.v) g17.b.C(k12.v.class, r10)).S, r10);
                r10.Z(false);
            } else {
                r10.CD(-1078659074);
                r10.Z(false);
                gVarC = null;
            }
            if (!list2.isEmpty()) {
                list6 = list2;
            }
            l39.b bVar9 = (l39.b) b2.CC(list6);
            g73.b bVar10 = (g73.b) g17.b.C(g73.b.class, r10);
            boolean zL3 = r10.L((bd) bVar9.C);
            Object objBV12 = r10.BV();
            Object obj5 = objBV12;
            if (zL3 || objBV12 == obj) {
                Object obj6 = bVar9.B;
                SettingsAppScreen.SettingsScreen settingsScreen = obj6 instanceof SettingsAppScreen.SettingsScreen ? (SettingsAppScreen.SettingsScreen) obj6 : null;
                if (settingsScreen != null) {
                    z13 = settingsScreen.B;
                }
                l39.f fVar2 = ((bd) bVar9.C).B;
                l55.b bVarB = fVar2.B();
                l55.c cVarC = bVarB.C("SettingsListLayers");
                if (cVarC == null) {
                    j20.v vVar = (j20.v) l01.b.H(fVar2.D(), "SettingsListLayers", p.B(j20.v.class));
                    if (vVar != null) {
                        String strD = vVar.F;
                        if (strD == null) {
                            strD = bVar10.B().D();
                        }
                        boolean z16 = vVar.B;
                        boolean z17 = vVar.C;
                        String str = vVar.D;
                        i68.g gVar5 = null;
                        if (str != null) {
                            Iterator it3 = i68.g.CL.iterator();
                            do {
                                next = null;
                                if (!it3.hasNext()) {
                                    break;
                                } else {
                                    next = it3.next();
                                }
                            } while (!p70.q.H(((i68.g) next).name(), str));
                            gVar5 = (i68.g) next;
                        }
                        bhVar = new bh(strD, z16, z17, gVar5);
                    } else {
                        bhVar = new bh(bVar10.B().D(), false, false, z13 ? i68.g.DeepLink : null);
                    }
                    cVarC = new j20.bj(bhVar);
                    bVarB.D("SettingsListLayers", cVarC);
                }
                bh bhVar2 = ((j20.bj) cVarC).CF;
                if (!fVar2.D().F("SettingsListLayers")) {
                    fVar2.D().D("SettingsListLayers", p.B(j20.v.class), new b1(bhVar2, (byte) 1));
                }
                r10.CQ(bhVar2);
                obj5 = bhVar2;
            }
            final bh bhVar3 = (bh) obj5;
            final c6 c6VarBS = h9.j.BS(bVar5, r10);
            final l54.g gVarF = bdVar.B.F();
            final p69.g gVar6 = (p69.g) r10.Q(g06.z.B);
            if (!z.B9(bVarB38.K1)) {
                z14 = z.B9(cVarJ) ? false : true;
            }
            final boolean zC = h.C(bVar6);
            final p69.b bVar11 = (p69.b) r10.Q(b6.B);
            Object objBV13 = r10.BV();
            if (objBV13 == obj) {
                objBV13 = ss.R(r10);
            }
            final cp cpVar = (cp) objBV13;
            if (z14) {
                List list7 = bVarB38.JZ;
                arrayList = new ArrayList(b3.B5(list7, 10));
                Iterator it4 = list7.iterator();
                while (it4.hasNext()) {
                    arrayList.add((bd) ((l39.b) it4.next()).C);
                }
            }
            k61.h hVarBJ2 = k26.h.BJ(r10);
            l4.c cVar7 = (l4.c) r10.Q(cm.M);
            dt dtVar = (dt) r10.Q(cm.X);
            p69.b bVar12 = (p69.b) r10.Q(k58.v.C);
            p69.b bVarC1 = k51.l.C1(r10);
            Object objBV14 = r10.BV();
            if (objBV14 == obj) {
                objBV14 = ct.B0(r10);
            }
            cf cfVar = (cf) objBV14;
            Object objBV15 = r10.BV();
            if (objBV15 == obj) {
                objBV15 = ct.B0(r10);
            }
            cf cfVar2 = (cf) objBV15;
            bd bdVar3 = (bd) b2.CF(arrayList);
            h9.j.L(r10, bdVar3, (p69.j) r.C(r10, r10.N(cfVar) | r10.N(bdVar3) | r10.N(cfVar2) | r10.N(arrayList) | r10.L(hVarBJ2) | r10.N(cpVar) | r10.N(cVar7) | r10.L(bVarC1) | r10.L(dtVar), new gb((Object) cfVar, (Object) cfVar2, (Object) hVarBJ2, (Object) bdVar3, (Object) arrayList, (Object) cpVar, (Object) cVar7, (Object) bVarC1, (Object) dtVar, (byte) 10)));
            final p69.j jVar3 = (p69.j) r.C(r10, r10.L(hVarBJ2) | r10.L(bVar12), new i55.f((Object) cfVar, (Object) hVarBJ2, (Object) bVar12, (Object) h9.j.BS(bdVar3, r10), (byte) 20));
            final l03.c cVar8 = cVar2;
            final h1.d dVar2 = dVar;
            final l05.b bVar13 = bVarB38;
            final boolean z18 = z14;
            final p69.b bVar14 = bVar3;
            final boolean z19 = z8;
            final ?? r44 = list;
            final j20.c cVar9 = cVar3;
            final c3 c3Var2 = c3Var;
            final c0 c0Var2 = c0Var;
            final boolean z20 = z;
            final p69.k kVar3 = kVar2;
            G(z14, i9.k.G(144791400, new p69.j() { // from class: j20.b8
                /* JADX WARN: Code duplicated, block: B:12:0x00ac  */
                /* JADX WARN: Code duplicated, block: B:16:0x00b7  */
                /* JADX WARN: Code duplicated, block: B:28:0x00f2  */
                @Override // p69.j
                public final Object invoke(Object obj7, Object obj8) {
                    h1.d dVar3;
                    boolean z21;
                    Object objPrevious2;
                    boolean z22;
                    j6.s sVar2 = j6.s.CF;
                    l03.c cVar10 = cVar8;
                    h1.d dVar4 = dVar2;
                    final l05.b bVar15 = bVar13;
                    final boolean z23 = z18;
                    boolean z24 = zC;
                    cp cpVar2 = cpVar;
                    final l06.b bVar16 = bVar6;
                    final p69.b bVar17 = bVar14;
                    l54.g gVar7 = gVarF;
                    final l01.s sVar3 = sVar;
                    p69.g gVar8 = gVar6;
                    final h9.c6 c6Var3 = c6VarBS;
                    final h9.c6 c6Var4 = c6Var;
                    h2.bs bsVar2 = bsVar;
                    boolean z25 = z19;
                    final bh bhVar4 = bhVar3;
                    final c7 c7Var2 = c7Var;
                    final p69.j jVar4 = jVar3;
                    final k41.c cVar11 = cVar;
                    final p69.g gVar9 = gVar;
                    p69.b bVar18 = bVar;
                    final List list8 = r44;
                    final c cVar12 = cVar9;
                    final p69.b bVar19 = bVar11;
                    final l05.c cVar13 = cVarJ;
                    final f52.g gVar10 = gVarC;
                    final p69.g gVar11 = gVar2;
                    final p69.g gVar12 = gVar3;
                    final p69.j jVar5 = jVar;
                    final p69.b bVar20 = bVar2;
                    final p69.g gVar13 = gVar4;
                    final c3 c3Var3 = c3Var2;
                    final c0 c0Var3 = c0Var2;
                    final p69.l lVar2 = lVar;
                    final p69.k kVar4 = kVar;
                    final boolean z26 = z20;
                    final p69.k kVar5 = kVar3;
                    h9.m mVar2 = (h9.m) obj7;
                    int iIntValue = ((Integer) obj8).intValue();
                    h9.bs bsVar3 = h9.l.B;
                    h9.bf bfVar = (h9.bf) mVar2;
                    if (bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                        j6.w wVarD = h11.bl.D(sVar2, bfVar);
                        if (cVar10 != null) {
                            h1.d dVar5 = cVar10.B;
                            dVar3 = dVar5;
                            if (dVar5 == null) {
                                dVar3 = dVar4;
                            }
                        } else {
                            dVar3 = dVar4;
                        }
                        if (cVar10 != null) {
                            z21 = cVar10.C;
                        }
                        List list9 = bVar15.JZ;
                        ListIterator listIterator2 = list9.listIterator(list9.size());
                        do {
                            objPrevious2 = null;
                            if (!listIterator2.hasPrevious()) {
                                break;
                            }
                            objPrevious2 = listIterator2.previous();
                        } while (!((List) c6Var4.getValue()).contains(((l39.b) objPrevious2).D));
                        l39.b bVar21 = (l39.b) objPrevious2;
                        String str2 = bVar21 != null ? bVar21.D : null;
                        if (cVar10 != null) {
                            z22 = cVar10.D;
                        }
                        fk fkVar2 = cVar10 != null ? cVar10.F : null;
                        SettingsAppScreen.SettingsScreen settingsScreen2 = com.anthropic.claude.settings.d.B;
                        boolean z27 = false;
                        if (!z23 && !z24) {
                            z27 = true;
                        }
                        boolean zBooleanValue = ((Boolean) bfVar.Q(l01.b0.B)).booleanValue();
                        j6.w wVarB = cn.B(sVar2, cpVar2);
                        List listN = com.anthropic.claude.settings.h.N(bVar16, (List) c6Var4.getValue(), bVar17);
                        fw fwVar = com.anthropic.claude.settings.d.C;
                        boolean zL4 = bfVar.L(gVar7) | bfVar.L(bVar16) | bfVar.L(sVar3) | bfVar.L(gVar8);
                        Object objBV16 = bfVar.BV();
                        if (zL4 || objBV16 == bsVar3) {
                            objBV16 = new l43.x(gVar7, new kg((Object) bVar16, (Object) c6Var3, (Object) bVar17, (Object) c6Var4, (Object) sVar3, (byte) 11), new f45.m(gVar8, (byte) 18));
                            bfVar.CQ(objBV16);
                        }
                        l43.x xVar = (l43.x) objBV16;
                        if (z24) {
                            xVar = null;
                        }
                        boolean zL5 = bfVar.L(bVar17) | bfVar.N(bVar16) | bfVar.L(c6Var3) | bfVar.N(sVar3) | bfVar.L(c6Var4);
                        Object objBV17 = bfVar.BV();
                        if (zL5 || objBV17 == bsVar3) {
                            objBV17 = new bb(bVar16, c6Var3, bVar17, c6Var4, sVar3);
                            bfVar.CQ(objBV17);
                        }
                        p69.b bVar22 = (p69.b) ((p70.m) objBV17);
                        i9.d dVarG = i9.k.G(-464443008, new c68(bVar16, sVar3, z23, c6Var4, jVar4, cVar11, gVar9, bVar18, c7Var2, bhVar4, bVar15, list8, cVar12), bfVar);
                        i9.d dVarG2 = i9.k.G(-1454994145, new p69.l() { // from class: j20.x
                            @Override // p69.l
                            public final Object invoke(Object obj9, Object obj10, Object obj11, Object obj12) {
                                boolean zBooleanValue2;
                                fq fqVar;
                                final SettingsAppScreen settingsAppScreen2 = (SettingsAppScreen) obj10;
                                h9.m mVar3 = (h9.m) obj11;
                                int iIntValue2 = ((Integer) obj12).intValue();
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= (iIntValue2 & 64) == 0 ? ((h9.bf) mVar3).L(settingsAppScreen2) : ((h9.bf) mVar3).N(settingsAppScreen2) ? 32 : 16;
                                }
                                h9.bf bfVar2 = (h9.bf) mVar3;
                                if (bfVar2.C1((iIntValue2 & 145) != 144, iIntValue2 & 1)) {
                                    final l01.bd bdVar4 = (l01.bd) bfVar2.Q(l01.bf.B);
                                    List list10 = bVar15.JZ;
                                    Iterator it5 = list10.iterator();
                                    int i118 = 0;
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            i118 = -1;
                                            break;
                                        }
                                        if (((l39.b) it5.next()).C == bdVar4) {
                                            break;
                                        }
                                        i118++;
                                    }
                                    Object objBV18 = bfVar2.BV();
                                    h9.bs bsVar4 = h9.l.B;
                                    if (objBV18 == bsVar4) {
                                        objBV18 = d37.b5.G(i118 == 0, bfVar2);
                                    }
                                    h9.c6 c6Var5 = (h9.c6) objBV18;
                                    final h9.c6 c6Var6 = c6Var4;
                                    if (i118 != -1) {
                                        zBooleanValue2 = true;
                                        if (i118 != 0) {
                                            zBooleanValue2 = ((List) c6Var6.getValue()).contains(((l39.b) list10.get(i118)).D);
                                        }
                                    } else {
                                        zBooleanValue2 = ((Boolean) c6Var5.getValue()).booleanValue();
                                    }
                                    boolean zM = bfVar2.M(zBooleanValue2);
                                    Object objBV19 = bfVar2.BV();
                                    if (zM || objBV19 == bsVar4) {
                                        objBV19 = new cw6(zBooleanValue2, c6Var5, (byte) 18);
                                        bfVar2.CQ(objBV19);
                                    }
                                    h9.j.R((p69.b) objBV19, bfVar2);
                                    if (i118 == p52.v.R(list10)) {
                                        bfVar2.CD(1909997765);
                                        boolean zN6 = bfVar2.N(bdVar4);
                                        Object objBV20 = bfVar2.BV();
                                        if (zN6 || objBV20 == bsVar4) {
                                            objBV20 = new z(bdVar4, (byte) 0);
                                            bfVar2.CQ(objBV20);
                                        }
                                        h9.j.R((p69.b) objBV20, bfVar2);
                                    } else {
                                        bfVar2.CD(-919574909);
                                    }
                                    bfVar2.Z(false);
                                    h9.b7 b7Var = j58.f.B;
                                    boolean z28 = z23;
                                    boolean z29 = true;
                                    if (z28 && zBooleanValue2) {
                                        z29 = false;
                                    }
                                    cs csVarB = b7Var.B(Boolean.valueOf(z29));
                                    h9.b7 b7Var2 = fs.B;
                                    if (z28) {
                                        bfVar2.CD(-919284130);
                                        bfVar2.Z(false);
                                        fqVar = null;
                                    } else {
                                        bfVar2.CD(1910009286);
                                        fqVar = (fq) bfVar2.Q(b7Var2);
                                        bfVar2.Z(false);
                                    }
                                    cs[] csVarArr = {csVarB, b7Var2.B(fqVar)};
                                    final l06.b bVar23 = bVar16;
                                    final l01.s sVar4 = sVar3;
                                    final p69.j jVar6 = jVar4;
                                    final p69.b bVar24 = bVar17;
                                    final h9.c6 c6Var7 = c6Var3;
                                    final p69.b bVar25 = bVar19;
                                    final k41.c cVar14 = cVar11;
                                    final l05.c cVar15 = cVar13;
                                    final p69.g gVar14 = gVar9;
                                    final f52.g gVar15 = gVar10;
                                    final p69.g gVar16 = gVar11;
                                    final p69.g gVar17 = gVar12;
                                    final p69.j jVar7 = jVar5;
                                    final p69.b bVar26 = bVar20;
                                    final p69.g gVar18 = gVar13;
                                    final c3 c3Var4 = c3Var3;
                                    final c0 c0Var4 = c0Var3;
                                    final p69.l lVar3 = lVar2;
                                    final p69.k kVar6 = kVar4;
                                    final boolean z30 = z26;
                                    final p69.k kVar7 = kVar5;
                                    final c7 c7Var3 = c7Var2;
                                    final c cVar16 = cVar12;
                                    final bh bhVar5 = bhVar4;
                                    final List list11 = list8;
                                    h9.j.D(csVarArr, i9.k.G(-1888501281, new p69.j() { // from class: j20.b0
                                        @Override // p69.j
                                        public final Object invoke(Object obj13, Object obj14) {
                                            h9.m mVar4 = (h9.m) obj13;
                                            int iIntValue3 = ((Integer) obj14).intValue();
                                            h9.bf bfVar3 = (h9.bf) mVar4;
                                            if (bfVar3.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                                                l06.b bVar27 = bVar23;
                                                boolean zN7 = bfVar3.N(bVar27);
                                                l01.s sVar5 = sVar4;
                                                boolean zN8 = zN7 | bfVar3.N(sVar5);
                                                p69.j jVar8 = jVar6;
                                                boolean zL6 = zN8 | bfVar3.L(jVar8);
                                                Object objBV21 = bfVar3.BV();
                                                h9.bs bsVar5 = h9.l.B;
                                                if (zL6 || objBV21 == bsVar5) {
                                                    objBV21 = new i79.b4(jVar8, bVar27, sVar5, (byte) 26);
                                                    bfVar3.CQ(objBV21);
                                                }
                                                p69.g gVar19 = (p69.g) objBV21;
                                                boolean zN9 = bfVar3.N(bVar27);
                                                l01.bd bdVar5 = bdVar4;
                                                boolean zN10 = zN9 | bfVar3.N(bdVar5);
                                                h9.c6 c6Var8 = c6Var7;
                                                boolean zL7 = zN10 | bfVar3.L(c6Var8) | bfVar3.N(sVar5);
                                                h9.c6 c6Var9 = c6Var6;
                                                boolean zL8 = zL7 | bfVar3.L(c6Var9);
                                                p69.b bVar28 = bVar24;
                                                boolean zL9 = zL8 | bfVar3.L(bVar28);
                                                p69.b bVar29 = bVar25;
                                                boolean zL10 = zL9 | bfVar3.L(bVar29);
                                                k41.c cVar17 = cVar14;
                                                boolean zN11 = zL10 | bfVar3.N(cVar17);
                                                l05.c cVar18 = cVar15;
                                                boolean zJ2 = zN11 | bfVar3.J(cVar18.ordinal());
                                                Object objBV22 = bfVar3.BV();
                                                if (zJ2 || objBV22 == bsVar5) {
                                                    objBV22 = new d44.h(bVar27, bVar29, cVar17, bdVar5, c6Var8, bVar28, c6Var9, sVar5, cVar18);
                                                    bfVar3.CQ(objBV22);
                                                }
                                                p69.b bVar30 = (p69.b) objBV22;
                                                c cVar19 = cVar16;
                                                p69.b bVar31 = cVar19 != null ? cVar19.G : null;
                                                if (bVar31 == null) {
                                                    bfVar3.CD(-562726500);
                                                    bh bhVar6 = bhVar5;
                                                    boolean zL11 = bfVar3.L(bhVar6);
                                                    Object objBV23 = bfVar3.BV();
                                                    if (zL11 || objBV23 == bsVar5) {
                                                        objBV23 = new b1(bhVar6, (byte) 0);
                                                        bfVar3.CQ(objBV23);
                                                    }
                                                    bVar31 = (p69.b) objBV23;
                                                } else {
                                                    bfVar3.CD(1921509469);
                                                }
                                                bfVar3.Z(false);
                                                boolean z31 = false;
                                                if (cVar19 != null && !((Boolean) cVar19.C.get()).booleanValue()) {
                                                    z31 = true;
                                                }
                                                com.anthropic.claude.settings.d.F(settingsAppScreen2, gVar19, bVar30, gVar14, gVar15, gVar16, gVar17, jVar7, bVar26, gVar18, c3Var4, c0Var4, lVar3, kVar6, z30, kVar7, c7Var3, bVar31, !z31, list11, bfVar3, 32768, 72);
                                            } else {
                                                bfVar3.C4();
                                            }
                                            return p51.b2.B;
                                        }
                                    }, bfVar2), bfVar2, 48);
                                } else {
                                    bfVar2.C4();
                                }
                                return p51.b2.B;
                            }
                        }, bfVar);
                        i9.d dVar6 = i94.cs.C;
                        if (dVar6 == null) {
                            dVar6 = new i9.d(1849422014, new h50.d((byte) 12), false);
                            i94.cs.C = dVar6;
                        }
                        l02.bf.B(bVar15, bVar22, dVarG, dVarG2, dVar6, fwVar, settingsScreen2, null, bsVar2, wVarD, xVar, dVar3, str2, z22, z27, z21, z25, zBooleanValue, fkVar2, true, wVarB, listN, bfVar, 2125184, 8, 48);
                        i93.h.W(bhVar4, c7Var2, bfVar, 0);
                    } else {
                        bfVar.C4();
                    }
                    return p51.b2.B;
                }
            }, r10), r10, 48);
            r77 = list;
        } else {
            r10.C4();
            r77 = list;
        }
        h9.ct ctVarB5 = r10.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fv(bsVar, dVar, cVar, gVar, gVar2, bVar, gVar3, jVar, bVar2, gVar4, c3Var, c0Var, lVar, kVar, z, kVar2, (List) r77, z8, cVar2, cVar3, bVar3, bVar5, i, i24, i39, i100);
        }
    }

    public static final void C(l06.b bVar, c6 c6Var, p69.b bVar2, c6 c6Var2, s sVar) {
        l05.b bVar3 = (l05.b) bVar.CG.getValue();
        byte b = 1;
        if (bVar3.JX.isEmpty() && bVar3.JZ.size() == 1) {
            ((p69.b) c6Var.getValue()).invoke();
            return;
        }
        q qVarD = D(bVar);
        int size = h.N(bVar, (List) c6Var2.getValue(), bVar2).size() + 1;
        for (int i = 0; i < size; i++) {
            bVar.H(new b4(b), new fl((byte) 2));
        }
        if (D(bVar).equals(qVarD) || sVar == null) {
            return;
        }
        sVar.B();
    }

    public static final q D(l06.b bVar) {
        l05.b bVar2 = (l05.b) bVar.CG.getValue();
        List list = bVar2.JX;
        ArrayList arrayList = new ArrayList(b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((l39.b) it.next()).D);
        }
        List list2 = bVar2.JZ;
        ArrayList arrayList2 = new ArrayList(b3.B5(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((l39.b) it2.next()).D);
        }
        List list3 = bVar2.K0;
        ArrayList arrayList3 = new ArrayList(b3.B5(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((l39.b) it3.next()).D);
        }
        return new q(arrayList, arrayList2, arrayList3);
    }

    /* JADX WARN: Code duplicated, block: B:146:0x01ad  */
    public static final void F(final SettingsAppScreen settingsAppScreen, final p69.g gVar, final p69.b bVar, final p69.g gVar2, final f52.g gVar3, final p69.g gVar4, final p69.g gVar5, final p69.j jVar, final p69.b bVar2, final p69.g gVar6, final c3 c3Var, final c0 c0Var, final l lVar, final p69.k kVar, final boolean z, final p69.k kVar2, final c7 c7Var, final p69.b bVar3, final boolean z8, final List list, m mVar, final int i, final int i24) {
        boolean z10;
        p69.b bVar4;
        j46.bf bfVarBG;
        bf bfVar = (bf) mVar;
        bfVar.CG(1869615253);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = i | ((i & 8) == 0 ? bfVar.L(settingsAppScreen) : bfVar.N(settingsAppScreen) ? 4 : 2);
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(gVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= (32768 & i) == 0 ? bfVar.L(gVar3) : bfVar.N(gVar3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i39 |= bfVar.N(gVar4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i39 |= bfVar.N(gVar5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i39 |= bfVar.N(jVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i39 |= bfVar.N(bVar2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i39 |= bfVar.N(gVar6) ? 536870912 : 268435456;
        }
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | ((i24 & 8) == 0 ? bfVar.L(c3Var) : bfVar.N(c3Var) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i100 |= (i24 & 64) == 0 ? bfVar.L(c0Var) : bfVar.N(c0Var) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= bfVar.N(lVar) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= bfVar.N(kVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i100 |= bfVar.M(z) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i100 |= bfVar.N(kVar2) ? 131072 : 65536;
        }
        if ((i24 & 1572864) == 0) {
            i100 |= bfVar.L(c7Var) ? 1048576 : 524288;
        }
        if ((i24 & 12582912) == 0) {
            i100 |= bfVar.N(bVar3) ? 8388608 : 4194304;
        }
        if ((i24 & 100663296) == 0) {
            i100 |= bfVar.M(z8) ? 67108864 : 33554432;
        }
        if ((i24 & 805306368) == 0) {
            i100 |= (1073741824 & i24) == 0 ? bfVar.L(list) : bfVar.N(list) ? 536870912 : 268435456;
        }
        if ((i39 & 306783379) == 306783378) {
            z10 = (i100 & 306783379) != 306783378;
        }
        if (bfVar.C1(z10, i39 & 1)) {
            p51.b2 b2Var = p51.b2.B;
            Object obj = h9.l.B;
            if (!z8 && ((settingsAppScreen instanceof SettingsAppScreen.ProfileScreen) || (settingsAppScreen instanceof SettingsAppScreen.PrivacyScreen) || (settingsAppScreen instanceof SettingsAppScreen.YourClaudeScreen))) {
                bfVar.CD(573420261);
                boolean z11 = (i39 & 896) == 256;
                Object objBV = bfVar.BV();
                Object obj2 = objBV;
                if (z11 || objBV == obj) {
                    Object b9Var = new h43.b9(bVar, (byte) 14);
                    bfVar.CQ(b9Var);
                    obj2 = b9Var;
                }
                h9.j.L(bfVar, b2Var, (p69.j) obj2);
                bfVar.B4();
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.J(new p69.j() { // from class: j20.b2
                        @Override // p69.j
                        public final Object invoke(Object obj3, Object obj4) {
                            byte b44 = b;
                            p51.b2 b2Var2 = p51.b2.B;
                            int i101 = i24;
                            int i102 = i;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    int iC2 = h9.j.C2(i102 | 1);
                                    int iC3 = h9.j.C2(i101);
                                    com.anthropic.claude.settings.d.F(settingsAppScreen, gVar, bVar, gVar2, gVar3, gVar4, gVar5, jVar, bVar2, gVar6, c3Var, c0Var, lVar, kVar, z, kVar2, c7Var, bVar3, z8, list, (h9.m) obj3, iC2, iC3);
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    int iC4 = h9.j.C2(i102 | 1);
                                    int iC5 = h9.j.C2(i101);
                                    com.anthropic.claude.settings.d.F(settingsAppScreen, gVar, bVar, gVar2, gVar3, gVar4, gVar5, jVar, bVar2, gVar6, c3Var, c0Var, lVar, kVar, z, kVar2, c7Var, bVar3, z8, list, (h9.m) obj3, iC4, iC5);
                                    break;
                            }
                            return b2Var2;
                        }
                    });
                    return;
                }
                return;
            }
            bfVar.CD(573458701);
            bfVar.B4();
            f7 f7VarB3 = null;
            boolean z12 = false;
            boolean z13 = false;
            final byte b44 = 0;
            p69.b bVar5 = null;
            p69.b bVar6 = null;
            i9.d dVarG = null;
            j46.b4 b4VarB1 = null;
            switch (bf5.H(settingsAppScreen)) {
                case 0:
                    bfVar.CD(1403977113);
                    bfVar.B4();
                    break;
                case 1:
                    bfVar.CD(573695076);
                    final bd bdVar = (bd) bfVar.Q(l01.bf.B);
                    if (j24.bh.P(bfVar)) {
                        bfVar.CD(573989793);
                        boolean z14 = (i39 & 112) == 32;
                        Object objBV2 = bfVar.BV();
                        Object obj3 = objBV2;
                        if (z14 || objBV2 == obj) {
                            Object b5Var = new b5(gVar, (byte) 0);
                            bfVar.CQ(b5Var);
                            obj3 = b5Var;
                        }
                        bVar6 = (p69.b) obj3;
                    } else {
                        bfVar.CD(574039144);
                    }
                    bfVar.B4();
                    boolean zL = bfVar.L(bdVar);
                    Object objBV3 = bfVar.BV();
                    Object obj4 = objBV3;
                    if (zL || objBV3 == obj) {
                        final boolean z15 = z12 ? 1 : 0;
                        final byte b56 = 1;
                        Object objN = k1.d.N(cr.CC(j6.s.CF, null, null, null, new p69.g() { // from class: j20.b6
                            @Override // p69.g
                            public final Object invoke(Object obj5) {
                                byte b78 = z15;
                                p51.b2 b2Var2 = p51.b2.B;
                                l01.bd bdVar2 = bdVar;
                                switch (b78) {
                                    case 0:
                                        int i101 = ((l8.l) obj5).H;
                                        if (i101 == 1 || i101 == 6 || i101 == 10) {
                                            com.anthropic.claude.settings.h.F(bdVar2);
                                        }
                                        break;
                                    default:
                                        if (((k1.b6) obj5).B()) {
                                            com.anthropic.claude.settings.h.F(bdVar2);
                                        }
                                        break;
                                }
                                return b2Var2;
                            }
                        }, 31), new p69.g() { // from class: j20.b6
                            @Override // p69.g
                            public final Object invoke(Object obj5) {
                                byte b78 = b56;
                                p51.b2 b2Var2 = p51.b2.B;
                                l01.bd bdVar2 = bdVar;
                                switch (b78) {
                                    case 0:
                                        int i101 = ((l8.l) obj5).H;
                                        if (i101 == 1 || i101 == 6 || i101 == 10) {
                                            com.anthropic.claude.settings.h.F(bdVar2);
                                        }
                                        break;
                                    default:
                                        if (((k1.b6) obj5).B()) {
                                            com.anthropic.claude.settings.h.F(bdVar2);
                                        }
                                        break;
                                }
                                return b2Var2;
                            }
                        });
                        bfVar.CQ(objN);
                        obj4 = objN;
                    }
                    w wVar = (w) obj4;
                    int i101 = i39 & 112;
                    boolean z16 = i101 == 32;
                    Object objBV4 = bfVar.BV();
                    Object obj5 = objBV4;
                    if (z16 || objBV4 == obj) {
                        Object b5Var2 = new b5(gVar, (byte) 8);
                        bfVar.CQ(b5Var2);
                        obj5 = b5Var2;
                    }
                    p69.b bVar7 = (p69.b) obj5;
                    boolean z17 = i101 == 32;
                    Object objBV5 = bfVar.BV();
                    Object obj6 = objBV5;
                    if (z17 || objBV5 == obj) {
                        Object b5Var3 = new b5(gVar, (byte) 9);
                        bfVar.CQ(b5Var3);
                        obj6 = b5Var3;
                    }
                    c4.P(bVar, bVar7, (p69.b) obj6, bVar3, wVar, bVar6, null, bfVar, ((i39 >> 6) & 14) | ((i100 >> 12) & 7168));
                    bfVar.B4();
                    break;
                case 2:
                    bfVar.CD(574570764);
                    SettingsAppScreen.YourClaudeScreen yourClaudeScreen = (SettingsAppScreen.YourClaudeScreen) settingsAppScreen;
                    boolean z18 = yourClaudeScreen.B;
                    boolean z19 = yourClaudeScreen.C;
                    if (c7Var.CK != null) {
                        bfVar.CD(1404013966);
                        f7VarB3 = i94.b.B3(true, bfVar, 6, 2);
                        bfVar.B4();
                    } else {
                        bfVar.CD(574820840);
                        bfVar.B4();
                    }
                    boolean z20 = (i39 & 112) == 32;
                    Object objBV6 = bfVar.BV();
                    Object obj7 = objBV6;
                    if (z20 || objBV6 == obj) {
                        Object b5Var4 = new b5(gVar, (byte) 10);
                        bfVar.CQ(b5Var4);
                        obj7 = b5Var4;
                    }
                    i93.b5.BF(z18, z19, f7VarB3, bVar, jVar, (p69.b) obj7, null, bfVar, ((i39 << 3) & 7168) | 512 | ((i39 >> 9) & 57344));
                    bfVar.B4();
                    break;
                case 3:
                    bfVar.CD(575148139);
                    boolean z21 = (i39 & 7168) == 2048;
                    Object objBV7 = bfVar.BV();
                    Object obj8 = objBV7;
                    if (z21 || objBV7 == obj) {
                        Object b5Var5 = new b5(gVar2, (byte) 11);
                        bfVar.CQ(b5Var5);
                        obj8 = b5Var5;
                    }
                    j23.b3.M(bVar, (p69.b) obj8, null, null, null, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 4:
                    bfVar.CD(575397534);
                    int i102 = i39 & 112;
                    boolean z22 = i102 == 32;
                    Object objBV8 = bfVar.BV();
                    Object obj9 = objBV8;
                    if (z22 || objBV8 == obj) {
                        Object b5Var6 = new b5(gVar, (byte) 12);
                        bfVar.CQ(b5Var6);
                        obj9 = b5Var6;
                    }
                    p69.b bVar8 = (p69.b) obj9;
                    boolean z23 = i102 == 32;
                    Object objBV9 = bfVar.BV();
                    Object obj10 = objBV9;
                    if (z23 || objBV9 == obj) {
                        Object bhVar = new i74.bh(gVar, (byte) 25);
                        bfVar.CQ(bhVar);
                        obj10 = bhVar;
                    }
                    c7Var.getClass();
                    c2.G(bVar, bVar8, null, (p69.b) obj10, null, null, c7.NZ(list), bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 5:
                    bfVar.CD(575777098);
                    j24.q.C(null, bVar, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 6:
                    bfVar.CD(575904415);
                    d3.B8(bVar, null, null, d3.BW(bfVar), 0, d3.BT(bfVar), d3.BX(bfVar), i93.p.BR(bfVar), d3.BV(bfVar), bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 7:
                    bfVar.CD(576329332);
                    if (j24.bh.P(bfVar)) {
                        bfVar.CD(576459563);
                        j24.bh.H(bVar, null, null, d3.BW(bfVar), d3.BT(bfVar), bfVar, (i39 >> 6) & 14);
                        bfVar.B4();
                    } else {
                        bfVar.CD(576695163);
                        d3.B8(bVar, null, null, d3.BW(bfVar), 0, d3.BT(bfVar), d3.BX(bfVar), i93.p.BR(bfVar), d3.BV(bfVar), bfVar, (i39 >> 6) & 14);
                        bfVar.B4();
                    }
                    bfVar.B4();
                    break;
                case 8:
                    bfVar.CD(577151483);
                    SettingsAppScreen.MemoryFilesScreen memoryFilesScreen = (SettingsAppScreen.MemoryFilesScreen) settingsAppScreen;
                    pf pfVar = memoryFilesScreen.B;
                    String str = memoryFilesScreen.JX;
                    boolean z24 = (i39 & 112) == 32;
                    Object objBV10 = bfVar.BV();
                    Object obj11 = objBV10;
                    if (z24 || objBV10 == obj) {
                        Object tVar = new h39.t(gVar, (byte) 11);
                        bfVar.CQ(tVar);
                        obj11 = tVar;
                    }
                    j25.cr.D(pfVar, str, bVar, (p69.g) obj11, null, null, null, bfVar, i39 & 896, 112);
                    bfVar.B4();
                    break;
                case 9:
                    bfVar.CD(577479525);
                    String str2 = ((SettingsAppScreen.MemoryFileDetailScreen) settingsAppScreen).B;
                    boolean z25 = (i39 & 112) == 32;
                    Object objBV11 = bfVar.BV();
                    Object obj12 = objBV11;
                    if (z25 || objBV11 == obj) {
                        Object tVar2 = new h39.t(gVar, (byte) 12);
                        bfVar.CQ(tVar2);
                        obj12 = tVar2;
                    }
                    i93.p.T(str2, bVar, bVar, (p69.g) obj12, null, null, null, bfVar, ((i39 >> 3) & 112) | (i39 & 896), 112);
                    bfVar.B4();
                    break;
                case 10:
                    bfVar.CD(577811597);
                    j45.k kVarBK = bw.BK(bfVar);
                    if (gVar3 == null) {
                        p99.d.B3("Required value was null.");
                        return;
                    }
                    if (kVarBK.NZ()) {
                        bfVar.CD(1404136456);
                        dVarG = i9.k.G(-474243615, new j20.b3(kVarBK, gVar, z13 ? 1 : 0), bfVar);
                        bfVar.B4();
                    } else {
                        bfVar.CD(578644008);
                        bfVar.B4();
                    }
                    int i103 = i39 & 112;
                    boolean z26 = i103 == 32;
                    Object objBV12 = bfVar.BV();
                    Object obj13 = objBV12;
                    if (z26 || objBV12 == obj) {
                        Object bVar9 = new b(gVar);
                        bfVar.CQ(bVar9);
                        obj13 = bVar9;
                    }
                    p69.g gVar7 = (p69.g) obj13;
                    boolean z27 = i103 == 32;
                    Object objBV13 = bfVar.BV();
                    Object obj14 = objBV13;
                    if (z27 || objBV13 == obj) {
                        Object bhVar2 = new i74.bh(gVar, (byte) 26);
                        bfVar.CQ(bhVar2);
                        obj14 = bhVar2;
                    }
                    p69.b bVar10 = (p69.b) obj14;
                    boolean z28 = i103 == 32;
                    Object objBV14 = bfVar.BV();
                    Object obj15 = objBV14;
                    if (z28 || objBV14 == obj) {
                        Object bhVar3 = new i74.bh(gVar, (byte) 27);
                        bfVar.CQ(bhVar3);
                        obj15 = bhVar3;
                    }
                    i93.h.D(bVar, gVar7, bVar10, (p69.b) obj15, gVar3, null, true, null, dVarG, bfVar, ((i39 >> 6) & 14) | 1572864);
                    bfVar.B4();
                    break;
                    break;
                case 11:
                    bfVar.CD(578739737);
                    SettingsAppScreen.AddCustomConnectorWebScreen addCustomConnectorWebScreen = (SettingsAppScreen.AddCustomConnectorWebScreen) settingsAppScreen;
                    f52.b8 b8Var = addCustomConnectorWebScreen.B;
                    String str3 = addCustomConnectorWebScreen.JX;
                    if (gVar3 == null) {
                        p99.d.B3("Required value was null.");
                        return;
                    } else {
                        i93.p.B(b8Var, str3, gVar3, bVar, bfVar, (i39 << 3) & 7168);
                        bfVar.B4();
                    }
                    break;
                case 12:
                    bfVar.CD(578981878);
                    f51.f fVar = ((SettingsAppScreen.ConnectDirectoryEntryWebScreen) settingsAppScreen).B;
                    if (gVar3 == null) {
                        p99.d.B3("Required value was null.");
                        return;
                    } else {
                        i93.p.G(fVar, gVar3, bVar, bfVar, i39 & 896);
                        bfVar.B4();
                    }
                    break;
                case 13:
                    bfVar.CD(579190167);
                    c8 c8VarBS = f07.l.BS(bfVar);
                    H(c8VarBS, bfVar, 8);
                    boolean z29 = (i39 & 112) == 32;
                    Object objBV15 = bfVar.BV();
                    Object obj16 = objBV15;
                    if (z29 || objBV15 == obj) {
                        Object tVar3 = new h39.t(gVar, (byte) 13);
                        bfVar.CQ(tVar3);
                        obj16 = tVar3;
                    }
                    f07.t.P((p69.g) obj16, bVar, null, c8VarBS, bfVar, ((i39 >> 3) & 112) | 4096);
                    bfVar.B4();
                    break;
                case 14:
                    bfVar.CD(579595089);
                    c8 c8VarBS2 = f07.l.BS(bfVar);
                    H(c8VarBS2, bfVar, 8);
                    x xVar = ((SettingsAppScreen.ConnectorDirectoryDetail) settingsAppScreen).B;
                    if (gVar3 == null) {
                        p99.d.B3("Required value was null.");
                        return;
                    }
                    int i104 = i39 & 112;
                    boolean z30 = i104 == 32;
                    Object objBV16 = bfVar.BV();
                    Object obj17 = objBV16;
                    if (z30 || objBV16 == obj) {
                        Object tVar4 = new h39.t(gVar, (byte) 14);
                        bfVar.CQ(tVar4);
                        obj17 = tVar4;
                    }
                    p69.g gVar8 = (p69.g) obj17;
                    boolean z31 = i104 == 32;
                    Object objBV17 = bfVar.BV();
                    Object obj18 = objBV17;
                    if (z31 || objBV17 == obj) {
                        Object dmVar = new dm(gVar, (byte) 17);
                        bfVar.CQ(dmVar);
                        obj18 = dmVar;
                    }
                    bg.L(xVar, gVar3, gVar8, (p69.j) obj18, bVar, null, c8VarBS2, bfVar, ((i39 << 6) & 57344) | 2097152);
                    bfVar.B4();
                    break;
                    break;
                case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                    bfVar.CD(580224761);
                    c8 c8VarBS3 = f07.l.BS(bfVar);
                    H(c8VarBS3, bfVar, 8);
                    String str4 = ((SettingsAppScreen.ConnectorDirectoryDetailById) settingsAppScreen).B;
                    if (gVar3 == null) {
                        p99.d.B3("Required value was null.");
                        return;
                    }
                    int i105 = i39 & 112;
                    boolean z32 = i105 == 32;
                    Object objBV18 = bfVar.BV();
                    Object obj19 = objBV18;
                    if (z32 || objBV18 == obj) {
                        Object tVar5 = new h39.t(gVar, (byte) 15);
                        bfVar.CQ(tVar5);
                        obj19 = tVar5;
                    }
                    p69.g gVar9 = (p69.g) obj19;
                    boolean z33 = i105 == 32;
                    Object objBV19 = bfVar.BV();
                    Object obj20 = objBV19;
                    if (z33 || objBV19 == obj) {
                        Object dmVar2 = new dm(gVar, (byte) 18);
                        bfVar.CQ(dmVar2);
                        obj20 = dmVar2;
                    }
                    bg.M(str4, gVar3, gVar9, (p69.j) obj20, bVar, null, c8VarBS3, bfVar, ((i39 << 6) & 57344) | 2097152);
                    bfVar.B4();
                    break;
                    break;
                case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                    bfVar.CD(1404209653);
                    SettingsAppScreen.ConnectorDirectoryNames connectorDirectoryNames = (SettingsAppScreen.ConnectorDirectoryNames) settingsAppScreen;
                    f07.b3.F(connectorDirectoryNames.B, connectorDirectoryNames.C, bVar, null, null, bfVar, i39 & 896);
                    bfVar.B4();
                    break;
                case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                    bfVar.CD(580969319);
                    final j45.k kVarBK2 = bw.BK(bfVar);
                    j96.z zVarBT = j77.f7.BT(bfVar);
                    boolean zN = bfVar.N(zVarBT);
                    Object objBV20 = bfVar.BV();
                    final byte b78 = 1;
                    Object obj21 = objBV20;
                    if (zN || objBV20 == obj) {
                        Object kVar3 = new e15.k(zVarBT, b78);
                        bfVar.CQ(kVar3);
                        obj21 = kVar3;
                    }
                    h9.j.J(zVarBT, (p69.g) obj21, bfVar);
                    j45.h hVar = (j45.h) kVarBK2.JX.getValue();
                    boolean zN2 = bfVar.N(kVarBK2);
                    Object objBV21 = bfVar.BV();
                    Object obj22 = objBV21;
                    if (zN2 || objBV21 == obj) {
                        Object obj23 = new p69.g() { // from class: j20.b4
                            @Override // p69.g
                            public final Object invoke(Object obj24) {
                                byte b88 = b44;
                                p51.b2 b2Var2 = p51.b2.B;
                                j45.k kVar4 = kVarBK2;
                                j99.g gVar10 = (j99.g) obj24;
                                switch (b88) {
                                    case 0:
                                        k10.h hVar2 = kVar4.CK;
                                        j99.f fVar2 = j99.f.CalendarRead;
                                        k10.g gVar11 = (k10.g) hVar2;
                                        j99.g gVarC = gVar11.C(fVar2);
                                        gVar11.H(fVar2, gVar10);
                                        kVar4.P3(3, gVarC, gVar10, 2);
                                        break;
                                    case 1:
                                        k10.h hVar3 = kVar4.CK;
                                        j99.f fVar3 = j99.f.CalendarWrite;
                                        k10.g gVar12 = (k10.g) hVar3;
                                        j99.g gVarC2 = gVar12.C(fVar3);
                                        gVar12.H(fVar3, gVar10);
                                        kVar4.P3(3, gVarC2, gVar10, 3);
                                        break;
                                    default:
                                        k10.h hVar4 = kVar4.CK;
                                        j99.f fVar4 = j99.f.LocationAccess;
                                        k10.g gVar13 = (k10.g) hVar4;
                                        j99.g gVarC3 = gVar13.C(fVar4);
                                        gVar13.H(fVar4, gVar10);
                                        kVar4.P3(2, gVarC3, gVar10, 2);
                                        break;
                                }
                                return b2Var2;
                            }
                        };
                        bfVar.CQ(obj23);
                        obj22 = obj23;
                    }
                    p69.g gVar10 = (p69.g) obj22;
                    boolean zN3 = bfVar.N(kVarBK2);
                    Object objBV22 = bfVar.BV();
                    Object obj24 = objBV22;
                    if (zN3 || objBV22 == obj) {
                        Object obj25 = new p69.g() { // from class: j20.b4
                            @Override // p69.g
                            public final Object invoke(Object obj26) {
                                byte b88 = b78;
                                p51.b2 b2Var2 = p51.b2.B;
                                j45.k kVar4 = kVarBK2;
                                j99.g gVar11 = (j99.g) obj26;
                                switch (b88) {
                                    case 0:
                                        k10.h hVar2 = kVar4.CK;
                                        j99.f fVar2 = j99.f.CalendarRead;
                                        k10.g gVar12 = (k10.g) hVar2;
                                        j99.g gVarC = gVar12.C(fVar2);
                                        gVar12.H(fVar2, gVar11);
                                        kVar4.P3(3, gVarC, gVar11, 2);
                                        break;
                                    case 1:
                                        k10.h hVar3 = kVar4.CK;
                                        j99.f fVar3 = j99.f.CalendarWrite;
                                        k10.g gVar13 = (k10.g) hVar3;
                                        j99.g gVarC2 = gVar13.C(fVar3);
                                        gVar13.H(fVar3, gVar11);
                                        kVar4.P3(3, gVarC2, gVar11, 3);
                                        break;
                                    default:
                                        k10.h hVar4 = kVar4.CK;
                                        j99.f fVar4 = j99.f.LocationAccess;
                                        k10.g gVar14 = (k10.g) hVar4;
                                        j99.g gVarC3 = gVar14.C(fVar4);
                                        gVar14.H(fVar4, gVar11);
                                        kVar4.P3(2, gVarC3, gVar11, 2);
                                        break;
                                }
                                return b2Var2;
                            }
                        };
                        bfVar.CQ(obj25);
                        obj24 = obj25;
                    }
                    p69.g gVar11 = (p69.g) obj24;
                    boolean zN4 = bfVar.N(zVarBT);
                    Object objBV23 = bfVar.BV();
                    Object obj26 = objBV23;
                    if (zN4 || objBV23 == obj) {
                        Object kVar4 = new e15.k(zVarBT, (byte) 2);
                        bfVar.CQ(kVar4);
                        obj26 = kVar4;
                    }
                    i94.bt.J(hVar, gVar10, gVar11, bVar, null, null, (p69.g) obj26, bfVar, (i39 << 3) & 7168, 48);
                    bfVar.B4();
                    break;
                case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                    bfVar.CD(581749527);
                    final j45.k kVarBK3 = bw.BK(bfVar);
                    j45.h hVar2 = (j45.h) kVarBK3.CN.getValue();
                    boolean zN5 = bfVar.N(kVarBK3);
                    Object objBV24 = bfVar.BV();
                    Object obj27 = objBV24;
                    if (zN5 || objBV24 == obj) {
                        final byte b88 = 2;
                        Object obj28 = new p69.g() { // from class: j20.b4
                            @Override // p69.g
                            public final Object invoke(Object obj29) {
                                byte b810 = b88;
                                p51.b2 b2Var2 = p51.b2.B;
                                j45.k kVar5 = kVarBK3;
                                j99.g gVar12 = (j99.g) obj29;
                                switch (b810) {
                                    case 0:
                                        k10.h hVar3 = kVar5.CK;
                                        j99.f fVar2 = j99.f.CalendarRead;
                                        k10.g gVar13 = (k10.g) hVar3;
                                        j99.g gVarC = gVar13.C(fVar2);
                                        gVar13.H(fVar2, gVar12);
                                        kVar5.P3(3, gVarC, gVar12, 2);
                                        break;
                                    case 1:
                                        k10.h hVar4 = kVar5.CK;
                                        j99.f fVar3 = j99.f.CalendarWrite;
                                        k10.g gVar14 = (k10.g) hVar4;
                                        j99.g gVarC2 = gVar14.C(fVar3);
                                        gVar14.H(fVar3, gVar12);
                                        kVar5.P3(3, gVarC2, gVar12, 3);
                                        break;
                                    default:
                                        k10.h hVar5 = kVar5.CK;
                                        j99.f fVar4 = j99.f.LocationAccess;
                                        k10.g gVar15 = (k10.g) hVar5;
                                        j99.g gVarC3 = gVar15.C(fVar4);
                                        gVar15.H(fVar4, gVar12);
                                        kVar5.P3(2, gVarC3, gVar12, 2);
                                        break;
                                }
                                return b2Var2;
                            }
                        };
                        bfVar.CQ(obj28);
                        obj27 = obj28;
                    }
                    i94.bt.J(hVar2, (p69.g) obj27, null, bVar, null, null, null, bfVar, (i39 << 3) & 7168, 116);
                    bfVar.B4();
                    break;
                case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                    bfVar.CD(582080793);
                    j45.k kVarBK4 = bw.BK(bfVar);
                    c4.D((j45.h) kVarBK4.CP.getValue(), kVarBK4.CM, bVar, bfVar, i39 & 896);
                    bfVar.B4();
                    break;
                case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                    bfVar.CD(582377215);
                    bm.C(bw.BK(bfVar), bVar, null, bfVar, (i39 >> 3) & 112);
                    bfVar.B4();
                    break;
                case 21:
                    bfVar.CD(582542321);
                    j29.b1.F(bVar, null, null, null, null, null, null, false, null, null, null, bfVar, (i39 >> 6) & 14, 0, 16382);
                    bfVar.B4();
                    break;
                case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                    bfVar.CD(582655812);
                    boolean z34 = (i39 & 112) == 32;
                    Object objBV25 = bfVar.BV();
                    Object obj29 = objBV25;
                    if (z34 || objBV25 == obj) {
                        Object tVar6 = new h39.t(gVar, (byte) 16);
                        bfVar.CQ(tVar6);
                        obj29 = tVar6;
                    }
                    bw.K(bVar, (p69.g) obj29, c2.BM(bfVar), null, null, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                    bfVar.CD(582935339);
                    j39.c.C(((SettingsAppScreen.LicenseTextScreen) settingsAppScreen).B, bVar, c2.BM(bfVar), null, null, bfVar, (i39 >> 3) & 112);
                    bfVar.B4();
                    break;
                case 24:
                    bfVar.CD(583123013);
                    i93.m.H(bVar, null, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 25:
                    bfVar.CD(583254019);
                    j20.t tVar7 = ((SettingsAppScreen.ReflectScreen) settingsAppScreen).B;
                    int i106 = i39 & 112;
                    boolean z35 = i106 == 32;
                    Object objBV26 = bfVar.BV();
                    Object obj30 = objBV26;
                    if (z35 || objBV26 == obj) {
                        Object bhVar4 = new i74.bh(gVar, (byte) 28);
                        bfVar.CQ(bhVar4);
                        obj30 = bhVar4;
                    }
                    p69.b bVar11 = (p69.b) obj30;
                    boolean z36 = i106 == 32;
                    Object objBV27 = bfVar.BV();
                    Object obj31 = objBV27;
                    if (z36 || objBV27 == obj) {
                        Object bhVar5 = new i74.bh(gVar, (byte) 29);
                        bfVar.CQ(bhVar5);
                        obj31 = bhVar5;
                    }
                    int i107 = i100 << 15;
                    gx.J(tVar7, bVar, bVar11, (p69.b) obj31, gVar6, c3Var, c0Var, null, bfVar, ((i39 >> 3) & 112) | ((i39 >> 15) & 57344) | 262144 | (i107 & 458752) | 2097152 | (i107 & 3670016));
                    bfVar.B4();
                    break;
                case 26:
                    bfVar.CD(583750980);
                    bl blVar = (bl) g17.b.C(bl.class, bfVar);
                    boolean zN6 = bfVar.N(blVar);
                    Object objBV28 = bfVar.BV();
                    Object obj32 = objBV28;
                    if (zN6 || objBV28 == obj) {
                        Object hnVar = new hn(blVar, (byte) 22);
                        bfVar.CQ(hnVar);
                        obj32 = hnVar;
                    }
                    Set set = bl.BF;
                    h9.j.L(bfVar, blVar, (p69.j) obj32);
                    i93.x.B4(bVar, null, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 27:
                    bfVar.CD(584000251);
                    ArrayList arrayListP3 = c7Var.P3(c7Var.K3.F(c1.K2));
                    boolean z37 = (i39 & 112) == 32;
                    Object objBV29 = bfVar.BV();
                    Object obj33 = objBV29;
                    if (z37 || objBV29 == obj) {
                        Object tVar8 = new h39.t(gVar, (byte) 17);
                        bfVar.CQ(tVar8);
                        obj33 = tVar8;
                    }
                    i93.b3.H(arrayListP3, bVar, (p69.g) obj33, bfVar, (i39 >> 3) & 112);
                    bfVar.B4();
                    break;
                case 28:
                    bfVar.CD(584279065);
                    int i108 = i39 & 112;
                    boolean z38 = i108 == 32;
                    Object objBV30 = bfVar.BV();
                    Object obj34 = objBV30;
                    if (z38 || objBV30 == obj) {
                        Object b5Var7 = new b5(gVar, (byte) 1);
                        bfVar.CQ(b5Var7);
                        obj34 = b5Var7;
                    }
                    p69.b bVar12 = (p69.b) obj34;
                    c1 c1Var = c1.JX;
                    if (c7Var.P3(c7Var.K3.F(c1Var)).contains(c1.JZ)) {
                        bfVar.CD(584724566);
                        boolean z39 = i108 == 32;
                        Object objBV31 = bfVar.BV();
                        Object obj35 = objBV31;
                        if (z39 || objBV31 == obj) {
                            Object b5Var8 = new b5(gVar, (byte) 2);
                            bfVar.CQ(b5Var8);
                            obj35 = b5Var8;
                        }
                        bVar5 = (p69.b) obj35;
                        bfVar.B4();
                    } else {
                        bfVar.CD(584784488);
                        bfVar.B4();
                    }
                    if (c7Var.P3(c7Var.K3.F(c1Var)).contains(c1.K0)) {
                        bfVar.CD(584896802);
                        boolean z40 = i108 == 32;
                        Object objBV32 = bfVar.BV();
                        Object obj36 = objBV32;
                        if (z40 || objBV32 == obj) {
                            Object b5Var9 = new b5(gVar, (byte) 3);
                            bfVar.CQ(b5Var9);
                            obj36 = b5Var9;
                        }
                        bVar4 = (p69.b) obj36;
                        bfVar.B4();
                    } else {
                        bfVar.CD(584945192);
                        bfVar.B4();
                        bVar4 = null;
                    }
                    if (c7Var.CK == null || !c7Var.P1()) {
                        bfVar.CD(585072168);
                        bfVar.B4();
                    } else {
                        bfVar.CD(1404345584);
                        b4VarB1 = i90.l.B1(bfVar);
                        bfVar.B4();
                    }
                    if (c7Var.CK != null) {
                        bfVar.CD(1404348743);
                        bfVarBG = i93.m.BG(bfVar);
                        bfVar.B4();
                    } else {
                        bfVar.CD(585161448);
                        bfVar.B4();
                        bfVarBG = null;
                    }
                    int i109 = i100 << 3;
                    i93.h.S(bVar, bVar2, bVar12, null, kVar, z, bVar5, bVar4, b4VarB1, bfVarBG, bfVar, ((i39 >> 6) & 14) | ((i39 >> 21) & 112) | (i109 & 57344) | (i109 & 458752), 8);
                    bfVar.B4();
                    break;
                case 29:
                    bfVar.CD(1404352388);
                    c2.F(null, bVar, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 30:
                    bfVar.CD(585356873);
                    i93.p.B8(bVar, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 31:
                    bfVar.CD(585478734);
                    boolean z41 = (i39 & 112) == 32;
                    Object objBV33 = bfVar.BV();
                    Object obj37 = objBV33;
                    if (z41 || objBV33 == obj) {
                        Object b5Var10 = new b5(gVar, (byte) 4);
                        bfVar.CQ(b5Var10);
                        obj37 = b5Var10;
                    }
                    lVar.invoke(bVar, (p69.b) obj37, bfVar, Integer.valueOf(((i39 >> 6) & 14) | (i100 & 896)));
                    bfVar.B4();
                    break;
                case 32:
                    bfVar.CD(585630262);
                    ((g14.b) g17.b.C(g14.b.class, bfVar)).getClass();
                    bfVar.CD(585879812);
                    boolean z42 = (i39 & 112) == 32;
                    Object objBV34 = bfVar.BV();
                    Object obj38 = objBV34;
                    if (z42 || objBV34 == obj) {
                        Object b5Var11 = new b5(gVar, (byte) 5);
                        bfVar.CQ(b5Var11);
                        obj38 = b5Var11;
                    }
                    i90.l.D(bVar, (p69.b) obj38, null, null, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    bfVar.B4();
                    break;
                case 33:
                    bfVar.CD(586076972);
                    i93.m.F(bVar, null, null, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 34:
                    bfVar.CD(1404382791);
                    j.Q(list, bVar, bfVar, ((i100 >> 27) & 14) | ((i39 >> 3) & 112));
                    bfVar.B4();
                    break;
                case 35:
                    bfVar.CD(1404386073);
                    i93.b7.D(c7Var, bVar, ((SettingsAppScreen.AppearanceScreen) settingsAppScreen).B, bfVar, ((i100 >> 18) & 14) | ((i39 >> 3) & 112));
                    bfVar.B4();
                    break;
                case 36:
                    bfVar.CD(1404390903);
                    ch.D(c7Var, bVar, gVar, bfVar, ((i100 >> 18) & 14) | ((i39 >> 3) & 112) | ((i39 << 3) & 896));
                    bfVar.B4();
                    break;
                case 37:
                    bfVar.CD(1404394766);
                    boolean z43 = (i39 & 112) == 32;
                    Object objBV35 = bfVar.BV();
                    Object obj39 = objBV35;
                    if (z43 || objBV35 == obj) {
                        Object b5Var12 = new b5(gVar, (byte) 6);
                        bfVar.CQ(b5Var12);
                        obj39 = b5Var12;
                    }
                    i94.cs.N(bVar, (p69.b) obj39, null, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 38:
                    bfVar.CD(586745053);
                    if (kVar2 != null) {
                        bfVar.CD(1404404562);
                        kVar2.invoke(bVar, bfVar, Integer.valueOf(((i39 >> 6) & 14) | ((i100 >> 12) & 112)));
                    } else {
                        bfVar.CD(1404405686);
                        boolean z44 = (i39 & 896) == 256;
                        Object objBV36 = bfVar.BV();
                        Object obj40 = objBV36;
                        if (z44 || objBV36 == obj) {
                            Object p5Var = new p5(bVar, null, (byte) 5);
                            bfVar.CQ(p5Var);
                            obj40 = p5Var;
                        }
                        h9.j.L(bfVar, b2Var, (p69.j) obj40);
                    }
                    bfVar.B4();
                    bfVar.B4();
                    break;
                case 39:
                    bfVar.CD(586999625);
                    i90.h.T(bVar, gVar5, null, bfVar, ((i39 >> 6) & 14) | ((i39 >> 15) & 112));
                    bfVar.B4();
                    break;
                case 40:
                    bfVar.CD(587157632);
                    String str5 = ((SettingsAppScreen.McpServerToolsScreen) settingsAppScreen).B;
                    boolean z45 = (i39 & 112) == 32;
                    Object objBV37 = bfVar.BV();
                    Object obj41 = objBV37;
                    if (z45 || objBV37 == obj) {
                        Object cVar = new c(gVar);
                        bfVar.CQ(cVar);
                        obj41 = cVar;
                    }
                    i90.h.J(str5, bVar, (p69.g) obj41, null, null, bfVar, (i39 >> 3) & 112);
                    bfVar.B4();
                    break;
                case 41:
                    bfVar.CD(587443142);
                    f4 f4Var = ((SettingsAppScreen.UsageScreen) settingsAppScreen).B ? f2.CH : f6.CH;
                    boolean z46 = (i39 & 112) == 32;
                    Object objBV38 = bfVar.BV();
                    Object obj42 = objBV38;
                    if (z46 || objBV38 == obj) {
                        Object b5Var13 = new b5(gVar, (byte) 7);
                        bfVar.CQ(b5Var13);
                        obj42 = b5Var13;
                    }
                    gd.S(f4Var, settingsAppScreen, bVar, gVar4, (p69.b) obj42, null, false, null, null, bfVar, ((i39 << 3) & 112) | (i39 & 896) | ((i39 >> 6) & 7168), 480);
                    bfVar.B4();
                    break;
                case 42:
                    bfVar.CD(587878568);
                    b0.B5(null, bVar, bfVar, (i39 >> 6) & 14, 2);
                    bfVar.B4();
                    break;
                case 43:
                    bfVar.CD(588011713);
                    j56.b6.H(null, bVar, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                case 44:
                    bfVar.CD(588139309);
                    i93.b5.F(null, bVar, bfVar, (i39 >> 6) & 14);
                    bfVar.B4();
                    break;
                default:
                    throw d98.fq.R(1403987011, bfVar);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b100 = 1;
            ctVarB6.J(new p69.j() { // from class: j20.b2
                @Override // p69.j
                public final Object invoke(Object obj43, Object obj44) {
                    byte b410 = b100;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i1010 = i24;
                    int i1011 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj44).getClass();
                            int iC2 = h9.j.C2(i1011 | 1);
                            int iC3 = h9.j.C2(i1010);
                            com.anthropic.claude.settings.d.F(settingsAppScreen, gVar, bVar, gVar2, gVar3, gVar4, gVar5, jVar, bVar2, gVar6, c3Var, c0Var, lVar, kVar, z, kVar2, c7Var, bVar3, z8, list, (h9.m) obj43, iC2, iC3);
                            break;
                        default:
                            ((Integer) obj44).getClass();
                            int iC4 = h9.j.C2(i1011 | 1);
                            int iC5 = h9.j.C2(i1010);
                            com.anthropic.claude.settings.d.F(settingsAppScreen, gVar, bVar, gVar2, gVar3, gVar4, gVar5, jVar, bVar2, gVar6, c3Var, c0Var, lVar, kVar, z, kVar2, c7Var, bVar3, z8, list, (h9.m) obj43, iC4, iC5);
                            break;
                    }
                    return b2Var2;
                }
            });
        }
    }

    public static final void G(boolean z, i9.d dVar, m mVar, int i) {
        boolean zBooleanValue;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1999147882);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(dVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            h9.b7 b7Var = g82.c4.B;
            if (z) {
                bfVar.CD(1697085297);
                zBooleanValue = true;
            } else {
                bfVar.CD(-1330727363);
                zBooleanValue = ((Boolean) bfVar.Q(b7Var)).booleanValue();
            }
            bfVar.Z(false);
            h9.j.C(b7Var.B(Boolean.valueOf(zBooleanValue)), i9.k.G(-1887977514, new d48.c3(z, dVar, (byte) 13), bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fz(z, dVar, i, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    public static final void H(c8 c8Var, m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(391882782);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(c8Var) : bfVar.N(c8Var) ? 4 : 2) | i;
        }
        byte b = 1;
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            k12.v vVar = (k12.v) g17.b.C(k12.v.class, bfVar);
            boolean zN = bfVar.N(vVar);
            if ((i24 & 14) != 4) {
                z = false;
                if ((i24 & 8) != 0 && bfVar.N(c8Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = z | zN;
            Object objBV = bfVar.BV();
            if (z8 || objBV == h9.l.B) {
                objBV = new i79.bm(vVar, c8Var, (byte) 24);
                bfVar.CQ(objBV);
            }
            l01.m.F(null, (p69.g) objBV, bfVar, 0, 1);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c9(c8Var, i, b);
        }
    }

    public static final l05.c J(bs bsVar) {
        return bsVar.B > 1 ? l05.c.CG : l05.c.CF;
    }
}
