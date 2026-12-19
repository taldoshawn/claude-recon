package i13;

import d48.dc;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes5.dex */
public final class bk extends q41.f {
    public final CompletableFuture B0;
    public final /* synthetic */ bl B1;
    public final OkHttpClient S;
    public final q24.q T;
    public final q24.q V;
    public final q24.q W;
    public final AtomicBoolean X;
    public volatile boolean Z;

    public bk(bl blVar, q27.j jVar, OkHttpClient okHttpClient, OkHttpClient okHttpClient2) {
        this.B1 = blVar;
        this.S = okHttpClient;
        q24.q qVar = jVar.B;
        this.T = qVar;
        q24.q qVar2 = (q24.q) okHttpClient.B(jVar.G);
        this.V = qVar2;
        this.W = (q24.q) okHttpClient2.B(jVar.G);
        this.X = new AtomicBoolean();
        this.B0 = new CompletableFuture();
        L(4000L, TimeUnit.MILLISECONDS);
        qVar2.D(jVar.B.CK);
        qVar2.D(new bj(this, (byte) 0));
        qVar.D(new bj(this, (byte) 1));
    }

    @Override // q41.f
    public final void Q() {
        Object lVar;
        if (!this.Z && this.B1.B.B() >= this.B1.D) {
            try {
                this.S.B.B().execute(new dc(this, (byte) 16));
                lVar = p51.b2.B;
            } catch (Throwable th) {
                lVar = new p51.l(th);
            }
            if (!(lVar instanceof p51.l)) {
                return;
            }
        }
        this.B0.complete(null);
    }
}
