package i87;

import d45.bt;
import d54.fs;
import d72.kh;
import d99.bd;
import e00.c4;
import e4.d3;
import f16.df;
import g90.bg;
import h0.hz;
import h0.jh;
import h01.bk;
import h01.bm;
import h02.bb;
import h02.bc_;
import h14.dq;
import h14.fw;
import h14.gz;
import h14.h0;
import h14.h3;
import h14.h9;
import h48.f4;
import h9.bf;
import h9.bs;
import h9.c5;
import h9.c6;
import h9.cf;
import h9.cr;
import h9.ct;
import h9.dl;
import i54.d6;
import i70.d2;
import i75.c9;
import i79.ch;
import i82.c2;
import java.util.List;
import java.util.Set;
import k32.dn;
import k51.b9;
import k51.bz;
import k51.c0;
import m4.cm;
import org.chromium.net.R;
import p70.b8;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b1 {
    public static final c26.b5 B = new c26.b5(13);
    public static volatile i9.d C;
    public static volatile i9.d D;
    public static volatile i9.d F;
    public static volatile i9.d G;
    public static volatile i9.d H;

    /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
    public static final void B(Set set, p69.g gVar, p69.b bVar, p92.b2 b2Var, p69.b bVar2, p69.b bVar3, String str, p69.b bVar4, String str2, b bVar5, h9.m mVar, int i, int i24) {
        int i39;
        boolean z;
        p69.b bVar6;
        b bVar7 = bVar5;
        bf bfVar = (bf) mVar;
        bfVar.CG(1798114462);
        int iGP = g51.d.GP(bfVar, bVar3, i, i24, g51.d.GL(bfVar, bVar2, i, i24, g51.d.HH(bfVar, b2Var, i, i24, g51.d.GB(bfVar, bVar, i, g51.d.G7(bfVar, gVar, i, g51.d.H4(bfVar, set, i, i))))));
        if ((1572864 & i) == 0) {
            iGP |= bfVar.L(str != null ? new dn(str) : null) ? 1048576 : 524288;
        }
        int iFZ = g51.d.FZ(bfVar, bVar7, i, i24, g51.d.FM(bfVar, str2, i, i24, g51.d.GT(bfVar, bVar4, i, iGP)));
        if (g51.d.J4(bfVar, iFZ)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 8) != 0) {
                    b2Var = null;
                }
                if ((i24 & 256) != 0) {
                    str2 = null;
                }
                g16.b2 b2Var2 = (g16.b2) bfVar.Q(g17.b.B);
                k34.b bVarJ = J(set, bfVar);
                boolean zN = bfVar.N(b2Var2);
                boolean z8 = true;
                if ((((iFZ & 14) ^ 6) <= 4 || !bfVar.N(set)) && (iFZ & 6) != 4) {
                    z8 = false;
                }
                bVar7 = (b) l01.b.Q(b8.B(b.class), l01.b.L(b8.B(b.class)), null, (p69.g) g51.r.C(bfVar, bfVar.J(bVarJ.ordinal()) | z8 | zN, new i79.b4(b2Var2, set, bVarJ, (byte) 3)), bfVar, 4);
                i39 = iFZ & (-1879048193);
            } else {
                bfVar.C4();
                i39 = iFZ & (-1879048193);
            }
            bfVar.B0();
            c6 c6VarBS = h9.j.BS(g35.k.B(bfVar), bfVar);
            p92.k kVar = bVar7.CK;
            if ((i39 & 7168) != 2048) {
                z = false;
                if ((i39 & 4096) != 0 && bfVar.N(b2Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z10 = true;
            if ((i39 & 14) != 4 && ((i39 & 8) == 0 || !bfVar.N(set))) {
                z10 = false;
            }
            i3.b.K(kVar, (p69.j) g51.r.C(bfVar, bfVar.L(c6VarBS) | z10 | z | g51.r.D(i39, 32), new d76.d(b2Var, set, gVar, c6VarBS, (byte) 7)), bfVar, 0);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = d37.b5.F(bfVar);
            }
            jh jhVar = (jh) objBV;
            f89.p.D(bVar7.CL, jhVar, bfVar, 48);
            g16.b2 b2Var3 = (g16.b2) bfVar.Q(g17.b.B);
            bfVar.CD(798431188);
            int iOrdinal = J(set, bfVar).ordinal();
            int i100 = R.plurals._0_resource_name_obfuscated_res_0x7f12012b;
            if (iOrdinal != 0) {
                i100 = R.plurals._0_resource_name_obfuscated_res_0x7f12012d;
            }
            String strP = g35.f.P(i100, set.size(), new Object[]{Integer.valueOf(set.size())}, bfVar);
            bfVar.Z(false);
            bfVar.CD(1411234799);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141777, bfVar);
            bfVar.Z(false);
            String strC9 = p52.b2.C9(p52.t.C0(new String[]{strS, str2}), " ", null, null, null, 62);
            if (strC9.length() == 0) {
                strC9 = null;
            }
            if (bVar4 == null) {
                bfVar.CD(799015661);
                bfVar.Z(false);
                bVar6 = null;
            } else {
                bfVar.CD(799015662);
                bVar6 = (p69.b) g51.r.C(bfVar, bfVar.L(bVar7) | bfVar.L(bVar4), new c9(bVar7, bVar4, (byte) 24));
                bfVar.Z(false);
            }
            dn dnVar = (dn) bVar7.CM.getValue();
            String str3 = dnVar != null ? dnVar.B : null;
            boolean zL = bfVar.L(b2Var3);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = (d) b2Var3.J(d.class, null);
                bfVar.CQ(objBV2);
            }
            F(strP, strC9, (p69.g) g51.r.C(bfVar, bfVar.L(bVar7) | g51.r.D(i39, 131072), new i86.b(bVar7, bVar3, (byte) 3)), bVar, null, str, bVar6, bVar2, jhVar, str3, (d) objBV2, bfVar, ((i39 << 3) & 7168) | 100663296 | ((i39 >> 3) & 458752) | ((i39 << 9) & 29360128), 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f36.b5(set, gVar, bVar, b2Var, bVar2, bVar3, str, bVar4, str2, bVar7, i, i24);
        }
    }

    public static final void C(j6.w wVar, int i, h9.m mVar, int i24) {
        int i39;
        bf bfVar = (bf) mVar;
        bfVar.CG(-144867603);
        int i100 = i24 & 1;
        if (i100 != 0) {
            i39 = i | 6;
        } else {
            i39 = i;
            if ((i & 6) == 0) {
                i39 = (bfVar.L(wVar) ? 4 : 2) | i;
            }
        }
        if (bfVar.C1((i39 & 3) != 2, i39 & 1)) {
            if (i100 != 0) {
                wVar = j6.s.CF;
            }
            g94.p.D((k9.d) g94.p.K(g98.w.B(g98.d.F.J1, bfVar, 0), bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1411e7, bfVar), wVar, g35.f.S(((k34.b) bfVar.Q(k34.c.D)).CK, bfVar), null, 0.0f, bfVar, ((i39 << 6) & 896) | 8, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bt((byte) 25, i, i24, wVar);
        }
    }

    public static final void D(final int i, final int i24, final float f, h9.m mVar, final int i39) {
        bf bfVar = (bf) mVar;
        bfVar.CG(996172567);
        if (g51.d.JF(bfVar, g51.d.B7(bfVar, f, i39, g51.d.S(bfVar, i24, i39, g51.d.C(bfVar, i, i39, i39))))) {
            bc_ bc_VarB = bb.B(false, bfVar, 1);
            d3 d3VarF = h12.c.F(bfVar);
            j6.w wVarG = h13.t.G(e4.dn.H(e4.q.B5(j6.s.CF, h12.c.M(i)), 1.0f), M(i, i24, bfVar), 0.0f);
            i9.d dVarG = i9.k.G(58465088, new d72.z((c5) bc_VarB, f, (byte) 6), bfVar);
            i9.d dVarG2 = i9.k.G(-1880074209, new e72.d(i, bc_VarB, f), bfVar);
            i9.d dVar = H;
            if (dVar == null) {
                dVar = new i9.d(894242492, new ch((byte) 11), false);
                H = dVar;
            }
            h13.t.B(dVarG, dVarG2, wVarG, null, dVar, 0L, d3VarF, 0.0f, null, 0.0f, 0.0f, null, false, null, null, bfVar, 24630, 0, 32680);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: i87.b2
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iC2 = h9.j.C2(i39 | 1);
                    b1.D(i, i24, f, (h9.m) obj, iC2);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    public static final void F(String str, String str2, p69.g gVar, p69.b bVar, n nVar, String str3, p69.b bVar2, p69.b bVar3, jh jhVar, String str4, d dVar, h9.m mVar, int i, int i24) {
        boolean z;
        int i39;
        boolean zEquals;
        bf bfVar = (bf) mVar;
        bfVar.CG(-963630648);
        int iHK = g51.d.HK(bfVar, nVar, i, 16, g51.d.GF(bfVar, bVar, i, g51.d.GB(bfVar, gVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))));
        if ((196608 & i) == 0) {
            iHK |= bfVar.L(str3 != null ? new dn(str3) : null) ? 131072 : 65536;
        }
        int iFM = g51.d.FM(bfVar, jhVar, i, 16, g51.d.GW(bfVar, bVar3, i, 16, g51.d.GS(bfVar, bVar2, i, 16, iHK)));
        if ((805306368 & i) == 0) {
            iFM |= bfVar.L(str4 != null ? new dn(str4) : null) ? 536870912 : 268435456;
        }
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.L(dVar) ? 4 : 2);
        }
        if ((306783379 & iFM) == 306783378) {
            z = (i100 & 3) != 2;
        }
        if (bfVar.C1(z, iFM & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                nVar = L(null, null, bfVar, 3);
                i39 = iFM & (-57345);
            } else {
                bfVar.C4();
                i39 = iFM & (-57345);
            }
            bfVar.B0();
            boolean z8 = str4 != null;
            int i101 = R.string._0_resource_name_obfuscated_res_0x7f141778;
            if (z8) {
                if (str4 == null) {
                    zEquals = true;
                    if (str3 != null) {
                        zEquals = false;
                    }
                } else if (str3 != null) {
                    zEquals = str4.equals(str3);
                } else {
                    zEquals = false;
                }
                if (zEquals) {
                    i101 = R.string._0_resource_name_obfuscated_res_0x7f141779;
                }
            }
            String strS = g35.f.S(i101, bfVar);
            c6 c6Var = (c6) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, false, new i82.dn((byte) 11)), bfVar, 48);
            bfVar.C8(1663936539, "sheet router");
            bfVar.CB(h0.B.B(B));
            bfVar.CD(1478456390);
            p69.b bVar4 = (p69.b) g51.r.C(bfVar, bfVar.M(z8), new kh((byte) 18, z8));
            int i102 = i39 >> 18;
            String strL = l01.b.L(b8.B(f.class));
            Object objBV = bfVar.BV();
            Object obj = h9.l.B;
            if (objBV == obj) {
                objBV = x.CF;
                bfVar.CQ(objBV);
            }
            p69.g gVar2 = (p69.g) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == obj) {
                objBV2 = z.CG;
                bfVar.CQ(objBV2);
            }
            p69.b bVar5 = (p69.b) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == obj) {
                objBV3 = new z((byte) 1);
                bfVar.CQ(objBV3);
            }
            l08.j jVarBK = k28.b.BK(strL, true, bVar5, null, f.CF, (p69.b) objBV3, bfVar);
            bfVar.CD(478145187);
            bfVar.Z(false);
            h14.b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV4 = bfVar.BV();
            if (zN || objBV4 == obj) {
                objBV4 = new df(b4VarBM, jVarBK, (byte) 7);
                bfVar.CQ(objBV4);
            }
            p69.b bVar6 = (p69.b) objBV4;
            Object objM = e8.l.M(-685644005, false, bfVar);
            if (objM == obj) {
                objM = h0.ct.M(0, bfVar);
            }
            cf cfVar = (cf) objM;
            Object objBV5 = bfVar.BV();
            if (objBV5 == obj) {
                objBV5 = h9.j.BH(null);
                bfVar.CQ(objBV5);
            }
            c6 c6Var2 = (c6) objBV5;
            boolean zL = bfVar.L(bVar6);
            boolean z10 = true;
            if ((((i102 & 112) ^ 48) <= 32 || !bfVar.L(bVar3)) && (i102 & 48) != 32) {
                z10 = false;
            }
            boolean z11 = z10 | zL;
            Object objBV6 = bfVar.BV();
            if (z11 || objBV6 == obj) {
                objBV6 = new bd(bVar6, bVar3, (byte) 9);
                bfVar.CQ(objBV6);
            }
            byte b = 2;
            g04.b.J(c6Var2, strL, jVarBK, cfVar, h9.CG, null, gz.CG, gVar2, false, bVar4, null, b4VarBM, (p69.b) objBV6, new i75.b5(bVar6, b), bfVar, 28166, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV7 = bfVar.BV();
            if (zL2 || objBV7 == obj) {
                objBV7 = new h3(jVarBK, c6Var2, cfVar, b4VarBM, bVar6);
                bfVar.CQ(objBV7);
            }
            h3 h3Var = (h3) objBV7;
            bfVar.Z(false);
            bfVar.B3();
            bfVar.Z(false);
            c6 c6VarBS = h9.j.BS(bVar, bfVar);
            c6 c6VarBS2 = h9.j.BS(Boolean.valueOf(z8), bfVar);
            h9.j.L(bfVar, h3Var, (p69.j) g51.r.C(bfVar, bfVar.N(h3Var) | bfVar.L(c6VarBS), new e02.s(h3Var, c6VarBS, b)));
            dq.G(h3Var, null, null, false, false, 0.0f, null, null, null, jhVar, false, new c4(dVar, h3Var, c6VarBS2, str, str2, nVar, gVar, str4, c6Var, strS, bVar2, str3), bfVar, ((i39 << 3) & 1879048192) | 8, 0, 1534);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d65.c(str, str2, gVar, bVar, nVar, str3, bVar2, bVar3, jhVar, str4, dVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x0153  */
    /* JADX WARN: Code duplicated, block: B:85:0x017d  */
    /* JADX WARN: Code duplicated, block: B:92:0x019c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1, types: [p70.m] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r21v1, types: [p70.m] */
    /* JADX WARN: Type inference failed for: r23v1, types: [p70.m] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r8v1, types: [h9.bf, h9.m, java.lang.Object] */
    public static final void G(n nVar, p69.g gVar, fw fwVar, j6.w wVar, String str, String str2, bz bzVar, l79.k kVar, h9.m mVar, int i, int i24) {
        boolean z;
        boolean z8;
        b1 tVar;
        boolean z10;
        boolean z11;
        boolean z12;
        h9.b3 b3Var = nVar.KD;
        h9.b3 b3Var2 = nVar.KF;
        ?? r10 = (bf) mVar;
        r10.CG(1020937564);
        int iC5 = g51.d.C5(r10, wVar, i, i24, g51.d.BB(r10, fwVar, i, g51.d.G7(r10, gVar, i, g51.d.H4(r10, nVar, i, i))));
        if ((i & 24576) == 0) {
            iC5 |= r10.L(str != null ? new dn(str) : null) ? 16384 : 8192;
        }
        int i39 = i24 & 32;
        int i100 = 196608;
        if (i39 != 0) {
            iC5 |= i100;
        } else if ((196608 & i) == 0) {
            i100 = 65536;
            if (r10.L(str2 != null ? new dn(str2) : null)) {
                i100 = 131072;
            }
            iC5 |= i100;
        }
        int iHW = g51.d.HW(r10, kVar, i, i24, g51.d.DH(r10, bzVar, i, i24, iC5));
        if (g51.d.JB(r10, iHW)) {
            r10.C6();
            if ((i & 1) == 0 || r10.BC()) {
                if (i39 != 0) {
                    str2 = null;
                }
                wVar = j6.s.CF;
            } else {
                r10.C4();
            }
            r10.B0();
            int i101 = iHW & 14;
            byte b = 4;
            if (i101 != 4) {
                z = false;
                if ((iHW & 8) != 0 && r10.N(nVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            p69.g gVar2 = (p69.g) g51.r.C(r10, z, new i85.bb(nVar, b));
            int i102 = 0;
            f07.x.FD(gVar2, r10, 0);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412e2, r10);
            if (bg.G(r10) && !nVar.P1() && ((List) b3Var.getValue()).isEmpty()) {
                z8 = nVar.P4();
            }
            d27.z zVarP7 = nVar.P1() ? nVar.P7() : nVar.P6();
            if (!nVar.P1() && ((List) b3Var.getValue()).isEmpty() && nVar.P4()) {
                tVar = new t((List) b3Var2.getValue());
            } else if (nVar.P8() && nVar.P1()) {
                tVar = r.J;
            } else if (nVar.P8()) {
                tVar = q.J;
            } else {
                tVar = (zVarP7 == null || !((List) b3Var2.getValue()).isEmpty()) ? new t((List) b3Var2.getValue()) : new p(zVarP7);
            }
            g3.w wVar2 = nVar.CP;
            if (i101 != 4) {
                z10 = false;
                if ((iHW & 8) != 0 && r10.N(nVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            ?? r6 = 0;
            r6 = 0;
            int i103 = 0;
            ?? r17 = (p70.m) g51.r.C(r10, z10, new c2(i102, nVar, r6, "", "5937a5ba9ef3", i103, (byte) 17));
            boolean zP9 = nVar.P9();
            boolean zP3 = nVar.P3();
            if (i101 != 4) {
                z11 = false;
                if ((iHW & 8) != 0 && r10.N(nVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            ?? r21 = (p70.m) g51.r.C(r10, z11, new c2(i102, nVar, r6, "", "4d13afc8586c", i103, (byte) 18));
            if (i101 != 4) {
                z12 = false;
                if ((iHW & 8) != 0 && r10.N(nVar)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            ?? r23 = (p70.m) g51.r.C(r10, z12, new i86.v(1, nVar, r6, "", "b5f856673334", i103, (byte) 1));
            j6.w wVarBB = bm.BB(wVar, z8, (60.0f - fwVar.C) + 0.0f);
            p69.b bVar = (p69.b) r17;
            if (i101 == 4 || ((iHW & 8) != 0 && r10.N(nVar))) {
                r6 = 1;
            }
            char c = 1;
            if ((((iHW & 3670016) ^ 1572864) <= 1048576 || !r10.L(bzVar)) && (iHW & 1572864) != 1048576) {
                c = 0;
            }
            boolean zL = r10.L(strS);
            boolean z13 = (c | r6) == true ? 1 : 0;
            int i104 = iHW >> 9;
            int i105 = iHW << 3;
            H(tVar, str, gVar, fwVar, wVar2, wVarBB, bVar, zP9, zP3, (p69.b) g51.r.C(r10, (zL ? 1 : 0) | z13, new i79.b1(nVar, bzVar, strS, (byte) 9)), (p69.b) r21, str2, (p69.g) r23, bzVar, kVar, r10, (i104 & 112) | (i105 & 896) | (i105 & 7168), (i104 & 57344) | ((iHW >> 12) & 112) | (i104 & 7168));
        } else {
            r10.C4();
        }
        ct ctVarB5 = r10.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e85.b4(nVar, gVar, fwVar, wVar, str, str2, bzVar, kVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    public static final void H(final b1 b1Var, final String str, final p69.g gVar, final fw fwVar, final g3.w wVar, final j6.w wVar2, final p69.b bVar, final boolean z, final boolean z8, final p69.b bVar2, final p69.b bVar3, final String str2, final p69.g gVar2, final bz bzVar, final l79.k kVar, h9.m mVar, final int i, final int i24) {
        boolean z10;
        j6.w wVarP;
        j6.w wVarG;
        h15.h gVar3;
        i9.d dVarG;
        List list;
        j6.w wVarL = j6.s.CF;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1173815198);
        int iF = g51.d.F(bfVar, b1Var, i, i);
        if ((i & 48) == 0) {
            iF |= bfVar.L(str != null ? new dn(str) : null) ? 32 : 16;
        }
        byte b = 0;
        int iH3 = g51.d.H3(bfVar, bVar2, i, 0, g51.d.FN(bfVar, z8, i, 0, g51.d.F5(bfVar, z, i, 0, g51.d.GS(bfVar, bVar, i, 0, g51.d.D5(bfVar, wVar2, i, 0, g51.d.CB(bfVar, wVar, i, g51.d.BT(bfVar, fwVar, i, g51.d.GB(bfVar, gVar, i, iF))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | (bfVar.N(bVar3) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.L(str2 != null ? new dn(str2) : null) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= bfVar.N(gVar2) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i39 |= bfVar.L(bzVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i39 |= (32768 & i24) == 0 ? bfVar.L(kVar) : bfVar.N(kVar) ? 16384 : 8192;
        }
        if ((306783379 & iH3) == 306783378) {
            z10 = (i39 & 9363) != 9362;
        }
        if (bfVar.C1(z10, iH3 & 1)) {
            boolean zD = g51.r.D(iH3, 16384);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                objBV = dl.C(new d64.p(wVar, (byte) 25));
                bfVar.CQ(objBV);
            }
            h9.dq dqVar = (h9.dq) objBV;
            l79.k kVar2 = null;
            if (kVar != null && !((Boolean) dqVar.getValue()).booleanValue()) {
                kVar2 = kVar;
            }
            int i100 = kVar2 == null ? 0 : 1;
            boolean z11 = b1Var instanceof t;
            t tVar = z11 ? (t) b1Var : null;
            int size = 0;
            if (tVar != null && (list = tVar.J) != null) {
                size = list.size();
            }
            boolean z12 = b1Var instanceof p;
            p pVar = z12 ? (p) b1Var : null;
            d27.z zVar = pVar != null ? pVar.J : null;
            b9 b9VarX = k51.b4.X(bzVar, zVar != null ? Boolean.valueOf(zVar.D()) : null, bfVar, (i39 >> 9) & 14, 4);
            if (bzVar != null && z11 && size == 0 && kVar2 == null) {
                bfVar.CD(1540065383);
                wVarP = c0.P(wVarL, bzVar, bfVar, ((i39 >> 6) & 112) | 6);
                bfVar.Z(false);
            } else {
                bfVar.CD(1540066730);
                bfVar.Z(false);
                wVarP = wVarL;
            }
            if (bzVar == null || !z11 || kVar2 == null) {
                bfVar.CD(1540077802);
                bfVar.Z(false);
                wVarG = wVarL;
            } else if (size == 0) {
                bfVar.CD(1540079198);
                wVarG = c0.L(wVarL, bzVar, bfVar, ((i39 >> 6) & 112) | 6);
                bfVar.Z(false);
            } else {
                bfVar.CD(1540080929);
                wVarG = c0.G(wVarL, bzVar, bfVar, ((i39 >> 6) & 112) | 6);
                bfVar.Z(false);
            }
            if (bzVar == null || size <= 0) {
                bfVar.CD(1540085610);
            } else {
                bfVar.CD(1540084542);
                wVarL = c0.L(wVarL, bzVar, bfVar, ((i39 >> 6) & 112) | 6);
            }
            bfVar.Z(false);
            c6 c6Var = (c6) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, false, new i82.dn((byte) 12)), bfVar, 48);
            r rVar = r.J;
            if (b1Var.equals(rVar) || (z11 && size == 0)) {
                bfVar.CD(498501472);
            } else {
                bfVar.CD(1540099796);
                h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new b5(c6Var, b)), bfVar);
            }
            bfVar.Z(false);
            d3 d3VarC = e4.q.C(h12.c.B, 0.0f, 2);
            if (b1Var.equals(q.J)) {
                bfVar.CD(1540109164);
                bfVar.Z(false);
                i9.d dVar = C;
                if (dVar == null) {
                    dVar = new i9.d(407368570, new fs((byte) 9), false);
                    C = dVar;
                }
                gVar3 = new h15.d(dVar);
            } else if (b1Var.equals(rVar)) {
                bfVar.CD(1540114215);
                bfVar.Z(false);
                gVar3 = h15.f.CH;
            } else if (z12) {
                bfVar.CD(1540118146);
                gVar3 = new h15.c(i9.k.G(-907414482, new d2((Object) b1Var, (Object) bzVar, (Object) b9VarX, (Object) bVar3, (Object) bVar2, (byte) 8), bfVar));
                bfVar.Z(false);
            } else {
                if (!z11) {
                    throw d37.b5.W(1540107439, false, bfVar);
                }
                bfVar.CD(1540136817);
                gVar3 = new h15.g(i9.k.G(-605915762, new d6(wVar, wVarP, c6Var, (byte) 16), bfVar), ((t) b1Var).J);
                bfVar.Z(false);
            }
            h15.w wVar3 = new h15.w(wVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141b02, bfVar), null, 12);
            h15.j jVar = new h15.j(z8, z, bVar);
            if (kVar2 == null) {
                bfVar.CD(500734804);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(500734805);
                dVarG = i9.k.G(1262932524, new f4(kVar2, str2, i100, size, wVarG), bfVar);
                bfVar.Z(false);
            }
            final int i101 = size;
            final int i102 = i100;
            final j6.w wVar4 = wVarL;
            bk.BB(gVar3, fwVar, wVar2, (p69.g) g51.r.C(bfVar, false, new i81.c((byte) 19)), null, wVar3, d3VarC, true, jVar, null, false, dVarG, i9.k.G(-10383604, new p69.m() { // from class: i87.b3
                @Override // p69.m
                public final Object X5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    String strK;
                    p69.g gVar4 = gVar2;
                    String str3 = str;
                    String str4 = str2;
                    int i103 = i102;
                    int i104 = i101;
                    j6.w wVar5 = wVar4;
                    p69.g gVar5 = gVar;
                    int iIntValue = ((Integer) obj2).intValue();
                    d21.h hVar = (d21.h) obj3;
                    h9.m mVar2 = (h9.m) obj4;
                    int iIntValue2 = ((Integer) obj5).intValue();
                    int iBB = g51.d.BB(mVar2, hVar, iIntValue2, g51.d.S(mVar2, iIntValue, iIntValue2, iIntValue2));
                    bf bfVar2 = (bf) mVar2;
                    if (bfVar2.C1((iBB & 1169) != 1168, iBB & 1)) {
                        String strBH = k33.b1.BH(hVar.C);
                        if (strBH == null) {
                            strBH = d37.b5.Q(bfVar2, -1388702023, R.string._0_resource_name_obfuscated_res_0x7f141303, bfVar2, false);
                        } else {
                            bfVar2.CD(-1388703232);
                            bfVar2.Z(false);
                        }
                        int i105 = ((o6.d) bfVar2.Q(cm.H)).D7() <= 1.3f ? 1 : Integer.MAX_VALUE;
                        d21.h hVar2 = ((Boolean) gVar4.invoke(hVar)).booleanValue() ? hVar : null;
                        if (hVar2 == null) {
                            bfVar2.CD(-99872039);
                            bfVar2.Z(false);
                            strK = null;
                        } else {
                            bfVar2.CD(-99872038);
                            strK = b1.K(hVar2, bfVar2);
                            bfVar2.Z(false);
                        }
                        boolean zH = str3 != null ? p70.q.H(hVar.B, str3) : false;
                        bfVar2.CD(-1388680536);
                        h15.v vVarG = h15.n.G(bfVar2);
                        float f = h13.q.B;
                        h15.v vVarB38 = h15.v.B38(vVarG, h13.q.G(bfVar2), n4.bs.B(vVarG.C, 0L, 0L, null, null, null, null, 0L, h13.q.G(bfVar2).B.P, null, 0, 0, 0L, null, null, null, 0, 0, 16776191), null, 0, 0L, 60);
                        bfVar2.Z(false);
                        byte b44 = 8;
                        i9.d dVar2 = null;
                        if ((str4 != null ? p70.q.H(hVar.B, str4) : false) && (dVar2 = b1.F) == null) {
                            dVar2 = new i9.d(-1665884279, new ch(b44), false);
                            b1.F = dVar2;
                        }
                        int i106 = i103 + iIntValue;
                        h13.p pVarM = b1.M(i106, i103 + i104, bfVar2);
                        d3 d3VarF = h12.c.F(bfVar2);
                        if (iIntValue != 0) {
                            wVar5 = j6.s.CF;
                        }
                        j6.w wVarH = e4.dn.H(e4.q.B5(wVar5, h12.c.M(i106)), 1.0f);
                        p69.b bVar4 = (p69.b) g51.r.C(bfVar2, bfVar2.L(str3 != null ? new dn(str3) : null) | g51.r.D(iBB, 256) | bfVar2.L(gVar5), new i79.b1(hVar, str3, gVar5, b44));
                        i9.d dVar3 = b1.G;
                        if (dVar3 == null) {
                            dVar3 = new i9.d(-484278284, new ch((byte) 10), false);
                            b1.G = dVar3;
                        }
                        h15.t.D(strBH, bVar4, d3VarF, zH, wVarH, strK, dVar3, dVar2, false, null, i105, Integer.MAX_VALUE, pVarM, 0.0f, null, null, vVarB38, null, null, null, null, null, null, null, null, bfVar2, 1572864, 48, 0, 67035904);
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((iH3 >> 6) & 112) | 12585984 | ((iH3 >> 9) & 896), 384, 1552);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: i87.b4
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    b1.H(this.CF, str, gVar, fwVar, wVar, wVar2, bVar, z, z8, bVar2, bVar3, str2, gVar2, bzVar, kVar, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final k34.b J(Set set, h9.m mVar) {
        cr crVar;
        bf bfVar = (bf) mVar;
        if (set.size() == 1) {
            bfVar.CD(1876143218);
            crVar = k34.c.B;
        } else {
            bfVar.CD(1876144466);
            crVar = k34.c.D;
        }
        k34.b bVar = (k34.b) bfVar.Q(crVar);
        bfVar.Z(false);
        return bVar;
    }

    public static final String K(d21.h hVar, bf bfVar) {
        String strT;
        String str;
        d21.k kVar = hVar.K;
        String strBH = null;
        if (kVar != null && (str = kVar.C) != null) {
            strBH = k33.b1.BH(str);
        }
        if (strBH == null) {
            bfVar.CD(-1657836714);
            strT = null;
        } else {
            bfVar.CD(-1657836713);
            strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141b00, new Object[]{strBH}, bfVar);
        }
        bfVar.Z(false);
        if (strT == null) {
            return d37.b5.Q(bfVar, -1438949497, R.string._0_resource_name_obfuscated_res_0x7f141b01, bfVar, false);
        }
        bfVar.CD(-1438953465);
        bfVar.Z(false);
        return strT;
    }

    public static final n L(String str, i41.m mVar, h9.m mVar2, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            mVar = null;
        }
        bf bfVar = (bf) mVar2;
        g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
        boolean zFJ = f07.x.FJ(bfVar);
        return (n) l01.b.Q(b8.B(n.class), g04.b.BP(l01.b.L(b8.B(n.class)), str != null ? new dn(str) : null), null, (p69.g) g51.r.C(bfVar, bfVar.L(str != null ? new dn(str) : null) | bfVar.N(b2Var) | bfVar.L(mVar) | bfVar.M(zFJ), new hz((Object) b2Var, (Object) str, (Object) mVar, zFJ, (byte) 10)), bfVar, 4);
    }

    public static final h13.p M(int i, int i24, h9.m mVar) {
        float f = h12.c.B;
        int i39 = 1;
        if (i24 > 1) {
            i39 = 2;
            if (i != 0) {
                i39 = 3;
                if (i == i24 - 1) {
                    i39 = 4;
                }
            }
        }
        return h12.c.N(i39, mVar, 48);
    }
}
