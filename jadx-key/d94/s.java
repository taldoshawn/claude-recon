package d94;

import c70.t4;
import d89.md;
import f04.f2;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.UnknownHostException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;
import kotlinx.serialization.SerializationException;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements b2 {
    public static final q14.w D = h47.d.BJ(q18.h.B);
    public final OkHttpClient B;
    public final q20.br C;

    public s(OkHttpClient okHttpClient, String str, String str2, long j) {
        q20.bn bnVarC = okHttpClient.C();
        bnVarC.C = new q20.s(0, 1L, TimeUnit.SECONDS);
        bnVarC.H = false;
        bnVarC.L = false;
        bnVarC.M = false;
        Duration durationOfSeconds = Duration.ofSeconds(p80.j.B6(j, p80.m.SECONDS), p80.j.T(j));
        durationOfSeconds.getClass();
        bnVarC.B2 = q21.l.C("timeout", durationOfSeconds.toMillis(), TimeUnit.MILLISECONDS);
        bnVarC.D.add(new r(str2, (byte) 0));
        this.B = new OkHttpClient(bnVarC);
        q20.bq bqVar = new q20.bq();
        bqVar.J(str.concat("hello"));
        this.C = new q20.br(bqVar);
    }

    public static t4 D(q20.bx bxVar) throws Throwable {
        boolean zH;
        String strF = q20.bx.F(bxVar, "cf-mitigated");
        q20.bx.F(bxVar, "x-claude-error-code");
        q20.bx.F(bxVar, "x-mcp-upstream-content-type");
        if (p79.b5.BX(strF, "challenge")) {
            return t4.EDGE_CHALLENGE;
        }
        if (bxVar.K6) {
            return t4.REDIRECTED;
        }
        if (bxVar.CJ == 200) {
            String strJ = bxVar.S(256L).J();
            try {
                q14.w wVar = D;
                b64.q qVar = wVar.C;
                zH = p70.q.H(((q) wVar.B(g51.p.B(q.class), strJ)).B, "hello");
            } catch (SerializationException unused) {
                zH = false;
            }
            if (zH) {
                return t4.REACHED;
            }
        }
        return t4.OTHER_HTTP;
    }

    @Override // d94.b2
    public final Object B(d65.n nVar) {
        return C(new md(this, nVar, (byte) 18));
    }

    public final Enum C(md mdVar) {
        Object objB0 = mdVar.CG;
        try {
            if (mdVar.CH) {
                p51.j.F(objB0);
            } else {
                p51.j.F(objB0);
                q20.l lVarB = this.B.B(this.C);
                mdVar.CH = true;
                objB0 = f2.B0(lVarB, mdVar);
                p59.b bVar = p59.b.CF;
                if (objB0 == bVar) {
                    return bVar;
                }
            }
            Closeable closeable = (Closeable) objB0;
            try {
                t4 t4VarD = D((q20.bx) closeable);
                p65.b.B(closeable, null);
                return t4VarD;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    p65.b.B(closeable, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            if (e instanceof UnknownHostException) {
                return t4.DNS_FAILED;
            }
            if (e instanceof SSLException) {
                return t4.TLS_FAILED;
            }
            return e instanceof InterruptedIOException ? t4.TIMED_OUT : t4.CONNECT_FAILED;
        }
    }
}
