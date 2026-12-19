package q20;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public final b4 B;
    public final SocketFactory C;
    public final SSLSocketFactory D;
    public final HostnameVerifier F;
    public final n G;
    public final c H;
    public final Proxy J;
    public final ProxySelector K;
    public final bf L;
    public final List M;
    public final List N;

    public b(String str, int i, b4 b4Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, n nVar, c cVar, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        this.B = b4Var;
        this.C = socketFactory;
        this.D = sSLSocketFactory;
        this.F = hostnameVerifier;
        this.G = nVar;
        this.H = cVar;
        this.J = proxy;
        this.K = proxySelector;
        bd bdVar = new bd();
        bdVar.L(sSLSocketFactory != null ? "https" : "http");
        bdVar.G(str);
        if (1 > i || i >= 65536) {
            p99.d.B5(z7.d.R("unexpected port: ", i));
            throw null;
        }
        bdVar.G = i;
        this.L = bdVar.C();
        this.M = q21.l.N(list);
        this.N = q21.l.N(list2);
    }

    public final boolean B(b bVar) {
        return p70.q.H(this.B, bVar.B) && p70.q.H(this.H, bVar.H) && this.M.equals(bVar.M) && this.N.equals(bVar.N) && p70.q.H(this.K, bVar.K) && p70.q.H(this.J, bVar.J) && p70.q.H(this.D, bVar.D) && p70.q.H(this.F, bVar.F) && p70.q.H(this.G, bVar.G) && this.L.G == bVar.L.G;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.L.equals(bVar.L) && B(bVar);
    }

    public final int hashCode() {
        return ((((((((e8.l.G(e8.l.G((((e8.l.F(527, 31, this.L.L) + this.B.hashCode()) * 31) + this.H.hashCode()) * 31, 31, this.M), 31, this.N) + this.K.hashCode()) * 31) + Objects.hashCode(this.J)) * 31) + Objects.hashCode(this.D)) * 31) + Objects.hashCode(this.F)) * 31) + Objects.hashCode(this.G);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        bf bfVar = this.L;
        sb.append(bfVar.F);
        sb.append(':');
        sb.append(bfVar.G);
        sb.append(", ");
        Proxy proxy = this.J;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.K;
        }
        return q68.c.F(sb, str, '}');
    }
}
