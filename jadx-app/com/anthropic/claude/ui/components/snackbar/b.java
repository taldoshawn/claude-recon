package com.anthropic.claude.ui.components.snackbar;

import c48.m;
import d27.c;
import d27.d;
import d27.f;
import d27.g;
import f07.bb;
import g31.l;
import g59.k;
import k42.t;
import p79.x;
import p92.p;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final void B(g gVar, p pVar) {
        if (gVar instanceof f) {
            return;
        }
        if (((d) gVar) instanceof d27.b) {
            C(((d27.b) gVar).CG, pVar, null, 6);
        } else {
            D(((c) gVar).B, pVar);
        }
    }

    public static void C(com.anthropic.claude.api.errors.b bVar, p pVar, t tVar, int i) {
        if ((i & 4) != 0) {
            tVar = new k42.c(bVar, null, 14);
        }
        pVar.G(tVar);
        g31.c cVar = g31.c.CG;
        m mVar = l.B;
        if (mVar == null || !mVar.H(cVar)) {
            return;
        }
        mVar.J(cVar, "ApiResultExtensionsWithSnackbar", bb.BN(new LoggedFailure("API Error: " + bVar, null)));
    }

    public static void D(Throwable th, p pVar) {
        pVar.G(com.anthropic.claude.ui.components.error.b.J(th));
        g31.c cVar = g31.c.CG;
        m mVar = l.B;
        if (mVar == null || !mVar.H(cVar)) {
            return;
        }
        String strD = k.D(bb.BN(new LoggedFailure("API Exception: ".concat(i3.b.B4(th)), th)));
        if (x.CF(strD, "://", false)) {
            strD = k.B.K(strD, "://<redacted>");
        }
        mVar.J(cVar, "ApiResultExtensionsWithSnackbar", strD);
    }
}
