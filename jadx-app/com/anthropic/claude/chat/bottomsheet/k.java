package com.anthropic.claude.chat.bottomsheet;

import d54.ss;
import d71.rk;
import d72.pf;
import d89.lf;
import d89.lg;
import d98.mm;
import d98.zr;
import h14.fw;
import h14.hd;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {
    /* JADX WARN: Code duplicated, block: B:15:0x00b1  */
    public static final void B(mm mmVar, ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination, boolean z, e00.bg bgVar, e4.f2 f2Var, fw fwVar, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(920662382);
        int iCT = g51.d.CT(bfVar, fwVar, i, g51.d.CB(bfVar, f2Var, i, g51.d.BT(bfVar, bgVar, i, g51.d.BC(bfVar, z, i, g51.d.H7(bfVar, chatScreenModalBottomSheetDestination, i, g51.d.F(bfVar, mmVar, i, i))))));
        if (g51.d.J5(bfVar, iCT)) {
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.dn.H(sVar, 1.0f), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            f04.b0 b0VarH = mmVar.X3.H();
            if (b0VarH == null) {
                b0VarH = null;
            }
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            if (b0VarH != null) {
                bfVar.CD(1019391193);
                h9.c6 c6VarV = h9.j.V(((lf) pf.BQ(b0VarH).N).X, bfVar, 0, 3);
                lg lgVar = (lg) c6VarV.getValue();
                boolean z10 = !e19.cg.R(chatScreenModalBottomSheetDestination);
                j6.w wVarV = m1.x.V(sVar, (p69.g) g51.r.C(bfVar, g51.r.D(iCT, 2048) | bfVar.L(dVar), new zr(bgVar, dVar, (byte) 18)));
                boolean zD = g51.r.D(iCT, 2052);
                if ((iCT & 112) != 32) {
                    z8 = false;
                    if ((iCT & 64) != 0 && bfVar.N(chatScreenModalBottomSheetDestination)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                pf.BC(lgVar, (p69.b) g51.r.C(bfVar, z8 | zD | bfVar.L(c6VarV), new rk(bgVar, mmVar, chatScreenModalBottomSheetDestination, c6VarV, (byte) 27)), z10, wVarV, z, false, bfVar, 57344 & (iCT << 6), 32);
                bfVar.Z(false);
            } else {
                bfVar.CD(1020035590);
                o6.h hVar = (o6.h) bgVar.B.getValue();
                if (hVar == null) {
                    bfVar.CD(1020035589);
                } else {
                    bfVar.CD(1020035590);
                    C(hVar.CF, bgVar, bfVar, (iCT >> 6) & 112);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            }
            h0.ct.B6(sVar, ((o6.h) h0.ct.N(dVar.D1(f2Var != null ? f2Var.B(dVar) : 0), new o6.h(fwVar.C))).CF, bfVar, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.f(mmVar, chatScreenModalBottomSheetDestination, z, bgVar, f2Var, fwVar, i, (byte) 9);
        }
    }

    public static final void C(float f, e00.bg bgVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1299178238);
        int iV = g51.d.V(bfVar, bgVar, i, g51.d.B(bfVar, f, i, i));
        if (g51.d.J6(bfVar, iV)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = ss.R(bfVar);
            }
            k61.cp cpVar = (k61.cp) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV2;
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(iV, 32) | bfVar.L(hVarBJ) | bfVar.L(dtVar) | bfVar.N(cpVar), new d51.b9(bgVar, b2Var, hVarBJ, dtVar, cpVar, (byte) 7)));
            pf.B9(d5.t.T(k1.d.H(k61.cn.B(j6.s.CF, cpVar), b2Var), null, 3), f, bfVar, iV & 14);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d64.cj(f, bgVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00be  */
    public static final void D(final mm mmVar, final ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination, final boolean z, final e00.bg bgVar, final i9.d dVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-178671057);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(mmVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(chatScreenModalBottomSheetDestination) : bfVar.N(chatScreenModalBottomSheetDestination) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.L(bgVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(dVar) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            if (bp.F(chatScreenModalBottomSheetDestination) == 2 || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.VoiceWidgetMessage)) {
                bfVar.CD(-1324748205);
                bfVar.Z(false);
                boolean zP = k67.bc_.P(bfVar);
                e4.f2 f2Var = (e4.f2) bfVar.Q(h11.b1.D);
                boolean z10 = (i24 & 14) == 4;
                if ((i24 & 112) != 32) {
                    z8 = false;
                    if ((i24 & 64) != 0 && bfVar.L(chatScreenModalBottomSheetDestination)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                boolean zL = bfVar.L(f2Var) | z8 | z10 | ((i24 & 896) == 256) | ((i24 & 7168) == 2048);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = new i9.d(-1856427266, new d44.dq(mmVar, chatScreenModalBottomSheetDestination, z, bgVar, f2Var, (byte) 8), true);
                    bfVar.CQ(objBV);
                }
                p69.k kVar = (p69.k) objBV;
                f04.b0 b0VarH = mmVar.X3.H();
                h9.b7 b7Var = hd.B;
                if (zP || (b0VarH == null && ((o6.h) bgVar.B.getValue()) == null)) {
                    kVar = null;
                }
                h9.j.C(b7Var.B(kVar), dVar, bfVar, ((i24 >> 9) & 112) | 8);
            } else {
                bfVar.CD(-1324761659);
                ctVarB5 = d37.b5.H((i24 >> 12) & 14, dVar, bfVar, false);
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: e00.bf
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                com.anthropic.claude.chat.bottomsheet.k.D(mmVar, chatScreenModalBottomSheetDestination, z, bgVar, dVar, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                com.anthropic.claude.chat.bottomsheet.k.D(mmVar, chatScreenModalBottomSheetDestination, z, bgVar, dVar, (h9.m) obj, iC3);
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
            final byte b44 = 1;
            jVar = new p69.j() { // from class: e00.bf
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.chat.bottomsheet.k.D(mmVar, chatScreenModalBottomSheetDestination, z, bgVar, dVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.chat.bottomsheet.k.D(mmVar, chatScreenModalBottomSheetDestination, z, bgVar, dVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }
}
