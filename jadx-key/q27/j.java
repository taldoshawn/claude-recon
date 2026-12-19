package q27;

import d54.r3;
import f62.bs;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import m90.l2;
import q20.b4;
import q20.bf;
import q20.bg;
import q20.bh;
import q20.br;
import q20.bx;
import q20.n;
import q20.s;
import q20.z;
import q21.l;
import q24.q;
import q24.t;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements bg {
    public final q B;
    public final X509TrustManager B0;
    public final l2 B1;
    public int B2;
    public final ArrayList C;
    public final int D;
    public final r3 F;
    public final br G;
    public final int H;
    public final int J;
    public final int K;
    public final q20.c L;
    public final n M;
    public final s N;
    public final z P;
    public final b4 Q;
    public final HostnameVerifier R;
    public final Proxy S;
    public final q20.c T;
    public final ProxySelector V;
    public final boolean W;
    public final SocketFactory X;
    public final SSLSocketFactory Z;

    public j(q qVar, List list, int i, r3 r3Var, br brVar, int i24, int i39, int i100, q20.c cVar, q20.h hVar, n nVar, s sVar, z zVar, b4 b4Var, HostnameVerifier hostnameVerifier, Proxy proxy, q20.c cVar2, ProxySelector proxySelector, boolean z, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager, l2 l2Var) {
        this.B = qVar;
        this.C = (ArrayList) list;
        this.D = i;
        this.F = r3Var;
        this.G = brVar;
        this.H = i24;
        this.J = i39;
        this.K = i100;
        this.L = cVar;
        this.M = nVar;
        this.N = sVar;
        this.P = zVar;
        this.Q = b4Var;
        this.R = hostnameVerifier;
        this.S = proxy;
        this.T = cVar2;
        this.V = proxySelector;
        this.W = z;
        this.X = socketFactory;
        this.Z = sSLSocketFactory;
        this.B0 = x509TrustManager;
        this.B1 = l2Var;
    }

    public static j B(j jVar, int i, r3 r3Var, br brVar, int i24, int i39, int i100, q20.c cVar, q20.h hVar, s sVar, z zVar, b4 b4Var, q20.c cVar2, ProxySelector proxySelector, SocketFactory socketFactory, int i101) {
        if ((i101 & 1) != 0) {
            i = jVar.D;
        }
        if ((i101 & 2) != 0) {
            r3Var = jVar.F;
        }
        if ((i101 & 4) != 0) {
            brVar = jVar.G;
        }
        if ((i101 & 8) != 0) {
            i24 = jVar.H;
        }
        if ((i101 & 16) != 0) {
            i39 = jVar.J;
        }
        if ((i101 & 32) != 0) {
            i100 = jVar.K;
        }
        if ((i101 & 64) != 0) {
            cVar = jVar.L;
        }
        if ((i101 & 128) != 0) {
            jVar.getClass();
            hVar = null;
        }
        n nVar = jVar.M;
        if ((i101 & 512) != 0) {
            sVar = jVar.N;
        }
        if ((i101 & 1024) != 0) {
            zVar = jVar.P;
        }
        if ((i101 & 2048) != 0) {
            b4Var = jVar.Q;
        }
        HostnameVerifier hostnameVerifier = jVar.R;
        Proxy proxy = (i101 & 8192) != 0 ? jVar.S : null;
        if ((i101 & 16384) != 0) {
            cVar2 = jVar.T;
        }
        if ((32768 & i101) != 0) {
            proxySelector = jVar.V;
        }
        boolean z = jVar.W;
        if ((i101 & 131072) != 0) {
            socketFactory = jVar.X;
        }
        return new j(jVar.B, jVar.C, i, r3Var, brVar, i24, i39, i100, cVar, hVar, nVar, sVar, zVar, b4Var, hostnameVerifier, proxy, cVar2, proxySelector, z, socketFactory, jVar.Z, jVar.B0, jVar.B1);
    }

    public final bx C(br brVar) {
        ArrayList arrayList = this.C;
        int size = arrayList.size();
        int i = this.D;
        if (i >= size) {
            p99.d.Q("Check failed.");
            return null;
        }
        this.B2++;
        r3 r3Var = this.F;
        if (r3Var != null) {
            t tVarC = ((q24.j) r3Var.CH).C();
            bf bfVar = brVar.B;
            bf bfVar2 = tVarC.M.L;
            if (bfVar.G != bfVar2.G || !p70.q.H(bfVar.F, bfVar2.F)) {
                bs.F(arrayList.get(i - 1), "network interceptor ", " must retain the same host and port");
                return null;
            }
            if (this.B2 != 1) {
                bs.F(arrayList.get(i - 1), "network interceptor ", " must call proceed() exactly once");
                return null;
            }
        }
        int i24 = i + 1;
        j jVarB = B(this, i24, null, brVar, 0, 0, 0, null, null, null, null, null, null, null, null, 2097146);
        bh bhVar = (bh) arrayList.get(i);
        bx bxVarIntercept = bhVar.intercept(jVarB);
        if (bxVarIntercept == null) {
            throw new NullPointerException("interceptor " + bhVar + " returned null");
        }
        if (r3Var == null || i24 >= arrayList.size() || jVarB.B2 == 1) {
            return bxVarIntercept;
        }
        bs.F(bhVar, "network interceptor ", " must call proceed() exactly once");
        return null;
    }

    public final j D(int i) {
        if (this.F == null) {
            return B(this, 0, null, null, 0, l.C("readTimeout", i, TimeUnit.MILLISECONDS), 0, null, null, null, null, null, null, null, null, 2097135);
        }
        p99.d.Q("Timeouts can't be adjusted in a network interceptor");
        return null;
    }

    public final j F(int i) {
        if (this.F == null) {
            return B(this, 0, null, null, 0, 0, l.C("writeTimeout", i, TimeUnit.MILLISECONDS), null, null, null, null, null, null, null, null, 2097119);
        }
        p99.d.Q("Timeouts can't be adjusted in a network interceptor");
        return null;
    }
}
