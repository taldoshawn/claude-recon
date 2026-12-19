package o23;

import com.google.android.libraries.places.internal.zzbii;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.URI;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes7.dex */
final class bt2 implements x1, br0, bv4, wm {
    private static final Map BP;
    private static final Logger BQ;
    static final boolean BR;
    private Socket B;
    private int B0;
    private bt0 B1;
    private pf B2;
    private v1 B3;
    private boolean B4;
    private boolean B5;
    private boolean B6;
    private final SocketFactory B7;
    private SSLSocketFactory B8;
    private HostnameVerifier B9;
    private Socket BB;
    private int BC;
    private final Deque BD;
    private final bw0 BF;
    private final Runnable BG;
    private final int BH;
    private final bp8 BJ;
    private final Map BK;
    private final b26 BL;
    final r2 BM;
    int BN;
    private SSLSession C;
    private final InetSocketAddress D;
    private final String F;
    private final String G;
    private final Random H;
    private final o50.b4 J;
    private final int K;
    private final c02 L;
    private b99 M;
    private br1 N;
    private bv6 P;
    private final Object Q;
    private final rj R;
    private int S;
    private final Map T;
    private final Executor V;
    private final bm7 W;
    private final ScheduledExecutorService X;
    private final int Z;

    static {
        EnumMap enumMap = new EnumMap(bx5.class);
        bx5 bx5Var = bx5.NO_ERROR;
        v1 v1Var = v1.P;
        enumMap.put(bx5Var, v1Var.G("No error: A GRPC status of OK should have been sent"));
        enumMap.put(bx5.PROTOCOL_ERROR, v1Var.G("Protocol error"));
        enumMap.put(bx5.INTERNAL_ERROR, v1Var.G("Internal error"));
        enumMap.put(bx5.FLOW_CONTROL_ERROR, v1Var.G("Flow control error"));
        enumMap.put(bx5.STREAM_CLOSED, v1Var.G("Stream closed"));
        enumMap.put(bx5.FRAME_TOO_LARGE, v1Var.G("Frame too large"));
        enumMap.put(bx5.REFUSED_STREAM, v1.Q.G("Refused stream"));
        enumMap.put(bx5.CANCEL, v1.H.G("Cancelled"));
        enumMap.put(bx5.COMPRESSION_ERROR, v1Var.G("Compression error"));
        enumMap.put(bx5.CONNECT_ERROR, v1Var.G("Connect error"));
        enumMap.put(bx5.ENHANCE_YOUR_CALM, v1.M.G("Enhance your calm"));
        enumMap.put(bx5.INADEQUATE_SECURITY, v1.L.G("Inadequate security"));
        BP = Collections.unmodifiableMap(enumMap);
        BQ = Logger.getLogger(bt2.class.getName());
        sn snVar = b21.D;
        BR = rg.C("GRPC_ENABLE_PER_RPC_AUTHORITY_CHECK", false);
        try {
            Class.forName("javax.net.ssl.X509ExtendedTrustManager").getMethod("checkServerTrusted", X509Certificate[].class, String.class, Socket.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    public bt2(br8 br8Var, InetSocketAddress inetSocketAddress, String str, String str2, pf pfVar, r2 r2Var, Runnable runnable, pp ppVar) {
        o50.b4 b4Var = b21.W;
        bz7 bz7Var = new bz7();
        this.H = new Random();
        Object obj = new Object();
        this.Q = obj;
        this.T = new HashMap();
        this.BC = 0;
        this.BD = new LinkedList();
        this.BK = new bt1(null);
        this.BL = new bs3(this);
        this.BN = 30000;
        l58.m.V(inetSocketAddress, "address");
        this.D = inetSocketAddress;
        this.F = str;
        this.Z = 4194304;
        this.K = 65535;
        Executor executor = br8Var.CG;
        l58.m.V(executor, "executor");
        this.V = executor;
        this.W = new bm7(br8Var.CG);
        ScheduledExecutorService scheduledExecutorService = br8Var.CJ;
        l58.m.V(scheduledExecutorService, "scheduledExecutorService");
        this.X = scheduledExecutorService;
        this.S = 3;
        this.B7 = SocketFactory.getDefault();
        this.B8 = br8Var.CL;
        this.B9 = bw5.B;
        bw0 bw0Var = br8Var.CM;
        l58.m.V(bw0Var, "connectionSpec");
        this.BF = bw0Var;
        l58.m.V(b4Var, "stopwatchFactory");
        this.J = b4Var;
        this.L = bz7Var;
        StringBuilder sb = new StringBuilder();
        if (str2 != null) {
            sb.append(str2);
            sb.append(' ');
        }
        sb.append("grpc-java-okhttp/1.86.0-SNAPSHOT");
        this.G = sb.toString();
        this.BM = r2Var;
        l58.m.V(runnable, "tooManyPingsRunnable");
        this.BG = runnable;
        this.BH = Integer.MAX_VALUE;
        this.BJ = br8Var.CK.B();
        this.R = rj.B(bt2.class, inetSocketAddress.toString());
        pc pcVarC = pf.C();
        pcVarC.B(b13.C, pfVar);
        this.B2 = pcVarC.D();
        synchronized (obj) {
            new bs5(this);
        }
    }

    private final void BF(bs2 bs2Var) {
        l58.m.B3(bs2Var.BH().BP() == -1, "StreamId already assigned");
        this.T.put(Integer.valueOf(this.S), bs2Var);
        BM(bs2Var);
        bs2Var.BH().BK(this.S);
        if (bs2Var.BJ() == sv.UNARY || bs2Var.BJ() == sv.SERVER_STREAMING) {
            bs2Var.B5();
        } else {
            this.N.H();
        }
        int i = this.S;
        if (i < 2147483645) {
            this.S = i + 2;
        } else {
            this.S = Integer.MAX_VALUE;
            C2(Integer.MAX_VALUE, bx5.NO_ERROR, v1.Q.G("Stream ids exhausted"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: BG, reason: merged with bridge method [inline-methods] */
    public final boolean BZ() {
        boolean z = false;
        while (true) {
            Deque deque = this.BD;
            if (deque.isEmpty() || this.T.size() >= this.BC) {
                break;
            }
            BF((bs2) deque.poll());
            z = true;
        }
        return z;
    }

    private static String BH(q41.bq bqVar) throws EOFException {
        long j;
        q41.l lVar = new q41.l();
        do {
            long jCC = bqVar.CC(lVar, 1L);
            j = lVar.CG;
            if (jCC == -1) {
                throw new EOFException("\\n not found: ".concat(String.valueOf(lVar.DM(j).M())));
            }
        } while (lVar.BC(j - 1) != 10);
        return lVar.C5(Long.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: BJ, reason: merged with bridge method [inline-methods] */
    public final void C2(int i, bx5 bx5Var, v1 v1Var) {
        synchronized (this.Q) {
            try {
                if (this.B3 == null) {
                    this.B3 = v1Var;
                    this.M.B(v1Var, new b12(bx5Var == null ? b19.CH : b19.B(bx5Var.CF)));
                }
                if (bx5Var != null && !this.B4) {
                    this.B4 = true;
                    this.N.D8(0, bx5Var, new byte[0]);
                }
                Iterator it = this.T.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() > i) {
                        it.remove();
                        ((bs2) entry.getValue()).BH().B5(v1Var, wk.REFUSED, false, new sr());
                        BL((bs2) entry.getValue());
                    }
                }
                Deque<bs2> deque = this.BD;
                for (bs2 bs2Var : deque) {
                    bs2Var.BH().B5(v1Var, wk.MISCARRIED, true, new sr());
                    BL(bs2Var);
                }
                deque.clear();
                BK();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void BK() {
        if (this.B3 == null || !this.T.isEmpty() || !this.BD.isEmpty() || this.B5) {
            return;
        }
        this.B5 = true;
        if (!this.B4) {
            this.B4 = true;
            this.N.D8(0, bx5.NO_ERROR, new byte[0]);
        }
        this.N.close();
    }

    private final void BL(bs2 bs2Var) {
        if (this.B6 && this.BD.isEmpty() && this.T.isEmpty()) {
            this.B6 = false;
        }
        if (bs2Var.B2()) {
            this.BL.B(bs2Var, false);
        }
    }

    private final void BM(bs2 bs2Var) {
        if (!this.B6) {
            this.B6 = true;
        }
        if (bs2Var.B2()) {
            this.BL.B(bs2Var, true);
        }
    }

    public static v1 BX(bx5 bx5Var) {
        v1 v1Var = (v1) BP.get(bx5Var);
        if (v1Var != null) {
            return v1Var;
        }
        int i = bx5Var.CF;
        v1 v1Var2 = v1.J;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
        sb.append("Unknown http2 error code: ");
        sb.append(i);
        return v1Var2.G(sb.toString());
    }

    @Override // o23.bb0
    public final Runnable B(b99 b99Var) {
        l58.m.V(b99Var, "listener");
        this.M = b99Var;
        bq9 bq9VarB = bq9.B(this.W, this, y3.c.INVALID_OWNERSHIP);
        bq7 bq7Var = new bq7(bq9VarB, this.L.B(new q41.bh(bq9VarB), true));
        synchronized (this.Q) {
            br1 br1Var = new br1(this, bq7Var);
            this.N = br1Var;
            this.P = new bv6(this, br1Var);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        CyclicBarrier cyclicBarrier = new CyclicBarrier(2);
        this.W.execute(new bs7(this, countDownLatch, cyclicBarrier, bq9VarB, countDownLatch2));
        this.V.execute(new bs8(this, cyclicBarrier, countDownLatch2));
        try {
            synchronized (this.Q) {
                this.N.G();
                c01 c01Var = new c01();
                c01Var.B(7, 0, this.K);
                this.N.GG(c01Var);
            }
            countDownLatch.countDown();
            this.W.execute(new bs9(this));
            return null;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    public final /* synthetic */ void B0(pf pfVar) {
        this.B2 = pfVar;
    }

    public final /* synthetic */ v1 B1() {
        return this.B3;
    }

    public final /* synthetic */ b25 B2() {
        return null;
    }

    public final /* synthetic */ SocketFactory B3() {
        return this.B7;
    }

    public final /* synthetic */ SSLSocketFactory B4() {
        return this.B8;
    }

    public final /* synthetic */ HostnameVerifier B5() {
        return this.B9;
    }

    public final /* synthetic */ void B6(Socket socket) {
        this.BB = socket;
    }

    public final /* synthetic */ void B7(int i) {
        this.BC = i;
    }

    public final /* synthetic */ Deque B8() {
        return this.BD;
    }

    public final /* synthetic */ bw0 B9() {
        return this.BF;
    }

    public final /* synthetic */ b52 BB() {
        return null;
    }

    public final /* synthetic */ Runnable BC() {
        return this.BG;
    }

    public final /* synthetic */ int BD() {
        return this.BH;
    }

    public final boolean BN() {
        return this.B8 == null;
    }

    public final void BP(bs2 bs2Var, String str) {
        v1 v1VarG;
        v1 v1Var;
        v1 v1Var2 = this.B3;
        if (v1Var2 != null) {
            bs2Var.BH().B5(v1Var2, wk.MISCARRIED, true, new sr());
            return;
        }
        if ((this.BB instanceof SSLSocket) && !str.equals(this.F)) {
            Map map = this.BK;
            if (map.containsKey(str)) {
                v1Var = (v1) map.get(str);
            } else {
                if (this.B9.verify(str, ((SSLSocket) this.BB).getSession())) {
                    v1VarG = v1.G;
                } else {
                    v1VarG = v1.Q.G("HostNameVerifier verification failed for authority '" + str + "'");
                }
                if (!v1VarG.M() && !BR) {
                    BQ.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport", "verifyAuthority", d54.ss.N("HostNameVerifier verification failed for authority '", str, "'. This will be an error in the future."));
                }
                if (v1VarG.M()) {
                    v1VarG = v1.Q.G("Could not verify authority '" + str + "' for the rpc with no X509TrustManager available");
                }
                map.put(str, v1VarG);
                v1Var = v1VarG;
            }
            if (!v1Var.M() && BR) {
                bs2Var.BH().B5(v1Var, wk.PROCESSED, true, new sr());
                return;
            }
        }
        if (this.T.size() < this.BC) {
            BF(bs2Var);
        } else {
            this.BD.add(bs2Var);
            BM(bs2Var);
        }
    }

    public final void BQ(bs2 bs2Var) {
        this.BD.remove(bs2Var);
        BL(bs2Var);
    }

    public final String BR() {
        String str = this.F;
        URI uriC = b21.C(str);
        return uriC.getHost() != null ? uriC.getHost() : str;
    }

    public final int BS() {
        URI uriC = b21.C(this.F);
        return uriC.getPort() != -1 ? uriC.getPort() : this.D.getPort();
    }

    public final void BT(int i, v1 v1Var, wk wkVar, boolean z, bx5 bx5Var, sr srVar) {
        synchronized (this.Q) {
            try {
                bs2 bs2Var = (bs2) this.T.remove(Integer.valueOf(i));
                if (bs2Var != null) {
                    if (bx5Var != null) {
                        this.N.B3(i, bx5.CANCEL);
                    }
                    if (v1Var != null) {
                        bs1 bs1VarBH = bs2Var.BH();
                        if (srVar == null) {
                            srVar = new sr();
                        }
                        bs1VarBH.B5(v1Var, wkVar, z, srVar);
                    }
                    if (!BZ()) {
                        BK();
                    }
                    BL(bs2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean BV(int i) {
        boolean z;
        synchronized (this.Q) {
            z = false;
            if (i < this.S && (i & 1) == 1) {
                z = true;
            }
        }
        return z;
    }

    public final bs2 BW(int i) {
        bs2 bs2Var;
        synchronized (this.Q) {
            bs2Var = (bs2) this.T.get(Integer.valueOf(i));
        }
        return bs2Var;
    }

    @Override // o23.rp
    public final rj C() {
        return this.R;
    }

    public final Socket C0(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) throws zzbii {
        Socket socketCreateSocket;
        int i;
        String strSubstring;
        try {
            InetAddress address = inetSocketAddress2.getAddress();
            SocketFactory socketFactory = this.B7;
            socketCreateSocket = address != null ? socketFactory.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort()) : socketFactory.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            try {
                socketCreateSocket.setTcpNoDelay(true);
                socketCreateSocket.setSoTimeout(this.BN);
                q42.l lVar = new q42.l(socketCreateSocket);
                InputStream inputStream = socketCreateSocket.getInputStream();
                inputStream.getClass();
                q41.d dVar = new q41.d(lVar, new q41.b5(inputStream, lVar));
                q42.l lVar2 = new q42.l(socketCreateSocket);
                OutputStream outputStream = socketCreateSocket.getOutputStream();
                outputStream.getClass();
                q41.bh bhVar = new q41.bh(new q41.c(lVar2, new q41.bc_(outputStream, lVar2)));
                c03 c03Var = new c03();
                c03Var.B("https");
                c03Var.C(inetSocketAddress.getHostName());
                c03Var.D(inetSocketAddress.getPort());
                c04 c04VarG = c03Var.G();
                c05 c05Var = new c05();
                c05Var.B(c04VarG);
                String strB = c04VarG.B();
                int iC = c04VarG.C();
                StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 1 + String.valueOf(iC).length());
                sb.append(strB);
                sb.append(':');
                sb.append(iC);
                c05Var.C("Host", sb.toString());
                c05Var.C("User-Agent", this.G);
                if (str != null && str2 != null) {
                    try {
                        StringBuilder sb2 = new StringBuilder(str.length() + 1 + str2.length());
                        sb2.append(str);
                        sb2.append(':');
                        sb2.append(str2);
                        byte[] bytes = sb2.toString().getBytes("ISO-8859-1");
                        String strC = q41.b.C(Arrays.copyOf(bytes, bytes.length), true, q41.b.B);
                        StringBuilder sb3 = new StringBuilder(strC.length() + 6);
                        sb3.append("Basic ");
                        sb3.append(strC);
                        c05Var.C("Proxy-Authorization", sb3.toString());
                    } catch (UnsupportedEncodingException unused) {
                        throw new AssertionError();
                    }
                }
                c06 c06VarD = c05Var.D();
                c04 c04VarB = c06VarD.B();
                Locale locale = Locale.US;
                bhVar.CF("CONNECT " + c04VarB.B() + ":" + c04VarB.C() + " HTTP/1.1");
                bhVar.CF("\r\n");
                int iB = c06VarD.C().B();
                for (int i24 = 0; i24 < iB; i24++) {
                    bhVar.CF(c06VarD.C().C(i24));
                    bhVar.CF(": ");
                    bhVar.CF(c06VarD.C().D(i24));
                    bhVar.CF("\r\n");
                }
                bhVar.CF("\r\n");
                bhVar.flush();
                String strBH = BH(dVar);
                if (strBH.startsWith("HTTP/1.")) {
                    i = 9;
                    if (strBH.length() < 9 || strBH.charAt(8) != ' ') {
                        throw new ProtocolException("Unexpected status line: ".concat(strBH));
                    }
                    int iCharAt = strBH.charAt(7) - '0';
                    if (iCharAt != 0 && iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: ".concat(strBH));
                    }
                    bx2 bx2Var = bx2.HTTP_1_0;
                } else {
                    if (!strBH.startsWith("ICY ")) {
                        throw new ProtocolException("Unexpected status line: ".concat(strBH));
                    }
                    bx2 bx2Var2 = bx2.HTTP_1_0;
                    i = 4;
                }
                int i39 = i + 3;
                if (strBH.length() < i39) {
                    throw new ProtocolException("Unexpected status line: ".concat(strBH));
                }
                try {
                    int i100 = Integer.parseInt(strBH.substring(i, i39));
                    if (strBH.length() <= i39) {
                        strSubstring = "";
                    } else {
                        if (strBH.charAt(i39) != ' ') {
                            throw new ProtocolException("Unexpected status line: ".concat(strBH));
                        }
                        strSubstring = strBH.substring(i + 4);
                    }
                    while (!BH(dVar).equals("")) {
                    }
                    if (i100 >= 200 && i100 < 300) {
                        socketCreateSocket.setSoTimeout(0);
                        return socketCreateSocket;
                    }
                    q41.l lVar3 = new q41.l();
                    try {
                        socketCreateSocket.shutdownOutput();
                        dVar.CC(lVar3, 1024L);
                    } catch (IOException e) {
                        String string = e.toString();
                        StringBuilder sb4 = new StringBuilder(String.valueOf(string).length() + 21);
                        sb4.append("Unable to read body: ");
                        sb4.append(string);
                        lVar3.G4(sb4.toString());
                    }
                    try {
                        socketCreateSocket.close();
                    } catch (IOException unused2) {
                    }
                    Locale locale2 = Locale.US;
                    throw new zzbii(v1.Q.G("Response returned from proxy was not successful (expected 2xx, got " + i100 + " " + strSubstring + "). Response body:\n" + lVar3.GC()), null);
                } catch (NumberFormatException unused3) {
                    throw new ProtocolException("Unexpected status line: ".concat(strBH));
                }
            } catch (IOException e14) {
                e = e14;
                if (socketCreateSocket != null) {
                    b21.K(socketCreateSocket);
                }
                throw new zzbii(v1.Q.G("Failed trying to connect with proxy").F(e), null);
            }
        } catch (IOException e97) {
            e = e97;
            socketCreateSocket = null;
        }
    }

    public final /* synthetic */ void C1(bx5 bx5Var, String str) {
        C2(0, bx5Var, BX(bx5Var).H(str));
    }

    public final /* synthetic */ Socket C4() {
        return this.B;
    }

    public final /* synthetic */ void C5(Socket socket) {
        this.B = socket;
    }

    public final /* synthetic */ SSLSession C6() {
        return this.C;
    }

    public final /* synthetic */ void C7(SSLSession sSLSession) {
        this.C = sSLSession;
    }

    public final /* synthetic */ InetSocketAddress C8() {
        return this.D;
    }

    @Override // o23.bv4
    public final bv3[] D() {
        bv3[] bv3VarArr;
        synchronized (this.Q) {
            try {
                Map map = this.T;
                bv3VarArr = new bv3[map.size()];
                Iterator it = map.values().iterator();
                int i = 0;
                while (it.hasNext()) {
                    bv3VarArr[i] = ((bs2) it.next()).BH().BQ();
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bv3VarArr;
    }

    @Override // o23.wm
    public final /* bridge */ /* synthetic */ wj F(sz szVar, sr srVar, pl plVar, q1[] q1VarArr) {
        bs2 bs2Var;
        l58.m.V(szVar, "method");
        l58.m.V(srVar, "headers");
        bn8 bn8VarB = bn8.B(q1VarArr, this.B2, srVar);
        Object obj = this.Q;
        synchronized (obj) {
            bs2Var = new bs2(szVar, srVar, this.N, this, this.P, obj, this.Z, this.K, this.F, this.G, bn8VarB, this.BJ, plVar, false);
        }
        return bs2Var;
    }

    @Override // o23.bb0
    public final void G(v1 v1Var) {
        synchronized (this.Q) {
            try {
                if (this.B3 != null) {
                    return;
                }
                this.B3 = v1Var;
                this.M.B(v1Var, bn7.SUBCHANNEL_SHUTDOWN);
                BK();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o23.x1
    public final pf H() {
        return this.B2;
    }

    @Override // o23.br0
    public final void J(Throwable th) {
        l58.m.V(th, "failureCause");
        C2(0, bx5.INTERNAL_ERROR, v1.Q.F(th));
    }

    public final /* synthetic */ int K() {
        return this.K;
    }

    public final /* synthetic */ c02 L() {
        return this.L;
    }

    public final /* synthetic */ b99 M() {
        return this.M;
    }

    public final /* synthetic */ br1 N() {
        return this.N;
    }

    public final /* synthetic */ bv6 P() {
        return this.P;
    }

    public final /* synthetic */ Object Q() {
        return this.Q;
    }

    public final /* synthetic */ Map R() {
        return this.T;
    }

    public final /* synthetic */ Executor S() {
        return this.V;
    }

    public final /* synthetic */ int T() {
        return this.B0;
    }

    public final /* synthetic */ void V(int i) {
        this.B0 = i;
    }

    public final /* synthetic */ bt0 W() {
        return this.B1;
    }

    public final /* synthetic */ void X(bt0 bt0Var) {
        this.B1 = bt0Var;
    }

    public final /* synthetic */ pf Z() {
        return this.B2;
    }

    public final String toString() {
        b06.f fVarBQ = l51.h.BQ(this);
        fVarBQ.Q("logId", this.R.D());
        fVarBQ.S("address", this.D);
        return fVarBQ.toString();
    }
}
