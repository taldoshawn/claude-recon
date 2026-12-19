package com.anthropic.voice.internal.dictation.offline;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import b16.p;
import com.anthropic.voice.VoiceError;
import com.anthropic.voice.internal.audio.input.MicrophoneAudioException;
import com.anthropic.voice.internal.dictation.SpeakerHasLeft;
import com.anthropic.voice.internal.dictation.SpeechToTextConnectionStalledException;
import com.anthropic.voice.internal.dictation.SpeechToTextMalformedMessageException;
import com.anthropic.voice.internal.dictation.SpeechToTextServerClosedException;
import com.anthropic.voice.internal.dictation.SpeechToTextServerFailuresException;
import d54.j5;
import d68.ks;
import f04.cj;
import h0.ct;
import j77.f6;
import j81.m5;
import j97.bd;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import k00.b1;
import k01.t;
import k63.cl;
import k73.fw;
import k88.db;
import kotlin.NoWhenBranchMatchedException;
import l07.c;
import l09.k5;
import l14.f;
import l19.dh;
import l19.px;
import l19.rw;
import l21.bk;
import l21.bp;
import l21.bq;
import l21.br;
import l21.bs;
import l21.bv;
import l21.bx;
import l21.bz;
import l21.c1;
import l21.c2;
import l22.x;
import l22.z;
import l23.b5;
import l23.b6;
import l23.b9;
import l23.bb;
import l23.bc_;
import l23.bf;
import l23.bg;
import l23.bl;
import l23.g;
import l23.h;
import l23.j;
import l23.n;
import l23.q;
import l23.r;
import l23.v;
import l23.w;
import l28.m;
import p51.b2;
import p51.k;
import p52.s;
import p70.b7;
import p90.b0;
import p90.b4;
import p90.b8;
import p90.cx;
import p93.b3;
import p99.d;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public final bk B;
    public long B0;
    public int B1;
    public volatile j B2;
    public g B3;
    public b6 B6;
    public Integer B7;
    public p B8;
    public volatile h BB;
    public Long BC;
    public boolean BD;
    public long BF;
    public boolean BG;
    public volatile boolean BH;
    public volatile boolean BJ;
    public volatile boolean BK;
    public int BL;
    public boolean BM;
    public final /* synthetic */ r BN;
    public final h C;
    public int J;
    public volatile int K;
    public long M;
    public volatile int N;
    public int P;
    public long Q;
    public int R;
    public int S;
    public Long T;
    public int V;
    public Long W;
    public cx X;
    public volatile b8 Z;
    public final int D = r.BP.addAndGet(1);
    public final m F = new m();
    public volatile q G = q.CF;
    public final s H = new s();
    public boolean L = true;
    public String B4 = "";
    public String B5 = "";
    public long B9 = 20;

    public b(r rVar, bk bkVar, h hVar) {
        this.BN = rVar;
        this.B = bkVar;
        this.C = hVar;
        this.BB = hVar;
    }

    public static boolean H(Throwable th, boolean z) {
        if (f6.C2(th)) {
            return false;
        }
        if (f6.BZ(th)) {
            return true;
        }
        if (f6.C1(th) || !z) {
            return false;
        }
        return (th instanceof OfflineDictationRepository$ServerFailed) || (th instanceof OfflineDictationRepository$ClosedBeforeCloseStream) || (th instanceof SpeechToTextServerClosedException) || (th instanceof SpeechToTextMalformedMessageException);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x0127 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00df, code lost:
    
        if (p90.b9.V(r11, r24) != r16) goto L56;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00df -> B:56:0x00e1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(l23.j r20, int r21, long r22, l23.k r24) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.dictation.offline.b.B(l23.j, int, long, l23.k):java.lang.Object");
    }

    public final int B0() {
        int i;
        m mVar = this.F;
        r rVar = this.BN;
        synchronized (mVar) {
            try {
                long jB = this.B7 != null ? this.BF : rVar.G.B();
                long j = this.B0;
                Long l = this.T;
                long j30 = 0;
                if (l != null) {
                    long jLongValue = jB - l.longValue();
                    if (jLongValue >= 0) {
                        j30 = jLongValue;
                    }
                }
                i = (int) (((j + j30) + 999) / 1000);
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final void B1(j jVar, int i, boolean z) {
        if (jVar.B == 1 || z) {
            long j = jVar.M;
            r rVar = jVar.BB.BN;
            AtomicInteger atomicInteger = r.BP;
            long jB = j - rVar.G.B();
            if (jB < 0) {
                jB = 0;
            }
            this.Q = jB;
            int i24 = this.P;
            int i39 = this.N;
            long j30 = this.C.B;
            long j60 = this.B9;
            this.P = Math.max(i24, (i39 - ((int) (j30 / j60))) - ((int) (this.Q / j60)));
        }
        if (jVar.B > 1 && z) {
            jVar.V = true;
        }
        if (this.G == q.CF) {
            BH(this.P);
        }
    }

    public final j B2(int i, cl clVar, v vVar) {
        int i24 = this.B1 + 1;
        this.B1 = i24;
        b7 b7Var = new b7();
        z zVar = (z) this.BN.BD.getValue();
        p pVar = this.B8;
        if (pVar == null) {
            p70.q.M("dial");
            throw null;
        }
        int i39 = pVar.G;
        int i100 = pVar.H;
        k5 k5Var = (k5) pVar.B;
        String str = (String) pVar.C;
        boolean z = pVar.F;
        boolean z8 = false;
        if (pVar.J && i24 == 1) {
            z8 = true;
        }
        l22.b bVar = (l22.b) pVar.D;
        if (i24 <= 1) {
            bVar = null;
        }
        x xVarB = z.B(zVar, i39, i100, k5Var, str, true, z, z8, bVar, new c(this, b7Var, (byte) 25), false, 4096);
        j jVar = new j(this, i24, xVarB, i, this.BN.G.B());
        b7Var.CF = jVar;
        jVar.B4 = (bg) clVar.CH;
        ((AtomicReference) clVar.CG).set(jVar);
        w wVar = this.BN.BJ;
        if (vVar != null) {
            synchronized (wVar.C) {
                wVar.D.remove(vVar);
                wVar.D.add(xVarB);
            }
        } else {
            synchronized (wVar.C) {
                wVar.C(wVar.B.B());
                wVar.D.add(xVarB);
            }
        }
        Object obj = b7Var.CF;
        if (obj != null) {
            return (j) obj;
        }
        p70.q.M("run");
        throw null;
    }

    public final void B3(j jVar, boolean z) {
        g gVar;
        bc_ bc_VarD;
        m mVar = this.F;
        r rVar = this.BN;
        synchronized (mVar) {
            try {
                if (this.G != q.CL && this.B2 == jVar && (gVar = this.B3) != null) {
                    String string = jVar.B8.toString();
                    String str = jVar.B9;
                    String strConcat = string.concat(str);
                    ArrayList arrayListB4 = B4();
                    boolean z8 = gVar.M;
                    if (z) {
                        boolean z10 = false;
                        if (jVar.X && str.length() == 0) {
                            z10 = true;
                        }
                        bc_VarD = gVar.C(strConcat, z10);
                    } else {
                        bc_VarD = gVar.D(strConcat);
                    }
                    String str2 = gVar.N;
                    if (z && p70.q.H(str2, "short_final")) {
                        jVar.Z = true;
                    }
                    if (z && gVar.L) {
                        this.BK = true;
                        jVar.B0 = true;
                    }
                    bb bbVar = bb.CH;
                    if (!bc_VarD.equals(bbVar)) {
                        synchronized (rVar.L) {
                            try {
                                if (this.B == rVar.B5 && ((p90.b) this.B.H2()).F()) {
                                    rVar.M.setLength(0);
                                    if (bc_VarD.equals(b9.CH) || bc_VarD.equals(bbVar)) {
                                        rVar.M.append(this.B4);
                                        rVar.N = this.B5;
                                    } else {
                                        if (!(bc_VarD instanceof l23.b8)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        String str3 = gVar.B.substring(0, ((l23.b8) bc_VarD).B) + ((l23.b8) bc_VarD).D;
                                        int i = ((l23.b8) bc_VarD).C;
                                        int length = string.length();
                                        StringBuilder sb = rVar.M;
                                        if (i <= length) {
                                            sb.append(str3);
                                            sb.append(string.substring(((l23.b8) bc_VarD).C));
                                            rVar.N = str;
                                        } else {
                                            sb.append(str3);
                                            rVar.N = str.substring(Math.min(((l23.b8) bc_VarD).C - string.length(), str.length()));
                                        }
                                    }
                                    rVar.P = false;
                                    rVar.B5();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (!B4().equals(arrayListB4)) {
                            B1(jVar, arrayListB4.size(), z8);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final ArrayList B4() {
        ArrayList arrayList;
        r rVar = this.BN;
        synchronized (rVar.L) {
            l23.bk bkVar = new l23.bk(rVar.M.toString() + rVar.N);
            int iB = bkVar.C.B();
            arrayList = new ArrayList(iB);
            for (int i = 0; i < iB; i++) {
                arrayList.add(bkVar.B(i));
            }
        }
        return arrayList;
    }

    public final void B5() throws Exception {
        AutoCloseable autoCloseable;
        boolean zIsTerminated;
        m mVar = this.F;
        r rVar = this.BN;
        synchronized (mVar) {
            autoCloseable = null;
            if (this.BL > 0) {
                this.BM = true;
            } else {
                this.H.clear();
                this.J = this.K;
                this.L = false;
                this.B3 = null;
                this.B4 = "";
                this.B5 = "";
                j jVar = this.B2;
                if (jVar != null) {
                    cx cxVar = jVar.B2;
                    if (cxVar != null) {
                        cxVar.J(null);
                    }
                    cx cxVar2 = jVar.B5;
                    if (cxVar2 != null) {
                        cxVar2.J(null);
                    }
                    jVar.C.G(new SocketGivenUp("recording ended"));
                    rVar.BJ.B(jVar.C, this.C, false);
                    autoCloseable = jVar.B4;
                }
                this.B2 = null;
                q qVar = this.G;
                q qVar2 = q.CL;
                if (qVar != qVar2) {
                    L(qVar2);
                }
                if (autoCloseable == null) {
                    autoCloseable = bf.CF;
                }
            }
        }
        if (autoCloseable != null) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                }
                if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else if (autoCloseable instanceof MediaDrm) {
                    ((MediaDrm) autoCloseable).release();
                    return;
                } else {
                    d.W();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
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
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003b  */
    public final void B6(Throwable th) throws Exception {
        int i;
        try {
            throw th;
        } catch (Exception e) {
            if (!(e instanceof CancellationException)) {
                if ((e instanceof SpeakerHasLeft) || (e instanceof SpeechToTextServerClosedException) || (e instanceof SpeechToTextServerFailuresException) || (e instanceof SpeechToTextConnectionStalledException) || (e instanceof VoiceError.MicrophoneBusy)) {
                    i = 2;
                } else {
                    i = 3;
                    if (e instanceof MicrophoneAudioException) {
                        if (((MicrophoneAudioException) e).C()) {
                            i = 2;
                        } else {
                            Throwable cause = e.getCause();
                            if (p70.q.H(cause != null ? cause.getMessage() : null, "Cannot create AudioRecord")) {
                                i = 2;
                            }
                        }
                    }
                }
                l21.j.C("STTRepo Error: Transcription results", i, e);
            }
            throw e;
        }
    }

    public final Object B7(b8 b8Var, l21.b bVar, t tVar) throws Exception {
        boolean zIsTerminated;
        Object objB4 = tVar.CG;
        p59.b bVar2 = p59.b.CF;
        p51.j.F(objB4);
        if (tVar.CH) {
            bVar = (l21.b) tVar.CK;
            b8Var = (b8) tVar.CJ;
        } else {
            this.Z = b8Var;
            r rVar = this.BN;
            bk bkVar = this.B;
            tVar.CJ = b8Var;
            tVar.CK = bVar;
            tVar.CH = true;
            objB4 = rVar.B4(bkVar, new bd(rVar, tVar, (byte) 26));
            if (objB4 == bVar2) {
                return bVar2;
            }
        }
        f fVar = (f) objB4;
        byte b = 4;
        cx cxVarBF = p90.b9.BF(b8Var, null, 4, new ks((Object) this.BN, (Object) this.B, (Object) fVar, (byte) 16), 1);
        l14.g gVarCP = fVar.CP();
        if (gVarCP == null) {
            gVarCP = null;
        }
        this.B9 = gVarCP != null ? gVarCP.F : 20L;
        fVar.CP();
        this.B8 = new p(fVar.CP().B, fVar.CP().C, this.B.CL, bVar.B, bVar.C, bVar.D, bVar.G);
        cl clVar = new cl(this);
        try {
            j jVarB2 = B2(0, clVar, null);
            this.B.CP = jVarB2.C;
            this.B2 = jVarB2;
            jVarB2.B3 = p90.b9.BF(b8Var, null, 0, new dh((Object) this, (Object) jVarB2, (Object) this.BN, (byte) 5), 3);
            p90.b9.BF(b8Var, null, 0, new n(jVarB2, this, this.BN), 3);
            b0 b0VarC = p90.b9.C();
            this.BN.T(b8Var, this.B, fVar, b0VarC);
            r rVar2 = this.BN;
            cx cxVarBF2 = p90.b9.BF(b8Var, rVar2.F.C(), 0, new i68.d(rVar2, b0VarC, fVar, new rw(this, b)), 2);
            cx cxVarBF3 = p90.b9.BF(b8Var, null, 2, new b1((Object) this.BN, (Object) this.B, (Object) b0VarC, (byte) 10), 1);
            this.B.JZ = p90.b9.BF(b8Var, this.BN.F.getDefault(), 0, new j5(this, jVarB2, this.BN, b0VarC, cxVarBF3, cxVarBF, cxVarBF2, (byte) 8), 2);
            cxVarBF3.C4();
            return b2.B;
        } catch (Exception e) {
            AutoCloseable autoCloseable = (bg) clVar.CH;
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
                    d.W();
                    return null;
                }
                ((MediaDrm) autoCloseable).release();
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01db  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:120:0x020b  */
    /* JADX WARN: Code duplicated, block: B:130:0x022c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0242  */
    /* JADX WARN: Code duplicated, block: B:139:0x0258  */
    /* JADX WARN: Code duplicated, block: B:204:0x032c  */
    /* JADX WARN: Code duplicated, block: B:218:0x0347  */
    /* JADX WARN: Code duplicated, block: B:24:0x0087 A[Catch: all -> 0x008b, TRY_LEAVE, TryCatch #3 {, blocks: (B:22:0x007a, B:24:0x0087), top: B:375:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:250:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:312:0x0479  */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:320:0x0490  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:335:0x04ca A[Catch: all -> 0x04ce, TRY_LEAVE, TryCatch #4 {, blocks: (B:333:0x04bd, B:335:0x04ca), top: B:377:0x04bd }] */
    /* JADX WARN: Code duplicated, block: B:342:0x04db  */
    /* JADX WARN: Code duplicated, block: B:344:0x04df  */
    /* JADX WARN: Code duplicated, block: B:346:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:355:0x0505  */
    /* JADX WARN: Code duplicated, block: B:356:0x050d  */
    /* JADX WARN: Code duplicated, block: B:358:0x0511  */
    /* JADX WARN: Code duplicated, block: B:360:0x0515  */
    /* JADX WARN: Code duplicated, block: B:362:0x0519  */
    /* JADX WARN: Code duplicated, block: B:364:0x051d  */
    /* JADX WARN: Code duplicated, block: B:365:0x0523  */
    /* JADX WARN: Code duplicated, block: B:366:0x0529  */
    /* JADX WARN: Code duplicated, block: B:367:0x052f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:375:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x04bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x04f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x0075 A[EXC_TOP_SPLITTER, PHI: r4 r5 r9 r10 r12 r13
      0x0075: PHI (r4v9 java.lang.Object) = (r4v31 java.lang.Object), (r4v0 java.lang.Object) binds: [B:18:0x0073, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r5v2 p70.b7) = (r5v11 p70.b7), (r5v13 p70.b7) binds: [B:18:0x0073, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r9v5 p70.b7) = (r9v6 p70.b7), (r9v10 p70.b7) binds: [B:18:0x0073, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r10v0 p70.b7) = (r10v2 p70.b7), (r10v4 p70.b7) binds: [B:18:0x0073, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r12v1 p90.b8) = (r12v2 p90.b8), (r12v5 p90.b8) binds: [B:18:0x0073, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r13v1 int) = (r13v5 int), (r13v7 int) binds: [B:18:0x0073, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:60:0x0136  */
    /* JADX WARN: Code duplicated, block: B:63:0x014f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0159  */
    /* JADX WARN: Code duplicated, block: B:67:0x015d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0160  */
    /* JADX WARN: Code duplicated, block: B:70:0x0164  */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0193  */
    /* JADX WARN: Code duplicated, block: B:85:0x019b  */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01bb  */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x045f, code lost:
    
        if (r4 == r18) goto L302;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:301:0x045f -> B:303:0x0462). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B8(l23.j r20, p90.b8 r21, e32.mx r22) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.dictation.offline.b.B8(l23.j, p90.b8, e32.mx):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007c, code lost:
    
        if (r3 != r6) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        if (r3 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
    
        r13.C.G(new com.anthropic.voice.internal.dictation.offline.OfflineDictationRepository$ServerFailed());
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008c, code lost:
    
        return p51.b2.B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0145, code lost:
    
        if (BB(r13, new d67.z(r12, r14, 5)) == r6) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014a, code lost:
    
        return p51.b2.B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r0 != 3) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B9(l23.j r13, l19.h0 r14) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.dictation.offline.b.B9(l23.j, l19.h0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0188 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0036 A[Catch: all -> 0x004c, TryCatch #2 {all -> 0x004c, blocks: (B:13:0x0030, B:15:0x0036, B:17:0x003a, B:19:0x003e, B:21:0x0042, B:26:0x004f, B:94:0x0188), top: B:103:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #2 {all -> 0x004c, blocks: (B:13:0x0030, B:15:0x0036, B:17:0x003a, B:19:0x003e, B:21:0x0042, B:26:0x004f, B:94:0x0188), top: B:103:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7 A[Catch: all -> 0x0185, TryCatch #0 {, blocks: (B:52:0x00d0, B:54:0x00d7, B:55:0x00e2, B:58:0x00ea, B:60:0x00ee), top: B:99:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2 A[Catch: all -> 0x0185, TryCatch #0 {, blocks: (B:52:0x00d0, B:54:0x00d7, B:55:0x00e2, B:58:0x00ea, B:60:0x00ee), top: B:99:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ee A[Catch: all -> 0x0185, TRY_LEAVE, TryCatch #0 {, blocks: (B:52:0x00d0, B:54:0x00d7, B:55:0x00e2, B:58:0x00ea, B:60:0x00ee), top: B:99:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0114  */
    /* JADX WARN: Code duplicated, block: B:69:0x0140  */
    /* JADX WARN: Code duplicated, block: B:99:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0125, code lost:
    
        if (p90.b9.V(r5 - r0, r15) == r7) goto L66;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x00e2, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0112 -> B:67:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0125 -> B:67:0x0128). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BB(l23.j r14, d67.z r15) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.dictation.offline.b.BB(l23.j, d67.z):java.lang.Object");
    }

    public final c1 BC(j jVar, c1 c1Var) throws Throwable {
        g gVar;
        if (this.G == q.CL) {
            if (this.BH || this.BJ) {
                return new bz(((bv) c1Var).MX());
            }
            return c1Var instanceof bz ? new bx(((bz) c1Var).JX) : c1Var;
        }
        if (c1Var instanceof bz) {
            this.B.KN = true;
        }
        boolean z = c1Var instanceof bx;
        if (z && !jVar.Z && !jVar.B0 && !this.BK) {
            J("finished");
            return c1Var;
        }
        if (z) {
            bz bzVar = new bz(((bx) c1Var).B);
            this.B.KN = true;
            c1Var = bzVar;
        }
        P(jVar, "wait failed");
        synchronized (this.F) {
            try {
                if (jVar.B == 1) {
                    this.R = jVar.C.B1 ? this.P : 0;
                } else if (jVar.V && (gVar = this.B3) != null && gVar.M) {
                    this.R = this.P;
                    this.B3 = null;
                    this.B6 = null;
                }
                BH(this.R);
            } catch (Throwable th) {
                throw th;
            }
        }
        Q();
        return c1Var;
    }

    public final Object BD(int i, m5 m5Var) {
        Object obj = m5Var.CH;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (m5Var.CJ) {
            i = m5Var.CG;
        } else {
            m5Var.CG = i;
            m5Var.CJ = true;
            if (p90.b9.V(3000L, m5Var) == bVar) {
                return bVar;
            }
        }
        m mVar = this.F;
        r rVar = this.BN;
        synchronized (mVar) {
            Long l = this.W;
            if (this.V != i || l == null || this.G != q.CG || this.T != null || this.B.H3() || this.B.KL) {
                return b2.B;
            }
            this.T = l;
            rVar.B6.R(null, bp.CH);
            return b2.B;
        }
    }

    public final void BF() {
        this.BB = h.B38(this.C, 0L, 0.0d, 0L, 0L, 0L, 0, 0L, 0L, null, 16379);
    }

    public final k BG(bs bsVar) {
        k kVar;
        cx cxVar = this.B.JX;
        if (cxVar != null) {
            cxVar.J(null);
        }
        r rVar = this.BN;
        l15.w wVar = this.B.K0;
        if (wVar != null) {
            rVar.N(new l21.c(wVar));
        }
        this.BN.R(this.B);
        m mVar = this.F;
        r rVar2 = this.BN;
        synchronized (mVar) {
            try {
                if (this.B7 == null) {
                    this.B7 = Integer.valueOf(this.K);
                    this.BF = rVar2.G.B();
                }
                bq bqVar = bq.CH;
                if (p70.q.H(bsVar, bqVar) && V()) {
                    j jVar = this.B2;
                    int i = 0;
                    if (jVar != null && jVar.C.B1) {
                        i = this.P;
                    }
                    this.R = i;
                    L(q.CG);
                }
                j jVar2 = this.B2;
                q qVar = this.G;
                if (p70.q.H(bsVar, bqVar) && (qVar == q.CF || qVar == q.CJ)) {
                    L(q.CL);
                } else if ((bsVar instanceof br) && qVar == q.CF) {
                    L(q.CJ);
                } else if ((bsVar instanceof br) && qVar == q.CH) {
                    L(q.CK);
                }
                kVar = new k(jVar2, qVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.B == this.BN.B5) {
            Object value = this.BN.B6.getValue();
            bp bpVar = bp.CF;
            if (value != bpVar) {
                this.BN.B6.R(null, bpVar);
            }
        }
        return kVar;
    }

    public final void BH(int i) {
        while (this.J < i) {
            s sVar = this.H;
            if (sVar.isEmpty()) {
                return;
            }
            sVar.removeFirst();
            this.J++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0076  */
    /* JADX WARN: Code duplicated, block: B:22:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        if (r3 == r10) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(l23.j r12, long r13, long r15, f81.bw r17) {
        /*
            r11 = this;
            r8 = r17
            java.lang.Object r3 = r8.CJ
            p59.b r10 = p59.b.CF
            p51.j.F(r3)
            byte r0 = r8.CK
            r1 = 1
            if (r0 == 0) goto L1e
            long r15 = r8.CH
            if (r0 == r1) goto L17
            java.lang.Object r12 = r8.CL
            l23.j r12 = (l23.j) r12
            goto L63
        L17:
            long r13 = r8.CG
            java.lang.Object r12 = r8.CL
            l23.j r12 = (l23.j) r12
            goto L48
        L1e:
            if (r12 != 0) goto L23
            l21.bw r0 = l21.bw.CH
            return r0
        L23:
            l22.x r9 = r12.C
            l19.m3 r0 = new l19.m3
            p90.b0 r2 = r12.B1
            java.lang.String r4 = ""
            java.lang.String r5 = "188ca8aeb99c"
            r3 = 0
            r6 = 0
            r7 = 14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.CL = r12
            r8.CG = r13
            r8.CH = r15
            r8.CK = r1
            f81.bw r1 = new f81.bw
            r2 = 4
            r1.<init>(r9, r8, r2)
            java.lang.Object r3 = r9.L(r13, r0, r1)
            if (r3 == r10) goto L62
        L48:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            r3 = 0
            if (r0 == 0) goto L65
            p90.b0 r0 = r12.B1
            r8.CL = r12
            r8.CG = r13
            r8.CH = r15
            r1 = 2
            r8.CK = r1
            java.lang.Object r3 = r0.V(r8)
            if (r3 != r10) goto L63
        L62:
            return r10
        L63:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
        L65:
            l23.r r0 = r11.BN
            l28.n r0 = r0.G
            long r5 = r0.B()
            long r5 = r5 - r15
            p90.b0 r0 = r12.B1
            boolean r0 = r0.S()
            if (r0 != 0) goto L7c
            l21.bt r4 = new l21.bt
            r4.<init>(r5)
            goto L89
        L7c:
            if (r3 == 0) goto L84
            l21.bz r4 = new l21.bz
            r4.<init>(r5)
            goto L89
        L84:
            l21.bx r4 = new l21.bx
            r4.<init>(r5)
        L89:
            int r0 = r12.B
            r1 = 1
            if (r0 != r1) goto La5
            if (r3 == 0) goto La5
            boolean r0 = j77.f6.BZ(r3)
            if (r0 != r1) goto La5
            l21.bk r0 = r11.B
            r0.KN = r1
            java.lang.String r0 = "refused"
            r11.J(r0)
            l21.bz r0 = new l21.bz
            r0.<init>(r5, r3)
            return r0
        La5:
            l21.c1 r0 = r11.BC(r12, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.dictation.offline.b.C(l23.j, long, long, f81.bw):java.lang.Object");
    }

    public final Object D(j jVar, db dbVar) {
        Object objF = dbVar.CG;
        p59.b bVar = p59.b.CF;
        try {
            if (dbVar.CH) {
                jVar = (j) dbVar.CJ;
                p51.j.F(objF);
            } else {
                p51.j.F(objF);
                dbVar.CJ = jVar;
                dbVar.CH = true;
                objF = F(jVar, new t(this, dbVar, (byte) 17));
                if (objF == bVar) {
                    return bVar;
                }
            }
            Boolean bool = (Boolean) objF;
            bool.booleanValue();
            jVar.R = false;
            return bool;
        } catch (Throwable th) {
            jVar.R = false;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:16:0x0038 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #1 {, blocks: (B:14:0x0034, B:16:0x0038), top: B:55:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063 A[Catch: all -> 0x006d, TryCatch #2 {, blocks: (B:29:0x005d, B:31:0x0063, B:33:0x0067), top: B:57:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:53:0x0018 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0057 -> B:27:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object F(l23.j r7, k01.t r8) {
        /*
            r6 = this;
            java.lang.Object r0 = r8.CG
            p59.b r5 = p59.b.CF
            p51.j.F(r0)
            boolean r0 = r8.CH
            r3 = 0
            if (r0 == 0) goto L15
            java.lang.Object r3 = r8.CK
            java.lang.Long r3 = (java.lang.Long) r3
            java.lang.Object r7 = r8.CJ
            l23.j r7 = (l23.j) r7
            goto L5a
        L15:
            l28.m r4 = r6.F
            monitor-enter(r4)
            boolean r0 = r6.S(r7)     // Catch: java.lang.Throwable -> L94
            monitor-exit(r4)
            if (r0 == 0) goto L78
            r2 = 1
            r7.R = r2
            if (r3 != 0) goto L4b
            l23.r r0 = r6.BN
            l28.n r0 = r0.G
            long r0 = r0.B()
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r0)
            l28.m r4 = r6.F
            monitor-enter(r4)
            java.lang.Integer r0 = r7.N     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L47
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L45
            int r1 = r7.G     // Catch: java.lang.Throwable -> L45
            int r1 = r1 - r0
            java.lang.Integer r0 = new java.lang.Integer     // Catch: java.lang.Throwable -> L45
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L45
            goto L47
        L45:
            r0 = move-exception
            goto L49
        L47:
            monitor-exit(r4)
            goto L4b
        L49:
            monitor-exit(r4)
            throw r0
        L4b:
            long r0 = r6.B9
            r8.CJ = r7
            r8.CK = r3
            r8.CH = r2
            java.lang.Object r0 = p90.b9.V(r0, r8)
            if (r0 != r5) goto L5a
            return r5
        L5a:
            l28.m r4 = r6.F
            monitor-enter(r4)
            l23.q r0 = r6.G     // Catch: java.lang.Throwable -> L6d
            l23.q r1 = l23.q.CL     // Catch: java.lang.Throwable -> L6d
            if (r0 == r1) goto L6f
            l23.j r0 = r6.B2     // Catch: java.lang.Throwable -> L6d
            if (r0 != r7) goto L6f
            boolean r0 = r7.B7     // Catch: java.lang.Throwable -> L6d
            r1 = 0
            if (r0 == 0) goto L70
            goto L6f
        L6d:
            r0 = move-exception
            goto L76
        L6f:
            r1 = 1
        L70:
            monitor-exit(r4)
            if (r1 == 0) goto L15
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L76:
            monitor-exit(r4)
            throw r0
        L78:
            if (r3 == 0) goto L91
            l23.r r6 = r6.BN
            l28.n r0 = r6.G
            long r0 = r0.B()
            int r2 = r7.D
            int r3 = r7.P
            int r2 = r2 - r3
            long r2 = r7.C(r2)
            long r0 = r0 - r2
            r7.L = r0
            r0 = 0
            r7.R = r0
        L91:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L94:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.dictation.offline.b.F(l23.j, k01.t):java.lang.Object");
    }

    public final Serializable G(j jVar, px pxVar) throws Exception {
        Object obj = pxVar.CG;
        try {
            if (pxVar.CH) {
                p51.j.F(obj);
                return null;
            }
            p51.j.F(obj);
            b3 b3Var = jVar.C.N;
            fw fwVar = new fw((Object) this, (Object) jVar, (byte) 18);
            pxVar.CH = true;
            Object objB = b3Var.B(fwVar, pxVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
            return null;
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            return e;
        }
    }

    public final void J(String str) {
        synchronized (this.F) {
            try {
                if (!this.L || this.G == q.CL) {
                    this.H.isEmpty();
                }
                this.H.clear();
                this.J = this.K;
                this.L = false;
                q qVar = this.G;
                q qVar2 = q.CL;
                if (qVar != qVar2) {
                    L(qVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x006e A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:7:0x0019, B:9:0x0020, B:11:0x0024, B:13:0x0028, B:15:0x002c, B:18:0x0032, B:20:0x0036, B:22:0x003d, B:23:0x003f, B:45:0x0072, B:46:0x0074, B:48:0x008c, B:49:0x008d, B:52:0x0095, B:53:0x009c, B:55:0x00a9, B:56:0x00aa, B:58:0x00b3, B:60:0x00b7, B:62:0x00bb, B:63:0x00c5, B:64:0x00c7, B:65:0x00cf, B:67:0x00d9, B:73:0x00ec, B:74:0x00ed, B:76:0x00ef, B:77:0x00f0, B:24:0x0044, B:26:0x0048, B:28:0x004c, B:30:0x0050, B:31:0x0057, B:33:0x005b, B:35:0x005f, B:37:0x0063, B:39:0x0067, B:44:0x0070, B:43:0x006e, B:54:0x009d, B:47:0x0075), top: B:84:0x0019, inners: #0, #1 }] */
    public final boolean K(j jVar, boolean z) {
        boolean z8;
        b6 b6Var;
        g gVar;
        String str;
        cx cxVar = jVar.B2;
        if (cxVar != null) {
            cxVar.J(null);
        }
        jVar.C.G(new SocketGivenUp("dropped"));
        m mVar = this.F;
        r rVar = this.BN;
        synchronized (mVar) {
            try {
                z8 = true;
                if (this.G != q.CL) {
                    g gVar2 = this.B3;
                    if (gVar2 != null && gVar2.L && gVar2.M) {
                        this.BK = true;
                    }
                    if (jVar.B == 1) {
                        this.R = jVar.C.B1 ? this.P : 0;
                        this.B6 = null;
                    } else if (jVar.V && (gVar = this.B3) != null && gVar.M) {
                        this.R = this.P;
                        this.B6 = null;
                    } else {
                        g gVar3 = this.B3;
                        if (gVar3 == null) {
                            b6Var = this.B6;
                        } else {
                            b6Var = gVar3.K;
                            if (b6Var == null || !gVar3.M || gVar3.L || gVar3.H) {
                                b6Var = null;
                            }
                            if (b6Var == null) {
                                b6Var = this.B6;
                            }
                        }
                        this.B6 = b6Var;
                    }
                    synchronized (rVar.L) {
                        str = rVar.M.toString() + rVar.N;
                    }
                    if (bl.B(str)) {
                        BH(this.R);
                        synchronized (rVar.L) {
                            this.B4 = rVar.M.toString();
                            this.B5 = rVar.N;
                        }
                        this.B3 = null;
                        L(q.CG);
                        if (z) {
                            if (this.T == null) {
                                Long lValueOf = this.W;
                                if (lValueOf == null) {
                                    lValueOf = Long.valueOf(rVar.G.B());
                                }
                                this.T = lValueOf;
                            }
                            rVar.B6.R(null, bp.CH);
                        } else if (rVar.B6.getValue() == bp.CG) {
                            rVar.B6.R(null, bp.CF);
                        }
                    } else {
                        z8 = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z8) {
            this.BN.R(this.B);
        }
        return z8;
    }

    public final void L(q qVar) {
        if (this.G == qVar) {
            return;
        }
        this.G = qVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x018b, code lost:
    
        if (r3 != r7) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01d0, code lost:
    
        if (r3 == r7) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a1, code lost:
    
        if (r3 != r7) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00cf, code lost:
    
        if (r3 != r7) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f0, code lost:
    
        if (r3 != r7) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x012f, code lost:
    
        if (r3 != r7) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(l21.br r14, l19.h0 r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.dictation.offline.b.M(l21.br, l19.h0):java.lang.Object");
    }

    public final h N() {
        return h.B38(this.BB, this.C.B + this.Q, 0.0d, 0L, 0L, 0L, 0, 0L, 0L, null, 16382);
    }

    public final void P(j jVar, String str) {
        x xVar = jVar.C;
        cx cxVar = jVar.B2;
        if (cxVar != null) {
            cxVar.J(null);
        }
        xVar.G(new SocketGivenUp(str));
        this.BN.BJ.B(xVar, this.C, false);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e9 A[Catch: all -> 0x006f, TryCatch #3 {all -> 0x006f, blocks: (B:7:0x002b, B:11:0x0033, B:12:0x0042, B:14:0x005a, B:15:0x005b, B:17:0x0062, B:22:0x0072, B:24:0x0076, B:26:0x007d, B:28:0x0081, B:30:0x00a3, B:34:0x00b6, B:36:0x00ba, B:38:0x00c0, B:40:0x00c4, B:42:0x00c8, B:43:0x00cb, B:45:0x00cf, B:47:0x00d6, B:49:0x00da, B:51:0x00de, B:53:0x00e2, B:58:0x00eb, B:57:0x00e9, B:29:0x00a1, B:25:0x007b), top: B:85:0x002b }] */
    public final void Q() throws Throwable {
        String str;
        List listDT;
        b6 b6Var;
        r rVar = this.BN;
        l28.n nVar = rVar.G;
        p51.p pVar = rVar.BD;
        k78.c cVar = rVar.BF;
        b4 b4Var = rVar.F.getDefault();
        int i = this.D;
        Long lB40 = this.BN.D.B40();
        long jLongValue = lB40 != null ? lB40.longValue() : 30000L;
        m mVar = this.F;
        r rVar2 = this.BN;
        synchronized (mVar) {
            try {
                q qVar = this.G;
                q qVar2 = q.CL;
                if (qVar == qVar2) {
                    return;
                }
                L(qVar2);
                int iMax = Math.max(this.R, this.J);
                List list = bl.B;
                synchronized (rVar2.L) {
                    try {
                        str = rVar2.M.toString() + rVar2.N;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                if (!bl.B(str)) {
                    this.H.clear();
                    this.J = this.K;
                    this.L = false;
                    return;
                }
                Integer num = this.B7;
                int iIntValue = num != null ? num.intValue() : this.K;
                if (this.L) {
                    s sVar = this.H;
                    listDT = p52.b2.DT(sVar.subList(p76.v.K(iMax - this.J, 0, sVar.CH), p76.v.K(iIntValue - this.J, 0, this.H.CH)));
                } else {
                    listDT = p52.b9.CF;
                }
                this.H.clear();
                this.J = this.K;
                this.L = false;
                if (listDT.isEmpty()) {
                    return;
                }
                j jVar = this.B2;
                if (jVar != null && jVar.B() && (jVar.J || jVar.W)) {
                    BF();
                }
                p pVar2 = this.B8;
                if (pVar2 == null) {
                    p70.q.M("dial");
                    throw null;
                }
                this.BH = true;
                g gVar = this.B3;
                if (gVar == null) {
                    b6Var = this.B6;
                } else {
                    b6Var = gVar.K;
                    if (b6Var == null || !gVar.M || gVar.L || gVar.H) {
                        b6Var = null;
                    }
                    if (b6Var == null) {
                        b6Var = this.B6;
                    }
                }
                c2 c2Var = (c2) rVar2.B2.getValue();
                b5 b5Var = new b5(listDT, iMax, b6Var, c2Var.B + c2Var.C, Math.max(1, this.C.M - this.S), N(), this.B9, jLongValue, new c(pVar, pVar2, (byte) 24), rVar2.BJ, new cj(cVar, (byte) 8), nVar, i, b4Var);
                bk bkVar = this.B;
                synchronized (rVar2.L) {
                    try {
                        b5 b5Var2 = rVar2.BM;
                        if (b5Var2 != null) {
                            b5Var2.D();
                        }
                        rVar2.BM = b5Var;
                        rVar2.BN = bkVar.CJ;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:15:0x0025 A[ORIG_RETURN, RETURN] */
    public final boolean R() {
        int iOrdinal = this.G.ordinal();
        if (iOrdinal == 0) {
            if (((long) (this.K - this.N)) * this.B9 > 3000) {
                return false;
            }
        } else if (iOrdinal != 1 && iOrdinal != 2) {
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    return false;
                }
            } else if (((long) (this.K - this.N)) * this.B9 > 3000) {
                return false;
            }
        }
        return true;
    }

    public final boolean S(j jVar) {
        Integer num = jVar.N;
        Integer numValueOf = null;
        if (num != null) {
            numValueOf = Integer.valueOf(jVar.G - num.intValue());
        }
        if (numValueOf != null && ((long) numValueOf.intValue()) * this.B9 > 3000) {
            return true;
        }
        return jVar.C.F().B() > Math.max(240L, this.K == 0 ? 0L : this.M / ((long) this.K)) * (3000 / this.B9);
    }

    public final Throwable T(Throwable th) {
        int i;
        if (th == null) {
            return th;
        }
        if (!(th instanceof OfflineDictationRepository$ServerFailed) && !(th instanceof OfflineDictationRepository$ClosedBeforeCloseStream)) {
            return th instanceof NetworkMoving ? new IOException("the connection's network was being closed") : th;
        }
        synchronized (this.F) {
            i = this.S;
        }
        return new SpeechToTextServerFailuresException(i, ct.Q(i, "stopped retrying the kept audio after ", " server failure", i == 1 ? "" : "s"), th);
    }

    public final boolean V() {
        j jVar;
        return this.G == q.CF && this.L && (jVar = this.B2) != null && !jVar.B7 && R();
    }

    public final void W(j jVar) {
        g gVar;
        synchronized (this.F) {
            if (jVar.B > 1 && jVar.V && (gVar = this.B3) != null && gVar.M) {
                this.R = this.P;
                this.B6 = null;
                this.B3 = null;
            }
        }
    }

    public final void X(j jVar, int i, boolean z) {
        String str;
        String str2;
        String str3;
        int size;
        if (z) {
            str = "default_again";
        } else if (jVar.B != 1 || this.L) {
            q qVar = this.G;
            q qVar2 = q.CJ;
            if (qVar != qVar2 || jVar.Q) {
                str = null;
                if (this.G == q.CK || this.G == qVar2) {
                    if (jVar.T != null) {
                        str = "close_sent";
                    } else {
                        Integer num = this.B7;
                        int iIntValue = (num != null ? num.intValue() : this.K) - jVar.D;
                        if (iIntValue < 0) {
                            iIntValue = 0;
                        }
                        if (((long) iIntValue) * this.B9 < ((long) i) - 5000) {
                            str = "drain_ends_first";
                        } else {
                            List list = bl.B;
                            r rVar = this.BN;
                            synchronized (rVar.L) {
                                str2 = rVar.M.toString() + rVar.N;
                            }
                            if (!bl.B(str2)) {
                                str = "unverified_script";
                            }
                        }
                    }
                } else if (jVar.W) {
                    str = "transcript_error";
                } else {
                    List list2 = bl.B;
                    r rVar2 = this.BN;
                    synchronized (rVar2.L) {
                        str3 = rVar2.M.toString() + rVar2.N;
                    }
                    if (bl.B(str3)) {
                        w wVar = this.BN.BJ;
                        synchronized (wVar.C) {
                            wVar.C(wVar.B.B());
                            size = wVar.D.size() + wVar.F.size();
                        }
                        if (size >= this.C.N) {
                            str = "no_free_place";
                        }
                    } else {
                        str = "unverified_script";
                    }
                }
            } else {
                str = "awaiting_final";
            }
        } else {
            str = "kept_cap_reached";
        }
        if (str != null) {
            "stay reason=".concat(str);
        } else if (this.G != q.CK) {
            q qVar3 = this.G;
            q qVar4 = q.CJ;
        }
        if (str == null) {
            jVar.C.G(new NetworkMoving("network moving"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:16:0x004d A[PHI: r3 r4 r12 r14
      0x004d: PHI (r3v2 p70.b7) = (r3v3 p70.b7), (r3v10 p70.b7) binds: [B:15:0x004b, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r4v2 long) = (r4v3 long), (r4v5 long) binds: [B:15:0x004b, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r12v2 long) = (r12v3 long), (r12v7 long) binds: [B:15:0x004b, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r14v2 p90.b8) = (r14v3 p90.b8), (r14v6 p90.b8) binds: [B:15:0x004b, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[PHI: r3 r4 r12 r14
      0x0062: PHI (r3v1 p70.b7) = (r3v2 p70.b7), (r3v12 p70.b7) binds: [B:17:0x0060, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0062: PHI (r4v1 long) = (r4v2 long), (r4v5 long) binds: [B:17:0x0060, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0062: PHI (r12v1 long) = (r12v2 long), (r12v7 long) binds: [B:17:0x0060, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0062: PHI (r14v1 p90.b8) = (r14v2 p90.b8), (r14v8 p90.b8) binds: [B:17:0x0060, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007d, code lost:
    
        if (r6 == r8) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x007d -> B:21:0x0080). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Z(long r12, p90.b8 r14, l23.l r15) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.dictation.offline.b.Z(long, p90.b8, l23.l):java.lang.Object");
    }
}
