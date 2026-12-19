package d37;

import com.anthropic.claude.application.ClaudeApplication;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j3 implements Callable {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ j3(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        boolean zC;
        HashMap map;
        byte b = this.CF;
        Object obj = this.CH;
        Object obj2 = this.CG;
        switch (b) {
            case 0:
                ClaudeApplication claudeApplication = (ClaudeApplication) obj;
                long j = claudeApplication.getPackageManager().getPackageInfo(claudeApplication.getPackageName(), 0).lastUpdateTime;
                i58.q qVar = ((j5) obj2).CF;
                boolean z = true;
                if (qVar.B.getLong("rust_crashed_after_update_at_ms", -1L) != j) {
                    List listB = g47.d.B.B(claudeApplication);
                    if (listB == null || !listB.isEmpty()) {
                        Iterator it = listB.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                g47.j jVar = (g47.j) it.next();
                                if (jVar.D && jVar.C.getTimestamp() >= j) {
                                    if (g47.f.B(jVar.C) == g47.b.CF) {
                                        zC = jVar.C();
                                    } else {
                                        zC = true;
                                        if (g47.f.B(jVar.C) == g47.b.CJ) {
                                            zC = false;
                                        }
                                    }
                                    if (zC) {
                                    }
                                }
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        i58.p pVarB = qVar.B();
                        pVarB.G("rust_crashed_after_update_at_ms", j);
                        pVarB.B();
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                io.sentry.ch chVar = (io.sentry.ch) obj2;
                io.sentry.gb gbVar = (io.sentry.gb) obj;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, io.sentry.gq.F), 512);
                    try {
                        chVar.B(gbVar, bufferedWriter);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        return byteArray;
                    } catch (Throwable th) {
                        try {
                            bufferedWriter.close();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayOutputStream.close();
                        break;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            case 2:
                return io.sentry.android.core.bp.D(((io.sentry.android.core.bm) obj2).CF, (SentryAndroidOptions) obj);
            case 3:
                m00.k kVar = (m00.k) obj2;
                m00.w wVar = (m00.w) kVar.J.get((String) obj);
                p52.bb bbVar = p52.bb.CF;
                if (wVar == null) {
                    return bbVar;
                }
                Lock lock = wVar.Q.readLock();
                lock.getClass();
                l90.f fVar = kVar.P;
                try {
                    lock.lock();
                    try {
                        map = new HashMap(wVar.R);
                        lock.unlock();
                    } catch (Throwable th5) {
                        lock.unlock();
                        throw th5;
                    }
                } catch (InterruptedException e) {
                    l90.c.B(fVar, 5, p52.v.T(l90.d.CF, l90.d.CH), new m23.c(lock, (byte) 2), e, null, 48);
                    map = null;
                }
                return map != null ? map : bbVar;
            default:
                m00.w wVar2 = (m00.w) obj2;
                Set set = (Set) obj;
                if (wVar2.B.J.get()) {
                    return wVar2.C.B(set);
                }
                return null;
        }
    }
}
