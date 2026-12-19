package com.anthropic.claude.app.main.loggedin;

import d37.f9;
import d38.t;
import g66.bg;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static LoggedInScreens B(bg bgVar, f9 f9Var) {
        if (C(bgVar, f9Var)) {
            return LoggedInScreens.Onboarding.INSTANCE;
        }
        if (bgVar.F()) {
            return LoggedInScreens.AccountVerification.INSTANCE;
        }
        if (!bgVar.C()) {
            g21.k kVar = f9Var.B;
            t.C.getClass();
            if (g21.p.N(kVar, t.J())) {
                return LoggedInScreens.AgeVerification.INSTANCE;
            }
        }
        return LoggedInScreens.ClaudeApp.INSTANCE;
    }

    public static boolean C(bg bgVar, f9 f9Var) {
        g21.k kVar = f9Var.B;
        t.C.getClass();
        return g21.p.C(kVar, t.B1()) ? !bgVar.B.G().M : ((Boolean) bgVar.K.getValue()).booleanValue();
    }
}
