package com.anthropic.claude.chat.bottomsheet;

import d37.hz;
import d38.gf;
import d68.kr;
import d72.jt;
import d72.nh;
import d72.ns;
import d72.nt;
import d72.pf;
import d98.bf4;
import d98.cc1;
import d98.d07;
import d98.dq8;
import d98.m9;
import d98.mm;
import d98.p3;
import d98.qg;
import e00.fr;
import e00.h5;
import e00.jg;
import e32.k0;
import e92.jx;
import f88.m3;
import h14.g1;
import h14.gz;
import h14.h3;
import h14.h9;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dl {
    public static final void B(mm mmVar, k0 k0Var, p69.b bVar, h9.bf bfVar) {
        g62.c cVar = (g62.c) g17.b.C(g62.c.class, bfVar);
        boolean zT8 = mmVar.T8();
        h9.j.L(bfVar, Boolean.valueOf(zT8), (p69.j) g51.r.C(bfVar, bfVar.M(zT8) | bfVar.L(bVar), new kr(zT8, bVar, (byte) 4)));
        if (!zT8) {
            bfVar.CD(275953853);
            bfVar.Z(false);
            return;
        }
        bfVar.CD(273740670);
        k51.bk bkVar = (k51.bk) bfVar.Q(k51.bl.B);
        p69.b bVarBG = k51.l.BG(bfVar);
        p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.L(k0Var), new p3(mmVar, k0Var, (byte) 2));
        boolean z = mmVar.S5 != null;
        jx jxVar = mmVar.BB3;
        p69.g gVar = (p69.g) ((p70.m) g51.r.C(bfVar, bfVar.N(jxVar), new h5(1, jxVar, null, "", "fba88735a109", 0, (byte) 3)));
        p69.g gVar2 = (p69.g) g51.r.C(bfVar, bfVar.N(bkVar) | bfVar.L(mmVar) | bfVar.L(bVarBG), new e0.cv(bkVar, mmVar, bVarBG, (byte) 13));
        boolean zRX = mmVar.RX();
        p69.j jVar = (p69.j) ((p70.m) g51.r.C(bfVar, bfVar.L(mmVar), new e00.dz(2, mmVar, null, "", "a20d40657c3b", 1, (byte) 2)));
        p69.b bVar3 = (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(mmVar), new fr(0, mmVar, null, "", "e4674225423b", 0, (byte) 14)));
        boolean zL = bfVar.L(mmVar) | bfVar.N(bkVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new hz(mmVar, bkVar, (byte) 29);
            bfVar.CQ(objBV);
        }
        ns.G(bVar2, z, cVar, gVar, gVar2, zRX, jVar, bVar3, bVar, (p69.g) objBV, bfVar, 0);
        bfVar.Z(false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final void C(ChatScreenModalBottomSheetDestination.Feedback feedback, mm mmVar, l08.j jVar, h9.bf bfVar) {
        f88.f1 f1VarM;
        m3 m3Var;
        e92.dl dlVar = mmVar.Q2;
        e25.m mVar = mmVar.BB9;
        c84.r rVar = feedback.C;
        c84.r rVar2 = c84.r.FLAG_OTHER;
        if (rVar == null) {
            rVar = rVar2;
        } else {
            if (feedback.D) {
                rVar = null;
            }
            if (rVar == null) {
                rVar = rVar2;
            }
        }
        mVar.getClass();
        c09.b6 b6Var = mVar.B;
        boolean zD = rVar.ordinal() != 10 ? mVar.D() : mVar.B();
        h9.j.L(bfVar, Boolean.valueOf(zD), (p69.j) g51.r.C(bfVar, bfVar.M(zD) | bfVar.N(jVar), new db(zD, jVar)));
        d07 d07VarBZ = nh.BZ(mmVar, feedback.B, bfVar, 0);
        h9.j.L(bfVar, d07VarBZ, (p69.j) g51.r.C(bfVar, bfVar.L(d07VarBZ), new dc(d07VarBZ)));
        Object bpVar = mmVar.NH.B;
        if (bpVar instanceof k26.c) {
            c84.j jVarQH = mmVar.QH();
            String str = jVarQH != null ? jVarQH.B : null;
            bpVar = null;
            if (str != null) {
                bpVar = new k32.bp(str);
            }
        }
        nt.F(bpVar, dlVar.K(), false, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new dd(0, jVar, null, "", "c1bebb4ca5f4", 1))), bfVar, 384);
        boolean zL = bfVar.L(mmVar);
        Object objBV = bfVar.BV();
        Object obj = h9.l.B;
        if (zL || objBV == obj) {
            objBV = h9.dl.C(new qg(mmVar, (byte) 26));
            bfVar.CQ(objBV);
        }
        h9.dq dqVar = (h9.dq) objBV;
        String str2 = feedback.B;
        boolean zL2 = bfVar.L(mmVar);
        Object objBV2 = bfVar.BV();
        if (zL2 || objBV2 == obj) {
            objBV2 = new df(mVar);
            bfVar.CQ(objBV2);
        }
        e25.j jVar2 = (e25.j) objBV2;
        Object obj2 = mmVar.BB9;
        p69.g gVar = (p69.g) ((p70.m) g51.r.C(bfVar, bfVar.L(obj2), new dg(1, obj2, null, "", "b158b2eb58f7", 0)));
        e25.t tVar = (e25.t) mVar.P.get();
        if (tVar == null || (f1VarM = ((e92.f8) b6Var.CL).G().M()) == null || (m3Var = f1VarM.B2) == null || !m3Var.H) {
            tVar = null;
        }
        Set setC = mVar.C();
        c84.r rVar3 = feedback.C;
        if (rVar3 != null) {
            rVar2 = rVar3;
        }
        e25.h.B(str2, jVar2, gVar, tVar, setC, rVar2, ((Boolean) dqVar.getValue()).booleanValue(), !dlVar.K(), feedback.D, ((e92.f8) b6Var.CL).B(f88.dz.KG), (p69.b) g51.r.C(bfVar, bfVar.N(jVar), new d45.cr(jVar, (byte) 22)), bfVar, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0181  */
    /* JADX WARN: Code duplicated, block: B:49:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x0229  */
    public static final void D(mm mmVar, l08.j jVar, p69.b bVar, p69.b bVar2, h9.bf bfVar) {
        h3 h3Var;
        Object obj;
        p69.g gVar;
        p69.j jVar2;
        bfVar.CD(-4296491);
        p69.b bVar3 = (p69.b) bfVar.Q(j93.br.C);
        Object objBV = bfVar.BV();
        Object obj2 = h9.l.B;
        if (objBV == obj2) {
            objBV = (Boolean) bVar3.invoke();
            objBV.getClass();
            bfVar.CQ(objBV);
        }
        if (((Boolean) objBV).booleanValue()) {
            bfVar.CD(852608808);
            LinkedComputerPage.Closed closed = LinkedComputerPage.Closed.INSTANCE;
            fr frVar = new fr(0, jVar, null, "", "c1bebb4ca5f4", 1, (byte) 16);
            String strL = l01.b.L(p70.b8.B(LinkedComputerPage.class));
            h9 h9Var = g1.G;
            Object objBV2 = bfVar.BV();
            if (objBV2 == obj2) {
                objBV2 = e00.bn.CN;
                bfVar.CQ(objBV2);
            }
            p69.g gVar2 = (p69.g) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == obj2) {
                objBV3 = e00.bk.CN;
                bfVar.CQ(objBV3);
            }
            p69.b bVar4 = (p69.b) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == obj2) {
                objBV4 = e00.bk.CP;
                bfVar.CQ(objBV4);
            }
            p69.b bVar5 = (p69.b) objBV4;
            Object objBV5 = bfVar.BV();
            if (objBV5 == obj2) {
                objBV5 = new bf4(closed, (byte) 6);
                bfVar.CQ(objBV5);
            }
            l08.j jVarBK = k28.b.BK(strL, true, bVar5, null, closed, (p69.b) objBV5, bfVar);
            bfVar.CD(2094791651);
            i36.bj.F(jVarBK, null, bfVar, 8, 2);
            bfVar.Z(false);
            h14.b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV6 = bfVar.BV();
            if (zN || objBV6 == obj2) {
                objBV6 = new d99.bc_(b4VarBM, jVarBK, closed, (byte) 4);
                bfVar.CQ(objBV6);
            }
            p69.b bVar6 = (p69.b) objBV6;
            Object objM = e8.l.M(-685644005, false, bfVar);
            if (objM == obj2) {
                objM = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objM;
            Object objBV7 = bfVar.BV();
            if (objBV7 == obj2) {
                objBV7 = h9.j.BH(null);
                bfVar.CQ(objBV7);
            }
            h9.c6 c6Var = (h9.c6) objBV7;
            boolean zL = bfVar.L(null) | bfVar.L(bVar6);
            Object objBV8 = bfVar.BV();
            if (zL || objBV8 == obj2) {
                objBV8 = new d37.b8(bVar6, (byte) 6);
                bfVar.CQ(objBV8);
            }
            g04.b.J(c6Var, strL, jVarBK, cfVar, h9Var, null, gz.CG, gVar2, false, bVar4, null, b4VarBM, (p69.b) objBV8, new gf(bVar6, frVar, (byte) 19), bfVar, 3590, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV9 = bfVar.BV();
            if (zL2 || objBV9 == obj2) {
                objBV9 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar6);
                bfVar.CQ(objBV9);
            }
            h3Var = (h3) objBV9;
            bfVar.Z(false);
        } else {
            bfVar.CD(852773945);
            bfVar.Z(false);
            h3Var = null;
        }
        cc1 cc1VarSB = mmVar.SB();
        p51.b2 b2Var = p51.b2.B;
        if (cc1VarSB == null) {
            if (p70.q.H(h3Var != null ? (LinkedComputerPage) h3Var.G() : null, LinkedComputerPage.LocalDevices.INSTANCE)) {
                bfVar.CD(853216780);
                f07.bs.F((p69.g) g51.r.C(bfVar, bfVar.L(mmVar), new m9(mmVar, (byte) 5)), bfVar);
                obj = (j08.g) bfVar.Q(j08.h.B);
                Object obj3 = (e09.l) g17.b.C(e09.l.class, bfVar);
                gVar = (p69.g) g51.r.C(bfVar, bfVar.N(obj3), new dq8(obj3, (byte) 14));
                jVar2 = (p69.j) g51.r.C(bfVar, bfVar.L(bVar2) | bfVar.N(jVar) | bfVar.L(mmVar) | bfVar.N(obj), new d99.d(jVar, mmVar, obj, bVar2, (byte) 6));
                if (h3Var == null) {
                    bfVar.CD(853916884);
                    if (cc1VarSB == null) {
                        h0.ct.B5(bfVar, false, false, false);
                        return;
                    } else {
                        pf.Z(cc1VarSB, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new fr(0, jVar, null, "", "c1bebb4ca5f4", 1, (byte) 15))), (p69.g) g51.r.C(bfVar, bfVar.L(jVar2) | bfVar.L(gVar), new jt(jVar2, gVar, (byte) 1)), bfVar, 0);
                        h0.ct.B5(bfVar, false, false, false);
                        return;
                    }
                }
                bfVar.CD(854094669);
                bfVar.Z(false);
                h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.N(h3Var), new dh(h3Var)));
                h14.dq.G(h3Var, null, null, false, false, 0.0f, null, null, null, null, false, new c27.b0(cc1VarSB, gVar, mmVar, obj, h3Var, jVar2, (byte) 14), bfVar, 0, 0, 2046);
                bfVar.Z(false);
            } else {
                bfVar.CD(853005453);
                h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.L(bVar), new jg(bVar, (byte) 0)));
                bfVar.Z(false);
            }
        } else {
            bfVar.CD(853216780);
            f07.bs.F((p69.g) g51.r.C(bfVar, bfVar.L(mmVar), new m9(mmVar, (byte) 5)), bfVar);
            obj = (j08.g) bfVar.Q(j08.h.B);
            Object obj4 = (e09.l) g17.b.C(e09.l.class, bfVar);
            gVar = (p69.g) g51.r.C(bfVar, bfVar.N(obj4), new dq8(obj4, (byte) 14));
            jVar2 = (p69.j) g51.r.C(bfVar, bfVar.L(bVar2) | bfVar.N(jVar) | bfVar.L(mmVar) | bfVar.N(obj), new d99.d(jVar, mmVar, obj, bVar2, (byte) 6));
            if (h3Var == null) {
                bfVar.CD(853916884);
                if (cc1VarSB == null) {
                    h0.ct.B5(bfVar, false, false, false);
                    return;
                } else {
                    pf.Z(cc1VarSB, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new fr(0, jVar, null, "", "c1bebb4ca5f4", 1, (byte) 15))), (p69.g) g51.r.C(bfVar, bfVar.L(jVar2) | bfVar.L(gVar), new jt(jVar2, gVar, (byte) 1)), bfVar, 0);
                    h0.ct.B5(bfVar, false, false, false);
                    return;
                }
            }
            bfVar.CD(854094669);
            bfVar.Z(false);
            h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.N(h3Var), new dh(h3Var)));
            h14.dq.G(h3Var, null, null, false, false, 0.0f, null, null, null, null, false, new c27.b0(cc1VarSB, gVar, mmVar, obj, h3Var, jVar2, (byte) 14), bfVar, 0, 0, 2046);
            bfVar.Z(false);
        }
        bfVar.Z(false);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    public static final void F(ChatScreenModalBottomSheetDestination.ReplyFeedback replyFeedback, mm mmVar, l08.j jVar, h9.bf bfVar) {
        boolean z;
        boolean z8 = false;
        if (d74.bm.CG(mmVar, (g07.b) g17.b.C(g07.b.class, bfVar), (g67.h) g17.b.C(g67.h.class, bfVar))) {
            bfVar.CD(906290738);
            z8 = nh.BZ(mmVar, replyFeedback.B, bfVar, 0) != null;
            bfVar.Z(false);
        } else {
            bfVar.CD(-1969756957);
            bfVar.Z(false);
        }
        if (z8) {
            z = mmVar.R7() ? false : true;
        }
        h9.j.L(bfVar, Boolean.valueOf(z), (p69.j) g51.r.C(bfVar, bfVar.M(z) | bfVar.N(jVar), new dj(z, jVar)));
        if (z) {
            bfVar.CD(906296818);
            String str = replyFeedback.B;
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            d74.bm.B2((e80.d) l01.b.Q(p70.b8.B(e80.d.class), l01.b.L(p70.b8.B(e80.d.class)), null, (p69.g) g51.r.C(bfVar, bfVar.L(mmVar) | bfVar.L(str) | bfVar.N(b2Var), new e80.g(mmVar, str, b2Var, (byte) 0)), bfVar, 4), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new dk(0, jVar, null, "", "c1bebb4ca5f4", 1))), bfVar, 0);
        } else {
            bfVar.CD(-1969453431);
        }
        bfVar.Z(false);
    }

    public static final void G(ChatScreenModalBottomSheetDestination.Share share, l08.j jVar, h9.bf bfVar) {
        com.anthropic.claude.chat.share.d.C(share.B, share.C, (p69.b) g51.r.C(bfVar, bfVar.N(jVar), new d45.cr(jVar, (byte) 21)), null, null, null, bfVar, 0);
    }

    public static final void H(ChatScreenModalBottomSheetDestination.SshHelplines sshHelplines, mm mmVar, l08.j jVar, boolean z, h9.bf bfVar) {
        e82.b9 b9VarC4;
        c89.b bVar = sshHelplines.C;
        String str = sshHelplines.B;
        String str2 = sshHelplines.D;
        if (mmVar.X4()) {
            bfVar.CD(-2125074088);
            b9VarC4 = d73.l.C4(bfVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1452757186);
            bfVar.Z(false);
            b9VarC4 = null;
        }
        d74.x.Q(bVar, str, (p69.b) g51.r.C(bfVar, bfVar.N(jVar), new d45.cr(jVar, (byte) 23)), b9VarC4, str2, z ? gz.CF : gz.CG, false, null, bfVar, 0, 192);
    }
}
