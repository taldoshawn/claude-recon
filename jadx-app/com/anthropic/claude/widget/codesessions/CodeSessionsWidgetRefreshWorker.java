package com.anthropic.claude.widget.codesessions;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import g59.b1;
import g59.b2;
import g59.z;
import j18.dg2;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import k88.kd;
import k88.kj;
import k89.b4;
import k89.b5;
import k89.bd;
import k89.w;
import k92.b6;
import k92.v;
import p52.t;

/* JADX INFO: loaded from: classes6.dex */
public final class CodeSessionsWidgetRefreshWorker extends CoroutineWorker {
    public static final long K2;
    public static final long K3;
    public static final Set K4;
    public final kd CM;
    public final v CN;
    public final bd CP;
    public final w JX;
    public final b5 JZ;
    public final g12.j K0;
    public final g62.c K1;

    static {
        p80.h hVar = p80.j.CG;
        K2 = p80.l.W(2, p80.m.HOURS);
        K3 = p80.l.W(5, p80.m.MINUTES);
        K4 = t.D9(new Integer[]{401, 403});
    }

    public CodeSessionsWidgetRefreshWorker(Context context, WorkerParameters workerParameters, kd kdVar, v vVar, bd bdVar, w wVar, b5 b5Var, g12.j jVar, g62.c cVar) {
        super(context, workerParameters);
        this.CM = kdVar;
        this.CN = vVar;
        this.CP = bdVar;
        this.JX = wVar;
        this.JZ = b5Var;
        this.K0 = jVar;
        this.K1 = cVar;
    }

    public static void P(Throwable th) {
        if (g59.q.J(th)) {
            b1 b1Var = b1.B;
            b1.C("code_sessions_widget_refresh: failed", new b2[]{g04.b.BH("error_name", th)}, "Log");
        } else {
            b1 b1Var2 = b1.B;
            b1.L(th, "code_sessions_widget_refresh: failed", z.CG, 8);
        }
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(p58.f fVar) {
        return L(new j97.bd(this, (b70.j) fVar, (byte) 11));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008e A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:10:0x002d, B:22:0x004f, B:32:0x006b, B:37:0x0086, B:39:0x008e, B:40:0x0094, B:41:0x00b7), top: B:46:0x000b }] */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if (p90.b9.BX(r0, r1, r13) == r7) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
    
        if (p90.b9.BX(r0, r1, r13) != r7) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(j97.bd r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.widget.codesessions.CodeSessionsWidgetRefreshWorker.L(j97.bd):java.lang.Object");
    }

    public final g59.m M() {
        WorkerParameters workerParameters = this.CG;
        if (workerParameters.D.contains("code_sessions_widget_refresh_now")) {
            return new g59.m("now");
        }
        return workerParameters.D.contains("code_sessions_widget_refresh_push") ? new g59.m("push") : new g59.m("periodic");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0396  */
    /* JADX WARN: Code duplicated, block: B:102:0x03a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:105:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:107:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:109:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:111:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:115:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:117:0x03de  */
    /* JADX WARN: Code duplicated, block: B:119:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:121:0x03f2 A[PHI: r3 r6
      0x03f2: PHI (r3v9 java.lang.Object) = (r3v2 java.lang.Object), (r3v12 java.lang.Object) binds: [B:120:0x03f0, B:15:0x00e8] A[DONT_GENERATE, DONT_INLINE]
      0x03f2: PHI (r6v14 java.lang.Object) = (r6v2 java.lang.Object), (r6v0 java.lang.Object) binds: [B:120:0x03f0, B:15:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:127:0x0406  */
    /* JADX WARN: Code duplicated, block: B:129:0x0409  */
    /* JADX WARN: Code duplicated, block: B:133:0x041d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x041e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0103 A[PHI: r6
      0x0103: PHI (r6v8 java.lang.Object) = (r6v0 java.lang.Object), (r6v11 java.lang.Object) binds: [B:3:0x0027, B:19:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x010b  */
    /* JADX WARN: Code duplicated, block: B:25:0x011c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0133 A[PHI: r6
      0x0133: PHI (r6v5 java.lang.Object) = (r6v0 java.lang.Object), (r6v10 java.lang.Object) binds: [B:3:0x0027, B:26:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x013b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0153  */
    /* JADX WARN: Code duplicated, block: B:33:0x0166 A[PHI: r6
      0x0166: PHI (r6v1 java.lang.Object) = (r6v0 java.lang.Object), (r6v7 java.lang.Object) binds: [B:3:0x0027, B:32:0x0164] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x016d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0188 A[PHI: r6
      0x0188: PHI (r6v19 java.lang.Object) = (r6v4 java.lang.Object), (r6v0 java.lang.Object) binds: [B:36:0x0186, B:13:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0195  */
    /* JADX WARN: Code duplicated, block: B:41:0x019b  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:46:0x01d2 A[PHI: r3 r4 r5 r6 r14
      0x01d2: PHI (r3v14 k92.b6) = (r3v13 k92.b6), (r3v16 k92.b6) binds: [B:45:0x01d0, B:10:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01d2: PHI (r4v6 k89.b4) = (r4v5 k89.b4), (r4v8 k89.b4) binds: [B:45:0x01d0, B:10:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01d2: PHI (r5v2 p80.n) = (r5v1 p80.n), (r5v4 p80.n) binds: [B:45:0x01d0, B:10:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01d2: PHI (r6v21 java.lang.Object) = (r6v20 java.lang.Object), (r6v0 java.lang.Object) binds: [B:45:0x01d0, B:10:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01d2: PHI (r14v1 boolean) = (r14v0 boolean), (r14v2 boolean) binds: [B:45:0x01d0, B:10:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:50:0x01df  */
    /* JADX WARN: Code duplicated, block: B:53:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:56:0x0212 A[PHI: r0 r2 r3 r4 r5 r6 r10 r14 r19
      0x0212: PHI (r0v67 ??) = (r0v60 ??), (r0v146 ??) binds: [B:55:0x0210, B:9:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r2v7 com.anthropic.claude.widget.codesessions.q) = (r2v6 com.anthropic.claude.widget.codesessions.q), (r2v12 com.anthropic.claude.widget.codesessions.q) binds: [B:55:0x0210, B:9:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r3v17 k92.b6) = (r3v14 k92.b6), (r3v19 k92.b6) binds: [B:55:0x0210, B:9:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r4v9 k89.b4) = (r4v6 k89.b4), (r4v11 k89.b4) binds: [B:55:0x0210, B:9:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r5v5 p80.n) = (r5v2 p80.n), (r5v7 p80.n) binds: [B:55:0x0210, B:9:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r6v23 java.lang.Object) = (r6v22 java.lang.Object), (r6v0 java.lang.Object) binds: [B:55:0x0210, B:9:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r10v2 ??) = (r10v10 ??), (r10v11 ??) binds: [B:55:0x0210, B:9:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r14v3 boolean) = (r14v1 boolean), (r14v4 boolean) binds: [B:55:0x0210, B:9:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r19v1 ??) = (r19v0 ??), (r19v5 ??) binds: [B:55:0x0210, B:9:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0228 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x023c  */
    /* JADX WARN: Code duplicated, block: B:64:0x024b  */
    /* JADX WARN: Code duplicated, block: B:66:0x026a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0298 A[PHI: r2 r3 r4 r5 r14
      0x0298: PHI (r2v13 com.anthropic.claude.widget.codesessions.q) = (r2v7 com.anthropic.claude.widget.codesessions.q), (r2v15 com.anthropic.claude.widget.codesessions.q) binds: [B:69:0x0296, B:8:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0298: PHI (r3v20 k92.b6) = (r3v17 k92.b6), (r3v22 k92.b6) binds: [B:69:0x0296, B:8:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0298: PHI (r4v12 k89.b4) = (r4v9 k89.b4), (r4v14 k89.b4) binds: [B:69:0x0296, B:8:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0298: PHI (r5v8 p80.n) = (r5v5 p80.n), (r5v10 p80.n) binds: [B:69:0x0296, B:8:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0298: PHI (r14v5 boolean) = (r14v3 boolean), (r14v6 boolean) binds: [B:69:0x0296, B:8:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x02df A[PHI: r2 r3 r4 r5 r6 r14
      0x02df: PHI (r2v16 com.anthropic.claude.widget.codesessions.q) = (r2v13 com.anthropic.claude.widget.codesessions.q), (r2v20 com.anthropic.claude.widget.codesessions.q) binds: [B:71:0x02dd, B:7:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r3v23 k92.b6) = (r3v20 k92.b6), (r3v25 k92.b6) binds: [B:71:0x02dd, B:7:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r4v15 k89.b4) = (r4v12 k89.b4), (r4v18 k89.b4) binds: [B:71:0x02dd, B:7:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r5v11 p80.n) = (r5v8 p80.n), (r5v14 p80.n) binds: [B:71:0x02dd, B:7:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r6v31 java.lang.Object) = (r6v30 java.lang.Object), (r6v0 java.lang.Object) binds: [B:71:0x02dd, B:7:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r14v7 boolean) = (r14v5 boolean), (r14v8 boolean) binds: [B:71:0x02dd, B:7:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0311  */
    /* JADX WARN: Code duplicated, block: B:81:0x0315  */
    /* JADX WARN: Code duplicated, block: B:83:0x0347  */
    /* JADX WARN: Code duplicated, block: B:87:0x0353  */
    /* JADX WARN: Code duplicated, block: B:94:0x0382  */
    /* JADX WARN: Code duplicated, block: B:96:0x038a  */
    /* JADX WARN: Code duplicated, block: B:98:0x038e  */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x03ce, code lost:
    
        if (r6 != r8) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0415, code lost:
    
        if (r6 == r8) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0373, code lost:
    
        if (r7.C(r3, r27) != r8) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v121, types: [p80.n[]] */
    /* JADX WARN: Type inference failed for: r0v127, types: [p80.n[]] */
    /* JADX WARN: Type inference failed for: r0v130, types: [p80.n[]] */
    /* JADX WARN: Type inference failed for: r0v138, types: [p80.n[]] */
    /* JADX WARN: Type inference failed for: r0v141, types: [p80.n[]] */
    /* JADX WARN: Type inference failed for: r0v146 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v95, types: [p80.n[]] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.io.Serializable, java.lang.Object, p80.n[]] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r19v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum N(e38.gl r27) {
        /*
            Method dump skipped, instruction units count: 1094
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.widget.codesessions.CodeSessionsWidgetRefreshWorker.N(e38.gl):java.lang.Enum");
    }

    public final Object Q(dg2 dg2Var, q qVar, b6 b6Var, b4 b4Var, p80.n nVar, k80.c cVar) {
        Object objN = cVar.CG;
        p51.j.F(objN);
        boolean z = cVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (!z) {
            ArrayList arrayListB = p.B(dg2Var.B);
            if (arrayListB.isEmpty() && !dg2Var.B.isEmpty()) {
                List list = qVar != null ? qVar.D : null;
                if (list != null && !list.isEmpty()) {
                    return b2Var;
                }
            }
            q qVar2 = new q(b6Var, nVar, arrayListB);
            k73.j jVar = new k73.j((Object) this, (Object) b4Var, (Object) b6Var, (byte) 19);
            cVar.CH = true;
            bd bdVar = this.CP;
            bdVar.getClass();
            objN = bdVar.N(qVar2, jVar, new kj(bdVar, cVar, (byte) 5));
            p59.b bVar = p59.b.CF;
            if (objN == bVar) {
                return bVar;
            }
        }
        Boolean bool = (Boolean) objN;
        bool.booleanValue();
        b1 b1Var = b1.B;
        b1.C("code_sessions_widget_refresh: fetched", new b2[]{g04.b.BC("trigger", M()), new b2("wrote", bool)}, "Log");
        return b2Var;
    }
}
