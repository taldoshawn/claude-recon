package com.anthropic.claude.chat.bottomsheet;

import d72.nt;
import d98.df5;
import e89.sf;
import e89.sj;

/* JADX INFO: loaded from: classes4.dex */
public abstract class br {
    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    public static final void B(ChatScreenModalBottomSheetDestination.SessionPictures sessionPictures, sj sjVar, p69.b bVar, p69.j jVar, p69.b bVar2, p69.b bVar3, p69.g gVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-20611251);
        int iGQ = g51.d.GQ(bfVar, gVar, i, g51.d.GM(bfVar, bVar3, i, g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, jVar, i, g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, sjVar, i, g51.d.H4(bfVar, sessionPictures, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            nt.F(sjVar, true, false, bVar3, bfVar, ((iGQ >> 3) & 14) | 432 | ((iGQ >> 6) & 7168));
            if ((iGQ & 14) != 4) {
                z = false;
                if ((iGQ & 8) != 0 && bfVar.L(sessionPictures)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean zD = g51.r.D(iGQ, 1048576) | g51.r.D(iGQ, 2304) | z | g51.r.D(iGQ, 147456);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                objBV = new sf(sessionPictures.B, sessionPictures.C, sessionPictures.D, new df5(sessionPictures, bVar, (byte) 20), bVar2, bVar3, gVar, jVar);
                bfVar.CQ(objBV);
            }
            sf sfVar = (sf) objBV;
            if (sjVar == null) {
                bfVar.CD(151498534);
            } else {
                bfVar.CD(1667455035);
                sjVar.NL(sfVar, bfVar, iGQ & 112);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.bb((byte) 15, i, (Object) sessionPictures, (Object) sjVar, (Object) bVar, (Object) jVar, (Object) bVar2, (Object) bVar3, (Object) gVar);
        }
    }
}
