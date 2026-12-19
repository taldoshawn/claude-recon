package com.anthropic.claude.conversation.bardhub.connection;

import b05.dh;
import b19.c2;
import c61.g1;
import com.anthropic.claude.core.telemetry.SilentException;
import com.anthropic.claude.networking.rpc.contract.ConnectException;
import d37.s;
import d85.d;
import d98.fq;
import d98.nv;
import e92.bb;
import f04.dp;
import f04.fx;
import f14.c4;
import f41.kp;
import f44.jz;
import f62.cb;
import f62.dj;
import f62.dm;
import f67.b4;
import f67.n;
import f67.r;
import f67.x;
import f70.v;
import g04.b2;
import g59.b1;
import g59.z;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import m90.jm;
import p51.j;
import p70.b5;
import p70.b6;
import p70.b7;
import p90.b8;
import p90.b9;
import p90.cr;
import p90.cx;
import p92.k;
import p92.p;
import p96.f;
import q14.w;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final b8 B;
    public volatile String B0;
    public boolean B1;
    public boolean B2;
    public final b2 C;
    public final d D;
    public final String F;
    public final g1 G;
    public final d87.b H;
    public final boolean J;
    public final long K;
    public final bb L;
    public final s M;
    public final nv N;
    public final boolean P;
    public final r Q;
    public final cb R;
    public cx S;
    public volatile AtomicReference V;
    public boolean Z;
    public final AtomicReference T = new AtomicReference(null);
    public final k W = jm.B(-1, 0, null, 6);
    public final k X = jm.B(0, 0, null, 7);

    public b(f fVar, b2 b2Var, d dVar, String str, g1 g1Var, d87.b bVar, boolean z, long j, bb bbVar, s sVar, nv nvVar, boolean z8, r rVar, cb cbVar) {
        this.B = fVar;
        this.C = b2Var;
        this.D = dVar;
        this.F = str;
        this.G = g1Var;
        this.H = bVar;
        this.J = z;
        this.K = j;
        this.L = bbVar;
        this.M = sVar;
        this.N = nvVar;
        this.P = z8;
        this.Q = rVar;
        this.R = cbVar;
        this.Z = !z8;
    }

    public static boolean D(Throwable th) {
        ConnectException connectException = th instanceof ConnectException ? (ConnectException) th : null;
        if ((connectException != null ? connectException.B() : null) != i28.b.RESOURCE_EXHAUSTED) {
            return false;
        }
        w wVar = v.B;
        return v.BF(th) == null || fx.X(th) != null;
    }

    public static void K(Throwable th) {
        try {
            String strB4 = i3.b.B4(th);
            dp.C8(p52.v.T("hub_stream_loop_fault", strB4), z.CG, "hub stream loop threw: ".concat(strB4), th, false, null, null, 232);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0694  */
    /* JADX WARN: Code duplicated, block: B:101:0x0699  */
    /* JADX WARN: Code duplicated, block: B:104:0x069e  */
    /* JADX WARN: Code duplicated, block: B:107:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:1092:0x0a38 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:112:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:115:0x06c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:1172:0x0a2e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1254:0x0d38 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0701  */
    /* JADX WARN: Code duplicated, block: B:1333:0x0a26 A[EXC_TOP_SPLITTER, PHI: r0 r1 r4 r5 r6 r7 r9 r10 r11 r13 r14 r15 r16 r19 r23 r33 r34 r35 r36 r37 r38 r39 r40 r41 r42 r44 r45 r47 r48 r54 r58
      0x0a26: PHI (r0v120 int) = (r0v119 int), (r0v122 int) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r1v167 f67.g) = (r1v166 f67.g), (r1v187 f67.g) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r4v81 p70.b2) = (r4v80 p70.b2), (r4v98 p70.b2) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r5v44 p90.c7) = (r5v43 p90.c7), (r5v46 p90.c7) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r6v23 p70.b7) = (r6v22 p70.b7), (r6v24 p70.b7) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r7v23 p70.b7) = (r7v22 p70.b7), (r7v24 p70.b7) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r9v24 com.anthropic.claude.conversation.bardhub.connection.b) = 
      (r9v23 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v25 com.anthropic.claude.conversation.bardhub.connection.b)
     binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r10v24 p70.b5) = (r10v23 p70.b5), (r10v25 p70.b5) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r11v22 p70.b2) = (r11v21 p70.b2), (r11v23 p70.b2) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r13v23 ??) = (r13v67 ??), (r13v68 ??) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r14v10 b05.dh) = (r14v9 b05.dh), (r14v11 b05.dh) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r15v22 p70.b7) = (r15v21 p70.b7), (r15v23 p70.b7) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r16v114 java.lang.Object) = (r16v113 java.lang.Object), (r16v0 java.lang.Object) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r19v12 p70.b6) = (r19v11 p70.b6), (r19v14 p70.b6) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r23v13 p70.b2) = (r23v12 p70.b2), (r23v15 p70.b2) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r33v20 p70.b2) = (r33v19 p70.b2), (r33v21 p70.b2) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r34v17 d85.z) = (r34v16 d85.z), (r34v19 d85.z) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r35v22 p70.b7) = (r35v21 p70.b7), (r35v23 p70.b7) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r36v20 int) = (r36v19 int), (r36v21 int) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r37v22 p70.b2) = (r37v21 p70.b2), (r37v23 p70.b2) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r38v18 java.lang.String) = (r38v17 java.lang.String), (r38v19 java.lang.String) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r39v22 p70.b2) = (r39v21 p70.b2), (r39v23 p70.b2) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r40v20 java.lang.String) = (r40v19 java.lang.String), (r40v21 java.lang.String) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r41v20 p70.b2) = (r41v19 p70.b2), (r41v21 p70.b2) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r42v22 java.util.concurrent.atomic.AtomicReference) = (r42v21 java.util.concurrent.atomic.AtomicReference), (r42v23 java.util.concurrent.atomic.AtomicReference) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r44v24 int) = (r44v23 int), (r44v25 int) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r45v22 b19.c2) = (r45v21 b19.c2), (r45v23 b19.c2) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r47v10 int) = (r47v9 int), (r47v12 int) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r48v24 long) = (r48v23 long), (r48v25 long) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r54v3 p92.p) = (r54v2 p92.p), (r54v5 p92.p) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE]
      0x0a26: PHI (r58v19 ??) = (r58v55 ??), (r58v56 ??) binds: [B:372:0x0a24, B:49:0x038b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0716 A[Catch: all -> 0x0f62, TRY_LEAVE, TryCatch #171 {all -> 0x0f62, blocks: (B:132:0x0703, B:134:0x0716), top: B:1279:0x0703 }] */
    /* JADX WARN: Code duplicated, block: B:1363:0x0908 A[EXC_TOP_SPLITTER, PHI: r0 r1 r4 r5 r6 r7 r9 r10 r11 r13 r15 r19 r23 r33 r34 r35 r36 r37 r38 r39 r40 r41 r42 r44 r45 r47 r48 r58
      0x0908: PHI (r0v111 int) = (r0v107 int), (r0v109 int), (r0v109 int), (r0v113 int) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r1v124 f67.g) = (r1v107 f67.g), (r1v122 f67.g), (r1v122 f67.g), (r1v143 f67.g) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r4v41 p70.b2) = (r4v38 p70.b2), (r4v40 p70.b2), (r4v40 p70.b2), (r4v42 p70.b2) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r5v29 java.lang.String) = (r5v23 java.lang.String), (r5v25 java.lang.String), (r5v25 java.lang.String), (r5v32 java.lang.String) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r6v16 p70.b7) = (r6v12 p70.b7), (r6v14 p70.b7), (r6v14 p70.b7), (r6v17 p70.b7) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r7v16 p70.b7) = (r7v12 p70.b7), (r7v14 p70.b7), (r7v14 p70.b7), (r7v17 p70.b7) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r9v17 com.anthropic.claude.conversation.bardhub.connection.b) = 
      (r9v13 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v15 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v15 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v18 com.anthropic.claude.conversation.bardhub.connection.b)
     binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r10v17 p70.b5) = (r10v13 p70.b5), (r10v15 p70.b5), (r10v15 p70.b5), (r10v18 p70.b5) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r11v15 p70.b2) = (r11v11 p70.b2), (r11v13 p70.b2), (r11v13 p70.b2), (r11v16 p70.b2) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r13v16 ??) = (r13v73 ??), (r13v74 ??), (r13v75 ??), (r13v76 ??) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r15v15 p70.b7) = (r15v11 p70.b7), (r15v13 p70.b7), (r15v13 p70.b7), (r15v16 p70.b7) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r19v5 p70.b6) = (r19v3 p70.b6), (r19v4 p70.b6), (r19v4 p70.b6), (r19v6 p70.b6) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r23v4 p70.b2) = (r23v1 p70.b2), (r23v2 p70.b2), (r23v2 p70.b2), (r23v5 p70.b2) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r33v13 p70.b2) = (r33v9 p70.b2), (r33v11 p70.b2), (r33v11 p70.b2), (r33v14 p70.b2) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r34v8 d85.z) = (r34v5 d85.z), (r34v6 d85.z), (r34v6 d85.z), (r34v10 d85.z) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r35v15 p70.b7) = (r35v11 p70.b7), (r35v13 p70.b7), (r35v13 p70.b7), (r35v16 p70.b7) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r36v13 int) = (r36v9 int), (r36v11 int), (r36v11 int), (r36v14 int) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r37v15 p70.b2) = (r37v11 p70.b2), (r37v13 p70.b2), (r37v13 p70.b2), (r37v16 p70.b2) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r38v11 java.lang.String) = (r38v7 java.lang.String), (r38v9 java.lang.String), (r38v9 java.lang.String), (r38v12 java.lang.String) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r39v15 p70.b2) = (r39v11 p70.b2), (r39v13 p70.b2), (r39v13 p70.b2), (r39v16 p70.b2) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r40v13 java.lang.String) = (r40v9 java.lang.String), (r40v11 java.lang.String), (r40v11 java.lang.String), (r40v14 java.lang.String) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r41v13 p70.b2) = (r41v9 p70.b2), (r41v11 p70.b2), (r41v11 p70.b2), (r41v14 p70.b2) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r42v15 java.util.concurrent.atomic.AtomicReference) = 
      (r42v11 java.util.concurrent.atomic.AtomicReference)
      (r42v13 java.util.concurrent.atomic.AtomicReference)
      (r42v13 java.util.concurrent.atomic.AtomicReference)
      (r42v16 java.util.concurrent.atomic.AtomicReference)
     binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r44v17 int) = (r44v13 int), (r44v15 int), (r44v15 int), (r44v18 int) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r45v15 b19.c2) = (r45v11 b19.c2), (r45v13 b19.c2), (r45v13 b19.c2), (r45v16 b19.c2) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r47v3 int) = (r47v0 int), (r47v1 int), (r47v1 int), (r47v4 int) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r48v17 long) = (r48v13 long), (r48v15 long), (r48v15 long), (r48v18 long) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE]
      0x0908: PHI (r58v12 ??) = (r58v61 ??), (r58v62 ??), (r58v63 ??), (r58v64 ??) binds: [B:210:0x087c, B:286:0x08de, B:290:0x08f8, B:63:0x0471] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1387:0x09a3 A[EXC_TOP_SPLITTER, PHI: r0 r1 r4 r5 r6 r7 r9 r10 r11 r13 r14 r15 r19 r23 r33 r34 r35 r36 r37 r38 r39 r40 r41 r42 r44 r45 r47 r48 r54 r58
      0x09a3: PHI (r0v119 int) = (r0v114 int), (r0v120 int) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r1v166 f67.g) = (r1v144 f67.g), (r1v167 f67.g) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r4v80 p70.b2) = (r4v43 p70.b2), (r4v81 p70.b2) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r5v43 p90.c7) = (r5v37 p90.c7), (r5v44 p90.c7) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r6v22 p70.b7) = (r6v18 p70.b7), (r6v23 p70.b7) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r7v22 p70.b7) = (r7v18 p70.b7), (r7v23 p70.b7) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r9v23 com.anthropic.claude.conversation.bardhub.connection.b) = 
      (r9v19 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v24 com.anthropic.claude.conversation.bardhub.connection.b)
     binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r10v23 p70.b5) = (r10v19 p70.b5), (r10v24 p70.b5) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r11v21 p70.b2) = (r11v17 p70.b2), (r11v22 p70.b2) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r13v22 ??) = (r13v69 ??), (r13v70 ??) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r14v9 b05.dh) = (r14v8 b05.dh), (r14v10 b05.dh) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r15v21 p70.b7) = (r15v17 p70.b7), (r15v22 p70.b7) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r19v11 p70.b6) = (r19v7 p70.b6), (r19v12 p70.b6) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r23v12 p70.b2) = (r23v6 p70.b2), (r23v13 p70.b2) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r33v19 p70.b2) = (r33v15 p70.b2), (r33v20 p70.b2) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r34v16 d85.z) = (r34v11 d85.z), (r34v17 d85.z) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r35v21 p70.b7) = (r35v17 p70.b7), (r35v22 p70.b7) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r36v19 int) = (r36v15 int), (r36v20 int) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r37v21 p70.b2) = (r37v17 p70.b2), (r37v22 p70.b2) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r38v17 java.lang.String) = (r38v13 java.lang.String), (r38v18 java.lang.String) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r39v21 p70.b2) = (r39v17 p70.b2), (r39v22 p70.b2) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r40v19 java.lang.String) = (r40v15 java.lang.String), (r40v20 java.lang.String) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r41v19 p70.b2) = (r41v15 p70.b2), (r41v20 p70.b2) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r42v21 java.util.concurrent.atomic.AtomicReference) = (r42v17 java.util.concurrent.atomic.AtomicReference), (r42v22 java.util.concurrent.atomic.AtomicReference) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r44v23 int) = (r44v19 int), (r44v24 int) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r45v21 b19.c2) = (r45v17 b19.c2), (r45v22 b19.c2) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r47v9 int) = (r47v5 int), (r47v10 int) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r48v23 long) = (r48v19 long), (r48v24 long) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r54v2 p92.p) = (r54v1 p92.p), (r54v3 p92.p) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE]
      0x09a3: PHI (r58v18 ??) = (r58v57 ??), (r58v58 ??) binds: [B:339:0x099a, B:374:0x0a2c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0732 A[PHI: r18
      0x0732: PHI (r18v1 c61.f60) = (r18v0 c61.f60), (r18v2 c61.f60) binds: [B:139:0x0728, B:136:0x0720] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:146:0x0736  */
    /* JADX WARN: Code duplicated, block: B:148:0x073a  */
    /* JADX WARN: Code duplicated, block: B:171:0x07cd A[PHI: r0 r1 r5 r6 r7 r9 r10 r11 r13 r15 r16 r33 r35 r36 r37 r38 r39 r40 r41 r42 r44 r45 r48 r58
      0x07cd: PHI (r0v107 int) = (r0v89 int), (r0v108 int) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r1v107 f67.g) = (r1v105 f67.g), (r1v121 f67.g) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r5v23 java.lang.String) = (r5v21 java.lang.String), (r5v24 java.lang.String) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r6v12 p70.b7) = (r6v10 p70.b7), (r6v13 p70.b7) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r7v12 p70.b7) = (r7v10 p70.b7), (r7v13 p70.b7) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r9v13 com.anthropic.claude.conversation.bardhub.connection.b) = 
      (r9v11 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v14 com.anthropic.claude.conversation.bardhub.connection.b)
     binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r10v13 p70.b5) = (r10v11 p70.b5), (r10v14 p70.b5) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r11v11 p70.b2) = (r11v9 p70.b2), (r11v12 p70.b2) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r13v12 ??) = (r13v77 ??), (r13v78 ??) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r15v11 p70.b7) = (r15v9 p70.b7), (r15v12 p70.b7) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r16v16 java.lang.Object) = (r16v15 java.lang.Object), (r16v0 java.lang.Object) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r33v9 p70.b2) = (r33v7 p70.b2), (r33v10 p70.b2) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r35v11 p70.b7) = (r35v9 p70.b7), (r35v12 p70.b7) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r36v9 int) = (r36v8 int), (r36v10 int) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r37v11 p70.b2) = (r37v9 p70.b2), (r37v12 p70.b2) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r38v7 java.lang.String) = (r38v5 java.lang.String), (r38v8 java.lang.String) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r39v11 p70.b2) = (r39v9 p70.b2), (r39v12 p70.b2) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r40v9 java.lang.String) = (r40v7 java.lang.String), (r40v10 java.lang.String) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r41v9 p70.b2) = (r41v7 p70.b2), (r41v10 p70.b2) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r42v11 java.util.concurrent.atomic.AtomicReference) = (r42v9 java.util.concurrent.atomic.AtomicReference), (r42v12 java.util.concurrent.atomic.AtomicReference) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r44v13 int) = (r44v11 int), (r44v14 int) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r45v11 b19.c2) = (r45v9 b19.c2), (r45v12 b19.c2) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r48v13 long) = (r48v11 long), (r48v14 long) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]
      0x07cd: PHI (r58v8 ??) = (r58v65 ??), (r58v66 ??) binds: [B:170:0x07cb, B:70:0x04c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:381:0x0a3f A[Catch: all -> 0x0af6, TRY_ENTER, TRY_LEAVE, TryCatch #87 {all -> 0x0af6, blocks: (B:375:0x0a2e, B:381:0x0a3f), top: B:1172:0x0a2e }] */
    /* JADX WARN: Code duplicated, block: B:384:0x0a47  */
    /* JADX WARN: Code duplicated, block: B:648:0x0c7a A[PHI: r0 r1 r6 r7 r9 r10 r11 r13 r15 r33 r34 r35 r36 r37 r38 r39 r40 r41 r42 r44 r45 r47 r48 r58
      0x0c7a: PHI (r0v125 int) = (r0v118 int), (r0v120 int), (r0v126 int) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r1v207 f67.g) = (r1v165 f67.g), (r1v167 f67.g), (r1v208 f67.g) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r6v26 p70.b7) = (r6v21 p70.b7), (r6v23 p70.b7), (r6v27 p70.b7) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r7v26 p70.b7) = (r7v21 p70.b7), (r7v23 p70.b7), (r7v27 p70.b7) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r9v27 com.anthropic.claude.conversation.bardhub.connection.b) = 
      (r9v22 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v24 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v28 com.anthropic.claude.conversation.bardhub.connection.b)
     binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r10v27 p70.b5) = (r10v22 p70.b5), (r10v24 p70.b5), (r10v28 p70.b5) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r11v25 p70.b2) = (r11v20 p70.b2), (r11v22 p70.b2), (r11v26 p70.b2) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r13v26 ??) = (r13v21 ??), (r13v23 ??), (r13v27 ??) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r15v25 p70.b7) = (r15v20 p70.b7), (r15v22 p70.b7), (r15v26 p70.b7) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r33v23 p70.b2) = (r33v18 p70.b2), (r33v20 p70.b2), (r33v24 p70.b2) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r34v22 d85.z) = (r34v15 d85.z), (r34v17 d85.z), (r34v23 d85.z) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r35v25 p70.b7) = (r35v20 p70.b7), (r35v22 p70.b7), (r35v26 p70.b7) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r36v23 int) = (r36v18 int), (r36v20 int), (r36v24 int) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r37v25 p70.b2) = (r37v20 p70.b2), (r37v22 p70.b2), (r37v26 p70.b2) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r38v21 java.lang.String) = (r38v16 java.lang.String), (r38v18 java.lang.String), (r38v22 java.lang.String) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r39v25 p70.b2) = (r39v20 p70.b2), (r39v22 p70.b2), (r39v26 p70.b2) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r40v23 java.lang.String) = (r40v18 java.lang.String), (r40v20 java.lang.String), (r40v24 java.lang.String) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r41v23 p70.b2) = (r41v18 p70.b2), (r41v20 p70.b2), (r41v24 p70.b2) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r42v25 java.util.concurrent.atomic.AtomicReference) = 
      (r42v20 java.util.concurrent.atomic.AtomicReference)
      (r42v22 java.util.concurrent.atomic.AtomicReference)
      (r42v26 java.util.concurrent.atomic.AtomicReference)
     binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r44v27 int) = (r44v22 int), (r44v24 int), (r44v28 int) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r45v25 b19.c2) = (r45v20 b19.c2), (r45v22 b19.c2), (r45v26 b19.c2) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r47v14 int) = (r47v8 int), (r47v11 int), (r47v15 int) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r48v27 long) = (r48v22 long), (r48v24 long), (r48v28 long) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]
      0x0c7a: PHI (r58v22 ??) = (r58v17 ??), (r58v19 ??), (r58v23 ??) binds: [B:647:0x0c78, B:408:0x0acb, B:1138:0x0c7a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:650:0x0c7d  */
    /* JADX WARN: Code duplicated, block: B:653:0x0c83 A[Catch: all -> 0x0d1e, TRY_LEAVE, TryCatch #113 {all -> 0x0d1e, blocks: (B:651:0x0c7f, B:653:0x0c83), top: B:1204:0x0c7f }] */
    /* JADX WARN: Code duplicated, block: B:712:0x0d27  */
    /* JADX WARN: Code duplicated, block: B:716:0x0d34  */
    /* JADX WARN: Code duplicated, block: B:724:0x0d53  */
    /* JADX WARN: Code duplicated, block: B:729:0x0d5c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:730:0x0d5e A[Catch: all -> 0x0d4b, TRY_ENTER, TRY_LEAVE, TryCatch #148 {all -> 0x0d4b, blocks: (B:718:0x0d38, B:730:0x0d5e, B:736:0x0d6f), top: B:1254:0x0d38 }] */
    /* JADX WARN: Code duplicated, block: B:732:0x0d64 A[Catch: all -> 0x0e44, TRY_ENTER, TryCatch #17 {all -> 0x0e44, blocks: (B:714:0x0d2a, B:726:0x0d56, B:732:0x0d64, B:733:0x0d69), top: B:1098:0x0d2a }] */
    /* JADX WARN: Code duplicated, block: B:735:0x0d6d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:739:0x0d7d  */
    /* JADX WARN: Code duplicated, block: B:89:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:91:0x05db  */
    /* JADX WARN: Code duplicated, block: B:93:0x0625 A[PHI: r1 r5 r6 r7 r9 r10 r11 r13 r15 r33 r35 r37 r39 r41 r42 r44 r45 r48
      0x0625: PHI (r1v103 f67.g) = (r1v0 f67.g), (r1v0 f67.g), (r1v0 f67.g), (r1v104 f67.g) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r5v19 java.lang.String) = (r5v18 java.lang.String), (r5v18 java.lang.String), (r5v18 java.lang.String), (r5v20 java.lang.String) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r6v8 p70.b7) = (r6v7 p70.b7), (r6v7 p70.b7), (r6v7 p70.b7), (r6v9 p70.b7) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r7v8 p70.b7) = (r7v0 p70.b7), (r7v0 p70.b7), (r7v0 p70.b7), (r7v9 p70.b7) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r9v9 com.anthropic.claude.conversation.bardhub.connection.b) = 
      (r9v0 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v0 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v0 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v10 com.anthropic.claude.conversation.bardhub.connection.b)
     binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r10v9 p70.b5) = (r10v0 p70.b5), (r10v0 p70.b5), (r10v0 p70.b5), (r10v10 p70.b5) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r11v7 p70.b2) = (r11v0 p70.b2), (r11v0 p70.b2), (r11v0 p70.b2), (r11v8 p70.b2) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r13v8 ??) = (r13v81 ??), (r13v82 ??), (r13v83 ??), (r13v84 ??) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r15v7 p70.b7) = (r15v6 p70.b7), (r15v6 p70.b7), (r15v6 p70.b7), (r15v8 p70.b7) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r33v5 p70.b2) = (r33v0 p70.b2), (r33v0 p70.b2), (r33v0 p70.b2), (r33v6 p70.b2) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r35v7 p70.b7) = (r35v6 p70.b7), (r35v6 p70.b7), (r35v6 p70.b7), (r35v8 p70.b7) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r37v7 p70.b2) = (r37v0 p70.b2), (r37v0 p70.b2), (r37v0 p70.b2), (r37v8 p70.b2) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r39v7 p70.b2) = (r39v6 p70.b2), (r39v6 p70.b2), (r39v6 p70.b2), (r39v8 p70.b2) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r41v5 p70.b2) = (r41v4 p70.b2), (r41v4 p70.b2), (r41v4 p70.b2), (r41v6 p70.b2) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r42v7 java.util.concurrent.atomic.AtomicReference) = 
      (r42v6 java.util.concurrent.atomic.AtomicReference)
      (r42v6 java.util.concurrent.atomic.AtomicReference)
      (r42v6 java.util.concurrent.atomic.AtomicReference)
      (r42v8 java.util.concurrent.atomic.AtomicReference)
     binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r44v9 int) = (r44v8 int), (r44v8 int), (r44v8 int), (r44v10 int) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r45v7 b19.c2) = (r45v0 b19.c2), (r45v0 b19.c2), (r45v0 b19.c2), (r45v8 b19.c2) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]
      0x0625: PHI (r48v9 long) = (r48v8 long), (r48v8 long), (r48v8 long), (r48v10 long) binds: [B:88:0x05d3, B:90:0x05d9, B:92:0x0623, B:75:0x0510] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x063a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0684 A[PHI: r1 r5 r6 r7 r9 r10 r11 r13 r15 r16 r33 r35 r37 r38 r39 r41 r42 r44 r45 r48
      0x0684: PHI (r1v105 f67.g) = (r1v103 f67.g), (r1v106 f67.g) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r5v21 java.lang.String) = (r5v19 java.lang.String), (r5v22 java.lang.String) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r6v10 p70.b7) = (r6v8 p70.b7), (r6v11 p70.b7) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r7v10 p70.b7) = (r7v8 p70.b7), (r7v11 p70.b7) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r9v11 com.anthropic.claude.conversation.bardhub.connection.b) = 
      (r9v9 com.anthropic.claude.conversation.bardhub.connection.b)
      (r9v12 com.anthropic.claude.conversation.bardhub.connection.b)
     binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r10v11 p70.b5) = (r10v9 p70.b5), (r10v12 p70.b5) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r11v9 p70.b2) = (r11v7 p70.b2), (r11v10 p70.b2) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r13v10 ??) = (r13v79 ??), (r13v80 ??) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r15v9 p70.b7) = (r15v7 p70.b7), (r15v10 p70.b7) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r16v12 java.lang.Object) = (r16v11 java.lang.Object), (r16v0 java.lang.Object) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r33v7 p70.b2) = (r33v5 p70.b2), (r33v8 p70.b2) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r35v9 p70.b7) = (r35v7 p70.b7), (r35v10 p70.b7) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r37v9 p70.b2) = (r37v7 p70.b2), (r37v10 p70.b2) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r38v5 java.lang.String) = (r38v4 java.lang.String), (r38v6 java.lang.String) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r39v9 p70.b2) = (r39v7 p70.b2), (r39v10 p70.b2) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r41v7 p70.b2) = (r41v5 p70.b2), (r41v8 p70.b2) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r42v9 java.util.concurrent.atomic.AtomicReference) = (r42v7 java.util.concurrent.atomic.AtomicReference), (r42v10 java.util.concurrent.atomic.AtomicReference) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r44v11 int) = (r44v9 int), (r44v12 int) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r45v9 b19.c2) = (r45v7 b19.c2), (r45v10 b19.c2) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]
      0x0684: PHI (r48v11 long) = (r48v9 long), (r48v12 long) binds: [B:97:0x0682, B:74:0x04d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:134:0x0716, B:1224:0x0722], limit reached: 1176 */
    /* JADX WARN: Type inference failed for: r13v0, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v12, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v13, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v17, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v2, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v20, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v21, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v22, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v23, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v24, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v26, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v30, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v31, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v5, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r13v52 */
    /* JADX WARN: Type inference failed for: r13v53 */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v55 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r13v57 */
    /* JADX WARN: Type inference failed for: r13v58 */
    /* JADX WARN: Type inference failed for: r13v59 */
    /* JADX WARN: Type inference failed for: r13v6, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v60 */
    /* JADX WARN: Type inference failed for: r13v61 */
    /* JADX WARN: Type inference failed for: r13v62 */
    /* JADX WARN: Type inference failed for: r13v63 */
    /* JADX WARN: Type inference failed for: r13v64 */
    /* JADX WARN: Type inference failed for: r13v65 */
    /* JADX WARN: Type inference failed for: r13v66 */
    /* JADX WARN: Type inference failed for: r13v67 */
    /* JADX WARN: Type inference failed for: r13v68 */
    /* JADX WARN: Type inference failed for: r13v69 */
    /* JADX WARN: Type inference failed for: r13v7, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v70 */
    /* JADX WARN: Type inference failed for: r13v71 */
    /* JADX WARN: Type inference failed for: r13v72 */
    /* JADX WARN: Type inference failed for: r13v73 */
    /* JADX WARN: Type inference failed for: r13v74 */
    /* JADX WARN: Type inference failed for: r13v75 */
    /* JADX WARN: Type inference failed for: r13v76 */
    /* JADX WARN: Type inference failed for: r13v77 */
    /* JADX WARN: Type inference failed for: r13v78 */
    /* JADX WARN: Type inference failed for: r13v79 */
    /* JADX WARN: Type inference failed for: r13v8, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r13v80 */
    /* JADX WARN: Type inference failed for: r13v81 */
    /* JADX WARN: Type inference failed for: r13v82 */
    /* JADX WARN: Type inference failed for: r13v83 */
    /* JADX WARN: Type inference failed for: r13v84 */
    /* JADX WARN: Type inference failed for: r1v16, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r1v41, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r1v79, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r20v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v109, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r2v133, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r2v154, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r2v172, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r2v194, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r2v213, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r2v237, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r2v86, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r58v0, types: [f14.c4] */
    /* JADX WARN: Type inference failed for: r58v1 */
    /* JADX WARN: Type inference failed for: r58v10 */
    /* JADX WARN: Type inference failed for: r58v11 */
    /* JADX WARN: Type inference failed for: r58v12 */
    /* JADX WARN: Type inference failed for: r58v13 */
    /* JADX WARN: Type inference failed for: r58v14 */
    /* JADX WARN: Type inference failed for: r58v15 */
    /* JADX WARN: Type inference failed for: r58v16 */
    /* JADX WARN: Type inference failed for: r58v17 */
    /* JADX WARN: Type inference failed for: r58v18, types: [p70.b2] */
    /* JADX WARN: Type inference failed for: r58v19 */
    /* JADX WARN: Type inference failed for: r58v2 */
    /* JADX WARN: Type inference failed for: r58v20 */
    /* JADX WARN: Type inference failed for: r58v21 */
    /* JADX WARN: Type inference failed for: r58v22 */
    /* JADX WARN: Type inference failed for: r58v23 */
    /* JADX WARN: Type inference failed for: r58v24 */
    /* JADX WARN: Type inference failed for: r58v25 */
    /* JADX WARN: Type inference failed for: r58v26 */
    /* JADX WARN: Type inference failed for: r58v27 */
    /* JADX WARN: Type inference failed for: r58v28 */
    /* JADX WARN: Type inference failed for: r58v29 */
    /* JADX WARN: Type inference failed for: r58v3 */
    /* JADX WARN: Type inference failed for: r58v30 */
    /* JADX WARN: Type inference failed for: r58v31 */
    /* JADX WARN: Type inference failed for: r58v32 */
    /* JADX WARN: Type inference failed for: r58v33 */
    /* JADX WARN: Type inference failed for: r58v34 */
    /* JADX WARN: Type inference failed for: r58v35 */
    /* JADX WARN: Type inference failed for: r58v36 */
    /* JADX WARN: Type inference failed for: r58v37 */
    /* JADX WARN: Type inference failed for: r58v38 */
    /* JADX WARN: Type inference failed for: r58v39 */
    /* JADX WARN: Type inference failed for: r58v4 */
    /* JADX WARN: Type inference failed for: r58v40 */
    /* JADX WARN: Type inference failed for: r58v41 */
    /* JADX WARN: Type inference failed for: r58v42 */
    /* JADX WARN: Type inference failed for: r58v43 */
    /* JADX WARN: Type inference failed for: r58v44 */
    /* JADX WARN: Type inference failed for: r58v45 */
    /* JADX WARN: Type inference failed for: r58v46 */
    /* JADX WARN: Type inference failed for: r58v47 */
    /* JADX WARN: Type inference failed for: r58v48 */
    /* JADX WARN: Type inference failed for: r58v49 */
    /* JADX WARN: Type inference failed for: r58v5 */
    /* JADX WARN: Type inference failed for: r58v50 */
    /* JADX WARN: Type inference failed for: r58v51 */
    /* JADX WARN: Type inference failed for: r58v52 */
    /* JADX WARN: Type inference failed for: r58v53 */
    /* JADX WARN: Type inference failed for: r58v54 */
    /* JADX WARN: Type inference failed for: r58v55 */
    /* JADX WARN: Type inference failed for: r58v56 */
    /* JADX WARN: Type inference failed for: r58v57 */
    /* JADX WARN: Type inference failed for: r58v58 */
    /* JADX WARN: Type inference failed for: r58v59 */
    /* JADX WARN: Type inference failed for: r58v6 */
    /* JADX WARN: Type inference failed for: r58v60 */
    /* JADX WARN: Type inference failed for: r58v61 */
    /* JADX WARN: Type inference failed for: r58v62 */
    /* JADX WARN: Type inference failed for: r58v63 */
    /* JADX WARN: Type inference failed for: r58v64 */
    /* JADX WARN: Type inference failed for: r58v65 */
    /* JADX WARN: Type inference failed for: r58v66 */
    /* JADX WARN: Type inference failed for: r58v7, types: [java.lang.Object, p70.b2] */
    /* JADX WARN: Type inference failed for: r58v8 */
    /* JADX WARN: Type inference failed for: r58v9 */
    /* JADX WARN: Type inference failed for: r60v1, types: [f14.c4] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:372:0x0a24 -> B:1333:0x0a26). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object M(p70.b2 r54, com.anthropic.claude.conversation.bardhub.connection.b r55, b19.c2 r56, f67.g r57, f14.c4 r58, p70.b5 r59, p70.b2 r60, p70.b2 r61, p70.b7 r62, p70.b2 r63, f67.b1 r64) {
        /*
            Method dump skipped, instruction units count: 4998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.connection.b.M(p70.b2, com.anthropic.claude.conversation.bardhub.connection.b, b19.c2, f67.g, f14.c4, p70.b5, p70.b2, p70.b2, p70.b7, p70.b2, f67.b1):java.lang.Object");
    }

    public static final f67.b N(boolean z, long j, AtomicReference atomicReference, String str, b5 b5Var, b7 b7Var, b7 b7Var2, b bVar, n nVar) {
        Long lS = S(b7Var, b7Var2, bVar);
        Long l = (Long) atomicReference.get();
        return new f67.b(nVar, z, lS, j, l != null ? Long.valueOf(l.longValue() - j) : null, R(b7Var2, bVar, j), str.length() > 0, b5Var.CF + 1);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00da  */
    /* JADX WARN: Code duplicated, block: B:43:0x0106 A[Catch: all -> 0x0124, CancellationException -> 0x012b, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x012b, all -> 0x0124, blocks: (B:41:0x00fc, B:43:0x0106), top: B:68:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0115  */
    /* JADX WARN: Code duplicated, block: B:72:0x012d A[EDGE_INSN: B:72:0x012d->B:53:0x012d BREAK  A[LOOP:0: B:23:0x00bd->B:47:0x0119], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x012d A[EDGE_INSN: B:73:0x012d->B:53:0x012d BREAK  A[LOOP:0: B:23:0x00bd->B:47:0x0119], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0181, code lost:
    
        if (r5.G(r9, r19) == r7) goto L60;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00cf, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object P(p92.p r9, p70.b7 r10, p70.b2 r11, com.anthropic.claude.conversation.bardhub.connection.b r12, p70.b2 r13, p70.b2 r14, f14.c4 r15, p70.b6 r16, p70.b7 r17, b05.dh r18, f67.b4 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.connection.b.P(p92.p, p70.b7, p70.b2, com.anthropic.claude.conversation.bardhub.connection.b, p70.b2, p70.b2, f14.c4, p70.b6, p70.b7, b05.dh, f67.b4):java.lang.Object");
    }

    public static final Object Q(p pVar, b7 b7Var, p70.b2 b2Var, b bVar, p70.b2 b2Var2, p70.b2 b2Var3, c4 c4Var, b6 b6Var, b7 b7Var2, dh dhVar, p58.f fVar) {
        return P(pVar, b7Var, b2Var, bVar, b2Var2, b2Var3, c4Var, b6Var, b7Var2, dhVar, new b4(fVar));
    }

    public static final long R(b7 b7Var, b bVar, long j) {
        Long l = (Long) b7Var.CF;
        return (l != null ? l.longValue() : ((Number) bVar.L.invoke()).longValue()) - j;
    }

    public static final Long S(b7 b7Var, b7 b7Var2, b bVar) {
        Long l = (Long) b7Var.CF;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        Long l52 = (Long) b7Var2.CF;
        return Long.valueOf((l52 != null ? l52.longValue() : ((Number) bVar.L.invoke()).longValue()) - jLongValue);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x021d  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014e, code lost:
    
        if (r2 != r5) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01b6, code lost:
    
        if (r2 != r5) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0235, code lost:
    
        if (r2 != r5) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object T(com.anthropic.claude.conversation.bardhub.connection.b r26, p70.b5 r27, p70.b7 r28, b19.c2 r29, p70.b2 r30, p70.b2 r31, p70.b7 r32, f67.b5 r33) {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.connection.b.T(com.anthropic.claude.conversation.bardhub.connection.b, p70.b5, p70.b7, b19.c2, p70.b2, p70.b2, p70.b7, f67.b5):java.lang.Object");
    }

    public static final Object V(b bVar, b5 b5Var, b7 b7Var, c2 c2Var, p70.b2 b2Var, p70.b2 b2Var2, b7 b7Var2, p58.f fVar) {
        return T(bVar, b5Var, b7Var, c2Var, b2Var, b2Var2, b7Var2, new f67.b5(fVar));
    }

    public static final p51.b2 W(b7 b7Var, b bVar, f67.s sVar) {
        Long l = (Long) b7Var.CF;
        p51.b2 b2Var = p51.b2.B;
        if (l != null) {
            long jLongValue = l.longValue();
            b7Var.CF = null;
            if (sVar == f67.s.CG && g36.s.F((g36.n) bVar.M.invoke())) {
                sVar = f67.s.CF;
            }
            try {
                ((dj) bVar.Q).M(sVar, ((Number) bVar.L.invoke()).longValue() - jLongValue);
                return b2Var;
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                if (!bVar.B2) {
                    bVar.B2 = true;
                    b1.M(b1.B, new SilentException("hub store threw handling a loop callback: ".concat(i3.b.B4(th))), null, z.CG, null, null, 58);
                }
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r5.C.G(r0, r6) == r4) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(f34.m9 r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r6.CH
            p51.j.F(r0)
            byte r0 = r6.CJ
            p59.b r4 = p59.b.CF
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L14
            java.lang.Object r3 = r6.CG
            p90.cx r3 = (p90.cx) r3
            if (r0 == r2) goto L27
            goto L43
        L14:
            p90.cx r3 = r5.S
            if (r3 == 0) goto L1b
            r3.J(r1)
        L1b:
            if (r3 == 0) goto L27
            r6.CG = r3
            r6.CJ = r2
            java.lang.Object r0 = r3.C6(r6)
            if (r0 == r4) goto L42
        L27:
            p90.cx r0 = r5.S
            if (r0 != r3) goto L2e
            r5.S = r1
            r0 = 0
        L2e:
            if (r0 != 0) goto L43
            f67.q r0 = new f67.q
            r0.<init>(r5, r1)
            r6.CG = r1
            r1 = 2
            r6.CJ = r1
            g04.b2 r5 = r5.C
            java.lang.Object r0 = r5.G(r0, r6)
            if (r0 != r4) goto L43
        L42:
            return r4
        L43:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.connection.b.B(f34.m9):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:13:0x002e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:5:0x0011  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002c -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object C(c62.b2 r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r6.CG
            p51.j.F(r0)
            boolean r0 = r6.CH
            p51.b2 r4 = p51.b2.B
            r2 = 0
            if (r0 == 0) goto L11
            java.lang.Object r3 = r6.CJ
            p90.cx r3 = (p90.cx) r3
            goto L2f
        L11:
            p90.cx r3 = r5.S
            if (r3 == 0) goto L35
            boolean r0 = r3.F()
            if (r0 == 0) goto L21
            p92.k r5 = r5.W
            r5.G(r4)
            return r4
        L21:
            r6.CJ = r3
            r0 = 1
            r6.CH = r0
            java.lang.Object r0 = r3.C6(r6)
            p59.b r1 = p59.b.CF
            if (r0 != r1) goto L2f
            return r1
        L2f:
            p90.cx r0 = r5.S
            if (r0 != r3) goto L11
            r5.S = r2
        L35:
            boolean r0 = r5.Z
            if (r0 != 0) goto L3a
            return r4
        L3a:
            d98.p6 r0 = new d98.p6
            r0.<init>(r5, r2)
            p90.b8 r1 = r5.B
            r3 = 3
            p90.cx r0 = p90.b9.BF(r1, r2, r2, r0, r3)
            r5.S = r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.connection.b.C(c62.b2):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (C(new c62.b2(r3, r4, 14)) == r2) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(f34.hq r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r4.CG
            p51.j.F(r0)
            byte r0 = r4.CH
            p59.b r2 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto Lf
            if (r0 == r1) goto L1e
            goto L2f
        Lf:
            r4.CH = r1
            f34.m9 r0 = new f34.m9
            r1 = 18
            r0.<init>(r3, r4, r1)
            java.lang.Object r0 = r3.B(r0)
            if (r0 == r2) goto L2e
        L1e:
            r0 = 2
            r4.CH = r0
            c62.b2 r0 = new c62.b2
            r1 = 14
            r0.<init>(r3, r4, r1)
            java.lang.Object r0 = r3.C(r0)
            if (r0 != r2) goto L2f
        L2e:
            return r2
        L2f:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.connection.b.F(f34.hq):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    public final Object G(x xVar) {
        p70.b2 b2VarS;
        p70.b2 b2Var;
        Object objDK = xVar.CG;
        byte b = 1;
        try {
            if (xVar.CH) {
                b2VarS = (p70.b2) xVar.CK;
                this = (b) xVar.CL;
                b2Var = (p70.b2) xVar.CJ;
                try {
                    j.F(objDK);
                } catch (Throwable th) {
                    th = th;
                    if (!this.B2) {
                        this.B2 = true;
                        b1.M(b1.B, new SilentException("hub store threw handling a loop callback: ".concat(i3.b.B4(th))), null, z.CG, null, null, 58);
                    }
                }
            } else {
                b2VarS = fq.S(objDK);
                b2Var = b2VarS;
                try {
                    r rVar = this.Q;
                    xVar.CJ = b2VarS;
                    xVar.CL = this;
                    xVar.CK = b2VarS;
                    xVar.CH = true;
                    dm dmVar = ((dj) rVar).H;
                    objDK = dmVar.DK(new jz(dmVar, xVar, b));
                    p59.b bVar = p59.b.CF;
                    if (objDK == bVar) {
                        return bVar;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (!this.B2) {
                        this.B2 = true;
                        b1.M(b1.B, new SilentException("hub store threw handling a loop callback: ".concat(i3.b.B4(th))), null, z.CG, null, null, 58);
                    }
                }
            }
            b2VarS.CF = ((Boolean) objDK).booleanValue();
            return Boolean.valueOf(b2Var.CF);
        } catch (CancellationException e) {
            throw e;
        }
    }

    public final Object H(p58.f fVar) {
        return G(new x(this, fVar, (byte) 0));
    }

    public final Object J(f67.b bVar, p58.f fVar) {
        Object objBX = b9.BX(cr.CG, new kp(this, bVar, (byte) 17), fVar);
        return objBX == p59.b.CF ? objBX : p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0063  */
    /* JADX WARN: Code duplicated, block: B:13:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x0059 A[PHI: r0 r2 r3 r5 r6 r7 r8 r9 r12
      0x0059: PHI (r0v6 p70.b2) = (r0v2 p70.b2), (r0v7 p70.b2) binds: [B:8:0x0040, B:15:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r2v3 b19.c2) = (r2v1 b19.c2), (r2v4 b19.c2) binds: [B:8:0x0040, B:15:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r3v1 f67.g) = (r3v0 f67.g), (r3v2 f67.g) binds: [B:8:0x0040, B:15:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r5v1 p70.b5) = (r5v0 p70.b5), (r5v2 p70.b5) binds: [B:8:0x0040, B:15:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r6v1 p70.b2) = (r6v0 p70.b2), (r6v2 p70.b2) binds: [B:8:0x0040, B:15:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r7v1 p70.b2) = (r7v0 p70.b2), (r7v2 p70.b2) binds: [B:8:0x0040, B:15:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r8v1 p70.b7) = (r8v0 p70.b7), (r8v2 p70.b7) binds: [B:8:0x0040, B:15:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r9v1 p70.b2) = (r9v0 p70.b2), (r9v2 p70.b2) binds: [B:8:0x0040, B:15:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r12v1 f14.c4) = (r12v0 f14.c4), (r12v2 f14.c4) binds: [B:8:0x0040, B:15:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0085 -> B:14:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object L(f14.c4 r12, l25.f5 r13) {
        /*
            r11 = this;
            java.lang.Object r4 = r13.K0
            p51.j.F(r4)
            boolean r0 = r13.K1
            if (r0 == 0) goto L28
            java.lang.Object r6 = r13.JX
            p70.b2 r6 = (p70.b2) r6
            java.lang.Object r0 = r13.CP
            p70.b2 r0 = (p70.b2) r0
            p70.b7 r8 = r13.CG
            java.io.Serializable r7 = r13.CM
            p70.b2 r7 = (p70.b2) r7
            p70.b2 r9 = r13.CN
            java.lang.Object r2 = r13.CK
            b19.c2 r2 = (b19.c2) r2
            java.lang.Object r3 = r13.CJ
            f67.g r3 = (f67.g) r3
            p70.b5 r5 = r13.CL
            java.lang.Object r12 = r13.CH
            f14.c4 r12 = (f14.c4) r12
            goto L88
        L28:
            p70.b5 r5 = new p70.b5
            r5.<init>()
            f67.g r3 = new f67.g
            r3.<init>()
            boolean r0 = r11.J
            r2 = 0
            if (r0 == 0) goto L40
            b19.c2 r2 = new b19.c2
            d87.b r0 = r11.H
            p74.f r0 = r0.N
            r2.<init>(r0)
        L40:
            p70.b2 r9 = new p70.b2
            r9.<init>()
            p70.b2 r7 = new p70.b2
            r7.<init>()
            p70.b7 r8 = new p70.b7
            r8.<init>()
            p70.b2 r0 = new p70.b2
            r0.<init>()
            p70.b2 r6 = new p70.b2
            r6.<init>()
        L59:
            p58.k r1 = r13.getContext()
            boolean r1 = p90.b9.BB(r1)
            if (r1 == 0) goto L90
            r13.CH = r12
            r13.CL = r5
            r13.CJ = r3
            r13.CK = r2
            r13.CN = r9
            r13.CM = r7
            r13.CG = r8
            r13.CP = r0
            r13.JX = r6
            r1 = 1
            r13.K1 = r1
            f67.b1 r10 = new f67.b1
            r10.<init>(r13)
            r1 = r11
            r4 = r12
            java.lang.Object r4 = M(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            p59.b r1 = p59.b.CF
            if (r4 != r1) goto L88
            return r1
        L88:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r1 = r4.booleanValue()
            if (r1 != 0) goto L59
        L90:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.connection.b.L(f14.c4, l25.f5):java.lang.Object");
    }

    public final Long X() {
        Long l = (Long) this.T.get();
        if (l != null) {
            return Long.valueOf(l.longValue() + ((Number) this.L.invoke()).longValue());
        }
        return null;
    }
}
