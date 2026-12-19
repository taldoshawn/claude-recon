package com.anthropic.claude.conversation.bardhub.sends;

import androidx.health.platform.client.proto.j;
import c22.cc;
import c61.b20;
import c61.b68;
import c61.bc_;
import c61.bn0;
import c61.br;
import c61.bt;
import c61.bw8;
import c61.bx6;
import c61.c54;
import c61.c67;
import c61.c68;
import c61.c70;
import c61.c78;
import c61.c98;
import c61.cc0;
import c61.ch6;
import c61.cj0;
import c61.cl9;
import c61.cn2;
import c61.cw6;
import c61.d08;
import c61.d18;
import c61.d46;
import c61.dc8;
import c61.dg0;
import c61.dh;
import c61.dp0;
import c61.dr8;
import c61.ds2;
import c61.dt0;
import c61.dt2;
import c61.dt4;
import c61.dw6;
import c61.f19;
import c61.f20;
import c61.f30;
import c61.f64;
import c61.g1;
import c61.g9;
import c61.h;
import c61.kq;
import c61.kw;
import c61.ln;
import c61.mj;
import c61.sq;
import c61.t8;
import c61.wg;
import c72.c2;
import c84.bn;
import c84.d0;
import c84.g8;
import c91.bz;
import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import com.anthropic.claude.api.result.ChangeDroppedAtSignInException;
import com.anthropic.claude.bardhub.BardError;
import com.anthropic.claude.conversation.bardhub.AskEnded;
import com.anthropic.claude.conversation.bardhub.HubConversationStatusException;
import com.anthropic.claude.conversation.bardhub.HubMutationRejectedException;
import com.anthropic.claude.conversation.bardhub.RefusedForThisAttempt;
import com.anthropic.claude.conversation.bardhub.SendGivenUpBehindAnotherSend;
import com.anthropic.claude.conversation.bardhub.SendGivenUpWithoutSignIn;
import com.anthropic.claude.conversation.bardhub.SendWithdrawnOnDevice;
import com.anthropic.claude.core.telemetry.SilentException;
import d27.c;
import d27.d;
import d54.ss;
import d87.b4;
import d87.bm;
import d87.m;
import d87.p;
import d87.q;
import d87.s;
import d87.z;
import d98.b12;
import d98.fq;
import e77.bh;
import f04.ds;
import f04.f2;
import f04.fx;
import f07.bs;
import f07.bv;
import f44.mp;
import f60.d4;
import f60.d6;
import f60.d8;
import f60.d9;
import f60.db;
import f60.dc;
import f60.dd;
import f60.df;
import f60.dg;
import f60.dk;
import f60.dl;
import f60.dq;
import f60.fb;
import f60.g5;
import f60.gc;
import f60.gd;
import f60.gq;
import f60.gz;
import f60.h6;
import f60.h9;
import f60.hb;
import f60.hc;
import f60.hf;
import f60.hz;
import f60.j0;
import f60.j1;
import f60.jl;
import f60.jn;
import f60.jq;
import f60.jr;
import f62.c6;
import f62.cb;
import f62.ck;
import f62.cl;
import f62.cp;
import f62.dm;
import f62.f8;
import f62.f9;
import f62.fw;
import f62.g4;
import f62.gf;
import f62.gg;
import f62.gv;
import f62.h3;
import f62.hk;
import f62.hl;
import f62.j7;
import f62.j8;
import f62.j9;
import f62.jc;
import f62.jd;
import f62.jm;
import f62.k0;
import f62.k6;
import f62.kg;
import f62.kh;
import f62.n;
import f70.b5;
import f70.bd;
import f70.v;
import f70.x;
import f77.g;
import f78.bj;
import f88.cq;
import f88.ct;
import f88.cv;
import f88.cw;
import f88.dw;
import f88.dx;
import f88.dz;
import f88.f1;
import f88.jb;
import f88.jt;
import f88.k3;
import f88.k7;
import f88.kn;
import f88.kp;
import f88.kr;
import f88.kt;
import f88.kv;
import f88.kx;
import f88.l2;
import f88.l3;
import f88.l4;
import f88.l5;
import f88.l6;
import f88.lp;
import f88.lt;
import f88.lv;
import f88.lw;
import f88.lx;
import f88.lz;
import f88.m0;
import f88.m3;
import f88.pl;
import f88.tp;
import g04.b8;
import g04.bf;
import g59.b2;
import h9.cg;
import h9.cj;
import i02.fm;
import j4.b1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import k32.d5;
import k32.dt;
import k32.fc;
import k32.ff;
import k32.fh;
import o80.k;
import p52.b0;
import p52.b3;
import p52.b7;
import p52.b9;
import p52.bb;
import p52.bk;
import p52.bl;
import p52.t;
import p6.f;
import p78.r;
import p83.l;
import q14.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final Set B = t.D9(new s[]{s.JX, s.CK, s.CL});

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static final void B(dm dmVar, bf bfVar, long j, Throwable th, d dVar) {
        boolean z;
        boolean z8;
        q qVarG;
        d87.t tVarQ = dmVar.L2.Q(j);
        m mVarN = null;
        if (tVarQ != null && (qVarG = tVarQ.G()) != null) {
            mVarN = qVarG.N();
        }
        if (tVarQ != null) {
            z = tVarQ.B1();
        }
        if (z) {
            z8 = f.BW(dmVar, bfVar, tVarQ);
        }
        CM(dmVar, bfVar, dmVar.L2.B(j, th));
        com.anthropic.claude.api.errors.b bVarB = null;
        if (dVar instanceof c) {
            w wVar = v.B;
            bVarB = v.B(th);
        }
        dg dgVar = new dg(dVar, bVarB);
        if (!z8 && mVarN != null) {
            f.V(dmVar, bfVar, j, mVarN, dgVar);
        }
        if (z && tVarQ.M() == s.JZ) {
            f.M(dmVar, bfVar, j, dgVar);
        }
        if (z && tVarQ.M() == s.K5) {
            f.V(dmVar, bfVar, j, null, dgVar);
        }
        if (z) {
            switch (tVarQ.M().ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case j.MAX_FIELD_NUMBER /* 17 */:
                case j.AVG_FIELD_NUMBER /* 18 */:
                case j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                    break;
                case 13:
                case 14:
                case j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                case j.MIN_FIELD_NUMBER /* 16 */:
                default:
                    f.V(dmVar, bfVar, j, null, dgVar);
                    break;
            }
        }
    }

    public static final boolean B0(dm dmVar, jc jcVar, Throwable th) {
        com.anthropic.claude.api.errors.b bVarB;
        if (!gz.H(dmVar.CF.C) || !dmVar.DN(jcVar)) {
            return false;
        }
        w wVar = v.B;
        return v.B4(th) && (bVarB = v.B(th)) != null && gz.G(bVarB);
    }

    public static final boolean B1(dm dmVar, jc jcVar, long j) {
        Object obj;
        d87.t tVarQ;
        p83.j jVarC9 = jcVar.B.C9();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : jVarC9) {
            if (obj2 instanceof kv) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
            kv kvVar = (kv) obj;
            Long l = kvVar.G;
            if (l != null && l.longValue() == j && kvVar.K) {
                break;
            }
        }
        kv kvVar2 = (kv) obj;
        if (kvVar2 == null) {
            return false;
        }
        kw kwVar = jcVar.FL().G;
        boolean z = false;
        if ((kwVar != null ? f70.j.C(kwVar) : null) == null ? !((tVarQ = dmVar.L2.Q(j)) == null || !tVarQ.K()) : !(!kvVar2.C && !kvVar2.H && !dmVar.NK)) {
            z = true;
        }
        if (z) {
            dmVar.M2.add(Long.valueOf(j));
        }
        return z;
    }

    public static final void B2(dm dmVar, bf bfVar, long j, Throwable th, boolean z, d dVar, d4 d4Var) {
        if (!z) {
            B(dmVar, bfVar, j, th, dVar);
        }
        C4(dmVar, j);
        if (d4Var != null) {
            BB(dmVar, bfVar, d4Var, null);
        }
    }

    public static final void B3(dm dmVar, bf bfVar, long j) {
        d87.t tVarQ = dmVar.L2.Q(j);
        if (tVarQ == null || !tVarQ.B1()) {
            return;
        }
        B(dmVar, bfVar, j, new AskEnded(), null);
        C4(dmVar, j);
    }

    public static final void B4(dm dmVar, bf bfVar, long j, z zVar) {
        F1(dmVar, bfVar, j);
        dmVar.L2.V(j, zVar);
        C4(dmVar, j);
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01df  */
    /* JADX WARN: Code duplicated, block: B:97:0x0218  */
    public static d87.t B5(dm dmVar, bf bfVar, ch6 ch6Var, Long l, Boolean bool, boolean z, boolean z8, boolean z10, long j, boolean z11, int i) {
        d87.t tVar;
        br brVar;
        d87.t tVar2;
        d87.t tVarB1;
        cc0 cc0VarD;
        d87.t tVarQ;
        s sVarDQ = s.KG;
        Boolean bool2 = Boolean.TRUE;
        if ((i & 4) != 0 && (sVarDQ = DQ(ch6Var)) == null) {
            p99.d.Q("PerformActionRequest case not handled by the pending mutations");
            return null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            bool = null;
        }
        if ((i & 32) != 0) {
            bool2 = null;
        }
        if ((i & 64) != 0) {
            z = false;
        }
        if ((i & 128) != 0) {
            z8 = false;
        }
        if ((i & 256) != 0) {
            z10 = false;
        }
        if ((i & 512) != 0) {
            j = ((Number) dmVar.K1.invoke()).longValue();
        }
        if ((i & 1024) != 0) {
            z11 = true;
        }
        cj cjVar = dmVar.L3;
        b4 b4Var = dmVar.L2;
        d46 d46Var = ch6Var.CL;
        bfVar.B();
        if (((Boolean) cjVar.getValue()).booleanValue() && !b4Var.H()) {
            cjVar.setValue(Boolean.FALSE);
            dmVar.F9("hub mutation session rotated: the account signed in again", new b2[0]);
            byte[] bArrB = g73.c.B(26);
            StringBuilder sb = new StringBuilder(34);
            sb.append("mutsess_");
            for (byte b : bArrB) {
                sb.append("0123456789abcdefghjkmnpqrstvwxyz".charAt(b & 31));
            }
            String string = sb.toString();
            b4Var.B.setValue(string);
            b4Var.C.add(string);
            b4Var.D.clear();
        }
        if (l != null) {
            long jLongValue = l.longValue();
            cg cgVar = b4Var.F;
            b1 b1Var = b4Var.M;
            b1 b1Var2 = b4Var.H;
            Long l52 = l;
            Object obj = b1Var2.get(l52);
            if (obj == null) {
                p99.d.L(fq.K(jLongValue, "no mutation v", " to send again"));
                return null;
            }
            d87.t tVar3 = (d87.t) obj;
            if (tVar3.R() != null || b1Var.containsKey(l52)) {
                p99.d.L(fq.K(jLongValue, "v", " was already sent again"));
                return null;
            }
            b4Var.F.P(cgVar.N() + 1);
            tVar = new d87.t(cgVar.N(), b4Var.L(), tVar3.M(), false, tVar3.F(), q.B(tVar3.G(), null, null, null, false, null, null, null, false, null, false, 2046), l, 130436);
            b1Var2.put(Long.valueOf(tVar.W()), tVar);
            b1Var.put(l52, Long.valueOf(tVar.W()));
            b4Var.B0(tVar.W());
        } else {
            cg cgVar2 = b4Var.F;
            cgVar2.P(cgVar2.N() + 1);
            tVar = new d87.t(cgVar2.N(), b4Var.L(), sVarDQ, bool != null ? bool.booleanValue() : sVarDQ.CG, bool2 != null ? bool2.booleanValue() : sVarDQ.CH, new q(j, 2031), null, 130948);
            b4Var.H.put(Long.valueOf(tVar.W()), tVar);
        }
        dh dhVar = ch6Var.KH;
        if (dhVar == null || (cc0VarD = dhVar.D()) == null ? !((ch6Var.KB != null || ch6Var.KD != null || ((brVar = ch6Var.KC) != null && brVar.M() == null && brVar.L() == null)) && dmVar.MJ == null) : !((tVarQ = b4Var.Q(cc0VarD.F())) != null && tVarQ.K())) {
            tVar2 = f08.b.BQ(ch6Var) ? tVar : null;
        }
        if (tVar2 != null && (tVarB1 = b4Var.B1(tVar2.W())) != null) {
            tVar = tVarB1;
        }
        g gVar = dmVar.CJ.M;
        b4Var.getClass();
        gVar.B(b4.R(tVar).D());
        if (dmVar.KT) {
            if (f69.b.C().contains(sVarDQ)) {
                bfVar.B();
                f69.b.M((jc) bfVar.C);
            } else if ((d46Var != null ? d46Var.X() : null) != null) {
                bfVar.B();
                f69.b.M((jc) bfVar.C);
            }
        }
        h hVarG = G(dmVar, b4.R(tVar), d46Var, z);
        if (d46Var != null) {
            g1 g1VarM = hVarG.M();
            hVarG = h.L(hVarG, null, g1VarM != null ? Z(dmVar, g1VarM) : null, null, null, false, null, null, 67108799);
        }
        if (z8 && dmVar.DD()) {
            g1 g1VarM2 = hVarG.M();
            hVarG = h.L(hVarG, null, g1VarM2 != null ? g1.L(g1VarM2, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, null, -33554433, -1, -1, 2097151) : null, null, null, false, null, null, 67108799);
        }
        bfVar.D(new f8(ch6.L(ch6Var, h.L(hVarG, null, null, null, null, z10, null, null, 65011711), null, null, null, null, null, null, -2, 134217727)));
        if (tVar.L()) {
            bfVar.D(new gf(kg.CH, 5000L, tVar.W()));
        }
        d08 d08Var = ch6Var.CN;
        if (d08Var != null) {
            b4Var.B2(tVar.W(), q.B(tVar.G(), null, new p(d08Var.F(), d08Var.D()), null, z11, null, null, null, false, null, false, 2037));
            f75.h.M(dmVar, bfVar, tVar.W(), d08Var);
        }
        return tVar;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0445  */
    /* JADX WARN: Code duplicated, block: B:258:0x058e  */
    /* JADX WARN: Code duplicated, block: B:264:0x059d  */
    /* JADX WARN: Code duplicated, block: B:298:0x0632  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:301:0x0638  */
    /* JADX WARN: Code duplicated, block: B:359:0x077b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0114  */
    /* JADX WARN: Code duplicated, block: B:90:0x0213  */
    public static final f34.g B6(dm dmVar, bf bfVar, hf hfVar, hb hbVar, boolean z) {
        boolean z8;
        boolean z10;
        boolean z11;
        String str;
        String str2;
        boolean z12;
        ln lnVarM;
        ln lnVar;
        ln lnVarM2;
        String strD;
        jl jlVarB51;
        String strC;
        Object obj;
        f1 f1VarM;
        m3 m3Var;
        boolean z13;
        boolean z14;
        g5 g5VarBD;
        f71.s sVarCM;
        ln lnVar2;
        b4 b4Var = dmVar.L2;
        jm jmVar = dmVar.KB;
        h3 h3Var = dmVar.CJ;
        n nVar = dmVar.CG;
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        bfVar.B();
        if (!jcVar.F) {
            l lVar = jcVar.C0().B;
            d87.d dVar = d87.d.CG;
            f71.s sVar = (f71.s) lVar.get(dVar);
            m mVar = sVar != null ? sVar.B : null;
            d87.h hVar = mVar instanceof d87.h ? (d87.h) mVar : null;
            boolean z15 = bd.B;
            Integer num = null;
            if (hVar != null && (lnVar2 = hVar.JX) != null) {
                num = lnVar2.JX;
            }
            if (bd.B(num) && (sVarCM = f.CM(jcVar, dVar)) != null) {
                f.B4(dmVar, bfVar, sVarCM.B, sVarCM.C, sVarCM.F, sVarCM.G, false);
            }
            f71.s sVarCM2 = f.CM(jcVar, d87.d.CJ);
            if (sVarCM2 != null) {
                f.B4(dmVar, bfVar, sVarCM2.B, sVarCM2.C, sVarCM2.F, sVarCM2.G, false);
            }
        }
        nVar.GX();
        boolean z16 = jcVar.F;
        cj cjVar = jcVar.BH;
        cj cjVar2 = jcVar.BW;
        if (z16) {
            z8 = jcVar.FL().K == null;
        }
        g04.f fVar = jcVar.B;
        if (z8 && jcVar.CX() == null) {
            gd gdVarB40 = hfVar.CG().N().B40();
            jcVar.BR.setValue(gdVarB40 != null ? new l3(gdVarB40.B38()) : l4.CH);
        }
        Boolean bool = null;
        if (dmVar.DL() && jcVar.DR() == null && (g5VarBD = fx.BD(hfVar.CG())) != null) {
            jcVar.BL.setValue(new gq(g5VarBD.D(), 0));
        }
        f77.b bVar = hfVar.CG().N().B45().isEmpty() ? null : (f77.b) ((b12) dmVar.CH.L).invoke();
        if (dmVar.DL()) {
            z10 = ((Boolean) h3Var.BG.invoke()).booleanValue();
        }
        if (!z && dmVar.DL()) {
            fVar.N.L(((Boolean) h3Var.BH.get()).booleanValue());
        }
        d46 d46VarBT = BT(dmVar, jcVar, hfVar.CG(), hbVar);
        List list = b9.CF;
        List listCZ = list;
        boolean z17 = false;
        if (z10) {
            h6 h6VarN = hfVar.CG().N();
            List listB46 = h6VarN.B46();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listB46) {
                if (obj2 instanceof bz.b) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                if (dmVar.JX.B.G(((bz.b) obj3).B())) {
                    arrayList2.add(obj3);
                }
            }
            f70.b4 b4Var2 = f70.b4.B;
            ArrayList arrayList3 = new ArrayList(b3.B5(arrayList2, 10));
            int size2 = arrayList2.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj4 = arrayList2.get(i24);
                i24++;
                bz.b bVar2 = (bz.b) obj4;
                arrayList3.add(new g9(bVar2.B(), bVar2.D(), bVar2.F().B38(), bVar2.G(), false, 6128));
            }
            List<cc> list2 = (List) dm.F5(list, "hub_view_tools_threw", "hub: HubViewTools.toolsToDeclare threw, so this send declares no view tools", new ck(dmVar, (byte) 4));
            g9 g9VarC = null;
            if (bVar != null) {
                f77.d dVar2 = f77.d.B;
                String title = bVar.getTitle();
                List listB45 = h6VarN.B45();
                if (listB45 != null && listB45.isEmpty()) {
                    z13 = false;
                    break;
                }
                Iterator it = listB45.iterator();
                do {
                    if (!it.hasNext()) {
                        z13 = false;
                        break;
                    }
                    z13 = true;
                } while (((g8) it.next()).B38() == null);
                if (bVar.B39()) {
                    z14 = jmVar != null;
                }
                g9VarC = f77.d.C(title, z13, z14, !list2.isEmpty());
            }
            ArrayList arrayListCZ = p52.b2.CZ(arrayList3, p52.v.V(g9VarC));
            ArrayList arrayList4 = new ArrayList(b3.B5(list2, 10));
            for (cc ccVar : list2) {
                String name = ccVar.getName();
                String description = ccVar.getDescription();
                String strB38 = ccVar.B38();
                String title2 = ccVar.getTitle();
                if (title2.length() <= 0) {
                    title2 = null;
                }
                arrayList4.add(new g9(name, description, strB38, title2, z17, 8176));
            }
            listCZ = p52.b2.CZ(arrayListCZ, arrayList4);
        }
        Map mapSingletonMap = null;
        d46 d46VarL = d46.L(d46VarBT, null, null, null, null, null, null, null, null, null, null, listCZ, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -32769, Integer.MAX_VALUE);
        List<g9> listN = d46VarL.N();
        int i39 = 0;
        boolean z18 = true;
        if (listN == null || !listN.isEmpty()) {
            for (g9 g9Var : listN) {
                if (!p70.q.H(g9Var.L(), "widget_context_v0")) {
                    if (jmVar != null) {
                        if (fm.B().contains(g9Var.L())) {
                            continue;
                        }
                    }
                    i39++;
                    if (i39 < 0) {
                        p52.v.B2();
                        throw null;
                    }
                }
            }
        }
        List listB47 = hfVar.CG().N().B46();
        int i100 = 0;
        if (listB47 == null || !listB47.isEmpty()) {
            Iterator it2 = listB47.iterator();
            while (it2.hasNext()) {
                if ((((bz) it2.next()) instanceof bz.b) && (i100 = i100 + 1) < 0) {
                    p52.v.B2();
                    throw null;
                }
            }
        }
        int i101 = i100 - i39;
        if (i101 > 0) {
            dmVar.F9("hub declares client tools; custom tools stay undeclared (no runner fulfils them)", new b2("declared", Integer.valueOf(i39)), new b2("undeclared", Integer.valueOf(i101)));
        }
        Long lB47 = hfVar.getIntent().B47();
        long jLongValue = lB47 != null ? lB47.longValue() : ((Number) dmVar.K1.invoke()).longValue();
        if (fx.BD(hfVar.CG()) == null || DG(jcVar)) {
            List listK = b4Var.K();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : listK) {
                d87.t tVar = (d87.t) obj5;
                if (tVar.H() == null && !tVar.Z() && tVar.G().N() != null) {
                    arrayList5.add(obj5);
                }
            }
            ArrayList arrayList6 = new ArrayList(b3.B5(arrayList5, 10));
            int size3 = arrayList5.size();
            int i102 = 0;
            while (i102 < size3) {
                Object obj6 = arrayList5.get(i102);
                i102++;
                arrayList6.add(Long.valueOf(((d87.t) obj6).G().L()));
            }
            f71.s sVar2 = (f71.s) jcVar.C0().B.get(d87.d.CG);
            jLongValue = ((Number) p52.b2.CT(p52.b2.CZ(arrayList6, t.C0(new Long[]{sVar2 != null ? Long.valueOf(sVar2.G) : null, Long.valueOf(jLongValue)})))).longValue();
        }
        g5 g5VarBD2 = fx.BD(hfVar.CG());
        if (g5VarBD2 != null && !hfVar.CG().N().B47()) {
            jcVar.BS.setValue(k26.h.R(jcVar.BR(), new fc(g5VarBD2.C())));
        }
        f71.s sVarCM3 = f.CM(jcVar, d87.d.CG);
        List list3 = null;
        if (sVarCM3 != null) {
            f.B2(jcVar);
            list3 = sVarCM3.C;
        }
        if (list3 == null) {
            list3 = list;
        }
        f1 f1VarM2 = jcVar.M();
        if (f1VarM2 == null || !f1VarM2.B) {
            z11 = d46VarL.B2();
        }
        kx kxVarB43 = hfVar.CG().N().B43();
        if (kxVarB43 != null && kxVarB43 != kx.CH) {
            jcVar.G9(kxVarB43);
        }
        boolean z19 = hfVar instanceof hc;
        hc hcVar = z19 ? (hc) hfVar : null;
        if (!(hcVar != null ? p70.q.H(hcVar.B49(), Boolean.TRUE) : false)) {
            kx kxVarDJ = jcVar.DJ();
            jcVar.G9(kxVarDJ != null ? BH(kxVarDJ) : null);
        }
        DF(dmVar, jcVar);
        kx kxVarDJ2 = jcVar.DJ();
        if (kxVarDJ2 != null) {
            kxVarB43 = kxVarDJ2;
        } else if (kxVarB43 != kx.CH || z) {
            kxVarB43 = null;
        }
        ArrayList arrayListB3 = b4Var.B3(0L, Long.MAX_VALUE);
        if (!arrayListB3.isEmpty()) {
            int size4 = arrayListB3.size();
            int i103 = 0;
            while (i103 < size4) {
                Object obj7 = arrayListB3.get(i103);
                i103++;
                if (((ln) obj7).JX != null) {
                    kxVarB43 = null;
                    break;
                }
            }
        }
        int iB7 = f52.f.B7(hfVar);
        if (iB7 == -1) {
            k.X();
            return null;
        }
        byte b = 28;
        if (iB7 != 0) {
            jr jrVarB39 = ((hc) hfVar).B51().B39();
            jq jqVar = jrVarB39 instanceof jq ? (jq) jrVarB39 : null;
            if (jqVar == null) {
                str = null;
            } else {
                if (!dmVar.LG && (z11 || (f1VarM = jcVar.M()) == null || (m3Var = f1VarM.B2) == null || !m3Var.BJ() || !((Boolean) dm.F5(Boolean.FALSE, "hub_edit_names_message_flag_threw", "hub: the edit-names-message flag read threw, so this edit names no message", new bh(dmVar, z18, b))).booleanValue())) {
                    jqVar = null;
                }
                if (jqVar == null) {
                    str = null;
                } else {
                    dx dxVarC1 = fVar.C1();
                    if (dxVarC1 == null) {
                        strC = jqVar.C();
                    } else {
                        String strC2 = jqVar.C();
                        if (strC2 != null) {
                            d5 d5Var = new d5(strC2);
                            String strD2 = jqVar.D();
                            List listC0 = t.C0(new d5[]{d5Var, strD2 != null ? new d5(strD2) : null});
                            l lVar2 = dxVarC1.B;
                            ArrayList arrayList7 = (ArrayList) listC0;
                            int size5 = arrayList7.size();
                            int i104 = 0;
                            do {
                                obj = null;
                                if (i104 >= size5) {
                                    break;
                                }
                                obj = arrayList7.get(i104);
                                i104++;
                            } while (!fq.B4(lVar2, ((d5) obj).B));
                            d5 d5Var2 = (d5) obj;
                            String str3 = d5Var2 != null ? d5Var2.B : null;
                            if (str3 == null) {
                                d5 d5Var3 = new d5(strC2);
                                f62.g gVarS = jcVar.S();
                                if (gVarS == null || !gVarS.C()) {
                                    d5Var3 = null;
                                }
                                str3 = null;
                                if (d5Var3 != null) {
                                    str3 = d5Var3.B;
                                }
                            }
                            d5 d5Var4 = str3 != null ? new d5(str3) : null;
                            strC = d5Var4 != null ? d5Var4.B : null;
                            if (strC == null) {
                                strC = dxVarC1.C;
                            }
                        } else {
                            strC = dxVarC1.C;
                        }
                    }
                    d5 d5Var5 = strC != null ? new d5(strC) : null;
                    if (d5Var5 != null) {
                        str = d5Var5.B;
                    } else {
                        str = null;
                    }
                }
            }
        } else {
            dx dxVarC2 = fVar.C1();
            if (dxVarC2 != null) {
                str = dxVarC2.C;
            } else {
                str = null;
            }
        }
        boolean zBooleanValue = ((Boolean) h3Var.B9.invoke()).booleanValue();
        hc hcVar2 = z19 ? (hc) hfVar : null;
        jr jrVarB310 = (hcVar2 == null || (jlVarB51 = hcVar2.B51()) == null) ? null : jlVarB51.B39();
        jq jqVar2 = jrVarB310 instanceof jq ? (jq) jrVarB310 : null;
        String str4 = null;
        if (jqVar2 != null && (strD = jqVar2.D()) != null) {
            d5 d5Var6 = new d5(strD);
            String str5 = d5Var6.B;
            if (!((Boolean) jcVar.CM.getValue()).booleanValue() || !f81.b9.BM(jcVar.BL(), str5) || hbVar.equals(h9.CH)) {
                d5Var6 = null;
            }
            if (d5Var6 != null) {
                str4 = d5Var6.B;
            }
        }
        if (str4 != null) {
            d5 d5Var7 = new d5(str4);
            f1 f1Var = jcVar.FL().K;
            if (f1Var == null) {
                d5Var7 = null;
            } else if (!((Boolean) dm.F5(Boolean.FALSE, "hub_edit_names_message_flag_threw", "hub: the edit-names-message flag read threw, so this edit names no message", new bh(dmVar, f1Var.B2.BJ(), b))).booleanValue()) {
                d5Var7 = null;
            }
            if (d5Var7 != null) {
                str2 = d5Var7.B;
            } else {
                str2 = null;
            }
        } else {
            str2 = null;
        }
        d46 d46VarL2 = b5.L(hfVar, d46VarL, zBooleanValue, str2);
        int i105 = 62;
        if (kxVarB43 != null) {
            f30 f30VarZ = d46VarL2.Z();
            Integer num2 = null;
            if (f30VarZ != null && (lnVarM2 = f30VarZ.M()) != null) {
                num2 = lnVarM2.JX;
            }
            if (num2 == null) {
                cj0 cj0VarD = bd.D(kxVarB43);
                f30 f30VarZ2 = d46VarL2.Z();
                d46VarL2 = d46.L(d46VarL2, null, null, null, null, null, new f30(q33.k.Q(f30VarZ2 != null ? f30VarZ2.M() : null, new ln(null, null, null, Integer.valueOf(cj0VarD.CF), null, null, null, 33553919)), bool, i105), null, null, null, null, null, null, null, null, null, null, cj0VarD, null, null, null, null, null, null, null, null, null, null, null, null, null, -129, 2147483639);
            }
        }
        j7 j7VarDQ = nVar.DQ();
        if (j7VarDQ != null) {
            if (!((Boolean) j7VarDQ.C().invoke(new ch6((h) null, d46VarL2, (ds2) null, (d08) null, (c78) null, (cw6) null, (f30) null, (dw6) null, (dt0) null, (f64) null, (dg0) null, (bx6) null, (b20) null, (t8) null, (wg) null, (bc_) null, (bt) null, (br) null, (c54) null, (dr8) null, (dc8) null, (dh) null, (c70) null, (sq) null, (mj) null, -3, 134217727))).booleanValue()) {
                j7VarDQ = null;
            }
            if (j7VarDQ != null) {
                hc hcVar3 = z19 ? (hc) hfVar : null;
                List listB40 = hcVar3 != null ? hcVar3.B40() : null;
                if (listB40 != null) {
                    list = listB40;
                }
                d46VarL2 = f66.f.G(d46VarL2, list, j7VarDQ.B());
            }
        }
        if (str == null) {
            str = null;
        }
        d46 d46VarL3 = d46.L(d46VarL2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, -1, 2080374783);
        jn jnVarCG = hfVar.CG();
        f71.s sVar3 = (f71.s) jcVar.C0().B.get(d87.d.CK);
        m mVar2 = sVar3 != null ? sVar3.B : null;
        d87.j jVar = mVar2 instanceof d87.j ? (d87.j) mVar2 : null;
        List list4 = jVar != null ? jVar.B : null;
        if (fx.BD(jnVarCG) != null && list4 != null && !list4.isEmpty() && !dc.N(jcVar).contains(dz.KC)) {
            f30 f30VarZ3 = d46VarL3.Z();
            if (f30VarZ3 == null || (lnVar = f30VarZ3.M()) == null) {
                lnVar = new ln(null, null, null, null, null, null, null, 33554431);
            }
            d46VarL3 = d46.L(d46VarL3, null, null, null, null, null, new f30(ln.L(lnVar, null, new dp0(list4), 25165823), bool, i105), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -129, Integer.MAX_VALUE);
        }
        d46 d46VarFC = nVar.FC(d46VarL3);
        ch6 ch6Var = new ch6((h) null, d46VarFC, (ds2) null, (d08) null, (c78) null, (cw6) null, (f30) null, (dw6) null, (dt0) null, (f64) null, (dg0) null, (bx6) null, (b20) null, (t8) null, (wg) null, (bc_) null, (bt) null, (br) null, (c54) null, (dr8) null, (dc8) null, (dh) null, (c70) null, (sq) null, (mj) null, -3, 134217727);
        if (!z) {
            z12 = z11 ? false : true;
        }
        d87.t tVarB5 = B5(dmVar, bfVar, ch6Var, null, Boolean.valueOf(z12), fx.BD(hfVar.CG()) != null, false, false, jLongValue, false, 1452);
        if (bVar != null) {
            Map map = (Map) cjVar2.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap(bl.B7(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                List list5 = (List) entry.getValue();
                f77.d dVar3 = f77.d.B;
                linkedHashMap.put(key, f77.d.J(list5, false));
            }
            Long lValueOf = Long.valueOf(tVarB5.W());
            f77.d dVar4 = f77.d.B;
            Map mapBL = bk.BL(linkedHashMap, new p51.k(lValueOf, f77.d.J(hfVar.CG().N().B45(), bVar.B40())));
            Set setDZ = p52.b2.DZ(p52.b2.DJ(p52.b2.DD(mapBL.keySet(), p55.f.CF), 32));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : mapBL.entrySet()) {
                if (setDZ.contains(Long.valueOf(((Number) entry2.getKey()).longValue()))) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            cjVar2.setValue(linkedHashMap2);
        }
        f62.jr jrVar = (f62.jr) cjVar.getValue();
        if (jrVar != null) {
            c98 c98VarV = d46VarL.V();
            if (p70.q.H(c98VarV != null ? c98VarV.L() : null, jrVar.B)) {
                cjVar.setValue(new f62.jr(jrVar.B, jrVar.C, true));
            }
        }
        f62.jq jqVar3 = (f62.jq) jcVar.BJ.getValue();
        if (jqVar3 != null && jqVar3.C == null) {
            c98 c98VarV2 = d46VarL.V();
            if (p70.q.H(c98VarV2 != null ? c98VarV2.L() : null, jqVar3.B)) {
                jcVar.G6(new f62.jq(Long.valueOf(tVarB5.W()), jqVar3.B));
            }
        }
        f.P(jcVar, tVarB5.W(), list3);
        long jW = tVarB5.W();
        q qVarG = tVarB5.G();
        f30 f30VarZ4 = d46VarL.Z();
        d87.h hVar2 = null;
        if (f30VarZ4 != null && (lnVarM = f30VarZ4.M()) != null) {
            hVar2 = new d87.h(lnVarM, false);
        }
        bn bnVarB39 = hfVar.CG().N().B39();
        if (bnVarB39 != null) {
            mapSingletonMap = Collections.singletonMap("Anthropic-Client-Content-Width", String.valueOf(bnVarB39.B));
            mapSingletonMap.getClass();
        }
        if (mapSingletonMap == null) {
            mapSingletonMap = bb.CF;
        }
        fb fbVarB41 = hfVar.CG().N().B41();
        cl9 cl9Var = fbVarB41 != null ? new cl9(fbVarB41.B38(), fbVarB41.B39()) : null;
        String strT = d46VarFC.T();
        if (strT.length() <= 0) {
            strT = null;
        }
        if (tVarB5.M() != s.CK) {
            d46VarFC = null;
        }
        b4Var.B2(jW, q.B(qVarG, hVar2, null, null, false, mapSingletonMap, cl9Var, strT, false, d46VarFC, fx.BD(hfVar.CG()) != null, 286));
        return new f34.g(tVarB5, 0);
    }

    public static final boolean B7(dm dmVar, jc jcVar, kw kwVar, String str, String str2) {
        f1 f1VarM = jcVar.M();
        if (f1VarM == null) {
            return false;
        }
        m3 m3Var = f1VarM.B2;
        return ((!m3Var.BJ() && m3Var.Z() == null && m3Var.BB() == null) || kwVar.CM != kq.CN || C9(dmVar, DH(kwVar), str, str2)) ? false : true;
    }

    public static final boolean B8(jc jcVar, kt ktVar) {
        if (ktVar.CF != null) {
            return false;
        }
        kw kwVar = jcVar.FL().G;
        String str = null;
        if (kwVar != null) {
            if (kwVar.CM != kq.CN) {
                kwVar = null;
            }
            if (kwVar != null) {
                str = kwVar.KP;
            }
        }
        return p70.q.H(str, ktVar.CG.B);
    }

    public static final int B9(dm dmVar, bf bfVar, Exception exc, Long l, p69.g gVar) {
        bfVar.B();
        p83.j jVarC9 = ((jc) bfVar.C).B.C9();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarC9) {
            if (obj instanceof kt) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        int i24 = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            kt ktVar = (kt) obj2;
            k3 k3Var = ktVar.CF;
            if (k3Var != null) {
                String str = k3Var.B;
                Long l52 = ktVar.CK;
                if (l52 != null) {
                    long jLongValue = l52.longValue();
                    if (l == null || jLongValue > l.longValue()) {
                        if (ktVar.KB.isOpen() && ((Boolean) gVar.invoke(ktVar)).booleanValue() && !DB(dmVar, ktVar) && CX(dmVar, str) == null) {
                            d87.t tVarQ = dmVar.L2.Q(jLongValue);
                            if (tVarQ != null) {
                                f.BW(dmVar, bfVar, tVarQ);
                            }
                            B4(dmVar, bfVar, jLongValue, new d87.v(exc));
                            BB(dmVar, bfVar, F(exc, str, D7(dmVar, jLongValue, exc), false, 8), ktVar.CG.B);
                            i24++;
                        }
                    }
                }
            }
        }
        return i24;
    }

    public static final void BB(dm dmVar, bf bfVar, d8 d8Var, String str) {
        bfVar.B();
        db dbVar = bfVar.C;
        g04.h hVar = (g04.h) dbVar;
        f89.p.BV(hVar, new c6(dmVar, (byte) 13));
        bfVar.B();
        bfVar.B();
        bv.B0(hVar, d8Var, bfVar.F, str);
        bfVar.B();
        dq dqVarF = gz.F(dbVar, d8Var);
        if (dqVarF != null) {
            bfVar.D(new f62.dq(dqVarF));
        }
    }

    public static final d27.b BC(n nVar, Throwable th) {
        w wVar = v.B;
        String strN0 = nVar.N0(f2.D3(v.BR(th)));
        Integer num = null;
        if (strN0 == null) {
            return null;
        }
        return new d27.b(0, new ClaudeApiError$OtherApiError("model_pick_failed", strN0, num, null, strN0, null, "user_facing", null, null, null, null, 8104), (p80.j) null, 12);
    }

    public static final c BD(Throwable th) {
        Object next;
        Iterator it = R(th).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!(((Throwable) next) instanceof IOException));
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            th = th2;
        }
        return new c(th);
    }

    public static final boolean BF(dd ddVar) {
        return D6(ddVar) || ddVar == dd.CL;
    }

    public static final long BG(dm dmVar) {
        d87.b bVar = dmVar.MP;
        Long l = bVar.G;
        return l != null ? l.longValue() : bVar.F;
    }

    public static final kx BH(kx kxVar) {
        return kxVar == kx.CK ? kx.CG : kxVar;
    }

    public static final void BJ(dm dmVar, bf bfVar, long j, Throwable th) {
    }

    public static final void BK(dm dmVar, bf bfVar, long j, Throwable th) {
        w wVar = v.B;
        if (v.B(th) != null) {
            th = null;
        }
        int iB9 = B9(dmVar, bfVar, new SendGivenUpBehindAnotherSend(th), Long.valueOf(j), new x((byte) 25));
        if (iB9 > 0) {
            dmVar.F9("hub sends given up behind a send the queue gave up on", new b2("sends", Integer.valueOf(iB9)), new b2("behind", Long.valueOf(j)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean BL(dm dmVar, bf bfVar, long j) {
        Object objPrevious;
        Long l;
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        kt ktVarD2 = D2(dmVar, jcVar, j);
        if (!p70.q.H(ktVarD2 != null ? ktVarD2.KB : null, lw.CH)) {
            return false;
        }
        p83.j jVarC9 = jcVar.B.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            f88.kw kwVar = (f88.kw) objPrevious;
            if ((kwVar instanceof kv) && ((kv) kwVar).J) {
                break;
            }
        }
        kv kvVar = !(objPrevious instanceof kv) ? null : (kv) objPrevious;
        if (kvVar == null || (l = kvVar.G) == null) {
            return false;
        }
        long jLongValue = l.longValue();
        if (jLongValue < j) {
            return false;
        }
        d87.t tVarQ = dmVar.L2.Q(jLongValue);
        if (tVarQ != null && (tVarQ.H() != null || tVarQ.K())) {
            return false;
        }
        BM(dmVar, bfVar, j, DL(dmVar, jcVar, j), true);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    public static final void BM(dm dmVar, bf bfVar, long j, IllegalStateException illegalStateException, boolean z) {
        boolean z8;
        boolean z10;
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        kt ktVarD2 = D2(dmVar, jcVar, j);
        b4 b4Var = dmVar.L2;
        if (ktVarD2 != null) {
            if (!ktVarD2.KB.XP()) {
                ktVarD2 = null;
            }
            if (ktVarD2 != null) {
                dmVar.ML.B = b4Var.F.N();
                bfVar.B();
                bj bjVarFJ = jcVar.FJ();
                if (bjVarFJ != null) {
                    z8 = bjVarFJ.B == j;
                }
                F1(dmVar, bfVar, j);
                d87.t tVarQ = b4Var.Q(j);
                if ((tVarQ != null ? tVarQ.H() : null) == null) {
                    z10 = dmVar.MD.contains(Long.valueOf(j));
                }
                B2(dmVar, bfVar, j, illegalStateException, false, null, F(illegalStateException, ktVarD2.D(), z10, false, 8));
                BK(dmVar, bfVar, j, illegalStateException);
                if (illegalStateException instanceof SendWithdrawnByStop) {
                    dmVar.F9("hub send withdrawn by the user's stop", new b2("version", Long.valueOf(j)), new b2("maybe_on_server", Boolean.valueOf(z10)), new b2("with_queued_stop", Boolean.valueOf(z)), new b2("refused_for_sign_in", Boolean.TRUE), new b2("card_was_up", Boolean.valueOf(z8)));
                    return;
                }
                b2 b2Var = new b2("version", Long.valueOf(j));
                SendGivenUpWithoutSignIn sendGivenUpWithoutSignIn = illegalStateException instanceof SendGivenUpWithoutSignIn ? (SendGivenUpWithoutSignIn) illegalStateException : null;
                dmVar.F9("hub send given up without sign-in", b2Var, new b2("by_stop", sendGivenUpWithoutSignIn != null ? Boolean.valueOf(sendGivenUpWithoutSignIn.B()) : null), new b2("maybe_on_server", Boolean.valueOf(z10)));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    public static final void BN(dm dmVar, bf bfVar, d87.t tVar, Throwable th) {
        cl clVar;
        ln lnVar;
        m mVarN = tVar.G().N();
        d87.h hVar = mVarN instanceof d87.h ? (d87.h) mVarN : null;
        Integer num = null;
        if (hVar != null && (lnVar = hVar.JX) != null) {
            num = lnVar.JX;
        }
        byte b = bd.D;
        if (num == null || num.intValue() != b) {
            return;
        }
        if (th != null) {
            w wVar = v.B;
            if (v.B(th) != null) {
                th = null;
            }
        } else {
            th = null;
        }
        bfVar.B();
        db dbVar = bfVar.C;
        p83.j jVarC9 = ((jc) dbVar).B.C9();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarC9) {
            if (obj instanceof kt) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (F0(dmVar.L2, tVar, (kt) obj2)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj3 = arrayList2.get(i24);
            i24++;
            Long l = ((kt) obj3).CK;
            if (l == null) {
                p99.d.Q("Required value was null.");
                return;
            }
            long jLongValue = l.longValue();
            if (!dmVar.MD.contains(Long.valueOf(jLongValue)) && ((clVar = dmVar.MF) == null || clVar.B39() != jLongValue)) {
                d87.t tVarQ = dmVar.L2.Q(jLongValue);
                if ((tVarQ != null ? tVarQ.H() : null) == null) {
                    arrayList3.add(obj3);
                }
            }
        }
        HashSet hashSet = new HashSet();
        int size3 = arrayList3.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj4 = arrayList3.get(i39);
            i39++;
            ss.B0(((kt) obj4).CG.B, hashSet);
        }
        int iB9 = B9(dmVar, bfVar, new SendGivenUpBehindAnotherSend(th), Long.valueOf(tVar.W()), new e52.g5(hashSet, (byte) 2));
        int size4 = arrayList2.size();
        int i100 = 0;
        while (i100 < size4) {
            Object obj5 = arrayList2.get(i100);
            i100++;
            bfVar.B();
            f89.p.CP((g04.h) dbVar, ((kt) obj5).CG.B, true);
        }
        if (iB9 > 0) {
            dmVar.F9("hub sends given up behind a pick of Plan that did not apply", new b2("sends", Integer.valueOf(iB9)), new b2("behind", Long.valueOf(tVar.W())));
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02de  */
    /* JADX WARN: Code duplicated, block: B:119:0x0300  */
    /* JADX WARN: Code duplicated, block: B:123:0x030e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0343  */
    /* JADX WARN: Code duplicated, block: B:179:0x0496  */
    /* JADX WARN: Code duplicated, block: B:180:0x0498  */
    /* JADX WARN: Code duplicated, block: B:194:0x04f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:196:0x0507  */
    /* JADX WARN: Code duplicated, block: B:197:0x0509 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x050b  */
    /* JADX WARN: Code duplicated, block: B:200:0x0512  */
    /* JADX WARN: Code duplicated, block: B:202:0x0515 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x0526  */
    /* JADX WARN: Code duplicated, block: B:207:0x052f  */
    /* JADX WARN: Code duplicated, block: B:210:0x054f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0558  */
    /* JADX WARN: Code duplicated, block: B:247:0x056e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x01cf  */
    /* JADX WARN: Instruction removed from duplicated block: B:198:0x050b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:205:0x0526, please report this as an issue */
    public static final void BP(dm dmVar, bf bfVar, Set set) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        m mVarN;
        c2 c2VarK;
        String strB5;
        String strM;
        b4 b4Var = dmVar.L2;
        j4.x xVar = b4Var.K;
        j4.x xVar2 = b4Var.K;
        i5.c cVar = j4.z.G(xVar).D;
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = cVar.listIterator(0);
        while (listIterator.hasNext()) {
            Object next = listIterator.next();
            d87.b2 b2Var = (d87.b2) next;
            if (set == null || set.contains(Long.valueOf(b2Var.B39()))) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            int i24 = i;
            if (i24 >= size) {
                return;
            }
            i = i24 + 1;
            d87.b2 b2Var2 = (d87.b2) arrayList.get(i24);
            d87.t tVarQ = b4Var.Q(b2Var2.B39());
            if (tVarQ == null) {
                p99.d.Q("a refused version has no pending mutation");
                return;
            }
            HubMutationRejectedException hubMutationRejectedException = new HubMutationRejectedException(b2Var2.B38());
            bfVar.B();
            jc jcVar = (jc) bfVar.C;
            b2 b2VarBC = g04.b.BC("kind", g04.b.B1(tVarQ.M()));
            dt2 dt2VarL = hubMutationRejectedException.B().L();
            String strC6 = f93.h.C6(dt2VarL != null ? dt2VarL.N() : null);
            dmVar.F9("hub mutation refused by the server", b2VarBC, g04.b.BC("error_type", strC6 != null ? new g59.m(strC6) : null), new b2("has_copy", Boolean.valueOf(DZ(hubMutationRejectedException) != null)));
            switch (tVarQ.M().ordinal()) {
                case 0:
                case 1:
                    bfVar.B();
                    kt ktVarDW = jcVar.B.DW();
                    if (ktVarDW != null) {
                        long jW = tVarQ.W();
                        Long l = ktVarDW.CK;
                        if (l != null) {
                            z = jW == l.longValue();
                        }
                    }
                    if (z) {
                        b8.H(jcVar);
                    }
                    kt ktVarD2 = D2(dmVar, jcVar, tVarQ.W());
                    k3 k3Var = ktVarD2 != null ? ktVarD2.CF : null;
                    if (ktVarD2 != null && k3Var != null) {
                        z8 = ktVarD2.KB.isOpen();
                    }
                    if (ktVarD2 != null) {
                        z10 = ktVarD2.KB.isOpen() ? false : true;
                    }
                    F1(dmVar, bfVar, tVarQ.W());
                    if (dmVar.MD.contains(Long.valueOf(tVarQ.W())) || b4Var.Z(tVarQ.W()) != null || (ktVarD2 != null && ktVarD2.JZ)) {
                        k0 k0VarFL = jcVar.FL();
                        if (k0VarFL.Z || k0VarFL.F == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    } else {
                        z11 = false;
                    }
                    if (ktVarD2 == null || !hubMutationRejectedException.G() || z11 || hubMutationRejectedException.D()) {
                        if (!z8 && p70.q.H(ktVarD2.KB, lv.CH) && hubMutationRejectedException.H()) {
                            bfVar.B();
                            f89.p.D0(jcVar, ktVarD2, bfVar.F);
                            c68 c68VarB3 = f76.bj.B3(dmVar, k3Var.B);
                            if (c68VarB3 != null) {
                                if (c68VarB3.BB() != c67.CJ) {
                                    c68VarB3 = null;
                                }
                                if (c68VarB3 != null) {
                                    bfVar.B();
                                    b1 b1Var = jcVar.R;
                                    String strW = c68VarB3.W();
                                    if (b1Var.get(strW) == null) {
                                        b1Var.put(strW, new kh(null, false));
                                    }
                                }
                            }
                            bs.B7(dmVar, bfVar, k3Var.B, true);
                            dmVar.F9("hub send taken back on another device: withdrawn", new b2("version", Long.valueOf(tVarQ.W())));
                        } else if (z8) {
                            BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                        } else if (!z10) {
                            if (!z) {
                                z12 = jd.G(jcVar);
                            }
                            if (ktVarD2 != null && !z12) {
                                BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                            }
                            if (ktVarD2 != null) {
                                String strF = ktVarD2.F();
                                k3 k3Var2 = ktVarD2.CG;
                                ds.D0(jcVar, p52.bs.BD(strF != null ? new d5(strF) : null, new d5(k3Var2.B)));
                                f89.p.CR(jcVar, kr.CH, k3Var2.B);
                            }
                            if (z12) {
                                K(bfVar, hubMutationRejectedException);
                            }
                        }
                        if (f.BW(dmVar, bfVar, tVarQ) && (mVarN = tVarQ.G().N()) != null) {
                            f.V(dmVar, bfVar, tVarQ.W(), mVarN, new dg(null));
                        }
                    } else {
                        bfVar.B();
                        q qVarG = tVarQ.G();
                        d46 d46VarJ = qVarG.J();
                        if (d46VarJ != null) {
                            if (!ktVarD2.KB.QZ() || DC(dmVar, jcVar, tVarQ.W())) {
                                d46VarJ = null;
                            }
                            if (d46VarJ != null && tVarQ.W() == b4Var.F.N() && jcVar.C0().B.isEmpty()) {
                                p83.j jVarC9 = jcVar.B.C9();
                                if (jVarC9 == null || !jVarC9.isEmpty()) {
                                    Iterator<E> it = jVarC9.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            f88.kw kwVar = (f88.kw) it.next();
                                            if (kwVar instanceof kt) {
                                                kt ktVar = (kt) kwVar;
                                                if (p70.q.H(ktVar.CG.B, ktVarD2.CG.B)) {
                                                    continue;
                                                } else {
                                                    m0 m0Var = ktVar.KB;
                                                    if ((m0Var instanceof lt) || m0Var.QZ()) {
                                                    }
                                                }
                                            }
                                        } else if (ktVarD2.K6 && !BQ(b4Var, ktVarD2) && j4.z.G(xVar2).D.B() <= 1) {
                                            long jW2 = B5(dmVar, bfVar, new ch6((h) null, d46VarJ, (ds2) null, (d08) null, (c78) null, (cw6) null, (f30) null, (dw6) null, (dt0) null, (f64) null, (dg0) null, (bx6) null, (b20) null, (t8) null, (wg) null, (bc_) null, (bt) null, (br) null, (c54) null, (dr8) null, (dc8) null, (dh) null, (c70) null, (sq) null, (mj) null, -3, 134217727), null, Boolean.valueOf(tVarQ.L()), qVarG.F(), false, false, 0L, false, 1964).W();
                                            b4Var.B2(jW2, q.B(qVarG, null, null, null, false, null, null, null, false, null, false, 1535));
                                            b4Var.B2(tVarQ.W(), q.B(qVarG, null, null, null, false, null, null, null, false, null, false, 1534));
                                            CN(jcVar, tVarQ.W(), jW2);
                                            dmVar.MC.put(d46VarJ.T(), new cp(jW2));
                                            jcVar.G5(null);
                                            dmVar.F9("hub send refused as retryable; sent again once", new b2("version", Long.valueOf(tVarQ.W())), new b2("as", Long.valueOf(jW2)));
                                            break;
                                        }
                                        if (!z8) {
                                            if (z8) {
                                                BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                            } else if (!z10) {
                                                if (!z) {
                                                    if (jd.G(jcVar)) {
                                                    }
                                                }
                                                if (ktVarD2 != null) {
                                                    BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                                }
                                                if (ktVarD2 != null) {
                                                    String strF2 = ktVarD2.F();
                                                    k3 k3Var3 = ktVarD2.CG;
                                                    ds.D0(jcVar, p52.bs.BD(strF2 != null ? new d5(strF2) : null, new d5(k3Var3.B)));
                                                    f89.p.CR(jcVar, kr.CH, k3Var3.B);
                                                }
                                                if (z12) {
                                                    K(bfVar, hubMutationRejectedException);
                                                }
                                            }
                                        } else if (z8) {
                                            BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                        } else if (!z10) {
                                            if (!z) {
                                                if (jd.G(jcVar)) {
                                                }
                                            }
                                            if (ktVarD2 != null) {
                                                BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                            }
                                            if (ktVarD2 != null) {
                                                String strF3 = ktVarD2.F();
                                                k3 k3Var4 = ktVarD2.CG;
                                                ds.D0(jcVar, p52.bs.BD(strF3 != null ? new d5(strF3) : null, new d5(k3Var4.B)));
                                                f89.p.CR(jcVar, kr.CH, k3Var4.B);
                                            }
                                            if (z12) {
                                                K(bfVar, hubMutationRejectedException);
                                            }
                                        }
                                        if (f.BW(dmVar, bfVar, tVarQ)) {
                                        }
                                    }
                                } else if (ktVarD2.K6) {
                                    if (!z8) {
                                        if (z8) {
                                            BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                        } else if (!z10) {
                                            if (!z) {
                                                if (jd.G(jcVar)) {
                                                }
                                            }
                                            if (ktVarD2 != null) {
                                                BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                            }
                                            if (ktVarD2 != null) {
                                                String strF4 = ktVarD2.F();
                                                k3 k3Var5 = ktVarD2.CG;
                                                ds.D0(jcVar, p52.bs.BD(strF4 != null ? new d5(strF4) : null, new d5(k3Var5.B)));
                                                f89.p.CR(jcVar, kr.CH, k3Var5.B);
                                            }
                                            if (z12) {
                                                K(bfVar, hubMutationRejectedException);
                                            }
                                        }
                                    } else if (z8) {
                                        BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                    } else if (!z10) {
                                        if (!z) {
                                            if (jd.G(jcVar)) {
                                            }
                                        }
                                        if (ktVarD2 != null) {
                                            BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                        }
                                        if (ktVarD2 != null) {
                                            String strF5 = ktVarD2.F();
                                            k3 k3Var6 = ktVarD2.CG;
                                            ds.D0(jcVar, p52.bs.BD(strF5 != null ? new d5(strF5) : null, new d5(k3Var6.B)));
                                            f89.p.CR(jcVar, kr.CH, k3Var6.B);
                                        }
                                        if (z12) {
                                            K(bfVar, hubMutationRejectedException);
                                        }
                                    }
                                    if (f.BW(dmVar, bfVar, tVarQ)) {
                                    }
                                } else {
                                    if (!z8) {
                                        if (z8) {
                                            BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                        } else if (!z10) {
                                            if (!z) {
                                                if (jd.G(jcVar)) {
                                                }
                                            }
                                            if (ktVarD2 != null) {
                                                BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                            }
                                            if (ktVarD2 != null) {
                                                String strF6 = ktVarD2.F();
                                                k3 k3Var7 = ktVarD2.CG;
                                                ds.D0(jcVar, p52.bs.BD(strF6 != null ? new d5(strF6) : null, new d5(k3Var7.B)));
                                                f89.p.CR(jcVar, kr.CH, k3Var7.B);
                                            }
                                            if (z12) {
                                                K(bfVar, hubMutationRejectedException);
                                            }
                                        }
                                    } else if (z8) {
                                        BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                    } else if (!z10) {
                                        if (!z) {
                                            if (jd.G(jcVar)) {
                                            }
                                        }
                                        if (ktVarD2 != null) {
                                            BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                        }
                                        if (ktVarD2 != null) {
                                            String strF7 = ktVarD2.F();
                                            k3 k3Var8 = ktVarD2.CG;
                                            ds.D0(jcVar, p52.bs.BD(strF7 != null ? new d5(strF7) : null, new d5(k3Var8.B)));
                                            f89.p.CR(jcVar, kr.CH, k3Var8.B);
                                        }
                                        if (z12) {
                                            K(bfVar, hubMutationRejectedException);
                                        }
                                    }
                                    if (f.BW(dmVar, bfVar, tVarQ)) {
                                    }
                                }
                            } else {
                                if (!z8) {
                                    if (z8) {
                                        BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                    } else if (!z10) {
                                        if (!z) {
                                            if (jd.G(jcVar)) {
                                            }
                                        }
                                        if (ktVarD2 != null) {
                                            BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                        }
                                        if (ktVarD2 != null) {
                                            String strF8 = ktVarD2.F();
                                            k3 k3Var9 = ktVarD2.CG;
                                            ds.D0(jcVar, p52.bs.BD(strF8 != null ? new d5(strF8) : null, new d5(k3Var9.B)));
                                            f89.p.CR(jcVar, kr.CH, k3Var9.B);
                                        }
                                        if (z12) {
                                            K(bfVar, hubMutationRejectedException);
                                        }
                                    }
                                } else if (z8) {
                                    BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                } else if (!z10) {
                                    if (!z) {
                                        if (jd.G(jcVar)) {
                                        }
                                    }
                                    if (ktVarD2 != null) {
                                        BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                    }
                                    if (ktVarD2 != null) {
                                        String strF9 = ktVarD2.F();
                                        k3 k3Var10 = ktVarD2.CG;
                                        ds.D0(jcVar, p52.bs.BD(strF9 != null ? new d5(strF9) : null, new d5(k3Var10.B)));
                                        f89.p.CR(jcVar, kr.CH, k3Var10.B);
                                    }
                                    if (z12) {
                                        K(bfVar, hubMutationRejectedException);
                                    }
                                }
                                if (f.BW(dmVar, bfVar, tVarQ)) {
                                }
                            }
                        } else {
                            if (!z8) {
                                if (z8) {
                                    BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                } else if (!z10) {
                                    if (!z) {
                                        if (jd.G(jcVar)) {
                                        }
                                    }
                                    if (ktVarD2 != null) {
                                        BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                    }
                                    if (ktVarD2 != null) {
                                        String strF10 = ktVarD2.F();
                                        k3 k3Var11 = ktVarD2.CG;
                                        ds.D0(jcVar, p52.bs.BD(strF10 != null ? new d5(strF10) : null, new d5(k3Var11.B)));
                                        f89.p.CR(jcVar, kr.CH, k3Var11.B);
                                    }
                                    if (z12) {
                                        K(bfVar, hubMutationRejectedException);
                                    }
                                }
                            } else if (z8) {
                                BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                            } else if (!z10) {
                                if (!z) {
                                    if (jd.G(jcVar)) {
                                    }
                                }
                                if (ktVarD2 != null) {
                                    BB(dmVar, bfVar, D(hubMutationRejectedException, ktVarD2.D(), z11, !z11), null);
                                }
                                if (ktVarD2 != null) {
                                    String strF11 = ktVarD2.F();
                                    k3 k3Var12 = ktVarD2.CG;
                                    ds.D0(jcVar, p52.bs.BD(strF11 != null ? new d5(strF11) : null, new d5(k3Var12.B)));
                                    f89.p.CR(jcVar, kr.CH, k3Var12.B);
                                }
                                if (z12) {
                                    K(bfVar, hubMutationRejectedException);
                                }
                            }
                            if (f.BW(dmVar, bfVar, tVarQ)) {
                            }
                        }
                    }
                    break;
                case 2:
                    if (bs.BQ(jcVar, tVarQ.W())) {
                        K(bfVar, hubMutationRejectedException);
                    } else if (dmVar.M2.contains(Long.valueOf(tVarQ.W()))) {
                        dmVar.G9(bfVar, tVarQ.W());
                    } else if (!DP(jcVar, tVarQ.W()) && !D1(jcVar, tVarQ.W())) {
                        K(bfVar, hubMutationRejectedException);
                    }
                    break;
                case 3:
                case 4:
                case 6:
                    d27.b bVarDZ = DZ(hubMutationRejectedException);
                    m mVarN2 = tVarQ.G().N();
                    if (mVarN2 != null) {
                        f.V(dmVar, bfVar, tVarQ.W(), mVarN2, new dg(bVarDZ));
                    }
                    f.M(dmVar, bfVar, tVarQ.W(), new dg(bVarDZ));
                    BN(dmVar, bfVar, tVarQ, null);
                    break;
                case 5:
                case 11:
                    m mVarN3 = tVarQ.G().N();
                    if (mVarN3 != null) {
                        long jW3 = tVarQ.W();
                        d dVarDZ = DZ(hubMutationRejectedException);
                        if (dVarDZ == null) {
                            dVarDZ = BD(hubMutationRejectedException);
                        }
                        f.V(dmVar, bfVar, jW3, mVarN3, new dg(dVarDZ));
                    }
                    break;
                case 7:
                    bfVar.B();
                    p pVarC = tVarQ.G().C();
                    if (pVarC == null) {
                        p99.d.Q("an answer's mutation names the ask it answered");
                        return;
                    }
                    String id = pVarC.getId();
                    boolean zL = L(dmVar, tVarQ.W(), id);
                    if (zL) {
                        c2VarK = f75.h.B;
                    } else {
                        f63.m mVarC = hubMutationRejectedException.C();
                        c2VarK = mVarC != null ? f75.h.K(jcVar, mVarC, id, pVarC.B02()) : new c72.bv(12, "api_error", false, "refused");
                    }
                    f75.h.D(bfVar, tVarQ.W(), c2VarK);
                    if (!zL) {
                        f63.m mVarC2 = hubMutationRejectedException.C();
                        if (mVarC2 != null && mVarC2.ordinal() == 1) {
                            jcVar.G7(jcVar.CZ().D(id, pVarC.B02(), new f88.jd(), null));
                        } else {
                            dt2 dt2VarL2 = hubMutationRejectedException.B().L();
                            if (dt2VarL2 == null || (strM = dt2VarL2.M()) == null) {
                                strB5 = null;
                            } else {
                                strB5 = k33.t.B5(strM);
                                if (p79.x.D1(strB5)) {
                                    strB5 = null;
                                }
                            }
                            f88.jc jcVar2 = new f88.jc(strB5, hubMutationRejectedException.C() == f63.m.NOT_PENDING);
                            d dVarDZ2 = DZ(hubMutationRejectedException);
                            if (dVarDZ2 == null) {
                                dVarDZ2 = BD(hubMutationRejectedException);
                                if (!jcVar.CZ().G.contains(new k32.cj(id))) {
                                    dVarDZ2 = null;
                                }
                            }
                            if (!tVarQ.G().D()) {
                                dVarDZ2 = null;
                            }
                            jcVar.G7(jcVar.CZ().D(id, pVarC.B02(), jcVar2, dVarDZ2));
                        }
                    }
                    break;
                    break;
                case 8:
                case 9:
                case j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                    break;
                case 10:
                    d dVarDZ3 = DZ(hubMutationRejectedException);
                    if (dVarDZ3 == null) {
                        dVarDZ3 = BD(hubMutationRejectedException);
                    }
                    bfVar.D(new f62.dq(new dk(dVarDZ3)));
                    J(bfVar, tVarQ);
                    break;
                case 12:
                    long jW4 = tVarQ.W();
                    d dVarDZ4 = DZ(hubMutationRejectedException);
                    if (dVarDZ4 == null) {
                        dVarDZ4 = BD(hubMutationRejectedException);
                    }
                    f.V(dmVar, bfVar, jW4, null, new dg(dVarDZ4));
                    break;
                case 13:
                case 14:
                case j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                case j.MIN_FIELD_NUMBER /* 16 */:
                case j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                default:
                    long jW5 = tVarQ.W();
                    d dVarDZ5 = DZ(hubMutationRejectedException);
                    if (dVarDZ5 == null) {
                        dVarDZ5 = BD(hubMutationRejectedException);
                    }
                    f.V(dmVar, bfVar, jW5, null, new dg(dVarDZ5));
                    break;
                case j.MAX_FIELD_NUMBER /* 17 */:
                case j.AVG_FIELD_NUMBER /* 18 */:
                    long jW6 = tVarQ.W();
                    d dVarDZ6 = DZ(hubMutationRejectedException);
                    if (dVarDZ6 == null) {
                        dVarDZ6 = BD(hubMutationRejectedException);
                    }
                    w wVar = v.B;
                    bv.X(dmVar, bfVar, jW6, new f74.f(dVarDZ6, v.BQ(hubMutationRejectedException.B())), new g59.m("refused by an error ack"));
                    break;
                case 21:
                    F1(dmVar, bfVar, tVarQ.W());
                    long jW7 = tVarQ.W();
                    w wVar2 = v.B;
                    f.V(dmVar, bfVar, jW7, null, new dg(v.BR(hubMutationRejectedException)));
                    BJ(dmVar, bfVar, tVarQ.W(), hubMutationRejectedException);
                    break;
            }
            xVar2.removeAll(p52.b2.DZ(p52.v.S(b2Var2)));
        }
    }

    public static final boolean BQ(b4 b4Var, kt ktVar) {
        ln lnVar;
        List<d87.t> listK = b4Var.K();
        if (listK.isEmpty()) {
            return false;
        }
        for (d87.t tVar : listK) {
            m mVarN = tVar.G().N();
            d87.h hVar = mVarN instanceof d87.h ? (d87.h) mVarN : null;
            Integer num = null;
            if (hVar != null && (lnVar = hVar.JX) != null) {
                num = lnVar.JX;
            }
            byte b = bd.D;
            if (num != null && num.intValue() == b && !tVar.Z() && F0(b4Var, tVar, ktVar)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean BR(dm dmVar, jc jcVar, d87.t tVar) {
        kt ktVarD2;
        if (tVar == null || (ktVarD2 = D2(dmVar, jcVar, tVar.W())) == null) {
            return false;
        }
        tp tpVar = (tp) fq.H(jcVar.B.BC(), ktVarD2.CG.B);
        return p70.q.H(tpVar != null ? Boolean.valueOf(tpVar.D()) : null, Boolean.TRUE);
    }

    public static final LinkedHashSet BS(dm dmVar, tp tpVar) {
        k7 k7VarF = tpVar.F();
        Set setBC = p52.bs.BC(k7VarF != null ? k7VarF.FJ() : null);
        ArrayList arrayList = new ArrayList();
        Iterator it = setBC.iterator();
        while (it.hasNext()) {
            c68 c68VarB3 = f76.bj.B3(dmVar, (String) it.next());
            String strW = c68VarB3 != null ? c68VarB3.W() : null;
            if (strW != null) {
                arrayList.add(strW);
            }
        }
        return p52.bs.B8(setBC, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00e6, please report this as an issue */
    public static final d46 BT(dm dmVar, jc jcVar, jn jnVar, hb hbVar) {
        h3 h3Var = dmVar.CJ;
        String strBM = jcVar.BM();
        g5 g5VarBD = fx.BD(jnVar);
        String strF = null;
        if (g5VarBD != null) {
            fc fcVarBR = jcVar.BR();
            if (jnVar.N().B47()) {
                fcVarBR = null;
            }
            fc fcVarR = k26.h.R(fcVarBR, new fc(g5VarBD.C()));
            String str = fcVarR != null ? fcVarR.B : null;
            k32.bs bsVarB = str != null ? k32.bs.B(str) : null;
            if (bsVarB != null) {
                strF = bsVarB.F();
            }
        }
        d46 d46VarM = b5.M(jnVar, hbVar, strBM, strF);
        ln lnVarH = null;
        Boolean bool = null;
        if (fx.BD(jnVar) != null) {
            String strB44 = jnVar.N().B44();
            String strNR = jnVar.N().NR();
            j1 hzVar = j0.CH;
            j1 hzVar2 = hzVar;
            if (strB44 != null) {
                hzVar2 = new hz(new fh(strB44));
            }
            if (strNR != null) {
                hzVar = new hz(new ff(strNR));
            }
            f60.k0 k0Var = new f60.k0(hzVar2, hzVar, (j1) null, (j1) null, (kx) null, (Boolean) null, (Map) null, (List) null, false, 1020);
            boolean z = bd.B;
            if (jnVar.N().B42()) {
                k0Var = f60.k0.B(k0Var, null, new hz(dt.B("advanced")), null, null, null, null, false, false, 1019);
            }
            lnVarH = bd.H(k0Var);
        }
        gd gdVarB40 = jnVar.N().B40();
        kx kxVarB38 = null;
        if (gdVarB40 != null) {
            if (!gdVarB40.HL()) {
                gdVarB40 = null;
            }
            if (gdVarB40 != null) {
                kxVarB38 = gdVarB40.B38();
            }
        }
        ln lnVarCS = f.CS(jcVar, f.CP(jcVar, dmVar.L2));
        if (lnVarH != null) {
            lnVarCS = q33.k.Q(lnVarCS, lnVarH);
        }
        if (kxVarB38 != kx.CG || lnVarCS == null) {
            boolean z8 = bd.B;
            if (bd.B(lnVarCS != null ? lnVarCS.JX : null)) {
                if (lnVarCS != null) {
                    lnVarCS = F7(lnVarCS);
                } else {
                    lnVarCS = null;
                }
            }
        } else {
            Integer num = lnVarCS.JX;
            byte b = bd.C;
            if (num == null || num.intValue() != b) {
                boolean z10 = bd.B;
                if (bd.B(lnVarCS != null ? lnVarCS.JX : null)) {
                    if (lnVarCS != null) {
                        lnVarCS = F7(lnVarCS);
                    } else {
                        lnVarCS = null;
                    }
                }
            } else if (lnVarCS != null) {
                lnVarCS = F7(lnVarCS);
            } else {
                lnVarCS = null;
            }
        }
        f30 f30Var = lnVarCS != null ? new f30(lnVarCS, bool, 62) : null;
        cj0 cj0VarD = null;
        if (jcVar.F && jcVar.FL().K == null) {
            l6 l6VarCX = jcVar.CX();
            l4 l4Var = l4.CH;
            if (l6VarCX == null) {
                gd gdVarB41 = jnVar.N().B40();
                l6VarCX = l4Var;
                if (gdVarB41 != null) {
                    l6VarCX = new l3(gdVarB41.B38());
                }
            }
            if (l6VarCX instanceof l3) {
                cj0VarD = bd.D(((l3) l6VarCX).CF);
            } else {
                if (!l6VarCX.equals(l2.CH) && !l6VarCX.equals(l4Var) && !l6VarCX.equals(l5.CH)) {
                    k.X();
                    return null;
                }
                cj0VarD = cj0.CH;
            }
        }
        d46 d46VarL = d46.L(d46VarM, null, null, null, null, null, f30Var, null, (String) h3Var.H.invoke(), bs.C0(h3Var.J.CG), null, null, null, null, null, null, null, cj0VarD, null, null, null, null, null, null, null, null, null, null, null, null, null, -6273, 2147483639);
        gq gqVarDR = jcVar.DR();
        if (gqVarDR != null) {
            if (!dmVar.DN(jcVar)) {
                gqVarDR = null;
            }
            if (gqVarDR != null) {
                String strB38 = gqVarDR.B38();
                if (strB38 == null) {
                    strB38 = null;
                }
                return d46.L(d46VarL, null, null, null, null, null, null, strB38, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -257, Integer.MAX_VALUE);
            }
        }
        return d46VarL;
    }

    public static final boolean BV(dm dmVar, long j) {
        d87.t tVarQ;
        b4 b4Var = dmVar.L2;
        return b4Var.G.N() >= j || (b4Var.N(j) && (tVarQ = b4Var.Q(j)) != null && tVarQ.Z());
    }

    public static final boolean BW(dm dmVar, jc jcVar, kt ktVar) {
        f1 f1Var;
        m3 m3Var;
        k3 k3Var;
        return ktVar.CP && (f1Var = jcVar.FL().F) != null && (m3Var = f1Var.B2) != null && m3Var.BJ() && (k3Var = ktVar.CF) != null && f76.bj.B3(dmVar, k3Var.B) == null;
    }

    public static final void BX(dm dmVar, jc jcVar, kt ktVar, long j) {
        if (p52.b2.BQ(dmVar.MD, ktVar.CK)) {
            k3 k3Var = ktVar.CF;
            jcVar.S.setValue(k3Var != null ? new j8(k3Var.B, ktVar.CG.B, j) : null);
        }
    }

    public static final s BZ(dm dmVar, ch6 ch6Var) {
        cc0 cc0VarN;
        s sVarM;
        h hVar = ch6Var.CK;
        if (hVar != null && (cc0VarN = hVar.N()) != null) {
            d87.t tVarQ = dmVar.L2.Q(cc0VarN.F());
            if (tVarQ != null && (sVarM = tVarQ.M()) != null) {
                return sVarM;
            }
        }
        s sVarDQ = DQ(ch6Var);
        if (sVarDQ != null) {
            return sVarDQ;
        }
        p99.d.Q("PerformActionRequest case not handled by the pending mutations");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:175:0x0378  */
    /* JADX WARN: Code duplicated, block: B:185:0x039a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:206:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:226:0x0443  */
    /* JADX WARN: Code duplicated, block: B:234:0x0462  */
    /* JADX WARN: Code duplicated, block: B:280:0x0508  */
    /* JADX WARN: Code duplicated, block: B:318:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:324:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:380:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:403:0x070d  */
    /* JADX WARN: Code duplicated, block: B:434:0x076b  */
    /* JADX WARN: Code duplicated, block: B:445:0x078e  */
    /* JADX WARN: Code duplicated, block: B:461:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x0122  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void C(dm dmVar, bf bfVar, ch6 ch6Var, Throwable th, boolean z) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        Long l;
        boolean z13;
        d87.t tVarQ;
        boolean z14;
        d dVarF9;
        boolean z15;
        l lVar;
        k3 k3Var;
        l lVar2;
        k3 k3Var2;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        c2 c2VarC;
        q qVarG;
        boolean z21;
        boolean z22;
        String strL;
        boolean z23;
        boolean z24;
        boolean z25;
        Long lR;
        f78.g gVar = dmVar.CF;
        b4 b4Var = dmVar.L2;
        db dbVar = bfVar.C;
        h hVar = ch6Var.CK;
        cc0 cc0VarN = hVar != null ? hVar.N() : null;
        if (cc0VarN == null) {
            p99.d.Q("a request without a mutation id reached the mutation queue");
            return;
        }
        long jF = cc0VarN.F();
        s sVarBZ = BZ(dmVar, ch6Var);
        boolean z26 = sVarBZ.CJ;
        if (!z26) {
            CM(dmVar, bfVar, b4Var.F(jF));
        }
        d87.t tVarQ2 = b4Var.Q(jF);
        if (tVarQ2 != null && (lR = tVarQ2.R()) != null) {
            long jLongValue = lR.longValue();
            B(dmVar, bfVar, jF, th, null);
            BP(dmVar, bfVar, null);
            CT(dmVar, jLongValue);
        }
        if (tVarQ2 != null) {
            z8 = tVarQ2.Z();
        }
        boolean z27 = (tVarQ2 != null ? tVarQ2.H() : null) != null;
        if (!z26) {
            if ((tVarQ2 != null ? tVarQ2.P() : null) instanceof d87.x) {
                return;
            }
        }
        int iOrdinal = sVarBZ.ordinal();
        df dfVar = df.CH;
        d87.w wVar = d87.w.CH;
        mVarBX = null;
        f63.m mVarBX = null;
        switch (iOrdinal) {
            case 0:
            case 1:
                bfVar.B();
                jc jcVar = (jc) dbVar;
                kt ktVarDW = jcVar.B.DW();
                if (ktVarDW != null && (l = ktVarDW.CK) != null) {
                    z10 = jF == l.longValue();
                }
                d87.t tVarQ3 = b4Var.Q(jF);
                boolean z28 = (tVarQ3 != null ? tVarQ3.P() : null) != null;
                if (z8) {
                    if (z10) {
                        DN(bfVar);
                    }
                    B2(dmVar, bfVar, jF, th, true, null, null);
                } else if (z28 && !z10) {
                    B(dmVar, bfVar, jF, th, null);
                } else if (!DC(dmVar, jcVar, jF)) {
                    if (z10) {
                        b8.H(jcVar);
                    }
                    kt ktVarD2 = D2(dmVar, jcVar, jF);
                    if (ktVarD2 == null || !ktVarD2.JZ) {
                        z11 = dmVar.MD.contains(Long.valueOf(jF));
                    }
                    if (B0(dmVar, jcVar, th)) {
                        w wVar2 = v.B;
                        Boolean boolB5 = v.B5(th);
                        dmVar.CJ.BK.invoke(boolB5);
                        jcVar.B.N.W(boolB5, z11);
                    } else if (gz.H(gVar.C) && dmVar.DN(jcVar) && (th instanceof BardError.Retryable)) {
                        w wVar3 = v.B;
                        if (v.H(th) == i28.b.UNAVAILABLE) {
                            w wVar4 = v.B;
                            Boolean boolB6 = v.B5(th);
                            dmVar.CJ.BK.invoke(boolB6);
                            jcVar.B.N.W(boolB6, z11);
                        }
                    }
                    kt ktVarD3 = D2(dmVar, jcVar, jF);
                    d4 d4VarF = null;
                    if (ktVarD3 != null) {
                        if (!B0(dmVar, jcVar, th) && (!gVar.D || dmVar.DL() || !v.S(th))) {
                            String strD = ktVarD3.D();
                            boolean zD7 = D7(dmVar, jF, th);
                            if (D8(dmVar, jF, th)) {
                                z12 = true;
                                if (dmVar.DL() && z11) {
                                    z12 = false;
                                }
                            } else {
                                z12 = false;
                            }
                            d4VarF = D(th, strD, zD7, z12);
                        } else if (z11 || !B0(dmVar, jcVar, th)) {
                            w wVar5 = v.B;
                            d4VarF = F(new RefusedForThisAttempt(v.B(th)), ktVarD3.D(), z11, false, 8);
                        } else {
                            d4VarF = d4.B38(F(th, ktVarD3.D(), false, D8(dmVar, jF, th), 4), null, false, 255);
                        }
                    }
                    B2(dmVar, bfVar, jF, th, false, null, d4VarF);
                } else {
                    if (z10) {
                        DN(bfVar);
                    }
                    B(dmVar, bfVar, jF, th, null);
                }
                break;
            case 2:
                ds2 ds2Var = ch6Var.CM;
                if (ds2Var == null || z8 || !(th instanceof BardError.Retryable) || (tVarQ = b4Var.Q(jF)) == null || !tVarQ.B0()) {
                    ds2Var = null;
                }
                B2(dmVar, bfVar, jF, th, false, null, null);
                HashSet hashSet = dmVar.M2;
                if (ds2Var == null || !bs.CF(dmVar, bfVar, jF, ds2Var)) {
                    if (hashSet.contains(Long.valueOf(jF))) {
                        Iterator it = R(th).iterator();
                        while (it.hasNext()) {
                            if (((Throwable) it.next()) instanceof SendWithdrawnOnDevice) {
                                dmVar.G9(bfVar, jF);
                                break;
                            }
                        }
                    }
                    if (!z8) {
                        bfVar.B();
                        jc jcVar2 = (jc) dbVar;
                        if (!DP(jcVar2, jF)) {
                            bfVar.B();
                            z13 = D1(jcVar2, jF);
                        }
                    }
                    if (!z13 && !hashSet.contains(Long.valueOf(jF)) && z) {
                        bfVar.B();
                        CR((jc) dbVar, s.CM);
                    }
                    if (!z8 && hashSet.contains(Long.valueOf(jF))) {
                        dmVar.G9(bfVar, jF);
                    }
                    if (!z13) {
                        if (hashSet.contains(Long.valueOf(jF))) {
                            bfVar.B();
                            if (!bs.BQ((jc) dbVar, jF)) {
                            }
                        }
                        bfVar.D(new f62.dq(new dk(BD(th))));
                    }
                }
                break;
            case 3:
            case 4:
            case 5:
            case 11:
                bfVar.B();
                jc jcVar3 = (jc) dbVar;
                d87.t tVarQ4 = b4Var.Q(jF);
                m mVarQ = tVarQ4 != null ? tVarQ4.Q() : null;
                boolean zRemove = dmVar.M4.remove(Long.valueOf(jF));
                kw kwVar = jcVar3.FL().G;
                if (kwVar == null || jcVar3.BT().D) {
                    kwVar = null;
                }
                if (mVarQ != null && kwVar != null && !tVarQ4.G().K()) {
                    j4.t tVar = b4Var.H.CJ;
                    if (tVar.CF.isEmpty()) {
                        if (mVarQ.S1(kwVar)) {
                            f.V(dmVar, bfVar, jF, mVarQ, dfVar);
                            b4Var.V(jF, wVar);
                            B(dmVar, bfVar, jF, th, null);
                        }
                        break;
                    } else {
                        Iterator it2 = tVar.iterator();
                        while (true) {
                            if (!((j4.bb) it2).hasNext()) {
                                if (mVarQ.S1(kwVar)) {
                                    f.V(dmVar, bfVar, jF, mVarQ, dfVar);
                                    b4Var.V(jF, wVar);
                                    B(dmVar, bfVar, jF, th, null);
                                }
                                break;
                            } else {
                                d87.t tVar2 = (d87.t) ((j4.b9) it2).next();
                                if (tVar2.W() < jF && (tVar2.B1() || ((tVar2.P() instanceof d87.v) && tVar2.J()))) {
                                    m mVarN = tVar2.G().N();
                                    if (mVarN == null || !mVarN.V4(mVarQ)) {
                                    }
                                }
                            }
                        }
                    }
                }
                if (mVarQ != null && kwVar != null) {
                    z14 = mVarQ.S1(kwVar) ? false : true;
                }
                if (tVarQ4 != null && z && z14) {
                    CR(jcVar3, tVarQ4.M());
                }
                Iterator it3 = R(th).iterator();
                do {
                    if (it3.hasNext()) {
                        dVarF9 = null;
                    } else if (zRemove) {
                        dVarF9 = new c(new ChangeDroppedAtSignInException());
                    } else {
                        dVarF9 = F9(th);
                        if (dVarF9 == null) {
                            dVarF9 = (tVarQ4 != null ? tVarQ4.M() : null) == s.JX ? BC(dmVar.CG, th) : null;
                            if (dVarF9 == null) {
                                dVarF9 = BD(th);
                            }
                        }
                    }
                    B2(dmVar, bfVar, jF, th, z8, dVarF9, null);
                    if (tVarQ4 == null && !z8) {
                        BN(dmVar, bfVar, tVarQ4, th);
                        break;
                    }
                } while (!(((Throwable) it3.next()) instanceof SendWithdrawnOnDevice));
                B2(dmVar, bfVar, jF, th, z8, dVarF9, null);
                if (tVarQ4 == null) {
                }
                break;
            case 6:
                bfVar.B();
                jc jcVar4 = (jc) dbVar;
                kn knVarC5 = f.C5(jcVar4, jF);
                g04.f fVar = jcVar4.B;
                gc gcVarB40 = knVarC5 != null ? knVarC5.B40() : null;
                f60.g9 g9Var = gcVarB40 instanceof f60.g9 ? (f60.g9) gcVarB40 : null;
                c84.p pVarB38 = g9Var != null ? g9Var.B38() : null;
                if (knVarC5 != null && pVarB38 != null && pVarB38.BV() == null && z27) {
                    bfVar.B();
                    dx dxVarC1 = fVar.C1();
                    c84.p pVar = null;
                    if (dxVarC1 != null && (lVar2 = dxVarC1.B) != null && (k3Var2 = (k3) fq.H(lVar2, knVarC5.DL())) != null) {
                        pVar = k3Var2.B3;
                    }
                    if (p70.q.H(pVar, pVarB38)) {
                        b4Var.V(jF, wVar);
                        B(dmVar, bfVar, jF, th, null);
                    }
                }
                if (knVarC5 != null) {
                    gc gcVarB41 = knVarC5.B40();
                    bfVar.B();
                    dx dxVarC2 = fVar.C1();
                    c84.p pVar2 = null;
                    if (dxVarC2 != null && (lVar = dxVarC2.B) != null && (k3Var = (k3) fq.H(lVar, knVarC5.DL())) != null) {
                        pVar2 = k3Var.B3;
                    }
                    z15 = gcVarB41.H6(pVar2) ? false : true;
                }
                if (z && z15) {
                    bfVar.B();
                    CR(jcVar4, s.JZ);
                }
                B2(dmVar, bfVar, jF, th, z8, BD(th), null);
                break;
            case 7:
                bfVar.B();
                jc jcVar5 = (jc) dbVar;
                d08 d08Var = ch6Var.CN;
                if (d08Var != null) {
                    z16 = L(dmVar, jF, d08Var.F());
                }
                if (!z8 && !z16) {
                    w wVar6 = v.B;
                    mVarBX = f08.b.BX(v.BF(th));
                }
                d87.t tVarQ5 = b4Var.Q(jF);
                if (tVarQ5 != null && (qVarG = tVarQ5.G()) != null) {
                    z17 = qVarG.D() ? false : true;
                }
                d27.b bVarF9 = null;
                if (d08Var != null && mVarBX == null && !b4Var.J() && !z17) {
                    w wVar7 = v.B;
                    if (v.B0(th)) {
                        bVarF9 = F9(th);
                    }
                }
                boolean zRemove2 = dmVar.M5.remove(Long.valueOf(jF));
                if (!z8 && d08Var != null) {
                    if (z16) {
                        c2VarC = f75.h.B;
                    } else if (mVarBX != null) {
                        c2VarC = f75.h.K(jcVar5, mVarBX, d08Var.F(), d08Var.D());
                    } else {
                        if (f75.h.H(dmVar).D()) {
                            z20 = zRemove2 ? false : true;
                        }
                        c2VarC = f75.h.C(th, z20);
                    }
                    f75.h.D(bfVar, jF, c2VarC);
                }
                if (!z8 && d08Var != null && !z16) {
                    jcVar5.G7(jcVar5.CZ().D(d08Var.F(), d08Var.D(), mVarBX == null ? bVarF9 != null ? new f88.jc(c98.n.D(bVarF9.CG), 2) : new jb() : mVarBX.ordinal() != 1 ? new f88.jc((String) null, 1) : new f88.jd(), bVarF9));
                }
                B2(dmVar, bfVar, jF, th, false, null, null);
                if (d08Var != null) {
                    z18 = b0.c.X(jcVar5, d08Var.F());
                }
                boolean zRemove3 = dmVar.M3.remove(Long.valueOf(jF));
                if (jd.C(jcVar5) != null) {
                    z19 = jcVar5.B(d08Var != null ? d08Var.D() : null);
                }
                if (!z8 && !z16 && mVarBX == null && bVarF9 == null && !z18 && !zRemove3 && !z19 && !z17) {
                    bfVar.D(new f62.dq(new dk(BD(th))));
                    break;
                }
                break;
            case 8:
                bfVar.B();
                jc jcVar6 = (jc) dbVar;
                dw6 dw6Var = ch6Var.K0;
                b2 b2VarBH = g04.b.BH("cause", th);
                String strL2 = dw6Var != null ? dw6Var.L() : null;
                b2[] b2VarArr = {b2VarBH, g04.b.BC("tool_use", strL2 != null ? new g59.m(strL2) : null), new b2("version", Long.valueOf(jF))};
                if (!z8) {
                    if (!g59.q.J(th)) {
                        bfVar.D(new g4(new IllegalStateException("hub client tool result submit gave up; the server turn waits on it: ".concat(i3.b.B4(th)))));
                    } else if (dw6Var == null || jcVar6.B0().J.containsKey(dw6Var.L())) {
                        dmVar.F9("hub client tool result not delivered, its second try spent; given up", (b2[]) Arrays.copyOf(b2VarArr, 3));
                        bfVar.D(new g4(new IllegalStateException("hub client tool result not delivered on its second try either; the server turn waits on it")));
                    } else {
                        String str = (String) jcVar6.B0().G.get(dw6Var.L());
                        if (str == null) {
                            dmVar.F9("hub client tool result not delivered; given up, its call's block unknown", (b2[]) Arrays.copyOf(b2VarArr, 3));
                            bfVar.D(new g4(new IllegalStateException("hub client tool result not delivered and its call's block was never recorded, so it cannot be sent again; the server turn waits on it")));
                        } else {
                            jcVar6.G0(f62.h.B(jcVar6.B0(), null, null, null, null, null, null, jcVar6.B0().J.BB(dw6Var.L(), new k6(dw6Var, str)), 63));
                            dmVar.F9("hub client tool result not delivered; kept to send again once the stream is back with its call still open", (b2[]) Arrays.copyOf(b2VarArr, 3));
                        }
                    }
                }
                B2(dmVar, bfVar, jF, th, false, null, null);
                break;
            case 9:
                B2(dmVar, bfVar, jF, th, false, null, null);
                if (!z8) {
                    bfVar.D(new f62.dq(new dk(BD(th))));
                }
                break;
            case 10:
                B2(dmVar, bfVar, jF, th, z8, null, null);
                if (!z8) {
                    bfVar.D(new f62.dq(new dk(BD(th))));
                    J(bfVar, tVarQ2);
                }
                break;
            case 12:
                bfVar.B();
                jc jcVar7 = (jc) dbVar;
                if (jcVar7.D7() == f69.w.CH) {
                    bfVar.B();
                    p83.f fVar2 = jcVar7.B7().C;
                    if (fVar2 == null || !fVar2.isEmpty()) {
                        Iterator<E> it4 = fVar2.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                String strB38 = ((jt) it4.next()).B38();
                                dr8 dr8Var = ch6Var.KF;
                                if (p70.q.H(strB38, dr8Var != null ? dr8Var.D() : null)) {
                                    z21 = true;
                                }
                            }
                        }
                    }
                    z21 = false;
                } else {
                    z21 = true;
                }
                if (z && !z8 && z21) {
                    bfVar.B();
                    CR(jcVar7, s.K5);
                }
                if (!z8) {
                    c cVarBD = BD(th);
                    if (!z21) {
                        cVarBD = null;
                    }
                    B(dmVar, bfVar, jF, th, cVarBD);
                }
                C4(dmVar, jF);
                break;
            case 13:
            case 14:
            case j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
            case j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
            default:
                if (z && !z8) {
                    bfVar.B();
                    CR((jc) dbVar, sVarBZ);
                }
                if (!z8) {
                    d dVarF10 = F9(th);
                    if (dVarF10 == null) {
                        dVarF10 = BD(th);
                    }
                    B(dmVar, bfVar, jF, th, dVarF10);
                }
                C4(dmVar, jF);
                break;
            case j.MIN_FIELD_NUMBER /* 16 */:
                t8 t8Var = ch6Var.K7;
                if (z27 && t8Var != null) {
                    String strD2 = t8Var.D();
                    bfVar.B();
                    jc jcVar8 = (jc) dbVar;
                    k3 k3Var3 = (k3) fq.H(jcVar8.BL().B, strD2);
                    pl plVar = k3Var3 != null ? k3Var3.C1 : null;
                    String strB39 = plVar != null ? plVar.B38() : null;
                    if (strB39 == null) {
                        strB39 = "";
                    }
                    if (plVar == null || (strL = plVar.DF()) == null) {
                        bfVar.B();
                        strL = f88.f8.L(jcVar8.B.G, strD2);
                    }
                    z22 = e8.l.W(strB39, p79.x.FG(strL).toString()).equals(t8Var.F());
                }
                if (!z8) {
                    if (z22) {
                        b4Var.V(jF, wVar);
                        f.V(dmVar, bfVar, jF, null, dfVar);
                        B(dmVar, bfVar, jF, th, null);
                    } else {
                        if (z) {
                            bfVar.B();
                            CR((jc) dbVar, s.K9);
                        }
                        d dVarF11 = F9(th);
                        if (dVarF11 == null) {
                            dVarF11 = BD(th);
                        }
                        B(dmVar, bfVar, jF, th, dVarF11);
                    }
                }
                C4(dmVar, jF);
                break;
            case j.MAX_FIELD_NUMBER /* 17 */:
            case j.AVG_FIELD_NUMBER /* 18 */:
                B(dmVar, bfVar, jF, th, null);
                C4(dmVar, jF);
                if (z8) {
                    z23 = false;
                } else {
                    Iterator it5 = R(th).iterator();
                    while (true) {
                        z23 = true;
                        if (it5.hasNext()) {
                            if (((Throwable) it5.next()) instanceof SendWithdrawnOnDevice) {
                                z23 = false;
                            }
                        }
                    }
                }
                if (f08.b.BD(ch6Var)) {
                    w wVar8 = v.B;
                    if (!v.B4(th)) {
                        z24 = v.M(th) ? false : true;
                    }
                }
                if (z23 && z24) {
                    bv.X(dmVar, bfVar, jF, f74.c.CH, new g59.m("may have been delivered"));
                } else if (z23) {
                    d dVarF12 = F9(th);
                    if (dVarF12 == null) {
                        dVarF12 = BD(th);
                    }
                    w wVar9 = v.B;
                    bv.N(dmVar, bfVar, jF, th, dVarF12, v.M(th));
                }
                break;
            case j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                B(dmVar, bfVar, jF, th, null);
                C4(dmVar, jF);
                break;
            case 21:
                if (z27) {
                }
                if (tVarQ2 != null) {
                    z25 = tVarQ2.B1();
                }
                if (z8) {
                    f71.n.C(dmVar, bfVar, jF);
                } else {
                    w wVar10 = v.B;
                    B(dmVar, bfVar, jF, th, v.BR(th));
                }
                if (z25 && !z8) {
                    BJ(dmVar, bfVar, jF, th);
                }
                C4(dmVar, jF);
                break;
        }
    }

    public static final boolean C0(dm dmVar, String str) {
        kw kwVar = ((d88.c) dmVar.LB.K).B;
        String str2 = null;
        if (kwVar != null) {
            if (kwVar.CM != kq.CN) {
                kwVar = null;
            }
            if (kwVar != null) {
                str2 = kwVar.KN;
            }
        }
        for (c68 c68Var : C1(dmVar, str)) {
            if (p70.q.H(c68Var.W(), str2) || b5.D(c68Var, (String) dmVar.LM.CG) == null) {
                return true;
            }
        }
        return false;
    }

    public static final r C1(dm dmVar, String str) {
        c68 c68VarB3 = f76.bj.B3(dmVar, str);
        if (c68VarB3 != null) {
            if (!d88.f.K(c68VarB3)) {
                c68VarB3 = null;
            }
            if (c68VarB3 != null) {
                return p78.t.BR(new b0(((d88.c) dmVar.LB.K).C.values(), (byte) 1), new mp(c68VarB3, (byte) 25));
            }
        }
        return p78.j.B;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    public static final String C2(jc jcVar, tp tpVar) {
        String strC3 = jcVar.C3();
        if (strC3 != null) {
            d5 d5Var = new d5(strC3);
            k3 k3Var = (k3) fq.H(jcVar.BL().B, d5Var.B);
            if (k3Var == null || k3Var.C4 != null) {
                d5Var = null;
            }
            String str = d5Var != null ? d5Var.B : null;
            if (str != null && fq.B4(jcVar.BL().B, tpVar.C)) {
                HashSet hashSetDR = p52.b2.DR(b8.BL(jcVar.BL(), tpVar));
                k3 k3Var2 = (k3) fq.H(jcVar.BL().B, tpVar.C());
                String str2 = k3Var2 != null ? k3Var2.C : null;
                d5 d5Var2 = new d5(str);
                String str3 = d5Var2.B;
                dx dxVarBL = jcVar.BL();
                dxVarBL.getClass();
                p78.k kVar = new p78.k(new p78.d(new dw(dxVarBL, str3, (byte) 0), new f53.d4(str2, (byte) 6), (byte) 1));
                while (kVar.hasNext()) {
                    if (ss.B7(((k3) kVar.next()).B, hashSetDR)) {
                        if (d5Var2 != null) {
                            return d5Var2.B;
                        }
                    }
                }
                d5Var2 = null;
                if (d5Var2 != null) {
                    return d5Var2.B;
                }
            }
        }
        return null;
    }

    public static final void C3(dm dmVar, bf bfVar) {
        Long l;
        kt ktVarD2;
        b4 b4Var = dmVar.L2;
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        kv kvVarC = jd.C(jcVar);
        if (kvVarC == null || (l = kvVarC.G) == null) {
            return;
        }
        long jLongValue = l.longValue();
        d87.t tVarDC = dmVar.DC();
        if (tVarDC == null || tVarDC.M() == s.KG || (!D5(dmVar, jcVar, tVarDC) && !(tVarDC.P() instanceof d87.x))) {
            tVarDC = null;
        }
        if (tVarDC != null) {
            bfVar.D(new fw(tVarDC.W()));
            return;
        }
        cl clVar = dmVar.MF;
        if (clVar != null) {
            long jB39 = clVar.B39();
            Long l52 = dmVar.MJ;
            if (l52 != null && jB39 == l52.longValue()) {
                clVar = null;
            }
            if (clVar == null || clVar.B38() || (ktVarD2 = D2(dmVar, jcVar, clVar.B39())) == null) {
                return;
            }
            m0 m0Var = ktVarD2.KB;
            if (m0Var.isOpen() && m0Var.equals(lw.CH) && D6(jcVar.J())) {
                List<d87.t> listK = b4Var.K();
                if (!listK.isEmpty()) {
                    for (d87.t tVar : listK) {
                        if (tVar.W() < jLongValue && tVar.H() == null && !tVar.K() && !b4Var.N(tVar.W()) && tVar.M() != s.CK && tVar.M() != s.CL && tVar.M() != s.K6) {
                            return;
                        }
                    }
                }
                bfVar.D(new gg(jLongValue));
            }
        }
    }

    public static final void C4(dm dmVar, long j) {
        i5.c cVar = j4.z.G(dmVar.L2.K).D;
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = cVar.listIterator(0);
        while (listIterator.hasNext()) {
            Object next = listIterator.next();
            if (((d87.b2) next).B39() == j) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        dmVar.L2.K.removeAll(p52.b2.DZ(arrayList));
    }

    public static final void C5(dm dmVar, bf bfVar, kt ktVar, c68 c68Var) {
        if (c68Var == null || !d88.f.K(c68Var)) {
            return;
        }
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        Long l = ktVar.CK;
        k3 k3Var = ktVar.CG;
        boolean z = ktVar.K9;
        kt ktVarDW = jcVar.B.DW();
        boolean zH = p70.q.H(l, ktVarDW != null ? ktVarDW.CK : null);
        if (z && DB(dmVar, ktVar)) {
            if (zH) {
                DN(bfVar);
            }
            f89.p.BW(jcVar, k3Var.B);
        } else {
            if (!dmVar.KR || jcVar.R() || ktVar.CF == null) {
                return;
            }
            if ((z || DB(dmVar, ktVar)) && f89.p.BP(jcVar, k3Var.B) && zH) {
                DN(bfVar);
            }
        }
    }

    public static final boolean C6(dm dmVar, String str) {
        c68 c68VarB3 = f76.bj.B3(dmVar, str);
        return c68VarB3 != null && (d88.f.K(c68VarB3) ^ true);
    }

    public static final void C7(dm dmVar, bf bfVar) {
        bfVar.B();
        p83.j jVarC9 = ((jc) bfVar.C).B.C9();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarC9) {
            if (obj instanceof kt) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            kt ktVar = (kt) obj2;
            if (ktVar.KB.isOpen() && p70.q.H(ktVar.KB, lw.CH) && !dmVar.ML.B(ktVar.CK)) {
                arrayList2.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj3 = arrayList2.get(i24);
            i24++;
            Long l = ((kt) obj3).CK;
            if (l != null) {
                hashSet.add(l);
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        bfVar.D(new f62.fx(hashSet));
    }

    public static final Set C8(kw kwVar) {
        if ((kwVar != null ? kwVar.CM : null) != kq.CK) {
            if ((kwVar != null ? kwVar.CM : null) != kq.CN) {
                return p52.bc_.CF;
            }
        }
        return DH(kwVar);
    }

    public static final boolean C9(dm dmVar, Set set, String str, String str2) {
        c68 c68VarB3;
        if (set.isEmpty()) {
            return false;
        }
        Set set2 = set;
        if (p52.b2.BQ(set2, str) || set.contains(str2)) {
            return true;
        }
        String strW = null;
        if (str != null && (c68VarB3 = f76.bj.B3(dmVar, str)) != null) {
            strW = c68VarB3.W();
        }
        return p52.b2.BQ(set2, strW);
    }

    public static final String CB(String str, Collection collection) {
        Object next;
        int i = 0;
        while (true) {
            int i24 = i + 1;
            if (i >= collection.size()) {
                break;
            }
            Iterator it = collection.iterator();
            while (true) {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                k3 k3Var = (k3) next;
                if (!k3Var.M && k3Var.D == d0.CG && !b5.X(k3Var)) {
                    String str2 = k3Var.C;
                    if (str2 != null ? str2.equals(str) : false) {
                        break;
                    }
                }
            }
            k3 k3Var2 = (k3) next;
            if (k3Var2 == null) {
                break;
            }
            str = k3Var2.B;
            i = i24;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x019a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    public static final f73.v CC(dm dmVar, jc jcVar, long j, String str, String str2, boolean z) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        c68 c68VarB3;
        k0 k0VarFL = jcVar.FL();
        cg cgVar = jcVar.CD;
        kw kwVar = k0VarFL.G;
        boolean z14 = k0VarFL.B7;
        Set setDH = kwVar != null ? DH(kwVar) : null;
        Set set = p52.bc_.CF;
        if (setDH == null) {
            setDH = set;
        }
        boolean z15 = false;
        if (kwVar != null) {
            String str3 = kwVar.KN;
            if (p70.q.H(kwVar.KP, str2) && (str3 == null || str3.length() == 0 || str3.equals(str))) {
                z15 = true;
            }
        }
        if (!z && !z15) {
            return null;
        }
        boolean z16 = false;
        if (!z14 ? jcVar.CC.N() >= j : cgVar.N() >= j) {
            z16 = true;
        }
        if (!z15 && !z16) {
            z8 = ss.B8(str2, (Set) jcVar.CF.getValue());
        }
        if (z8) {
            z10 = true;
        } else {
            if (str != null && (c68VarB3 = f76.bj.B3(dmVar, str)) != null) {
                List listS = c68VarB3.S();
                if (!listS.isEmpty()) {
                    Iterator it = listS.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (p70.q.H(((p48.c) it.next()).D(), b68.K9.C)) {
                                z10 = true;
                            }
                        }
                    }
                }
            }
            z10 = false;
        }
        if (!z15) {
            d87.t tVarQ = dmVar.L2.Q(j);
            z11 = (tVarQ != null ? tVarQ.M() : null) == s.CK;
        }
        if (kwVar != null) {
            z12 = B7(dmVar, jcVar, kwVar, str, str2);
        }
        if (z11 && ((z10 || z12 || (str != null && C0(dmVar, str))) && D4(dmVar, jcVar, str, str2))) {
            if (kwVar != null && B7(dmVar, jcVar, kwVar, str, str2)) {
                String str4 = kwVar.KN;
                if (str4 != null) {
                    if (str4.length() <= 0) {
                        str4 = null;
                    }
                    if (str4 != null && str != null) {
                        Iterator it2 = C1(dmVar, str).iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (!p70.q.H(((c68) it2.next()).W(), str4));
                    }
                }
                return f73.v.ERROR_NOT_NAMING_SEND;
            }
            if ((kwVar != null ? kwVar.CM : null) != kq.CJ || !z10) {
                return f73.v.LATER_PROMPT_PLACED;
            }
            if (!z8) {
                return f73.v.IDLE_WITH_A_THREAD_UNDER_IT;
            }
            if (!z15 && !z16) {
                return f73.v.IDLE_AFTER_SEND_TAKEN;
            }
            if (setDH.isEmpty()) {
                return z14 ? f73.v.SNAPSHOT_IDLE : f73.v.IDLE_NAMING_NO_TURN;
            }
            return C9(dmVar, setDH, str, str2) ? f73.v.IDLE_NAMING_OUR_TURN : f73.v.IDLE_NAMING_OTHER_TURN;
        }
        if (!z || str == null) {
            return null;
        }
        tp tpVar = (tp) fq.H(jcVar.B.BC(), str2);
        Set set2 = tpVar != null ? tpVar.F : null;
        if (set2 == null) {
            set2 = set;
        }
        k0 k0VarFL2 = jcVar.FL();
        f20 f20Var = k0VarFL2.B6;
        if (f20Var == null || cgVar.N() < j) {
            return null;
        }
        String str5 = k0VarFL2.J;
        if (BF(k0VarFL2.B)) {
            if (!p70.q.H(str5, str)) {
                kw kwVar2 = k0VarFL2.G;
                Set setDH2 = kwVar2 != null ? DH(kwVar2) : null;
                if (setDH2 != null) {
                    set = setDH2;
                }
                if (!set.contains(str2) && ((str5 == null || !ss.B8(str5, set2)) && str5 != null && f76.bj.B6(dmVar, str5))) {
                    z13 = false;
                }
            }
            z13 = true;
        } else {
            z13 = false;
        }
        if (f20Var.CK != f19.CK || !p70.q.H(f20Var.CJ, str) || z13 || !f76.bj.B9(dmVar, str)) {
            return null;
        }
        ArrayList arrayListB5 = f76.bj.B5(dmVar, p52.v.B1(str), true);
        if (!arrayListB5.isEmpty()) {
            int size = arrayListB5.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListB5.get(i);
                i++;
                if (!ss.B8(((d5) obj).B, set2)) {
                    return null;
                }
            }
        }
        return f73.v.SNAPSHOT_FINISHED;
    }

    public static final HubConversationStatusException CD(c68 c68Var, String str) {
        cn2 cn2VarB7 = c68Var.B7();
        Boolean boolM = cn2VarB7 != null ? cn2VarB7.M() : null;
        cn2 cn2VarB8 = c68Var.B7();
        return new HubConversationStatusException(4, boolM, "conversation entered error state", str, (cn2VarB8 != null ? cn2VarB8.N() : null) == bn0.KJ);
    }

    public static /* synthetic */ HubConversationStatusException CF(c68 c68Var) {
        return CD(c68Var, b5.S(c68Var));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList CG(dm dmVar, jc jcVar) {
        Object objPrevious;
        Object objPrevious2;
        d87.t tVar;
        g04.f fVar = jcVar.B;
        kt ktVarDW = fVar.DW();
        lz lzVar = lz.CH;
        if (ktVarDW == null) {
            p83.j jVarC9 = fVar.C9();
            ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
            while (true) {
                objPrevious = null;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                objPrevious = listIterator.previous();
                f88.kw kwVar = (f88.kw) objPrevious;
                if ((kwVar instanceof kt) && p70.q.H(((kt) kwVar).KB, lzVar)) {
                    break;
                }
            }
            ktVarDW = objPrevious instanceof kt ? (kt) objPrevious : null;
            if (ktVarDW == null) {
                p83.j jVarC10 = fVar.C9();
                ListIterator listIterator2 = jVarC10.listIterator(((p52.b) jVarC10).B());
                do {
                    objPrevious2 = null;
                    if (!listIterator2.hasPrevious()) {
                        break;
                    }
                    objPrevious2 = listIterator2.previous();
                } while (!(((f88.kw) objPrevious2) instanceof kt));
                ktVarDW = objPrevious2 instanceof kt ? (kt) objPrevious2 : null;
                if (ktVarDW != null) {
                    b4 b4Var = dmVar.L2;
                    Long l = ktVarDW.CK;
                    if (l == null || (tVar = (d87.t) b4Var.H.get(l)) == null || !tVar.B1()) {
                        ktVarDW = null;
                    }
                } else {
                    ktVarDW = null;
                }
            }
        }
        List listV = p52.v.V(ktVarDW != null ? new p51.k(ktVarDW, Boolean.TRUE) : null);
        p83.j jVarC11 = jcVar.B.C9();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarC11) {
            if (obj instanceof kt) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            kt ktVar = (kt) obj2;
            if (ktVar != ktVarDW && (p70.q.H(ktVar.KB, lx.CH) || p70.q.H(ktVar.KB, lzVar))) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(b3.B5(arrayList2, 10));
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj3 = arrayList2.get(i24);
            i24++;
            arrayList3.add(new p51.k((kt) obj3, Boolean.FALSE));
        }
        return p52.b2.CZ(listV, arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0096, code lost:
    
        if (r14.G(r1, r15) == r10) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object CH(f62.dm r11, long r12, f88.jm r14, f73.t r15) {
        /*
            java.lang.Object r3 = r15.CK
            p51.j.F(r3)
            byte r0 = r15.CL
            p59.b r10 = p59.b.CF
            r1 = 1
            r2 = 2
            if (r0 == 0) goto L1b
            if (r0 == r1) goto L12
            if (r0 != r2) goto L99
            return r3
        L12:
            long r8 = r15.CJ
            long r5 = r15.CH
            long r12 = r15.CG
            f62.dm r11 = r15.CF
            goto L44
        L1b:
            long r5 = BG(r11)
            b64.q r0 = r11.CN
            java.lang.Object r0 = r0.CG
            d98.nv r0 = (d98.nv) r0
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            long r8 = r0.longValue()
            f62.d6 r3 = new f62.d6
            r3.<init>(r11, r14, r1)
            r15.CF = r11
            r15.CG = r12
            r15.CH = r5
            r15.CJ = r8
            r15.CL = r1
            java.lang.Object r3 = p90.b9.C1(r5, r3, r15)
            if (r3 == r10) goto L98
        L44:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = p70.q.H(r3, r0)
            if (r1 == 0) goto L4d
            return r0
        L4d:
            b64.q r0 = r11.CN
            java.lang.Object r0 = r0.CG
            d98.nv r0 = (d98.nv) r0
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            long r0 = r0 - r8
            long r3 = r5 - r0
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L7c
            r0 = 0
            r15.CF = r0
            r15.CG = r12
            r15.CH = r5
            r15.CJ = r8
            r15.CL = r2
            r0 = r11
            r1 = r12
            r5 = r15
            r6 = 2
            java.lang.Object r15 = N(r0, r1, r3, r5, r6)
            if (r15 == r10) goto L98
            return r15
        L7c:
            g04.b2 r14 = r11.LH
            f06.r r1 = new f06.r
            r2 = r11
            r3 = r12
            r7 = 1
            r1.<init>(r2, r3, r5, r7)
            r0 = 0
            r15.CF = r0
            r15.CG = r12
            r15.CH = r5
            r15.CJ = r8
            r0 = 3
            r15.CL = r0
            java.lang.Object r0 = r14.G(r1, r15)
            if (r0 != r10) goto L99
        L98:
            return r10
        L99:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.sends.b.CH(f62.dm, long, f88.jm, f73.t):java.lang.Object");
    }

    public static final void CJ(dm dmVar, s sVar, Long l, f88.jm jmVar) {
        b2 b2VarBC = g04.b.BC("action", (l == null || !dmVar.M2.contains(l)) ? g04.b.B1(sVar) : new g59.m("withdraw"));
        b2 b2VarBC2 = g04.b.BC("step_up", g04.b.B1(jmVar.B40()));
        b2 b2Var = new b2("for_session", Boolean.valueOf(jmVar.B39()));
        b2 b2Var2 = new b2("step_up_possible", Boolean.valueOf(dmVar.DD()));
        k26.bk bkVar = dmVar.KD;
        dmVar.F9("hub action refused and given up without a step-up", b2VarBC, b2VarBC2, b2Var, b2Var2, g04.b.BC("session_kind", bkVar != null ? g04.b.B1(bkVar) : new g59.m("unknown")));
    }

    public static final String CK(ArrayList arrayList, Set set) {
        Object obj;
        Set set2;
        String str;
        int size = arrayList.size();
        int i = 0;
        do {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
            tp tpVar = (tp) obj;
            if (set.contains(tpVar.C)) {
                break;
            }
            set2 = set;
            str = tpVar.D;
            if (str == null) {
                str = null;
            }
        } while (!p52.b2.BQ(set2, str));
        tp tpVar2 = (tp) obj;
        if (tpVar2 != null) {
            return tpVar2.C;
        }
        return null;
    }

    public static final f73.b2 CL(dm dmVar, bf bfVar, Long l, BardError.Terminal terminal) {
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        if (l != null) {
            B4(dmVar, bfVar, l.longValue(), d87.x.CH);
        }
        com.anthropic.claude.api.errors.b bVar = (com.anthropic.claude.api.errors.b) jcVar.BX.getValue();
        jcVar.G5(null);
        return new f73.b2(DS(bVar, "", null, terminal));
    }

    public static final void CM(dm dmVar, bf bfVar, List list) {
        if (!list.isEmpty()) {
            dmVar.F9("hub held events released off the stream", new b2("count", Integer.valueOf(list.size())));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dt4 dt4Var = (dt4) it.next();
            String str = dmVar.CF.C;
            bfVar.B();
            f76.bd bdVarB = f76.k.B(dt4Var, str, bfVar.F.B);
            f76.bj.R(dmVar, bdVarB, true, null);
            f76.bj.D(dmVar, bfVar, bdVarB);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void CN(jc jcVar, long j, long j30) {
        int iNextIndex;
        Long l;
        cj cjVar = jcVar.BW;
        cj cjVar2 = jcVar.BV;
        g04.f fVar = jcVar.B;
        p83.j jVarC9 = fVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            f88.kw kwVar = (f88.kw) listIterator.previous();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (ktVar.KB.isOpen() && (l = ktVar.CK) != null && l.longValue() == j) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex < 0) {
            p99.d.L(fq.K(j, "no open send numbered ", " to renumber"));
            return;
        }
        p83.j jVarC10 = fVar.C9();
        Object obj = fVar.C9().get(iNextIndex);
        obj.getClass();
        jcVar.BZ(((p84.b) jVarC10).set(iNextIndex, (Object) kt.B((kt) obj, null, null, null, false, Long.valueOf(j30), null, false, null, null, false, false, false, false, false, null, 4194287)));
        f73.w wVar = (f73.w) ((Map) cjVar2.getValue()).get(Long.valueOf(j));
        if (wVar != null) {
            cjVar2.setValue(bk.BL(bk.BF((Map) cjVar2.getValue(), Long.valueOf(j)), new p51.k(Long.valueOf(j30), wVar)));
        }
        List list = (List) ((Map) cjVar.getValue()).get(Long.valueOf(j));
        if (list != null) {
            cjVar.setValue(bk.BL(bk.BF((Map) cjVar.getValue(), Long.valueOf(j)), new p51.k(Long.valueOf(j30), list)));
        }
        p83.j jVar = (p83.j) jcVar.C0().C.get(Long.valueOf(j));
        if (jVar != null) {
            jcVar.G3(f62.t.B38(jcVar.C0(), null, jcVar.C0().C.B5(Long.valueOf(j)).BB(Long.valueOf(j30), jVar), null, null, 13));
        }
        f62.jq jqVar = (f62.jq) jcVar.BJ.getValue();
        if (jqVar != null) {
            Long l52 = jqVar.C;
            if (l52 == null || l52.longValue() != j) {
                jqVar = null;
            }
            if (jqVar != null) {
                jcVar.G6(new f62.jq(Long.valueOf(j30), jqVar.B));
            }
        }
    }

    public static final tp CP(dm dmVar, jc jcVar, String str, tp tpVar, p69.g gVar) {
        g04.f fVar = jcVar.B;
        l lVarBC = fVar.BC();
        d5 d5Var = new d5(str);
        int i = tpVar.BW;
        String str2 = tpVar.C;
        if (i != 2) {
            i = 0;
        }
        if (i == 0) {
            i = tpVar.BV;
        }
        jcVar.B3(lVarBC.BB(d5Var, tp.B(tpVar, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, i, 0, 0, null, null, null, false, null, null, null, null, null, null, -1103101953, 65531)));
        Object objH = fq.H(fVar.BC(), str);
        if (objH == null) {
            p99.d.Q("Required value was null.");
            return null;
        }
        ArrayList arrayListD9 = D9(dmVar, jcVar, str, (tp) objH, true);
        if (!arrayListD9.isEmpty() && !f76.bj.B7(dmVar, str2)) {
            String str3 = ((d5) p52.b2.CC(arrayListD9)).B;
            Object objC1 = p52.b2.C1(arrayListD9);
            if (p70.q.H(((d5) objC1).B, ((d5) p52.b2.CC(arrayListD9)).B)) {
                objC1 = null;
            }
            d5 d5Var2 = (d5) objC1;
            DX(jcVar, str2, new f72.bc_(str3, d5Var2 != null ? d5Var2.B : null, (byte) 3));
        }
        gVar.invoke(g04.b.BC("placeholder", str != null ? new g59.m(str) : null));
        Object objH2 = fq.H(fVar.BC(), str);
        if (objH2 != null) {
            return (tp) objH2;
        }
        p99.d.Q("Required value was null.");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r11v4, types: [p52.bc_] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object[], k32.d5[]] */
    public static final LinkedHashSet CQ(jc jcVar, String str, tp tpVar) {
        ?? hashSet;
        p83.g gVar = (p83.g) jcVar.B.BC().entrySet();
        if (tpVar.G() || tpVar.BW == 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : gVar) {
                if (p70.q.H(((d5) ((Map.Entry) obj).getKey()).B, str)) {
                    break;
                }
                arrayList.add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                Map.Entry entry = (Map.Entry) obj2;
                if (((tp) entry.getValue()).J() && ((tp) entry.getValue()).BJ != null) {
                    arrayList2.add(obj2);
                }
            }
            hashSet = new HashSet();
            int size2 = arrayList2.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj3 = arrayList2.get(i24);
                i24++;
                ss.B0(((d5) ((Map.Entry) obj3).getKey()).B, hashSet);
            }
        } else {
            hashSet = p52.bc_.CF;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : gVar) {
            Map.Entry entry2 = (Map.Entry) obj4;
            if (!p70.q.H(((d5) entry2.getKey()).B, str) && !hashSet.contains(entry2.getKey())) {
                arrayList3.add(obj4);
            }
        }
        HashSet hashSet2 = new HashSet();
        int size3 = arrayList3.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj5 = arrayList3.get(i39);
            i39++;
            Map.Entry entry3 = (Map.Entry) obj5;
            b7.BB(hashSet2, p52.v.T(new d5[]{entry3.getKey(), new d5(((tp) entry3.getValue()).C), new d5(((tp) entry3.getValue()).C())}));
        }
        p83.j jVarC9 = jcVar.B.C9();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj6 : jVarC9) {
            if (obj6 instanceof kt) {
                arrayList4.add(obj6);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size4 = arrayList4.size();
        int i100 = 0;
        while (i100 < size4) {
            Object obj7 = arrayList4.get(i100);
            i100++;
            if (((kt) obj7).KB.isOpen()) {
                arrayList5.add(obj7);
            }
        }
        ArrayList arrayList6 = new ArrayList(b3.B5(arrayList5, 10));
        int size5 = arrayList5.size();
        int i101 = 0;
        while (i101 < size5) {
            Object obj8 = arrayList5.get(i101);
            i101++;
            ss.Z(((kt) obj8).CG.B, arrayList6);
        }
        return p52.bs.B8(hashSet2, arrayList6);
    }

    public static final void CR(jc jcVar, s sVar) {
        hl hlVar = new hl(sVar);
        String lowerCase = sVar.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        CS(jcVar, hlVar, new p51.k[]{new p51.k("kind", lowerCase)}, new f67.v(sVar, (byte) 5));
    }

    public static final void CS(jc jcVar, hk hkVar, p51.k[] kVarArr, p69.b bVar) {
        if (jcVar.FB().contains(hkVar)) {
            return;
        }
        jcVar.F6.setValue(jcVar.FB().DB(hkVar));
        g59.b1 b1Var = g59.b1.B;
        SilentException silentException = new SilentException((String) bVar.invoke());
        c13.q qVar = new c13.q(3);
        qVar.B(new p51.k("server_status", jcVar.FL().B.name()));
        qVar.B(new p51.k("connected", Boolean.valueOf(jcVar.BT().B)));
        qVar.C(kVarArr);
        ArrayList arrayList = qVar.B;
        g59.b1.M(b1Var, silentException, null, g59.z.CG, f60.b1.H(jcVar, bk.BC((p51.k[]) arrayList.toArray(new p51.k[arrayList.size()]))), p52.v.T("hub_store", hkVar.toString()), 18);
    }

    public static final void CT(dm dmVar, long j) {
        b4 b4Var = dmVar.L2;
        long jLongValue = ((Number) dmVar.K1.invoke()).longValue();
        b1 b1Var = b4Var.H;
        d87.t tVar = (d87.t) b1Var.get(Long.valueOf(j));
        if (tVar != null) {
            d87.r rVarH = tVar.H();
            d87.t tVarB = tVar;
            if (rVarH != null) {
                tVarB = d87.t.B(tVar, null, null, null, null, d87.r.B38(rVarH, jLongValue, false, 3), null, null, false, 129023);
            }
            if (tVarB != tVar) {
                b1Var.put(Long.valueOf(j), tVarB);
            }
        }
    }

    public static final void CV(dm dmVar, bf bfVar) {
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        bj bjVarFJ = jcVar.FJ();
        if (bjVarFJ != null) {
            bfVar.B();
            jcVar.F5.setValue(null);
            dmVar.F9("hub send waiting on sign-in resumed", new b2("version", Long.valueOf(bjVarFJ.B)));
            p90.b0 b0Var = dmVar.MG;
            if (b0Var != null) {
                b0Var.C5(Boolean.TRUE);
            }
        }
    }

    public static final boolean CW(dm dmVar, jc jcVar, tp tpVar) {
        LinkedHashSet linkedHashSetBS = BS(dmVar, tpVar);
        p83.j<f88.kw> jVarC9 = jcVar.B.C9();
        if (jVarC9 != null && jVarC9.isEmpty()) {
            return false;
        }
        for (f88.kw kwVar : jVarC9) {
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (ktVar.KB.isOpen()) {
                    String strF = ktVar.F();
                    if (strF == null) {
                        strF = null;
                    }
                    if (p52.b2.BQ(linkedHashSetBS, strF)) {
                        return true;
                    }
                    String str = ktVar.CH;
                    if (str == null) {
                        str = null;
                    }
                    if (p52.b2.BQ(linkedHashSetBS, str)) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public static final c68 CX(dm dmVar, String str) {
        c68 c68VarB3 = f76.bj.B3(dmVar, str);
        HashMap map = dmVar.MC;
        if (c68VarB3 == null) {
            return null;
        }
        cp cpVar = (cp) map.get(str);
        if (cpVar != null) {
            if (!b5.V(c68VarB3)) {
                map.remove(str);
                return c68VarB3;
            }
            Long lB39 = cpVar.B39();
            if (lB39 == null) {
                return null;
            }
            long jLongValue = lB39.longValue();
            d88.c cVar = (d88.c) dmVar.LB.K;
            Long l = (Long) cVar.L.get(c68VarB3.W());
            if (l != null) {
                if (l.longValue() <= jLongValue) {
                    return null;
                }
                map.remove(str);
            }
        }
        return c68VarB3;
    }

    public static final boolean CZ(dm dmVar, jc jcVar, d87.t tVar) {
        kt ktVarD2;
        int iOrdinal = tVar.M().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1 || (ktVarD2 = D2(dmVar, jcVar, tVar.W())) == null) {
                return false;
            }
            return !f76.bj.B6(dmVar, ktVarD2.CG.B);
        }
        kt ktVarD3 = D2(dmVar, jcVar, tVar.W());
        if (ktVarD3 == null) {
            return false;
        }
        String strF = ktVarD3.F();
        return (strF != null ? CX(dmVar, strF) : null) == null && !f76.bj.B6(dmVar, ktVarD3.CG.B);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    public static final d4 D(Throwable th, String str, boolean z, boolean z8) {
        boolean z10;
        boolean z11;
        if (!(th instanceof SendWithdrawnByStop)) {
            boolean z12 = th instanceof HubMutationRejectedException;
            HubMutationRejectedException hubMutationRejectedException = z12 ? (HubMutationRejectedException) th : null;
            if (hubMutationRejectedException == null || !hubMutationRejectedException.J()) {
                w wVar = v.B;
                com.anthropic.claude.api.errors.b bVarB = v.B(th);
                cw cwVarBK = v.BK(th, bVarB);
                HubMutationRejectedException hubMutationRejectedException2 = z12 ? (HubMutationRejectedException) th : null;
                if (hubMutationRejectedException2 == null || !hubMutationRejectedException2.D()) {
                    HubConversationStatusException hubConversationStatusException = th instanceof HubConversationStatusException ? (HubConversationStatusException) th : null;
                    z10 = false;
                    if (hubConversationStatusException != null && hubConversationStatusException.B()) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                HubMutationRejectedException hubMutationRejectedException3 = z12 ? (HubMutationRejectedException) th : null;
                if (hubMutationRejectedException3 != null) {
                    z11 = hubMutationRejectedException3.F();
                }
                if (cwVarBK instanceof ct) {
                    cwVarBK = ct.B38((ct) cwVarBK, v.BG(th), z10, z11);
                }
                return new d4(str, bVarB, cwVarBK, (d6) null, z, z8, false, false, 402);
            }
        }
        return new d4(str, (com.anthropic.claude.api.errors.b) null, (cw) cv.CH, (d6) null, z, z8, false, false, 406);
    }

    public static final tp D0(dm dmVar, jc jcVar) {
        Object obj;
        String strF;
        k7 k7VarF;
        Object obj2;
        Set set;
        k7 k7VarF2;
        kt ktVarDT;
        Set setEntrySet = jcVar.B.BC().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : setEntrySet) {
            Map.Entry entry = (Map.Entry) obj3;
            if (d9.J((tp) entry.getValue()) && !DV(dmVar, jcVar, (tp) entry.getValue()) && ((ktVarDT = DT(jcVar, (tp) entry.getValue())) == null || DB(dmVar, ktVarDT))) {
                arrayList.add(obj3);
            }
        }
        Set setC8 = C8(jcVar.FL().G);
        if (!setC8.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            do {
                obj2 = null;
                if (i >= size) {
                    break;
                }
                obj2 = arrayList.get(i);
                i++;
                Map.Entry entry2 = (Map.Entry) obj2;
                if (setC8.contains(((d5) entry2.getKey()).B) || setC8.contains(((tp) entry2.getValue()).C) || setC8.contains(((tp) entry2.getValue()).C())) {
                    break;
                }
                set = setC8;
                k7VarF2 = ((tp) entry2.getValue()).F();
            } while (!p52.b2.BQ(set, k7VarF2 != null ? k7VarF2.FJ() : null));
            Map.Entry entry3 = (Map.Entry) obj2;
            if (entry3 != null) {
                return (tp) entry3.getValue();
            }
            return null;
        }
        ArrayList arrayList2 = new ArrayList(b3.B5(arrayList, 10));
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj4 = arrayList.get(i24);
            i24++;
            arrayList2.add((tp) ((Map.Entry) obj4).getValue());
        }
        String str = jcVar.FL().C;
        if (str == null) {
            return (tp) p52.b2.C3(arrayList2);
        }
        int size3 = arrayList2.size();
        int i39 = 0;
        do {
            obj = null;
            if (i39 >= size3) {
                break;
            }
            obj = arrayList2.get(i39);
            i39++;
            tp tpVar = (tp) obj;
            if (p70.q.H(tpVar.C, str) || p70.q.H(tpVar.C(), str)) {
                break;
            }
            kt ktVarDT2 = DT(jcVar, tpVar);
            if (ktVarDT2 == null || (strF = ktVarDT2.F()) == null) {
                strF = null;
            }
            if (p70.q.H(strF, str)) {
                break;
            }
            k7VarF = tpVar.F();
        } while (!p70.q.H(k7VarF != null ? k7VarF.FJ() : null, str));
        tp tpVar2 = (tp) obj;
        return tpVar2 == null ? (tp) p52.b2.C3(arrayList2) : tpVar2;
    }

    public static final boolean D1(jc jcVar, long j) {
        j9 j9Var = (j9) jcVar.FK().get(Long.valueOf(j));
        if (j9Var != null) {
            Set setB = j9Var.B();
            List<k3> list = jcVar.BL().F;
            int i = 0;
            if (list == null || !list.isEmpty()) {
                for (k3 k3Var : list) {
                    if (b0.c.BJ(k3Var)) {
                        if (((HashSet) setB).contains(new d5(k3Var.B)) && (i = i + 1) < 0) {
                            p52.v.B2();
                            throw null;
                        }
                    }
                }
            }
            if (i < ((HashSet) setB).size()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final kt D2(dm dmVar, jc jcVar, long j) {
        Object objPrevious;
        Long l;
        Long lR;
        d87.t tVarQ = dmVar.L2.Q(j);
        if (tVarQ != null && (lR = tVarQ.R()) != null) {
            j = lR.longValue();
        }
        p83.j jVarC9 = jcVar.B.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            f88.kw kwVar = (f88.kw) objPrevious;
            if ((kwVar instanceof kt) && (l = ((kt) kwVar).CK) != null && l.longValue() == j) {
                break;
            }
        }
        if (objPrevious instanceof kt) {
            return (kt) objPrevious;
        }
        return null;
    }

    public static final String D3(dm dmVar, jc jcVar, kt ktVar) {
        if (ktVar.CF == null) {
            b4 b4Var = dmVar.L2;
            Long l = ktVar.CK;
            if (l == null) {
                return "";
            }
            d87.t tVar = (d87.t) b4Var.H.get(l);
            if ((tVar != null ? tVar.M() : null) == s.CL) {
                return "";
            }
        }
        String strF = ktVar.F();
        return strF == null ? "" : f88.f8.L(jcVar.B.G, strF);
    }

    public static final boolean D4(dm dmVar, jc jcVar, String str, String str2) {
        if (str == null) {
            return false;
        }
        tp tpVar = (tp) fq.H(jcVar.B.BC(), str2);
        Set set = tpVar != null ? tpVar.F : null;
        if (set == null) {
            set = p52.bc_.CF;
        }
        kw kwVar = jcVar.FL().G;
        if (kwVar == null) {
            return false;
        }
        Set setDH = DH(kwVar);
        if ((kwVar.CM != kq.CJ && !B7(dmVar, jcVar, kwVar, str, str2) && (C9(dmVar, setDH, str, str2) || !C0(dmVar, str))) || !f76.bj.B9(dmVar, str) || f76.bj.B7(dmVar, str2)) {
            return false;
        }
        ArrayList arrayListB5 = f76.bj.B5(dmVar, p52.v.B1(str), true);
        if (!arrayListB5.isEmpty()) {
            int size = arrayListB5.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListB5.get(i);
                i++;
                if (!ss.B8(((d5) obj).B, set)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean D5(dm dmVar, jc jcVar, d87.t tVar) {
        if (tVar.Z()) {
            return true;
        }
        kt ktVarD2 = D2(dmVar, jcVar, tVar.W());
        return p70.q.H(ktVarD2 != null ? ktVarD2.KB : null, f88.kq.CH) || DC(dmVar, jcVar, tVar.W());
    }

    public static final boolean D6(dd ddVar) {
        return ddVar == dd.CG || ddVar == dd.CJ || ddVar == dd.CH;
    }

    public static final boolean D7(dm dmVar, long j, Throwable th) {
        d87.t tVarQ;
        boolean z;
        if ((th instanceof SendGivenUpBehindAnotherSend) || (tVarQ = dmVar.L2.Q(j)) == null) {
            return false;
        }
        if (g59.q.R(th)) {
            z = true;
            break;
        }
        Iterator it = R(th).iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            if (((Throwable) it.next()) instanceof d85.x) {
                z = true;
                break;
            }
        }
        if (tVarQ.H() != null) {
            return true;
        }
        if (tVarQ.J()) {
            return !z || dmVar.MD.contains(Long.valueOf(j));
        }
        return false;
    }

    public static final boolean D8(dm dmVar, long j, Throwable th) {
        d87.t tVarQ = dmVar.L2.Q(j);
        if (tVarQ == null || tVarQ.H() != null) {
            return false;
        }
        w wVar = v.B;
        if (!v.B4(th) || v.BJ(th)) {
            return false;
        }
        com.anthropic.claude.api.errors.b bVarB = v.B(th);
        return (bVarB != null ? c98.n.D(bVarB) : null) != null;
    }

    public static final ArrayList D9(dm dmVar, jc jcVar, String str, tp tpVar, boolean z) {
        ArrayList arrayListB5 = f76.bj.B5(dmVar, BS(dmVar, tpVar), z);
        ArrayList arrayList = new ArrayList();
        int size = arrayListB5.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB5.get(i);
            i++;
            String str2 = ((d5) obj).B;
            if (!p70.q.H(str2, tpVar.C) && !CQ(jcVar, str, tpVar).contains(new d5(str2)) && !ss.B8(str2, tpVar.F)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final boolean DB(dm dmVar, kt ktVar) {
        d87.t tVarQ;
        Long l = ktVar.CK;
        if (l == null || (tVarQ = dmVar.L2.Q(l.longValue())) == null) {
            return false;
        }
        return tVarQ.Z() || tVarQ.T();
    }

    public static final boolean DC(dm dmVar, jc jcVar, long j) {
        c68 c68VarCX;
        kt ktVarD2 = D2(dmVar, jcVar, j);
        if (ktVarD2 == null) {
            return false;
        }
        if (!ktVarD2.KB.isOpen()) {
            ktVarD2 = null;
        }
        if (ktVarD2 == null) {
            return false;
        }
        String strCJ = jcVar.CJ();
        if (strCJ != null ? strCJ.equals(ktVarD2.CG.B) : false) {
            return true;
        }
        k3 k3Var = ktVarD2.CF;
        return (k3Var == null || (c68VarCX = CX(dmVar, k3Var.B)) == null || b5.V(c68VarCX)) ? false : true;
    }

    public static final ln DD(dm dmVar, ln lnVar, long j, Set set) {
        ln lnVar2;
        ArrayList arrayListB5 = b4.B5(dmVar.L2, j, set, 0L, 4);
        int size = arrayListB5.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB5.get(i);
            i++;
            lnVar = f.R((m) obj, lnVar);
        }
        if (!arrayListB5.isEmpty()) {
            int size2 = arrayListB5.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj2 = arrayListB5.get(i24);
                i24++;
                m mVar = (m) obj2;
                d87.h hVar = mVar instanceof d87.h ? (d87.h) mVar : null;
                Integer num = null;
                if (hVar != null && (lnVar2 = hVar.JX) != null) {
                    num = lnVar2.JX;
                }
                if (num != null) {
                    boolean z = bd.B;
                    if (!bd.B(lnVar != null ? lnVar.JX : null)) {
                        break;
                    }
                    if (lnVar != null) {
                        return F7(lnVar);
                    }
                    return null;
                }
            }
        }
        return lnVar;
    }

    public static final void DF(dm dmVar, jc jcVar) {
        e37.c6 c6Var = dmVar.LB;
        kx kxVarDJ = jcVar.DJ();
        if (kxVarDJ != null) {
            if (((d88.c) c6Var.K).F() == null) {
                Collection<c68> collectionValues = ((d88.c) c6Var.K).C.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    for (c68 c68Var : collectionValues) {
                        if (c68Var.B9() != d18.CJ || !d88.f.K(c68Var)) {
                        }
                    }
                }
                p83.j<f88.kw> jVarC9 = jcVar.B.C9();
                if (jVarC9 == null || !jVarC9.isEmpty()) {
                    for (f88.kw kwVar : jVarC9) {
                        if ((kwVar instanceof kt) && (((kt) kwVar).KB instanceof lt)) {
                            jcVar.G9(BH(kxVarDJ));
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            jcVar.G9(null);
        }
    }

    public static final boolean DG(jc jcVar) {
        Collection collectionValues = jcVar.B.BC().values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            k7 k7VarF = ((tp) it.next()).F();
            if (k7VarF != null && k7VarF.B40()) {
                return true;
            }
        }
        return false;
    }

    public static final Set DH(kw kwVar) {
        String str = kwVar.KN;
        if (str == null || str.length() <= 0) {
            str = null;
        }
        String str2 = kwVar.KP;
        if (str2 == null || str2.length() <= 0) {
            str2 = null;
        }
        return p52.bs.BD(str, str2);
    }

    public static final boolean DJ(dm dmVar, jc jcVar, Map.Entry entry, Set set) {
        tp tpVar = (tp) entry.getValue();
        Set<String> set2 = set;
        boolean z = set2 instanceof Collection;
        if (!z || !set2.isEmpty()) {
            for (String str : set2) {
                if (p70.q.H(str, ((d5) entry.getKey()).B) || p70.q.H(str, tpVar.C) || p70.q.H(str, tpVar.C())) {
                    return true;
                }
            }
        }
        if (CW(dmVar, jcVar, tpVar)) {
            return false;
        }
        if (z && set2.isEmpty()) {
            return false;
        }
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            if (BS(dmVar, tpVar).contains((String) it.next())) {
                LinkedHashSet linkedHashSetCQ = CQ(jcVar, ((d5) entry.getKey()).B, tpVar);
                HashSet hashSet = new HashSet();
                Iterator it2 = linkedHashSetCQ.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((d5) it2.next()).B);
                }
                if (z && set2.isEmpty()) {
                    return true;
                }
                Iterator it3 = set2.iterator();
                while (it3.hasNext()) {
                    if (hashSet.contains((String) it3.next())) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean DK(dm dmVar, jc jcVar, kt ktVar) {
        Long l;
        d87.t tVarQ;
        tp tpVar = (tp) fq.H(jcVar.B.BC(), ktVar.CG.B);
        if (tpVar == null || tpVar.J() || (l = ktVar.CK) == null || (tVarQ = dmVar.L2.Q(l.longValue())) == null || !tVarQ.B1() || tVarQ.Z() || tVarQ.H() != null || DC(dmVar, jcVar, tVarQ.W())) {
            return false;
        }
        cl clVar = dmVar.MF;
        if (clVar == null) {
            return true;
        }
        if (clVar.B39() != tVarQ.W()) {
            clVar = null;
        }
        if (clVar != null) {
            return !clVar.B38();
        }
        return true;
    }

    public static final IllegalStateException DL(dm dmVar, jc jcVar, long j) {
        Long l;
        boolean z;
        p83.j jVarC9 = jcVar.B.C9();
        if (jVarC9 != null && jVarC9.isEmpty()) {
            z = false;
            break;
        }
        Iterator<E> it = jVarC9.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            f88.kw kwVar = (f88.kw) it.next();
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                m0 m0Var = ktVar.KB;
                if (m0Var.isOpen() && m0Var.equals(lw.CH) && (l = ktVar.CK) != null) {
                    z = true;
                    if (l.longValue() > j) {
                        break;
                    }
                }
            }
        }
        d87.t tVarQ = dmVar.L2.Q(j);
        boolean z8 = true;
        if ((tVarQ != null ? tVarQ.H() : null) == null && !dmVar.MD.contains(Long.valueOf(j))) {
            z8 = false;
        }
        return (!z || z8) ? new SendWithdrawnByStop() : new SendGivenUpWithoutSignIn("before the user's Stop, with messages queued behind it", true);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final kv DM(dm dmVar, jc jcVar, kt ktVar) {
        Object objPrevious;
        boolean z;
        p83.j jVarC9 = jcVar.B.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            f88.kw kwVar = (f88.kw) objPrevious;
            if ((kwVar instanceof kv) && ((kv) kwVar).J) {
                break;
            }
        }
        kv kvVar = objPrevious instanceof kv ? (kv) objPrevious : null;
        if (kvVar == null) {
            return null;
        }
        String str = kvVar.B;
        boolean zEquals = str != null ? str.equals(ktVar.CG.B) : false;
        Long l = kvVar.G;
        if (l != null) {
            d87.t tVarQ = dmVar.L2.Q(l.longValue());
            z = (tVarQ != null ? tVarQ.H() : null) == null;
        }
        if (zEquals && z) {
            return kvVar;
        }
        return null;
    }

    public static final void DN(bf bfVar) {
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        bfVar.B();
        long j = bfVar.F.B;
        kt ktVarDW = jcVar.B.DW();
        b8.D(jcVar, lp.CH, j, ktVarDW != null ? ktVarDW.CG.B : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean DP(jc jcVar, long j) {
        Object objPrevious;
        l lVar;
        Long l;
        p83.j jVarC9 = jcVar.B.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            f88.kw kwVar = (f88.kw) objPrevious;
            if ((kwVar instanceof kv) && (l = ((kv) kwVar).G) != null && l.longValue() == j) {
                break;
            }
        }
        kv kvVar = (kv) objPrevious;
        if (kvVar == null) {
            return false;
        }
        if (!p70.q.H(kvVar.M, f88.kq.CH)) {
            String str = kvVar.B;
            if (str == null) {
                return false;
            }
            dx dxVarC1 = jcVar.B.C1();
            k3 k3Var = null;
            if (dxVarC1 != null && (lVar = dxVarC1.B) != null) {
                k3Var = (k3) fq.H(lVar, str);
            }
            if (k3Var == null || !p70.q.H(k3Var.C(), "user_canceled")) {
                return false;
            }
        }
        return true;
    }

    public static final s DQ(ch6 ch6Var) {
        dc8 dc8Var = ch6Var.KG;
        d46 d46Var = ch6Var.CL;
        if (d46Var != null) {
            return d46Var.R() == bw8.CK ? s.CL : s.CK;
        }
        if (ch6Var.CM != null) {
            return s.CM;
        }
        if (ch6Var.CN != null) {
            return s.K0;
        }
        if (ch6Var.JZ != null) {
            return s.CN;
        }
        if (ch6Var.JX != null) {
            return s.CP;
        }
        if (ch6Var.K4 != null) {
            return s.JX;
        }
        if (ch6Var.CP != null) {
            return s.JZ;
        }
        if (ch6Var.K0 != null) {
            return s.K1;
        }
        if (ch6Var.K1 != null) {
            return s.K2;
        }
        if (ch6Var.K5 != null) {
            return s.K3;
        }
        if (ch6Var.K9 != null) {
            return s.K4;
        }
        if (ch6Var.KB != null || ch6Var.KH != null) {
            return s.KB;
        }
        if (ch6Var.KF != null) {
            return s.K5;
        }
        if (ch6Var.KJ != null) {
            return s.K6;
        }
        if (ch6Var.KC != null) {
            return s.KC;
        }
        if (ch6Var.KD != null) {
            return s.K7;
        }
        if (ch6Var.K6 != null) {
            return s.K8;
        }
        if (ch6Var.K7 != null) {
            return s.K9;
        }
        if ((dc8Var != null ? dc8Var.M() : null) != null) {
            return s.KF;
        }
        if (dc8Var != null) {
            return s.KD;
        }
        return null;
    }

    public static final d87.t DR(b4 b4Var, ch6 ch6Var) {
        cc0 cc0VarN;
        d87.t tVarQ;
        d87.t tVarQ2;
        h hVar = ch6Var.CK;
        if (hVar == null || (cc0VarN = hVar.N()) == null || (tVarQ = b4Var.Q(cc0VarN.F())) == null) {
            return null;
        }
        Long lR = tVarQ.R();
        return (lR == null || (tVarQ2 = b4Var.Q(lR.longValue())) == null) ? tVarQ : tVarQ2;
    }

    public static final d6 DS(com.anthropic.claude.api.errors.b bVar, String str, bn0 bn0Var, BardError.Terminal terminal) {
        cw cqVar;
        if (bVar == null) {
            if (str.length() <= 0) {
                str = null;
            }
            bVar = null;
            if (str != null) {
                w wVar = v.B;
                bVar = v.K(str, bn0Var, null);
            }
            if (bVar == null) {
                bVar = null;
                if (terminal != null) {
                    w wVar2 = v.B;
                    bVar = v.B(terminal);
                }
            }
        }
        if (bVar != null) {
            cqVar = new ct(bVar, false, 14);
        } else if (terminal != null) {
            w wVar3 = v.B;
            cqVar = v.BK(terminal, v.B(terminal));
        } else {
            cqVar = new cq(new HubConversationStatusException(30, null, "conversation entered error state", null, false), null, null, null, 14);
        }
        return new d6(cqVar, bn0Var == bn0.K9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final kt DT(jc jcVar, tp tpVar) {
        Object objPrevious;
        p83.j jVarC9 = jcVar.B.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            f88.kw kwVar = (f88.kw) objPrevious;
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                if (ktVar.KB.isOpen() && p70.q.H(ktVar.CG.B, tpVar.C)) {
                    break;
                }
            }
        }
        if (objPrevious instanceof kt) {
            return (kt) objPrevious;
        }
        return null;
    }

    public static final boolean DV(dm dmVar, jc jcVar, tp tpVar) {
        String strF;
        kt ktVarDT = DT(jcVar, tpVar);
        if (ktVarDT != null) {
            return ktVarDT.KB.XT() || ((strF = ktVarDT.F()) != null && C6(dmVar, new d5(strF).B));
        }
        return false;
    }

    public static final boolean DW(dm dmVar, jc jcVar) {
        Long l;
        d87.t tVarQ;
        String str;
        kt ktVarDW = jcVar.B.DW();
        if (ktVarDW == null || (l = ktVarDW.CK) == null || (tVarQ = dmVar.L2.Q(l.longValue())) == null) {
            return false;
        }
        if (tVarQ.H() != null || tVarQ.Z()) {
            tVarQ = null;
        }
        if (tVarQ == null || (str = jcVar.FL().J) == null || DC(dmVar, jcVar, tVarQ.W())) {
            return false;
        }
        List listC = jcVar.BL().C();
        if (listC != null && listC.isEmpty()) {
            return true;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            if (p70.q.H(((k3) it.next()).B, str)) {
                return false;
            }
        }
        return true;
    }

    public static final void DX(jc jcVar, String str, p69.g gVar) {
        Object next;
        g04.f fVar = jcVar.B;
        Iterator it = fVar.BC().entrySet().iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            if (!((tp) entry.getValue()).J() && p70.q.H(((tp) entry.getValue()).C, str)) {
                break;
            }
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 == null) {
            return;
        }
        jcVar.B3(fVar.BC().BB(entry2.getKey(), gVar.invoke(entry2.getValue())));
    }

    public static final d27.b DZ(HubMutationRejectedException hubMutationRejectedException) {
        w wVar = v.B;
        com.anthropic.claude.api.errors.b bVarB7 = v.B7(hubMutationRejectedException.B());
        if (!c98.n.C(bVarB7)) {
            bVarB7 = null;
        }
        if (bVarB7 != null) {
            return new d27.b(0, bVarB7, (p80.j) null, 12);
        }
        return null;
    }

    public static /* synthetic */ d4 F(Throwable th, String str, boolean z, boolean z8, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z8 = false;
        }
        return D(th, str, z, z8);
    }

    public static final boolean F0(b4 b4Var, d87.t tVar, kt ktVar) {
        Long l = ktVar.CK;
        if (l == null) {
            return false;
        }
        if (l.longValue() <= tVar.W()) {
            l = null;
        }
        if (l == null) {
            return false;
        }
        ArrayList arrayListB3 = b4Var.B3(tVar.W(), l.longValue());
        if (arrayListB3.isEmpty()) {
            return true;
        }
        int size = arrayListB3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB3.get(i);
            i++;
            if (((ln) obj).JX != null) {
                return false;
            }
        }
        return true;
    }

    public static final void F1(dm dmVar, bf bfVar, long j) {
        List listC0 = t.C0(new d87.t[]{dmVar.L2.Q(j), dmVar.L2.Z(j)});
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listC0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (((d87.t) obj).H() == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(b3.B5(arrayList, 10));
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList.get(i24);
            i24++;
            arrayList3.add(Long.valueOf(((d87.t) obj2).W()));
        }
        if (!arrayList3.isEmpty()) {
            bfVar.D(new gv(arrayList3));
        }
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        bj bjVarFJ = jcVar.FJ();
        if (bjVarFJ == null || bjVarFJ.B != j) {
            return;
        }
        bfVar.B();
        jcVar.F5.setValue(null);
        p90.b0 b0Var = dmVar.MG;
        if (b0Var != null) {
            b0Var.C5(Boolean.FALSE);
        }
    }

    public static final void F2(dm dmVar, bf bfVar, kv kvVar) {
        Long l = kvVar.G;
        if (l != null) {
            long jLongValue = l.longValue();
            F1(dmVar, bfVar, jLongValue);
            dmVar.M2.add(Long.valueOf(jLongValue));
            CM(dmVar, bfVar, dmVar.L2.B(jLongValue, new SendWithdrawnByStop()));
        }
        bfVar.B();
        g04.h hVar = (g04.h) bfVar.C;
        b8.BH(hVar, kp.CH, kvVar.D);
        bfVar.B();
        b8.BQ(hVar, kvVar.D);
        dmVar.D8(kvVar.D);
    }

    public static boolean F3(dm dmVar, bf bfVar, long j, Throwable th, int i) {
        kv kvVarDM;
        boolean z = (i & 4) == 0;
        if ((i & 8) != 0) {
            th = null;
        }
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        kt ktVarDW = jcVar.B.DW();
        if (ktVarDW == null) {
            return false;
        }
        Long l = ktVarDW.CK;
        if (l == null || l.longValue() != j) {
            ktVarDW = null;
        }
        if (ktVarDW == null || (kvVarDM = DM(dmVar, jcVar, ktVarDW)) == null || !DK(dmVar, jcVar, ktVarDW)) {
            return false;
        }
        F4(dmVar, bfVar, ktVarDW, kvVarDM, z, th);
        return true;
    }

    public static final void F4(dm dmVar, bf bfVar, kt ktVar, kv kvVar, boolean z, Throwable th) {
        tp tpVar;
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        Long l = ktVar.CK;
        if (l == null) {
            p99.d.Q("Required value was null.");
            return;
        }
        long jLongValue = l.longValue();
        if (kvVar != null) {
            dmVar.FZ(bfVar, kvVar.D);
            BX(dmVar, jcVar, ktVar, kvVar.F);
        }
        if (z) {
            if (kvVar != null) {
                F2(dmVar, bfVar, kvVar);
            }
            BM(dmVar, bfVar, jLongValue, DL(dmVar, jcVar, jLongValue), kvVar != null);
            return;
        }
        F1(dmVar, bfVar, jLongValue);
        if (kvVar != null) {
            F2(dmVar, bfVar, kvVar);
        }
        boolean zContains = dmVar.MD.contains(Long.valueOf(jLongValue));
        Throwable sendWithdrawnByStop = new SendWithdrawnByStop();
        boolean z8 = false;
        B2(dmVar, bfVar, jLongValue, sendWithdrawnByStop, false, null, F(sendWithdrawnByStop, ktVar.D(), zContains, false, 8));
        if (!jcVar.FL().N && (tpVar = (tp) fq.H(jcVar.B.BC(), ktVar.CG.B)) != null && b8.T(tpVar)) {
            z8 = true;
        }
        if (z8) {
            if (th != null) {
                sendWithdrawnByStop = th;
            }
            BK(dmVar, bfVar, jLongValue, sendWithdrawnByStop);
        }
        if (z8 && zContains) {
            bfVar.B();
            jcVar.DQ.setValue(Boolean.TRUE);
            bfVar.B();
            jcVar.DR.setValue(Boolean.FALSE);
            bfVar.D(new f9(true));
        }
        dmVar.F9("hub send withdrawn by the user's stop", new b2("version", Long.valueOf(jLongValue)), new b2("maybe_on_server", Boolean.valueOf(zContains)), new b2("with_queued_stop", Boolean.valueOf(kvVar != null)));
    }

    public static /* synthetic */ void F5(dm dmVar, bf bfVar, kt ktVar, kv kvVar, boolean z, Throwable th, int i) {
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            th = null;
        }
        F4(dmVar, bfVar, ktVar, kvVar, z, th);
    }

    public static final c68 F6(dm dmVar, String str) {
        c68 c68VarB3 = f76.bj.B3(dmVar, str);
        if (c68VarB3 == null) {
            return null;
        }
        if (!b5.V(c68VarB3) && c68VarB3.BB() != c67.CJ) {
            return null;
        }
        cn2 cn2VarB7 = c68VarB3.B7();
        if (!(cn2VarB7 != null ? p70.q.H(cn2VarB7.L(), Boolean.TRUE) : false) || f76.bj.B9(dmVar, str)) {
            return null;
        }
        c68 c68VarB9 = dmVar.LM.B9(str);
        if (c68VarB9 == null || !d88.f.K(c68VarB9)) {
            return c68VarB3;
        }
        return null;
    }

    public static final ln F7(ln lnVar) {
        ln lnVarL = ln.L(lnVar, null, null, 33553919);
        if (lnVarL.equals(new ln(null, null, null, null, null, null, null, 33554431))) {
            return null;
        }
        return lnVarL;
    }

    public static final d46 F8(dm dmVar, d46 d46Var, long j) {
        j4.t tVar = dmVar.L2.H.CJ;
        if (!tVar.CF.isEmpty()) {
            Object it = tVar.iterator();
            while (((j4.bb) it).hasNext()) {
                d87.t tVar2 = (d87.t) ((j4.b9) it).next();
                if (tVar2.W() > j && (tVar2.B1() || (tVar2.P() instanceof d87.w))) {
                    if (tVar2.G().N() instanceof d87.g) {
                        return d46.L(d46Var, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65, Integer.MAX_VALUE);
                    }
                }
            }
        }
        return d46Var;
    }

    public static final d27.b F9(Throwable th) {
        com.anthropic.claude.api.errors.b bVarB;
        w wVar = v.B;
        if (!v.B4(th)) {
            th = null;
        }
        if (th != null && (bVarB = v.B(th)) != null) {
            if (bVarB.B7() == null || c98.n.D(bVarB) == null) {
                bVarB = null;
            }
            if (bVarB != null) {
                return new d27.b(0, bVarB, (p80.j) null, 12);
            }
        }
        return null;
    }

    public static final h G(dm dmVar, cc0 cc0Var, d46 d46Var, boolean z) {
        f78.g gVar = dmVar.CF;
        String str = gVar.C;
        g1 g1VarQ = Q(dmVar, d46Var, z);
        boolean z8 = false;
        if (gVar.D && !dmVar.DL()) {
            z8 = true;
        }
        return new h(cc0Var, str, g1VarQ, z8, 66846652);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0209  */
    /* JADX WARN: Code duplicated, block: B:86:0x016c  */
    public static final void H(dm dmVar, bf bfVar) {
        boolean zH;
        boolean z;
        f1 f1Var;
        f1 f1Var2;
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        p83.j jVarC9 = jcVar.B.C9();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarC9) {
            if (obj instanceof kt) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            kt ktVar = (kt) obj2;
            String strF = ktVar.F();
            k3 k3Var = ktVar.CF;
            k3 k3Var2 = ktVar.CG;
            if (strF != null) {
                c68 c68VarB3 = f76.bj.B3(dmVar, strF);
                if (ktVar.G()) {
                    if ((c68VarB3 != null ? c68VarB3.BB() : null) == c67.CJ) {
                        f89.p.BN(jcVar, k3Var2.B);
                    } else if (c68VarB3 != null && b5.V(c68VarB3)) {
                        BB(dmVar, bfVar, F(CF(c68VarB3), k3Var != null ? k3Var.B : null, false, true, 4), k3Var2.B);
                    }
                } else if (ktVar.K0 && p70.q.H(ktVar.KB, lv.CH)) {
                    if (c68VarB3 != null && b5.V(c68VarB3)) {
                        BB(dmVar, bfVar, F(CF(c68VarB3), k3Var != null ? k3Var.B : null, false, true, 4), k3Var2.B);
                    } else if (c68VarB3 == null && jcVar.D7() == f69.w.CH) {
                        f89.p.BM(jcVar, k3Var2.B);
                    }
                }
            }
        }
        String str = jcVar.FL().C;
        p83.j jVarC10 = jcVar.B.C9();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : jVarC10) {
            if (obj3 instanceof kt) {
                arrayList2.add(obj3);
            }
        }
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj4 = arrayList2.get(i24);
            i24++;
            kt ktVar2 = (kt) obj4;
            String strF2 = ktVar2.F();
            Long l = ktVar2.CK;
            boolean z8 = ktVar2.K9;
            k3 k3Var3 = ktVar2.CG;
            m0 m0Var = ktVar2.KB;
            if (strF2 != null && m0Var.XP()) {
                c68 c68VarB4 = f76.bj.B3(dmVar, strF2);
                boolean z10 = false;
                if (m0Var.XT() && ((c68VarB4 != null && d88.f.K(c68VarB4)) || f76.bj.B6(dmVar, k3Var3.B) || p70.q.H(str, k3Var3.B))) {
                    z10 = true;
                }
                if (!z10) {
                    if (z8) {
                        zH = false;
                    } else if ((c68VarB4 != null ? c68VarB4.BB() : null) != c67.CJ) {
                        zH = false;
                    } else {
                        k0 k0VarFL = jcVar.FL();
                        String str2 = k0VarFL.B8;
                        if (str2 == null || ((f1Var2 = k0VarFL.F) != null && f1Var2.W)) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            zH = C9(dmVar, p52.v.B1(str2), strF2, k3Var3.B);
                        } else {
                            cn2 cn2VarB7 = c68VarB4.B7();
                            if (cn2VarB7 != null) {
                                zH = p70.q.H(cn2VarB7.P(), Boolean.TRUE);
                            } else {
                                zH = false;
                            }
                        }
                    }
                    if (!zH) {
                        boolean z11 = (c68VarB4 != null ? c68VarB4.BB() : null) == c67.CJ;
                        if ((m0Var.equals(lw.CH) && DB(dmVar, ktVar2)) || z11) {
                            boolean z12 = BF(jcVar.FL().B) && ((f1Var = jcVar.FL().F) == null || !f1Var.W);
                            if (m0Var.equals(lx.CH) && !z8) {
                                dmVar.F9("hub send from idle chat queued by server", new b2("version", l), new b2("behindAnotherTurn", Boolean.valueOf(z12)));
                            } else if (m0Var.XT() && !z8 && z12) {
                                dmVar.F9("hub queued send from idle chat now waits behind another turn", new b2("version", l));
                            }
                            String str3 = k3Var3.B;
                            String strS = z11 ? b5.S(c68VarB4) : null;
                            Integer numR = z11 ? b5.R(c68VarB4) : null;
                            if (z11) {
                                cn2 cn2VarB8 = c68VarB4.B7();
                                z = cn2VarB8 != null ? p70.q.H(cn2VarB8.L(), Boolean.TRUE) : false;
                            }
                            f89.p.BQ(jcVar, str3, strS, numR, z, z12, z11);
                        }
                        C5(dmVar, bfVar, ktVar2, c68VarB4);
                    }
                }
                if (m0Var.XT() && !z10) {
                    dmVar.F9("hub queued send from idle chat no longer held by server", new b2("version", l));
                }
                String str4 = k3Var3.B;
                bfVar.B();
                f89.p.BT(jcVar, str4, bfVar.F);
                C5(dmVar, bfVar, ktVar2, c68VarB4);
            }
        }
    }

    public static final void J(bf bfVar, d87.t tVar) {
        q qVarG;
        d87.b3 b3VarM;
        if (tVar == null || (qVarG = tVar.G()) == null || (b3VarM = qVarG.M()) == null) {
            return;
        }
        bfVar.D(new f62.dq(new dl(b3VarM.B39(), b3VarM.B38(), 0)));
    }

    public static final void K(bf bfVar, HubMutationRejectedException hubMutationRejectedException) {
        d27.b bVarDZ = DZ(hubMutationRejectedException);
        if (bVarDZ != null) {
            bfVar.D(new f62.dq(new dk(bVarDZ)));
        }
    }

    public static final boolean L(dm dmVar, long j, String str) {
        List<d87.t> listS = dmVar.L2.S(j);
        if (listS.isEmpty()) {
            return false;
        }
        for (d87.t tVar : listS) {
            if (tVar.J() && tVar.M() == s.K0) {
                p pVarC = tVar.G().C();
                if (p70.q.H(pVarC != null ? pVarC.getId() : null, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x00a8, TRY_LEAVE, TryCatch #4 {all -> 0x00a8, blocks: (B:32:0x0096, B:34:0x009a, B:39:0x00ab), top: B:78:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ab A[Catch: all -> 0x00a8, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00a8, blocks: (B:32:0x0096, B:34:0x009a, B:39:0x00ab), top: B:78:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7 A[Catch: all -> 0x0141, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0141, blocks: (B:41:0x00c7, B:45:0x00d7), top: B:70:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa A[Catch: all -> 0x00ff, TryCatch #7 {all -> 0x00ff, blocks: (B:47:0x00f5, B:49:0x00fa, B:54:0x0104, B:56:0x010d), top: B:83:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0104 A[Catch: all -> 0x00ff, TryCatch #7 {all -> 0x00ff, blocks: (B:47:0x00f5, B:49:0x00fa, B:54:0x0104, B:56:0x010d), top: B:83:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x010d A[Catch: all -> 0x00ff, TRY_LEAVE, TryCatch #7 {all -> 0x00ff, blocks: (B:47:0x00f5, B:49:0x00fa, B:54:0x0104, B:56:0x010d), top: B:83:0x00f5 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7 A[EXC_TOP_SPLITTER, PHI: r2 r3 r4 r6 r9 r10 r12 r13
      0x00c7: PHI (r2v3 boolean) = (r2v1 boolean), (r2v9 boolean) binds: [B:40:0x00c5, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r3v5 java.lang.Object) = (r3v3 java.lang.Object), (r3v0 java.lang.Object) binds: [B:40:0x00c5, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r4v2 boolean) = (r4v1 boolean), (r4v5 boolean) binds: [B:40:0x00c5, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r6v2 long) = (r6v1 long), (r6v5 long) binds: [B:40:0x00c5, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r9v2 p70.b7) = (r9v1 p70.b7), (r9v9 p70.b7) binds: [B:40:0x00c5, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r10v2 ??) = (r10v19 ??), (r10v20 ??) binds: [B:40:0x00c5, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r12v2 f62.dm) = (r12v1 f62.dm), (r12v9 f62.dm) binds: [B:40:0x00c5, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r13v2 long) = (r13v1 long), (r13v5 long) binds: [B:40:0x00c5, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f5 A[EXC_TOP_SPLITTER, PHI: r2 r3 r4 r6 r9 r10 r12 r13
      0x00f5: PHI (r2v5 boolean) = (r2v3 boolean), (r2v10 boolean) binds: [B:46:0x00f3, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r3v9 java.lang.Object) = (r3v8 java.lang.Object), (r3v0 java.lang.Object) binds: [B:46:0x00f3, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r4v3 boolean) = (r4v2 boolean), (r4v6 boolean) binds: [B:46:0x00f3, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r6v3 long) = (r6v2 long), (r6v6 long) binds: [B:46:0x00f3, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r9v3 p70.b7) = (r9v2 p70.b7), (r9v10 p70.b7) binds: [B:46:0x00f3, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r10v3 ??) = (r10v17 ??), (r10v18 ??) binds: [B:46:0x00f3, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r12v3 f62.dm) = (r12v2 f62.dm), (r12v10 f62.dm) binds: [B:46:0x00f3, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r13v3 long) = (r13v2 long), (r13v6 long) binds: [B:46:0x00f3, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0125, code lost:
    
        if (r3 == r5) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v0, types: [p90.b0, p90.z] */
    /* JADX WARN: Type inference failed for: r10v1, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r10v10, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r10v11, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v3, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r10v4, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r10v9, types: [p90.z] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object M(final f62.dm r12, long r13, boolean r15, boolean r16, long r17, f73.n r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.sends.b.M(f62.dm, long, boolean, boolean, long, f73.n):java.lang.Object");
    }

    public static Object N(dm dmVar, long j, long j30, p58.f fVar, int i) {
        boolean z = (i & 2) == 0;
        boolean z8 = (i & 4) == 0;
        if ((i & 8) != 0) {
            j30 = BG(dmVar);
        }
        return M(dmVar, j, z, z8, j30, new f73.n(fVar));
    }

    public static final void P(p70.b7 b7Var, dm dmVar, p90.z zVar, bf bfVar) {
        db dbVar = bfVar.C;
        if (b7Var.CF != null) {
            bfVar.B();
            jc jcVar = (jc) dbVar;
            if (p70.q.H(jcVar.FJ(), b7Var.CF)) {
                bfVar.B();
                jcVar.F5.setValue(null);
            }
        }
        if (dmVar.MG == zVar) {
            dmVar.MG = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    public static final g1 Q(dm dmVar, d46 d46Var, boolean z) {
        boolean z8;
        k0 k0VarFL;
        f1 f1Var;
        if (d46Var == null || !d46Var.B2()) {
            f1 f1VarM = dmVar.DB().M();
            boolean z10 = z;
            if (f1VarM != null) {
                z10 = !f1VarM.B;
            }
            z8 = z10;
        }
        boolean z11 = dmVar.K4;
        g1 g1Var = dmVar.KN;
        h3 h3Var = dmVar.CJ;
        boolean z12 = false;
        if (z11 && z8 && ((Boolean) dm.F5(Boolean.FALSE, "hub_connector_setup_card_threw", "hub: DrawsConnectorSetupCard.now() threw, so this action declares no setup card", h3Var.BR)).booleanValue()) {
            z12 = true;
        }
        boolean z13 = false;
        if (z11 && z8 && ((Boolean) dm.F5(Boolean.FALSE, "hub_guided_steps_offer_threw", "hub: DrawsGuidedStepsOffer.now() threw, so this action declares no offer card", h3Var.BS)).booleanValue()) {
            z13 = true;
        }
        boolean z14 = false;
        if (z8 && !gz.J(dmVar.DB()) && (z || (((f1Var = (k0VarFL = dmVar.DB().FL()).K) != null && !f1Var.B && k0VarFL.J != null) || DG(dmVar.DB())))) {
            z14 = true;
        }
        boolean z15 = false;
        if (z11 && z14 && ((Boolean) dm.F5(Boolean.FALSE, "hub_review_item_card_threw", "hub: DrawsReviewItemCard.now() threw, so this action declares no review item card", h3Var.BT)).booleanValue()) {
            z15 = true;
        }
        boolean z16 = false;
        if (z8 && g1Var.KF && ((Boolean) dm.F5(Boolean.FALSE, "hub_map_from_place_ids_threw", "hub: DrawsMapsFromPlaceIds.now() threw, so this action declares no map from place ids", h3Var.BV)).booleanValue()) {
            z16 = true;
        }
        boolean z17 = false;
        if (g1Var.LZ && ((Boolean) dm.F5(Boolean.FALSE, "hub_dashboard_card_threw", "hub: DrawsDashboardCard.now() threw, so this action declares no dashboard card", h3Var.BW)).booleanValue()) {
            z17 = true;
        }
        cb cbVar = dmVar.K6;
        p52.bc_ bc_Var = p52.bc_.CF;
        Set set = (Set) dm.F5(bc_Var, "hub_flagged_cards_threw", "hub: reading a card's flag threw, so this action declares no flagged card", cbVar);
        Set set2 = (Set) dm.F5(bc_Var, "hub_flagged_cards_threw", "hub: reading a card's flag threw, so this action asks for no card part by part", h3Var.C4);
        g1 g1Var2 = f78.r.B;
        boolean z18 = false;
        if (g1Var.L0 && set.contains(k16.s.QUIZ)) {
            z18 = true;
        }
        boolean z19 = false;
        if (g1Var.L1 && set.contains(k16.s.TRANSLATION)) {
            z19 = true;
        }
        boolean z20 = false;
        if (g1Var.L2 && set.contains(k16.s.LINK_PREVIEW)) {
            z20 = true;
        }
        boolean z21 = false;
        if (g1Var.LX && set.contains(k16.s.IMAGE_ANNOTATION)) {
            z21 = true;
        }
        boolean z22 = false;
        if (g1Var.L3 && set.contains(k16.s.ITINERARY)) {
            z22 = true;
        }
        boolean z23 = false;
        if (g1Var.L4 && set.contains(k16.s.COMPARISON_CARD)) {
            z23 = true;
        }
        boolean z24 = false;
        if (g1Var.L5 && set.contains(k16.s.FEATURED_CARD)) {
            z24 = true;
        }
        boolean z25 = false;
        if (g1Var.L6 && set.contains(k16.s.PRODUCT_CAROUSEL)) {
            z25 = true;
        }
        return g1.L(f78.r.B(g1.L(g1Var, false, false, z12, false, false, z15, z16, false, false, false, false, z18, z19, z20, z22, z23, z24, z25, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, z21, z17, z13, false, false, false, false, false, null, null, false, null, -1075871745, -532676609, -218103809, 2097151), p52.b2.C6(dmVar.KM, set2)), false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, z13, false, false, false, false, null, null, false, null, -1, -1, -536870913, 2097151);
    }

    public static final r R(Throwable th) {
        return p78.t.C8(p78.t.BZ(th, new x((byte) 23)), 100);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:43:0x0147  */
    /* JADX WARN: Code duplicated, block: B:44:0x014c  */
    /* JADX WARN: Code duplicated, block: B:47:0x015e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0176  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0124, code lost:
    
        if (r15.G(r8, r20) == r13) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object S(f62.dm r14, c61.ch6 r15, d87.s r16, f88.jm r17, long r18, f73.p r20) {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.sends.b.S(f62.dm, c61.ch6, d87.s, f88.jm, long, f73.p):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:102:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f6 A[PHI: r7 r9 r11 r12
      0x01f6: PHI (r7v12 long) = (r7v6 long), (r7v10 long), (r7v17 long) binds: [B:121:0x0261, B:107:0x01f4, B:114:0x0228] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r9v11 int) = (r9v5 int), (r9v9 int), (r9v16 int) binds: [B:121:0x0261, B:107:0x01f4, B:114:0x0228] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r11v11 f62.dm) = (r11v5 f62.dm), (r11v9 f62.dm), (r11v16 f62.dm) binds: [B:121:0x0261, B:107:0x01f4, B:114:0x0228] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r12v12 c61.ch6) = (r12v6 c61.ch6), (r12v10 c61.ch6), (r12v17 c61.ch6) binds: [B:121:0x0261, B:107:0x01f4, B:114:0x0228] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:109:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:111:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:116:0x022b  */
    /* JADX WARN: Code duplicated, block: B:118:0x023b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0267 A[PHI: r7 r9 r11 r12
      0x0267: PHI (r7v14 long) = (r7v4 long), (r7v15 long) binds: [B:86:0x0177, B:124:0x0265] A[DONT_GENERATE, DONT_INLINE]
      0x0267: PHI (r9v13 int) = (r9v3 int), (r9v14 int) binds: [B:86:0x0177, B:124:0x0265] A[DONT_GENERATE, DONT_INLINE]
      0x0267: PHI (r11v13 f62.dm) = (r11v3 f62.dm), (r11v14 f62.dm) binds: [B:86:0x0177, B:124:0x0265] A[DONT_GENERATE, DONT_INLINE]
      0x0267: PHI (r12v14 c61.ch6) = (r12v4 c61.ch6), (r12v15 c61.ch6) binds: [B:86:0x0177, B:124:0x0265] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:127:0x026a  */
    /* JADX WARN: Code duplicated, block: B:136:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x0110 A[PHI: r2 r3 r4 r5 r11 r12 r14
      0x0110: PHI (r2v1 d87.s) = (r2v0 d87.s), (r2v2 d87.s) binds: [B:62:0x010e, B:10:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r3v3 f88.jm) = (r3v2 f88.jm), (r3v4 f88.jm) binds: [B:62:0x010e, B:10:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r4v3 java.lang.Long) = (r4v1 java.lang.Long), (r4v4 java.lang.Long) binds: [B:62:0x010e, B:10:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r5v3 f88.jl) = (r5v1 f88.jl), (r5v4 f88.jl) binds: [B:62:0x010e, B:10:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r11v1 f62.dm) = (r11v0 f62.dm), (r11v2 f62.dm) binds: [B:62:0x010e, B:10:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r12v2 c61.ch6) = (r12v0 c61.ch6), (r12v3 c61.ch6) binds: [B:62:0x010e, B:10:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r14v1 java.util.List) = (r14v0 java.util.List), (r14v2 java.util.List) binds: [B:62:0x010e, B:10:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0116  */
    /* JADX WARN: Code duplicated, block: B:67:0x011c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0127  */
    /* JADX WARN: Code duplicated, block: B:75:0x012f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0139  */
    /* JADX WARN: Code duplicated, block: B:81:0x014c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0177 A[PHI: r2 r3 r4 r5 r7 r9 r11 r12
      0x0177: PHI (r2v3 d87.s) = (r2v1 d87.s), (r2v1 d87.s), (r2v1 d87.s), (r2v1 d87.s), (r2v4 d87.s) binds: [B:80:0x014a, B:82:0x014e, B:83:0x0150, B:85:0x0175, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r3v5 f88.jm) = (r3v3 f88.jm), (r3v3 f88.jm), (r3v3 f88.jm), (r3v3 f88.jm), (r3v10 f88.jm) binds: [B:80:0x014a, B:82:0x014e, B:83:0x0150, B:85:0x0175, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r4v5 java.lang.Long) = (r4v3 java.lang.Long), (r4v3 java.lang.Long), (r4v3 java.lang.Long), (r4v3 java.lang.Long), (r4v15 java.lang.Long) binds: [B:80:0x014a, B:82:0x014e, B:83:0x0150, B:85:0x0175, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r5v5 f88.jl) = (r5v3 f88.jl), (r5v3 f88.jl), (r5v3 f88.jl), (r5v3 f88.jl), (r5v8 f88.jl) binds: [B:80:0x014a, B:82:0x014e, B:83:0x0150, B:85:0x0175, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r7v4 long) = (r7v2 long), (r7v2 long), (r7v2 long), (r7v2 long), (r7v5 long) binds: [B:80:0x014a, B:82:0x014e, B:83:0x0150, B:85:0x0175, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r9v3 int) = (r9v1 int), (r9v1 int), (r9v1 int), (r9v1 int), (r9v4 int) binds: [B:80:0x014a, B:82:0x014e, B:83:0x0150, B:85:0x0175, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r11v3 f62.dm) = (r11v1 f62.dm), (r11v1 f62.dm), (r11v1 f62.dm), (r11v1 f62.dm), (r11v4 f62.dm) binds: [B:80:0x014a, B:82:0x014e, B:83:0x0150, B:85:0x0175, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0177: PHI (r12v4 c61.ch6) = (r12v2 c61.ch6), (r12v2 c61.ch6), (r12v2 c61.ch6), (r12v2 c61.ch6), (r12v5 c61.ch6) binds: [B:80:0x014a, B:82:0x014e, B:83:0x0150, B:85:0x0175, B:9:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0179  */
    /* JADX WARN: Code duplicated, block: B:89:0x0181  */
    /* JADX WARN: Code duplicated, block: B:91:0x0184 A[PHI: r7 r9 r11 r12
      0x0184: PHI (r7v16 long) = (r7v4 long), (r7v4 long), (r7v4 long), (r7v4 long), (r7v4 long), (r7v6 long), (r7v10 long), (r7v17 long) binds: [B:117:0x0239, B:90:0x0182, B:110:0x01fc, B:103:0x01cb, B:99:0x01bf, B:121:0x0261, B:107:0x01f4, B:114:0x0228] A[DONT_GENERATE, DONT_INLINE]
      0x0184: PHI (r9v15 int) = (r9v3 int), (r9v3 int), (r9v3 int), (r9v3 int), (r9v3 int), (r9v5 int), (r9v9 int), (r9v16 int) binds: [B:117:0x0239, B:90:0x0182, B:110:0x01fc, B:103:0x01cb, B:99:0x01bf, B:121:0x0261, B:107:0x01f4, B:114:0x0228] A[DONT_GENERATE, DONT_INLINE]
      0x0184: PHI (r11v15 f62.dm) = 
      (r11v3 f62.dm)
      (r11v3 f62.dm)
      (r11v3 f62.dm)
      (r11v3 f62.dm)
      (r11v3 f62.dm)
      (r11v5 f62.dm)
      (r11v9 f62.dm)
      (r11v16 f62.dm)
     binds: [B:117:0x0239, B:90:0x0182, B:110:0x01fc, B:103:0x01cb, B:99:0x01bf, B:121:0x0261, B:107:0x01f4, B:114:0x0228] A[DONT_GENERATE, DONT_INLINE]
      0x0184: PHI (r12v16 c61.ch6) = 
      (r12v4 c61.ch6)
      (r12v4 c61.ch6)
      (r12v4 c61.ch6)
      (r12v4 c61.ch6)
      (r12v4 c61.ch6)
      (r12v6 c61.ch6)
      (r12v10 c61.ch6)
      (r12v17 c61.ch6)
     binds: [B:117:0x0239, B:90:0x0182, B:110:0x01fc, B:103:0x01cb, B:99:0x01bf, B:121:0x0261, B:107:0x01f4, B:114:0x0228] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0187  */
    /* JADX WARN: Code duplicated, block: B:94:0x018d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0193  */
    /* JADX WARN: Code duplicated, block: B:99:0x01bf  */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01ec, code lost:
    
        if (r3 != r10) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0220, code lost:
    
        if (r3 != r10) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0259, code lost:
    
        if (r3 != r10) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x029c, code lost:
    
        if (r5.G(r4, r15) == r10) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b5, code lost:
    
        if (r3 != r10) goto L98;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0110, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object T(f62.dm r11, c61.ch6 r12, com.anthropic.claude.bardhub.BardError.Terminal r13, java.util.List r14, f73.q r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.sends.b.T(f62.dm, c61.ch6, com.anthropic.claude.bardhub.BardError$Terminal, java.util.List, f73.q):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0138 A[PHI: r8 r10 r12 r14
      0x0138: PHI (r8v9 long) = (r8v5 long), (r8v5 long), (r8v10 long) binds: [B:48:0x010a, B:50:0x010e, B:57:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r10v2 boolean) = (r10v0 boolean), (r10v0 boolean), (r10v3 boolean) binds: [B:48:0x010a, B:50:0x010e, B:57:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r12v8 f62.dm) = (r12v3 f62.dm), (r12v3 f62.dm), (r12v9 f62.dm) binds: [B:48:0x010a, B:50:0x010e, B:57:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0138: PHI (r14v5 f88.jm) = (r14v1 f88.jm), (r14v1 f88.jm), (r14v6 f88.jm) binds: [B:48:0x010a, B:50:0x010e, B:57:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0143 A[Catch: all -> 0x01a7, TRY_LEAVE, TryCatch #5 {all -> 0x01a7, blocks: (B:62:0x0139, B:64:0x0143, B:90:0x01ab, B:95:0x01c9), top: B:120:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0162 A[PHI: r8 r12 r14
      0x0162: PHI (r8v26 long) = (r8v17 long), (r8v22 long), (r8v27 long) binds: [B:68:0x0160, B:75:0x0184, B:79:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r12v30 f62.dm) = (r12v19 f62.dm), (r12v25 f62.dm), (r12v31 f62.dm) binds: [B:68:0x0160, B:75:0x0184, B:79:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r14v24 f88.jm) = (r14v16 f88.jm), (r14v19 f88.jm), (r14v25 f88.jm) binds: [B:68:0x0160, B:75:0x0184, B:79:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0186 A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #0 {all -> 0x01a1, blocks: (B:74:0x017e, B:76:0x0186), top: B:110:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:80:0x019f A[PHI: r8 r12 r14
      0x019f: PHI (r8v24 long) = (r8v17 long), (r8v27 long) binds: [B:67:0x015e, B:79:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x019f: PHI (r12v28 f62.dm) = (r12v19 f62.dm), (r12v31 f62.dm) binds: [B:67:0x015e, B:79:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x019f: PHI (r14v22 f88.jm) = (r14v16 f88.jm), (r14v25 f88.jm) binds: [B:67:0x015e, B:79:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ab A[Catch: all -> 0x01a7, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x01a7, blocks: (B:62:0x0139, B:64:0x0143, B:90:0x01ab, B:95:0x01c9), top: B:120:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01c9 A[Catch: all -> 0x01a7, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x01a7, blocks: (B:62:0x0139, B:64:0x0143, B:90:0x01ab, B:95:0x01c9), top: B:120:0x0139 }] */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0126, code lost:
    
        if (r6 != r11) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0156, code lost:
    
        if (r6 != r11) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0199, code lost:
    
        if (r6 != r11) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c0, code lost:
    
        if (r6 != r11) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e0, code lost:
    
        if (r6 == r11) goto L112;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object V(f62.dm r12, c61.ch6 r13, f88.jm r14, f73.r r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.sends.b.V(f62.dm, c61.ch6, f88.jm, f73.r):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    public static final void W(dm dmVar, jc jcVar, Collection collection) {
        Object next;
        String str;
        ArrayList arrayListCG = CG(dmVar, jcVar);
        int size = arrayListCG.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListCG.get(i);
            i++;
            kt ktVar = (kt) ((p51.k) obj).CF;
            Long l = ktVar.CK;
            k3 k3Var = ktVar.CG;
            if (l != null) {
                long jLongValue = l.longValue();
                if (ktVar.KB.isOpen() && BV(dmVar, jLongValue)) {
                    String str2 = k3Var.B;
                    tp tpVar = (tp) fq.H(jcVar.B.BC(), str2);
                    Set set = tpVar != null ? tpVar.F : null;
                    if (set == null) {
                        set = p52.bc_.CF;
                    }
                    String strF = ktVar.F();
                    if (strF == null) {
                        str = null;
                    } else {
                        Iterator it = collection.iterator();
                        while (true) {
                            next = null;
                            if (!it.hasNext()) {
                                break;
                            }
                            next = it.next();
                            k3 k3Var2 = (k3) next;
                            boolean z = k3Var2.M;
                            String str3 = k3Var2.B;
                            if (!z) {
                                String str4 = k3Var2.C;
                                if ((str4 != null ? str4.equals(strF) : false) && k3Var2.D == d0.CG && !b5.X(k3Var2) && !p70.q.H(str3, k3Var.B) && !ss.B8(str3, set)) {
                                    break;
                                }
                            }
                        }
                        k3 k3Var3 = (k3) next;
                        if (k3Var3 != null) {
                            str = k3Var3.B;
                        } else {
                            str = null;
                        }
                    }
                    if (str != null) {
                        dmVar.L2.V(jLongValue, d87.w.CH);
                        String strCB = CB(str, collection);
                        f89.p.CR(jcVar, f88.kq.CH, str2);
                        jcVar.G5(null);
                        d5 d5Var = new d5(str);
                        if (p70.q.H(d5Var.B, strCB)) {
                            d5Var = null;
                        }
                        DX(jcVar, str2, new f72.bc_(strCB, d5Var != null ? d5Var.B : null, (byte) 3));
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void X(dm dmVar, bf bfVar, long j, String str, f73.v vVar) {
        f88.p pVar;
        Object objPrevious;
        Long l;
        d87.t tVarQ;
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        b2 b2Var = new b2("version", Long.valueOf(j));
        b2 b2VarBC = g04.b.BC("placeholder", str != null ? new g59.m(str) : null);
        b2 b2VarBC2 = g04.b.BC("evidence", g04.b.B1(vVar));
        k0 k0VarFL = jcVar.FL();
        g04.f fVar = jcVar.B;
        dmVar.F9("hub send ended with no reply", b2Var, b2VarBC, b2VarBC2, new b2("statedByBase", Boolean.valueOf(k0VarFL.B7)));
        b4 b4Var = dmVar.L2;
        b4Var.V(j, d87.w.CH);
        tp tpVar = (tp) fq.H(fVar.BC(), str);
        if (tpVar != null && (pVar = tpVar.B5) != null) {
            long jB38 = pVar.B38();
            p83.j jVarC9 = fVar.C9();
            ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
            while (true) {
                objPrevious = null;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                objPrevious = listIterator.previous();
                f88.kw kwVar = (f88.kw) objPrevious;
                if ((kwVar instanceof kv) && ((kv) kwVar).D == jB38) {
                    break;
                }
            }
            f88.kw kwVar2 = (f88.kw) objPrevious;
            bm bmVarV = null;
            if (kwVar2 != null && (l = ((kv) kwVar2).G) != null && (tVarQ = b4Var.Q(l.longValue())) != null) {
                bmVarV = tVarQ.V();
            }
            if (bmVarV != bm.CF) {
                b8.BQ(jcVar, pVar.B38());
                dmVar.F9("hub stop withdrawn: the turn ended with no reply", new b2("version", Long.valueOf(j)));
            }
        }
        k3 k3Var = (k3) fq.H(jcVar.BL().B, str);
        String str2 = k3Var != null ? k3Var.C : null;
        f89.p.CR(jcVar, f88.kq.CH, str);
        if (str2 != null) {
            f89.p.CL(jcVar, p52.v.B1(new d5(str)), new c68.cj(str2, (byte) 14));
        }
        DX(jcVar, str, new mp(vVar, (byte) 26));
        jcVar.G5(null);
    }

    public static final g1 Z(dm dmVar, g1 g1Var) {
        boolean z = false;
        if (dmVar.DB().B.N.B0() && dmVar.DL()) {
            z = true;
        }
        return g1.L(g1Var, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, null, z, null, -1, -1, -1, 1966079);
    }
}
