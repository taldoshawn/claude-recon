package d75;

import android.view.View;
import c70.jh;
import c70.vn;
import c70.vv;
import c70.wh;
import c84.cl;
import c84.cn;
import c84.cq;
import c84.cs;
import c89.bd;
import d2.bv;
import d2.fn;
import d3.d6;
import d37.b5;
import d38.g4;
import d44.dq;
import d5.d0;
import d52.cf;
import d54.hh;
import d54.mk;
import d54.ss;
import d54.t9;
import d55.h4;
import d64.ch;
import d71.d7;
import d71.gl;
import d71.l6;
import d72.mh;
import d72.n5;
import d72.nh;
import d72.nr;
import d72.pf;
import d73.b0;
import d73.b1;
import d73.v;
import d73.x;
import d73.z;
import d89.cc;
import d89.lg;
import d92.br;
import d98.b15;
import d98.d05;
import d98.d07;
import d98.d08;
import e0.b7;
import e0.g7;
import e32.lv;
import e38.b9;
import e38.bb;
import e38.bc_;
import e38.bg;
import e38.bj;
import e38.bk;
import e38.bm;
import e38.bn;
import e4.cz;
import e4.d3;
import e4.dc;
import e4.dn;
import e50.bp;
import e52.gk;
import e54.cg;
import e71.bz;
import e73.r;
import e89.px;
import f04.fx;
import g51.p;
import g8.c4;
import g86.ff;
import g95.n;
import h0.k0;
import h0.kt;
import h14.dv;
import h14.f6;
import h14.g6;
import h14.h9;
import h34.ds;
import h70.b6;
import h9.bf;
import h9.c6;
import h9.cj;
import h9.ct;
import h9.dl;
import h9.m;
import j6.s;
import j6.w;
import j93.b3;
import j93.b4;
import j93.bh;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k56.cr;
import k56.dp;
import k58.d4;
import k67.f0;
import k67.fq;
import k67.gq;
import m4.cm;
import m90.kb;
import n4.bs;
import n4.l;
import o6.t;
import okhttp3.OkHttpClient;
import org.chromium.net.R;
import p52.b2;
import p70.b8;
import p70.q;
import q20.bq;
import q20.bw;
import q20.bx;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;
    public static volatile i9.d F;
    public static volatile i9.d G;
    public static volatile i9.d H;

    public static final void B(boolean z, int i, l lVar, w wVar, t tVar, bs bsVar, g98.d dVar, m mVar, int i24, int i39) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1514693779);
        int iG = g51.d.G(bfVar, z, i24, i24);
        if ((i24 & 48) == 0) {
            iG |= bfVar.J(fn.X(i)) ? 32 : 16;
        }
        int iDH = g51.d.DH(bfVar, dVar, i24, i39, g51.d.D0(bfVar, bsVar, i24, i39, g51.d.CN(bfVar, tVar, i24, i39, g51.d.C5(bfVar, wVar, i24, i39, g51.d.BB(bfVar, lVar, i24, iG)))));
        if (g51.d.JD(bfVar, iDH)) {
            bfVar.C6();
            if ((i24 & 1) == 0 || bfVar.BC()) {
                if ((i39 & 8) != 0) {
                    wVar = s.CF;
                }
                if ((i39 & 16) != 0) {
                    tVar = null;
                }
                if ((i39 & 32) != 0) {
                    b3 b3Var = b4.B;
                    bsVar = (bs) b4.D(bfVar).X.CF;
                    iDH &= -458753;
                }
                if ((i39 & 64) != 0) {
                    dVar = g98.d.F.B4;
                    iDH &= -3670017;
                }
            } else {
                bfVar.C4();
                if ((i39 & 32) != 0) {
                    iDH &= -458753;
                }
                if ((i39 & 64) != 0) {
                    iDH &= -3670017;
                }
            }
            bfVar.B0();
            if (z) {
                bfVar.CD(1316366623);
                L(wVar, bfVar, (iDH >> 9) & 14);
                bfVar.Z(false);
            } else {
                bfVar.CD(1316450571);
                int iX = fn.X(i);
                w wVar2 = wVar;
                if (iX == 1) {
                    bfVar.CD(-373158367);
                    n.D(dVar, wVar2, 0L, bfVar, ((iDH >> 6) & 112) | ((iDH >> 18) & 14), 4);
                    bfVar.Z(false);
                } else if (iX == 2) {
                    bfVar.CD(-373155585);
                    n.D(g98.d.F.G0, wVar2, 0L, bfVar, (iDH >> 6) & 112, 4);
                    bfVar.Z(false);
                } else if (iX == 3) {
                    bfVar.CD(-373174357);
                    b3 b3Var2 = b4.B;
                    int i100 = iDH >> 3;
                    G(lVar, (bs) b4.D(bfVar).X.CG, wVar, tVar, bfVar, (i100 & 896) | ((iDH >> 6) & 14) | (i100 & 7168));
                    bfVar.Z(false);
                } else if (iX != 4) {
                    bfVar.CD(-373167199);
                    int i101 = iDH >> 3;
                    G(lVar, bsVar, wVar, tVar, bfVar, (i101 & 7168) | ((iDH >> 6) & 14) | ((iDH >> 12) & 112) | (i101 & 896));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-373161343);
                    n.D(g98.d.F.MR, wVar2, 0L, bfVar, (iDH >> 6) & 112, 4);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h(z, i, lVar, wVar, tVar, bsVar, dVar, i24, i39);
        }
    }

    public static final ds B0(d73.n nVar, m mVar) {
        int iBC = BC(nVar.F);
        String strQ = nVar.G;
        if (strQ == null) {
            bf bfVar = (bf) mVar;
            strQ = b5.Q(bfVar, 1744581637, R.string._0_resource_name_obfuscated_res_0x7f1400f9, bfVar, false);
        } else {
            bf bfVar2 = (bf) mVar;
            bfVar2.CD(1744581079);
            bfVar2.Z(false);
        }
        return new ds(BJ(iBC, nVar.F), strQ, g35.f.S(B7(iBC), mVar));
    }

    public static final bk B1(bk bkVar) {
        if (bkVar instanceof bg) {
            return bg.B38((bg) bkVar, 59);
        }
        if (bkVar instanceof bb) {
            bb bbVar = (bb) bkVar;
            return new bb(bbVar.JX, bbVar.JZ, false);
        }
        if (bkVar instanceof b9) {
            return b9.B38((b9) bkVar, null, 27);
        }
        bc_ bc_Var = (bc_) bkVar;
        return new bc_(bc_Var.JX, bc_Var.JZ, false);
    }

    public static final String B2(r rVar, m mVar) {
        List listJ = rVar.J();
        int size = listJ.size();
        if (size == 0) {
            bf bfVar = (bf) mVar;
            return b5.Q(bfVar, -1745405429, R.string._0_resource_name_obfuscated_res_0x7f1412e4, bfVar, false);
        }
        if (size != 1) {
            bf bfVar2 = (bf) mVar;
            bfVar2.CD(-1745401908);
            bfVar2.Z(false);
            return String.valueOf(listJ.size());
        }
        bf bfVar3 = (bf) mVar;
        bfVar3.CD(-1745403526);
        bfVar3.Z(false);
        f60.k kVar = (f60.k) b2.D7(listJ);
        return (String) ((Map) ((cj) rVar.K).getValue()).get(new d30.b(kVar.B, kVar.C));
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0007  */
    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public static final l B3(p69.b bVar, p69.b bVar2, p69.b bVar3, m mVar, int i) {
        int i24;
        if (bVar != null) {
            i24 = R.string._0_resource_name_obfuscated_res_0x7f140c4b;
            if (bVar2 == null) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f140c4e;
                if (bVar == null) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140c4d;
                    if (bVar2 != null) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f140c4a;
                    }
                }
            }
        } else {
            i24 = R.string._0_resource_name_obfuscated_res_0x7f140c4e;
            if (bVar == null) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f140c4d;
                if (bVar2 != null) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140c4a;
                }
            }
        }
        l lVarB = f0.B(new g35.l(i24), mVar, 0);
        bf bfVar = (bf) mVar;
        boolean zL = bfVar.L(lVarB) | bfVar.L(bVar);
        boolean z = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(bVar2)) && (i & 48) != 32) {
            z = false;
        }
        boolean zL2 = bfVar.L(bVar3) | z | zL;
        Object objBV = bfVar.BV();
        if (zL2 || objBV == h9.l.B) {
            objBV = gq.G(lVarB, p52.bk.BC(new p51.k("learn_more", bVar3), new p51.k("send_feedback", bVar), new p51.k("apply", bVar2)), gq.B);
            bfVar.CQ(objBV);
        }
        return (l) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000d  */
    public static final String B4(c89.f0 f0Var, String str, p69.b bVar) {
        String str2 = f0Var.F;
        if (str2 == null) {
            str2 = null;
        } else {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = null;
            }
        }
        if (!bd.D(f0Var.T)) {
            return "its result carries no first-party stamp";
        }
        if (f0Var.H) {
            return "its result is an error";
        }
        if (str2 == null) {
            return "its result names no call";
        }
        if (nh.BQ(str)) {
            return "its result is not bound to this call by its id";
        }
        if (!(str != null ? str2.equals(str) : false)) {
            return "its result is not bound to this call by its id";
        }
        if (((Boolean) bVar.invoke()).booleanValue()) {
            return null;
        }
        return "its call carries no first-party stamp";
    }

    public static final boolean B5(bj bjVar) {
        return (!(bjVar.BN() instanceof bm) || bjVar.M2() == null || bjVar.T3()) ? false : true;
    }

    public static final boolean B6(bj bjVar) {
        if (B5(bjVar)) {
            return true;
        }
        bn bnVarBN = bjVar.BN();
        return (bnVarBN != null ? bnVarBN.R() : null) != null;
    }

    public static final int B7(int i) {
        int iX = fn.X(i);
        if (iX == 1) {
            return R.string._0_resource_name_obfuscated_res_0x7f140274;
        }
        if (iX == 2) {
            return R.string._0_resource_name_obfuscated_res_0x7f140273;
        }
        if (iX != 3) {
            return iX != 4 ? R.string._0_resource_name_obfuscated_res_0x7f140270 : R.string._0_resource_name_obfuscated_res_0x7f140271;
        }
        return R.string._0_resource_name_obfuscated_res_0x7f140272;
    }

    public static p69.k B8() {
        i9.d dVar = H;
        if (dVar != null) {
            return dVar;
        }
        i9.d dVar2 = new i9.d(-2100771440, new e28.b((byte) 4), false);
        H = dVar2;
        return dVar2;
    }

    public static final int B9(e93.b2 b2Var) {
        return b2Var.ordinal() != 0 ? R.string._0_resource_name_obfuscated_res_0x7f140cfc : R.string._0_resource_name_obfuscated_res_0x7f140d08;
    }

    public static final String BB(e57.n nVar) {
        if (nVar instanceof e57.m) {
            return ((e57.m) nVar).B;
        }
        e57.l lVar = (e57.l) nVar;
        return ss.L(lVar.C, lVar.B, "/card/");
    }

    public static final int BC(b1 b1Var) {
        if (!q.H(b1Var, b0.INSTANCE) && !q.H(b1Var, v.INSTANCE)) {
            if (q.H(b1Var, d73.s.INSTANCE)) {
                return 1;
            }
            if (q.H(b1Var, x.INSTANCE) || q.H(b1Var, d73.t.INSTANCE)) {
                return 2;
            }
            if (q.H(b1Var, d73.w.INSTANCE)) {
                return 5;
            }
            if (q.H(b1Var, z.INSTANCE)) {
                return 3;
            }
            if (!(b1Var instanceof d73.r) && b1Var != null) {
                o80.k.X();
                return 0;
            }
        }
        return 4;
    }

    public static final String BD(cq cqVar) {
        if (cqVar instanceof cs) {
            return ((cs) cqVar).H;
        }
        if (cqVar instanceof cn) {
            return ((cn) cqVar).H;
        }
        if (cqVar instanceof cl) {
            return ((cl) cqVar).F;
        }
        return null;
    }

    public static e91.d BF(bf bfVar) {
        float fD7 = ((o6.d) bfVar.Q(cm.H)).D7();
        if (fD7 < 1.0f) {
            fD7 = 1.0f;
        }
        return (e91.d) k67.bc_.Z((p69.g) g51.r.C(bfVar, bfVar.H(fD7), new gl(fD7, (byte) 8)), bfVar);
    }

    public static final boolean BG(lg lgVar) {
        l09.cl clVar = (l09.cl) ((br) lgVar).BV().Z.B.B4.CF.getValue();
        clVar.getClass();
        return clVar.D.contains("webrtc");
    }

    public static final boolean BH(bj bjVar) {
        bn bnVarBN = bjVar.BN();
        bm bmVar = bnVarBN instanceof bm ? (bm) bnVarBN : null;
        return bmVar != null && bmVar.C;
    }

    public static final g98.d BJ(int i, b1 b1Var) {
        int iX = fn.X(i);
        if (iX == 1) {
            return q.H(b1Var, d73.t.INSTANCE) ? g98.d.F.B3 : g98.d.F.B4;
        }
        if (iX == 2) {
            return g98.d.F.G0;
        }
        if (iX != 3) {
            return iX != 4 ? g98.d.F.CQ : g98.d.F.MR;
        }
        return q.H(b1Var, b0.INSTANCE) ? g98.d.F.DX : g98.d.F.H9;
    }

    public static final boolean BK(d27.d dVar) {
        return d27.n.R(dVar, h42.q.CF);
    }

    public static final String BL(e41.k kVar, m mVar) {
        if (kVar instanceof e41.g) {
            bf bfVar = (bf) mVar;
            return b5.Q(bfVar, 1712871136, R.string._0_resource_name_obfuscated_res_0x7f140c4f, bfVar, false);
        }
        if (kVar instanceof e41.j) {
            bf bfVar2 = (bf) mVar;
            bfVar2.CD(1712874381);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140c51, new Object[]{((e41.j) kVar).B}, bfVar2);
            bfVar2.Z(false);
            return strT;
        }
        bf bfVar3 = (bf) mVar;
        bfVar3.CD(1712877789);
        String strS = g35.f.S(((k34.b) bfVar3.Q(k34.c.C)).CF, bfVar3);
        bfVar3.Z(false);
        return strS;
    }

    public static final String BM(String str) {
        return p79.x.F3(str, "/card/", str);
    }

    public static final String BN(k55.j jVar, long j, long j30) {
        p80.n nVar = p80.n.CH;
        p80.n nVarB = p80.h.B(j);
        q02.b3 b3VarF = jVar.F();
        return jVar.B(nVarB, kb.BD(nVarB, b3VarF).B().equals(kb.BD(p80.h.B(j30), b3VarF).B()) ? 1 : 9);
    }

    public static final bx BP(q27.j jVar, String str, OkHttpClient okHttpClient, p69.b bVar) {
        String str2;
        List listJ;
        q20.br brVar = jVar.G;
        q20.bc_ bc_Var = brVar.D;
        q20.bf bfVar = brVar.B;
        if (!p79.b5.BX(bc_Var.B("Upgrade"), "websocket") || !bfVar.H() || ((listJ = okHttpClient.M.J(bfVar)) != null && listJ.isEmpty())) {
            bVar = null;
            break;
        }
        Iterator it = listJ.iterator();
        do {
            if (!it.hasNext()) {
                bVar = null;
                break;
            }
        } while (!q.H(((q20.w) it.next()).B, "sessionKey"));
        if (bVar == null || (str2 = (String) bVar.invoke()) == null) {
            return jVar.C(brVar);
        }
        bq bqVarB = brVar.B();
        bqVarB.D.G(str, str2);
        bx bxVarC = jVar.C(new q20.br(bqVarB));
        bw bwVarJ = bxVarC.J();
        bwVarJ.B = brVar;
        bx bxVar = bxVarC.CP;
        bx bxVarB = null;
        if (bxVar != null) {
            bw bwVarJ2 = bxVar.J();
            bwVarJ2.B = brVar;
            bxVarB = bwVarJ2.B();
        }
        bw.C(bxVarB, "networkResponse");
        bwVarJ.L = bxVarB;
        bwVarJ.N = null;
        return bwVarJ.B();
    }

    public static final void BQ(d27.g gVar, p92.k kVar) {
        if (gVar instanceof d27.d) {
            kVar.G(new e81.bg((d27.d) gVar, null, null, null, 30));
        }
    }

    public static final String BR(String str, boolean z, boolean z8, String str2, m mVar) {
        bf bfVar;
        if (str == null) {
            bf bfVar2 = (bf) mVar;
            str = b5.Q(bfVar2, 461732207, R.string._0_resource_name_obfuscated_res_0x7f140c53, bfVar2, false);
        } else {
            bf bfVar3 = (bf) mVar;
            bfVar3.CD(461731742);
            bfVar3.Z(false);
        }
        if (z || z8) {
            bfVar = (bf) mVar;
            bfVar.CD(461739936);
        } else {
            bfVar = (bf) mVar;
            bfVar.CD(461736981);
            if (str2 == null) {
                bfVar.CD(461737661);
                int iOrdinal = ((k34.b) bfVar.Q(k34.c.B)).ordinal();
                int i = R.string._0_resource_name_obfuscated_res_0x7f140c52;
                if (iOrdinal != 0) {
                    i = R.string._0_resource_name_obfuscated_res_0x7f14229c;
                }
                str2 = g35.f.S(i, bfVar);
            } else {
                bfVar.CD(461737258);
            }
            bfVar.Z(false);
            str = str + " " + str2;
        }
        bfVar.Z(false);
        return str;
    }

    public static final p69.b BS(m mVar) {
        k55.j jVarBV = j78.k.BV(mVar, 0, 1);
        bf bfVar = (bf) mVar;
        boolean zL = bfVar.L(jVarBV);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new e38.bx(jVarBV, (byte) 11);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    public static final w BT(String str, boolean z, h38.g gVar, m mVar, int i, int i24) {
        boolean zBooleanValue;
        bf bfVar = (bf) mVar;
        bfVar.CD(1438916823);
        if ((i24 & 2) != 0) {
            z = false;
        }
        int i39 = i24 & 4;
        h9.bs bsVar = h9.l.B;
        p69.b bVar = gVar;
        if (i39 != 0) {
            Object objBV = bfVar.BV();
            if (objBV == bsVar) {
                objBV = new c26.b5((byte) 13);
                bfVar.CQ(objBV);
            }
            bVar = (p69.b) objBV;
        }
        Object objBV2 = bfVar.BV();
        Object obj = objBV2;
        if (objBV2 == bsVar) {
            boolean[] zArr = {z};
            bfVar.CQ(zArr);
            obj = zArr;
        }
        boolean[] zArr2 = (boolean[]) obj;
        boolean z8 = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.L(str)) && (i & 6) != 4) {
            z8 = false;
        }
        Object objBV3 = bfVar.BV();
        if (z8 || objBV3 == bsVar) {
            objBV3 = zArr2[0] ? d3.h.B(0.0f) : null;
            bfVar.CQ(objBV3);
        }
        d3.g gVar2 = (d3.g) objBV3;
        boolean zN = bfVar.N(zArr2);
        Object objBV4 = bfVar.BV();
        if (zN || objBV4 == bsVar) {
            objBV4 = new e50.bn(zArr2, (byte) 0);
            bfVar.CQ(objBV4);
        }
        h9.j.R((p69.b) objBV4, bfVar);
        s sVar = s.CF;
        if (gVar2 == null) {
            bfVar.Z(false);
            return sVar;
        }
        boolean zL = bfVar.L(gVar2);
        Object objBV5 = bfVar.BV();
        if (zL || objBV5 == bsVar) {
            objBV5 = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV5);
        }
        c6 c6Var = (c6) objBV5;
        if (((Boolean) c6Var.getValue()).booleanValue()) {
            bfVar.Z(false);
            return sVar;
        }
        boolean z10 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.L(bVar)) && (i & 384) != 256) {
            z10 = false;
        }
        boolean zN2 = bfVar.N(gVar2) | z10 | bfVar.L(c6Var);
        Object objBV6 = bfVar.BV();
        if (zN2 || objBV6 == bsVar) {
            objBV6 = new g4(bVar, gVar2, c6Var, (byte) 26);
            bfVar.CQ(objBV6);
        }
        h9.j.L(bfVar, gVar2, (p69.j) objBV6);
        b3 b3Var = b4.B;
        j93.x xVarB = b4.B(bfVar);
        long jN = k3.k.N(xVarB.D4, xVarB.B.B2());
        Boolean boolR = k33.b1.R(str, false);
        if (boolR == null) {
            bfVar.CD(-180367766);
            zBooleanValue = bfVar.Q(cm.N) == o6.r.CG;
            bfVar.Z(false);
        } else {
            bfVar.CD(-180368850);
            bfVar.Z(false);
            zBooleanValue = boolR.booleanValue();
        }
        boolean zK = bfVar.K(jN) | bfVar.M(zBooleanValue) | bfVar.N(gVar2);
        Object objBV7 = bfVar.BV();
        if (zK || objBV7 == bsVar) {
            objBV7 = new bp(jN, gVar2, zBooleanValue);
            bfVar.CQ(objBV7);
        }
        w wVarH = k0.l.H(sVar, (p69.g) objBV7);
        bfVar.Z(false);
        return wVarH;
    }

    public static final void BV(k6.f fVar, boolean z, k2.f fVar2, k3.bk bkVar, float f, int i) {
        j7.c cVarDG = fVar.DG();
        long jS = cVarDG.S();
        cVarDG.L().B();
        try {
            k6.d dVar = (k6.d) cVarDG.CG;
            if (z) {
                dVar.H(-1.0f, 1.0f, g04.b.V(dVar.B.S()));
            }
            k6.d.K(dVar, f, 0.0f, 2);
            k6.h.DB(fVar, bkVar, k2.d.B(fVar2.M(), fVar2.B - f, 0.0f, 2), fVar2.L(), 0.0f, null, i, 56);
        } finally {
            b5.B1(cVarDG, jS);
        }
    }

    public static final e83.s BW(e83.b bVar, p69.g gVar, p69.g gVar2, px pxVar, p69.b bVar2, c4 c4Var, bf bfVar) {
        View view = (View) bfVar.Q(m4.bf.H);
        boolean zBooleanValue = ((Boolean) bfVar.Q(k67.cm.B)).booleanValue();
        boolean zL = bfVar.L(view);
        Object objBV = bfVar.BV();
        Object obj = h9.l.B;
        if (zL || objBV == obj) {
            objBV = new e83.s(view, bVar, bVar2, new cg(c4Var, c4.class, "selectedTexts", "getSelectedTexts()Ljava/util/List;", 0, (byte) 18));
            bfVar.CQ(objBV);
        }
        e83.s sVar = (e83.s) objBV;
        boolean zN = bfVar.N(sVar) | bfVar.N(bVar) | bfVar.L(bVar2) | bfVar.N(c4Var) | bfVar.L(gVar) | bfVar.L(gVar2) | bfVar.L(pxVar) | bfVar.M(zBooleanValue);
        Object objBV2 = bfVar.BV();
        if (zN || objBV2 == obj) {
            objBV2 = new t9((Object) sVar, (Object) bVar, bVar2, (Object) c4Var, (Object) gVar, (Object) gVar2, (Object) pxVar, zBooleanValue, (byte) 2);
            bfVar.CQ(objBV2);
        }
        h9.j.R((p69.b) objBV2, bfVar);
        return sVar;
    }

    public static final e12.w BX(String str, d29.n nVar, b15 b15Var, bf bfVar) {
        g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
        p70.h hVarB = b8.B(e12.w.class);
        g51.n nVarB = p.B(e12.v.class);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = e12.x.CF;
            bfVar.CQ(objBV);
        }
        return (e12.w) l01.b.R(hVarB, "skill_edit_typed", nVarB, (p69.g) ((p70.m) objBV), null, (p69.g) g51.r.C(bfVar, bfVar.L(str) | bfVar.L(nVar) | bfVar.N(b2Var) | bfVar.L(b15Var), new e00.cj((Object) str, (Object) nVar, (Object) b2Var, (Object) b15Var, (byte) 12)), bfVar, 3120, 16);
    }

    public static g51.n BZ() {
        return p.B(e75.r.class);
    }

    public static final void C(d73.n nVar, String str, p69.b bVar, w wVar, boolean z, boolean z8, boolean z10, g95.b bVar2, m mVar, int i, int i24) {
        String strQ;
        String strQ2;
        bf bfVar = (bf) mVar;
        bfVar.CG(728538892);
        g35.c cVar = null;
        int iJ0 = g51.d.J0(bfVar, bVar2, i, i24, g51.d.F5(bfVar, z10, i, i24, g51.d.DN(bfVar, z8, i, i24, g51.d.D6(bfVar, z, i, i24, g51.d.GL(bfVar, null, i, i24, g51.d.C5(bfVar, wVar, i, i24, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, nVar, i, i)))))))));
        if (g51.d.J7(bfVar, iJ0)) {
            if ((i24 & 8) != 0) {
                wVar = s.CF;
            }
            if ((i24 & 32) != 0) {
                z = false;
            }
            if ((i24 & 64) != 0) {
                z8 = false;
            }
            if ((i24 & 128) != 0) {
                z10 = false;
            }
            if ((i24 & 256) != 0) {
                bVar2 = null;
            }
            boolean z11 = nVar.J;
            boolean z12 = !z11;
            p69.b bVar3 = null;
            if (z10 && z11) {
                bVar3 = bVar;
            }
            String strQ3 = nVar.G;
            if (strQ3 == null) {
                strQ3 = b5.Q(bfVar, 46224157, R.string._0_resource_name_obfuscated_res_0x7f1400f9, bfVar, false);
            } else {
                bfVar.CD(46223599);
                bfVar.Z(false);
            }
            int iBC = BC(nVar.F);
            String strS = g35.f.S(B7(iBC), bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140224, bfVar);
            if (z) {
                strQ = b5.Q(bfVar, 46247894, R.string._0_resource_name_obfuscated_res_0x7f1400fa, bfVar, false);
            } else {
                bfVar.CD(1433731153);
                bfVar.Z(false);
                strQ = null;
            }
            int iX = fn.X(iBC);
            j6.m mVar2 = (iX == 1 || iX == 2 || iX == 4) ? j6.c.CK : j6.c.CF;
            d71.b4 b4Var = z10 ? d71.b4.CF : null;
            g95.f fVar = new g95.f(BJ(iBC, nVar.F), null, cVar, null, null, 30);
            e71.br brVarD = g95.d.D(bVar2, bVar3);
            if (z11) {
                bfVar.CD(1434396785);
                bfVar.Z(false);
                strQ2 = null;
            } else {
                strQ2 = b5.Q(bfVar, 46269087, R.string._0_resource_name_obfuscated_res_0x7f1400c1, bfVar, false);
            }
            int i39 = iJ0 << 6;
            n.B(strQ3, strS, i9.k.G(890842687, new d52.r(z12, iBC, str, nVar), bfVar), wVar, bVar, strS2, null, null, false, false, strQ, mVar2, 12.0f, 0, null, null, false, false, false, false, null, null, z8, 0, null, z10, b4Var, null, fVar, z12, strQ2, false, brVarD, bVar3, bfVar, (iJ0 & 7168) | 384 | (57344 & i39) | (i39 & 3670016), 384, ((iJ0 >> 12) & 896) | ((iJ0 >> 6) & 458752), 0, 163570560, 1);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g(nVar, str, bVar, wVar, z, z8, z10, bVar2, i, i24);
        }
    }

    public static final int C0(d27.d dVar) {
        if (d27.n.Q(dVar)) {
            return 1;
        }
        Throwable thB0 = d27.n.B0(dVar);
        g59.s sVarH = thB0 != null ? g59.r.H(thB0) : null;
        if (sVarH == null) {
            return 0;
        }
        int iOrdinal = sVarH.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? 0 : 3;
        }
        return 2;
    }

    public static final e57.n C1(String str) {
        Integer numC7 = p79.b5.C7(p79.x.DZ(str, "/card/", ""), 10);
        if (numC7 == null) {
            return new e57.m(str);
        }
        return new e57.l(p79.x.F3(str, "/card/", str), numC7.intValue());
    }

    public static final void C2(c68.b1 b1Var, int i, String str, String str2, b6 b6Var, vv vvVar) {
        c68.m.H(b1Var, new wh(str2, "", vn.UNSPECIFIED, i, str, 0L, 0, 0, null, null, null, null, null, pf.BP(b6Var), vvVar, null, 41942784));
    }

    public static final void C3(c68.b1 b1Var, String str, b6 b6Var, vv vvVar) {
        C2(b1Var, 5, null, str, b6Var, vvVar);
    }

    public static final void C4(c68.b1 b1Var, String str, int i, boolean z, boolean z8) {
        c68.m.H(b1Var, new jh((byte) 2, i, str, z, z8));
    }

    public static final void C5(int i, c68.b1 b1Var, String str) {
        c68.m.H(b1Var, new c70.d(str, i, (byte) 28));
    }

    public static final void D(d73.n nVar, p69.b bVar, w wVar, g95.b bVar2, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1241431108);
        int iHH = g51.d.HH(bfVar, bVar2, i, 0, g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, nVar, i, i))));
        if (g51.d.JC(bfVar, iHH)) {
            ds dsVarB0 = B0(nVar, bfVar);
            g95.d.B(dsVarB0.B, dsVarB0.C, dsVarB0.D, bVar, wVar, null, null, null, null, nVar.J ? 1 : 2, null, null, null, 0, null, null, null, null, null, null, false, null, null, null, null, false, bVar2, true, bfVar, (iHH << 6) & 64512, 0, 12582912 | ((iHH << 9) & 3670016), 67108320);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.bg((Object) nVar, (Object) bVar, (Object) wVar, (Object) bVar2, i, (byte) 29);
        }
    }

    public static final void F(w wVar, String str, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(23893653);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            j6.l lVar = j6.c.JZ;
            g51.h.B(bfVar, e4.q.B7(d5.t.K(k0.l.D(dn.H(wVar, 1.0f), f3.n.C(h12.c.K)), h12.c.D(bfVar, 6), k3.k.C), 12.0f, 10.0f), dc.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), lVar, bfVar, 54));
            g98.d dVar = g98.d.F.G3;
            b3 b3Var = b4.B;
            g98.j.D(dVar, null, null, g98.l.CH, b4.B(bfVar).B.BQ(), bfVar, 3120, 4);
            kt.C(str, null, b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, b4.D(bfVar).W.B.R, bfVar, iB5 & 14, 0, 131066);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cf(str, wVar, i, (byte) 5);
        }
    }

    public static final void G(l lVar, bs bsVar, w wVar, t tVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1855561197);
        int iC5 = g51.d.C5(bfVar, tVar, i, 0, g51.d.BN(bfVar, wVar, i, 0, g51.d.V(bfVar, bsVar, i, g51.d.F(bfVar, lVar, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            g51.h.B(bfVar, n1.x.B(e4.q.B6(wVar, 12.0f), (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19))), e4.z.D(j6.c.CF, false));
            kt.D(lVar, dn.H(s.CF, 1.0f).TS(dp.CF), 0L, null, tVar != null ? tVar.B : o6.p.W(0L, Float.NaN), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bsVar, bfVar, iC5 & 14, (iC5 << 21) & 234881024, 262124);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.bg((Object) lVar, (Object) bsVar, (Object) wVar, (Object) tVar, i, (byte) 28);
        }
    }

    public static final void H(e71.ct ctVar, String str, boolean z, boolean z8, boolean z10, String str2, String str3, m mVar, int i) {
        l lVarB8;
        i9.d dVarG;
        i9.d dVarG2;
        bf bfVar = (bf) mVar;
        bfVar.CG(1675527704);
        if (g51.d.JD(bfVar, g51.d.DB(bfVar, str3, i, g51.d.CT(bfVar, str2, i, g51.d.CC(bfVar, z10, i, g51.d.BV(bfVar, z8, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str, i, g51.d.H4(bfVar, ctVar, i, i))))))))) {
            b3 b3Var = b4.B;
            bs bsVar = b4.D(bfVar).W.B.L;
            Map mapBR = nr.BR(ctVar, bfVar);
            byte b = 0;
            if (z8 && z10) {
                bfVar.CD(-430602151);
                lVarB8 = nr.B8(ctVar.H, bsVar, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-430600740);
                bfVar.Z(false);
                lVarB8 = ctVar.H;
            }
            if (str2 == null) {
                bfVar.CD(-463607653);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(-463607652);
                dVarG = i9.k.G(1500450461, new bz(str2, str3, b), bfVar);
                bfVar.Z(false);
            }
            int iG = g99.f.G(false, bfVar, 1);
            if (!z8 || z10) {
                bfVar.CD(-462749138);
                bfVar.Z(false);
                dVarG2 = null;
            } else {
                bfVar.CD(-463133631);
                dVarG2 = i9.k.G(-243122634, new ch(bsVar, (byte) 3), bfVar);
                bfVar.Z(false);
            }
            g99.f.C(dVarG, e4.q.B9(cr.B4(s.CF, str), 20.0f, 20.0f, 20.0f, 8.0f), iG, dVarG2, i9.k.G(-1496080240, new dq((Object) ctVar, (Object) bsVar, z, (Object) mapBR, (Object) lVarB8, (byte) 11), bfVar), bfVar, 24576, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.h(ctVar, str, z, z8, z10, str2, str3, i);
        }
    }

    public static final void J(g98.d dVar, String str, w wVar, List list, String str2, m mVar, int i, int i24) {
        long jBQ;
        long j;
        d5.b5 b5VarB;
        bf bfVar = (bf) mVar;
        bfVar.CG(577364505);
        if (g51.d.J8(bfVar, g51.d.CN(bfVar, str2, i, i24, g51.d.HH(bfVar, list, i, i24, g51.d.BN(bfVar, wVar, i, i24, g51.d.V(bfVar, str, i, g51.d.F(bfVar, dVar, i, i))))))) {
            if ((i24 & 16) != 0) {
                str2 = null;
            }
            boolean zBooleanValue = ((Boolean) bfVar.Q(gk.B)).booleanValue();
            b3 b3Var = b4.B;
            bs bsVar = b4.D(bfVar).W.B.N;
            if (zBooleanValue) {
                bfVar.CD(796519364);
                jBQ = b4.B(bfVar).B.DR();
            } else {
                bfVar.CD(796520518);
                jBQ = b4.B(bfVar).B.BQ();
            }
            bfVar.Z(false);
            if (zBooleanValue) {
                bfVar.CD(796522724);
                bfVar.Z(false);
                j = 0;
            } else {
                bfVar.CD(796523871);
                j = b4.B(bfVar).D3;
                bfVar.Z(false);
            }
            b4.B.getClass();
            f3.l lVar = b3.L;
            if (zBooleanValue) {
                bfVar.CD(-1077436860);
                bfVar.Z(false);
                b5VarB = null;
            } else {
                bfVar.CD(796528332);
                b5VarB = d5.t.B(1.0f, b4.B(bfVar).DH);
                bfVar.Z(false);
            }
            w wVarH = dn.H(wVar, 1.0f);
            w wVarR = s.CF;
            if (zBooleanValue) {
                bfVar.CD(796532458);
                wVarR = gk.R(wVarR, null, bfVar, 6, 1);
            } else {
                bfVar.CD(796533185);
            }
            bfVar.Z(false);
            long j30 = jBQ;
            k0.B(wVarH.TS(wVarR), lVar, j, j30, 0.0f, b5VarB, i9.k.G(1572495518, new cc(list, bsVar, dVar, jBQ, str2, str, (byte) 1), bfVar), bfVar, 12582912, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bv((byte) 8, i, i24, (Object) dVar, (Object) wVar, (Object) list, (Object) str2, str);
        }
    }

    public static final void K(k58.bb bbVar, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1069635896);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(bbVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(wVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            int i39 = i24 & 14;
            boolean zJ = k58.bb.J(bfVar);
            boolean z = i39 == 4;
            Object objBV = bfVar.BV();
            if (z || objBV == h9.l.B) {
                objBV = new hh(bbVar, (byte) 8);
                bfVar.CQ(objBV);
            }
            int i100 = i39 | 384;
            if (d4.C(bbVar, zJ, null, (p69.b) objBV, bfVar, i100, 0)) {
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new h4(bbVar, wVar, i, (byte) 2);
                    return;
                }
                return;
            }
            com.anthropic.claude.chat.navigation.c.B(bbVar, wVar, true, bfVar, i100 | (i24 & 112), 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            ctVarB6.F = new h4(bbVar, wVar, i, (byte) 3);
        }
    }

    public static final void L(w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1148433029);
        if (g51.d.J9(bfVar, g51.d.P(bfVar, wVar, i, 0, i))) {
            g51.h.B(bfVar, e4.q.B7(wVar, 6.0f, 12.0f), e4.b5.B(new e4.m(4.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            s sVar = s.CF;
            w wVarK = dn.K(dn.H(sVar, 0.7f), 3.0f);
            b3 b3Var = b4.B;
            e4.z.B(d5.t.K(wVarK, b4.B(bfVar).DC, f3.n.C(1.0f)), bfVar, 0);
            e4.z.B(d5.t.K(dn.K(dn.H(sVar, 0.9f), 3.0f), b4.B(bfVar).DC, f3.n.C(2.0f)), bfVar, 0);
            e4.z.B(d5.t.K(dn.K(dn.H(sVar, 0.6f), 3.0f), b4.B(bfVar).DC, f3.n.C(1.0f)), bfVar, 0);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.cc(wVar, i, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0151  */
    public static final void M(final f0.b8 b8Var, final w wVar, cz czVar, final f0.m mVar, final int i, final float f, final j6.f fVar, final g7 g7Var, final boolean z, final boolean z8, final l7.b bVar, final e1.q qVar, final d5.cz czVar2, final b7 b7Var, p69.l lVar, m mVar2, final int i24, final int i39, final int i100) {
        boolean z10;
        int i101;
        cz d3Var = czVar;
        bf bfVar = (bf) mVar2;
        bfVar.CG(-1864473085);
        int i102 = i24;
        if ((i24 & 6) == 0) {
            i102 = (bfVar.L(b8Var) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i102 |= bfVar.L(wVar) ? 32 : 16;
        }
        int i103 = i100 & 4;
        if (i103 != 0) {
            i102 |= 384;
        } else if ((i24 & 384) == 0) {
            i102 |= bfVar.L(d3Var) ? 256 : 128;
        }
        int i104 = i100 & 8;
        if (i104 != 0) {
            i102 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i102 |= bfVar.L(mVar) ? 2048 : 1024;
        }
        int i105 = i100 & 16;
        if (i105 != 0) {
            i102 |= 24576;
        } else if ((i24 & 24576) == 0) {
            i102 |= bfVar.J(i) ? 16384 : 8192;
        }
        int i106 = i100 & 32;
        if (i106 != 0) {
            i102 |= 196608;
        } else if ((i24 & 196608) == 0) {
            i102 |= bfVar.H(f) ? 131072 : 65536;
        }
        int i107 = i100 & 64;
        if (i107 != 0) {
            i102 |= 1572864;
        } else if ((i24 & 1572864) == 0) {
            i102 |= bfVar.L(fVar) ? 1048576 : 524288;
        }
        if ((i24 & 12582912) == 0) {
            i102 |= bfVar.L(g7Var) ? 8388608 : 4194304;
        }
        int i108 = i100 & 256;
        if (i108 != 0) {
            i102 |= 100663296;
        } else if ((i24 & 100663296) == 0) {
            i102 |= bfVar.M(z) ? 67108864 : 33554432;
        }
        int i109 = i100 & 512;
        if (i109 != 0) {
            i102 |= 805306368;
        } else if ((i24 & 805306368) == 0) {
            i102 |= bfVar.M(z8) ? 536870912 : 268435456;
        }
        int i110 = i39 | 6;
        if ((i39 & 48) == 0) {
            i110 = i39 | 22;
        }
        int i111 = i100 & 4096;
        if (i111 != 0) {
            i110 |= 384;
        } else if ((i39 & 384) == 0) {
            i110 |= bfVar.L(qVar) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i110 |= 1024;
        }
        if ((i39 & 24576) == 0) {
            int i112 = 8192;
            if ((i100 & 16384) == 0 && bfVar.L(b7Var)) {
                i112 = 16384;
            }
            i110 |= i112;
        }
        if ((i39 & 196608) == 0) {
            i110 |= bfVar.N(lVar) ? 131072 : 65536;
        }
        if ((306783379 & i102) == 306783378) {
            z10 = (74899 & i110) != 74898;
        }
        if (bfVar.C1(z10, i102 & 1)) {
            bfVar.C6();
            if ((i24 & 1) == 0 || bfVar.BC()) {
                if (i103 != 0) {
                    d3Var = new d3(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i104 != 0) {
                    mVar = f0.k.B;
                }
                if (i105 != 0) {
                    i = 0;
                }
                if (i106 != 0) {
                    f = 0.0f;
                }
                if (i107 != 0) {
                    fVar = j6.c.JZ;
                }
                if (i108 != 0) {
                    z = true;
                }
                if (i109 != 0) {
                    z8 = false;
                }
                int i113 = (i102 & 14) | 432;
                o6.r rVar = (o6.r) bfVar.Q(cm.N);
                boolean z11 = true;
                if ((((i113 & 14) ^ 6) <= 4 || !bfVar.L(b8Var)) && (i113 & 6) != 4) {
                    z11 = false;
                }
                boolean zJ = bfVar.J(rVar.ordinal()) | z11;
                Object objBV = bfVar.BV();
                if (zJ || objBV == h9.l.B) {
                    objBV = new f0.c(b8Var, rVar);
                    bfVar.CQ(objBV);
                }
                bVar = (f0.c) objBV;
                if (i111 != 0) {
                    qVar = e1.q.D;
                }
                czVar2 = d0.C(bfVar);
                i101 = i110 & (-7281);
                if ((i100 & 16384) != 0) {
                    b7Var = d74.bm.BR(b8Var, bfVar, (i102 & 14) | 48);
                    i101 = i110 & (-64625);
                }
            } else {
                bfVar.C4();
                i101 = i110 & (-7281);
                if ((i100 & 16384) != 0) {
                    i101 = i110 & (-64625);
                }
            }
            bfVar.B0();
            int i114 = i102 >> 6;
            int i115 = i102 << 12;
            int i116 = ((i102 >> 18) & 7168) | ((i102 >> 3) & 14) | 24576 | ((i102 << 3) & 112) | (i102 & 896) | (i114 & 458752) | (i114 & 3670016) | (234881024 & i115) | (i115 & 1879048192);
            int i117 = ((i102 >> 9) & 14) | 3072;
            int i118 = i101 << 6;
            d74.x.G(wVar, b8Var, d3Var, z8, g7Var, z, czVar2, i, f, mVar, bVar, fVar, qVar, b7Var, lVar, bfVar, i116, (i118 & 29360128) | (i114 & 57344) | i117 | (i118 & 896) | ((i101 << 9) & 458752) | (i118 & 3670016));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final i9.d dVar = (i9.d) lVar;
            final cz czVar3 = d3Var;
            ctVarB5.F = new p69.j() { // from class: f0.r
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    d75.j.M(b8Var, wVar, czVar3, mVar, i, f, fVar, g7Var, z, z8, bVar, qVar, czVar2, b7Var, dVar, (h9.m) obj, iC2, iC3, i100);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void N(String str, d3 d3Var, m mVar, int i) {
        bf bfVar;
        bf bfVar2 = (bf) mVar;
        bfVar2.CG(60992640);
        int iV = g51.d.V(bfVar2, d3Var, i, g51.d.F(bfVar2, str, i, i));
        if (g51.d.J6(bfVar2, iV)) {
            bfVar = bfVar2;
            h95.cn.G(str, null, (p69.g) g51.r.C(bfVar2, false, new d50.v((byte) 1)), null, dn.F(s.CF, 1.0f), d3Var, null, 0L, null, null, null, false, false, false, null, null, null, false, bfVar, (iV & 14) | 25008 | ((iV << 12) & 458752), 0, 0, 4194248);
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.b1(str, d3Var, i, (byte) 7);
        }
    }

    public static final void P(String str, boolean z, int i, p69.b bVar, m mVar) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1653906795);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            g6 g6VarC4 = f93.h.C4(h9.CH, null, f6.CJ, true, null, false, null, null, null, null, null, bVar, bfVar, 3462, iGB & 896, 4082);
            byte b = 3;
            h14.gk.C(g6VarC4, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140bc9, bfVar), null, null, null, 0, null, null, g82.q.D(null, null, (p69.b) g51.r.C(bfVar, bfVar.N(g6VarC4), new mh(g6VarC4, b)), bfVar, 3), null, null, null, null, false, false, null, 0.0f, false, null, i9.k.G(-2012636360, new d7(z, str, g6VarC4, b), bfVar), bfVar, 8, 805306368, 524028);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new mk(str, z, bVar, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0088  */
    /* JADX WARN: Code duplicated, block: B:6:0x005f  */
    public static final void Q(final boolean z, final e71.ct ctVar, final String str, final String str2, final String str3, final boolean z8, p69.b bVar, final p69.b bVar2, final boolean z10, float f, final i9.d dVar, m mVar, int i, int i24) {
        boolean z11;
        boolean z12;
        w wVarD;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1897026661);
        int iFP = g51.d.FP(bfVar, f, i, g51.d.FB(bfVar, z10, i, g51.d.GT(bfVar, bVar2, i, g51.d.GQ(bfVar, bVar, i, g51.d.CV(bfVar, z8, i, g51.d.CB(bfVar, str3, i, g51.d.BT(bfVar, str2, i, g51.d.BB(bfVar, str, i, g51.d.H7(bfVar, ctVar, i, g51.d.G(bfVar, z, i, i))))))))));
        int iG5 = g51.d.G5(bfVar, dVar, i24, i24);
        if ((306783379 & iFP) == 306783378) {
            z11 = (iG5 & 3) != 2;
        }
        if (bfVar.C1(z11, iFP & 1)) {
            d6 d6VarB9 = d3.h.B9(Boolean.valueOf(z), "McpApp header", bfVar, (iFP & 14) | 48, 0);
            if (!z) {
                z12 = ((Boolean) d6VarB9.B.D()).booleanValue() ? false : true;
            }
            w wVarC7 = n5.C7(bVar2, bVar, z12, bfVar, 0);
            s sVar = s.CF;
            w wVarH = dn.H(sVar, 1.0f);
            if (z) {
                bfVar.CD(-1976457923);
                w wVarB8 = e4.q.B8(sVar, f, 0.0f, 2);
                b4.B.getClass();
                wVarD = k0.l.D(wVarB8, bh.B4(b3.N));
                bfVar.Z(false);
            } else {
                bfVar.CD(-1976456669);
                bfVar.Z(false);
                wVarD = sVar;
            }
            w wVarTS = wVarH.TS(wVarD);
            if (wVarC7 == null) {
                bfVar.CD(-1976455167);
                wVarC7 = n1.x.C(sVar, true, (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-1976455725);
                bfVar.Z(false);
            }
            d2.r.C(d6VarB9, e4.q.B8(wVarTS.TS(wVarC7), z ? 0.0f : f, 0.0f, 2), (p69.g) g51.r.C(bfVar, false, new e67.k((byte) 27)), null, null, i9.k.G(-571142410, new p69.l() { // from class: e71.bw
                @Override // p69.l
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    h9.m mVar2 = (h9.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    int iW = g51.d.W(mVar2, zBooleanValue, iIntValue, iIntValue);
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((iW & 145) != 144, iW & 1)) {
                        j6.w wVarB = j6.s.CF;
                        if (zBooleanValue == z) {
                            bfVar2.CD(887962110);
                        } else {
                            bfVar2.CD(887962862);
                            wVarB = n1.x.B(wVarB, (p69.g) g51.r.C(bfVar2, false, new d50.v((byte) 19)));
                        }
                        bfVar2.Z(false);
                        g51.h.B(bfVar2, wVarB, e4.z.D(j6.c.CF, false));
                        if (zBooleanValue) {
                            bfVar2.CD(-60859446);
                            d75.j.H(ctVar, str, z8, bVar2 != null, z10, str2, str3, bfVar2, 0);
                            bfVar2.Z(false);
                        } else {
                            e8.l.B5(bfVar2, -60702400, 0, dVar, bfVar2);
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(true);
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 196992, 12);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e71.bx(z, ctVar, str, str2, str3, z8, bVar, bVar2, z10, f, dVar, i, i24);
        }
    }

    public static final void R(String str, boolean z, l lVar, k26.bh bhVar, l lVar2, w wVar, h9.bm bmVar, i9.d dVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1256724465);
        int iGT = g51.d.GT(bfVar, dVar, i, g51.d.DM(bfVar, bmVar, i, 0, g51.d.D5(bfVar, wVar, i, 0, g51.d.CB(bfVar, lVar2, i, g51.d.BT(bfVar, bhVar, i, g51.d.BB(bfVar, lVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, str, i, i))))))));
        if (g51.d.JB(bfVar, iGT)) {
            o6.d dVar2 = (o6.d) bfVar.Q(cm.H);
            long jBP = k67.bc_.BP(bfVar);
            boolean zD = g51.r.D(iGT, 1048576) | bfVar.K(jBP) | bfVar.L(dVar2);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                objBV = dl.C(new d57.g((Object) bmVar, jBP, (Object) dVar2, (byte) 2));
                bfVar.CQ(objBV);
            }
            h9.dq dqVar = (h9.dq) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h0.ct.M(1, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV2;
            boolean zBZ = fq.BZ(1500L, bfVar, 6);
            boolean zBZ2 = fq.BZ(1600L, bfVar, 6);
            g51.h.B(bfVar, dn.H(wVar, 1.0f), e4.z.D(j6.c.CN, false));
            lv.C(new d3(16.0f, 16.0f, 16.0f, 16.0f), fx.B9(dn.B4(s.CF, 0.0f, 640.0f, 1), o6.k.D(jBP), ((Boolean) dqVar.getValue()).booleanValue() ? bmVar : null, 0.0f, 8), i9.k.G(1588537864, new e41.q(dVar2, dqVar, cfVar, z, zBZ2, lVar, bhVar, zBZ, str, dVar, lVar2), bfVar), bfVar, 390, 0);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d44.dl(str, z, lVar, bhVar, lVar2, wVar, bmVar, dVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    /* JADX WARN: Code duplicated, block: B:6:0x005a  */
    public static final void S(String str, k26.bh bhVar, e41.k kVar, e41.p pVar, w wVar, e41.k kVar2, String str2, p69.b bVar, h9.bm bmVar, m mVar, int i, int i24, int i39) {
        boolean z;
        l lVarB3;
        boolean z8;
        boolean z10;
        bf bfVar = (bf) mVar;
        bfVar.CG(-638507922);
        int iG3 = g51.d.G3(bfVar, bmVar, i, i39, g51.d.H0(bfVar, bVar, i, i39, g51.d.F4(bfVar, str2, i, i39, g51.d.HS(bfVar, kVar2, i, i39, g51.d.D5(bfVar, null, i, i39, g51.d.CN(bfVar, wVar, i, i39, g51.d.HF(bfVar, pVar, i, g51.d.HB(bfVar, kVar, i, g51.d.V(bfVar, bhVar, i, g51.d.F(bfVar, str, i, i))))))))));
        int i100 = i24 | 6;
        if ((306783379 & iG3) == 306783378) {
            z = (i100 & 3) != 2;
        }
        if (bfVar.C1(z, iG3 & 1)) {
            if ((i39 & 64) != 0) {
                kVar2 = null;
            }
            if ((i39 & 128) != 0) {
                str2 = null;
            }
            if ((i39 & 256) != 0) {
                bVar = (p69.b) g51.r.C(bfVar, false, new e36.b0((byte) 22));
            }
            e41.m mVar2 = pVar instanceof e41.m ? (e41.m) pVar : null;
            if (pVar instanceof e41.n) {
                bfVar.CD(621628199);
                e41.n nVar = (e41.n) pVar;
                p69.b bVar2 = nVar.C;
                if (bVar2 == null) {
                    bfVar.CD(621628198);
                    bfVar.Z(false);
                    lVarB3 = null;
                } else {
                    bfVar.CD(621628199);
                    lVarB3 = B3(nVar.B, null, bVar2, bfVar, 48);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(574245801);
                e41.m mVar3 = (e41.m) pVar;
                p69.b bVar3 = mVar3.C;
                if (mVar3.B == null) {
                    bVar3 = null;
                }
                lVarB3 = B3(bVar3, mVar3.F, mVar3.D, bfVar, 0);
                bfVar.Z(false);
            }
            boolean z11 = kVar instanceof e41.h;
            if (z11) {
                z8 = kVar2 == null;
            }
            bfVar.CD(574251371);
            int i101 = R.string._0_resource_name_obfuscated_res_0x7f140c55;
            if (mVar2 != null) {
                i101 = R.string._0_resource_name_obfuscated_res_0x7f140c4c;
            }
            String strS = g35.f.S(i101, bfVar);
            bfVar.Z(false);
            boolean z12 = mVar2 != null;
            boolean z13 = !z8;
            e41.h hVar = z11 ? (e41.h) kVar : null;
            if (hVar != null) {
                z10 = hVar.B;
            }
            e41.h hVar2 = z11 ? (e41.h) kVar : null;
            R(strS, z12, e41.l.B(BR(str, z13, z10, hVar2 != null ? hVar2.C : null, bfVar), str2, null, bVar, bfVar, ((iG3 >> 18) & 112) | ((i100 << 9) & 7168) | ((iG3 >> 12) & 57344), 4), bhVar, lVarB3, wVar, bmVar, i9.k.G(-292091862, new d48.c((Object) kVar, (Object) mVar2, (Object) kVar2, (Object) pVar, (Object) lVarB3, (byte) 26), bfVar), bfVar, ((iG3 << 6) & 7168) | 12582912 | ((iG3 << 3) & 458752) | ((iG3 >> 9) & 3670016));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d81.h(str, bhVar, kVar, pVar, wVar, kVar2, str2, bVar, bmVar, i, i24, i39);
        }
    }

    public static final void T(final d07 d07Var, final boolean z, final boolean z8, final p69.b bVar, final p69.b bVar2, m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1576938162);
        int iGJ = g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, bVar, i, g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, d07Var, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            if (d07Var instanceof d05) {
                String str = ((d05) d07Var).J;
                if (d08.K(str)) {
                    bfVar.CD(-212220314);
                    P(str, z8, ((iGJ >> 3) & 112) | ((iGJ >> 6) & 896), bVar2, bfVar);
                    bfVar.Z(false);
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b = 0;
                    jVar = new p69.j() { // from class: e00.ks
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj2).intValue();
                                    int iC2 = h9.j.C2(i24 | 1);
                                    d75.j.T(d07Var, z, z8, bVar, bVar2, (h9.m) obj, iC2);
                                    break;
                                default:
                                    ((Integer) obj2).intValue();
                                    int iC3 = h9.j.C2(i24 | 1);
                                    d75.j.T(d07Var, z, z8, bVar, bVar2, (h9.m) obj, iC3);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
                ctVarB5.F = jVar;
            }
            bfVar.CD(-212114604);
            bfVar.Z(false);
            g6 g6VarC4 = f93.h.C4(h9.CH, null, f6.CJ, true, null, false, null, null, null, null, null, bVar2, bfVar, 3462, (iGJ >> 6) & 896, 4082);
            dv.B(g6VarC4, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140bc9, bfVar), null, null, false, null, null, 0, null, null, null, null, null, null, null, null, false, false, false, false, 0.0f, i9.k.G(-492345520, new e00.kt(g6VarC4, d07Var, z8, z, bVar), bfVar), bfVar, 8, 0, 48, 2097148);
        } else {
            bfVar.C4();
        }
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: e00.ks
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).intValue();
                            int iC2 = h9.j.C2(i24 | 1);
                            d75.j.T(d07Var, z, z8, bVar, bVar2, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            int iC3 = h9.j.C2(i24 | 1);
                            d75.j.T(d07Var, z, z8, bVar, bVar2, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void V(p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(596278543);
        int iG5 = g51.d.G5(bfVar, bVar, i, i);
        if (g51.d.J9(bfVar, iG5)) {
            g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140c50, bfVar), null, false, null, g86.br.CH, null, null, null, null, 0, null, null, null, bVar, bfVar, 24576, (iG5 << 9) & 7168, 8174);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.v(bVar, false, i, (byte) 19);
        }
    }

    public static final void W(String str, p69.b bVar, cz czVar, w wVar, m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-970487697);
        int iC5 = g51.d.C5(bfVar, wVar, i, i24, g51.d.BB(bfVar, czVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            int i39 = i24 & 8;
            s sVar = s.CF;
            if (i39 != 0) {
                wVar = sVar;
            }
            d3 d3Var = h0.b3.B;
            float fR = e4.q.R(h0.b3.C, (o6.r) bfVar.Q(cm.N));
            b3 b3Var = b4.B;
            ff.C(bVar, e4.q.B3(e4.q.BB(e4.q.B5(sVar, czVar), 0.0f, 4.0f, 0.0f, 0.0f, 13), (-fR) + 0.0f, 0.0f, 2).TS(wVar), false, null, h0.b3.G(0L, b4.B(bfVar).B.BW(), 0L, bfVar, 13), null, null, null, null, false, i9.k.G(300419242, new d51.bx(str, (byte) 6), bfVar), bfVar, (iC5 >> 3) & 14, 6, 1004);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d56.bn(str, bVar, czVar, wVar, i, i24);
        }
    }

    public static final void X(f04.bs bsVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(80170459);
        int iF = g51.d.F(bfVar, bsVar, i, i);
        if (g51.d.J9(bfVar, iF)) {
            h9.j.J(bsVar, (p69.g) g51.r.C(bfVar, g51.r.D(iF, 4), new f04.bm(bsVar, (byte) 1)), bfVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e90.br(bsVar, i, (byte) 6);
        }
    }

    public static final w Z(w wVar, int i, e19.x xVar) {
        return m1.x.P(wVar, new l6(i, (Object) xVar, (byte) 2));
    }
}
