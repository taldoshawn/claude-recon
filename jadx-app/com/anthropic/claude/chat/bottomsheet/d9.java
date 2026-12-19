package com.anthropic.claude.chat.bottomsheet;

import d72.nh;
import d98.dq8;
import d98.mm;
import e00.fr;
import e32.pp;
import e92.gt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d9 {
    public static final void B(mm mmVar, l08.j jVar, e52.fd fdVar, gt gtVar, h9.bf bfVar) {
        e52.f8 f8VarB;
        pp ppVarTM = mmVar.TM();
        if (ppVarTM == null) {
            bfVar.CD(498012618);
            f8VarB = null;
        } else {
            bfVar.CD(498086523);
            e52.f8 f8VarC = e52.fj.C(fdVar, ppVarTM, bfVar, 0);
            if (f8VarC == null) {
                f8VarB = null;
            } else {
                c78.d dVarPV = mmVar.PV();
                f8VarB = e52.f8.B(f8VarC, dVarPV != null ? dVarPV.G : null);
            }
        }
        bfVar.Z(false);
        nh.W(f8VarB, true, false, gtVar.D, (p69.g) g51.r.C(bfVar, bfVar.L(gtVar), new dq8(gtVar, (byte) 13)), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(jVar), new fr(0, jVar, null, "", "c1bebb4ca5f4", 1, (byte) 12))), bfVar, 432);
    }
}
