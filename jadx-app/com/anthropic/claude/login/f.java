package com.anthropic.claude.login;

import android.content.SharedPreferences;
import c62.bh;
import c67.bw;
import c68.b1;
import com.anthropic.claude.login.LoginScreens;
import com.anthropic.claude.login.OverlayScreens;
import d08.bp;
import d3.cr;
import d37.b5;
import d37.db;
import d37.dd;
import d38.gd;
import d54.n8;
import d98.c35;
import d98.tk;
import e32.g0;
import e38.f1;
import e4.b3;
import e4.cz;
import e4.dn;
import e4.f7;
import e4.z;
import e58.bl;
import e86.cp;
import f15.kf;
import g51.h;
import g56.b9;
import g56.x;
import g82.fr;
import h0.jh;
import h14.h4;
import h34.d1;
import h48.cb;
import h48.fg;
import h52.v;
import h75.bm;
import h75.df;
import h75.dh;
import h75.dj;
import h75.ds;
import h75.dz;
import h75.fj;
import h75.fk;
import h75.fx;
import h75.g8;
import h75.g9;
import h75.gb;
import h75.gt;
import h75.gv;
import h75.hc;
import h75.jm;
import h75.jn;
import h75.jp;
import h75.jq;
import h75.jr;
import h75.k3;
import h75.k4;
import h75.k5;
import h75.kb;
import h75.l4;
import h75.lp;
import h9.b7;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cj;
import h9.ct;
import h9.l;
import h9.m;
import i36.bj;
import j6.s;
import j6.w;
import j93.d8;
import java.util.ArrayList;
import java.util.Iterator;
import k32.cl;
import k51.ft;
import k67.bc_;
import l01.bd;
import l43.q;
import m4.cm;
import org.chromium.net.R;
import p51.b2;
import p51.k;
import p69.j;
import p90.b8;
import p92.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final b7 B = new b7(new db((byte) 26), (byte) 1);
    public static final ArrayList C = new ArrayList();

    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    public static final void B(p pVar, p69.g gVar, m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(159673214);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(pVar) : bfVar.N(pVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(gVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            boolean zBooleanValue = ((Boolean) bfVar.Q(B)).booleanValue();
            bs bsVar = l.B;
            p58.f fVar = null;
            if (zBooleanValue) {
                bfVar.CD(-1998917011);
                if ((i24 & 14) != 4) {
                    z = false;
                    if ((i24 & 8) != 0 && bfVar.N(pVar)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                boolean z8 = z | ((i24 & 112) == 32);
                Object objBV = bfVar.BV();
                if (z8 || objBV == bsVar) {
                    objBV = new gd(pVar, gVar, fVar, (byte) 9);
                    bfVar.CQ(objBV);
                }
                l01.m.G((p69.g) objBV, bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1998825809);
                boolean z10 = (i24 & 112) == 32;
                Object objBV2 = bfVar.BV();
                if (z10 || objBV2 == bsVar) {
                    objBV2 = new cp(gVar, (byte) 3);
                    bfVar.CQ(objBV2);
                }
                i3.b.K(pVar, (j) objBV2, bfVar, i24 & 14);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g0(pVar, gVar, i, (byte) 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x017f  */
    /* JADX WARN: Code duplicated, block: B:194:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:214:0x0326  */
    public static final void C(final kb kbVar, final p69.g gVar, final fj fjVar, final j jVar, final p69.b bVar, final w wVar, final lp lpVar, final l4 l4Var, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final p69.b bVar5, final boolean z, final p69.b bVar6, final String str, final p69.b bVar7, m mVar, final int i, final int i24, final int i39) {
        int i100;
        boolean z8;
        k kVar;
        boolean z10;
        Object next;
        bf bfVar = (bf) mVar;
        bfVar.CG(1304275736);
        int i101 = i;
        if ((i & 6) == 0) {
            i101 = (bfVar.J(kbVar.ordinal()) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i101 |= bfVar.N(gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i101 |= bfVar.L(fjVar) ? 256 : 128;
        }
        int i102 = i39 & 8;
        if (i102 != 0) {
            i101 |= 3072;
        } else if ((i & 3072) == 0) {
            i101 |= bfVar.N(jVar) ? 2048 : 1024;
        }
        int i103 = i39 & 16;
        if (i103 != 0) {
            i101 |= 24576;
        } else if ((i & 24576) == 0) {
            i101 |= bfVar.N(bVar) ? 16384 : 8192;
        }
        int i104 = i101 | 196608;
        if ((i & 1572864) == 0) {
            i104 |= bfVar.J(lpVar != null ? lpVar.ordinal() : -1) ? 1048576 : 524288;
        }
        int i105 = i39 & 128;
        int i106 = 12582912;
        if (i105 != 0) {
            i104 |= i106;
        } else if ((i & 12582912) == 0) {
            i106 = 4194304;
            if ((i & 16777216) == 0 ? bfVar.L(l4Var) : bfVar.N(l4Var)) {
                i106 = 8388608;
            }
            i104 |= i106;
        }
        int i107 = i39 & 256;
        if (i107 != 0) {
            i104 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i104 |= bfVar.N(bVar2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i104 |= 268435456;
        }
        int i108 = i39 & 1024;
        if (i108 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 = i24 | (bfVar.N(bVar4) ? 4 : 2);
            }
        }
        int i109 = i39 & 2048;
        if (i109 != 0) {
            i100 |= 48;
        } else if ((i24 & 48) == 0) {
            i100 |= bfVar.N(bVar5) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= bfVar.M(z) ? 256 : 128;
        }
        int i110 = i39 & 8192;
        if (i110 != 0) {
            i100 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i100 |= bfVar.N(bVar6) ? 2048 : 1024;
        }
        int i111 = i39 & 16384;
        if (i111 != 0) {
            i100 |= 24576;
        } else if ((i24 & 24576) == 0) {
            i100 |= bfVar.L(str != null ? new cl(str) : null) ? 16384 : 8192;
        }
        int i112 = 32768 & i39;
        if (i112 != 0) {
            i100 |= 196608;
        } else if ((i24 & 196608) == 0) {
            i100 |= bfVar.N(bVar7) ? 131072 : 65536;
        }
        if ((306783379 & i104) == 306783378) {
            z8 = (i100 & 74899) != 74898;
        }
        if (bfVar.C1(z8, i104 & 1)) {
            bfVar.C6();
            int i113 = i & 1;
            bs bsVar = l.B;
            if (i113 == 0 || bfVar.BC()) {
                if (i102 != 0) {
                    jVar = null;
                }
                if (i103 != 0) {
                    bVar = null;
                }
                if (i105 != 0) {
                    l4Var = null;
                }
                if (i107 != 0) {
                    bVar2 = null;
                }
                if (i108 != 0) {
                    bVar4 = null;
                }
                if (i109 != 0) {
                    bVar5 = null;
                }
                if (i110 != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == bsVar) {
                        objBV = new db((byte) 26);
                        bfVar.CQ(objBV);
                    }
                    bVar6 = (p69.b) objBV;
                }
                if (i111 != 0) {
                    str = null;
                }
                wVar = s.CF;
                bVar3 = bVar2;
                if (i112 != 0) {
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = new db((byte) 26);
                        bfVar.CQ(objBV2);
                    }
                    bVar7 = (p69.b) objBV2;
                }
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            bw bwVar = (bw) g17.b.C(bw.class, bfVar);
            hc hcVar = (hc) g17.b.C(hc.class, bfVar);
            g62.c cVar = (g62.c) g17.b.C(g62.c.class, bfVar);
            Object objBV3 = bfVar.BV();
            p58.f fVar = null;
            if (objBV3 == bsVar) {
                if (bVar2 == null) {
                    long jD = cVar.D();
                    SharedPreferences sharedPreferences = hcVar.B.B;
                    x xVarBJ = ((b9) hcVar.C).BJ();
                    if (xVarBJ == null) {
                        objBV3 = null;
                    } else {
                        if (xVarBJ.B39() != sharedPreferences.getLong("app_magic_link_step_sent_at", -1L)) {
                            xVarBJ = null;
                        }
                        if (xVarBJ == null || xVarBJ.B39() == sharedPreferences.getLong("app_magic_link_step_ended_at", -1L)) {
                            objBV3 = null;
                        } else {
                            int i114 = sharedPreferences.getInt("app_magic_link_step_link_expires_in_seconds", 0);
                            Integer numValueOf = Integer.valueOf(i114);
                            if (i114 <= 0) {
                                numValueOf = null;
                            }
                            String strB38 = xVarBJ.B38();
                            int i115 = sharedPreferences.getInt("app_magic_link_step_code_length", 0);
                            Integer numValueOf2 = Integer.valueOf(i115);
                            if (i115 <= 0) {
                                numValueOf2 = null;
                            }
                            Iterator it = d06.j.CH.iterator();
                            do {
                                next = null;
                                if (!it.hasNext()) {
                                    break;
                                } else {
                                    next = it.next();
                                }
                            } while (!((d06.j) next).B().equals(sharedPreferences.getString("app_magic_link_step_code_charset", null)));
                            gv gvVar = new gv(strB38, numValueOf2, (d06.j) next, sharedPreferences.getBoolean("app_magic_link_step_masks_email", true), numValueOf);
                            if (numValueOf == null || jD - xVarBJ.B39() < ((long) numValueOf.intValue()) * 1000) {
                                objBV3 = new jp(gvVar);
                            } else {
                                String str2 = gvVar.B;
                                if (gvVar.F) {
                                    str2 = null;
                                }
                                objBV3 = new jn(str2);
                            }
                        }
                    }
                } else {
                    objBV3 = null;
                }
                bfVar.CQ(objBV3);
            }
            jq jqVar = (jq) objBV3;
            if (jqVar == null) {
                kVar = new k(null, null);
            } else {
                kVar = jqVar instanceof jp ? new k(((jp) jqVar).B(), null) : new k(null, ((jn) jqVar).B());
            }
            gv gvVar2 = (gv) kVar.CF;
            String str3 = (String) kVar.CG;
            i10.d dVar = (i10.d) g17.b.C(i10.d.class, bfVar);
            boolean zN = bfVar.N(dVar);
            Object objBV4 = bfVar.BV();
            if (zN || objBV4 == bsVar) {
                objBV4 = new f1(dVar, fVar, (byte) 18);
                bfVar.CQ(objBV4);
            }
            h9.j.L(bfVar, dVar, (j) objBV4);
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                if (bVar2 == null) {
                    c48.m mVar2 = bm.B;
                    boolean z11 = mVar2.CF;
                    mVar2.CF = false;
                    if (z11) {
                        z10 = gvVar2 == null;
                    }
                }
                objBV5 = b5.G(z10, bfVar);
            }
            f89.p.J(null, bfVar, 0, 1);
            d8.B(false, null, i9.k.G(1565154682, new tk(lpVar, fjVar, bVar7, gvVar2, bVar2, hcVar, l4Var, (c6) objBV5, z, wVar, bVar3, bVar, str, str3, jVar, bVar4, kbVar, bVar6, gVar, bVar5, bwVar), bfVar), bfVar, 384, 3);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j() { // from class: h75.d9
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    com.anthropic.claude.login.f.C(kbVar, gVar, fjVar, jVar, bVar, wVar, lpVar, l4Var, bVar2, bVar3, bVar4, bVar5, z, bVar6, str, bVar7, (h9.m) obj, iC2, iC3, i39);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:157:0x01da  */
    /* JADX WARN: Code duplicated, block: B:232:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:237:0x030b  */
    /* JADX WARN: Code duplicated, block: B:248:0x033f  */
    /* JADX WARN: Code duplicated, block: B:253:0x035e  */
    /* JADX WARN: Code duplicated, block: B:268:0x039c  */
    /* JADX WARN: Code duplicated, block: B:289:0x041c  */
    /* JADX WARN: Code duplicated, block: B:297:0x0433  */
    public static final void D(final g gVar, final kb kbVar, final gb gbVar, final cz czVar, final float f, final float f22, final w wVar, final jh jhVar, final p69.b bVar, final p69.g gVar2, final w wVar2, final k2.f fVar, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final j jVar, final p69.g gVar3, bw bwVar, final b1 b1Var, final fx fxVar, m mVar, final int i, final int i24, final int i39, final int i100) {
        int i101;
        boolean z;
        int i102;
        boolean z8;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        boolean z10;
        Object obj5;
        j jVar2;
        w wVarB;
        bw bwVar2 = bwVar;
        l08.j jVar3 = gVar.C;
        l08.j jVar4 = gVar.B;
        bf bfVar = (bf) mVar;
        bfVar.CG(1113158996);
        int i103 = i;
        if ((i & 6) == 0) {
            i103 = (bfVar.L(gVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i103 |= bfVar.J(kbVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i103 |= bfVar.L(gbVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i103 |= bfVar.L(czVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i103 |= bfVar.H(f) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i103 |= bfVar.H(f22) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i103 |= bfVar.L(wVar) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i103 |= bfVar.L(jhVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i103 |= bfVar.N(bVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i103 |= bfVar.N(gVar2) ? 536870912 : 268435456;
        }
        int i104 = i100 & 1024;
        if (i104 != 0) {
            i101 = i24 | 6;
        } else {
            i101 = i24;
            if ((i24 & 6) == 0) {
                i101 = i24 | (bfVar.L(wVar2) ? 4 : 2);
            }
        }
        byte b = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        if ((i100 & 2048) != 0) {
            i101 |= 48;
        } else if ((i24 & 48) == 0) {
            i101 |= bfVar.L(null) ? 32 : 16;
        }
        int i105 = i100 & 4096;
        if (i105 != 0) {
            i101 |= 384;
        } else if ((i24 & 384) == 0) {
            i101 |= bfVar.L(fVar) ? 256 : 128;
        }
        int i106 = i100 & 8192;
        if (i106 != 0) {
            i101 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i101 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        int i107 = i100 & 16384;
        if (i107 != 0) {
            i101 |= 24576;
        } else if ((i24 & 24576) == 0) {
            i101 |= bfVar.N(bVar3) ? 16384 : 8192;
        }
        int i108 = i100 & 32768;
        if (i108 != 0) {
            i101 |= 196608;
        } else if ((i24 & 196608) == 0) {
            i101 |= bfVar.N(bVar4) ? 131072 : 65536;
        }
        int i109 = i100 & 65536;
        if (i109 != 0) {
            i101 |= 1572864;
        } else if ((i24 & 1572864) == 0) {
            i101 |= bfVar.N(jVar) ? 1048576 : 524288;
        }
        int i110 = i100 & 131072;
        if (i110 != 0) {
            i101 |= 12582912;
        } else if ((i24 & 12582912) == 0) {
            i101 |= bfVar.N(gVar3) ? 8388608 : 4194304;
        }
        if ((i24 & 100663296) == 0) {
            int i111 = 33554432;
            if ((i100 & 262144) == 0) {
                if ((134217728 & i24) == 0 ? bfVar.L(bwVar2) : bfVar.N(bwVar2)) {
                    i111 = 67108864;
                }
            }
            i101 |= i111;
        }
        if ((i24 & 805306368) == 0) {
            i101 |= 268435456;
        }
        int i112 = i39;
        if ((i39 & 6) == 0) {
            i112 = i39 | 2;
        }
        if ((i103 & 306783379) == 306783378 && (i101 & 306783379) == 306783378) {
            z = (i112 & 3) != 2;
        }
        if (bfVar.C1(z, i103 & 1)) {
            bfVar.C6();
            int i113 = i & 1;
            bs bsVar = l.B;
            s sVar = s.CF;
            if (i113 == 0 || bfVar.BC()) {
                if (i104 != 0) {
                    wVar2 = sVar;
                }
                if (i105 != 0) {
                    fVar = null;
                }
                if (i106 != 0) {
                    bVar2 = null;
                }
                if (i107 != 0) {
                    bVar3 = null;
                }
                if (i108 != 0) {
                    bVar4 = null;
                }
                if (i109 != 0) {
                    jVar = null;
                }
                if (i110 != 0) {
                    Object objBV = bfVar.BV();
                    Object obj6 = objBV;
                    if (objBV == bsVar) {
                        v vVar = new v((byte) 22);
                        bfVar.CQ(vVar);
                        obj6 = vVar;
                    }
                    gVar3 = (p69.g) obj6;
                }
                if ((i100 & 262144) != 0) {
                    bwVar2 = (bw) g17.b.C(bw.class, bfVar);
                    i101 &= -234881025;
                }
                b1Var = (b1) g17.b.C(b1.class, bfVar);
                i102 = i101 & (-1879048193);
                fxVar = (fx) g17.b.C(fx.class, bfVar);
            } else {
                bfVar.C4();
                if ((i100 & 262144) != 0) {
                    i101 &= -234881025;
                }
                i102 = i101 & (-1879048193);
            }
            bfVar.B0();
            F(bwVar2, null, bfVar, (i102 >> 24) & 14);
            boolean z15 = gbVar instanceof g8;
            byte b44 = 0;
            if (!z15) {
                b44 = -2;
                if (gbVar instanceof g9) {
                    b44 = 1;
                }
            }
            final byte b56 = 1;
            final jr jrVarB = null;
            if (b44 != 0) {
                if (b44 != 1) {
                    o80.k.X();
                    return;
                }
                jrVarB = ((g9) gbVar).B();
            }
            final g8 g8Var = z15 ? (g8) gbVar : null;
            final l4.c cVar = (l4.c) bfVar.Q(cm.M);
            final boolean z16 = g8Var != null;
            Object objBV2 = bfVar.BV();
            Object obj7 = objBV2;
            if (objBV2 == bsVar) {
                cj cjVarBH = h9.j.BH(null);
                bfVar.CQ(cjVarBH);
                obj7 = cjVarBH;
            }
            final c6 c6Var = (c6) obj7;
            final m06.d dVar = g8Var != null ? g8Var.B : null;
            if (dVar != null) {
                bfVar.CD(298998625);
                bm.S(((LoginScreens) l01.b.K(jVar4)).D(), bfVar, 0);
            } else {
                bfVar.CD(679096782);
            }
            bfVar.Z(false);
            int i114 = i103 & 14;
            boolean z17 = i114 == 4;
            Object objBV3 = bfVar.BV();
            Object obj8 = objBV3;
            if (z17 || objBV3 == bsVar) {
                df dfVar = new df(gVar, (byte) 1);
                bfVar.CQ(dfVar);
                obj8 = dfVar;
            }
            final p69.b bVar5 = (p69.b) obj8;
            boolean z18 = i114 == 4;
            int i115 = (i102 & 234881024) ^ 100663296;
            if (i115 <= 67108864 || !bfVar.N(bwVar2)) {
                z8 = (i102 & 100663296) == 67108864;
            }
            boolean z19 = z8 | z18;
            Object objBV4 = bfVar.BV();
            if (z19) {
                dh dhVar = new dh(gVar, bwVar2, (byte) 0);
                bfVar.CQ(dhVar);
                obj = dhVar;
            } else {
                obj = objBV4;
                if (objBV4 == bsVar) {
                    dh dhVar2 = new dh(gVar, bwVar2, (byte) 0);
                    bfVar.CQ(dhVar2);
                    obj = dhVar2;
                }
            }
            final p69.b bVar6 = (p69.b) obj;
            Object objBV5 = bfVar.BV();
            Object obj9 = objBV5;
            if (objBV5 == bsVar) {
                b8 b8VarB0 = h9.j.B0(bfVar);
                bfVar.CQ(b8VarB0);
                obj9 = b8VarB0;
            }
            final b8 b8Var = (b8) obj9;
            final String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1414c4, bfVar);
            boolean z20 = i114 == 4;
            Object objBV6 = bfVar.BV();
            if (z20) {
                dj djVar = new dj(gVar, z11 ? 1 : 0);
                bfVar.CQ(djVar);
                obj2 = djVar;
            } else {
                obj2 = objBV6;
                if (objBV6 == bsVar) {
                    dj djVar2 = new dj(gVar, z11 ? 1 : 0);
                    bfVar.CQ(djVar2);
                    obj2 = djVar2;
                }
            }
            final p69.g gVar4 = (p69.g) obj2;
            boolean zL = bfVar.L(g8Var) | bfVar.L(bVar5);
            Object objBV7 = bfVar.BV();
            if (zL) {
                h4.bw bwVar3 = new h4.bw(g8Var, bVar5, (byte) 5);
                bfVar.CQ(bwVar3);
                obj3 = bwVar3;
            } else {
                obj3 = objBV7;
                if (objBV7 == bsVar) {
                    h4.bw bwVar4 = new h4.bw(g8Var, bVar5, (byte) 5);
                    bfVar.CQ(bwVar4);
                    obj3 = bwVar4;
                }
            }
            final p69.g gVar5 = (p69.g) obj3;
            boolean zL2 = bfVar.L(g8Var) | (i114 == 4);
            Object objBV8 = bfVar.BV();
            Object obj10 = objBV8;
            if (zL2 || objBV8 == bsVar) {
                p69.b bVar7 = new p69.b() { // from class: h75.db
                    @Override // p69.b
                    public final Object invoke() {
                        m3 m3Var;
                        m3 m3Var2;
                        byte b78 = b56;
                        p51.b2 b2Var = p51.b2.B;
                        com.anthropic.claude.login.g gVar6 = gVar;
                        g8 g8Var2 = g8Var;
                        switch (b78) {
                            case 0:
                                if (g8Var2 != null && (m3Var = g8Var2.C) != null) {
                                    m3Var.KM.setValue(new df(gVar6, (byte) 5));
                                }
                                break;
                            default:
                                if (g8Var2 != null && (m3Var2 = g8Var2.C) != null) {
                                    m3Var2.LP = new dj(gVar6, (byte) 1);
                                }
                                break;
                        }
                        return b2Var;
                    }
                };
                bfVar.CQ(bVar7);
                obj10 = bVar7;
            }
            h9.j.R((p69.b) obj10, bfVar);
            boolean zL3 = (i114 == 4) | bfVar.L(g8Var);
            Object objBV9 = bfVar.BV();
            if (zL3) {
                h4.bw bwVar5 = new h4.bw(gVar, g8Var, (byte) 6);
                bfVar.CQ(bwVar5);
                obj4 = bwVar5;
            } else {
                obj4 = objBV9;
                if (objBV9 == bsVar) {
                    h4.bw bwVar6 = new h4.bw(gVar, g8Var, (byte) 6);
                    bfVar.CQ(bwVar6);
                    obj4 = bwVar6;
                }
            }
            final p69.g gVar6 = (p69.g) obj4;
            LoginScreens loginScreens = (LoginScreens) l01.b.K(jVar4);
            boolean zN = bfVar.N(loginScreens) | bfVar.L(g8Var);
            Object objBV10 = bfVar.BV();
            Object obj11 = objBV10;
            if (zN || objBV10 == bsVar) {
                g41.b bVar8 = new g41.b(loginScreens, g8Var, z12 ? 1 : 0, (byte) 5);
                bfVar.CQ(bVar8);
                obj11 = bVar8;
            }
            h9.j.L(bfVar, loginScreens, (j) obj11);
            Object[] objArr = new Object[0];
            Object objBV11 = bfVar.BV();
            Object obj12 = objBV11;
            if (objBV11 == bsVar) {
                fg fgVar = new fg((byte) 11);
                bfVar.CQ(fgVar);
                obj12 = fgVar;
            }
            c6 c6Var2 = (c6) j3.b.H(objArr, (p69.b) obj12, bfVar, 48);
            k3 k3Var = (k3) g17.b.C(k3.class, bfVar);
            boolean z21 = i114 == 4;
            Object objBV12 = bfVar.BV();
            Object obj13 = objBV12;
            if (z21 || objBV12 == bsVar) {
                df dfVar2 = new df(gVar, (byte) 2);
                bfVar.CQ(dfVar2);
                obj13 = dfVar2;
            }
            p69.b bVar9 = (p69.b) obj13;
            boolean zL4 = bfVar.L(c6Var2);
            if (i115 <= 67108864 || !bfVar.N(bwVar2)) {
                z10 = (i102 & 100663296) == 67108864;
            }
            boolean z22 = zL4 | z10 | ((1879048192 & i103) == 536870912);
            Object objBV13 = bfVar.BV();
            if (z22) {
                e58.cz czVar2 = new e58.cz((Object) bwVar2, (Object) gVar2, (Object) c6Var2, (byte) 26);
                bfVar.CQ(czVar2);
                obj5 = czVar2;
            } else {
                obj5 = objBV13;
                if (objBV13 == bsVar) {
                    e58.cz czVar3 = new e58.cz((Object) bwVar2, (Object) gVar2, (Object) c6Var2, (byte) 26);
                    bfVar.CQ(czVar3);
                    obj5 = czVar3;
                }
            }
            p69.g gVar7 = (p69.g) obj5;
            int i116 = ((i103 >> 15) & 7168) | ((i103 >> 3) & 14) | 64;
            boolean z23 = true;
            if ((((i116 & 14) ^ 6) <= 4 || !bfVar.J(kbVar.ordinal())) && (i116 & 6) != 4) {
                z23 = false;
            }
            boolean zN2 = bfVar.N(k3Var) | z23;
            Object objBV14 = bfVar.BV();
            Object obj14 = objBV14;
            if (zN2 || objBV14 == bsVar) {
                h4.bw bwVar7 = new h4.bw(kbVar, k3Var, (byte) 9);
                bfVar.CQ(bwVar7);
                obj14 = bwVar7;
            }
            final k4 k4Var = (k4) l01.b.Q(p70.b8.B(k4.class), g04.b.BP(l01.b.L(p70.b8.B(k4.class)), kbVar), null, (p69.g) obj14, bfVar, 4);
            c6 c6VarBS = h9.j.BS(gVar7, bfVar);
            int i117 = i116 >> 6;
            c6 c6VarBS2 = h9.j.BS(bVar9, bfVar);
            boolean zN3 = ((((i116 & 7168) ^ 3072) > 2048 && bfVar.L(bVar)) || (i116 & 3072) == 2048) | bfVar.N(k4Var);
            Object objBV15 = bfVar.BV();
            Object obj15 = objBV15;
            if (zN3 || objBV15 == bsVar) {
                h4.bw bwVar8 = new h4.bw(k4Var, bVar, (byte) 10);
                bfVar.CQ(bwVar8);
                obj15 = bwVar8;
            }
            int i118 = i117 & 112;
            h9.j.H(k4Var, bVar, (p69.g) obj15, bfVar);
            boolean zN4 = bfVar.N(k4Var);
            Object objBV16 = bfVar.BV();
            Object obj16 = objBV16;
            if (zN4 || objBV16 == bsVar) {
                fr frVar = new fr(k4Var, (byte) 17);
                bfVar.CQ(frVar);
                obj16 = frVar;
            }
            h47.d.V(k4Var, bVar, null, (p69.g) obj16, bfVar, i118);
            boolean zL5 = bfVar.L(c6VarBS) | bfVar.N(k4Var) | bfVar.L(c6VarBS2);
            Object objBV17 = bfVar.BV();
            Object obj17 = objBV17;
            if (zL5 || objBV17 == bsVar) {
                k5 k5Var = new k5((Object) k4Var, (Object) c6VarBS, (Object) c6VarBS2, (byte) (z13 ? 1 : 0));
                bfVar.CQ(k5Var);
                obj17 = k5Var;
            }
            h9.j.J(k4Var, (p69.g) obj17, bfVar);
            if (g8Var != null) {
                bfVar.CD(299102775);
                bm.F(g8Var.C, k4Var, bfVar, 64);
            } else {
                bfVar.CD(682285070);
            }
            bfVar.Z(false);
            boolean zL6 = bfVar.L(g8Var) | (i114 == 4);
            Object objBV18 = bfVar.BV();
            Object obj18 = objBV18;
            if (zL6 || objBV18 == bsVar) {
                kf kfVar = new kf(g8Var, c6Var, gVar, (byte) 21);
                bfVar.CQ(kfVar);
                obj18 = kfVar;
            }
            h9.j.R((p69.b) obj18, bfVar);
            boolean zL7 = bfVar.L(g8Var) | (i114 == 4);
            Object objBV19 = bfVar.BV();
            Object obj19 = objBV19;
            if (zL7 || objBV19 == bsVar) {
                final boolean z24 = z14 ? 1 : 0;
                p69.b bVar10 = new p69.b() { // from class: h75.db
                    @Override // p69.b
                    public final Object invoke() {
                        m3 m3Var;
                        m3 m3Var2;
                        byte b78 = z24;
                        p51.b2 b2Var = p51.b2.B;
                        com.anthropic.claude.login.g gVar8 = gVar;
                        g8 g8Var2 = g8Var;
                        switch (b78) {
                            case 0:
                                if (g8Var2 != null && (m3Var = g8Var2.C) != null) {
                                    m3Var.KM.setValue(new df(gVar8, (byte) 5));
                                }
                                break;
                            default:
                                if (g8Var2 != null && (m3Var2 = g8Var2.C) != null) {
                                    m3Var2.LP = new dj(gVar8, (byte) 1);
                                }
                                break;
                        }
                        return b2Var;
                    }
                };
                bfVar.CQ(bVar10);
                obj19 = bVar10;
            }
            h9.j.R((p69.b) obj19, bfVar);
            if (jVar == null) {
                bfVar.CD(682562891);
                bfVar.Z(false);
                jVar2 = null;
            } else {
                bfVar.CD(682562892);
                j jVar5 = jVar;
                boolean zL8 = bfVar.L(jVar5);
                Object objBV20 = bfVar.BV();
                Object obj20 = objBV20;
                if (zL8 || objBV20 == bsVar) {
                    bp bpVar = new bp(jVar5, (byte) 2);
                    bfVar.CQ(bpVar);
                    obj20 = bpVar;
                }
                jVar2 = (j) obj20;
                bfVar.Z(false);
            }
            boolean zL9 = bfVar.L(g8Var);
            Object objBV21 = bfVar.BV();
            Object obj21 = objBV21;
            if (zL9 || objBV21 == bsVar) {
                h4 h4Var = new h4(g8Var, c6Var, (byte) 11);
                bfVar.CQ(h4Var);
                obj21 = h4Var;
            }
            J(gVar, (p69.b) obj21, bwVar2, b1Var, bfVar, ((i102 >> 18) & 896) | i114);
            if (gVar.C()) {
                bfVar.CD(299126508);
                fx fxVar2 = fxVar;
                boolean zN5 = bfVar.N(fxVar2);
                Object objBV22 = bfVar.BV();
                Object obj22 = objBV22;
                if (zN5 || objBV22 == bsVar) {
                    ds dsVar = new ds(fxVar2, b);
                    bfVar.CQ(dsVar);
                    obj22 = dsVar;
                }
                h9.j.L(bfVar, b2.B, (j) obj22);
            } else {
                bfVar.CD(683040974);
            }
            bfVar.Z(false);
            k51.l.B(new l08.j[]{jVar3}, null, bfVar, 0, 2);
            Object objBV23 = bfVar.BV();
            Object obj23 = objBV23;
            if (objBV23 == bsVar) {
                k51.fx fxVar3 = new k51.fx(14);
                bfVar.CQ(fxVar3);
                obj23 = fxVar3;
            }
            k51.fx fxVar4 = (k51.fx) obj23;
            boolean z25 = l01.b.K(jVar3) instanceof OverlayScreens.None;
            boolean z26 = !z25;
            p69.g gVarC = g06.x.C(jVar4, null, bfVar, 384, 2);
            h.B(bfVar, wVar2, z.D(j6.c.CF, false));
            boolean zL10 = bfVar.L(gVarC);
            Object objBV24 = bfVar.BV();
            Object obj24 = objBV24;
            if (zL10 || objBV24 == bsVar) {
                cr crVar = new cr(gVarC, (byte) 21);
                bfVar.CQ(crVar);
                obj24 = crVar;
            }
            p69.g gVar8 = (p69.g) obj24;
            Object objBV25 = bfVar.BV();
            Object obj25 = objBV25;
            if (objBV25 == bsVar) {
                d48.bw bwVar9 = new d48.bw((byte) 11);
                bfVar.CQ(bwVar9);
                obj25 = bwVar9;
            }
            q qVarG = l43.s.G(gVar8, (p69.l) obj25, 1);
            if (z25) {
                bfVar.CD(66641346);
                bfVar.Z(false);
                wVarB = sVar;
            } else {
                bfVar.CD(66639875);
                Object objBV26 = bfVar.BV();
                Object obj26 = objBV26;
                if (objBV26 == bsVar) {
                    c26.b5 b5Var = new c26.b5((byte) 13);
                    bfVar.CQ(b5Var);
                    obj26 = b5Var;
                }
                wVarB = ft.B(sVar, fxVar4, (p69.b) obj26);
                bfVar.Z(false);
            }
            final k2.f fVar2 = fVar;
            final j jVar6 = jVar2;
            final p69.b bVar11 = bVar3;
            final g8 g8Var2 = g8Var;
            final p69.b bVar12 = bVar4;
            final bw bwVar10 = bwVar2;
            final p69.b bVar13 = bVar2;
            final p69.g gVar9 = gVar3;
            bj.J(jVar4, "login.screens", wVarB, qVarG, null, i9.k.G(-308188200, new p69.l() { // from class: h75.dc
                /* JADX WARN: Code duplicated, block: B:125:0x0330  */
                /* JADX WARN: Code duplicated, block: B:140:0x038c  */
                /* JADX WARN: Code duplicated, block: B:151:0x03b7  */
                /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
                /* JADX WARN: Code duplicated, block: B:89:0x01e8  */
                @Override // p69.l
                public final Object invoke(Object obj27, Object obj28, Object obj29, Object obj30) {
                    p51.k kVar;
                    k2.f fVar3;
                    k2.f fVarB;
                    boolean z27;
                    m3 m3Var;
                    boolean z28;
                    p69.g gVar10;
                    boolean z29;
                    boolean z30;
                    final com.anthropic.claude.login.g gVar11 = gVar;
                    l08.j jVar7 = gVar11.C;
                    d2.bh bhVar = (d2.bh) obj27;
                    LoginScreens loginScreens2 = (LoginScreens) obj28;
                    h9.m mVar2 = (h9.m) obj29;
                    int iIntValue = ((Integer) obj30).intValue();
                    int i119 = iIntValue;
                    if ((iIntValue & 6) == 0) {
                        i119 = ((iIntValue & 8) == 0 ? ((h9.bf) mVar2).L(bhVar) : ((h9.bf) mVar2).N(bhVar) ? 4 : 2) | iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i119 |= (iIntValue & 64) == 0 ? ((h9.bf) mVar2).L(loginScreens2) : ((h9.bf) mVar2).N(loginScreens2) ? 32 : 16;
                    }
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    boolean zC1 = bfVar2.C1((i119 & 147) != 146, i119 & 1);
                    p51.b2 b2Var = p51.b2.B;
                    if (!zC1) {
                        bfVar2.C4();
                        return b2Var;
                    }
                    boolean z31 = loginScreens2 instanceof LoginScreens.Welcome;
                    j6.w wVar3 = wVar;
                    final p69.b bVar14 = bVar6;
                    final h0.jh jhVar2 = jhVar;
                    final e4.cz czVar4 = czVar;
                    final float f59 = f;
                    final p69.j jVar8 = jVar6;
                    final p69.b bVar15 = bVar12;
                    k4 k4Var2 = k4Var;
                    h9.c6 c6Var3 = c6Var;
                    h9.bs bsVar2 = h9.l.B;
                    if (z31 || (loginScreens2 instanceof LoginScreens.WelcomeBack)) {
                        bfVar2.CD(1405662541);
                        boolean z32 = loginScreens2 instanceof LoginScreens.WelcomeBack;
                        l8 l8Var = l8.CJ;
                        final m06.d dVar2 = dVar;
                        Object obj31 = lk.CH;
                        if (z32) {
                            bfVar2.CD(1405677235);
                            if (dVar2 == null || ((l8) ((h9.cj) dVar2.CL).getValue()) != l8Var) {
                                bfVar2.CD(1406030666);
                            } else {
                                bfVar2.CD(183900525);
                                boolean zL11 = bfVar2.L(gVar11);
                                if ((i119 & 112) != 32) {
                                    z27 = false;
                                    if ((i119 & 64) != 0 && bfVar2.N(loginScreens2)) {
                                        z27 = true;
                                    }
                                } else {
                                    z27 = true;
                                }
                                boolean z33 = z27 | zL11;
                                Object objBV27 = bfVar2.BV();
                                if (z33 || objBV27 == bsVar2) {
                                    objBV27 = new com.anthropic.claude.login.c(gVar11, loginScreens2, null);
                                    bfVar2.CQ(objBV27);
                                }
                                h9.j.L(bfVar2, b2Var, (p69.j) objBV27);
                            }
                            bfVar2.Z(false);
                            LoginScreens.WelcomeBack welcomeBack = (LoginScreens.WelcomeBack) loginScreens2;
                            lp lpVar = welcomeBack.B;
                            boolean zJ = bfVar2.J(lpVar != null ? lpVar.ordinal() : -1) | bfVar2.L(dVar2);
                            Object objBV28 = bfVar2.BV();
                            if (zJ || objBV28 == bsVar2) {
                                objBV28 = null;
                                if (dVar2 != null) {
                                    h14.h4 h4Var2 = new h14.h4(gVar11, loginScreens2, (byte) 13);
                                    lm lmVar = (lm) dVar2.CF;
                                    objBV28 = new lm(lmVar.CF, lmVar.CG, h4Var2, new l9(dVar2));
                                }
                                bfVar2.CQ(objBV28);
                            }
                            Object obj32 = (lm) objBV28;
                            lp lpVar2 = welcomeBack.B;
                            if (obj32 == null) {
                                obj32 = obj31;
                            }
                            kVar = new p51.k(lpVar2, obj32);
                            bfVar2.Z(false);
                        } else {
                            if (!z31) {
                                throw d37.b5.W(183889762, false, bfVar2);
                            }
                            bfVar2.CD(183916090);
                            bfVar2.Z(false);
                            lp lpVar3 = ((LoginScreens.Welcome) loginScreens2).B;
                            if (dVar2 != null && ((l8) ((h9.cj) dVar2.CL).getValue()) != l8Var) {
                                obj31 = ll.CH;
                            }
                            kVar = new p51.k(lpVar3, obj31);
                        }
                        final lp lpVar4 = (lp) kVar.CF;
                        final ln lnVar = (ln) kVar.CG;
                        boolean zL12 = bfVar2.L(gVar11);
                        Object objBV29 = bfVar2.BV();
                        if (zL12 || objBV29 == bsVar2) {
                            objBV29 = new dj(gVar11, (byte) 2);
                            bfVar2.CQ(objBV29);
                        }
                        final p69.g gVar12 = (p69.g) objBV29;
                        boolean zL13 = bfVar2.L(gVar11);
                        Object objBV30 = bfVar2.BV();
                        if (zL13 || objBV30 == bsVar2) {
                            objBV30 = new dj(gVar11, (byte) 3);
                            bfVar2.CQ(objBV30);
                        }
                        final p69.g gVar13 = (p69.g) objBV30;
                        j93.b3 b3Var = j93.b4.B;
                        long j = j93.b4.B(bfVar2).D3;
                        j93.d4 d4Var = (j93.d4) bfVar2.Q(j93.d5.B);
                        if (d4Var == null) {
                            d4Var = new j93.d4(j, j);
                        }
                        final j6.w wVarB2 = j93.d5.B(wVar3, d4Var);
                        final gb gbVar2 = gbVar;
                        if (gbVar2 instanceof g8) {
                            bfVar2.CD(183945203);
                            h9.cs csVarB = k65.c6.C.B(bhVar);
                            h9.cr crVar2 = k67.g8.B;
                            k2.f fVar4 = fVar2;
                            if (fVar4 != null) {
                                fVar3 = fVar4;
                                if (fVar4.F - fVar4.C <= fVar4.D - fVar4.B) {
                                    fVar3 = null;
                                }
                            } else {
                                fVar3 = null;
                            }
                            if (fVar3 == null) {
                                bfVar2.CD(183950431);
                                fVar3 = (k2.f) bfVar2.Q(crVar2);
                            } else {
                                bfVar2.CD(183948323);
                            }
                            bfVar2.Z(false);
                            h9.cs csVarB2 = crVar2.B(fVar3);
                            h9.b7 b7Var = k67.b7.B;
                            if (fVar4 == null) {
                                bfVar2.CD(1407572636);
                                bfVar2.Z(false);
                                fVarB = null;
                            } else {
                                bfVar2.CD(183952901);
                                fVarB = k67.b7.B(fVar4, bfVar2);
                                bfVar2.Z(false);
                            }
                            h9.cs[] csVarArr = {csVarB, csVarB2, b7Var.B(fVarB)};
                            final p69.b bVar16 = bVar13;
                            h9.j.D(csVarArr, i9.k.G(-699254904, new p69.j() { // from class: h75.dm
                                @Override // p69.j
                                public final Object invoke(Object obj33, Object obj34) {
                                    h9.m mVar3 = (h9.m) obj33;
                                    int iIntValue2 = ((Integer) obj34).intValue();
                                    h9.bf bfVar3 = (h9.bf) mVar3;
                                    if (bfVar3.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                        com.anthropic.claude.login.f.L(bfVar3);
                                        m3 m3Var2 = ((g8) gbVar2).C;
                                        boolean z34 = dVar2 == null;
                                        com.anthropic.claude.login.g gVar14 = gVar11;
                                        boolean z35 = !(l01.b.K(gVar14.C) instanceof OverlayScreens.None);
                                        boolean zL14 = bfVar3.L(gVar14);
                                        Object objBV31 = bfVar3.BV();
                                        if (zL14 || objBV31 == h9.l.B) {
                                            objBV31 = new df(gVar14, (byte) 7);
                                            bfVar3.CQ(objBV31);
                                        }
                                        bm.B(gVar12, bVar14, (p69.b) objBV31, gVar13, jhVar2, f59, m3Var2, wVarB2, null, null, lpVar4, lnVar, czVar4, z34, bVar15, z35, jVar8, bVar16, bfVar3, 0, 0);
                                    } else {
                                        bfVar3.C4();
                                    }
                                    return p51.b2.B;
                                }
                            }, bfVar2), bfVar2, 48);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(1409132433);
                            bfVar2.CD(184019889);
                            g9 g9Var = (g9) gbVar2;
                            m3 m3VarB1 = bm.B1((fj) bfVar2.Q(fk.B), g9Var.B(), null, false, null, g9Var.C(), bfVar2, 0, 28);
                            c6Var3.setValue(m3VarB1);
                            bm.F(m3VarB1, k4Var2, bfVar2, 64);
                            bfVar2.Z(false);
                            h02.r.K(gVar12, bVar14, gVar13, jhVar2, czVar4, f59, m3VarB1, wVarB2, !(l01.b.K(jVar7) instanceof OverlayScreens.None), g9Var.D(), bfVar2, 0);
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(false);
                        return b2Var;
                    }
                    boolean z34 = loginScreens2 instanceof LoginScreens.MagicLinkSent;
                    p69.b bVar17 = bVar11;
                    float f83 = f22;
                    boolean z35 = z16;
                    if (!z34) {
                        boolean z36 = loginScreens2 instanceof LoginScreens.SecondFactor;
                        p69.b bVar18 = bVar5;
                        if (z36) {
                            bfVar2.CD(1412323573);
                            bfVar2.CD(184108987);
                            h77.bf bfVarM = h77.d.M(((LoginScreens.SecondFactor) loginScreens2).B, jVar8 != null, bfVar2);
                            bm.F(bfVarM, k4Var2, bfVar2, 64);
                            bfVar2.Z(false);
                            bm.Q(bfVarM, bVar17, bfVar2, 0);
                            j93.b3 b3Var2 = j93.b4.B;
                            long j30 = j93.b4.B(bfVar2).D3;
                            j93.d4 d4Var2 = (j93.d4) bfVar2.Q(j93.d5.B);
                            if (d4Var2 == null) {
                                d4Var2 = new j93.d4(j30, j30);
                            }
                            h77.d.F(bVar14, gVar6, bVar18, jhVar2, f83, f59, bfVarM, j93.d5.B(wVar3, d4Var2), jVar8, czVar4, z35, bVar15, bfVar2, 0, 0);
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        boolean z37 = loginScreens2 instanceof LoginScreens.MinorBlocked;
                        j6.s sVar2 = j6.s.CF;
                        if (z37) {
                            bfVar2.CD(1413387276);
                            c67.bw bwVar11 = bwVar10;
                            boolean zN6 = bfVar2.N(bwVar11) | bfVar2.L(bVar18);
                            Object objBV31 = bfVar2.BV();
                            if (zN6 || objBV31 == bsVar2) {
                                objBV31 = new h14.h4(bwVar11, bVar18, (byte) 12);
                                bfVar2.CQ(objBV31);
                            }
                            h01.bq.S(e4.dn.F(sVar2, 1.0f), (p69.b) objBV31, bfVar2, 48);
                            bfVar2.Z(false);
                            return b2Var;
                        }
                        bfVar2.CD(184156987);
                        hx hxVarCB = h01.bs.CB(bfVar2);
                        boolean zL14 = bfVar2.L(gVar11);
                        Object objBV32 = bfVar2.BV();
                        if (zL14 || objBV32 == bsVar2) {
                            objBV32 = new df(gVar11, (byte) 3);
                            bfVar2.CQ(objBV32);
                        }
                        p69.b bVar19 = (p69.b) objBV32;
                        boolean zL15 = bfVar2.L(bVar18);
                        p90.b8 b8Var2 = b8Var;
                        boolean zN7 = zL15 | bfVar2.N(b8Var2) | bfVar2.L(jhVar2);
                        String str = strS;
                        boolean zL16 = bfVar2.L(str) | zN7;
                        Object objBV33 = bfVar2.BV();
                        if (zL16 || objBV33 == bsVar2) {
                            objBV33 = new e58.bl(bVar18, b8Var2, jhVar2, str, (byte) 17);
                            bfVar2.CQ(objBV33);
                        }
                        h01.bs.X(hxVarCB, bVar19, (p69.b) objBV33, bVar18, e4.dn.F(e4.q.S(e4.q.B5(sVar2, czVar4), czVar4), 1.0f), bfVar2, 0);
                        bfVar2.Z(false);
                        return b2Var;
                    }
                    bfVar2.CD(1410085094);
                    bfVar2.CD(184036379);
                    LoginScreens.MagicLinkSent magicLinkSent = (LoginScreens.MagicLinkSent) loginScreens2;
                    gv gvVar = magicLinkSent.B;
                    jr jrVar = jrVarB;
                    h1 h1VarC1 = h05.b.C1(gvVar, jrVar != null ? jrVar.B : null, jVar8 != null, bfVar2);
                    bm.F(h1VarC1, k4Var2, bfVar2, 64);
                    bfVar2.Z(false);
                    bm.Q(h1VarC1, bVar17, bfVar2, 0);
                    gv gvVar2 = magicLinkSent.B;
                    boolean z38 = !(l01.b.K(jVar7) instanceof OverlayScreens.None);
                    g8 g8Var3 = g8Var2;
                    if (g8Var3 == null || (m3Var = g8Var3.C) == null) {
                        m3Var = (m3) c6Var3.getValue();
                    }
                    if (m3Var == null) {
                        bfVar2.CD(1411715724);
                        bfVar2.Z(false);
                        gVar10 = null;
                    } else {
                        bfVar2.CD(1411715725);
                        boolean zL17 = bfVar2.L(m3Var);
                        if ((i119 & 112) != 32) {
                            z28 = false;
                            if ((i119 & 64) != 0 && bfVar2.N(loginScreens2)) {
                                z28 = true;
                            }
                        } else {
                            z28 = true;
                        }
                        boolean z39 = z28 | zL17;
                        p69.g gVar14 = gVar9;
                        boolean zL18 = bfVar2.L(gVar14) | z39;
                        Object objBV34 = bfVar2.BV();
                        if (zL18 || objBV34 == bsVar2) {
                            objBV34 = new com.anthropic.claude.login.d(m3Var, loginScreens2, gVar14, null);
                            bfVar2.CQ(objBV34);
                        }
                        gVar10 = (p69.g) objBV34;
                        bfVar2.Z(false);
                    }
                    j93.b3 b3Var3 = j93.b4.B;
                    long j60 = j93.b4.B(bfVar2).D3;
                    j93.d4 d4Var3 = (j93.d4) bfVar2.Q(j93.d5.B);
                    if (d4Var3 == null) {
                        d4Var3 = new j93.d4(j60, j60);
                    }
                    j6.w wVarB3 = j93.d5.B(wVar3, d4Var3);
                    l4.c cVar2 = cVar;
                    boolean zL19 = bfVar2.L(g8Var3) | bfVar2.N(cVar2);
                    p69.g gVar15 = gVar5;
                    boolean zL20 = zL19 | bfVar2.L(gVar15);
                    int i120 = i119 & 112;
                    if (i120 != 32) {
                        z29 = false;
                        if ((i119 & 64) != 0 && bfVar2.N(loginScreens2)) {
                            z29 = true;
                        }
                    } else {
                        z29 = true;
                    }
                    boolean z40 = zL20 | z29;
                    Object objBV35 = bfVar2.BV();
                    if (z40 || objBV35 == bsVar2) {
                        objBV35 = new e58.bl(cVar2, g8Var3, gVar15, loginScreens2, (byte) 18);
                        bfVar2.CQ(objBV35);
                    }
                    p69.b bVar20 = (p69.b) objBV35;
                    boolean zL21 = bfVar2.L(gVar15);
                    if (i120 != 32) {
                        z30 = false;
                        if ((i119 & 64) != 0 && bfVar2.N(loginScreens2)) {
                            z30 = true;
                        }
                    } else {
                        z30 = true;
                    }
                    boolean z41 = z30 | zL21;
                    Object objBV36 = bfVar2.BV();
                    if (z41 || objBV36 == bsVar2) {
                        objBV36 = new h14.h4(gVar15, loginScreens2, (byte) 14);
                        bfVar2.CQ(objBV36);
                    }
                    p69.b bVar21 = (p69.b) objBV36;
                    boolean zL22 = bfVar2.L(gVar11);
                    Object objBV37 = bfVar2.BV();
                    if (zL22 || objBV37 == bsVar2) {
                        objBV37 = new df(gVar11, (byte) 4);
                        bfVar2.CQ(objBV37);
                    }
                    h05.k.R(gvVar2, bVar14, gVar4, bVar20, bVar21, jhVar2, f83, f59, h1VarC1, wVarB3, czVar4, z35, jVar8, bVar15, z38, (p69.b) objBV37, gVar10, bfVar2, 0, 0);
                    bfVar2.Z(false);
                    return b2Var;
                }
            }, bfVar), bfVar, 196656, 16);
            q qVarF = l43.s.F(l43.s.C(null, 3), null, 6);
            w wVarC = ft.C(b3.B.C(sVar), fxVar4, z26);
            Object objBV27 = bfVar.BV();
            Object obj27 = objBV27;
            if (objBV27 == bsVar) {
                v vVar2 = new v((byte) 23);
                bfVar.CQ(vVar2);
                obj27 = vVar2;
            }
            final p69.b bVar14 = bVar4;
            bj.J(jVar3, "login.overlay", wVarC, qVarF, (p69.g) obj27, i9.k.G(1503699894, new p69.l() { // from class: h75.dd
                /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
                @Override // p69.l
                public final Object invoke(Object obj28, Object obj29, Object obj30, Object obj31) {
                    boolean z27;
                    OverlayScreens overlayScreens = (OverlayScreens) obj29;
                    h9.m mVar2 = (h9.m) obj30;
                    int iIntValue = ((Integer) obj31).intValue();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= (iIntValue & 64) == 0 ? ((h9.bf) mVar2).L(overlayScreens) : ((h9.bf) mVar2).N(overlayScreens) ? 32 : 16;
                    }
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((iIntValue & 145) != 144, iIntValue & 1)) {
                        final byte b78 = 0;
                        if (overlayScreens instanceof OverlayScreens.None) {
                            bfVar2.CD(214726282);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(214835557);
                            bfVar2.CD(1946595257);
                            jr jrVar = jrVarB;
                            String str = jrVar != null ? jrVar.B : null;
                            p69.j jVar7 = jVar6;
                            hf hfVarBX = h01.bb.BX(str, jVar7 != null, bfVar2);
                            bm.F(hfVarBX, k4Var, bfVar2, 64);
                            bfVar2.Z(false);
                            bm.Q(hfVarBX, bVar11, bfVar2, 0);
                            gt gtVar = ((OverlayScreens.MagicLinkVerify) overlayScreens).B;
                            j6.w wVarF = e4.dn.F(j6.s.CF, 1.0f);
                            j93.b3 b3Var = j93.b4.B;
                            long j = j93.b4.B(bfVar2).D3;
                            j93.d4 d4Var = (j93.d4) bfVar2.Q(j93.d5.B);
                            if (d4Var == null) {
                                d4Var = new j93.d4(j, j);
                            }
                            j6.w wVarB2 = j93.d5.B(wVarF, d4Var);
                            final com.anthropic.claude.login.g gVar10 = gVar;
                            boolean zL11 = bfVar2.L(gVar10);
                            final p69.b bVar15 = bVar6;
                            boolean zL12 = bfVar2.L(bVar15) | zL11;
                            Object objBV28 = bfVar2.BV();
                            h9.bs bsVar2 = h9.l.B;
                            if (zL12 || objBV28 == bsVar2) {
                                objBV28 = new p69.b() { // from class: h75.dl
                                    @Override // p69.b
                                    public final Object invoke() {
                                        byte b88 = b78;
                                        p51.b2 b2Var = p51.b2.B;
                                        p69.b bVar16 = bVar15;
                                        com.anthropic.claude.login.g gVar11 = gVar10;
                                        switch (b88) {
                                            case 0:
                                                gVar11.C.H(new dt((byte) 6), dw.CH);
                                                bVar16.invoke();
                                                break;
                                            default:
                                                gVar11.C.H(new dt((byte) 9), dw.CL);
                                                if (bVar16 != null) {
                                                    bVar16.invoke();
                                                }
                                                break;
                                        }
                                        return b2Var;
                                    }
                                };
                                bfVar2.CQ(objBV28);
                            }
                            p69.b bVar16 = (p69.b) objBV28;
                            boolean zL13 = bfVar2.L(gVar10);
                            p69.g gVar11 = gVar4;
                            boolean zL14 = bfVar2.L(gVar11) | zL13;
                            Object objBV29 = bfVar2.BV();
                            if (zL14 || objBV29 == bsVar2) {
                                objBV29 = new h4.bw(gVar10, gVar11, (byte) 7);
                                bfVar2.CQ(objBV29);
                            }
                            p69.g gVar12 = (p69.g) objBV29;
                            boolean zL15 = bfVar2.L(gVar10);
                            p69.g gVar13 = gVar5;
                            boolean zL16 = zL15 | bfVar2.L(gVar13);
                            if ((iIntValue & 112) != 32) {
                                z27 = false;
                                if ((iIntValue & 64) != 0 && bfVar2.N(overlayScreens)) {
                                    z27 = true;
                                }
                            } else {
                                z27 = true;
                            }
                            boolean z28 = zL16 | z27;
                            Object objBV30 = bfVar2.BV();
                            if (z28 || objBV30 == bsVar2) {
                                objBV30 = new f15.kf(gVar10, gVar13, overlayScreens, (byte) 22);
                                bfVar2.CQ(objBV30);
                            }
                            p69.b bVar17 = (p69.b) objBV30;
                            boolean zL17 = bfVar2.L(gVar10);
                            final p69.b bVar18 = bVar14;
                            boolean zL18 = bfVar2.L(bVar18) | zL17;
                            Object objBV31 = bfVar2.BV();
                            if (zL18 || objBV31 == bsVar2) {
                                final byte b88 = 1;
                                objBV31 = new p69.b() { // from class: h75.dl
                                    @Override // p69.b
                                    public final Object invoke() {
                                        byte b810 = b88;
                                        p51.b2 b2Var = p51.b2.B;
                                        p69.b bVar19 = bVar18;
                                        com.anthropic.claude.login.g gVar14 = gVar10;
                                        switch (b810) {
                                            case 0:
                                                gVar14.C.H(new dt((byte) 6), dw.CH);
                                                bVar19.invoke();
                                                break;
                                            default:
                                                gVar14.C.H(new dt((byte) 9), dw.CL);
                                                if (bVar19 != null) {
                                                    bVar19.invoke();
                                                }
                                                break;
                                        }
                                        return b2Var;
                                    }
                                };
                                bfVar2.CQ(objBV31);
                            }
                            h01.bk.V(gtVar, bVar16, gVar12, bVar17, f22, f, hfVarBX, wVarB2, czVar, jVar7, (p69.b) objBV31, bfVar2, 0, 0);
                            bfVar2.Z(false);
                        }
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 221232, 0);
            bfVar.Z(true);
            boolean zL11 = bfVar.L(c6Var2) | (i114 == 4) | bfVar.L(g8Var);
            Object objBV28 = bfVar.BV();
            Object obj28 = objBV28;
            if (zL11 || objBV28 == bsVar) {
                bl blVar = new bl(gVar, g8Var, c6Var2, c6Var, (byte) 16);
                bfVar.CQ(blVar);
                obj28 = blVar;
            }
            p69.b bVar15 = (p69.b) obj28;
            bd bdVar = (bd) bfVar.Q(l01.bf.B);
            boolean zBooleanValue = ((Boolean) bfVar.Q(B)).booleanValue();
            Object objInvoke = bVar15.invoke();
            boolean zL12 = bfVar.L(bVar15) | bfVar.M(zBooleanValue) | bfVar.N(bdVar);
            boolean z27 = true;
            if ((i115 <= 67108864 || !bfVar.N(bwVar2)) && (i102 & 100663296) != 67108864) {
                z27 = false;
            }
            boolean z28 = z27 | zL12;
            Object objBV29 = bfVar.BV();
            Object obj29 = objBV29;
            if (z28 || objBV29 == bsVar) {
                c35 c35Var = new c35((byte) 5, bVar15, bwVar2, bdVar, null, zBooleanValue);
                bfVar.CQ(c35Var);
                obj29 = c35Var;
            }
            h9.j.P(objInvoke, bdVar, (j) obj29, bfVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final bw bwVar11 = bwVar2;
            ctVarB5.F = new j() { // from class: h75.dg
                @Override // p69.j
                public final Object invoke(Object obj30, Object obj31) {
                    ((Integer) obj31).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    int iC4 = h9.j.C2(i39);
                    com.anthropic.claude.login.f.D(gVar, kbVar, gbVar, czVar, f, f22, wVar, jhVar, bVar, gVar2, wVar2, fVar, bVar2, bVar3, bVar4, jVar, gVar3, bwVar11, b1Var, fxVar, (h9.m) obj30, iC2, iC3, iC4, i100);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    public static final void F(bw bwVar, h76.b3 b3Var, m mVar, int i) {
        int i24;
        boolean z;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(1084343);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = ((i & 8) == 0 ? bfVar.L(bwVar) : bfVar.N(bwVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= 16;
        }
        if (bfVar.C1((i39 & 19) != 18, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                b3Var = (h76.b3) g17.b.C(h76.b3.class, bfVar);
                i24 = i39 & (-113);
            } else {
                bfVar.C4();
                i24 = i39 & (-113);
            }
            bfVar.B0();
            boolean zN = bfVar.N(b3Var);
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            p58.f fVar = null;
            if (zN || objBV == bsVar) {
                objBV = new g66.k((Object) b3Var, fVar, (byte) 17);
                bfVar.CQ(objBV);
            }
            b2 b2Var = b2.B;
            h9.j.L(bfVar, b2Var, (j) objBV);
            Object[] objArr = new Object[0];
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new fg((byte) 12);
                bfVar.CQ(objBV2);
            }
            c6 c6Var = (c6) j3.b.H(objArr, (p69.b) objBV2, bfVar, 48);
            p69.b bVarBF = bc_.BF(bfVar);
            boolean zL = bfVar.L(c6Var);
            int i100 = i24 & 14;
            byte b = 4;
            if (i100 != 4) {
                z = false;
                if ((i24 & 8) != 0 && bfVar.N(bwVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean zL2 = bfVar.L(bVarBF) | z | zL;
            Object objBV3 = bfVar.BV();
            if (zL2 || objBV3 == bsVar) {
                objBV3 = new e58.cz((Object) c6Var, (Object) bwVar, (Object) bVarBF, (byte) 27);
                bfVar.CQ(objBV3);
            }
            h9.j.J(b2Var, (p69.g) objBV3, bfVar);
            Object[] objArr2 = new Object[0];
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = new fg((byte) 13);
                bfVar.CQ(objBV4);
            }
            c6 c6Var2 = (c6) j3.b.H(objArr2, (p69.b) objBV4, bfVar, 48);
            boolean zL3 = bfVar.L(c6Var2);
            if (i100 != 4) {
                z8 = false;
                if ((i24 & 8) != 0 && bfVar.N(bwVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z10 = z8 | zL3;
            Object objBV5 = bfVar.BV();
            if (z10 || objBV5 == bsVar) {
                objBV5 = new d1(bwVar, c6Var2, fVar, b);
                bfVar.CQ(objBV5);
            }
            h9.j.L(bfVar, b2Var, (j) objBV5);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g0(bwVar, b3Var, i, (byte) 19);
        }
    }

    public static final void G(int i, m mVar, i9.d dVar, i9.d dVar2, w wVar, boolean z) {
        bf bfVar = (bf) mVar;
        bfVar.CG(679495494);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(dVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(dVar2) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = b5.F(bfVar);
            }
            jh jhVar = (jh) objBV;
            w wVarF = dn.F(wVar, 1.0f);
            w wVarX = s.CF;
            if (z) {
                wVarX = e4.q.X(wVarX);
            }
            h11.b1.C(wVarF.TS(wVarX), null, dVar, null, i9.k.G(-1925075745, new f7(jhVar, (byte) 14), bfVar), null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(466472268, new d2.bd(dVar2, jhVar, (byte) 17), bfVar), bfVar, ((i24 << 6) & 896) | 24576, 3072, 8170);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new n8((Object) dVar, (Object) wVar, z, (Object) dVar2, i, (byte) 7);
        }
    }

    public static final void H(int i, m mVar, i9.d dVar, w wVar, p69.b bVar, p69.b bVar2, boolean z) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-301255470);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(dVar) ? 2048 : 1024;
        }
        int i39 = i24 | 24576;
        if (bfVar.C1((i39 & 9363) != 9362, i39 & 1)) {
            g07.b bVar3 = (g07.b) g17.b.C(g07.b.class, bfVar);
            boolean z8 = bVar != null;
            boolean zB = ((i59.b) bVar3).B();
            wVar = s.CF;
            w wVarH = dn.H(wVar, 1.0f);
            byte b = 4;
            boolean z10 = (i39 & 14) == 4;
            Object objBV = bfVar.BV();
            if (z10 || objBV == l.B) {
                objBV = new g82.cj(bVar, b);
                bfVar.CQ(objBV);
            }
            int i100 = (i39 << 3) & 896;
            int i101 = i39 << 9;
            bm.K(z8, (p69.b) objBV, bVar2, zB, wVarH, z, dVar, bfVar, i100 | (458752 & i101) | (i101 & 3670016), 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e54.b1(bVar, bVar2, z, dVar, wVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:85:0x0120  */
    public static final void J(g gVar, p69.b bVar, bw bwVar, b1 b1Var, m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        bf bfVar = (bf) mVar;
        bfVar.CG(-28043484);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(gVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= (i & 512) == 0 ? bfVar.L(bwVar) : bfVar.N(bwVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= (i & 4096) == 0 ? bfVar.L(b1Var) : bfVar.N(b1Var) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            int i39 = i24 & 14;
            byte b = 4;
            boolean z12 = i39 == 4;
            if ((i24 & 896) != 256) {
                z = false;
                if ((i24 & 512) != 0 && bfVar.N(bwVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z13 = z | z12;
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (z13 || objBV == bsVar) {
                objBV = new dh(gVar, bwVar, (byte) 1);
                bfVar.CQ(objBV);
            }
            p69.b bVar2 = (p69.b) objBV;
            boolean z14 = i39 == 4;
            Object objBV2 = bfVar.BV();
            if (z14 || objBV2 == bsVar) {
                objBV2 = new dj(gVar, b);
                bfVar.CQ(objBV2);
            }
            h47.d.W(gVar, null, (p69.g) objBV2, bfVar, i39, 2);
            p92.k kVar = gt.JX;
            boolean zL = bfVar.L(bVar2) | (i39 == 4);
            int i100 = i24 & 7168;
            if (i100 != 2048) {
                z8 = false;
                if ((i24 & 4096) != 0 && bfVar.N(b1Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z15 = z8 | zL;
            Object objBV3 = bfVar.BV();
            if (z15 || objBV3 == bsVar) {
                objBV3 = new e58.cz((Object) bVar2, (Object) gVar, (Object) b1Var, (byte) 28);
                bfVar.CQ(objBV3);
            }
            B(kVar, (p69.g) objBV3, bfVar, 0);
            p58.f fVar = null;
            if (((LoginScreens) l01.b.K(gVar.B)).D() || gVar.C()) {
                bfVar.CD(2076054321);
                p92.k kVar2 = jm.JX;
                boolean zL2 = bfVar.L(bVar2);
                if (i100 != 2048) {
                    z10 = false;
                    if ((i24 & 4096) != 0 && bfVar.N(b1Var)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                boolean z16 = z10 | zL2 | ((i24 & 112) == 32);
                Object objBV4 = bfVar.BV();
                if (z16 || objBV4 == bsVar) {
                    objBV4 = new e58.cz((Object) bVar2, (Object) b1Var, (Object) bVar, (byte) 29);
                    bfVar.CQ(objBV4);
                }
                B(kVar2, (p69.g) objBV4, bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(2076312830);
                bfVar.Z(false);
            }
            bfVar.CD(2076455275);
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV5);
            }
            c6 c6Var = (c6) objBV5;
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = new cb(c6Var, fVar, (byte) 2);
                bfVar.CQ(objBV6);
            }
            l01.m.F(l56.d.CJ, (p69.g) objBV6, bfVar, 6, 0);
            boolean z17 = (i24 & 112) == 32;
            Object objBV7 = bfVar.BV();
            if (z17 || objBV7 == bsVar) {
                objBV7 = new bh(bVar, c6Var, fVar, (byte) 11);
                bfVar.CQ(objBV7);
            }
            l01.m.G((p69.g) objBV7, bfVar, 0);
            bfVar.Z(false);
            if (gVar.C()) {
                bfVar.CD(2076915532);
                if (i100 != 2048) {
                    z11 = false;
                    if ((i24 & 4096) != 0 && bfVar.N(b1Var)) {
                        z11 = true;
                    }
                } else {
                    z11 = true;
                }
                Object objBV8 = bfVar.BV();
                if (z11 || objBV8 == bsVar) {
                    objBV8 = new d48.c6(b1Var, (byte) 4);
                    bfVar.CQ(objBV8);
                }
                h9.j.J(b2.B, (p69.g) objBV8, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(2077209598);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dd(gVar, bVar, bwVar, b1Var, false, i, (byte) 27);
        }
    }

    public static final g K(lp lpVar, boolean z, gv gvVar, m mVar, int i) {
        if ((i & 1) != 0) {
            lpVar = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            gvVar = null;
        }
        boolean zJ = ((bf) mVar).J(lpVar != null ? lpVar.ordinal() : -1) | ((bf) mVar).M(z) | ((bf) mVar).L(gvVar);
        bf bfVar = (bf) mVar;
        Object objBV = bfVar.BV();
        bs bsVar = l.B;
        if (zJ || objBV == bsVar) {
            objBV = new b79.g(z, lpVar, gvVar, (byte) 15);
            bfVar.CQ(objBV);
        }
        p69.b bVar = (p69.b) objBV;
        String strL = l01.b.L(p70.b8.B(LoginScreens.class));
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = dz.CG;
            bfVar.CQ(objBV2);
        }
        l08.j jVarBK = k28.b.BK(strL, true, (p69.b) objBV2, null, null, bVar, bfVar);
        bj.V(jVarBK, null, bfVar, 384, 1);
        Object objBV3 = bfVar.BV();
        if (objBV3 == bsVar) {
            objBV3 = new fg((byte) 14);
            bfVar.CQ(objBV3);
        }
        p69.b bVar2 = (p69.b) objBV3;
        String strL2 = l01.b.L(p70.b8.B(OverlayScreens.class));
        Object objBV4 = bfVar.BV();
        if (objBV4 == bsVar) {
            objBV4 = dz.CH;
            bfVar.CQ(objBV4);
        }
        l08.j jVarBK2 = k28.b.BK(strL2, true, (p69.b) objBV4, null, null, bVar2, bfVar);
        bj.V(jVarBK2, null, bfVar, 0, 3);
        boolean zL = bfVar.L(jVarBK) | bfVar.L(jVarBK2);
        Object objBV5 = bfVar.BV();
        if (zL || objBV5 == bsVar) {
            objBV5 = new g(jVarBK, jVarBK2);
            bfVar.CQ(objBV5);
        }
        return (g) objBV5;
    }

    public static final boolean L(bf bfVar) {
        ((fj) bfVar.Q(fk.B)).getClass();
        bfVar.CD(-407547189);
        bfVar.Z(false);
        return false;
    }
}
