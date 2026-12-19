package com.anthropic.claude.chat.bottomsheet;

import c70.tn;
import d38.gf;
import d54.sl;
import d54.xz;
import d55.g0;
import d72.kq;
import d72.n5;
import d72.nh;
import d72.nt;
import d72.nw;
import d98.b75;
import d98.b76;
import d98.bb2;
import d98.bf4;
import d98.bf9;
import d98.bp6;
import d98.bs7;
import d98.c56;
import d98.ch7;
import d98.cj1;
import d98.ct4;
import d98.d05;
import d98.d07;
import d98.df5;
import d98.dg4;
import d98.ds6;
import d98.hh;
import d98.j4;
import d98.mm;
import d98.nq;
import d98.qg;
import d98.st;
import d98.ws;
import d98.xj;
import e00.fm;
import e00.fn;
import e00.fp;
import e00.fq;
import e00.fr;
import e00.j8;
import e00.kd;
import e00.kv;
import e00.kw;
import e00.lj;
import e00.ll;
import e32.k7;
import e89.gj;
import e89.h0;
import e89.h1;
import e89.h2;
import e89.hw;
import e89.p4;
import e89.rm;
import e89.rq;
import e89.rr;
import e89.rs;
import e89.rt;
import e89.s3;
import e89.sk;
import e89.sr;
import e89.ss;
import e89.sv;
import e89.wc;
import e89.xb;
import e89.xc;
import e89.xd;
import f16.bh8;
import f16.cn8;
import f16.xp;
import f19.gc;
import f19.h8;
import f19.jk;
import f19.l7;
import f33.bq6;
import f33.c31;
import f33.cl4;
import f33.cl7;
import f33.cm0;
import f33.cm3;
import f33.jg;
import f36.b35;
import f36.b83;
import f36.bf7;
import f36.rf;
import f36.rh;
import f36.tg;
import f36.xq;
import f41.fs;
import f41.fv;
import f41.g7;
import f41.j7;
import f41.jt;
import f41.k8;
import f41.l9;
import f44.lk;
import f88.j9;
import f88.jr;
import f88.ld;
import h14.fw;
import h14.fx;
import h14.g1;
import h14.gz;
import h14.h3;
import h14.h9;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m90.jm;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cf {
    public static final fx B = new fx();

    public static final void B(b16.b9 b9Var, mm mmVar, p69.b bVar, h9 h9Var, h9.m mVar, int i, int i24) {
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(261026652);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, mmVar, i, g51.d.F(bfVar, b9Var, i, i)));
        if ((i & 3072) == 0) {
            int i39 = 1024;
            if ((i24 & 8) == 0) {
                if (bfVar.J(h9Var != null ? h9Var.ordinal() : -1)) {
                    i39 = 2048;
                }
            }
            iGB |= i39;
        }
        if (g51.d.JC(bfVar, iGB)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
                if ((i24 & 8) != 0) {
                    iGB &= -7169;
                }
            } else if ((i24 & 8) != 0) {
                h9Var = g1.G;
                iGB &= -7169;
            }
            bfVar.B0();
            String str = (String) b9Var.CG;
            boolean zF3 = mmVar.F3();
            String str2 = (String) b9Var.CH;
            if (str2 == null) {
                bfVar.CD(-1940427784);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(-1940427783);
                dVarG = i9.k.G(586787108, new d52.b6(str2, (byte) 27), bfVar);
                bfVar.Z(false);
            }
            nw.J(str, bVar, zF3, false, h9Var, null, false, dVarG, (p83.f) b9Var.CJ, null, b9Var.CF, (p69.j) b9Var.CK, null, (i9.d) b9Var.CL, bfVar, ((iGB >> 3) & 112) | ((iGB << 3) & 57344), 0, 4712);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d56.bn((Object) b9Var, (Object) mmVar, (Object) bVar, (Object) h9Var, i, i24, (byte) 7);
        }
    }

    public static final void C(ChatScreenModalBottomSheetDestination.ChannelEvent channelEvent, mm mmVar, l08.j jVar, p69.b bVar, h9.bf bfVar) {
        gj gjVar = mmVar.XB;
        d07 d07VarBZ = nh.BZ(mmVar, channelEvent.B, bfVar, 0);
        if (channelEvent.C) {
            bfVar.CD(-1601067203);
            bfVar.Z(false);
        } else {
            bfVar.CD(1906539327);
            p77.b bVar2 = (p70.m) g51.r.C(bfVar, bfVar.N(jVar), new bx(0, jVar, null, "", "c1bebb4ca5f4", 1));
            bfVar.Z(false);
            bVar = (p69.b) bVar2;
        }
        nh.J(mmVar, d07VarBZ, bVar, bfVar, 0);
        p4 p4Var = gjVar.BB;
        if (p4Var != null) {
            d05 d05Var = d07VarBZ instanceof d05 ? (d05) d07VarBZ : null;
            if ((d05Var != null ? d05Var.BG : null) != null) {
                bfVar.CD(1906786614);
                d05 d05Var2 = (d05) d07VarBZ;
                boolean zL = bfVar.L(d05Var2.J);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = new f60.bw(d05Var2.J, null, null, false);
                    bfVar.CQ(objBV);
                }
                d73.l.B3(new ld("", false, false), (f60.bw) objBV, p4Var, (p69.b) g51.r.C(bfVar, false, new cj1((byte) 27)), bVar, bfVar, 3078);
                bfVar.Z(false);
                return;
            }
        }
        bfVar.CD(1907187382);
        d73.l.P(d07VarBZ, gjVar.V, bVar, bfVar, 0);
        bfVar.Z(false);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a0  */
    public static final void D(final ChatScreenModalBottomSheetDestination.ChannelEvents channelEvents, final mm mmVar, final l08.j jVar, final p69.b bVar, h9.m mVar, final int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(461110228);
        int iGF = g51.d.GF(bfVar, bVar, i, g51.d.HB(bfVar, jVar, i, g51.d.V(bfVar, mmVar, i, g51.d.H4(bfVar, channelEvents, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            List list = channelEvents.B;
            int i24 = iGF >> 3;
            boolean zL = bfVar.L(list);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            byte b = 0;
            if (zL || objBV == bsVar) {
                Set setDZ = p52.b2.DZ(list);
                h9.bs bsVar2 = h9.bs.CL;
                fm fmVar = new fm(mmVar, setDZ, b);
                f75.q qVar = h9.dl.B;
                objBV = new h9.b3(bsVar2, fmVar);
                bfVar.CQ(objBV);
            }
            List list2 = (List) ((h9.dq) objBV).getValue();
            List list3 = list2;
            if (list2.isEmpty()) {
                list3 = null;
            }
            nh.J(mmVar, list3, bVar, bfVar, i24 & 910);
            if (list2.size() < channelEvents.B.size() && !mmVar.Q2.K()) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b44 = 0;
                    ctVarB5.F = new p69.j() { // from class: e00.fl
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            switch (b56) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i39 | 1);
                                    com.anthropic.claude.chat.bottomsheet.cf.D(channelEvents, mmVar, jVar, bVar, (h9.m) obj, iC2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i39 | 1);
                                    com.anthropic.claude.chat.bottomsheet.cf.D(channelEvents, mmVar, jVar, bVar, (h9.m) obj, iC3);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            if (list2.isEmpty()) {
                bfVar.CD(1630308334);
                bfVar.Z(false);
            } else {
                bfVar.CD(1630176677);
                hw hwVar = mmVar.XB.V;
                if ((iGF & 896) != 256) {
                    z = false;
                    if ((iGF & 512) != 0 && bfVar.N(jVar)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                Object objBV2 = bfVar.BV();
                if (z || objBV2 == bsVar) {
                    objBV2 = new bz(jVar);
                    bfVar.CQ(objBV2);
                }
                d73.l.Q(list2, hwVar, (p69.g) objBV2, bVar, bfVar, iGF & 7168);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b56 = 1;
            ctVarB6.F = new p69.j() { // from class: e00.fl
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.chat.bottomsheet.cf.D(channelEvents, mmVar, jVar, bVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.chat.bottomsheet.cf.D(channelEvents, mmVar, jVar, bVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void F(mm mmVar, l08.j jVar, h9.bf bfVar) {
        h0 h0Var = mmVar.B04;
        p51.b2 b2Var = p51.b2.B;
        byte b = 0;
        if (h0Var == null) {
            bfVar.CD(-413382807);
            h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.N(jVar), new bf9(jVar, (byte) 2)));
            bfVar.Z(false);
            return;
        }
        bfVar.CD(-413160754);
        boolean zL = bfVar.L(mmVar);
        Object objBV = bfVar.BV();
        Object obj = h9.l.B;
        if (zL || objBV == obj) {
            objBV = new h1(new qg(mmVar, (byte) 14));
            bfVar.CQ(objBV);
        }
        Object obj2 = (h1) objBV;
        f19.cn cnVar = (f19.cn) h0Var;
        bfVar.CD(978930310);
        Object obj3 = cnVar.B;
        h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.N(obj3), new f19.cm(obj3, b)));
        boolean zL2 = bfVar.L(obj2);
        f17.f fVar = cnVar.C;
        String str = cnVar.D;
        c31 c31Var = cnVar.F;
        f17.f fVar2 = cnVar.G;
        f41.bq bqVar = cnVar.H;
        f41.bq bqVar2 = cnVar.J;
        Object objBV2 = bfVar.BV();
        if (zL2 || objBV2 == obj) {
            objBV2 = h9.dl.C(new sl(obj2, (Object) fVar, (Object) str, (Object) c31Var, (Object) fVar2, (Object) bqVar, (Object) bqVar2, (byte) 13));
            bfVar.CQ(objBV2);
        }
        h9.dq dqVar = (h9.dq) objBV2;
        Object obj4 = (q14.c) g17.b.C(q14.c.class, bfVar);
        Object objBV3 = bfVar.BV();
        if (objBV3 == obj) {
            objBV3 = new h8();
            bfVar.CQ(objBV3);
        }
        Object obj5 = (h8) objBV3;
        Object obj6 = (m4.cg) bfVar.Q(m4.cm.F);
        p92.p pVar = (p92.p) bfVar.Q(k43.b.B);
        Object objBV4 = bfVar.BV();
        if (objBV4 == obj) {
            objBV4 = h9.j.B0(bfVar);
            bfVar.CQ(objBV4);
        }
        Object obj7 = (p90.b8) objBV4;
        Object objBK = k26.b0.BK(pVar, bfVar);
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412fb, bfVar);
        String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412cb, bfVar);
        boolean zL3 = bfVar.L(obj2) | bfVar.L(obj4) | bfVar.L(obj5) | bfVar.L(obj6) | bfVar.L(pVar) | bfVar.L(obj7) | bfVar.L(objBK) | bfVar.L(strS) | bfVar.L(strS2);
        b35 b35Var = cnVar.K;
        Object objBV5 = bfVar.BV();
        if (zL3 || objBV5 == obj) {
            bh8 bh8Var = new bh8(obj5, obj4, (Object) b35Var, (Object) dqVar, (byte) 12);
            objBV5 = new h2(p83.b.J(p52.t.C0(new wc[]{objBK != null ? new wc(g98.d.F.JK, strS, false, null, null, null, new f19.bg(objBK, bh8Var, (byte) 5), 60) : null, new wc(g98.d.F.D6, strS2, false, null, null, null, new bh8(obj7, obj6, (Object) bh8Var, (Object) pVar, (byte) 13), 60)})), new i9.d(796982145, new f19.bp(obj5, obj4, dqVar, (byte) 2), true));
            bfVar.CQ(objBV5);
        }
        h2 h2Var = (h2) objBV5;
        bfVar.Z(false);
        h2Var.getClass();
        nw.J("Debug", (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new c56(0, jVar, null, "", "c1bebb4ca5f4", 1, (byte) 28))), false, false, h9.CG, h14.f6.CK, false, null, h2Var.B, null, true, null, null, h2Var.C, bfVar, 221568, 6, 6856);
        bfVar.Z(false);
    }

    public static final void G(ChatScreenModalBottomSheetDestination.ReceivedMessage receivedMessage, mm mmVar, l08.j jVar, h9.bf bfVar) {
        Object obj = (g12.j) g17.b.C(g12.j.class, bfVar);
        p4 p4Var = mmVar.XB.BB;
        p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.N(receivedMessage) | bfVar.L(p4Var) | bfVar.N(obj), new e00.cj((Object) mmVar, (Object) receivedMessage, obj, (Object) p4Var, (byte) 3));
        kd kdVar = (kd) l01.b.Q(p70.b8.B(kd.class), l01.b.L(p70.b8.B(kd.class)), null, gVar, bfVar, 4);
        ld ldVar = kdVar.CG;
        if (ldVar == null || p4Var == null) {
            bfVar.CD(864685801);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.N(jVar), new c0(jVar)));
        } else {
            bfVar.CD(864687364);
            d73.l.B3(ldVar, (f60.bx) kdVar.CJ.getValue(), p4Var, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(kdVar), new c1(0, kdVar, null, "", "f98e4fc3808f", 0))), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new c2(0, jVar, null, "", "c1bebb4ca5f4", 1))), bfVar, 0);
        }
        bfVar.Z(false);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    public static final void H(ChatScreenModalBottomSheetDestination.SessionEdits sessionEdits, mm mmVar, p69.b bVar, rq rqVar, p69.b bVar2, kw kwVar, h9.m mVar, int i, int i24) {
        boolean z;
        rq rqVar2 = rqVar;
        kw kwVar2 = kwVar;
        rs rsVar = mmVar.B00;
        if ((i24 & 8) != 0) {
            rqVar2 = null;
        }
        if ((i24 & 32) != 0) {
            kwVar2 = null;
        }
        if (rsVar == null) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(1407583682);
            boolean z8 = true;
            if ((((i & 896) ^ 384) <= 256 || !bfVar.L(bVar)) && (i & 384) != 256) {
                z8 = false;
            }
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, z8, new c3(bVar)));
            bfVar.Z(false);
            return;
        }
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CD(1407814291);
        String str = sessionEdits.C;
        rr rrVar = str != null ? new rr(sessionEdits.D, str, sessionEdits.F) : null;
        e00.cc ccVar = new e00.cc(rsVar, rrVar, (byte) 2);
        dg4 dg4VarR5 = mmVar.R5();
        boolean zR4 = mmVar.R4();
        if (mmVar.Q2.K()) {
            z = p70.q.H(rsVar != null ? rsVar.C1() : null, s3.CH) ? false : true;
        }
        n5.BF(ccVar, dg4VarR5, zR4, z, mmVar.R7(), bVar, bVar2, mmVar.F3(), rqVar2 != null, kwVar2, i9.k.G(1408282949, new c27.b0((Object) sessionEdits, (Object) rrVar, (Object) mmVar, (Object) rsVar, (Object) bVar2, (Object) rqVar2, (byte) 13), bfVar2), bfVar2, ((i << 9) & 458752) | ((i << 6) & 3670016) | ((i << 12) & 1879048192), 6);
        bfVar2.Z(false);
    }

    public static final void J(mm mmVar, l08.j jVar, h9.bf bfVar) {
        sk skVar = mmVar.B06;
        if (skVar != null) {
            bfVar.CD(-1402752141);
            nw.J(skVar.B(bfVar), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new fr(0, jVar, null, "", "c1bebb4ca5f4", 1, (byte) 2))), false, false, null, null, false, null, null, null, true, null, new kq(skVar, sk.class, "canClose", "getCanClose()Z", 0, (byte) 14), i9.k.G(-658803658, new bs7(skVar, jVar, (byte) 8), bfVar), bfVar, 384, 3078, 3064);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1402974163);
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.N(jVar), new bf9(jVar, (byte) 3)));
            bfVar.Z(false);
        }
    }

    public static final void K(mm mmVar, l08.j jVar, h9.bf bfVar) {
        boolean zL = bfVar.L(mmVar);
        Object objBV = bfVar.BV();
        Object obj = h9.l.B;
        if (zL || objBV == obj) {
            objBV = new ss(new qg(mmVar, (byte) 22), new qg(mmVar, (byte) 23), new qg(mmVar, (byte) 24));
            bfVar.CQ(objBV);
        }
        Object obj2 = (ss) objBV;
        sv svVar = mmVar.XB.BX;
        sr srVar = null;
        if (svVar == null) {
            bfVar.CD(1121282488);
        } else {
            bfVar.CD(-1903492247);
            f41.fj fjVar = (f41.fj) svVar;
            l9 l9Var = fjVar.CF;
            bfVar.CD(1816342772);
            Object objD = l9Var.D();
            if (objD != null) {
                if (!fjVar.CG.B()) {
                    objD = null;
                }
                if (objD != null) {
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1422a3, bfVar);
                    boolean zL2 = bfVar.L(objD) | bfVar.L(strS) | bfVar.L(obj2);
                    bp6 bp6Var = fjVar.CH;
                    k8 k8Var = fjVar.CJ;
                    xp xpVar = fjVar.CK;
                    Object objBV2 = bfVar.BV();
                    if (zL2 || objBV2 == obj) {
                        objBV2 = new sr(new i9.d(-1380839513, new f13.c2(bp6Var, objD, obj2, k8Var, l9Var, xpVar, (byte) 12), true), strS);
                        bfVar.CQ(objBV2);
                    }
                    srVar = (sr) objBV2;
                }
            }
            bfVar.Z(false);
        }
        bfVar.Z(false);
        nt.F(srVar, true, false, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new fr(0, jVar, null, "", "c1bebb4ca5f4", 1, (byte) 4))), bfVar, 432);
        if (srVar != null) {
            bfVar.CD(-1903487061);
            nw.J(srVar.B, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new fr(0, jVar, null, "", "c1bebb4ca5f4", 1, (byte) 5))), false, false, null, null, false, null, null, null, true, null, null, srVar.C, bfVar, 384, 6, 7160);
        } else {
            bfVar.CD(1121580678);
        }
        bfVar.Z(false);
    }

    public static final void L(ChatScreenModalBottomSheetDestination.Usage usage, mm mmVar, l08.j jVar, p69.g gVar, h9.bf bfVar) {
        h3 h3Var;
        p92.p pVar;
        gc gcVarC0;
        b08.c1 c1Var;
        k73.fj fjVar;
        jg jgVarP1;
        k73.b0 b0Var;
        h9.bf bfVar2 = bfVar;
        bfVar2.CD(-1938185453);
        xb xbVar = mmVar.B05;
        p51.b2 b2Var = p51.b2.B;
        if (xbVar == null) {
            bfVar2.CD(1057808901);
            h9.j.L(bfVar2, b2Var, (p69.j) g51.r.C(bfVar2, bfVar2.N(jVar), new c6(jVar)));
            bfVar2.Z(false);
        } else {
            bfVar2.CD(1058093791);
            i62.cs csVar = (i62.cs) bfVar2.Q(i62.cv.C);
            boolean zBooleanValue = ((Boolean) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar2, bfVar2.L(csVar), new d92.x(csVar, (byte) 29)), bfVar2, 0)).booleanValue();
            h9.bs bsVar = h9.l.B;
            if (zBooleanValue) {
                bfVar2.CD(1058175321);
                lj ljVar = lj.INSTANCE;
                cb cbVar = new cb(0, jVar, null, "", "c1bebb4ca5f4", 1);
                String strL = l01.b.L(p70.b8.B(ll.class));
                h9 h9Var = g1.G;
                Object objBV = bfVar.BV();
                if (objBV == bsVar) {
                    objBV = e00.bn.CM;
                    bfVar2.CQ(objBV);
                }
                p69.g gVar2 = (p69.g) objBV;
                Object objBV2 = bfVar.BV();
                if (objBV2 == bsVar) {
                    objBV2 = e00.bk.CJ;
                    bfVar2.CQ(objBV2);
                }
                p69.b bVar = (p69.b) objBV2;
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = e00.bk.CK;
                    bfVar2.CQ(objBV3);
                }
                p69.b bVar2 = (p69.b) objBV3;
                Object objBV4 = bfVar.BV();
                if (objBV4 == bsVar) {
                    objBV4 = new bf4(ljVar, (byte) 4);
                    bfVar2.CQ(objBV4);
                }
                l08.j jVarBK = k28.b.BK(strL, true, bVar2, null, ljVar, (p69.b) objBV4, bfVar2);
                bfVar2.CD(478145187);
                bfVar2.Z(false);
                h14.b4 b4VarBM = g04.b.BM(strL, bfVar2);
                boolean zN = bfVar2.N(b4VarBM) | bfVar2.N(jVarBK);
                Object objBV5 = bfVar.BV();
                if (zN || objBV5 == bsVar) {
                    objBV5 = new d99.bc_(b4VarBM, jVarBK, ljVar, (byte) 2);
                    bfVar2.CQ(objBV5);
                }
                p69.b bVar3 = (p69.b) objBV5;
                Object objM = e8.l.M(-685644005, false, bfVar2);
                if (objM == bsVar) {
                    objM = h0.ct.M(0, bfVar2);
                }
                h9.cf cfVar = (h9.cf) objM;
                Object objBV6 = bfVar.BV();
                if (objBV6 == bsVar) {
                    objBV6 = h9.j.BH(null);
                    bfVar2.CQ(objBV6);
                }
                h9.c6 c6Var = (h9.c6) objBV6;
                boolean zL = bfVar2.L(null) | bfVar2.L(bVar3);
                Object objBV7 = bfVar.BV();
                if (zL || objBV7 == bsVar) {
                    objBV7 = new d37.b8(bVar3, (byte) 4);
                    bfVar2.CQ(objBV7);
                }
                g04.b.J(c6Var, strL, jVarBK, cfVar, h9Var, null, gz.CG, gVar2, false, bVar, null, b4VarBM, (p69.b) objBV7, new gf(bVar3, cbVar, (byte) 17), bfVar, 3590, 0);
                bfVar2 = bfVar2;
                boolean zL2 = bfVar2.L(jVarBK);
                Object objBV8 = bfVar.BV();
                if (zL2 || objBV8 == bsVar) {
                    objBV8 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar3);
                    bfVar2.CQ(objBV8);
                }
                h3Var = (h3) objBV8;
                bfVar2.Z(false);
            } else {
                bfVar2.CD(1058295539);
                bfVar2.Z(false);
                h3Var = null;
            }
            boolean zL3 = bfVar2.L(usage) | bfVar2.L(gVar) | bfVar2.L(h3Var) | bfVar2.L(jVar) | bfVar2.L(mmVar);
            Object objBV9 = bfVar.BV();
            xd xdVar = xd.CH;
            if (zL3 || objBV9 == bsVar) {
                xd xdVar2 = xdVar;
                if (!usage.C) {
                    xdVar2 = usage.B ? xd.CG : xd.CF;
                }
                if (h3Var != null) {
                    gVar = new e00.fc(h3Var, (byte) 0);
                }
                objBV9 = new xc(xdVar2, gVar, new cc(0, jVar, null, "", "c1bebb4ca5f4", 1), new j4(mmVar, (byte) 6));
                bfVar2.CQ(objBV9);
            }
            xc xcVar = (xc) objBV9;
            g7 g7Var = (g7) xbVar;
            xd xdVar3 = xcVar.B;
            bfVar2.CD(-1010591253);
            jt jtVar = g7Var.B;
            p69.b bVar4 = g7Var.C;
            Object objBV10 = bfVar.BV();
            if (objBV10 == bsVar) {
                Integer numValueOf = null;
                if (jtVar != null && (jgVarP1 = jtVar.P1()) != null && (b0Var = jgVarP1.K2) != null) {
                    numValueOf = Integer.valueOf(b0Var.JX);
                }
                int iOrdinal = xdVar3.ordinal();
                if (iOrdinal != 0) {
                    tn tnVar = tn.CODE;
                    if (iOrdinal != 1) {
                        objBV10 = new k73.f3(numValueOf, tnVar);
                    } else {
                        k73.ff ffVar = (k73.ff) bVar4.invoke();
                        if (ffVar == null || (fjVar = ffVar.C) == null) {
                            fjVar = k73.fg.CH;
                        }
                        objBV10 = new k73.f5(fjVar, numValueOf, tnVar);
                    }
                } else {
                    objBV10 = new k73.f8(numValueOf);
                }
                bfVar2.CQ(objBV10);
            }
            k73.f7 f7Var = (k73.f7) objBV10;
            boolean z = xdVar3 == xdVar;
            Object objBV11 = bfVar.BV();
            if (objBV11 == bsVar) {
                objBV11 = jm.B(Integer.MAX_VALUE, 0, null, 6);
                bfVar2.CQ(objBV11);
            }
            p92.p pVar2 = (p92.p) objBV11;
            if (z) {
                bfVar2.CD(-515543624);
                bfVar2.Z(false);
                pVar = pVar2;
            } else {
                bfVar2.CD(-515542350);
                pVar = (p92.p) bfVar2.Q(k43.b.B);
                bfVar2.Z(false);
            }
            k73.bh bhVarC2 = j78.c0.C2(f7Var, pVar, null, bfVar2, 4);
            if (z) {
                bfVar2.CD(1198117158);
                c1Var = new b08.c1(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14279d, bfVar2), (i9.d) null, i9.k.G(1597882790, new cn8(bhVarC2, pVar2, xcVar, g7Var.D, (p92.p) bfVar2.Q(k43.b.B), (byte) 27), bfVar2), 12);
                bfVar2.Z(false);
            } else {
                bfVar2.CD(1199117559);
                bfVar2.Z(false);
                if (jtVar == null) {
                    bfVar2.CD(1199161206);
                    gcVarC0 = null;
                } else {
                    bfVar2.CD(1199161207);
                    gcVarC0 = f07.bv.C0(jtVar, (p69.g) ((p70.m) g51.r.C(bfVar2, bfVar2.L(jtVar), new bf7(1, jtVar, null, "", "4973089149ac", 0, (byte) 16))), bfVar2);
                }
                bfVar2.Z(false);
                if (jtVar != null) {
                    bfVar2.CD(-515502417);
                    h9.j.L(bfVar2, jtVar, (p69.j) g51.r.C(bfVar2, bfVar2.L(jtVar), new bq6(jtVar, (byte) 25)));
                } else {
                    bfVar2.CD(1199359607);
                }
                bfVar2.Z(false);
                boolean zL4 = bfVar2.L(bhVarC2) | bfVar2.L(gcVarC0);
                Object objBV12 = bfVar.BV();
                if (zL4 || objBV12 == bsVar) {
                    objBV12 = new f19.cb(bhVarC2, gcVarC0, (byte) 1);
                    bfVar2.CQ(objBV12);
                }
                c1Var = new b08.c1(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1427c5, bfVar2), i9.k.G(956005258, new b83(bhVarC2, (p69.b) objBV12, (byte) 7), bfVar2), i9.k.G(335382859, new rf((Object) xcVar, (Object) gcVarC0, (Object) bhVarC2, (byte) 12), bfVar2), 2);
            }
            bfVar2.Z(false);
            if (h3Var != null) {
                bfVar2.CD(1059370030);
                h9.j.L(bfVar2, b2Var, (p69.j) g51.r.C(bfVar2, bfVar2.N(h3Var), new c7(h3Var)));
                h14.dq.G(h3Var, null, null, false, false, 0.0f, null, null, null, null, false, new e00.c1((Object) c1Var, (Object) csVar, (Object) h3Var, (byte) 5), bfVar, 0, 0, 2046);
                h0.ct.B5(bfVar, false, false, false);
                return;
            }
            bfVar2.CD(1060293551);
            bfVar2.Z(false);
            nw.J((String) c1Var.H, (p69.b) ((p70.m) g51.r.C(bfVar2, bfVar2.N(jVar), new c9(0, jVar, null, "", "c1bebb4ca5f4", 1))), false, c1Var.F, null, null, false, null, null, null, c1Var.G, (p69.j) c1Var.C, null, (i9.d) c1Var.D, bfVar2, 384, 0, 5104);
            bfVar2.Z(false);
        }
        bfVar2.Z(false);
    }

    public static final void M(ChatScreenModalBottomSheetDestination.SessionEdits sessionEdits, rr rrVar, mm mmVar, rs rsVar, fw fwVar, p69.b bVar, boolean z, rq rqVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1249580276);
        int iF4 = g51.d.F4(bfVar, rqVar, i, i24, g51.d.DC(bfVar, z, i, g51.d.GM(bfVar, bVar, i, g51.d.CB(bfVar, fwVar, i, g51.d.HF(bfVar, rsVar, i, g51.d.BB(bfVar, mmVar, i, g51.d.V(bfVar, rrVar, i, g51.d.H4(bfVar, sessionEdits, i, i))))))));
        if (g51.d.JB(bfVar, iF4)) {
            if ((i24 & 128) != 0) {
                rqVar = null;
            }
            h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
            b64.q qVar = mmVar.ZX;
            List list = ((dg4) ((h9.b3) qVar.CH).getValue()) != null ? (List) ((hh) qVar.CG).invoke() : p52.b9.CF;
            boolean z8 = !k7.W(mmVar.W6.F());
            j73.b9 b9Var = (j73.b9) g17.b.C(j73.b9.class, bfVar);
            boolean zL = bfVar.L(b9Var) | g51.r.D(iF4, 256) | bfVar.L(list) | g51.r.D(iF4, 16416) | bfVar.M(z8) | bfVar.J(sessionEdits.B.ordinal()) | g51.r.D(iF4, 8388608);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new rt(list, rrVar, fwVar, z8, sessionEdits.B, new qg(mmVar, (byte) 20), new qg(mmVar, (byte) 21), z, new fn(mmVar, b9Var, (byte) 0), rqVar, new fp(mmVar, c6VarBS));
                bfVar.CQ(objBV);
            }
            rsVar.C4((rt) objBV, bfVar, (iF4 >> 6) & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fq(sessionEdits, rrVar, mmVar, rsVar, fwVar, bVar, z, rqVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0073  */
    public static final void N(final ChatScreenFileSheetDestination.SessionEdits sessionEdits, final mm mmVar, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        p69.b bVar4;
        p69.g gVarC3;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-135418777);
        int iGJ = g51.d.GJ(bfVar, bVar3, i, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, mmVar, i, g51.d.H4(bfVar, sessionEdits, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            h9.c6 c6VarBS = h9.j.BS(bVar2, bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                rs rsVar = mmVar.B00;
                objBV = null;
                if (rsVar != null && (gVarC3 = rsVar.C3()) != null) {
                    objBV = new kw(new ds6(c6VarBS, (byte) 13), gVarC3);
                }
                bfVar.CQ(objBV);
            }
            kw kwVar = (kw) objBV;
            boolean z8 = ((p69.b) bfVar.Q(h14.h8.B)).invoke() != null;
            if (z8) {
                z = false;
            } else {
                z = true;
                if (kwVar != null && kwVar.D.B()) {
                    z = false;
                }
            }
            boolean zM = bfVar.M(z);
            Object objBV2 = bfVar.BV();
            Object obj = objBV2;
            if (zM || objBV2 == bsVar) {
                m3.cf cfVar = new m3.cf();
                cfVar.B = Boolean.valueOf(z);
                bfVar.CQ(cfVar);
                obj = cfVar;
            }
            m3.cf cfVar2 = (m3.cf) obj;
            if (p70.q.H(cfVar2.B, Boolean.TRUE) && ((Boolean) bVar.invoke()).booleanValue()) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: e00.fd
                    @Override // p69.j
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.chat.bottomsheet.cf.N(sessionEdits, mmVar, bVar, bVar2, bVar3, (h9.m) obj2, iC2);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.chat.bottomsheet.cf.N(sessionEdits, mmVar, bVar, bVar2, bVar3, (h9.m) obj2, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                cfVar2.B = Boolean.FALSE;
                int i24 = iGJ >> 6;
                h9.c6 c6VarBS2 = h9.j.BS(bVar, bfVar);
                k58.f5 f5Var = (k58.f5) bfVar.Q(k58.f6.B);
                if (!z8 || f5Var == null) {
                    bfVar.CD(-1288394772);
                    bfVar.Z(false);
                    bVar4 = bVar3;
                } else {
                    bfVar.CD(-1285558554);
                    p77.b bVar5 = (p70.m) g51.r.C(bfVar, bfVar.N(f5Var), new cd(0, f5Var, null, "", "64f29a7bc382", 0));
                    bfVar.Z(false);
                    bVar4 = (p69.b) bVar5;
                }
                ChatScreenModalBottomSheetDestination.SessionEdits sessionEdits2 = sessionEdits.B;
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = new rq(new ds6(c6VarBS2, (byte) 14));
                    bfVar.CQ(objBV3);
                }
                H(sessionEdits2, mmVar, bVar3, (rq) objBV3, bVar4, kwVar, bfVar, (iGJ & 112) | 3072 | (i24 & 896), 0);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: e00.fd
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i210 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iC2 = h9.j.C2(i210 | 1);
                            com.anthropic.claude.chat.bottomsheet.cf.N(sessionEdits, mmVar, bVar, bVar2, bVar3, (h9.m) obj2, iC2);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iC3 = h9.j.C2(i210 | 1);
                            com.anthropic.claude.chat.bottomsheet.cf.N(sessionEdits, mmVar, bVar, bVar2, bVar3, (h9.m) obj2, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0309  */
    /* JADX WARN: Code duplicated, block: B:133:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:21:0x008b  */
    public static final b16.b9 P(ChatScreenModalBottomSheetDestination.BackgroundTask backgroundTask, mm mmVar, h9.bf bfVar) {
        Object next;
        Object next2;
        Object b4Var;
        boolean z;
        f88.jt jtVar;
        boolean zR;
        cl4 cl4Var;
        j10.fw fwVar;
        j18.ch chVar;
        j18.cn cnVar;
        Iterator<E> it = mmVar.SG().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!p70.q.H(((f88.jt) next).JX, backgroundTask.B));
        f88.jt jtVar2 = (f88.jt) next;
        h9.bf bfVar2 = bfVar;
        boolean z8 = false;
        j8 j8Var = (j8) l01.b.Q(p70.b8.B(j8.class), l01.b.L(p70.b8.B(j8.class)), null, (p69.g) g51.r.C(bfVar2, false, new d99.c((byte) 24)), bfVar2, 4);
        Iterator<E> it2 = ((p83.f) mmVar.XF.getValue()).iterator();
        do {
            next2 = null;
            if (!it2.hasNext()) {
                break;
            }
            next2 = it2.next();
        } while (!p70.q.H(((j9) next2).B, backgroundTask.B));
        j9 j9Var = (j9) next2;
        if (j9Var == null) {
            j9Var = null;
        } else if (j9Var.F == f88.t.CJ) {
            f88.jt jtVar3 = (f88.jt) j8Var.CF.getValue();
            if ((jtVar3 != null ? jtVar3.JZ : null) == jr.CF) {
                j9Var = null;
            }
        }
        if (jtVar2 != null) {
            b4Var = new e89.b5(jtVar2);
        } else {
            b4Var = null;
            if (j9Var != null) {
                b4Var = new e89.b4(j9Var);
            }
        }
        if (b4Var != null) {
            bfVar2.CD(1551275408);
            h9.j.R((p69.b) g51.r.C(bfVar2, bfVar2.L(j8Var) | bfVar2.L(jtVar2), new df5(j8Var, jtVar2, (byte) 25)), bfVar2);
        } else {
            bfVar2.CD(844936795);
        }
        bfVar2.Z(false);
        if (b4Var == null) {
            f88.jt jtVar4 = (f88.jt) j8Var.CF.getValue();
            b4Var = null;
            if (jtVar4 != null) {
                b4Var = new e89.b6(jtVar4);
            }
        }
        if (b4Var == null) {
            bfVar2.CD(845042535);
            bfVar2.Z(false);
            return null;
        }
        bfVar2.CD(845042536);
        e89.b8 b8Var = mmVar.B02;
        b16.b9 b9Var = null;
        if (b8Var == null) {
            bfVar2.CD(2017745108);
            bfVar2.Z(false);
        } else {
            bfVar2.CD(1312014541);
            f41.b2 b2Var = (f41.b2) b8Var;
            j7 j7Var = b2Var.CG;
            bfVar2.CD(292555776);
            boolean zL = bfVar2.L(b4Var);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                if (b4Var instanceof e89.b5) {
                    objBV = f41.b4.G(((e89.b5) b4Var).B);
                } else {
                    objBV = b4Var instanceof e89.b4 ? f41.b4.F(((e89.b4) b4Var).B) : f41.b4.G(((e89.b6) b4Var).B);
                }
                bfVar2.CQ(objBV);
            }
            j18.ch chVar2 = (j18.ch) objBV;
            j18.cj cjVarB39 = chVar2.B39();
            String str = chVar2.JX;
            j18.cn cnVar2 = chVar2.K3;
            j18.cj cjVar = j18.cj.CF;
            p83.j jVarB = p84.k.CG;
            if (cjVarB39 == cjVar) {
                bfVar2.CD(1040848568);
                fs fsVar = b2Var.CF;
                boolean z10 = b4Var instanceof e89.b6;
                bfVar2.CD(-1629401845);
                boolean zL2 = bfVar2.L(fsVar) | bfVar2.L(chVar2);
                Object objBV2 = bfVar.BV();
                if (zL2 || objBV2 == bsVar) {
                    objBV2 = h9.dl.C(new f41.bs(fsVar, chVar2, (byte) 21));
                    bfVar2.CQ(objBV2);
                }
                p51.k kVar = (p51.k) ((h9.dq) objBV2).getValue();
                if (kVar == null) {
                    bfVar2.Z(false);
                } else {
                    String str2 = ((k32.f5) kVar.CF).B;
                    String str3 = ((k32.fm) kVar.CG).B;
                    j11.cd cdVar = (j11.cd) g17.b.C(j11.cd.class, bfVar2);
                    g12.z zVar = (g12.z) g17.b.C(g12.z.class, bfVar2);
                    g12.j jVar = (g12.j) g17.b.C(g12.j.class, bfVar);
                    k32.f5 f5Var = new k32.f5(str2);
                    k32.fm fmVar = new k32.fm(str3);
                    boolean zN = bfVar.N(fsVar) | bfVar.L(str2) | bfVar.L(chVar2) | bfVar.L(str3) | bfVar.N(cdVar) | bfVar.N(zVar) | bfVar.N(jVar);
                    xz xzVar = new xz((byte) 20, (Object) fsVar, (Object) chVar2, (Object) str3, (Object) cdVar, (Object) zVar, (Object) jVar, str2);
                    bfVar2 = bfVar;
                    z8 = false;
                    byte b = 4;
                    cm3 cm3Var = (cm3) l01.b.Q(p70.b8.B(cm3.class), p52.v.T(l01.b.L(p70.b8.B(cm3.class)), f5Var, str, fmVar), null, (p69.g) g51.r.C(bfVar2, zN, xzVar), bfVar2, 4);
                    cl4 cl4Var2 = cm3Var.K1;
                    g66.bg bgVar = fsVar.H;
                    if (cl4Var2 != null) {
                        zR = bgVar.R();
                    } else {
                        zR = true;
                        if (bgVar.Q(g66.bf.CG)) {
                            zR = false;
                        }
                    }
                    if (zR) {
                        bfVar2.Z(false);
                    } else {
                        if (cnVar2.B()) {
                            cl4Var = cl4.CH;
                        } else {
                            cl4Var = z10 ? cl4.CG : cl4.CF;
                        }
                        h9.j.P(cm3Var, cl4Var, (p69.j) g51.r.C(bfVar2, bfVar2.L(cm3Var) | bfVar2.J(cl4Var.ordinal()), new f41.cd(cm3Var, cl4Var, b)), bfVar2);
                        cm0 cm0Var = (cm0) cm3Var.CM.getValue();
                        boolean zL3 = bfVar2.L(str);
                        Object objBV3 = bfVar.BV();
                        if (zL3 || objBV3 == bsVar) {
                            objBV3 = new lk();
                            bfVar2.CQ(objBV3);
                        }
                        lk lkVar = (lk) objBV3;
                        boolean z11 = cm0Var instanceof cl7;
                        cl7 cl7Var = z11 ? (cl7) cm0Var : null;
                        if (cl7Var != null && (fwVar = cl7Var.B) != null && (chVar = fwVar.B) != null && (cnVar = fv.C(chVar, chVar2).K3) != null) {
                            cnVar2 = cnVar;
                        }
                        boolean zL4 = bfVar2.L(cm3Var);
                        Object objBV4 = bfVar.BV();
                        if (zL4 || objBV4 == bsVar) {
                            objBV4 = new jk(new f41.ch(0, cm3Var, null, "", "b832d4d32b70", 0, (byte) 8));
                            bfVar.CQ(objBV4);
                        }
                        jk jkVar = (jk) objBV4;
                        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403da, bfVar);
                        String strCN = rh.CN(cnVar2, bfVar);
                        if (!cnVar2.B() && ((Boolean) cm3Var.CP.getValue()).booleanValue()) {
                            strCN = null;
                        }
                        if (cnVar2.B()) {
                            cl7 cl7Var2 = z11 ? (cl7) cm0Var : null;
                            if ((cl7Var2 != null ? cl7Var2.C : null) instanceof f33.bf) {
                                bfVar.CD(211947973);
                            } else {
                                bfVar.CD(212008640);
                                jVarB = p83.b.B(new wc(l7.B, g35.f.S(l7.C, bfVar), ((Boolean) cm3Var.CN.getValue()).booleanValue(), null, null, null, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jkVar), new f41.ch(0, jkVar, null, "", "fd84a014de00", 0, (byte) 6))), 56));
                            }
                        } else {
                            bfVar.CD(212008640);
                            jVarB = p83.b.B(new wc(l7.B, g35.f.S(l7.C, bfVar), ((Boolean) cm3Var.CN.getValue()).booleanValue(), null, null, null, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jkVar), new f41.ch(0, jkVar, null, "", "fd84a014de00", 0, (byte) 6))), 56));
                        }
                        bfVar2 = bfVar;
                        z8 = false;
                        bfVar2.Z(false);
                        i9.d dVarF = lkVar.F();
                        if (!fsVar.F.B()) {
                            dVarF = null;
                        }
                        b9Var = new b16.b9(strS, strCN, jVarB, dVarF, i9.k.G(301644588, new cn8(chVar2, cm0Var, cm3Var, jkVar, lkVar, (byte) 26), bfVar2), 16);
                        bfVar2.Z(false);
                    }
                }
                bfVar2.Z(z8);
                bfVar2.Z(z8);
            } else {
                bfVar2.CD(1040950434);
                bfVar2.Z(false);
                if (!chVar2.B43() || (b4Var instanceof e89.b6)) {
                    bfVar2.Z(false);
                } else {
                    if (j7Var.NZ().contains(str)) {
                        z = true;
                    } else {
                        e89.b5 b5Var = b4Var instanceof e89.b5 ? (e89.b5) b4Var : null;
                        z = false;
                        if (b5Var != null && (jtVar = b5Var.B) != null && jtVar.K7) {
                            z = true;
                        }
                    }
                    h9.c6 c6Var = (h9.c6) j3.b.H(new Object[]{cnVar2}, (p69.b) g51.r.C(bfVar2, false, new f39.b4((byte) 9)), bfVar2, 48);
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140a72, bfVar2);
                    nq nqVar = (nq) j7Var.CG;
                    ct4 ct4VarK = nqVar.B.K(nqVar.C);
                    if ((ct4VarK != null ? ct4VarK.CF.CG() : null) == null || !rh.D0(chVar2, ((Boolean) b2Var.CH.B.getValue()).booleanValue())) {
                        bfVar2.CD(1041739384);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(1041468816);
                        jVarB = p83.b.B(new wc(g98.d.F.K5, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403d3, bfVar2), z, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403d6, bfVar2), null, null, (p69.b) g51.r.C(bfVar2, bfVar2.L(c6Var), new xq(c6Var, (byte) 26)), 48));
                        bfVar.Z(false);
                    }
                    bfVar2 = bfVar;
                    b9Var = new b16.b9(strS2, (String) null, jVarB, (i9.d) null, i9.k.G(-2131137665, new tg((Object) chVar2, z, (Object) b2Var.CJ, (Object) c6Var, (Object) j7Var, (byte) 4), bfVar2), 10);
                    bfVar2.Z(false);
                }
            }
            bfVar2.Z(false);
        }
        bfVar2.Z(false);
        return b9Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0066  */
    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    public static final i9.d Q(mm mmVar, e89.b9 b9Var, p69.g gVar, p69.g gVar2, h9.bf bfVar, int i) {
        boolean z;
        boolean z8;
        h9.bs bsVar = h9.bs.CL;
        p83.f fVarSG = mmVar.SG();
        p83.f fVar = (p83.f) mmVar.XF.getValue();
        boolean zL = bfVar.L(fVarSG) | bfVar.L(fVar);
        Object objBV = bfVar.BV();
        Object obj = h9.l.B;
        if (zL || objBV == obj) {
            ws wsVar = new ws(fVarSG, fVar, mmVar, (byte) 26);
            f75.q qVar = h9.dl.B;
            objBV = new h9.b3(bsVar, wsVar);
            bfVar.CQ(objBV);
        }
        h9.dq dqVar = (h9.dq) objBV;
        boolean zL2 = bfVar.L(fVarSG);
        Object objBV2 = bfVar.BV();
        if (zL2 || objBV2 == obj) {
            df5 df5Var = new df5(mmVar, fVarSG, (byte) 24);
            f75.q qVar2 = h9.dl.B;
            objBV2 = new h9.b3(bsVar, df5Var);
            bfVar.CQ(objBV2);
        }
        h9.dq dqVar2 = (h9.dq) objBV2;
        if (((i & 896) ^ 384) <= 256 || !bfVar.L(gVar)) {
            z = (i & 384) == 256;
        }
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(mmVar)) {
            z8 = (i & 6) == 4;
        }
        boolean z10 = z8 | z;
        Object objBV3 = bfVar.BV();
        if (z10 || objBV3 == obj) {
            objBV3 = mmVar.B02 != null ? new xj(gVar, (byte) 3) : null;
            bfVar.CQ(objBV3);
        }
        return i9.k.G(-300761199, new g0(b9Var, fVarSG, fVar, (p69.g) objBV3, dqVar, dqVar2, gVar2), bfVar);
    }

    public static final boolean R(mm mmVar) {
        if (mmVar.B01 != null) {
            return (mmVar.SG().isEmpty() && ((p83.f) mmVar.XF.getValue()).isEmpty()) ? false : true;
        }
        return false;
    }

    public static final void S(mm mmVar, ChatScreenModalBottomSheetDestination.SessionEdits sessionEdits, l08.j jVar, bb2 bb2Var) {
        if (T(mmVar, sessionEdits, bb2Var)) {
            return;
        }
        bp.J(jVar, sessionEdits, new d99.c((byte) 19));
    }

    public static final boolean T(mm mmVar, ChatScreenModalBottomSheetDestination.SessionEdits sessionEdits, bb2 bb2Var) {
        rs rsVar;
        if ((bb2Var.L() instanceof ChatScreenFileSheetDestination.SessionEdits) && (rsVar = mmVar.B00) != null) {
            k26.bj bjVar = sessionEdits.B;
            String str = sessionEdits.C;
            if (rsVar.C2(bjVar, str != null ? new rr(sessionEdits.D, str, sessionEdits.F) : null)) {
                return true;
            }
        }
        l08.j jVar = bb2Var.C;
        if (!(bb2Var.L() instanceof ChatScreenFileSheetDestination.SessionEdits) && (!bb2Var.S() || !((Boolean) bb2Var.B4.invoke()).booleanValue())) {
            return false;
        }
        bb2Var.T();
        b8.B(jVar);
        jVar.H(new b76((byte) 8), new b75(new ChatScreenFileSheetDestination[]{ChatScreenFileSheetDestination.Closed.INSTANCE, new ChatScreenFileSheetDestination.SessionEdits(sessionEdits)}, (byte) 12));
        return true;
    }

    public static final rm V(mm mmVar, kv kvVar, p69.g gVar, e00.ff ffVar, p69.g gVar2) {
        ws wsVar = new ws(mmVar, kvVar, gVar, (byte) 27);
        e00.fh fhVar = new e00.fh(mmVar, gVar2);
        st stVar = new st(gVar, (byte) 17);
        h9.b3 b3VarC = h9.dl.C(new df5(mmVar, kvVar, (byte) 26));
        ch7 ch7Var = new ch7(mmVar, (byte) 1);
        qg qgVar = new qg(mmVar, (byte) 18);
        qg qgVar2 = new qg(mmVar, (byte) 19);
        df5 df5Var = new df5(mmVar, wsVar, (byte) 27);
        df5 df5Var2 = new df5(fhVar, mmVar, (byte) 28);
        byte b = 0;
        e00.fj fjVar = new e00.fj(b3VarC, (byte) 0);
        df5 df5Var3 = new df5(stVar, mmVar, (byte) 29);
        qg qgVar3 = new qg(mmVar, (byte) 15);
        qg qgVar4 = new qg(mmVar, (byte) 16);
        qg qgVar5 = new qg(mmVar, (byte) 17);
        p69.g gVar3 = kvVar.C;
        return new rm(ch7Var, qgVar, qgVar2, df5Var, df5Var2, fjVar, df5Var3, qgVar3, qgVar4, qgVar5, gVar3 != null ? new e00.fg(gVar3, kvVar, b) : null, ffVar);
    }
}
