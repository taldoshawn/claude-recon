package q24;

import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.OkHttpClient;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;
import q20.b9;
import q20.bf;
import q20.bp;
import q20.c1;
import q29.b2;
import q29.z;
import q41.bj;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends q29.m implements q27.f {
    public final q23.f C;
    public final c1 D;
    public final Socket F;
    public final Socket G;
    public final b9 H;
    public final bp J;
    public final j7.c K;
    public final int L;
    public q29.n M;
    public boolean N;
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public int T = 1;
    public final ArrayList V = new ArrayList();
    public long W = Long.MAX_VALUE;

    public r(q23.f fVar, c1 c1Var, Socket socket, Socket socket2, b9 b9Var, bp bpVar, j7.c cVar, int i) {
        this.C = fVar;
        this.D = c1Var;
        this.F = socket;
        this.G = socket2;
        this.H = b9Var;
        this.J = bpVar;
        this.K = cVar;
        this.L = i;
    }

    public static void G(OkHttpClient okHttpClient, c1 c1Var, IOException iOException) {
        if (c1Var.C.type() != Proxy.Type.DIRECT) {
            q20.b bVar = c1Var.B;
            bVar.K.connectFailed(bVar.L.N(), c1Var.C.address(), iOException);
        }
        k16.r rVar = okHttpClient.B8;
        synchronized (rVar) {
            rVar.B.add(c1Var);
        }
    }

    @Override // q29.m
    public final void B(b2 b2Var) {
        synchronized (this) {
            this.T = (b2Var.B & 8) != 0 ? b2Var.C[3] : Integer.MAX_VALUE;
        }
    }

    @Override // q27.f
    public final void D() {
        synchronized (this) {
            this.N = true;
        }
    }

    @Override // q27.f
    public final c1 F() {
        return this.D;
    }

    @Override // q27.f
    public final void H(q qVar, IOException iOException) {
        synchronized (this) {
            try {
                if (!(iOException instanceof StreamResetException)) {
                    if (!(this.M != null) || (iOException instanceof ConnectionShutdownException)) {
                        this.N = true;
                        if (this.R == 0) {
                            if (iOException != null) {
                                G(qVar.CF, this.D, iOException);
                            }
                            this.Q++;
                        }
                    }
                } else if (((StreamResetException) iOException).CF == 8) {
                    int i = this.S + 1;
                    this.S = i;
                    if (i > 1) {
                        this.N = true;
                        this.Q++;
                    }
                } else if (((StreamResetException) iOException).CF != 9 || !qVar.K6) {
                    this.N = true;
                    this.Q++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean J(q20.b bVar, List list) {
        bf bfVar = bVar.L;
        String str = bfVar.F;
        TimeZone timeZone = q21.l.B;
        if (this.V.size() < this.T && !this.N) {
            c1 c1Var = this.D;
            q20.b bVar2 = c1Var.B;
            q20.b bVar3 = c1Var.B;
            if (bVar2.B(bVar)) {
                if (!p70.q.H(str, bVar3.L.F)) {
                    if (this.M != null && list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            c1 c1Var2 = (c1) it.next();
                            Proxy.Type type = c1Var2.C.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && c1Var.C.type() == type2 && p70.q.H(c1Var.D, c1Var2.D)) {
                                if (bVar.F != q36.f.B) {
                                    break;
                                }
                                TimeZone timeZone2 = q21.l.B;
                                bf bfVar2 = bVar3.L;
                                if (bfVar.G != bfVar2.G) {
                                    break;
                                }
                                boolean zH = p70.q.H(str, bfVar2.F);
                                b9 b9Var = this.H;
                                if (!zH) {
                                    if (!this.P && b9Var != null) {
                                        List listB = b9Var.B();
                                        if (!listB.isEmpty()) {
                                            Object obj = listB.get(0);
                                            obj.getClass();
                                            if (!q36.f.C(str, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    q20.n nVar = bVar.G;
                                    nVar.getClass();
                                    b9Var.getClass();
                                    b9Var.B();
                                    Iterator it2 = nVar.B.iterator();
                                    if (!it2.hasNext()) {
                                        return true;
                                    }
                                    j7.b.B1(it2.next());
                                    throw null;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean K(boolean z) {
        long j;
        TimeZone timeZone = q21.l.B;
        long jNanoTime = System.nanoTime();
        if (this.F.isClosed() || this.G.isClosed() || this.G.isInputShutdown() || this.G.isOutputShutdown()) {
            return false;
        }
        q29.n nVar = this.M;
        if (nVar != null) {
            synchronized (nVar) {
                if (nVar.CL) {
                    return false;
                }
                return nVar.K3 >= nVar.K2 || jNanoTime < nVar.K4;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.W;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        Socket socket = this.G;
        bj bjVar = (bj) this.K.CH;
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !bjVar.DZ();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final void L() throws SocketException {
        this.W = System.nanoTime();
        bp bpVar = this.J;
        if (bpVar == bp.HTTP_2 || bpVar == bp.H2_PRIOR_KNOWLEDGE) {
            this.G.setSoTimeout(0);
            q29.b bVar = q29.b.B;
            f81.c1 c1Var = new f81.c1(this.C);
            j7.c cVar = this.K;
            String str = this.D.B.L.F;
            c1Var.CJ = cVar;
            c1Var.CG = q21.l.C + ' ' + str;
            c1Var.CK = this;
            c1Var.CF = this.L;
            c1Var.CL = bVar;
            q29.n nVar = new q29.n(c1Var);
            this.M = nVar;
            b2 b2Var = q29.n.KH;
            this.T = (b2Var.B & 8) != 0 ? b2Var.C[3] : Integer.MAX_VALUE;
            z zVar = nVar.KD;
            synchronized (zVar) {
                try {
                    if (zVar.CJ) {
                        throw new IOException("closed");
                    }
                    Logger logger = z.CL;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(q21.l.G(">> CONNECTION " + q29.h.B.M(), new Object[0]));
                    }
                    zVar.CF.CJ(q29.h.B);
                    zVar.CF.flush();
                } catch (Throwable th) {
                    throw th;
                }
            }
            z zVar2 = nVar.KD;
            b2 b2Var2 = nVar.K6;
            synchronized (zVar2) {
                try {
                    if (zVar2.CJ) {
                        throw new IOException("closed");
                    }
                    zVar2.J(0, Integer.bitCount(b2Var2.B) * 6, 4, 0);
                    for (int i = 0; i < 10; i++) {
                        if (((1 << i) & b2Var2.B) != 0) {
                            zVar2.CF.writeShort(i);
                            zVar2.CF.writeInt(b2Var2.C[i]);
                        }
                    }
                    zVar2.CF.flush();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int iB = nVar.K6.B();
            if (iB != 65535) {
                nVar.KD.B9(0, iB - 65535);
            }
            q23.d.D(nVar.CM.F(), nVar.CH, 0L, nVar.KF, 6);
        }
    }

    @Override // q27.f
    public final void cancel() {
        q21.l.F(this.F);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        c1 c1Var = this.D;
        sb.append(c1Var.B.L.F);
        sb.append(':');
        sb.append(c1Var.B.L.G);
        sb.append(", proxy=");
        sb.append(c1Var.C);
        sb.append(" hostAddress=");
        sb.append(c1Var.D);
        sb.append(" cipherSuite=");
        b9 b9Var = this.H;
        sb.append(b9Var != null ? b9Var.C : "none");
        sb.append(" protocol=");
        sb.append(this.J);
        sb.append('}');
        return sb.toString();
    }
}
