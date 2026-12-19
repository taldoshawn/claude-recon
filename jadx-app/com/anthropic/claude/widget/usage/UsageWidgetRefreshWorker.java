package com.anthropic.claude.widget.usage;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import g04.b;
import g12.j;
import g59.b1;
import g59.b2;
import g59.q;
import g59.z;
import g62.c;
import j97.bd;
import java.util.HashSet;
import java.util.Set;
import k88.kd;
import k92.b5;
import k92.c0;
import k92.c5;
import k92.v;
import p52.t;
import p58.f;
import p80.h;
import p80.l;
import p80.m;

/* JADX INFO: loaded from: classes6.dex */
public final class UsageWidgetRefreshWorker extends CoroutineWorker {
    public static final long K2;
    public static final long K3;
    public static final Set K4;
    public final kd CM;
    public final v CN;
    public final c5 CP;
    public final b5 JX;
    public final c0 JZ;
    public final j K0;
    public final c K1;

    static {
        h hVar = p80.j.CG;
        m mVar = m.MINUTES;
        K2 = l.W(1, mVar);
        K3 = l.W(30, mVar);
        K4 = t.D9(new Integer[]{401, 403});
    }

    public UsageWidgetRefreshWorker(Context context, WorkerParameters workerParameters, kd kdVar, v vVar, c5 c5Var, b5 b5Var, c0 c0Var, j jVar, c cVar) {
        super(context, workerParameters);
        this.CM = kdVar;
        this.CN = vVar;
        this.CP = c5Var;
        this.JX = b5Var;
        this.JZ = c0Var;
        this.K0 = jVar;
        this.K1 = cVar;
    }

    public static void P(Throwable th) {
        if (q.J(th)) {
            b1 b1Var = b1.B;
            b1.C("usage_widget_refresh: failed", new b2[]{b.BH("error_name", th)}, "Log");
        } else {
            b1 b1Var2 = b1.B;
            b1.L(th, "usage_widget_refresh: failed", z.CG, 8);
        }
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new bd(this, (b70.j) fVar, (byte) 14));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:10:0x002d, B:22:0x0051, B:32:0x006d, B:37:0x0088, B:39:0x0090, B:40:0x0096, B:41:0x00b9), top: B:46:0x000b }] */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (p90.b9.BX(r0, r1, r13) == r7) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
    
        if (p90.b9.BX(r0, r1, r13) != r7) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(j97.bd r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.widget.usage.UsageWidgetRefreshWorker.L(j97.bd):java.lang.Object");
    }

    public final g59.m M() {
        HashSet hashSet = this.CG.D;
        if (hashSet.contains("usage_widget_refresh_now")) {
            return new g59.m("now");
        }
        if (hashSet.contains("usage_widget_refresh_periodic")) {
            return new g59.m("periodic");
        }
        if (hashSet.contains("usage_widget_refresh_after_reset")) {
            return new g59.m("after_reset");
        }
        return hashSet.contains("usage_widget_refresh_ring_end") ? new g59.m("ring_end") : new g59.m("unknown");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x034f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x0350  */
    /* JADX WARN: Code duplicated, block: B:104:0x0358  */
    /* JADX WARN: Code duplicated, block: B:106:0x035c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0400  */
    /* JADX WARN: Code duplicated, block: B:140:0x0403  */
    /* JADX WARN: Code duplicated, block: B:35:0x0138  */
    /* JADX WARN: Code duplicated, block: B:37:0x0142  */
    /* JADX WARN: Code duplicated, block: B:39:0x014a  */
    /* JADX WARN: Code duplicated, block: B:42:0x016e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0176  */
    /* JADX WARN: Code duplicated, block: B:46:0x0193 A[PHI: r3 r4 r5
      0x0193: PHI (r3v30 java.lang.Object) = (r3v29 java.lang.Object), (r3v0 java.lang.Object) binds: [B:45:0x0191, B:8:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0193: PHI (r4v10 k92.b6) = (r4v9 k92.b6), (r4v12 k92.b6) binds: [B:45:0x0191, B:8:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0193: PHI (r5v3 k92.bz) = (r5v2 k92.bz), (r5v5 k92.bz) binds: [B:45:0x0191, B:8:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:74:0x022d A[PHI: r4 r5 r6
      0x022d: PHI (r4v13 k92.b6) = (r4v10 k92.b6), (r4v14 k92.b6), (r4v14 k92.b6), (r4v14 k92.b6), (r4v14 k92.b6), (r4v14 k92.b6) binds: [B:47:0x01a4, B:51:0x01be, B:53:0x01c6, B:55:0x01d4, B:57:0x01dc, B:150:0x022d] A[DONT_GENERATE, DONT_INLINE]
      0x022d: PHI (r5v6 k92.bz) = (r5v3 k92.bz), (r5v7 k92.bz), (r5v7 k92.bz), (r5v7 k92.bz), (r5v7 k92.bz), (r5v7 k92.bz) binds: [B:47:0x01a4, B:51:0x01be, B:53:0x01c6, B:55:0x01d4, B:57:0x01dc, B:150:0x022d] A[DONT_GENERATE, DONT_INLINE]
      0x022d: PHI (r6v2 p80.n) = (r6v1 p80.n), (r6v3 p80.n), (r6v3 p80.n), (r6v3 p80.n), (r6v3 p80.n), (r6v3 p80.n) binds: [B:47:0x01a4, B:51:0x01be, B:53:0x01c6, B:55:0x01d4, B:57:0x01dc, B:150:0x022d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x026a A[PHI: r3 r4 r5 r6
      0x026a: PHI (r3v40 java.lang.Object) = (r3v36 java.lang.Object), (r3v0 java.lang.Object) binds: [B:75:0x0268, B:6:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x026a: PHI (r4v17 k92.b6) = (r4v13 k92.b6), (r4v19 k92.b6) binds: [B:75:0x0268, B:6:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x026a: PHI (r5v10 k92.bz) = (r5v6 k92.bz), (r5v13 k92.bz) binds: [B:75:0x0268, B:6:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x026a: PHI (r6v6 p80.n) = (r6v2 p80.n), (r6v9 p80.n) binds: [B:75:0x0268, B:6:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x026e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0272  */
    /* JADX WARN: Code duplicated, block: B:89:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:91:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:93:0x0323  */
    /* JADX WARN: Code duplicated, block: B:95:0x0329  */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x03a2, code lost:
    
        if (r3 != r8) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x040e, code lost:
    
        if (r3 == r8) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01b8, code lost:
    
        if (r3 != r8) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x029e, code lost:
    
        if (r3 != r8) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0341, code lost:
    
        if (r7.C(r4, r25) != r8) goto L99;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object N(h34.k7 r25) {
        /*
            Method dump skipped, instruction units count: 1082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.widget.usage.UsageWidgetRefreshWorker.N(h34.k7):java.lang.Object");
    }
}
