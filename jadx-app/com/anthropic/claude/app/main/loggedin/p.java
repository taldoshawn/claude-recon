package com.anthropic.claude.app.main.loggedin;

import d37.f9;
import g16.b2;
import g66.bg;
import p70.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static final boolean B(b2 b2Var) {
        g21.k kVar;
        bg bgVar = (bg) b2Var.J(bg.class, null);
        if (bgVar == null || (kVar = (g21.k) b2Var.J(g21.k.class, null)) == null) {
            return false;
        }
        return C(bgVar, new f9(kVar));
    }

    public static final boolean C(bg bgVar, f9 f9Var) {
        return q.H(n.B(bgVar, f9Var), LoggedInScreens.ClaudeApp.INSTANCE);
    }
}
