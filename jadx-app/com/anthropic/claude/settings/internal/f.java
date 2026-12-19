package com.anthropic.claude.settings.internal;

import d37.b5;
import d98.bf6;
import f33.hq;
import f34.dd;
import g86.bj;
import g90.d2;
import h0.ct;
import h0.jh;
import h01.b1;
import h12.r;
import h29.c5;
import h48.db;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.j;
import h9.l;
import h9.m;
import i33.bl;
import i59.g;
import i82.bq;
import i82.bz;
import j01.c3;
import j03.bw;
import j20.c8;
import j23.p;
import j27.k;
import j32.bc_;
import j32.bd;
import j6.s;
import j6.w;
import j73.bg;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m4.cg;
import m4.cm;
import org.chromium.net.R;
import p52.b2;
import p52.v;
import p70.q;
import p90.b8;
import p90.bp;
import p90.cx;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f {
    public static final void B(i59.d dVar, w wVar, m mVar, int i) {
        Object next;
        bf bfVar = (bf) mVar;
        bfVar.CG(948902601);
        int iB5 = g51.d.B5(bfVar, wVar, i, 2, g51.d.H4(bfVar, dVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            List listT = v.T(new j32.b(null, "None", "use real API"), new j32.b("verified", "Verified", "18+"), new j32.b("supervised", "Supervised", "blocked"), new j32.b("declared_adult", "Declared adult", "18+, self-asserted"), new j32.b("declared_minor", "Declared minor", "<18, self-asserted, blocked"), new j32.b("declared", "Declared", "self-asserted, straddles 18 or unspecified"), new j32.b("unknown", "Unknown", null), new j32.b("retryable_error", "Retryable error", null), new j32.b("skipped", "Skipped", null), new j32.b("must_verify", "Must verify", "blocked if the must-verify stop is on"));
            g gVar = (g) dVar;
            String str = (String) gVar.T.B(gVar, g.V[13]);
            Iterator it = listT.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (!q.H(((j32.b) next).B, str));
            j32.b bVar = (j32.b) next;
            if (bVar == null) {
                bVar = (j32.b) b2.C1(listT);
            }
            String str2 = bVar.D;
            String strT = bVar.C;
            if (str2 != null) {
                strT = ct.T(strT, " (", str2, ")");
            }
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            b1 b1Var = new b1(1, 2);
            boolean zBooleanValue = ((Boolean) c6Var.getValue()).booleanValue();
            wVar = s.CF;
            r.L(null, "Age signals override", (p69.b) g51.r.C(bfVar, false, new k(c6Var, (byte) 9)), wVar, false, false, null, null, 0, null, null, Integer.MAX_VALUE, null, null, 0L, i9.k.G(1139732797, new p(strT, (byte) 5), bfVar), b1Var, zBooleanValue, (p69.b) g51.r.C(bfVar, false, new k(c6Var, (byte) 10)), i9.k.G(1221810083, new bz((Object) c6Var, (Object) listT, str, (Object) dVar, (byte) 10), bfVar), null, null, null, null, null, false, null, bfVar, ((iB5 << 6) & 7168) | 438, 907739184, 0, 133199856);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c8(dVar, wVar, i, (byte) 12);
        }
    }

    public static final void C(String str, String str2, jh jhVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1004272159);
        int iBB = g51.d.BB(bfVar, jhVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            cg cgVar = (cg) bfVar.Q(cm.F);
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            b8 b8Var = (b8) objBV;
            String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f14140c, new Object[]{str}, bfVar);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14140d, bfVar);
            r.L(null, str, (p69.b) g51.r.C(bfVar, bfVar.N(b8Var) | bfVar.N(cgVar) | g51.r.D(iBB, 288) | bfVar.L(strT) | bfVar.L(strS), new db(b8Var, cgVar, str2, jhVar, strT, strS)), null, false, false, null, str2, Integer.MAX_VALUE, null, null, Integer.MAX_VALUE, null, null, 0L, null, null, false, null, null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1413e2, bfVar), null, null, null, null, false, null, bfVar, ((iBB << 3) & 112) | 100663302 | ((iBB << 18) & 29360128), 48, 0, 133166712);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j24.c8((Object) str, (Object) str2, (Object) jhVar, i, (byte) 10);
        }
    }

    public static final void D(p69.b bVar, l08.j jVar, w wVar, i59.d dVar, c68.b1 b1Var, String str, m mVar, int i) {
        int i24;
        j35.d dVar2 = j35.d.B;
        bf bfVar = (bf) mVar;
        bfVar.CG(1740914930);
        int iHN = g51.d.HN(bfVar, b1Var, i, 120, g51.d.HK(bfVar, dVar, i, 120, g51.d.C5(bfVar, wVar, i, 120, g51.d.HB(bfVar, dVar2, i, g51.d.H7(bfVar, jVar, i, g51.d.G5(bfVar, bVar, i, i))))));
        if ((i & 1572864) == 0) {
            iHN |= 524288;
        }
        if (g51.d.JD(bfVar, iHN)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                dVar = (i59.d) g17.b.C(i59.d.class, bfVar);
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                k32.c8 c8Var = (k32.c8) g17.b.C(k32.c8.class, bfVar);
                str = c8Var != null ? c8Var.B : null;
                i24 = (-4186113) & iHN;
                wVar = s.CF;
            } else {
                bfVar.C4();
                i24 = (-4186113) & iHN;
            }
            bfVar.B0();
            c68.b1 b1Var2 = b1Var;
            l01.b.D((p69.g) g51.r.C(bfVar, bfVar.N(b1Var2), new bc_(b1Var2, (byte) 0)), bfVar, 0);
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = b5.F(bfVar);
            }
            jh jhVar = (jh) objBV;
            j58.f.F(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14144c, bfVar), bVar, wVar, null, null, null, i9.k.G(248849214, new bq(jhVar, (byte) 8), bfVar), null, null, false, 0, i9.k.G(2074252141, new bz(jVar, str, dVar, jhVar), bfVar), bfVar, ((i24 >> 3) & 896) | ((i24 << 3) & 112) | 1572864, 48, 1976);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j32.b8(bVar, jVar, wVar, dVar, b1Var, str, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:29:0x010d  */
    /* JADX WARN: Code duplicated, block: B:38:0x01c0  */
    public static final void F(final jh jhVar, bg bgVar, dd ddVar, com.anthropic.claude.code.remote.stores.b bVar, final bl blVar, bd bdVar, m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        final bd bdVar2 = bdVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1243061557);
        int iHN = g51.d.HN(bfVar, bdVar2, i, 32, g51.d.HJ(bfVar, blVar, i, g51.d.BT(bfVar, bVar, i, g51.d.GB(bfVar, ddVar, i, g51.d.H7(bfVar, bgVar, i, g51.d.F(bfVar, jhVar, i, i))))));
        if (g51.d.J5(bfVar, iHN)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
                p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.N(b2Var), new d43.k(b2Var, (byte) 28));
                bdVar2 = (bd) l01.b.Q(p70.b8.B(bd.class), l01.b.L(p70.b8.B(bd.class)), null, gVar, bfVar, 4);
            } else {
                bfVar.C4();
            }
            int i24 = iHN & (-458753);
            bfVar.B0();
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (objBV == bsVar) {
                objBV = j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            final b8 b8Var = (b8) objBV;
            g16.b2 b2Var2 = (g16.b2) bfVar.Q(g17.b.B);
            final byte b = 1;
            final byte b44 = 0;
            if (blVar != null) {
                bfVar.CD(-838337446);
                boolean zBooleanValue = ((Boolean) blVar.Z.getValue()).booleanValue();
                int i39 = 57344 & i24;
                if (i39 != 16384) {
                    z8 = false;
                    if ((i24 & 32768) != 0 && bfVar.N(blVar)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                r.Q(null, "Time and focus: Force quiet-hours notice", zBooleanValue, (p69.g) g51.r.C(bfVar, z8, new p69.g() { // from class: j32.b7
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b56 = b44;
                        p51.b2 b2Var3 = p51.b2.B;
                        bl blVar2 = blVar;
                        Boolean bool = (Boolean) obj;
                        switch (b56) {
                            case 0:
                                boolean zBooleanValue2 = bool.booleanValue();
                                blVar2.Z.setValue(bool);
                                i58.p pVarB = blVar2.B.B();
                                pVarB.B.putBoolean("debug_force_quiet_hours", zBooleanValue2);
                                pVarB.B();
                                break;
                            default:
                                boolean zBooleanValue3 = bool.booleanValue();
                                blVar2.B0.setValue(bool);
                                i58.p pVarB2 = blVar2.B.B();
                                pVarB2.B.putBoolean("debug_force_break", zBooleanValue3);
                                pVarB2.B();
                                break;
                        }
                        return b2Var3;
                    }
                }), null, null, null, false, false, null, false, Integer.MAX_VALUE, null, bfVar, 54, 48, 6128);
                boolean zBooleanValue2 = ((Boolean) blVar.B0.getValue()).booleanValue();
                if (i39 != 16384) {
                    z10 = false;
                    if ((i24 & 32768) != 0 && bfVar.N(blVar)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                r.Q(null, "Time and focus: Force break suggestion", zBooleanValue2, (p69.g) g51.r.C(bfVar, z10, new p69.g() { // from class: j32.b7
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b56 = b;
                        p51.b2 b2Var3 = p51.b2.B;
                        bl blVar2 = blVar;
                        Boolean bool = (Boolean) obj;
                        switch (b56) {
                            case 0:
                                boolean zBooleanValue3 = bool.booleanValue();
                                blVar2.Z.setValue(bool);
                                i58.p pVarB = blVar2.B.B();
                                pVarB.B.putBoolean("debug_force_quiet_hours", zBooleanValue3);
                                pVarB.B();
                                break;
                            default:
                                boolean zBooleanValue4 = bool.booleanValue();
                                blVar2.B0.setValue(bool);
                                i58.p pVarB2 = blVar2.B.B();
                                pVarB2.B.putBoolean("debug_force_break", zBooleanValue4);
                                pVarB2.B();
                                break;
                        }
                        return b2Var3;
                    }
                }), null, null, null, false, false, null, false, Integer.MAX_VALUE, null, bfVar, 54, 48, 6128);
                bfVar.Z(false);
            } else {
                bfVar.CD(-837694537);
                bfVar.Z(false);
            }
            r.Q(null, "Experience: Bypass rate-limit/cooldown rules", bdVar2.CH.X(), (p69.g) g51.r.C(bfVar, bfVar.N(bdVar2), new bw(bdVar2, (byte) 23)), null, null, null, false, false, null, false, Integer.MAX_VALUE, null, bfVar, 54, 48, 6128);
            r.L(null, "Experience: Retrigger experience request", (p69.b) g51.r.C(bfVar, bfVar.N(bdVar2) | bfVar.N(b8Var) | g51.r.D(i24, 4), new p69.b() { // from class: j32.b9
                @Override // p69.b
                public final Object invoke() {
                    byte b56 = b44;
                    p51.b2 b2Var3 = p51.b2.B;
                    jh jhVar2 = jhVar;
                    p90.b8 b8Var2 = b8Var;
                    bd bdVar3 = bdVar2;
                    switch (b56) {
                        case 0:
                            h29.b7 b7Var = bdVar3.CH;
                            for (h29.b0 b0Var : b7Var.BG) {
                                b0Var.F(null);
                                b0Var.D(p52.b9.CF);
                            }
                            p52.bb bbVar = p52.bb.CF;
                            b7Var.BV = bbVar;
                            b7Var.V.setValue(bbVar);
                            b7Var.BP = null;
                            b7Var.BQ = false;
                            c5 c5Var = b7Var.BM;
                            cx cxVar = c5Var.K;
                            if (cxVar != null) {
                                cxVar.J(null);
                            }
                            c5Var.H.clear();
                            c5Var.J.clear();
                            c5Var.L = false;
                            c5Var.M = null;
                            bp bpVar = b7Var.BK;
                            if (bpVar != null) {
                                bpVar.B();
                            }
                            b7Var.BH.setValue(null);
                            b7Var.BL = bbVar;
                            cx cxVar2 = b7Var.BZ;
                            if (cxVar2 != null) {
                                cxVar2.J(null);
                            }
                            b7Var.BZ = null;
                            b7Var.BW.setValue(null);
                            b7Var.BV(false);
                            c09.b6 b6Var = b7Var.R;
                            ((Set) b6Var.CG).clear();
                            ((Set) b6Var.CH).clear();
                            ((Set) b6Var.CJ).clear();
                            ((Set) b6Var.CK).clear();
                            ((LinkedHashSet) b6Var.CN).clear();
                            ((Map) b6Var.CL).clear();
                            b6Var.CM = null;
                            b7Var.Q();
                            p90.b9.BF(bdVar3.CF, null, 0, new c3(bdVar3, (byte) 16), 3);
                            p90.b9.BF(b8Var2, null, 0, new bf6(jhVar2, (byte) 10), 3);
                            break;
                        default:
                            bdVar3.NZ();
                            p90.b9.BF(b8Var2, null, 0, new bf6(jhVar2, (byte) 11), 3);
                            break;
                    }
                    return b2Var3;
                }
            }), null, false, false, null, null, 0, null, null, Integer.MAX_VALUE, null, null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar, 54, 48, 0, 134215672);
            r.L(null, "Reset all model notices (notices above chat input)", (p69.b) g51.r.C(bfVar, bfVar.N(bdVar2) | bfVar.N(b8Var) | g51.r.D(i24, 4), new p69.b() { // from class: j32.b9
                @Override // p69.b
                public final Object invoke() {
                    byte b56 = b;
                    p51.b2 b2Var3 = p51.b2.B;
                    jh jhVar2 = jhVar;
                    p90.b8 b8Var2 = b8Var;
                    bd bdVar3 = bdVar2;
                    switch (b56) {
                        case 0:
                            h29.b7 b7Var = bdVar3.CH;
                            for (h29.b0 b0Var : b7Var.BG) {
                                b0Var.F(null);
                                b0Var.D(p52.b9.CF);
                            }
                            p52.bb bbVar = p52.bb.CF;
                            b7Var.BV = bbVar;
                            b7Var.V.setValue(bbVar);
                            b7Var.BP = null;
                            b7Var.BQ = false;
                            c5 c5Var = b7Var.BM;
                            cx cxVar = c5Var.K;
                            if (cxVar != null) {
                                cxVar.J(null);
                            }
                            c5Var.H.clear();
                            c5Var.J.clear();
                            c5Var.L = false;
                            c5Var.M = null;
                            bp bpVar = b7Var.BK;
                            if (bpVar != null) {
                                bpVar.B();
                            }
                            b7Var.BH.setValue(null);
                            b7Var.BL = bbVar;
                            cx cxVar2 = b7Var.BZ;
                            if (cxVar2 != null) {
                                cxVar2.J(null);
                            }
                            b7Var.BZ = null;
                            b7Var.BW.setValue(null);
                            b7Var.BV(false);
                            c09.b6 b6Var = b7Var.R;
                            ((Set) b6Var.CG).clear();
                            ((Set) b6Var.CH).clear();
                            ((Set) b6Var.CJ).clear();
                            ((Set) b6Var.CK).clear();
                            ((LinkedHashSet) b6Var.CN).clear();
                            ((Map) b6Var.CL).clear();
                            b6Var.CM = null;
                            b7Var.Q();
                            p90.b9.BF(bdVar3.CF, null, 0, new c3(bdVar3, (byte) 16), 3);
                            p90.b9.BF(b8Var2, null, 0, new bf6(jhVar2, (byte) 10), 3);
                            break;
                        default:
                            bdVar3.NZ();
                            p90.b9.BF(b8Var2, null, 0, new bf6(jhVar2, (byte) 11), 3);
                            break;
                    }
                    return b2Var3;
                }
            }), null, false, false, null, null, 0, null, null, Integer.MAX_VALUE, null, null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar, 54, 48, 0, 134215672);
            if ((i24 & 112) != 32) {
                z = false;
                if ((i24 & 64) != 0 && bfVar.N(bgVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            r.L(null, "Reset NUX states (one-time tooltips, prompts, hints)", (p69.b) g51.r.C(bfVar, g51.r.D(i24, 4) | bfVar.N(ddVar) | z | bfVar.N(b2Var2) | bfVar.N(bdVar2) | bfVar.N(b8Var), new db((Object) bgVar, (Object) ddVar, (Object) b2Var2, (Object) bdVar2, (Object) b8Var, (Object) jhVar, (byte) 12)), null, false, false, null, null, 0, null, null, Integer.MAX_VALUE, null, null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar, 54, 48, 0, 134215672);
            if (ddVar != null) {
                bfVar.CD(-835729633);
                Object objBV2 = bfVar.BV();
                if (objBV2 == bsVar) {
                    objBV2 = j.BH(Boolean.FALSE);
                    bfVar.CQ(objBV2);
                }
                c6 c6Var = (c6) objBV2;
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = j.BH(Boolean.FALSE);
                    bfVar.CQ(objBV3);
                }
                c6 c6Var2 = (c6) objBV3;
                r.Q(null, "Code: Force GitHub disconnected", ddVar.R(), (p69.g) g51.r.C(bfVar, bfVar.N(ddVar), new hq(ddVar, (byte) 1)), null, null, null, false, false, null, false, Integer.MAX_VALUE, null, bfVar, 54, 48, 6128);
                r.Q(null, "Code: Force empty session list", ((Boolean) ddVar.K.getValue()).booleanValue(), (p69.g) g51.r.C(bfVar, bfVar.N(ddVar), new hq(ddVar, (byte) 2)), null, null, null, false, false, null, false, Integer.MAX_VALUE, null, bfVar, 54, 48, 6128);
                r.Q(null, "Code: Force no environments (cold-start QA)", ddVar.S(), (p69.g) g51.r.C(bfVar, bfVar.N(ddVar), new hq(ddVar, (byte) 3)), null, null, null, false, false, null, false, Integer.MAX_VALUE, null, bfVar, 54, 48, 6128);
                r.L(null, "Reset Claude Code Remote onboarding", (p69.b) g51.r.C(bfVar, false, new k(c6Var, (byte) 8)), null, false, false, null, null, 0, null, null, Integer.MAX_VALUE, null, null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar, 438, 48, 0, 134215672);
                if (((Boolean) c6Var.getValue()).booleanValue()) {
                    bfVar.CD(-834396261);
                    boolean zBooleanValue3 = ((Boolean) c6Var2.getValue()).booleanValue();
                    d2.R("Reset Claude Code Remote onboarding?", "This archives all Code environments and clears local onboarding state (including a \"Not now\" skip). GitHub stays connected (mobile's cold-start state needs it; use the toggle above to force-disconnect). Sessions are untouched and count as a non-empty account, so restart the app and enable \"Force no environments\" to see the cold-start flow again on an account that has any.", "Reset", bj.CH, (p69.b) g51.r.C(bfVar, bfVar.N(b8Var) | g51.r.D(i24, 2048) | bfVar.N(ddVar) | g51.r.D(i24, 4), new db((Object) b8Var, (Object) bVar, (Object) ddVar, (Object) jhVar, (Object) c6Var2, (Object) c6Var, (byte) 11)), (p69.b) g51.r.C(bfVar, false, new k(c6Var, (byte) 7)), null, null, null, zBooleanValue3, false, null, null, null, false, null, null, false, null, false, false, bfVar, 200070, 0, 0, 4193728);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-832237545);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-832231593);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j32.b8((byte) 0, i, jhVar, bgVar, ddVar, bVar, blVar, bdVar2);
        }
    }
}
