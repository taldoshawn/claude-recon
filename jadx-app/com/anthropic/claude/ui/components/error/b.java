package com.anthropic.claude.ui.components.error;

import com.anthropic.claude.api.result.ChangeDroppedAtSignInException;
import com.anthropic.claude.api.result.EarlierMoveUnansweredException;
import com.anthropic.claude.core.telemetry.ClaudeRegionUnavailableException;
import com.anthropic.claude.networking.http.TransportException;
import f07.bb;
import g35.h;
import g35.m;
import h9.b7;
import java.io.IOException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLException;
import k42.b0;
import k42.b3;
import k42.c;
import k42.d;
import k42.f;
import k42.g;
import k42.j;
import k42.k;
import k42.l;
import k42.n;
import k42.r;
import k42.s;
import k42.t;
import org.chromium.net.R;
import p52.b9;
import p70.b8;
import p70.q;
import p79.b5;
import p92.p;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static t B(int i, int i24, t tVar) {
        int duration = tVar != null ? tVar.getDuration() : 0;
        b9 b9Var = b9.CF;
        return tVar == null ? new l(i, i24, null, duration, b9Var, 4) : new d(i, i24, tVar, b9Var, duration);
    }

    public static final boolean C(t tVar) {
        return (tVar instanceof r) && !((r) tVar).JZ;
    }

    public static final boolean D(t tVar) {
        if (tVar instanceof g) {
            m mVar = ((g) tVar).JX;
            return q.H(mVar, new h(R.string._0_resource_name_obfuscated_res_0x7f14121a)) || q.H(mVar, new h(R.string._0_resource_name_obfuscated_res_0x7f1411f3));
        }
        if (tVar instanceof k42.q) {
            return D(((k42.q) tVar).K0);
        }
        return false;
    }

    public static final String F(t tVar) {
        if (tVar instanceof k42.b) {
            return "ActionableError";
        }
        if (tVar instanceof c) {
            return "ApiError";
        }
        if (tVar instanceof d) {
            return "Counted";
        }
        if (tVar instanceof f) {
            return "DevicePermissionDeniedError";
        }
        if (tVar instanceof g) {
            return "GenericMessage";
        }
        if (tVar instanceof k42.h) {
            return "GenericMessageWithArgs";
        }
        if (tVar instanceof j) {
            return "NamingMessage";
        }
        if (tVar.equals(k.CH)) {
            return "NetworkOfflineError";
        }
        if (tVar instanceof l) {
            return "PluralMessage";
        }
        if (tVar instanceof k42.m) {
            return "RawMessage";
        }
        if (tVar.equals(n.CH)) {
            return "RegionUnavailable";
        }
        if (tVar instanceof k42.q) {
            return "Titled";
        }
        if (tVar instanceof r) {
            return "UnknownError";
        }
        if (tVar instanceof s) {
            return "ValidationError";
        }
        o80.k.X();
        return null;
    }

    public static void G(t tVar, p pVar) {
        if (tVar instanceof c) {
            com.anthropic.claude.ui.components.snackbar.b.C(((c) tVar).JX, pVar, tVar, 2);
            return;
        }
        pVar.G(tVar);
        g31.c cVar = g31.c.CG;
        c48.m mVar = g31.l.B;
        if (mVar == null || !mVar.H(cVar)) {
            return;
        }
        mVar.J(cVar, "ErrorMessage", j7.b.V("ErrorMessage: ", b8.B(tVar.getClass()).D(), ": ", bb.BN(new ErrorMessageException())));
    }

    public static final t H(d27.d dVar) {
        return dVar instanceof d27.b ? new c(((d27.b) dVar).CG, null, 14) : J(((d27.c) dVar).B);
    }

    public static final t J(Throwable th) {
        String strC;
        boolean zH;
        p51.p pVar = g59.q.B;
        if (th instanceof ClaudeRegionUnavailableException) {
            return n.CH;
        }
        k42.p pVar2 = null;
        p69.b bVar = null;
        b0 b0Var = null;
        if (th instanceof EarlierMoveUnansweredException) {
            return new g(new h(R.string._0_resource_name_obfuscated_res_0x7f1411fa), pVar2, bVar, b0Var, 0, 30);
        }
        int i = 1;
        int i24 = 14;
        if (th instanceof ChangeDroppedAtSignInException) {
            return new g(new h(R.string._0_resource_name_obfuscated_res_0x7f1411f3), pVar2, bVar, b0Var, i, i24);
        }
        if (k92.b8.B7(th)) {
            return new g(new h(R.string._0_resource_name_obfuscated_res_0x7f14121a), pVar2, bVar, b0Var, i, i24);
        }
        TransportException transportExceptionW = g59.q.W(th);
        if (q.H(transportExceptionW != null ? transportExceptionW.B() : null, "PROXY_LOGON_NOT_GIVEN")) {
            return new g(new h(R.string._0_resource_name_obfuscated_res_0x7f141220), pVar2, bVar, b0Var, i, i24);
        }
        if (g59.q.H(th)) {
            return k.CH;
        }
        r rVar = new r(1, false, g59.q.G(th));
        b7 b7Var = b3.B;
        Throwable th2 = th;
        if (!(th instanceof TransportException)) {
            Object objC2 = p78.t.C2(p78.t.C8(p78.t.BZ(th, new k36.c((byte) 9)), 20));
            th2 = objC2 instanceof IOException ? (IOException) objC2 : null;
        }
        if (th2 == null || (strC = g59.q.C(th2)) == null) {
            strC = g59.q.C(th);
            if (!q.H(strC, "UPLOAD_REWIND_UNSUPPORTED")) {
                strC = null;
            }
            if (strC == null) {
                List list = b3.C;
                if (list != null && list.isEmpty()) {
                    strC = "other_exception";
                    break;
                }
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        strC = "other_exception";
                        break;
                    }
                    String str = (String) it.next();
                    String strC2 = b8.B(th.getClass()).C();
                    if (strC2 != null && b5.C5(strC2, str, false)) {
                        strC = z7.d.T(th);
                        break;
                    }
                }
            }
        }
        rVar.K0 = strC;
        TransportException transportExceptionW2 = g59.q.W(th);
        if (transportExceptionW2 != null) {
            zH = q.H(transportExceptionW2.B(), "ERR_CERT_DATE_INVALID");
        } else {
            Set set = g59.r.B;
            Iterator it2 = g59.q.B(th).iterator();
            while (it2.hasNext()) {
                if (((Throwable) it2.next()) instanceof SSLException) {
                    for (Throwable th3 : g59.q.B(th)) {
                        zH = true;
                        if ((th3 instanceof CertificateExpiredException) || (th3 instanceof CertificateNotYetValidException)) {
                        }
                    }
                    break;
                }
            }
            zH = false;
        }
        rVar.K1 = Boolean.valueOf(zH);
        return rVar;
    }
}
