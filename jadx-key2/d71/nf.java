package d71;

import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class nf {
    public static final h9.b7 B = new h9.b7(new d68.hd((byte) 5), (byte) 1);
    public static final h9.b7 C = new h9.b7(new d68.hd((byte) 6), (byte) 1);
    public static final h9.b7 D = new h9.b7(new d68.hd((byte) 7), (byte) 0);

    public static final void B(String str, nm nmVar, p69.b bVar, j6.w wVar, String str2, d68.bm bmVar, h9.m mVar, int i, int i24) {
        String strQ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2091520486);
        int iC5 = g51.d.C5(bfVar, wVar, i, i24, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, nmVar, i, g51.d.F(bfVar, str, i, i))));
        int i39 = i24 & 16;
        if (i39 != 0) {
            iC5 |= 24576;
        } else if ((i & 24576) == 0) {
            iC5 |= bfVar.L(str2 != null ? k32.c2.B(str2) : null) ? 16384 : 8192;
        }
        int iD5 = g51.d.D5(bfVar, bmVar, i, i24, iC5);
        if (g51.d.J5(bfVar, iD5)) {
            if (i39 != 0) {
                str2 = null;
            }
            if ((i24 & 32) != 0) {
                bmVar = null;
            }
            boolean z = nmVar instanceof nj;
            nj njVar = z ? (nj) nmVar : null;
            k26.k kVarB39 = njVar != null ? njVar.B39() : null;
            h34.ds dsVarF = F(str, kVarB39, bfVar);
            String strB38 = dsVarF.B38();
            if (strB38.length() == 0) {
                strB38 = null;
            }
            boolean zD = D(str2, bfVar, (iD5 >> 12) & 14);
            if (zD) {
                bfVar.CD(-93490183);
                strB38 = p52.b2.C9(p52.t.C0(new String[]{strB38, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1400bf, bfVar)}), " · ", null, null, null, 62);
                bfVar.Z(false);
            } else if (nmVar instanceof ng) {
                bfVar.CD(-93486311);
                strB38 = p52.b2.C9(p52.t.C0(new String[]{strB38, g35.f.S(((ng) nmVar).B(), bfVar)}), " · ", null, null, null, 62);
                bfVar.Z(false);
            } else if (z) {
                bfVar.CD(-93482951);
                bfVar.Z(false);
                strB38 = p52.b2.C9(p52.t.C0(new String[]{strB38, ((nj) nmVar).B38()}), " · ", null, null, null, 62);
            } else {
                bfVar.CD(-93481617);
                bfVar.Z(false);
                if (strB38 == null) {
                    strB38 = "";
                }
            }
            if (str != null) {
                bfVar.CD(-93470613);
                bfVar.Z(false);
                strQ = str;
            } else if (z) {
                bfVar.CD(-93468598);
                bfVar.Z(false);
                strQ = dsVarF.getName();
            } else {
                strQ = d37.b5.Q(bfVar, -93467881, R.string._0_resource_name_obfuscated_res_0x7f1403a6, bfVar, false);
            }
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = new k51.dk();
                bfVar.CQ(objBV);
            }
            k51.dk dkVar = (k51.dk) objBV;
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, g51.r.D(iD5, 256), new nc(dkVar, bVar, (byte) 0));
            p69.g gVar = (p69.g) bfVar.Q(B);
            k32.c2 c2VarB = str2 != null ? k32.c2.B(str2) : null;
            if (!z || zD) {
                c2VarB = null;
            }
            d68.b2.C(c2VarB != null ? c2VarB.D() : null, strQ, bmVar, wVar, i9.k.G(1983259045, new nd(dsVarF, bVar2, nmVar, zD, kVarB39, dkVar, str2, gVar, bmVar, strQ, strB38), bfVar), bfVar, (iD5 & 7168) | ((iD5 >> 9) & 896) | 24576);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b61.h((Object) str, (Object) nmVar, (Object) bVar, wVar, (Object) str2, (Object) bmVar, i, i24, (byte) 4);
        }
    }

    public static final j6.w C(k51.dk dkVar, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-388498799);
        k51.gg ggVar = (k51.gg) bfVar.Q(D);
        if (ggVar == null) {
            bfVar.CD(1169261093);
            bfVar.Z(false);
            ggVar = null;
        } else {
            bfVar.CD(1169261094);
            if (bfVar.Q(k51.gh.B) == null) {
                ggVar = null;
            }
            bfVar.Z(false);
        }
        j6.s sVar = j6.s.CF;
        if (ggVar == null) {
            bfVar.Z(false);
            return sVar;
        }
        j6.w wVarJ = k51.ft.J(sVar, ggVar, dkVar);
        bfVar.Z(false);
        return wVarJ;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    public static final boolean D(String str, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        p69.g gVar = (p69.g) bfVar.Q(C);
        boolean z = true;
        if (((i & 14) ^ 6) > 4) {
            if (!bfVar.L(str != null ? k32.c2.B(str) : null)) {
                if ((i & 6) != 4) {
                    z = false;
                }
            }
        } else if ((i & 6) != 4) {
            z = false;
        }
        boolean zL = bfVar.L(gVar) | z;
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = h9.dl.C(new g5(str, gVar, (byte) 1));
            bfVar.CQ(objBV);
        }
        return ((Boolean) ((h9.dq) objBV).getValue()).booleanValue();
    }

    public static final h34.ds F(String str, k26.k kVar, h9.m mVar) {
        String strB38;
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403a5, mVar);
        String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403a6, mVar);
        if (str != null) {
            strS = str;
        }
        if (kVar == null || (strB38 = kVar.B38()) == null) {
            if (str == null) {
                strS2 = null;
            }
            strB38 = strS2;
            if (strS2 == null) {
                strB38 = "";
            }
        }
        g98.c cVar = g98.d.F;
        g98.d dVarB = cVar.B(kVar != null ? kVar.KX() : null);
        if (dVarB == null) {
            dVarB = cVar.B3;
        }
        return new h34.ds(dVarB, strS, strB38);
    }

    public static final j93.t G(k26.j jVar) {
        switch (jVar.ordinal()) {
            case 0:
                return j93.t.CF;
            case 1:
                return j93.t.CG;
            case 2:
                return j93.t.CH;
            case 3:
                return j93.t.CJ;
            case 4:
                return j93.t.CK;
            case 5:
                return j93.t.CL;
            case 6:
                return j93.t.CM;
            case 7:
                return j93.t.CN;
            default:
                return j93.t.CP;
        }
    }
}
