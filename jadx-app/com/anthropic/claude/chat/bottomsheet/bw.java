package com.anthropic.claude.chat.bottomsheet;

import c70.w3;
import d68.kr;
import d72.lg;
import d72.nt;
import d72.pf;
import d72.rz;
import d89.lf;
import d89.lq;
import d89.mm;
import d89.mn;
import d89.mr;
import d98.bh9;
import d98.c56;
import d98.dq5;
import d98.mk;
import e92.m0;
import e92.m1;
import f04.fs;
import h14.gz;
import java.util.List;
import k32.fv;
import k67.fq;

/* JADX INFO: loaded from: classes.dex */
public abstract class bw {
    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    public static final void B(ChatScreenModalBottomSheetDestination.VoiceFeedback voiceFeedback, l08.j jVar, dq5 dq5Var, boolean z, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1942850611);
        int iBV = g51.d.BV(bfVar, z, i, g51.d.HB(bfVar, dq5Var, i, g51.d.H7(bfVar, jVar, i, g51.d.H4(bfVar, voiceFeedback, i, i))));
        if (g51.d.JC(bfVar, iBV)) {
            lq lqVarB38 = voiceFeedback.B38();
            if ((iBV & 112) != 32) {
                z8 = false;
                if ((iBV & 64) != 0 && bfVar.N(jVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            p69.b bVar = (p69.b) ((p70.m) g51.r.C(bfVar, z8, new bt(jVar)));
            int i24 = iBV >> 3;
            G(lqVarB38, dq5Var, z, true, bVar, bfVar, (i24 & 896) | lq.JZ | 3136 | (i24 & 112));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf((Object) voiceFeedback, (Object) jVar, (Object) dq5Var, z, i, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x0126  */
    public static final void C(ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination, l08.j jVar, bh9 bh9Var, p69.k kVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        p69.b bVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1861468178);
        int iGF = g51.d.GF(bfVar, kVar, i, g51.d.BB(bfVar, bh9Var, i, g51.d.H7(bfVar, jVar, i, g51.d.H4(bfVar, chatScreenModalBottomSheetDestination, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            f04.b0 b0VarH = bh9Var.H();
            if (b0VarH == null) {
                b0VarH = null;
            }
            int i24 = iGF & 112;
            if (i24 != 32) {
                z = false;
                if ((iGF & 64) != 0 && bfVar.N(jVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            nt.F(b0VarH, true, false, (p69.b) ((p70.m) g51.r.C(bfVar, z, new c56(jVar, false, (byte) 26))), bfVar, 432);
            if (b0VarH == null) {
                bfVar.CD(1619878902);
            } else if (chatScreenModalBottomSheetDestination.equals(ChatScreenModalBottomSheetDestination.VoiceSettings.INSTANCE)) {
                bfVar.CD(1619996423);
                p93.d1 d1VarD = ((lf) pf.BQ(b0VarH).G()).D();
                k61.b8 b8VarB = k61.b9.B(bfVar);
                if (i24 != 32) {
                    z11 = false;
                    if ((iGF & 64) != 0 && bfVar.N(jVar)) {
                        z11 = true;
                    }
                } else {
                    z11 = true;
                }
                p69.b bVar2 = (p69.b) ((p70.m) g51.r.C(bfVar, z11, new c56(jVar, false, (byte) 27)));
                if (kVar == null) {
                    bfVar.CD(1620225574);
                    bfVar.Z(false);
                    bVar = null;
                } else {
                    bfVar.CD(1620225575);
                    boolean z12 = true;
                    if (i24 != 32 && ((iGF & 64) == 0 || !bfVar.N(jVar))) {
                        z12 = false;
                    }
                    bVar = (p69.b) g51.r.C(bfVar, z12, new d45.cr(jVar, (byte) 15));
                    bfVar.Z(false);
                }
                pf.S(d1VarD, b8VarB, bVar2, bVar, bfVar, 0);
            } else {
                bfVar.CD(1620358782);
                if (i24 != 32) {
                    z8 = false;
                    if ((iGF & 64) != 0 && bfVar.N(jVar)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                f07.bv.B("voice-privacy-page", (p69.b) g51.r.C(bfVar, z8, new d45.cr(jVar, (byte) 16)), bfVar, 6);
                g51.h.B(bfVar, e4.dn.F(j6.s.CF, 1.0f), e4.z.D(j6.c.CF, false));
                if (kVar == null) {
                    bfVar.CD(599590866);
                } else {
                    bfVar.CD(-1920321009);
                    if (i24 != 32) {
                        z10 = false;
                        if ((iGF & 64) != 0 && bfVar.N(jVar)) {
                            z10 = true;
                        }
                    } else {
                        z10 = true;
                    }
                    kVar.invoke((p69.b) g51.r.C(bfVar, z10, new d45.cr(jVar, (byte) 17)), bfVar, Integer.valueOf((iGF >> 6) & 112));
                }
                bfVar.Z(false);
                bfVar.Z(true);
                bfVar.Z(false);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d79.bg((Object) chatScreenModalBottomSheetDestination, (Object) jVar, (Object) bh9Var, (Object) kVar, i, (byte) 19);
        }
    }

    public static final void D(final m1 m1Var, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.cj cjVar = m1Var.K;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1305145267);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(m1Var) ? 4 : 2) | i;
        }
        final byte b = 1;
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            final m0 m0Var = (m0) cjVar.getValue();
            final byte b44 = 0;
            if (m0Var == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: e00.f6
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            e92.m1 m1Var2 = m1Var;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b56) {
                                case 0:
                                    com.anthropic.claude.chat.bottomsheet.bw.D(m1Var2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.chat.bottomsheet.bw.D(m1Var2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                bfVar.C8(114154323, m0Var);
                fv fvVarB = fv.B(m0Var.B.D);
                int i39 = i24 & 14;
                boolean zL = (i39 == 4) | bfVar.L(m0Var);
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                if (zL || objBV == bsVar) {
                    objBV = new d50.dq(m1Var, m0Var, (byte) 15);
                    bfVar.CQ(objBV);
                }
                f07.bs.D(fvVarB, (p69.g) objBV, bfVar, 0);
                mn mnVar = m0Var.C;
                m0 m0Var2 = (m0) cjVar.getValue();
                boolean z = false;
                if (m0Var2 != null && (!((Boolean) m1Var.D.invoke(m0Var2.B)).booleanValue())) {
                    z = true;
                }
                boolean zL2 = bfVar.L(m0Var) | (i39 == 4);
                Object objBV2 = bfVar.BV();
                if (zL2 || objBV2 == bsVar) {
                    objBV2 = new p69.b() { // from class: e00.f7
                        @Override // p69.b
                        public final Object invoke() {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            e92.m0 m0Var3 = m0Var;
                            e92.m1 m1Var2 = m1Var;
                            switch (b56) {
                                case 0:
                                    d98.hj hjVar = m1Var2.D;
                                    d89.lq lqVar = m0Var3.B;
                                    mn mnVar2 = m0Var3.C;
                                    if (!mnVar2.F() && !mnVar2.B().isEmpty() && ((Boolean) hjVar.invoke(lqVar)).booleanValue()) {
                                        mnVar2.G();
                                        m0Var3.F = true;
                                        if (((Boolean) hjVar.invoke(lqVar)).booleanValue()) {
                                            d98.hj hjVar2 = m1Var2.G;
                                            mm mmVarC = mnVar2.C();
                                            hjVar2.invoke(new w3(lqVar.D, lqVar.B, lqVar.C, mmVarC.B, mmVarC.C, mmVarC.D, lqVar.F, lqVar.G, lqVar.S, mnVar2.B(), mnVar2.D()));
                                        }
                                        String str = mnVar2.C().N;
                                        if (str != null) {
                                            ((e92.lz) m1Var2.H.getValue()).B(str, lqVar, mnVar2);
                                        }
                                    }
                                    break;
                                default:
                                    m1Var2.B(m0Var3, 2);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    bfVar.CQ(objBV2);
                }
                p69.b bVar = (p69.b) objBV2;
                boolean zL3 = bfVar.L(m0Var) | (i39 == 4);
                Object objBV3 = bfVar.BV();
                if (zL3 || objBV3 == bsVar) {
                    objBV3 = new p69.b() { // from class: e00.f7
                        @Override // p69.b
                        public final Object invoke() {
                            byte b56 = b;
                            p51.b2 b2Var = p51.b2.B;
                            e92.m0 m0Var3 = m0Var;
                            e92.m1 m1Var2 = m1Var;
                            switch (b56) {
                                case 0:
                                    d98.hj hjVar = m1Var2.D;
                                    d89.lq lqVar = m0Var3.B;
                                    mn mnVar2 = m0Var3.C;
                                    if (!mnVar2.F() && !mnVar2.B().isEmpty() && ((Boolean) hjVar.invoke(lqVar)).booleanValue()) {
                                        mnVar2.G();
                                        m0Var3.F = true;
                                        if (((Boolean) hjVar.invoke(lqVar)).booleanValue()) {
                                            d98.hj hjVar2 = m1Var2.G;
                                            mm mmVarC = mnVar2.C();
                                            hjVar2.invoke(new w3(lqVar.D, lqVar.B, lqVar.C, mmVarC.B, mmVarC.C, mmVarC.D, lqVar.F, lqVar.G, lqVar.S, mnVar2.B(), mnVar2.D()));
                                        }
                                        String str = mnVar2.C().N;
                                        if (str != null) {
                                            ((e92.lz) m1Var2.H.getValue()).B(str, lqVar, mnVar2);
                                        }
                                    }
                                    break;
                                default:
                                    m1Var2.B(m0Var3, 2);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    bfVar.CQ(objBV3);
                }
                mr.G(mnVar, z, bVar, (p69.b) objBV3, bfVar, 0);
                bfVar.Z(false);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            jVar = new p69.j() { // from class: e00.f6
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b56 = b;
                    p51.b2 b2Var = p51.b2.B;
                    int i310 = i;
                    e92.m1 m1Var2 = m1Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b56) {
                        case 0:
                            com.anthropic.claude.chat.bottomsheet.bw.D(m1Var2, mVar2, h9.j.C2(i310 | 1));
                            break;
                        default:
                            com.anthropic.claude.chat.bottomsheet.bw.D(m1Var2, mVar2, h9.j.C2(i310 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void F(ChatScreenModalBottomSheetDestination.VoiceWidgetMessage voiceWidgetMessage, l08.j jVar, final bh9 bh9Var, gz gzVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1444702683);
        int iBB = g51.d.BB(bfVar, bh9Var, i, g51.d.H7(bfVar, jVar, i, g51.d.H4(bfVar, voiceWidgetMessage, i, i)));
        if ((i & 3072) == 0) {
            iBB |= bfVar.J(gzVar.ordinal()) ? 2048 : 1024;
        }
        if (g51.d.JC(bfVar, iBB)) {
            final f04.fk fkVarF = bh9Var.CV.F();
            if (fkVarF == null || !fkVarF.B.D().equals(voiceWidgetMessage.B)) {
                fkVarF = null;
            }
            final byte b = 0;
            if (fkVarF != null) {
                bfVar.CD(-729079823);
                f07.bs.D(voiceWidgetMessage.B, (p69.g) g51.r.C(bfVar, g51.r.D(iBB, 256) | bfVar.L(fkVarF), new bv(bh9Var, fkVarF)), bfVar, 0);
                String str = fkVarF.C;
                String str2 = fkVarF.F;
                d79.bs bsVar = fkVarF.G;
                List listW = bsVar != null ? bsVar.CD().W() : null;
                if (listW == null) {
                    listW = p52.b9.CF;
                }
                boolean zB = fkVarF.B();
                boolean zBW = fq.BW(fkVarF.B, ((Boolean) bfVar.Q(l01.n.C)).booleanValue(), false, bfVar, 0, 4);
                p69.b bVar = (p69.b) g51.r.C(bfVar, g51.r.D(iBB, 256) | bfVar.L(fkVarF), new p69.b() { // from class: e00.f8
                    @Override // p69.b
                    public final Object invoke() {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        f04.fk fkVar = fkVarF;
                        bh9 bh9Var2 = bh9Var;
                        switch (b44) {
                            case 0:
                                p90.b9.BF(bh9Var2.B, null, 0, new mk(bh9Var2, fkVar.B, (byte) 8), 3);
                                break;
                            default:
                                p82.c cVar = fkVar.B;
                                f04.fw fwVar = bh9Var2.CV;
                                f04.fk fkVarF2 = fwVar.F();
                                if (fkVarF2 != null) {
                                    if (!p70.q.H(fkVarF2.B, cVar)) {
                                        fkVarF2 = null;
                                    }
                                    if (fkVarF2 != null) {
                                        fwVar.K.setValue(null);
                                        fwVar.D(fkVarF2);
                                        if (!fkVarF2.B()) {
                                            fwVar.B(fkVarF2, 4);
                                        }
                                    }
                                }
                                break;
                        }
                        return b2Var;
                    }
                });
                final byte b44 = 1;
                p69.b bVar2 = (p69.b) g51.r.C(bfVar, g51.r.D(iBB, 256) | bfVar.L(fkVarF), new p69.b() { // from class: e00.f8
                    @Override // p69.b
                    public final Object invoke() {
                        byte b410 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        f04.fk fkVar = fkVarF;
                        bh9 bh9Var2 = bh9Var;
                        switch (b410) {
                            case 0:
                                p90.b9.BF(bh9Var2.B, null, 0, new mk(bh9Var2, fkVar.B, (byte) 8), 3);
                                break;
                            default:
                                p82.c cVar = fkVar.B;
                                f04.fw fwVar = bh9Var2.CV;
                                f04.fk fkVarF2 = fwVar.F();
                                if (fkVarF2 != null) {
                                    if (!p70.q.H(fkVarF2.B, cVar)) {
                                        fkVarF2 = null;
                                    }
                                    if (fkVarF2 != null) {
                                        fwVar.K.setValue(null);
                                        fwVar.D(fkVarF2);
                                        if (!fkVarF2.B()) {
                                            fwVar.B(fkVarF2, 4);
                                        }
                                    }
                                }
                                break;
                        }
                        return b2Var;
                    }
                });
                boolean z = true;
                if ((iBB & 112) != 32 && ((iBB & 64) == 0 || !bfVar.N(jVar))) {
                    z = false;
                }
                fs.P(str, str2, listW, zB, zBW, bVar, bVar2, gzVar, (p69.g) g51.r.C(bfVar, z, new d56.br(jVar, (byte) 4)), bfVar, (iBB << 12) & 29360128);
                bfVar.Z(false);
            } else {
                bfVar.CD(-727705593);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d79.bg((Object) voiceWidgetMessage, (Object) jVar, (Object) bh9Var, (Object) gzVar, i, (byte) 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    public static final void G(lq lqVar, dq5 dq5Var, boolean z, boolean z8, p69.b bVar, h9.m mVar, int i) {
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-359981584);
        int iGJ = g51.d.GJ(bfVar, bVar, i, g51.d.BV(bfVar, z8, i, g51.d.BC(bfVar, z, i, g51.d.H7(bfVar, dq5Var, i, g51.d.H4(bfVar, lqVar, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            h9.j.L(bfVar, Boolean.valueOf(z), (p69.j) g51.r.C(bfVar, g51.r.D(iGJ, 16640), new kr(z, bVar, (byte) 3)));
            if ((iGJ & 112) != 32) {
                z10 = false;
                if ((iGJ & 64) != 0 && bfVar.N(dq5Var)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean z11 = true;
            if ((iGJ & 14) != 4 && ((iGJ & 8) == 0 || !bfVar.N(lqVar))) {
                z11 = false;
            }
            rz.B8((p69.j) g51.r.C(bfVar, g51.r.D(iGJ, 16384) | z11 | z10, new d77.c4((Object) dq5Var, (Object) lqVar, (Object) bVar, (byte) 26)), bVar, false, z8, bfVar, ((iGJ >> 9) & 112) | (iGJ & 7168));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new lg((Object) lqVar, (Object) dq5Var, z, z8, (Object) bVar, i, (byte) 3);
        }
    }
}
