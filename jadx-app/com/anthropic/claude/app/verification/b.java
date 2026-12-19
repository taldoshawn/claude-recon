package com.anthropic.claude.app.verification;

import b00.q;
import d56.bq;
import d56.j;
import f89.p;
import g51.d;
import h75.bm;
import h9.bf;
import h9.ct;
import h9.m;
import i9.k;
import j6.s;
import j6.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final void B(int i, m mVar, w wVar, p69.b bVar, p69.b bVar2) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-173839638);
        if (d.JF(bfVar, d.BN(bfVar, wVar, i, 0, d.G7(bfVar, bVar2, i, d.G5(bfVar, bVar, i, i))))) {
            p.J(null, bfVar, 0, 1);
            io.sentry.config.b.R(k.G(-1381722320, new bq(bVar2, wVar, bVar), bfVar), bfVar, 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j(bVar, bVar2, wVar, i, (byte) 1);
        }
    }

    public static final void C(VerificationScreens verificationScreens, p69.b bVar, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1635459972);
        int iBN = d.BN(bfVar, wVar, i, 4, d.G7(bfVar, bVar, i, d.H4(bfVar, verificationScreens, i, i)));
        if (!d.JF(bfVar, iBN)) {
            bfVar.C4();
        } else if (verificationScreens == null) {
            o80.k.X();
            return;
        } else {
            wVar = s.CF;
            bm.K(!(verificationScreens instanceof VerificationScreens.EnterPhoneStep), bVar, null, false, wVar, false, null, bfVar, (iBN & 112) | 3072 | ((iBN << 6) & 57344), 100);
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new q((Object) verificationScreens, (Object) bVar, (Object) wVar, i, (byte) 13);
        }
    }
}
