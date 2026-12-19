package com.anthropic.claude.code.remote.devices;

import com.anthropic.claude.code.remote.devices.DeviceSessionsSheetDestination;
import d37.b5;
import d37.ht;
import d48.cm;
import d56.b3;
import d64.cl;
import d71.h7;
import d71.m1;
import d71.p7;
import d72.lg;
import d98.bf4;
import d99.bc_;
import e4.cz;
import e4.d3;
import e4.dn;
import e4.q;
import e6.b8;
import f16.bh8;
import f19.f4;
import f19.gv;
import f19.hm;
import f19.k2;
import f20.bl;
import f20.bw;
import f20.c2;
import f20.c3;
import f20.c4;
import f20.c5;
import f20.c6;
import f20.c8;
import f20.c9;
import f20.dc;
import f20.t;
import h0.kt;
import h01.bm;
import h02.bb;
import h02.r;
import h14.b4;
import h14.dq;
import h14.dv;
import h14.fw;
import h14.gz;
import h14.h3;
import h14.h9;
import h9.bf;
import h9.bs;
import h9.cf;
import h9.ct;
import h9.j;
import h9.l;
import h9.m;
import i36.bj;
import j18.tl;
import j18.tn;
import j6.s;
import j6.w;
import j93.br;
import java.util.List;
import java.util.Map;
import k3.c1;
import k51.bz;
import k51.c0;
import k56.cr;
import k61.h;
import m90.jm;
import n1.x;
import o80.k;
import org.chromium.net.R;
import p51.b2;
import p69.g;
import p92.p;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public static final void B(w wVar, c1 c1Var, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(22906302);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, c1Var, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            r.C(bb.B(!com.anthropic.claude.ui.utils.motion.c.B(bfVar), bfVar, 0), dn.K(dn.H(wVar, 1.0f), 72.0f), 0.0f, c1Var, bfVar, (iB5 << 9) & 7168, 4);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hm(c1Var, wVar, i, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x012b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x0207  */
    public static final void C(tl tlVar, c6 c6Var, p69.b bVar, g gVar, p69.b bVar2, g gVar2, g gVar3, i9.d dVar, fw fwVar, w wVar, b8 b8Var, boolean z, h9.c6 c6Var2, m mVar, int i, int i24) {
        boolean z8;
        List list;
        p69.b bVarB2;
        w wVarL;
        boolean z10;
        boolean z11;
        boolean z12;
        bf bfVar = (bf) mVar;
        bfVar.CG(1425983434);
        int iG3 = g51.d.G3(bfVar, wVar, i, 512, g51.d.F9(bfVar, fwVar, i, g51.d.GT(bfVar, dVar, i, g51.d.GQ(bfVar, gVar3, i, g51.d.GM(bfVar, gVar2, i, g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, gVar, i, g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, c6Var, i, g51.d.G5(bfVar, tlVar, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.L(b8Var) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= bfVar.L(c6Var2) ? 256 : 128;
        }
        if ((306783379 & iG3) == 306783378) {
            z8 = (i39 & 147) != 146;
        }
        if (bfVar.C1(z8, iG3 & 1)) {
            bfVar.C6();
            int i100 = i & 1;
            s sVar = s.CF;
            if (i100 == 0 || bfVar.BC()) {
                wVar = sVar;
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1406d2, bfVar);
            g gVar4 = (g) g51.r.C(bfVar, g51.r.D(iG3, 1048576), new c8(gVar3, (byte) 0));
            if (c6Var instanceof c5) {
                list = ((c5) c6Var).B;
            } else if (c6Var instanceof c4) {
                list = ((c4) c6Var).B;
            } else {
                if (!c6Var.equals(c2.CH) && !c6Var.equals(c3.CH)) {
                    k.X();
                    return;
                }
                list = null;
            }
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1405cf, bfVar);
            boolean z13 = c6Var instanceof c4;
            if (z13) {
                bfVar.CD(-47223205);
                h hVarBJ = k26.h.BJ(bfVar);
                String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141301, bfVar);
                c4 c4Var = (c4) c6Var;
                Boolean boolValueOf = Boolean.valueOf(c4Var.C);
                if ((iG3 & 112) != 32) {
                    z12 = false;
                    if ((iG3 & 64) != 0 && bfVar.N(c6Var)) {
                        z12 = true;
                    }
                } else {
                    z12 = true;
                }
                j.L(bfVar, boolValueOf, (p69.j) g51.r.C(bfVar, g51.r.D(i39, 256) | z12 | bfVar.L(hVarBJ) | bfVar.L(strS2) | bfVar.L(strS3), new cm((Object) c6Var, (Object) c6Var2, (Object) hVarBJ, (Object) strS2, (Object) strS3, (byte) 16)));
                bVarB2 = k61.w.B2(c4Var.C, strS2, bVar, bfVar, iG3 & 896);
                bfVar.Z(false);
            } else {
                bfVar.CD(-46481251);
                bfVar.Z(false);
                bVarB2 = bVar;
            }
            bz bzVarK = c0.K(bfVar);
            if (z13) {
                bfVar.CD(275605062);
                wVarL = c0.L(sVar, bzVarK, bfVar, 6);
                bfVar.Z(false);
            } else {
                bfVar.CD(275606130);
                bfVar.Z(false);
                wVarL = sVar;
            }
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = b5.D(bfVar);
            }
            w wVarD = c0.D(k56.b.D(sVar, (e2.s) objBV, new c26.b5((byte) 13), bVar2), bzVarK, new bz[0], bfVar, 0);
            d3 d3VarD = q.D(0.0f, fwVar.D, 0.0f, fwVar.C, 5);
            w wVarH = dn.H(wVar, 1.0f);
            if (list != null) {
                z10 = list.isEmpty();
            }
            w wVarB9 = bm.B9(wVarH, z10, bfVar, 0);
            boolean zN = bfVar.N(tlVar) | g51.r.D(i39, 32) | g51.r.D(iG3, 67108864) | bfVar.L(wVarD) | g51.r.D(iG3, 16384);
            if ((iG3 & 112) != 32) {
                z11 = false;
                if ((iG3 & 64) != 0 && bfVar.N(c6Var)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            dv.F(wVarB9, b8Var, d3VarD, null, null, 0, 0, (g) g51.r.C(bfVar, g51.r.D(iG3, 256) | zN | z11 | bfVar.L(strS2) | bfVar.L(bVarB2) | bfVar.L(wVarL) | bfVar.N(list) | g51.r.D(iG3, 2048) | bfVar.L(gVar4) | g51.r.D(iG3, 8519680) | bfVar.L(strS), new c9(z, c6Var, list, fwVar, wVarD, tlVar, bVar2, bVar, strS2, bVarB2, wVarL, gVar, gVar4, gVar2, dVar, strS)), bfVar, (i39 << 3) & 112, 120);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cl(tlVar, c6Var, bVar, gVar, bVar2, gVar2, gVar3, dVar, fwVar, wVar, b8Var, z, c6Var2, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00af  */
    public static final void D(final f20.bf bfVar, final String str, final Map map, final List list, final Map map2, final boolean z, final boolean z8, final p69.b bVar, final g gVar, final g gVar2, final g gVar3, final p69.b bVar2, final h7 h7Var, final p69.j jVar, final p69.b bVar3, final i9.d dVar, final g gVar4, final g gVar5, final boolean z10, m mVar, final int i, final int i24) {
        boolean z11;
        bf bfVar2 = (bf) mVar;
        bfVar2.CG(-1178254831);
        int iH1 = g51.d.H1(bfVar2, gVar2, i, g51.d.GX(bfVar2, gVar, i, g51.d.GT(bfVar2, bVar, i, g51.d.DC(bfVar2, z8, i, g51.d.CV(bfVar2, z, i, g51.d.HJ(bfVar2, map2, i, g51.d.HF(bfVar2, list, i, g51.d.HB(bfVar2, map, i, g51.d.V(bfVar2, str, i, g51.d.F(bfVar2, bfVar, i, i))))))))));
        int iGQ = g51.d.GQ(bfVar2, gVar4, i24, g51.d.GM(bfVar2, dVar, i24, g51.d.GJ(bfVar2, bVar3, i24, g51.d.GF(bfVar2, jVar, i24, g51.d.GB(bfVar2, h7Var, i24, g51.d.G7(bfVar2, bVar2, i24, g51.d.G5(bfVar2, gVar3, i24, i24)))))));
        if ((12582912 & i24) == 0) {
            iGQ |= bfVar2.N(gVar5) ? 8388608 : 4194304;
        }
        if ((100663296 & i24) == 0) {
            iGQ |= bfVar2.M(z10) ? 67108864 : 33554432;
        }
        if ((iH1 & 306783379) == 306783378) {
            z11 = (38347923 & iGQ) != 38347922;
        }
        if (bfVar2.C1(z11, iH1 & 1)) {
            Object objBV = bfVar2.BV();
            bs bsVar = l.B;
            if (objBV == bsVar) {
                objBV = j.BH(null);
                bfVar2.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            DeviceSessionsSheetDestination.Dismissed dismissed = DeviceSessionsSheetDestination.Dismissed.INSTANCE;
            d37.bf bfVar3 = new d37.bf(bVar3, c6Var, (byte) 27);
            String strL = l01.b.L(p70.b8.B(DeviceSessionsSheetDestination.class));
            Object objBV2 = bfVar2.BV();
            if (objBV2 == bsVar) {
                objBV2 = f20.s.CH;
                bfVar2.CQ(objBV2);
            }
            g gVar6 = (g) objBV2;
            Object objBV3 = bfVar2.BV();
            if (objBV3 == bsVar) {
                objBV3 = t.CJ;
                bfVar2.CQ(objBV3);
            }
            p69.b bVar4 = (p69.b) objBV3;
            Object objBV4 = bfVar2.BV();
            if (objBV4 == bsVar) {
                objBV4 = t.CK;
                bfVar2.CQ(objBV4);
            }
            Object objBV5 = bfVar2.BV();
            if (objBV5 == bsVar) {
                objBV5 = new bf4(dismissed, (byte) 18);
                bfVar2.CQ(objBV5);
            }
            l08.j jVarBK = k28.b.BK(strL, true, null, null, dismissed, (p69.b) objBV5, bfVar2);
            bfVar2.CD(-2109816291);
            bj.F(jVarBK, null, bfVar2, 8, 2);
            bfVar2.Z(false);
            b4 b4VarBM = g04.b.BM(strL, bfVar2);
            boolean zN = bfVar2.N(b4VarBM) | bfVar2.N(jVarBK);
            Object objBV6 = bfVar2.BV();
            if (zN || objBV6 == bsVar) {
                objBV6 = new bc_(b4VarBM, jVarBK, dismissed, (byte) 12);
                bfVar2.CQ(objBV6);
            }
            p69.b bVar5 = (p69.b) objBV6;
            bfVar2.CD(-437761250);
            g04.b.H(jVarBK, strL, bVar5, bfVar2, 8);
            bfVar2.Z(false);
            Object objBV7 = bfVar2.BV();
            if (objBV7 == bsVar) {
                objBV7 = h0.ct.M(0, bfVar2);
            }
            cf cfVar = (cf) objBV7;
            Object objBV8 = bfVar2.BV();
            if (objBV8 == bsVar) {
                objBV8 = j.BH(null);
                bfVar2.CQ(objBV8);
            }
            h9.c6 c6Var2 = (h9.c6) objBV8;
            boolean zL = bfVar2.L(bVar5) | bfVar2.L(null);
            Object objBV9 = bfVar2.BV();
            byte b = 20;
            if (zL || objBV9 == bsVar) {
                objBV9 = new d37.b8(bVar5, (byte) 20);
                bfVar2.CQ(objBV9);
            }
            g04.b.J(c6Var2, strL, jVarBK, cfVar, h9.CF, null, gz.CG, gVar6, false, bVar4, null, b4VarBM, (p69.b) objBV9, new e58.c1(bVar5, bfVar3, b), bfVar2, 28166, 0);
            boolean zL2 = bfVar2.L(jVarBK);
            Object objBV10 = bfVar2.BV();
            if (zL2 || objBV10 == bsVar) {
                objBV10 = new h3(jVarBK, c6Var2, cfVar, b4VarBM, bVar5);
                bfVar2.CQ(objBV10);
            }
            final h3 h3Var = (h3) objBV10;
            p69.b bVar6 = (p69.b) bfVar2.Q(br.C);
            final p69.b bVar7 = (p69.b) g51.r.C(bfVar2, bfVar2.L(bVar6) | bfVar2.N(h3Var) | g51.r.D(iGQ, 32), new bh8(bVar6, (Object) h3Var, (Object) bVar2, (Object) c6Var, (byte) 19));
            Object objBV11 = bfVar2.BV();
            if (objBV11 == bsVar) {
                objBV11 = jm.B(-2, 0, null, 6);
                bfVar2.CQ(objBV11);
            }
            p pVar = (p) objBV11;
            final g gVar7 = (g) g51.r.C(bfVar2, bfVar2.N(pVar), new e50.k(pVar, (byte) 10));
            j.L(bfVar2, b2.B, (p69.j) g51.r.C(bfVar2, bfVar2.N(h3Var), new d(h3Var)));
            Object objBV12 = bfVar2.BV();
            if (objBV12 == bsVar) {
                tl tlVarC0 = bl.C0(bfVar, str);
                objBV12 = j.BH(tlVarC0 != null ? tlVarC0.C : null);
                bfVar2.CQ(objBV12);
            }
            final h9.c6 c6Var3 = (h9.c6) objBV12;
            boolean zD = g51.r.D(iH1, 1048576);
            Object objBV13 = bfVar2.BV();
            if (zD || objBV13 == bsVar) {
                objBV13 = j.BH(Boolean.FALSE);
                bfVar2.CQ(objBV13);
            }
            final h9.c6 c6Var4 = (h9.c6) objBV13;
            final tl tlVarC1 = bl.C0(bfVar, (String) c6Var3.getValue());
            if (tlVarC1 == null) {
                ct ctVarB5 = bfVar2.B5();
                if (ctVarB5 != null) {
                    final byte b44 = 0;
                    ctVarB5.F = new p69.j() { // from class: f20.cc
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i24;
                            int i100 = i;
                            switch (b56) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i100 | 1);
                                    int iC3 = h9.j.C2(i39);
                                    com.anthropic.claude.code.remote.devices.f.D(bfVar, str, map, list, map2, z, z8, bVar, gVar, gVar2, gVar3, bVar2, h7Var, jVar, bVar3, dVar, gVar4, gVar5, z10, (h9.m) obj, iC2, iC3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i100 | 1);
                                    int iC5 = h9.j.C2(i39);
                                    com.anthropic.claude.code.remote.devices.f.D(bfVar, str, map, list, map2, z, z8, bVar, gVar, gVar2, gVar3, bVar2, h7Var, jVar, bVar3, dVar, gVar4, gVar5, z10, (h9.m) obj, iC4, iC5);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            dq.G(h3Var, null, null, false, false, 0.0f, null, pVar, null, null, false, new p69.k() { // from class: f20.cd
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    h14.d9 d9Var;
                    boolean zBD;
                    DeviceSessionsSheetDestination deviceSessionsSheetDestination = (DeviceSessionsSheetDestination) obj;
                    int iIntValue = ((Integer) obj3).intValue();
                    h9.bf bfVar4 = (h9.bf) ((h9.m) obj2);
                    bfVar4.CD(1442983107);
                    boolean z12 = false;
                    if (deviceSessionsSheetDestination.equals(DeviceSessionsSheetDestination.Dismissed.INSTANCE)) {
                        bfVar4.CD(-417823718);
                        bfVar4.Z(false);
                        d9Var = null;
                    } else {
                        boolean zEquals = deviceSessionsSheetDestination.equals(DeviceSessionsSheetDestination.DeviceSessions.INSTANCE);
                        tl tlVar = tlVarC1;
                        h3 h3Var2 = h3Var;
                        bf bfVar5 = bfVar;
                        if (zEquals) {
                            bfVar4.CD(-417623860);
                            bw bwVarC1 = bl.C1(tlVar, ((Boolean) gVar.invoke(tlVar)).booleanValue());
                            e6.b8 b8VarB = e6.bc_.B(0, 0, bfVar4, 0, 3);
                            boolean zEquals2 = bwVarC1.equals(bs.CH);
                            p69.g gVar8 = gVar5;
                            if (gVar8 == null || bwVarC1.equals(bv.CH)) {
                                bfVar4.CD(-417201459);
                                bfVar4.Z(false);
                                zBD = false;
                            } else {
                                bfVar4.CD(-430915265);
                                bfVar4.C8(-567647480, tlVar.C);
                                zBD = k67.bc_.BD(zEquals2, bfVar4);
                                bfVar4.Z(false);
                                bfVar4.Z(false);
                            }
                            p69.b bVar8 = (p69.b) g51.r.C(bfVar4, bfVar4.N(h3Var2), new f19.br(h3Var2, (byte) 7));
                            String str2 = bfVar5.B;
                            boolean z13 = false;
                            if (zBD) {
                                bfVar4.CD(-567632511);
                                z13 = ((o6.d) bfVar4.Q(m4.cm.H)).D7() > 1.3f;
                                bfVar4.Z(false);
                            } else {
                                bfVar4.CD(-416737420);
                                bfVar4.Z(false);
                            }
                            p69.g gVar9 = gVar3;
                            p69.b bVar9 = bVar7;
                            z12 = false;
                            d9Var = new h14.d9(str2, 0, null, null, null, null, i9.k.G(690067642, new e02.j(zBD, bwVarC1, gVar9, bVar9), bfVar4), false, z13, false, null, false, b8VarB, null, true, i9.k.G(2100366017, new cf(zBD, map, tlVar, zEquals2, gVar2, gVar4, jVar, gVar7, gVar9, bVar9, b8VarB, gVar8, bfVar5, list, z, z8, z10, bVar, bVar8, dVar, c6Var4), bfVar4), 114238);
                            bfVar4.Z(false);
                        } else {
                            boolean zEquals3 = deviceSessionsSheetDestination.equals(DeviceSessionsSheetDestination.RemoteControlSetup.INSTANCE);
                            h9.c6 c6Var5 = c6Var3;
                            if (zEquals3) {
                                bfVar4.CD(-567525126);
                                boolean zN2 = bfVar4.N(h3Var2);
                                int i39 = (iIntValue & 14) ^ 6;
                                boolean z14 = true;
                                if ((i39 <= 4 || !bfVar4.N(deviceSessionsSheetDestination)) && (iIntValue & 6) != 4) {
                                    z14 = false;
                                }
                                p69.g gVar10 = (p69.g) g51.r.C(bfVar4, z14 | zN2, new c7(h3Var2, deviceSessionsSheetDestination, c6Var5, (byte) 1));
                                boolean zN3 = bfVar4.N(h3Var2);
                                boolean z15 = true;
                                if ((i39 <= 4 || !bfVar4.N(deviceSessionsSheetDestination)) && (iIntValue & 6) != 4) {
                                    z15 = false;
                                }
                                d9Var = (h14.d9) h7Var.invoke(gVar10, (p69.b) g51.r.C(bfVar4, z15 | zN3, new k2(h3Var2, deviceSessionsSheetDestination, (byte) 5)), bfVar4, 0);
                                bfVar4.Z(false);
                            } else {
                                if (!deviceSessionsSheetDestination.equals(DeviceSessionsSheetDestination.DeviceDirectories.INSTANCE)) {
                                    throw d37.b5.W(-567664367, false, bfVar4);
                                }
                                bfVar4.CD(-413053158);
                                d9Var = new h14.d9(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1404a7, bfVar4), 0, null, null, null, null, null, false, false, false, null, false, null, null, true, i9.k.G(718558079, new f13.c2(tlVar, bfVar5, map2, h3Var2, deviceSessionsSheetDestination, c6Var5, (byte) 6), bfVar4), 130942);
                                bfVar4.Z(false);
                            }
                        }
                    }
                    bfVar4.Z(z12);
                    return d9Var;
                }
            }, bfVar2, 0, 0, 1918);
        } else {
            bfVar2.C4();
        }
        ct ctVarB6 = bfVar2.B5();
        if (ctVarB6 != null) {
            final byte b56 = 1;
            ctVarB6.F = new p69.j() { // from class: f20.cc
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i24;
                    int i100 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            int iC3 = h9.j.C2(i39);
                            com.anthropic.claude.code.remote.devices.f.D(bfVar, str, map, list, map2, z, z8, bVar, gVar, gVar2, gVar3, bVar2, h7Var, jVar, bVar3, dVar, gVar4, gVar5, z10, (h9.m) obj, iC2, iC3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i100 | 1);
                            int iC5 = h9.j.C2(i39);
                            com.anthropic.claude.code.remote.devices.f.D(bfVar, str, map, list, map2, z, z8, bVar, gVar, gVar2, gVar3, bVar2, h7Var, jVar, bVar3, dVar, gVar4, gVar5, z10, (h9.m) obj, iC4, iC5);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void F(tl tlVar, p69.b bVar, w wVar, boolean z, m mVar, int i, int i24) {
        h13.p pVarN;
        bf bfVar = (bf) mVar;
        bfVar.CG(-674078332);
        if (g51.d.JC(bfVar, g51.d.C6(bfVar, z, i, i24, g51.d.BN(bfVar, wVar, i, i24, g51.d.G7(bfVar, bVar, i, g51.d.G5(bfVar, tlVar, i, i)))))) {
            if ((i24 & 4) != 0) {
                wVar = s.CF;
            }
            boolean z8 = !tn.L(tlVar);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1404e0, bfVar);
            if (z) {
                bfVar.CD(750796816);
                pVarN = dc.F(1, bfVar, 6);
            } else {
                bfVar.CD(750799146);
                pVarN = h12.c.N(1, bfVar, 54);
            }
            bfVar.Z(false);
            h12.r.N(48, 0, bfVar, i9.k.G(1339758999, new f4(z, tlVar, z8), bfVar), x.C(cr.N(h13.t.J(h13.t.G(wVar, pVarN, 0.0f), null, bfVar, 0, 3), false, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14048a, bfVar), new n1.r(0), null, bVar, 9), false, (g) g51.r.C(bfVar, bfVar.M(z8) | bfVar.L(strS), new b3(z8, strS, (byte) 13))));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ht(tlVar, bVar, wVar, z, i, i24);
        }
    }

    public static final void G(bw bwVar, g gVar, p69.b bVar, w wVar, cz czVar, m mVar, int i) {
        s sVar = s.CF;
        bf bfVar = (bf) mVar;
        bfVar.CG(357036349);
        int iCH = g51.d.CH(bfVar, czVar, i, 8, g51.d.C5(bfVar, wVar, i, 8, g51.d.GB(bfVar, bVar, i, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, bwVar, i, i)))));
        if (g51.d.J8(bfVar, iCH)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                wVar = sVar;
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            byte b = 9;
            g51.h.B(bfVar, q.B8(q.B5(dn.H(wVar, 1.0f), czVar), 0.0f, 8.0f, 1), e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1417c9, bfVar);
            f20.bs bsVar = f20.bs.CH;
            boolean z = !bwVar.equals(bsVar);
            w wVarH = dn.H(sVar, 1.0f);
            i9.d dVar = bl.T;
            if (dVar == null) {
                dVar = new i9.d(107196677, new f19.h7((byte) 18), false);
                bl.T = dVar;
            }
            g86.w.C(strS, wVarH, z, dVar, null, null, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar, g51.r.D(iCH, 260) | g51.r.D(iCH, 32), new gv(bwVar, bVar, gVar, b)), bfVar, 3120, 0, 8176);
            if (bwVar.equals(bsVar)) {
                bfVar.CD(-890236452);
                String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140480, bfVar);
                j93.b3 b3Var = j93.b4.B;
                kt.C(strS2, dn.H(sVar, 1.0f), j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 48, 0, 130040);
                bfVar.Z(false);
            } else {
                bfVar.CD(-889919973);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f13.bw((Object) bwVar, gVar, (Object) bVar, (Object) wVar, (Object) czVar, i, (byte) 17);
        }
    }

    public static final void H(boolean z, boolean z8, p69.b bVar, w wVar, i9.d dVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1092809191);
        int iGJ = g51.d.GJ(bfVar, dVar, i, g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z8, i, g51.d.G(bfVar, z, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            h17.m mVarC7 = h01.bs.C7(null, bfVar, 1);
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            p90.b8 b8Var = (p90.b8) objBV;
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1406d0, bfVar);
            h01.bs.H(mVarC7, i9.k.G(-295806770, new d52.c((Object) b8Var, (Object) mVarC7, z, (Object) bVar, (byte) 21), bfVar), k0.l.C(wVar, z ? 0.5f : 1.0f), z8, false, null, null, i9.k.G(-581579604, new m1(dVar, x.C(s.CF, false, (g) g51.r.C(bfVar, g51.r.D(iGJ, 36) | bfVar.L(strS) | g51.r.D(iGJ, 256), new p7(z, z8, (Object) strS, (Object) bVar, (byte) 3))), (byte) 3), bfVar), bfVar, ((iGJ << 6) & 7168) | 12582960, 112);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new lg(z, z8, bVar, wVar, (Object) dVar, i, (byte) 8);
        }
    }
}
