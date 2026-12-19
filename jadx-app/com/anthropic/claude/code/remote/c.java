package com.anthropic.claude.code.remote;

import b08.bm;
import d2.bv;
import d2.fn;
import d37.b5;
import d54.bd5;
import d56.bn;
import d98.bf4;
import d99.bd;
import e33.b0;
import e4.cz;
import e4.d3;
import e4.dn;
import e4.q;
import e4.z;
import e58.p;
import e6.b8;
import e6.bc_;
import e80.h;
import f15.kt;
import f15.r0;
import f15.ss;
import f16.bg3;
import f16.bh8;
import f16.c45;
import f16.c46;
import f16.c49;
import f16.c50;
import f16.c53;
import f16.dc;
import f16.dd;
import f16.hd;
import f16.ls;
import f16.pp;
import f16.xl;
import f16.zz;
import f33.b51;
import f33.bx9;
import f33.sb;
import f34.d0;
import f34.k8;
import f36.fw;
import g35.f;
import g51.d;
import g66.bg;
import g86.bj;
import g86.bp;
import g90.d2;
import h01.b1;
import h01.b2;
import h13.t;
import h14.b4;
import h14.dq;
import h14.dv;
import h14.gz;
import h14.h3;
import h14.h9;
import h9.b3;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cf;
import h9.cj;
import h9.ct;
import h9.j;
import h9.l;
import h9.m;
import i9.k;
import i94.c2;
import j18.d15;
import j6.s;
import j6.w;
import java.util.List;
import k56.cr;
import k61.b9;
import m4.cg;
import m4.cm;
import n1.r;
import n1.x;
import org.chromium.net.R;
import p69.g;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final void B(w wVar, p69.b bVar, boolean z, m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-356486178);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.J(fn.X(i)) ? 4 : 2) | i24;
        }
        int iC5 = d.C5(bfVar, wVar, i24, 0, d.GB(bfVar, bVar, i24, d.W(bfVar, z, i24, i39)));
        if (d.JC(bfVar, iC5)) {
            d3 d3VarF = h12.c.F(bfVar);
            w wVarN = cr.N(t.J(t.G(wVar, h12.c.N(i, bfVar, (iC5 & 14) | 48), 0.0f), null, bfVar, 0, 3), z, null, new r(0), null, bVar, 10);
            i9.d dVar = xl.BD;
            if (dVar == null) {
                dVar = new i9.d(1374221013, new zz((byte) 5), false);
                xl.BD = dVar;
            }
            i9.d dVar2 = xl.BF;
            if (dVar2 == null) {
                dVar2 = new i9.d(671625174, new zz((byte) 4), false);
                xl.BF = dVar2;
            }
            t.B(dVar, dVar2, wVarN, null, null, 0L, d3VarF, 0.0f, null, 0.0f, 0.0f, null, false, null, null, bfVar, 54, 0, 32696);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h((byte) 1, i, i24, wVar, bVar, z);
        }
    }

    public static final void C(cz czVar, p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1259027474);
        int iG7 = d.G7(bfVar, bVar, i, d.F(bfVar, czVar, i, i));
        if (d.J6(bfVar, iG7)) {
            String strS = f.S(R.string._0_resource_name_obfuscated_res_0x7f140eb4, bfVar);
            bp bpVar = bp.CH;
            w wVarB8 = q.B8(q.B5(dn.H(s.CF, 1.0f), czVar), 0.0f, 8.0f, 1);
            i9.d dVar = xl.BG;
            if (dVar == null) {
                i9.d dVar2 = new i9.d(1284185232, new zz((byte) 3), false);
                xl.BG = dVar2;
                dVar = dVar2;
            }
            g86.w.C(strS, wVarB8, false, dVar, bpVar, null, null, null, null, 0, null, null, null, bVar, bfVar, 27648, (iG7 << 6) & 7168, 8164);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c46(czVar, bVar, i);
        }
    }

    public static final void D(b51 b51Var, int i, boolean z, String str, String str2, p69.b bVar, w wVar, m mVar, int i24) {
        String strQ;
        i9.d dVarG;
        bf bfVar = (bf) mVar;
        bfVar.CG(-2060773091);
        int iF = d.F(bfVar, b51Var, i24, i24);
        if ((i24 & 48) == 0) {
            iF |= bfVar.J(fn.X(i)) ? 32 : 16;
        }
        int iDM = d.DM(bfVar, wVar, i24, 0, d.GM(bfVar, bVar, i24, d.CB(bfVar, str2, i24, d.BT(bfVar, str, i24, d.BC(bfVar, z, i24, iF)))));
        if (d.JD(bfVar, iDM)) {
            if (b51Var.D) {
                strQ = b5.Q(bfVar, -423008648, R.string._0_resource_name_obfuscated_res_0x7f14176b, bfVar, false);
            } else {
                bfVar.CD(-228300509);
                sb sbVar = b51Var.C;
                strQ = sbVar != null ? sbVar.JX : null;
                if (strQ == null) {
                    strQ = b5.Q(bfVar, -423005630, R.string._0_resource_name_obfuscated_res_0x7f140eb2, bfVar, false);
                } else {
                    bfVar.CD(-423006529);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            if (b51Var.G) {
                bfVar.CD(-226764831);
                dVarG = k.G(1715852239, new bd5((Object) b51Var, z, (Object) bVar, (byte) 20), bfVar);
                bfVar.Z(false);
            } else if (b51Var.F) {
                bfVar.CD(-226237180);
                dVarG = k.G(-1538939770, new r0(b51Var, (byte) 11), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-226092256);
                bfVar.Z(false);
                dVarG = null;
            }
            t.B(k.G(1323306900, new ss(b51Var, str, str2, (byte) 17), bfVar), k.G(54636821, new pp(strQ, (byte) 6), bfVar), t.G(wVar, h12.c.N(i, bfVar, ((iDM >> 3) & 14) | 48), 0.0f), null, dVarG, 0L, h12.c.F(bfVar), 0.0f, null, 0.0f, 0.0f, fw.C3(bfVar) ? new b1(2, 2) : b2.CH, false, null, null, bfVar, 54, 0, 30632);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b0(b51Var, i, z, str, str2, bVar, wVar, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x008d  */
    public static final void F(final List list, final boolean z, final boolean z8, final String str, final String str2, h14.fw fwVar, final p69.b bVar, final g gVar, b8 b8Var, final String str3, m mVar, int i) {
        boolean z10;
        bf bfVar = (bf) mVar;
        bfVar.CG(1498949652);
        int iG3 = d.G3(bfVar, str3, i, 0, d.FG(bfVar, b8Var, i, 0, d.GT(bfVar, gVar, i, d.GQ(bfVar, bVar, i, d.CT(bfVar, fwVar, i, d.CB(bfVar, str2, i, d.BT(bfVar, str, i, d.BC(bfVar, z8, i, d.W(bfVar, z, i, d.H4(bfVar, list, i, i))))))))));
        if (d.J4(bfVar, iG3)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            final int i24 = bVar == null ? 0 : 1;
            d3 d3VarD = q.D(0.0f, fwVar.D, 0.0f, fwVar.C, 5);
            w wVarH = dn.H(s.CF, 1.0f);
            boolean zD = g51.r.D(iG3, 1048576);
            if ((iG3 & 14) != 4) {
                z10 = false;
                if ((iG3 & 8) != 0 && bfVar.N(list)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            dv.F(wVarH, b8Var, d3VarD, null, null, 0, 0, (g) g51.r.C(bfVar, bfVar.J(i24) | zD | z10 | g51.r.D(iG3, 2304) | g51.r.D(iG3, 8404992) | g51.r.D(iG3, 536870944), new g() { // from class: f16.c48
                @Override // p69.g
                public final Object invoke(Object obj) {
                    e6.b1 b1Var = (e6.b1) obj;
                    p69.b bVar2 = bVar;
                    List list2 = list;
                    int i39 = i24;
                    boolean z11 = z8;
                    if (bVar2 != null) {
                        e6.b1.D(b1Var, "add-people", null, new i9.d(-1132705745, new f09.bs(list2, i39, z11, bVar2), true), 2);
                    }
                    b1Var.F(list2.size(), new c51(new zz((byte) 22), list2, (byte) 0), new d64.bz(list2, (byte) 25), new i9.d(2039820996, new c52(list2, i39, list2, z11, str, str2, gVar), true));
                    if (z) {
                        e6.b1.D(b1Var, "truncated", null, new i9.d(1973125030, new d51.bx(str3, (byte) 11), true), 2);
                    }
                    return p51.b2.B;
                }
            }), bfVar, ((iG3 >> 21) & 112) | 6, 120);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d56.h(list, z, z8, str, str2, fwVar, bVar, gVar, b8Var, str3, i);
        }
    }

    public static final void G(c45 c45Var, h14.fw fwVar, bg bgVar, k61.b8 b8Var, m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(270429236);
        int iC0 = d.C0(bfVar, b8Var, i, i24, d.BH(bfVar, bgVar, i, i24, d.V(bfVar, fwVar, i, d.F(bfVar, c45Var, i, i))));
        if (d.JC(bfVar, iC0)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 4) != 0) {
                    bgVar = (bg) g17.b.C(bg.class, bfVar);
                    iC0 &= -897;
                }
                b8Var = b9.B(bfVar);
            } else {
                bfVar.C4();
                if ((i24 & 4) != 0) {
                    iC0 &= -897;
                }
            }
            int i39 = iC0 & (-7169);
            bfVar.B0();
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = j.BH(null);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            p69.j jVar = (p69.j) g51.r.C(bfVar, g51.r.D(i39, 4) | bfVar.L(b8Var), new ss(c45Var, b8Var, c6Var, (byte) 18));
            z.B(x.C(dn.W(s.CF, 1.0f), false, (g) g51.r.C(bfVar, false, new hd(c6Var, (byte) 15))), bfVar, 0);
            f33.c cVar = (f33.c) c45Var.J.getValue();
            String strBW = c2.BW(bgVar.G(), bfVar);
            p69.b bVarM = M(c45Var, bfVar, i39 & 14);
            if (!c45Var.C.M()) {
                bVarM = null;
            }
            bg3.B0(cVar, strBW, jVar, bVarM, fwVar, bfVar, (i39 << 9) & 57344);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bn((Object) c45Var, (Object) fwVar, (Object) bgVar, (Object) b8Var, i, i24, (byte) 17);
        }
    }

    public static final void H(c45 c45Var, h14.fw fwVar, p69.b bVar, b8 b8Var, bx9 bx9Var, m mVar, int i, int i24) {
        String strT;
        bf bfVar = (bf) mVar;
        bfVar.CG(764346591);
        int iCH = d.CH(bfVar, bx9Var, i, i24, d.C0(bfVar, b8Var, i, i24, d.GB(bfVar, bVar, i, d.V(bfVar, fwVar, i, d.F(bfVar, c45Var, i, i)))));
        if (d.J8(bfVar, iCH)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 8) != 0) {
                    b8Var = bc_.B(0, 0, bfVar, 0, 3);
                    iCH &= -7169;
                }
                bx9Var = (bx9) g17.b.C(bx9.class, bfVar);
            } else {
                bfVar.C4();
                if ((i24 & 8) != 0) {
                    iCH &= -7169;
                }
            }
            int i39 = iCH & (-57345);
            bfVar.B0();
            bm bmVar = c45Var.C;
            List list = (List) ((b3) bmVar.G).getValue();
            boolean zBooleanValue = ((Boolean) ((b3) bmVar.H).getValue()).booleanValue();
            d15 d15VarK = bmVar.K();
            bx9 bx9Var2 = bx9Var;
            F(list, zBooleanValue, !((Boolean) ((cj) bmVar.M).getValue()).booleanValue(), (String) bx9Var2.D.getValue(), (String) bx9Var2.G.getValue(), fwVar, ((Boolean) ((b3) bmVar.J).getValue()).booleanValue() ? bVar : null, (g) g51.r.C(bfVar, g51.r.D(i39, 4), new ls(c45Var, (byte) 12)), b8Var, d15VarK != null ? d15VarK.BG : null, bfVar, ((i39 << 12) & 458752) | ((i39 << 15) & 234881024));
            b51 b51Var = (b51) c45Var.H.getValue();
            if (b51Var == null) {
                bfVar.CD(-1266540281);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1266540280);
                sb sbVar = b51Var.C;
                String str = sbVar != null ? sbVar.JX : null;
                if (str == null) {
                    bfVar.CD(2139813522);
                    strT = null;
                } else {
                    bfVar.CD(2139813523);
                    strT = f.T(R.string._0_resource_name_obfuscated_res_0x7f140ebd, new Object[]{str}, bfVar);
                }
                bfVar.Z(false);
                if (strT == null) {
                    strT = b5.Q(bfVar, 484671179, R.string._0_resource_name_obfuscated_res_0x7f140ebe, bfVar, false);
                } else {
                    bfVar.CD(484667490);
                    bfVar.Z(false);
                }
                boolean zM = bmVar.M();
                int i100 = R.string._0_resource_name_obfuscated_res_0x7f140ebc;
                if (zM) {
                    i100 = R.string._0_resource_name_obfuscated_res_0x7f140ebb;
                }
                d2.R(strT, f.S(i100, bfVar), f.S(R.string._0_resource_name_obfuscated_res_0x7f140eb9, bfVar), bj.CH, (p69.b) g51.r.C(bfVar, g51.r.D(i39, 4) | bfVar.L(b51Var), new c50(c45Var, b51Var, (byte) 0)), (p69.b) g51.r.C(bfVar, g51.r.D(i39, 4), new c49(c45Var, (byte) 1)), null, null, null, false, false, null, null, null, false, null, null, false, null, false, false, bfVar, 3072, 0, 0, 4194240);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bv((byte) 19, i, i24, (Object) c45Var, (Object) fwVar, (Object) bVar, (Object) b8Var, (Object) bx9Var);
        }
    }

    public static final void J(String str, p69.b bVar, d0 d0Var, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-710177797);
        int iBH = d.BH(bfVar, d0Var, i, 0, d.G7(bfVar, bVar, i, d.F(bfVar, str, i, i)));
        if (d.JF(bfVar, iBH)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            c45 c45VarN = N(str, d0Var, null, null, bfVar, (iBH & 14) | ((iBH >> 3) & 112), 12);
            ProjectMembersDestination.Dismissed dismissed = ProjectMembersDestination.Dismissed.INSTANCE;
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.L(c45VarN), new c49(c45VarN, (byte) 0));
            String strL = l01.b.L(p70.b8.B(ProjectMembersDestination.class));
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (objBV == bsVar) {
                objBV = dc.CN;
                bfVar.CQ(objBV);
            }
            g gVar = (g) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = dd.CP;
                bfVar.CQ(objBV2);
            }
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new bf4(dismissed, (byte) 16);
                bfVar.CQ(objBV3);
            }
            l08.j jVarBK = k28.b.BK(strL, true, null, null, dismissed, (p69.b) objBV3, bfVar);
            bfVar.CD(54340639);
            i36.bj.F(jVarBK, null, bfVar, 8, 2);
            bfVar.Z(false);
            b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV4 = bfVar.BV();
            if (zN || objBV4 == bsVar) {
                objBV4 = new d99.bc_(b4VarBM, jVarBK, dismissed, (byte) 10);
                bfVar.CQ(objBV4);
            }
            p69.b bVar3 = (p69.b) objBV4;
            bfVar.CD(-437761250);
            g04.b.H(jVarBK, strL, bVar3, bfVar, 8);
            bfVar.Z(false);
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = h0.ct.M(0, bfVar);
            }
            cf cfVar = (cf) objBV5;
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = j.BH(null);
                bfVar.CQ(objBV6);
            }
            c6 c6Var = (c6) objBV6;
            boolean zL = bfVar.L(bVar3) | bfVar.L(null);
            Object objBV7 = bfVar.BV();
            if (zL || objBV7 == bsVar) {
                objBV7 = new d37.b8(bVar3, (byte) 16);
                bfVar.CQ(objBV7);
            }
            bd bdVar = new bd(bVar3, bVar, (byte) 6);
            g04.b.J(c6Var, strL, jVarBK, cfVar, h9.CF, null, gz.CG, gVar, false, bVar2, null, b4VarBM, (p69.b) objBV7, bdVar, bfVar, 28166, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV8 = bfVar.BV();
            if (zL2 || objBV8 == bsVar) {
                objBV8 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar3);
                bfVar.CQ(objBV8);
            }
            h3 h3Var = (h3) objBV8;
            j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.N(h3Var), new b(h3Var)));
            j.L(bfVar, c45VarN, (p69.j) g51.r.C(bfVar, bfVar.L(c45VarN), new c53(c45VarN, (byte) 0)));
            dq.G(h3Var, null, null, false, false, 0.0f, null, c45VarN.G, null, null, false, new p((Object) c45VarN, (Object) M(c45VarN, bfVar, 0), (Object) h3Var, (byte) 19), bfVar, 0, 0, 1918);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new kt(str, bVar, d0Var, i, (byte) 18);
        }
    }

    public static final float K(m mVar) {
        boolean zC3 = fw.C3(mVar);
        bf bfVar = (bf) mVar;
        if (!zC3) {
            bfVar.CD(432667194);
            bfVar.Z(false);
            return 32.0f;
        }
        bfVar.CD(432666067);
        float fL = k67.bc_.L(32.0f, L(bfVar).B.D, bfVar);
        bfVar.Z(false);
        return fL;
    }

    public static final n4.bs L(m mVar) {
        j93.b3 b3Var = j93.b4.B;
        return j93.b4.D(mVar).W.B.K;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    public static final p69.b M(c45 c45Var, m mVar, int i) {
        boolean z;
        g37.j jVar = (g37.j) g17.b.C(g37.j.class, mVar);
        bf bfVar = (bf) mVar;
        cg cgVar = (cg) bfVar.Q(cm.F);
        Object objBV = bfVar.BV();
        bs bsVar = l.B;
        if (objBV == bsVar) {
            objBV = j.B0(bfVar);
            bfVar.CQ(objBV);
        }
        p90.b8 b8Var = (p90.b8) objBV;
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(c45Var)) {
            z = (i & 6) == 4;
        }
        boolean zL = bfVar.L(b8Var) | bfVar.L(cgVar) | z | bfVar.L(jVar);
        Object objBV2 = bfVar.BV();
        if (zL || objBV2 == bsVar) {
            objBV2 = new bh8((Object) b8Var, (Object) cgVar, (Object) jVar, (Object) c45Var, (byte) 4);
            bfVar.CQ(objBV2);
        }
        return (p69.b) objBV2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    public static final c45 N(String str, d0 d0Var, k8 k8Var, bg bgVar, m mVar, int i, int i24) {
        boolean z;
        if ((i24 & 4) != 0) {
            k8Var = (k8) g17.b.C(k8.class, mVar);
        }
        if ((i24 & 8) != 0) {
            bgVar = (bg) g17.b.C(bg.class, mVar);
        }
        bf bfVar = (bf) mVar;
        Object objBV = bfVar.BV();
        bs bsVar = l.B;
        if (objBV == bsVar) {
            objBV = j.B0(bfVar);
            bfVar.CQ(objBV);
        }
        p90.b8 b8Var = (p90.b8) objBV;
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(str)) {
            z = (i & 6) == 4;
        }
        Object objBV2 = bfVar.BV();
        if (z || objBV2 == bsVar) {
            objBV2 = new c45(str, new bm(str, bgVar.D, d0Var), new bh8((Object) str, (Object) bgVar, (Object) d0Var, (Object) k8Var, (byte) 3), b8Var);
            bfVar.CQ(objBV2);
        }
        return (c45) objBV2;
    }
}
