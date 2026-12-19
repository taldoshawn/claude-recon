package i02;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import com.anthropic.claude.networking.sse.SseStreamException;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class fb extends p60.l implements p69.k {
    public final /* synthetic */ byte CF = 0;
    public /* synthetic */ String CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb(p70.b7 b7Var, p70.b2 b2Var, p69.g gVar, String str, p58.f fVar) {
        super(3, fVar);
        this.CJ = b7Var;
        this.CK = b2Var;
        this.CL = gVar;
        this.CG = str;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Exception {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.CL;
        Object obj5 = this.CK;
        Object obj6 = this.CJ;
        switch (b) {
            case 0:
                fb fbVar = new fb((c2) obj6, (dp) obj5, (fq) obj4, (p58.f) obj3);
                fbVar.CG = (String) obj;
                fbVar.CH = (List) obj2;
                return fbVar.invokeSuspend(b2Var);
            default:
                fb fbVar2 = new fb((p70.b7) obj6, (p70.b2) obj5, (p69.g) obj4, this.CG, (p58.f) obj3);
                fbVar2.CH = (Throwable) obj2;
                fbVar2.invokeSuspend(b2Var);
                return b2Var;
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Exception {
        boolean zIsTerminated;
        d27.d dVar;
        switch (this.CF) {
            case 0:
                String str = this.CG;
                List list = (List) this.CH;
                p51.j.F(obj);
                c2 c2Var = (c2) this.CJ;
                dp dpVar = (dp) this.CK;
                String str2 = dpVar.B;
                fq fqVar = (fq) this.CL;
                m06.d dVar2 = c2Var.C;
                if (dVar2 == null || !c2Var.B()) {
                    return c3.CH;
                }
                if (c2Var.D || ((Boolean) ((d98.hp) dVar2.CF).invoke()).booleanValue() || !((Boolean) ((d98.hp) dVar2.CH).invoke()).booleanValue()) {
                    return c3.CG;
                }
                c3 c3Var = (c3) ((d2.bd) dVar2.CK).invoke(str, list, str2);
                if (c3Var != c3.CF) {
                    return c3Var;
                }
                AutoCloseable autoCloseableG = fqVar.G(dpVar.B);
                AutoCloseable autoCloseable = c2Var.F;
                if (autoCloseable != null) {
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (autoCloseable instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else if (autoCloseable instanceof TypedArray) {
                        ((TypedArray) autoCloseable).recycle();
                    } else if (autoCloseable instanceof MediaMetadataRetriever) {
                        ((MediaMetadataRetriever) autoCloseable).release();
                    } else {
                        if (!(autoCloseable instanceof MediaDrm)) {
                            p99.d.W();
                            return null;
                        }
                        ((MediaDrm) autoCloseable).release();
                    }
                }
                c2Var.F = autoCloseableG;
                return c3Var;
            default:
                Throwable th = (Throwable) this.CH;
                p51.j.F(obj);
                if (th instanceof CancellationException) {
                    throw th;
                }
                ((p70.b7) this.CJ).CF = th;
                ((p70.b2) this.CK).CF = ((Boolean) ((p69.g) this.CL).invoke(th)).booleanValue();
                g31.j jVar = g31.j.CG;
                String str3 = this.CG;
                p70.b2 b2Var = (p70.b2) this.CK;
                c48.m mVar = g31.l.B;
                if (mVar != null && mVar.H(jVar)) {
                    String str4 = b2Var.CF ? " terminally" : "";
                    int i = j10.hj.F;
                    SseStreamException sseStreamException = th instanceof SseStreamException ? (SseStreamException) th : null;
                    mVar.J(jVar, "Claude", d98.fq.L(str3, " failed", str4, ": ", (sseStreamException == null || (dVar = sseStreamException.CF) == null) ? i3.b.B4(th) : i93.x.BV(dVar)));
                }
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb(c2 c2Var, dp dpVar, fq fqVar, p58.f fVar) {
        super(3, fVar);
        this.CJ = c2Var;
        this.CK = dpVar;
        this.CL = fqVar;
    }
}
