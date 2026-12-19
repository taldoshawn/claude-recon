package f25;

import c70.kq;
import d37.db;
import d48.dd;
import d5.dl;
import d50.d9;
import d51.cq;
import d54.b49;
import d54.bd5;
import d54.bd6;
import d54.l3;
import d54.ss;
import d54.vs;
import d72.mh;
import d89.g5;
import d98.bf4;
import d98.x6;
import e4.cj;
import e4.cx;
import e4.cz;
import e4.dc;
import e4.dn;
import e4.f4;
import f04.fr;
import f16.bl1;
import f16.c64;
import f16.c69;
import f16.cn4;
import f16.cs1;
import f16.cv2;
import f16.d3;
import f16.df;
import f16.j4;
import f19.ck;
import f19.ds;
import f19.fs;
import f19.h7;
import f19.k2;
import f20.dp;
import f34.g2;
import g86.cl;
import h0.kt;
import h14.d5;
import h14.dq;
import h14.dv;
import h14.fw;
import h14.g1;
import h14.g6;
import h14.gk;
import h14.gz;
import h14.h3;
import h14.h9;
import h9.cf;
import h9.ct;
import j77.fg;
import java.util.WeakHashMap;
import k51.hp;
import k51.hs;
import k51.jh;
import k56.cr;
import m4.cm;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class br {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;
    public static volatile i9.d F;

    public static final void B(f26.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1202648286);
        int iF = g51.d.F(bfVar, dVar, i, i);
        if (g51.d.J9(bfVar, iF)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1405b8, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1405c0, bfVar);
            h9.j.L(bfVar, dVar, (p69.j) g51.r.C(bfVar, g51.r.D(iF, 4) | bfVar.L(strS) | bfVar.L(strS2) | bfVar.L(hVarBJ), new f21.k((Object) dVar, (Object) strS, (Object) strS2, (Object) hVarBJ, (byte) 2)));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ck(dVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    public static final l B0(h3 h3Var, c68.b1 b1Var, p69.b bVar, h9.m mVar, int i, int i24) {
        l lVar;
        p69.b bVarB0;
        boolean z;
        if ((i24 & 2) != 0) {
            b1Var = (c68.b1) g17.b.C(c68.b1.class, mVar);
        }
        if ((i24 & 4) != 0) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-522096162);
            if (((i & 112) ^ 48) <= 32 || !bfVar.N(b1Var)) {
                z = (i & 48) == 32;
            }
            lVar = (l) l01.b.Q(p70.b8.B(l.class), l01.b.L(p70.b8.B(l.class)), null, (p69.g) g51.r.C(bfVar, z, new dd(b1Var, (byte) 12)), bfVar, 4);
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(994945483);
            Object objBV = bfVar2.BV();
            if (objBV == h9.l.B) {
                objBV = new l(b1Var);
                bfVar2.CQ(objBV);
            }
            lVar = (l) objBV;
            bfVar2.Z(false);
        }
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140572, mVar);
        lVar.CG = strS;
        byte b = 6;
        j3.n nVarC = j3.b.C(new f20.m(strS, b), new e82.h(strS, b1Var));
        h9.bf bfVar3 = (h9.bf) mVar;
        byte b44 = 21;
        j3.b.G(new Object[0], new j3.n((p69.j) g51.r.C(bfVar3, bfVar3.N(h3Var) | bfVar3.N(nVarC), new cs1(h3Var, nVarC, b44)), (p69.g) g51.r.C(bfVar3, bfVar3.L(lVar) | bfVar3.N(nVarC), new f20.h(lVar, nVarC, (byte) 5))), (p69.b) g51.r.C(bfVar3, bfVar3.L(lVar), new c69(lVar, (byte) 23)), bfVar3, 0);
        f26.d dVarD = lVar.D();
        if (dVarD == null) {
            bfVar3.CD(995633062);
            bfVar3.Z(false);
            bVarB0 = null;
        } else {
            bfVar3.CD(995633063);
            bVarB0 = b9.B0(dVarD.D, bfVar3, 0);
            bfVar3.Z(false);
        }
        h9.j.H(lVar, bVarB0, (p69.g) g51.r.C(bfVar3, bfVar3.L(lVar) | bfVar3.L(bVarB0), new f20.h(lVar, bVarB0, b)), bfVar3);
        if (((Boolean) lVar.CJ.getValue()).booleanValue()) {
            bfVar3.CD(995827805);
            boolean zN = bfVar3.N(h3Var);
            boolean z8 = true;
            if ((((i & 7168) ^ 3072) <= 2048 || !bfVar3.L(bVar)) && (i & 3072) != 2048) {
                z8 = false;
            }
            h9.j.L(bfVar3, p51.b2.B, (p69.j) g51.r.C(bfVar3, bfVar3.L(lVar) | z8 | zN, new e37.b9(h3Var, bVar, lVar, (byte) 26)));
            bfVar3.Z(false);
        } else {
            bfVar3.CD(995976760);
            bfVar3.Z(false);
        }
        h9.j.P(lVar, h3Var, (p69.j) g51.r.C(bfVar3, bfVar3.N(h3Var) | bfVar3.L(lVar), new cn4(h3Var, lVar, b44)), bfVar3);
        return lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void C(k41.c cVar, p69.b bVar, p69.b bVar2, i9.d dVar, j6.w wVar, c68.b1 b1Var, h9.m mVar, int i) {
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(601100361);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = ((i & 8) == 0 ? bfVar.L(cVar) : bfVar.N(cVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(bVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(dVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= bfVar.L(wVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= 65536;
        }
        if (bfVar.C1((74899 & i39) != 74898, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                i24 = (-458753) & i39;
            } else {
                bfVar.C4();
                i24 = (-458753) & i39;
            }
            bfVar.B0();
            c68.b1 b1Var2 = b1Var;
            boolean zN = bfVar.N(b1Var2);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zN || objBV == bsVar) {
                objBV = new j(b1Var2, null, 0 == true ? 1 : 0);
                bfVar.CQ(objBV);
            }
            l01.b.C("code_upsell_shown", (p69.g) objBV, bfVar, 6);
            j93.b3 b3Var = j93.b4.B;
            long j = j93.b4.B(bfVar).D3;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f48, bfVar);
            boolean zN2 = bfVar.N(b1Var2) | ((i24 & 112) == 32);
            Object objBV2 = bfVar.BV();
            if (zN2 || objBV2 == bsVar) {
                objBV2 = new vs(b1Var2, bVar, (byte) 4);
                bfVar.CQ(objBV2);
            }
            p69.b bVar3 = (p69.b) objBV2;
            boolean zBooleanValue = ((Boolean) ((p69.b) bfVar.Q(g94.b9.B)).invoke()).booleanValue();
            h11.b1.C(wVar, strS, i9.k.G(-1172103324, new bd5((Object) strS, (Object) cVar, zBooleanValue, (byte) 26), bfVar), i9.k.G(1082188867, new e50.bw(zBooleanValue, bVar3, bVar2, (byte) 2), bfVar), null, null, 0, j, 0L, false, null, 0.0f, null, i9.k.G(-1745152561, new cv2(zBooleanValue, bVar3, dVar, (byte) 1), bfVar), bfVar, ((i24 >> 12) & 14) | 3456, 3072, 8048);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fr((byte) 19, i, (Object) cVar, (Object) bVar, (Object) bVar2, (Object) dVar, (Object) wVar, (Object) b1Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void D(String str, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1949381764);
        int iF = g51.d.F(bfVar, str, i, i);
        boolean z = false;
        Object[] objArr = 0;
        if (g51.d.J9(bfVar, iF)) {
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.R;
            kt.C(str, n1.x.C(dn.H(j6.s.CF, 1.0f), false, (p69.g) g51.r.C(bfVar, false, new b4((byte) 6))), j93.b4.B(bfVar).B.M(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, bsVar, bfVar, iF & 14, 0, 130040);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bp(str, z, i, objArr == true ? 1 : 0);
        }
    }

    public static final void F(final f34.v vVar, final kq kqVar, final p69.g gVar, final p69.b bVar, final boolean z, final gz gzVar, final boolean z8, final c75.j jVar, final p69.b bVar2, final c68.b1 b1Var, h9.m mVar, final int i, final int i24) {
        ct ctVarB5;
        p69.j jVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2052296983);
        int iH4 = g51.d.H4(bfVar, vVar, i, i);
        if ((i & 48) == 0) {
            iH4 |= bfVar.J(kqVar.ordinal()) ? 32 : 16;
        }
        int iCP = g51.d.CP(bfVar, z, i, i24, g51.d.GF(bfVar, bVar, i, g51.d.GB(bfVar, gVar, i, iH4)));
        int i39 = i24 & 32;
        int i100 = 196608;
        if (i39 != 0) {
            iCP |= i100;
        } else if ((196608 & i) == 0) {
            i100 = 65536;
            if (bfVar.J(gzVar != null ? gzVar.ordinal() : -1)) {
                i100 = 131072;
            }
            iCP |= i100;
        }
        int iDC = g51.d.DC(bfVar, z8, i, iCP);
        int i101 = i24 & 128;
        if (i101 != 0) {
            iDC |= 12582912;
        } else if ((12582912 & i) == 0) {
            iDC |= bfVar.J(jVar != null ? jVar.ordinal() : -1) ? 8388608 : 4194304;
        }
        int iJ2 = g51.d.J2(bfVar, b1Var, i, i24, g51.d.H0(bfVar, bVar2, i, i24, iDC));
        if (g51.d.J4(bfVar, iJ2)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 16) != 0) {
                    z = true;
                }
                if (i39 != 0) {
                    gzVar = gz.CG;
                }
                if (i101 != 0) {
                    jVar = null;
                }
                if ((i24 & 256) != 0) {
                    bVar2 = null;
                }
                if ((i24 & 512) != 0) {
                    b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                    iJ2 &= -1879048193;
                }
            } else {
                bfVar.C4();
                if ((i24 & 512) != 0) {
                    iJ2 &= -1879048193;
                }
            }
            bfVar.B0();
            c68.b1 b1Var2 = b1Var;
            f26.d dVarCN = f07.bb.CN(b1Var2, z8, bfVar, ((iJ2 >> 27) & 14) | ((iJ2 >> 15) & 112));
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            p69.b bVar3 = (p69.b) g51.r.C(bfVar, g51.r.D(iJ2, 67110912), new d65.r(c6Var, bVar2, bVar));
            boolean zD = g51.r.D(iJ2, 8388608);
            boolean z10 = true;
            if ((((1879048192 & iJ2) ^ 805306368) <= 536870912 || !bfVar.N(b1Var2)) && (iJ2 & 805306368) != 536870912) {
                z10 = false;
            }
            f07.bs.F((p69.g) g51.r.C(bfVar, g51.r.D(iJ2, 32) | z10 | zD, new g5(jVar, b1Var2, kqVar)), bfVar);
            p69.b bVar4 = (p69.b) bfVar.Q(j93.br.C);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = (Boolean) bVar4.invoke();
                objBV2.getClass();
                bfVar.CQ(objBV2);
            }
            boolean zBooleanValue = ((Boolean) objBV2).booleanValue();
            h9 h9Var = h9.CH;
            if (zBooleanValue) {
                bfVar.CD(1121124681);
                int i102 = ((iJ2 >> 12) & 112) | 3078;
                String strL = l01.b.L(p70.b8.B(k.class));
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = s.CG;
                    bfVar.CQ(objBV3);
                }
                p69.g gVar2 = (p69.g) objBV3;
                Object objBV4 = bfVar.BV();
                if (objBV4 == bsVar) {
                    objBV4 = t.CG;
                    bfVar.CQ(objBV4);
                }
                p69.b bVar5 = (p69.b) objBV4;
                Object objBV5 = bfVar.BV();
                if (objBV5 == bsVar) {
                    objBV5 = t.CH;
                    bfVar.CQ(objBV5);
                }
                p69.b bVar6 = (p69.b) objBV5;
                if (!z8) {
                    bVar6 = null;
                }
                Object objBV6 = bfVar.BV();
                byte b = 4;
                if (objBV6 == bsVar) {
                    objBV6 = new t(b);
                    bfVar.CQ(objBV6);
                }
                l08.j jVarBK = k28.b.BK(strL, true, bVar6, null, k.CF, (p69.b) objBV6, bfVar);
                bfVar.CD(478145187);
                bfVar.Z(false);
                h14.b4 b4VarBM = g04.b.BM(strL, bfVar);
                boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
                Object objBV7 = bfVar.BV();
                if (zN || objBV7 == bsVar) {
                    objBV7 = new df(b4VarBM, jVarBK, b);
                    bfVar.CQ(objBV7);
                }
                p69.b bVar7 = (p69.b) objBV7;
                bfVar.CD(-437761250);
                g04.b.H(jVarBK, strL, bVar7, bfVar, 8);
                bfVar.Z(false);
                Object objBV8 = bfVar.BV();
                if (objBV8 == bsVar) {
                    objBV8 = h0.ct.M(0, bfVar);
                }
                cf cfVar = (cf) objBV8;
                Object objBV9 = bfVar.BV();
                if (objBV9 == bsVar) {
                    objBV9 = h9.j.BH(null);
                    bfVar.CQ(objBV9);
                }
                h9.c6 c6Var2 = (h9.c6) objBV9;
                boolean zL = bfVar.L(null) | bfVar.L(bVar7);
                Object objBV10 = bfVar.BV();
                if (zL || objBV10 == bsVar) {
                    objBV10 = new d37.b8(bVar7, (byte) 21);
                    bfVar.CQ(objBV10);
                }
                g04.b.J(c6Var2, strL, jVarBK, cfVar, h9Var, null, gzVar, gVar2, false, bVar5, null, b4VarBM, (p69.b) objBV10, new d99.bd(bVar7, bVar3, (byte) 8), bfVar, ((i102 << 15) & 3670016) | 28166, 0);
                boolean zL2 = bfVar.L(jVarBK);
                Object objBV11 = bfVar.BV();
                if (zL2 || objBV11 == bsVar) {
                    objBV11 = new h3(jVarBK, c6Var2, cfVar, b4VarBM, bVar7);
                    bfVar.CQ(objBV11);
                }
                h3 h3Var = (h3) objBV11;
                p69.b bVarB0 = b9.B0(dVarCN.D, bfVar, 0);
                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.N(h3Var), new e00.bm(h3Var, (byte) 9)));
                dq.G(h3Var, null, null, false, false, 0.0f, null, null, null, null, false, new c64(h3Var, dVarCN, vVar, kqVar, gVar, bVar2, bVarB0, z, b1Var, c6Var), bfVar, 8, 0, 2046);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar2 = new p69.j() { // from class: f25.q
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        int i103 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i103 | 1);
                                br.F(vVar, kqVar, gVar, bVar, z, gzVar, z8, jVar, bVar2, b1Var, (h9.m) obj, iC2, i24);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i103 | 1);
                                br.F(vVar, kqVar, gVar, bVar, z, gzVar, z8, jVar, bVar2, b1Var, (h9.m) obj, iC3, i24);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(1122448939);
                bfVar.Z(false);
                g6 g6VarC4 = f93.h.C4(h9Var, gzVar, null, false, null, z8, (p69.b) g51.r.C(bfVar, bfVar.L(dVarCN), new k2(c6Var, dVarCN, (byte) 13)), null, null, null, null, bVar3, bfVar, ((iJ2 >> 12) & 112) | 6 | ((iJ2 >> 3) & 458752), 0, 3996);
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140680, bfVar);
                g1 g1Var = g1.B;
                gk.C(g6VarC4, strS, null, g1.B0(bfVar), null, 0, null, null, g82.q.D(null, null, (p69.b) g51.r.C(bfVar, bfVar.N(g6VarC4), new mh(g6VarC4, (byte) 9)), bfVar, 3), null, null, null, null, false, false, null, 0.0f, false, null, i9.k.G(595185188, new d72.bb(dVarCN, g6VarC4, bVar2, vVar, gVar, kqVar, z, b1Var, c6Var), bfVar), bfVar, 8, 805306368, 524020);
            }
            ctVarB5.F = jVar2;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar2 = new p69.j() { // from class: f25.q
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i103 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i103 | 1);
                            br.F(vVar, kqVar, gVar, bVar, z, gzVar, z8, jVar, bVar2, b1Var, (h9.m) obj, iC2, i24);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i103 | 1);
                            br.F(vVar, kqVar, gVar, bVar, z, gzVar, z8, jVar, bVar2, b1Var, (h9.m) obj, iC3, i24);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar2;
        }
    }

    public static final void G(bj bjVar, f34.b3 b3Var, boolean z, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1399686481);
        if (g51.d.JF(bfVar, g51.d.BP(bfVar, z, i, i24, g51.d.V(bfVar, b3Var, i, g51.d.F(bfVar, bjVar, i, i))))) {
            if ((i24 & 4) != 0) {
                z = true;
            }
            bb bbVar = bb.INSTANCE;
            String str = z ? "EnvironmentEditPage" : "EnvironmentEditPage.overASheet";
            h9 h9Var = g1.G;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = s.CH;
                bfVar.CQ(objBV);
            }
            p69.g gVar = (p69.g) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = t.CJ;
                bfVar.CQ(objBV2);
            }
            p69.b bVar = (p69.b) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = t.CK;
                bfVar.CQ(objBV3);
            }
            p69.b bVar2 = (p69.b) objBV3;
            if (!z) {
                bVar2 = null;
            }
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = new bf4(bbVar, (byte) 19);
                bfVar.CQ(objBV4);
            }
            l08.j jVarBK = k28.b.BK(str, true, bVar2, null, bbVar, (p69.b) objBV4, bfVar);
            bfVar.CD(478145187);
            bfVar.Z(false);
            h14.b4 b4VarBM = g04.b.BM(str, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV5 = bfVar.BV();
            if (zN || objBV5 == bsVar) {
                objBV5 = new d99.bc_(b4VarBM, jVarBK, bbVar, (byte) 13);
                bfVar.CQ(objBV5);
            }
            p69.b bVar3 = (p69.b) objBV5;
            if (z) {
                bfVar.CD(-685644005);
            } else {
                bfVar.CD(-437761250);
                g04.b.H(jVarBK, str, bVar3, bfVar, 8);
            }
            bfVar.Z(false);
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = h0.ct.M(0, bfVar);
            }
            cf cfVar = (cf) objBV6;
            Object objBV7 = bfVar.BV();
            if (objBV7 == bsVar) {
                objBV7 = h9.j.BH(null);
                bfVar.CQ(objBV7);
            }
            h9.c6 c6Var = (h9.c6) objBV7;
            boolean zL = bfVar.L(bVar3) | bfVar.L(null);
            Object objBV8 = bfVar.BV();
            if (zL || objBV8 == bsVar) {
                objBV8 = new d37.b8(bVar3, (byte) 22);
                bfVar.CQ(objBV8);
            }
            String str2 = str;
            g04.b.J(c6Var, str2, jVarBK, cfVar, h9Var, null, gz.CG, gVar, false, bVar, null, b4VarBM, (p69.b) objBV8, new d37.b8(bVar3, (byte) 23), bfVar, 3590, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV9 = bfVar.BV();
            if (zL2 || objBV9 == bsVar) {
                objBV9 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar3);
                bfVar.CQ(objBV9);
            }
            h3 h3Var = (h3) objBV9;
            i3.b.K(bjVar.B, (p69.j) g51.r.C(bfVar, bfVar.N(h3Var), new c67.bm(h3Var, (byte) 29)), bfVar, 0);
            dq.G(h3Var, null, null, false, false, 0.0f, null, null, null, null, false, new fs(b3Var, h3Var, (byte) 15), bfVar, 0, 0, 2046);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bd6((Object) bjVar, (Object) b3Var, z, i, i24, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0237  */
    /* JADX WARN: Code duplicated, block: B:179:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:184:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:210:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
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
    public static final void H(final f34.v vVar, final p69.g gVar, final boolean z, final kq kqVar, final j6.w wVar, final f26.d dVar, final boolean z8, final cz czVar, final float f, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final c68.b1 b1Var, final boolean z10, h9.m mVar, final int i, final int i24, final int i39) {
        int i100;
        boolean z11;
        f26.d dVarCN;
        p69.b bVarB0;
        boolean z12;
        p69.b bVar5;
        boolean z13;
        boolean z14;
        boolean zX;
        boolean z15;
        int i101;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1178230321);
        int iBC = g51.d.BC(bfVar, z, i, g51.d.G7(bfVar, gVar, i, g51.d.H4(bfVar, vVar, i, i)));
        if ((i & 3072) == 0) {
            iBC |= bfVar.J(kqVar.ordinal()) ? 2048 : 1024;
        }
        int iH3 = g51.d.H3(bfVar, bVar, i, i39, g51.d.FJ(bfVar, f, i, i39, g51.d.F4(bfVar, czVar, i, i39, g51.d.DN(bfVar, z8, i, i39, g51.d.D5(bfVar, dVar, i, i39, g51.d.CN(bfVar, wVar, i, i39, iBC))))));
        int i102 = i39 & 1024;
        if (i102 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 |= bfVar.N(bVar2) ? 4 : 2;
            }
        }
        int i103 = i39 & 2048;
        if (i103 != 0) {
            i100 |= 48;
        } else if ((i24 & 48) == 0) {
            i100 |= bfVar.N(bVar3) ? 32 : 16;
        }
        int i104 = i39 & 4096;
        if (i104 != 0) {
            i100 |= 384;
        } else if ((i24 & 384) == 0) {
            i100 |= bfVar.N(bVar4) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= (i24 & 4096) == 0 ? bfVar.L(b1Var) : bfVar.N(b1Var) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            if ((i39 & 16384) == 0) {
                i101 = bfVar.M(z10) ? 16384 : 8192;
            }
            i100 |= i101;
        }
        if ((iH3 & 306783379) == 306783378) {
            z11 = (i100 & 9363) != 9362;
        }
        if (bfVar.C1(z11, iH3 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i39 & 32) != 0) {
                    dVar = null;
                }
                if ((i39 & 64) != 0) {
                    z8 = true;
                }
                if ((i39 & 128) != 0) {
                    czVar = null;
                }
                if ((i39 & 256) != 0) {
                    f = 0.0f;
                }
                if ((i39 & 512) != 0) {
                    bVar = null;
                }
                if (i102 != 0) {
                    bVar2 = null;
                }
                if (i103 != 0) {
                    bVar3 = null;
                }
                if (i104 != 0) {
                    bVar4 = null;
                }
                if ((i39 & 16384) != 0) {
                    i100 &= -57345;
                    z10 = z;
                }
            } else {
                bfVar.C4();
                if ((i39 & 16384) != 0) {
                    i100 &= -57345;
                }
            }
            bfVar.B0();
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.TRUE);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var = (h9.c6) objBV2;
            k3.b1 b1Var2 = null;
            h9.j.J(p51.b2.B, (p69.g) g51.r.C(bfVar, false, new ds(c6Var, (byte) 8)), bfVar);
            if (dVar == null) {
                bfVar.CD(-1591995977);
                dVarCN = f07.bb.CN(b1Var, true, bfVar, ((i100 >> 9) & 14) | 48);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1591996380);
                bfVar.Z(false);
                dVarCN = dVar;
            }
            f26.f fVar = dVarCN.D;
            if (bVar3 == null) {
                bfVar.CD(-1591987241);
                bVarB0 = b9.B0(fVar, bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1591985859);
                bfVar.Z(false);
                bVarB0 = bVar4;
            }
            dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            boolean zL = bfVar.L(fVar);
            Object objBV3 = bfVar.BV();
            if (zL || objBV3 == bsVar) {
                objBV3 = e8.l.K(bfVar);
            }
            f1.d dVar2 = (f1.d) objBV3;
            h9.j.L(bfVar, fVar.H(), (p69.j) g51.r.C(bfVar, bfVar.L(fVar) | bfVar.N(dVar2), new cn4((Object) fVar, (Object) dVar2, (byte) 22)));
            boolean zL2 = bfVar.L(dVarCN);
            Object objBV4 = bfVar.BV();
            if (zL2 || objBV4 == bsVar) {
                objBV4 = e8.l.K(bfVar);
            }
            f1.d dVar3 = (f1.d) objBV4;
            h9.j.L(bfVar, dVarCN, (p69.j) g51.r.C(bfVar, bfVar.L(dVarCN) | bfVar.L(dlVarB0) | bfVar.N(dVar3), new e76.x(dVarCN, dVar3, dlVarB0, (byte) 20)));
            boolean zL3 = bfVar.L(dVarCN);
            Object objBV5 = bfVar.BV();
            if (zL3 || objBV5 == bsVar) {
                if (!dVarCN.F()) {
                    z12 = dVarCN.B();
                }
                objBV5 = Boolean.valueOf(z12);
                bfVar.CQ(objBV5);
            }
            if (((Boolean) objBV5).booleanValue()) {
                bfVar.CD(-1591953875);
                B(dVarCN, bfVar, 0);
            } else {
                bfVar.CD(-2105902959);
            }
            bfVar.Z(false);
            boolean z16 = dVarCN.C() == f26.c.CF;
            boolean z17 = dVarCN.C() != f26.c.CH;
            g16.b2 b2VarB = g17.b.B(bfVar);
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = new f26.bc_(b8Var, (g12.j) b2VarB.G(g12.j.class, null), p51.j.D(new f16.fs(b2VarB, (byte) 13)));
                bfVar.CQ(objBV6);
            }
            f26.bc_ bc_Var = (f26.bc_) objBV6;
            if (z8) {
                bfVar.CD(-1591938760);
                bc_Var.B(new m(dVarCN, (byte) 2), bfVar, 48);
            } else {
                bfVar.CD(-2105423823);
            }
            bfVar.Z(false);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140562, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14056e, bfVar);
            String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14057b, bfVar);
            String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14067a, bfVar);
            String strS5 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1405d3, bfVar);
            String str = fg.BB(k42.k.CH, bfVar, 6).CG;
            String strS6 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141227, bfVar);
            k1.p pVar = (k1.p) bfVar.Q(cm.J);
            if (bVar2 == null) {
                bfVar.CD(-2104633851);
                bfVar.Z(false);
                bVar5 = null;
            } else {
                bfVar.CD(-2104633850);
                p69.b bVar6 = bVar2;
                bVar5 = (p69.b) g51.r.C(bfVar, bfVar.N(pVar) | bfVar.L(bVar6), new bm(pVar, bVar6, (byte) 0));
                bfVar.Z(false);
            }
            if (bVar5 != null) {
                bfVar.CD(-1591904812);
                dVarCN.N.C(null, bVar5, bfVar, 0);
            } else {
                bfVar.CD(-2104375279);
            }
            bfVar.Z(false);
            e4.j jVar = e4.q.D;
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVar, e4.b5.B(jVar, kVar, bfVar, 0));
            bfVar.CD(263773183);
            j6.s sVar = j6.s.CF;
            if (1.0f <= 0.0d) {
                e5.b.B("invalid weight; must be greater than zero");
            }
            g51.h.B(bfVar, dn.H(new cj(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f).TS(new bv(dlVarB0)).TS(d5.t.B7(sVar, dlVarB0, false, null, false, 14)), e4.b5.B(jVar, kVar, bfVar, 0));
            j6.w wVarH = dn.H(sVar, 1.0f);
            cz czVarC = czVar;
            if (czVar == null) {
                czVarC = e4.q.C(24.0f, 0.0f, 2);
            }
            byte b = 5;
            g51.h.B(bfVar, e4.q.BB(e4.q.B5(wVarH, czVarC), 0.0f, czVar != null ? f : 40.0f, 0.0f, 20.0f, 5), e4.b5.B(jVar, kVar, bfVar, 0));
            if (czVar == null) {
                bfVar.CD(-220614396);
                int i105 = R.string._0_resource_name_obfuscated_res_0x7f140680;
                if (z10) {
                    i105 = R.string._0_resource_name_obfuscated_res_0x7f14067f;
                }
                String strS7 = g35.f.S(i105, bfVar);
                j93.b3 b3Var = j93.b4.B;
                kt.C(strS7, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, false, new b4(b))), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.D, bfVar, 0, 0, 131064);
                h0.ct.B6(sVar, 8.0f, bfVar, false);
            } else {
                bfVar.CD(-219958033);
                bfVar.Z(false);
            }
            int i106 = R.string._0_resource_name_obfuscated_res_0x7f14067c;
            if (z10) {
                i106 = R.string._0_resource_name_obfuscated_res_0x7f14067d;
            }
            String strS8 = g35.f.S(i106, bfVar);
            j93.b3 b3Var2 = j93.b4.B;
            kt.C(strS8, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 131066);
            bfVar.Z(true);
            j6.w wVarH2 = dn.H(sVar, 1.0f);
            cz czVarC2 = czVar;
            if (czVar == null) {
                czVarC2 = e4.q.C(16.0f, 0.0f, 2);
            }
            g51.h.B(bfVar, e4.q.BB(e4.q.B5(wVarH2, czVarC2), 0.0f, 0.0f, 0.0f, 16.0f, 7), e4.b5.B(jVar, kVar, bfVar, 0));
            boolean z18 = z16;
            b9.M(fVar, z18, false, bfVar, 0, 4);
            e4.q.F(dn.K(sVar, 16.0f), bfVar);
            b9.N(fVar, z18, z, bVar3, bfVar, (iH3 & 896) | ((i100 << 6) & 7168));
            e4.q.F(dn.K(sVar, 16.0f), bfVar);
            j6.w wVarC = f1.f.C(sVar, dVar2);
            if (z17) {
                z13 = dVarCN.F();
            }
            b9.W(fVar, z16, bVarB0, wVarC, z13, f1.f.C(sVar, dVar3), bfVar, 0, 0);
            if (z17) {
                z14 = dVarCN.B();
            }
            j6.w wVarC2 = sVar;
            if (!dVarCN.F()) {
                wVarC2 = f1.f.C(sVar, dVar3);
            }
            b9.X(fVar, z18, z14, wVarC2, bfVar, 0, 0);
            byte b44 = 1;
            bfVar.Z(true);
            bfVar.Z(true);
            if (z16) {
                bfVar.CD(-268495001);
                zX = X(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(266590798);
                bfVar.Z(false);
                zX = false;
            }
            if (zX) {
                bfVar.Z(false);
            } else {
                dl dlVarB1 = d5.t.B0(0, bfVar, 0, 1);
                j6.w wVarB7 = d5.t.B7(dn.H(sVar, 1.0f), dlVarB1, cr.Z(dlVarB1), null, false, 12);
                cz czVarC3 = czVar;
                int i107 = 2;
                if (czVar == null) {
                    czVarC3 = e4.q.C(16.0f, 0.0f, 2);
                }
                g51.h.B(bfVar, e4.q.B8(e4.q.B5(wVarB7, czVarC3), 0.0f, 8.0f, 1), e4.b5.B(jVar, kVar, bfVar, 0));
                String str2 = (String) dVarCN.J.getValue();
                if (str2 == null || !z8) {
                    str2 = null;
                }
                if (str2 == null) {
                    bfVar.CD(-438542629);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-438542628);
                    D(str2, bfVar, 0);
                    h0.ct.B6(sVar, 8.0f, bfVar, false);
                }
                cl.G(dn.H(sVar, 1.0f), 0.0f, false, false, 0, i9.k.G(948280382, new e55.c8(z16, z8, fVar, bVar, dVarCN, b8Var, dVarCN, bc_Var, b1Var, kqVar, c6Var, gVar, strS3, strS2, strS4, strS6, str, strS5, vVar, z, strS), bfVar), bfVar, 196614, 30);
                if (bVar5 != null) {
                    ss.S(8.0f, -431994746, bfVar, bfVar, sVar);
                    String strS9 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14067e, bfVar);
                    g86.bf bfVar2 = new g86.bf(new k3.b1(j93.b4.B(bfVar).B.BQ()), b1Var2, i107);
                    if (z8) {
                        z15 = z16;
                    }
                    e4.c2 c2Var = new e4.c2(j6.c.K2);
                    i9.d dVar4 = F;
                    if (dVar4 == null) {
                        dVar4 = new i9.d(1910922929, new h7((byte) 26), false);
                        F = dVar4;
                    }
                    p69.b bVar7 = bVar5;
                    g86.w.C(strS9, c2Var, z15, dVar4, bfVar2, null, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar, bfVar.L(dVarCN) | bfVar.L(bVar7), new n(dVarCN, bVar7, b44)), bfVar, 3072, 0, 8160);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-431341266);
                    bfVar.Z(false);
                }
                bfVar.Z(true);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: f25.bn
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    br.H(vVar, gVar, z, kqVar, wVar, dVar, z8, czVar, f, bVar, bVar2, bVar3, bVar4, b1Var, z10, (h9.m) obj, iC2, iC3, i39);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void J(k41.c cVar, f34.v vVar, p69.b bVar, j6.w wVar, c68.b1 b1Var, boolean z, h9.m mVar, int i) {
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1580011698);
        int iD6 = g51.d.D6(bfVar, z, i, 16, g51.d.HK(bfVar, b1Var, i, 16, g51.d.C5(bfVar, wVar, i, 16, g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, vVar, i, g51.d.H4(bfVar, cVar, i, i))))));
        if (g51.d.J5(bfVar, iD6)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                i24 = (-57345) & iD6;
            } else {
                bfVar.C4();
                i24 = (-57345) & iD6;
            }
            bfVar.B0();
            c68.b1 b1Var2 = b1Var;
            l01.b.C("environment_setup_viewed", (p69.g) g51.r.C(bfVar, bfVar.N(b1Var2), new cq(b1Var2, (byte) 11)), bfVar, 6);
            h11.b1.C(wVar, null, i9.k.G(-683674839, new bl(cVar, (byte) 0), bfVar), null, null, null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(-1750674860, new d52.c(vVar, bVar, b1Var, z, false, (byte) 23), bfVar), bfVar, ((i24 >> 9) & 14) | 384, 3072, 8186);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f19.bf(cVar, vVar, bVar, wVar, b1Var, z, i);
        }
    }

    public static final void K(int i, h9.m mVar, j6.w wVar, String str, String str2, p69.b bVar, boolean z, boolean z8, boolean z10) {
        long J;
        long jBW;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1885179916);
        int iDM = g51.d.DM(bfVar, wVar, i, 0, g51.d.CV(bfVar, z10, i, g51.d.GJ(bfVar, bVar, i, g51.d.BV(bfVar, z8, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))))));
        if (g51.d.JD(bfVar, iDM)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.D(bfVar);
            }
            e2.s sVar = (e2.s) objBV;
            j6.w wVarB6 = e4.q.B6(cr.B3(f2.d.C(h13.t.J(wVar, sVar, bfVar, ((iDM >> 18) & 14) | 48, 2), z, z10, new n1.r(3), sVar, bVar), z10), 16.0f);
            e4.j jVar = e4.q.D;
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarB6, e4.b5.B(jVar, kVar, bfVar, 0));
            j6.s sVar2 = j6.s.CF;
            j6.w wVarH = dn.H(sVar2, 1.0f);
            j6.l lVar = j6.c.JZ;
            g51.h.B(bfVar, wVarH, dc.B(e4.q.B, lVar, bfVar, 48));
            i9.d dVarG = i9.k.G(-1513535893, new l3(z10, z, str, z8), bfVar);
            byte b = 9;
            if (((o6.d) bfVar.Q(cm.H)).D7() > 1.3f) {
                bfVar.CD(-820372071);
                e4.m mVar2 = new e4.m(4.0f, true, new f62.bs(b));
                if (1.0f <= 0.0d) {
                    e5.b.B("invalid weight; must be greater than zero");
                }
                float f = Float.MAX_VALUE;
                if (1.0f <= Float.MAX_VALUE) {
                    f = 1.0f;
                }
                g51.h.B(bfVar, new cj(f, true), e4.b5.B(mVar2, kVar, bfVar, 6));
            } else {
                bfVar.CD(-820234710);
                e4.m mVar3 = new e4.m(8.0f, true, new f62.bs(b));
                if (1.0f <= 0.0d) {
                    e5.b.B("invalid weight; must be greater than zero");
                }
                float f22 = Float.MAX_VALUE;
                if (1.0f <= Float.MAX_VALUE) {
                    f22 = 1.0f;
                }
                g51.h.B(bfVar, new cj(f22, true), dc.B(mVar3, lVar, bfVar, 54));
            }
            e8.l.B6(dVarG, bfVar, 6, true, false);
            if (z) {
                bfVar.CD(-820037240);
                g98.d dVar = ((Boolean) ((p69.b) bfVar.Q(j93.br.B)).invoke()).booleanValue() ? g98.d.F.C9 : g98.d.F.CC;
                if (z10) {
                    bfVar.CD(250653456);
                    j93.b3 b3Var = j93.b4.B;
                    jBW = j93.b4.B(bfVar).B.BW();
                } else {
                    bfVar.CD(250654589);
                    j93.b3 b3Var2 = j93.b4.B;
                    jBW = j93.b4.B(bfVar).CZ;
                }
                bfVar.Z(false);
                g98.j.D(dVar, null, null, g98.l.CJ, jBW, bfVar, 3120, 4);
                bfVar.Z(false);
            } else {
                bfVar.CD(-819587492);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            e4.q.F(dn.K(sVar2, 4.0f), bfVar);
            j93.b3 b3Var3 = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.R;
            if (z10) {
                bfVar.CD(-1585840962);
                J = h13.j.J(z, j93.b4.B(bfVar).B.BQ(), bfVar);
            } else {
                bfVar.CD(-1585838279);
                J = j93.b4.B(bfVar).CZ;
            }
            bfVar.Z(false);
            kt.C(str2, null, J, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, (iDM >> 3) & 14, 0, 131066);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bx(str, str2, z, z8, bVar, z10, wVar, i);
        }
    }

    public static final void L(f26.b bVar, p69.g gVar, j6.w wVar, boolean z, h9.m mVar, int i) {
        j6.w wVar2 = wVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1398554129);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(bVar.ordinal()) ? 4 : 2) | i;
        }
        int iC6 = g51.d.C6(bfVar, z, i, 4, g51.d.BN(bfVar, wVar2, i, 4, g51.d.G7(bfVar, gVar, i, i24)));
        if (g51.d.JC(bfVar, iC6)) {
            f3.l lVarC = f3.n.C(12.0f);
            wVar2 = j6.s.CF;
            j6.w wVarD = k0.l.D(dn.H(wVar2, 1.0f), lVarC);
            j93.b3 b3Var = j93.b4.B;
            g51.h.B(bfVar, f2.d.D(d5.t.M(d5.t.K(wVarD, j93.b4.B(bfVar).B.B2(), k3.k.C), 1.0f, j93.b4.B(bfVar).DH, lVarC)), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            bfVar.CD(1259317775);
            p52.d dVar = new p52.d(f26.b.CN, (byte) 0);
            int i39 = 0;
            while (dVar.hasNext()) {
                Object next = dVar.next();
                int i100 = i39 + 1;
                if (i39 < 0) {
                    p52.v.B3();
                    throw null;
                }
                f26.b bVar2 = (f26.b) next;
                if (i39 > 0) {
                    bfVar.CD(1550465406);
                    j93.b3 b3Var2 = j93.b4.B;
                    f07.x.B(1.0f, 384, 2, j93.b4.B(bfVar).DH, bfVar, null);
                } else {
                    bfVar.CD(819853641);
                }
                bfVar.Z(false);
                String strS = g35.f.S(bVar2.CF, bfVar);
                String strS2 = g35.f.S(bVar2.CG, bfVar);
                boolean z8 = bVar2 == bVar;
                boolean z10 = true;
                if (bVar2 != f26.b.CH) {
                    z10 = false;
                }
                K(((iC6 << 6) & 458752) | 1572864, bfVar, dn.H(wVar2, 1.0f), strS, strS2, (p69.b) g51.r.C(bfVar, g51.r.D(iC6, 32) | bfVar.J(bVar2.ordinal()), new bz(gVar, bVar2, (byte) 1)), z8, z10, z);
                i39 = i100;
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3((Object) bVar, (Object) gVar, (Object) wVar2, z, i, (byte) 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    public static final void M(f26.b bVar, p69.g gVar, String str, c68.b1 b1Var, p69.b bVar2, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1232197932);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(bVar.ordinal()) ? 4 : 2) | i;
        }
        int iGJ = g51.d.GJ(bfVar, bVar2, i, g51.d.HF(bfVar, b1Var, i, g51.d.BB(bfVar, str, i, g51.d.G7(bfVar, gVar, i, i24))));
        if (g51.d.J8(bfVar, iGJ)) {
            if ((iGJ & 7168) != 2048) {
                z = false;
                if ((iGJ & 4096) != 0 && bfVar.N(b1Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            f07.bs.F((p69.g) g51.r.C(bfVar, z, new cq(b1Var, (byte) 12)), bfVar);
            g6 g6VarC4 = f93.h.C4(null, null, null, false, null, false, null, null, null, null, null, bVar2, bfVar, 196608, (iGJ >> 6) & 896, 4063);
            gk.C(g6VarC4, str, null, null, null, 0, null, null, dv.B6(g6VarC4, (p69.g) g51.r.C(bfVar, false, new b4((byte) 8)), bfVar, 56), null, null, null, null, false, false, null, 0.0f, false, null, i9.k.G(-716625671, new f19.bp(bVar, gVar, g6VarC4, (byte) 13), bfVar), bfVar, ((iGJ >> 3) & 112) | 8, 805306368, 524028);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f13.bw((Object) bVar, gVar, (Object) str, (Object) b1Var, (Object) bVar2, i, (byte) 18);
        }
    }

    public static final void N(f26.b bVar, p69.g gVar, fw fwVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-671554835);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(bVar.ordinal()) ? 4 : 2) | i;
        }
        int iBB = g51.d.BB(bfVar, fwVar, i, g51.d.G7(bfVar, gVar, i, i24));
        if (g51.d.JF(bfVar, iBB)) {
            h01.bk.BB(new h15.g(null, f26.b.CN), fwVar, null, null, null, null, null, false, null, null, false, null, i9.k.G(1279562985, new e07.m((Object) bVar, fwVar, gVar, (byte) 4), bfVar), bfVar, (iBB >> 3) & 112, 384, 4092);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f19.c0(bVar, gVar, fwVar, i, (byte) 18);
        }
    }

    public static final void P(f26.b bVar, p69.g gVar, String str, boolean z, p69.b bVar2, c68.b1 b1Var, h9.m mVar, int i) {
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1787992776);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.J(bVar.ordinal()) ? 4 : 2) | i;
        }
        int iHN = g51.d.HN(bfVar, b1Var, i, 32, g51.d.GL(bfVar, bVar2, i, 32, g51.d.BV(bfVar, z, i, g51.d.BB(bfVar, str, i, g51.d.G7(bfVar, gVar, i, i39)))));
        if (g51.d.J5(bfVar, iHN)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                i24 = iHN & (-458753);
            } else {
                bfVar.C4();
                i24 = iHN & (-458753);
            }
            bfVar.B0();
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            jh jhVarB = k51.b4.BJ(bfVar).B(bfVar, 0);
            hp hpVarB = hs.B(bfVar);
            String strS = g35.f.S(bVar.CF, bfVar);
            float f = h13.q.B;
            h12.r.M(str, (p69.b) g51.r.C(bfVar, g51.r.D(i24, 16384) | bfVar.N(hpVarB), new c0(bVar2, hpVarB, c6Var)), hs.D(h12.r.V(k0.l.D(dn.H(j6.s.CF, 1.0f), h12.c.J(bfVar)), h12.c.J(bfVar), bfVar).TS(jhVarB.B()), hpVarB, Boolean.TRUE), strS, null, z, null, null, true, null, null, null, h13.q.C(16.0f, 16.0f, 10), null, bfVar, ((i24 >> 6) & 14) | 100663296 | ((i24 << 6) & 458752), 0, 11984);
            if (((Boolean) c6Var.getValue()).booleanValue()) {
                bfVar.CD(93041829);
                M(bVar, gVar, str, b1Var, (p69.b) g51.r.C(bfVar, bfVar.L(jhVarB), new b7(jhVarB, c6Var, (byte) 1)), bfVar, i24 & 1022);
                bfVar.Z(false);
            } else {
                bfVar.CD(93323402);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f19.bf(bVar, gVar, str, z, bVar2, b1Var, i);
        }
    }

    public static final void Q(k41.c cVar, p69.b bVar, p69.b bVar2, boolean z, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-203175856);
        if (g51.d.J8(bfVar, g51.d.CN(bfVar, wVar, i, 0, g51.d.BV(bfVar, z, i, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, cVar, i, i))))))) {
            dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            h11.b1.C(k56.b.BB(wVar, dlVarB0), null, i9.k.G(2117377259, new bl(cVar, (byte) 1), bfVar), null, null, null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(-2134474538, new d52.c((Object) dlVarB0, z, bVar, (p51.d) bVar2, (byte) 24), bfVar), bfVar, 384, 3072, 8186);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bl1((Object) cVar, (Object) bVar, (Object) bVar2, z, (Object) wVar, i, (byte) 13);
        }
    }

    public static final void R(boolean z, h9.m mVar, int i) {
        long j;
        long jBW;
        long j30;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1307427649);
        if (g51.d.J9(bfVar, g51.d.G(bfVar, z, i, i))) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140683, bfVar);
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.V;
            if (z) {
                bfVar.CD(-1987439277);
                j = j93.b4.B(bfVar).G;
            } else {
                bfVar.CD(-1987437896);
                j = j93.b4.B(bfVar).CZ;
            }
            bfVar.Z(false);
            if (z) {
                bfVar.CD(-1987433077);
                jBW = j93.b4.B(bfVar).B.BW();
            } else {
                bfVar.CD(-1987431944);
                jBW = j93.b4.B(bfVar).CZ;
            }
            bfVar.Z(false);
            j6.w wVarM = d5.t.M(j6.s.CF, 0.0f, jBW, f3.n.C(6.0f));
            if (z) {
                bfVar.CD(-1987427053);
                j30 = j93.b4.B(bfVar).K;
                bfVar.Z(false);
            } else {
                bfVar.CD(-1987426100);
                bfVar.Z(false);
                j30 = 0;
            }
            kt.C(strS, e4.q.B7(d5.t.K(wVarM, j30, f3.n.C(6.0f)), 6.0f, 2.0f), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131064);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d9(z, i, (byte) 16);
        }
    }

    public static final h14.d9 S(Object obj, Object obj2, h3 h3Var, f26.d dVar, f34.v vVar, kq kqVar, p69.g gVar, p69.b bVar, p69.b bVar2, boolean z, c68.b1 b1Var, p69.b bVar3, h9.m mVar, int i, int i24) {
        if ((i24 & 2048) != 0) {
            bVar3 = (p69.b) g51.r.C(mVar, false, new db((byte) 26));
        }
        int i39 = (i & 7168) ^ 3072;
        boolean z8 = true;
        if ((i39 <= 2048 || !((h9.bf) mVar).L(dVar)) && (i & 3072) != 2048) {
            z8 = false;
        }
        int i100 = 0;
        Class cls = null;
        int i101 = 0;
        p69.b bVar4 = (p69.b) ((p70.m) g51.r.C(mVar, z8, new dp(i100, dVar, cls, "", "72de3321281e", i101, (byte) 6)));
        boolean z10 = true;
        if ((i39 <= 2048 || !((h9.bf) mVar).L(dVar)) && (i & 3072) != 2048) {
            z10 = false;
        }
        p69.b bVar5 = bVar3;
        d5 d5VarBK = dv.BK(h3Var, obj, bVar4, (p69.b) ((p70.m) g51.r.C(mVar, z10, new dp(i100, dVar, cls, "", "7b27ef3fb9bb", i101, (byte) 7))), bVar5, mVar, ((i & 8) << 3) | ((i >> 6) & 14) | 8 | ((i << 3) & 112), 0);
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140680, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(d5VarBK);
        boolean z11 = true;
        if ((i39 <= 2048 || !bfVar.L(dVar)) && (i & 3072) != 2048) {
            z11 = false;
        }
        return new h14.d9(strS, 0, null, null, null, null, null, false, true, false, (p69.b) g51.r.C(mVar, z11 | zL, new k2(d5VarBK, dVar, (byte) 12)), true, null, null, true, i9.k.G(412857072, new x6((Object) d5VarBK, (Object) bVar, z, (Object) h3Var, (Object) vVar, (Object) gVar, (Object) kqVar, (Object) dVar, obj2, (Object) bVar2, (Object) b1Var, obj, (byte) 3), mVar), 124542);
    }

    public static final h14.d9 T(Object obj, h3 h3Var, f26.d dVar, c68.b1 b1Var, p69.b bVar, p69.b bVar2, h9.m mVar, int i, int i24) {
        byte b = 0;
        if ((i24 & 16) != 0) {
            bVar = (p69.b) g51.r.C(mVar, false, new db((byte) 26));
        }
        if ((i24 & 32) != 0) {
            bVar2 = (p69.b) g51.r.C(mVar, false, new f19.c2((byte) 22));
        }
        f26.f fVar = dVar != null ? dVar.D : null;
        int i39 = (i & 896) ^ 384;
        boolean z = true;
        if ((i39 <= 256 || !((h9.bf) mVar).L(dVar)) && (i & 384) != 256) {
            z = false;
        }
        p69.b bVar3 = (p69.b) g51.r.C(mVar, z, new m(dVar, b));
        boolean z8 = true;
        if ((i39 <= 256 || !((h9.bf) mVar).L(dVar)) && (i & 384) != 256) {
            z8 = false;
        }
        p69.b bVar4 = (p69.b) g51.r.C(mVar, z8, new m(dVar, (byte) 1));
        boolean z10 = true;
        if ((i39 <= 256 || !((h9.bf) mVar).L(dVar)) && (i & 384) != 256) {
            z10 = false;
        }
        boolean z11 = true;
        if ((((458752 & i) ^ 196608) <= 131072 || !((h9.bf) mVar).L(bVar2)) && (i & 196608) != 131072) {
            z11 = false;
        }
        p69.b bVar5 = (p69.b) g51.r.C(mVar, z11 | z10, new n(dVar, bVar2, (byte) 0));
        int i100 = i << 9;
        return Z(obj, h3Var, fVar, bVar3, bVar4, bVar5, b1Var, bVar, mVar, (i & 14) | 64 | (i & 112) | (3670016 & i100) | (i100 & 29360128), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final h14.d9 V(Object obj, Object obj2, String str, f34.b3 b3Var, h3 h3Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1293358366);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h3Var.B0(obj2);
            bfVar.CQ(objBV);
        }
        l01.bd bdVar = (l01.bd) objBV;
        if (bdVar == null) {
            bfVar.Z(false);
            return null;
        }
        int i24 = i >> 9;
        int i39 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        f26.b4 b4VarBZ = f07.bv.BZ(b3Var, str, bdVar, bfVar, (i24 & 14) | ((i >> 3) & 112), 0);
        f26.r rVarP1 = b4VarBZ.P1();
        f26.n nVar = rVarP1 instanceof f26.n ? (f26.n) rVarP1 : null;
        f26.f fVar = nVar != null ? nVar.C : null;
        f17.f fVar2 = new f17.f(b4VarBZ, f26.b4.class, "hasUnsavedChanges", "getHasUnsavedChanges$Claude_code_onboarding_ui()Z", i39, (byte) 6);
        c68.b8 b8Var = b4VarBZ.CM;
        int i100 = 0;
        p69.b bVar = (p69.b) g51.r.C(bfVar, bfVar.N(b8Var), new b49(objArr2 == true ? 1 : 0, b8Var, "5c317179136f", i100, (byte) 21));
        c68.b8 b8Var2 = b4VarBZ.CM;
        h14.d9 d9VarZ = Z(obj, h3Var, fVar, fVar2, bVar, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(b8Var2), new dp(0, b8Var2, objArr == true ? 1 : 0, "", "52a49c439167", i100, (byte) 14))), null, null, bfVar, (i24 & 112) | (i & 14) | 64, 192);
        bfVar.Z(false);
        return d9VarZ;
    }

    public static final h14.d9 W(Object obj, String str, f34.b3 b3Var, h3 h3Var, p69.g gVar, Object obj2, h9.m mVar, int i) {
        g2 g2Var;
        h9.bf bfVar = (h9.bf) mVar;
        p69.b bVar = (p69.b) bfVar.Q(j93.br.C);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = (Boolean) bVar.invoke();
            objBV.getClass();
            bfVar.CQ(objBV);
        }
        boolean zBooleanValue = ((Boolean) objBV).booleanValue();
        f26.b4 b4VarBZ = f07.bv.BZ(b3Var, str, null, bfVar, ((i >> 6) & 14) | (i & 112), 4);
        c68.b8 b8Var = b4VarBZ.CM;
        int i24 = 0;
        p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.N(b8Var), new b49(i24, b8Var, "5c317179136f", 0, (byte) 22));
        c68.b8 b8Var2 = b4VarBZ.CM;
        d5 d5VarBK = dv.BK(h3Var, obj, bVar2, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(b8Var2), new dp(i24, b8Var2, null, "", "52a49c439167", 0, (byte) 15))), null, bfVar, ((i << 3) & 112) | ((i & 8) << 3) | ((i >> 9) & 14) | 8, 16);
        f26.r rVarP1 = b4VarBZ.P1();
        f26.n nVar = rVarP1 instanceof f26.n ? (f26.n) rVarP1 : null;
        String strQ = null;
        if (nVar != null && (g2Var = nVar.B) != null) {
            if (!g2Var.F) {
                g2Var = null;
            }
            if (g2Var != null) {
                strQ = g2Var.G.B;
            }
        }
        if (strQ == null) {
            strQ = d37.b5.Q(bfVar, 1811550579, R.string._0_resource_name_obfuscated_res_0x7f14056d, bfVar, false);
        } else {
            bfVar.CD(1811549928);
            bfVar.Z(false);
        }
        return new h14.d9(strQ, 0, null, null, null, null, null, false, true, false, (p69.b) g51.r.C(bfVar, bfVar.L(d5VarBK) | bfVar.L(b4VarBZ), new k2(d5VarBK, b4VarBZ, (byte) 15)), zBooleanValue, null, null, true, i9.k.G(-1144356959, new d72.s((Object) d5VarBK, (Object) h3Var, obj2, (Object) b4VarBZ, obj, (Object) gVar, zBooleanValue, (byte) 11), bfVar), 124542);
    }

    public static final boolean X(h9.m mVar) {
        boolean zM;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-36250934);
        if (k67.bc_.P(bfVar)) {
            bfVar.CD(-477406689);
            zM = k67.bc_.M(bfVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1914726157);
            bfVar.Z(false);
            zM = true;
        }
        if (zM) {
            bfVar.Z(false);
            return false;
        }
        o6.d dVar = (o6.d) bfVar.Q(cm.H);
        WeakHashMap weakHashMap = f4.B4;
        e4.ds dsVar = new e4.ds(cx.F(bfVar).D, k67.bc_.W(bfVar));
        boolean zL = bfVar.L(dsVar) | bfVar.L(dVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = h9.dl.C(new k2(dsVar, dVar, (byte) 16));
            bfVar.CQ(objBV);
        }
        boolean zBooleanValue = ((Boolean) ((h9.dq) objBV).getValue()).booleanValue();
        bfVar.Z(false);
        return zBooleanValue;
    }

    public static final h14.d9 Z(Object obj, h3 h3Var, f26.f fVar, p69.b bVar, p69.b bVar2, p69.b bVar3, c68.b1 b1Var, p69.b bVar4, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-203091552);
        if ((i24 & 64) != 0) {
            b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
        }
        byte b = 0;
        if ((i24 & 128) != 0) {
            bVar4 = (p69.b) g51.r.C(bfVar, false, new db((byte) 26));
        }
        if (fVar == null) {
            bfVar.CD(1308860234);
            boolean z = true;
            if ((((i & 112) ^ 48) <= 32 || !bfVar.N(h3Var)) && (i & 48) != 32) {
                z = false;
            }
            boolean z8 = true;
            if ((((i & 14) ^ 6) <= 4 || !bfVar.N(obj)) && (i & 6) != 4) {
                z8 = false;
            }
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, z8 | z, new c1(h3Var, obj, b)));
            bfVar.Z(false);
            bfVar.Z(false);
            return null;
        }
        bfVar.CD(1308944802);
        bfVar.Z(false);
        c68.b1 b1Var2 = b1Var;
        boolean z10 = true;
        if ((((3670016 & i) ^ 1572864) <= 1048576 || !bfVar.N(b1Var2)) && (i & 1572864) != 1048576) {
            z10 = false;
        }
        f07.bs.F((p69.g) g51.r.C(bfVar, z10, new cq(b1Var2, (byte) 13)), bfVar);
        int i39 = i >> 6;
        p69.b bVar5 = bVar4;
        d5 d5VarBK = dv.BK(h3Var, obj, bVar2, bVar3, bVar5, bfVar, ((i & 8) << 3) | ((i >> 3) & 14) | 8 | ((i << 3) & 112) | (i39 & 896) | (i39 & 7168) | ((i >> 9) & 57344), 0);
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140574, bfVar);
        boolean zL = bfVar.L(d5VarBK);
        boolean z11 = true;
        if ((((i & 7168) ^ 3072) <= 2048 || !bfVar.L(bVar)) && (i & 3072) != 2048) {
            z11 = false;
        }
        h14.d9 d9Var = new h14.d9(strS, 0, null, null, null, null, null, false, false, false, (p69.b) g51.r.C(bfVar, z11 | zL, new k2(d5VarBK, bVar, (byte) 17)), true, null, null, false, i9.k.G(795665917, new j4((Object) d5VarBK, (Object) fVar, (Object) h3Var, obj, (byte) 15), bfVar), 255870);
        bfVar.Z(false);
        return d9Var;
    }
}
