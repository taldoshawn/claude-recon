package i02;

import com.anthropic.claude.mcpapps.HandoffReadLimitExceeded;
import h75.kt;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final class h2 {
    public final gv B;
    public final AtomicReference C = new AtomicReference(null);

    public h2(gv gvVar) {
        this.B = gvVar;
    }

    public final h3 B(h34.gf gfVar, long j, final boolean z) throws IOException {
        AtomicReference atomicReference = this.C;
        OkHttpClient okHttpClient = (OkHttpClient) atomicReference.get();
        Object objUpdateAndGet = atomicReference.updateAndGet(new UnaryOperator() { // from class: i02.gz
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                OkHttpClient okHttpClient2 = (OkHttpClient) obj;
                if (okHttpClient2 != null) {
                    if (z) {
                        okHttpClient2 = null;
                    }
                    if (okHttpClient2 != null) {
                        return okHttpClient2;
                    }
                }
                q20.bn bnVarC = ((OkHttpClient) this.B.B.invoke()).C();
                bnVarC.C = new q20.s();
                return new OkHttpClient(bnVarC);
            }
        });
        if (objUpdateAndGet == null) {
            p99.d.Q("Required value was null.");
            return null;
        }
        OkHttpClient okHttpClient2 = (OkHttpClient) objUpdateAndGet;
        if (okHttpClient != null && okHttpClient != okHttpClient2) {
            okHttpClient.BB.B();
        }
        q20.l lVarB = okHttpClient2.B(gw.B(gfVar));
        AtomicReference atomicReference2 = new AtomicReference(null);
        h1 h1Var = new h1(atomicReference2, (q24.q) lVarB);
        h1Var.L(p80.j.P(j), TimeUnit.MILLISECONDS);
        h1Var.N();
        try {
            try {
                q20.bx bxVarJ = ((q24.q) lVarB).J();
                h1Var.P();
                if (kt.P(atomicReference2)) {
                    return new h3(bxVarJ);
                }
                bxVarJ.close();
                throw new HandoffReadLimitExceeded(j, null);
            } catch (IOException e) {
                if (kt.P(atomicReference2)) {
                    throw e;
                }
                throw new HandoffReadLimitExceeded(j, e);
            }
        } catch (Throwable th) {
            h1Var.P();
            throw th;
        }
    }
}
