package f4;

import android.os.Build;
import android.os.Trace;
import java.text.BreakIterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class b8 {
    public static final h9.b7 B = new h9.b7(new b5((byte) 0), (byte) 1);
    public static final AtomicBoolean C = new AtomicBoolean(false);
    public static Boolean D;

    public static final void B(final n4.l lVar, final n4.bs bsVar, final n8.n nVar, final o1.c cVar, final List list, final boolean z, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Executor executor = (Executor) bfVar.Q(B);
        if (executor == null || !C(lVar.CG.length())) {
            bfVar.CD(842552083);
            bfVar.Z(false);
            return;
        }
        bfVar.CD(841026976);
        final o6.r rVar = (o6.r) bfVar.Q(m4.cm.N);
        final o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        try {
            executor.execute(new Runnable() { // from class: f4.b7
                @Override // java.lang.Runnable
                public final void run() {
                    j4.f fVarB9;
                    n4.bs bsVar2 = bsVar;
                    o6.r rVar2 = rVar;
                    n4.l lVar2 = lVar;
                    o6.d dVar2 = dVar;
                    n8.n nVar2 = nVar;
                    boolean z8 = z;
                    o1.c cVar2 = cVar;
                    Trace.beginSection("BackgroundTextMeasurement");
                    try {
                        j4.l lVarK = j4.s.K();
                        j4.f fVar = lVarK instanceof j4.f ? (j4.f) lVarK : null;
                        if (fVar == null || (fVarB9 = fVar.B9(null, null)) == null) {
                            throw new IllegalStateException("Cannot create a mutable snapshot of a read-only snapshot");
                        }
                        try {
                            j4.l lVarN = fVarB9.N();
                            try {
                                n4.bs bsVarN = n4.bg.N(bsVar2, rVar2);
                                List list2 = list;
                                if (list2 == null) {
                                    list2 = p52.b9.CF;
                                }
                                new b64.q(list2, lVar2, bsVarN, nVar2, cVar2, dVar2, z8).F();
                                AtomicBoolean atomicBoolean = b8.C;
                                if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
                                    BreakIterator.getLineInstance();
                                }
                                j4.l.W(lVarN);
                                fVarB9.B3().F();
                                fVarB9.D();
                                Trace.endSection();
                            } catch (Throwable th) {
                                j4.l.W(lVarN);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                fVarB9.D();
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
        bfVar.Z(false);
    }

    public static final boolean C(int i) {
        if (Build.VERSION.SDK_INT < 28 || i < 8 || i >= 1000) {
            return false;
        }
        Boolean boolValueOf = D;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
            D = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
