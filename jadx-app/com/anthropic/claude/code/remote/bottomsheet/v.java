package com.anthropic.claude.code.remote.bottomsheet;

import c70.kq;
import d44.dq;
import d51.cf;
import d71.h7;
import d72.l2;
import d98.z7;
import e36.df;
import e6.bc_;
import e71.ck;
import e71.dk;
import f04.f0;
import f07.bv;
import f16.br7;
import f16.br9;
import f16.bz9;
import f16.c56;
import f16.cb5;
import f16.cn8;
import f16.cw;
import f16.d12;
import f16.df4;
import f19.bg;
import f19.c1;
import f19.c2;
import f19.ct;
import f19.dp;
import f19.fg;
import f19.fp;
import f19.fq;
import f19.fr;
import f19.fs;
import f19.fv;
import f19.g2;
import f19.g3;
import f19.gk;
import f20.bl;
import f25.c9;
import f33.br2;
import f33.ct2;
import f33.ct4;
import f33.ct5;
import f33.v6;
import f33.vf;
import f33.ws;
import f33.z1;
import f34.nj;
import h14.d9;
import h14.h3;
import h9.bf;
import h9.bs;
import h9.c6;
import j18.bp2;
import j18.tl;
import j18.tn;
import j93.br;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k51.bz;
import k51.c0;
import m4.cm;
import m4.dm;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class v {
    /* JADX WARN: Code duplicated, block: B:294:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:306:0x0840  */
    /* JADX WARN: Code duplicated, block: B:323:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:422:0x0b76  */
    /* JADX WARN: Code duplicated, block: B:425:0x0b7a  */
    public static final d9 B(PickerSheetDestination pickerSheetDestination, v6 v6Var, h3 h3Var, bz9 bz9Var, nj njVar, com.anthropic.claude.code.remote.stores.b bVar, final e6.b8 b8Var, p69.b bVar2, p69.j jVar, g3 g3Var, h9.m mVar, int i, int i24) {
        boolean z;
        boolean z8;
        Object next;
        e6.b8 b8Var2;
        Object next2;
        String strQ;
        boolean z10;
        boolean z11;
        d9 d9VarV;
        d9 d9VarC;
        j6.s sVar = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        bs bsVar = h9.l.B;
        final byte b = 0;
        if ((i24 & 256) != 0) {
            jVar = (p69.j) g51.r.C(mVar, false, new f19.g((byte) 29));
        }
        if ((i24 & 512) != 0) {
            g3Var = null;
        }
        if (pickerSheetDestination.equals(PickerSheetDestination.Closed.CH)) {
            bf bfVar = (bf) mVar;
            bfVar.CD(-2022184008);
            bfVar.Z(false);
            return null;
        }
        byte b44 = 0;
        if (pickerSheetDestination instanceof PickerSheetDestination.RepositorySelection) {
            bf bfVar2 = (bf) mVar;
            bfVar2.CD(-2022028015);
            boolean z12 = true;
            if ((((i & 3670016) ^ 1572864) <= 1048576 || !bfVar2.L(b8Var)) && (i & 1572864) != 1048576) {
                z12 = false;
            }
            h9.j.L(bfVar2, b2Var, (p69.j) g51.r.C(bfVar2, z12, new z7(b8Var, (byte) 2)));
            Object objBV = bfVar2.BV();
            if (objBV == bsVar) {
                objBV = Boolean.valueOf(v6Var.B0.Q());
                bfVar2.CQ(objBV);
            }
            boolean zBooleanValue = ((Boolean) objBV).booleanValue();
            int i39 = (i & 112) ^ 48;
            boolean z13 = true;
            if ((i39 <= 32 || !bfVar2.L(v6Var)) && (i & 48) != 32) {
                z13 = false;
            }
            p69.b bVar3 = (p69.b) g51.r.C(bfVar2, z13, new br7(v6Var, (byte) 2));
            boolean z14 = true;
            if ((i39 <= 32 || !bfVar2.L(v6Var)) && (i & 48) != 32) {
                z14 = false;
            }
            boolean z15 = true;
            if ((((i & 14) ^ 6) <= 4 || !bfVar2.N(pickerSheetDestination)) && (i & 6) != 4) {
                z15 = false;
            }
            bv.M(bVar3, (p69.b) g51.r.C(bfVar2, z15 | z14, new ck(v6Var, pickerSheetDestination, zBooleanValue, (byte) 15)), bfVar2, 0);
            Object objBV2 = bfVar2.BV();
            if (objBV2 == bsVar) {
                objBV2 = new gk();
                bfVar2.CQ(objBV2);
            }
            final gk gkVar = (gk) objBV2;
            Object objBV3 = bfVar2.BV();
            if (objBV3 == bsVar) {
                g21.k kVar = v6Var.L.B;
                cw.C.getClass();
                objBV3 = Boolean.valueOf(g21.p.C(kVar, cw.F7()));
                bfVar2.CQ(objBV3);
            }
            boolean zBooleanValue2 = ((Boolean) objBV3).booleanValue();
            bz bzVarK = c0.K(bfVar2);
            d9 d9Var = new d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140eff, bfVar2), 0, null, new g82.s(12, (i9.d) null, c0.D(sVar, bzVarK, new bz[0], bfVar2, 6), f08.b.CD(njVar, v6Var.B0.R().size(), bfVar2)), null, null, null, false, true, false, null, false, b8Var, i9.k.G(-60412067, new p69.l() { // from class: f19.ft
                @Override // p69.l
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    byte b56 = b;
                    p51.b2 b2Var2 = p51.b2.B;
                    e6.b8 b8Var3 = b8Var;
                    gk gkVar2 = gkVar;
                    h9.m mVar2 = (h9.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    switch (b56) {
                        case 0:
                            h9.bf bfVar3 = (h9.bf) mVar2;
                            if (!bfVar3.C1((iIntValue & 129) != 128, iIntValue & 1)) {
                                bfVar3.C4();
                            } else {
                                f08.b.T(gkVar2, b8Var3, bfVar3, 0);
                            }
                            break;
                        default:
                            h9.bf bfVar4 = (h9.bf) mVar2;
                            if (!bfVar4.C1((iIntValue & 129) != 128, iIntValue & 1)) {
                                bfVar4.C4();
                            } else {
                                f08.b.T(gkVar2, b8Var3, bfVar4, 0);
                            }
                            break;
                    }
                    return b2Var2;
                }
            }, bfVar2), true, i9.k.G(800637031, new d72.bb(v6Var, h3Var, pickerSheetDestination, bz9Var, njVar, b8Var, gkVar, bzVarK, zBooleanValue2, (byte) 8), bfVar2), 48758);
            bfVar2.Z(false);
            return d9Var;
        }
        if (pickerSheetDestination instanceof PickerSheetDestination.AddRepositoryPicker) {
            bf bfVar3 = (bf) mVar;
            bfVar3.CD(-2018959418);
            z1 z1VarD5 = ((PickerSheetDestination.AddRepositoryPicker) pickerSheetDestination).D5();
            boolean z16 = true;
            if ((((i & 3670016) ^ 1572864) <= 1048576 || !bfVar3.L(b8Var)) && (i & 1572864) != 1048576) {
                z16 = false;
            }
            h9.j.L(bfVar3, b2Var, (p69.j) g51.r.C(bfVar3, z16, new z7(b8Var, (byte) 3)));
            Object objBV4 = bfVar3.BV();
            final byte b56 = 1;
            if (objBV4 == bsVar) {
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    nj njVar2 = (nj) v6Var.B4.CF;
                    if (!njVar2.L() && njVar2.K() == null) {
                        p90.b9.BF(v6Var.B, null, 4, new br9(v6Var, (byte) 5), 1);
                    }
                    j4.k.F(lVarB, lVarC, gVarG);
                    objBV4 = Boolean.valueOf(v6Var.B0.Q());
                    bfVar3.CQ(objBV4);
                } catch (Throwable th) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th;
                }
            }
            boolean zBooleanValue3 = ((Boolean) objBV4).booleanValue();
            int i100 = (i & 112) ^ 48;
            boolean z17 = true;
            if ((i100 <= 32 || !bfVar3.L(v6Var)) && (i & 48) != 32) {
                z17 = false;
            }
            Object objBV5 = bfVar3.BV();
            if (z17 || objBV5 == bsVar) {
                objBV5 = new br7(v6Var, (byte) 4);
                bfVar3.CQ(objBV5);
            }
            p69.b bVar4 = (p69.b) objBV5;
            boolean z18 = true;
            if ((i100 <= 32 || !bfVar3.L(v6Var)) && (i & 48) != 32) {
                z18 = false;
            }
            boolean zJ = bfVar3.J(z1VarD5.ordinal()) | z18;
            Object objBV6 = bfVar3.BV();
            if (zJ || objBV6 == bsVar) {
                objBV6 = new ck(v6Var, z1VarD5, zBooleanValue3, (byte) 16);
                bfVar3.CQ(objBV6);
            }
            bv.M(bVar4, (p69.b) objBV6, bfVar3, 0);
            Object objBV7 = bfVar3.BV();
            if (objBV7 == bsVar) {
                objBV7 = new gk();
                bfVar3.CQ(objBV7);
            }
            final gk gkVar2 = (gk) objBV7;
            bz bzVarK2 = c0.K(bfVar3);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140891, bfVar3);
            g82.s sVar2 = new g82.s(12, (i9.d) null, c0.D(sVar, bzVarK2, new bz[0], bfVar3, 6), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140891, bfVar3));
            i9.d dVar = f0.B;
            if (dVar == null) {
                dVar = new i9.d(-2104094172, new f19.g((byte) 15), false);
                f0.B = dVar;
            }
            d9 d9Var2 = new d9(strS, 0, null, sVar2, dVar, null, null, false, true, false, null, false, b8Var, i9.k.G(1165253726, new p69.l() { // from class: f19.ft
                @Override // p69.l
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    byte b510 = b56;
                    p51.b2 b2Var2 = p51.b2.B;
                    e6.b8 b8Var3 = b8Var;
                    gk gkVar3 = gkVar2;
                    h9.m mVar2 = (h9.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    switch (b510) {
                        case 0:
                            h9.bf bfVar4 = (h9.bf) mVar2;
                            if (!bfVar4.C1((iIntValue & 129) != 128, iIntValue & 1)) {
                                bfVar4.C4();
                            } else {
                                f08.b.T(gkVar3, b8Var3, bfVar4, 0);
                            }
                            break;
                        default:
                            h9.bf bfVar5 = (h9.bf) mVar2;
                            if (!bfVar5.C1((iIntValue & 129) != 128, iIntValue & 1)) {
                                bfVar5.C4();
                            } else {
                                f08.b.T(gkVar3, b8Var3, bfVar5, 0);
                            }
                            break;
                    }
                    return b2Var2;
                }
            }, bfVar3), true, i9.k.G(2026302824, new cf((Object) v6Var, (Object) z1VarD5, (Object) bz9Var, (Object) njVar, (Object) jVar, (Object) h3Var, (Object) b8Var, (Object) gkVar2, (Object) bzVarK2, (byte) 12), bfVar3), 48742);
            bfVar3.Z(false);
            return d9Var2;
        }
        if (pickerSheetDestination instanceof PickerSheetDestination.EnvironmentSelection) {
            bf bfVar4 = (bf) mVar;
            bfVar4.CD(-2015324668);
            Object objBV8 = bfVar4.BV();
            if (objBV8 == bsVar) {
                g21.k kVar2 = v6Var.L.B;
                cw.C.getClass();
                objBV8 = Boolean.valueOf(g21.p.C(kVar2, cw.BM()));
                bfVar4.CQ(objBV8);
            }
            boolean zBooleanValue4 = ((Boolean) objBV8).booleanValue();
            ws wsVar = zBooleanValue4 ? (ws) v6Var.B7.getValue() : null;
            g16.b2 b2VarB = g17.b.B(bfVar4);
            boolean zL = bfVar4.L(b2VarB);
            Object objBV9 = bfVar4.BV();
            if (zL || objBV9 == bsVar) {
                objBV9 = null;
                if (b2VarB.J(dp.class, null) != null) {
                    o80.k.T();
                    return null;
                }
                bfVar4.CQ(null);
            }
            if (objBV9 != null) {
                o80.k.T();
                return null;
            }
            int iB0 = fg.B0(bVar, v6Var.L.BC(), wsVar);
            e6.b8 b8VarB = bc_.B(0, 0, bfVar4, 0, 3);
            g3.w wVarL = g3.l.L(null, 0L, bfVar4, 0, 3);
            bz bzVarK3 = c0.K(bfVar4);
            p69.b bVar5 = (p69.b) bfVar4.Q(br.C);
            boolean z19 = true;
            if ((((1879048192 & i) ^ 805306368) <= 536870912 || !bfVar4.L(g3Var)) && (i & 805306368) != 536870912) {
                z19 = false;
            }
            boolean zL2 = z19 | bfVar4.L(bVar5);
            boolean z20 = true;
            if ((((i & 896) ^ 384) <= 256 || !bfVar4.N(h3Var)) && (i & 384) != 256) {
                z20 = false;
            }
            boolean z21 = zL2 | z20;
            int i101 = (i & 14) ^ 6;
            boolean z22 = true;
            if ((i101 <= 4 || !bfVar4.N(pickerSheetDestination)) && (i & 6) != 4) {
                z22 = false;
            }
            boolean z23 = z21 | z22;
            boolean z24 = true;
            if ((((29360128 & i) ^ 12582912) <= 8388608 || !bfVar4.L(bVar2)) && (i & 12582912) != 8388608) {
                z24 = false;
            }
            p69.b bVar6 = (p69.b) g51.r.C(bfVar4, z23 | z24, new fv(g3Var, bVar5, h3Var, pickerSheetDestination, bVar2));
            if (!bVar.BH()) {
                bVar6 = null;
            }
            g2 g2Var = (g2) l01.b.Q(p70.b8.B(g2.class), l01.b.L(p70.b8.B(g2.class)), null, (p69.g) g51.r.C(bfVar4, false, new ct((byte) 12)), bfVar4, 4);
            int i102 = (i & 112) ^ 48;
            boolean z25 = true;
            if ((i102 <= 32 || !bfVar4.L(v6Var)) && (i & 48) != 32) {
                z25 = false;
            }
            p69.b bVar7 = (p69.b) g51.r.C(bfVar4, z25, new br7(v6Var, (byte) 9));
            boolean zN = bfVar4.N(g2Var);
            boolean z26 = true;
            if ((i102 <= 32 || !bfVar4.L(v6Var)) && (i & 48) != 32) {
                z26 = false;
            }
            boolean z27 = zN | z26;
            boolean z28 = true;
            if ((i101 <= 4 || !bfVar4.N(pickerSheetDestination)) && (i & 6) != 4) {
                z28 = false;
            }
            fg.L(bVar, bVar7, (p69.b) g51.r.C(bfVar4, z28 | z27, new df4(g2Var, v6Var, pickerSheetDestination, (byte) 23)), bfVar4, (i >> 15) & 14);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1407ca, bfVar4);
            String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140dd6, bfVar4);
            String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1405c3, bfVar4);
            dm dmVar = (dm) bfVar4.Q(cm.V);
            p69.b bVar8 = (p69.b) g51.r.C(bfVar4, bfVar4.N(dmVar), new d52.ck(dmVar, (byte) 5));
            g82.s sVar3 = new g82.s(12, (i9.d) null, c0.D(sVar, bzVarK3, new bz[0], bfVar4, 6), strS2);
            g82.l lVar = new g82.l(g98.d.F.FV, strS4, (j6.w) null, false, false, (String) null, false, 0, (String) null, (String) null, (String) null, (p69.j) null, (Object) null, (p69.k) null, bVar8, 32764);
            i9.d dVar2 = null;
            if (!zBooleanValue4 && (dVar2 = f0.C) == null) {
                dVar2 = new i9.d(-778268893, new f19.g((byte) 16), false);
                f0.C = dVar2;
            }
            boolean z29 = ((o6.d) bfVar4.Q(cm.H)).D7() > 1.3f;
            e6.b8 b8Var3 = b8VarB;
            if (iB0 != 4) {
                b8Var3 = null;
            }
            d9 d9Var3 = new d9(strS2, 0, null, sVar3, dVar2, lVar, i9.k.G(-106782192, new df(iB0, bVar6, wVarL, strS3, strS4, bVar8, bVar, wsVar, v6Var), bfVar4), false, z29, false, null, false, b8Var3, i9.k.G(-1904047777, new fp(iB0, wVarL, b8VarB, strS3, bVar6), bfVar4), zBooleanValue4, i9.k.G(-1042998679, new dk(v6Var, bVar, iB0, b8VarB, h3Var, bVar6, zBooleanValue4, wsVar, bzVarK3, wVarL), bfVar4), 48646);
            bfVar4.Z(false);
            return d9Var3;
        }
        if (pickerSheetDestination instanceof PickerSheetDestination.EditCloudEnvironment) {
            bf bfVar5 = (bf) mVar;
            bfVar5.CD(-896060043);
            PickerSheetDestination.EditCloudEnvironment editCloudEnvironment = (PickerSheetDestination.EditCloudEnvironment) pickerSheetDestination;
            String str = editCloudEnvironment.B;
            int i103 = i & 14;
            boolean z30 = true;
            if (((i103 ^ 6) <= 4 || !bfVar5.N(pickerSheetDestination)) && (i & 6) != 4) {
                z30 = false;
            }
            d9 d9VarW = f25.br.W(pickerSheetDestination, str, bVar, h3Var, (p69.g) g51.r.C(bfVar5, z30, new fq(pickerSheetDestination, (byte) 0)), new PickerSheetDestination.NetworkAccess(editCloudEnvironment), bfVar5, i103 | ((i >> 9) & 896) | ((i << 3) & 7168));
            bfVar5.Z(false);
            return d9VarW;
        }
        if (pickerSheetDestination instanceof PickerSheetDestination.NetworkSecrets) {
            bf bfVar6 = (bf) mVar;
            bfVar6.CD(-896051304);
            PickerSheetDestination.NetworkSecrets networkSecrets = (PickerSheetDestination.NetworkSecrets) pickerSheetDestination;
            String str2 = networkSecrets.C;
            boolean z31 = true;
            if ((((i & 14) ^ 6) <= 4 || !bfVar6.N(pickerSheetDestination)) && (i & 6) != 4) {
                z31 = false;
            }
            p69.g gVar = (p69.g) g51.r.C(bfVar6, z31, new fq(pickerSheetDestination, (byte) 1));
            PickerSheetDestination.EditCloudEnvironment editCloudEnvironment2 = networkSecrets.B;
            d9 d9VarL = c9.L(pickerSheetDestination, str2, gVar, editCloudEnvironment2, editCloudEnvironment2.B, bVar, h3Var, bfVar6, (458766 & i) | ((i << 12) & 3670016));
            bfVar6.Z(false);
            return d9VarL;
        }
        g3 g3Var2 = g3Var;
        if (pickerSheetDestination.equals(PickerSheetDestination.CreateCloudEnvironment.CH)) {
            bf bfVar7 = (bf) mVar;
            bfVar7.CD(-2007519953);
            f25.l lVar2 = g3Var != null ? g3Var2.B : null;
            if (lVar2 == null) {
                bfVar7.CD(-2007519954);
                bfVar7.Z(false);
                d9VarC = null;
            } else {
                bfVar7.CD(-896042701);
                PickerSheetDestination.NetworkAccess networkAccess = new PickerSheetDestination.NetworkAccess(null);
                boolean z32 = true;
                if ((((458752 & i) ^ 196608) <= 131072 || !bfVar7.L(bVar)) && (i & 196608) != 131072) {
                    z32 = false;
                }
                Object objBV10 = bfVar7.BV();
                if (z32 || objBV10 == bsVar) {
                    objBV10 = new cb5(bVar, (byte) 1);
                    bfVar7.CQ(objBV10);
                }
                f34.v vVar = (f34.v) objBV10;
                kq kqVar = kq.ENVIRONMENT_PICKER;
                int i104 = i & 896;
                boolean z33 = true;
                if (((i104 ^ 384) <= 256 || !bfVar7.N(h3Var)) && (i & 384) != 256) {
                    z33 = false;
                }
                int i105 = i & 14;
                boolean z34 = true;
                if (((i105 ^ 6) <= 4 || !bfVar7.N(pickerSheetDestination)) && (i & 6) != 4) {
                    z34 = false;
                }
                boolean z35 = z34 | z33;
                Object objBV11 = bfVar7.BV();
                if (z35 || objBV11 == bsVar) {
                    objBV11 = new fr(h3Var, pickerSheetDestination, (byte) 0);
                    bfVar7.CQ(objBV11);
                }
                d9VarC = lVar2.C(pickerSheetDestination, networkAccess, h3Var, vVar, kqVar, (p69.g) objBV11, (p69.b) g3Var.C.invoke(), false, bfVar7, i105 | 24576 | i104, 384);
                bfVar7.Z(false);
            }
            bfVar7.Z(false);
            return d9VarC;
        }
        if (pickerSheetDestination instanceof PickerSheetDestination.NetworkAccess) {
            bf bfVar8 = (bf) mVar;
            bfVar8.CD(-2006892110);
            PickerSheetDestination.EditCloudEnvironment editCloudEnvironment3 = ((PickerSheetDestination.NetworkAccess) pickerSheetDestination).B;
            if (editCloudEnvironment3 == null) {
                bfVar8.CD(-2006818640);
                f25.l lVar3 = g3Var != null ? g3Var2.B : null;
                if (lVar3 == null) {
                    bfVar8.CD(-2006818641);
                    bfVar8.Z(false);
                    d9VarV = null;
                } else {
                    bfVar8.CD(-896020078);
                    d9VarV = lVar3.F(pickerSheetDestination, h3Var, bfVar8, (i & 14) | ((i >> 3) & 112), 4);
                    bfVar8.Z(false);
                }
                bfVar8.Z(false);
            } else {
                bfVar8.CD(-896017901);
                d9VarV = f25.br.V(pickerSheetDestination, editCloudEnvironment3, editCloudEnvironment3.B, bVar, h3Var, bfVar8, (i & 14) | ((i >> 6) & 7168) | ((i << 6) & 57344));
                bfVar8.Z(false);
            }
            bfVar8.Z(false);
            return d9VarV;
        }
        if (pickerSheetDestination instanceof PickerSheetDestination.RemoteControlSetup) {
            bf bfVar9 = (bf) mVar;
            bfVar9.CD(-2006506005);
            Object objBV12 = bfVar9.BV();
            if (objBV12 == bsVar) {
                objBV12 = f04.dp.C7(v6Var.L, ((PickerSheetDestination.RemoteControlSetup) pickerSheetDestination).B, false);
                bfVar9.CQ(objBV12);
            }
            br2 br2Var = (br2) objBV12;
            d9 d9Var4 = new d9(g35.f.S(bl.C7(br2Var, ((PickerSheetDestination.RemoteControlSetup) pickerSheetDestination).B), bfVar9), 0, null, null, null, null, null, false, br2Var.B11(((o6.d) bfVar9.Q(cm.H)).D7() > 1.3f), false, null, false, null, null, false, i9.k.G(790362990, new cn8(v6Var, br2Var, bVar, pickerSheetDestination, h3Var, (byte) 9), bfVar9), 261758);
            bfVar9.Z(false);
            return d9Var4;
        }
        if (pickerSheetDestination instanceof PickerSheetDestination.PairedActiveSessions) {
            bf bfVar10 = (bf) mVar;
            bfVar10.CD(-2004113301);
            Iterator it = bVar.B6().iterator();
            do {
                next2 = null;
                if (!it.hasNext()) {
                    break;
                }
                next2 = it.next();
            } while (!p70.q.H(((tl) next2).C, ((PickerSheetDestination.PairedActiveSessions) pickerSheetDestination).B));
            tl tlVar = (tl) next2;
            List list = (List) bVar.B4().get(((PickerSheetDestination.PairedActiveSessions) pickerSheetDestination).B);
            if (list == null) {
                list = p52.b9.CF;
            }
            int size = list.size();
            String strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120065, size, new Object[]{Integer.valueOf(size)}, bfVar10);
            if (tlVar == null) {
                bfVar10.CD(-2003826738);
                bfVar10.Z(false);
                strQ = null;
            } else {
                bfVar10.CD(-895923565);
                strQ = tn.Q(tlVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1406d2, bfVar10));
                bfVar10.Z(false);
            }
            if (tlVar != null) {
                z10 = bVar.BN(tlVar);
            }
            boolean zW = v6Var.L.W();
            String strP2 = tlVar != null ? tn.P(tlVar) : null;
            if (strP2 == null) {
                strP2 = d37.b5.Q(bfVar10, -895913824, R.string._0_resource_name_obfuscated_res_0x7f1406ce, bfVar10, false);
            } else {
                bfVar10.CD(-895914723);
                bfVar10.Z(false);
            }
            i9.d dVarG = i9.k.G(-2114368213, new l2(strQ, strP, (byte) 9), bfVar10);
            if (((o6.d) bfVar10.Q(cm.H)).D7() > 1.3f && z10) {
                z11 = zW;
            }
            d9 d9Var5 = new d9(strP2, 0, null, null, dVarG, null, null, false, z11, false, null, false, null, null, zW, i9.k.G(2016028783, new d72.b8(v6Var, bVar, pickerSheetDestination, tlVar, h3Var, zW, z10), bfVar10), 130670);
            bfVar10.Z(false);
            return d9Var5;
        }
        if (pickerSheetDestination instanceof PickerSheetDestination.SubfolderSelection) {
            bf bfVar11 = (bf) mVar;
            bfVar11.CD(-895829165);
            PickerSheetDestination.SubfolderSelection subfolderSelection = (PickerSheetDestination.SubfolderSelection) pickerSheetDestination;
            ct2 ct2Var = subfolderSelection.B;
            List list2 = subfolderSelection.C;
            ct5 ct5Var = (ct5) ct2Var.G.get(list2);
            tl tlVar2 = ct2Var.B;
            String strP3 = tn.P(tlVar2);
            String strD = (String) p52.b2.CF(list2);
            if (strD == null && (strD = tn.D(tlVar2)) == null) {
                strD = strP3;
            }
            e6.b8 b8VarB2 = bc_.B(0, 0, bfVar11, 0, 3);
            bz bzVarK4 = c0.K(bfVar11);
            g82.s sVar4 = new g82.s(12, (i9.d) null, c0.D(j6.s.CF, bzVarK4, new bz[0], bfVar11, 6), strD);
            boolean z36 = ((o6.d) bfVar11.Q(cm.H)).D7() > 1.3f;
            if (ct5Var instanceof ct4) {
                b8Var2 = b8VarB2;
                if (((ct4) ct5Var).B.isEmpty()) {
                    b8Var2 = null;
                }
            } else {
                b8Var2 = null;
            }
            d9 d9Var6 = new d9(strD, 0, null, sVar4, null, null, i9.k.G(70157918, new h7((Object) list2, (Object) ct5Var, (Object) h3Var, (Object) subfolderSelection, (Object) ct2Var, (byte) 8), bfVar11), false, z36, false, null, false, b8Var2, null, false, i9.k.G(-1932662171, new d71.dk((Object) subfolderSelection, (Object) ct2Var, (Object) list2, (Object) ct5Var, (Object) strP3, (Object) h3Var, (Object) b8VarB2, (Object) bzVarK4, (byte) 11), bfVar11), 245302);
            bfVar11.Z(false);
            return d9Var6;
        }
        if (!(pickerSheetDestination instanceof PickerSheetDestination.BranchSelection)) {
            if (p70.q.H(pickerSheetDestination, PickerSheetDestination.BranchRepoSelection.CH)) {
                bf bfVar12 = (bf) mVar;
                bfVar12.CD(-895699646);
                d9 d9Var7 = new d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403e4, bfVar12), 0, null, null, null, null, null, false, false, false, null, false, null, null, false, i9.k.G(409367649, new fs(v6Var, h3Var, b44), bfVar12), 262014);
                bfVar12.B4();
                return d9Var7;
            }
            if (!(pickerSheetDestination instanceof PickerSheetDestination.ConnectGitHub)) {
                throw d98.fq.R(-896490239, (bf) mVar);
            }
            bf bfVar13 = (bf) mVar;
            bfVar13.CD(-1996122276);
            int i106 = (i & 112) ^ 48;
            boolean z37 = true;
            if ((i106 <= 32 || !bfVar13.L(v6Var)) && (i & 48) != 32) {
                z37 = false;
            }
            p69.b bVar9 = (p69.b) g51.r.C(bfVar13, z37, new br7(v6Var, (byte) 3));
            boolean z38 = true;
            if ((i106 <= 32 || !bfVar13.L(v6Var)) && (i & 48) != 32) {
                z38 = false;
            }
            boolean z39 = true;
            if ((((i & 14) ^ 6) <= 4 || !bfVar13.N(pickerSheetDestination)) && (i & 6) != 4) {
                z39 = false;
            }
            bv.M(bVar9, (p69.b) g51.r.C(bfVar13, z39 | z38, new bg(v6Var, pickerSheetDestination, (byte) 14)), bfVar13, 0);
            boolean zL3 = bfVar13.L(pickerSheetDestination);
            Object objBV13 = bfVar13.BV();
            if (zL3 || objBV13 == bsVar) {
                if (((PickerSheetDestination.ConnectGitHub) pickerSheetDestination).JX == z1.CH) {
                    if (v6Var.L.J()) {
                        vf vfVar = v6Var.B2;
                        z8 = true;
                        if (vfVar.P() != 1 || ((Boolean) vfVar.F.invoke()).booleanValue() || !vfVar.J() || (((Collection) vfVar.D.invoke()).isEmpty() && !vfVar.H())) {
                            z8 = false;
                        }
                    } else {
                        z8 = false;
                    }
                    z = z8;
                }
                objBV13 = Boolean.valueOf(z);
                bfVar13.CQ(objBV13);
            }
            d9 d9Var8 = new d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140410, bfVar13), 0, null, null, null, null, null, false, false, false, null, false, null, null, false, i9.k.G(1635033442, new dq(v6Var, ((Boolean) objBV13).booleanValue(), h3Var, bz9Var, pickerSheetDestination, (byte) 21), bfVar13), 262142);
            bfVar13.B4();
            return d9Var8;
        }
        bf bfVar14 = (bf) mVar;
        bfVar14.CD(-2000681601);
        f34.p pVar = v6Var.G;
        e6.b8 b8VarB3 = bc_.B(0, 0, bfVar14, 0, 3);
        PickerSheetDestination.BranchSelection branchSelection = (PickerSheetDestination.BranchSelection) pickerSheetDestination;
        boolean zL4 = bfVar14.L(branchSelection.B);
        Object objBV14 = bfVar14.BV();
        if (zL4 || objBV14 == bsVar) {
            objBV14 = h9.j.BH(Boolean.FALSE);
            bfVar14.CQ(objBV14);
        }
        c6 c6Var = (c6) objBV14;
        boolean zL5 = bfVar14.L(branchSelection.B);
        Object objBV15 = bfVar14.BV();
        if (zL5 || objBV15 == bsVar) {
            objBV15 = new g3.w((String) null, 3);
            bfVar14.CQ(objBV15);
        }
        g3.w wVar = (g3.w) objBV15;
        Iterator it2 = v6Var.B0.R().iterator();
        do {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
        } while (!p70.q.H(c56.C4(((d12) next).B), branchSelection.B));
        d12 d12Var = (d12) next;
        String str3 = branchSelection.B;
        bp2 bp2VarF = v6Var.B0.F(str3);
        boolean z40 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar14.L(v6Var)) && (i & 48) != 32) {
            z40 = false;
        }
        boolean z41 = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar14.N(pickerSheetDestination)) && (i & 6) != 4) {
            z41 = false;
        }
        boolean z42 = z40 | z41;
        boolean z43 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar14.N(h3Var)) && (i & 384) != 256) {
            z43 = false;
        }
        boolean zL6 = bfVar14.L(b8VarB3) | bfVar14.L(c6Var) | z42 | z43 | bfVar14.L(wVar) | bfVar14.L(pVar);
        Object objBV16 = bfVar14.BV();
        if (zL6 || objBV16 == bsVar) {
            objBV16 = new t(v6Var, pickerSheetDestination, h3Var, wVar, b8VarB3, c6Var, pVar);
            bfVar14.CQ(objBV16);
        }
        h9.j.P(str3, bp2VarF, (p69.j) objBV16, bfVar14);
        bz bzVarK5 = c0.K(bfVar14);
        String strS5 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403e4, bfVar14);
        g82.s sVar5 = new g82.s(12, (i9.d) null, c0.D(sVar, bzVarK5, new bz[0], bfVar14, 6), strS5);
        g98.d dVar3 = g98.d.F.JB;
        boolean zBooleanValue5 = ((Boolean) c6Var.getValue()).booleanValue();
        int i107 = R.string._0_resource_name_obfuscated_res_0x7f1407c5;
        if (zBooleanValue5) {
            i107 = R.string._0_resource_name_obfuscated_res_0x7f1412f5;
        }
        String strS6 = g35.f.S(i107, bfVar14);
        boolean zL7 = bfVar14.L(c6Var);
        Object objBV17 = bfVar14.BV();
        if (zL7 || objBV17 == bsVar) {
            objBV17 = new c1(c6Var, (byte) 7);
            bfVar14.CQ(objBV17);
        }
        d9 d9Var9 = new d9(strS5, 0, null, sVar5, null, new g82.l(dVar3, strS6, (j6.w) null, false, false, (String) null, false, 0, (String) null, (String) null, (String) null, (p69.j) null, (Object) null, (p69.k) null, (p69.b) objBV17, 32764), null, false, ((o6.d) bfVar14.Q(cm.H)).D7() > 1.3f, false, null, false, null, null, false, i9.k.G(-816298144, new cf(d12Var, v6Var, pickerSheetDestination, pVar, h3Var, b8VarB3, wVar, bzVarK5, c6Var), bfVar14), 261718);
        bfVar14.B4();
        return d9Var9;
    }

    public static final g3 C(h3 h3Var, p69.b bVar, p69.b bVar2, h9.m mVar, int i, int i24) {
        if ((i24 & 2) != 0) {
            bVar = (p69.b) g51.r.C(mVar, false, new c2((byte) 3));
        }
        if ((i24 & 4) != 0) {
            bVar2 = (p69.b) g51.r.C(mVar, false, new c2((byte) 4));
        }
        boolean z = true;
        if ((((i & 112) ^ 48) <= 32 || !((bf) mVar).L(bVar)) && (i & 48) != 32) {
            z = false;
        }
        int i39 = i & 14;
        boolean z8 = true;
        if (((i39 ^ 6) <= 4 || !((bf) mVar).N(h3Var)) && (i & 6) != 4) {
            z8 = false;
        }
        f25.l lVarB0 = f25.br.B0(h3Var, null, (p69.b) g51.r.C(mVar, z8 | z, new e04.s(bVar, h3Var, (byte) 3)), mVar, i39, 6);
        c6 c6VarBS = h9.j.BS(bVar2, mVar);
        bf bfVar = (bf) mVar;
        boolean zL = bfVar.L(lVarB0);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new g3(lVarB0, new c1(c6VarBS, (byte) 8));
            bfVar.CQ(objBV);
        }
        return (g3) objBV;
    }
}
