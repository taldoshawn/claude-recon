package q24;

import d54.r3;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import q20.bg;
import q20.bh;
import q20.bx;
import q41.bj;
import q41.bs;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements bh {
    public static final b B = new b();

    @Override // q20.bh
    public final bx intercept(bg bgVar) throws IOException {
        Object hVar;
        q27.j jVar = (q27.j) bgVar;
        q qVar = jVar.B;
        synchronized (qVar) {
            if (!qVar.K5) {
                throw new IllegalStateException("released");
            }
            if (qVar.K2 || qVar.K1 || qVar.K4 || qVar.K3) {
                throw new IllegalStateException("Check failed.");
            }
        }
        j jVar2 = qVar.CP;
        jVar2.getClass();
        r rVarB = jVar2.B();
        OkHttpClient okHttpClient = qVar.CF;
        int i = jVar.J;
        j7.c cVar = rVarB.K;
        q29.n nVar = rVarB.M;
        if (nVar != null) {
            hVar = new q29.p(okHttpClient, rVarB, jVar, nVar);
        } else {
            rVarB.G.setSoTimeout(i);
            bs bsVarT = ((bj) cVar.CH).CF.T();
            long j = i;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            bsVarT.L(j, timeUnit);
            ((q41.bh) cVar.CJ).CF.T().L(jVar.K, timeUnit);
            hVar = new q28.h(okHttpClient, rVarB, cVar);
        }
        r3 r3Var = new r3(qVar, jVar2, hVar);
        qVar.K0 = r3Var;
        qVar.K7 = r3Var;
        synchronized (qVar) {
            qVar.K1 = true;
            qVar.K2 = true;
        }
        if (!qVar.K6) {
            return q27.j.B(jVar, 0, r3Var, null, 0, 0, 0, null, null, null, null, null, null, null, null, 2097149).C(jVar.G);
        }
        p99.d.B7("Canceled");
        return null;
    }
}
