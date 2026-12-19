package com.anthropic.claude.processkeepalive;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import b70.j;
import c08.h;
import c08.z;
import d62.w;
import g59.b1;
import g59.b2;
import i71.r;
import i71.s;
import java.util.concurrent.atomic.AtomicInteger;
import p58.f;
import p59.b;
import p90.b9;

/* JADX INFO: loaded from: classes5.dex */
public final class ProcessKeepaliveWorker extends CoroutineWorker {
    public ProcessKeepaliveWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new w(this, (j) fVar, (byte) 14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final Object L(w wVar) {
        WorkerParameters workerParameters = this.CG;
        h hVar = workerParameters.C;
        int i = workerParameters.F;
        Object objC2 = wVar.CH;
        long j = wVar.CJ;
        AtomicInteger atomicInteger = this.CH;
        try {
            if (j != 0) {
                long j30 = wVar.CG;
                p51.j.F(objC2);
                j = j30;
            } else {
                p51.j.F(objC2);
                if (hVar.F("enqueuing_process_start", -1L) != Process.getStartElapsedRealtime()) {
                    b1 b1Var = b1.B;
                    b1.C("ProcessKeepaliveWorker: process restarted since enqueue, bailing", new b2[0], "Log");
                    return z.C();
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                b1 b1Var2 = b1.B;
                b1.C("ProcessKeepaliveWorker: holding", new b2[]{new b2("attempt", new Integer(i))}, "Log");
                int iD = hVar.D("releases_at_enqueue", -1);
                long j60 = r.B;
                s sVar = new s(iD);
                wVar.CG = jElapsedRealtime;
                wVar.CJ = true;
                objC2 = b9.C2(j60, sVar, wVar);
                b bVar = b.CF;
                j = jElapsedRealtime;
                if (objC2 == bVar) {
                    return bVar;
                }
            }
            if (F() && Build.VERSION.SDK_INT >= 31 && atomicInteger.get() != 1) {
                b1 b1Var3 = b1.B;
                b1.C("ProcessKeepaliveWorker: stopped before cap, not by the app", new b2[]{new b2("stop_reason", new Integer(atomicInteger.get())), new b2("attempt", new Integer(i)), new b2("held_ms", new Long(SystemClock.elapsedRealtime() - (j == true ? 1L : 0L)))}, "Log");
            }
            return z.C();
        } catch (Throwable th) {
            if (F() && Build.VERSION.SDK_INT >= 31 && atomicInteger.get() != 1) {
                b1 b1Var4 = b1.B;
                b1.C("ProcessKeepaliveWorker: stopped before cap, not by the app", new b2[]{new b2("stop_reason", new Integer(atomicInteger.get())), new b2("attempt", new Integer(i)), new b2("held_ms", new Long(SystemClock.elapsedRealtime() - j))}, "Log");
            }
            throw th;
        }
    }
}
