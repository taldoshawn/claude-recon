package h04;

import b05.cc;
import c70.pr;
import c70.pz;
import d2.fn;
import d47.cg;
import d5.c7;
import d5.t;
import d51.cn;
import d54.gm;
import d54.v7;
import d55.g0;
import d56.z;
import d71.l8;
import d71.qd;
import d72.nh;
import d89.jm;
import d94.r;
import e00.fq;
import e4.d3;
import e4.dc;
import e4.df;
import f02.b3;
import f04.f0;
import f13.c2;
import f25.c5;
import f36.bh9;
import f36.fw;
import f36.ts;
import f36.zj;
import f53.n;
import g16.b2;
import g51.h;
import g51.p;
import g86.d2;
import g99.f;
import h0.cs;
import h0.kt;
import h01.bm;
import h11.b1;
import h34.hl;
import h35.b7;
import h35.c9;
import h48.ds;
import h48.fg;
import h48.fv;
import h48.g5;
import h75.l6;
import h75.l7;
import h75.lm;
import h82.dn;
import h85.d6;
import h87.b9;
import h88.cf;
import h88.dq;
import h9.bf;
import h9.c6;
import h9.ct;
import h9.j;
import h9.m;
import i00.bv;
import i13.c0;
import i36.bj;
import i36.dw;
import i54.cj;
import i75.c1;
import i88.bw;
import i88.bx;
import i88.bz;
import i9.d;
import i9.k;
import j6.w;
import j77.b0;
import j93.b4;
import j93.bh;
import j93.d9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k32.cl;
import k51.h6;
import k51.hp;
import k51.hs;
import k56.cr;
import k56.h8;
import k56.j1;
import k56.k8;
import k67.bc_;
import k84.dk;
import m4.cm;
import n4.bs;
import okhttp3.OkHttpClient;
import org.chromium.net.R;
import p51.l;
import p52.bl;
import p70.b8;
import p70.q;
import p76.v;
import p79.b5;
import p79.x;
import q20.bn;
import q20.s;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static volatile i9.d B;

    public static final void B(String str, i9.d dVar, i9.d dVar2, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1039281568);
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, dVar2, i, g51.d.G7(bfVar, dVar, i, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            i9.d dVar3 = bm.B;
            if (dVar3 == null) {
                dVar3 = new i9.d(-1662173765, new fv((byte) 7), false);
                bm.B = dVar3;
            }
            b1.C(wVar, str, dVar3, null, null, null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(1233816678, new b3(str, dVar2, dVar, (byte) 2), bfVar), bfVar, ((iC5 >> 9) & 14) | 384 | ((iC5 << 3) & 112), 3072, 8184);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new n((Object) str, (Object) dVar, (Object) dVar2, (Object) wVar, i, (byte) 24);
        }
    }

    public static final String B0(String str) {
        Object lVar;
        try {
            p66.c.H.getClass();
            lVar = b5.BS(p66.c.B(p66.c.K.F(3), str, 0, 6), 0, 0, 3);
        } catch (Throwable th) {
            lVar = new l(th);
        }
        if (lVar instanceof l) {
            lVar = null;
        }
        return (String) lVar;
    }

    public static final boolean B1(bz bzVar) {
        return bzVar.C() && bzVar.D() == 1;
    }

    public static cf B2() {
        return dn.JX;
    }

    public static d6 B3(v7 v7Var, final String str, final boolean z, final b9 b9Var, final boolean z8, final String str2, float f, int i) {
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            f = 24.0f;
        }
        cc ccVar = (cc) v7Var.CN;
        final float f22 = f;
        return new d6(ccVar, new p69.g() { // from class: h85.d2
            @Override // p69.g
            public final Object invoke(Object obj) {
                l lVar = (l) obj;
                float f59 = f22;
                float fMin = Math.min(lVar.B43(f59), lVar.B41(f59));
                boolean zB42 = lVar.B42(f59, f59);
                return new bn(lVar.B43(fMin), lVar.B41(fMin), zB42 ? 1 : 0, new d3(lVar, fMin, str, b9Var, z, z8, zB42, str2), 4);
            }
        });
    }

    public static final int B4(Object obj) {
        return System.identityHashCode(obj);
    }

    public static final boolean B5(String str) {
        return str.length() > 2000 || b5.BT(str).length > 2000;
    }

    public static final int B6(i47.f fVar) {
        if (fVar instanceof i47.b) {
            return 2;
        }
        if (q.H(fVar, i47.d.CH)) {
            return 3;
        }
        if (q.H(fVar, i47.c.CH)) {
            return 1;
        }
        o80.k.X();
        return 0;
    }

    public static final bv B7(bv bvVar, bv bvVar2) {
        while (bvVar != null && bvVar != bvVar2) {
            bv bvVar3 = bvVar.G;
            if (bvVar3 != null) {
                return bvVar3;
            }
            bvVar = bvVar.B;
        }
        return null;
    }

    public static final String B8(i47.n nVar, m mVar) {
        bf bfVar;
        int i;
        int i24;
        if (q.H(nVar, i47.k.CH)) {
            bfVar = (bf) mVar;
            i = -1958716;
            i24 = R.string._0_resource_name_obfuscated_res_0x7f14185e;
        } else {
            if (!q.H(nVar, i47.m.CH)) {
                if (!(nVar instanceof i47.l)) {
                    throw d37.b5.W(-1960111, false, (bf) mVar);
                }
                bf bfVar2 = (bf) mVar;
                bfVar2.CD(-60506914);
                String strQ = ((i47.l) nVar).B;
                if (strQ == null) {
                    strQ = d37.b5.Q(bfVar2, -1951464, R.string._0_resource_name_obfuscated_res_0x7f141859, bfVar2, false);
                } else {
                    bfVar2.CD(-1951836);
                    bfVar2.Z(false);
                }
                bfVar2.Z(false);
                return strQ;
            }
            bfVar = (bf) mVar;
            i = -1955361;
            i24 = R.string._0_resource_name_obfuscated_res_0x7f141856;
        }
        return d37.b5.Q(bfVar, i, i24, bfVar, false);
    }

    public static lm B9(g56.b1 b1Var, fg fgVar) {
        String str = b1Var.C.C;
        if (str == null) {
            return null;
        }
        cl clVar = new cl(str);
        if (!x.CF(clVar.B, "@", false)) {
            clVar = null;
        }
        String str2 = clVar != null ? clVar.B : null;
        if (str2 == null) {
            return null;
        }
        l7.B.getClass();
        return new lm(b1Var, str2, fgVar, l6.C);
    }

    public static final i47.l BB(m mVar) {
        return new i47.l(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141855, mVar));
    }

    public static final i36.n BC(b2 b2Var, cg cgVar) {
        OkHttpClient okHttpClient = (OkHttpClient) b2Var.G(OkHttpClient.class, g16.b1.G);
        String str = (String) cgVar.invoke(b2Var);
        String str2 = (String) b2Var.G(String.class, g16.b1.N);
        q14.c cVar = (q14.c) b2Var.G(q14.c.class, null);
        bn bnVarC = okHttpClient.C();
        bnVarC.C = new s();
        bnVarC.D.add(new r(str, (byte) 2));
        return new i36.n(new c99.f(new i22.k(new c0(new OkHttpClient(bnVarC)), str2, cVar, new c98.m(cVar))));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public static final h30.l BD(String str, m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        b2 b2Var = (b2) bfVar.Q(g17.b.B);
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(str)) {
            z = (i & 6) == 4;
        }
        return (h30.l) l01.b.Q(b8.B(h30.l.class), l01.b.L(b8.B(h30.l.class)), null, (p69.g) g51.r.C(bfVar, bfVar.N(b2Var) | z, new z(str, b2Var, (byte) 3)), bfVar, 4);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    public static final c1 BF(i75.cg cgVar, m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        b2 b2Var = (b2) bfVar.Q(g17.b.B);
        bfVar.CD(-329387769);
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(cgVar)) {
            z = (i & 6) == 4;
        }
        c1 c1Var = (c1) l01.b.Q(b8.B(c1.class), l01.b.L(b8.B(c1.class)), null, (p69.g) g51.r.C(bfVar, bfVar.N(b2Var) | z, new i54.bn((Object) cgVar, (Object) b2Var, (byte) 16)), bfVar, 4);
        bj.H(c1Var.KH, bfVar, 0);
        bfVar.Z(false);
        return c1Var;
    }

    public static g51.n BG() {
        return p.B(i12.b5.class);
    }

    public static q09.d BH() {
        return p.C(dq.class);
    }

    public static g51.n BJ() {
        return p.B(i54.w.class);
    }

    public static final String BK(d21.h hVar) {
        return e8.l.W("starred_project_", hVar.B);
    }

    public static final String BL(i47.h hVar, m mVar) {
        i47.f fVar = hVar.C;
        if (fVar instanceof i47.b) {
            bf bfVar = (bf) mVar;
            bfVar.CD(-706343940);
            bfVar.Z(false);
            return ((i47.b) hVar.C).B;
        }
        if (q.H(fVar, i47.d.CH)) {
            bf bfVar2 = (bf) mVar;
            bfVar2.CD(-706342724);
            bfVar2.Z(false);
            return hVar.D;
        }
        if (!q.H(fVar, i47.c.CH)) {
            throw d37.b5.W(-706345515, false, (bf) mVar);
        }
        bf bfVar3 = (bf) mVar;
        return d37.b5.Q(bfVar3, -706341425, R.string._0_resource_name_obfuscated_res_0x7f141854, bfVar3, false);
    }

    public static final bz BM(bz bzVar, int i) {
        return bzVar instanceof bx ? new bx(i, ((bx) bzVar).C) : new bw(((bw) bzVar).B, i);
    }

    public static final bw BN(bz bzVar, boolean z) {
        return new bw(z, bzVar.D());
    }

    public static final bz BP(bz bzVar) {
        return BM(bzVar, 3);
    }

    public static final bz BQ(bz bzVar, boolean z) {
        return (!(bzVar instanceof bx) || bzVar.H()) ? BR(bzVar, z) : new bx(z, 1);
    }

    public static final bw BR(bz bzVar, boolean z) {
        return new bw(z, bzVar.H() ? 2 : 1);
    }

    public static final bz BS(bz bzVar) {
        return bzVar.F() ? BM(bzVar, 1) : bzVar;
    }

    public static final void C(int i, int i24, w wVar, bs bsVar, m mVar, int i39, int i100) {
        ct ctVarB5;
        h08.b bVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(794974247);
        int iC0 = g51.d.C0(bfVar, bsVar, i39, i100, g51.d.BN(bfVar, wVar, i39, i100, g51.d.S(bfVar, i24, i39, g51.d.C(bfVar, i, i39, i39))));
        if (g51.d.JC(bfVar, iC0)) {
            bfVar.C6();
            if ((i39 & 1) == 0 || bfVar.BC()) {
                if ((i100 & 4) != 0) {
                    wVar = j6.s.CF;
                }
                if ((i100 & 8) != 0) {
                    j93.b3 b3Var = b4.B;
                    bsVar = b4.D(bfVar).W.B.N;
                    iC0 &= -7169;
                }
                ctVarB5.F = bVar;
            }
            bfVar.C4();
            if ((i100 & 8) != 0) {
                iC0 &= -7169;
            }
            bfVar.B0();
            if (i > 0 || i24 > 0) {
                k55.n nVarBS = b0.BS(bfVar);
                D(i > 0 ? "+".concat(nVarBS.C(i)) : "", i24 > 0 ? "−".concat(nVarBS.C(i24)) : "", h02.bn.X(i, i24, false, bfVar, (iC0 & 14) | 3072 | (iC0 & 112), 4), wVar, bsVar, bfVar, (iC0 << 3) & 64512);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    bVar = new h08.b(i, i24, wVar, bsVar, i39, i100, (byte) 0);
                }
            }
            ctVarB5.F = bVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            bVar = new h08.b(i, i24, wVar, bsVar, i39, i100, (byte) 1);
            ctVarB5.F = bVar;
        }
    }

    public static final void D(String str, String str2, String str3, w wVar, bs bsVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1290907658);
        int iCH = g51.d.CH(bfVar, bsVar, i, 0, g51.d.C5(bfVar, wVar, i, 0, g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iCH)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            j93.b3 b3Var = b4.B;
            n8.b2 b2Var = b4.D(bfVar).W.B.Q.B.F;
            boolean z = true;
            if ((((57344 & iCH) ^ 24576) <= 16384 || !bfVar.L(bsVar)) && (iCH & 24576) != 16384) {
                z = false;
            }
            boolean zL = bfVar.L(b2Var) | z;
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = bs.B(bsVar, 0L, 0L, b2Var, null, null, "tnum", 0L, null, null, 0, 1, 0L, null, null, null, 0, 0, 16711611);
                bfVar.CQ(objBV);
            }
            bs bsVar2 = (bs) objBV;
            g51.h.B(bfVar, n1.x.B(wVar, (p69.g) g51.r.C(bfVar, g51.r.D(iCH, 256), new cs(str3, (byte) 23))), dc.B(new e4.m(bc_.J(8, bfVar), true, new f62.bs((byte) 9)), j6.c.JX, bfVar, 0));
            if (str.length() > 0) {
                bfVar.CD(747447681);
                kt.C(str, null, h02.bn.B3(bfVar), null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, bsVar2, bfVar, iCH & 14, 27648, 106490);
            } else {
                bfVar.CD(747558196);
            }
            bfVar.Z(false);
            if (str2.length() > 0) {
                bfVar.CD(747596605);
                kt.C(str2, null, h02.bn.B7(bfVar), null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, bsVar2, bfVar, (iCH >> 3) & 14, 27648, 106490);
            } else {
                bfVar.CD(747710964);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ts(i, (Object) str, (Object) str2, (Object) str3, (Object) wVar, (Object) bsVar, (byte) 16);
        }
    }

    public static final void F(final Float f, final w wVar, final int i, final int i24, final long j, final long j30, m mVar, final int i39, final int i100) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-2132034376);
        int iBN = g51.d.BN(bfVar, wVar, i39, i100, g51.d.V(bfVar, null, i39, g51.d.F(bfVar, f, i39, i39)));
        int i101 = i100 & 8;
        if (i101 != 0) {
            iBN |= 3072;
        } else if ((i39 & 3072) == 0) {
            iBN |= bfVar.J(i != 0 ? fn.X(i) : -1) ? 2048 : 1024;
        }
        int i102 = i100 & 16;
        if (i102 != 0) {
            iBN |= 24576;
        } else if ((i39 & 24576) == 0) {
            iBN |= bfVar.J(i24 != 0 ? fn.X(i24) : -1) ? 16384 : 8192;
        }
        if (g51.d.JD(bfVar, g51.d.DG(bfVar, j30, i39, i100, g51.d.CZ(bfVar, j, i39, i100, iBN)))) {
            bfVar.C6();
            int i103 = i39 & 1;
            j6.s sVar = j6.s.CF;
            if (i103 == 0 || bfVar.BC()) {
                if ((i100 & 4) != 0) {
                    wVar = sVar;
                }
                if (i101 != 0) {
                    i = 1;
                }
                if (i102 != 0) {
                    i24 = 1;
                }
                int i104 = i;
                if ((i100 & 32) != 0) {
                    d3.b1 b1Var = b.B;
                    j = b.B(i104, bfVar);
                }
                if ((i100 & 64) != 0) {
                    d3.b1 b1Var2 = b.B;
                    j30 = b.C(i104, bfVar);
                }
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            Float fValueOf = null;
            if (f != null) {
                Float f22 = Math.abs(f.floatValue()) <= Float.MAX_VALUE ? f : null;
                if (f22 != null) {
                    fValueOf = Float.valueOf(v.J(f22.floatValue(), 0.0f, 1.0f));
                }
            }
            j93.b3 b3Var = b4.B;
            long jD = k3.b1.D(b4.B(bfVar).B.DR(), 0.05f);
            d3.j jVarC = d3.k.C(fValueOf != null ? fValueOf.floatValue() : 0.0f, d3.h.B7(200, 0, b.B, 2), 0.0f, "CdsMeterFill", bfVar, 3120, 20);
            w wVarK = e4.dn.K(e4.dn.H(wVar, 1.0f), d2.H(i24));
            f3.l lVar = f3.n.B;
            w wVarD = k0.l.D(wVarK, lVar);
            k3.bw bwVar = k3.k.C;
            w wVarH = k0.l.H(t.K(wVarD, j30, bwVar), (p69.g) g51.r.C(bfVar, bfVar.K(jD), new g91.b(jD, (byte) 3)));
            bfVar.CD(-1456659366);
            bfVar.Z(false);
            g51.h.B(bfVar, wVarH.TS(sVar), e4.z.D(j6.c.CF, false));
            if (fValueOf == null || fValueOf.floatValue() <= 0.0f) {
                bfVar.CD(-1770216188);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1770501605);
                e4.z.B(t.K(k0.l.D(e4.dn.D(e4.dn.H(e4.dn.B4(sVar, d2.H(i24), 0.0f, 2), ((Number) jVarC.getValue()).floatValue()), 1.0f), lVar), j, bwVar), bfVar, 0);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h04.c
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i39 | 1);
                    d.F(f, wVar, i, i24, j, j30, (m) obj, iC2, i100);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void G(final String str, final int i, final boolean z, final w wVar, final int i24, final String str2, final String str3, final boolean z8, final p69.b bVar, m mVar, final int i39, final int i100) {
        i9.d dVarG;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1562411428);
        int iF = g51.d.F(bfVar, str, i39, i39);
        if ((i39 & 48) == 0) {
            iF |= bfVar.J(fn.X(i)) ? 32 : 16;
        }
        int iC5 = g51.d.C5(bfVar, wVar, i39, i100, g51.d.BC(bfVar, z, i39, iF));
        int i101 = i100 & 16;
        if (i101 != 0) {
            iC5 |= 24576;
        } else if ((i39 & 24576) == 0) {
            iC5 |= bfVar.J(i24 != 0 ? fn.X(i24) : -1) ? 16384 : 8192;
        }
        int iH0 = g51.d.H0(bfVar, bVar, i39, i100, g51.d.F5(bfVar, z8, i39, i100, g51.d.DM(bfVar, str3, i39, i100, g51.d.D5(bfVar, str2, i39, i100, iC5))));
        if (g51.d.J7(bfVar, iH0)) {
            if (i101 != 0) {
                i24 = 1;
            }
            if ((i100 & 32) != 0) {
                str2 = null;
            }
            if ((i100 & 128) != 0) {
                z8 = false;
            }
            int iX = fn.X(i);
            int i102 = R.string._0_resource_name_obfuscated_res_0x7f140a91;
            if (iX != 0) {
                i102 = R.string._0_resource_name_obfuscated_res_0x7f140a90;
                if (iX != 1) {
                    i102 = R.string._0_resource_name_obfuscated_res_0x7f140a8f;
                }
            }
            String strS = g35.f.S(i102, bfVar);
            if (str3 != null) {
                strS = str3;
            }
            boolean z10 = z8;
            String strBT = h8.BT(z10, strS, bfVar);
            float f = h13.q.B;
            int i103 = (iH0 >> 18) & 112;
            final bs bsVarG = k8.G(h13.q.J(bfVar), z10, bfVar);
            j93.b3 b3Var = b4.B;
            final long jD = k8.D(bh.V(b4.B(bfVar)), z10, bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.D(bfVar);
            }
            e2.s sVar = (e2.s) objBV;
            if (bVar == null) {
                bfVar.CD(-1235381175);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(-1235381174);
                dVarG = i9.k.G(1887515791, new gm(jD, (byte) 8), bfVar);
                bfVar.Z(false);
            }
            long j = h12.c.L(false, bfVar, 1).B;
            d3 d3VarF = h12.c.F(bfVar);
            w wVarB = k8.B(h13.t.G(e4.dn.H(wVar, 1.0f), h12.c.P(bfVar), 0.0f), z8, null, bfVar, i103, 2);
            w wVarL = j6.s.CF;
            if (bVar != null) {
                bfVar.CD(-1234869953);
                wVarL = cr.L(h13.t.J(wVarL, sVar, bfVar, 54, 2), sVar, (d5.cc) bfVar.Q(c7.B), false, null, new n1.r(0), bVar, 12);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1234609770);
                bfVar.Z(false);
            }
            w wVarC = n1.x.C(wVarB.TS(wVarL), true, (p69.g) g51.r.C(bfVar, bfVar.L(strBT), new cs(strBT, (byte) 26)));
            final int i104 = i24;
            final String str4 = str2;
            h13.t.B(null, i9.k.G(639524708, new p69.j() { // from class: h12.s
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    bf bfVar2;
                    h9.m mVar2 = (h9.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    j6.m mVar3 = j6.c.CK;
                    if (g51.d.J9(mVar2, iIntValue)) {
                        float f22 = h13.q.B;
                        df dfVarB = dc.B(new e4.m(h13.q.B, true, new f62.bs((byte) 9)), j6.c.JX, mVar2, 0);
                        j6.s sVar2 = j6.s.CF;
                        g51.h.B(mVar2, sVar2, dfVarB);
                        bs bsVar = bsVarG;
                        j6.w wVarK = e4.dn.K(sVar2, d9.B(bsVar, mVar2));
                        int i105 = i104;
                        int iX2 = fn.X(i105);
                        int i106 = i;
                        boolean z11 = z;
                        if (iX2 != 0) {
                            bf bfVar3 = (bf) mVar2;
                            bfVar3.CD(-316958352);
                            g51.h.B(mVar2, e4.dn.B2(wVarK, o6.k.F(h13.q.L(0.0f, mVar2, 48, 1))), e4.z.D(mVar3, false));
                            f0.F(i106, z11, i105, o6.k.F(h13.q.L(20.0f, mVar2, 54, 0)), null, mVar2, 0, 16);
                            bfVar3.Z(true);
                            bfVar3.Z(false);
                        } else {
                            bf bfVar4 = (bf) mVar2;
                            bfVar4.CD(-317209669);
                            g51.h.B(mVar2, wVarK, e4.z.D(mVar3, false));
                            f0.F(i106, z11, i105, o6.k.F(h13.q.L(14.0f, mVar2, 54, 0)), null, mVar2, 0, 16);
                            bfVar4.Z(true);
                            bfVar4.Z(false);
                        }
                        g51.h.B(mVar2, sVar2, e4.b5.B(new e4.m(h13.q.C, true, new f62.bs((byte) 9)), j6.c.K1, mVar2, 0));
                        int iX3 = fn.X(i106);
                        long j30 = jD;
                        long jDR = j30;
                        if (iX3 == 0) {
                            bf bfVar5 = (bf) mVar2;
                            bfVar5.CD(1522695875);
                            if (i105 == 1) {
                                bfVar5.CD(1522697813);
                                j93.b3 b3Var2 = b4.B;
                                jDR = b4.B(mVar2).B.DR();
                                bfVar5.Z(false);
                            } else {
                                bfVar5.CD(1522698355);
                                bfVar5.Z(false);
                            }
                            bfVar5.Z(false);
                        } else if (iX3 != 1) {
                            bf bfVar6 = (bf) mVar2;
                            bfVar6.CD(1522700531);
                            bfVar6.Z(false);
                        } else {
                            bf bfVar7 = (bf) mVar2;
                            bfVar7.CD(1522693365);
                            j93.b3 b3Var3 = b4.B;
                            jDR = b4.B(mVar2).B.DR();
                            bfVar7.Z(false);
                        }
                        kt.C(str, null, jDR, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, mVar2, 0, 0, 131066);
                        String str5 = str4;
                        if (str5 != null) {
                            bfVar2 = (bf) mVar2;
                            bfVar2.CD(-40820160);
                            kt.C(str5, n1.x.B(sVar2, (p69.g) g51.r.C(mVar2, false, new d50.v((byte) 19))), j30, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, h13.q.H(mVar2), mVar2, 0, 0, 131064);
                        } else {
                            bfVar2 = (bf) mVar2;
                            bfVar2.CD(-40704840);
                        }
                        bfVar2.Z(false);
                        bf bfVar8 = (bf) mVar2;
                        bfVar8.Z(true);
                        bfVar8.Z(true);
                    } else {
                        ((bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), wVarC, null, dVarG, j, d3VarF, 0.0f, null, 0.0f, 0.0f, null, false, null, null, bfVar, 54, 0, 32648);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h12.t
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i39 | 1);
                    h04.d.G(str, i, z, wVar, i24, str2, str3, z8, bVar, (h9.m) obj, iC2, i100);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    /* JADX WARN: Code duplicated, block: B:92:0x0191  */
    public static final void H(final d21.h hVar, final p69.b bVar, p69.b bVar2, p69.g gVar, p69.b bVar3, final p80.n nVar, w wVar, i90.m mVar, final boolean z, final p69.b bVar4, final j1 j1Var, final p69.b bVar5, final boolean z8, final w wVar2, final String str, final boolean z10, final boolean z11, List list, final d23.p pVar, m mVar2, int i, int i24) {
        boolean z12;
        final String string;
        final boolean z13;
        final String strQ;
        final boolean z14;
        boolean z15;
        bf bfVar = (bf) mVar2;
        bfVar.CG(572224456);
        int iH3 = g51.d.H3(bfVar, bVar4, i, 0, g51.d.FN(bfVar, z, i, 0, g51.d.F4(bfVar, mVar, i, 0, g51.d.DM(bfVar, wVar, i, 0, g51.d.GM(bfVar, nVar, i, g51.d.GJ(bfVar, bVar3, i, g51.d.GF(bfVar, gVar, i, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, hVar, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = ((i24 & 8) == 0 ? bfVar.L(j1Var) : bfVar.N(j1Var) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.N(bVar5) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= bfVar.M(z8) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i39 |= bfVar.L(wVar2) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i39 |= bfVar.L(str) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i39 |= bfVar.M(z10) ? 131072 : 65536;
        }
        if ((1572864 & i24) == 0) {
            i39 |= bfVar.M(z11) ? 1048576 : 524288;
        }
        if ((12582912 & i24) == 0) {
            i39 |= (16777216 & i24) == 0 ? bfVar.L(list) : bfVar.N(list) ? 8388608 : 4194304;
        }
        if ((100663296 & i24) == 0) {
            i39 |= bfVar.L(pVar) ? 67108864 : 33554432;
        }
        if ((306783379 & iH3) == 306783378) {
            z12 = (38347923 & i39) != 38347922;
        }
        if (bfVar.C1(z12, iH3 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            final c6 c6Var = (c6) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, false, new i63.b1((byte) 27)), bfVar, 48);
            if (str != null) {
                bfVar.CD(151939189);
                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.L(c6Var), new cn(c6Var, (byte) 19)));
            } else {
                bfVar.CD(415190810);
            }
            bfVar.Z(false);
            String str2 = hVar.D;
            if (str2 == null || (string = x.FG(str2).toString()) == null || string.length() <= 0) {
                string = null;
            }
            final String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a63, bfVar);
            if (mVar != null) {
                z13 = mVar.B;
            }
            if (string != null) {
                bfVar.CD(151957555);
                bfVar.Z(false);
                strQ = string;
            } else {
                if (hVar.G) {
                    bfVar.CD(151959154);
                    bfVar.Z(false);
                } else if (hVar.F || (z11 && !z13)) {
                    strQ = d37.b5.Q(bfVar, 151961464, R.string._0_resource_name_obfuscated_res_0x7f141a62, bfVar, false);
                } else {
                    bfVar.CD(151963506);
                    bfVar.Z(false);
                }
                strQ = strS;
            }
            if (z10) {
                z14 = hVar.G;
            }
            if (((Boolean) c6Var.getValue()).booleanValue()) {
                z15 = str == null;
            }
            int i100 = iH3 << 3;
            com.anthropic.claude.project.menu.b.F(hVar, z15, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new cj(c6Var, (byte) 25)), bVar2, gVar, bVar3, wVar, mVar, null, null, null, null, false, list, null, i9.k.G(1557427670, new p69.l() { // from class: i82.c6
                /* JADX WARN: Code duplicated, block: B:17:0x0078  */
                /* JADX WARN: Code duplicated, block: B:30:0x00e4  */
                @Override // p69.l
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    String strQ2;
                    String str3;
                    zj zjVar;
                    j6.w wVarBH;
                    boolean z16;
                    List list2 = (List) obj;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    h9.m mVar3 = (h9.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    int iW = g51.d.W(mVar3, zBooleanValue, iIntValue, g51.d.H4(mVar3, list2, iIntValue, iIntValue));
                    if (g51.d.JF(mVar3, iW)) {
                        d21.h hVar2 = hVar;
                        String str4 = hVar2.C;
                        p80.n nVar2 = hVar2.J;
                        p80.n nVar3 = nVar;
                        String strCX = j77.ck.CX(nVar2, nVar3, true, mVar3, 384, 0);
                        String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141aec, mVar3);
                        if (hVar2.N) {
                            h9.bf bfVar2 = (h9.bf) mVar3;
                            strQ2 = d37.b5.Q(bfVar2, 2039386464, R.string._0_resource_name_obfuscated_res_0x7f141b0f, bfVar2, false);
                        } else {
                            h9.bf bfVar3 = (h9.bf) mVar3;
                            bfVar3.CD(-1203482617);
                            bfVar3.Z(false);
                            strQ2 = null;
                        }
                        boolean z17 = z14;
                        boolean z18 = z10;
                        boolean z19 = z11;
                        String str5 = strQ;
                        if (z17) {
                            str3 = string;
                        } else {
                            str3 = str5;
                            if (z18 && !z19 && !z13 && !hVar2.F) {
                                str3 = string;
                            }
                        }
                        h9.c6 c6Var2 = c6Var;
                        boolean zBooleanValue2 = ((Boolean) c6Var2.getValue()).booleanValue();
                        h9.bf bfVar4 = (h9.bf) mVar3;
                        boolean zL = bfVar4.L(c6Var2);
                        String str6 = str;
                        h6 h6VarBF = k51.b4.BF((p69.b) g51.r.C(bfVar4, zL | bfVar4.L(str6), new e00.b2(str6, c6Var2, (byte) 5)), bfVar4, 0);
                        if (z18) {
                            bfVar4.CD(2039410875);
                            zjVar = new zj(j77.ck.D5(hVar2.J, nVar3, bfVar4, 0), false, z17 ? strS : null);
                            bfVar4.Z(false);
                        } else {
                            bfVar4.CD(-1202669177);
                            bfVar4.Z(false);
                            zjVar = null;
                        }
                        if (str6 == null) {
                            bfVar4.CD(2039416308);
                            if (!((Boolean) c6Var2.getValue()).booleanValue()) {
                                z16 = zBooleanValue;
                            }
                            wVarBH = k51.l.BH(z16, null, bfVar4, 0, 30);
                            bfVar4.Z(false);
                        } else {
                            bfVar4.CD(2039418430);
                            bfVar4.Z(false);
                            wVarBH = j6.s.CF;
                        }
                        fw.BH(null, str4, str5, strCX, true, bVar, wVar2.TS(wVarBH), false, false, null, strQ2, str3, strS2, (p69.b) g51.r.C(bfVar4, bfVar4.L(c6Var2), new i54.cj(c6Var2, (byte) 26)), zBooleanValue2, list2, str6, z, bVar4, j1Var, bVar5, null, z8, h6VarBF, zjVar, false, z19, null, pVar, bfVar4, 24582, (iW << 15) & 458752, 0, 169870208);
                    } else {
                        ((h9.bf) mVar3).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, (iH3 & 14) | (i100 & 7168) | (57344 & i100) | (i100 & 458752) | (3670016 & iH3) | (iH3 & 29360128), ((i39 >> 12) & 7168) | 196608, 24320);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new qd(hVar, bVar, bVar2, gVar, bVar3, nVar, wVar, mVar, z, bVar4, j1Var, bVar5, z8, wVar2, str, z10, z11, list, pVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:55:0x0148  */
    public static final void J(h39.h hVar, dk dkVar, pr prVar, pz pzVar, p69.j jVar, w wVar, float f, c9 c9Var, h39.bh bhVar, p69.g gVar, p69.b bVar, p69.g gVar2, boolean z, m mVar, int i, int i24) {
        boolean z8;
        LinkedHashMap linkedHashMap;
        boolean z10;
        p69.j jVar2;
        bf bfVar = (bf) mVar;
        bfVar.CG(-988320297);
        int iH7 = g51.d.H7(bfVar, dkVar, i, g51.d.H4(bfVar, hVar, i, i));
        if ((i & 384) == 0) {
            iH7 |= bfVar.J(prVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            iH7 |= bfVar.J(pzVar.ordinal()) ? 2048 : 1024;
        }
        byte b = 0;
        int iH3 = g51.d.H3(bfVar, gVar, i, 0, g51.d.FM(bfVar, bhVar, i, 0, g51.d.HW(bfVar, c9Var, i, 0, g51.d.DK(bfVar, f, i, 0, g51.d.D5(bfVar, wVar, i, 0, g51.d.GJ(bfVar, jVar, i, iH7))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | (bfVar.N(bVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.N(gVar2) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= bfVar.M(z) ? 256 : 128;
        }
        if ((306783379 & iH3) == 306783378) {
            z8 = (i39 & 147) != 146;
        }
        if (bfVar.C1(z8, iH3 & 1)) {
            if (z) {
                bfVar.CD(-588016088);
                ArrayList arrayList = h39.c1.B;
                bfVar.CD(-28157405);
                Map map = h39.c1.C;
                linkedHashMap = new LinkedHashMap(bl.B7(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), g35.f.S(((g35.h) entry.getValue()).B, bfVar));
                }
                bfVar.Z(false);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1048607130);
                bfVar.Z(false);
                linkedHashMap = null;
            }
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141810, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1428eb, bfVar);
            d44.w wVar2 = c9Var != null ? c9Var.C : null;
            Object objBQ = b7.BQ(wVar2, bfVar);
            boolean zD = g51.r.D(i39, 32) | bfVar.L(strS) | bfVar.L(strS2) | bfVar.N(wVar2);
            int i100 = iH3 & 14;
            if (i100 != 4) {
                z10 = false;
                if ((iH3 & 8) != 0 && bfVar.N(hVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            h39.q qVar = new h39.q(hVar, (p69.k) g51.r.C(bfVar, zD | z10 | bfVar.N(linkedHashMap), new c2(strS, strS2, gVar2, wVar2, hVar, linkedHashMap, (byte) 18)), p52.v.B1(z ? "https://officeproxy.local/word/page.js" : "https://cdn.jsdelivr.net/npm/mammoth@1.13.0/mammoth.browser.min.js"), hl.DOCX, dkVar);
            if (wVar2 == null) {
                bfVar.CD(-1047149076);
                bfVar.Z(false);
                jVar2 = null;
            } else {
                bfVar.CD(-1047149075);
                boolean zN = bfVar.N(wVar2) | bfVar.N(objBQ);
                boolean z11 = true;
                if (i100 != 4 && ((iH3 & 8) == 0 || !bfVar.N(hVar))) {
                    z11 = false;
                }
                jVar2 = (p69.j) g51.r.C(bfVar, z11 | zN, new h39.c(wVar2, objBQ, hVar, b));
                bfVar.Z(false);
            }
            int i101 = iH3 >> 9;
            int i102 = iH3 >> 6;
            int i103 = (i101 & 112) | 8 | (iH3 & 896) | (iH3 & 7168) | (57344 & i102) | (i101 & 458752) | (i102 & 29360128);
            int i104 = i39 << 24;
            h05.b.S(qVar, jVar, prVar, pzVar, f, bhVar, jVar2, gVar, bVar, gVar2, wVar, bfVar, i103 | (234881024 & i104) | (i104 & 1879048192), (iH3 >> 15) & 14);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h39.d(hVar, dkVar, prVar, pzVar, jVar, wVar, f, c9Var, bhVar, gVar, bVar, gVar2, z, i, i24);
        }
    }

    public static final void K(d23.bf bfVar, p69.b bVar, p69.b bVar2, w wVar, m mVar, int i) {
        bf bfVar2 = (bf) mVar;
        bfVar2.CG(2015621440);
        int iC5 = g51.d.C5(bfVar2, wVar, i, 0, g51.d.GB(bfVar2, bVar2, i, g51.d.G7(bfVar2, bVar, i, g51.d.F(bfVar2, bfVar, i, i))));
        if (g51.d.JC(bfVar2, iC5)) {
            h48.b5 b5VarF = h48.bf.F(null, bfVar2);
            g51.h.B(bfVar2, j6.s.CF, e4.z.D(j6.c.CF, false));
            int i24 = iC5 >> 3;
            h48.bf.D(false, bVar, wVar, null, (p69.b) g51.r.C(bfVar2, bfVar2.L(b5VarF), new h48.n(b5VarF, (byte) 0)), null, null, (p69.b) g51.r.C(bfVar2, bfVar2.L(b5VarF), new h48.n(b5VarF, (byte) 1)), null, null, nh.BV(true, bVar2, bfVar2, (i24 & 112) | 6), null, false, 0, i9.k.G(1665392869, new g90.b0(bfVar, (byte) 20), bfVar2), bfVar2, (iC5 & 112) | 6 | (i24 & 896), 24576, 15208);
            boolean zB = b5VarF.B();
            nh.X(((iC5 << 3) & 7168) | 6, bfVar2, null, (p69.b) g51.r.C(bfVar2, bfVar2.L(b5VarF), new h48.n(b5VarF, (byte) 2)), bVar2, true, zB);
            bfVar2.Z(true);
        } else {
            bfVar2.C4();
        }
        ct ctVarB5 = bfVar2.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new n((byte) 21, i, (Object) bfVar, (Object) wVar, bVar, bVar2);
        }
    }

    public static final void L(int i, int i24, m mVar, w wVar, String str, p69.b bVar, boolean z, boolean z8) {
        long jD1;
        bf bfVar = (bf) mVar;
        bfVar.CG(-315748262);
        int iGJ = g51.d.GJ(bfVar, bVar, i, g51.d.C1(bfVar, z8, i, i24, g51.d.BP(bfVar, z, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            bfVar.C6();
            int i39 = i & 1;
            j6.s sVar = j6.s.CF;
            if (i39 == 0 || bfVar.BC()) {
                if ((i24 & 2) != 0) {
                    wVar = sVar;
                }
                if ((i24 & 4) != 0) {
                    z = false;
                }
                if ((i24 & 8) != 0) {
                    z8 = !z;
                    iGJ &= -7169;
                }
            } else {
                bfVar.C4();
                if ((i24 & 8) != 0) {
                    iGJ &= -7169;
                }
            }
            bfVar.B0();
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140ab7, bfVar);
            g51.h.B(bfVar, sVar, e4.z.D(j6.c.CK, false));
            j93.b3 b3Var = b4.B;
            bs bsVar = b4.D(bfVar).W.B.P;
            if (z8) {
                bfVar.CD(1364565994);
                jD1 = b4.B(bfVar).B.BW();
            } else {
                bfVar.CD(1364567116);
                jD1 = b4.B(bfVar).B.D1();
            }
            bfVar.Z(false);
            boolean z10 = z;
            kt.C(str, e4.dn.B6(k0.l.J(n1.x.C(k51.b4.B1(e4.dn.B1(wVar, 48.0f, 48.0f, 0.0f, 0.0f, 12), z8, null, 0.0f, bVar, bfVar, 26), false, (p69.g) g51.r.C(bfVar, g51.r.D(iGJ, 256) | bfVar.L(strS), new d56.b3(z10, strS, (byte) 29))), (p69.g) g51.r.C(bfVar, g51.r.D(iGJ, 256), new g67.p((byte) 28, z10))), null, 3), jD1, null, 0L, null, null, 0L, o5.n.D, new o5.m(3), 0L, 0, false, 0, 0, null, bsVar, bfVar, (iGJ & 14) | 805306368, 0, 129528);
            if (z) {
                bfVar.CD(-647583528);
                h02.m.B(n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, false, new dw((byte) 8))), h02.s.CL, 0L, false, false, bfVar, 48, 28);
                bfVar.Z(false);
            } else {
                bfVar.CD(-647471742);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jm(str, wVar, z, z8, bVar, i, i24);
        }
    }

    public static final void M(final g98.d dVar, final String str, final String str2, final String str3, final String str4, final p69.b bVar, final p69.b bVar2, final w wVar, final boolean z, m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(499599648);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(dVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.L(str3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.L(str4) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar.N(bVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= bfVar.N(bVar2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i24 |= bfVar.L(wVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i24 |= bfVar.M(z) ? 67108864 : 33554432;
        }
        if (bfVar.C1((38347923 & i24) != 38347922, i24 & 1)) {
            float f = ((g86.x) bfVar.Q(g86.z.B)).CF;
            boolean zIsNaN = Float.isNaN(f);
            j6.s sVar = j6.s.CF;
            w wVarJ = sVar;
            if (!zIsNaN) {
                wVarJ = cr.J(e4.dn.H(sVar, 1.0f), f);
            }
            w wVarTS = wVar.TS(wVarJ);
            if (((Boolean) ((p69.b) bfVar.Q(g87.l.B)).invoke()).booleanValue()) {
                bfVar.CD(1512110497);
                final int iG = g99.f.G(false, bfVar, 1);
                final boolean z8 = false;
                if (z) {
                    bfVar.CD(1512237654);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-921049505);
                    z8 = ((o6.d) bfVar.Q(cm.H)).D7() <= 1.3f;
                    bfVar.Z(false);
                }
                g99.h.B(wVarTS, i9.k.G(1629390406, new p69.k() { // from class: h22.b
                    /* JADX WARN: Code duplicated, block: B:24:0x00d5  */
                    @Override // p69.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        d dVarG;
                        int i39;
                        m mVar2 = (m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        byte b = 16;
                        bf bfVar2 = (bf) mVar2;
                        if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                            h.B(bfVar2, j6.s.CF, e4.b5.B(new e4.m(2.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar2, 6));
                            boolean z10 = z8;
                            if (z10) {
                                bfVar2.CD(281603607);
                                dVarG = k.G(-1474054708, new d52.bc_(dVar, b), bfVar2);
                                bfVar2.Z(false);
                            } else {
                                bfVar2.CD(139810241);
                                bfVar2.Z(false);
                                dVarG = null;
                            }
                            String str5 = str2;
                            boolean z11 = z;
                            String str6 = str5;
                            if (z11) {
                                str6 = null;
                            }
                            String str7 = str;
                            int i100 = iG;
                            f.B(str7, dVarG, null, i100, str6, null, bfVar2, 0, 36);
                            if (str5 == null || !z11) {
                                bfVar2.CD(140104742);
                            } else {
                                bfVar2.CD(140003837);
                                j93.b3 b3Var = b4.B;
                                kt.C(str5, null, b4.B(bfVar2).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, b4.D(bfVar2).W.B.R, bfVar2, 0, 0, 131066);
                            }
                            bfVar2.Z(false);
                            bfVar2.Z(true);
                            if (z10) {
                                i39 = i100 != 2 ? 2 : 3;
                            }
                            g99.h.D(null, i39, false, false, k.G(1052429373, new l8(str3, bVar, str4, bVar2, (byte) 5), bfVar2), bfVar2, 24576, 13);
                        } else {
                            bfVar2.C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar), bfVar, 48);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: h22.c
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = j.C2(i39 | 1);
                                h04.d.M(dVar, str, str2, str3, str4, bVar, bVar2, wVar, z, (m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = j.C2(i39 | 1);
                                h04.d.M(dVar, str, str2, str3, str4, bVar, bVar2, wVar, z, (m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(1513341538);
                bfVar.Z(false);
                e4.m mVar2 = new e4.m(8.0f, true, new f62.bs((byte) 9));
                w wVarH = e4.dn.H(wVarTS, 1.0f);
                b4.B.getClass();
                f3.l lVar = j93.b3.N;
                j93.b3 b3Var = b4.B;
                g51.h.B(bfVar, e4.q.B6(g87.f.C(wVarH, lVar, false, b4.B(bfVar).B.BK(), b4.B(bfVar).DH, 0.0f, bfVar, 384, 16), 16.0f), e4.b5.B(mVar2, j6.c.K1, bfVar, 6));
                g98.j.D(dVar, null, null, g98.l.CK, b4.B(bfVar).B.DR(), bfVar, (i24 & 14) | 3120, 4);
                bs bsVar = b4.D(bfVar).W.B.P;
                long jDR = b4.B(bfVar).B.DR();
                Object objBV = bfVar.BV();
                if (objBV == h9.l.B) {
                    objBV = new h16.c((byte) 23);
                    bfVar.CQ(objBV);
                }
                kt.C(str, n1.x.C(sVar, false, (p69.g) objBV), jDR, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, (i24 >> 3) & 14, 0, 131064);
                if (str2 != null) {
                    bfVar.CD(-1510112967);
                    kt.C(str2, null, b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, b4.D(bfVar).W.B.R, bfVar, (i24 >> 6) & 14, 0, 131066);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1509960168);
                    bfVar.Z(false);
                }
                g86.cl.F(e4.q.BB(e4.dn.H(sVar, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13), 16.0f, true, false, null, 0, 0.0f, false, null, i9.k.G(192379192, new l8(str3, bVar, str4, bVar2, (byte) 4), bfVar), bfVar, 438, 6, 1016);
                bfVar.Z(true);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: h22.c
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = j.C2(i39 | 1);
                            h04.d.M(dVar, str, str2, str3, str4, bVar, bVar2, wVar, z, (m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = j.C2(i39 | 1);
                            h04.d.M(dVar, str, str2, str3, str4, bVar, bVar2, wVar, z, (m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void N(g98.d dVar, String str, String str2, p69.b bVar, w wVar, boolean z, g32.t tVar, p69.j jVar, m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1868535911);
        int iD6 = g51.d.D6(bfVar, z, i, i24, g51.d.CN(bfVar, wVar, i, i24, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, str2, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, dVar, i, i))))));
        int i39 = i24 & 64;
        int i100 = 1572864;
        if (i39 != 0) {
            iD6 |= i100;
        } else if ((1572864 & i) == 0) {
            i100 = 524288;
            if (bfVar.J(tVar != null ? tVar.ordinal() : -1)) {
                i100 = 1048576;
            }
            iD6 |= i100;
        }
        int iGW = g51.d.GW(bfVar, jVar, i, i24, iD6);
        if (g51.d.JB(bfVar, iGW)) {
            if ((i24 & 32) != 0) {
                z = true;
            }
            if (i39 != 0) {
                tVar = g32.t.JX;
            }
            if ((i24 & 128) != 0) {
                jVar = null;
            }
            g32.s.C(tVar, bfVar, (iGW >> 18) & 14, 0);
            g94.p.C(i9.k.G(-131269438, new d52.bc_(dVar, (byte) 19), bfVar), i9.k.G(2012214723, new h88.b8(str, (byte) 9), bfVar), n1.x.C(e4.q.B8(e4.dn.H(wVar, 1.0f), 0.0f, 48.0f, 1), true, (p69.g) g51.r.C(bfVar, g51.r.D(iGW, 131072), new i56.f((byte) 1, z))), str2, null, null, i9.k.G(-155266360, new i62.bw(bVar, jVar), bfVar), bfVar, ((iGW << 3) & 7168) | 1572918, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fq(dVar, str, str2, bVar, wVar, z, tVar, jVar, i, i24);
        }
    }

    public static final void P(i47.j jVar, p69.g gVar, p69.b bVar, w wVar, p69.j jVar2, p69.b bVar2, p69.b bVar3, m mVar, int i) {
        Object next;
        String strQ;
        String strB8;
        String str;
        bf bfVar = (bf) mVar;
        bfVar.CG(2097939476);
        int iGS = g51.d.GS(bfVar, bVar3, i, 0, g51.d.GP(bfVar, bVar2, i, 0, g51.d.GL(bfVar, jVar2, i, 0, g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, jVar, i, i)))))));
        if (g51.d.JD(bfVar, iGS)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141857, bfVar);
            Iterator it = jVar.B.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (((i47.h) next).F == null);
            i47.h hVar = (i47.h) next;
            if (jVar.F) {
                strQ = d37.b5.Q(bfVar, 1780194266, R.string._0_resource_name_obfuscated_res_0x7f141853, bfVar, false);
            } else {
                bfVar.CD(-648479255);
                bfVar.Z(false);
                strQ = null;
            }
            if (hVar == null) {
                bfVar.CD(-648442241);
                str = null;
            } else {
                bfVar.CD(-648442240);
                String strBL = BL(hVar, bfVar);
                i47.n nVar = hVar.F;
                if (nVar == null) {
                    bfVar.CD(-1903378052);
                    strB8 = null;
                } else {
                    bfVar.CD(1046979365);
                    strB8 = B8(nVar, bfVar);
                }
                bfVar.Z(false);
                str = strBL + ": " + strB8;
            }
            bfVar.Z(false);
            if (str == null) {
                str = strQ;
            }
            b1.C(wVar, p52.b2.C9(p52.t.C0(new String[]{strS, str}), ". ", null, null, null, 62), jVar2, null, null, null, 0, 0L, 0L, true, null, 0.0f, null, i9.k.G(-1721035570, new g0((Object) strS, (Object) strQ, (Object) jVar, (Object) gVar, bVar, (Object) bVar3, bVar2, (byte) 24), bfVar), bfVar, ((iGS >> 9) & 14) | 805306368 | ((iGS >> 6) & 896), 3072, 7672);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i02.f(jVar, gVar, bVar, wVar, jVar2, bVar2, bVar3, i);
        }
    }

    public static final void Q(w wVar, String str, m mVar, int i) {
        k9.d dVarB;
        String strT;
        bf bfVar = (bf) mVar;
        bfVar.CG(2366464);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            if (bc_.P(bfVar)) {
                bfVar.CD(1780156957);
                bfVar.Z(false);
                dVarB = null;
            } else {
                bfVar.CD(-2020784729);
                dVarB = g98.w.B(g98.d.F.DZ, bfVar, 0);
                bfVar.Z(false);
            }
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141ab3, bfVar);
            if (str == null) {
                bfVar.CD(1780297914);
                strT = null;
            } else {
                bfVar.CD(1780297915);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141ab2, new Object[]{str}, bfVar);
            }
            bfVar.Z(false);
            g94.p.D(dVarB, strS, wVar, strT, null, 0.0f, bfVar, ((iB5 << 3) & 896) | 8, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bh9(str, wVar, i, (byte) 18);
        }
    }

    public static final void R(int i, int i24, m mVar, p69.b bVar, boolean z, boolean z8) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1998796117);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.B6(bfVar, z8, i, i24, g51.d.G(bfVar, z, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            if ((i24 & 2) != 0) {
                z8 = false;
            }
            hp hpVarB = hs.B(bfVar);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14185f, bfVar);
            L(((iGB << 3) & 896) | ((iGB << 9) & 7168), 0, bfVar, hs.D(j6.s.CF, hpVarB, Boolean.TRUE), strS, (p69.b) g51.r.C(bfVar, bfVar.N(hpVarB) | g51.r.D(iGB, 256), new c5(hpVarB, bVar, (byte) 1)), z8, z);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e32.cn(z, z8, bVar, i, i24);
        }
    }

    public static final void S(d21.h hVar, p69.g gVar, p69.g gVar2, p69.g gVar3, p69.b bVar, p69.g gVar4, d23.p pVar, w wVar, m mVar, int i) {
        String strQ;
        bf bfVar = (bf) mVar;
        bfVar.CG(-266558172);
        byte b = 0;
        int iF4 = g51.d.F4(bfVar, wVar, i, 0, g51.d.DB(bfVar, pVar, i, g51.d.GM(bfVar, gVar4, i, g51.d.GJ(bfVar, bVar, i, g51.d.GF(bfVar, gVar3, i, g51.d.GB(bfVar, gVar2, i, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, hVar, i, i))))))));
        if (g51.d.JB(bfVar, iF4)) {
            boolean zBooleanValue = ((Boolean) gVar.invoke(new ds(hVar.B))).booleanValue();
            if (((Boolean) gVar4.invoke(new k32.dn(hVar.B))).booleanValue()) {
                strQ = d37.b5.Q(bfVar, 1535660978, R.string._0_resource_name_obfuscated_res_0x7f14149a, bfVar, false);
            } else {
                bfVar.CD(360900345);
                bfVar.Z(false);
                strQ = null;
            }
            bm.M(hVar, zBooleanValue, (p69.b) g51.r.C(bfVar, g51.r.D(iF4, 260), new g5(gVar2, hVar, b)), (p69.b) g51.r.C(bfVar, g51.r.D(iF4, 2052), new g5(gVar3, hVar, (byte) 1)), bVar, wVar, null, null, null, strQ, pVar, bfVar, (57358 & iF4) | ((iF4 >> 6) & 458752), (iF4 >> 18) & 14, 448);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h0.bx((Object) hVar, (Object) gVar, (Object) gVar2, (Object) gVar3, (Object) bVar, (Object) gVar4, (Object) pVar, (Object) wVar, i, (byte) 4);
        }
    }

    public static final String T(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = (char) (cCharAt + ' ');
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static final void V(int i, Throwable th) {
        g59.b1 b1Var = g59.b1.B;
        RuntimeException runtimeException = new RuntimeException(e8.l.W("Markdown parse failed: ", z7.d.T(th)));
        f04.ds.BW(runtimeException, th);
        Map mapSingletonMap = Collections.singletonMap("source_length", Integer.valueOf(i));
        mapSingletonMap.getClass();
        g59.b1.M(b1Var, runtimeException, null, g59.z.CG, mapSingletonMap, null, 50);
    }

    public static final String W(String str) {
        if (x.D1(str)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        return null;
    }

    public static final String X(String str) {
        if (x.D1(str)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        return null;
    }

    public static final i22.b3 Z(i22.bf bfVar, p90.b4 b4Var) {
        return new i22.b3(bfVar, b4Var, (byte) 0);
    }
}
