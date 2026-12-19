package q38;

import d72.d1;
import java.net.ProtocolException;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import m90.jk;
import okhttp3.OkHttpClient;
import p52.t;
import p52.v;
import p70.b7;
import q20.bc_;
import q20.bn;
import q20.bp;
import q20.bq;
import q20.br;
import q20.bx;
import q24.q;
import q41.p;

/* JADX INFO: loaded from: classes7.dex */
public final class j {
    public static final List B4 = v.S(bp.HTTP_1_1);
    public final br B;
    public String B0;
    public boolean B1;
    public int B2;
    public boolean B3;
    public final l46.f C;
    public final Random D;
    public final long F;
    public final long H;
    public final long J;
    public final String K;
    public q L;
    public g M;
    public l N;
    public m P;
    public final q23.d Q;
    public String R;
    public j7.c S;
    public long W;
    public boolean X;
    public k G = null;
    public final ArrayDeque T = new ArrayDeque();
    public final ArrayDeque V = new ArrayDeque();
    public int Z = -1;

    public j(q23.f fVar, br brVar, l46.f fVar2, Random random, long j, long j30, long j60) {
        this.B = brVar;
        this.C = fVar2;
        this.D = random;
        this.F = j;
        this.H = j30;
        this.J = j60;
        this.Q = fVar.F();
        String str = brVar.C;
        if (!"GET".equals(str)) {
            p99.d.B5(e8.l.W("Request must be GET: ", str));
            throw null;
        }
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        jk.BL(16L, 0L, 16L);
        this.K = q41.b.C(t.BN(bArr, 0, 16), true, q41.b.B);
    }

    public static void G(j jVar, Exception exc, bx bxVar, int i) {
        m mVar;
        if ((i & 2) != 0) {
            bxVar = null;
        }
        boolean z = (i & 4) == 0;
        b7 b7Var = new b7();
        synchronized (jVar) {
            try {
                if (jVar.B1) {
                    return;
                }
                jVar.B1 = true;
                j7.c cVar = jVar.S;
                m mVar2 = jVar.P;
                b7Var.CF = mVar2;
                jVar.P = null;
                if (!z && mVar2 != null) {
                    q23.d.D(jVar.Q, jVar.R + " writer close", 0L, new d1(b7Var, (byte) 12), 2);
                }
                jVar.Q.J();
                try {
                    jVar.C.B8(jVar, exc, bxVar);
                } finally {
                    if (cVar != null) {
                        cVar.cancel();
                    }
                    if (z && (mVar = (m) b7Var.CF) != null) {
                        q21.j.C(mVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void B() {
        q qVar = this.L;
        qVar.getClass();
        qVar.cancel();
    }

    public final q41.bp C(bx bxVar) {
        bc_ bc_Var = bxVar.CL;
        int i = bxVar.CJ;
        if (i != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(i);
            sb.append(' ');
            throw new ProtocolException(q68.c.F(sb, bxVar.CH, '\''));
        }
        String strB = bc_Var.B("Connection");
        if (strB == null) {
            strB = null;
        }
        if (!"Upgrade".equalsIgnoreCase(strB)) {
            throw new ProtocolException(z7.d.P("Expected 'Connection' header value 'Upgrade' but was '", '\'', strB));
        }
        String strB2 = bc_Var.B("Upgrade");
        if (strB2 == null) {
            strB2 = null;
        }
        if (!"websocket".equalsIgnoreCase(strB2)) {
            throw new ProtocolException(z7.d.P("Expected 'Upgrade' header value 'websocket' but was '", '\'', strB2));
        }
        String strB3 = bc_Var.B("Sec-WebSocket-Accept");
        if (strB3 == null) {
            strB3 = null;
        }
        byte[] bArrBJ = jk.BJ(this.K + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(bArrBJ, 0, bArrBJ.length);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        String strD = new p(bArrDigest).D();
        if (strD.equals(strB3)) {
            q41.bp bpVar = bxVar.CN;
            if (bpVar != null) {
                return bpVar;
            }
            throw new ProtocolException("Web Socket socket missing: bad interceptor?");
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strD + "' but was '" + strB3 + '\'');
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001e A[Catch: all -> 0x0066, TRY_ENTER, TryCatch #0 {all -> 0x0066, blocks: (B:16:0x001e, B:21:0x0045, B:23:0x0058, B:24:0x0065, B:27:0x0068, B:29:0x006c, B:31:0x0070, B:37:0x0085, B:38:0x008e, B:17:0x0032), top: B:41:0x0007 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:16:0x001e, please report this as an issue */
    public final boolean D(int i, String str) {
        String str2;
        long j = this.J;
        synchronized (this) {
            try {
                if (i < 1000 || i >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i;
                } else if (1004 > i || i >= 1007) {
                    str2 = null;
                    if (1015 <= i && i < 3000) {
                        str2 = "Code " + i + " is reserved and may not be used.";
                    }
                } else {
                    str2 = "Code " + i + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                p pVar = null;
                if (str != null) {
                    byte[] bArrBJ = jk.BJ(str);
                    pVar = new p(bArrBJ);
                    pVar.CH = str;
                    if (bArrBJ.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (this.B1 || this.X) {
                    return false;
                }
                this.X = true;
                this.V.add(new d(j, pVar, i));
                J();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void F(OkHttpClient okHttpClient) {
        br brVar = this.B;
        if (brVar.D.B("Sec-WebSocket-Extensions") != null) {
            G(this, new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null, 6);
            return;
        }
        bn bnVarC = okHttpClient.C();
        TimeZone timeZone = q21.l.B;
        bnVarC.G = new p99.d();
        bnVarC.F(B4);
        OkHttpClient okHttpClient2 = new OkHttpClient(bnVarC);
        bq bqVarB = brVar.B();
        bqVarB.D.G("Upgrade", "websocket");
        bqVarB.D.G("Connection", "Upgrade");
        bqVarB.D.G("Sec-WebSocket-Key", this.K);
        bqVarB.D.G("Sec-WebSocket-Version", "13");
        bqVarB.D.G("Sec-WebSocket-Extensions", "permessage-deflate");
        br brVar2 = new br(bqVarB);
        q qVar = new q(okHttpClient2, brVar2, true);
        this.L = qVar;
        h hVar = new h();
        hVar.CF = this;
        hVar.CG = brVar2;
        qVar.C4(hVar);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    public final void H() {
        int i;
        String str;
        l lVar;
        boolean z;
        synchronized (this) {
            try {
                i = this.Z;
                str = this.B0;
                lVar = this.N;
                this.N = null;
                if (this.X && this.V.isEmpty()) {
                    m mVar = this.P;
                    if (mVar != null) {
                        this.P = null;
                        q23.d.D(this.Q, this.R + " writer close", 0L, new n03.b(mVar, (byte) 13), 2);
                    }
                    this.Q.J();
                }
                if (!this.B1 && this.P == null) {
                    z = this.Z != -1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            l46.f fVar = this.C;
            str.getClass();
            fVar.B6(this, i, str);
        }
        if (lVar != null) {
            q21.j.C(lVar);
        }
    }

    public final void J() {
        TimeZone timeZone = q21.l.B;
        g gVar = this.M;
        if (gVar != null) {
            this.Q.F(gVar, 0L);
        }
    }

    public final synchronized boolean K(p pVar, int i) {
        if (this.B1 || this.X) {
            return false;
        }
        if (this.W + ((long) pVar.L()) > 16777216) {
            D(1001, null);
            return false;
        }
        this.W += (long) pVar.L();
        this.V.add(new f(pVar, i));
        J();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00dc A[Catch: all -> 0x007d, TryCatch #3 {all -> 0x007d, blocks: (B:30:0x0071, B:33:0x0080, B:35:0x0085, B:36:0x0095, B:38:0x00a4, B:41:0x00a8, B:42:0x00a9, B:43:0x00aa, B:45:0x00af, B:72:0x0122, B:74:0x0126, B:79:0x0135, B:80:0x0137, B:61:0x00dc, B:64:0x0100, B:65:0x0109, B:62:0x00f0, B:66:0x010a, B:68:0x0114, B:69:0x0117, B:81:0x0138, B:82:0x013d, B:71:0x011f, B:37:0x0096), top: B:93:0x006f, inners: #0, #2 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x00dc, please report this as an issue */
    public final boolean L() {
        String str;
        synchronized (this) {
            try {
                if (this.B1) {
                    return false;
                }
                m mVar = this.P;
                Object objPoll = this.T.poll();
                Object objPoll2 = null;
                m mVar2 = null;
                int i = -1;
                String str2 = null;
                boolean z = false;
                if (objPoll == null) {
                    objPoll2 = this.V.poll();
                    if (objPoll2 instanceof d) {
                        i = this.Z;
                        str2 = this.B0;
                        if (i != -1) {
                            mVar2 = this.P;
                            this.P = null;
                            if (mVar2 != null && this.N == null) {
                                z = true;
                            }
                            this.Q.J();
                        } else {
                            long j = ((d) objPoll2).D;
                            q23.d.D(this.Q, this.R + " cancel", TimeUnit.MILLISECONDS.toNanos(j), new n03.b(this, (byte) 14), 4);
                        }
                    } else if (objPoll2 == null) {
                        return false;
                    }
                }
                try {
                    if (objPoll != null) {
                        mVar.getClass();
                        mVar.B((p) objPoll, 10);
                    } else if (objPoll2 instanceof f) {
                        mVar.getClass();
                        mVar.F(((f) objPoll2).C, ((f) objPoll2).B);
                        synchronized (this) {
                            this.W -= (long) ((f) objPoll2).C.L();
                        }
                    } else {
                        if (!(objPoll2 instanceof d)) {
                            throw new AssertionError();
                        }
                        mVar.getClass();
                        int i24 = ((d) objPoll2).B;
                        p pVar = ((d) objPoll2).C;
                        p pVarDM = p.CJ;
                        if (i24 != 0 || pVar != null) {
                            if (i24 != 0) {
                                if (i24 < 1000 || i24 >= 5000) {
                                    str = "Code must be in range [1000,5000): " + i24;
                                } else if (1004 > i24 || i24 >= 1007) {
                                    str = null;
                                    if (1015 <= i24 && i24 < 3000) {
                                        str = "Code " + i24 + " is reserved and may not be used.";
                                    }
                                } else {
                                    str = "Code " + i24 + " is reserved and may not be used.";
                                }
                                if (str != null) {
                                    throw new IllegalArgumentException(str.toString());
                                }
                            }
                            q41.l lVar = new q41.l();
                            lVar.FV(i24);
                            if (pVar != null) {
                                lVar.F0(pVar);
                            }
                            pVarDM = lVar.DM(lVar.CG);
                        }
                        try {
                            mVar.B(pVarDM, 8);
                            mVar.CN = true;
                            if (z) {
                                l46.f fVar = this.C;
                                str2.getClass();
                                fVar.B6(this, i, str2);
                            }
                        } catch (Throwable th) {
                            mVar.CN = true;
                            throw th;
                        }
                    }
                    if (mVar2 != null) {
                        q21.j.C(mVar2);
                    }
                    return true;
                } catch (Throwable th2) {
                    if (mVar2 != null) {
                        q21.j.C(mVar2);
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
