package q27;

import d54.r3;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import m90.jm;
import m90.kq;
import o64.m;
import okhttp3.OkHttpClient;
import okhttp3.internal.http2.ConnectionShutdownException;
import p52.b2;
import p52.b9;
import p52.v;
import p70.q;
import q20.b4;
import q20.b8;
import q20.bb;
import q20.bc_;
import q20.bd;
import q20.bf;
import q20.bg;
import q20.bh;
import q20.bj;
import q20.bq;
import q20.br;
import q20.bv;
import q20.bw;
import q20.bx;
import q20.c1;
import q20.n;
import q20.w;
import q20.z;
import q21.l;
import q24.r;
import q24.s;
import q24.t;
import q41.b3;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements bh {
    public static final c C = new c(0);
    public final /* synthetic */ byte B;

    public /* synthetic */ c(byte b) {
        this.B = b;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0143  */
    /* JADX WARN: Code duplicated, block: B:101:0x0158  */
    /* JADX WARN: Code duplicated, block: B:104:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x011e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0126  */
    /* JADX WARN: Code duplicated, block: B:92:0x012d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0140  */
    public static br B(bx bxVar, r3 r3Var, bg bgVar) throws ProtocolException {
        j jVar;
        String strB;
        br brVar;
        bd bdVar;
        bf bfVarC;
        bq bqVarB;
        int i;
        boolean z;
        bv bvVar;
        bx bxVar2;
        c1 c1Var = r3Var != null ? r3Var.J().D : null;
        int i24 = bxVar.CJ;
        br brVar2 = bxVar.CF;
        String str = brVar2.C;
        if (i24 == 307 || i24 == 308) {
            jVar = (j) bgVar;
            if (jVar.B.CF.K) {
                strB = bxVar.CL.B("Location");
                if (strB == null) {
                    strB = null;
                }
                brVar = bxVar.CF;
                if (strB != null) {
                    bf bfVar = brVar.B;
                    bfVar.getClass();
                    try {
                        bdVar = new bd();
                        bdVar.H(bfVar, strB);
                    } catch (IllegalArgumentException unused) {
                        bdVar = null;
                    }
                    bfVarC = bdVar != null ? bdVar.C() : null;
                    if (bfVarC != null && (q.H(bfVarC.B, brVar.B.B) || jVar.B.CF.L)) {
                        bqVarB = brVar.B();
                        if (jm.BC(str)) {
                            i = bxVar.CJ;
                            if (i == 303) {
                                z = !str.equals("PROPFIND");
                            } else if (i != 307 || i == 308 || str.equals("PROPFIND")) {
                                z = false;
                            } else {
                                z = true;
                                if (str.equals("QUERY")) {
                                    z = false;
                                }
                            }
                            if (z) {
                                bqVarB.D("GET", null);
                                bqVarB.F("Transfer-Encoding");
                                bqVarB.F("Content-Length");
                                bqVarB.F("Content-Type");
                            } else {
                                bqVarB.D(str, brVar.F);
                            }
                        }
                        if (!l.B(brVar.B, bfVarC)) {
                            bqVarB.F("Authorization");
                        }
                        bqVarB.B = bfVarC;
                        return new br(bqVarB);
                    }
                }
            }
        } else {
            if (i24 == 401) {
                return ((j) bgVar).L.R(c1Var, bxVar);
            }
            if (i24 == 421) {
                bv bvVar2 = brVar2.F;
                if ((bvVar2 == null || !bvVar2.D()) && r3Var != null && !q.H(((q24.j) r3Var.CH).C().M.L.F, ((g) r3Var.CJ).K().F().B.L.F)) {
                    r rVarJ = r3Var.J();
                    synchronized (rVarJ) {
                        rVarJ.P = true;
                    }
                    return bxVar.CF;
                }
            } else if (i24 == 503) {
                bx bxVar3 = bxVar.JZ;
                if ((bxVar3 == null || bxVar3.CJ != 503) && D(bxVar, Integer.MAX_VALUE) == 0) {
                    return bxVar.CF;
                }
            } else {
                if (i24 == 407) {
                    c1Var.getClass();
                    if (c1Var.C.type() == Proxy.Type.HTTP) {
                        return ((j) bgVar).T.R(c1Var, bxVar);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (i24 != 408) {
                    switch (i24) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            jVar = (j) bgVar;
                            if (jVar.B.CF.K) {
                                strB = bxVar.CL.B("Location");
                                if (strB == null) {
                                    strB = null;
                                }
                                brVar = bxVar.CF;
                                if (strB != null) {
                                    bf bfVar2 = brVar.B;
                                    bfVar2.getClass();
                                    bdVar = new bd();
                                    bdVar.H(bfVar2, strB);
                                    if (bdVar != null) {
                                    }
                                    if (bfVarC != null) {
                                        bqVarB = brVar.B();
                                        if (jm.BC(str)) {
                                            i = bxVar.CJ;
                                            if (i == 303) {
                                                z = !str.equals("PROPFIND");
                                            } else if (i != 307) {
                                                z = false;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                bqVarB.D("GET", null);
                                                bqVarB.F("Transfer-Encoding");
                                                bqVarB.F("Content-Length");
                                                bqVarB.F("Content-Type");
                                            } else {
                                                bqVarB.D(str, brVar.F);
                                            }
                                        }
                                        if (!l.B(brVar.B, bfVarC)) {
                                            bqVarB.F("Authorization");
                                        }
                                        bqVarB.B = bfVarC;
                                        return new br(bqVarB);
                                    }
                                }
                            }
                        default:
                            return null;
                    }
                } else if (((j) bgVar).W && (((bvVar = brVar2.F) == null || !bvVar.D()) && (((bxVar2 = bxVar.JZ) == null || bxVar2.CJ != 408) && D(bxVar, 0) <= 0))) {
                    return bxVar.CF;
                }
            }
        }
        return null;
    }

    public static boolean C(IOException iOException, q24.q qVar, bg bgVar, br brVar) {
        bv bvVar;
        boolean z = iOException instanceof ConnectionShutdownException;
        if (!((j) bgVar).W) {
            return false;
        }
        if ((!z && (((bvVar = brVar.F) != null && bvVar.D()) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException)) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || !z) {
                return false;
            }
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        r3 r3Var = qVar.K7;
        if (r3Var == null || !r3Var.CF) {
            return false;
        }
        q24.j jVar = qVar.CP;
        jVar.getClass();
        t tVarC = jVar.C();
        r3 r3Var2 = qVar.K7;
        return tVarC.B(r3Var2 != null ? r3Var2.J() : null);
    }

    public static int D(bx bxVar, int i) {
        String strB = bxVar.CL.B("Retry-After");
        if (strB == null) {
            strB = null;
        }
        if (strB == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (!patternCompile.matcher(strB).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strB);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:143:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:218:0x0480  */
    /* JADX WARN: Code duplicated, block: B:230:0x04d9 A[Catch: IOException -> 0x03ef, TryCatch #5 {IOException -> 0x03ef, blocks: (B:185:0x03d7, B:187:0x03e0, B:191:0x03f2, B:202:0x0445, B:206:0x045a, B:210:0x0466, B:211:0x046d, B:213:0x0470, B:216:0x0479, B:221:0x0485, B:223:0x04bc, B:225:0x04ca, B:228:0x04d3, B:235:0x04ec, B:239:0x04f9, B:240:0x051d, B:230:0x04d9, B:222:0x04a7, B:198:0x0416, B:200:0x041f, B:201:0x042c), top: B:257:0x03d7 }] */
    @Override // q20.bh
    public final bx intercept(bg bgVar) throws Throwable {
        boolean z;
        bx bxVarB;
        int i;
        boolean z8;
        bx bxVarB2;
        boolean z10;
        switch (this.B) {
            case 0:
                j jVar = (j) bgVar;
                r3 r3Var = jVar.F;
                r3Var.getClass();
                br brVar = jVar.G;
                bv bvVar = brVar.F;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jm.BC(brVar.C)) {
                    z = bvVar != null;
                }
                boolean zEqualsIgnoreCase = "upgrade".equalsIgnoreCase(brVar.D.B("Connection"));
                boolean z11 = true;
                bw bwVarB0 = null;
                try {
                    r3Var.BB(brVar);
                    try {
                        try {
                            if (z) {
                                if ("100-continue".equalsIgnoreCase(brVar.D.B("Expect"))) {
                                    try {
                                        ((g) r3Var.CJ).J();
                                        bwVarB0 = r3Var.B0(true);
                                        try {
                                            ((q24.q) r3Var.CG).CK.B8((q24.q) r3Var.CG);
                                            z11 = false;
                                        } catch (IOException e) {
                                            e = e;
                                            if ((e instanceof ConnectionShutdownException) || !r3Var.CF) {
                                                throw e;
                                            }
                                        }
                                    } catch (IOException e14) {
                                        ((q24.q) r3Var.CG).CK.B1((q24.q) r3Var.CG, e14);
                                        r3Var.B7(e14);
                                        throw e14;
                                    }
                                }
                                if (bwVarB0 == null) {
                                    bvVar.getClass();
                                    bv bvVar2 = brVar.F;
                                    bvVar2.getClass();
                                    long jB = bvVar2.B();
                                    ((q24.q) r3Var.CG).CK.B0((q24.q) r3Var.CG);
                                    q41.bh bhVar = new q41.bh(new q24.g(r3Var, ((g) r3Var.CJ).H(brVar, jB), jB, false));
                                    bvVar.F(bhVar);
                                    bhVar.close();
                                } else {
                                    ((q24.q) r3Var.CG).K(r3Var, true, false, false, false, null);
                                    if (!(r3Var.J().M != null)) {
                                        ((g) r3Var.CJ).K().D();
                                    }
                                }
                            } else {
                                ((q24.q) r3Var.CG).K(r3Var, true, false, false, false, null);
                            }
                            try {
                                ((g) r3Var.CJ).B();
                                e = null;
                                while (true) {
                                    if (i == 100 || (102 <= i && i < 200)) {
                                        bw bwVarB1 = r3Var.B0(false);
                                        bwVarB1.getClass();
                                        if (z11) {
                                            ((q24.q) r3Var.CG).CK.B8((q24.q) r3Var.CG);
                                        }
                                        bwVarB1.B = brVar;
                                        bwVarB1.G = r3Var.J().H;
                                        bwVarB1.P = jCurrentTimeMillis;
                                        bwVarB1.Q = System.currentTimeMillis();
                                        bxVarB = bwVarB1.B();
                                        i = bxVarB.CJ;
                                    }
                                }
                            } catch (IOException e97) {
                                ((q24.q) r3Var.CG).CK.B1((q24.q) r3Var.CG, e97);
                                r3Var.B7(e97);
                                throw e97;
                            }
                        } catch (IOException e100) {
                            e = e100;
                            if (e instanceof ConnectionShutdownException) {
                                throw e;
                            }
                            throw e;
                        }
                    } catch (IOException e101) {
                        e = e101;
                    }
                } catch (IOException e102) {
                    e = e102;
                }
                if (bwVarB0 == null) {
                    try {
                        bwVarB0 = r3Var.B0(false);
                        bwVarB0.getClass();
                        if (z11) {
                            ((q24.q) r3Var.CG).CK.B8((q24.q) r3Var.CG);
                            z11 = false;
                        }
                    } catch (IOException e103) {
                        if (e == null) {
                            throw e103;
                        }
                        l58.b.C(e, e103);
                        throw e;
                    }
                }
                bwVarB0.B = brVar;
                bwVarB0.G = r3Var.J().H;
                bwVarB0.P = jCurrentTimeMillis;
                bwVarB0.Q = System.currentTimeMillis();
                bxVarB = bwVarB0.B();
                i = bxVarB.CJ;
                ((q24.q) r3Var.CG).CK.B7((q24.q) r3Var.CG, bxVarB);
                boolean z12 = i == 101;
                if (z12) {
                    if (r3Var.J().M != null) {
                        throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
                    }
                }
                if (z12) {
                    String strB = bxVarB.CL.B("Connection");
                    if (strB == null) {
                        strB = null;
                    }
                    z8 = "upgrade".equalsIgnoreCase(strB);
                }
                if (zEqualsIgnoreCase && z8) {
                    bw bwVarJ = bxVarB.J();
                    bwVarJ.J = new q21.f(bxVarB.CM.F(), bxVarB.CM.B());
                    bwVarJ.K = r3Var.B9();
                    bxVarB2 = bwVarJ.B();
                } else {
                    k kVarW = r3Var.W(bxVarB);
                    bw bwVarJ2 = bxVarB.J();
                    bwVarJ2.J = kVarW;
                    bwVarJ2.S = new b();
                    bxVarB2 = bwVarJ2.B();
                }
                if ("close".equalsIgnoreCase(bxVarB2.CF.D.B("Connection"))) {
                    ((g) r3Var.CJ).K().D();
                } else {
                    String strB2 = bxVarB2.CL.B("Connection");
                    if (strB2 == null) {
                        strB2 = null;
                    }
                    if ("close".equalsIgnoreCase(strB2)) {
                        ((g) r3Var.CJ).K().D();
                    }
                }
                if ((i != 204 && i != 205) || bxVarB2.CM.B() <= 0) {
                    return bxVarB2;
                }
                throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + bxVarB2.CM.B());
            case 1:
                j jVar2 = (j) bgVar;
                z zVar = jVar2.P;
                br brVar2 = jVar2.G;
                bq bqVarB = brVar2.B();
                bf bfVar = brVar2.B;
                bc_ bc_Var = brVar2.D;
                bv bvVar3 = brVar2.F;
                if (bvVar3 != null) {
                    bj bjVarC = bvVar3.C();
                    if (bjVarC != null) {
                        bqVarB.C("Content-Type", bjVarC.B);
                    }
                    long jB2 = bvVar3.B();
                    if (jB2 != -1) {
                        bqVarB.C("Content-Length", String.valueOf(jB2));
                        bqVarB.F("Transfer-Encoding");
                    } else {
                        bqVarB.C("Transfer-Encoding", "chunked");
                        bqVarB.F("Content-Length");
                    }
                }
                if (bc_Var.B("Host") == null) {
                    bqVarB.C("Host", l.M(bfVar, false));
                }
                if (bc_Var.B("Connection") == null) {
                    bqVarB.C("Connection", "Keep-Alive");
                }
                boolean z13 = false;
                if (bc_Var.B("Accept-Encoding") == null && bc_Var.B("Range") == null) {
                    bqVarB.C("Accept-Encoding", "gzip");
                    z13 = true;
                }
                List listJ = zVar.J(bfVar);
                if (!listJ.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    int i24 = 0;
                    for (Object obj : listJ) {
                        int i39 = i24 + 1;
                        if (i24 < 0) {
                            v.B3();
                            throw null;
                        }
                        w wVar = (w) obj;
                        if (i24 > 0) {
                            sb.append("; ");
                        }
                        sb.append(wVar.B);
                        sb.append('=');
                        sb.append(wVar.C);
                        i24 = i39;
                    }
                    bqVarB.C("Cookie", sb.toString());
                }
                if (bc_Var.B("User-Agent") == null) {
                    bqVarB.C("User-Agent", "okhttp/5.5.1");
                }
                br brVar3 = new br(bqVarB);
                bx bxVarC = jVar2.C(brVar3);
                bc_ bc_Var2 = bxVarC.CL;
                bf bfVar2 = brVar3.B;
                int i100 = h.B;
                if (zVar != z.JT) {
                    Pattern pattern = w.N;
                    List listB8 = kq.B8(bfVar2, bc_Var2);
                    if (!listB8.isEmpty()) {
                        zVar.S(bfVar2, listB8);
                    }
                }
                bw bwVarJ3 = bxVarC.J();
                bwVarJ3.B = brVar3;
                if (z13) {
                    String strB3 = bc_Var2.B("Content-Encoding");
                    if (strB3 == null) {
                        strB3 = null;
                    }
                    if ("gzip".equalsIgnoreCase(strB3) && h.B(bxVarC)) {
                        b3 b3Var = new b3(bxVarC.CM.GR());
                        bb bbVarF = q21.g.F(bc_Var2);
                        bbVarF.F("Content-Encoding");
                        bbVarF.F("Content-Length");
                        bwVarJ3.H = q21.g.F(q21.g.C(bbVarF));
                        String strB4 = bc_Var2.B("Content-Type");
                        if (strB4 == null) {
                            strB4 = null;
                        }
                        bwVarJ3.J = new k(strB4, -1L, new q41.bj(b3Var));
                    }
                }
                return bwVarJ3.B();
            default:
                j jVar3 = (j) bgVar;
                br brVarB = jVar3.G;
                q24.q qVar = jVar3.B;
                List listD0 = b9.CF;
                int i101 = 0;
                bx bxVarB3 = null;
                while (true) {
                    boolean z14 = true;
                    while (true) {
                        if (qVar.K0 != null) {
                            p99.d.Q("Check failed.");
                            return null;
                        }
                        synchronized (qVar) {
                            try {
                                try {
                                    if (qVar.K2) {
                                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                    }
                                    if (qVar.K1 || qVar.K4 || qVar.K3) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    if (z14) {
                                        OkHttpClient okHttpClient = qVar.CF;
                                        q23.f fVar = okHttpClient.B9;
                                        s sVar = jVar3.N.B;
                                        int i102 = jVar3.J;
                                        int i103 = jVar3.K;
                                        int i104 = jVar3.H;
                                        int i105 = okHttpClient.B5;
                                        boolean z15 = jVar3.W;
                                        boolean z16 = okHttpClient.H;
                                        bf bfVar3 = brVarB.B;
                                        SSLSocketFactory sSLSocketFactory = null;
                                        HostnameVerifier hostnameVerifier = null;
                                        n nVar = null;
                                        if (bfVar3.H()) {
                                            sSLSocketFactory = jVar3.Z;
                                            hostnameVerifier = jVar3.R;
                                            nVar = jVar3.M;
                                        }
                                        String str = bfVar3.F;
                                        int i106 = bfVar3.G;
                                        b4 b4Var = jVar3.Q;
                                        SocketFactory socketFactory = jVar3.X;
                                        q20.c cVar = jVar3.T;
                                        Proxy proxy = jVar3.S;
                                        OkHttpClient okHttpClient2 = jVar3.B.CF;
                                        t tVar = new t(fVar, sVar, i102, i103, i104, i102, i105, z15, z16, new q20.b(str, i106, b4Var, socketFactory, sSLSocketFactory, hostnameVerifier, nVar, cVar, proxy, okHttpClient2.W, okHttpClient2.V, jVar3.V), qVar.CF.B8, qVar, brVarB);
                                        OkHttpClient okHttpClient3 = qVar.CF;
                                        qVar.CP = okHttpClient3.H ? new f69.c(tVar, okHttpClient3.B9) : new m((Object) tVar, (byte) 14);
                                    }
                                    try {
                                        if (qVar.K6) {
                                            throw new IOException("Canceled");
                                        }
                                        try {
                                        } catch (IOException e104) {
                                            boolean zC = C(e104, qVar, bgVar, brVarB);
                                            qVar.CK.B9(qVar, e104, zC);
                                            if (!zC) {
                                                byte[] bArr = q21.j.B;
                                                Iterator it = listD0.iterator();
                                                while (it.hasNext()) {
                                                    l58.b.C(e104, (Exception) it.next());
                                                }
                                                throw e104;
                                            }
                                            listD0 = b2.D0(listD0, e104);
                                            qVar.G(true);
                                            z14 = false;
                                        }
                                        break;
                                    } catch (Throwable th) {
                                        th = th;
                                        z10 = true;
                                    }
                                    qVar.G(z10);
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            throw th;
                        }
                    }
                    bw bwVarJ4 = jVar3.C(brVarB).J();
                    bwVarJ4.B = brVarB;
                    bwVarJ4.N = bxVarB3 != null ? q21.g.K(bxVarB3) : null;
                    bxVarB3 = bwVarJ4.B();
                    brVarB = B(bxVarB3, qVar.K0, bgVar);
                    try {
                        if (brVarB == null) {
                            qVar.CK.V(qVar, bxVarB3, null);
                        } else {
                            bv bvVar4 = brVarB.F;
                            if (bvVar4 == null || !bvVar4.D()) {
                                q21.j.C(bxVarB3.CM);
                                i101++;
                                b8 b8Var = qVar.CK;
                                if (i101 > 20) {
                                    b8Var.V(qVar, bxVarB3, null);
                                    throw new ProtocolException("Too many follow-up requests: " + i101);
                                }
                                b8Var.V(qVar, bxVarB3, brVarB);
                                qVar.G(true);
                            } else {
                                qVar.CK.V(qVar, bxVarB3, null);
                            }
                        }
                        qVar.G(false);
                        return bxVarB3;
                    } catch (Throwable th4) {
                        th = th4;
                        z10 = false;
                    }
                }
                break;
        }
    }
}
