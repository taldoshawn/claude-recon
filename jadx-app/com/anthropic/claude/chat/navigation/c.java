package com.anthropic.claude.chat.navigation;

import b72.g;
import b79.bg;
import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.claude.usage.navigation.OpenedFromChatRing;
import com.anthropic.claude.usage.navigation.PlanUsage;
import com.anthropic.claude.usage.navigation.PlanUsageTransactions;
import com.anthropic.router.model.Destination;
import d00.dp;
import d37.bn;
import d37.k0;
import d50.bx;
import d54.b26;
import d54.b54;
import d54.bd6;
import d54.bd7;
import d54.cd;
import d54.dl;
import d54.gf;
import d54.hh;
import d54.mt;
import d54.zh;
import d55.hb;
import d55.k;
import d72.n5;
import d72.nh;
import d74.bm;
import d89.ln;
import d98.b46;
import d98.b47;
import d98.b48;
import d98.b50;
import d98.b55;
import d98.b66;
import d98.b84;
import d98.b86;
import d98.b97;
import d98.bb9;
import d98.bm4;
import d98.bt1;
import d98.bt2;
import d98.bt3;
import d98.bt7;
import d98.cc9;
import d98.cp4;
import d98.cp5;
import d98.cq6;
import d98.cr4;
import d98.cs5;
import d98.cw;
import d98.d36;
import d98.dg3;
import d98.dk4;
import d98.dk5;
import d98.dk7;
import d98.fd;
import d98.ff;
import d98.gd;
import d98.gk;
import d98.gm;
import d98.mm;
import d98.q6;
import d98.q8;
import d98.sp;
import d98.sq;
import d98.tt;
import d98.vd;
import e32.dw;
import e32.fm;
import e32.fn;
import e36.dr;
import e4.cp;
import e50.br;
import e54.ck;
import e54.cz;
import e54.d1;
import e54.df;
import e58.b7;
import e58.b9;
import e58.bc_;
import e58.bd;
import e58.bh;
import e58.bl;
import e58.bq;
import e58.bs;
import e58.bw;
import e58.bz;
import e58.c0;
import e58.c1;
import e58.c2;
import e58.c3;
import e58.c5;
import e58.c8;
import e58.c9;
import e58.ch;
import e58.cm;
import e59.h;
import e89.c4;
import e89.lp;
import f04.bv;
import f09.bp;
import f09.cc;
import f16.ct;
import f16.f0;
import f60.fq;
import g16.b2;
import g74.b0;
import g74.b1;
import g74.p;
import g74.q;
import h64.n;
import h70.x;
import h9.bf;
import h9.c6;
import h9.dq;
import h9.l;
import h9.m;
import i50.dg;
import j6.w;
import j78.cf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import k26.bk;
import k32.dn;
import k32.f5;
import k51.ft;
import k56.h7;
import k58.b5;
import k58.bb;
import k58.cb;
import k58.cn;
import k58.d4;
import k58.d9;
import k58.dm;
import k73.dt;
import l04.b6;
import l04.c7;
import l04.d0;
import l04.d6;
import l04.d7;
import l04.db;
import l04.dc;
import l04.dd;
import l04.dj;
import l04.dk;
import org.chromium.net.R;
import p52.t;
import p52.v;
import p69.j;
import p70.b8;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final void B(bb bbVar, w wVar, boolean z, m mVar, int i, int i24) {
        j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(481379921);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(bbVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.L(wVar) ? 32 : 16;
        }
        int i100 = i24 & 2;
        if (i100 != 0) {
            i39 |= 384;
        } else if ((i & 384) == 0) {
            i39 |= bfVar.M(z) ? 256 : 128;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            if (i100 != 0) {
                z = false;
            }
            l04.bf bfVar2 = bbVar.C;
            if (bfVar2 == null) {
                p99.d.Q("The chat list was drawn with no navigation entry, as in an overlay or a detail placeholder. Draw it only from destination<AllChatsList> or destination<ChatListOnTop>.");
                return;
            }
            int i101 = bfVar2.CF;
            b55 b55Var = (b55) g17.b.C(b55.class, bfVar);
            bc_ bc_Var = (bc_) g17.b.C(bc_.class, bfVar);
            ct ctVar = (ct) g17.b.C(ct.class, bfVar);
            g20.b bVar = (g20.b) g17.b.C(g20.b.class, bfVar);
            h hVar = (h) g17.b.C(h.class, bfVar);
            dg3 dg3Var = (dg3) g17.b.C(dg3.class, bfVar);
            ln lnVar = (ln) g17.b.C(ln.class, bfVar);
            b1 b1Var = (b1) bfVar.Q(p.B);
            boolean zL = bfVar.L(hVar) | bfVar.L(dg3Var) | bfVar.L(lnVar) | bfVar.L(b1Var);
            Object objBV = bfVar.BV();
            Object obj = l.B;
            byte b = 0;
            if (zL || objBV == obj) {
                objBV = new cm(hVar, dg3Var, new c1(lnVar, b1Var, b));
                bfVar.CQ(objBV);
            }
            cm cmVar = (cm) objBV;
            bfVar.CD(1995838839);
            b2 b2VarB = g17.b.B(bfVar);
            boolean zL2 = bfVar.L(b2VarB);
            Object objBV2 = bfVar.BV();
            if (zL2 || objBV2 == obj) {
                objBV2 = b2VarB.H(cn.class);
                bfVar.CQ(objBV2);
            }
            List list = (List) objBV2;
            bfVar.Z(false);
            d55.h hVar2 = (d55.h) g17.b.C(d55.h.class, bfVar);
            Object obj2 = (k) g17.b.C(k.class, bfVar);
            Object obj3 = (cc) g17.b.C(cc.class, bfVar);
            x xVar = (x) g17.b.C(x.class, bfVar);
            b0 b0VarD = q.D(bfVar);
            int i102 = i39 & 14;
            boolean zJ = bb.J(bfVar);
            boolean zN = bfVar.N(bc_Var) | bfVar.M(zJ);
            Object objBV3 = bfVar.BV();
            if (zN || objBV3 == obj) {
                objBV3 = new g(bc_Var, zJ, (byte) 28);
                bfVar.CQ(objBV3);
            }
            p69.b bVar2 = (p69.b) objBV3;
            boolean z8 = bfVar.Q(k41.d.H) != null;
            p69.b bVar3 = (p69.b) bfVar.Q(d4.B);
            boolean zC0 = nh.C0(bbVar, AllChatsList.INSTANCE, bfVar, i102 | 48);
            c7 c7Var = (c7) g17.b.C(c7.class, bfVar);
            Object[] objArr = {obj2, list};
            boolean zN2 = bfVar.N(obj2) | bfVar.N(list);
            Object objBV4 = bfVar.BV();
            if (zN2 || objBV4 == obj) {
                objBV4 = new dr(obj2, list, (byte) 11);
                bfVar.CQ(objBV4);
            }
            br brVar = (br) dm.P(bbVar, objArr, br.D, (j) objBV4, bfVar, i102);
            c6 c6VarBS = h9.j.BS(brVar, bfVar);
            p69.b bVarK = h7.K(bfVar);
            obj2.getClass();
            bfVar.CD(1220728091);
            b54 b54Var = (b54) bfVar.Q(d54.b55.B);
            boolean zN3 = bfVar.N(b54Var);
            Object objBV5 = bfVar.BV();
            if (zN3 || objBV5 == obj) {
                objBV5 = new bd7(b54Var, (byte) 1);
                bfVar.CQ(objBV5);
            }
            p69.b bVar4 = (p69.b) objBV5;
            bfVar.Z(false);
            k41.c cVarC = bbVar.C(null, bfVar, (i39 << 3) & 112, 1);
            boolean zH = p70.q.H(d4.D(bbVar, bfVar, i102), c9.CH);
            bfVar.CD(-1800920662);
            boolean zBooleanValue = ((Boolean) bfVar.Q(b26.B)).booleanValue();
            bfVar.Z(false);
            bfVar.CD(-1250085702);
            p69.g gVarD = hVar2.D(bbVar, bfVar, i102);
            bfVar.Z(false);
            if (bVar.F().B()) {
                bfVar.CD(-97820307);
                boolean zJ2 = (i102 == 4) | bfVar.J(i101) | bfVar.N(bc_Var) | bfVar.N(hVar) | bfVar.N(hVar2) | bfVar.M(zJ) | bfVar.J(c7Var.ordinal());
                Object objBV6 = bfVar.BV();
                if (zJ2 || objBV6 == obj) {
                    objBV6 = new bw(bbVar, i101, bc_Var, hVar, hVar2, zJ, c7Var);
                    bfVar.CQ(objBV6);
                }
                jVar = (j) objBV6;
                bfVar.Z(false);
            } else {
                bfVar.CD(-97502123);
                bfVar.Z(false);
                jVar = null;
            }
            boolean zG = bb.G(bfVar);
            boolean zN4 = (i102 == 4) | bfVar.N(obj3) | bfVar.J(i101);
            Object objBV7 = bfVar.BV();
            if (zN4 || objBV7 == obj) {
                objBV7 = new k0((Object) bbVar, obj3, i101, (byte) 12);
                bfVar.CQ(objBV7);
            }
            p69.b bVar5 = (p69.b) objBV7;
            if (!z) {
                bVar5 = null;
            }
            boolean zN5 = (i102 == 4) | bfVar.N(lnVar) | bfVar.L(b1Var) | bfVar.N(b55Var) | bfVar.J(i101) | bfVar.N(bc_Var) | bfVar.N(hVar) | bfVar.L(bVarK) | bfVar.L(c6VarBS) | bfVar.M(z8) | bfVar.L(bVar2) | bfVar.L(cmVar);
            Object objBV8 = bfVar.BV();
            if (zN5 || objBV8 == obj) {
                objBV8 = new bz(bbVar, lnVar, b1Var, b55Var, i101, bc_Var, hVar, bVarK, z8, cmVar, c6VarBS, bVar2);
                bfVar.CQ(objBV8);
            }
            j jVar2 = (j) objBV8;
            boolean zN6 = (i102 == 4) | bfVar.N(list) | bfVar.N(hVar2) | bfVar.N(bc_Var) | bfVar.L(bVarK) | bfVar.J(i101) | bfVar.N(hVar) | bfVar.M(z8) | bfVar.N(ctVar) | bfVar.L(bVar3);
            Object objBV9 = bfVar.BV();
            if (zN6 || objBV9 == obj) {
                objBV9 = new c0(bbVar, i101, bc_Var, hVar, hVar2, ctVar, bVar3, list, bVarK, z8);
                bfVar.CQ(objBV9);
            }
            j jVar3 = (j) objBV9;
            boolean zL3 = bfVar.L(cmVar) | bfVar.N(xVar) | bfVar.N(b0VarD) | bfVar.N(b55Var) | (i102 == 4) | bfVar.J(i101) | bfVar.N(hVar) | bfVar.L(bVar4) | bfVar.N(bc_Var) | bfVar.L(bVar2);
            Object objBV10 = bfVar.BV();
            if (zL3 || objBV10 == obj) {
                objBV10 = new bs(xVar, b0VarD, bbVar, i101, hVar, bVar4, bc_Var, b55Var, bVar2, cmVar);
                bfVar.CQ(objBV10);
            }
            k41.c cVar = k41.c.J;
            bp.C(cVarC, zC0, jVar2, jVar3, (p69.b) objBV10, gVarD, wVar, jVar, zH, zJ, zBooleanValue, true, z, null, null, null, zG, brVar, bVar5, bfVar, (i39 << 15) & 3670016, (i39 & 896) | 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bd6((Object) bbVar, (Object) wVar, z, i, i24, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x01de  */
    /* JADX WARN: Code duplicated, block: B:148:0x021e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0441  */
    /* JADX WARN: Code duplicated, block: B:238:0x0540  */
    /* JADX WARN: Code duplicated, block: B:324:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:392:0x0a51  */
    /* JADX WARN: Code duplicated, block: B:407:0x0ada  */
    /* JADX WARN: Code duplicated, block: B:492:0x0d4d  */
    /* JADX WARN: Code duplicated, block: B:498:0x0d5f  */
    /* JADX WARN: Code duplicated, block: B:538:0x0e70  */
    /* JADX WARN: Code duplicated, block: B:578:0x0f44  */
    /* JADX WARN: Code duplicated, block: B:730:0x1348  */
    /* JADX WARN: Code duplicated, block: B:745:0x137d  */
    /* JADX WARN: Code duplicated, block: B:760:0x13b2  */
    /* JADX WARN: Code duplicated, block: B:833:0x151f  */
    public static final void C(final bb bbVar, final Chat chat, final w wVar, final mm mmVar, final p69.g gVar, final p69.k kVar, final gm gmVar, final p69.k kVar2, m mVar, final int i, final int i24) {
        boolean z;
        boolean z8;
        b86 b86Var;
        boolean z10;
        boolean z11;
        bm4 bm4Var;
        ff ffVar;
        mm mmVarS;
        cr4 cr4VarB;
        b48 b47Var;
        boolean z12;
        boolean zB;
        boolean zV;
        boolean z13;
        boolean zJ;
        boolean zBooleanValue;
        p69.b bVarH;
        boolean z14;
        boolean z15;
        boolean Z;
        boolean z16;
        p69.b bVar;
        String str;
        p69.g gVar2;
        j jVar;
        p69.b bVar2;
        p69.b bVar3;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        k41.c cVarF;
        dg dgVarF;
        String strB1;
        boolean zK;
        boolean z21;
        fq fqVarRC;
        String str2;
        gm gmVar2 = gmVar;
        p93.p pVar = bbVar.P;
        Object obj = bbVar.M;
        e58.bp bpVar = bbVar.L;
        b6 b6Var = bbVar.B;
        bf bfVar = (bf) mVar;
        bfVar.CG(-893969864);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(bbVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= (i & 64) == 0 ? bfVar.L(chat) : bfVar.N(chat) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.L(wVar) ? 256 : 128;
        }
        int i100 = i24 & 4;
        if (i100 != 0) {
            i39 |= 3072;
        } else if ((i & 3072) == 0) {
            i39 |= bfVar.L(mmVar) ? 2048 : 1024;
        }
        int i101 = i24 & 8;
        if (i101 != 0) {
            i39 |= 24576;
        } else if ((i & 24576) == 0) {
            i39 |= bfVar.N(gVar) ? 16384 : 8192;
        }
        int i102 = i24 & 16;
        if (i102 != 0) {
            i39 |= 196608;
        } else if ((196608 & i) == 0) {
            i39 |= bfVar.N(kVar) ? 131072 : 65536;
        }
        int i103 = i24 & 32;
        if (i103 != 0) {
            i39 |= 1572864;
        } else if ((1572864 & i) == 0) {
            i39 |= bfVar.L(gmVar) ? 1048576 : 524288;
        }
        int i104 = i24 & 64;
        if (i104 != 0) {
            i39 |= 12582912;
        } else if ((12582912 & i) == 0) {
            i39 |= bfVar.N(kVar2) ? 8388608 : 4194304;
        }
        if (bfVar.C1((i39 & 4793491) != 4793490, i39 & 1)) {
            if (i100 != 0) {
                mmVar = null;
            }
            if (i101 != 0) {
                gVar = null;
            }
            if (i102 != 0) {
                kVar = null;
            }
            if (i103 != 0) {
                gmVar2 = gk.J;
            }
            if (i104 != 0) {
                kVar2 = null;
            }
            final l04.bf bfVar2 = bbVar.C;
            if (bfVar2 == null && (mmVar == null || gVar == null || kVar == null)) {
                p99.d.Q("A chat was drawn with no navigation entry, as in an overlay. Draw it from destination<Chat>, or as a chat box with heldData, onReopen and reloadedAsNewChat.");
                return;
            }
            gm gmVar3 = gmVar2;
            boolean z22 = gmVar3.B;
            boolean z23 = gmVar3.H;
            if (z22 != (mmVar == null)) {
                p99.d.Q("A chat box needs both heldData and a box's placement, and a page neither.");
                return;
            }
            if (mmVar != null && (kVar2 == null || !(chat.B.B instanceof k26.d))) {
                k26.g gVar3 = chat.B.B;
                k26.c cVar = gVar3 instanceof k26.c ? (k26.c) gVar3 : null;
                if (cVar == null || (str2 = cVar.B) == null || !cf.BS(str2)) {
                    p99.d.Q("A chat box was drawn on a session, or on a chat whose id isn't a UUID, such as a Code project's chat. A box shows only a new chat with a UUID id, or a session not created yet with newSessionActions.");
                    return;
                }
            }
            ct ctVar = (ct) g17.b.C(ct.class, bfVar);
            final d55.h hVar = (d55.h) g17.b.C(d55.h.class, bfVar);
            Object obj2 = (c68.b1) g17.b.C(c68.b1.class, bfVar);
            b7 b7Var = (b7) g17.b.C(b7.class, bfVar);
            String strB2 = k26.h.B1(chat.B.B);
            String str3 = null;
            if (strB2 != null) {
                f5 f5VarB = f5.B(strB2);
                if (!ctVar.F()) {
                    f5VarB = null;
                }
                if (f5VarB != null) {
                    str3 = f5VarB.B;
                }
            }
            String strB = hVar.B(bfVar);
            boolean z24 = bfVar2 != null;
            if (z24) {
                bfVar.CD(-111501956);
                bb9.D(bbVar.N, bfVar, 0);
            } else {
                bfVar.CD(838441258);
            }
            bfVar.B4();
            b84 b84Var = (b84) g17.b.C(b84.class, bfVar);
            int i105 = i39 & 14;
            byte b = 4;
            boolean z25 = i105 == 4;
            int i106 = i39 & 112;
            if (i106 != 32) {
                z = false;
                if ((i39 & 64) != 0 && bfVar.N(chat)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z26 = z25 | z;
            Object objBV = bfVar.BV();
            Object obj3 = l.B;
            if (z26 || objBV == obj3) {
                objBV = new ck(bbVar, chat, b);
                bfVar.CQ(objBV);
            }
            p69.b bVar4 = (p69.b) objBV;
            p69.b bVarF = hVar.F(chat, bfVar, (i39 >> 3) & 14);
            boolean zL = (i105 == 4) | bfVar.L(bVarF) | bfVar.L(bfVar2) | bfVar.L(bVar4);
            if (i106 != 32) {
                z8 = false;
                if ((i39 & 64) != 0 && bfVar.N(chat)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z27 = z8 | zL;
            Object objBV2 = bfVar.BV();
            if (z27 || objBV2 == obj3) {
                objBV2 = new d37.m(bVarF, bfVar2, bVar4, bbVar, chat, (byte) 27);
                bfVar.CQ(objBV2);
            }
            b50 b50Var = chat.B;
            k26.g gVar4 = b50Var.B;
            String str4 = b50Var.CN;
            int i107 = i39 << 3;
            int i108 = i107 & 7168;
            b84Var.getClass();
            gmVar = gmVar2;
            if (!b84.C(gVar4, bVar4, str4, wVar, (p69.b) objBV2, bfVar, i108)) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b44 = 0;
                    ctVarB5.J(new j() { // from class: e58.bf
                        @Override // p69.j
                        public final Object invoke(Object obj4, Object obj5) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i109 = i;
                            switch (b56) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int iC2 = h9.j.C2(i109 | 1);
                                    com.anthropic.claude.chat.navigation.c.C(bbVar, chat, wVar, mmVar, gVar, kVar, gmVar, kVar2, (h9.m) obj4, iC2, i24);
                                    break;
                                case 1:
                                    ((Integer) obj5).getClass();
                                    int iC3 = h9.j.C2(i109 | 1);
                                    com.anthropic.claude.chat.navigation.c.C(bbVar, chat, wVar, mmVar, gVar, kVar, gmVar, kVar2, (h9.m) obj4, iC3, i24);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int iC4 = h9.j.C2(i109 | 1);
                                    com.anthropic.claude.chat.navigation.c.C(bbVar, chat, wVar, mmVar, gVar, kVar, gmVar, kVar2, (h9.m) obj4, iC4, i24);
                                    break;
                            }
                            return b2Var;
                        }
                    });
                    return;
                }
                return;
            }
            k1.p pVar2 = (k1.p) bfVar.Q(m4.cm.J);
            b55 b55Var = (b55) g17.b.C(b55.class, bfVar);
            bc_ bc_Var = (bc_) g17.b.C(bc_.class, bfVar);
            g20.b bVar5 = (g20.b) g17.b.C(g20.b.class, bfVar);
            h hVar2 = (h) g17.b.C(h.class, bfVar);
            x xVar = (x) g17.b.C(x.class, bfVar);
            final e58.cc ccVar = (e58.cc) g17.b.C(e58.cc.class, bfVar);
            k kVar3 = (k) g17.b.C(k.class, bfVar);
            Object obj4 = (n) g17.b.C(n.class, bfVar);
            Object obj5 = (p69.b) bfVar.Q(p.C);
            p69.b bVar6 = (p69.b) bfVar.Q(d4.F);
            c7 c7Var = (c7) g17.b.C(c7.class, bfVar);
            b50 b50Var2 = chat.B;
            gd gdVarB = d.B(bbVar, bfVar);
            p69.g gVarB = kVar3.B(bfVar);
            if (bfVar2 != null) {
                bfVar.CD(840539803);
                boolean zL2 = bfVar.L(gVarB) | (i105 == 4) | bfVar.L(bfVar2);
                Object objBV3 = bfVar.BV();
                if (zL2 || objBV3 == obj3) {
                    objBV3 = new tt((Object) gVarB, (Object) bbVar, (Object) bfVar2, (byte) 23);
                    bfVar.CQ(objBV3);
                }
                p69.g gVar5 = (p69.g) objBV3;
                Object obj6 = (b9) g17.b.C(b9.class, bfVar);
                boolean zN = bfVar.N(obj6) | bfVar.L(b50Var2);
                Object objBV4 = bfVar.BV();
                if (zN || objBV4 == obj3) {
                    objBV4 = new ck(obj6, b50Var2, (byte) 8);
                    bfVar.CQ(objBV4);
                }
                if (!c8.T(b50Var2, gVar5, (p69.b) objBV4, bfVar)) {
                    bfVar.B4();
                    h9.ct ctVarB6 = bfVar.B5();
                    if (ctVarB6 != null) {
                        final byte b56 = 1;
                        ctVarB6.J(new j() { // from class: e58.bf
                            @Override // p69.j
                            public final Object invoke(Object obj7, Object obj8) {
                                byte b510 = b56;
                                p51.b2 b2Var = p51.b2.B;
                                int i109 = i;
                                switch (b510) {
                                    case 0:
                                        ((Integer) obj8).getClass();
                                        int iC2 = h9.j.C2(i109 | 1);
                                        com.anthropic.claude.chat.navigation.c.C(bbVar, chat, wVar, mmVar, gVar, kVar, gmVar, kVar2, (h9.m) obj7, iC2, i24);
                                        break;
                                    case 1:
                                        ((Integer) obj8).getClass();
                                        int iC3 = h9.j.C2(i109 | 1);
                                        com.anthropic.claude.chat.navigation.c.C(bbVar, chat, wVar, mmVar, gVar, kVar, gmVar, kVar2, (h9.m) obj7, iC3, i24);
                                        break;
                                    default:
                                        ((Integer) obj8).getClass();
                                        int iC4 = h9.j.C2(i109 | 1);
                                        com.anthropic.claude.chat.navigation.c.C(bbVar, chat, wVar, mmVar, gVar, kVar, gmVar, kVar2, (h9.m) obj7, iC4, i24);
                                        break;
                                }
                                return b2Var;
                            }
                        });
                        return;
                    }
                    return;
                }
                bfVar.B4();
            } else {
                bfVar.CD(840861738);
                bfVar.B4();
            }
            p69.b bVarL = kVar3.L(bfVar);
            if (bVarL == null) {
                bfVar.CD(840949033);
                bfVar.B4();
                b86Var = null;
            } else {
                bfVar.CD(840949034);
                Object obj7 = (cc) g17.b.C(cc.class, bfVar);
                bfVar.CD(-111416925);
                p69.b bVarG = kVar3.G(bbVar, bfVar, i105);
                bfVar.B4();
                bfVar.CD(-111386625);
                boolean zL3 = bfVar.L(obj7) | bfVar.L(bVarG) | bfVar.L(bVarL);
                Object objBV5 = bfVar.BV();
                if (zL3 || objBV5 == obj3) {
                    objBV5 = new b86(new e54.bw(obj7, bbVar, bVarG, (byte) 11), new fn(obj7), new fm(obj7, (byte) 18), new bg(obj7), new b70.b0(bVarL, (byte) 13));
                    bfVar.CQ(objBV5);
                }
                b86Var = (b86) objBV5;
                bfVar.CD(-1800920662);
                boolean zBooleanValue2 = ((Boolean) bfVar.Q(b26.B)).booleanValue();
                bfVar.Z(false);
                if (zBooleanValue2) {
                    b86Var = null;
                }
                bfVar.B4();
                bfVar.B4();
            }
            boolean zL4 = bfVar.L(b6Var) | bfVar.L(b55Var) | bfVar.L(bVar6);
            Object objBV6 = bfVar.BV();
            if (zL4 || objBV6 == obj3) {
                objBV6 = new bv(new d47.p(bbVar, bVar6, kVar3, (byte) 7), new q8((Object) bbVar, (Object) b55Var, (byte) 19));
                bfVar.CQ(objBV6);
            }
            bv bvVar = (bv) objBV6;
            if (i106 != 32) {
                z10 = false;
                if ((i39 & 64) != 0 && bfVar.L(chat)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean zL5 = bfVar.L(b6Var) | z10 | bfVar.L(bfVar2) | bfVar.L(b55Var) | ((i39 & 57344) == 16384) | ((i39 & 458752) == 131072);
            Object objBV7 = bfVar.BV();
            if (zL5 || objBV7 == obj3) {
                objBV7 = c8.D(bfVar2, new e58.bp(bbVar, (byte) 1), new q8((Object) b55Var, (Object) b50Var2, (byte) 18), gVar, new dl(kVar, b55Var, b50Var2, (byte) 2));
                bfVar.CQ(objBV7);
            }
            ch chVar = (ch) objBV7;
            b0 b0VarD = q.D(bfVar);
            boolean zN2 = bfVar.N(b55Var) | bfVar.L(b50Var2) | bfVar.N(xVar) | bfVar.N(b0VarD) | bfVar.N(hVar2) | (i105 == 4) | bfVar.L(bfVar2) | bfVar.N(chVar);
            Object objBV8 = bfVar.BV();
            if (zN2 || objBV8 == obj3) {
                objBV8 = new c5(b55Var, b50Var2, xVar, b0VarD, bfVar2, chVar, bbVar, hVar2, (byte) 0);
                bfVar.CQ(objBV8);
            }
            j jVar2 = (j) objBV8;
            dq dqVarH = b5.H(bbVar, bfVar);
            k26.g gVar6 = b50Var2.B;
            boolean z28 = b50Var2.K;
            k26.f fVar = gVar6 instanceof k26.f ? (k26.f) gVar6 : null;
            if (fVar == null) {
                bfVar.CD(845928594);
                bfVar.B4();
                bm4Var = null;
            } else {
                bfVar.CD(845928595);
                boolean z29 = fVar.B.ordinal() == 0;
                boolean zD = D(dqVarH);
                if (i106 != 32) {
                    z11 = false;
                    if ((i39 & 64) != 0 && bfVar.L(chat)) {
                        z11 = true;
                    }
                } else {
                    z11 = true;
                }
                boolean zL6 = bfVar.L(b6Var) | z11 | bfVar.M(zD);
                Object objBV9 = bfVar.BV();
                if (zL6 || objBV9 == obj3) {
                    objBV9 = new bm4(z29, new c3(bbVar, bfVar2, b55Var, b50Var2, fVar, z29));
                    bfVar.CQ(objBV9);
                }
                bm4Var = (bm4) objBV9;
                bfVar.B4();
            }
            final c6 c6VarV = h9.j.V(b6Var.D, bfVar, 0, 3);
            p69.b bVar7 = (p69.b) bfVar.Q(ft.B);
            boolean zL7 = bfVar.L(bVar7);
            Object objBV10 = bfVar.BV();
            if (zL7 || objBV10 == obj3) {
                objBV10 = h9.dl.C(new vd(bVar7, c6VarV, (byte) 3));
                bfVar.CQ(objBV10);
            }
            dq dqVar = (dq) objBV10;
            boolean zL8 = bfVar.L(ccVar);
            Object objBV11 = bfVar.BV();
            if (zL8 || objBV11 == obj3) {
                objBV11 = h9.dl.C(new ck(ccVar, c6VarV, (byte) 6));
                bfVar.CQ(objBV11);
            }
            dq dqVar2 = (dq) objBV11;
            Object objBV12 = bfVar.BV();
            if (objBV12 == obj3) {
                objBV12 = h9.dl.C(new cd(c6VarV, (byte) 28));
                bfVar.CQ(objBV12);
            }
            dq dqVar3 = (dq) objBV12;
            final byte b78 = 0;
            dq dqVarN = dm.N(c6VarV, bfVar2, bVar6, bfVar, 0);
            boolean zL9 = bfVar.L(bfVar2);
            Object objBV13 = bfVar.BV();
            if (zL9 || objBV13 == obj3) {
                objBV13 = h9.dl.C(new p69.b() { // from class: e58.br
                    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
                    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
                    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
                    @Override // p69.b
                    public final Object invoke() {
                        boolean z30;
                        boolean z31;
                        boolean zEquals;
                        byte b88 = b78;
                        h9.c6 c6Var = c6VarV;
                        l04.bf bfVar3 = bfVar2;
                        switch (b88) {
                            case 0:
                                if (bfVar3 != null) {
                                    l04.fq fqVarW = ((l04.cp) c6Var.getValue()).W(bfVar3.CF);
                                    String str5 = fqVarW != null ? fqVarW.B : null;
                                    z30 = str5 != null ? str5.equals("chats") : false;
                                }
                                return Boolean.valueOf(z30);
                            default:
                                if (bfVar3 != null && com.anthropic.claude.chat.navigation.f.V((l04.cp) c6Var.getValue())) {
                                    l04.fq fqVarW2 = ((l04.cp) c6Var.getValue()).W(bfVar3.CF);
                                    String str6 = fqVarW2 != null ? fqVarW2.B : null;
                                    String str7 = ((l04.cp) c6Var.getValue()).C;
                                    if (str6 == null) {
                                        zEquals = true;
                                        if (str7 != null) {
                                            zEquals = false;
                                        }
                                    } else if (str7 != null) {
                                        zEquals = str6.equals(str7);
                                    } else {
                                        zEquals = false;
                                    }
                                    z31 = zEquals;
                                }
                                return Boolean.valueOf(z31);
                        }
                    }
                });
                bfVar.CQ(objBV13);
            }
            dq dqVar4 = (dq) objBV13;
            boolean zL10 = bfVar.L(bfVar2) | bfVar.L(bVar6);
            Object objBV14 = bfVar.BV();
            if (zL10 || objBV14 == obj3) {
                objBV14 = h9.dl.C(new e58.bv(dqVarN, dqVar4, (byte) 0));
                bfVar.CQ(objBV14);
            }
            dq dqVar5 = (dq) objBV14;
            boolean zL11 = bfVar.L(bfVar2);
            Object objBV15 = bfVar.BV();
            if (zL11 || objBV15 == obj3) {
                final byte b88 = 1;
                objBV15 = h9.dl.C(new p69.b() { // from class: e58.br
                    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
                    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
                    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
                    @Override // p69.b
                    public final Object invoke() {
                        boolean z30;
                        boolean z31;
                        boolean zEquals;
                        byte b810 = b88;
                        h9.c6 c6Var = c6VarV;
                        l04.bf bfVar3 = bfVar2;
                        switch (b810) {
                            case 0:
                                if (bfVar3 != null) {
                                    l04.fq fqVarW = ((l04.cp) c6Var.getValue()).W(bfVar3.CF);
                                    String str5 = fqVarW != null ? fqVarW.B : null;
                                    z30 = str5 != null ? str5.equals("chats") : false;
                                }
                                return Boolean.valueOf(z30);
                            default:
                                if (bfVar3 != null && com.anthropic.claude.chat.navigation.f.V((l04.cp) c6Var.getValue())) {
                                    l04.fq fqVarW2 = ((l04.cp) c6Var.getValue()).W(bfVar3.CF);
                                    String str6 = fqVarW2 != null ? fqVarW2.B : null;
                                    String str7 = ((l04.cp) c6Var.getValue()).C;
                                    if (str6 == null) {
                                        zEquals = true;
                                        if (str7 != null) {
                                            zEquals = false;
                                        }
                                    } else if (str7 != null) {
                                        zEquals = str6.equals(str7);
                                    } else {
                                        zEquals = false;
                                    }
                                    z31 = zEquals;
                                }
                                return Boolean.valueOf(z31);
                        }
                    }
                });
                bfVar.CQ(objBV15);
            }
            dq dqVar6 = (dq) objBV15;
            p69.b bVar8 = null;
            if (str3 == null) {
                bfVar.CD(849621097);
                bfVar.B4();
            } else {
                bfVar.CD(849621098);
                if (bfVar2 == null) {
                    bfVar.CD(-1942359256);
                    bfVar.B4();
                } else {
                    bfVar.CD(-1942359255);
                    int i109 = bfVar2.CF;
                    boolean zL12 = bfVar.L(b6Var) | bfVar.J(i109) | bfVar.L(hVar);
                    Object objBV16 = bfVar.BV();
                    if (zL12 || objBV16 == obj3) {
                        objBV16 = new gf(hVar, bbVar, i109, (byte) 3);
                        bfVar.CQ(objBV16);
                    }
                    bVar8 = (p69.b) objBV16;
                    bfVar.B4();
                }
                bfVar.B4();
            }
            if (bVar8 == null) {
                bfVar.CD(849906421);
                bfVar.B4();
                ffVar = null;
            } else {
                bfVar.CD(849906422);
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140be2, bfVar);
                Object obj8 = bVar8;
                boolean zL13 = bfVar.L(obj8) | bfVar.L(obj2) | bfVar.L(strS);
                Object objBV17 = bfVar.BV();
                if (zL13 || objBV17 == obj3) {
                    objBV17 = new ff(new fd(strS, new ck(obj2, obj8, (byte) 11)), null, null, 6);
                    bfVar.CQ(objBV17);
                }
                ffVar = (ff) objBV17;
                bfVar.B4();
            }
            final cb cbVar = (cb) bfVar.Q(k58.cc.B);
            if (mmVar == null) {
                bfVar.CD(-111107809);
                mmVarS = S(b50Var2, b0VarD, ((Boolean) bfVar.Q(k58.b0.H)).booleanValue(), bfVar);
                bfVar.B4();
            } else {
                bfVar.CD(-111108181);
                bfVar.B4();
                mmVarS = mmVar;
            }
            if (z22) {
                bfVar.CD(-111103045);
                cc9 cc9Var = mmVarS.B85;
                if (cc9Var == null) {
                    bfVar.CD(850772902);
                } else {
                    bfVar.CD(850772903);
                    bm.BC(cc9Var, bfVar, 0);
                }
                bfVar.B4();
            } else {
                bfVar.CD(850806538);
            }
            bfVar.B4();
            bfVar.CD(-111097622);
            int iB7 = d98.fq.B7(gVar6);
            if (iB7 == -1) {
                o80.k.X();
                return;
            }
            if (iB7 != 0) {
                b47Var = new b46(b50Var2);
            } else {
                cs5 cs5Var = mmVarS.CG;
                if (cs5Var == null) {
                    p99.d.Q("ChatScreenParams.opening(data): the params open a session not created yet, but data.newSessionStart is null. Pass the ChatScreenData built from these same params.");
                    return;
                }
                if (kVar2 != null) {
                    bfVar.CD(-2129242802);
                    cr4VarB = (cr4) kVar2.invoke(cs5Var, bfVar, Integer.valueOf(((i39 >> 18) & 112) | 8));
                    bfVar.B4();
                } else {
                    bfVar.CD(-2129183096);
                    if (bfVar2 == null) {
                        p99.d.Q("A Code session that isn't created yet was drawn as a chat box with no newSessionActions.");
                        return;
                    } else {
                        cr4VarB = ((d55.f) b7Var).B(bbVar, cs5Var, bfVar2.CF, D(dqVarH), null, bfVar, i105 | 24640);
                        bfVar.B4();
                    }
                }
                b47Var = new b47(b50Var2, cr4VarB);
            }
            bfVar.B4();
            bfVar.CD(-111084979);
            p69.g gVarK = hVar.K(bbVar, bfVar, i105);
            bfVar.B4();
            bfVar.CD(-111082515);
            int i110 = i39 & 126;
            p69.b bVarJ = hVar.J(bbVar, chat, bfVar, i110);
            bfVar.B4();
            boolean zC = ctVar.C();
            boolean zL14 = bfVar.L(bpVar) | bfVar.M(zC);
            if (i106 != 32) {
                z12 = false;
                if ((i39 & 64) != 0 && bfVar.L(chat)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            boolean zL15 = z12 | zL14 | bfVar.L(bVarJ);
            Object objBV18 = bfVar.BV();
            if (zL15 || objBV18 == obj3) {
                objBV18 = c8.Z(zC, chat, hVar, bpVar, bVarJ);
                bfVar.CQ(objBV18);
            }
            e89.c7 c7Var2 = (e89.c7) objBV18;
            ff ffVarCF = b97.CF(chat.B, c7Var2, strB, new e19.w(hVar), bfVar);
            bfVar.CD(-111047972);
            p69.g gVarH = hVar.H(chat, bfVar, i110);
            bfVar.B4();
            if (zC) {
                bfVar.CD(-111043407);
                zB = ((f0) g17.b.C(f0.class, bfVar)).B();
                bfVar.B4();
            } else {
                bfVar.CD(852622916);
                bfVar.B4();
                zB = false;
            }
            boolean zL16 = bfVar.L(bpVar) | bfVar.L(gVarH) | bfVar.M(zB);
            Object objBV19 = bfVar.BV();
            if (zL16 || objBV19 == obj3) {
                objBV19 = zB ? new e89.c3(new c2(bbVar, gVarH, (byte) 1)) : e89.c2.CH;
                bfVar.CQ(objBV19);
            }
            c4 c4Var = (c4) objBV19;
            boolean zL17 = bfVar.L(bpVar) | bfVar.L(b50Var2) | bfVar.L(b55Var);
            Object objBV20 = bfVar.BV();
            if (zL17 || objBV20 == obj3) {
                objBV20 = c8.B0(b50Var2, b55Var, bpVar);
                bfVar.CQ(objBV20);
            }
            lp lpVar = (lp) objBV20;
            ln lnVar = (ln) g17.b.C(ln.class, bfVar);
            b1 b1Var = (b1) bfVar.Q(p.B);
            boolean zL18 = bfVar.L(b50Var2.C()) | bfVar.L(obj) | bfVar.L(pVar) | bfVar.L(bfVar2) | bfVar.L(b1Var);
            Object objBV21 = bfVar.BV();
            if (zL18 || objBV21 == obj3) {
                objBV21 = p93.br.C(obj, new e58.c4(c8.C(pVar, bfVar2), lnVar, b1Var, b50Var2));
                bfVar.CQ(objBV21);
            }
            Object obj9 = (p93.p) objBV21;
            boolean zN3 = bfVar.N(obj9) | bfVar.L(mmVarS);
            Object objBV22 = bfVar.BV();
            p58.f fVar2 = null;
            if (zN3 || objBV22 == obj3) {
                objBV22 = new c69.g(mmVarS, obj9, fVar2, (byte) 26);
                bfVar.CQ(objBV22);
            }
            h9.j.P(mmVarS, obj9, (j) objBV22, bfVar);
            if (z24) {
                bfVar.CD(-110999902);
                bb9.C(F(dqVarN), D(dqVarH), bfVar, 0);
            } else {
                bfVar.CD(854041450);
            }
            bfVar.B4();
            boolean zL19 = bfVar.L(mmVarS);
            Object objBV23 = bfVar.BV();
            if (zL19 || objBV23 == obj3) {
                objBV23 = new cz(mmVarS, (byte) 1);
                bfVar.CQ(objBV23);
            }
            int i111 = i107 & 112;
            bbVar.S((p69.b) objBV23, bfVar, i111);
            boolean zL20 = bfVar.L(mmVarS);
            Object objBV24 = bfVar.BV();
            if (zL20 || objBV24 == obj3) {
                objBV24 = new cz(mmVarS, (byte) 2);
                bfVar.CQ(objBV24);
            }
            bbVar.K((p69.b) objBV24, bfVar, i111);
            boolean zJ2 = bb.J(bfVar);
            boolean zN4 = bfVar.N(bc_Var) | bfVar.M(zJ2);
            Object objBV25 = bfVar.BV();
            if (zN4 || objBV25 == obj3) {
                objBV25 = new d38.bc_((Object) bc_Var, zJ2, (byte) 11);
                bfVar.CQ(objBV25);
            }
            Object obj10 = (p69.b) objBV25;
            d9 d9VarD = d4.D(bbVar, bfVar, i105);
            if (bfVar2 != null) {
                bfVar.CD(-110972187);
                zV = bbVar.V(bfVar);
                bfVar.B4();
            } else {
                bfVar.CD(854849336);
                bfVar.B4();
                zV = false;
            }
            dg3 dg3Var = (dg3) g17.b.C(dg3.class, bfVar);
            boolean zL21 = bfVar.L(hVar2) | bfVar.L(dg3Var) | bfVar.L(lnVar) | bfVar.L(b1Var);
            Object objBV26 = bfVar.BV();
            if (zL21 || objBV26 == obj3) {
                objBV26 = new cm(hVar2, dg3Var, new mt(lnVar, b1Var, (byte) 1));
                bfVar.CQ(objBV26);
            }
            Object obj11 = (cm) objBV26;
            boolean zL22 = bfVar.L(b6Var) | bfVar.L(bfVar2) | bfVar.M(zV);
            Object objBV27 = bfVar.BV();
            if (zL22 || objBV27 == obj3) {
                objBV27 = h9.dl.C(new e54.bw(bfVar2, bbVar, c6VarV, (byte) 6));
                bfVar.CQ(objBV27);
            }
            dq dqVar7 = (dq) objBV27;
            boolean zL23 = bfVar.L(bfVar2);
            if (i106 != 32) {
                z13 = false;
                if ((i39 & 64) != 0 && bfVar.L(chat)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            boolean zM = bfVar.M(zV) | zL23 | z13 | bfVar.L(b6Var);
            Object objBV28 = bfVar.BV();
            if (zM || objBV28 == obj3) {
                objBV28 = h9.dl.C(new c68.bm(bfVar2, b50Var2, chat, hVar2, c6VarV, dqVar7, (byte) 18));
                bfVar.CQ(objBV28);
            }
            boolean zJ3 = J((dq) objBV28);
            boolean z30 = false;
            if (zJ3 && bc_Var.B()) {
                z30 = true;
            }
            boolean zJ4 = bfVar.J(((l04.bc_) dqVar7.getValue()).ordinal()) | bfVar.L(b6Var) | bfVar.L(bfVar2) | bfVar.L(b55Var) | bfVar.M(z28) | bfVar.M(z30) | bfVar.L(xVar) | bfVar.L(b0VarD);
            Object objBV29 = bfVar.BV();
            if (zJ4 || objBV29 == obj3) {
                if (bfVar2 == null) {
                    objBV29 = null;
                } else if (z30) {
                    objBV29 = new bt2(new e54.bw(hVar2, bbVar, bc_Var, (byte) 7));
                } else {
                    c68.bm bmVar = new c68.bm(bbVar, bfVar2, b55Var, b50Var2, xVar, b0VarD, (byte) 19);
                    int iOrdinal = ((l04.bc_) dqVar7.getValue()).ordinal();
                    if (iOrdinal == 0 || iOrdinal == 1) {
                        objBV29 = new bt1(bmVar);
                    } else {
                        objBV29 = null;
                    }
                }
                bfVar.CQ(objBV29);
            }
            bt3 bt3Var = (bt3) objBV29;
            boolean zN5 = bfVar.N(xVar) | bfVar.N(b0VarD) | bfVar.N(bc_Var) | bfVar.L(dqVar4);
            Object objBV30 = bfVar.BV();
            if (zN5 || objBV30 == obj3) {
                objBV30 = new b66((Object) xVar, (Object) b0VarD, (Object) bc_Var, (Object) dqVar4, (byte) 28);
                bfVar.CQ(objBV30);
            }
            p69.b bVar9 = (p69.b) objBV30;
            String str5 = b50Var2.C;
            boolean zL24 = bfVar.L(str5 != null ? dn.B(str5) : null) | bfVar.L(b6Var) | bfVar.L(bfVar2) | bfVar.L(b55Var) | bfVar.L(hVar2) | bfVar.L(bc_Var) | bfVar.L(xVar) | bfVar.L(b0VarD);
            Object objBV31 = bfVar.BV();
            if (zL24 || objBV31 == obj3) {
                objBV31 = bfVar2 != null ? new dk5(new bd(bbVar, bfVar2.CF, bc_Var, hVar2, b55Var, b50Var2, xVar, b0VarD)) : null;
                bfVar.CQ(objBV31);
            }
            dk7 dk7Var = (dk5) objBV31;
            if (bfVar2 == null || !z28) {
                bfVar.CD(859112946);
                bfVar.B4();
                zJ = true;
            } else {
                bfVar.CD(859152482);
                zJ = kVar3.J(bbVar, bfVar2.CF, bfVar, i105);
                bfVar.B4();
            }
            c6 c6VarBS = h9.j.BS(Boolean.valueOf(zJ), bfVar);
            boolean zN6 = bfVar.N(pVar2) | (i105 == 4) | bfVar.L(b50Var2) | bfVar.N(b55Var);
            Object objBV32 = bfVar.BV();
            if (zN6 || objBV32 == obj3) {
                objBV32 = new b66((Object) pVar2, (Object) bbVar, (Object) b50Var2, (Object) b55Var, (byte) 29);
                bfVar.CQ(objBV32);
            }
            p69.b bVar10 = (p69.b) objBV32;
            if (bfVar2 == null || dg3Var.D(gVar6)) {
                bfVar.CD(859846691);
                bfVar.B4();
                zBooleanValue = false;
            } else {
                bfVar.CD(-110810382);
                zBooleanValue = ((Boolean) kVar3.C(bfVar).invoke(bfVar2)).booleanValue();
                bfVar.B4();
            }
            d98.cz.B1(mmVarS, zBooleanValue);
            if (zBooleanValue && F(dqVarN) && (fqVarRC = mmVarS.RC()) != null && fqVarRC.K2) {
                bfVar.CD(860115590);
                boolean zL25 = bfVar.L(mmVarS) | bfVar.L(gVarB) | bfVar.L(bVar10);
                Object objBV33 = bfVar.BV();
                if (zL25 || objBV33 == obj3) {
                    objBV33 = new e37.b9(mmVarS, gVarB, bVar10, (byte) 7);
                    bfVar.CQ(objBV33);
                }
                h9.j.L(bfVar, mmVarS, (j) objBV33);
                bfVar.B4();
            } else {
                bfVar.CD(860365450);
                bfVar.B4();
            }
            boolean zL26 = bfVar.L(b50Var2) | bfVar.L(b55Var) | bfVar.L(mmVarS);
            Object objBV34 = bfVar.BV();
            if (zL26 || objBV34 == obj3) {
                objBV34 = g10.b.B(new e54.bw(b55Var, b50Var2, mmVarS, (byte) 8));
                bfVar.CQ(objBV34);
            }
            dq dqVar8 = (dq) objBV34;
            if (z22 && bfVar2 != null && z28) {
                bfVar.CD(860759336);
                bVarH = kVar3.H(bbVar, bfVar2.CF, b50Var2.C(), bfVar, i105);
                bfVar.B4();
            } else {
                bfVar.CD(860828837);
                bfVar.B4();
                bVarH = null;
            }
            boolean z31 = gmVar2.G;
            if (z22 && bfVar2 != null) {
                if (z28) {
                    bfVar.CD(861381103);
                    zK = kVar3.K(bbVar, bfVar2.CF, b50Var2.C(), bfVar);
                    bfVar.B4();
                } else {
                    bfVar.CD(861357315);
                    bfVar.B4();
                    zK = true;
                }
                if (zK) {
                    j4.l lVarB = j4.k.B();
                    p69.g gVarG = lVarB != null ? lVarB.G() : null;
                    j4.l lVarC = j4.k.C(lVarB);
                    if (bVarH != null) {
                        try {
                            if (((Boolean) bVarH.invoke()).booleanValue()) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                        } catch (Throwable th) {
                            j4.k.F(lVarB, lVarC, gVarG);
                            throw th;
                        }
                    } else {
                        z21 = false;
                    }
                    j4.k.F(lVarB, lVarC, gVarG);
                    z14 = z21 ? false : true;
                }
            }
            boolean zL27 = bfVar.L(c6VarBS);
            Object objBV35 = bfVar.BV();
            if (zL27 || objBV35 == obj3) {
                objBV35 = new e32.dn(c6VarBS, (byte) 18);
                bfVar.CQ(objBV35);
            }
            p69.b bVar11 = (p69.b) objBV35;
            boolean zD2 = D(dqVarH);
            bfVar.CD(-110730489);
            h70.b2 b2Var = (h70.b2) xVar.N(b0VarD);
            if (b2Var == null || !H(dqVar6)) {
                bfVar.CD(-1244659253);
                bfVar.B4();
                z15 = false;
            } else {
                bfVar.CD(375491658);
                boolean zN7 = bfVar.N(hVar2);
                Object objBV36 = bfVar.BV();
                if (zN7 || objBV36 == obj3) {
                    objBV36 = new df((Object) hVar2, false, (byte) 13);
                    bfVar.CQ(objBV36);
                }
                p69.g gVar7 = (p69.g) ((p70.m) objBV36);
                boolean zN8 = bfVar.N(hVar2);
                Object objBV37 = bfVar.BV();
                if (zN8 || objBV37 == obj3) {
                    objBV37 = new df(hVar2, (byte) 14);
                    bfVar.CQ(objBV37);
                }
                z15 = !f.L(chat, gVar7, (p69.g) ((p70.m) objBV37));
                bfVar.B4();
            }
            if (z15) {
                bfVar.CD(375496102);
                boolean zN9 = bfVar.N(hVar2);
                Object objBV38 = bfVar.BV();
                if (zN9 || objBV38 == obj3) {
                    objBV38 = new df((Object) hVar2, false, (byte) 15);
                    bfVar.CQ(objBV38);
                }
                p69.g gVar8 = (p69.g) ((p70.m) objBV38);
                boolean zN10 = bfVar.N(hVar2);
                Object objBV39 = bfVar.BV();
                if (zN10 || objBV39 == obj3) {
                    objBV39 = new df(hVar2, (byte) 16, (byte) 0);
                    bfVar.CQ(objBV39);
                }
                p69.g gVar9 = (p69.g) ((p70.m) objBV39);
                boolean zN11 = bfVar.N(hVar2);
                Object objBV40 = bfVar.BV();
                if (zN11 || objBV40 == obj3) {
                    objBV40 = new df((Object) hVar2, (byte) 17, (char) 0);
                    bfVar.CQ(objBV40);
                }
                Z = f.Z(chat, gVar8, gVar9, (p69.g) ((p70.m) objBV40), bVar9, f.Q(hVar2, b2Var, b55Var));
                bfVar.B4();
            } else {
                bfVar.CD(-1244521489);
                bfVar.B4();
                Z = false;
            }
            bfVar.B4();
            if (!D(dqVarH)) {
                z16 = z23;
            }
            boolean z32 = false;
            if (d9VarD != null && p70.q.H(n5.CK(K(dqVar8)), d9VarD)) {
                z32 = true;
            }
            if (gmVar2.C) {
                bfVar.CD(863278458);
                boolean zL28 = bfVar.L(dqVar8);
                Object objBV41 = bfVar.BV();
                if (zL28 || objBV41 == obj3) {
                    objBV41 = new cd(dqVar8, (byte) 27);
                    bfVar.CQ(objBV41);
                }
                bVar = (p69.b) objBV41;
                bfVar.B4();
            } else {
                bfVar.CD(863300901);
                bfVar.B4();
                bVar = null;
            }
            if (dk7Var == null || !xVar.F(b0VarD) || !D(dqVarH) || !hVar2.B3(b50Var2.C()) || !((Boolean) bVar9.invoke()).booleanValue()) {
                dk7Var = dk4.CH;
            }
            sq sqVar = new sq(false, false, z31, z14, bVar11, bVarH, zD2, Z, z16, z32, bVar, dk7Var, 16388);
            bt7 bt7VarH = c8.H(bfVar);
            if (!G(dqVar5)) {
                bt7VarH = null;
            }
            bt7 bt7VarH2 = c8.H(bfVar);
            if (!F(dqVarN) || bfVar2 == null) {
                bt7VarH2 = null;
            }
            p69.g gVarH2 = bb.H(bfVar);
            j jVar3 = chVar.B;
            k26.f fVarP = b50Var2.P();
            if (fVarP == null || (strB1 = k26.h.B1(fVarP)) == null) {
                str = null;
            } else {
                f5 f5VarB2 = f5.B(strB1);
                if (!(b06.l.C4(hVar.B, f5VarB2.B, bk.CF, hVar.C) instanceof Chat)) {
                    f5VarB2 = null;
                }
                if (f5VarB2 != null) {
                    str = f5VarB2.B;
                } else {
                    str = null;
                }
            }
            if (str == null) {
                bfVar.CD(869335082);
                bfVar.B4();
                gVar2 = null;
            } else {
                bfVar.CD(869335083);
                Object obj12 = f5.B(str).B;
                boolean zN12 = bfVar.N(chVar) | bfVar.N(b55Var) | bfVar.L(b50Var2) | bfVar.L(obj12);
                Object objBV42 = bfVar.BV();
                if (zN12 || objBV42 == obj3) {
                    objBV42 = new e54.cm(chVar, b55Var, b50Var2, obj12, (byte) 1);
                    bfVar.CQ(objBV42);
                }
                gVar2 = (p69.g) objBV42;
                bfVar.B4();
            }
            if (ffVar != null) {
                ffVarCF = ffVar;
            }
            p69.m mVar2 = chVar.C;
            bfVar.CD(-110489724);
            p69.g gVarG2 = hVar.G(bbVar, bfVar, i105);
            bfVar.B4();
            if (bVar5.F().B()) {
                bfVar.CD(870115136);
                boolean zN13 = (i105 == 4) | bfVar.N(hVar) | bfVar.L(bfVar2) | bfVar.M(zJ2) | bfVar.J(c7Var.ordinal());
                Object objBV43 = bfVar.BV();
                if (zN13 || objBV43 == obj3) {
                    objBV43 = new hb(bbVar, hVar, bfVar2, zJ2, c7Var);
                    bfVar.CQ(objBV43);
                }
                jVar = (j) objBV43;
                bfVar.B4();
            } else {
                bfVar.CD(870347326);
                bfVar.B4();
                jVar = null;
            }
            bfVar.CD(-623821292);
            boolean zC2 = ((dt) g17.b.C(dt.class, bfVar)).C();
            final byte b100 = 0;
            bfVar.Z(false);
            if (zC2) {
                bfVar.CD(870456539);
                boolean zN14 = bfVar.N(hVar) | (i105 == 4);
                Object objBV44 = bfVar.BV();
                if (zN14 || objBV44 == obj3) {
                    objBV44 = new p69.b(hVar, bbVar, b100) { // from class: e58.bg
                        public final /* synthetic */ byte CF;
                        public final /* synthetic */ k58.bb CG;

                        {
                            this.CF = b100;
                            this.CG = bbVar;
                        }

                        @Override // p69.b
                        public final Object invoke() {
                            byte b101 = this.CF;
                            p51.b2 b2Var2 = p51.b2.B;
                            k58.bb bbVar2 = this.CG;
                            switch (b101) {
                                case 0:
                                    k74.c.D(bbVar2);
                                    break;
                                default:
                                    p51.p pVar3 = k74.c.B;
                                    bbVar2.M(p52.v.T(new db(PlanUsageTransactions.INSTANCE), new d6((Destination) PlanUsage.INSTANCE, (String) null, (l04.bf) null, false, (l04.d0) OpenedFromChatRing.CH, false, 0, false, false, 1006)));
                                    break;
                            }
                            return b2Var2;
                        }
                    };
                    bfVar.CQ(objBV44);
                }
                bVar2 = (p69.b) objBV44;
                bfVar.B4();
            } else {
                bfVar.CD(870539774);
                bfVar.B4();
                bVar2 = null;
            }
            bfVar.CD(-623821292);
            boolean zC3 = ((dt) g17.b.C(dt.class, bfVar)).C();
            bfVar.Z(false);
            final byte b101 = 1;
            if (zC3) {
                bfVar.CD(870657171);
                boolean zN15 = bfVar.N(hVar) | (i105 == 4);
                Object objBV45 = bfVar.BV();
                if (zN15 || objBV45 == obj3) {
                    objBV45 = new p69.b(hVar, bbVar, b101) { // from class: e58.bg
                        public final /* synthetic */ byte CF;
                        public final /* synthetic */ k58.bb CG;

                        {
                            this.CF = b101;
                            this.CG = bbVar;
                        }

                        @Override // p69.b
                        public final Object invoke() {
                            byte b102 = this.CF;
                            p51.b2 b2Var2 = p51.b2.B;
                            k58.bb bbVar2 = this.CG;
                            switch (b102) {
                                case 0:
                                    k74.c.D(bbVar2);
                                    break;
                                default:
                                    p51.p pVar3 = k74.c.B;
                                    bbVar2.M(p52.v.T(new db(PlanUsageTransactions.INSTANCE), new d6((Destination) PlanUsage.INSTANCE, (String) null, (l04.bf) null, false, (l04.d0) OpenedFromChatRing.CH, false, 0, false, false, 1006)));
                                    break;
                            }
                            return b2Var2;
                        }
                    };
                    bfVar.CQ(objBV45);
                }
                bVar3 = (p69.b) objBV45;
                bfVar.B4();
            } else {
                bfVar.CD(870748094);
                bfVar.B4();
                bVar3 = null;
            }
            j jVarQ = bbVar.Q(b50Var2.C(), bfVar, i111);
            bfVar.CD(-110407833);
            p69.g gVarM = kVar3.M(bbVar, gVar6, bfVar, i105);
            bfVar.B4();
            boolean zN16 = (i105 == 4) | bfVar.N(ccVar) | bfVar.L(mmVarS);
            Object objBV46 = bfVar.BV();
            final byte b102 = 0;
            if (zN16 || objBV46 == obj3) {
                objBV46 = new bh(bbVar, ccVar, mmVarS, b102);
                bfVar.CQ(objBV46);
            }
            p69.g gVar10 = (p69.g) objBV46;
            boolean zN17 = (i105 == 4) | bfVar.N(ccVar);
            Object objBV47 = bfVar.BV();
            if (zN17 || objBV47 == obj3) {
                objBV47 = new p69.g() { // from class: e58.bj
                    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
                    @Override // p69.g
                    public final Object invoke(Object obj13) {
                        boolean z33;
                        byte b103 = b102;
                        p51.b2 b2Var2 = p51.b2.B;
                        cc ccVar2 = ccVar;
                        k58.bb bbVar2 = bbVar;
                        switch (b103) {
                            case 0:
                                l04.b6 b6Var2 = bbVar2.B;
                                ((d55.j) ccVar2).getClass();
                                b6Var2.J(new dj(new ClaudeAppOverlay.PlanSheetAtARefusedSend((p80.n) obj13), null, false, null, 14));
                                break;
                            default:
                                String str6 = (String) obj13;
                                l04.b6 b6Var3 = bbVar2.B;
                                d00.b5 b5Var = (d00.b5) ((d55.j) ccVar2).B.BV.get(str6);
                                d00.bx bxVar = b5Var != null ? b5Var.G : null;
                                dp dpVar = !(bxVar instanceof dp) ? null : (dp) bxVar;
                                if (dpVar != null) {
                                    z33 = dpVar.K ? false : true;
                                }
                                b6Var3.J(new dj(new ClaudeAppOverlay.ExperienceSpotlightSheet(str6, z33), null, false, null, 14));
                                break;
                        }
                        return b2Var2;
                    }
                };
                bfVar.CQ(objBV47);
            }
            p69.g gVar11 = (p69.g) objBV47;
            boolean zN18 = (i105 == 4) | bfVar.N(ccVar) | bfVar.L(mmVarS);
            Object objBV48 = bfVar.BV();
            if (zN18 || objBV48 == obj3) {
                objBV48 = new bh(bbVar, ccVar, mmVarS, b101);
                bfVar.CQ(objBV48);
            }
            p69.g gVar12 = (p69.g) objBV48;
            boolean zN19 = (i105 == 4) | bfVar.N(ccVar);
            Object objBV49 = bfVar.BV();
            if (zN19 || objBV49 == obj3) {
                objBV49 = new p69.g() { // from class: e58.bj
                    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
                    @Override // p69.g
                    public final Object invoke(Object obj13) {
                        boolean z33;
                        byte b103 = b101;
                        p51.b2 b2Var2 = p51.b2.B;
                        cc ccVar2 = ccVar;
                        k58.bb bbVar2 = bbVar;
                        switch (b103) {
                            case 0:
                                l04.b6 b6Var2 = bbVar2.B;
                                ((d55.j) ccVar2).getClass();
                                b6Var2.J(new dj(new ClaudeAppOverlay.PlanSheetAtARefusedSend((p80.n) obj13), null, false, null, 14));
                                break;
                            default:
                                String str6 = (String) obj13;
                                l04.b6 b6Var3 = bbVar2.B;
                                d00.b5 b5Var = (d00.b5) ((d55.j) ccVar2).B.BV.get(str6);
                                d00.bx bxVar = b5Var != null ? b5Var.G : null;
                                dp dpVar = !(bxVar instanceof dp) ? null : (dp) bxVar;
                                if (dpVar != null) {
                                    z33 = dpVar.K ? false : true;
                                }
                                b6Var3.J(new dj(new ClaudeAppOverlay.ExperienceSpotlightSheet(str6, z33), null, false, null, 14));
                                break;
                        }
                        return b2Var2;
                    }
                };
                bfVar.CQ(objBV49);
            }
            p69.g gVar13 = (p69.g) objBV49;
            boolean zN20 = (i105 == 4) | bfVar.N(ccVar);
            Object objBV50 = bfVar.BV();
            if (zN20 || objBV50 == obj3) {
                objBV50 = new ck(bbVar, ccVar, (byte) 5);
                bfVar.CQ(objBV50);
            }
            p69.b bVar12 = (p69.b) objBV50;
            boolean zL29 = bfVar.L(jVar2) | bfVar.L(mmVarS);
            Object objBV51 = bfVar.BV();
            if (zL29 || objBV51 == obj3) {
                objBV51 = new q6(jVar2, mmVarS, (byte) 2);
                bfVar.CQ(objBV51);
            }
            p69.g gVar14 = (p69.g) objBV51;
            boolean zL30 = bfVar.L(bfVar2) | bfVar.N(xVar) | bfVar.N(b0VarD) | bfVar.N(b55Var) | bfVar.L(b50Var2) | bfVar.L(mmVarS) | (i105 == 4) | bfVar.N(bc_Var) | bfVar.N(hVar2) | bfVar.L(dqVar8) | bfVar.L(obj10) | bfVar.L(obj11);
            Object objBV52 = bfVar.BV();
            if (zL30 || objBV52 == obj3) {
                objBV52 = new e58.bk(bfVar2, xVar, b0VarD, bbVar, bc_Var, hVar2, b55Var, b50Var2, mmVarS, obj10, obj11, dqVar8, (byte) 0);
                bfVar.CQ(objBV52);
            }
            p69.b bVar13 = (p69.b) objBV52;
            boolean zL31 = bfVar.L(jVar2);
            Object objBV53 = bfVar.BV();
            if (zL31 || objBV53 == obj3) {
                objBV53 = new dw(jVar2, (byte) 1);
                bfVar.CQ(objBV53);
            }
            p69.g gVar15 = (p69.g) objBV53;
            boolean zL32 = (i105 == 4) | bfVar.L(gVarK);
            Object objBV54 = bfVar.BV();
            if (zL32 || objBV54 == obj3) {
                objBV54 = new c2(bbVar, gVarK, (byte) 0);
                bfVar.CQ(objBV54);
            }
            p69.g gVar16 = (p69.g) objBV54;
            boolean zN21 = bfVar.N(obj4) | bfVar.L(obj5);
            Object objBV55 = bfVar.BV();
            if (zN21 || objBV55 == obj3) {
                objBV55 = new cp(obj4, obj5, (byte) 7);
                bfVar.CQ(objBV55);
            }
            p69.g gVar17 = (p69.g) objBV55;
            boolean zN22 = bfVar.N(chVar) | bfVar.N(b55Var) | bfVar.L(b50Var2) | bfVar.L(mmVarS);
            Object objBV56 = bfVar.BV();
            if (zN22 || objBV56 == obj3) {
                objBV56 = new bl(chVar, b55Var, b50Var2, mmVarS, (byte) 0);
                bfVar.CQ(objBV56);
            }
            p69.b bVar14 = (p69.b) objBV56;
            boolean zL33 = bfVar.L(dqVar4) | bfVar.M(false) | bfVar.N(bc_Var);
            Object objBV57 = bfVar.BV();
            if (zL33 || objBV57 == obj3) {
                objBV57 = new ck(bc_Var, dqVar4, (byte) 7);
                bfVar.CQ(objBV57);
            }
            p69.b bVar15 = (p69.b) objBV57;
            boolean zN23 = bfVar.N(chVar) | bfVar.N(b55Var) | bfVar.L(b50Var2);
            Object objBV58 = bfVar.BV();
            if (zN23 || objBV58 == obj3) {
                objBV58 = new d47.p(chVar, b55Var, b50Var2, (byte) 5);
                bfVar.CQ(objBV58);
            }
            p69.g gVar18 = (p69.g) objBV58;
            boolean zL34 = bfVar.L(cbVar);
            Object objBV59 = bfVar.BV();
            if (zL34 || objBV59 == obj3) {
                final byte b103 = 0;
                objBV59 = new p69.b() { // from class: e58.bm
                    @Override // p69.b
                    public final Object invoke() {
                        byte b104 = b103;
                        p51.b2 b2Var2 = p51.b2.B;
                        k58.cb cbVar2 = cbVar;
                        switch (b104) {
                            case 0:
                                if (cbVar2 != null) {
                                    d2.fn.Q(1, cbVar2.B);
                                }
                                break;
                            default:
                                if (cbVar2 != null) {
                                    h9.cf cfVar = cbVar2.B;
                                    if (cfVar.N() > 0) {
                                        d2.fn.Q(-1, cfVar);
                                    }
                                }
                                break;
                        }
                        return b2Var2;
                    }
                };
                bfVar.CQ(objBV59);
            }
            p69.b bVar16 = (p69.b) objBV59;
            boolean zL35 = bfVar.L(cbVar);
            Object objBV60 = bfVar.BV();
            if (zL35 || objBV60 == obj3) {
                final byte b104 = 1;
                objBV60 = new p69.b() { // from class: e58.bm
                    @Override // p69.b
                    public final Object invoke() {
                        byte b105 = b104;
                        p51.b2 b2Var2 = p51.b2.B;
                        k58.cb cbVar2 = cbVar;
                        switch (b105) {
                            case 0:
                                if (cbVar2 != null) {
                                    d2.fn.Q(1, cbVar2.B);
                                }
                                break;
                            default:
                                if (cbVar2 != null) {
                                    h9.cf cfVar = cbVar2.B;
                                    if (cfVar.N() > 0) {
                                        d2.fn.Q(-1, cfVar);
                                    }
                                }
                                break;
                        }
                        return b2Var2;
                    }
                };
                bfVar.CQ(objBV60);
            }
            p69.b bVar17 = (p69.b) objBV60;
            boolean zN24 = (i105 == 4) | bfVar.N(ccVar);
            if (i106 != 32) {
                z17 = false;
                if ((i39 & 64) != 0 && bfVar.N(chat)) {
                    z17 = true;
                }
            } else {
                z17 = true;
            }
            boolean z33 = zN24 | z17;
            Object objBV61 = bfVar.BV();
            if (z33 || objBV61 == obj3) {
                objBV61 = new d47.p(bbVar, ccVar, chat, (byte) 6);
                bfVar.CQ(objBV61);
            }
            p69.g gVar19 = (p69.g) objBV61;
            boolean zN25 = (i105 == 4) | bfVar.N(hVar);
            if (i106 != 32) {
                z18 = false;
                if ((i39 & 64) != 0 && bfVar.N(chat)) {
                    z18 = true;
                }
            } else {
                z18 = true;
            }
            boolean z34 = zN25 | z18;
            Object objBV62 = bfVar.BV();
            if (z34 || objBV62 == obj3) {
                final byte b105 = 0;
                objBV62 = new p69.g() { // from class: e58.bn
                    @Override // p69.g
                    public final Object invoke(Object obj13) {
                        byte b106 = b105;
                        p51.b2 b2Var2 = p51.b2.B;
                        Chat chat2 = chat;
                        d55.h hVar3 = hVar;
                        k58.bb bbVar2 = bbVar;
                        switch (b106) {
                            case 0:
                                bbVar2.L.invoke(new d6(hVar3.C((Destination) obj13, chat2), (String) null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1022));
                                break;
                            default:
                                bbVar2.B.J(new d6(hVar3.C((Destination) obj13, chat2), (String) null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1022));
                                break;
                        }
                        return b2Var2;
                    }
                };
                bfVar.CQ(objBV62);
            }
            p69.g gVar20 = (p69.g) objBV62;
            boolean zN26 = (i105 == 4) | bfVar.N(hVar);
            if (i106 != 32) {
                z19 = false;
                if ((i39 & 64) != 0 && bfVar.N(chat)) {
                    z19 = true;
                }
            } else {
                z19 = true;
            }
            boolean z35 = zN26 | z19;
            Object objBV63 = bfVar.BV();
            if (z35 || objBV63 == obj3) {
                final byte b106 = 1;
                objBV63 = new p69.g() { // from class: e58.bn
                    @Override // p69.g
                    public final Object invoke(Object obj13) {
                        byte b107 = b106;
                        p51.b2 b2Var2 = p51.b2.B;
                        Chat chat2 = chat;
                        d55.h hVar3 = hVar;
                        k58.bb bbVar2 = bbVar;
                        switch (b107) {
                            case 0:
                                bbVar2.L.invoke(new d6(hVar3.C((Destination) obj13, chat2), (String) null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1022));
                                break;
                            default:
                                bbVar2.B.J(new d6(hVar3.C((Destination) obj13, chat2), (String) null, (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1022));
                                break;
                        }
                        return b2Var2;
                    }
                };
                bfVar.CQ(objBV63);
            }
            p69.g gVar21 = (p69.g) objBV63;
            boolean z36 = i105 == 4;
            Object objBV64 = bfVar.BV();
            if (z36 || objBV64 == obj3) {
                objBV64 = new e58.bp(bbVar, (byte) 0);
                bfVar.CQ(objBV64);
            }
            p69.g gVar22 = (p69.g) objBV64;
            boolean zL36 = (i105 == 4) | bfVar.L(bfVar2);
            Object objBV65 = bfVar.BV();
            if (zL36 || objBV65 == obj3) {
                objBV65 = new cp(bbVar, bfVar2, (byte) 8);
                bfVar.CQ(objBV65);
            }
            p69.g gVar23 = (p69.g) objBV65;
            boolean zN27 = (i106 == 32 || ((i39 & 64) != 0 && bfVar.N(chat))) | bfVar.N(pVar2) | (i105 == 4);
            Object objBV66 = bfVar.BV();
            if (zN27 || objBV66 == obj3) {
                objBV66 = new e54.bw(pVar2, bbVar, chat);
                bfVar.CQ(objBV66);
            }
            p69.b bVar18 = (p69.b) objBV66;
            boolean zN28 = (i105 == 4) | bfVar.N(ccVar) | bfVar.L(mmVarS);
            Object objBV67 = bfVar.BV();
            if (zN28 || objBV67 == obj3) {
                objBV67 = new bh(bbVar, ccVar, mmVarS, (byte) 2);
                bfVar.CQ(objBV67);
            }
            p69.g gVar24 = (p69.g) objBV67;
            boolean zN29 = (i105 == 4) | bfVar.N(ccVar) | bfVar.L(mmVarS);
            Object objBV68 = bfVar.BV();
            byte b107 = 29;
            if (zN29 || objBV68 == obj3) {
                objBV68 = new bn(bbVar, ccVar, mmVarS, b107);
                bfVar.CQ(objBV68);
            }
            j jVar4 = (j) objBV68;
            boolean zL37 = bfVar.L(mmVarS) | bfVar.N(ccVar) | (i105 == 4);
            Object objBV69 = bfVar.BV();
            if (zL37 || objBV69 == obj3) {
                objBV69 = new e54.bw(mmVarS, ccVar, bbVar, (byte) 10);
                bfVar.CQ(objBV69);
            }
            p69.b bVar19 = (p69.b) objBV69;
            boolean zL38 = bfVar.L(mmVarS) | bfVar.N(ccVar) | (i105 == 4);
            Object objBV70 = bfVar.BV();
            if (zL38 || objBV70 == obj3) {
                objBV70 = new bh(mmVarS, ccVar, bbVar);
                bfVar.CQ(objBV70);
            }
            d98.d9 d9Var = new d98.d9(gVar10, gVar11, gVar12, gVar13, bVar12, gVar14, bVar13, gVar15, gVarG2, b86Var, gVar16, jVar, c7Var2, c4Var, gVar17, bVar14, bvVar, bt3Var, bt7VarH, bt7VarH2, bVar15, gVar18, gVarH2, jVar3, gVar2, bm4Var, ffVarCF, bVar8, lpVar, mVar2, bVar2, bVar3, bVar16, bVar17, jVarQ, gVar19, bVar10, gVar20, gVar21, gVar22, gVar23, gVarM, bVar18, gVar24, jVar4, bVar19, (p69.g) objBV70);
            if (F(dqVarN)) {
                z20 = true;
            } else {
                z20 = false;
                if (!z22 && gmVar2.C()) {
                    z20 = true;
                }
            }
            if (z22) {
                bfVar.CD(873851876);
                boolean zN30 = bfVar.N(pVar2) | (i105 == 4);
                Object objBV71 = bfVar.BV();
                if (zN30 || objBV71 == obj3) {
                    objBV71 = new ck(pVar2, bbVar, (byte) 9);
                    bfVar.CQ(objBV71);
                }
                cVarF = k58.x.F(bbVar.C((p69.b) objBV71, bfVar, i111, 0), (k58.cz) bfVar.Q(k58.x.D));
                bfVar.B4();
            } else {
                bfVar.CD(873690831);
                k41.c cVar2 = k41.c.J;
                p69.b bVar20 = bbVar.F;
                if (!z23) {
                    bVar20 = null;
                }
                cVarF = k58.x.F(k26.h.B9(bVar20), (k58.cz) bfVar.Q(k58.x.D));
                bfVar.B4();
            }
            kVar3.D();
            i9.d dVar = d37.dt.B;
            p93.p pVar3 = bbVar.M;
            boolean zL39 = bfVar.L(dqVarN) | ((i39 & 3670016) == 1048576);
            Object objBV72 = bfVar.BV();
            if (zL39 || objBV72 == obj3) {
                objBV72 = new ck(dqVarN, gmVar2, (byte) 10);
                bfVar.CQ(objBV72);
            }
            p69.b bVar21 = (p69.b) objBV72;
            boolean zL40 = bfVar.L(dqVar);
            Object objBV73 = bfVar.BV();
            if (zL40 || objBV73 == obj3) {
                objBV73 = new cd(dqVar, (byte) 29);
                bfVar.CQ(objBV73);
            }
            p69.b bVar22 = (p69.b) objBV73;
            boolean zL41 = bfVar.L(dqVar2);
            Object objBV74 = bfVar.BV();
            if (zL41 || objBV74 == obj3) {
                objBV74 = new bq(dqVar2, (byte) 0);
                bfVar.CQ(objBV74);
            }
            p69.b bVar23 = (p69.b) objBV74;
            Object objBV75 = bfVar.BV();
            if (objBV75 == obj3) {
                objBV75 = new bq(dqVar3, (byte) 1);
                bfVar.CQ(objBV75);
            }
            cw cwVar = new cw(z20, bVar21, cVarF, bVar22, bVar23, (p69.b) objBV75, true, dVar, pVar3);
            if (mmVar == null) {
                bfVar.CD(874483718);
                dgVarF = kVar3.F(bbVar, b50Var2, bfVar);
                bfVar.B4();
            } else {
                bfVar.CD(874524389);
                bfVar.B4();
                dgVarF = null;
            }
            sp spVar = new sp(sqVar, d9Var, cwVar, gdVarB, new cq6(dgVarF), gmVar2);
            boolean z37 = true;
            if (!k67.bc_.Q(bfVar) && !F(dqVarN) && z22 && !mmVarS.PV.B()) {
                z37 = false;
            }
            b84Var.B(b47Var, M(spVar, z37, bfVar), null, wVar, mmVarS, bfVar, i108 | 384);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB7 = bfVar.B5();
        if (ctVarB7 != null) {
            final byte b108 = 2;
            ctVarB7.J(new j() { // from class: e58.bf
                @Override // p69.j
                public final Object invoke(Object obj13, Object obj14) {
                    byte b510 = b108;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i1010 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj14).getClass();
                            int iC2 = h9.j.C2(i1010 | 1);
                            com.anthropic.claude.chat.navigation.c.C(bbVar, chat, wVar, mmVar, gVar, kVar, gmVar, kVar2, (h9.m) obj13, iC2, i24);
                            break;
                        case 1:
                            ((Integer) obj14).getClass();
                            int iC3 = h9.j.C2(i1010 | 1);
                            com.anthropic.claude.chat.navigation.c.C(bbVar, chat, wVar, mmVar, gVar, kVar, gmVar, kVar2, (h9.m) obj13, iC3, i24);
                            break;
                        default:
                            ((Integer) obj14).getClass();
                            int iC4 = h9.j.C2(i1010 | 1);
                            com.anthropic.claude.chat.navigation.c.C(bbVar, chat, wVar, mmVar, gVar, kVar, gmVar, kVar2, (h9.m) obj13, iC4, i24);
                            break;
                    }
                    return b2Var2;
                }
            });
        }
    }

    public static final boolean D(dq dqVar) {
        return ((Boolean) dqVar.getValue()).booleanValue();
    }

    public static final boolean F(dq dqVar) {
        return ((Boolean) dqVar.getValue()).booleanValue();
    }

    public static final boolean G(dq dqVar) {
        return ((Boolean) dqVar.getValue()).booleanValue();
    }

    public static final boolean H(dq dqVar) {
        return ((Boolean) dqVar.getValue()).booleanValue();
    }

    public static final boolean J(dq dqVar) {
        return ((Boolean) dqVar.getValue()).booleanValue();
    }

    public static final cp5 K(dq dqVar) {
        return (cp5) dqVar.getValue();
    }

    public static final void L(bb bbVar, int i, bc_ bc_Var, h hVar, p69.g gVar, j jVar) {
        l04.cp cpVar = (l04.cp) bbVar.B.D.getValue();
        l04.fq fqVarW = cpVar.W(i);
        String str = fqVarW != null ? fqVarW.B : null;
        if (!(str != null ? str.equals("chats") : false)) {
            gVar.invoke(jVar.invoke(cpVar, Boolean.FALSE));
        } else {
            hh hhVar = new hh(bbVar, (byte) 11);
            gVar.invoke(jVar.invoke(hhVar.invoke(), Boolean.valueOf(c8.X(hhVar, new e46.l(gVar, (byte) 2), new e58.c6((Object) hVar, false, (byte) 1), new zh(bc_Var, (byte) 3)))));
        }
    }

    public static final sp M(sp spVar, boolean z, m mVar) {
        Object[] objArr = new Object[0];
        boolean zL = ((bf) mVar).L(spVar) | ((bf) mVar).M(z);
        bf bfVar = (bf) mVar;
        Object objBV = bfVar.BV();
        if (zL || objBV == l.B) {
            objBV = new d38.bc_((Object) spVar, z, (byte) 12);
            bfVar.CQ(objBV);
        }
        return (sp) dm.L(objArr, spVar, (p69.b) objBV, bfVar);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x020a  */
    /* JADX WARN: Code duplicated, block: B:115:0x023c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x0133  */
    public static final List N(bb bbVar, l04.cp cpVar, boolean z, int i, p69.g gVar, cp5 cp5Var, b55 b55Var, p69.b bVar, p69.g gVar2, cm cmVar, Boolean bool) {
        boolean z8;
        Destination destination;
        l04.bb bbVar2;
        boolean z10;
        List listC0;
        Chat chat;
        boolean z11;
        List listBV;
        d52.b9 b9Var = new d52.b9(z, bVar, (byte) 11);
        l04.fq fqVarW = cpVar.W(i);
        String str = fqVarW != null ? fqVarW.B : null;
        b6 b6Var = bbVar.B;
        byte b = 0;
        e58.c6 c6Var = new e58.c6((Object) b6Var, (byte) 2, b);
        bx bxVar = cmVar.C;
        d1 d1Var = cmVar.B;
        l04.bb bbVarV = c8.V(cpVar, str, null, c6Var, b9Var, bxVar, gVar2);
        cp4 cp4Var = cp4.CH;
        if (z) {
            l04.fq fqVarV = cpVar.V("chats");
            if (fqVarV == null || (listBV = fqVarV.D) == null) {
                z8 = false;
            } else {
                l04.bb bbVar3 = (l04.bb) p52.b2.CF(listBV);
                if ((bbVar3 != null ? bbVar3.C : null) instanceof ChatListOnTop) {
                    listBV = p52.b2.BV(listBV, 1);
                }
                if (!listBV.isEmpty()) {
                    Iterator it = listBV.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!b6Var.K(((l04.bb) it.next()).B)) {
                                z8 = false;
                            }
                        }
                    }
                }
                z8 = true;
            }
        } else if (p70.q.H(cp5Var, cp4Var)) {
            if (bbVarV == null) {
                e58.c6 c6Var2 = new e58.c6((Object) b6Var, (byte) 3, b);
                tt ttVar = cmVar.G;
                l04.fq fqVarW2 = cpVar.W(i);
                if (fqVarW2 != null) {
                    if (!p70.q.H(fqVarW2.B, "chats")) {
                        fqVarW2 = null;
                    }
                    if (fqVarW2 != null) {
                        l04.bb bbVar4 = (l04.bb) p52.b2.C3(fqVarW2.D);
                        if (bbVar4 == null) {
                            destination = null;
                        } else {
                            if (!((Boolean) c6Var2.invoke(new l04.bf(bbVar4.B))).booleanValue()) {
                                bbVar4 = null;
                            }
                            if (bbVar4 != null) {
                                destination = bbVar4.C;
                            } else {
                                destination = null;
                            }
                        }
                        Chat chat2 = destination instanceof Chat ? (Chat) destination : null;
                        if (chat2 == null || (bbVar2 = (l04.bb) p52.b2.C4(fqVarW2.D, 1)) == null || !((Boolean) ttVar.invoke(chat2)).booleanValue() || !p70.q.H(c8.G(cpVar, fqVarW2.B, null, c6Var2, new b7.m((byte) 27), gVar2), bbVar2) || !((Boolean) bVar.invoke()).booleanValue()) {
                        }
                    }
                }
                z8 = false;
            }
            z8 = true;
        } else {
            z8 = false;
        }
        if (p70.q.H(cp5Var, cp4Var) && !p70.q.H(bool, Boolean.TRUE)) {
            l04.fq fqVarW3 = cpVar.W(i);
            String str2 = fqVarW3 != null ? fqVarW3.B : null;
            z10 = str2 != null ? str2.equals("chats") : false;
        }
        if (z8) {
            Chat chatB2 = c8.B2(cpVar, null, d1Var, cmVar.D, cmVar.F);
            if (chatB2 != null) {
                listC0 = v.S(new d6((Destination) chatB2, "chats", (l04.bf) null, false, (d0) new ChatOpenedForTyping.AsNewChat(), false, 2, false, false, 940));
            } else {
                l04.fq fqVarV2 = cpVar.V("chats");
                List list = fqVarV2 != null ? fqVarV2.H : null;
                listC0 = p52.b9.CF;
                if (list == null) {
                    list = listC0;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Destination destination2 = ((l04.bb) it2.next()).C;
                    Chat chat3 = destination2 instanceof Chat ? (Chat) destination2 : null;
                    if (chat3 != null) {
                        arrayList.add(chat3);
                    }
                }
                if (c8.J(arrayList, null, d1Var, cmVar.H)) {
                    listC0 = null;
                } else {
                    Chat chat4 = new Chat(b55.T(b55Var, null, null, false, null, true, true, null, false, null, false, null, null, null, null, null, false, bool, false, false, 1834959));
                    l04.bb bbVarM = cpVar.M();
                    String str3 = cpVar.C;
                    if (!(str3 != null ? str3.equals("chats") : false) || bbVarM == null || !l04.b7.BF(bbVarM.C, chat4) || !b6Var.K(bbVarM.B)) {
                        listC0 = v.T(new dd(3, 0, 252, "chats", false, false, false), new d6((Destination) chat4, "chats", (l04.bf) null, true, (d0) null, false, 0, false, false, 1012));
                    }
                }
            }
        } else {
            listC0 = null;
        }
        if (listC0 == null) {
            listC0 = null;
            if (z10 && (chat = (Chat) cmVar.J.invoke(cpVar)) != null) {
                boolean zJ = f.J(cpVar, new l04.bf(i));
                boolean z12 = c8.G(cpVar, "chats", chat, new e58.c6((Object) b6Var, (byte) 8, b), b9Var, gVar2) != null;
                if (!zJ) {
                    z11 = z12;
                }
                d6 d6Var = new d6((Destination) chat, "chats", (l04.bf) null, z11, (d0) new ChatOpenedForTyping.AsNewChat(), false, 1, false, false, 932);
                d7 d7Var = new d7(i, 6);
                if (!zJ || !z12) {
                    d7Var = null;
                }
                listC0 = t.C0(new dk[]{d7Var, d6Var});
            }
            if (listC0 == null) {
                return p52.b2.CZ(P(bbVar, cpVar, i, gVar, b55Var, b9Var, gVar2), v.V(bbVarV != null ? new dc(bbVarV.B, new Chat(f.B0(b55Var)), null, true, 12) : null));
            }
        }
        return listC0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015d  */
    /* JADX WARN: Code duplicated, block: B:115:0x018a  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0135  */
    public static final List P(bb bbVar, l04.cp cpVar, int i, p69.g gVar, b55 b55Var, p69.b bVar, p69.g gVar2) {
        Destination destination;
        Object objPrevious;
        Object next;
        l04.bf bfVar;
        b50 b50Var;
        b50 b50Var2;
        ArrayList arrayList;
        l04.bb bbVar2;
        l04.fq fqVarW = cpVar.W(i);
        byte b = 0;
        b50 b50Var3 = b55Var.F.B() ? null : (b50) gVar.invoke(null);
        l04.bb bbVarG = c8.G(cpVar, fqVarW != null ? fqVarW.B : null, b50Var3 != null ? new Chat(b50Var3) : null, new e58.c6((Object) bbVar.B, (byte) 6, b), bVar, gVar2);
        if (bbVarG == null && ((bbVarG = cpVar.M()) == null || !f.J(cpVar, new l04.bf(i)))) {
            bbVarG = null;
        }
        if (bbVarG != null) {
            int i24 = bbVarG.B;
            l04.bf bfVar2 = null;
            if (fqVarW != null && (arrayList = fqVarW.H) != null && (bbVar2 = (l04.bb) p52.b2.CF(arrayList)) != null) {
                bfVar2 = new l04.bf(bbVar2.B);
            }
            boolean zC = l04.bf.C(i24, bfVar2);
            l04.bb bbVar3 = bbVarG;
            if (!zC) {
                bbVar3 = null;
            }
            if (bbVar3 != null) {
                destination = bbVar3.C;
            } else {
                destination = null;
            }
        } else {
            destination = null;
        }
        Chat chat = destination instanceof Chat ? (Chat) destination : null;
        String strC = null;
        if (chat != null && (b50Var2 = chat.B) != null) {
            strC = b50Var2.C();
        }
        if (b50Var3 == null) {
            b50Var3 = (b50) gVar.invoke(strC != null ? new d36(strC) : null);
        }
        List list = fqVarW != null ? fqVarW.H : null;
        if (list == null) {
            list = p52.b9.CF;
        }
        e58.c6 c6Var = new e58.c6((Object) bbVar.B, (byte) 4, b);
        e58.c6 c6Var2 = new e58.c6(b55Var, (byte) 5);
        Chat chat2 = new Chat(b50Var3);
        List listBV = p52.b2.BV(list, 1);
        ListIterator listIterator = listBV.listIterator(listBV.size());
        do {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
        } while (!l04.b7.BF(((l04.bb) objPrevious).C, chat2));
        l04.bb bbVar4 = (l04.bb) objPrevious;
        Destination destination2 = null;
        if (bbVar4 != null) {
            l04.bb bbVar5 = bbVar4;
            if (((Boolean) c6Var.invoke(new l04.bf(bbVar4.B))).booleanValue()) {
                bbVar5 = null;
            }
            if (bbVar5 != null) {
                destination2 = bbVar5.C;
            }
        }
        l04.bb bbVarQ = bbVarG;
        if (destination2 != null) {
            if ((bbVarG != null ? bbVarG.C : null) instanceof Chat) {
                bbVarQ = c8.Q(bbVarG, list, destination2);
            }
        }
        if (bbVarQ != null) {
            int i39 = bbVarQ.B;
            if (!l04.bf.C(i39, bbVarG != null ? new l04.bf(bbVarG.B) : null) && ((Boolean) c6Var.invoke(new l04.bf(i39))).booleanValue()) {
                bbVarQ = (l04.bb) p52.b2.CF(list);
                if (bbVarQ == null || !(bbVarQ.C instanceof ChatListOnTop)) {
                    bbVarQ = null;
                }
            } else if (bbVarG != null && bbVarG.B == ((l04.bb) p52.b2.CC(list)).B) {
                bbVarQ = bbVarG;
            }
        } else if (bbVarG != null) {
            bbVarQ = bbVarG;
        }
        Destination destination3 = bbVarG != null ? bbVarG.C : null;
        Chat chat3 = destination3 instanceof Chat ? (Chat) destination3 : null;
        if (chat3 != null) {
            if (!((bbVarQ != null ? bbVarQ.C : null) instanceof Chat)) {
                chat3 = null;
            }
        } else {
            chat3 = null;
        }
        Iterator it = list.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (((l04.bb) next).B != i);
        l04.bb bbVar6 = (l04.bb) next;
        if (bbVar6 != null) {
            l04.bb bbVarQ2 = destination2 != null ? c8.Q(bbVar6, list, destination2) : null;
            if (bbVarQ2 != null) {
                int i100 = bbVarQ2.B;
                bfVar = new l04.bf(i100);
                if (i100 == i) {
                    bfVar = null;
                }
            } else {
                bfVar = null;
            }
        } else {
            bfVar = null;
        }
        if (chat3 != null) {
            chat2 = new Chat(c8.L(b50Var3, chat3.B));
        }
        if (bfVar != null) {
            i = bfVar.CF;
        }
        d6 d6Var = new d6((Destination) chat2, (String) null, new l04.bf(i), false, (d0) null, false, 0, false, false, 1018);
        List listS = bbVarQ != null ? c8.S(d6Var, bbVarQ, (l04.bb) p52.b2.CC(list), null) : v.S(d6Var);
        Destination destination4 = bbVar4 != null ? bbVar4.C : null;
        Chat chat4 = !(destination4 instanceof Chat) ? null : (Chat) destination4;
        if (chat4 == null || (b50Var = chat4.B) == null) {
            return listS;
        }
        return p52.b2.CZ(v.S(((Boolean) c6Var.invoke(new l04.bf(bbVar4.B))).booleanValue() ? new dc(bbVar4.B, new Chat((b50) c6Var2.invoke(b50Var)), null, true, 12) : new db(bbVar4.C)), listS);
    }

    public static final int Q(l04.cp cpVar, int i) {
        ArrayList arrayList;
        l04.bb bbVar;
        l04.bf bfVar = new l04.bf(i);
        l04.fq fqVarW = cpVar.W(i);
        String str = fqVarW != null ? fqVarW.B : null;
        if (str != null ? str.equals("incognitoChatApart") : false) {
            bfVar = null;
        }
        if (bfVar != null) {
            return bfVar.CF;
        }
        l04.fq fqVarV = cpVar.V("chats");
        l04.bf bfVar2 = null;
        if (fqVarV != null && (arrayList = fqVarV.H) != null && (bbVar = (l04.bb) p52.b2.CF(arrayList)) != null) {
            bfVar2 = new l04.bf(bbVar.B);
        }
        return bfVar2 != null ? bfVar2.CF : i;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    public static final Boolean R(x xVar, b0 b0Var) {
        boolean z;
        if (b0Var == null) {
            return null;
        }
        h70.b2 b2Var = (h70.b2) xVar.N(b0Var);
        if (b2Var != null && b2Var.K1 != null) {
            z = b2Var.B40() ? false : true;
        }
        return Boolean.valueOf(z);
    }

    public static final mm S(b50 b50Var, b0 b0Var, boolean z, m mVar) {
        bf bfVar = (bf) mVar;
        b2 b2Var = (b2) bfVar.Q(g17.b.B);
        l58.n nVarD = ((l01.bd) bfVar.Q(l01.bf.B)).B.D();
        boolean zM = bfVar.M(z) | bfVar.N(b2Var) | bfVar.L(b50Var) | bfVar.N(nVarD) | bfVar.N(b0Var);
        Object objBV = bfVar.BV();
        byte b = 4;
        if (zM || objBV == l.B) {
            objBV = new d38.bb(b2Var, b50Var, nVarD, b0Var, z, b);
            bfVar.CQ(objBV);
        }
        String strL = l01.b.L(b8.B(mm.class));
        return (mm) l01.b.Q(b8.B(mm.class), strL, null, (p69.g) objBV, bfVar, 4);
    }
}
