package com.anthropic.claude.app;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import e4.dn;
import h9.bf;
import h9.bs;
import h9.ct;
import j88.ch;
import l8.bd;

/* JADX INFO: loaded from: classes3.dex */
public abstract class v {
    /* JADX WARN: Code duplicated, block: B:14:0x004e  */
    public static final void B(ClaudeAppOverlay.ProvidedPage providedPage, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(82454283);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, providedPage, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            boolean zL = bfVar.L(b2Var);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = (j87.f) b2Var.J(j87.f.class, null);
                bfVar.CQ(objBV);
            }
            j87.f fVar = (j87.f) objBV;
            if ((iBN & 14) != 4) {
                z = false;
                if ((iBN & 8) != 0 && bfVar.N(providedPage)) {
                    z = true;
                }
            } else {
                z = true;
            }
            p69.g gVar = (p69.g) g51.r.C(bfVar, z, new b63.b(providedPage, (byte) 18));
            j87.d dVar = ((r) l01.b.Q(p70.b8.B(r.class), l01.b.L(p70.b8.B(r.class)), null, gVar, bfVar, 4)).CG;
            if (fVar == null || dVar == null) {
                bfVar.CD(-325421500);
                h9.j.L(bfVar, providedPage, (p69.j) g51.r.C(bfVar, g51.r.D(iBN, 32), new s(bVar)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-325357640);
                j6.w wVarF = dn.F(wVar, 1.0f);
                Object objBV2 = bfVar.BV();
                if (objBV2 == bsVar) {
                    objBV2 = t.CF;
                    bfVar.CQ(objBV2);
                }
                g51.h.B(bfVar, bd.C(wVarF, p51.b2.B, (PointerInputEventHandler) objBV2), e4.z.D(j6.c.CF, false));
                ((ch) fVar).B(dVar, providedPage.B, bVar, dn.F(j6.s.CF, 1.0f), bfVar, ((iBN << 3) & 896) | 3072);
                bfVar.Z(true);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q(providedPage, bVar, wVar, i, (byte) 1);
        }
    }
}
