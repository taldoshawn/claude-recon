package com.anthropic.claude.chat.approval;

import d08.c9;
import d37.b5;
import d72.bb;
import d72.rt;
import d98.bf4;
import d98.cj1;
import d99.b9;
import d99.bc_;
import d99.bd;
import e4.q;
import f88.gq;
import f88.hn;
import g51.d;
import h0.ct;
import h14.b4;
import h14.dq;
import h14.g1;
import h14.gz;
import h14.h3;
import h14.h9;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cf;
import h9.l;
import h9.m;
import i36.bj;
import java.util.Iterator;
import java.util.List;
import k09.p1;
import k09.p4;
import k33.t;
import k67.fq;
import l08.j;
import m4.cm;
import m4.dt;
import o6.r;
import org.chromium.net.R;
import p51.b2;
import p69.g;
import p70.b8;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final float B = q.R(g1.H, r.CF);

    public static final void B(hn hnVar, p69.b bVar, p69.b bVar2, p69.b bVar3, gz gzVar, m mVar, int i) {
        Object next;
        Object next2;
        bf bfVar = (bf) mVar;
        bfVar.CG(-2080320103);
        int iGF = d.GF(bfVar, bVar3, i, d.GB(bfVar, bVar2, i, d.G7(bfVar, bVar, i, d.F(bfVar, hnVar, i, i))));
        if ((i & 24576) == 0) {
            iGF |= bfVar.J(gzVar.ordinal()) ? 16384 : 8192;
        }
        if (d.J8(bfVar, iGF)) {
            ScheduleTaskSheetPage.Dismissed dismissed = ScheduleTaskSheetPage.Dismissed.INSTANCE;
            p69.b bVar4 = (p69.b) g51.r.C(bfVar, false, new cj1((byte) 18));
            int i24 = ((iGF >> 9) & 112) | 12585990;
            String strL = l01.b.L(b8.B(ScheduleTaskSheetPage.class));
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (objBV == bsVar) {
                objBV = d99.b8.CF;
                bfVar.CQ(objBV);
            }
            g gVar = (g) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = b9.CF;
                bfVar.CQ(objBV2);
            }
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new bf4(dismissed, (byte) 2);
                bfVar.CQ(objBV3);
            }
            j jVarBK = k28.b.BK(strL, true, null, null, dismissed, (p69.b) objBV3, bfVar);
            bfVar.CD(-1749346488);
            bj.F(jVarBK, null, bfVar, 8, 2);
            bfVar.Z(false);
            b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV4 = bfVar.BV();
            if (zN || objBV4 == bsVar) {
                objBV4 = new bc_(b4VarBM, jVarBK, dismissed, (byte) 0);
                bfVar.CQ(objBV4);
            }
            p69.b bVar5 = (p69.b) objBV4;
            bfVar.CD(-437761250);
            g04.b.H(jVarBK, strL, bVar5, bfVar, 8);
            bfVar.Z(false);
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = ct.M(0, bfVar);
            }
            cf cfVar = (cf) objBV5;
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = h9.j.BH(null);
                bfVar.CQ(objBV6);
            }
            c6 c6Var = (c6) objBV6;
            boolean zL = bfVar.L(bVar5) | bfVar.L(null);
            Object objBV7 = bfVar.BV();
            if (zL || objBV7 == bsVar) {
                objBV7 = new d37.b8(bVar5, (byte) 2);
                bfVar.CQ(objBV7);
            }
            g04.b.J(c6Var, strL, jVarBK, cfVar, h9.CK, null, gzVar, gVar, false, bVar4, null, b4VarBM, (p69.b) objBV7, new bd(bVar5, bVar3, (byte) 0), bfVar, ((i24 << 15) & 3670016) | 805334534, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV8 = bfVar.BV();
            if (zL2 || objBV8 == bsVar) {
                objBV8 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar5);
                bfVar.CQ(objBV8);
            }
            h3 h3Var = (h3) objBV8;
            h9.j.L(bfVar, b2.B, (p69.j) g51.r.C(bfVar, bfVar.N(h3Var), new b(h3Var)));
            String strB3 = k21.cf.B3(hnVar.F.getText());
            if (!t.K(strB3)) {
                strB3 = null;
            }
            if (strB3 == null) {
                strB3 = b5.Q(bfVar, -2027772815, R.string._0_resource_name_obfuscated_res_0x7f1407c1, bfVar, false);
            } else {
                bfVar.CD(-2027774954);
                bfVar.Z(false);
            }
            bfVar.C8(-2027766952, hnVar.C);
            boolean zC5 = fq.C5(false, bfVar, 1);
            bfVar.Z(false);
            boolean zL3 = bfVar.L(hnVar.P);
            Object objBV9 = bfVar.BV();
            if (zL3 || objBV9 == bsVar) {
                objBV9 = rt.C2(hnVar);
                bfVar.CQ(objBV9);
            }
            List list = (List) objBV9;
            dt dtVar = (dt) bfVar.Q(cm.X);
            Iterator it = hnVar.H.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (!p70.q.H(((gq) next).B, new p1(c9.CF)));
            gq gqVar = (gq) next;
            String str = gqVar != null ? gqVar.D : null;
            Iterator it2 = hnVar.H.iterator();
            do {
                next2 = null;
                if (!it2.hasNext()) {
                    break;
                } else {
                    next2 = it2.next();
                }
            } while (!(((gq) next2).B instanceof p4));
            gq gqVar2 = (gq) next2;
            dq.G(h3Var, null, null, false, false, 0.0f, null, null, null, null, false, new bb(hnVar, strB3, dtVar, bVar, bVar2, str, gqVar2 != null ? gqVar2.D : null, zC5, list), bfVar, 0, 0, 2046);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d48.d((byte) 21, i, hnVar, bVar3, gzVar, bVar, bVar2);
        }
    }
}
