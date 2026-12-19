package q24;

import d54.ss;
import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import m90.kb;
import m90.l2;
import okhttp3.internal.ech.EchUntrustedException;
import p52.b2;
import p79.z;
import q20.b8;
import q20.b9;
import q20.bf;
import q20.bp;
import q20.br;
import q20.bw;
import q20.bx;
import q20.c1;
import q41.bh;
import q41.bj;
import q41.bs;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements x, q27.f {
    public final q23.f B;
    public b9 B0;
    public bp B1;
    public j7.c B2;
    public r B3;
    public final s C;
    public final int D;
    public final int F;
    public final int G;
    public final int H;
    public final int J;
    public final boolean K;
    public final q L;
    public final t M;
    public final c1 N;
    public final List P;
    public final int Q;
    public final br R;
    public final int S;
    public final boolean T;
    public final q26.b V;
    public volatile boolean W;
    public Socket X;
    public Socket Z;

    public d(q23.f fVar, s sVar, int i, int i24, int i39, int i100, int i101, boolean z, q qVar, t tVar, c1 c1Var, List list, int i102, br brVar, int i103, boolean z8, q26.b bVar) {
        this.B = fVar;
        this.C = sVar;
        this.D = i;
        this.F = i24;
        this.G = i39;
        this.H = i100;
        this.J = i101;
        this.K = z;
        this.L = qVar;
        this.M = tVar;
        this.N = c1Var;
        this.P = list;
        this.Q = i102;
        this.R = brVar;
        this.S = i103;
        this.T = z8;
        this.V = bVar;
    }

    public static d N(d dVar, c1 c1Var, int i, br brVar, int i24, boolean z, q26.b bVar, int i39) {
        if ((i39 & 1) != 0) {
            c1Var = dVar.N;
        }
        if ((i39 & 2) != 0) {
            i = dVar.Q;
        }
        if ((i39 & 4) != 0) {
            brVar = dVar.R;
        }
        if ((i39 & 8) != 0) {
            i24 = dVar.S;
        }
        if ((i39 & 16) != 0) {
            z = dVar.T;
        }
        if ((i39 & 32) != 0) {
            bVar = dVar.V;
        }
        return new d(dVar.B, dVar.C, dVar.D, dVar.F, dVar.G, dVar.H, dVar.J, dVar.K, dVar.L, dVar.M, c1Var, dVar.P, i, brVar, i24, z, bVar);
    }

    @Override // q24.x
    public final x B() {
        return new d(this.B, this.C, this.D, this.F, this.G, this.H, this.J, this.K, this.L, this.M, this.N, this.P, this.Q, this.R, this.S, this.T, this.V);
    }

    @Override // q24.x
    public final r C() {
        k16.r rVar = this.L.CF.B8;
        c1 c1Var = this.N;
        synchronized (rVar) {
            rVar.B.remove(c1Var);
        }
        r rVar2 = this.B3;
        rVar2.getClass();
        v vVarF = this.M.F(this, this.P);
        if (vVarF != null) {
            return vVarF.B;
        }
        synchronized (rVar2) {
            s sVar = this.C;
            sVar.getClass();
            TimeZone timeZone = q21.l.B;
            sVar.G.add(rVar2);
            sVar.D.F(sVar.F, 0L);
            this.L.C(rVar2);
        }
        this.L.CK.N(this.L, rVar2);
        return rVar2;
    }

    @Override // q27.f
    public final void D() {
    }

    @Override // q27.f
    public final c1 F() {
        return this.N;
    }

    @Override // q24.x
    public final w G() throws Throwable {
        Socket socket = this.X;
        if (socket == null) {
            p99.d.B3("TCP not connected");
            return null;
        }
        if (isReady()) {
            p99.d.Q("already connected");
            return null;
        }
        List list = this.N.B.N;
        this.L.K8.add(this);
        boolean z = false;
        try {
            try {
                if (this.R != null) {
                    w wVarM = M();
                    if (wVarM.C != null || wVarM.D != null) {
                        this.L.K8.remove(this);
                        Socket socket2 = this.Z;
                        if (socket2 != null) {
                            q21.l.F(socket2);
                        }
                        q21.l.F(socket);
                        return wVarM;
                    }
                }
                q20.b bVar = this.N.B;
                if (bVar.D != null) {
                    j7.c cVar = this.B2;
                    if (cVar == null) {
                        p70.q.M("socket");
                        throw null;
                    }
                    if (((bj) cVar.CH).CG.DZ()) {
                        j7.c cVar2 = this.B2;
                        if (cVar2 == null) {
                            p70.q.M("socket");
                            throw null;
                        }
                        if (((bh) cVar2.CJ).CG.DZ()) {
                            this.L.CK.BD(this.L);
                            q20.b bVar2 = this.N.B;
                            SSLSocketFactory sSLSocketFactory = bVar2.D;
                            bf bfVar = bVar2.L;
                            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, bfVar.F, bfVar.G, true);
                            socketCreateSocket.getClass();
                            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                            d dVarR = R(list, sSLSocket);
                            q20.t tVar = (q20.t) list.get(dVarR.S);
                            tVar.B(sSLSocket, dVarR.T);
                            try {
                                L(sSLSocket, tVar);
                                this.L.CK.BC(this.L, this.B0);
                            } catch (SSLException e) {
                                dVarR.Q(list, sSLSocket, e);
                                throw e;
                            }
                        }
                    }
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                this.Z = socket;
                List list2 = bVar.M;
                bp bpVar = bp.H2_PRIOR_KNOWLEDGE;
                if (!list2.contains(bpVar)) {
                    bpVar = bp.HTTP_1_1;
                }
                this.B1 = bpVar;
                q23.f fVar = this.B;
                c1 c1Var = this.N;
                Socket socket3 = this.Z;
                socket3.getClass();
                b9 b9Var = this.B0;
                bp bpVar2 = this.B1;
                bpVar2.getClass();
                j7.c cVar3 = this.B2;
                if (cVar3 == null) {
                    p70.q.M("socket");
                    throw null;
                }
                int i = this.J;
                this.C.getClass();
                r rVar = new r(fVar, c1Var, socket, socket3, b9Var, bpVar2, cVar3, i);
                this.B3 = rVar;
                rVar.L();
                b8 b8Var = this.L.CK;
                q qVar = this.L;
                c1 c1Var2 = this.N;
                b8Var.K(qVar, c1Var2.D, c1Var2.C, this.B1);
                z = true;
                try {
                    w wVar = new w(this, null, null, 6);
                    this.L.K8.remove(this);
                    return wVar;
                } catch (IOException e14) {
                    e = e14;
                    b8 b8Var2 = this.L.CK;
                    q qVar2 = this.L;
                    c1 c1Var3 = this.N;
                    b8Var2.L(qVar2, c1Var3.D, c1Var3.C, e);
                    this.C.getClass();
                    w wVar2 = new w(this, null, e);
                    this.L.K8.remove(this);
                    if (!z) {
                        Socket socket4 = this.Z;
                        if (socket4 != null) {
                            q21.l.F(socket4);
                        }
                        q21.l.F(socket);
                    }
                    return wVar2;
                } catch (Throwable th) {
                    th = th;
                    this.L.K8.remove(this);
                    if (!z) {
                        Socket socket5 = this.Z;
                        if (socket5 != null) {
                            q21.l.F(socket5);
                        }
                        q21.l.F(socket);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e97) {
            e = e97;
        }
    }

    @Override // q27.f
    public final void H(q qVar, IOException iOException) {
    }

    @Override // q24.x
    public final w J() {
        Socket socket;
        Socket socket2;
        if (this.X != null) {
            p99.d.Q("TCP already connected");
            return null;
        }
        this.L.K8.add(this);
        boolean z = false;
        try {
            try {
                b8 b8Var = this.L.CK;
                q qVar = this.L;
                c1 c1Var = this.N;
                b8Var.M(qVar, c1Var.D, c1Var.C);
                this.C.getClass();
                K();
                z = true;
                w wVar = new w(this, null, null, 6);
                this.L.K8.remove(this);
                return wVar;
            } catch (IOException e) {
                c1 c1Var2 = this.N;
                if (c1Var2.B.J == null && c1Var2.C.type() != Proxy.Type.DIRECT) {
                    q20.b bVar = this.N.B;
                    bVar.K.connectFailed(bVar.L.N(), this.N.C.address(), e);
                }
                b8 b8Var2 = this.L.CK;
                q qVar2 = this.L;
                c1 c1Var3 = this.N;
                b8Var2.L(qVar2, c1Var3.D, c1Var3.C, e);
                this.C.getClass();
                w wVar2 = new w(this, null, e, 2);
                this.L.K8.remove(this);
                if (!z && (socket = this.X) != null) {
                    q21.l.F(socket);
                }
                return wVar2;
            }
        } catch (Throwable th) {
            this.L.K8.remove(this);
            if (!z && (socket2 = this.X) != null) {
                q21.l.F(socket2);
            }
            throw th;
        }
    }

    public final void K() throws IOException {
        Socket socketCreateSocket;
        Proxy.Type type = this.N.C.type();
        int i = type != null ? c.B[type.ordinal()] : -1;
        if (i == 1 || i == 2) {
            socketCreateSocket = this.N.B.C.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(this.N.C);
        }
        this.X = socketCreateSocket;
        if (this.W) {
            p99.d.B7("canceled");
            return;
        }
        socketCreateSocket.setSoTimeout(this.H);
        try {
            q32.g gVar = q32.g.B;
            q32.g.B.G(socketCreateSocket, this.N.D, this.G);
            try {
                this.B2 = new j7.c(new g12.s(socketCreateSocket));
            } catch (NullPointerException e) {
                if (p70.q.H(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e14) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.N.D);
            connectException.initCause(e14);
            throw connectException;
        }
    }

    public final void L(SSLSocket sSLSocket, q20.t tVar) {
        q20.b bVar = this.N.B;
        try {
            if (tVar.C) {
                q32.g gVar = q32.g.B;
                q32.g.B.F(sSLSocket, bVar.L.F, bVar.M, this.N.F);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            session.getClass();
            b9 b9VarZ = l2.Z(session);
            HostnameVerifier hostnameVerifier = bVar.F;
            hostnameVerifier.getClass();
            if (!hostnameVerifier.verify(bVar.L.F, session)) {
                List listB = b9VarZ.B();
                if (listB.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + bVar.L.F + " not verified (no certificates)");
                }
                Object obj = listB.get(0);
                obj.getClass();
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n            |Hostname ");
                sb.append(bVar.L.F);
                sb.append(" not verified:\n            |    certificate: ");
                q20.n nVar = q20.n.D;
                sb.append("sha256/".concat(kb.B6(x509Certificate).D()));
                sb.append("\n            |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n            |    subjectAltNames: ");
                sb.append(b2.CZ(q36.f.B(x509Certificate, 7), q36.f.B(x509Certificate, 2)));
                sb.append("\n            ");
                throw new SSLPeerUnverifiedException(z.BH(sb.toString()));
            }
            Set set = q36.d.B;
            List<Certificate> listB2 = b9VarZ.B();
            if (listB2 == null || !listB2.isEmpty()) {
                for (Certificate certificate : listB2) {
                    q20.n nVar2 = q20.n.D;
                    certificate.getClass();
                    if (q36.d.B.contains(kb.B6((X509Certificate) certificate))) {
                        throw new SSLPeerUnverifiedException("Hostname " + bVar.L.F + " not verified (blocklisted by OkHttp)");
                    }
                }
            }
            q20.n nVar3 = bVar.G;
            nVar3.getClass();
            this.B0 = new b9(b9VarZ.B, b9VarZ.C, b9VarZ.D, new n28.b(nVar3, b9VarZ, bVar, (byte) 1));
            Iterator it = nVar3.B.iterator();
            if (it.hasNext()) {
                j7.b.B1(it.next());
                throw null;
            }
            String strJ = null;
            if (tVar.C) {
                q32.g gVar2 = q32.g.B;
                strJ = q32.g.B.J(sSLSocket);
            }
            this.Z = sSLSocket;
            this.B2 = new j7.c(new g12.s(sSLSocket));
            this.B1 = strJ != null ? kb.N(strJ) : bp.HTTP_1_1;
            q32.g gVar3 = q32.g.B;
            q32.g.B.getClass();
        } catch (Throwable th) {
            q32.g gVar4 = q32.g.B;
            q32.g.B.getClass();
            q21.l.F(sSLSocket);
            throw th;
        }
    }

    public final w M() throws IOException {
        String strB;
        br brVarR = this.R;
        brVarR.getClass();
        c1 c1Var = this.N;
        String str = "CONNECT " + q21.l.M(c1Var.B.L, true) + " HTTP/1.1";
        do {
            j7.c cVar = this.B2;
            if (cVar == null) {
                p70.q.M("socket");
                throw null;
            }
            q28.h hVar = new q28.h(null, this, cVar);
            j7.c cVar2 = this.B2;
            if (cVar2 == null) {
                p70.q.M("socket");
                throw null;
            }
            bs bsVarT = ((bj) cVar2.CH).CF.T();
            long j = this.D;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            bsVarT.L(j, timeUnit);
            j7.c cVar3 = this.B2;
            if (cVar3 == null) {
                p70.q.M("socket");
                throw null;
            }
            ((bh) cVar3.CJ).CF.T().L(this.F, timeUnit);
            hVar.P(brVarR.D, str);
            hVar.B();
            bw bwVarF = hVar.F(false);
            bwVarF.getClass();
            bwVarF.B = brVarR;
            bx bxVarB = bwVarF.B();
            int i = bxVarB.CJ;
            hVar.N(bxVarB);
            brVarR = null;
            if (i == 200) {
                break;
            }
            if (i != 407) {
                p99.d.B7(z7.d.R("Unexpected response code for CONNECT: ", i));
                return null;
            }
            brVarR = c1Var.B.H.R(c1Var, bxVarB);
            if (brVarR == null) {
                p99.d.B7("Failed to authenticate with proxy");
                return null;
            }
            strB = bxVarB.CL.B("Connection");
            if (strB == null) {
                strB = null;
            }
        } while (!"close".equalsIgnoreCase(strB));
        if (brVarR == null) {
            return new w(this, null, null, 6);
        }
        Socket socket = this.X;
        if (socket != null) {
            q21.l.F(socket);
        }
        int i24 = this.Q + 1;
        if (i24 < 21) {
            b8 b8Var = this.L.CK;
            q qVar = this.L;
            c1 c1Var2 = this.N;
            b8Var.K(qVar, c1Var2.D, c1Var2.C, null);
            return new w(this, N(this, null, i24, brVarR, 0, false, null, 57), null, 4);
        }
        ProtocolException protocolException = new ProtocolException("Too many tunnel connections attempted: 21");
        b8 b8Var2 = this.L.CK;
        q qVar2 = this.L;
        c1 c1Var3 = this.N;
        b8Var2.L(qVar2, c1Var3.D, c1Var3.C, protocolException);
        this.C.getClass();
        return new w(this, null, protocolException, 2);
    }

    public final d P(List list, SSLSocket sSLSocket) {
        String[] strArr;
        String[] strArr2;
        int i = this.S;
        int size = list.size();
        for (int i24 = i + 1; i24 < size; i24++) {
            q20.t tVar = (q20.t) list.get(i24);
            if (tVar.B && (((strArr = tVar.F) == null || q21.j.H(strArr, sSLSocket.getEnabledProtocols(), p55.d.CF)) && ((strArr2 = tVar.D) == null || q21.j.H(strArr2, sSLSocket.getEnabledCipherSuites(), q20.r.D)))) {
                return N(this, null, 0, null, i24, i != -1, null, 39);
            }
        }
        return null;
    }

    public final d Q(List list, SSLSocket sSLSocket, SSLException sSLException) throws EchUntrustedException {
        if (this.V != null) {
            return null;
        }
        q32.g gVar = q32.g.B;
        q26.b bVarH = q32.g.B.H(sSLException);
        if (bVarH != null) {
            HostnameVerifier hostnameVerifier = this.N.B.F;
            hostnameVerifier.getClass();
            if (!hostnameVerifier.verify(bVarH.B, sSLSocket.getSession())) {
                throw new EchUntrustedException(ss.P(new StringBuilder("public_name '"), bVarH.B, "' not verified"), sSLException);
            }
            c1 c1Var = this.N;
            return N(this, new c1(c1Var.B, c1Var.C, c1Var.D, bVarH.C), 0, null, 0, false, bVarH, 30);
        }
        if (!this.K) {
            return null;
        }
        if (((sSLException instanceof SSLHandshakeException) && (sSLException.getCause() instanceof CertificateException)) || (sSLException instanceof SSLPeerUnverifiedException)) {
            return null;
        }
        return P(list, sSLSocket);
    }

    public final d R(List list, SSLSocket sSLSocket) throws UnknownServiceException {
        if (this.S != -1) {
            return this;
        }
        d dVarP = P(list, sSLSocket);
        if (dVarP != null) {
            return dVarP;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.T);
        sb.append(", modes=");
        sb.append(list);
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        enabledProtocols.getClass();
        String string = Arrays.toString(enabledProtocols);
        string.getClass();
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    @Override // q24.x, q27.f
    public final void cancel() {
        this.W = true;
        Socket socket = this.X;
        if (socket != null) {
            q21.l.F(socket);
        }
    }

    @Override // q24.x
    public final boolean isReady() {
        return this.B1 != null;
    }
}
