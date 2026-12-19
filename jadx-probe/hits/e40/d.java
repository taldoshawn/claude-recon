package e40;

import c27.b0;
import d12.b4;
import d12.bn;
import d12.x;
import d3.ck;
import d37.bb;
import d54.s4;
import d64.cn;
import d68.gd;
import e00.b1;
import e00.fs;
import e30.b2;
import e36.cr;
import e38.dv;
import e4.b5;
import e4.q;
import f62.bs;
import g51.r;
import g90.d2;
import h14.fw;
import h9.bf;
import h9.c6;
import h9.ct;
import j6.s;
import j6.w;
import java.util.ArrayList;
import java.util.List;
import k32.cv;
import k32.d7;
import k32.ff;
import k61.b8;
import k61.b9;
import p52.v;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static final ck B = new ck(0.85f, 900.0f, Float.valueOf(0.002f));
    public static volatile i9.d C;
    public static volatile i9.d D;

    public static final void B(b bVar, b8 b8Var, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1915424443);
        int iV = g51.d.V(bfVar, b8Var, i, g51.d.F(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iV)) {
            F(bVar.B, null, bVar.C, bVar.D, b8Var, bVar.G, bfVar, ((iV << 9) & 57344) | 48, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b1(bVar, b8Var, i, (byte) 28);
        }
    }

    public static final void C(b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(371174222);
        int iF = g51.d.F(bfVar, bVar, i, i);
        if (g51.d.J9(bfVar, iF)) {
            b8 b8VarB = b9.B(bfVar);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            p69.g gVar = (p69.g) r.C(bfVar, r.D(iF, 4) | bfVar.N(b8Var) | bfVar.L(b8VarB), new e21.k(bVar, b8Var, b8VarB, (byte) 9));
            g51.h.B(bfVar, s.CF, b5.B(q.D, j6.c.K1, bfVar, 0));
            B(new b(bVar.B, bVar.C, gVar, bVar.F, bVar.G), b8VarB, bfVar, 0);
            String str = bVar.F;
            if (str == null) {
                bfVar.CD(-920086531);
            } else {
                bfVar.CD(-920086530);
                h12.r.D(0, 0, 6, bfVar, null, str);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fs(bVar, i, (byte) 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    public static final void D(List list, String str, p69.j jVar, fw fwVar, w wVar, String str2, bn bnVar, boolean z, p69.g gVar, p69.l lVar, p69.g gVar2, b bVar, b8 b8Var, h9.m mVar, int i, int i24, int i39) {
        boolean z8;
        int i100;
        bf bfVar = (bf) mVar;
        bfVar.CG(-2088134057);
        int iH4 = g51.d.H4(bfVar, list, i, i);
        if ((i & 48) == 0) {
            iH4 |= bfVar.L(str != null ? new ff(str) : null) ? 32 : 16;
        }
        int iCN = g51.d.CN(bfVar, wVar, i, i39, g51.d.BT(bfVar, fwVar, i, g51.d.GB(bfVar, jVar, i, iH4)));
        if ((196608 & i) == 0) {
            iCN |= bfVar.L(str2 != null ? new cv(str2) : null) ? 131072 : 65536;
        }
        int iH2 = g51.d.H2(bfVar, lVar, i, i39, g51.d.H0(bfVar, gVar, i, i39, g51.d.F5(bfVar, z, i, i39, g51.d.DM(bfVar, bnVar, i, i39, iCN))));
        int i101 = i24;
        if ((i24 & 6) == 0) {
            i101 = i24 | (bfVar.N(gVar2) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i101 |= bfVar.L(bVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i101 |= 128;
        }
        if ((iH2 & 306783379) == 306783378) {
            z8 = (i101 & 147) != 146;
        }
        if (bfVar.C1(z8, iH2 & 1)) {
            bfVar.C6();
            int i102 = i & 1;
            s sVar = s.CF;
            if (i102 == 0 || bfVar.BC()) {
                if ((i39 & 64) != 0) {
                    bnVar = null;
                }
                if ((i39 & 128) != 0) {
                    z = false;
                }
                if ((i39 & 256) != 0) {
                    gVar = (p69.g) r.C(bfVar, false, new dv((byte) 7));
                }
                b8Var = b9.B(bfVar);
                i100 = i101 & (-897);
                wVar = sVar;
            } else {
                bfVar.C4();
                i100 = i101 & (-897);
            }
            bfVar.B0();
            e4.m mVar2 = new e4.m(h12.c.H, true, new bs((byte) 9));
            w wVarBB = q.BB(wVar, 0.0f, fwVar.D, 0.0f, fwVar.C, 5);
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarBB, b5.B(mVar2, kVar, bfVar, 0));
            if (list.isEmpty()) {
                bfVar.CD(1641140193);
                bfVar.Z(false);
            } else {
                bfVar.CD(1639355616);
                g51.h.B(bfVar, sVar, b5.B(q.D, kVar, bfVar, 0));
                h12.r.C(390, 2, bfVar, i9.k.G(-1802924338, new b0((Object) list, str, (Object) lVar, (Object) gVar2, (Object) b8Var, (Object) jVar, (byte) 19), bfVar), f2.d.D(sVar), false);
                if (str2 != null) {
                    bfVar.CD(369658871);
                    j.F(null, str2, bfVar, (iH2 >> 15) & 14);
                } else {
                    bfVar.CD(-1425439406);
                }
                bfVar.Z(false);
                bfVar.Z(true);
                bfVar.Z(false);
            }
            if (bnVar != null) {
                bfVar.CD(1641178292);
                bn bnVar2 = bnVar;
                String str3 = bnVar2.C;
                String str4 = bnVar2.D;
                if (str4 == null) {
                    str4 = null;
                }
                F(str3, str4, z, gVar, b8Var, null, bfVar, (iH2 >> 15) & 8064, 32);
                bfVar.Z(false);
            } else {
                bfVar.CD(1641313793);
                bfVar.Z(false);
            }
            if (bVar != null) {
                bfVar.CD(1641350435);
                B(bVar, b8Var, bfVar, (i100 >> 3) & 126);
                bfVar.Z(false);
            } else {
                bfVar.CD(1641410017);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p(list, str, jVar, fwVar, wVar, str2, bnVar, z, gVar, lVar, gVar2, bVar, b8Var, i, i24, i39);
        }
    }

    public static final void F(String str, String str2, boolean z, p69.g gVar, b8 b8Var, p69.j jVar, h9.m mVar, int i, int i24) {
        h15.k kVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(95856678);
        int iGP = g51.d.GP(bfVar, jVar, i, i24, g51.d.CB(bfVar, b8Var, i, g51.d.GF(bfVar, gVar, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))));
        if (g51.d.J5(bfVar, iGP)) {
            if ((i24 & 32) != 0) {
                jVar = null;
            }
            if (jVar == null) {
                bfVar.CD(-486706317);
                kVar = null;
            } else {
                bfVar.CD(1923962446);
                kVar = (h15.k) jVar.invoke(bfVar, Integer.valueOf((iGP >> 15) & 14));
            }
            bfVar.Z(false);
            h12.r.C(384, 3, bfVar, i9.k.G(-709242044, new cr(kVar, i9.k.G(1017222938, new b2(str2, str, z, gVar, b8Var), bfVar), (byte) 1), bfVar), null, false);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cn(str, (Object) str2, z, (p51.d) gVar, (Object) b8Var, (Object) jVar, i, i24, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    public static final p69.g G(ArrayList arrayList, String str, p69.g gVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h9.j.BH(null);
            bfVar.CQ(objBV);
        }
        c6 c6Var = (c6) objBV;
        x xVar = (x) c6Var.getValue();
        b4 b4Var = xVar != null ? xVar.B7 : null;
        if (b4Var == null) {
            bfVar.CD(-2012009887);
            bfVar.Z(false);
        } else {
            bfVar.CD(-2012009886);
            String str2 = b4Var.B;
            String str3 = b4Var.C;
            String str4 = b4Var.D;
            boolean z = true;
            if ((((i & 896) ^ 384) <= 256 || !bfVar.L(gVar)) && (i & 384) != 256) {
                z = false;
            }
            Object objBV2 = bfVar.BV();
            if (z || objBV2 == bsVar) {
                objBV2 = new s4(c6Var, gVar, (byte) 9);
                bfVar.CQ(objBV2);
            }
            g90.r rVar = new g90.r(str4, null, false, false, (p69.b) objBV2, 14);
            String str5 = b4Var.F;
            g90.q qVar = g90.q.CK;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new e32.r(c6Var, (byte) 21);
                bfVar.CQ(objBV3);
            }
            List listT = v.T(rVar, new g90.r(str5, qVar, false, false, (p69.b) objBV3, 12));
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = new e32.r(c6Var, (byte) 22);
                bfVar.CQ(objBV4);
            }
            d2.D((p69.b) objBV4, str2, listT, null, str3, 0, false, null, bfVar, 6, 232);
            bfVar.Z(false);
        }
        boolean z8 = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.N(arrayList)) && (i & 6) != 4) {
            z8 = false;
        }
        boolean z10 = true;
        if (((i & 112) ^ 48) > 32) {
            if (!bfVar.L(str != null ? new d7(str) : null)) {
                if ((i & 48) != 32) {
                    z10 = false;
                }
            }
        } else if ((i & 48) != 32) {
            z10 = false;
        }
        boolean z11 = z8 | z10;
        boolean z12 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.L(gVar)) && (i & 384) != 256) {
            z12 = false;
        }
        boolean z13 = z12 | z11;
        Object objBV5 = bfVar.BV();
        if (z13 || objBV5 == bsVar) {
            objBV5 = new bb(arrayList, str, gVar, c6Var, (byte) 7);
            bfVar.CQ(objBV5);
        }
        c6 c6VarBS = h9.j.BS((p69.g) objBV5, bfVar);
        Object objBV6 = bfVar.BV();
        if (objBV6 == bsVar) {
            objBV6 = new gd(c6VarBS, (byte) 3);
            bfVar.CQ(objBV6);
        }
        return (p69.g) objBV6;
    }
}
