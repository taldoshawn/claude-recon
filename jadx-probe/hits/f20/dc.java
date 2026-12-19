package f20;

import d54.mm;
import f04.ff;
import f16.bh8;
import f16.c51;
import f16.cq3;
import f16.cs6;
import f16.db4;
import f19.fs;
import f19.h7;
import f19.hr;
import h14.dv;
import h14.fw;
import j18.d59;
import java.util.Iterator;
import java.util.List;
import k32.f5;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dc {
    public static final long B;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(3, p80.m.SECONDS);
    }

    public static final void B(d59 d59Var, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        String strB;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1302582872);
        int iGB = g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.G5(bfVar, d59Var, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            String str = d59Var.D;
            String strQ = null;
            if (str != null && (strB = k33.h.B(str)) != null) {
                strQ = k33.b1.C(k33.b1.W(strB, 60));
            }
            if (strQ == null) {
                strQ = d37.b5.Q(bfVar, -1946650701, R.string._0_resource_name_obfuscated_res_0x7f142738, bfVar, false);
            } else {
                bfVar.CD(-1946653181);
                bfVar.Z(false);
            }
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140484, new Object[]{strQ}, bfVar);
            boolean zC6 = cq3.C6(d59Var);
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f140486;
            if (zC6) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f140485;
            }
            int i39 = iGB << 9;
            g90.d2.R(strT, g35.f.S(i24, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1406d0, bfVar), g86.bj.CH, bVar, bVar2, null, null, null, false, false, null, null, null, false, null, null, false, null, false, false, bfVar, (57344 & i39) | 3072 | (i39 & 458752), 0, 0, 4194240);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f19.c0(d59Var, bVar, bVar2, i, (byte) 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0072  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e2  */
    public static final void C(final boolean z, final List list, final p69.g gVar, final p69.g gVar2, p69.g gVar3, final p69.b bVar, final fw fwVar, boolean z8, e6.b8 b8Var, p69.g gVar4, p69.j jVar, h9.m mVar, int i, int i24, int i39) {
        int i100;
        boolean z10;
        j6.w wVarM;
        boolean z11;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-203012474);
        int iH3 = g51.d.H3(bfVar, gVar4, i, i39, g51.d.FG(bfVar, b8Var, i, i39, g51.d.F5(bfVar, z8, i, i39, g51.d.DB(bfVar, fwVar, i, g51.d.GM(bfVar, bVar, i, g51.d.GJ(bfVar, gVar3, i, g51.d.GF(bfVar, gVar2, i, g51.d.GB(bfVar, gVar, i, g51.d.H7(bfVar, list, i, g51.d.G(bfVar, z, i, i))))))))));
        int i101 = i39 & 1024;
        if (i101 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 = i24 | (bfVar.N(jVar) ? 4 : 2);
            }
        }
        if ((306783379 & iH3) == 306783378) {
            z10 = (i100 & 3) != 2;
        }
        if (bfVar.C1(z10, iH3 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i39 & 128) != 0) {
                    z8 = false;
                }
                if ((i39 & 256) != 0) {
                    b8Var = e6.bc_.B(0, 0, bfVar, 0, 3);
                    iH3 &= -234881025;
                }
                if ((i39 & 512) != 0) {
                    gVar4 = null;
                }
                if (i101 != 0) {
                    jVar = null;
                }
            } else {
                bfVar.C4();
                if ((i39 & 256) != 0) {
                    iH3 &= -234881025;
                }
            }
            bfVar.B0();
            final p80.n nVarB = k55.p.B(bfVar);
            final String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1404e1, bfVar);
            k61.h hVarBJ = k26.h.BJ(bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.G(z8, bfVar);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zL = bfVar.L(strS) | g51.r.D(iH3, 4) | bfVar.L(hVarBJ);
            boolean z12 = true;
            if ((((234881024 & iH3) ^ 100663296) <= 67108864 || !bfVar.L(b8Var)) && (iH3 & 100663296) != 67108864) {
                z12 = false;
            }
            h9.j.L(bfVar, boolValueOf, (p69.j) g51.r.C(bfVar, zL | z12, new mm(z, hVarBJ, strS, b8Var, c6Var)));
            final k51.bz bzVarK = k51.c0.K(bfVar);
            final db4 db4VarG = G(list, nVarB, gVar3, (p69.b) g51.r.C(bfVar, bfVar.L(bzVarK), new d5(bzVarK, (byte) 0)), bfVar, ((iH3 >> 3) & 14) | ((iH3 >> 6) & 896), 0);
            j6.s sVar = j6.s.CF;
            if (z) {
                bfVar.CD(-1821418652);
                wVarM = k51.c0.D(sVar, bzVarK, new k51.bz[0], bfVar, 6);
                bfVar.Z(false);
            } else {
                bfVar.CD(-636935556);
                bfVar.C8(-1821417440, Integer.valueOf(list.size()));
                wVarM = k51.c0.M(sVar, bzVarK, false, bfVar, 390, 4);
                bfVar.Z(false);
                bfVar.Z(false);
            }
            final j6.w wVarTS = wVarM.TS((j6.w) db4VarG.CH);
            final boolean z13 = ((o6.d) bfVar.Q(m4.cm.H)).D7() > 1.3f;
            e4.d3 d3VarD = e4.q.D(0.0f, fwVar.D, 0.0f, fwVar.C + 16.0f + 0.0f, 5);
            j6.w wVarB9 = h01.bm.B9(e4.dn.H(sVar, 1.0f), false, bfVar, 1);
            boolean zD = g51.r.D(iH3, 131072) | g51.r.D(iH3, 4) | bfVar.M(z13) | g51.r.D(iH3, 1048576) | bfVar.L(wVarTS) | bfVar.L(strS) | g51.r.D(i100, 4);
            if ((iH3 & 112) != 32) {
                z11 = false;
                if ((iH3 & 64) != 0 && bfVar.N(list)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            final p69.j jVar2 = jVar;
            final p69.g gVar5 = gVar4;
            dv.F(wVarB9, b8Var, d3VarD, null, null, 0, 0, (p69.g) g51.r.C(bfVar, bfVar.N(nVarB) | zD | z11 | g51.r.D(iH3, 536871168) | g51.r.D(iH3, 2048) | bfVar.L(bzVarK) | bfVar.L(db4VarG), new p69.g() { // from class: f20.d6
                @Override // p69.g
                public final Object invoke(Object obj) {
                    e6.b1 b1Var = (e6.b1) obj;
                    boolean z14 = z;
                    boolean z15 = z13;
                    fw fwVar2 = fwVar;
                    j6.w wVar = wVarTS;
                    if (z14) {
                        e6.b1.D(b1Var, "heading", null, new i9.d(-18175029, new d52.c(z15, fwVar2, wVar, strS), true), 2);
                    } else {
                        p69.b bVar2 = bVar;
                        if (bVar2 != null) {
                            e6.b1.D(b1Var, "start", null, new i9.d(1222641730, new f19.bp(fwVar2, bVar2, wVar, (byte) 12), true), 2);
                        }
                    }
                    p69.j jVar3 = jVar2;
                    if (jVar3 != null) {
                        e6.b1.D(b1Var, "folder", null, new i9.d(1278774580, new fs(fwVar2, jVar3, (byte) 14), true), 2);
                    }
                    List list2 = list;
                    if (list2.isEmpty()) {
                        e6.b1.D(b1Var, "none", null, new i9.d(-365174189, new n(fwVar2, (byte) 4), true), 2);
                    }
                    b1Var.F(list2.size(), new c51(new h7((byte) 22), list2, (byte) 25), new f19.c(list2, (byte) 22), new i9.d(2039820996, new db(list2, nVarB, fwVar2, list2, gVar5, gVar, z15, gVar2, bzVarK, db4VarG), true));
                    return p51.b2.B;
                }
            }), bfVar, (iH3 >> 21) & 112, 120);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e52.c(z, list, gVar, gVar2, gVar3, bVar, fwVar, z8, b8Var, gVar4, jVar, i, i24, i39);
        }
    }

    public static final void D(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1739075092);
        if (g51.d.J9(bfVar, g51.d.P(bfVar, wVar, i, 0, i))) {
            g51.h.B(bfVar, e4.q.B8(wVar, 0.0f, 16.0f, 1), e4.z.D(j6.c.CF, false));
            bl.B5(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140488, bfVar), bfVar, 0);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cs6(wVar, i, (byte) 5);
        }
    }

    public static final h13.p F(int i, h9.m mVar, int i24) {
        h13.p pVarN = h12.c.N(i, mVar, (i24 & 14) | 48);
        j93.b3 b3Var = j93.b4.B;
        return h13.p.B38(pVarN, null, j93.bh.G(j93.b4.B(mVar).B.B3(), mVar), null, null, 0.0f, 0.0f, 493);
    }

    public static final db4 G(List list, p80.n nVar, p69.g gVar, p69.b bVar, h9.m mVar, int i, int i24) {
        Object next;
        boolean z;
        boolean zH;
        f5 f5Var;
        boolean zH2;
        if ((i24 & 8) != 0) {
            bVar = (p69.b) g51.r.C(mVar, false, new c26.b5((byte) 13));
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h9.j.BH(null);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = h9.j.BH(null);
            bfVar.CQ(objBV2);
        }
        h9.c6 c6Var2 = (h9.c6) objBV2;
        Iterator it = list.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            String str = ((d59) next).C;
            f5 f5Var2 = (f5) c6Var.getValue();
            String str2 = f5Var2 != null ? f5Var2.B : null;
            zH2 = false;
            if (str2 != null) {
                zH2 = p70.q.H(str, str2);
            }
        } while (!zH2);
        d59 d59Var = (d59) next;
        if (d59Var == null) {
            bfVar.CD(-862998795);
            bfVar.Z(false);
        } else {
            bfVar.CD(-862998794);
            boolean zN = bfVar.N(d59Var);
            boolean z8 = true;
            if ((((i & 896) ^ 384) <= 256 || !bfVar.L(gVar)) && (i & 384) != 256) {
                z8 = false;
            }
            B(d59Var, (p69.b) g51.r.C(bfVar, zN | z8, new bh8((Object) d59Var, (Object) gVar, (Object) c6Var, (Object) c6Var2, (byte) 20)), (p69.b) g51.r.C(bfVar, false, new f19.c1(c6Var, (byte) 28)), bfVar, 384);
            bfVar.Z(false);
        }
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                d59 d59Var2 = (d59) it2.next();
                String str3 = d59Var2.C;
                f5 f5Var3 = (f5) c6Var.getValue();
                String str4 = f5Var3 != null ? f5Var3.B : null;
                boolean zH3 = str4 != null ? p70.q.H(str3, str4) : false;
                z = true;
                if (zH3) {
                    break;
                }
                String str5 = d59Var2.C;
                p51.k kVar = (p51.k) c6Var2.getValue();
                String str6 = null;
                if (kVar != null && (f5Var = (f5) kVar.CF) != null) {
                    str6 = f5Var.B;
                }
                zH = false;
                if (str6 != null) {
                    zH = p70.q.H(str5, str6);
                }
            } while (!zH);
        } else {
            z = false;
            break;
        }
        boolean z10 = true;
        if ((((i & 7168) ^ 3072) <= 2048 || !bfVar.L(bVar)) && (i & 3072) != 2048) {
            z10 = false;
        }
        j6.w wVarBH = k51.l.BH(z, (p69.g) g51.r.C(bfVar, z10, new ff(bVar, c6Var2, (byte) 20)), bfVar, 0, 14);
        boolean zN2 = bfVar.N(nVar);
        boolean z11 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.L(gVar)) && (i & 384) != 256) {
            z11 = false;
        }
        p69.g gVar2 = (p69.g) g51.r.C(bfVar, z11 | zN2, new hr(nVar, gVar, c6Var, (byte) 3));
        f5 f5Var4 = (f5) c6Var.getValue();
        return new db4(f5Var4 != null ? f5Var4.B : null, gVar2, wVarBH);
    }

    public static final String H(h01.j jVar, String str, String str2, h9.bf bfVar) {
        String strT;
        String strR;
        if (str == null) {
            bfVar.CD(-237082000);
            bfVar.Z(false);
            strT = null;
        } else {
            bfVar.CD(-237081999);
            strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f14048c, new Object[]{str, str2}, bfVar);
            bfVar.Z(false);
        }
        if (strT != null) {
            str2 = strT;
        }
        if (jVar == null) {
            bfVar.CD(-236966959);
            strR = null;
        } else {
            bfVar.CD(-561833424);
            strR = h01.p.R(jVar, bfVar);
        }
        bfVar.Z(false);
        return p52.b2.C9(p52.t.C0(new String[]{strR, str2}), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1408a6, bfVar), null, null, null, 62);
    }
}
