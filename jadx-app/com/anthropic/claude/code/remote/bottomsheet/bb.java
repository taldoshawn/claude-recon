package com.anthropic.claude.code.remote.bottomsheet;

import e4.d3;
import e4.dn;
import e77.dj;
import f04.fx;
import f19.hr;
import f31.j8;
import f33.ct2;
import f33.ct3;
import f33.ct4;
import f33.ct5;
import f33.qc;
import f33.v6;
import f62.bs;
import h0.kt;
import h14.dv;
import h14.fw;
import h14.h3;
import h9.bf;
import h9.ct;
import j18.tl;
import j18.tn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k51.bz;
import k51.c0;
import org.chromium.net.R;
import p52.bh;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bb {
    public static final void B(String str, j6.w wVar, o5.m mVar, h9.m mVar2, int i, int i24) {
        bf bfVar = (bf) mVar2;
        bfVar.CG(458084991);
        int iBN = g51.d.BN(bfVar, mVar, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            if ((i24 & 2) != 0) {
                wVar = j6.s.CF;
            }
            if ((i24 & 4) != 0) {
                mVar = null;
            }
            j93.b3 b3Var = j93.b4.B;
            j6.w wVar2 = wVar;
            o5.m mVar3 = mVar;
            kt.C(str, wVar2, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, mVar3, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, iBN & 126, (iBN >> 6) & 14, 130040);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e86.l(str, wVar, mVar, i, i24, (byte) 1);
        }
    }

    public static final void C(ct5 ct5Var, String str, p69.g gVar, boolean z, p69.b bVar, fw fwVar, j6.w wVar, e6.b8 b8Var, bz bzVar, h9.m mVar, int i) {
        j6.w wVarL;
        d27.z zVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(207438968);
        int iFG = g51.d.FG(bfVar, bzVar, i, 0, g51.d.DZ(bfVar, b8Var, i, 0, g51.d.DM(bfVar, wVar, i, 0, g51.d.CT(bfVar, fwVar, i, g51.d.GJ(bfVar, bVar, i, g51.d.BV(bfVar, z, i, g51.d.GB(bfVar, gVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, ct5Var, i, i)))))))));
        if (g51.d.J7(bfVar, iFG)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            j6.w wVarH = dn.H(wVar, 1.0f);
            j6.m mVar2 = j6.c.CF;
            g51.h.B(bfVar, wVarH, e4.z.D(mVar2, false));
            d3 d3VarC = fwVar.C();
            j6.s sVar = j6.s.CF;
            if (ct5Var == null) {
                bfVar.CD(-1429451547);
                g51.h.B(bfVar, e4.q.B8(e4.q.B5(dn.H(c0.N(sVar, bzVar, bfVar, ((iFG >> 21) & 112) | 6), 1.0f), d3VarC), 0.0f, 32.0f, 1), e4.b5.B(new e4.m(16.0f, true, new bs((byte) 9)), j6.c.K2, bfVar, 54));
                String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1408c4, new Object[]{k33.b1.C(str)}, bfVar);
                k61.h hVarBJ = k26.h.BJ(bfVar);
                h9.j.L(bfVar, strT, (p69.j) g51.r.C(bfVar, bfVar.L(hVarBJ) | bfVar.L(strT), new dj(strT, hVarBJ)));
                h02.m.B(null, h02.s.JX, 0L, false, false, bfVar, 48, 29);
                B(strT, null, new o5.m(3), bfVar, 0, 2);
                bfVar.Z(true);
                bfVar.Z(false);
            } else {
                ct3 ct3Var = ct3.CH;
                if (ct5Var == ct3Var) {
                    bfVar.CD(1339389332);
                    g51.h.B(bfVar, c0.N(sVar, bzVar, bfVar, ((iFG >> 21) & 112) | 6), e4.z.D(mVar2, false));
                    fx.H(D(ct3Var, k33.b1.C(str), bfVar), d3VarC, null, 0.0f, bfVar, 0, 28);
                    bfVar.Z(true);
                    bfVar.Z(false);
                } else if (ct5Var instanceof ct3) {
                    bfVar.CD(1339395346);
                    ct3 ct3Var2 = (ct3) ct5Var;
                    String strD = D(ct3Var2, k33.b1.C(str), bfVar);
                    int iOrdinal = ct3Var2.ordinal();
                    if (iOrdinal != 4) {
                        zVar = iOrdinal != 5 ? d27.z.CH : d27.z.CG;
                    } else {
                        zVar = d27.z.CF;
                    }
                    fx.K(strD, zVar, z, bVar, bzVar, d3VarC, bfVar, ((iFG >> 3) & 8064) | ((iFG >> 12) & 57344));
                    bfVar.Z(false);
                } else {
                    if (!(ct5Var instanceof ct4)) {
                        throw d37.b5.W(1339362950, false, bfVar);
                    }
                    bfVar.CD(1339401725);
                    ct4 ct4Var = (ct4) ct5Var;
                    if (!ct4Var.B.isEmpty() || ct4Var.C) {
                        bfVar.CD(-1428020556);
                        if (ct4Var.B.isEmpty()) {
                            bfVar.CD(1339408678);
                            bfVar.Z(false);
                            wVarL = sVar;
                        } else {
                            bfVar.CD(1339409434);
                            wVarL = c0.L(sVar, bzVar, bfVar, ((iFG >> 21) & 112) | 6);
                            bfVar.Z(false);
                        }
                        dv.F(dn.H(sVar, 1.0f), b8Var, d3VarC, null, null, 0, 0, (p69.g) g51.r.C(bfVar, g51.r.D(iFG, 4) | bfVar.L(wVarL) | g51.r.D(iFG, 256), new hr(ct5Var, wVarL, gVar, (byte) 2)), bfVar, ((iFG >> 18) & 112) | 6, 120);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-1428209904);
                        fx.G(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1408bc, bfVar), d3VarC, c0.P(sVar, bzVar, bfVar, ((iFG >> 21) & 112) | 6), bfVar, 0, 0);
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                }
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d68.fw(ct5Var, str, gVar, z, bVar, fwVar, wVar, b8Var, bzVar, i);
        }
    }

    public static final String D(ct3 ct3Var, String str, h9.m mVar) {
        int iOrdinal = ct3Var.ordinal();
        if (iOrdinal == 0) {
            bf bfVar = (bf) mVar;
            bfVar.CD(-1132846096);
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1408bf, new Object[]{str}, bfVar);
            bfVar.Z(false);
            return strT;
        }
        if (iOrdinal == 1) {
            bf bfVar2 = (bf) mVar;
            bfVar2.CD(-1132842575);
            String strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1408c2, new Object[]{str}, bfVar2);
            bfVar2.Z(false);
            return strT2;
        }
        if (iOrdinal == 2) {
            bf bfVar3 = (bf) mVar;
            bfVar3.CD(-1132838990);
            String strT3 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1408c1, new Object[]{str}, bfVar3);
            bfVar3.Z(false);
            return strT3;
        }
        if (iOrdinal != 3) {
            bf bfVar4 = (bf) mVar;
            bfVar4.CD(-1132827091);
            String strT4 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1408bd, new Object[]{str}, bfVar4);
            bfVar4.Z(false);
            return strT4;
        }
        bf bfVar5 = (bf) mVar;
        bfVar5.CD(-1132835372);
        String strT5 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1408be, new Object[]{str}, bfVar5);
        bfVar5.Z(false);
        return strT5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public static final void F(h3 h3Var, v6 v6Var) {
        String strF;
        if (h3Var.Q()) {
            tl tlVarG = v6Var.G();
            ?? arrayList = p52.b9.CF;
            if (tlVarG != null && (strF = tn.F(tlVarG)) != null) {
                v6Var.K.M(c75.j.CODE_SUBFOLDER_PICKER);
                ct2 ct2Var = new ct2(tlVarG, new qc(v6Var, tlVarG, (byte) 3), new j8(1, v6Var.F, null, "", "fc0e2503ef3b", 0, (byte) 14), new hr(v6Var, tlVarG, strF, (byte) 27));
                List listB0 = v6Var.B0.B0();
                p76.n nVar = new p76.n(0, listB0.size(), 1);
                arrayList = new ArrayList(p52.b3.B5(nVar, 10));
                Iterator it = nVar.iterator();
                while (((p76.m) it).CH) {
                    arrayList.add(new PickerSheetDestination.SubfolderSelection(ct2Var, p52.b2.DJ(listB0, ((bh) it).nextInt())));
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                h3Var.X(it2.next());
            }
        }
    }
}
