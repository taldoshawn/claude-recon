package com.anthropic.claude.madewidget.scriptapi;

import com.anthropic.claude.madewidget.contract.HostError;
import d54.ss;
import f41.gc;
import g12.j;
import h91.c2;
import h91.dl;
import h91.f1;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownHostException;
import java.util.Set;
import javax.net.ssl.SSLException;
import p51.p;
import p52.t;
import p58.f;
import p69.g;
import p70.b8;
import p70.q;
import p90.b9;
import q20.bd;
import q20.bf;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements dl {
    public static final Set F = t.D9(new Integer[]{301, 302, 303, 307, 308});
    public final j B;
    public final gc C;
    public final p D;

    public b(p pVar, j jVar, gc gcVar) {
        this.B = jVar;
        this.C = gcVar;
        this.D = p51.j.D(new gc(pVar, (byte) 4));
    }

    public static bf F(String str, String str2) {
        bf bfVarC;
        try {
            bd bdVar = new bd();
            bdVar.H(null, str);
            bfVarC = bdVar.C();
        } catch (IllegalArgumentException unused) {
            bfVarC = null;
        }
        if (bfVarC != null && bfVarC.H() && q.H(bfVarC.F, str2) && bfVarC.G == 443 && bfVarC.C.length() == 0 && bfVarC.D.length() == 0) {
            return bfVarC;
        }
        return null;
    }

    @Override // h91.dl
    public final boolean B() {
        return ((Boolean) this.C.invoke()).booleanValue();
    }

    @Override // h91.dl
    public final Object C(f1 f1Var, Set set, Set set2, int i, g gVar, f fVar) {
        return b9.BX(this.B.C(), new c2(f1Var, set, this, i, gVar, set2), fVar);
    }

    public final HostError D(IOException iOException, String str) {
        if (!B()) {
            return new HostError.Unavailable("network error: the phone is offline", null);
        }
        if (iOException instanceof UncheckedAddress) {
            return new HostError.Unavailable("network error: the address could not be looked up", null);
        }
        if (iOException instanceof UnknownHostException) {
            return new HostError.Refused(4, "network error: no public server has this name", str, null);
        }
        if ((iOException instanceof SSLException) || (iOException instanceof ProtocolException)) {
            return new HostError.Refused(4, ss.N("network error: the request failed (", b8.B(iOException.getClass()).D(), ")"), str, null);
        }
        return iOException instanceof InterruptedIOException ? new HostError.Unavailable("network error: the request timed out", str) : new HostError.Unavailable("network error: the server did not answer", str);
    }
}
