package q24;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Runnable {
    public final q20.m CF;
    public volatile AtomicInteger CG = new AtomicInteger(0);
    public final /* synthetic */ q CH;

    public m(q qVar, q20.m mVar) {
        this.CH = qVar;
        this.CF = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OkHttpClient okHttpClient;
        String strConcat = "OkHttp ".concat(this.CH.CG.B.L());
        q qVar = this.CH;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            qVar.CL.N();
            boolean z = false;
            try {
                try {
                    try {
                        this.CF.J(qVar, qVar.H());
                        okHttpClient = qVar.CF;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            q32.g gVar = q32.g.B;
                            q32.g gVar2 = q32.g.B;
                            StringBuilder sb = new StringBuilder("Callback failure for ");
                            StringBuilder sb2 = new StringBuilder(qVar.K6 ? "canceled " : "");
                            sb2.append(qVar.CH ? "web socket" : "call");
                            sb2.append(" to ");
                            sb2.append(qVar.CG.B.L());
                            sb.append(sb2.toString());
                            gVar2.M(4, sb.toString(), e);
                        } else {
                            this.CF.G(e);
                        }
                        okHttpClient = qVar.CF;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        qVar.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            iOException.initCause(th);
                            this.CF.G(iOException);
                        }
                        if (!(th instanceof InterruptedException)) {
                            throw th;
                        }
                        Thread.currentThread().interrupt();
                        okHttpClient = qVar.CF;
                    }
                } catch (Throwable th2) {
                    qVar.CF.B.D(this);
                    throw th2;
                }
            } catch (IOException e14) {
                e = e14;
            } catch (Throwable th3) {
                th = th3;
            }
            okHttpClient.B.D(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
