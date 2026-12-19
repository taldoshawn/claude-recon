package com.anthropic.claude.chat.bottomsheet;

import d54.j2;
import d68.hc;
import d68.hf;
import d98.bb2;
import d98.df5;
import d98.dj9;
import d98.mk;
import h14.j5;
import h14.j6;

/* JADX INFO: loaded from: classes.dex */
public abstract class bs {
    public static final void B(String str, p69.b bVar, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1119216904);
        int iGB = g51.d.GB(bfVar, dVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            hc hcVar = (hc) bfVar.Q(hf.B);
            boolean zL = bfVar.L(hcVar) | g51.r.D(iGB, 4);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = h9.dl.C(new df5(hcVar, str, (byte) 21));
                bfVar.CQ(objBV);
            }
            h9.dq dqVar = (h9.dq) objBV;
            if (((Boolean) dqVar.getValue()).booleanValue()) {
                bfVar.CD(1825629034);
                h47.d.B2(bVar, bfVar, (iGB >> 3) & 14);
            } else {
                bfVar.CD(759957882);
            }
            bfVar.Z(false);
            h9.b7 b7Var = l01.n.C;
            boolean z = true;
            if (!((Boolean) bfVar.Q(b7Var)).booleanValue() && !((Boolean) dqVar.getValue()).booleanValue()) {
                z = false;
            }
            h9.j.C(b7Var.B(Boolean.valueOf(z)), dVar, bfVar, ((iGB >> 3) & 112) | 8);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.f5(str, bVar, dVar, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    public static final void C(j5 j5Var, l08.j jVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1530489780);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(j5Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(jVar) : bfVar.N(jVar) ? 32 : 16;
        }
        if (!bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            bfVar.C4();
        } else if (j5Var.J()) {
            bfVar.CD(551888191);
            if ((i24 & 112) != 32) {
                z = false;
                if ((i24 & 64) != 0 && bfVar.N(jVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = z | ((i24 & 14) == 4);
            Object objBV = bfVar.BV();
            if (z8 || objBV == h9.l.B) {
                objBV = new mk((Object) j5Var, (Object) jVar, (byte) 21);
                bfVar.CQ(objBV);
            }
            h9.j.L(bfVar, j5Var, (p69.j) objBV);
            bfVar.Z(false);
        } else {
            bfVar.CD(552217814);
            bfVar.Z(false);
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j2(j5Var, jVar, i, (byte) 26);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    public static final void D(j5 j5Var, l08.j jVar, boolean z, i9.d dVar, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1358910712);
        int iGF = g51.d.GF(bfVar, dVar, i, g51.d.BC(bfVar, z, i, g51.d.H7(bfVar, jVar, i, g51.d.F(bfVar, j5Var, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            boolean z10 = false;
            if (j5Var != null && j5Var.J() && F(jVar)) {
                z10 = true;
            }
            h9.b7 b7Var = l01.n.C;
            boolean z11 = false;
            if (((Boolean) bfVar.Q(b7Var)).booleanValue() && !z10) {
                z11 = true;
            }
            h9.cs csVarB = b7Var.B(Boolean.valueOf(z11));
            h9.b7 b7Var2 = l01.n.B;
            if (((Boolean) bfVar.Q(b7Var2)).booleanValue()) {
                z8 = true;
            } else {
                z8 = false;
                if (z10 && z) {
                    z8 = true;
                }
            }
            h9.j.D(new h9.cs[]{csVarB, b7Var2.B(Boolean.valueOf(z8))}, dVar, bfVar, (iGF >> 6) & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf((Object) j5Var, (Object) jVar, z, (Object) dVar, i, (byte) 9);
        }
    }

    public static final boolean F(l08.j jVar) {
        l39.b bVar;
        ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination;
        l51.b bVar2 = (l51.b) jVar.CG.getValue();
        return J((ChatScreenModalBottomSheetDestination) bVar2.B.B) || (H((ChatScreenModalBottomSheetDestination) bVar2.B.B) && (bVar = (l39.b) p52.b2.CF(bVar2.C)) != null && (chatScreenModalBottomSheetDestination = (ChatScreenModalBottomSheetDestination) bVar.B) != null && J(chatScreenModalBottomSheetDestination));
    }

    public static final boolean G(l08.j jVar, bb2 bb2Var) {
        return !bb2Var.R() || H((ChatScreenModalBottomSheetDestination) l01.b.K(jVar));
    }

    public static final boolean H(ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination) {
        return (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewDocument) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewBlob) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewSentAttachment) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewPdf) || (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.PreviewMedia);
    }

    public static final boolean J(ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination) {
        if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewAllOutputs) {
            return true;
        }
        return (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewCollapsedTools) && !((ChatScreenModalBottomSheetDestination.ViewCollapsedTools) chatScreenModalBottomSheetDestination).D;
    }

    public static final j5 K(l08.j jVar, h9.m mVar) {
        boolean zN = ((h9.bf) mVar).N(jVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (zN || objBV == h9.l.B) {
            objBV = new dj9(0, jVar, null, "", "9bdfe4ff5431", 1, (byte) 3);
            bfVar.CQ(objBV);
        }
        j5 j5VarB = j6.B((p69.b) ((p70.m) objBV), bfVar);
        C(j5VarB, jVar, bfVar, 0);
        return j5VarB;
    }
}
