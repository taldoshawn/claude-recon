package f36;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d54.bl1;
import d54.bn4;
import d54.bp9;
import d98.dj3;
import f16.bk6;
import f16.bk8;
import f16.cs6;
import f16.cz3;
import f33.c83;
import f33.cb7;
import f33.cc0;
import f33.cc1;
import f33.cc2;
import f33.cc4;
import f33.cd1;
import f33.cd2;
import f33.d60;
import j18.bp2;
import j18.d15;
import j18.d59;
import j18.d61;
import j18.dh1;
import j18.dh3;
import j18.dh5;
import j18.dh8;
import j18.dp7;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fw {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;
    public static volatile i9.d F;
    public static volatile i9.d G;
    public static volatile i9.d H;
    public static volatile i9.d J;
    public static volatile i9.d K;
    public static volatile i9.d L;

    public static final void B(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(535500978);
        int iP = g51.d.P(bfVar, wVar, i, 0, i);
        if (g51.d.J9(bfVar, iP)) {
            g98.d dVar = g98.d.F.L;
            int iOrdinal = ((f44.f3) bfVar.Q(f44.f4.B)).ordinal();
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f142615;
            if (iOrdinal != 1) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f14223f;
            }
            BC(dVar, null, g35.f.S(i24, bfVar), null, false, wVar, 0L, null, bfVar, ((iP << 15) & 458752) | 27696, 192);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cs6(wVar, i, (byte) 10);
        }
    }

    public static final void B0(b1 b1Var, j6.w wVar, j6.w wVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1554174608);
        int iBN = g51.d.BN(bfVar, wVar2, i, 0, g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, b1Var, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            i9.d dVar = L;
            if (dVar == null) {
                dVar = new i9.d(1817945549, new c9((byte) 9), false);
                L = dVar;
            }
            int i24 = iBN << 6;
            g94.b9.B(dVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140d89, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140d88, bfVar), wVar, wVar2, b1Var, 0.0f, null, bfVar, (i24 & 57344) | (i24 & 7168) | 6 | ((iBN << 15) & 458752), 192);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f31.hr((Object) b1Var, (Object) wVar, (Object) wVar2, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x012e  */
    public static final void B1(final d15 d15Var, final boolean z, final p69.b bVar, final j6.w wVar, final p69.b bVar2, final List list, final String str, final k56.jb jbVar, int i, h9.m mVar, int i24) {
        String strQ;
        String strQ2;
        String strC4;
        String strP;
        String strQ3;
        final List list2;
        String strG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-598297765);
        if (g51.d.J7(bfVar, g51.d.FK(bfVar, i, i24, 0, g51.d.F4(bfVar, jbVar, i24, 0, g51.d.DM(bfVar, str, i24, 0, g51.d.HP(bfVar, list, i24, 0, g51.d.GL(bfVar, bVar2, i24, 0, g51.d.C5(bfVar, wVar, i24, 0, g51.d.GB(bfVar, bVar, i24, g51.d.W(bfVar, z, i24, g51.d.F(bfVar, d15Var, i24, i24))))))))))) {
            Integer num = d15Var.X;
            final int iIntValue = num != null ? num.intValue() : 0;
            if (d15Var.B62()) {
                strQ = d37.b5.Q(bfVar, 561479658, R.string._0_resource_name_obfuscated_res_0x7f140ef2, bfVar, false);
            } else {
                bfVar.CD(226051458);
                bfVar.Z(false);
                strQ = null;
            }
            if (d15Var.B60()) {
                strQ2 = d37.b5.Q(bfVar, 561482927, R.string._0_resource_name_obfuscated_res_0x7f140df4, bfVar, false);
            } else {
                bfVar.CD(226157602);
                bfVar.Z(false);
                strQ2 = null;
            }
            if (iIntValue > 0) {
                bfVar.CD(561486273);
                strC4 = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120101, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, bfVar);
            } else {
                bfVar.CD(226263840);
                Boolean bool = d15Var.W;
                Boolean bool2 = Boolean.TRUE;
                boolean zH = p70.q.H(bool, bool2);
                boolean zH2 = p70.q.H(d15Var.V, bool2);
                int i39 = 1;
                if (!zH) {
                    i39 = 2;
                    if (!zH2) {
                        i39 = 0;
                    }
                }
                if (i39 == 0) {
                    bfVar.CD(226263839);
                    bfVar.Z(false);
                    strC4 = null;
                } else {
                    bfVar.CD(561488162);
                    strC4 = f44.lv.C4(i39, bfVar);
                    bfVar.Z(false);
                }
            }
            bfVar.Z(false);
            if (i > 0) {
                bfVar.CD(561490016);
                strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f1200f2, i, new Object[]{Integer.valueOf(i)}, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(226424450);
                bfVar.Z(false);
                strP = null;
            }
            if (d15Var.B62()) {
                strQ3 = d37.b5.Q(bfVar, 561494991, R.string._0_resource_name_obfuscated_res_0x7f140df6, bfVar, false);
            } else {
                bfVar.CD(226531586);
                bfVar.Z(false);
                strQ3 = null;
            }
            final String str2 = strQ3;
            if (strP != null) {
                str2 = strP;
            }
            p52.b9 b9Var = p52.b9.CF;
            if (str2 == null) {
                List list3 = d15Var.J;
                list2 = list3;
                if (list3 == null) {
                    list2 = b9Var;
                }
            } else {
                list2 = b9Var;
            }
            if (strQ3 == null) {
                bfVar.CD(561502989);
                strG = sg.G(d15Var, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(226746850);
                bfVar.Z(false);
                strG = null;
            }
            boolean zL = bfVar.L(d15Var.C);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = k33.b1.BH(d15Var.C);
                if (objBV == null) {
                    objBV = "";
                }
                bfVar.CQ(objBV);
            }
            final String str3 = (String) objBV;
            final String strBK = k67.bc_.BK(str3, 1);
            String str4 = strBK;
            if (strBK.length() == 0) {
                str4 = null;
            }
            final String strC9 = p52.b2.C9(p52.t.C0(new String[]{strC4, strQ, str4, d15Var.BF, strQ2, strG, strP}), ", ", null, null, null, 62);
            j93.b4.B.getClass();
            final f3.l lVar = j93.b3.L;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = d37.b5.D(bfVar);
            }
            final e2.s sVar = (e2.s) objBV2;
            final k51.ct ctVarJ = k51.cx.J(lVar, sVar, true, false, bfVar, 25008, 8);
            f10.bc_.B(str != null, false, i9.k.G(-413513440, new p69.j() { // from class: f36.h6
                /* JADX WARN: Code duplicated, block: B:26:0x0123  */
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    d5.cc ccVar;
                    boolean z8;
                    h9.m mVar2 = (h9.m) obj;
                    if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                        k56.jc jcVarBJ = k56.h8.BJ(null, mVar2, 0, 1);
                        j6.w wVar2 = j6.s.CF;
                        String str5 = str;
                        j6.w wVarTS = k56.cr.H(wVar2, str5, strBK, mVar2, 6).TS(wVar);
                        e4.d3 d3Var = k51.cx.B;
                        k51.ct ctVar = ctVarJ;
                        j6.w wVarTS2 = wVarTS.TS(ctVar.B);
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        boolean z10 = z;
                        j6.w wVarTS3 = g87.f.D(k3.k.S(wVarTS2, (p69.g) g51.r.C(bfVar2, bfVar2.M(z10), new f33.tv((byte) 4, z10))), lVar, false, null, 0L, 0.0f, bfVar2, 0, 30).TS(ctVar.C);
                        p69.b bVar3 = bVar2;
                        if (bVar3 == null) {
                            bfVar2.CD(2045573895);
                            ccVar = (d5.cc) bfVar2.Q(d5.c7.B);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(2045574634);
                            bfVar2.Z(false);
                            ccVar = jcVarBJ.D;
                        }
                        e2.s sVar2 = sVar;
                        j6.w wVarC = k56.k4.C(d5.c7.B(wVarTS3, sVar2, ccVar), bfVar2);
                        boolean zM = bfVar2.M(z10) | bfVar2.L(str5);
                        p69.b bVar4 = bVar;
                        p69.b bVar5 = (p69.b) g51.r.C(bfVar2, zM | bfVar2.L(bVar4), new e71.ck(z10, (Object) str5, (Object) bVar4, (byte) 23));
                        boolean z11 = (!z10 && str5 == null && bVar3 == null) ? false : true;
                        boolean z12 = str5 == null;
                        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412c2, bfVar2);
                        if (bVar3 == null) {
                            strS = null;
                        }
                        j6.w wVarV = k56.h8.V(wVarC, bVar5, bVar3, z11, z12, null, strS, null, null, null, false, jbVar, null, sVar2, jcVarBJ, bfVar2, 0, 24576, 6096);
                        if (bVar3 == null) {
                            wVar2 = k56.c8.B;
                        }
                        j6.w wVarB6 = e4.q.B6(k56.cr.B3(wVarV.TS(wVar2), z10), 16.0f);
                        String str6 = strC9;
                        boolean zL2 = bfVar2.L(str6) | bfVar2.M(z10);
                        List list4 = list;
                        g51.h.B(bfVar2, n1.x.B(wVarB6, (p69.g) g51.r.C(bfVar2, zL2 | bfVar2.N(list4), new d03.b0(str6, z10, list4, (byte) 28))), e4.z.D(j6.c.CF, false));
                        if (str5 != null) {
                            z8 = z10;
                        }
                        d15 d15Var2 = d15Var;
                        fw.B2(d15Var2, str3, null, str2, list2, str5, z8, iIntValue, d15Var2.BF != null, bfVar2, 0);
                        bfVar2.Z(true);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 384, 2);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dj3(d15Var, z, bVar, wVar, bVar2, list, str, jbVar, i, i24);
        }
    }

    public static final void B2(d15 d15Var, String str, j6.w wVar, String str2, List list, String str3, boolean z, int i, boolean z8, h9.m mVar, int i24) {
        j6.w wVarM;
        j6.w wVar2 = wVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-402129075);
        int iFN = g51.d.FN(bfVar, z8, i24, 4, g51.d.F2(bfVar, i, i24, 4, g51.d.DN(bfVar, z, i24, 4, g51.d.D5(bfVar, str3, i24, 4, g51.d.HL(bfVar, list, i24, 4, g51.d.C5(bfVar, str2, i24, 4, g51.d.BN(bfVar, wVar2, i24, 4, g51.d.V(bfVar, str, i24, g51.d.F(bfVar, d15Var, i24, i24)))))))));
        if (g51.d.J7(bfVar, iFN)) {
            int i39 = C3(bfVar) ? 8 : 1;
            e4.m mVar2 = new e4.m(12.0f, true, new f62.bs((byte) 9));
            j6.k kVar = j6.c.K1;
            e4.b6 b6VarB = e4.b5.B(mVar2, kVar, bfVar, 6);
            wVar2 = j6.s.CF;
            g51.h.B(bfVar, wVar2, b6VarB);
            e4.m mVar3 = new e4.m(6.0f, true, new f62.bs((byte) 9));
            j6.l lVar = j6.c.JZ;
            if (d15Var.X != null) {
                bfVar.CD(-550645344);
                wVarM = e4.dn.M(wVar2, r0.C3(bfVar), 0.0f, 2);
                bfVar.Z(false);
            } else {
                bfVar.CD(-550643873);
                bfVar.Z(false);
                wVarM = wVar2;
            }
            g51.h.B(bfVar, wVarM, e4.dc.B(mVar3, lVar, bfVar, 54));
            j6.w wVarD = h01.d.D(wVar2, z);
            j93.b3 b3Var = j93.b4.B;
            sg.F(d15Var, wVarD, tm.CJ, f04.fs.W(j93.b4.B(bfVar).B.B3(), bfVar, 48), bfVar, (iFN & 14) | 384, 0);
            j6.m mVar4 = j6.c.CL;
            e4.dh dhVar = e4.dh.B;
            g51.h.B(bfVar, dhVar.C(wVar2, 1.0f, true), e4.z.D(mVar4, false));
            if (d15Var.B60() && str3 == null) {
                bfVar.CD(1442832282);
                f04.f1.N(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140df4, bfVar), e4.dn.B6(e4.dn.K(wVar2, 20.0f), null, 1), null, j93.b4.B(bfVar).B.B3(), j93.b4.B(bfVar).B.BQ(), new e4.d3(6.0f, 2.0f, 6.0f, 2.0f), null, null, j93.b4.D(bfVar).W.B.V, 1, 2, false, bfVar, 1572864, 54, 4492);
                bfVar.Z(false);
            } else {
                bfVar.CD(1443583381);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            if (str3 != null || i <= 0) {
                bfVar.CD(-1939383313);
            } else {
                bfVar.CD(-1032393100);
                r0.BP(null, i, bfVar, (iFN >> 21) & 14);
            }
            bfVar.Z(false);
            bfVar.Z(true);
            g51.h.B(bfVar, wVar2, e4.dc.B(new e4.m(6.0f, true, new f62.bs((byte) 9)), lVar, bfVar, 54));
            g51.h.B(bfVar, dhVar.C(wVar2, 1.0f, true), e4.b5.B(new e4.m(4.0f, true, new f62.bs((byte) 9)), kVar, bfVar, 6));
            g51.h.B(bfVar, wVar2, e4.dc.B(new e4.m(6.0f, true, new f62.bs((byte) 9)), lVar, bfVar, 54));
            h0.kt.C(k67.bc_.BK(str, i39), h01.d.D(dhVar.C(wVar2, 1.0f, false), z), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 2, false, i39, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 384, 110584);
            if (z8 && str3 == null) {
                bfVar.CD(299343177);
                zm.B(p70.q.H(d15Var.W, Boolean.TRUE), e4.q.BB(wVar2, 4.0f, 0.0f, 0.0f, 0.0f, 14), false, 0L, bfVar, 48, 12);
            } else {
                bfVar.CD(689772128);
            }
            bfVar.Z(false);
            if (str3 == null) {
                bfVar.CD(689814443);
                if (i == 0) {
                    bfVar.CD(299348736);
                    Boolean bool = d15Var.W;
                    Boolean bool2 = Boolean.TRUE;
                    boolean zH = p70.q.H(bool, bool2);
                    boolean zH2 = p70.q.H(d15Var.V, bool2);
                    int i100 = 1;
                    if (!zH) {
                        i100 = 2;
                        if (!zH2) {
                            i100 = 0;
                        }
                    }
                    if (i100 == 0) {
                        bfVar.CD(689876225);
                    } else {
                        bfVar.CD(689876226);
                        f44.lv.M(i100, 0, 2, bfVar, null);
                    }
                    bfVar.Z(false);
                } else {
                    bfVar.CD(689905056);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            } else {
                bfVar.CD(689926880);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            g51.h.B(bfVar, e4.dn.M(wVar2, 24.0f, 0.0f, 2), e4.z.D(j6.c.CJ, false));
            h0.kt.C(" ", k0.l.C(wVar2, 0.0f), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 54, 0, 131068);
            if (str3 != null) {
                bfVar.CD(-2023537793);
                h01.d.C((iFN >> 15) & 14, 4, bfVar, null, str3, j93.b4.D(bfVar).W.B.R);
                bfVar.Z(false);
            } else if (str2 != null) {
                bfVar.CD(1694952001);
                h0.kt.C(str2, null, f04.fs.BD(bfVar), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, (iFN >> 9) & 14, 24960, 110586);
                bfVar.Z(false);
            } else if (list.isEmpty()) {
                bfVar.CD(1695371586);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2023522396);
                B4(list, null, bfVar, (iFN >> 12) & 14);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            bfVar.Z(true);
            if (str3 != null) {
                bfVar.CD(1545453625);
                h01.d.B(0, 2, bfVar, null, j93.b4.D(bfVar).W.B.N);
            } else {
                bfVar.CD(664449990);
            }
            bfVar.Z(false);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d72.k6(d15Var, str, wVar2, str2, list, str3, z, i, z8, i24);
        }
    }

    public static final void B3(float f, h9.c5 c5Var, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1553163429);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.V(bfVar, c5Var, i, g51.d.B(bfVar, f, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            e4.m mVar2 = new e4.m(12.0f, true, new f62.bs((byte) 9));
            j93.b3 b3Var = j93.b4.B;
            j93.b3 b3Var2 = j93.b4.B;
            b3Var2.getClass();
            j6.w wVarB6 = e4.q.B6(g87.f.C(wVar, j93.b3.L, false, 0L, 0L, 0.0f, bfVar, ((iBN >> 6) & 14) | 3456, 24), 16.0f);
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarB6, e4.b5.B(mVar2, kVar, bfVar, 6));
            k3.c1 c1Var = (k3.c1) tm.CJ.CH.invoke(b3Var2);
            j6.s sVar = j6.s.CF;
            h02.r.C(c5Var, e4.dn.W(sVar, 20.0f), 0.0f, c1Var, bfVar, (iBN >> 3) & 14, 4);
            g51.h.B(bfVar, sVar, e4.b5.B(new e4.m(4.0f, true, new f62.bs((byte) 9)), kVar, bfVar, 6));
            int i24 = (iBN << 6) & 7168;
            h02.r.D(j93.b4.D(bfVar).W.B.N, f, 14.0f, c5Var, null, 0.0f, bfVar, ((iBN << 3) & 112) | 384 | i24, 48);
            g51.h.B(bfVar, e4.dn.M(sVar, 24.0f, 0.0f, 2), e4.z.D(j6.c.CJ, false));
            h02.r.D(j93.b4.D(bfVar).W.B.R, 0.6f * f, 12.0f, c5Var, null, 0.0f, bfVar, i24 | 384, 48);
            h0.ct.B5(bfVar, true, true, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d89.g9(f, (Object) c5Var, (Object) wVar, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    public static final void B4(List list, j6.w wVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-660433657);
        int iB5 = g51.d.B5(bfVar, wVar, i, 2, g51.d.H4(bfVar, list, i, i));
        byte b = 4;
        if (g51.d.J6(bfVar, iB5)) {
            if ((iB5 & 14) != 4) {
                z = false;
                if ((iB5 & 8) != 0 && bfVar.N(list)) {
                    z = true;
                }
            } else {
                z = true;
            }
            wVar = j6.s.CF;
            f07.b3.B(null, wVar, 2, false, 3, (p69.g) g51.r.C(bfVar, z, new d06.v(list, (byte) 29)), bfVar, (iB5 & 112) | 24966, 8);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e33.q(list, wVar, i, b);
        }
    }

    public static final void B5(d15 d15Var, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-768796068);
        int iBN = g51.d.BN(bfVar, wVar, i, 4, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, d15Var, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.D(bfVar);
            }
            e2.s sVar = (e2.s) objBV;
            j6.l lVar = j6.c.JZ;
            e4.m mVar2 = new e4.m(8.0f, true, new f62.bs((byte) 9));
            boolean zBooleanValue = ((Boolean) bfVar.Q(j93.cq.B)).booleanValue();
            wVar = j6.s.CF;
            j6.w wVarB3 = wVar;
            if (zBooleanValue) {
                wVarB3 = e4.q.B3(wVarB3, -8.0f, 0.0f, 2);
            }
            f3.l lVar2 = f3.n.B;
            g51.h.B(bfVar, e4.q.B7(k56.cr.N(n1.x.C(k51.cx.D(k0.l.D(wVarB3, lVar2), lVar2, sVar, false, false, bfVar, 384, 12), false, (p69.g) g51.r.C(bfVar, false, new h7((byte) 0))), false, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f1c, bfVar), new n1.r(0), sVar, bVar, 1), 8.0f, 6.0f), e4.dc.B(mVar2, lVar, bfVar, 54));
            long j = 0;
            sg.F(d15Var, null, null, 0L, bfVar, iBN & 14, 14);
            if (d15Var.BF != null) {
                bfVar.CD(-1287349433);
                j = 0;
                zm.B(p70.q.H(d15Var.W, Boolean.TRUE), e4.q.BB(wVar, 4.0f, 0.0f, 0.0f, 0.0f, 14), false, 0L, bfVar, 48, 12);
            } else {
                bfVar.CD(-1253058526);
            }
            bfVar.Z(false);
            String strBK = k67.bc_.BK(d15Var.C, 1);
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.P;
            h0.kt.C(strBK, new e4.cj(1.0f, false), j93.b4.B(bfVar).B.DR(), null, j, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bsVar, bfVar, 0, 24960, 110584);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f31.hr((Object) d15Var, bVar, (Object) wVar, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0251  */
    /* JADX WARN: Code duplicated, block: B:78:0x012b  */
    public static final void B6(final d15 d15Var, final boolean z, final p69.b bVar, final p80.n nVar, final j6.w wVar, final String str, final p69.b bVar2, final List list, final String str2, final boolean z8, final p69.b bVar3, final k56.j1 j1Var, final p69.b bVar4, final p69.b bVar5, final boolean z10, final k56.jb jbVar, final boolean z11, final boolean z12, final int i, final boolean z13, final d23.p pVar, h9.m mVar, final int i24, final int i39, final int i100) {
        boolean z14;
        String strP;
        String strG;
        String strQ;
        String strCX;
        zj zjVar;
        boolean z15;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(46868019);
        int iG4 = g51.d.G4(bfVar, z8, i24, 0, g51.d.FM(bfVar, str2, i24, 0, g51.d.HW(bfVar, list, i24, 0, g51.d.GS(bfVar, bVar2, i24, 0, g51.d.D5(bfVar, str, i24, 0, g51.d.CN(bfVar, wVar, i24, 0, g51.d.GF(bfVar, nVar, i24, g51.d.GB(bfVar, bVar, i24, g51.d.W(bfVar, z, i24, g51.d.F(bfVar, d15Var, i24, i24))))))))));
        int i101 = i39;
        if ((i39 & 6) == 0) {
            i101 = i39 | (bfVar.N(bVar3) ? 4 : 2);
        }
        if ((i39 & 48) == 0) {
            i101 |= (i39 & 64) == 0 ? bfVar.L(j1Var) : bfVar.N(j1Var) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            i101 |= bfVar.N(bVar4) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i101 |= bfVar.N(bVar5) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i101 |= bfVar.M(z10) ? 16384 : 8192;
        }
        if ((196608 & i39) == 0) {
            i101 |= bfVar.L(jbVar) ? 131072 : 65536;
        }
        if ((1572864 & i39) == 0) {
            i101 |= bfVar.M(z11) ? 1048576 : 524288;
        }
        if ((12582912 & i39) == 0) {
            i101 |= bfVar.M(z12) ? 8388608 : 4194304;
        }
        if ((100663296 & i39) == 0) {
            i101 |= bfVar.J(i) ? 67108864 : 33554432;
        }
        if ((i39 & 805306368) == 0) {
            i101 |= bfVar.M(z13) ? 536870912 : 268435456;
        }
        int i102 = i100;
        if ((i100 & 6) == 0) {
            i102 = i100 | (bfVar.L(pVar) ? 4 : 2);
        }
        if ((iG4 & 306783379) == 306783378 && (i101 & 306783379) == 306783378) {
            z14 = (i102 & 3) != 2;
        }
        if (bfVar.C1(z14, iG4 & 1)) {
            bfVar.C6();
            if ((i24 & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            if (i > 0) {
                bfVar.CD(2090519960);
                strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f1200f2, i, new Object[]{Integer.valueOf(i)}, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(381712458);
                bfVar.Z(false);
                strP = null;
            }
            if (d15Var.B62()) {
                strG = d37.b5.Q(bfVar, 2090525095, R.string._0_resource_name_obfuscated_res_0x7f140df6, bfVar, false);
            } else {
                bfVar.CD(2090527173);
                strG = sg.G(d15Var, bfVar);
                bfVar.Z(false);
            }
            String str3 = strG;
            if (strP != null) {
                str3 = strP;
            }
            if (d15Var.B44()) {
                strQ = d37.b5.Q(bfVar, 2090531173, R.string._0_resource_name_obfuscated_res_0x7f140f03, bfVar, false);
            } else {
                bfVar.CD(382011050);
                bfVar.Z(false);
                strQ = null;
            }
            String str4 = d15Var.C;
            p80.n nVar2 = d15Var.Q;
            if (nVar2 == null) {
                bfVar.CD(382169491);
                bfVar.Z(false);
                strCX = null;
            } else {
                bfVar.CD(2090538030);
                strCX = j77.ck.CX(nVar2, nVar, true, bfVar, ((iG4 >> 6) & 112) | 384, 0);
                bfVar.Z(false);
            }
            Boolean bool = d15Var.V;
            Boolean bool2 = Boolean.TRUE;
            boolean zH = p70.q.H(bool, bool2);
            boolean zH2 = p70.q.H(d15Var.W, bool2);
            Integer num = d15Var.X;
            if (d15Var.B62()) {
                strG = d37.b5.Q(bfVar, 2090549986, R.string._0_resource_name_obfuscated_res_0x7f140ef2, bfVar, false);
            } else {
                bfVar.CD(2090551651);
                bfVar.Z(false);
            }
            String strD5 = null;
            String strC9 = p52.b2.C9(p52.t.C0(new String[]{strG, strP}), ", ", null, null, null, 62);
            if (strC9.length() == 0) {
                strC9 = null;
            }
            String str5 = d15Var.BF;
            if (z11) {
                bfVar.CD(2090571060);
                p80.n nVar3 = d15Var.Q;
                if (nVar3 == null) {
                    bfVar.CD(383230621);
                } else {
                    bfVar.CD(2090572260);
                    strD5 = j77.ck.D5(nVar3, nVar, bfVar, (iG4 >> 6) & 112);
                }
                bfVar.Z(false);
                if (h01.p.S(bfVar)) {
                    z15 = false;
                } else {
                    z15 = true;
                    if (z13 && strP != null) {
                        z15 = false;
                    }
                }
                zjVar = new zj(strD5, z15, strQ);
                bfVar.Z(false);
            } else {
                bfVar.CD(383354218);
                bfVar.Z(false);
                zjVar = null;
            }
            int i103 = iG4 << 9;
            int i104 = (iG4 & 14) | (57344 & i103) | (i103 & 458752) | ((iG4 << 6) & 3670016);
            int i105 = iG4 >> 6;
            int i106 = ((iG4 >> 15) & 14) | ((iG4 >> 9) & 7168) | (458752 & i105) | (i105 & 3670016) | (i105 & 29360128);
            int i107 = i101 << 24;
            BH(d15Var, str4, str3, strCX, z, bVar, wVar, zH, zH2, num, str, strC9, null, bVar2, false, list, str2, z8, bVar3, j1Var, bVar4, bVar5, z10, jbVar, zjVar, z12, z13, str5, pVar, bfVar, i104, i106 | (i107 & 234881024) | (i107 & 1879048192), ((i101 >> 6) & 466942) | ((i101 >> 9) & 3670016) | ((i102 << 24) & 234881024), 20480);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: f36.hf
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    int iC4 = h9.j.C2(i100);
                    fw.B6(d15Var, z, bVar, nVar, wVar, str, bVar2, list, str2, z8, bVar3, j1Var, bVar4, bVar5, z10, jbVar, z11, z12, i, z13, pVar, (h9.m) obj, iC2, iC3, iC4);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void B7(int i, h9.m mVar, j6.w wVar, String str, p69.b bVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1845668618);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            j6.k kVar = j6.c.K2;
            g51.h.B(bfVar, e4.q.B8(wVar, 72.0f, 0.0f, 2), e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), kVar, bfVar, 54));
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412d5, bfVar);
            j93.b3 b3Var = j93.b4.B;
            h0.kt.C(strS, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 130042);
            g86.w.C(str, null, false, null, g86.bp.CH, g86.b6.H, null, null, null, 0, null, null, null, bVar, bfVar, (iBN & 14) | 221184, (iBN << 6) & 7168, 8142);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d54.qf(str, bVar, wVar, i, (byte) 12);
        }
    }

    public static final void B8(int i, j6.w wVar, boolean z, j6.w wVar2, h9.m mVar, int i24) {
        int i39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1625109640);
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = (bfVar.J(d2.fn.X(i)) ? 4 : 2) | i24;
        }
        if (g51.d.JC(bfVar, g51.d.C5(bfVar, wVar2, i24, 2, g51.d.BP(bfVar, z, i24, 2, g51.d.B5(bfVar, wVar, i24, 2, i100))))) {
            j6.k kVar = j6.c.K2;
            e4.m mVar2 = new e4.m(8.0f, true, new f62.bs((byte) 9));
            wVar = j6.s.CF;
            g51.h.B(bfVar, k56.dq.C(e4.q.B8(wVar, 72.0f, 0.0f, 2), bfVar), e4.b5.B(mVar2, kVar, bfVar, 54));
            if (((Boolean) bfVar.Q(g94.p.B)).booleanValue() || (z && i == 1)) {
                bfVar.CD(304553167);
                f44.c5.B(0, 6, 6, bfVar, e4.q.BB(e4.dn.B4(wVar, 0.0f, 220.0f, 1), 0.0f, 0.0f, 0.0f, 32.0f, 7), false);
                bfVar.Z(false);
            } else {
                bfVar.CD(304723264);
                bfVar.Z(false);
            }
            g51.h.B(bfVar, wVar2, e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), kVar, bfVar, 54));
            int iX = d2.fn.X(i);
            int i101 = R.string._0_resource_name_obfuscated_res_0x7f140d89;
            if (iX != 0) {
                i101 = R.string._0_resource_name_obfuscated_res_0x7f140d86;
                if (iX != 1) {
                    i101 = R.string._0_resource_name_obfuscated_res_0x7f140d87;
                }
            }
            String strS = g35.f.S(i101, bfVar);
            j93.b3 b3Var = j93.b4.B;
            h0.kt.C(strS, null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.P, bfVar, 0, 0, 130042);
            int iX2 = d2.fn.X(i);
            if (iX2 != 0) {
                i39 = R.string._0_resource_name_obfuscated_res_0x7f140d85;
                if (iX2 != 1) {
                    i39 = R.string._0_resource_name_obfuscated_res_0x7f142261;
                }
            } else {
                i39 = R.string._0_resource_name_obfuscated_res_0x7f140d88;
                if (z) {
                    i39 = R.string._0_resource_name_obfuscated_res_0x7f14056e;
                }
            }
            h0.kt.C(g35.f.S(i39, bfVar), null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 130042);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bt(i, (Object) wVar, z, wVar2, i24, (byte) 6);
        }
    }

    public static final void B9(j6.w wVar, h9.m mVar, int i) {
        h9.bs bsVar = h9.l.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1542872423);
        int i24 = i | 6;
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            wVar = j6.s.CF;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f70, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f6f, bfVar);
            boolean zL = bfVar.L(strS) | bfVar.L(strS2);
            Object objBV = bfVar.BV();
            if (zL || objBV == bsVar) {
                objBV = new p51.k(new j18.b01("upsell-user", null, "user", p52.v.S(new dp7(strS, false, 6)), false, null, null, null, null, null, null, null, null, false, false, null, null, false, null, null, false, false, null, false, null, null, false, false, null, null, null, false, false, false, false, null, null, null, null, null, false, null, null, false, false, false, null, null, false, -16, 262143), new j18.b01("upsell-assistant", null, "assistant", p52.v.S(new dp7(strS2, false, 6)), false, null, null, null, null, null, null, null, null, false, false, null, null, false, null, null, false, false, null, false, null, null, false, false, null, null, null, false, false, false, false, null, null, null, null, null, false, null, null, false, false, false, null, null, false, -16, 262143));
                bfVar.CQ(objBV);
            }
            p51.k kVar = (p51.k) objBV;
            j18.b01 b01Var = (j18.b01) kVar.CF;
            j18.b01 b01Var2 = (j18.b01) kVar.CG;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new d50.v((byte) 19);
                bfVar.CQ(objBV2);
            }
            g51.h.B(bfVar, n1.x.B(wVar, (p69.g) objBV2), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new h7((byte) 3);
                bfVar.CQ(objBV3);
            }
            p69.g gVar = (p69.g) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = new b76.bg((byte) 5);
                bfVar.CQ(objBV4);
            }
            p69.j jVar = (p69.j) objBV4;
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = new cz3((byte) 20);
                bfVar.CQ(objBV5);
            }
            ff.F(b01Var, gVar, jVar, (p69.g) objBV5, null, null, null, 0.0f, null, false, false, null, null, null, null, null, null, null, null, null, false, false, null, null, false, null, false, 0, false, null, bfVar, 12586416, 0, 0, 1073741680);
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = new h7((byte) 4);
                bfVar.CQ(objBV6);
            }
            ff.B(b01Var2, (p69.g) objBV6, null, null, null, 0.0f, null, false, false, null, false, false, 0, false, null, null, false, bfVar, 48, 0, 524284);
            e4.q.F(e4.dn.K(wVar, 8.0f), bfVar);
            j93.b3 b3Var = j93.b4.B;
            long j = j93.b4.B(bfVar).DD;
            f44.lv.BB(null, "Grep", "claw|crab|mascot", false, false, true, false, j, null, null, bfVar, 197040, 857);
            f44.lv.BB(null, "Read", "/src/components/ClawdCharacter.tsx", false, false, false, false, j, null, null, bfVar, 432, 889);
            i9.d dVar = hn.B;
            if (dVar == null) {
                dVar = new i9.d(-2003247658, new c9((byte) 10), false);
                hn.B = dVar;
            }
            f44.lv.BB(null, "Edit", "/src/components/Clawd.css", false, false, false, true, j, null, dVar, bfVar, 806879664, 313);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cs6(wVar, i, (byte) 13);
        }
    }

    public static final void BB(int i, h9.m mVar, j6.w wVar, String str, String str2, p69.b bVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1736496480);
        int iGL = g51.d.GL(bfVar, bVar, i, 0, g51.d.C5(bfVar, str2, i, 0, g51.d.BN(bfVar, wVar, i, 0, g51.d.V(bfVar, str, i, g51.d.F(bfVar, "claude rc", i, i)))));
        if (g51.d.J8(bfVar, iGL)) {
            g89.c cVarB = g89.d.B(new Object[0], (p69.b) g51.r.C(bfVar, g51.r.D(iGL, 4), new f19.c2((byte) 20)), 0, null, false, null, null, null, (p69.g) g51.r.C(bfVar, g51.r.D(iGL, 16384), new e50.bd(bVar, (byte) 26)), bfVar, 0, 508);
            j93.b3 b3Var = j93.b4.B;
            j93.x xVarB = j93.b4.B(bfVar);
            j93.b4.B.getClass();
            h9.j.C(m4.cm.N.B(o6.r.CF), i9.k.G(-1711388512, new d55.gn((Object) wVar, (Object) j93.b3.L, (Object) xVarB, (Object) cVarB, (Object) str, j93.b4.D(bfVar).W.C.K, (Object) str2, (byte) 13), bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e52.fw(str, wVar, str2, bVar, i, (byte) 4);
        }
    }

    public static final void BC(g98.d dVar, String str, String str2, p69.j jVar, boolean z, j6.w wVar, long j, j6.w wVar2, h9.m mVar, int i, int i24) {
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1099634942);
        int iF4 = g51.d.F4(bfVar, wVar2, i, i24, g51.d.DG(bfVar, j, i, i24, g51.d.D5(bfVar, wVar, i, i24, g51.d.CC(bfVar, z, i, g51.d.GF(bfVar, jVar, i, g51.d.BB(bfVar, str2, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, dVar, i, i))))))));
        if (g51.d.JB(bfVar, iF4)) {
            bfVar.C6();
            int i39 = i & 1;
            j6.w wVarC = j6.s.CF;
            if (i39 == 0 || bfVar.BC()) {
                if ((i24 & 64) != 0) {
                    j93.b3 b3Var = j93.b4.B;
                    j = j93.b4.B(bfVar).B.BQ();
                    iF4 &= -3670017;
                }
                if ((i24 & 128) != 0) {
                    wVar2 = wVarC;
                }
            } else {
                bfVar.C4();
                if ((i24 & 64) != 0) {
                    iF4 &= -3670017;
                }
            }
            bfVar.B0();
            j93.b3 b3Var2 = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.W;
            float fC = d26.g.C((o6.d) bfVar.Q(m4.cm.H), bsVar.B.D, 8.0f, 0.0f);
            j6.l lVar = j6.c.JZ;
            if (dVar == null) {
                bfVar.CD(1509801460);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(1509801461);
                dVarG = i9.k.G(119856370, new e24.b((Object) dVar, (Object) wVar2, j, (byte) 2), bfVar);
                bfVar.Z(false);
            }
            j6.w wVarH = e4.dn.H(wVar, 1.0f);
            if (((Boolean) bfVar.Q(j93.cq.B)).booleanValue()) {
                bfVar.CD(187267942);
            } else {
                bfVar.CD(187268691);
                Object objBV = bfVar.BV();
                if (objBV == h9.l.B) {
                    objBV = fj.CJ;
                    bfVar.CQ(objBV);
                }
                wVarC = l8.bd.C(wVarC, p51.b2.B, (PointerInputEventHandler) objBV);
            }
            bfVar.Z(false);
            j6.w wVarTS = wVarH.TS(wVarC);
            long jM = j93.bd.M(j93.b4.B(bfVar));
            j93.b4.B.getClass();
            f07.x.F(jVar, e4.q.B6(d5.t.K(wVarTS, jM, j93.b3.J), 12.0f), 0, fC, 12.0f, 8.0f, lVar, null, null, null, false, dVarG, null, i9.k.G(928856825, new f19.bs(z, (Object) str, (Object) bsVar, (Object) str2, (byte) 8), bfVar), bfVar, ((iF4 >> 9) & 14) | 1794048, 3072, 6020);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f13.c1(dVar, str, str2, jVar, z, wVar, j, wVar2, i, i24);
        }
    }

    public static final void BD(String str, String str2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-564518823);
        int iB5 = g51.d.B5(bfVar, str2, i, 0, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            g51.h.B(bfVar, e4.q.BB(j6.s.CF, 0.0f, 8.0f, 0.0f, 0.0f, 13), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            if (str2 != null) {
                bfVar.CD(710902147);
                j93.b3 b3Var = j93.b4.B;
                h0.kt.C(str2, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.S, bfVar, (iB5 >> 3) & 14, 0, 131066);
            } else {
                bfVar.CD(711009779);
            }
            bfVar.Z(false);
            j93.b3 b3Var2 = j93.b4.B;
            h0.kt.C(str, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, iB5 & 14, 0, 131066);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.c5((byte) 8, i, str, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
    public static final void BF(e4.dg dgVar, int i, p69.g gVar, qf qfVar, h35.c2 c2Var, g92.t tVar, h9.m mVar, int i24) {
        p69.b bVar;
        boolean z;
        boolean z8;
        gl glVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1714017960);
        int iCB = g51.d.CB(bfVar, c2Var, i24, g51.d.HF(bfVar, qfVar, i24, g51.d.GB(bfVar, gVar, i24, g51.d.S(bfVar, i, i24, g51.d.F(bfVar, dgVar, i24, i24)))));
        if ((196608 & i24) == 0) {
            iCB |= (262144 & i24) == 0 ? bfVar.L(tVar) : bfVar.N(tVar) ? 131072 : 65536;
        }
        if (g51.d.J5(bfVar, iCB)) {
            if (gVar == null) {
                bfVar.CD(557366859);
                bfVar.Z(false);
                bVar = null;
            } else {
                bfVar.CD(557366860);
                bVar = (p69.b) g51.r.C(bfVar, bfVar.L(gVar) | g51.r.D(iCB, 32), new e34.d(gVar, i, (byte) 10));
                bfVar.Z(false);
            }
            p69.b bVar2 = null;
            if (c2Var != null) {
                h35.c2 c2Var2 = c2Var.F ? c2Var : null;
                if (c2Var2 != null) {
                    bVar2 = c2Var2.B;
                }
            }
            if (c2Var != null) {
                z = c2Var.C;
            }
            g3.C(dgVar, bVar, bVar2, null, false, z, null, bfVar, iCB & 14, 44);
            if (qfVar.F || !((glVar = qfVar.D) == null || glVar.B((bk6) qfVar.B.B.get(i)) == null)) {
                bfVar.CD(557546288);
                g98.d dVar = g98.d.F.DM;
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1406e6, bfVar);
                j6.w wVarC = g92.b2.C(j6.s.CF, tVar, true, 0.0f, bfVar, 4);
                boolean zD = g51.r.D(iCB, 16384);
                if ((iCB & 7168) != 2048) {
                    z8 = false;
                    if ((iCB & 4096) != 0 && bfVar.N(qfVar)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                h14.f4.B.F(dVar, strS, wVarC, null, false, null, null, null, null, null, null, (p69.b) g51.r.C(bfVar, g51.r.D(iCB, 32) | z8 | zD, new d37.k0((Object) c2Var, (Object) qfVar, i, (byte) 24)), bfVar, 0, 384, 2040);
                bfVar.Z(false);
            } else {
                bfVar.CD(557848042);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d89.l7((byte) 8, i, i24, (Object) dgVar, (Object) gVar, (Object) qfVar, (Object) c2Var, (Object) tVar);
        }
    }

    public static final void BG(bk8 bk8Var, int i, p69.g gVar, h07.c9 c9Var, h9.m mVar, int i24, int i39) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-536605595);
        int iC0 = g51.d.C0(bfVar, c9Var, i24, i39, g51.d.GB(bfVar, gVar, i24, g51.d.S(bfVar, i, i24, g51.d.F(bfVar, bk8Var, i24, i24))));
        if (g51.d.JC(bfVar, iC0)) {
            bfVar.C6();
            if ((i24 & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
                if ((i39 & 8) != 0) {
                    iC0 &= -7169;
                }
            } else if ((i39 & 8) != 0) {
                c9Var = h07.dl.C(bfVar);
                iC0 &= -7169;
            }
            bfVar.B0();
            f16.w wVar = ((bk6) bk8Var.B.get(i)).C;
            String str = ((bk6) bk8Var.B.get(i)).B;
            h14.g1 g1Var = h14.g1.B;
            h07.c9 c9Var2 = c9Var;
            rh.F(wVar, str, c9Var2, gVar, h14.g1.L(bfVar), null, bfVar, ((iC0 >> 3) & 896) | ((iC0 << 3) & 7168), 32);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.rv((Object) bk8Var, i, (Object) gVar, (Object) c9Var, i24, i39, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:176:0x0234  */
    /* JADX WARN: Code duplicated, block: B:180:0x023f  */
    /* JADX WARN: Code duplicated, block: B:207:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:234:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:242:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:244:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:246:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:255:0x0414  */
    /* JADX WARN: Code duplicated, block: B:257:0x0420 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:260:0x0426  */
    /* JADX WARN: Code duplicated, block: B:262:0x0429  */
    /* JADX WARN: Code duplicated, block: B:265:0x042e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0432  */
    /* JADX WARN: Code duplicated, block: B:268:0x043e  */
    /* JADX WARN: Code duplicated, block: B:270:0x0442  */
    /* JADX WARN: Code duplicated, block: B:272:0x044a  */
    /* JADX WARN: Code duplicated, block: B:273:0x0461  */
    /* JADX WARN: Code duplicated, block: B:275:0x0479 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:276:0x047b  */
    /* JADX WARN: Code duplicated, block: B:277:0x0487  */
    /* JADX WARN: Code duplicated, block: B:279:0x0494  */
    /* JADX WARN: Code duplicated, block: B:281:0x0498  */
    /* JADX WARN: Code duplicated, block: B:283:0x049c  */
    /* JADX WARN: Code duplicated, block: B:284:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:287:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:288:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:290:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:291:0x04df  */
    /* JADX WARN: Instruction removed from duplicated block: B:260:0x0426, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:279:0x0494, please report this as an issue */
    public static final void BH(final d15 d15Var, final String str, final String str2, final CharSequence charSequence, final boolean z, final p69.b bVar, final j6.w wVar, final boolean z8, final boolean z10, final Integer num, final String str3, final String str4, final String str5, final p69.b bVar2, final boolean z11, final List list, final String str6, final boolean z12, final p69.b bVar3, final k56.j1 j1Var, final p69.b bVar4, final p69.b bVar5, final boolean z13, final k56.jb jbVar, final zj zjVar, final boolean z14, final boolean z15, final String str7, final d23.p pVar, h9.m mVar, final int i, final int i24, final int i39, final int i100) {
        boolean z16;
        final boolean z17;
        Integer num2;
        String strP;
        i9.d dVarG;
        String strT;
        String str8;
        boolean z18;
        p69.b bVar6;
        f10.b1 xVar;
        f10.b5 b4Var;
        int i101;
        String strQ;
        f3.l lVar;
        j6.w wVarC5;
        p69.b bVar7;
        CharSequence charSequence2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1990209049);
        int iG3 = g51.d.G3(bfVar, num, i, i100, g51.d.FN(bfVar, z10, i, i100, g51.d.F5(bfVar, z8, i, i100, g51.d.DM(bfVar, wVar, i, i100, g51.d.GM(bfVar, bVar, i, g51.d.CC(bfVar, z, i, g51.d.HF(bfVar, charSequence, i, g51.d.BB(bfVar, str2, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, d15Var, i, i))))))))));
        int i102 = i24;
        if ((i24 & 6) == 0) {
            i102 = i24 | (bfVar.L(str3) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i102 |= bfVar.L(str4) ? 32 : 16;
        }
        int i103 = i100 & 4096;
        if (i103 != 0) {
            i102 |= 384;
        } else if ((i24 & 384) == 0) {
            i102 |= bfVar.L(str5) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i102 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        int i104 = i100 & 16384;
        if (i104 != 0) {
            i102 |= 24576;
        } else if ((i24 & 24576) == 0) {
            i102 |= bfVar.M(z11) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i102 |= (262144 & i24) == 0 ? bfVar.L(list) : bfVar.N(list) ? 131072 : 65536;
        }
        if ((i24 & 1572864) == 0) {
            i102 |= bfVar.L(str6) ? 1048576 : 524288;
        }
        if ((i24 & 12582912) == 0) {
            i102 |= bfVar.M(z12) ? 8388608 : 4194304;
        }
        if ((i24 & 100663296) == 0) {
            i102 |= bfVar.N(bVar3) ? 67108864 : 33554432;
        }
        if ((805306368 & i24) == 0) {
            i102 |= (1073741824 & i24) == 0 ? bfVar.L(j1Var) : bfVar.N(j1Var) ? 536870912 : 268435456;
        }
        int i105 = i39;
        if ((i39 & 6) == 0) {
            i105 = i39 | (bfVar.N(bVar4) ? 4 : 2);
        }
        int i106 = 2097152 & i100;
        if (i106 != 0) {
            i105 |= 48;
        } else if ((i39 & 48) == 0) {
            i105 |= bfVar.N(bVar5) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            i105 |= bfVar.M(z13) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i105 |= bfVar.L(jbVar) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i105 |= bfVar.L(zjVar) ? 16384 : 8192;
        }
        int i107 = 33554432 & i100;
        if (i107 != 0) {
            i105 |= 196608;
        } else if ((i39 & 196608) == 0) {
            i105 |= bfVar.M(z14) ? 131072 : 65536;
        }
        if ((i39 & 1572864) == 0) {
            i105 |= bfVar.M(z15) ? 1048576 : 524288;
        }
        int i108 = 134217728 & i100;
        if (i108 != 0) {
            i105 |= 12582912;
        } else if ((i39 & 12582912) == 0) {
            i105 |= bfVar.L(str7) ? 8388608 : 4194304;
        }
        if ((i39 & 100663296) == 0) {
            i105 |= bfVar.L(pVar) ? 67108864 : 33554432;
        }
        if ((iG3 & 306783379) == 306783378 && (i102 & 306783379) == 306783378) {
            z16 = (38347923 & i105) != 38347922;
        }
        if (bfVar.C1(z16, iG3 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i100 & 128) != 0) {
                    z8 = false;
                }
                if ((i100 & 256) != 0) {
                    z10 = false;
                }
                if ((i100 & 512) != 0) {
                    num = null;
                }
                if (i103 != 0) {
                    str5 = null;
                }
                if (i104 != 0) {
                    z11 = false;
                }
                if (i106 != 0) {
                    bVar5 = null;
                }
                if (i107 != 0) {
                    z14 = false;
                }
                if (i108 != 0) {
                    str7 = null;
                }
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            if (zjVar != null) {
                z17 = z15 ? false : true;
            }
            if (num != null) {
                num2 = num;
                if (num.intValue() <= 0) {
                    num2 = null;
                }
            } else {
                num2 = null;
            }
            int i109 = 0;
            if (num2 == null) {
                if (z10) {
                    i109 = 1;
                } else if (z8) {
                    i109 = 2;
                }
            }
            if (num2 == null) {
                bfVar.CD(1707044150);
                bfVar.Z(false);
                strP = null;
            } else {
                bfVar.CD(1707044151);
                int iIntValue = num2.intValue();
                strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120101, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, bfVar);
                bfVar.Z(false);
            }
            if (strP == null) {
                bfVar.CD(1707088884);
                if (i109 == 0) {
                    bfVar.CD(1707088883);
                    bfVar.Z(false);
                    strP = null;
                } else {
                    bfVar.CD(-1330405938);
                    strP = f44.lv.C4(i109, bfVar);
                    bfVar.Z(false);
                }
            } else {
                bfVar.CD(-1330407643);
            }
            bfVar.Z(false);
            String strC9 = p52.b2.C9(p52.t.C0(new CharSequence[]{strP, k67.bc_.BK(str, 1), str3, str7, zjVar != null ? zjVar.D : null, str4, charSequence}), ", ", null, null, null, 62);
            String strC10 = p52.b2.C9(p52.t.C0(new String[]{k67.bc_.BK(str, 1), str3}), ", ", null, null, null, 62);
            j93.b3 b3Var = j93.b4.B;
            final n4.bs bsVar = j93.b4.D(bfVar).W.B.K;
            final String string = null;
            if (charSequence != null) {
                if (z17) {
                    charSequence2 = charSequence;
                } else {
                    charSequence2 = null;
                    if (i109 == 0 && num2 == null) {
                        charSequence2 = charSequence;
                    }
                }
                if (charSequence2 != null) {
                    string = charSequence2.toString();
                }
            }
            f10.g gVar = f10.g.B;
            boolean zD = f10.g.D(bfVar);
            final boolean z19 = !zD;
            final i9.d dVarG2 = i9.k.G(1183033846, new f19.hm(i109, num2, num), bfVar);
            if (num2 != null) {
                i109 = 2;
            }
            final i9.d dVarG3 = i9.k.G(371735202, new d72.b2(str7, z10, (byte) 9), bfVar);
            if (zjVar != null && z17 && str6 == null) {
                if (i109 != 0 && !zD) {
                    bfVar.CD(-1330364667);
                    dVarG = i9.k.G(936822410, new d48.c4(dVarG3, i109, (byte) 23), bfVar);
                    bfVar.Z(false);
                } else if (i109 != 0) {
                    bfVar.CD(-1330360649);
                    dVarG = i9.k.G(1343849897, new d48.c4(i109, dVarG3, (byte) 24), bfVar);
                    bfVar.Z(false);
                } else if (zjVar.B != null && zD) {
                    bfVar.CD(-1330355120);
                    dVarG = i9.k.G(1750877384, new f33.b15(zjVar, dVarG3, (byte) 6), bfVar);
                    bfVar.Z(false);
                } else if (str7 != null) {
                    bfVar.CD(-1330351673);
                    dVarG = i9.k.G(-2137062425, new hc(dVarG3, (byte) 2), bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1708850582);
                    bfVar.Z(false);
                }
                if (i109 == 0 && d2.fn.X(i109) == 0) {
                    bfVar.CD(-1330341678);
                    strT = f44.lv.C4(i109, bfVar);
                    if (zjVar == null || !zjVar.C) {
                        strT = null;
                    }
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1709163062);
                    bfVar.Z(false);
                    strT = null;
                }
                str8 = z15 ? strT : null;
                if (str8 == null) {
                    str8 = null;
                    if (!z17) {
                        str8 = str2;
                    }
                }
                if (strT != null || z15) {
                    bfVar.CD(1709327425);
                    bfVar.Z(false);
                    strT = null;
                    if (string != null && !zD) {
                        strT = string;
                    }
                } else {
                    if ((zjVar != null ? zjVar.B : null) == null) {
                        bfVar.CD(-1330331598);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-1330330627);
                        strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f14149b, new Object[]{strT, zjVar.B}, bfVar);
                        bfVar.Z(false);
                    }
                }
                if (z17) {
                    z18 = strT == null;
                }
                bVar6 = bVar3;
                if (bVar3 == null) {
                    bVar6 = bVar;
                }
                if (bVar2 != null) {
                    xVar = new f10.x(z11, bVar2);
                } else {
                    xVar = f10.b0.CH;
                }
                if (bVar3 != null) {
                    bfVar.CD(-1330281607);
                    if (bVar4 == null) {
                        bfVar.CD(1711019033);
                        bVar7 = (p69.b) g51.r.C(bfVar, false, new d2((byte) 15));
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-1330279996);
                        bfVar.Z(false);
                        bVar7 = bVar4;
                    }
                    b4Var = new f10.b4(z12, bVar7);
                    bfVar.Z(false);
                } else if (z13) {
                    bfVar.CD(-1330278011);
                    bfVar.Z(false);
                    b4Var = f10.b3.CH;
                } else {
                    bfVar.CD(1711104406);
                    bfVar.Z(false);
                    b4Var = null;
                }
                if (z17) {
                    i101 = z18 ? 2 : 1;
                }
                if (str5 == null) {
                    strQ = d37.b5.Q(bfVar, -1330269073, R.string._0_resource_name_obfuscated_res_0x7f141849, bfVar, false);
                } else {
                    bfVar.CD(-1330269569);
                    bfVar.Z(false);
                    strQ = str5;
                }
                f10.b2 b2Var = new f10.b2(strC9, list);
                j93.b4.B.getClass();
                if (z15) {
                    lVar = j93.b3.K;
                } else {
                    lVar = j93.b3.G;
                }
                if (z15) {
                    bfVar.CD(-1330251813);
                    wVarC5 = C5(wVar, bfVar, (iG3 >> 18) & 14);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1330250993);
                    bfVar.Z(false);
                    wVarC5 = wVar;
                }
                i9.d dVarG4 = i9.k.G(-46438700, new d72.k1(z17, (Object) bsVar, (Object) pVar, (Object) d15Var, z15, (byte) 5), bfVar);
                final String str9 = str8;
                final String str10 = strT;
                final boolean z20 = z18;
                int i110 = i105 << 12;
                f10.w.F(bVar6, strC10, dVarG4, wVarC5, z14, dVarG, xVar, b4Var, j1Var, str6, null, 0.0f, i101, strQ, z, bVar5, b2Var, jbVar, 0.0f, lVar, z17, null, i9.k.G(-1145528489, new p69.m() { // from class: f36.h9
                    /* JADX WARN: Code duplicated, block: B:26:0x00f3  */
                    @Override // p69.m
                    public final Object X5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                        j6.w wVarM;
                        i9.d dVarG5;
                        boolean z21;
                        String str11;
                        String str12 = (String) obj;
                        o6.h hVar = (o6.h) obj2;
                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                        h9.m mVar2 = (h9.m) obj4;
                        int iIntValue2 = ((Integer) obj5).intValue();
                        int iF = g51.d.F(mVar2, str12, iIntValue2, iIntValue2);
                        if ((iIntValue2 & 48) == 0) {
                            iF |= ((h9.bf) mVar2).H(hVar.CF) ? 32 : 16;
                        }
                        int iBC = g51.d.BC(mVar2, zBooleanValue, iIntValue2, iF);
                        if (g51.d.JC(mVar2, iBC)) {
                            j6.s sVar = j6.s.CF;
                            boolean z22 = z15;
                            boolean z23 = z17;
                            if (z22) {
                                h9.bf bfVar2 = (h9.bf) mVar2;
                                bfVar2.CD(-1341243992);
                                wVarM = fw.C9(bfVar2);
                                bfVar2.Z(false);
                            } else {
                                h9.bf bfVar3 = (h9.bf) mVar2;
                                bfVar3.CD(-1341242920);
                                bfVar3.Z(false);
                                wVarM = e4.dn.M(sVar, z23 ? 0.0f : 36.0f, 0.0f, 2);
                            }
                            g51.h.B(mVar2, e4.q.BB(wVarM, 0.0f, 0.0f, hVar.CF, 0.0f, 11), e4.b5.B(e4.q.G, j6.c.K1, mVar2, 6));
                            g51.h.B(mVar2, sVar, e4.dc.B(new e4.m(h01.z.J, true, new f62.bs((byte) 9)), j6.c.JZ, mVar2, 48));
                            String str13 = str3;
                            zj zjVar2 = zjVar;
                            n4.bs bsVar2 = bsVar;
                            if (str13 == null || zjVar2 != null) {
                                h9.bf bfVar4 = (h9.bf) mVar2;
                                bfVar4.CD(101025708);
                                bfVar4.Z(false);
                                dVarG5 = null;
                            } else {
                                h9.bf bfVar5 = (h9.bf) mVar2;
                                bfVar5.CD(-828026412);
                                dVarG5 = i9.k.G(-142799099, new d64.ch(bsVar2, (byte) 4), mVar2);
                                bfVar5.Z(false);
                            }
                            j93.b3 b3Var2 = j93.b4.B;
                            long jDR = j93.b4.B(mVar2).B.DR();
                            e4.cj cjVar = new e4.cj(1.0f, true);
                            if (str12 != null) {
                                z21 = z;
                            }
                            h01.bb.J(str, h01.d.D(cjVar, z21), null, null, dVarG5, bsVar2, jDR, null, 0L, 0, 0, zBooleanValue, mVar2, 0, (iBC >> 3) & 112, 1932);
                            if (str12 != null || z23) {
                                h9.bf bfVar6 = (h9.bf) mVar2;
                                bfVar6.CD(101623761);
                                bfVar6.Z(false);
                            } else {
                                h9.bf bfVar7 = (h9.bf) mVar2;
                                bfVar7.CD(101443093);
                                dVarG3.invoke(mVar2, 6);
                                dVarG2.invoke(mVar2, 6);
                                String str14 = string;
                                if (str14 == null || z19) {
                                    bfVar7.CD(101605905);
                                } else {
                                    bfVar7.CD(-828007809);
                                    if (zjVar2 != null && (str11 = zjVar2.B) != null) {
                                        str14 = str11;
                                    }
                                    fw.BK(str14, mVar2, 0);
                                }
                                bfVar7.Z(false);
                                bfVar7.Z(false);
                            }
                            boolean z24 = z20;
                            if (str12 == null || !z24) {
                                h9.bf bfVar8 = (h9.bf) mVar2;
                                bfVar8.CD(101738833);
                                bfVar8.Z(false);
                            } else {
                                h9.bf bfVar9 = (h9.bf) mVar2;
                                bfVar9.CD(-828004048);
                                h01.d.C(iBC & 14, 4, mVar2, null, str12, j93.b4.D(mVar2).W.B.N);
                                bfVar9.Z(false);
                            }
                            h9.bf bfVar10 = (h9.bf) mVar2;
                            bfVar10.Z(true);
                            String str15 = str9;
                            String str16 = str10;
                            if (str12 != null) {
                                bfVar10.CD(581403327);
                                if (z24) {
                                    bfVar10.CD(581487957);
                                } else {
                                    bfVar10.CD(1127134380);
                                    h01.d.C(iBC & 14, 4, mVar2, null, str12, j93.b4.D(mVar2).W.B.N);
                                }
                                bfVar10.Z(false);
                                if (str15 == null || str16 == null) {
                                    bfVar10.CD(581748853);
                                } else {
                                    bfVar10.CD(1127143075);
                                    g51.h.B(mVar2, k0.l.C(sVar, 0.0f), e4.z.D(j6.c.CF, false));
                                    fw.BK(str16, mVar2, 0);
                                    bfVar10.Z(true);
                                }
                                bfVar10.Z(false);
                                bfVar10.Z(false);
                            } else {
                                bfVar10.CD(581773064);
                                if (str15 != null) {
                                    bfVar10.CD(1127146629);
                                    fw.BK(str15, mVar2, 0);
                                } else {
                                    bfVar10.CD(581830197);
                                }
                                bfVar10.Z(false);
                                if (str16 != null) {
                                    bfVar10.CD(1127148647);
                                    fw.BK(str16, mVar2, 0);
                                } else {
                                    bfVar10.CD(581894677);
                                }
                                bfVar10.Z(false);
                                bfVar10.Z(false);
                            }
                            bfVar10.Z(true);
                        } else {
                            ((h9.bf) mVar2).C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar), bfVar, ((i105 >> 3) & 57344) | 384 | ((i102 >> 3) & 234881024) | ((i102 << 9) & 1879048192), (iG3 & 57344) | 100663296 | (458752 & i110) | (i110 & 29360128), 384, 2100224);
            } else {
                bfVar.CD(1708312918);
                bfVar.Z(false);
            }
            dVarG = null;
            if (i109 == 0) {
                bfVar.CD(1709163062);
                bfVar.Z(false);
                strT = null;
            } else {
                bfVar.CD(1709163062);
                bfVar.Z(false);
                strT = null;
            }
            if (z15) {
            }
            if (str8 == null) {
                str8 = null;
                if (!z17) {
                    str8 = str2;
                }
            }
            if (strT != null) {
                bfVar.CD(1709327425);
                bfVar.Z(false);
                strT = null;
                if (string != null) {
                    strT = string;
                }
            } else {
                bfVar.CD(1709327425);
                bfVar.Z(false);
                strT = null;
                if (string != null) {
                    strT = string;
                }
            }
            if (z17) {
                if (strT == null) {
                }
            }
            bVar6 = bVar3;
            if (bVar3 == null) {
                bVar6 = bVar;
            }
            if (bVar2 != null) {
                xVar = new f10.x(z11, bVar2);
            } else {
                xVar = f10.b0.CH;
            }
            if (bVar3 != null) {
                bfVar.CD(-1330281607);
                if (bVar4 == null) {
                    bfVar.CD(1711019033);
                    bVar7 = (p69.b) g51.r.C(bfVar, false, new d2((byte) 15));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1330279996);
                    bfVar.Z(false);
                    bVar7 = bVar4;
                }
                b4Var = new f10.b4(z12, bVar7);
                bfVar.Z(false);
            } else if (z13) {
                bfVar.CD(-1330278011);
                bfVar.Z(false);
                b4Var = f10.b3.CH;
            } else {
                bfVar.CD(1711104406);
                bfVar.Z(false);
                b4Var = null;
            }
            if (z17) {
                if (z18) {
                }
            }
            if (str5 == null) {
                strQ = d37.b5.Q(bfVar, -1330269073, R.string._0_resource_name_obfuscated_res_0x7f141849, bfVar, false);
            } else {
                bfVar.CD(-1330269569);
                bfVar.Z(false);
                strQ = str5;
            }
            f10.b2 b2Var2 = new f10.b2(strC9, list);
            j93.b4.B.getClass();
            if (z15) {
                lVar = j93.b3.K;
            } else {
                lVar = j93.b3.G;
            }
            if (z15) {
                bfVar.CD(-1330251813);
                wVarC5 = C5(wVar, bfVar, (iG3 >> 18) & 14);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1330250993);
                bfVar.Z(false);
                wVarC5 = wVar;
            }
            i9.d dVarG5 = i9.k.G(-46438700, new d72.k1(z17, (Object) bsVar, (Object) pVar, (Object) d15Var, z15, (byte) 5), bfVar);
            final String str11 = str8;
            final String str12 = strT;
            final boolean z21 = z18;
            int i111 = i105 << 12;
            f10.w.F(bVar6, strC10, dVarG5, wVarC5, z14, dVarG, xVar, b4Var, j1Var, str6, null, 0.0f, i101, strQ, z, bVar5, b2Var2, jbVar, 0.0f, lVar, z17, null, i9.k.G(-1145528489, new p69.m() { // from class: f36.h9
                /* JADX WARN: Code duplicated, block: B:26:0x00f3  */
                @Override // p69.m
                public final Object X5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    j6.w wVarM;
                    i9.d dVarG6;
                    boolean z22;
                    String str13;
                    String str14 = (String) obj;
                    o6.h hVar = (o6.h) obj2;
                    boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                    h9.m mVar2 = (h9.m) obj4;
                    int iIntValue2 = ((Integer) obj5).intValue();
                    int iF = g51.d.F(mVar2, str14, iIntValue2, iIntValue2);
                    if ((iIntValue2 & 48) == 0) {
                        iF |= ((h9.bf) mVar2).H(hVar.CF) ? 32 : 16;
                    }
                    int iBC = g51.d.BC(mVar2, zBooleanValue, iIntValue2, iF);
                    if (g51.d.JC(mVar2, iBC)) {
                        j6.s sVar = j6.s.CF;
                        boolean z23 = z15;
                        boolean z24 = z17;
                        if (z23) {
                            h9.bf bfVar2 = (h9.bf) mVar2;
                            bfVar2.CD(-1341243992);
                            wVarM = fw.C9(bfVar2);
                            bfVar2.Z(false);
                        } else {
                            h9.bf bfVar3 = (h9.bf) mVar2;
                            bfVar3.CD(-1341242920);
                            bfVar3.Z(false);
                            wVarM = e4.dn.M(sVar, z24 ? 0.0f : 36.0f, 0.0f, 2);
                        }
                        g51.h.B(mVar2, e4.q.BB(wVarM, 0.0f, 0.0f, hVar.CF, 0.0f, 11), e4.b5.B(e4.q.G, j6.c.K1, mVar2, 6));
                        g51.h.B(mVar2, sVar, e4.dc.B(new e4.m(h01.z.J, true, new f62.bs((byte) 9)), j6.c.JZ, mVar2, 48));
                        String str15 = str3;
                        zj zjVar2 = zjVar;
                        n4.bs bsVar2 = bsVar;
                        if (str15 == null || zjVar2 != null) {
                            h9.bf bfVar4 = (h9.bf) mVar2;
                            bfVar4.CD(101025708);
                            bfVar4.Z(false);
                            dVarG6 = null;
                        } else {
                            h9.bf bfVar5 = (h9.bf) mVar2;
                            bfVar5.CD(-828026412);
                            dVarG6 = i9.k.G(-142799099, new d64.ch(bsVar2, (byte) 4), mVar2);
                            bfVar5.Z(false);
                        }
                        j93.b3 b3Var2 = j93.b4.B;
                        long jDR = j93.b4.B(mVar2).B.DR();
                        e4.cj cjVar = new e4.cj(1.0f, true);
                        if (str14 != null) {
                            z22 = z;
                        }
                        h01.bb.J(str, h01.d.D(cjVar, z22), null, null, dVarG6, bsVar2, jDR, null, 0L, 0, 0, zBooleanValue, mVar2, 0, (iBC >> 3) & 112, 1932);
                        if (str14 != null || z24) {
                            h9.bf bfVar6 = (h9.bf) mVar2;
                            bfVar6.CD(101623761);
                            bfVar6.Z(false);
                        } else {
                            h9.bf bfVar7 = (h9.bf) mVar2;
                            bfVar7.CD(101443093);
                            dVarG3.invoke(mVar2, 6);
                            dVarG2.invoke(mVar2, 6);
                            String str16 = string;
                            if (str16 == null || z19) {
                                bfVar7.CD(101605905);
                            } else {
                                bfVar7.CD(-828007809);
                                if (zjVar2 != null && (str13 = zjVar2.B) != null) {
                                    str16 = str13;
                                }
                                fw.BK(str16, mVar2, 0);
                            }
                            bfVar7.Z(false);
                            bfVar7.Z(false);
                        }
                        boolean z25 = z21;
                        if (str14 == null || !z25) {
                            h9.bf bfVar8 = (h9.bf) mVar2;
                            bfVar8.CD(101738833);
                            bfVar8.Z(false);
                        } else {
                            h9.bf bfVar9 = (h9.bf) mVar2;
                            bfVar9.CD(-828004048);
                            h01.d.C(iBC & 14, 4, mVar2, null, str14, j93.b4.D(mVar2).W.B.N);
                            bfVar9.Z(false);
                        }
                        h9.bf bfVar10 = (h9.bf) mVar2;
                        bfVar10.Z(true);
                        String str17 = str11;
                        String str18 = str12;
                        if (str14 != null) {
                            bfVar10.CD(581403327);
                            if (z25) {
                                bfVar10.CD(581487957);
                            } else {
                                bfVar10.CD(1127134380);
                                h01.d.C(iBC & 14, 4, mVar2, null, str14, j93.b4.D(mVar2).W.B.N);
                            }
                            bfVar10.Z(false);
                            if (str17 == null || str18 == null) {
                                bfVar10.CD(581748853);
                            } else {
                                bfVar10.CD(1127143075);
                                g51.h.B(mVar2, k0.l.C(sVar, 0.0f), e4.z.D(j6.c.CF, false));
                                fw.BK(str18, mVar2, 0);
                                bfVar10.Z(true);
                            }
                            bfVar10.Z(false);
                            bfVar10.Z(false);
                        } else {
                            bfVar10.CD(581773064);
                            if (str17 != null) {
                                bfVar10.CD(1127146629);
                                fw.BK(str17, mVar2, 0);
                            } else {
                                bfVar10.CD(581830197);
                            }
                            bfVar10.Z(false);
                            if (str18 != null) {
                                bfVar10.CD(1127148647);
                                fw.BK(str18, mVar2, 0);
                            } else {
                                bfVar10.CD(581894677);
                            }
                            bfVar10.Z(false);
                            bfVar10.Z(false);
                        }
                        bfVar10.Z(true);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, ((i105 >> 3) & 57344) | 384 | ((i102 >> 3) & 234881024) | ((i102 << 9) & 1879048192), (iG3 & 57344) | 100663296 | (458752 & i111) | (i111 & 29360128), 384, 2100224);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: f36.hb
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    int iC4 = h9.j.C2(i39);
                    fw.BH(d15Var, str, str2, charSequence, z, bVar, wVar, z8, z10, num, str3, str4, str5, bVar2, z11, list, str6, z12, bVar3, j1Var, bVar4, bVar5, z13, jbVar, zjVar, z14, z15, str7, pVar, (h9.m) obj, iC2, iC3, iC4, i100);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void BJ(final int i, final float f, final j6.w wVar, boolean z, final boolean z8, h9.m mVar, final int i24, final int i39) {
        h9.ct ctVarB5;
        p69.j jVar;
        j6.w wVarC5;
        boolean z10 = z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1540219826);
        int iCP = g51.d.CP(bfVar, z8, i24, i39, g51.d.C6(bfVar, z10, i24, i39, g51.d.BN(bfVar, wVar, i24, i39, g51.d.R(bfVar, f, i24, g51.d.C(bfVar, i, i24, i24)))));
        if (g51.d.J8(bfVar, iCP)) {
            if ((i39 & 8) != 0) {
                z10 = false;
            }
            if ((i39 & 16) != 0) {
                z8 = false;
            }
            h02.bc_ bc_VarB = h02.bb.B(false, bfVar, 1);
            if (!z10 || z8) {
                bfVar.CD(-1552309484);
                bfVar.Z(false);
                e4.d3 d3Var = h01.z.H;
                if (z8) {
                    bfVar.CD(1612498658);
                    wVarC5 = C5(wVar, bfVar, (iCP >> 6) & 14);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1612499478);
                    bfVar.Z(false);
                    wVarC5 = wVar;
                }
                f07.bv.G(0.0f, 3072, 2, d3Var, bfVar, i9.k.G(63765403, new hd(bc_VarB, f, z8, i), bfVar), wVarC5);
            } else {
                bfVar.CD(-1552983145);
                g51.h.B(bfVar, e4.q.B5(wVar, h01.z.C(bfVar)), e4.dc.B(new e4.m(16.0f, true, new f62.bs((byte) 9)), j6.c.JZ, bfVar, 54));
                h02.r.C(bc_VarB, e4.dn.W(j6.s.CF, 24.0f), f, null, bfVar, (iCP << 3) & 896, 8);
                g51.h.B(bfVar, new e4.cj(1.0f, true), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
                f10.g gVar = f10.g.B;
                int i100 = (iCP << 12) & 458752;
                h02.r.D(f10.g.G(bfVar), ((Number) d79.c6.C(i, h02.b6.B)).floatValue(), 14.0f, bc_VarB, null, f, bfVar, i100 | 384, 16);
                if (f10.g.D(bfVar)) {
                    bfVar.CD(-669457047);
                } else {
                    bfVar.CD(1779515992);
                    j93.b3 b3Var = j93.b4.B;
                    h02.r.D(j93.b4.D(bfVar).W.B.N, 0.3f, 12.0f, bc_VarB, null, f, bfVar, i100 | 432, 16);
                }
                bfVar.Z(false);
                bfVar.Z(true);
                bfVar.Z(true);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final boolean z11 = z10;
                final byte b = 0;
                jVar = new p69.j() { // from class: f36.h8
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i101 = i24;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i101 | 1);
                                fw.BJ(i, f, wVar, z11, z8, (h9.m) obj, iC2, i39);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i101 | 1);
                                fw.BJ(i, f, wVar, z11, z8, (h9.m) obj, iC3, i39);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final boolean z12 = z10;
            final byte b44 = 1;
            jVar = new p69.j() { // from class: f36.h8
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i101 = i24;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i101 | 1);
                            fw.BJ(i, f, wVar, z12, z8, (h9.m) obj, iC2, i39);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i101 | 1);
                            fw.BJ(i, f, wVar, z12, z8, (h9.m) obj, iC3, i39);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void BK(String str, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-174984140);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, str, i, i))) {
            String strBK = k67.bc_.BK(str, 1);
            j93.b3 b3Var = j93.b4.B;
            h0.kt.C(strBK, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 24960, 110586);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f25.bp(str, false, i, (byte) 5);
        }
    }

    public static final void BL(c6.k kVar, boolean z, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1551888658);
        int iGF = g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.H4(bfVar, kVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            e4.m mVar2 = new e4.m(12.0f, true, new f62.bs((byte) 9));
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.q.BB(sVar, 0.0f, 16.0f, 0.0f, 0.0f, 13), e4.b5.B(mVar2, j6.c.K1, bfVar, 6));
            kVar.getClass();
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140879, bfVar);
            j93.b3 b3Var = j93.b4.B;
            h0.kt.C(strS, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131066);
            g51.h.B(bfVar, e4.dn.H(sVar, 1.0f), e4.dc.B(new e4.m(8.0f, true, new e4.g(j6.c.K3, (byte) 0)), j6.c.JX, bfVar, 6));
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b5, bfVar);
            g86.b6 b6Var = g86.b6.H;
            int i24 = iGF << 3;
            int i39 = i24 & 896;
            g86.w.C(strS2, null, z, null, g86.bp.CH, b6Var, null, null, null, 0, null, null, null, bVar, bfVar, i39 | 221184, i24 & 7168, 8138);
            g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14087a, bfVar), null, z, null, null, b6Var, null, null, null, 0, null, null, null, bVar2, bfVar, i39 | 196608, iGF & 7168, 8154);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f16.d3((Object) kVar, z, (Object) bVar, (Object) bVar2, i, (byte) 19);
        }
    }

    public static final void BM(int i, int i24, h9.m mVar, j6.w wVar, String str, p69.b bVar, boolean z) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(343685370);
        int iC6 = g51.d.C6(bfVar, z, i, i24, g51.d.BN(bfVar, wVar, i, i24, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iC6)) {
            if ((i24 & 8) != 0) {
                z = true;
            }
            j93.b3 b3Var = j93.b4.B;
            j93.b4.B.getClass();
            f3.l lVar = j93.b3.J;
            wVar = j6.s.CF;
            g51.h.B(bfVar, e4.q.B6(k56.cr.N(k51.cx.D(k0.l.D(d5.t.K(e4.dn.H(wVar, 1.0f), j93.bh.G(j93.b4.B(bfVar).N, bfVar), lVar), lVar), lVar, null, false, false, bfVar, 0, 14), z, null, new n1.r(0), null, bVar, 10), 16.0f), e4.dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
            g98.j.D(g98.d.F.GG, null, null, g98.l.CJ, j93.b4.B(bfVar).B.BQ(), bfVar, 3120, 4);
            e4.q.F(e4.dn.B2(wVar, 12.0f), bfVar);
            n4.bs bsVar = j93.b4.D(bfVar).W.B.R;
            h0.kt.C(str, new e4.cj(1.0f, true), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bsVar, bfVar, iC6 & 14, 24960, 110584);
            e4.q.F(e4.dn.B2(wVar, 12.0f), bfVar);
            h0.kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14085f, bfVar), null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.S, bfVar, 0, 0, 131066);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.bh(str, bVar, wVar, z, i, i24, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x007c  */
    /* JADX WARN: Code duplicated, block: B:162:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:167:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:191:0x063d  */
    /* JADX WARN: Code duplicated, block: B:205:0x066f  */
    /* JADX WARN: Code duplicated, block: B:287:0x0900  */
    /* JADX WARN: Code duplicated, block: B:300:0x0948  */
    /* JADX WARN: Code duplicated, block: B:60:0x01de A[EDGE_INSN: B:60:0x01de->B:61:0x01df BREAK  A[LOOP:0: B:46:0x01bb->B:316:?]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0312  */
    /* JADX WARN: Code duplicated, block: B:90:0x035e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0390  */
    public static final void BN(final cd1 cd1Var, cc4 cc4Var, boolean z, boolean z8, c68.b1 b1Var, final p69.j jVar, p69.b bVar, z6 z6Var, f32.f fVar, k51.bz bzVar, boolean z10, p69.b bVar2, p69.b bVar3, h9.m mVar, int i, int i24) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        String strQ;
        j6.w wVarTS;
        boolean z17;
        boolean z18;
        String strQ2;
        boolean z19;
        boolean z20;
        j6.w wVarL;
        j6.w wVarC;
        boolean z21;
        j6.w wVarP;
        f30.c cVarC;
        String str;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1963679237);
        int iDS = g51.d.DS(bfVar, z6Var, i, g51.d.GQ(bfVar, bVar, i, g51.d.GM(bfVar, jVar, i, g51.d.HJ(bfVar, b1Var, i, g51.d.BV(bfVar, z8, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, cc4Var, i, g51.d.F(bfVar, cd1Var, i, i))))))));
        if ((100663296 & i) == 0) {
            iDS |= bfVar.J(fVar.ordinal()) ? 67108864 : 33554432;
        }
        int iFS = g51.d.FS(bfVar, bzVar, i, iDS);
        int iGB = g51.d.GB(bfVar, bVar3, i24, g51.d.G7(bfVar, bVar2, i24, g51.d.G(bfVar, z10, i24, i24)));
        if ((306783379 & iFS) == 306783378) {
            z11 = (iGB & 147) != 146;
        }
        if (bfVar.C1(z11, iFS & 1)) {
            boolean zD = g51.r.D(iFS, 4);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            final byte b = 0;
            if (zD || objBV == bsVar) {
                objBV = h9.j.BH(null);
                bfVar.CQ(objBV);
            }
            final h9.c6 c6Var = (h9.c6) objBV;
            boolean zD2 = g51.r.D(iFS, 4);
            Object objBV2 = bfVar.BV();
            if (zD2 || objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            final h9.c6 c6Var2 = (h9.c6) objBV2;
            boolean zG = cd1Var.G();
            h9.cj cjVar = cd1Var.Q;
            h9.cj cjVar2 = cd1Var.X;
            h9.j.L(bfVar, Boolean.valueOf(zG), (p69.j) g51.r.C(bfVar, bfVar.M(zG) | bfVar.L(c6Var2), new bn4(zG, c6Var2, (byte) 16)));
            boolean zD3 = g51.r.D(iFS, 260);
            Object objBV3 = bfVar.BV();
            if (zD3 || objBV3 == bsVar) {
                objBV3 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV3);
            }
            h9.c6 c6Var3 = (h9.c6) objBV3;
            h9.j.P(Boolean.valueOf(z), cd1Var, (p69.j) g51.r.C(bfVar, g51.r.D(iFS, 1048832) | g51.r.D(iFS, 4) | bfVar.L(c6Var3), new f34.q5(z, (Object) bVar, (Object) cd1Var, (Object) c6Var3, (byte) 1)), bfVar);
            List listB = cc4Var.B();
            f34.nj njVar = cc4Var.C;
            p69.b bVar4 = cc4Var.G;
            h9.j.N(Boolean.valueOf(z), cc4Var, listB, (p69.j) g51.r.C(bfVar, g51.r.D(iFS, 288), new cc2(z, cc4Var)), bfVar);
            boolean zD4 = g51.r.D(iFS, 32);
            Object objBV4 = bfVar.BV();
            if (zD4 || objBV4 == bsVar) {
                objBV4 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV4);
            }
            h9.c6 c6Var4 = (h9.c6) objBV4;
            h9.j.P(Boolean.valueOf(z), cc4Var, (p69.j) g51.r.C(bfVar, g51.r.D(iFS, 256) | bfVar.L(c6Var4) | g51.r.D(iFS, 32), new f34.fw(z, cc4Var, c6Var4)), bfVar);
            if (!z && !((Boolean) cc4Var.H.invoke()).booleanValue()) {
                f33.p9 p9Var = (f33.p9) bVar4.invoke();
                d59 d59VarB = p9Var.B();
                if (p9Var.C()) {
                    d59VarB = null;
                }
                Collection collectionH = d59VarB != null ? cc4Var.H(d59VarB) : null;
                if (collectionH == null) {
                    collectionH = p52.b9.CF;
                }
                if (!collectionH.isEmpty()) {
                    Iterator it = collectionH.iterator();
                    do {
                        if (!it.hasNext()) {
                            z12 = false;
                            break;
                        }
                        cc1 cc1Var = (cc1) it.next();
                        cc0 cc0Var = cc1Var instanceof cc0 ? (cc0) cc1Var : null;
                        cVarC = null;
                        if (cc0Var != null && (str = cc0Var.CF) != null) {
                            cVarC = f30.d.C(str);
                        }
                        z12 = true;
                    } while (cVarC == null);
                } else {
                    z12 = false;
                    break;
                }
            } else {
                z12 = false;
                break;
            }
            boolean zD5 = g51.r.D(iFS, 32);
            Object objBV5 = bfVar.BV();
            if (zD5 || objBV5 == bsVar) {
                objBV5 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV5);
            }
            h9.c6 c6Var5 = (h9.c6) objBV5;
            h9.j.P(Boolean.valueOf(z12), cc4Var, (p69.j) g51.r.C(bfVar, bfVar.M(z12) | bfVar.L(c6Var5) | g51.r.D(iFS, 32), new g9(z12, cc4Var, c6Var5, b)), bfVar);
            h9.j.J(cc4Var, (p69.g) g51.r.C(bfVar, g51.r.D(iFS, 32), new c83(cc4Var, (byte) 13)), bfVar);
            j6.s sVar = j6.s.CF;
            j6.w wVarH = e4.dn.H(sVar, 1.0f);
            e4.j jVar2 = e4.q.D;
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarH, e4.b5.B(jVar2, kVar, bfVar, 0));
            if (z) {
                bfVar.CD(-375878279);
                BQ(true, false, null, false, (p69.b) g51.r.C(bfVar, false, new d2((byte) 11)), (p69.b) g51.r.C(bfVar, false, new d2((byte) 12)), null, false, false, false, null, null, null, bfVar, 12807606, 0, 8000);
                String strF = d79.c6.F(8.0f, R.string._0_resource_name_obfuscated_res_0x7f14086d, bfVar, bfVar, sVar);
                j93.b3 b3Var = j93.b4.B;
                h0.kt.C(strF, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131066);
                e4.q.F(e4.dn.K(sVar, 16.0f), bfVar);
                String strM = cd1Var.M();
                BM(0, 12, bfVar, null, strM != null ? strM : "", (p69.b) g51.r.C(bfVar, g51.r.D(iFS, 131076), new p69.b() { // from class: f36.g5
                    @Override // p69.b
                    public final Object invoke() {
                        String str2;
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        p69.j jVar3 = jVar;
                        cd1 cd1Var2 = cd1Var;
                        switch (b44) {
                            case 0:
                                d61 d61VarK = cd1Var2.K();
                                String strH = d61VarK != null ? d61VarK.B : cd1Var2.H();
                                str2 = strH != null ? strH : "";
                                jVar3.invoke(str2, Boolean.valueOf(!str2.equals(cd1Var2.H())));
                                break;
                            default:
                                d61 d61VarK2 = cd1Var2.K();
                                String strH2 = d61VarK2 != null ? d61VarK2.B : cd1Var2.H();
                                str2 = strH2 != null ? strH2 : "";
                                jVar3.invoke(str2, Boolean.valueOf(!str2.equals(cd1Var2.H())));
                                break;
                        }
                        return b2Var;
                    }
                }), false);
                bfVar.Z(false);
            } else {
                bfVar.CD(-374426921);
                if (cd1Var.L() == null) {
                    z13 = ((Boolean) cd1Var.R.getValue()).booleanValue();
                }
                boolean zD6 = g51.r.D(iFS, 4);
                Object objBV6 = bfVar.BV();
                if (zD6 || objBV6 == bsVar) {
                    objBV6 = h9.j.BH(Boolean.FALSE);
                    bfVar.CQ(objBV6);
                }
                h9.c6 c6Var6 = (h9.c6) objBV6;
                boolean zD7 = g51.r.D(iFS, 4);
                Object objBV7 = bfVar.BV();
                if (zD7 || objBV7 == bsVar) {
                    objBV7 = h9.j.BH(Boolean.FALSE);
                    bfVar.CQ(objBV7);
                }
                h9.c6 c6Var7 = (h9.c6) objBV7;
                if (z13 && ((Boolean) c6Var3.getValue()).booleanValue()) {
                    z14 = ((Boolean) cjVar.getValue()).booleanValue() ? false : true;
                }
                h9.j.L(bfVar, Boolean.valueOf(z14), (p69.j) g51.r.C(bfVar, bfVar.M(z14) | bfVar.L(c6Var7), new bn4(z14, c6Var7, (byte) 17)));
                if (((Boolean) c6Var7.getValue()).booleanValue()) {
                    z15 = z13 ? false : true;
                }
                h9.j.L(bfVar, Boolean.valueOf(z15), (p69.j) g51.r.C(bfVar, bfVar.M(z15) | g51.r.D(iGB, 256), new d68.kr(z15, bVar3, (byte) 6)));
                if (z10 || z15 || !((Boolean) c6Var3.getValue()).booleanValue() || ((Boolean) cjVar.getValue()).booleanValue() || ((f33.p9) bVar4.invoke()).C() || cc4Var.D() || ((njVar.P() && !njVar.L()) || (!(njVar.L() || ((Boolean) c6Var4.getValue()).booleanValue()) || ((z12 && !((Boolean) c6Var5.getValue()).booleanValue()) || !cc4Var.L.isEmpty())))) {
                    z16 = true;
                } else {
                    List listB2 = cc4Var.B();
                    if (listB2.isEmpty()) {
                        z16 = false;
                        if (!z13) {
                            z16 = true;
                        }
                    } else {
                        Iterator it2 = listB2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z16 = false;
                                if (!z13 && ((Boolean) cd1Var.Z.getValue()).booleanValue()) {
                                }
                            } else if (!cc4Var.M.contains(cc4.L((bp2) it2.next()))) {
                            }
                            z16 = true;
                        }
                    }
                }
                String strS = g35.f.S(fVar.CH, bfVar);
                String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140875, new Object[]{strS, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412f0, bfVar)}, bfVar);
                k61.h hVarBJ = k26.h.BJ(bfVar);
                c6.k kVar2 = fVar.CM;
                if (kVar2 == null) {
                    bfVar.CD(-372996179);
                    bfVar.Z(false);
                    strQ = null;
                } else {
                    strQ = d37.b5.Q(bfVar, -372996178, R.string._0_resource_name_obfuscated_res_0x7f140879, bfVar, false);
                }
                Boolean bool = (Boolean) c6Var2.getValue();
                bool.getClass();
                h9.j.L(bfVar, bool, (p69.j) g51.r.C(bfVar, bfVar.L(c6Var2) | bfVar.L(strQ) | bfVar.L(hVarBJ), new bl1(strQ, hVarBJ, c6Var2, (byte) 4)));
                h9.j.P(Boolean.valueOf(z13), Boolean.valueOf(z16), (p69.j) g51.r.C(bfVar, ((iFS & 57344) == 16384 || ((32768 & iFS) != 0 && bfVar.N(b1Var))) | bfVar.L(hVarBJ) | bfVar.M(z16) | bfVar.M(z13) | bfVar.L(c6Var6) | bfVar.L(strT), new d54.mm(z16, z13, hVarBJ, strT, b1Var, c6Var6)), bfVar);
                g51.h.B(bfVar, sVar, e4.z.D(j6.c.CF, false));
                bfVar.C8(-1967840500, Boolean.valueOf(z16));
                if (z16) {
                    bfVar.CD(-1967845111);
                    wVarTS = n1.x.B(k0.l.C(sVar, 0.0f), (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19))).TS(k56.d7.B);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1967844477);
                    bfVar.Z(false);
                    wVarTS = sVar;
                }
                g51.h.B(bfVar, wVarTS, e4.b5.B(jVar2, kVar, bfVar, 0));
                if (z13) {
                    bfVar.CD(1545377200);
                    boolean z22 = !z16;
                    j6.w wVarH2 = e4.dn.H(sVar, 1.0f);
                    if (z16) {
                        bfVar.CD(742595456);
                        bfVar.Z(false);
                        wVarP = sVar;
                    } else {
                        bfVar.CD(742596221);
                        wVarP = k51.c0.P(sVar, bzVar, bfVar, ((iFS >> 24) & 112) | 6);
                        bfVar.Z(false);
                    }
                    g94.r.C(strS, wVarH2.TS(wVarP), null, null, bVar2, z22, bfVar, (iGB << 9) & 57344, 12);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1545966944);
                    g35.h hVarJ = cd1Var.J();
                    if (cd1Var.G()) {
                        hVarJ = null;
                    }
                    if (hVarJ == null) {
                        z17 = cd1Var.N();
                    }
                    if (!cd1Var.Q()) {
                        z18 = z17;
                    }
                    if (cd1Var.N()) {
                        bfVar.CD(742611919);
                        g35.h hVarJ2 = cd1Var.J();
                        int i39 = R.string._0_resource_name_obfuscated_res_0x7f140870;
                        if (hVarJ2 != null) {
                            i39 = hVarJ2.B;
                        }
                        strQ2 = g35.f.S(i39, bfVar);
                        bfVar.Z(false);
                    } else if (hVarJ != null) {
                        bfVar.CD(742614422);
                        strQ2 = g35.f.S(hVarJ.B, bfVar);
                        bfVar.Z(false);
                    } else {
                        j18.vr vrVarL = cd1Var.L();
                        if (vrVarL == null || !vrVarL.F || cd1Var.Q() || !(cd1Var.G() || z8)) {
                            bfVar.CD(1546446885);
                            bfVar.Z(false);
                            strQ2 = null;
                        } else {
                            strQ2 = d37.b5.Q(bfVar, 742619275, R.string._0_resource_name_obfuscated_res_0x7f140867, bfVar, false);
                        }
                    }
                    if (!cd1Var.G()) {
                        z19 = ((Boolean) c6Var2.getValue()).booleanValue();
                    }
                    j18.vr vrVarL2 = cd1Var.L();
                    boolean z23 = (vrVarL2 != null ? vrVarL2.C : null) == dh8.CG;
                    String strC = cd1Var.D.G().C();
                    if (strC.length() == 0) {
                        strC = null;
                    }
                    boolean zR = cd1Var.R();
                    boolean z24 = !z16;
                    if (z8) {
                        z20 = z17 ? false : true;
                    }
                    boolean z25 = !z18;
                    if (z16) {
                        bfVar.CD(742650176);
                        bfVar.Z(false);
                        wVarL = sVar;
                    } else {
                        bfVar.CD(742649108);
                        wVarL = k51.c0.L(sVar, bzVar, bfVar, ((iFS >> 24) & 112) | 6);
                        bfVar.Z(false);
                    }
                    if (strQ2 != null) {
                        bfVar.CD(742657131);
                        wVarC = n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, bfVar.L(strQ2), new f34.bk(strQ2, (byte) 15)));
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(742658912);
                        bfVar.Z(false);
                        wVarC = sVar;
                    }
                    BQ(z19, z23, strC, zR, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var) | bfVar.L(c6Var2) | g51.r.D(iFS, 4), new p69.b() { // from class: f36.g6
                        /* JADX WARN: Code duplicated, block: B:19:0x0057  */
                        @Override // p69.b
                        public final Object invoke() {
                            List list;
                            Object next;
                            dh3 dh3Var;
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            h9.c6 c6Var8 = c6Var2;
                            h9.c6 c6Var9 = c6Var;
                            switch (b44) {
                                case 0:
                                    c6Var9.setValue(null);
                                    c6Var8.setValue(Boolean.FALSE);
                                    cd1 cd1Var2 = cd1Var;
                                    if (cd1Var2.G()) {
                                        f19.ds dsVar = new f19.ds(c6Var9, (byte) 18);
                                        j18.vr vrVarL3 = cd1Var2.L();
                                        String str2 = null;
                                        if (vrVarL3 != null && (list = vrVarL3.B) != null) {
                                            Iterator it3 = list.iterator();
                                            do {
                                                next = null;
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                }
                                                dh3Var = (dh3) next;
                                                if (dh3Var != null) {
                                                    str2 = dh3Var.B;
                                                }
                                            } while (((dh3) next).C != dh5.CG);
                                            dh3Var = (dh3) next;
                                            if (dh3Var != null) {
                                                str2 = dh3Var.B;
                                            }
                                        }
                                        if (str2 != null) {
                                            k32.f5 f5Var = (k32.f5) cd1Var2.H.invoke();
                                            String str3 = f5Var != null ? f5Var.B : null;
                                            if (str3 == null) {
                                                dsVar.invoke(cd2.B);
                                            } else if (!cd1Var2.R()) {
                                                cd1Var2.X(true);
                                                p90.b9.BF(cd1Var2.B, null, 0, new d39.b2(cd1Var2, str3, dsVar, str2, (byte) 19), 3);
                                            }
                                        } else {
                                            dsVar.invoke(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14086c), null, null, null, 0, 30));
                                        }
                                    }
                                    break;
                                default:
                                    cd1Var.C(new d55.mx(c6Var9, c6Var8, (byte) 20));
                                    break;
                            }
                            return b2Var;
                        }
                    }), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var2) | bfVar.L(c6Var) | g51.r.D(iFS, 4) | bfVar.N(kVar2), new f31.k0((Object) cd1Var, (Object) kVar2, (Object) c6Var, (Object) c6Var2, (byte) 6)), null, z24, z20, z25, z6Var, wVarL, wVarC, bfVar, 0, (iFS >> 21) & 14, 64);
                    if (strQ2 != null) {
                        bfVar.CD(742687416);
                        String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14086b, bfVar);
                        if (!cd1Var.N()) {
                            strS2 = null;
                        }
                        BD(strQ2, strS2, bfVar, 0);
                    } else {
                        bfVar.CD(1548596426);
                    }
                    bfVar.Z(false);
                    if (kVar2 == null || cd1Var.G() || !z8 || z17) {
                        bfVar.CD(1548720426);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(742695167);
                        d98.fq.W(0, (i9.d) kVar2.CG, bfVar, false);
                    }
                    boolean z26 = ((k42.t) c6Var.getValue()) != null;
                    i9.d dVarG = i9.k.G(-455935332, new d37.l4(c6Var, (byte) 4), bfVar);
                    e4.b7 b7Var = e4.b7.B;
                    d2.r.L(b7Var, z26, null, null, null, null, dVarG, bfVar, 1572870, 30);
                    String strS3 = g35.f.S(fVar.CK, bfVar);
                    String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140887, bfVar);
                    if (cd1Var.Q()) {
                        bfVar.CD(742741275);
                        j18.vr vrVarL3 = cd1Var.L();
                        boolean zH = p70.q.H(vrVarL3 != null ? vrVarL3.H : null, "computer_attached_unshareable");
                        int i100 = R.string._0_resource_name_obfuscated_res_0x7f140869;
                        if (zH) {
                            i100 = R.string._0_resource_name_obfuscated_res_0x7f14086a;
                        }
                        strS4 = g35.f.S(i100, bfVar);
                        bfVar.Z(false);
                    } else if (z17) {
                        bfVar.CD(1550317669);
                        bfVar.Z(false);
                        strS4 = null;
                    } else {
                        j18.vr vrVarL4 = cd1Var.L();
                        dh1 dh1Var = vrVarL4 != null ? vrVarL4.D : null;
                        dh1 dh1Var2 = dh1.CG;
                        if (dh1Var == dh1Var2 && ((Boolean) cjVar2.getValue()).booleanValue()) {
                            bfVar.CD(742749963);
                            strS4 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140888, new Object[]{strS4, strS3}, bfVar);
                            bfVar.Z(false);
                        } else {
                            j18.vr vrVarL5 = cd1Var.L();
                            if ((vrVarL5 != null ? vrVarL5.D : null) == dh1Var2) {
                                bfVar.CD(742755596);
                                bfVar.Z(false);
                            } else if (cc4Var.F() && ((Boolean) cjVar2.getValue()).booleanValue()) {
                                bfVar.CD(742758875);
                                strS4 = g35.f.S(fVar.CL, bfVar);
                                bfVar.Z(false);
                            } else if (cc4Var.F()) {
                                bfVar.CD(742761858);
                                strS4 = g35.f.S(fVar.CJ, bfVar);
                                bfVar.Z(false);
                            } else if (((Boolean) cjVar2.getValue()).booleanValue()) {
                                bfVar.CD(742764870);
                                bfVar.Z(false);
                                strS4 = strS3;
                            } else {
                                bfVar.CD(1550924773);
                                bfVar.Z(false);
                                strS4 = null;
                            }
                        }
                    }
                    d2.r.L(b7Var, strS4 != null, null, null, null, null, i9.k.G(869342277, new d51.bx(strS4, (byte) 29), bfVar), bfVar, 1572870, 30);
                    final byte b44 = 1;
                    if (kVar2 == null || !((Boolean) c6Var2.getValue()).booleanValue() || !z8 || cd1Var.G() || cd1Var.R()) {
                        bfVar.CD(1552352138);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1551714034);
                        BL(kVar2, z24, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var2), new f31.fd(c6Var2, (byte) 29)), (p69.b) g51.r.C(bfVar, g51.r.D(iFS, 4) | bfVar.L(c6Var) | bfVar.L(c6Var2), new p69.b() { // from class: f36.g6
                            /* JADX WARN: Code duplicated, block: B:19:0x0057  */
                            @Override // p69.b
                            public final Object invoke() {
                                List list;
                                Object next;
                                dh3 dh3Var;
                                byte b410 = b44;
                                p51.b2 b2Var = p51.b2.B;
                                h9.c6 c6Var8 = c6Var2;
                                h9.c6 c6Var9 = c6Var;
                                switch (b410) {
                                    case 0:
                                        c6Var9.setValue(null);
                                        c6Var8.setValue(Boolean.FALSE);
                                        cd1 cd1Var2 = cd1Var;
                                        if (cd1Var2.G()) {
                                            f19.ds dsVar = new f19.ds(c6Var9, (byte) 18);
                                            j18.vr vrVarL6 = cd1Var2.L();
                                            String str2 = null;
                                            if (vrVarL6 != null && (list = vrVarL6.B) != null) {
                                                Iterator it3 = list.iterator();
                                                do {
                                                    next = null;
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                    }
                                                    dh3Var = (dh3) next;
                                                    if (dh3Var != null) {
                                                        str2 = dh3Var.B;
                                                    }
                                                } while (((dh3) next).C != dh5.CG);
                                                dh3Var = (dh3) next;
                                                if (dh3Var != null) {
                                                    str2 = dh3Var.B;
                                                }
                                            }
                                            if (str2 != null) {
                                                k32.f5 f5Var = (k32.f5) cd1Var2.H.invoke();
                                                String str3 = f5Var != null ? f5Var.B : null;
                                                if (str3 == null) {
                                                    dsVar.invoke(cd2.B);
                                                } else if (!cd1Var2.R()) {
                                                    cd1Var2.X(true);
                                                    p90.b9.BF(cd1Var2.B, null, 0, new d39.b2(cd1Var2, str3, dsVar, str2, (byte) 19), 3);
                                                }
                                            } else {
                                                dsVar.invoke(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14086c), null, null, null, 0, 30));
                                            }
                                        }
                                        break;
                                    default:
                                        cd1Var.C(new d55.mx(c6Var9, c6Var8, (byte) 20));
                                        break;
                                }
                                return b2Var;
                            }
                        }), bfVar, 0);
                        bfVar.Z(false);
                    }
                    p69.b bVar5 = (p69.b) g51.r.C(bfVar, g51.r.D(iFS, 131076), new p69.b() { // from class: f36.g5
                        @Override // p69.b
                        public final Object invoke() {
                            String str2;
                            byte b410 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            p69.j jVar3 = jVar;
                            cd1 cd1Var2 = cd1Var;
                            switch (b410) {
                                case 0:
                                    d61 d61VarK = cd1Var2.K();
                                    String strH = d61VarK != null ? d61VarK.B : cd1Var2.H();
                                    str2 = strH != null ? strH : "";
                                    jVar3.invoke(str2, Boolean.valueOf(!str2.equals(cd1Var2.H())));
                                    break;
                                default:
                                    d61 d61VarK2 = cd1Var2.K();
                                    String strH2 = d61VarK2 != null ? d61VarK2.B : cd1Var2.H();
                                    str2 = strH2 != null ? strH2 : "";
                                    jVar3.invoke(str2, Boolean.valueOf(!str2.equals(cd1Var2.H())));
                                    break;
                            }
                            return b2Var;
                        }
                    });
                    if (z6Var != null) {
                        bfVar.CD(1552609562);
                        if (!z16) {
                            z21 = cd1Var.Q() ? false : true;
                        }
                        z6Var.B(z21, cd1Var.R(), bVar5, bfVar, (iFS >> 12) & 7168);
                        bfVar.Z(false);
                    } else if (cd1Var.Q()) {
                        bfVar.CD(1553058442);
                        bfVar.Z(false);
                    } else {
                        d61 d61VarK = cd1Var.K();
                        if ((d61VarK != null ? d61VarK.B : cd1Var.H()) != null) {
                            d54.ss.S(16.0f, 1552844139, bfVar, bfVar, sVar);
                            String strM2 = cd1Var.M();
                            BM(0, 4, bfVar, null, strM2 != null ? strM2 : "", bVar5, z24);
                            bfVar.Z(false);
                        } else {
                            bfVar.CD(1553058442);
                            bfVar.Z(false);
                        }
                    }
                    bfVar.Z(false);
                }
                bfVar.Z(true);
                bfVar.Z(false);
                if (z16) {
                    bfVar.CD(-865776436);
                    h02.m.B(e4.b3.B.B(sVar, j6.c.CK), h02.s.CN, 0L, false, false, bfVar, 48, 28);
                } else {
                    bfVar.CD(-865688985);
                }
                bfVar.Z(false);
                bfVar.Z(true);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dc(cd1Var, cc4Var, z, z8, b1Var, jVar, bVar, z6Var, fVar, bzVar, z10, bVar2, bVar3, i, i24);
        }
    }

    public static final void BP(String str, String str2, g98.d dVar, boolean z, boolean z8, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        long jD;
        h0.gx gxVarB9;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2120384374);
        int iDM = g51.d.DM(bfVar, wVar, i, 0, g51.d.GM(bfVar, bVar, i, g51.d.CC(bfVar, z8, i, g51.d.BV(bfVar, z, i, g51.d.BB(bfVar, dVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))))));
        if (g51.d.JD(bfVar, iDM)) {
            boolean zB = j93.cq.B(bfVar);
            j6.w wVarD = k0.l.D(e4.dn.H(wVar, 1.0f), f3.n.C(12.0f));
            if (!z) {
                bfVar.CD(-1874869169);
                j93.b3 b3Var = j93.b4.B;
                jD = j93.b4.B(bfVar).N;
                bfVar.Z(false);
            } else if (zB) {
                bfVar.CD(-1874866958);
                j93.b3 b3Var2 = j93.b4.B;
                jD = j93.b4.B(bfVar).B.C0();
                bfVar.Z(false);
            } else {
                bfVar.CD(-1874864580);
                j93.b3 b3Var3 = j93.b4.B;
                jD = k3.b1.D(j93.b4.B(bfVar).F, 0.1f);
                bfVar.Z(false);
            }
            g51.h.B(bfVar, e4.q.B6(k56.cr.C1(k51.cx.D(d5.t.K(wVarD, j93.bh.G(jD, bfVar), k3.k.C), f3.n.C(12.0f), null, false, false, bfVar, 0, 14), z, z8, new n1.r(3), null, bVar, 8), 16.0f), e4.dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
            g98.j.D(dVar, null, null, g98.l.CJ, j93.b4.B(bfVar).B.BQ(), bfVar, ((iDM >> 6) & 14) | 3120, 4);
            j6.s sVar = j6.s.CF;
            e4.q.F(e4.dn.B2(sVar, 12.0f), bfVar);
            g51.h.B(bfVar, new e4.cj(1.0f, true), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            h0.kt.C(str, null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, iDM & 14, 0, 131066);
            if (str2 != null) {
                bfVar.CD(354749747);
                h0.kt.C(str2, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, (iDM >> 3) & 14, 0, 131066);
                bfVar.Z(false);
            } else {
                bfVar.CD(354947186);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            e4.q.F(e4.dn.B2(sVar, 12.0f), bfVar);
            if (zB) {
                bfVar.CD(-700037738);
                float f = h13.q.B;
                gxVarB9 = h13.q.N(0L, bfVar, 1);
                bfVar.Z(false);
            } else {
                bfVar.CD(-699951713);
                gxVarB9 = h0.bt.B9(j93.b4.B(bfVar).F, j93.b4.B(bfVar).B.BQ(), k3.b1.D(j93.b4.B(bfVar).F, 0.5f), j93.bh.BG(j93.b4.B(bfVar).B.BQ(), 0.5f), bfVar);
                bfVar.Z(false);
            }
            h0.bt.P(z, null, z8, gxVarB9, bfVar, ((iDM >> 9) & 14) | 48 | ((iDM >> 3) & 7168), 36);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.cc(str, (Object) str2, (Object) dVar, z, z8, (p51.d) bVar, wVar, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e4  */
    public static final void BQ(final boolean z, final boolean z8, final String str, final boolean z10, final p69.b bVar, final p69.b bVar2, final j6.w wVar, final boolean z11, final boolean z12, final boolean z13, final z6 z6Var, final j6.w wVar2, final j6.w wVar3, h9.m mVar, final int i, final int i24, final int i39) {
        int i100;
        boolean z14;
        boolean z15;
        String strT;
        boolean z16;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1004466600);
        int iG4 = g51.d.G4(bfVar, z13, i, i39, g51.d.FN(bfVar, z12, i, i39, g51.d.F5(bfVar, z11, i, i39, g51.d.DM(bfVar, wVar, i, i39, g51.d.GM(bfVar, bVar2, i, g51.d.GJ(bfVar, bVar, i, g51.d.BV(bfVar, z10, i, g51.d.BB(bfVar, str, i, g51.d.W(bfVar, z8, i, g51.d.G(bfVar, z, i, i))))))))));
        int i101 = i39 & 1024;
        if (i101 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 = i24 | (bfVar.L(z6Var) ? 4 : 2);
            }
        }
        int i102 = i39 & 2048;
        if (i102 != 0) {
            i100 |= 48;
        } else if ((i24 & 48) == 0) {
            i100 |= bfVar.L(wVar2) ? 32 : 16;
        }
        int i103 = i39 & 4096;
        if (i103 != 0) {
            i100 |= 384;
        } else if ((i24 & 384) == 0) {
            i100 |= bfVar.L(wVar3) ? 256 : 128;
        }
        if ((306783379 & iG4) == 306783378) {
            z14 = (i100 & 147) != 146;
        }
        if (bfVar.C1(z14, iG4 & 1)) {
            if ((i39 & 256) != 0) {
                z12 = true;
            }
            if ((i39 & 512) != 0) {
                z13 = true;
            }
            if (i101 != 0) {
                z6Var = null;
            }
            wVar = j6.s.CF;
            if (i102 != 0) {
                wVar2 = wVar;
            }
            if (i103 != 0) {
                wVar3 = wVar;
            }
            if (z6Var != null) {
                bfVar.CD(1028048818);
                int i104 = iG4 >> 9;
                int i105 = (iG4 & 8190) | (57344 & i104) | (i104 & 458752);
                int i106 = i100 << 15;
                int i107 = i105 | (3670016 & i106) | (i106 & 29360128);
                int i108 = iG4 << 12;
                z6Var.C(z, z8, str, z10, z11, z12, wVar2, wVar3, bVar, bVar2, bfVar, i107 | (234881024 & i108) | (i108 & 1879048192), i100 & 14);
                bfVar.Z(false);
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new g7(z, z8, str, z10, bVar, bVar2, z11, z12, z13, z6Var, wVar2, wVar3, i, i24, i39);
                    return;
                }
                return;
            }
            bfVar.CD(1028241018);
            bfVar.Z(false);
            g51.h.B(bfVar, f2.d.D(e4.dn.H(wVar, 1.0f)), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140882, bfVar);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14086e, bfVar);
            g98.c cVar = g98.d.F;
            g98.d dVar = cVar.GP;
            boolean z17 = !z;
            if (z11) {
                z15 = z10 ? false : true;
            }
            j6.w wVar4 = wVar2;
            if (z) {
                wVar4 = wVar;
            }
            BP(strS, strS2, dVar, z17, z15, bVar, wVar4, bfVar, (iG4 << 3) & 458752);
            e4.q.F(e4.dn.K(wVar, 8.0f), bfVar);
            k56.hd hdVarB = k56.hf.B(bfVar);
            int i109 = R.string._0_resource_name_obfuscated_res_0x7f140883;
            if (z8) {
                i109 = R.string._0_resource_name_obfuscated_res_0x7f140884;
            }
            String strS3 = g35.f.S(i109, bfVar);
            if (!z13) {
                bfVar.CD(1189099391);
                bfVar.Z(false);
                strT = null;
            } else if (!z8) {
                strT = d37.b5.Q(bfVar, 1285285205, R.string._0_resource_name_obfuscated_res_0x7f14086f, bfVar, false);
            } else if (str == null) {
                strT = d37.b5.Q(bfVar, 1285288412, R.string._0_resource_name_obfuscated_res_0x7f140877, bfVar, false);
            } else {
                bfVar.CD(1285291209);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140876, new Object[]{str}, bfVar);
                bfVar.Z(false);
            }
            g98.d dVar2 = z8 ? cVar.HD : cVar.FN;
            if (!z11 || z10) {
                z16 = false;
            } else {
                z16 = true;
                if (!z && !z12) {
                    z16 = false;
                }
            }
            p69.b bVarC = hdVarB.C(z ? 0 : 3, bVar2, bfVar, ((iG4 >> 12) & 112) | 512);
            j6.w wVarTS = hdVarB.N.TS(wVar3);
            j6.w wVar5 = wVar2;
            if (!z) {
                wVar5 = wVar;
            }
            BP(strS3, strT, dVar2, z, z16, bVarC, wVarTS.TS(wVar5), bfVar, (iG4 << 9) & 7168);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            ctVarB6.F = new p69.j() { // from class: f36.g8
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    fw.BQ(z, z8, str, z10, bVar, bVar2, wVar, z11, z12, z13, z6Var, wVar2, wVar3, (h9.m) obj, iC2, iC3, i39);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void BR(j6.w wVar, String str, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(950795591);
        int iB5 = g51.d.B5(bfVar, wVar, i, 2, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            wVar = j6.s.CF;
            j6.w wVarH = e4.dn.H(wVar, 1.0f);
            j93.b3 b3Var = j93.b4.B;
            g51.h.B(bfVar, e4.q.B6(d5.t.K(wVarH, k3.b1.D(j93.b4.B(bfVar).Q, 0.15f), f3.n.C(12.0f)), 16.0f), e4.dc.B(e4.q.B, j6.c.JX, bfVar, 48));
            g98.j.D(g98.b3.F(g98.d.F.L4, true), null, null, g98.l.CJ, j93.b4.B(bfVar).Q, bfVar, 3120, 4);
            e4.q.F(e4.dn.B2(wVar, 12.0f), bfVar);
            h0.kt.C(str, null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, iB5 & 14, 0, 131066);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.cf(str, wVar, i, (byte) 21);
        }
    }

    public static final void BS(String str, String str2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1178958918);
        int iV = g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iV)) {
            p69.g gVar = (p69.g) g51.r.C(bfVar, false, new f34.k3((byte) 27));
            j6.s sVar = j6.s.CF;
            j6.w wVarC = n1.x.C(sVar, false, gVar);
            g51.h.B(bfVar, sVar, e4.b5.B(e4.q.D, j6.c.K2, bfVar, 48));
            if (str != null) {
                bfVar.CD(1597772112);
                j93.b3 b3Var = j93.b4.B;
                h0.kt.C(str, wVarC, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, j93.b4.D(bfVar).W.B.P, bfVar, iV & 14, 24960, 110584);
                bfVar.Z(false);
            } else {
                bfVar.CD(1598060722);
                bfVar.Z(false);
            }
            if (str2 != null) {
                bfVar.CD(1598118506);
                j93.b3 b3Var2 = j93.b4.B;
                n4.bs bsVar = j93.b4.D(bfVar).W.B.R;
                long j = j93.b4.B(bfVar).D4;
                if (str != null) {
                    wVarC = sVar;
                }
                h0.kt.C(str2, wVarC, j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bsVar, bfVar, (iV >> 3) & 14, 24960, 110584);
                bfVar.Z(false);
            } else {
                bfVar.CD(1598443634);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.c5((byte) 7, i, str, str2);
        }
    }

    public static final String BT(j18.m3 m3Var, h9.m mVar) {
        if (m3Var instanceof j18.m1) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(61708955);
            int i = ((j18.m1) m3Var).B;
            String strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120041, i, new Object[]{bb8.BG(i, false)}, bfVar);
            bfVar.Z(false);
            return strP;
        }
        if (!(m3Var instanceof j18.m0)) {
            if (!m3Var.equals(j18.m2.CH)) {
                throw d37.b5.W(61707481, false, (h9.bf) mVar);
            }
            h9.bf bfVar2 = (h9.bf) mVar;
            return d37.b5.Q(bfVar2, 61721770, R.string._0_resource_name_obfuscated_res_0x7f140432, bfVar2, false);
        }
        h9.bf bfVar3 = (h9.bf) mVar;
        bfVar3.CD(61715674);
        int i24 = ((j18.m0) m3Var).B;
        String strP2 = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120040, i24, new Object[]{bb8.BG(i24, false)}, bfVar3);
        bfVar3.Z(false);
        return strP2;
    }

    public static final g35.h BV(j18.b01 b01Var, boolean z, f44.f3 f3Var) {
        String str = b01Var.KR;
        String str2 = b01Var.KP;
        if (!z) {
            g35.h hVar = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14078a);
            if (p70.q.H(str2, "oauth_org_not_allowed")) {
                return hVar;
            }
            return null;
        }
        if (p70.q.H(str, "claude_code_version_too_old")) {
            int iOrdinal = f3Var.ordinal();
            int i = R.string._0_resource_name_obfuscated_res_0x7f1403e6;
            if (iOrdinal != 1) {
                i = R.string._0_resource_name_obfuscated_res_0x7f140658;
            }
            return new g35.h(i);
        }
        if (!p70.q.H(str2, "authentication_failed") || p70.q.H(str, "request_forbidden") || f3Var.ordinal() == 1) {
            return null;
        }
        return new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1403e5);
    }

    public static final int BW(f44.f3 f3Var) {
        return f3Var.ordinal() != 1 ? R.string._0_resource_name_obfuscated_res_0x7f1407d9 : R.string._0_resource_name_obfuscated_res_0x7f1408ca;
    }

    public static final int BX(f44.f3 f3Var) {
        int iOrdinal = f3Var.ordinal();
        return (iOrdinal == 0 || iOrdinal == 1) ? R.string._0_resource_name_obfuscated_res_0x7f1417c9 : R.string._0_resource_name_obfuscated_res_0x7f140be1;
    }

    public static final int BZ(f33.b40 b40Var) {
        int i = b40Var.JZ;
        int iX = d2.fn.X(b40Var.JX);
        if (iX == 0) {
            return R.string._0_resource_name_obfuscated_res_0x7f140ed2;
        }
        if (iX != 1) {
            if (iX != 2) {
                return i == 1 ? R.string._0_resource_name_obfuscated_res_0x7f140eed : R.string._0_resource_name_obfuscated_res_0x7f140eee;
            }
            return i == 1 ? R.string._0_resource_name_obfuscated_res_0x7f140eea : R.string._0_resource_name_obfuscated_res_0x7f140ee9;
        }
        int iX2 = d2.fn.X(i);
        if (iX2 != 0) {
            return iX2 != 1 ? R.string._0_resource_name_obfuscated_res_0x7f140df0 : R.string._0_resource_name_obfuscated_res_0x7f140def;
        }
        return R.string._0_resource_name_obfuscated_res_0x7f140df1;
    }

    public static final void C(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1271244634);
        int iP = g51.d.P(bfVar, wVar, i, 0, i);
        if (g51.d.J9(bfVar, iP)) {
            BC(g98.d.F.BZ, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140a5e, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403b9, bfVar), null, true, wVar, 0L, null, bfVar, ((iP << 15) & 458752) | 27648, 192);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cs6(wVar, i, (byte) 12);
        }
    }

    public static final int C0(f33.b40 b40Var) {
        int iX = d2.fn.X(b40Var.JX);
        if (iX == 0) {
            return R.string._0_resource_name_obfuscated_res_0x7f140ed3;
        }
        if (iX == 1) {
            return R.string._0_resource_name_obfuscated_res_0x7f140df2;
        }
        if (iX != 2) {
            return b40Var.JZ == 1 ? R.string._0_resource_name_obfuscated_res_0x7f140ef0 : R.string._0_resource_name_obfuscated_res_0x7f140ef1;
        }
        return R.string._0_resource_name_obfuscated_res_0x7f140eeb;
    }

    public static final int C1(f44.f3 f3Var) {
        int iOrdinal = f3Var.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? R.string._0_resource_name_obfuscated_res_0x7f140753 : R.string._0_resource_name_obfuscated_res_0x7f140754;
        }
        return R.string._0_resource_name_obfuscated_res_0x7f140752;
    }

    public static final k42.g C2(f44.f3 f3Var) {
        int iOrdinal = f3Var.ordinal();
        int i = R.string._0_resource_name_obfuscated_res_0x7f140838;
        if (iOrdinal != 0) {
            i = R.string._0_resource_name_obfuscated_res_0x7f1408d5;
            if (iOrdinal != 1) {
                i = R.string._0_resource_name_obfuscated_res_0x7f14073d;
            }
        }
        return new k42.g(new g35.h(i), k42.p.CG, null, null, 0, 28);
    }

    public static final boolean C3(h9.m mVar) {
        return ((o6.d) ((h9.bf) mVar).Q(m4.cm.H)).D7() > 1.3f;
    }

    public static final int C4(f44.f3 f3Var) {
        int iOrdinal = f3Var.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? R.string._0_resource_name_obfuscated_res_0x7f142733 : R.string._0_resource_name_obfuscated_res_0x7f142732;
        }
        return R.string._0_resource_name_obfuscated_res_0x7f142731;
    }

    public static final j6.w C5(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-633710457);
        j93.b3 b3Var = j93.b4.B;
        j93.x xVarB = j93.b4.B(bfVar);
        j6.w wVarC = g87.f.C(wVar, null, false, xVarB.B.B3(), xVarB.D1 ? xVarB.DH : 0L, 0.0f, bfVar, (i & 14) | 384, 17);
        bfVar.Z(false);
        return wVarC;
    }

    public static final gl C6(gj gjVar, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-103364616);
        com.anthropic.claude.code.remote.state.b bVar = (com.anthropic.claude.code.remote.state.b) g17.b.C(com.anthropic.claude.code.remote.state.b.class, bfVar);
        k64.n nVar = (k64.n) g17.b.C(k64.n.class, bfVar);
        g21.k kVar = (g21.k) g17.b.C(g21.k.class, bfVar);
        if (bVar.C == null || gjVar == null) {
            bfVar.Z(false);
            return null;
        }
        boolean zL = bfVar.L(kVar);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            objBV = new tj(kVar);
            bfVar.CQ(objBV);
        }
        tj tjVar = (tj) objBV;
        h9.j.L(bfVar, tjVar, (p69.j) g51.r.C(bfVar, bfVar.N(tjVar), new f19.d8(tjVar, (byte) 9)));
        g21.k kVar2 = tjVar.B;
        gr.C.getClass();
        if (!g21.p.N(kVar2, gr.J())) {
            bfVar.Z(false);
            return null;
        }
        h34.kt ktVar = (h34.kt) g17.b.C(h34.kt.class, bfVar);
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = h9.j.B0(bfVar);
            bfVar.CQ(objBV2);
        }
        p90.b8 b8Var = (p90.b8) objBV2;
        boolean zL2 = bfVar.L(b8Var) | bfVar.L(gjVar) | bfVar.L(bVar) | bfVar.L(ktVar) | bfVar.L(nVar);
        Object objBV3 = bfVar.BV();
        if (zL2 || objBV3 == bsVar) {
            objBV3 = new gl(gjVar, new f19.q((Object) b8Var, (Object) nVar, (Object) bVar, (Object) ktVar, (byte) 19));
            bfVar.CQ(objBV3);
        }
        gl glVar = (gl) objBV3;
        bfVar.Z(false);
        return glVar;
    }

    public static final gv C7(f16.p6 p6Var, boolean z, p69.b bVar, h9.m mVar) {
        boolean zL = ((h9.bf) mVar).L(p6Var);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new gt(new f16.tx(p6Var, (byte) 29), new gw(p6Var, (byte) 0), new gw(p6Var, (byte) 1), new f34.k6(1, p6Var, null, "", "d541345f7f1d", 0, (byte) 9), new gw(p6Var, (byte) 2));
            bfVar.CQ(objBV);
        }
        return hn.M((gt) objBV, "code_remote", z, bVar, bfVar, 48);
    }

    public static final h9.dq C8(f16.p6 p6Var, p69.b bVar, h9.m mVar) {
        if (p6Var.BB1()) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(968150210);
            h9.dq dqVar = (h9.dq) bVar.invoke();
            if (dqVar == null) {
                bfVar.CD(-52114561);
                bfVar.Z(false);
            } else {
                bfVar.CD(-52114560);
                h9.j.P(p6Var, dqVar, (p69.j) g51.r.C(bfVar, bfVar.L(dqVar) | bfVar.L(p6Var), new f34.fw((Object) p6Var, (Object) dqVar, (byte) 19)), bfVar);
                bfVar.Z(false);
            }
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(-51785712);
            bfVar2.Z(false);
        }
        boolean zL = ((h9.bf) mVar).L(p6Var);
        h9.bf bfVar3 = (h9.bf) mVar;
        Object objBV = bfVar3.BV();
        if (zL || objBV == h9.l.B) {
            objBV = h9.dl.C(new f16.lc(p6Var, bVar, (byte) 10));
            bfVar3.CQ(objBV);
        }
        return (h9.dq) objBV;
    }

    public static final j6.w C9(h9.bf bfVar) {
        j6.w wVarB8 = e4.q.B8(j6.s.CF, 0.0f, 6.0f, 1);
        bfVar.CD(1488463802);
        j93.b3 b3Var = j93.b4.B;
        j93.b7 b7Var = j93.b4.D(bfVar).W.B;
        float fB = j93.d9.B(b7Var.N, bfVar) + j93.d9.B(b7Var.K, bfVar) + 0.0f;
        bfVar.Z(false);
        return e4.dn.M(wVarB8, fB, 0.0f, 2);
    }

    public static final void D(int i, f16.bg2 bg2Var, boolean z, p69.g gVar, j6.w wVar, h9.m mVar, int i24) {
        String strT;
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(897125231);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.J(d2.fn.X(i)) ? 4 : 2) | i24;
        }
        byte b = 0;
        int iCN = g51.d.CN(bfVar, wVar, i24, 0, g51.d.GF(bfVar, gVar, i24, g51.d.BC(bfVar, z, i24, g51.d.V(bfVar, bg2Var, i24, i39))));
        if (g51.d.J8(bfVar, iCN)) {
            g98.d dVarF = g98.b3.F(g98.d.F.L4, true);
            j93.b3 b3Var = j93.b4.B;
            long jM = j93.b4.B(bfVar).B.M();
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403ea, bfVar);
            if (bg2Var == null) {
                bfVar.CD(-1323304748);
                bfVar.Z(false);
                strT = null;
            } else {
                bfVar.CD(-1323304747);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1403eb, new Object[]{f16.xl.B0(bg2Var.JX, bfVar)}, bfVar);
                bfVar.Z(false);
            }
            if (strT == null) {
                bfVar.CD(-1151062837);
                int iX = d2.fn.X(i);
                int i100 = R.string._0_resource_name_obfuscated_res_0x7f1403e7;
                if (iX != 0) {
                    i100 = R.string._0_resource_name_obfuscated_res_0x7f1403e9;
                    if (iX != 1) {
                        i100 = R.string._0_resource_name_obfuscated_res_0x7f1403e8;
                    }
                }
                strT = g35.f.S(i100, bfVar);
            } else {
                bfVar.CD(-1151066030);
            }
            bfVar.Z(false);
            if (bg2Var == null) {
                bfVar.CD(-1323148291);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(-1323148290);
                dVarG = i9.k.G(-896559929, new gb(bg2Var, z, gVar, b), bfVar);
                bfVar.Z(false);
            }
            BC(dVarF, strS, strT, dVarG, true, wVar, jM, null, bfVar, ((iCN << 3) & 458752) | 24576, 128);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.cd((byte) 8, i, i24, wVar, (Object) bg2Var, (p51.d) gVar, z);
        }
    }

    public static final void F(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-977564052);
        int iP = g51.d.P(bfVar, wVar, i, 0, i);
        if (g51.d.J9(bfVar, iP)) {
            g98.d dVarF = g98.b3.F(g98.d.F.L4, true);
            j93.b3 b3Var = j93.b4.B;
            BC(dVarF, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1407f4, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1407f5, bfVar), null, false, wVar, j93.b4.B(bfVar).B.M(), null, bfVar, ((iP << 15) & 458752) | 27648, 128);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cs6(wVar, i, (byte) 11);
        }
    }

    public static final void G(d60 d60Var, boolean z, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-883324517);
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.G5(bfVar, d60Var, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            boolean zB41 = d60Var.B41(z);
            g98.d dVar = g98.d.F.L5;
            j93.b3 b3Var = j93.b4.B;
            long jM = j93.b4.B(bfVar).B.M();
            int i24 = iC5 & 14;
            String strC = t8.C(d60Var, zB41, bfVar, i24);
            String strD = t8.D(d60Var, zB41, new c9((byte) 4), bfVar, i24);
            if (zB41) {
                bfVar.CD(144424649);
                dVarG = i9.k.G(-1807674848, new e88.c(bVar, (byte) 25), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(144583307);
                bfVar.Z(false);
                dVarG = null;
            }
            BC(dVar, strC, strD, dVarG, false, wVar, jM, null, bfVar, ((iC5 << 6) & 458752) | 24576, 128);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f16.d3((Object) d60Var, z, (Object) bVar, (Object) wVar, i, (byte) 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:77:0x0208  */
    /* JADX WARN: Code duplicated, block: B:84:0x022e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0241  */
    /* JADX WARN: Code duplicated, block: B:98:0x026a  */
    public static final void H(bk8 bk8Var, String str, String str2, c70.pr prVar, p69.j jVar, p69.b bVar, e4.cz czVar, j6.w wVar, p69.g gVar, List list, gl glVar, qg qgVar, p69.j jVar2, h9.m mVar, int i, int i24) {
        boolean z;
        boolean z8;
        Object obj;
        boolean z10;
        boolean z11;
        boolean z12;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(783675202);
        int iBB = g51.d.BB(bfVar, str2, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, bk8Var, i, i)));
        if ((i & 3072) == 0) {
            iBB |= bfVar.J(prVar.ordinal()) ? 2048 : 1024;
        }
        byte b = 0;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        int iJ3 = g51.d.J3(bfVar, list, i, 0, g51.d.H0(bfVar, gVar, i, 0, g51.d.F4(bfVar, wVar, i, 0, g51.d.DB(bfVar, czVar, i, g51.d.GM(bfVar, bVar, i, g51.d.GJ(bfVar, jVar, i, iBB))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | ((i24 & 8) == 0 ? bfVar.L(glVar) : bfVar.N(glVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i39 |= (i24 & 64) == 0 ? bfVar.L(qgVar) : bfVar.N(qgVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= (i24 & 512) == 0 ? bfVar.L(jVar2) : bfVar.N(jVar2) ? 256 : 128;
        }
        if ((iJ3 & 306783379) == 306783378) {
            z = (i39 & 147) != 146;
        }
        if (bfVar.C1(z, iJ3 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            bfVar.C8(1492619287, bk8Var);
            f0.d dVarD = f0.bd.D(bk8Var.C, (p69.b) g51.r.C(bfVar, g51.r.D(iJ3, 4), new fl(bk8Var, (byte) 0)), bfVar, 0, 2);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            Object obj2 = objBV;
            if (objBV == bsVar) {
                int size = bk8Var.B.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i100 = 0; i100 < size; i100++) {
                    arrayList.add(new h07.c9());
                }
                bfVar.CQ(arrayList);
                obj2 = arrayList;
            }
            List list2 = (List) obj2;
            Object objBV2 = bfVar.BV();
            Object obj3 = objBV2;
            if (objBV2 == bsVar) {
                p90.b8 b8VarB0 = h9.j.B0(bfVar);
                bfVar.CQ(b8VarB0);
                obj3 = b8VarB0;
            }
            p90.b8 b8Var = (p90.b8) obj3;
            h9.c6 c6VarBS = h9.j.BS(Boolean.valueOf(k26.h.BH(bfVar)), bfVar);
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            h9.c6 c6VarBS2 = h9.j.BS(bVar, bfVar);
            boolean zL = bfVar.L(dVarD);
            Object objBV3 = bfVar.BV();
            Object obj4 = objBV3;
            if (zL || objBV3 == bsVar) {
                rs rsVar = new rs(dVarD, list2, list, new hs(c6VarBS2, (byte) 15), b8Var, new hs(c6VarBS, (byte) 16), dVar);
                bfVar.CQ(rsVar);
                obj4 = rsVar;
            }
            rs rsVar2 = (rs) obj4;
            h9.j.L(bfVar, rsVar2, (p69.j) g51.r.C(bfVar, bfVar.L(rsVar2), new rr(rsVar2, (byte) 1)));
            Object objBV4 = bfVar.BV();
            Object obj5 = objBV4;
            if (objBV4 == bsVar) {
                h9.b3 b3VarC = h9.dl.C(new f31.jg((Object) rsVar2, (Object) list2, (Object) dVarD, (byte) 17));
                bfVar.CQ(b3VarC);
                obj5 = b3VarC;
            }
            h9.dq dqVar = (h9.dq) obj5;
            int i101 = 0;
            Class cls = null;
            int i102 = 0;
            f07.bv.B("picture-viewer", (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(rsVar2), new fc(i101, rsVar2, cls, "", "1a63d0fff7ad", i102, (byte) 2))), bfVar, 6);
            k56.dl.B((p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(rsVar2), new fc(i101, rsVar2, cls, "", "1a63d0fff7ad", i102, (byte) 3))), bfVar, 0);
            boolean zD = g51.r.D(iJ3, 16388);
            int i103 = i39 & 14;
            if (i103 != 4) {
                z8 = false;
                if ((i39 & 8) != 0 && bfVar.L(glVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z16 = z8 | zD;
            Object objBV5 = bfVar.BV();
            if (z16) {
                qf qfVar = new qf(bk8Var, jVar, glVar);
                bfVar.CQ(qfVar);
                obj = qfVar;
            } else {
                obj = objBV5;
                if (objBV5 == bsVar) {
                    qf qfVar2 = new qf(bk8Var, jVar, glVar);
                    bfVar.CQ(qfVar2);
                    obj = qfVar2;
                }
            }
            qf qfVar3 = (qf) obj;
            boolean zD2 = g51.r.D(iJ3, 4) | bfVar.L(dVarD);
            if (i103 != 4) {
                z10 = false;
                if ((i39 & 8) != 0 && bfVar.N(glVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean z17 = zD2 | z10;
            int i104 = i39 & 112;
            if (i104 != 32) {
                z11 = false;
                if ((i39 & 64) != 0 && bfVar.N(qgVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            h9.j.N(glVar, qgVar, dVarD, (p69.j) g51.r.C(bfVar, z11 | z17, new f21.k((Object) bk8Var, (Object) dVarD, (Object) glVar, (Object) qgVar, (byte) 23)), bfVar);
            if (i104 != 32) {
                z12 = false;
                if ((i39 & 64) != 0 && bfVar.N(qgVar)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            boolean z18 = true;
            if ((((i39 & 896) ^ 384) <= 256 || !bfVar.N(jVar2)) && (i39 & 384) != 256) {
                z18 = false;
            }
            h9.j.L(bfVar, qgVar, (p69.j) g51.r.C(bfVar, z18 | z12, new f34.fw((Object) qgVar, (Object) jVar2, (byte) 16)));
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140604, bfVar);
            byte b44 = 15;
            j6.w wVarC = n1.x.C(l8.bd.C(h11.bl.B(e4.dn.F(wVar, 1.0f), (p69.b) g51.r.C(bfVar, bfVar.L(rsVar2), new cb7(rsVar2, b44)), bfVar, 0, 0), p51.b2.B, fj.CH), false, (p69.g) g51.r.C(bfVar, bfVar.L(strS), new f34.bk(strS, (byte) 14)));
            j6.m mVar2 = j6.c.CF;
            g51.h.B(bfVar, wVarC, e4.z.D(mVar2, false));
            j93.b3 b3Var = j93.b4.B;
            long jN = j93.bh.N(j93.b4.B(bfVar));
            j6.s sVar = j6.s.CF;
            e4.z.B(k0.l.G(k3.k.S(e4.dn.F(sVar, 1.0f), (p69.g) g51.r.C(bfVar, bfVar.L(rsVar2), new fq(rsVar2, b))), (p69.g) g51.r.C(bfVar, bfVar.K(jN), new c17.bc_(jN, b44))), bfVar, 0);
            g51.h.B(bfVar, e4.q.B5(e4.dn.F(sVar, 1.0f), czVar), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            g82.db.C(k3.k.S(sVar, (p69.g) g51.r.C(bfVar, bfVar.L(rsVar2), new fq(rsVar2, (byte) 1))), new fr(str, str2, z15 ? 1 : 0), g82.q.D(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412c8, bfVar), null, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(rsVar2), new fc(0, rsVar2, null, "", "1a63d0fff7ad", 0, (byte) 4))), bfVar, 2), new g82.n(new f27.bj(gVar, (Object) bk8Var, (Object) dVarD, (Object) qgVar, (Object) qfVar3, (Object) glVar, (byte) 6), null), 0.0f, null, null, false, 4, null, null, false, false, null, bfVar, 113246208, 0, 32368);
            byte b56 = 1;
            Class cls2 = null;
            int i105 = 0;
            g51.h.B(bfVar, k3.k.S(e0.ct.C(m1.x.R(e4.dn.H(f07.x.HC(sVar, bfVar), 1.0f).TS(new e4.cj(1.0f, true)), (p69.g) ((p70.m) g51.r.C(bfVar, bfVar.L(rsVar2), new f34.k6(b56, rsVar2, cls2, "", "84b6c4e03dd8", i105, (byte) 7)))), rsVar2.W, e0.ds.CF, ((Boolean) dqVar.getValue()).booleanValue(), null, null, (p69.k) g51.r.C(bfVar, bfVar.L(rsVar2), new f07.k(rsVar2, z14 ? 1 : 0, b56)), false, 184), (p69.g) ((p70.m) g51.r.C(bfVar, bfVar.L(rsVar2), new f34.k6(b56, rsVar2, cls2, "", "d9cb3fef0929", i105, (byte) 8)))), e4.z.D(mVar2, false));
            j6.w wVarB5 = e4.q.B5(e4.dn.F(sVar, 1.0f), h07.f.B);
            p69.g gVar2 = (p69.g) g51.r.C(bfVar, g51.r.D(iJ3, 4), new fm(bk8Var, (byte) 0));
            boolean zD3 = g51.r.D(iJ3, 4);
            Object objBV6 = bfVar.BV();
            Object obj6 = objBV6;
            if (zD3 || objBV6 == bsVar) {
                fs fsVar = new fs(bk8Var, (byte) 0);
                bfVar.CQ(fsVar);
                obj6 = fsVar;
            }
            rh.BS(dVarD, gVar2, prVar, wVarB5, (p69.g) obj6, null, false, null, null, new fn(bk8Var, glVar, z13 ? 1 : 0), false, i9.k.G(678505018, new d68.gc((Object) bk8Var, (Object) list2, (Object) rsVar2, (byte) 22), bfVar), bfVar, (iJ3 >> 3) & 896, 54, 480);
            bfVar.Z(true);
            bfVar.Z(true);
            bfVar.Z(true);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.j3(bk8Var, str, str2, prVar, jVar, bVar, czVar, wVar, gVar, list, glVar, qgVar, jVar2, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0  */
    public static final void J(bk8 bk8Var, c70.pr prVar, p69.j jVar, gl glVar, qg qgVar, p69.b bVar, p69.g gVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1445722807);
        int iF = g51.d.F(bfVar, bk8Var, i, i);
        if ((i & 48) == 0) {
            iF |= bfVar.J(prVar.ordinal()) ? 32 : 16;
        }
        byte b = 0;
        int iGS = g51.d.GS(bfVar, gVar, i, 0, g51.d.GM(bfVar, bVar, i, g51.d.HJ(bfVar, qgVar, i, g51.d.HF(bfVar, glVar, i, g51.d.GB(bfVar, jVar, i, iF)))));
        if (g51.d.JD(bfVar, iGS)) {
            bfVar.C8(-2065168515, bk8Var);
            byte b44 = 1;
            f0.d dVarD = f0.bd.D(bk8Var.C, (p69.b) g51.r.C(bfVar, g51.r.D(iGS, 4), new fl(bk8Var, (byte) 1)), bfVar, 0, 2);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = d37.b5.F(bfVar);
            }
            h0.jh jhVar = (h0.jh) objBV;
            int i24 = iGS & 57344;
            if (i24 != 16384) {
                z = false;
                if ((iGS & 32768) != 0 && bfVar.N(qgVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            h9.j.P(qgVar, jhVar, (p69.j) g51.r.C(bfVar, z, new ft(qgVar, jhVar, b)), bfVar);
            boolean zD = g51.r.D(iGS, 4) | bfVar.L(dVarD);
            int i39 = iGS & 7168;
            if (i39 != 2048) {
                z8 = false;
                if ((iGS & 4096) != 0 && bfVar.N(glVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z12 = zD | z8;
            if (i24 != 16384) {
                z10 = false;
                if ((iGS & 32768) != 0 && bfVar.N(qgVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            h9.j.N(glVar, qgVar, dVarD, (p69.j) g51.r.C(bfVar, z12 | z10, new fv(bk8Var, dVarD, glVar, qgVar, b)), bfVar);
            boolean zD2 = g51.r.D(iGS, 260);
            if (i39 != 2048) {
                z11 = false;
                if ((iGS & 4096) != 0 && bfVar.L(glVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            boolean z13 = z11 | zD2;
            Object objBV2 = bfVar.BV();
            if (z13 || objBV2 == bsVar) {
                objBV2 = jVar != null ? new qf(bk8Var, jVar, glVar) : null;
                bfVar.CQ(objBV2);
            }
            qf qfVar = (qf) objBV2;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140604, bfVar);
            if (qfVar == null) {
                bfVar.CD(405313808);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(405313809);
                dVarG = i9.k.G(684746494, new d89.bt((Object) qfVar, (Object) qgVar, (Object) bk8Var, (Object) glVar, (byte) 17), bfVar);
                bfVar.Z(false);
            }
            p69.g gVar2 = (p69.g) g51.r.C(bfVar, g51.r.D(iGS, 4), new fm(bk8Var, (byte) 1));
            boolean zD3 = g51.r.D(iGS, 4);
            Object objBV3 = bfVar.BV();
            if (zD3 || objBV3 == bsVar) {
                objBV3 = new fs(bk8Var, (byte) 1);
                bfVar.CQ(objBV3);
            }
            int i100 = iGS >> 3;
            rh.B8(dVarD, strS, prVar, gVar2, bVar, gVar, null, dVarG, jhVar, (p69.g) objBV3, new fn(bk8Var, glVar, b44), i9.k.G(-1072626179, new fp(bk8Var, b), bfVar), bfVar, ((iGS << 3) & 896) | 100663296 | (i100 & 57344) | (i100 & 458752), 3072, 3136);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e82.g(bk8Var, prVar, jVar, glVar, qgVar, bVar, gVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0090  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:37:0x0105  */
    /* JADX WARN: Code duplicated, block: B:44:0x012e  */
    public static final void K(bk8 bk8Var, boolean z, c70.pr prVar, p69.j jVar, gl glVar, qg qgVar, p69.b bVar, p69.g gVar, p69.j jVar2, h9.m mVar, int i) {
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1860008091);
        int iW = g51.d.W(bfVar, z, i, g51.d.F(bfVar, bk8Var, i, i));
        if ((i & 384) == 0) {
            iW |= bfVar.J(prVar.ordinal()) ? 256 : 128;
        }
        int iGX = g51.d.GX(bfVar, jVar2, i, g51.d.GT(bfVar, gVar, i, g51.d.GQ(bfVar, bVar, i, g51.d.HM(bfVar, qgVar, i, g51.d.HJ(bfVar, glVar, i, g51.d.GF(bfVar, jVar, i, iW))))));
        if (g51.d.J7(bfVar, iGX)) {
            f0.d dVarD = f0.bd.D(bk8Var.C, (p69.b) g51.r.C(bfVar, g51.r.D(iGX, 4), new fl(bk8Var, (byte) 2)), bfVar, 0, 2);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = d37.b5.F(bfVar);
            }
            h0.jh jhVar = (h0.jh) objBV;
            int i24 = iGX & 458752;
            if (i24 != 131072) {
                z8 = false;
                if ((iGX & 262144) != 0 && bfVar.N(qgVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            byte b = 1;
            h9.j.P(qgVar, jhVar, (p69.j) g51.r.C(bfVar, z8, new ft(qgVar, jhVar, b)), bfVar);
            p69.g gVar2 = (p69.g) g51.r.C(bfVar, g51.r.D(iGX, 4), new fm(bk8Var, (byte) 2));
            p69.g gVar3 = (p69.g) g51.r.C(bfVar, g51.r.D(iGX, 4), new fm(bk8Var, (byte) 3));
            boolean zD = g51.r.D(iGX, 4);
            Object objBV2 = bfVar.BV();
            if (zD || objBV2 == bsVar) {
                objBV2 = new fs(bk8Var, (byte) 2);
                bfVar.CQ(objBV2);
            }
            p69.g gVar4 = (p69.g) objBV2;
            boolean zD2 = g51.r.D(iGX, 4) | bfVar.L(dVarD);
            int i39 = 57344 & iGX;
            if (i39 != 16384) {
                z10 = false;
                if ((iGX & 32768) != 0 && bfVar.N(glVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean z13 = zD2 | z10;
            if (i24 != 131072) {
                z11 = false;
                if ((iGX & 262144) != 0 && bfVar.N(qgVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            h9.j.N(glVar, qgVar, dVarD, (p69.j) g51.r.C(bfVar, z13 | z11, new fv(bk8Var, dVarD, glVar, qgVar, b)), bfVar);
            boolean zD3 = g51.r.D(iGX, 2052);
            if (i39 != 16384) {
                z12 = false;
                if ((iGX & 32768) != 0 && bfVar.L(glVar)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            boolean z14 = z12 | zD3;
            Object objBV3 = bfVar.BV();
            if (z14 || objBV3 == bsVar) {
                objBV3 = new qf(bk8Var, jVar, glVar);
                bfVar.CQ(objBV3);
            }
            fn fnVar = new fn(bk8Var, glVar, (byte) 2);
            i9.d dVarG = i9.k.G(-675045609, new d71.h7((Object) gVar, objBV3, (Object) qgVar, (Object) bk8Var, (Object) fnVar, (byte) 11), bfVar);
            if (z) {
                bfVar.CD(2129552329);
                g3.F(dVarD, gVar2, gVar3, prVar, jhVar, bVar, jVar2, gVar4, null, null, fnVar, dVarG, i9.k.G(-731394827, new d74.bk(bk8Var, (byte) 5), bfVar), bfVar, ((iGX << 3) & 7168) | 24576 | ((iGX >> 3) & 458752) | ((iGX >> 6) & 3670016), 432, 768);
                bfVar.Z(false);
            } else {
                bfVar.CD(2130032116);
                g3.H(dVarD, gVar2, gVar3, prVar, jhVar, bVar, jVar2, gVar4, fnVar, dVarG, i9.k.G(-85881672, new f31.bw(bk8Var, b), bfVar), bfVar, ((iGX << 3) & 7168) | 805330944 | ((iGX >> 3) & 458752) | ((iGX >> 6) & 3670016), 6, 0);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d68.fw(bk8Var, z, prVar, jVar, glVar, qgVar, bVar, gVar, jVar2, i);
        }
    }

    public static final void L(f33.b40 b40Var, f33.b44 b44Var, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        g98.d dVar;
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2055331718);
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, b44Var, i, g51.d.F(bfVar, b40Var, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            int iX = d2.fn.X(b40Var.JX);
            if (iX == 0 || iX == 1) {
                dVar = g98.d.F.L;
            } else {
                dVar = iX != 2 ? g98.d.F.GP : g98.d.F.H8;
            }
            j93.b3 b3Var = j93.b4.B;
            long jBW = j93.b4.B(bfVar).B.BW();
            String strS = g35.f.S(C0(b40Var), bfVar);
            String strS2 = g35.f.S(BZ(b40Var), bfVar);
            if (b44Var instanceof f33.b41) {
                bfVar.CD(1334091497);
                dVarG = i9.k.G(-2128936944, new f33.b15(b44Var, bVar, (byte) 5), bfVar);
                bfVar.Z(false);
            } else if (b44Var.equals(f33.b43.CH)) {
                bfVar.CD(1334501348);
                dVarG = i9.k.G(-1015223481, new e88.c(bVar, (byte) 24), bfVar);
                bfVar.Z(false);
            } else {
                if (!b44Var.equals(f33.b42.CH)) {
                    throw d37.b5.W(-511155446, false, bfVar);
                }
                bfVar.CD(1334870743);
                bfVar.Z(false);
                dVarG = null;
            }
            BC(dVar, strS, strS2, dVarG, true, wVar, jBW, null, bfVar, ((iC5 << 6) & 458752) | 24576, 128);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f19.d4(b40Var, b44Var, bVar, wVar, i, (byte) 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0193  */
    public static final void M(cd1 cd1Var, cc4 cc4Var, boolean z, boolean z8, c68.b1 b1Var, p69.j jVar, h14.fw fwVar, j6.w wVar, p69.b bVar, z6 z6Var, f32.f fVar, h9.m mVar, int i, int i24, int i39) {
        boolean z10;
        j6.w wVar2;
        boolean z11;
        j6.w wVar3 = wVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(230792988);
        int iG3 = g51.d.G3(bfVar, z6Var, i, i39, g51.d.H0(bfVar, bVar, i, i39, g51.d.F4(bfVar, wVar3, i, i39, g51.d.DB(bfVar, fwVar, i, g51.d.GM(bfVar, jVar, i, g51.d.HJ(bfVar, b1Var, i, g51.d.BV(bfVar, z8, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, cc4Var, i, g51.d.F(bfVar, cd1Var, i, i))))))))));
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.J(fVar.ordinal()) ? 4 : 2);
        }
        if ((306783379 & iG3) == 306783378) {
            z10 = (i100 & 3) != 2;
        }
        if (bfVar.C1(z10, iG3 & 1)) {
            if ((i39 & 256) != 0) {
                bVar = (p69.b) g51.r.C(bfVar, false, new d2((byte) 10));
            }
            if ((i39 & 512) != 0) {
                z6Var = null;
            }
            k51.bz bzVarK = k51.c0.K(bfVar);
            boolean zD = g51.r.D(iG3, 4);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                objBV = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412e2, bfVar);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.B0(bfVar);
                bfVar.CQ(objBV2);
            }
            p90.b8 b8Var = (p90.b8) objBV2;
            boolean zL = bfVar.L(b8Var);
            Object objBV3 = bfVar.BV();
            if (zL || objBV3 == bsVar) {
                objBV3 = new g36.h(b8Var);
                bfVar.CQ(objBV3);
            }
            g36.h hVar = (g36.h) objBV3;
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.q.B5(e4.dn.H(sVar, 1.0f), fwVar.C()), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            if (z6Var != null) {
                bfVar.CD(1790768260);
                z6Var.D(k51.c0.D(sVar, bzVarK, new k51.bz[0], bfVar, 6), bfVar, (iG3 >> 24) & 112);
                h0.ct.B6(sVar, 20.0f, bfVar, false);
            } else {
                bfVar.CD(1790919447);
                String strS2 = g35.f.S(fVar.CG, bfVar);
                j93.b3 b3Var = j93.b4.B;
                h0.kt.C(strS2, k51.c0.D(sVar, bzVarK, new k51.bz[0], bfVar, 6), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131064);
                h0.ct.B6(sVar, 16.0f, bfVar, false);
            }
            bfVar.C8(57788630, Integer.valueOf(cfVar.N()));
            boolean zC = hVar.C();
            boolean zL2 = bfVar.L(bzVarK) | bfVar.L(strS);
            if ((57344 & iG3) != 16384) {
                z11 = false;
                if ((32768 & iG3) != 0 && bfVar.N(b1Var)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            int i101 = iG3 >> 6;
            BN(cd1Var, cc4Var, z, z8, b1Var, jVar, bVar, z6Var, fVar, bzVarK, zC, (p69.b) g51.r.C(bfVar, bfVar.L(hVar) | z11 | zL2 | bfVar.L(cfVar), new f19.fv(bzVarK, strS, b1Var, hVar, cfVar, (byte) 9)), (p69.b) g51.r.C(bfVar, bfVar.L(cfVar), new d37.jz(cfVar, (byte) 16)), bfVar, (524286 & iG3) | (3670016 & i101) | (i101 & 29360128) | ((i100 << 24) & 234881024), 0);
            bfVar.Z(false);
            bfVar.Z(true);
            wVar2 = sVar;
        } else {
            bfVar.C4();
            wVar2 = wVar3;
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e52.c(cd1Var, cc4Var, z, z8, b1Var, jVar, fwVar, wVar2, bVar, z6Var, fVar, i, i24, i39);
        }
    }

    public static final void N(int i, h9.m mVar, j6.w wVar, p69.b bVar, p69.b bVar2) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1099697615);
        String strQ = null;
        int iGD = g51.d.GD(bfVar, bVar2, i, 0, g51.d.B5(bfVar, wVar, i, 0, g51.d.G5(bfVar, bVar, i, i)));
        if (g51.d.JF(bfVar, iGD)) {
            if (bVar2 == null) {
                bfVar.CD(-918683178);
                bfVar.Z(false);
            } else {
                strQ = d37.b5.Q(bfVar, -918683177, R.string._0_resource_name_obfuscated_res_0x7f14088f, bfVar, false);
            }
            BC(null, strQ, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14088c, bfVar), i9.k.G(-629893175, new d44.dn(bVar, bVar2, (byte) 7), bfVar), false, wVar, 0L, null, bfVar, ((iGD << 12) & 458752) | 27654, 192);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d56.j(bVar, wVar, bVar2, i);
        }
    }

    public static final void P(boolean z, p69.b bVar, j6.w wVar, boolean z8, boolean z10, k61.b8 b8Var, h9.m mVar, int i, int i24) {
        String strQ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-651076920);
        int iD0 = g51.d.D0(bfVar, b8Var, i, i24, g51.d.CP(bfVar, z10, i, i24, g51.d.C6(bfVar, z8, i, i24, g51.d.BN(bfVar, wVar, i, i24, g51.d.G7(bfVar, bVar, i, g51.d.G(bfVar, z, i, i))))));
        if (g51.d.J5(bfVar, iD0)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 8) != 0) {
                    z8 = true;
                }
                if ((i24 & 16) != 0) {
                    z10 = false;
                }
                b8Var = k61.b9.B(bfVar);
            } else {
                bfVar.C4();
            }
            int i39 = iD0 & (-458753);
            bfVar.B0();
            k61.b8 b8Var2 = b8Var;
            byte b = 0;
            wf wfVarD1 = vw.D1(z10, (p69.b) g51.r.C(bfVar, bfVar.L(b8Var2), new gc(b8Var2, (byte) 0)), bfVar, (i39 >> 12) & 14);
            j93.b3 b3Var = j93.b4.B;
            long jX = j93.b4.B(bfVar).B.X();
            g98.d dVar = g98.d.F.CC;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14091e, bfVar);
            if (z8) {
                strQ = d37.b5.Q(bfVar, 1380322918, R.string._0_resource_name_obfuscated_res_0x7f14091d, bfVar, false);
            } else {
                bfVar.CD(-159596843);
                bfVar.Z(false);
                strQ = null;
            }
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.L(wfVarD1), new gd(wfVarD1, (byte) 0));
            j6.w wVarH = k0.l.H(k3.k.S(j6.s.CF, new wh((p69.b) g51.r.C(bfVar, bfVar.L(wfVarD1), new gd(wfVarD1, (byte) 1)), b)), new d89.dd(bVar2, jX, (byte) 2));
            BC(dVar, strS, strQ, i9.k.G(-1438369906, new d98.fg(z, bVar, (byte) 8), bfVar), true, k3.k.S(wVar, (p69.g) g51.r.C(bfVar, bfVar.L(wfVarD1), new c83(wfVarD1, (byte) 14))), jX, wVarH, bfVar, 27648, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d89.bk(z, bVar, wVar, z8, z10, b8Var, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    public static final void Q(j6.w wVar, boolean z, boolean z8, h9.m mVar, int i) {
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(658269721);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.W(bfVar, z8, i, g51.d.G(bfVar, z, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            g98.d dVar = g98.d.F.BZ;
            int i39 = R.string._0_resource_name_obfuscated_res_0x7f140926;
            if (z) {
                i39 = R.string._0_resource_name_obfuscated_res_0x7f1408f1;
            }
            String strS = g35.f.S(i39, bfVar);
            if (z) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f1408f0;
                if (!z8) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1408ef;
                    if (!z) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f140924;
                        if (z8) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f140925;
                        }
                    }
                }
            } else {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f1408ef;
                if (!z) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f140924;
                    if (z8) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f140925;
                    }
                }
            }
            BC(dVar, strS, g35.f.S(i24, bfVar), null, true, wVar, 0L, null, bfVar, ((iBN << 9) & 458752) | 27648, 192);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e54.bb(z, z8, wVar, i, (byte) 2);
        }
    }

    public static final void R(j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1461467202);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.G5(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            g98.d dVar = g98.d.F.BZ;
            j93.b3 b3Var = j93.b4.B;
            long jBQ = j93.b4.B(bfVar).B.BQ();
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140a5e, bfVar);
            int i24 = R.string._0_resource_name_obfuscated_res_0x7f140a5c;
            if (bVar != null) {
                i24 = R.string._0_resource_name_obfuscated_res_0x7f140a5b;
            }
            BC(dVar, strS, g35.f.S(i24, bfVar), i9.k.G(-299651832, new e88.c(bVar, (byte) 26), bfVar), true, wVar, jBQ, null, bfVar, ((iB5 << 12) & 458752) | 27648, 128);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d54.bd4(bVar, wVar, i, (byte) 24);
        }
    }

    public static final void S(int i, h9.m mVar, j6.w wVar, String str, String str2, p69.b bVar, boolean z) {
        String strT;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(406513069);
        byte b = 0;
        int iCN = g51.d.CN(bfVar, wVar, i, 0, g51.d.GF(bfVar, bVar, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1405dc, bfVar);
            String str3 = strS;
            if (str != null) {
                str3 = str;
            }
            if (str == null) {
                bfVar.CD(-1376678933);
                bfVar.Z(false);
                strT = null;
            } else {
                bfVar.CD(-1376678932);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1403e2, new Object[]{str, strS}, bfVar);
                bfVar.Z(false);
            }
            if (strT != null) {
                strS = strT;
            }
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403e1, bfVar);
            e4.d3 d3Var = h01.c.B;
            String strG = h01.c.G(z, bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV2;
            g51.h.B(bfVar, n1.x.B(k1.d.N(k1.d.H(wVar, b2Var), (p69.g) g51.r.C(bfVar, false, new f19.ds(c6Var, (byte) 20))), (p69.g) g51.r.C(bfVar, g51.r.D(iCN, 2048) | bfVar.L(strS) | bfVar.L(strG) | bfVar.L(strS2), new e55.d(strS, strG, strS2, c6Var, b2Var, bVar, (byte) 1))), e4.z.D(j6.c.CF, false));
            String str4 = str2;
            if (str2 == null) {
                str4 = "";
            }
            g98.c cVar = g98.d.F;
            g98.d dVar = cVar.DX;
            g98.d dVar2 = z ? cVar.BM : cVar.BQ;
            int i24 = iCN & 7168;
            g95.d.B(str3, str4, dVar, bVar, null, null, null, null, null, 0, dVar2, null, j93.t.CF, 1, null, null, null, i9.k.G(360007258, new gg(str3, b), bfVar), null, null, false, null, null, null, null, false, null, false, bfVar, i24, 12586368, 0, 268291056);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d77.b0(str, str2, z, bVar, wVar, i, (byte) 4);
        }
    }

    public static final void T(final String str, final String str2, final String str3, final c70.pr prVar, final c70.q5 q5Var, final j3.h hVar, final p69.b bVar, final j6.w wVar, h9.m mVar, final int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1256605890);
        int iBB = g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)));
        if ((i & 3072) == 0) {
            iBB |= bfVar.J(prVar.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            iBB |= bfVar.J(q5Var.ordinal()) ? 16384 : 8192;
        }
        if (!g51.d.JB(bfVar, g51.d.F4(bfVar, wVar, i, 0, g51.d.GQ(bfVar, bVar, i, g51.d.HM(bfVar, hVar, i, iBB))))) {
            bfVar.C4();
        } else {
            if (str == null) {
                bfVar.CD(-610797907);
                g51.h.B(bfVar, e4.dn.F(wVar, 1.0f), e4.z.D(j6.c.CK, false));
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403ba, bfVar);
                j93.b3 b3Var = j93.b4.B;
                h0.kt.C(strS, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 131066);
                h9.ct ctVarF = d54.ss.F(bfVar, true, false);
                if (ctVarF != null) {
                    final byte b = 0;
                    ctVarF.F = new p69.j() { // from class: f36.gh
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i24 | 1);
                                    fw.T(str, str2, str3, prVar, q5Var, hVar, bVar, wVar, (h9.m) obj, iC2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i24 | 1);
                                    fw.T(str, str2, str3, prVar, q5Var, hVar, bVar, wVar, (h9.m) obj, iC3);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            bfVar.CD(-610468284);
            bfVar.Z(false);
            h9.j.C(j3.k.B.B(hVar), i9.k.G(2004601470, new bp9((Object) h02.b5.BD(bfVar), (Object) bVar, (Object) str, (Object) str3, (Object) str2, (Object) prVar, (Object) q5Var, (Object) wVar, (byte) 18), bfVar), bfVar, 48);
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            ctVarB5.F = new p69.j() { // from class: f36.gh
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i24 | 1);
                            fw.T(str, str2, str3, prVar, q5Var, hVar, bVar, wVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i24 | 1);
                            fw.T(str, str2, str3, prVar, q5Var, hVar, bVar, wVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void V(e4.cz czVar, float f, d5.dl dlVar, i9.d dVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-586936449);
        if (g51.d.JC(bfVar, g51.d.GF(bfVar, dVar, i, g51.d.BH(bfVar, dlVar, i, i24, g51.d.B2(bfVar, f, i, i24, g51.d.F(bfVar, czVar, i, i)))))) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 2) != 0) {
                    f = 0.0f;
                }
                if ((i24 & 4) != 0) {
                    dlVar = d5.t.B0(0, bfVar, 0, 1);
                }
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            e4.q.B(e4.q.B5(e4.dn.F(j6.s.CF, 1.0f), czVar), null, false, i9.k.G(-1025481515, new d72.l1((Object) dlVar, f, (Object) dVar, (byte) 7), bfVar), bfVar, 3072, 6);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f19.jg(czVar, f, dlVar, dVar, i, i24);
        }
    }

    public static final void W(int i, k41.c cVar, j6.w wVar, c68.b1 b1Var, h9.m mVar, int i24) {
        int i39;
        String str;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(63469718);
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = (bfVar.J(d2.fn.X(i)) ? 4 : 2) | i24;
        }
        int iHG = g51.d.HG(bfVar, b1Var, i24, 8, g51.d.BN(bfVar, wVar, i24, 8, g51.d.H7(bfVar, cVar, i24, i100)));
        if (g51.d.JC(bfVar, iHG)) {
            bfVar.C6();
            if ((i24 & 1) == 0 || bfVar.BC()) {
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                i39 = iHG & (-7169);
            } else {
                bfVar.C4();
                i39 = iHG & (-7169);
            }
            bfVar.B0();
            byte b = 0;
            byte b44 = 2;
            if (i == 1) {
                str = "ORG_ADMIN";
            } else if (i == 2) {
                str = "ORG_TIER";
            } else if (i == 3) {
                str = "ENTITLEMENT";
            } else if (i == 4) {
                str = "PLATFORM";
            } else {
                if (i != 5) {
                    throw null;
                }
                str = "UNKNOWN";
            }
            c68.b1 b1Var2 = b1Var;
            f07.bs.D(str, (p69.g) g51.r.C(bfVar, bfVar.N(b1Var2) | g51.r.D(i39, 4), new d37.k3(b1Var2, i, b44)), bfVar, 0);
            d5.dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f48, bfVar);
            boolean Z = k56.cr.Z(dlVarB0);
            j6.w wVarBB = j6.s.CF;
            if (Z) {
                wVarBB = k56.b.BB(wVarBB, dlVarB0);
            }
            h11.b1.C(wVar.TS(wVarBB), strS, i9.k.G(-1746293199, new gs(strS, cVar, b), bfVar), null, null, null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(125887260, new d71.l6((Object) dlVarB0, i, (byte) 7), bfVar), bfVar, 384, 3072, 8184);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.hn(i, (Object) cVar, (Object) wVar, (Object) b1Var, i24, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:68:0x0129  */
    public static final void X(String str, p69.g gVar, p69.j jVar, p69.g gVar2, p69.g gVar3, p69.g gVar4, boolean z, p69.b bVar, p69.b bVar2, p69.b bVar3, j77.c0 c0Var, p69.g gVar5, p69.g gVar6, p69.g gVar7, p69.j jVar2, j77.c3 c3Var, h9.m mVar, int i, int i24) {
        boolean z8;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1390033813);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(str != null ? new k32.f5(str) : null) ? 4 : 2) | i;
        }
        int iH1 = g51.d.H1(bfVar, bVar3, i, g51.d.GX(bfVar, bVar2, i, g51.d.GT(bfVar, bVar, i, g51.d.DC(bfVar, z, i, g51.d.GM(bfVar, gVar4, i, g51.d.GJ(bfVar, gVar3, i, g51.d.GF(bfVar, gVar2, i, g51.d.HB(bfVar, jVar, i, g51.d.G7(bfVar, gVar, i, i39)))))))));
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = ((i24 & 8) == 0 ? bfVar.L(c0Var) : bfVar.N(c0Var) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i100 |= bfVar.N(gVar5) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= bfVar.N(gVar6) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= bfVar.N(gVar7) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i100 |= bfVar.N(jVar2) ? 16384 : 8192;
        }
        if ((196608 & i24) == 0) {
            i100 |= (i24 & 262144) == 0 ? bfVar.L(c3Var) : bfVar.N(c3Var) ? 131072 : 65536;
        }
        if ((iH1 & 306783379) == 306783378) {
            z8 = (74899 & i100) != 74898;
        }
        if (bfVar.C1(z8, iH1 & 1)) {
            j77.f4 f4VarB5 = j77.f0.B5("code_remote", str, null, bfVar, ((iH1 << 3) & 112) | 6, 4);
            p69.b bVar4 = (p69.b) g51.r.C(bfVar, false, new d2((byte) 13));
            if ((i100 & 458752) != 131072) {
                z10 = false;
                if ((i100 & 262144) != 0 && bfVar.N(c3Var)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            int i101 = iH1 >> 15;
            j77.dl dlVarF = j77.dm.F(f4VarB5, bVar4, bVar, bVar2, bVar3, (p69.b) g51.r.C(bfVar, z10, new gx(c3Var, (byte) 0)), bfVar, (i101 & 896) | 48 | (i101 & 7168) | (i101 & 57344), 32);
            boolean zL = bfVar.L(dlVarF);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new j77.b7(dlVarF);
                bfVar.CQ(objBV);
            }
            j77.b7 b7Var = (j77.b7) objBV;
            h9.j.L(bfVar, dlVarF, (p69.j) g51.r.C(bfVar, g51.r.D(iH1, 2048) | bfVar.N(dlVarF) | g51.r.D(i100, 32) | g51.r.D(iH1, 147456) | g51.r.D(i100, 2304) | bfVar.L(b7Var) | g51.r.D(i100, 16384), new f19.l5(gVar2, dlVarF, gVar5, gVar3, gVar4, gVar6, gVar7, jVar2, b7Var)));
            int i102 = iH1 >> 3;
            j77.d4.P(gVar, jVar, dlVarF, z, e4.dn.H(j6.s.CF, 1.0f), c0Var, null, b7Var, null, null, null, null, null, null, null, false, bfVar, (i102 & 112) | (i102 & 14) | 24576 | 512 | ((iH1 >> 9) & 7168) | 262144 | ((i100 << 15) & 458752), 0, 65344);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new gz(str, gVar, jVar, gVar2, gVar3, gVar4, z, bVar, bVar2, bVar3, c0Var, gVar5, gVar6, gVar7, jVar2, c3Var, i, i24);
        }
    }

    public static final void Z(String str, String str2, j6.w wVar, long j, i9.d dVar, h9.m mVar, int i, int i24) {
        int i39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1521449070);
        int iGJ = g51.d.GJ(bfVar, dVar, i, g51.d.BZ(bfVar, j, i, i24, g51.d.BN(bfVar, wVar, i, i24, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 4) != 0) {
                    wVar = j6.s.CF;
                }
                j93.b3 b3Var = j93.b4.B;
                j = j93.b4.B(bfVar).B.BQ();
                i39 = iGJ & (-7169);
            } else {
                bfVar.C4();
                i39 = iGJ & (-7169);
            }
            bfVar.B0();
            j6.k kVar = j6.c.K2;
            g51.h.B(bfVar, k56.dq.C(e4.q.B8(k67.d8.C(e4.dn.BB(wVar, null, 3), Float.POSITIVE_INFINITY), 72.0f, 0.0f, 2), bfVar), e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), kVar, bfVar, 54));
            dVar.invoke(e4.b7.B, bfVar, Integer.valueOf(((i39 >> 9) & 112) | 6));
            j93.b3 b3Var2 = j93.b4.B;
            h0.kt.C(str, null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.P, bfVar, i39 & 14, 0, 130042);
            if (str2 != null) {
                bfVar.CD(-1621010180);
                long j30 = j;
                h0.kt.C(str2, null, j30, null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, (i39 >> 3) & 910, 0, 130042);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1620813826);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.kc((Object) str, (Object) str2, (Object) wVar, j, (Object) dVar, i, i24, (byte) 1);
        }
    }
}
