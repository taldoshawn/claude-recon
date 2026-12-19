package d74;

import android.content.Context;
import c70.n1;
import c78.dx;
import c84.ck;
import c84.g6;
import d2.c5;
import d2.cd;
import d2.fm;
import d2.fn;
import d37.cb;
import d37.h3;
import d44.dl;
import d47.dh;
import d54.b70;
import d54.bd4;
import d54.bd5;
import d54.d4;
import d54.hq;
import d54.p5;
import d54.wl;
import d55.g0;
import d55.mx;
import d71.jz;
import d71.m4;
import d72.jn;
import d72.kh;
import d72.l2;
import d72.mk;
import d72.nr;
import d72.nx;
import d72.rf;
import d72.rt;
import d74.bm;
import d77.f6;
import d79.cq;
import d89.d6;
import d89.d7;
import d89.d8;
import d89.h4;
import d89.h5;
import d89.lg;
import d89.lq;
import d92.br;
import d98.b50;
import d98.b55;
import d98.bg6;
import d98.cc9;
import d98.cf7;
import d98.cf8;
import d98.cg0;
import d98.ch4;
import d98.f0;
import d98.hn;
import d98.jc;
import d98.mm;
import d98.pd;
import d98.zv;
import e0.g7;
import e00.c1;
import e00.dz;
import e00.f9;
import e00.fr;
import e00.fs;
import e00.g3;
import e00.g8;
import e00.gd;
import e00.h1;
import e00.j3;
import e00.j9;
import e00.kr;
import e29.c3;
import e32.km;
import e32.qx;
import e32.s6;
import e36.cr;
import e36.dr;
import e38.bx;
import e4.cz;
import e4.dc;
import e4.dn;
import e52.cn;
import e54.d1;
import e54.dd;
import e54.dt;
import e58.d3;
import e58.d5;
import e71.cg;
import e77.ch;
import e77.dg;
import f62.bs;
import f88.g9;
import f88.gb;
import f88.gc;
import f88.gf;
import f88.gg;
import f88.gh;
import f88.gj;
import f88.gl;
import f88.jb;
import f88.jf;
import f88.l7;
import f88.qs;
import g8.c4;
import g86.bt;
import g86.cl;
import g86.ds;
import g90.d2;
import g90.f3;
import g90.fq;
import g90.gt;
import h0.k0;
import h0.kt;
import h03.bw;
import h10.bh;
import h10.bq;
import h14.d9;
import h14.dv;
import h14.fw;
import h19.c0;
import h36.bz;
import h9.bf;
import h9.c6;
import h9.cf;
import h9.cj;
import h9.cs;
import h9.ct;
import i94.c2;
import j6.s;
import j77.fg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k32.fv;
import k47.db;
import k47.df;
import k51.ft;
import k67.gq;
import m1.c7;
import m4.cm;
import m4.dm;
import org.chromium.net.R;
import p51.b2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class bm {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;
    public static volatile i9.d F;
    public static volatile i9.d G;
    public static volatile i9.d H;
    public static volatile i9.d J;
    public static volatile i9.d K;
    public static volatile i9.d L;
    public static volatile i9.d M;

    public static final void B(mm mmVar, df dfVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-35795138);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, dfVar, i, g51.d.F(bfVar, mmVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            cc9 cc9Var = mmVar.B85;
            boolean z = false;
            if (cc9Var != null && cc9Var.D() && !mmVar.X3.M() && pd.BC(mmVar, dfVar)) {
                z = true;
            }
            k58.j.H("list-box-leaving", z, (p69.b) g51.r.C(bfVar, g51.r.D(iGB, 260), new jc(mmVar, bVar, (byte) 5)), false, false, bfVar, 6, 12);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cn((Object) mmVar, (Object) dfVar, (Object) bVar, i, (byte) 9);
        }
    }

    public static final void B0(e80.j jVar, e80.r rVar, p69.g gVar, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-994152538);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(jVar != null ? jVar.ordinal() : -1) ? 4 : 2) | i;
        }
        int iCN = g51.d.CN(bfVar, wVar, i, 0, g51.d.GF(bfVar, bVar, i, g51.d.GB(bfVar, gVar, i, g51.d.H7(bfVar, rVar, i, i24))));
        if (g51.d.J8(bfVar, iCN)) {
            g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(12.0f, true, new bs((byte) 9)), j6.c.K1, bfVar, 6));
            j6.s sVar = j6.s.CF;
            cl.B0(390, 2, bfVar, i9.k.G(770163666, new cr(jVar, gVar, (byte) 8), bfVar), dn.H(sVar, 1.0f), false);
            if (rVar != null) {
                bfVar.CD(1327364651);
                j93.b3 b3Var = j93.b4.B;
                f07.x.B(1.0f, 384, 2, j93.b4.B(bfVar).DG, bfVar, null);
                B9(rVar, bVar, bfVar, ((iCN >> 3) & 14) | ((iCN >> 6) & 112));
                bfVar.Z(false);
            } else {
                bfVar.CD(1327525138);
                bfVar.Z(false);
            }
            h0.ct.B6(sVar, 4.0f, bfVar, true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e10.c((Object) jVar, (Object) rVar, (Object) gVar, bVar, (Object) wVar, i, (byte) 15);
        }
    }

    public static final void B1(j6.w wVar, p69.b bVar, boolean z, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1593217298);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.J(fn.X(i)) ? 4 : 2) | i24;
        }
        int iC5 = g51.d.C5(bfVar, wVar, i24, 0, g51.d.GB(bfVar, bVar, i24, g51.d.W(bfVar, z, i24, i39)));
        if (g51.d.JC(bfVar, iC5)) {
            int iX = fn.X(i);
            int i100 = R.string._0_resource_name_obfuscated_res_0x7f140c63;
            if (iX != 0) {
                i100 = R.string._0_resource_name_obfuscated_res_0x7f140c64;
            }
            int i101 = iC5 << 9;
            h01.bs.Q(null, g35.f.S(i100, bfVar), false, false, z, bVar, wVar, false, bfVar, (57344 & i101) | 3462 | (458752 & i101) | (i101 & 3670016), 128);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e80.h((byte) 0, i, i24, wVar, bVar, z);
        }
    }

    public static final void B2(final e80.d dVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1751293982);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, dVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            final byte b = 0;
            final byte b44 = 1;
            dv.B(f93.h.C4(null, null, null, false, null, false, null, null, null, null, null, bVar, bfVar, 0, (iG7 << 3) & 896, 4095), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142698, bfVar), null, null, false, null, null, 0, null, null, null, null, i9.k.G(-1295842302, new p69.l() { // from class: e80.f
                /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
                @Override // p69.l
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i24;
                    byte b56 = b;
                    b2 b2Var = b2.B;
                    s sVar = s.CF;
                    switch (b56) {
                        case 0:
                            cz czVar = (cz) obj2;
                            h9.m mVar2 = (h9.m) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            int iV = g51.d.V(mVar2, czVar, iIntValue, iIntValue);
                            bf bfVar2 = (bf) mVar2;
                            if (!bfVar2.C1((iV & 145) != 144, iV & 1)) {
                                bfVar2.C4();
                            } else {
                                d dVar2 = dVar;
                                cj cjVar = dVar2.K0;
                                if (((j) cjVar.getValue()) != null) {
                                    i24 = ((j) cjVar.getValue()) != ((j) dVar2.JZ.getValue()) ? 1 : 2;
                                }
                                bm.B1(e4.q.B5(sVar, czVar), (p69.b) ((p70.m) g51.r.C(bfVar2, bfVar2.L(dVar2), new dg(0, dVar2, null, "", "3090433c592a", 0, (byte) 8))), ((j) dVar2.K0.getValue()) != null, bfVar2, i24, 0);
                            }
                            break;
                        default:
                            cz czVar2 = (cz) obj2;
                            h9.m mVar3 = (h9.m) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            int iV2 = g51.d.V(mVar3, czVar2, iIntValue2, iIntValue2);
                            bf bfVar3 = (bf) mVar3;
                            if (!bfVar3.C1((iV2 & 145) != 144, iV2 & 1)) {
                                bfVar3.C4();
                            } else {
                                d dVar3 = dVar;
                                j jVar = (j) dVar3.K0.getValue();
                                r rVar = (r) dVar3.K1.getValue();
                                if (((j) dVar3.JZ.getValue()) == null && !(rVar instanceof p) && !(rVar instanceof q)) {
                                    rVar = null;
                                }
                                bm.B0(jVar, rVar, (p69.g) ((p70.m) g51.r.C(bfVar3, bfVar3.L(dVar3), new e76.l(1, dVar3, null, "", "67f860d5e68f", 0, (byte) 8))), (p69.b) g51.r.C(bfVar3, bfVar3.L(dVar3), new e67.m(dVar3, (byte) 17)), e4.q.B5(sVar, czVar2), bfVar3, 0);
                            }
                            break;
                    }
                    return b2Var;
                }
            }, bfVar), null, null, null, false, false, false, false, 0.0f, i9.k.G(197126432, new p69.l() { // from class: e80.f
                /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
                @Override // p69.l
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i24;
                    byte b56 = b44;
                    b2 b2Var = b2.B;
                    s sVar = s.CF;
                    switch (b56) {
                        case 0:
                            cz czVar = (cz) obj2;
                            h9.m mVar2 = (h9.m) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            int iV = g51.d.V(mVar2, czVar, iIntValue, iIntValue);
                            bf bfVar2 = (bf) mVar2;
                            if (!bfVar2.C1((iV & 145) != 144, iV & 1)) {
                                bfVar2.C4();
                            } else {
                                d dVar2 = dVar;
                                cj cjVar = dVar2.K0;
                                if (((j) cjVar.getValue()) != null) {
                                    i24 = ((j) cjVar.getValue()) != ((j) dVar2.JZ.getValue()) ? 1 : 2;
                                }
                                bm.B1(e4.q.B5(sVar, czVar), (p69.b) ((p70.m) g51.r.C(bfVar2, bfVar2.L(dVar2), new dg(0, dVar2, null, "", "3090433c592a", 0, (byte) 8))), ((j) dVar2.K0.getValue()) != null, bfVar2, i24, 0);
                            }
                            break;
                        default:
                            cz czVar2 = (cz) obj2;
                            h9.m mVar3 = (h9.m) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            int iV2 = g51.d.V(mVar3, czVar2, iIntValue2, iIntValue2);
                            bf bfVar3 = (bf) mVar3;
                            if (!bfVar3.C1((iV2 & 145) != 144, iV2 & 1)) {
                                bfVar3.C4();
                            } else {
                                d dVar3 = dVar;
                                j jVar = (j) dVar3.K0.getValue();
                                r rVar = (r) dVar3.K1.getValue();
                                if (((j) dVar3.JZ.getValue()) == null && !(rVar instanceof p) && !(rVar instanceof q)) {
                                    rVar = null;
                                }
                                bm.B0(jVar, rVar, (p69.g) ((p70.m) g51.r.C(bfVar3, bfVar3.L(dVar3), new e76.l(1, dVar3, null, "", "67f860d5e68f", 0, (byte) 8))), (p69.b) g51.r.C(bfVar3, bfVar3.L(dVar3), new e67.m(dVar3, (byte) 17)), e4.q.B5(sVar, czVar2), bfVar3, 0);
                            }
                            break;
                    }
                    return b2Var;
                }
            }, bfVar), bfVar, 8, 384, 48, 2093052);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e41.b3(dVar, bVar, i, (byte) 14);
        }
    }

    public static final void B3(bg6 bg6Var, Object obj, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(125781935);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(bg6Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new g3((byte) 10);
                bfVar.CQ(objBV);
            }
            f9 f9Var = (f9) l01.b.Q(p70.b8.B(f9.class), l01.b.L(p70.b8.B(f9.class)), null, (p69.g) objBV, bfVar, 4);
            boolean zN = ((i24 & 14) == 4) | bfVar.N(f9Var) | bfVar.N(obj) | ((i24 & 896) == 256);
            Object objBV2 = bfVar.BV();
            if (zN || objBV2 == bsVar) {
                objBV2 = new gd(f9Var, obj, bVar, bg6Var, (byte) 3);
                bfVar.CQ(objBV2);
            }
            h9.j.R((p69.b) objBV2, bfVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j9((Object) bg6Var, bVar, obj, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x032a  */
    /* JADX WARN: Code duplicated, block: B:104:0x033c  */
    /* JADX WARN: Code duplicated, block: B:106:0x034a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0352  */
    /* JADX WARN: Code duplicated, block: B:112:0x0382  */
    /* JADX WARN: Code duplicated, block: B:117:0x0398  */
    /* JADX WARN: Code duplicated, block: B:119:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:120:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:123:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:127:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:131:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:133:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:135:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:137:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:140:0x0402  */
    /* JADX WARN: Code duplicated, block: B:142:0x0406  */
    /* JADX WARN: Code duplicated, block: B:143:0x0412  */
    /* JADX WARN: Code duplicated, block: B:145:0x042d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0447  */
    /* JADX WARN: Code duplicated, block: B:150:0x0492  */
    /* JADX WARN: Code duplicated, block: B:155:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:158:0x058d  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:68:0x0248  */
    /* JADX WARN: Code duplicated, block: B:71:0x0266  */
    /* JADX WARN: Code duplicated, block: B:74:0x0274  */
    /* JADX WARN: Code duplicated, block: B:77:0x0292  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:83:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:84:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:89:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:90:0x02da  */
    /* JADX WARN: Code duplicated, block: B:92:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:93:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0303  */
    /* JADX WARN: Code duplicated, block: B:97:0x0311  */
    /* JADX WARN: Code duplicated, block: B:99:0x031f  */
    /* JADX WARN: Instruction removed from duplicated block: B:131:0x03ea, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:135:0x03f6, please report this as an issue */
    public static final void B4(e73.z zVar, final h10.bh bhVar, p69.j jVar, p69.g gVar, j6.w wVar, boolean z, boolean z8, boolean z10, e73.g gVar2, h9.m mVar, int i) {
        j77.h hVarB4;
        k56.d dVarB6;
        boolean z11;
        boolean zB3;
        p69.b bVar;
        c6 c6VarBS;
        Object objBV;
        j6.w wVar2;
        String str;
        String str2;
        e73.w wVar3;
        e73.s sVar;
        jf jfVar;
        int size;
        String strN;
        String str3;
        Class cls;
        int i24;
        g59.m mVar2;
        boolean z12;
        j6.w wVarB9;
        boolean z13;
        boolean z14;
        i9.d dVarG;
        bq bpVar;
        j6.w wVar4;
        j6.w wVar5;
        i9.d dVar;
        e73.f fVar;
        j6.w wVar6 = j6.s.CF;
        h9.bs bsVar = h9.l.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1883387250);
        int iFM = g51.d.FM(bfVar, gVar2, i, 48, g51.d.F5(bfVar, z10, i, 48, g51.d.DN(bfVar, z8, i, 48, g51.d.D6(bfVar, z, i, 48, g51.d.CN(bfVar, wVar, i, 48, g51.d.GF(bfVar, gVar, i, g51.d.GB(bfVar, jVar, i, g51.d.V(bfVar, bhVar, i, g51.d.F(bfVar, zVar, i, i)))))))));
        if (g51.d.J7(bfVar, iFM)) {
            gl glVar = zVar.B;
            gj gjVar = glVar.G;
            boolean z15 = glVar.H;
            int i39 = R.string._0_resource_name_obfuscated_res_0x7f141b1e;
            if (z15) {
                i39 = R.string._0_resource_name_obfuscated_res_0x7f141b20;
            }
            String strS = g35.f.S(i39, bfVar);
            final byte b = 0;
            k61.bm.C((iFM >> 18) & 14, 0, z8, bfVar);
            if (glVar.H) {
                bfVar.CD(-1753890336);
                gt.B(bfVar, 0);
            } else {
                bfVar.CD(1464022484);
            }
            bfVar.Z(false);
            byte b44 = 1;
            if (glVar.K) {
                bfVar.CD(-1753887480);
                fq.B(0, null, bfVar, 1);
            } else {
                bfVar.CD(1464087956);
            }
            bfVar.Z(false);
            String str4 = glVar.B;
            String text = ((h10.h) bhVar.B.get(bhVar.C.N())).getText();
            if (!glVar.M) {
                text = null;
            }
            k61.bn.B(str4, text, bfVar, 0);
            boolean zL = bfVar.L(glVar.C);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            c6 c6Var = (c6) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h0.ct.M(0, bfVar);
            }
            cf cfVar = (cf) objBV3;
            f3 f3VarBN = d2.BN(bfVar);
            c6 c6VarBS2 = h9.j.BS((p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new d65.z(c6Var, cfVar, (byte) 2)), bfVar);
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = h9.j.BH(o6.n.G);
                bfVar.CQ(objBV4);
            }
            c6 c6Var2 = (c6) objBV4;
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = h9.j.B0(bfVar);
                bfVar.CQ(objBV5);
            }
            p90.b8 b8Var = (p90.b8) objBV5;
            if (gVar2 == null) {
                bfVar.CD(1465638699);
                bfVar.Z(false);
                hVarB4 = null;
            } else {
                bfVar.CD(1465638700);
                hVarB4 = c2.B4(gVar2, bhVar, bfVar, iFM & 112);
                bfVar.Z(false);
            }
            Object objH = null;
            if (gVar2 != null && (fVar = gVar2.P) != null) {
                objH = fVar.H(bhVar);
            }
            if (objH == null) {
                objH = p52.bb.CF;
            }
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b02, bfVar);
            if (gjVar != null) {
                bfVar.CD(-1753829009);
                dVarB6 = k56.b.B6(p52.v.T(glVar, (o6.n) c6Var2.getValue(), Integer.valueOf(cfVar.N())), z8, true, false, bfVar, ((iFM >> 15) & 112) | 384, 24);
                bfVar.Z(false);
            } else {
                bfVar.CD(1466036367);
                bfVar.Z(false);
                dVarB6 = null;
            }
            if (dVarB6 != null) {
                bfVar.CD(1466196354);
                bfVar.Z(false);
            } else {
                if (hVarB4 != null) {
                    bfVar.CD(1466377890);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1753810820);
                    gl glVarB38 = gl.B38(glVar, null);
                    if (((Boolean) c6Var.getValue()).booleanValue()) {
                        z11 = z10;
                    }
                    zB3 = k67.bc_.B3(new p51.k(glVarB38, Boolean.valueOf(z11)), z8, bfVar);
                    bfVar.Z(false);
                }
                bVar = dVarB6 != null ? dVarB6.C : null;
                if (bVar == null) {
                    bfVar.CD(1466648184);
                    bVar = (p69.b) g51.r.C(bfVar, bfVar.M(zB3), new dh(b, zB3));
                } else {
                    bfVar.CD(-1753804706);
                }
                bfVar.Z(false);
                c6VarBS = h9.j.BS(bVar, bfVar);
                c6 c6VarBS3 = h9.j.BS((p69.b) g51.r.C(bfVar, bfVar.L(c6VarBS) | bfVar.N(glVar) | bfVar.L(f3VarBN), new dt(glVar, f3VarBN, c6VarBS, (byte) 16)), bfVar);
                final p69.g gVar3 = (p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS3) | bfVar.L(c6Var), new mx(c6VarBS3, c6Var, (byte) 14));
                p25.f fVar2 = (p25.f) bfVar.Q(p25.g.D);
                dm dmVar = (dm) bfVar.Q(cm.V);
                objBV = bfVar.BV();
                if (objBV == bsVar) {
                    e73.m mVar3 = new e73.m(c6VarBS, b);
                    objBV = k56.b.L(k56.cr.B6(wVar6, mVar3), mVar3);
                    bfVar.CQ(objBV);
                }
                wVar2 = (j6.w) objBV;
                bfVar.C8(-1753772752, glVar.C);
                if (gjVar == null) {
                    boolean z16 = glVar.M;
                }
                k67.fq.C3(bfVar, 2);
                c26.b5 b5Var = k67.fq.C;
                bfVar.Z(false);
                bfVar.C8(-1753758674, bfVar.BK(gjVar != null ? gl.B38(glVar, null) : null, Boolean.valueOf(zVar.C instanceof e73.s)));
                h10.k kVar = glVar.H ? new h10.k(g98.d.F.G7, strS) : null;
                str = glVar.D;
                str2 = str;
                if (str.length() == 0) {
                    str2 = null;
                }
                List list = bhVar.B;
                int iN = bhVar.C.N();
                boolean zH = p70.q.H(zVar.C, e73.v.CH);
                wVar3 = zVar.C;
                if (wVar3 instanceof e73.s) {
                    sVar = (e73.s) wVar3;
                } else {
                    sVar = null;
                }
                jfVar = sVar != null ? sVar.B : null;
                if (jfVar == null) {
                    bfVar.CD(1468536641);
                    bfVar.Z(false);
                    strN = null;
                } else {
                    bfVar.CD(-1753743168);
                    size = glVar.F.size();
                    if (jfVar instanceof jb) {
                        bfVar.CD(-1628580337);
                        strN = g35.f.N(R.plurals._0_resource_name_obfuscated_res_0x7f1200c8, size, bfVar);
                        bfVar.Z(false);
                    } else if (jfVar instanceof f88.jc) {
                        bfVar.CD(1053744579);
                        str3 = ((f88.jc) jfVar).B;
                        strN = str3;
                        if (str3 == null) {
                            bfVar.CD(-1628575698);
                            strN = g35.f.N(R.plurals._0_resource_name_obfuscated_res_0x7f1200c9, size, bfVar);
                        } else {
                            bfVar.CD(-1628576225);
                        }
                        bfVar.Z(false);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-1628571538);
                        strN = g35.f.N(R.plurals._0_resource_name_obfuscated_res_0x7f1200c9, size, bfVar);
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                }
                if (strN == null) {
                    strN = null;
                    if (((Boolean) c6Var.getValue()).booleanValue()) {
                        strN = strS2;
                    }
                }
                if (!glVar.B40()) {
                    strS2 = null;
                }
                String strN2 = g35.f.N(R.plurals._0_resource_name_obfuscated_res_0x7f1200ca, glVar.F.size(), bfVar);
                cls = null;
                i24 = 0;
                p77.b bVar2 = (p70.m) g51.r.C(bfVar, g51.r.D(iFM, 32), new dz(2, bhVar, cls, "", "4c3a4ebc6dff", i24, (byte) 27));
                if (gjVar == null) {
                    wVar2 = wVar6;
                }
                if (!glVar.B40() || z10) {
                    bfVar.CD(-1753686553);
                    if (glVar.B40()) {
                        mVar2 = new g59.m("options_only");
                    } else {
                        mVar2 = new g59.m("ordinary");
                    }
                    if (glVar.B40() && !glVar.H) {
                        z12 = glVar.J ? false : true;
                    }
                    wVarB9 = d2.B9(wVar6, z12, new e52.cr((Object) mVar2, g51.r.C(bfVar, bfVar.L(c6VarBS2), new e73.m(c6VarBS2, b44)), (byte) 23));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1753678634);
                    bfVar.Z(false);
                    wVarB9 = wVar6;
                }
                j6.w wVarTS = wVar2.TS(wVarB9);
                if (!z10) {
                    z13 = glVar.B40() ? false : true;
                }
                if (gjVar == null) {
                    z14 = glVar.J;
                }
                boolean z17 = hVarB4 != null;
                if (gVar2 == null) {
                    bfVar.CD(-1753663452);
                    bfVar.Z(false);
                    bpVar = h10.bn.CH;
                } else {
                    bfVar.CD(-1753661434);
                    i9.d dVarG2 = i9.k.G(841137260, new e04.g(gVar2, glVar, bhVar, b8Var, (byte) 13), bfVar);
                    if (hVarB4 != null) {
                        bfVar.CD(-1753651797);
                        dVarG = i9.k.G(532741025, new dr(gVar2, hVarB4, (byte) 15), bfVar);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1471465583);
                        bfVar.Z(false);
                        dVarG = null;
                    }
                    p69.g gVar4 = (p69.g) g51.r.C(bfVar, g51.r.D(iFM, 67108896), new e52.cr((Object) gVar2, (Object) bhVar, (byte) 22));
                    e73.f fVar3 = gVar2.P;
                    bpVar = new h10.bp(dVarG2, dVarG, gVar4, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(fVar3), new dd(0, fVar3, cls, "", "8f9f4c9e4e5f", i24, (byte) 11))));
                    bfVar.Z(false);
                }
                wVar4 = wVar6;
                if (glVar.K) {
                    wVar4 = f3VarBN.C;
                }
                j6.w wVarB0 = k56.b.B0(wVar4, (p69.g) g51.r.C(bfVar, false, new e58.m(c6Var2, (byte) 5)));
                if (dVarB6 != null || (wVar5 = dVarB6.D) == null) {
                    wVar5 = wVar6;
                }
                j6.w wVarC = n1.x.C(wVarB0.TS(wVar5), false, (p69.g) g51.r.C(bfVar, bfVar.L(strS), new e55.t(strS, (byte) 9)));
                p69.b bVar3 = (p69.b) g51.r.C(bfVar, g51.r.D(iFM, 32), new e67.m(bhVar, (byte) 6));
                p69.g gVar5 = (p69.g) g51.r.C(bfVar, bfVar.L(gVar3) | g51.r.D(iFM, 32), new p69.g() { // from class: e73.j
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b56 = b;
                        p51.b2 b2Var = p51.b2.B;
                        bh bhVar2 = bhVar;
                        p69.g gVar6 = gVar3;
                        int iIntValue = ((Integer) obj).intValue();
                        switch (b56) {
                            case 0:
                                gVar6.invoke(new d(bhVar2, iIntValue, (byte) 3));
                                break;
                            default:
                                gVar6.invoke(new d(bhVar2, iIntValue, (byte) 2));
                                break;
                        }
                        return b2Var;
                    }
                });
                p69.j jVar2 = (p69.j) g51.r.C(bfVar, bfVar.L(gVar3) | g51.r.D(iFM, 32), new dr(gVar3, bhVar, (byte) 14));
                p69.j jVar3 = (p69.j) bVar2;
                final byte b56 = 1;
                p69.g gVar6 = (p69.g) g51.r.C(bfVar, bfVar.L(gVar3) | g51.r.D(iFM, 32), new p69.g() { // from class: e73.j
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b510 = b56;
                        p51.b2 b2Var = p51.b2.B;
                        bh bhVar2 = bhVar;
                        p69.g gVar7 = gVar3;
                        int iIntValue = ((Integer) obj).intValue();
                        switch (b510) {
                            case 0:
                                gVar7.invoke(new d(bhVar2, iIntValue, (byte) 3));
                                break;
                            default:
                                gVar7.invoke(new d(bhVar2, iIntValue, (byte) 2));
                                break;
                        }
                        return b2Var;
                    }
                });
                p69.b bVar4 = (p69.b) g51.r.C(bfVar, bfVar.L(gVar3) | bfVar.N(objH) | g51.r.D(iFM, 256) | bfVar.N(glVar) | g51.r.D(iFM, 32), new e73.k((Object) gVar3, objH, (Object) jVar, (Object) glVar, (Object) bhVar, (byte) 0));
                p69.b bVar5 = (p69.b) g51.r.C(bfVar, g51.r.D(iFM, 67110912) | bfVar.N(glVar), new dt(gVar2, gVar, glVar, (byte) 15));
                p69.g gVar7 = (p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS3) | bfVar.N(fVar2) | bfVar.N(dmVar), new e21.k(fVar2, dmVar, c6VarBS3, (byte) 24));
                dVar = d73.l.H;
                if (dVar == null) {
                    dVar = new i9.d(57468717, new e28.b((byte) 19), false);
                    d73.l.H = dVar;
                }
                h10.bf.C(list, bVar3, iN, bpVar, gVar5, jVar2, jVar3, gVar6, bVar4, wVarC, kVar, str2, zH, false, strN, strS2, null, false, bVar5, false, strN2, gVar7, null, wVarTS, z13, z14, b5Var, z17, dVar, bfVar, 0, 0, 0, 3072, 1687625728, 2);
                bfVar.Z(false);
                z = true;
            }
            zB3 = false;
            if (dVarB6 != null) {
            }
            if (bVar == null) {
                bfVar.CD(1466648184);
                bVar = (p69.b) g51.r.C(bfVar, bfVar.M(zB3), new dh(b, zB3));
            } else {
                bfVar.CD(-1753804706);
            }
            bfVar.Z(false);
            c6VarBS = h9.j.BS(bVar, bfVar);
            c6 c6VarBS4 = h9.j.BS((p69.b) g51.r.C(bfVar, bfVar.L(c6VarBS) | bfVar.N(glVar) | bfVar.L(f3VarBN), new dt(glVar, f3VarBN, c6VarBS, (byte) 16)), bfVar);
            final p69.g gVar8 = (p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS4) | bfVar.L(c6Var), new mx(c6VarBS4, c6Var, (byte) 14));
            p25.f fVar4 = (p25.f) bfVar.Q(p25.g.D);
            dm dmVar2 = (dm) bfVar.Q(cm.V);
            objBV = bfVar.BV();
            if (objBV == bsVar) {
                e73.m mVar4 = new e73.m(c6VarBS, b);
                objBV = k56.b.L(k56.cr.B6(wVar6, mVar4), mVar4);
                bfVar.CQ(objBV);
            }
            wVar2 = (j6.w) objBV;
            bfVar.C8(-1753772752, glVar.C);
            if (gjVar == null) {
                boolean z18 = glVar.M;
            }
            k67.fq.C3(bfVar, 2);
            c26.b5 b5Var2 = k67.fq.C;
            bfVar.Z(false);
            bfVar.C8(-1753758674, bfVar.BK(gjVar != null ? gl.B38(glVar, null) : null, Boolean.valueOf(zVar.C instanceof e73.s)));
            if (glVar.H) {
            }
            str = glVar.D;
            str2 = str;
            if (str.length() == 0) {
                str2 = null;
            }
            List list2 = bhVar.B;
            int iN2 = bhVar.C.N();
            boolean zH2 = p70.q.H(zVar.C, e73.v.CH);
            wVar3 = zVar.C;
            if (wVar3 instanceof e73.s) {
                sVar = (e73.s) wVar3;
            } else {
                sVar = null;
            }
            if (sVar != null) {
            }
            if (jfVar == null) {
                bfVar.CD(1468536641);
                bfVar.Z(false);
                strN = null;
            } else {
                bfVar.CD(-1753743168);
                size = glVar.F.size();
                if (jfVar instanceof jb) {
                    bfVar.CD(-1628580337);
                    strN = g35.f.N(R.plurals._0_resource_name_obfuscated_res_0x7f1200c8, size, bfVar);
                    bfVar.Z(false);
                } else if (jfVar instanceof f88.jc) {
                    bfVar.CD(1053744579);
                    str3 = ((f88.jc) jfVar).B;
                    strN = str3;
                    if (str3 == null) {
                        bfVar.CD(-1628575698);
                        strN = g35.f.N(R.plurals._0_resource_name_obfuscated_res_0x7f1200c9, size, bfVar);
                    } else {
                        bfVar.CD(-1628576225);
                    }
                    bfVar.Z(false);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1628571538);
                    strN = g35.f.N(R.plurals._0_resource_name_obfuscated_res_0x7f1200c9, size, bfVar);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            if (strN == null) {
                strN = null;
                if (((Boolean) c6Var.getValue()).booleanValue()) {
                    strN = strS2;
                }
            }
            if (!glVar.B40()) {
                strS2 = null;
            }
            String strN3 = g35.f.N(R.plurals._0_resource_name_obfuscated_res_0x7f1200ca, glVar.F.size(), bfVar);
            cls = null;
            i24 = 0;
            p77.b bVar6 = (p70.m) g51.r.C(bfVar, g51.r.D(iFM, 32), new dz(2, bhVar, cls, "", "4c3a4ebc6dff", i24, (byte) 27));
            if (gjVar == null) {
                wVar2 = wVar6;
            }
            if (glVar.B40()) {
                bfVar.CD(-1753686553);
                if (glVar.B40()) {
                    mVar2 = new g59.m("options_only");
                } else {
                    mVar2 = new g59.m("ordinary");
                }
                if (glVar.B40()) {
                }
                wVarB9 = d2.B9(wVar6, z12, new e52.cr((Object) mVar2, g51.r.C(bfVar, bfVar.L(c6VarBS2), new e73.m(c6VarBS2, b44)), (byte) 23));
                bfVar.Z(false);
            } else {
                bfVar.CD(-1753686553);
                if (glVar.B40()) {
                    mVar2 = new g59.m("options_only");
                } else {
                    mVar2 = new g59.m("ordinary");
                }
                if (glVar.B40()) {
                }
                wVarB9 = d2.B9(wVar6, z12, new e52.cr((Object) mVar2, g51.r.C(bfVar, bfVar.L(c6VarBS2), new e73.m(c6VarBS2, b44)), (byte) 23));
                bfVar.Z(false);
            }
            j6.w wVarTS2 = wVar2.TS(wVarB9);
            if (!z10) {
                if (glVar.B40()) {
                }
            }
            if (gjVar == null) {
                if (glVar.J) {
                }
            }
            if (hVarB4 != null) {
            }
            if (gVar2 == null) {
                bfVar.CD(-1753663452);
                bfVar.Z(false);
                bpVar = h10.bn.CH;
            } else {
                bfVar.CD(-1753661434);
                i9.d dVarG3 = i9.k.G(841137260, new e04.g(gVar2, glVar, bhVar, b8Var, (byte) 13), bfVar);
                if (hVarB4 != null) {
                    bfVar.CD(-1753651797);
                    dVarG = i9.k.G(532741025, new dr(gVar2, hVarB4, (byte) 15), bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1471465583);
                    bfVar.Z(false);
                    dVarG = null;
                }
                p69.g gVar9 = (p69.g) g51.r.C(bfVar, g51.r.D(iFM, 67108896), new e52.cr((Object) gVar2, (Object) bhVar, (byte) 22));
                e73.f fVar5 = gVar2.P;
                bpVar = new h10.bp(dVarG3, dVarG, gVar9, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(fVar5), new dd(0, fVar5, cls, "", "8f9f4c9e4e5f", i24, (byte) 11))));
                bfVar.Z(false);
            }
            wVar4 = wVar6;
            if (glVar.K) {
                wVar4 = f3VarBN.C;
            }
            j6.w wVarB1 = k56.b.B0(wVar4, (p69.g) g51.r.C(bfVar, false, new e58.m(c6Var2, (byte) 5)));
            if (dVarB6 != null) {
                wVar5 = wVar6;
            } else {
                wVar5 = wVar6;
            }
            j6.w wVarC2 = n1.x.C(wVarB1.TS(wVar5), false, (p69.g) g51.r.C(bfVar, bfVar.L(strS), new e55.t(strS, (byte) 9)));
            p69.b bVar7 = (p69.b) g51.r.C(bfVar, g51.r.D(iFM, 32), new e67.m(bhVar, (byte) 6));
            p69.g gVar10 = (p69.g) g51.r.C(bfVar, bfVar.L(gVar8) | g51.r.D(iFM, 32), new p69.g() { // from class: e73.j
                @Override // p69.g
                public final Object invoke(Object obj) {
                    byte b510 = b;
                    p51.b2 b2Var = p51.b2.B;
                    bh bhVar2 = bhVar;
                    p69.g gVar11 = gVar8;
                    int iIntValue = ((Integer) obj).intValue();
                    switch (b510) {
                        case 0:
                            gVar11.invoke(new d(bhVar2, iIntValue, (byte) 3));
                            break;
                        default:
                            gVar11.invoke(new d(bhVar2, iIntValue, (byte) 2));
                            break;
                    }
                    return b2Var;
                }
            });
            p69.j jVar4 = (p69.j) g51.r.C(bfVar, bfVar.L(gVar8) | g51.r.D(iFM, 32), new dr(gVar8, bhVar, (byte) 14));
            p69.j jVar5 = (p69.j) bVar6;
            final byte b510 = 1;
            p69.g gVar11 = (p69.g) g51.r.C(bfVar, bfVar.L(gVar8) | g51.r.D(iFM, 32), new p69.g() { // from class: e73.j
                @Override // p69.g
                public final Object invoke(Object obj) {
                    byte b511 = b510;
                    p51.b2 b2Var = p51.b2.B;
                    bh bhVar2 = bhVar;
                    p69.g gVar12 = gVar8;
                    int iIntValue = ((Integer) obj).intValue();
                    switch (b511) {
                        case 0:
                            gVar12.invoke(new d(bhVar2, iIntValue, (byte) 3));
                            break;
                        default:
                            gVar12.invoke(new d(bhVar2, iIntValue, (byte) 2));
                            break;
                    }
                    return b2Var;
                }
            });
            p69.b bVar8 = (p69.b) g51.r.C(bfVar, bfVar.L(gVar8) | bfVar.N(objH) | g51.r.D(iFM, 256) | bfVar.N(glVar) | g51.r.D(iFM, 32), new e73.k((Object) gVar8, objH, (Object) jVar, (Object) glVar, (Object) bhVar, (byte) 0));
            p69.b bVar9 = (p69.b) g51.r.C(bfVar, g51.r.D(iFM, 67110912) | bfVar.N(glVar), new dt(gVar2, gVar, glVar, (byte) 15));
            p69.g gVar12 = (p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS4) | bfVar.N(fVar4) | bfVar.N(dmVar2), new e21.k(fVar4, dmVar2, c6VarBS4, (byte) 24));
            dVar = d73.l.H;
            if (dVar == null) {
                dVar = new i9.d(57468717, new e28.b((byte) 19), false);
                d73.l.H = dVar;
            }
            h10.bf.C(list2, bVar7, iN2, bpVar, gVar10, jVar4, jVar5, gVar11, bVar8, wVarC2, kVar, str2, zH2, false, strN, strS2, null, false, bVar9, false, strN3, gVar12, null, wVarTS2, z13, z14, b5Var2, z17, dVar, bfVar, 0, 0, 0, 3072, 1687625728, 2);
            bfVar.Z(false);
            z = true;
        } else {
            bfVar.C4();
            wVar6 = wVar;
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e73.l(zVar, bhVar, jVar, gVar, wVar6, z, z8, z10, gVar2, i);
        }
    }

    public static final void B5(j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        j6.w wVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-873363151);
        int iB5 = g51.d.B5(bfVar, wVar, i, 2, g51.d.G5(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            wVar2 = j6.s.CF;
            ds.B(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140cf2, bfVar), false, wVar2, false, null, g86.bp.CH, g86.b6.H, null, null, null, 0, null, null, false, bVar, bfVar, ((iB5 << 3) & 896) | 1769520, (iB5 << 15) & 458752, 32664);
        } else {
            bfVar.C4();
            wVar2 = wVar;
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bd4(bVar, wVar2, i, (byte) 7);
        }
    }

    public static final void B6(d29.n nVar, boolean z, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-695734247);
        int iGF = g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, nVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            if (nVar.L != null) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f140cc7;
                if (z) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140cc8;
                }
            } else {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f140cc4;
                if (z) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140cc5;
                }
            }
            d2.D(bVar2, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140cc6, bfVar), p52.v.T(new g90.r(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140cc3, bfVar), g90.q.CH, false, false, bVar, 12), new g90.r(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b5, bfVar), g90.q.CK, false, false, bVar2, 12)), null, g35.f.S(i24, bfVar), 0, false, null, bfVar, (iGF >> 9) & 14, 232);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf((byte) 12, i, (Object) nVar, (Object) bVar, (p51.d) bVar2, z);
        }
    }

    public static final void B7(d29.n nVar, p69.b bVar, fw fwVar, h9.m mVar, int i) {
        String strQ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(140982494);
        int iBB = g51.d.BB(bfVar, fwVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, nVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            String str = nVar.C;
            if (str == null) {
                str = "";
            }
            String strConcat = "/".concat(str);
            d29.z zVarB = nVar.B();
            if (zVarB == null) {
                bfVar.CD(-468330707);
                bfVar.Z(false);
                strQ = null;
            } else {
                bfVar.CD(-468330706);
                if (zVarB.equals(d29.x.CH)) {
                    strQ = d37.b5.Q(bfVar, 763786971, R.string._0_resource_name_obfuscated_res_0x7f140cce, bfVar, false);
                } else if (zVarB.equals(d29.s.CH)) {
                    strQ = d37.b5.Q(bfVar, 763789697, R.string._0_resource_name_obfuscated_res_0x7f140cca, bfVar, false);
                } else if (zVarB.equals(d29.t.CH)) {
                    strQ = d37.b5.Q(bfVar, 763792708, R.string._0_resource_name_obfuscated_res_0x7f140ccb, bfVar, false);
                } else if (zVarB instanceof d29.w) {
                    bfVar.CD(763795798);
                    strQ = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140ccd, new Object[]{((d29.w) zVarB).B}, bfVar);
                    bfVar.Z(false);
                } else {
                    if (!zVarB.equals(d29.v.CH)) {
                        throw d37.b5.W(763786151, false, bfVar);
                    }
                    strQ = d37.b5.Q(bfVar, 763799262, R.string._0_resource_name_obfuscated_res_0x7f140ccc, bfVar, false);
                }
                bfVar.Z(false);
            }
            String str2 = nVar.F;
            if (str2 == null || p79.x.D1(str2)) {
                str2 = null;
            }
            boolean z = true;
            e4.m mVar2 = new e4.m(16.0f, true, new bs((byte) 9));
            j6.s sVar = j6.s.CF;
            j6.w wVarB5 = e4.q.B5(dn.H(sVar, 1.0f), fwVar.B);
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarB5, e4.b5.B(mVar2, kVar, bfVar, 6));
            V(bVar, i9.k.G(1956503565, new e12.c(nVar, true ? 1 : 0), bfVar), i9.k.G(1838866796, new l2(strQ, strConcat, (byte) 4), bfVar), bfVar, ((iBB >> 3) & 14) | 432);
            if (str2 != null) {
                bfVar.CD(-1235078565);
                e4.m mVar3 = new e4.m(8.0f, true, new bs((byte) 9));
                j6.w wVarH = dn.H(sVar, 1.0f);
                j93.b3 b3Var = j93.b4.B;
                j93.x xVarB = j93.b4.B(bfVar);
                long jB6 = j93.bh.B6(xVarB.B.C2(), j93.bd.M(xVarB));
                j93.b4.B.getClass();
                g51.h.B(bfVar, e4.q.B6(d5.t.K(wVarH, jB6, j93.b3.J), 16.0f), e4.b5.B(mVar3, kVar, bfVar, 6));
                kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140ccf, bfVar), null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.S, bfVar, 0, 0, 131066);
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                z = true;
                Object obj = objBV;
                if (objBV == bsVar) {
                    int[] iArr = {0};
                    bfVar.CQ(iArr);
                    obj = iArr;
                }
                int[] iArr2 = (int[]) obj;
                boolean zL = bfVar.L(str2);
                Object objBV2 = bfVar.BV();
                Object obj2 = objBV2;
                if (zL || objBV2 == bsVar) {
                    int i24 = iArr2[0] + 1;
                    iArr2[0] = i24;
                    Integer numValueOf = Integer.valueOf(i24);
                    bfVar.CQ(numValueOf);
                    obj2 = numValueOf;
                }
                k63.n.Q(((Number) obj2).intValue(), i9.k.G(1082784504, new g8(str2, (byte) 7), bfVar), bfVar, 48);
                bfVar.Z(true);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1234116294);
                bfVar.Z(false);
            }
            bfVar.Z(z);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j9((Object) nVar, (Object) bVar, (Object) fwVar, i, (byte) 6);
        }
    }

    public static final void B8(lg lgVar, int i, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1965534505);
        int iS = g51.d.S(bfVar, i, i24, g51.d.F(bfVar, lgVar, i24, i24));
        byte b = 1;
        if (g51.d.J6(bfVar, iS)) {
            String str = lgVar != null ? ((br) lgVar).BV().C : null;
            h9.j.P(lgVar, str != null ? new fv(str) : null, (p69.j) g51.r.C(bfVar, g51.r.D(iS, 36), new m4(lgVar, i, b)), bfVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p5(lgVar, i, i24, b);
        }
    }

    public static final void B9(e80.r rVar, p69.b bVar, h9.m mVar, int i) {
        String strH7;
        long jBQ;
        n4.bs bsVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1470717200);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, rVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            g35.j jVarB = g35.k.B(bfVar);
            g51.h.B(bfVar, j6.s.CF, dc.B(new e4.m(12.0f, true, new bs((byte) 9)), j6.c.JZ, bfVar, 54));
            e80.m mVar2 = e80.m.CH;
            boolean zH = p70.q.H(rVar, mVar2);
            e80.n nVar = e80.n.CH;
            g86.bp bpVar = g86.bp.CH;
            if (zH) {
                bfVar.CD(1161164088);
                g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b65, bfVar), null, false, null, bpVar, g86.b6.H, null, null, null, 0, null, null, null, bVar, bfVar, 221184, (iG7 << 6) & 7168, 8142);
                bfVar.Z(false);
            } else if (rVar instanceof e80.p) {
                bfVar.CD(1161169850);
                h02.m.B(null, h02.s.CN, 0L, false, false, bfVar, 48, 29);
                bfVar.Z(false);
            } else {
                if (!(rVar instanceof e80.l) && !p70.q.H(rVar, nVar) && !(rVar instanceof e80.q)) {
                    throw d37.b5.W(1161162737, false, bfVar);
                }
                bfVar.CD(1161174352);
                bfVar.Z(false);
            }
            if (p70.q.H(rVar, mVar2) || (rVar instanceof e80.p)) {
                bfVar.CD(1637024594);
                bfVar.Z(false);
                strH7 = "";
            } else if (rVar instanceof e80.l) {
                strH7 = d37.b5.Q(bfVar, 1161187496, R.string._0_resource_name_obfuscated_res_0x7f1412d5, bfVar, false);
            } else if (p70.q.H(rVar, nVar)) {
                strH7 = d37.b5.Q(bfVar, 1161190916, R.string._0_resource_name_obfuscated_res_0x7f140b67, bfVar, false);
            } else {
                if (!(rVar instanceof e80.q)) {
                    throw d37.b5.W(1161183677, false, bfVar);
                }
                bfVar.CD(1161194141);
                bfVar.Z(false);
                e80.q qVar = (e80.q) rVar;
                strH7 = f07.x.H7(qVar.D, qVar.C, jVarB);
            }
            boolean z = rVar instanceof e80.q;
            if (z) {
                bfVar.CD(1161198551);
                j93.b3 b3Var = j93.b4.B;
                jBQ = j93.b4.B(bfVar).B.DR();
            } else {
                bfVar.CD(1161199705);
                j93.b3 b3Var2 = j93.b4.B;
                jBQ = j93.b4.B(bfVar).B.BQ();
            }
            bfVar.Z(false);
            if (z) {
                bfVar.CD(1161202800);
                bsVar = j93.b4.D(bfVar).W.B.N;
            } else {
                bfVar.CD(1161203989);
                bsVar = j93.b4.D(bfVar).W.B.R;
            }
            bfVar.Z(false);
            kt.C(strH7, n1.x.C(new e4.cj(1.0f, false), false, (p69.g) g51.r.C(bfVar, false, new ch((byte) 4))), jBQ, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131064);
            if (rVar instanceof e80.l) {
                bfVar.CD(1637760567);
                g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412f0, bfVar), null, false, null, bpVar, g86.b6.H, null, null, null, 0, null, null, null, bVar, bfVar, 221184, (iG7 << 6) & 7168, 8142);
                bfVar.Z(false);
            } else {
                bfVar.CD(1637913366);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e41.b3(rVar, bVar, i, (byte) 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    public static final void BB(mm mmVar, e58.b6 b6Var, df dfVar, l55.b bVar, p69.b bVar2, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(448077171);
        int iGJ = g51.d.GJ(bfVar, bVar2, i, g51.d.HF(bfVar, bVar, i, g51.d.BB(bfVar, dfVar, i, g51.d.H7(bfVar, b6Var, i, g51.d.F(bfVar, mmVar, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            if ((iGJ & 7168) != 2048) {
                z = false;
                if ((iGJ & 4096) != 0 && bfVar.L(bVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object objBV = bfVar.BV();
            if (z || objBV == h9.l.B) {
                p70.h hVarB = p70.b8.B(d3.class);
                l55.c cVarC = bVar.C(hVarB);
                if (cVarC == null) {
                    cVarC = new d3();
                    bVar.D(hVarB, cVarC);
                }
                objBV = (d3) cVarC;
                bfVar.CQ(objBV);
            }
            d3 d3Var = (d3) objBV;
            h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iGJ, 4) | bfVar.N(d3Var), new e56.bf((Object) mmVar, (Object) d3Var, (byte) 5)), bfVar);
            c6 c6VarBS = h9.j.BS(bfVar.Q(cm.X), bfVar);
            p69.b bVar3 = (p69.b) g51.r.C(bfVar, g51.r.D(iGJ, 260), new e56.bf((Object) mmVar, (Object) dfVar, (byte) 6));
            boolean zD = g51.r.D(iGJ, 16384) | bfVar.N(d3Var) | g51.r.D(iGJ, 4) | bfVar.L(bVar3) | g51.r.D(iGJ, 256) | bfVar.L(c6VarBS);
            boolean z8 = true;
            if ((iGJ & 112) != 32 && ((iGJ & 64) == 0 || !bfVar.N(b6Var))) {
                z8 = false;
            }
            l01.m.G((p69.g) g51.r.C(bfVar, zD | z8, new d98.m4((Object) d3Var, (Object) mmVar, (Object) bVar3, (Object) dfVar, (Object) c6VarBS, (Object) bVar2, (Object) b6Var, (byte) 1)), bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e10.c((Object) mmVar, (Object) b6Var, (Object) dfVar, (Object) bVar, bVar2, i, (byte) 9);
        }
    }

    public static final void BC(cc9 cc9Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1010377255);
        int iF = g51.d.F(bfVar, cc9Var, i, i);
        if (g51.d.J9(bfVar, iF)) {
            h9.j.J(cc9Var, (p69.g) g51.r.C(bfVar, g51.r.D(iF, 4), new e56.h(cc9Var, (byte) 2)), bfVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fs(cc9Var, i, (byte) 21);
        }
    }

    public static final void BD(final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final String str, final p69.b bVar4, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-45541839);
        e4.b3 b3Var = e4.b3.B;
        int iGM = g51.d.GM(bfVar, bVar4, i, g51.d.CB(bfVar, str, i, g51.d.GF(bfVar, bVar3, i, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, b3Var, i, i)))))) | 1572864;
        if (g51.d.JD(bfVar, iGM)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = d37.b5.G(false, bfVar);
            }
            c6 c6Var = (c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new d95.m(false);
                bfVar.CQ(objBV2);
            }
            d95.m mVar2 = (d95.m) objBV2;
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(iGM, 2048) | bfVar.N(mVar2), new f04.q(bVar3, mVar2, c6Var)));
            if (((Boolean) c6Var.getValue()).booleanValue()) {
                boolean zBooleanValue = ((Boolean) bVar.invoke()).booleanValue();
                boolean zB2 = j77.z.B2(bfVar);
                j93.b3 b3Var2 = j93.b4.B;
                j93.b4.B(bfVar).B0.getClass();
                j93.f.C.getClass();
                j93.d dVar = j93.d.B;
                long jD = k3.b1.D(-10846308545855488L, zB2 ? 0.5f : 1.0f);
                j6.s sVar = j6.s.CF;
                j6.w wVarC = n1.x.C(b3Var.C(sVar), false, (p69.g) g51.r.C(bfVar, false, new f04.bp((byte) 5)));
                j6.m mVar3 = j6.c.CF;
                g51.h.B(bfVar, wVarC, e4.z.D(mVar3, false));
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = h9.j.BH(null);
                    bfVar.CQ(objBV3);
                }
                c6 c6Var2 = (c6) objBV3;
                e4.z.B(m1.x.R(b3Var.C(sVar), (p69.g) g51.r.C(bfVar, false, new e58.m(c6Var2, (byte) 23))), bfVar, 0);
                j6.m mVar4 = j6.c.CN;
                e4.z.B(k56.cr.W(k56.cr.B5(dn.H(b3Var.B(sVar, mVar4), 1.0f), (p69.b) g51.r.C(bfVar, g51.r.D(iGM, 131072), new e96.b4(bVar4, (byte) 3))), j93.b4.B(bfVar).D3, null, null, bfVar, 384, 12), bfVar, 0);
                if (k26.h.BH(bfVar)) {
                    bfVar.CD(1320141297);
                    k3.b1 b1Var = new k3.b1(jD);
                    if (!zBooleanValue) {
                        b1Var = null;
                    }
                    d95.k.B(androidx.compose.ui.platform.b.B(dn.K(dn.H(b3Var.B(sVar, mVar4), 1.0f), 200.0f), "talk-bar-hold-still-gradient"), b1Var, bfVar, 0);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1320499161);
                    d95.g.B(null, mVar2, false, true, e4.h.D(dn.H(dn.P(b3Var.B(sVar, mVar4)), 1.0f), 1.0f, false), zBooleanValue ? new k3.b1(jD) : null, false, bfVar, 3526, 64);
                    bfVar.Z(false);
                }
                if (zBooleanValue) {
                    bfVar.CD(1322437591);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1321221926);
                    o6.d dVar2 = (o6.d) bfVar.Q(cm.H);
                    m1.bh bhVar = (m1.bh) c6Var2.getValue();
                    k2.f fVar = (k2.f) bVar2.invoke();
                    if (bhVar == null || fVar == null) {
                        bfVar.CD(1322427671);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1321390752);
                        float f = m1.x.M(bhVar).BV(bhVar, true).C;
                        float fD9 = dVar2.D9(10.0f);
                        j6.w wVarB = b3Var.B(sVar, j6.c.CG);
                        float f22 = (fVar.C - f) - fD9;
                        if (f22 < 0.0f) {
                            f22 = 0.0f;
                        }
                        g51.h.B(bfVar, dn.B5(dn.K(wVarB, dVar2.D3(f22)), j6.c.K0, true), e4.z.D(mVar3, false));
                        kt.C(str, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, false, new f04.bp((byte) 6))), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, (iGM >> 12) & 14, 0, 131064);
                        bfVar.Z(true);
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                }
                bfVar.Z(true);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: f04.df
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                d74.bm.BD(bVar, bVar2, bVar3, str, bVar4, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                d74.bm.BD(bVar, bVar2, bVar3, str, bVar4, (h9.m) obj, iC3);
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
            jVar = new p69.j() { // from class: f04.df
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i24 | 1);
                            d74.bm.BD(bVar, bVar2, bVar3, str, bVar4, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i24 | 1);
                            d74.bm.BD(bVar, bVar2, bVar3, str, bVar4, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    public static final void BF(d5 d5Var, mm mmVar, b50 b50Var, df dfVar, e58.j jVar, e58.b7 b7Var, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1804002101);
        int iHM = g51.d.HM(bfVar, b7Var, i, g51.d.HJ(bfVar, jVar, i, g51.d.BT(bfVar, dfVar, i, g51.d.BB(bfVar, b50Var, i, g51.d.V(bfVar, mmVar, i, g51.d.F(bfVar, d5Var, i, i))))));
        if (g51.d.J5(bfVar, iHM)) {
            boolean zD = g51.r.D(iHM, 36) | g51.r.D(iHM, 256);
            int i24 = 458752 & iHM;
            if (i24 != 131072) {
                z = false;
                if ((iHM & 262144) != 0 && bfVar.N(b7Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            h9.j.R((p69.b) g51.r.C(bfVar, zD | z, new gd(mmVar, d5Var, b50Var, b7Var, (byte) 29)), bfVar);
            c6 c6VarBS = h9.j.BS(bfVar.Q(cm.X), bfVar);
            boolean zL = bfVar.L(c6VarBS) | g51.r.D(iHM, 36) | g51.r.D(iHM, 2048);
            if ((57344 & iHM) != 16384) {
                z8 = false;
                if ((32768 & iHM) != 0 && bfVar.N(jVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z10 = zL | z8;
            boolean z11 = true;
            if (i24 != 131072 && ((iHM & 262144) == 0 || !bfVar.N(b7Var))) {
                z11 = false;
            }
            l01.m.G((p69.g) g51.r.C(bfVar, g51.r.D(iHM, 256) | z11 | z10, new d98.m4((Object) d5Var, (Object) mmVar, (Object) dfVar, (Object) c6VarBS, (Object) jVar, (Object) b7Var, (Object) b50Var, (byte) 2)), bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.ch((byte) 19, i, (Object) d5Var, (Object) mmVar, (Object) b50Var, (Object) dfVar, (Object) jVar, (Object) b7Var);
        }
    }

    public static final void BG(j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(269916610);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.G5(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            byte b = 9;
            g51.h.B(bfVar, e4.q.B6(h10.bf.W(dn.H(wVar, 1.0f), null, false, bfVar, 0, 3), 16.0f), e4.b5.B(new e4.m(16.0f, true, new bs(b)), j6.c.K3, bfVar, 48));
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b04, bfVar);
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.K;
            kt.C(strS, n1.x.C(dn.H(j6.s.CF, 1.0f), false, (p69.g) g51.r.C(bfVar, false, new cg(b))), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131064);
            g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b6, bfVar), null, false, null, g86.bp.CH, g86.b6.H, null, null, null, 0, null, null, null, bVar, bfVar, 221184, (iB5 << 9) & 7168, 8142);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bd4(bVar, wVar, i, (byte) 10);
        }
    }

    public static final void BH(e73.b0 b0Var, p69.g gVar, j6.w wVar, h9.m mVar, int i) {
        String strS;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(112531108);
        int iBN = g51.d.BN(bfVar, wVar, i, 4, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, b0Var, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            gl glVar = b0Var.B;
            if (glVar.H || glVar.D.length() == 0) {
                bfVar.CD(768220399);
                boolean z = glVar.H;
                int i24 = R.string._0_resource_name_obfuscated_res_0x7f141b1e;
                if (z) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f141b20;
                }
                strS = g35.f.S(i24, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(768221065);
                bfVar.Z(false);
                strS = glVar.D;
            }
            p69.b bVar = (p69.b) g51.r.C(bfVar, g51.r.D(iBN, 32) | bfVar.N(glVar), new e56.bf((Object) gVar, (Object) glVar, (byte) 21));
            p69.g gVar2 = (p69.g) g51.r.C(bfVar, bfVar.L(strS), new e55.t(strS, (byte) 8));
            wVar = j6.s.CF;
            BG(n1.x.C(wVar, false, gVar2), bVar, bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cn((Object) b0Var, (Object) gVar, (Object) wVar, i, (byte) 14);
        }
    }

    public static final void BJ(g86.b8 b8Var, bt btVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(948064226);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, btVar, i, g51.d.F(bfVar, b8Var, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1416c2, bfVar);
            j6.s sVar = j6.s.CF;
            i9.d dVar = rt.D;
            if (dVar == null) {
                dVar = new i9.d(-1107181216, new km((byte) 25), false);
                rt.D = dVar;
            }
            g86.w.C(strS, sVar, false, dVar, btVar, b8Var, null, null, null, 0, null, null, null, bVar, bfVar, ((iGB << 9) & 57344) | 3072 | ((iGB << 15) & 458752), (iGB << 3) & 7168, 8132);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cn((Object) b8Var, (Object) btVar, (Object) bVar, i, (byte) 11);
        }
    }

    public static final void BK(int i, h9.m mVar, j6.w wVar, String str, String str2, p69.b bVar, boolean z) {
        h9.bf bfVar;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(1800839291);
        j6.w wVar2 = wVar;
        int iCN = g51.d.CN(bfVar2, wVar2, i, 16, g51.d.GF(bfVar2, bVar, i, g51.d.BC(bfVar2, z, i, g51.d.V(bfVar2, str2, i, g51.d.F(bfVar2, str, i, i)))));
        if (g51.d.J8(bfVar2, iCN)) {
            h15.v vVarG = h15.n.G(bfVar2);
            h13.n nVarL = h12.c.L(false, bfVar2, 1);
            n4.bs bsVar = vVarG.B;
            j93.b3 b3Var = j93.b4.B;
            h15.v vVarB38 = h15.v.B38(vVarG, null, bsVar, null, 0, j93.b4.B(bfVar2).B.BW(), 29);
            j6.s sVar = j6.s.CF;
            bfVar = bfVar2;
            h12.r.P(str, bVar, z, dn.H(sVar, 1.0f), str2, null, null, false, null, 0, null, nVarL, vVarB38, null, null, null, null, null, null, bfVar, (iCN & 14) | ((iCN >> 6) & 112) | (iCN & 896) | ((iCN << 9) & 57344), 0, 518112);
            wVar2 = sVar;
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d77.b0(str, str2, z, bVar, wVar2, i, (byte) 1);
        }
    }

    public static final void BL(String str, Object obj, List list, p69.k kVar, p69.g gVar, j6.w wVar, boolean z, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-62207735);
        int iDN = g51.d.DN(bfVar, z, i, i24, g51.d.D5(bfVar, wVar, i, i24, g51.d.GJ(bfVar, gVar, i, g51.d.GF(bfVar, kVar, i, g51.d.HB(bfVar, list, i, g51.d.H7(bfVar, obj, i, g51.d.F(bfVar, str, i, i)))))));
        if (g51.d.JD(bfVar, iDN)) {
            wVar = j6.s.CF;
            if ((i24 & 64) != 0) {
                z = false;
            }
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            boolean z8 = ((o6.d) bfVar.Q(cm.H)).D7() > 1.3f;
            boolean z10 = !z;
            i9.d dVar = null;
            if (z && (dVar = nx.C) == null) {
                dVar = new i9.d(-502365978, new d81.q((byte) 11), false);
                nx.C = dVar;
            }
            h13.j.B(null, str, (p69.b) g51.r.C(bfVar, false, new d77.bh(c6Var, (byte) 18)), n1.x.C(dn.H(wVar, 1.0f), false, (p69.g) g51.r.C(bfVar, false, new d92.bt((byte) 6))), dVar, null, 0, null, null, z10, null, h12.c.P(bfVar), h12.c.F(bfVar), 0.0f, null, null, 0.0f, 0L, null, null, 0, 0, null, i9.k.G(2117642893, new bd5((Object) kVar, obj, z8, (byte) 4), bfVar), z8 ? new h01.b1(0, j6.c.K1) : new h01.b1(1, 2), ((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, false, new d77.bh(c6Var, (byte) 19)), i9.k.G(1080062311, new c27.b0(str, c6Var, list, kVar, obj, gVar), bfVar), null, null, null, null, bfVar, ((iDN << 3) & 112) | 390, 0, 14158848, 0, 1887430112, 3);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d79.bh((Object) str, obj, (Object) list, (p51.d) kVar, (Object) gVar, (Object) wVar, z, i, i24, (byte) 1);
        }
    }

    public static final void BM(p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1907468962);
        int iG7 = g51.d.G7(bfVar, bVar2, i, g51.d.G5(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            d2.D(bVar2, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1428af, bfVar), p52.v.S(new g90.r(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412c1, bfVar), null, false, false, bVar, 14)), null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1428ae, bfVar), 0, false, null, bfVar, (iG7 >> 3) & 14, 232);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d79.k(bVar, bVar2, i, (byte) 4);
        }
    }

    public static final boolean BN(h5 h5Var, lq lqVar) {
        h4 h4Var = (h4) h5Var.F.B.getValue();
        lq lqVar2 = h4Var != null ? h4Var.B : null;
        String str = lqVar2 != null ? lqVar2.D : null;
        String str2 = lqVar.D;
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f3  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
    
        if ((r13 instanceof e38.b7) != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final e38.t BP(e38.cm r12, e38.bq r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d74.bm.BP(e38.cm, e38.bq, java.lang.String):e38.t");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004a A[LOOP:1: B:9:0x0044->B:11:0x004a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:14:0x0076  */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    public static final Map BQ(List list, i5.c cVar) {
        ArrayList arrayList;
        Iterator it;
        String string;
        p51.k kVar;
        ArrayList arrayListF2 = p52.b2.F2(list, cVar);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListF2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListF2.get(i);
            i++;
            p51.k kVar2 = (p51.k) obj;
            g9 g9Var = (g9) kVar2.CF;
            h10.j jVar = (h10.j) kVar2.CG;
            if (jVar.B42()) {
                String str = g9Var.B;
                List listDC = p52.b2.DC(jVar.B);
                arrayList = new ArrayList(p52.b3.B5(listDC, 10));
                it = listDC.iterator();
                while (it.hasNext()) {
                    arrayList.add(((gh) g9Var.D.N().get(((Number) it.next()).intValue())).B);
                }
                string = p79.x.FG(jVar.C).toString();
                if (string.length() == 0) {
                    string = null;
                }
                kVar = new p51.k(str, new l7(arrayList, string));
            } else {
                kVar = null;
                if (jVar.D) {
                    String str2 = g9Var.B;
                    List listDC2 = p52.b2.DC(jVar.B);
                    arrayList = new ArrayList(p52.b3.B5(listDC2, 10));
                    it = listDC2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((gh) g9Var.D.N().get(((Number) it.next()).intValue())).B);
                    }
                    string = p79.x.FG(jVar.C).toString();
                    if (string.length() == 0) {
                        string = null;
                    }
                    kVar = new p51.k(str2, new l7(arrayList, string));
                }
            }
            if (kVar != null) {
                arrayList2.add(kVar);
            }
        }
        return p52.bk.BQ(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    public static f0.b BR(f0.b8 b8Var, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        e0.b7 b7Var = (e0.b7) bfVar.Q(e0.b9.B);
        o6.r rVar = (o6.r) bfVar.Q(cm.N);
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(b8Var)) {
            z = (i & 6) == 4;
        }
        boolean zL = bfVar.L(b7Var) | z | bfVar.J(rVar.ordinal());
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new f0.b(b8Var, b7Var, rVar);
            bfVar.CQ(objBV);
        }
        return (f0.b) objBV;
    }

    public static g7 BS(f0.b8 b8Var, d3.p pVar, h9.m mVar, int i, int i24) {
        f0.b2 b2Var = new f0.b2();
        d3.b3 b3VarB = fm.B(mVar);
        if ((i24 & 8) != 0) {
            pVar = d3.h.B6(0.0f, 400.0f, Float.valueOf(1.0f), 1);
        }
        h9.bf bfVar = (h9.bf) mVar;
        o6.d dVar = (o6.d) bfVar.Q(cm.H);
        o6.r rVar = (o6.r) bfVar.Q(cm.N);
        boolean z = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.L(b8Var)) && (i & 6) != 4) {
            z = false;
        }
        boolean z8 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.L(b3VarB)) && (i & 384) != 256) {
            z8 = false;
        }
        boolean z10 = z | z8;
        boolean z11 = true;
        if ((((i & 7168) ^ 3072) <= 2048 || !bfVar.L(pVar)) && (i & 3072) != 2048) {
            z11 = false;
        }
        boolean z12 = z10 | z11;
        boolean z13 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(b2Var)) && (i & 48) != 32) {
            z13 = false;
        }
        boolean zL = bfVar.L(dVar) | z13 | z12 | bfVar.J(rVar.ordinal());
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new e1.k(new e1.c(b8Var, new cr(b8Var, rVar, (byte) 16), b2Var), b3VarB, pVar);
            bfVar.CQ(objBV);
        }
        return (g7) objBV;
    }

    public static final boolean BT(e38.bt btVar) {
        ArrayList arrayListBF = ((e38.cm) btVar).BF();
        if (arrayListBF.isEmpty()) {
            return false;
        }
        int size = arrayListBF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBF.get(i);
            i++;
            e38.bq bqVar = (e38.bq) obj;
            if (bqVar instanceof e38.bj) {
                e38.bj bjVar = (e38.bj) bqVar;
                if ((bjVar.BN() instanceof e38.bm) && bjVar.M2() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean BV(e38.bt btVar) {
        ArrayList arrayListBF = ((e38.cm) btVar).BF();
        if (arrayListBF.isEmpty()) {
            return false;
        }
        int size = arrayListBF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBF.get(i);
            i++;
            e38.bq bqVar = (e38.bq) obj;
            if ((bqVar instanceof e38.bj) && ((e38.bj) bqVar).BN() != null) {
                return true;
            }
        }
        return false;
    }

    public static final boolean BW(e38.bt btVar) {
        ArrayList arrayListBF = ((e38.cm) btVar).BF();
        if (arrayListBF.isEmpty()) {
            return false;
        }
        int size = arrayListBF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBF.get(i);
            i++;
            e38.bq bqVar = (e38.bq) obj;
            if (bqVar instanceof e38.bj) {
                e38.bj bjVar = (e38.bj) bqVar;
                if (bjVar.BN() != null && (!(bjVar.BN() instanceof e38.bm) || bjVar.M2() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean BX(g6 g6Var) {
        return g6Var.B != null || g6Var.G.length() > 0;
    }

    public static p69.j BZ() {
        i9.d dVar = L;
        if (dVar != null) {
            return dVar;
        }
        i9.d dVar2 = new i9.d(22172800, new h1((byte) 29), false);
        L = dVar2;
        return dVar2;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:94:0x015c  */
    public static final void C(k58.bb bbVar, String str, String str2, p69.j jVar, e58.f fVar, j6.w wVar, df dfVar, p93.p pVar, p69.b bVar, p69.b bVar2, l01.bd bdVar, h9.m mVar, int i, int i24, int i39) {
        int i100;
        boolean z;
        boolean z8;
        l55.c cVarF;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1172022873);
        int iV = g51.d.V(bfVar, str, i, g51.d.F(bfVar, bbVar, i, i));
        if ((i & 384) == 0) {
            iV |= bfVar.L(str2 != null ? new k32.dn(str2) : null) ? 256 : 128;
        }
        int iCT = g51.d.CT(bfVar, wVar, i, g51.d.CB(bfVar, fVar, i, g51.d.GF(bfVar, jVar, i, iV)));
        int i101 = i39 & 32;
        if (i101 != 0) {
            iCT |= 1572864;
        } else if ((1572864 & i) == 0) {
            iCT |= bfVar.L(dfVar) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            int i102 = 4194304;
            if ((i39 & 64) == 0) {
                if ((16777216 & i) == 0 ? bfVar.L(pVar) : bfVar.N(pVar)) {
                    i102 = 8388608;
                }
            }
            iCT |= i102;
        }
        int i103 = i39 & 128;
        if (i103 != 0) {
            iCT |= 100663296;
        } else if ((100663296 & i) == 0) {
            iCT |= bfVar.N(bVar) ? 67108864 : 33554432;
        }
        int i104 = i39 & 256;
        if (i104 != 0) {
            iCT |= 805306368;
        } else if ((i & 805306368) == 0) {
            iCT |= bfVar.N(bVar2) ? 536870912 : 268435456;
        }
        int i105 = i39 & 512;
        if (i105 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 = i24 | ((i24 & 8) == 0 ? bfVar.L(bdVar) : bfVar.N(bdVar) ? 4 : 2);
            }
        }
        if ((306783379 & iCT) == 306783378) {
            z = (i100 & 3) != 2;
        }
        if (bfVar.C1(z, iCT & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if (i101 != 0) {
                    dfVar = null;
                }
                if ((i39 & 64) != 0) {
                    iCT &= -29360129;
                    pVar = p93.n.CF;
                }
                if (i103 != 0) {
                    bVar = null;
                }
                if (i104 != 0) {
                    bVar2 = (p69.b) g51.r.C(bfVar, false, new c26.b5((byte) 13));
                }
                if (i105 != 0) {
                    bdVar = null;
                }
            } else {
                bfVar.C4();
                if ((i39 & 64) != 0) {
                    iCT &= -29360129;
                }
            }
            bfVar.B0();
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            b55 b55Var = (b55) g17.b.C(b55.class, bfVar);
            g73.b bVar3 = (g73.b) g17.b.C(g73.b.class, bfVar);
            h9.b7 b7Var = l01.bf.B;
            l01.bd bdVar2 = (l01.bd) bfVar.Q(b7Var);
            l01.bd bdVar3 = bdVar2;
            if (bdVar != null) {
                bdVar3 = bdVar;
            }
            l58.n nVarD = bdVar3.B.D();
            if (dfVar == null) {
                z8 = bdVar != null;
            }
            p69.b bVarBF = k67.bc_.BF(bfVar);
            e59.h hVar = (e59.h) g17.b.C(e59.h.class, bfVar);
            boolean zD = g51.r.D(iCT, 32);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            Object obj = objBV;
            if (zD || objBV == bsVar) {
                e58.b1 b1Var = (e58.b1) l01.b.H(nVarD, str, g51.p.B(e58.b1.class));
                bfVar.CQ(b1Var);
                obj = b1Var;
            }
            e58.b1 b1Var2 = (e58.b1) obj;
            boolean zD2 = g51.r.D(iCT, 32);
            Object objBV2 = bfVar.BV();
            boolean z10 = false;
            boolean z11 = false;
            Object obj2 = objBV2;
            if (zD2 || objBV2 == bsVar) {
                e58.j jVar2 = new e58.j(bdVar3.B.B(), str);
                l01.bt.F(bdVar3, str, new dd(0, jVar2, z11 ? 1 : 0, "", "51585b957b03", 0, (byte) 6));
                bfVar.CQ(jVar2);
                obj2 = jVar2;
            }
            e58.j jVar3 = (e58.j) obj2;
            boolean zD3 = g51.r.D(iCT, 32);
            Object objBV3 = bfVar.BV();
            Object obj3 = objBV3;
            if (zD3 || objBV3 == bsVar) {
                d44.cz czVar = new d44.cz((Object) jVar, (Object) hVar, (Object) b55Var, (Object) b1Var2, (Object) dfVar, (Object) str2, (Object) bbVar, (Object) bVar3, (byte) 6);
                l55.b bVar4 = jVar3.B;
                String str3 = jVar3.D;
                l55.c cVarC = bVar4.C(str3);
                if (cVarC == null) {
                    cVarC = new e58.h((e58.b6) czVar.invoke());
                    bVar4.D(str3, cVarC);
                }
                e58.h hVar2 = (e58.h) cVarC;
                int i106 = hVar2.CG;
                hVar2.CG = i106 + 1;
                if (i106 == 0 && hVar2.CH != nVarD) {
                    String str4 = jVar3.C;
                    g51.n nVarB = g51.p.B(e58.b1.class);
                    bx bxVar = new bx(hVar2, (byte) 21);
                    if (nVarD.F(str4)) {
                        nVarD = null;
                    } else {
                        nVarD.D(str4, nVarB, bxVar);
                    }
                    hVar2.CH = nVarD;
                }
                e58.b6 b6Var = hVar2.CF;
                b6Var.H(jVar);
                bfVar.CQ(b6Var);
                obj3 = b6Var;
            }
            e58.b6 b6Var2 = (e58.b6) obj3;
            Object objBV4 = bfVar.BV();
            Object obj4 = objBV4;
            if (objBV4 == bsVar) {
                boolean[] zArr = {false};
                bfVar.CQ(zArr);
                obj4 = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj4;
            h9.j.J(b6Var2, (p69.g) g51.r.C(bfVar, bfVar.N(jVar3) | bfVar.L(bVarBF) | bfVar.N(zArr2), new e21.k(jVar3, bVarBF, zArr2, (byte) 20)), bfVar);
            b50 b50VarB = b6Var2.B();
            int iN = b6Var2.P.N();
            l58.h hVar3 = b6Var2.M;
            g74.b0 b0VarD = g74.q.D(bfVar);
            boolean zBooleanValue = ((Boolean) bfVar.Q(k58.b0.H)).booleanValue();
            boolean zL = bfVar.L(b50VarB) | bfVar.J(iN);
            Object objBV5 = bfVar.BV();
            Object obj5 = objBV5;
            if (zL || objBV5 == bsVar) {
                wl wlVar = new wl((Object) b2Var, (Object) b50VarB, (Object) dfVar, (Object) hVar3, (Object) b0VarD, zBooleanValue, (byte) 7);
                l55.b bVar5 = jVar3.B;
                String strB = jVar3.B(iN);
                e58.g gVarF = jVar3.F(iN);
                if (gVarF != null) {
                    if (!gVarF.CH) {
                        gVarF = null;
                    }
                    if (gVarF != null && (cVarF = bVar5.F(strB)) != null) {
                        cVarF.onDestroy();
                    }
                }
                l55.c cVarC2 = bVar5.C(strB);
                if (cVarC2 == null) {
                    cVarC2 = new e58.g(new e58.b((l55.c) wlVar.invoke(), new e58.b0(hVar3)));
                    bVar5.D(strB, cVarC2);
                }
                e58.g gVar = (e58.g) cVarC2;
                gVar.CG++;
                e58.b bVar6 = gVar.CF;
                bfVar.CQ(bVar6);
                obj5 = bVar6;
            }
            e58.b bVar7 = (e58.b) obj5;
            mm mmVar = (mm) bVar7.B;
            h9.j.J(bVar7, (p69.g) g51.r.C(bfVar, bfVar.N(zArr2) | bfVar.M(z8) | bfVar.J(iN) | bfVar.N(b6Var2) | g51.r.D(iCT, 1064960) | bfVar.L(mmVar) | bfVar.N(hVar) | bfVar.N(jVar3) | bfVar.L(b50VarB) | g51.r.D(iCT, 536871168) | bfVar.L(bVarBF), new d81.b6(zArr2, z8, iN, b6Var2, fVar, dfVar, mmVar, hVar, b50VarB, str2, bVar2, jVar3, bVarBF)), bfVar);
            h9.j.H(bVar7, bdVar2, (p69.g) g51.r.C(bfVar, bfVar.N(bVar7) | bfVar.N(bdVar2), new e52.cr((Object) bVar7, (Object) bdVar2, (byte) 11)), bfVar);
            Object objBV6 = bfVar.BV();
            Object obj6 = objBV6;
            if (objBV6 == bsVar) {
                cj cjVarBH = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(cjVarBH);
                obj6 = cjVarBH;
            }
            c6 c6Var = (c6) obj6;
            c6 c6VarBS = h9.j.BS(jVar, bfVar);
            if (bVar == null || !b50VarB.D) {
                bfVar.CD(1950773833);
                bfVar.Z(false);
            } else {
                bfVar.CD(1950503792);
                c6 c6VarBS2 = h9.j.BS(bVar, bfVar);
                h9.j.L(bfVar, bVar7, (p69.j) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.N(bVar7) | bfVar.L(c6VarBS2), new e54.cr(bVar7, mmVar, c6VarBS2, z10, (byte) 6)));
                bfVar.Z(false);
            }
            if (dfVar == null || !(fVar instanceof e58.c)) {
                bfVar.CD(1950877001);
            } else {
                bfVar.CD(1032761694);
                B(mmVar, dfVar, bbVar.F, bfVar, (iCT >> 15) & 112);
            }
            bfVar.Z(false);
            boolean z12 = fVar instanceof e58.c;
            g0 g0Var = z12 ? null : new g0((Object) mmVar, (Object) bbVar, (Object) pVar, (Object) b6Var2, (Object) c6VarBS, (Object) fVar, (Object) b50VarB, (byte) 9);
            e58.c cVar = z12 ? (e58.c) fVar : null;
            c6 c6VarBS3 = h9.j.BS(cVar != null ? cVar.C : null, bfVar);
            boolean zD4 = g51.r.D(iCT, 1048576) | g51.r.D(iCT, 16384) | bfVar.M(z8) | bfVar.L(b50VarB) | bfVar.L(mmVar) | bfVar.N(hVar) | bfVar.N(b6Var2);
            boolean z13 = true;
            if ((((29360128 & iCT) ^ 12582912) <= 8388608 || !bfVar.N(pVar)) && (iCT & 12582912) != 8388608) {
                z13 = false;
            }
            h9.j.L(bfVar, mmVar, (p69.j) g51.r.C(bfVar, bfVar.J(iN) | z13 | zD4 | bfVar.N(jVar3) | bfVar.N(b2Var) | bfVar.L(c6VarBS3) | bfVar.L(c6VarBS), new com.anthropic.claude.chat.navigation.b(fVar, z8, b50VarB, mmVar, hVar, b6Var2, dfVar, pVar, iN, jVar3, b2Var, c6VarBS3, c6Var, c6VarBS)));
            if (str2 != null) {
                bfVar.CD(1953325071);
                e58.ct ctVar = (e58.ct) g17.b.C(e58.ct.class, bfVar);
                h9.j.G(ctVar, bdVar3, str, (p69.g) g51.r.C(bfVar, bfVar.N(ctVar) | g51.r.D(iCT, 256) | bfVar.N(bdVar3) | g51.r.D(iCT, 32), new e52.b9((Object) ctVar, (Object) str2, (Object) bdVar3, (Object) str, (byte) 1)), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1953534569);
                bfVar.Z(false);
            }
            h9.j.D(new cs[]{b7Var.B((l01.bd) bVar7.C.G), g32.s.F.B(null), k41.d.D.B(null)}, i9.k.G(1411767065, new f0(dfVar, fVar, b50VarB, mmVar, b6Var2, bdVar2, b55Var, bbVar, wVar, g0Var, c6Var, (byte) 1), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e58.k(bbVar, str, str2, jVar, fVar, wVar, dfVar, pVar, bVar, bVar2, bdVar, i, i24, i39);
        }
    }

    public static p69.j C0() {
        i9.d dVar = K;
        if (dVar != null) {
            return dVar;
        }
        i9.d dVar2 = new i9.d(524406924, new h1((byte) 28), false);
        K = dVar2;
        return dVar2;
    }

    public static p69.j C1() {
        i9.d dVar = M;
        if (dVar != null) {
            return dVar;
        }
        i9.d dVar2 = new i9.d(587053445, new km((byte) 0), false);
        M = dVar2;
        return dVar2;
    }

    public static final h34.w C2(c84.cl clVar) {
        if (!clVar.B38() || clVar.M == ck.CF) {
            return h34.w.CF;
        }
        return clVar.F != null ? h34.w.CG : h34.w.CH;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[EDGE_INSN: B:16:0x0031->B:17:0x0032 BREAK  A[LOOP:0: B:8:0x0016->B:14:0x002a]] */
    public static final String C3(c84.cl clVar) {
        String str = clVar.P;
        if (str != null) {
            if (!p79.b5.C5(str, "/", false)) {
                str = null;
                break;
            }
            int i = 0;
            if (!p79.b5.C5(str, "//", false)) {
                while (true) {
                    if (i >= str.length()) {
                        k26.b8.B(str);
                        break;
                    }
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '\\' || Character.isISOControl(cCharAt)) {
                        str = null;
                        break;
                    }
                    i++;
                }
            } else {
                str = null;
                break;
            }
            k26.b8 b8Var = str != null ? new k26.b8(str) : null;
            if (b8Var != null) {
                return b8Var.B;
            }
        }
        return null;
    }

    public static final c70.g6 C4(e65.bm bmVar) {
        f88.b3 b3Var = bmVar.KB;
        if ((b3Var != null && b3Var.M) || C5(bmVar)) {
            return c70.g6.CUT_SHORT;
        }
        if (bmVar.K7 || bmVar.VK()) {
            return null;
        }
        qs qsVar = bmVar.K1;
        if (qsVar != null && !qsVar.F && qsVar.B41()) {
            return c70.g6.EDIT;
        }
        if (bmVar.NL() == f88.b8.CN && (bmVar.K0 instanceof c91.bm)) {
            return c70.g6.WEB_FETCH;
        }
        return null;
    }

    public static final boolean C5(e65.bm bmVar) {
        return bmVar.K4 && !bmVar.K7 && !bmVar.VK() && bmVar.K1 == null;
    }

    public static final boolean C6(mm mmVar, e59.h hVar) {
        if (mmVar.X3.M() || hVar.B1(mmVar.RP)) {
            return false;
        }
        if (pd.B0(mmVar)) {
            return true;
        }
        return mmVar.RZ().PC.X() && !mmVar.RZ().XM();
    }

    public static final boolean C7(c84.cl clVar) {
        return (clVar.B38() && clVar.F != null && C3(clVar) == null) ? false : true;
    }

    public static final boolean C8(lq lqVar) {
        return (lqVar.G <= 0 || lqVar.M || lqVar.T) ? false : true;
    }

    public static final boolean C9(d27.d dVar) {
        if (!(dVar instanceof d27.b)) {
            return false;
        }
        d27.b bVar = (d27.b) dVar;
        com.anthropic.claude.api.errors.b bVar2 = bVar.CG;
        return bVar.CF == 403 && p70.q.H(bVar2.B1(), "permission_error") && bVar2.D() == null && !c98.l.F(bVar2);
    }

    public static final boolean CB(mm mmVar, b50 b50Var, e59.h hVar, String str) {
        if (pd.X(mmVar) || mmVar.Q7() != null || hVar.BD(b50Var.C()) || mmVar.RZ().T1() || mmVar.LS.W(mmVar.RP) || hVar.B4(b50Var.C())) {
            return true;
        }
        return str == null && hVar.BG(b50Var.C());
    }

    public static final boolean CC(String str) {
        int iCW = p79.x.CW(str, '@', 0, 6);
        if (iCW > 0 && iCW == p79.x.D3(str, '@', 0, 6)) {
            int i = iCW + 2;
            int length = str.length() - 1;
            int iCW2 = p79.x.CW(str, '.', iCW, 4);
            if (i <= iCW2) {
                if (iCW2 < length) {
                    for (int i24 = 0; i24 < str.length(); i24++) {
                        if (!m90.l2.B4(str.charAt(i24))) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static final String CD(String str) {
        return str == null ? f88.g6.B(3) : str;
    }

    public static final Integer CF(d8 d8Var) {
        if (d8Var instanceof d89.d5) {
            return Integer.valueOf(((d89.d5) d8Var).B);
        }
        if (p70.q.H(d8Var, d7.CH) || p70.q.H(d8Var, d6.CH)) {
            return null;
        }
        o80.k.X();
        return null;
    }

    public static final boolean CG(mm mmVar, g07.b bVar, g67.h hVar) {
        boolean z = false;
        if (hVar.Q() && c78.cf.K(hVar.G())) {
            z = true;
        }
        return ((i59.b) bVar).B() && z && mmVar.KT.D() && mmVar.V2() && !mmVar.PW.H() && j78.cf.BS(mmVar.RP);
    }

    public static final h34.w CH(c84.cl clVar, boolean z) {
        return (z && clVar.M == ck.CH && clVar.F == null && g25.b4.B(clVar.C).equals("pdf")) ? h34.w.CF : C2(clVar);
    }

    public static Object CJ(p93.p pVar, c72.b9 b9Var) {
        StringBuilder sb;
        p70.b2 b2Var;
        p70.b2 b2Var2;
        p51.j.F(b9Var.CH);
        if (b9Var.CJ) {
            b2Var2 = (p70.b2) b9Var.CL;
            b2Var = (p70.b2) b9Var.CK;
            sb = (StringBuilder) b9Var.CG;
        } else {
            sb = new StringBuilder();
            b2Var = new p70.b2();
            b2Var2 = new p70.b2();
            p93.b5 b5Var = new p93.b5(new p93.b5(pVar, new d38.l(b2Var, b2Var2, (byte) 8), (byte) 3), new c76.f(b2Var, b2Var2, sb, (byte) 14), (byte) 2);
            h3 h3Var = new h3(sb, (byte) 18);
            b9Var.CG = sb;
            b9Var.CK = b2Var;
            b9Var.CL = b2Var2;
            b9Var.CJ = true;
            Object objB = b5Var.B(h3Var, b9Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return new cq(sb.toString(), b2Var.CF, b2Var2.CF);
    }

    public static final String CK(String str, boolean z, h9.m mVar) {
        if (str != null) {
            if (p79.x.D1(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        h9.bf bfVar = (h9.bf) mVar;
        if (z) {
            return d37.b5.Q(bfVar, -961777186, R.string._0_resource_name_obfuscated_res_0x7f140c53, bfVar, false);
        }
        bfVar.CD(249733394);
        bfVar.Z(false);
        return null;
    }

    public static final String CL(String str, boolean z, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        if (z) {
            return d37.b5.Q(bfVar, 1428577117, R.string._0_resource_name_obfuscated_res_0x7f140c4c, bfVar, false);
        }
        bfVar.CD(1428578996);
        bfVar.Z(false);
        return str;
    }

    public static final k42.t CM(e38.f fVar, long j) {
        switch (fVar) {
            case ERROR_FILE_ACCESS_DENIED:
            case ERROR_LOCAL_PROCESSING:
            case ERROR_UPLOADING:
            case CANCELLED:
            case REJECTED_UNSUPPORTED_TYPE:
            case REJECTED_ATTACHMENT_LIMIT:
            case SERVER_RATE_LIMITED:
            case SERVER_UNSUPPORTED_FORMAT:
            case SERVER_TOO_MANY_PAGES:
            case NETWORK_ERROR:
            case STOPPED_RETRYING:
                return new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140b7f), null, null, null, 0, 30);
            case REJECTED_FILE_TOO_LARGE:
            case SERVER_FILE_TOO_LARGE:
                return d73.p.BV(R.string._0_resource_name_obfuscated_res_0x7f140b7e, j);
            default:
                return new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140b7b), null, null, null, 0, 30);
        }
    }

    public static final bz CN(bg6 bg6Var, d73.h hVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-108036570);
        if (hVar == null) {
            bfVar.Z(false);
            return null;
        }
        int i24 = i & 14;
        boolean z = true;
        if (((i24 ^ 6) <= 4 || !bfVar.L(bg6Var)) && (i & 6) != 4) {
            z = false;
        }
        boolean z8 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(hVar)) && (i & 48) != 32) {
            z8 = false;
        }
        boolean z10 = z8 | z;
        Object objBV = bfVar.BV();
        if (z10 || objBV == h9.l.B) {
            e64.w wVar = bg6Var.D;
            wVar.getClass();
            objBV = new e64.q(wVar, hVar);
            bfVar.CQ(objBV);
        }
        bz bzVar = (bz) objBV;
        B3(bg6Var, bzVar, (p69.b) g51.r.C(bfVar, bfVar.N(bzVar), new e00.g6(bzVar, (byte) 2)), bfVar, i24);
        bfVar.Z(false);
        return bzVar;
    }

    public static final kr CP(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
        p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.N(b2Var), new d43.k(b2Var, (byte) 5));
        return (kr) l01.b.Q(p70.b8.B(kr.class), l01.b.L(p70.b8.B(kr.class)), null, gVar, bfVar, 4);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:23:0x009f A[LOOP:2: B:19:0x0089->B:23:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3 A[EDGE_INSN: B:53:0x00a3->B:25:0x00a3 BREAK  A[LOOP:2: B:19:0x0089->B:23:0x009f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    public static final h10.bh CQ(gl glVar, c63.d dVar, h9.m mVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        gf gfVar;
        h10.h dVar2;
        f88.gd gdVar;
        Iterator it;
        int i;
        Integer numValueOf;
        gg ggVar;
        h10.bj bjVar;
        Object obj;
        boolean zB40 = glVar.B40();
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(glVar.F) | bfVar.M(zB40);
        Object objBV = bfVar.BV();
        if (zL) {
            List<g9> list = glVar.F;
            arrayList = new ArrayList(p52.b3.B5(list, 10));
            for (g9 g9Var : list) {
                List<gh> listN = g9Var.D.N();
                arrayList2 = new ArrayList(p52.b3.B5(listN, 10));
                for (gh ghVar : listN) {
                    String str = ghVar.C;
                    String str2 = ghVar.D;
                    String str3 = ghVar.F;
                    ggVar = ghVar.G;
                    bjVar = null;
                    if (ggVar != null) {
                        bjVar = new h10.bj(ggVar.B, ggVar.C);
                    }
                    arrayList2.add(new h10.bk(str, str2, str3, bjVar, 16));
                }
                gfVar = g9Var.D;
                if (gfVar instanceof f88.gd) {
                    String str4 = g9Var.C;
                    gdVar = (f88.gd) gfVar;
                    it = gdVar.B.iterator();
                    i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i = -1;
                            break;
                        }
                        if (!p70.q.H(((gh) it.next()).B, gdVar.C)) {
                            break;
                            break;
                        }
                        i++;
                    }
                    numValueOf = Integer.valueOf(i);
                    if (i < 0) {
                        numValueOf = null;
                    }
                    dVar2 = new h10.g(str4, arrayList2, numValueOf, g9Var.F, zB40, 96);
                } else if (gfVar instanceof gc) {
                    dVar2 = new h10.f(zB40, 48, arrayList2, g9Var.C, g9Var.F);
                } else {
                    if (p70.q.H(gfVar, gb.CH)) {
                        o80.k.X();
                        return null;
                    }
                    dVar2 = new h10.d(g9Var.C, g9Var.F);
                }
                arrayList.add(dVar2);
            }
            bfVar.CQ(arrayList);
            obj = arrayList;
        } else {
            obj = objBV;
            if (objBV == h9.l.B) {
                List<g9> list2 = glVar.F;
                arrayList = new ArrayList(p52.b3.B5(list2, 10));
                while (r12.hasNext()) {
                    List<gh> listN2 = g9Var.D.N();
                    arrayList2 = new ArrayList(p52.b3.B5(listN2, 10));
                    while (r7.hasNext()) {
                        String str5 = ghVar.C;
                        String str6 = ghVar.D;
                        String str7 = ghVar.F;
                        ggVar = ghVar.G;
                        bjVar = null;
                        if (ggVar != null) {
                            bjVar = new h10.bj(ggVar.B, ggVar.C);
                        }
                        arrayList2.add(new h10.bk(str5, str6, str7, bjVar, 16));
                    }
                    gfVar = g9Var.D;
                    if (gfVar instanceof f88.gd) {
                        String str8 = g9Var.C;
                        gdVar = (f88.gd) gfVar;
                        it = gdVar.B.iterator();
                        i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i = -1;
                                break;
                            }
                            if (!p70.q.H(((gh) it.next()).B, gdVar.C)) {
                                break;
                            }
                            i++;
                        }
                        numValueOf = Integer.valueOf(i);
                        if (i < 0) {
                            numValueOf = null;
                        }
                        dVar2 = new h10.g(str8, arrayList2, numValueOf, g9Var.F, zB40, 96);
                    } else if (gfVar instanceof gc) {
                        dVar2 = new h10.f(zB40, 48, arrayList2, g9Var.C, g9Var.F);
                    } else {
                        if (p70.q.H(gfVar, gb.CH)) {
                            o80.k.X();
                            return null;
                        }
                        dVar2 = new h10.d(g9Var.C, g9Var.F);
                    }
                    arrayList.add(dVar2);
                }
                bfVar.CQ(arrayList);
                obj = arrayList;
            }
        }
        List list3 = (List) obj;
        String strX = e8.l.X(glVar.B, ":", glVar.C);
        h10.m mVar2 = null;
        if (!((Boolean) ((hn) dVar.CG).invoke()).booleanValue()) {
            e73.b2 b2Var = (e73.b2) dVar.CF;
            mVar2 = (h10.m) b2Var.B.get(new e73.h(glVar.B, glVar.C));
        }
        h10.bh bhVar = (h10.bh) j3.b.G(new Object[]{list3, strX}, j3.b.C(new h10.bg(list3, strX), new d4(list3, strX, (byte) 5)), (p69.b) g51.r.C(bfVar, bfVar.L(mVar2) | bfVar.N(list3), new g90.n(mVar2, list3, (byte) 27)), bfVar, 0);
        bfVar.CD(-148331564);
        h9.j.L(bfVar, bhVar, (p69.j) g51.r.C(bfVar, bfVar.N(dVar) | bfVar.L(bhVar) | bfVar.N(glVar), new e54.cr(dVar, bhVar, glVar, (byte) 12)));
        h9.j.L(bfVar, bhVar, (p69.j) g51.r.C(bfVar, bfVar.L(bhVar) | bfVar.N(list3) | bfVar.N(dVar) | bfVar.N(glVar), new cb((Object) bhVar, (Object) list3, (Object) dVar, (Object) glVar, (byte) 5)));
        bfVar.Z(false);
        return bhVar;
    }

    public static final d9 CR(d29.n nVar, boolean z, g82.m mVar, p69.b bVar, i9.d dVar, h9.bf bfVar) {
        String strConcat = nVar.D;
        if (strConcat == null) {
            String str = nVar.C;
            if (str == null) {
                str = "";
            }
            strConcat = "/".concat(str);
        }
        boolean zL = bfVar.L(strConcat);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        c6 c6Var = (c6) objBV;
        byte b = 0;
        return new d9(strConcat, 0, null, new e12.n(strConcat, c6Var, b), null, new g82.n(new e12.k(mVar, b), null), i9.k.G(-882656848, new e12.l(bVar, b), bfVar), false, false, false, (p69.b) g51.r.C(bfVar, bfVar.M(z), new kh((byte) 2, z)), false, null, null, false, i9.k.G(2023038473, new c1((Object) dVar, (Object) nVar, (Object) c6Var, (byte) 21), bfVar), 259990);
    }

    public static final ArrayList CS(c78.f3 f3Var) {
        List list = f3Var.B;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dx dxVar = ((c78.dt) it.next()).C;
            c78.dz dzVar = dxVar != null ? dxVar.B : null;
            if (dzVar != null) {
                arrayList.add(dzVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c78.dz dzVar2 = (c78.dz) obj;
            String str = dzVar2.C;
            String str2 = dzVar2.D;
            if (str2 == null || p79.x.D1(str2)) {
                str2 = null;
            }
            arrayList2.add(new e86.bg(str, str2, dzVar2.F));
        }
        return arrayList2;
    }

    public static final h35.c1 CT(e00.lq lqVar) {
        fr frVar = new fr(0, lqVar, null, "", "be3a65a26717", 0, (byte) 20);
        e64.w wVar = lqVar.B;
        boolean zT = wVar.T(lqVar.C);
        return new h35.c1(frVar, zT ? 1 : 0, wVar.N(), 4);
    }

    public static final String CV(g9 g9Var, h9.m mVar) {
        String str = g9Var != null ? g9Var.F : null;
        h9.bf bfVar = (h9.bf) mVar;
        if (str == null) {
            return d37.b5.Q(bfVar, -1922243322, R.string._0_resource_name_obfuscated_res_0x7f141b1f, bfVar, false);
        }
        bfVar.CD(-1922244097);
        bfVar.Z(false);
        return str;
    }

    public static final void CW(byte[] bArr, p70.b5 b5Var, int i) {
        CX(bArr, b5Var, i);
        CX(bArr, b5Var, i >> 16);
    }

    public static final void CX(byte[] bArr, p70.b5 b5Var, int i) {
        int i24 = b5Var.CF;
        int i39 = i24 + 1;
        b5Var.CF = i39;
        bArr[i24] = (byte) i;
        b5Var.CF = i24 + 2;
        bArr[i39] = (byte) (i >> 8);
    }

    public static final void CZ(byte[] bArr, p70.b5 b5Var, String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            int i24 = b5Var.CF;
            b5Var.CF = i24 + 1;
            bArr[i24] = (byte) cCharAt;
        }
    }

    public static final void D(e91.b bVar, d1 d1Var, j6.w wVar, e91.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1660947480);
        byte b = 8;
        if (g51.d.JC(bfVar, g51.d.C0(bfVar, dVar, i, 8, g51.d.BN(bfVar, wVar, i, 8, g51.d.G7(bfVar, d1Var, i, g51.d.H4(bfVar, bVar, i, i)))))) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                float fD7 = ((o6.d) bfVar.Q(cm.H)).D7();
                if (fD7 < 1.0f) {
                    fD7 = 1.0f;
                }
                dVar = (e91.d) k67.bc_.Z((p69.g) g51.r.C(bfVar, bfVar.H(fD7), new d71.gl(fD7, b)), bfVar);
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            boolean zL = bfVar.L(bVar.B);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            j93.b3 b3Var = j93.b4.B;
            long jDR = j93.b4.B(bfVar).B.DR();
            d5.b5 b5VarB = d5.t.B(0.0f, j93.b4.B(bfVar).DH);
            j93.b4.B.getClass();
            f3.l lVar = j93.b3.B3;
            o6.h hVar = new o6.h(dVar.D);
            if (!((Boolean) c6Var.getValue()).booleanValue()) {
                hVar = null;
            }
            k0.B(dn.K(dn.B2(wVar, hVar != null ? hVar.CF : dVar.B), dVar.C), lVar, 0L, jDR, 0.0f, b5VarB, i9.k.G(-651443683, new e85.c(d1Var, bVar, c6Var, (byte) 6), bfVar), bfVar, 12583296, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e91.c((Object) bVar, (Object) d1Var, (Object) wVar, (Object) dVar, i, (byte) 0);
        }
    }

    public static final s6 D0(m4.d7 d7Var) {
        return new s6(d7Var, (byte) 0);
    }

    public static final void F(List list, boolean z, d1 d1Var, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(74320960);
        int iC5 = g51.d.C5(bfVar, wVar, i, 8, g51.d.GB(bfVar, d1Var, i, g51.d.W(bfVar, z, i, g51.d.H4(bfVar, list, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            cd cdVarK = c5.K(null, 0.0f, 3);
            i9.d dVarG = i9.k.G(-252317592, new cr(list, d1Var, (byte) 13), bfVar);
            wVar = j6.s.CF;
            d2.r.G(((iC5 >> 3) & 14) | 199680 | ((iC5 >> 6) & 112), 20, null, cdVarK, bfVar, wVar, null, dVarG, z);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf((Object) list, z, (p51.d) d1Var, wVar, i, (byte) 27);
        }
    }

    public static final void G(int i, cg0 cg0Var, String str, g86.b8 b8Var, bt btVar, p69.b bVar, p69.b bVar2, h9.m mVar, int i24) {
        String strT;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1923709595);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.J(i != 0 ? fn.X(i) : -1) ? 4 : 2) | i24;
        }
        int iGQ = g51.d.GQ(bfVar, bVar2, i24, g51.d.GM(bfVar, bVar, i24, g51.d.HJ(bfVar, btVar, i24, g51.d.BT(bfVar, b8Var, i24, g51.d.BB(bfVar, str, i24, g51.d.V(bfVar, cg0Var, i24, i39))))));
        if (g51.d.JD(bfVar, iGQ)) {
            j6.s sVar = j6.s.CF;
            if (i != 0) {
                bfVar.CD(1484180254);
                p51.k kVar = fn.X(i) != 0 ? new p51.k(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142429), new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14242a)) : new p51.k(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142426), new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142427));
                int i100 = ((g35.h) kVar.CF).B;
                int i101 = ((g35.h) kVar.CG).B;
                String strS = g35.f.S(i100, bfVar);
                boolean zH = p70.q.H(cg0Var, cf7.CH);
                h9.b7 b7Var = e71.k.B;
                String str2 = null;
                if (str != null && !p79.x.D1(str)) {
                    str2 = str;
                }
                if (str2 == null) {
                    bfVar.CD(1484827936);
                    strT = null;
                } else {
                    bfVar.CD(1484827937);
                    strT = g35.f.T(i101, new Object[]{str2}, bfVar);
                }
                bfVar.Z(false);
                ds.B(strS, zH, sVar, false, null, g86.bn.CH, b8Var, strT, null, null, 0, null, null, false, bVar, bfVar, ((iGQ << 9) & 3670016) | 196608, iGQ & 458752, 32408);
                bfVar.Z(false);
            } else {
                bfVar.CD(1485011767);
                g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412f0, bfVar), sVar, false, null, btVar, b8Var, null, null, null, 0, null, null, null, bVar2, bfVar, (57344 & iGQ) | ((iGQ << 6) & 458752), (iGQ >> 9) & 7168, 8140);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.cj(i, cg0Var, str, b8Var, btVar, bVar, bVar2, i24);
        }
    }

    public static final void H(e73.x xVar, g9 g9Var, p69.g gVar, j6.w wVar, h9.m mVar, int i) {
        String string;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1796717745);
        int iC5 = g51.d.C5(bfVar, wVar, i, 8, g51.d.GB(bfVar, gVar, i, g51.d.G7(bfVar, g9Var, i, g51.d.F(bfVar, xVar, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            h9.j.L(bfVar, new k32.cj(xVar.B.B), (p69.j) g51.r.C(bfVar, g51.r.D(iC5, 4) | bfVar.L(hVarBJ) | bfVar.N(g9Var), new e37.b9(xVar, hVarBJ, g9Var, (byte) 9)));
            g98.d dVar = g98.d.F.FV;
            p79.l lVar = new p79.l(g9Var.C);
            do {
                string = null;
                if (!lVar.hasNext()) {
                    break;
                } else {
                    string = p79.x.FG((String) lVar.next()).toString();
                }
            } while (string.length() <= 0);
            if (string == null) {
                string = "";
            }
            zv.F(dVar, string, g35.f.N(R.plurals._0_resource_name_obfuscated_res_0x7f1200cb, xVar.B.F.size(), bfVar), (p69.b) g51.r.C(bfVar, g51.r.D(iC5, 260), new e56.bf((Object) gVar, (Object) xVar, (byte) 22)), bfVar, (iC5 << 3) & 57344);
            wVar = j6.s.CF;
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e16.c((Object) xVar, (Object) g9Var, (Object) gVar, wVar, i, (byte) 17);
        }
    }

    public static final void J(c4 c4Var, p69.g gVar, p69.g gVar2, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(679709752);
        int i24 = i;
        if ((i & 3072) == 0) {
            i24 = (bfVar.N(dVar) ? 2048 : 1024) | i;
        }
        if (bfVar.C1((i24 & 1025) != 1024, i24 & 1)) {
            dVar.invoke(bfVar, Integer.valueOf((i24 >> 9) & 14));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e16.c(c4Var, gVar, gVar2, dVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:90:0x019f  */
    public static final void K(k58.bb bbVar, j6.w wVar, n1 n1Var, p69.b bVar, boolean z, i9.d dVar, i9.d dVar2, i9.d dVar3, h9.m mVar, int i) {
        boolean z8;
        df dfVar;
        boolean zBooleanValue;
        db dbVarD;
        p69.b bVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1422276062);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(bbVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.J(n1Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(bVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.M(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar.N(dVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= bfVar.N(dVar2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i24 |= bfVar.N(dVar3) ? 8388608 : 4194304;
        }
        if (bfVar.C1((4793491 & i24) != 4793490, i24 & 1)) {
            int i39 = i24 & 14;
            if (!k58.bb.J(bfVar)) {
                z8 = z;
            }
            c6 c6VarBS = h9.j.BS(Boolean.valueOf(z8), bfVar);
            h9.bs bsVar = h9.l.B;
            if (z8 && ((Boolean) bVar.invoke()).booleanValue()) {
                bfVar.CD(-1007679503);
                Object[] objArr = new Object[0];
                j3.n nVar = df.P;
                Object objBV = bfVar.BV();
                if (objBV == bsVar) {
                    objBV = new e50.w((byte) 22);
                    bfVar.CQ(objBV);
                }
                dfVar = (df) j3.b.G(objArr, nVar, (p69.b) objBV, bfVar, 384);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1173211525);
                bfVar.Z(false);
                dfVar = null;
            }
            if (dfVar == null) {
                bfVar.CD(-1007676019);
                d98.fq.W((i24 >> 18) & 14, dVar2, bfVar, false);
            } else {
                bfVar.CD(-1007675232);
                if (z) {
                    bfVar.CD(-1007674096);
                    Object[] objArr2 = new Object[0];
                    Boolean bool = Boolean.FALSE;
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = new km((byte) 16);
                        bfVar.CQ(objBV2);
                    }
                    zBooleanValue = ((Boolean) k58.dm.P(bbVar, objArr2, bool, (p69.j) objBV2, bfVar, i39 | 3456)).booleanValue();
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1173043602);
                    bfVar.Z(false);
                    zBooleanValue = false;
                }
                dfVar.G.setValue(Boolean.valueOf(zBooleanValue));
                bfVar.Z(false);
            }
            d98.fq.B0(j6.c.CF, true, bfVar, wVar, -1260563794);
            j6.w wVarB = j6.s.CF;
            if (dfVar != null && (dbVarD = dfVar.D()) != null && (bVar2 = dbVarD.D) != null && ((Boolean) bVar2.invoke()).booleanValue()) {
                wVarB = ft.B(wVarB, dfVar.J, new c26.b5((byte) 13));
            }
            dVar.invoke(dfVar, wVarB, bfVar, Integer.valueOf((i24 >> 9) & 896));
            if (dfVar == null) {
                bfVar.Z(false);
            } else {
                bbVar.F(bfVar, i39);
                boolean z10 = !dfVar.H();
                Boolean bool2 = Boolean.FALSE;
                Boolean boolValueOf = Boolean.valueOf(z10);
                boolean zM = bfVar.M(z10);
                Object objBV3 = bfVar.BV();
                if (zM || objBV3 == bsVar) {
                    objBV3 = new e58.v(z10);
                    bfVar.CQ(objBV3);
                }
                if (((Boolean) h9.j.BN(bool2, boolValueOf, (p69.j) objBV3, bfVar, 6).getValue()).booleanValue()) {
                    e58.cl clVar = (e58.cl) g17.b.C(e58.cl.class, bfVar);
                    g74.b1 b1Var = (g74.b1) bfVar.Q(g74.p.B);
                    boolean zL = bfVar.L(dfVar) | bfVar.N(clVar) | ((i24 & 896) == 256) | bfVar.L(b1Var);
                    Object objBV4 = bfVar.BV();
                    if (zL || objBV4 == bsVar) {
                        objBV4 = new d72.m((Object) clVar, (Object) n1Var, (Object) b1Var, (Object) dfVar, (byte) 9);
                        bfVar.CQ(objBV4);
                    }
                    l01.m.G((p69.g) objBV4, bfVar, 0);
                    i9.d dVarG = i9.k.G(-421893079, new e00.l2(dVar3, dfVar, c6VarBS, (byte) 22), bfVar);
                    Object objBV5 = bfVar.BV();
                    if (objBV5 == bsVar) {
                        objBV5 = new d48.c5(dVarG, (byte) 14);
                        bfVar.CQ(objBV5);
                    }
                    m1.x.C(null, (p69.j) objBV5, bfVar, 48, 1);
                    bfVar.Z(false);
                } else {
                    bfVar.Z(false);
                }
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dl(bbVar, wVar, n1Var, bVar, z, dVar, dVar2, dVar3, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x011c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0125  */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x011c, please report this as an issue */
    public static final void L(k58.bb bbVar, j6.w wVar, n1 n1Var, p69.b bVar, String str, boolean z, i9.d dVar, h9.m mVar, int i, int i24) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(604511286);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(bbVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.L(wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.J(n1Var.ordinal()) ? 256 : 128;
        }
        int i100 = i24 & 4;
        if (i100 != 0) {
            i39 |= 3072;
        } else if ((i & 3072) == 0) {
            i39 |= bfVar.N(bVar) ? 2048 : 1024;
        }
        int i101 = i24 & 8;
        if (i101 != 0) {
            i39 |= 24576;
        } else if ((i & 24576) == 0) {
            i39 |= bfVar.L(str != null ? new k32.dn(str) : null) ? 16384 : 8192;
        }
        int i102 = i24 & 16;
        if (i102 != 0) {
            i39 |= 196608;
        } else if ((196608 & i) == 0) {
            i39 |= bfVar.M(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i39 |= bfVar.N(dVar) ? 1048576 : 524288;
        }
        if (bfVar.C1((599187 & i39) != 599186, i39 & 1)) {
            if (i100 != 0) {
                bVar = null;
            }
            if (i101 != 0) {
                str = null;
            }
            if (i102 != 0) {
                z = false;
            }
            String str2 = str;
            i9.d dVarG = i9.k.G(-561659422, new dr(bbVar, str2, (byte) 10), bfVar);
            if (str != null) {
                bfVar.CD(1114777815);
                W(bbVar, (i39 & 14) | ((i39 >> 9) & 112), str2, bfVar);
            } else {
                bfVar.CD(198405612);
            }
            bfVar.Z(false);
            b55 b55Var = (b55) g17.b.C(b55.class, bfVar);
            e58.bc_ bc_Var = (e58.bc_) g17.b.C(e58.bc_.class, bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                if (bVar == null) {
                    g21.k kVar = bc_Var.B;
                    e58.bb.C.getClass();
                    if (g21.p.N(kVar, e58.bb.M())) {
                        z8 = b55Var.F.B();
                    }
                } else {
                    if (b55Var.F.B()) {
                    }
                }
                objBV = Boolean.valueOf(z8);
                bfVar.CQ(objBV);
            }
            boolean zBooleanValue = ((Boolean) objBV).booleanValue();
            boolean z10 = (i39 & 7168) == 2048;
            Object objBV2 = bfVar.BV();
            if (z10 || objBV2 == bsVar) {
                objBV2 = new d52.b9(zBooleanValue, bVar, (byte) 10);
                bfVar.CQ(objBV2);
            }
            boolean z11 = z;
            int i103 = i39 >> 3;
            K(bbVar, wVar, n1Var, (p69.b) objBV2, z11, dVar, dVarG, i9.k.G(2126028110, new e30.b2((Object) str, (Object) bbVar, (Object) b55Var, z11, (Object) n1Var, (byte) 2), bfVar), bfVar, (i39 & 14) | 14155776 | (i39 & 112) | (i39 & 896) | (57344 & i103) | (i103 & 458752));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d79.bh(bbVar, wVar, n1Var, bVar, str, z, dVar, i, i24);
        }
    }

    public static final void M(k58.bb bbVar, j6.w wVar, p69.b bVar, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(325854763);
        int iGF = g51.d.GF(bfVar, dVar, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, wVar, i, g51.d.F(bfVar, bbVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            l04.bf bfVar2 = bbVar.C;
            if (bfVar2 == null) {
                p99.d.Q("A list's message box was drawn with no navigation entry.");
                return;
            }
            int i24 = bfVar2.CF;
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            l55.b bVarB = ((l01.bd) bfVar.Q(l01.bf.B)).B.B();
            boolean zL = bfVar.L(bVarB);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = new e58.j(bVarB, "CodeListMessageBox");
                bfVar.CQ(objBV);
            }
            e58.j jVar = (e58.j) objBV;
            i9.d dVarG = i9.k.G(-595790121, new cn((Object) bbVar, (Object) jVar, (Object) b2Var, i24, (byte) 8), bfVar);
            e58.bc_ bc_Var = (e58.bc_) g17.b.C(e58.bc_.class, bfVar);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                g21.k kVar = bc_Var.B;
                e58.bb.C.getClass();
                boolean z = false;
                if (g21.p.N(kVar, e58.bb.M()) && ((Boolean) bVar.invoke()).booleanValue()) {
                    z = true;
                }
                objBV2 = Boolean.valueOf(z);
                bfVar.CQ(objBV2);
            }
            n1 n1Var = n1.CODE_SESSIONS;
            K(bbVar, wVar, n1Var, (p69.b) g51.r.C(bfVar, false, new dh((byte) 0, ((Boolean) objBV2).booleanValue())), false, dVar, dVarG, i9.k.G(-123966141, new c3(bbVar, bVarB, jVar, i24), bfVar), bfVar, (iGF & 14) | 14183808 | (iGF & 112) | ((iGF << 6) & 458752));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e16.c((Object) bbVar, wVar, (Object) bVar, (Object) dVar, i, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0230  */
    /* JADX WARN: Code duplicated, block: B:116:0x028d  */
    /* JADX WARN: Code duplicated, block: B:11:0x0063 A[PHI: r1 r2
      0x0063: PHI (r1v28 int) = (r1v4 int), (r1v5 int), (r1v6 int), (r1v7 int), (r1v8 int), (r1v9 int) binds: [B:10:0x0061, B:13:0x0075, B:60:0x0159, B:35:0x00e6, B:43:0x00fc, B:45:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r2v10 int) = (r2v0 int), (r2v1 int), (r2v2 int), (r2v3 int), (r2v4 int), (r2v5 int) binds: [B:10:0x0061, B:13:0x0075, B:60:0x0159, B:35:0x00e6, B:43:0x00fc, B:45:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0176  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fe  */
    public static final void N(final e71.bp bpVar, final p69.b bVar, final j6.w wVar, final boolean z, final cg0 cg0Var, final String str, final p69.b bVar2, final boolean z8, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        String strS;
        final boolean z10;
        p51.k kVar;
        final boolean z11;
        boolean z12;
        p69.b bVar3;
        final boolean z13;
        final long jM;
        long jB9;
        long j;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1310391303);
        byte b = 0;
        int iF5 = g51.d.F5(bfVar, z8, i, 0, g51.d.GS(bfVar, bVar2, i, 0, g51.d.D5(bfVar, str, i, 0, g51.d.CN(bfVar, cg0Var, i, 0, g51.d.C1(bfVar, z, i, 0, g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, bpVar, i, i))))))));
        if (g51.d.JB(bfVar, iF5)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            boolean z14 = bpVar instanceof e71.bd;
            int i24 = -860611592;
            int i39 = R.string._0_resource_name_obfuscated_res_0x7f141227;
            if (z14) {
                strS = d37.b5.Q(bfVar, i24, i39, bfVar, false);
            } else {
                boolean zEquals = bpVar.equals(e71.bh.CH);
                i24 = -860608330;
                i39 = R.string._0_resource_name_obfuscated_res_0x7f1416ff;
                if (zEquals) {
                    strS = d37.b5.Q(bfVar, i24, i39, bfVar, false);
                } else {
                    strS = null;
                    if (bpVar.equals(e71.bc_.CH)) {
                        bfVar.CD(-908953299);
                        String strC = e71.k.C(str, bfVar);
                        if (strC == null || p79.x.D1(strC)) {
                            strC = null;
                        }
                        if (strC == null) {
                            bfVar.CD(-908901530);
                            bfVar.Z(false);
                        } else {
                            bfVar.CD(-908901529);
                            strS = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1416bf, new Object[]{strC}, bfVar);
                            bfVar.Z(false);
                        }
                        if (strS == null) {
                            strS = d37.b5.Q(bfVar, -860601161, R.string._0_resource_name_obfuscated_res_0x7f1416c0, bfVar, false);
                        } else {
                            bfVar.CD(-860605067);
                            bfVar.Z(false);
                        }
                        bfVar.Z(false);
                    } else {
                        if ((bpVar instanceof e71.b8) || (bpVar instanceof e71.b7) || (bpVar instanceof e71.bk)) {
                            i24 = -860595858;
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f1416bd;
                        } else {
                            boolean zEquals2 = bpVar.equals(e71.bb.CH);
                            i24 = -860592976;
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f1416be;
                            if (!zEquals2) {
                                if ((bpVar instanceof e71.bf) || (bpVar instanceof e71.bg) || (bpVar instanceof e71.b9)) {
                                    bfVar.CD(-908418364);
                                    bfVar.Z(false);
                                } else {
                                    boolean z15 = bpVar instanceof e71.bm;
                                    i24 = -860586155;
                                    i39 = R.string._0_resource_name_obfuscated_res_0x7f1416c6;
                                    if (!z15) {
                                        boolean zEquals3 = bpVar.equals(e71.bj.CH);
                                        i24 = -860583081;
                                        i39 = R.string._0_resource_name_obfuscated_res_0x7f1428d5;
                                        if (!zEquals3) {
                                            if (bpVar instanceof e71.bn) {
                                                bfVar.CD(-860579351);
                                                bfVar.Z(false);
                                                strS = ((e71.bn) bpVar).JX;
                                            } else {
                                                if (!(bpVar instanceof e71.bl)) {
                                                    throw d37.b5.W(-860612035, false, bfVar);
                                                }
                                                bfVar.CD(-860577104);
                                                int iOrdinal = ((e71.bl) bpVar).JX.ordinal();
                                                int i100 = R.string._0_resource_name_obfuscated_res_0x7f1416c5;
                                                if (iOrdinal != 0) {
                                                    i100 = R.string._0_resource_name_obfuscated_res_0x7f1416c4;
                                                    if (iOrdinal != 1) {
                                                        i100 = R.string._0_resource_name_obfuscated_res_0x7f1416c3;
                                                    }
                                                }
                                                strS = g35.f.S(i100, bfVar);
                                                bfVar.Z(false);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        strS = d37.b5.Q(bfVar, i24, i39, bfVar, false);
                    }
                }
            }
            final int iTM = bpVar.TM();
            cf8 cf8Var = cg0Var instanceof cf8 ? (cf8) cg0Var : null;
            if (bpVar.L0()) {
                z10 = cf8Var == null;
            }
            if (cf8Var != null) {
                bfVar.CD(-860556899);
                String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1416b9, bfVar);
                String str2 = cf8Var.C;
                n4.l lVar = str2 != null ? new n4.l(str2) : null;
                if (lVar == null) {
                    bfVar.CD(-860550545);
                    d27.d dVar = cf8Var.B;
                    lVar = fg.BB(dVar != null ? com.anthropic.claude.ui.components.error.b.H(dVar) : new k42.r(3, false, false), bfVar, 0);
                } else {
                    bfVar.CD(-860554730);
                }
                bfVar.Z(false);
                kVar = new p51.k(strS2, lVar);
                bfVar.Z(false);
            } else if (!z10 || strS == null) {
                bfVar.CD(-860547150);
                kVar = new p51.k(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1416c8, bfVar), strS != null ? new n4.l(strS) : null);
                bfVar.Z(false);
            } else {
                bfVar.CD(-860548403);
                bfVar.Z(false);
                kVar = new p51.k(strS, null);
            }
            final String str3 = (String) kVar.CF;
            final n4.l lVar2 = (n4.l) kVar.CG;
            if (iTM == 0) {
                z11 = z8;
            }
            j6.w wVarC = j6.s.CF;
            if (z11) {
                bfVar.CD(-860541010);
                wVarC = n1.x.C(wVarC, true, (p69.g) g51.r.C(bfVar, g51.r.D(iF5, 8388608), new d52.bj((byte) 18, z8)));
            } else {
                bfVar.CD(-860538175);
            }
            bfVar.Z(false);
            if (iTM == 0) {
                z12 = z;
            }
            Context applicationContext = ((Context) bfVar.Q(m4.bf.C)).getApplicationContext();
            p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.L(applicationContext), new e71.d8(applicationContext, b));
            e71.bl blVar = bpVar instanceof e71.bl ? (e71.bl) bpVar : null;
            String str4 = blVar != null ? blVar.JX.CF : null;
            if (gVar == null || str4 == null) {
                bfVar.CD(-906557372);
                bfVar.Z(false);
                bVar3 = null;
            } else {
                bfVar.CD(-906593269);
                bVar3 = (p69.b) g51.r.C(bfVar, bfVar.L(gVar) | bfVar.L(str4), new e71.dh(gVar, str4, (byte) 4));
                bfVar.Z(false);
            }
            if (!z12) {
                z13 = bVar3 != null;
            }
            final i9.d dVarG = i9.k.G(-2110180460, new e71.bs(bVar3, iTM, cg0Var, str, bVar2, bVar), bfVar);
            if (((Boolean) ((p69.b) bfVar.Q(g87.l.B)).invoke()).booleanValue()) {
                bfVar.CD(-906130842);
                final j6.w wVar2 = wVarC;
                final boolean z16 = z12;
                g99.h.B(wVar, i9.k.G(1164185235, new p69.k() { // from class: e71.bt
                    @Override // p69.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        int iG;
                        g98.d dVar2;
                        j6.w wVarC2;
                        h9.m mVar2 = (h9.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                            boolean z17 = z13;
                            if (z17) {
                                bfVar2.CD(2090515345);
                                iG = g99.f.G(false, bfVar2, 1);
                            } else {
                                bfVar2.CD(2090517209);
                                iG = 1;
                            }
                            bfVar2.Z(false);
                            boolean z18 = z10;
                            if (z18) {
                                dVar2 = iTM != 0 ? g98.d.F.D5 : g98.d.F.G3;
                            } else {
                                dVar2 = g98.d.F.L5;
                            }
                            i9.d dVarG2 = i9.k.G(-2035866337, new d72.b4(dVar2, z18, (byte) 2), bfVar2);
                            boolean z19 = z11;
                            if (z19) {
                                bfVar2.CD(2090534666);
                                wVarC2 = n1.x.C(wVar2, false, (p69.g) g51.r.C(bfVar2, false, new e67.k((byte) 25)));
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(2090535579);
                                bfVar2.Z(false);
                                wVarC2 = j6.s.CF;
                            }
                            g99.f.C(dVarG2, wVarC2, iG, null, i9.k.G(385843467, new br(z18, z16, str3, z19, lVar2, (byte) 0), bfVar2), bfVar2, 24582, 8);
                            if (z17) {
                                bfVar2.CD(382652534);
                                g99.h.D(null, iG != 2 ? 2 : 3, false, false, i9.k.G(80887425, new d48.c5(dVarG, (byte) 15), bfVar2), bfVar2, 24576, 13);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(382922575);
                                bfVar2.Z(false);
                            }
                        } else {
                            bfVar2.C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar), bfVar, ((iF5 >> 6) & 14) | 48);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 1;
                jVar = new p69.j() { // from class: e71.bq
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        int i101 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i101 | 1);
                                d74.bm.N(bpVar, bVar, wVar, z, cg0Var, str, bVar2, z8, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i101 | 1);
                                d74.bm.N(bpVar, bVar, wVar, z, cg0Var, str, bVar2, z8, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(-904621111);
                bfVar.Z(false);
                if (z10) {
                    bfVar.CD(-860463612);
                    j93.b3 b3Var = j93.b4.B;
                    jM = j93.b4.B(bfVar).B.DR();
                } else {
                    bfVar.CD(-860462461);
                    j93.b3 b3Var2 = j93.b4.B;
                    jM = j93.b4.B(bfVar).B.M();
                }
                bfVar.Z(false);
                f3.l lVarC = f3.n.C(12.0f);
                if (z10) {
                    bfVar.CD(-860458779);
                    jB9 = j93.b4.B(bfVar).B.CF();
                } else {
                    bfVar.CD(-860457592);
                    jB9 = j93.b4.B(bfVar).B.B9();
                }
                bfVar.Z(false);
                if (z10) {
                    bfVar.CD(-860454657);
                    j = j93.b4.B(bfVar).DG;
                } else {
                    bfVar.CD(-860453661);
                    j = j93.b4.B(bfVar).D7;
                }
                bfVar.Z(false);
                final j6.w wVar3 = wVarC;
                final boolean z17 = z10;
                k0.B(dn.H(wVar, 1.0f), lVarC, jB9, 0L, 0.0f, d5.t.B(0.0f, j), i9.k.G(625247316, new p69.j() { // from class: e71.bv
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        i9.d dVarG2;
                        h9.m mVar2 = (h9.m) obj;
                        if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                            if (z13) {
                                h9.bf bfVar2 = (h9.bf) mVar2;
                                bfVar2.CD(-432748458);
                                dVarG2 = i9.k.G(-1035371857, new d48.c3(dVarG, z17, (byte) 1), bfVar2);
                                bfVar2.Z(false);
                            } else {
                                h9.bf bfVar3 = (h9.bf) mVar2;
                                bfVar3.CD(-530199063);
                                bfVar3.Z(false);
                                dVarG2 = null;
                            }
                            h9.bf bfVar4 = (h9.bf) mVar2;
                            bfVar4.CD(-432739766);
                            o6.d dVar2 = (o6.d) bfVar4.Q(m4.cm.H);
                            j93.b3 b3Var3 = j93.b4.B;
                            float fC = d26.g.C(dVar2, j93.b4.D(bfVar4).W.B.P.B.D, 8.0f, 0.0f);
                            bfVar4.Z(false);
                            j6.l lVar3 = j6.c.JZ;
                            j6.k kVar2 = j6.c.K1;
                            f07.x.F(dVarG2, e4.q.B7(j6.s.CF, 16.0f, 12.0f), 0, fC, 12.0f, 0.0f, lVar3, null, null, kVar2, false, null, null, i9.k.G(-589130951, new jz(wVar3, str3, jM, lVar2, (byte) 1), bfVar4), bfVar4, 806903856, 3072, 7588);
                        } else {
                            ((h9.bf) mVar2).C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar), bfVar, 12582912, 56);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 0;
            jVar = new p69.j() { // from class: e71.bq
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i101 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i101 | 1);
                            d74.bm.N(bpVar, bVar, wVar, z, cg0Var, str, bVar2, z8, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i101 | 1);
                            d74.bm.N(bpVar, bVar, wVar, z, cg0Var, str, bVar2, z8, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void P(String str, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1128161954);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            m4.cg cgVar = (m4.cg) bfVar.Q(cm.F);
            p92.p pVar = (p92.p) bfVar.Q(k43.b.B);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            g90.c4.B(bVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1416bc, bfVar), null, null, null, false, false, false, null, 0.0f, 0, 0.0f, null, i9.k.G(-319811025, new d48.c(objBV, bVar, (Object) cgVar, (Object) str, (Object) pVar, (byte) 29), bfVar), i9.k.G(1610419824, new g8(str, (byte) 18), bfVar), bfVar, (iG7 >> 3) & 14, 1769472, 32764);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f6(str, bVar, i, (byte) 6);
        }
    }

    public static final void Q(e08.m mVar, int i, j6.w wVar, h9.m mVar2, int i24) {
        String strT;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(-1649317082);
        if (g51.d.JF(bfVar, g51.d.BN(bfVar, wVar, i24, 0, g51.d.S(bfVar, i, i24, g51.d.H4(bfVar, mVar, i24, i24))))) {
            g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(6.0f, true, new bs((byte) 9)), j6.c.K1, bfVar, 6));
            String strT2 = mVar.G;
            boolean z = mVar.D;
            if (z) {
                bfVar.CD(1354551901);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1416e3, new Object[]{strT2}, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1354657983);
                bfVar.Z(false);
                strT = strT2;
            }
            if (z) {
                bfVar.CD(1920637421);
                strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1412ee, new Object[]{strT2}, bfVar);
            } else {
                bfVar.CD(1920640425);
            }
            bfVar.Z(false);
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.N;
            p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.L(strT), new d98.lg(strT, (byte) 21));
            j6.s sVar = j6.s.CF;
            kt.C(strT2, n1.x.B(sVar, gVar), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131068);
            if (mVar.C != null) {
                bfVar.CD(-589377541);
                kt.C(mVar.H, null, j93.b4.B(bfVar).X, null, 0L, null, null, 0L, null, null, 0L, 2, false, 5, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 24960, 110586);
                bfVar.Z(false);
            } else {
                bfVar.CD(-589111034);
                bfVar.Z(false);
            }
            String str = strT;
            c0.B(mVar.F, str, dn.H(sVar, 1.0f), false, false, null, j93.b4.D(bfVar).W.B.N, null, null, null, null, null, null, null, new f4.cd(0, (Boolean) null, 0, i, (Boolean) null, 119), null, g3.r.C, null, 0L, null, null, false, false, 0, false, null, bfVar, 12583296, 1572864, 0, 134135608);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e08.s((Object) mVar, i, (Object) wVar, i24, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    public static final void R(e04.d dVar, d08.bz bzVar, fw fwVar, e6.b8 b8Var, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1277098725);
        int iBT = g51.d.BT(bfVar, b8Var, i, g51.d.BB(bfVar, fwVar, i, g51.d.V(bfVar, bzVar, i, g51.d.H4(bfVar, dVar, i, i))));
        if (g51.d.JC(bfVar, iBT)) {
            List list = bzVar.F;
            if (list == null) {
                list = p52.b9.CF;
            }
            boolean zH = p70.q.H((d08.bz) dVar.KB.getValue(), bzVar);
            Boolean boolValueOf = Boolean.valueOf(zH);
            boolean zM = bfVar.M(zH) | bfVar.N(list);
            if ((iBT & 14) != 4) {
                z = false;
                if ((iBT & 8) != 0 && bfVar.N(dVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            h9.j.L(bfVar, boolValueOf, (p69.j) g51.r.C(bfVar, g51.r.D(iBT, 32) | z | zM, new ch4(zH, list, dVar, bzVar)));
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                e08.m mVar2 = (e08.m) dVar.KC.get(((d08.c0) it.next()).B);
                if (mVar2 != null) {
                    arrayList.add(mVar2);
                }
            }
            S(arrayList, fwVar, b8Var, bfVar, (iBT >> 3) & 1008);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d79.bg((Object) dVar, (Object) bzVar, (Object) fwVar, (Object) b8Var, i, (byte) 25);
        }
    }

    public static final void S(ArrayList arrayList, fw fwVar, e6.b8 b8Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1547801391);
        int iBH = g51.d.BH(bfVar, b8Var, i, 0, g51.d.V(bfVar, fwVar, i, g51.d.H4(bfVar, arrayList, i, i)));
        if (g51.d.JF(bfVar, iBH)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            cz czVar = fwVar.B;
            e4.d3 d3VarD = e4.q.D(0.0f, fwVar.D, 0.0f, 8.0f, 5);
            e4.m mVar2 = new e4.m(16.0f, true, new bs((byte) 9));
            boolean z = true;
            if ((iBH & 14) != 4 && ((iBH & 8) == 0 || !bfVar.N(arrayList))) {
                z = false;
            }
            nr.F(null, b8Var, d3VarD, false, mVar2, null, null, false, null, null, (p69.g) g51.r.C(bfVar, bfVar.L(czVar) | z, new e00.fg((Object) arrayList, (Object) czVar, (byte) 8)), bfVar, ((iBH >> 3) & 112) | 24576, 0, 1001);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j9((Object) arrayList, (Object) fwVar, (Object) b8Var, i, (byte) 5);
        }
    }

    public static final void T(p69.j jVar, j6.w wVar, boolean z, boolean z8, p69.k kVar, h9.m mVar, int i, int i24) {
        p69.k kVar2;
        j6.s sVar = j6.s.CF;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1196173638);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.N(jVar) ? 4 : 2) | i;
        }
        int i100 = i24 & 2;
        if (i100 != 0) {
            i39 |= 48;
        } else if ((i & 48) == 0) {
            i39 |= bfVar.L(wVar) ? 32 : 16;
        }
        int i101 = i24 & 4;
        if (i101 != 0) {
            i39 |= 384;
        } else if ((i & 384) == 0) {
            i39 |= bfVar.M(z) ? 256 : 128;
        }
        int i102 = i24 & 8;
        if (i102 != 0) {
            i39 |= 3072;
        } else if ((i & 3072) == 0) {
            i39 |= bfVar.M(z8) ? 2048 : 1024;
        }
        int i103 = i24 & 16;
        if (i103 != 0) {
            i39 |= 24576;
        } else if ((i & 24576) == 0) {
            i39 |= bfVar.N(kVar) ? 16384 : 8192;
        }
        if (bfVar.C1((i39 & 9363) != 9362, i39 & 1)) {
            if (i100 != 0) {
                wVar = sVar;
            }
            if (i101 != 0) {
                z = false;
            }
            if (i102 != 0) {
                z8 = false;
            }
            byte b = 8;
            p69.k kVar3 = kVar;
            if (i103 != 0) {
                i9.d dVar = rf.C;
                kVar3 = dVar;
                if (dVar == null) {
                    i9.d dVar2 = new i9.d(1160483419, new e28.b(b), false);
                    rf.C = dVar2;
                    kVar3 = dVar2;
                }
            }
            Object[] objArr = new Object[0];
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new e50.w(b);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) j3.b.H(objArr, (p69.b) objBV, bfVar, 48);
            int i104 = i39 >> 3;
            g51.h.B(bfVar, wVar, e4.z.D(j6.c.CF, false));
            e4.b3 b3Var = e4.b3.B;
            boolean zL = bfVar.L(c6Var);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new e50.z(c6Var, (byte) 6);
                bfVar.CQ(objBV2);
            }
            kVar3.invoke((p69.b) objBV2, bfVar, Integer.valueOf((i39 >> 9) & 112));
            boolean zBooleanValue = ((Boolean) c6Var.getValue()).booleanValue();
            boolean zL2 = bfVar.L(c6Var);
            Object objBV3 = bfVar.BV();
            if (zL2 || objBV3 == bsVar) {
                objBV3 = new e50.z(c6Var, (byte) 7);
                bfVar.CQ(objBV3);
            }
            bw.B(zBooleanValue, (p69.b) objBV3, new bd5(z8, jVar, c6Var, b), null, (((long) Float.floatToRawIntBits(8.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32), null, null, null, null, 0.0f, z, false, false, b3Var.B(sVar, j6.c.CN), null, bfVar, 24576, i104 & 112, 112616);
            bfVar.Z(true);
            kVar2 = kVar3;
        } else {
            bfVar.C4();
            kVar2 = kVar;
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jn((Object) jVar, (Object) wVar, z, z8, (Object) kVar2, i, i24, (byte) 1);
        }
    }

    public static final void V(p69.b bVar, i9.d dVar, i9.d dVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-722124541);
        int iGB = g51.d.GB(bfVar, dVar2, i, g51.d.G7(bfVar, dVar, i, g51.d.G5(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            byte b = 0;
            List listT = p52.v.T(dVar, dVar2);
            boolean zD = g51.r.D(iGB, 4);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                objBV = new e12.m(bVar, b);
                bfVar.CQ(objBV);
            }
            m1.ch chVar = (m1.ch) objBV;
            i9.d dVarK = m1.x.K(listT);
            boolean zL = bfVar.L(chVar);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = h0.ct.Z(chVar, bfVar);
            }
            g51.h.B(bfVar, j6.s.CF, (c7) objBV2);
            d98.fq.W(0, dVarK, bfVar, true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j9(bVar, dVar, dVar2, i);
        }
    }

    public static final void W(final k58.bb bbVar, final int i, final String str, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1961117188);
        int iV = g51.d.V(bfVar, str, i, g51.d.F(bfVar, bbVar, i, i));
        if (!g51.d.J6(bfVar, iV)) {
            bfVar.C4();
        } else {
            if (!k58.bb.J(bfVar)) {
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: e58.n
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            String str2 = str;
                            k58.bb bbVar2 = bbVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    d74.bm.W(bbVar2, h9.j.C2(i24 | 1), str2, mVar2);
                                    break;
                                default:
                                    d74.bm.W(bbVar2, h9.j.C2(i24 | 1), str2, mVar2);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            l55.b bVarB = ((l01.bd) bfVar.Q(l01.bf.B)).B.B();
            e59.h hVar = (e59.h) g17.b.C(e59.h.class, bfVar);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(iV, 4) | bfVar.N(bVarB) | g51.r.D(iV, 32) | bfVar.N(hVar) | bfVar.N(b2Var), new d47.cf((Object) bbVar, (Object) bVarB, (Object) str, (Object) b2Var, (Object) hVar, (byte) 29)));
        }
        ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: e58.n
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i24 = i;
                    String str2 = str;
                    k58.bb bbVar2 = bbVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            d74.bm.W(bbVar2, h9.j.C2(i24 | 1), str2, mVar2);
                            break;
                        default:
                            d74.bm.W(bbVar2, h9.j.C2(i24 | 1), str2, mVar2);
                            break;
                    }
                    return b2Var2;
                }
            };
        }
    }

    public static final void X(k58.bb bbVar, String str, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1131250319);
        int iBB = g51.d.BB(bfVar, wVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, bbVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            b55 b55Var = (b55) g17.b.C(b55.class, bfVar);
            e58.bc_ bc_Var = (e58.bc_) g17.b.C(e58.bc_.class, bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            Object obj = objBV;
            if (objBV == bsVar) {
                boolean z = false;
                if (b55Var.F.B()) {
                    g21.k kVar = bc_Var.B;
                    e58.bb.C.getClass();
                    if (g21.p.N(kVar, e58.bb.S())) {
                        z = true;
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                bfVar.CQ(boolValueOf);
                obj = boolValueOf;
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            String strConcat = "ProjectChatBox_".concat(str);
            boolean zN = bfVar.N(b55Var) | g51.r.D(iBB, 32);
            Object objBV2 = bfVar.BV();
            Object obj2 = objBV2;
            if (zN || objBV2 == bsVar) {
                b70 b70Var = new b70(b55Var, str, (byte) 16);
                bfVar.CQ(b70Var);
                obj2 = b70Var;
            }
            p69.j jVar = (p69.j) obj2;
            e58.c cVar = new e58.c((p69.j) g51.r.C(bfVar, false, new hq((byte) 3, 2, null)), (p69.k) g51.r.C(bfVar, g51.r.D(iBB, 4) | bfVar.N(b55Var) | g51.r.D(iBB, 32), new e58.p((Object) bbVar, (Object) b55Var, (Object) str, (byte) (false ? 1 : 0))));
            Object objQ = bfVar.Q(k58.b0.F);
            if (!zBooleanValue) {
                objQ = null;
            }
            C(bbVar, strConcat, str, jVar, cVar, wVar, null, null, null, null, (l01.bd) objQ, bfVar, (iBB & 14) | ((iBB << 3) & 896) | ((iBB << 9) & 458752), 0, 480);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cn((byte) 10, i, (Object) bbVar, (Object) wVar, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
    public static final void Z(String str, String str2, k26.bh bhVar, String str3, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, p69.b bVar5, j6.w wVar, e41.m mVar, qx qxVar, p69.j jVar, h9.m mVar2, int i, int i24) {
        boolean z;
        boolean z8;
        n4.l lVarB3;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(1707191421);
        int iG3 = g51.d.G3(bfVar, wVar, i, 0, g51.d.GX(bfVar, bVar5, i, g51.d.GT(bfVar, bVar4, i, g51.d.GQ(bfVar, bVar3, i, g51.d.GM(bfVar, bVar2, i, g51.d.GJ(bfVar, bVar, i, g51.d.BT(bfVar, str3, i, g51.d.BB(bfVar, bhVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | ((i24 & 8) == 0 ? bfVar.L(mVar) : bfVar.N(mVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.L(qxVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= bfVar.N(jVar) ? 256 : 128;
        }
        if ((iG3 & 306783379) == 306783378) {
            z = (i39 & 147) != 146;
        }
        if (bfVar.C1(z, iG3 & 1)) {
            f07.bs.G(new Object[]{str2, Boolean.valueOf(bVar2 != null), Boolean.valueOf(mVar != null), Boolean.valueOf((mVar != null ? mVar.B : null) != null), qxVar != null ? qxVar.B39() : null}, (p69.g) g51.r.C(bfVar, g51.r.D(iG3, 67108864), new mk(bVar5, (byte) 7)), bfVar);
            if (mVar == null) {
                z8 = qxVar != null;
            }
            e4.m mVarBJ = e4.q.BJ(8.0f);
            j6.w wVarH = dn.H(wVar, 1.0f);
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarH, e4.b5.B(mVarBJ, kVar, bfVar, 6));
            e4.b6 b6VarB = e4.b5.B(e4.q.BJ(4.0f), kVar, bfVar, 6);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, sVar, b6VarB);
            if (p79.x.D1(str)) {
                bfVar.CD(-383654159);
                bfVar.Z(false);
            } else {
                bfVar.CD(-384118322);
                g51.h.B(bfVar, sVar, dc.B(e4.q.BJ(8.0f), j6.c.JZ, bfVar, 54));
                if (z8) {
                    bfVar.CD(-1002842803);
                    g98.d dVar = g98.d.F.L4;
                    j93.b3 b3Var = j93.b4.B;
                    g98.j.D(dVar, null, null, g98.l.CH, j93.b4.B(bfVar).B.CG(), bfVar, 3120, 4);
                } else {
                    bfVar.CD(-1023237616);
                }
                bfVar.Z(false);
                j93.b3 b3Var2 = j93.b4.B;
                kt.C(str, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, false, new e38.dv((byte) 8))), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.P, bfVar, iG3 & 14, 0, 131064);
                bfVar.Z(true);
                bfVar.Z(false);
            }
            String strCK = CK(str2, z8, bfVar);
            String str4 = z8 ? null : str3;
            if (qxVar != null) {
                bfVar.CD(1788751005);
                lVarB3 = nr.B5(qxVar, jVar, bfVar, (i39 >> 3) & 126);
            } else {
                bfVar.CD(-383228622);
                if (mVar == null) {
                    bfVar.CD(-383228623);
                    bfVar.Z(false);
                    lVarB3 = null;
                } else {
                    bfVar.CD(-383228622);
                    p69.b bVar6 = mVar.C;
                    if (mVar.B == null) {
                        bVar6 = null;
                    }
                    lVarB3 = d75.j.B3(bVar6, mVar.F, mVar.D, bfVar, 0);
                    bfVar.Z(false);
                }
            }
            bfVar.Z(false);
            byte b = 8;
            n4.l lVarB = e41.l.B(strCK, str4, lVarB3, bVar, bfVar, iG3 & 57344, 8);
            if (lVarB.CG.length() > 0) {
                bfVar.CD(1788757418);
                j6.w wVarF = gq.F(sVar, lVarB);
                j93.b3 b3Var3 = j93.b4.B;
                k51.l.K(lVarB, wVarF, j93.b4.B(bfVar).B.BQ(), j93.b4.D(bfVar).W.B.N, null, null, bfVar, 0, 48);
            } else {
                bfVar.CD(-382947855);
            }
            bfVar.Z(false);
            bfVar.Z(true);
            k49.c.B(bhVar, null, null, null, 0L, z8 ? 2 : 1, bfVar, (iG3 >> 6) & 14, 30);
            e41.f fVar = mVar != null ? mVar.B : null;
            p69.j jVar2 = fVar != null ? ((e41.d) fVar).B : null;
            p69.b bVar7 = bVar3;
            if (mVar != null) {
                bVar7 = mVar.C;
                if (mVar.B != null) {
                    bVar7 = null;
                }
            }
            p69.b bVar8 = mVar == null ? bVar4 : null;
            if (qxVar != null) {
                bfVar.CD(39504472);
                e4.h.B(null, e4.q.BJ(8.0f), e4.q.BJ(8.0f), null, 0, 0, i9.k.G(491839303, new cr(qxVar, jVar, (byte) 2), bfVar), bfVar, 1573296, 57);
                bfVar.Z(false);
            } else if (bVar2 == null && jVar2 == null && bVar7 == null && bVar8 == null) {
                bfVar.CD(40479515);
                bfVar.Z(false);
            } else {
                bfVar.CD(39846216);
                e4.h.B(null, e4.q.BJ(8.0f), e4.q.BJ(8.0f), null, 0, 0, i9.k.G(-479017602, new e04.g(bVar2, jVar2, bVar7, bVar8, b), bfVar), bfVar, 1573296, 57);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j3(str, str2, bhVar, str3, bVar, bVar2, bVar3, bVar4, bVar5, wVar, mVar, qxVar, jVar, i, i24);
        }
    }
}
