package com.anthropic.claude.code.remote.devices;

import c70.kq;
import com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination;
import d2.fn;
import d37.db;
import d44.dl;
import d44.fb;
import d51.bx;
import d54.bd4;
import d54.qf;
import d72.jp;
import d98.bf4;
import d98.x1;
import d99.bd;
import e33.b0;
import e4.b5;
import e4.cj;
import e4.cz;
import e4.d3;
import e4.dc;
import e4.dn;
import e4.q;
import f04.ff;
import f16.c07;
import f16.c28;
import f16.c51;
import f16.cd6;
import f16.db3;
import f19.c0;
import f19.c1;
import f19.d4;
import f19.fs;
import f19.gl;
import f19.h7;
import f19.hm;
import f19.k2;
import f19.k9;
import f20.bh;
import f20.bl;
import f25.br;
import f34.rj;
import f34.ss;
import f34.st;
import f34.sv;
import f34.v;
import f36.vw;
import g51.r;
import g86.b6;
import g86.cb;
import g86.cl;
import g94.p;
import h0.ct;
import h0.kt;
import h01.bm;
import h01.bv;
import h13.t;
import h14.dq;
import h14.dv;
import h14.fw;
import h14.g1;
import h14.gz;
import h14.h3;
import h14.h9;
import h9.bf;
import h9.c6;
import h9.cf;
import h9.m;
import i36.bj;
import i9.k;
import j18.cj9;
import j18.tl;
import j6.l;
import j6.s;
import j6.w;
import j93.b3;
import j93.b4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import k3.b1;
import k56.cr;
import k67.bc_;
import m4.cm;
import n1.x;
import n4.bs;
import o6.h;
import org.chromium.net.R;
import p52.b2;
import p69.g;
import p69.j;
import p70.b8;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final d3 B = q.C(0.0f, 0.0f, 3);

    public static final void B(int i, int i24, m mVar, w wVar, String str, j jVar) {
        w wVarM;
        bf bfVar = (bf) mVar;
        bfVar.CG(1503973378);
        int iGD = g51.d.GD(bfVar, jVar, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iGD)) {
            if ((i24 & 2) != 0) {
                wVar = s.CF;
            }
            if ((i24 & 4) != 0) {
                jVar = null;
            }
            boolean z = jVar != null;
            l lVar = j6.c.JZ;
            if (z) {
                bfVar.CD(-227668867);
                w wVarH = dn.H(wVar, 1.0f);
                b6 b6Var = b6.H;
                wVarM = dn.M(wVarH, ((h) ct.N(b6Var.C(bfVar), new h(b6Var.G))).CF, 0.0f, 2);
                bfVar.Z(false);
            } else {
                bfVar.CD(-227505280);
                bfVar.Z(false);
                wVarM = wVar;
            }
            g51.h.B(bfVar, wVarM, dc.B(q.B, lVar, bfVar, 48));
            b3 b3Var = b4.B;
            bs bsVar = b4.D(bfVar).W.B.R;
            long jBQ = b4.B(bfVar).B.BQ();
            cj cjVar = new cj(1.0f, z);
            float f = h12.c.F;
            kt.C(str, x.C(q.BB(q.BB(cjVar, f, 0.0f, z ? 8.0f : f, 0.0f, 10), 0.0f, 0.0f, 0.0f, z ? 0.0f : 8.0f, 7), false, (g) r.C(bfVar, false, new k9((byte) 10))), jBQ, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, iGD & 14, 0, 131064);
            if (jVar == null) {
                bfVar.CD(105377811);
                bfVar.Z(false);
            } else {
                bfVar.CD(1943061934);
                ct.B1((iGD >> 6) & 14, jVar, bfVar, false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cd6(str, wVar, jVar, i, i24, (byte) 1);
        }
    }

    public static final void C(sv svVar, String str, boolean z, int i, p69.b bVar, w wVar, p69.b bVar2, m mVar, int i24) {
        g98.d dVarCL;
        bf bfVar = (bf) mVar;
        bfVar.CG(1460339023);
        int iBC = g51.d.BC(bfVar, z, i24, g51.d.V(bfVar, str, i24, g51.d.H4(bfVar, svVar, i24, i24)));
        if ((i24 & 3072) == 0) {
            iBC |= bfVar.J(fn.X(i)) ? 2048 : 1024;
        }
        int iGS = g51.d.GS(bfVar, bVar2, i24, 0, g51.d.D5(bfVar, wVar, i24, 0, g51.d.GJ(bfVar, bVar, i24, iBC)));
        if (g51.d.JD(bfVar, iGS)) {
            boolean z8 = svVar instanceof ss;
            String strP = null;
            if (z8) {
                bfVar.CD(1236410079);
                ss ssVar = (ss) svVar;
                if (ssVar.B.B.ordinal() != 1) {
                    bfVar.CD(1236600046);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1068492681);
                    strP = g35.f.S(vw.CN(ssVar.B.B), bfVar);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(1236691745);
                Integer num = ((st) svVar).B.D;
                if (num == null) {
                    bfVar.CD(1236691744);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1236691745);
                    int iIntValue = num.intValue();
                    strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120044, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, bfVar);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            if (str == null || strP == null) {
                bfVar.CD(1236962809);
                bfVar.Z(false);
                if (str != null) {
                    strP = str;
                }
            } else {
                bfVar.CD(1236846187);
                strP = str + g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1408a6, bfVar) + strP;
                bfVar.Z(false);
            }
            if (z8) {
                dVarCL = vw.CL(((ss) svVar).B);
            } else {
                dVarCL = g98.d.F.HD;
            }
            l lVar = j6.c.JZ;
            e4.m mVar2 = new e4.m(12.0f, true, new f62.bs((byte) 9));
            w wVarG = t.G(dn.H(wVar, 1.0f), h12.c.N(i, bfVar, ((iGS >> 9) & 14) | 48), 0.0f);
            float f = h13.q.B;
            g51.h.B(bfVar, q.B5(cr.C1(t.J(dn.M(wVarG, h13.q.F(bfVar), 0.0f, 2), null, bfVar, 0, 3), z, false, new n1.r(3), null, bVar, 10), h12.c.F(bfVar)), dc.B(mVar2, lVar, bfVar, 54));
            b3 b3Var = b4.B;
            int i39 = iGS >> 6;
            g98.j.D(dVarCL, null, null, g98.l.CH, h13.j.J(z, b4.B(bfVar).D4, bfVar), bfVar, 3120, 4);
            g51.h.B(bfVar, new cj(1.0f, true), b5.B(q.D, j6.c.K1, bfVar, 0));
            kt.C(W(svVar), null, h13.j.J(z, b4.B(bfVar).B.DR(), bfVar), null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, h13.j.K(z, bfVar), bfVar, 0, 24960, 110586);
            if (strP != null) {
                bfVar.CD(-1153720379);
                kt.C(strP, null, h13.j.J(z, b4.B(bfVar).D4, bfVar), null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, b4.D(bfVar).W.B.R, bfVar, 0, 24960, 110586);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1153533511);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            if (bVar2 != null) {
                bfVar.CD(-1314251641);
                cb.B(g98.d.F.JF, g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140495, new Object[]{W(svVar)}, bfVar), null, false, false, b6.H, new g86.bf(new b1(b4.B(bfVar).D4), null, 2), null, null, null, null, null, false, null, bVar2, bfVar, 196608, i39 & 57344, 16284);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1313874929);
                bfVar.Z(false);
            }
            s sVar = s.CF;
            if (z) {
                bfVar.CD(-1313591000);
                g98.j.D(g98.d.F.C9, null, dn.X(sVar, h13.q.L(0.0f, bfVar, 48, 1)), null, h13.q.M(b4.B(bfVar).X, bfVar), bfVar, 48, 8);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1313319688);
                q.F(dn.X(sVar, h13.q.L(0.0f, bfVar, 48, 1)), bfVar);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b0(svVar, str, z, i, bVar, wVar, bVar2, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0092  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x0118  */
    /* JADX WARN: Code duplicated, block: B:47:0x0128  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.List] */
    public static final void D(List list, List list2, String str, Map map, g gVar, p69.b bVar, fw fwVar, w wVar, boolean z, g gVar2, m mVar, int i) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        bf bfVar = (bf) mVar;
        bfVar.CG(-424233364);
        int iH3 = g51.d.H3(bfVar, gVar2, i, 128, g51.d.FN(bfVar, z, i, 128, g51.d.F4(bfVar, wVar, i, 128, g51.d.DB(bfVar, fwVar, i, g51.d.GM(bfVar, bVar, i, g51.d.GJ(bfVar, gVar, i, g51.d.HF(bfVar, map, i, g51.d.BB(bfVar, str, i, g51.d.H7(bfVar, list2, i, g51.d.H4(bfVar, list, i, i))))))))));
        if (g51.d.J4(bfVar, iH3)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            c6 c6Var2 = (c6) objBV2;
            boolean zBooleanValue = ((Boolean) c6Var.getValue()).booleanValue();
            int i24 = iH3 & 14;
            if (i24 != 4) {
                z8 = false;
                if ((iH3 & 8) != 0 && bfVar.L(list)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            int i39 = iH3 & 7168;
            if (i39 != 2048) {
                z10 = false;
                if ((iH3 & 4096) != 0 && bfVar.L(map)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean zD = r.D(iH3, 256) | z10 | z8 | bfVar.M(zBooleanValue);
            Object objBV3 = bfVar.BV();
            if (zD || objBV3 == bsVar) {
                ?? arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new ss((tl) it.next()));
                }
                if (map != null) {
                    arrayList = b2.DD(arrayList, new f20.b(map, (byte) 0));
                }
                objBV3 = bl.BX(arrayList, str, ((Boolean) c6Var.getValue()).booleanValue());
                bfVar.CQ(objBV3);
            }
            f20.d dVar = (f20.d) objBV3;
            boolean zBooleanValue2 = ((Boolean) c6Var2.getValue()).booleanValue();
            int i100 = iH3 & 112;
            if (i100 != 32) {
                z11 = false;
                if ((iH3 & 64) != 0 && bfVar.L(list2)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            if (i39 != 2048) {
                z12 = false;
                if ((iH3 & 4096) != 0 && bfVar.L(map)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            boolean zD2 = r.D(iH3, 256) | z12 | z11 | bfVar.M(zBooleanValue2);
            Object objBV4 = bfVar.BV();
            if (zD2 || objBV4 == bsVar) {
                ?? arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new st((cj9) it2.next()));
                }
                if (map != null) {
                    arrayList2 = b2.DD(arrayList2, new f20.b(map, (byte) 0));
                }
                objBV4 = bl.BX(arrayList2, str, ((Boolean) c6Var2.getValue()).booleanValue());
                bfVar.CQ(objBV4);
            }
            f20.d dVar2 = (f20.d) objBV4;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140494, bfVar);
            d3 d3VarD = q.D(0.0f, fwVar.D, 0.0f, fwVar.C, 5);
            wVar = s.CF;
            w wVarB9 = bm.B9(f2.d.D(dn.H(wVar, 1.0f)), false, bfVar, 1);
            if (i24 != 4) {
                z13 = false;
                if ((iH3 & 8) != 0 && bfVar.N(list)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            boolean zN = bfVar.N(dVar) | bfVar.L(strS) | z13 | r.D(iH3, 131072) | r.D(iH3, 256);
            if (i39 != 2048) {
                z14 = false;
                if ((iH3 & 4096) != 0 && bfVar.N(map)) {
                    z14 = true;
                }
            } else {
                z14 = true;
            }
            boolean zD3 = zN | z14 | r.D(iH3, 536887296);
            boolean z15 = true;
            if (i100 != 32 && ((iH3 & 64) == 0 || !bfVar.N(list2))) {
                z15 = false;
            }
            dv.F(wVarB9, null, d3VarD, null, null, 0, 0, (g) r.C(bfVar, bfVar.N(dVar2) | zD3 | z15 | r.D(iH3, 67108864), new gl(list, dVar, str, map, gVar, gVar2, bVar, list2, dVar2, z, strS, c6Var, c6Var2)), bfVar, 0, 122);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new x1(list, list2, str, map, gVar, bVar, fwVar, wVar, z, gVar2, i);
        }
    }

    public static final void F(p69.b bVar, cz czVar, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1580392647);
        int iBN = g51.d.BN(bfVar, wVar, i, 4, g51.d.V(bfVar, czVar, i, g51.d.G5(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            wVar = s.CF;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140494, bfVar);
            w wVarB8 = q.B8(q.B5(dn.H(wVar, 1.0f), czVar), 0.0f, 8.0f, 1);
            i9.d dVar = bl.K;
            if (dVar == null) {
                dVar = new i9.d(-885990647, new h7((byte) 11), false);
                bl.K = dVar;
            }
            g86.w.C(strS, wVarB8, false, dVar, null, null, null, null, null, 0, null, null, null, bVar, bfVar, 3072, (iBN << 9) & 7168, 8180);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c0(bVar, czVar, wVar, i, (byte) 11);
        }
    }

    public static final void G(fw fwVar, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1101912224);
        if (g51.d.J6(bfVar, g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, fwVar, i, i)))) {
            g32.s.D(bfVar, 0);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14049b, bfVar);
            h02.m.B(x.C(dn.B8(q.BB(dn.H(wVar, 1.0f), 0.0f, 64.0f, 0.0f, fwVar.C + 64.0f + 0.0f, 5), j6.c.CK, 2), false, (g) r.C(bfVar, bfVar.L(strS), new c07(strS, (byte) 24))), h02.s.CN, 0L, false, false, bfVar, 48, 28);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hm(fwVar, wVar, i, (byte) 6);
        }
    }

    public static final void H(p69.b bVar, fw fwVar, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(59792687);
        if (g51.d.JF(bfVar, g51.d.BN(bfVar, wVar, i, 4, g51.d.V(bfVar, fwVar, i, g51.d.G5(bfVar, bVar, i, i))))) {
            fw fwVarB = fw.B(fwVar, fwVar.C + 16.0f + 0.0f, 0.0f, 29);
            wVar = s.CF;
            dv.G(dn.H(wVar, 1.0f), null, fwVarB.C, false, 0.0f, false, k.G(-1150641796, new fs(bVar, fwVarB, (byte) 12), bfVar), bfVar, 1572864, 58);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c0(bVar, fwVar, wVar, i, (byte) 12);
        }
    }

    public static final void J(int i, m mVar, w wVar, String str, p69.b bVar) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-2091393160);
        byte b = 0;
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            int i24 = iBN << 3;
            p69.b bVarB2 = k61.w.B2(false, str, bVar, bfVar, (i24 & 896) | (i24 & 112) | 6);
            boolean zP = bc_.P(bfVar);
            i9.d dVar = null;
            byte b44 = 12;
            if (!zP && (dVar = bl.J) == null) {
                dVar = new i9.d(359893229, new h7(b44), false);
                bl.J = dVar;
            }
            p.C(dVar, k.G(583102364, new f20.m(str, b), bfVar), V(dn.H(wVar, 1.0f), zP ? 12.0f : 24.0f, bfVar, 0), null, null, null, k.G(422667447, new e88.c(bVarB2, b44), bfVar), bfVar, 1572912, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new qf(str, bVar, wVar, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x00cb  */
    public static final void K(sv svVar, g gVar, cz czVar, w wVar, m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1608234090);
        int iC5 = g51.d.C5(bfVar, wVar, i, 8, g51.d.BB(bfVar, czVar, i, g51.d.G7(bfVar, gVar, i, g51.d.H4(bfVar, svVar, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            wVar = s.CF;
            g51.h.B(bfVar, q.B8(q.B5(dn.H(wVar, 1.0f), czVar), 0.0f, 8.0f, 1), b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1404a5, new Object[]{W(svVar)}, bfVar);
            b3 b3Var = b4.B;
            bs bsVar = b4.D(bfVar).W.B.R;
            bv.F(strT, 5, dn.H(wVar, 1.0f), b4.B(bfVar).D4, new o5.m(3), false, 1, bsVar, null, bfVar, 1573296, 288);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1417c9, bfVar);
            w wVarH = dn.H(wVar, 1.0f);
            i9.d dVar = bl.L;
            if (dVar == null) {
                dVar = new i9.d(-1426604194, new h7((byte) 10), false);
                bl.L = dVar;
            }
            boolean zD = r.D(iC5, 32);
            if ((iC5 & 14) != 4) {
                z = false;
                if ((iC5 & 8) != 0 && bfVar.N(svVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            g86.w.C(strS, wVarH, false, dVar, null, null, null, null, null, 0, null, null, null, (p69.b) r.C(bfVar, z | zD, new k2(gVar, svVar, (byte) 4)), bfVar, 3120, 0, 8180);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d4(svVar, gVar, czVar, wVar, i, (byte) 9);
        }
    }

    public static final void L(boolean z, fw fwVar, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-340756282);
        if (g51.d.JF(bfVar, g51.d.BN(bfVar, wVar, i, 4, g51.d.V(bfVar, fwVar, i, g51.d.G(bfVar, z, i, i))))) {
            j6.k kVar = j6.c.K2;
            e4.m mVar2 = new e4.m(4.0f, true, new f62.bs((byte) 9));
            wVar = s.CF;
            g51.h.B(bfVar, V(q.BB(q.B5(dn.H(wVar, 1.0f), fwVar.B), 0.0f, fwVar.D, 0.0f, fwVar.C, 5), 0.0f, bfVar, 1), b5.B(mVar2, kVar, bfVar, 54));
            g98.d dVar = g98.d.F.CL;
            b3 b3Var = b4.B;
            g98.j.D(dVar, null, null, null, b4.B(bfVar).D4, bfVar, 48, 12);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14049e, bfVar);
            bs bsVar = b4.D(bfVar).W.B.N;
            kt.C(strS, q.BB(wVar, 0.0f, 4.0f, 0.0f, 0.0f, 13), b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, bsVar, bfVar, 48, 0, 130040);
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f14049d;
            if (z) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f1405c4;
            }
            kt.C(g35.f.S(i24, bfVar), null, b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, b4.D(bfVar).W.B.R, bfVar, 0, 0, 130042);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f20.k(z, fwVar, wVar, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0080  */
    public static final void M(String str, List list, boolean z, p69.b bVar, p69.b bVar2, i9.d dVar, fw fwVar, w wVar, m mVar, int i) {
        boolean z8;
        boolean z10;
        bf bfVar = (bf) mVar;
        bfVar.CG(-551472270);
        int iF4 = g51.d.F4(bfVar, wVar, i, 128, g51.d.DB(bfVar, fwVar, i, g51.d.GM(bfVar, dVar, i, g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, bVar, i, g51.d.BC(bfVar, z, i, g51.d.H7(bfVar, list, i, g51.d.F(bfVar, str, i, i))))))));
        if (g51.d.JB(bfVar, iF4)) {
            d3 d3VarD = q.D(0.0f, fwVar.D, 0.0f, fwVar.C, 5);
            wVar = s.CF;
            w wVarH = dn.H(wVar, 1.0f);
            if (list != null && list.isEmpty()) {
                z8 = z ? false : true;
            }
            w wVarB9 = bm.B9(wVarH, z8, bfVar, 0);
            boolean zD = r.D(iF4, 1048580) | r.D(iF4, 16384);
            if ((iF4 & 112) != 32) {
                z10 = false;
                if ((iF4 & 64) != 0 && bfVar.N(list)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            dv.F(wVarB9, null, d3VarD, null, null, 0, 0, (g) r.C(bfVar, r.D(iF4, 2304) | z10 | zD | r.D(iF4, 131072), new d77.bm(list, fwVar, str, bVar2, z, bVar, dVar, (byte) 4)), bfVar, 0, 122);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dl(str, list, z, bVar, bVar2, dVar, fwVar, wVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:102:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:105:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:107:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:111:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:115:0x02de  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:123:0x0302  */
    /* JADX WARN: Code duplicated, block: B:124:0x0308  */
    /* JADX WARN: Code duplicated, block: B:128:0x0316  */
    /* JADX WARN: Code duplicated, block: B:130:0x0319  */
    /* JADX WARN: Code duplicated, block: B:132:0x031c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0325  */
    /* JADX WARN: Code duplicated, block: B:136:0x032e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0335  */
    /* JADX WARN: Code duplicated, block: B:140:0x033e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0340  */
    /* JADX WARN: Code duplicated, block: B:143:0x0343  */
    /* JADX WARN: Code duplicated, block: B:14:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:151:0x035c  */
    /* JADX WARN: Code duplicated, block: B:165:0x02da A[EDGE_INSN: B:165:0x02da->B:113:0x02da BREAK  A[LOOP:0: B:109:0x02c4->B:166:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x02fe A[EDGE_INSN: B:167:0x02fe->B:121:0x02fe BREAK  A[LOOP:1: B:117:0x02e8->B:169:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:78:0x0240  */
    /* JADX WARN: Code duplicated, block: B:85:0x0265  */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x02bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:130:0x0319, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:134:0x0325, please report this as an issue */
    public static final void N(final List list, final List list2, final String str, final String str2, final cj9 cj9Var, final Map map, final int i, final LinkedHashSet linkedHashSet, final boolean z, final g gVar, final v vVar, final f34.b3 b3Var, final c68.b1 b1Var, final p69.b bVar, final g gVar2, final g gVar3, final g gVar4, final p69.b bVar2, final boolean z8, final tl tlVar, final i9.d dVar, m mVar, final int i24, final int i39, final int i100) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        String strP;
        sv svVar;
        ss ssVar;
        boolean z15;
        Iterator it;
        Object next;
        tl tlVar2;
        Iterator it2;
        Object next2;
        cj9 cj9Var2;
        sv ssVar2;
        cj9 cj9Var3;
        boolean z16;
        tl tlVar3;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1497514535);
        int iHM = g51.d.HM(bfVar, map, i24, g51.d.GJ(bfVar, cj9Var, i24, g51.d.BT(bfVar, str2, i24, g51.d.BB(bfVar, str, i24, g51.d.H7(bfVar, list2, i24, g51.d.H4(bfVar, list, i24, i24))))));
        if ((1572864 & i24) == 0) {
            iHM |= bfVar.J(fn.X(i)) ? 1048576 : 524288;
        }
        int iH1 = g51.d.H1(bfVar, gVar, i24, g51.d.FB(bfVar, z, i24, g51.d.HT(bfVar, linkedHashSet, i24, iHM)));
        int iH2 = g51.d.H1(bfVar, tlVar, i39, g51.d.FB(bfVar, z8, i39, g51.d.GT(bfVar, bVar2, i39, g51.d.GQ(bfVar, gVar4, i39, g51.d.GM(bfVar, gVar3, i39, g51.d.GJ(bfVar, gVar2, i39, g51.d.GF(bfVar, bVar, i39, g51.d.HB(bfVar, b1Var, i39, g51.d.V(bfVar, b3Var, i39, g51.d.H4(bfVar, vVar, i39, i39))))))))));
        int iG5 = g51.d.G5(bfVar, dVar, i100, i100);
        if ((iH1 & 306783379) == 306783378 && (iH2 & 306783379) == 306783378) {
            z10 = (iG5 & 3) != 2;
        }
        if (bfVar.C1(z10, iH1 & 1)) {
            CloudSessionsSheetDestination.Dismissed dismissed = CloudSessionsSheetDestination.Dismissed.INSTANCE;
            String strL = l01.b.L(b8.B(CloudSessionsSheetDestination.class));
            h9 h9Var = g1.G;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            Object obj = objBV;
            if (objBV == bsVar) {
                f20.s sVar = f20.s.CG;
                bfVar.CQ(sVar);
                obj = sVar;
            }
            g gVar5 = (g) obj;
            Object objBV2 = bfVar.BV();
            Object obj2 = objBV2;
            if (objBV2 == bsVar) {
                f20.t tVar = f20.t.CG;
                bfVar.CQ(tVar);
                obj2 = tVar;
            }
            p69.b bVar3 = (p69.b) obj2;
            Object objBV3 = bfVar.BV();
            Object obj3 = objBV3;
            if (objBV3 == bsVar) {
                f20.t tVar2 = f20.t.CH;
                bfVar.CQ(tVar2);
                obj3 = tVar2;
            }
            Object objBV4 = bfVar.BV();
            Object obj4 = objBV4;
            if (objBV4 == bsVar) {
                bf4 bf4Var = new bf4(dismissed, (byte) 17);
                bfVar.CQ(bf4Var);
                obj4 = bf4Var;
            }
            l08.j jVarBK = k28.b.BK(strL, true, null, null, dismissed, (p69.b) obj4, bfVar);
            bfVar.CD(132058069);
            bj.F(jVarBK, null, bfVar, 8, 2);
            bfVar.Z(false);
            h14.b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV5 = bfVar.BV();
            Object obj5 = objBV5;
            if (zN || objBV5 == bsVar) {
                d99.bc_ bc_Var = new d99.bc_(b4VarBM, jVarBK, dismissed, (byte) 11);
                bfVar.CQ(bc_Var);
                obj5 = bc_Var;
            }
            p69.b bVar4 = (p69.b) obj5;
            bfVar.CD(-437761250);
            g04.b.H(jVarBK, strL, bVar4, bfVar, 8);
            bfVar.Z(false);
            Object objBV6 = bfVar.BV();
            Object objM = objBV6;
            if (objBV6 == bsVar) {
                objM = ct.M(0, bfVar);
            }
            cf cfVar = (cf) objM;
            Object objBV7 = bfVar.BV();
            Object obj6 = objBV7;
            if (objBV7 == bsVar) {
                h9.cj cjVarBH = h9.j.BH(null);
                bfVar.CQ(cjVarBH);
                obj6 = cjVarBH;
            }
            c6 c6Var = (c6) obj6;
            boolean zL = bfVar.L(bVar4) | bfVar.L(null);
            Object objBV8 = bfVar.BV();
            byte b = 19;
            Object obj7 = objBV8;
            if (zL || objBV8 == bsVar) {
                d37.b8 b8Var = new d37.b8(bVar4, (byte) 19);
                bfVar.CQ(b8Var);
                obj7 = b8Var;
            }
            bd bdVar = new bd(bVar4, bVar2, (byte) 7);
            gz gzVar = gz.CG;
            g04.b.J(c6Var, strL, jVarBK, cfVar, h9Var, null, gzVar, gVar5, false, bVar3, null, b4VarBM, (p69.b) obj7, bdVar, bfVar, 3590, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV9 = bfVar.BV();
            Object obj8 = objBV9;
            if (zL2 || objBV9 == bsVar) {
                h3 h3Var = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar4);
                bfVar.CQ(h3Var);
                obj8 = h3Var;
            }
            final h3 h3Var2 = (h3) obj8;
            h9.j.L(bfVar, p51.b2.B, (j) r.C(bfVar, bfVar.N(h3Var2), new b(h3Var2)));
            if ((iH2 & 896) != 256) {
                z11 = false;
                if ((iH2 & 512) != 0 && bfVar.N(b1Var)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            int i101 = iH1 & 14;
            if (i101 != 4) {
                z12 = false;
                if ((iH1 & 8) != 0 && bfVar.N(list)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            f07.bs.F((g) r.C(bfVar, z12 | z11, new ff(b1Var, list, b)), bfVar);
            Object objBV10 = bfVar.BV();
            Object obj9 = objBV10;
            if (objBV10 == bsVar) {
                h9.cj cjVarBH2 = h9.j.BH(null);
                bfVar.CQ(cjVarBH2);
                obj9 = cjVarBH2;
            }
            final c6 c6Var2 = (c6) obj9;
            sv svVar2 = (sv) c6Var2.getValue();
            ss ssVar3 = svVar2 instanceof ss ? (ss) svVar2 : null;
            String str3 = null;
            if (ssVar3 != null && (tlVar3 = ssVar3.B) != null) {
                str3 = tlVar3.C;
            }
            if (i101 != 4) {
                z13 = false;
                if ((iH1 & 8) != 0 && bfVar.N(list)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            boolean zD = r.D(iH1, 1048576) | bfVar.L(str3) | z13;
            if ((29360128 & iH1) != 8388608) {
                z14 = false;
                if ((iH1 & 16777216) != 0 && bfVar.N(linkedHashSet)) {
                    z14 = true;
                }
            } else {
                z14 = true;
            }
            h9.j.R((p69.b) r.C(bfVar, zD | z14, new fb(list, i, linkedHashSet, str3, c6Var2, (byte) 5)), bfVar);
            sv svVar3 = (sv) c6Var2.getValue();
            if (svVar3 == null || (strP = rj.P(svVar3)) == null) {
                strP = str2;
                if (str2 == null) {
                    strP = str;
                }
            }
            if (cj9Var != null) {
                cj9 cj9Var4 = p70.q.H(cj9Var.B, strP) ? cj9Var : null;
                if (cj9Var4 != null) {
                    ssVar2 = new st(cj9Var4);
                } else {
                    svVar = (sv) c6Var2.getValue();
                    if (svVar instanceof ss) {
                        ssVar = (ss) svVar;
                    } else {
                        ssVar = null;
                    }
                    if (i != 2) {
                        z15 = i == 4;
                    }
                    it = list.iterator();
                    do {
                        next = null;
                        if (it.hasNext()) {
                            break;
                        } else {
                            next = it.next();
                        }
                    } while (!p70.q.H(((tl) next).C, strP));
                    tlVar2 = (tl) next;
                    if (tlVar2 != null) {
                        ssVar2 = new ss(tlVar2);
                    } else {
                        it2 = list2.iterator();
                        do {
                            next2 = null;
                            if (it2.hasNext()) {
                                break;
                            } else {
                                next2 = it2.next();
                            }
                        } while (!p70.q.H(((cj9) next2).B, strP));
                        cj9Var2 = (cj9) next2;
                        if (cj9Var2 != null) {
                            ssVar2 = new st(cj9Var2);
                        } else {
                            if (ssVar != null || z15) {
                                ssVar2 = null;
                            } else {
                                boolean zH = p70.q.H(ssVar.B.C, strP);
                                ssVar2 = ssVar;
                                if (!zH) {
                                    ssVar2 = null;
                                }
                            }
                            if (ssVar2 == null) {
                                ssVar2 = tlVar != null ? new ss(tlVar) : null;
                                if (ssVar2 == null) {
                                    tl tlVar4 = (tl) b2.C3(list);
                                    ssVar2 = tlVar4 != null ? new ss(tlVar4) : null;
                                    if (ssVar2 == null) {
                                        cj9Var3 = (cj9) b2.C3(list2);
                                        ssVar2 = null;
                                        ssVar2 = null;
                                        if (cj9Var3 != null) {
                                            if (!z15) {
                                                cj9Var3 = null;
                                            }
                                            if (cj9Var3 != null) {
                                                ssVar2 = new st(cj9Var3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                svVar = (sv) c6Var2.getValue();
                if (svVar instanceof ss) {
                    ssVar = (ss) svVar;
                } else {
                    ssVar = null;
                }
                if (i != 2) {
                    if (i == 4) {
                    }
                }
                it = list.iterator();
                do {
                    next = null;
                    if (it.hasNext()) {
                        break;
                        break;
                    }
                    next = it.next();
                } while (!p70.q.H(((tl) next).C, strP));
                tlVar2 = (tl) next;
                if (tlVar2 != null) {
                    ssVar2 = new ss(tlVar2);
                } else {
                    it2 = list2.iterator();
                    do {
                        next2 = null;
                        if (it2.hasNext()) {
                            break;
                            break;
                        }
                        next2 = it2.next();
                    } while (!p70.q.H(((cj9) next2).B, strP));
                    cj9Var2 = (cj9) next2;
                    if (cj9Var2 != null) {
                        ssVar2 = new st(cj9Var2);
                    } else {
                        if (ssVar != null) {
                            ssVar2 = null;
                        } else {
                            ssVar2 = null;
                        }
                        if (ssVar2 == null) {
                            if (tlVar != null) {
                            }
                            if (ssVar2 == null) {
                                tl tlVar5 = (tl) b2.C3(list);
                                if (tlVar5 != null) {
                                }
                                if (ssVar2 == null) {
                                    cj9Var3 = (cj9) b2.C3(list2);
                                    ssVar2 = null;
                                    ssVar2 = null;
                                    if (cj9Var3 != null) {
                                        if (!z15) {
                                            cj9Var3 = null;
                                        }
                                        if (cj9Var3 != null) {
                                            ssVar2 = new st(cj9Var3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Object objBV11 = bfVar.BV();
            Object obj10 = objBV11;
            if (objBV11 == bsVar) {
                h9.cj cjVarBH3 = h9.j.BH(null);
                bfVar.CQ(cjVarBH3);
                obj10 = cjVarBH3;
            }
            c6 c6Var3 = (c6) obj10;
            if (i == 2) {
                z16 = z8 ? false : true;
            }
            final f25.l lVarB0 = br.B0(h3Var2, b1Var, (p69.b) r.C(bfVar, false, new db((byte) 26)), bfVar, ((iH2 >> 3) & 112) | 3456, 0);
            p69.b bVar5 = (p69.b) bfVar.Q(j93.br.C);
            final j jVar = (j) r.C(bfVar, bfVar.L(bVar5) | bfVar.N(h3Var2) | bfVar.L(lVarB0), new f19.q(bVar5, h3Var2, lVarB0, c6Var3));
            final j jVar2 = (j) r.C(bfVar, r.D(iH2, 1048576) | bfVar.N(h3Var2), new db3((Object) gVar4, (Object) h3Var2, (Object) c6Var2, (byte) 13));
            final g gVar6 = (g) r.C(bfVar, bfVar.M(z16) | bfVar.N(ssVar2), new b7.h(z16, ssVar2, (byte) 28));
            final sv svVar4 = ssVar2;
            final boolean z17 = z16;
            dq.G(h3Var2, null, null, false, false, 0.0f, null, null, null, null, false, new p69.k() { // from class: f20.q
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p69.k
                public final Object invoke(Object obj11, Object obj12, Object obj13) {
                    h14.d9 d9VarV;
                    final CloudSessionsSheetDestination cloudSessionsSheetDestination = (CloudSessionsSheetDestination) obj11;
                    int iIntValue = ((Integer) obj13).intValue();
                    h9.bf bfVar2 = (h9.bf) ((h9.m) obj12);
                    bfVar2.CD(-1832226014);
                    final byte b44 = 0;
                    if (cloudSessionsSheetDestination.equals(CloudSessionsSheetDestination.Dismissed.INSTANCE)) {
                        bfVar2.CD(894282107);
                        bfVar2.Z(false);
                        d9VarV = null;
                    } else {
                        boolean zEquals = cloudSessionsSheetDestination.equals(CloudSessionsSheetDestination.Sessions.INSTANCE);
                        h3 h3Var3 = h3Var2;
                        sv svVar5 = svVar4;
                        boolean z18 = z17;
                        p69.j jVar3 = jVar;
                        Map map2 = map;
                        int i102 = i;
                        boolean z19 = z8;
                        if (zEquals) {
                            bfVar2.CD(894406418);
                            d9VarV = new h14.d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140493, bfVar2), 0, null, null, null, null, i9.k.G(1156618891, new e30.b2(svVar5, gVar3, z18, jVar3, cloudSessionsSheetDestination), bfVar2), false, false, false, null, false, null, null, true, i9.k.G(-693406236, new jp(svVar5, gVar, map2, z, bVar, h3Var3, dVar, i102, z19), bfVar2), 130878);
                            bfVar2.Z(false);
                        } else {
                            final byte b56 = 1;
                            if (cloudSessionsSheetDestination.equals(CloudSessionsSheetDestination.Environments.INSTANCE)) {
                                bfVar2.CD(896544922);
                                Object objBV12 = bfVar2.BV();
                                if (objBV12 == h9.l.B) {
                                    boolean z20 = true;
                                    if (!z18 && (i102 != 1 || z19)) {
                                        z20 = false;
                                    }
                                    objBV12 = Boolean.valueOf(z20);
                                    bfVar2.CQ(objBV12);
                                }
                                d9VarV = new h14.d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140499, bfVar2), 0, null, null, null, null, i9.k.G(1382867596, new f(z18, jVar3, cloudSessionsSheetDestination, ((Boolean) objBV12).booleanValue(), (byte) 0), bfVar2), false, false, false, null, false, null, null, true, i9.k.G(-467157531, new c28(svVar5, map2, z18, jVar3, cloudSessionsSheetDestination, list, list2, gVar2, h3Var3, z19, c6Var2), bfVar2), 130878);
                                bfVar2.Z(false);
                            } else {
                                boolean z21 = cloudSessionsSheetDestination instanceof CloudSessionsSheetDestination.EditEnvironment;
                                f34.b3 b3Var2 = b3Var;
                                if (z21) {
                                    bfVar2.CD(167537633);
                                    CloudSessionsSheetDestination.EditEnvironment editEnvironment = (CloudSessionsSheetDestination.EditEnvironment) cloudSessionsSheetDestination;
                                    String str4 = editEnvironment.B;
                                    int i103 = iIntValue & 14;
                                    boolean z22 = true;
                                    if (((i103 ^ 6) <= 4 || !bfVar2.N(cloudSessionsSheetDestination)) && (iIntValue & 6) != 4) {
                                        z22 = false;
                                    }
                                    d9VarV = f25.br.W(cloudSessionsSheetDestination, str4, b3Var2, h3Var3, (p69.g) g51.r.C(bfVar2, z22, new p69.g() { // from class: f20.g
                                        @Override // p69.g
                                        public final Object invoke(Object obj14) {
                                            byte b78 = b44;
                                            CloudSessionsSheetDestination cloudSessionsSheetDestination2 = cloudSessionsSheetDestination;
                                            String str5 = (String) obj14;
                                            switch (b78) {
                                                case 0:
                                                    return new CloudSessionsSheetDestination.NetworkSecrets((CloudSessionsSheetDestination.EditEnvironment) cloudSessionsSheetDestination2, str5);
                                                default:
                                                    return new CloudSessionsSheetDestination.NetworkSecrets(((CloudSessionsSheetDestination.NetworkSecrets) cloudSessionsSheetDestination2).B, str5);
                                            }
                                        }
                                    }), new CloudSessionsSheetDestination.NetworkAccess(editEnvironment), bfVar2, i103);
                                    bfVar2.Z(false);
                                } else if (cloudSessionsSheetDestination instanceof CloudSessionsSheetDestination.NetworkSecrets) {
                                    bfVar2.CD(167547318);
                                    CloudSessionsSheetDestination.NetworkSecrets networkSecrets = (CloudSessionsSheetDestination.NetworkSecrets) cloudSessionsSheetDestination;
                                    String str5 = networkSecrets.C;
                                    int i104 = iIntValue & 14;
                                    boolean z23 = true;
                                    if (((i104 ^ 6) <= 4 || !bfVar2.N(cloudSessionsSheetDestination)) && (iIntValue & 6) != 4) {
                                        z23 = false;
                                    }
                                    p69.g gVar7 = (p69.g) g51.r.C(bfVar2, z23, new p69.g() { // from class: f20.g
                                        @Override // p69.g
                                        public final Object invoke(Object obj14) {
                                            byte b78 = b56;
                                            CloudSessionsSheetDestination cloudSessionsSheetDestination2 = cloudSessionsSheetDestination;
                                            String str6 = (String) obj14;
                                            switch (b78) {
                                                case 0:
                                                    return new CloudSessionsSheetDestination.NetworkSecrets((CloudSessionsSheetDestination.EditEnvironment) cloudSessionsSheetDestination2, str6);
                                                default:
                                                    return new CloudSessionsSheetDestination.NetworkSecrets(((CloudSessionsSheetDestination.NetworkSecrets) cloudSessionsSheetDestination2).B, str6);
                                            }
                                        }
                                    });
                                    CloudSessionsSheetDestination.EditEnvironment editEnvironment2 = networkSecrets.B;
                                    d9VarV = f25.c9.L(cloudSessionsSheetDestination, str5, gVar7, editEnvironment2, editEnvironment2.B, b3Var2, h3Var3, bfVar2, i104);
                                    bfVar2.Z(false);
                                } else {
                                    boolean z24 = cloudSessionsSheetDestination instanceof CloudSessionsSheetDestination.CreateEnvironment;
                                    f25.l lVar = lVarB0;
                                    if (z24) {
                                        bfVar2.CD(167555877);
                                        CloudSessionsSheetDestination.NetworkAccess networkAccess = new CloudSessionsSheetDestination.NetworkAccess(null);
                                        p69.j jVar4 = jVar2;
                                        boolean zL3 = bfVar2.L(jVar4);
                                        int i105 = iIntValue & 14;
                                        if (((i105 ^ 6) <= 4 || !bfVar2.N(cloudSessionsSheetDestination)) && (iIntValue & 6) != 4) {
                                            b56 = 0;
                                        }
                                        d9VarV = lVar.C(cloudSessionsSheetDestination, networkAccess, h3Var3, vVar, kq.DEVICES_CLOUD, (p69.g) g51.r.C(bfVar2, (zL3 ? 1 : 0) | b56, new h(jVar4, cloudSessionsSheetDestination, b44)), null, ((Boolean) gVar6.invoke(((CloudSessionsSheetDestination.CreateEnvironment) cloudSessionsSheetDestination).B)).booleanValue(), bfVar2, i105 | 24576, 320);
                                        bfVar2.Z(false);
                                    } else {
                                        if (!(cloudSessionsSheetDestination instanceof CloudSessionsSheetDestination.NetworkAccess)) {
                                            throw d37.b5.W(167398589, false, bfVar2);
                                        }
                                        bfVar2.CD(899770255);
                                        CloudSessionsSheetDestination.EditEnvironment editEnvironment3 = ((CloudSessionsSheetDestination.NetworkAccess) cloudSessionsSheetDestination).B;
                                        if (editEnvironment3 == null) {
                                            bfVar2.CD(167574447);
                                            d9VarV = lVar.F(cloudSessionsSheetDestination, h3Var3, bfVar2, iIntValue & 14, 4);
                                            bfVar2.Z(false);
                                        } else {
                                            bfVar2.CD(167576753);
                                            d9VarV = f25.br.V(cloudSessionsSheetDestination, editEnvironment3, editEnvironment3.B, b3Var2, h3Var3, bfVar2, iIntValue & 14);
                                            bfVar2.Z(false);
                                        }
                                        bfVar2.Z(false);
                                    }
                                }
                            }
                        }
                    }
                    bfVar2.Z(false);
                    return d9VarV;
                }
            }, bfVar, 0, 0, 2046);
            bh bhVar = (bh) c6Var3.getValue();
            if (bhVar == null) {
                bfVar.CD(-617378197);
                bfVar.Z(false);
            } else {
                bfVar.CD(-617378196);
                g gVar7 = (g) r.C(bfVar, bfVar.L(jVar2) | bfVar.J(bhVar.ordinal()), new f20.h(jVar2, bhVar, (byte) 1));
                p69.b bVar6 = (p69.b) r.C(bfVar, false, new c1(c6Var3, (byte) 21));
                boolean zBooleanValue = ((Boolean) gVar6.invoke(bhVar)).booleanValue();
                if (!h3Var2.J().G) {
                    gzVar = gz.CF;
                }
                br.F(vVar, kq.DEVICES_CLOUD, gVar7, bVar6, zBooleanValue, gzVar, false, null, null, b1Var, bfVar, (iH2 & 14) | 1575984 | ((iH2 << 21) & 1879048192), 384);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j() { // from class: f20.r
                @Override // p69.j
                public final Object invoke(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    int iC4 = h9.j.C2(i100);
                    com.anthropic.claude.code.remote.devices.c.N(list, list2, str, str2, cj9Var, map, i, linkedHashSet, z, gVar, vVar, b3Var, b1Var, bVar, gVar2, gVar3, gVar4, bVar2, z8, tlVar, dVar, (h9.m) obj11, iC2, iC3, iC4);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void P(int i, m mVar, w wVar, String str, p69.b bVar) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1372118109);
        if (g51.d.JF(bfVar, g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))) {
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140496, new Object[]{str}, bfVar);
            h12.r.N(48, 0, bfVar, k.G(-401466384, new bx(str, (byte) 25), bfVar), x.C(cr.N(t.J(t.G(wVar, h12.c.N(1, bfVar, 54), 0.0f), null, bfVar, 0, 3), false, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140498, bfVar), new n1.r(0), null, bVar, 9), false, (g) r.C(bfVar, bfVar.L(strT), new c07(strT, (byte) 26))));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new qf(str, bVar, wVar, i, (byte) 8);
        }
    }

    public static final void Q(w wVar, p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1594756419);
        w wVar2 = wVar;
        int iB5 = g51.d.B5(bfVar, wVar2, i, 2, g51.d.G5(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            o6.r rVar = (o6.r) bfVar.Q(cm.N);
            float fQ = q.Q(h12.c.F(bfVar), rVar) + h12.c.B + 0.0f;
            b6 b6Var = b6.H;
            float f = ((h) ct.BB(0.0f, new h((fQ - ((((b6Var.C(bfVar) - b6Var.D(bfVar, 6)) + 0.0f) / 2.0f) + 0.0f)) + 0.0f))).CF;
            s sVar = s.CF;
            w wVarBB = q.BB(sVar, 0.0f, 0.0f, f, 0.0f, 11);
            if (bVar == null) {
                bfVar.CD(1540311087);
                q.F(dn.W(wVarBB, b6Var.C(bfVar)), bfVar);
                bfVar.Z(false);
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new d37.v((byte) 28, i, bVar);
                    return;
                }
                return;
            }
            bfVar.CD(1540485989);
            bfVar.Z(false);
            cb.B(g98.d.F.C, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14049c, bfVar), wVarBB, false, false, b6Var, null, null, null, null, null, null, false, null, bVar, bfVar, 196608, (iB5 << 12) & 57344, 16344);
            wVar2 = sVar;
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            ctVarB6.F = new bd4(bVar, wVar2, i, (byte) 16);
        }
    }

    public static final void R(w wVar, p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(895771926);
        if (g51.d.J6(bfVar, g51.d.B5(bfVar, wVar, i, 0, g51.d.G5(bfVar, bVar, i, i)))) {
            l lVar = j6.c.JZ;
            e4.m mVar2 = new e4.m(12.0f, true, new f62.bs((byte) 9));
            w wVarG = t.G(dn.H(wVar, 1.0f), h12.c.N(1, bfVar, 54), 0.0f);
            float f = h13.q.B;
            g51.h.B(bfVar, q.B5(cr.N(t.J(dn.M(wVarG, h13.q.F(bfVar), 0.0f, 2), null, bfVar, 0, 3), false, null, new n1.r(0), null, bVar, 11), h12.c.F(bfVar)), dc.B(mVar2, lVar, bfVar, 54));
            g98.d dVar = g98.d.F.C;
            b3 b3Var = b4.B;
            g98.j.D(dVar, null, null, g98.l.CH, b4.B(bfVar).D4, bfVar, 3120, 4);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14049c, bfVar);
            bs bsVar = b4.D(bfVar).W.B.N;
            kt.C(strS, new cj(1.0f, true), b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131064);
            bfVar = bfVar;
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bd4(bVar, wVar, i, (byte) 15);
        }
    }

    public static final void S(w wVar, p69.b bVar, m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(2079913292);
        if (g51.d.JF(bfVar, g51.d.BN(bfVar, wVar, i24, 4, g51.d.G7(bfVar, bVar, i24, g51.d.C(bfVar, i, i24, i24))))) {
            wVar = s.CF;
            o6.r rVar = (o6.r) bfVar.Q(cm.N);
            b6 b6Var = b6.H;
            float fD = (((b6Var.D(bfVar, 6) - 16.0f) + 0.0f) / 2.0f) + 0.0f;
            l lVar = j6.c.JZ;
            float f = h12.c.F;
            d3 d3Var = g86.s.C;
            g51.h.B(bfVar, q.B8(q.B5(k51.b4.B1(dn.M(q.BB(wVar, ((h) ct.BB(4.0f, new h((((f - q.R(d3Var, rVar)) + 0.0f) - fD) + 0.0f))).CF, 0.0f, h12.c.B, 0.0f, 10), ((h) ct.N(b6Var.C(bfVar) + 8.0f + 0.0f, new h(48.0f))).CF, 0.0f, 2), false, null, 0.0f, bVar, bfVar, 27), d3Var), 0.0f, 4.0f, 1), dc.B(q.B, lVar, bfVar, 48));
            i9.d dVar = bl.N;
            if (dVar == null) {
                dVar = new i9.d(142466520, new h7((byte) 13), false);
                bl.N = dVar;
            }
            cl.D(b6Var, null, false, dVar, bfVar, 3078, 6);
            String strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120045, i, new Object[]{Integer.valueOf(i)}, bfVar);
            bs bsVarF = b6Var.F(bfVar);
            b3 b3Var = b4.B;
            kt.C(strP, null, b4.B(bfVar).B.BW(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVarF, bfVar, 0, 0, 131066);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.hm((byte) 1, i, i24, wVar, bVar);
        }
    }

    public static final void T(e6.b1 b1Var, f20.d dVar, String str, String str2, Map map, g gVar, g gVar2) {
        List list = dVar.B;
        b1Var.F(list.size(), new c51(new f20.m(str, (byte) 1), list, (byte) 21), new f19.c(list, (byte) 18), new i9.d(2039820996, new e00.k2(list, map, str2, dVar, gVar2, gVar), true));
    }

    public static final w V(w wVar, float f, m mVar, int i) {
        if ((i & 1) != 0) {
            f = 64.0f;
        }
        b3 b3Var = b4.B;
        long j = b4.B(mVar).DG;
        b4.B.getClass();
        return q.B7(d5.t.M(wVar, 0.0f, j, b3.N), 16.0f, f);
    }

    public static final String W(sv svVar) {
        if (svVar != null) {
            return svVar instanceof ss ? ((ss) svVar).B.D : ((st) svVar).B.C;
        }
        o80.k.X();
        return null;
    }
}
