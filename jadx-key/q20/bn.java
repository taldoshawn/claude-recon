package q20;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TimeZone;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import m90.l2;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final class bn {
    public n B0;
    public l2 B1;
    public int B2;
    public int B3;
    public int B4;
    public int B5;
    public int B6;
    public int B7;
    public long B8;
    public k16.r B9;
    public q23.f BB;
    public s C;
    public b7 G;
    public boolean H;
    public boolean J;
    public q K;
    public boolean L;
    public boolean M;
    public z N;
    public b4 P;
    public ProxySelector Q;
    public c R;
    public SocketFactory S;
    public SSLSocketFactory T;
    public X509TrustManager V;
    public List W;
    public List X;
    public HostnameVerifier Z;
    public b0 B = new b0();
    public final ArrayList D = new ArrayList();
    public final ArrayList F = new ArrayList();

    public bn() {
        TimeZone timeZone = q21.l.B;
        this.G = new p99.d();
        this.H = true;
        this.J = true;
        q qVar = c.JS;
        this.K = qVar;
        this.L = true;
        this.M = true;
        this.N = z.JT;
        this.P = b4.B;
        this.R = qVar;
        q32.g gVar = q32.g.B;
        q32.g.B.getClass();
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.S = socketFactory;
        this.W = OkHttpClient.BD;
        this.X = OkHttpClient.BC;
        this.Z = q36.f.B;
        this.B0 = n.D;
        this.B3 = y3.c.INVALID_OWNERSHIP;
        this.B4 = y3.c.INVALID_OWNERSHIP;
        this.B5 = y3.c.INVALID_OWNERSHIP;
        this.B7 = 60000;
        this.B8 = 1024L;
    }

    public final void B(bh bhVar) {
        this.D.add(bhVar);
    }

    public final void C(List list) {
        if (!list.equals(this.W)) {
            this.B9 = null;
        }
        this.W = q21.l.N(list);
    }

    public final void D(b4 b4Var) {
        if (!b4Var.equals(this.P)) {
            this.B9 = null;
        }
        this.P = b4Var;
    }

    public final void F(List list) {
        ArrayList arrayList = new ArrayList(list);
        bp bpVar = bp.H2_PRIOR_KNOWLEDGE;
        if (!arrayList.contains(bpVar) && !arrayList.contains(bp.HTTP_1_1)) {
            p99.d.B6(arrayList, "protocols must contain h2_prior_knowledge or http/1.1: ");
            return;
        }
        if (arrayList.contains(bpVar) && arrayList.size() > 1) {
            p99.d.B6(arrayList, "protocols containing h2_prior_knowledge cannot use other protocols: ");
            return;
        }
        if (arrayList.contains(bp.HTTP_1_0)) {
            p99.d.B6(arrayList, "protocols must not contain http/1.0: ");
            return;
        }
        if (arrayList.contains(null)) {
            p99.d.B3("protocols must not contain null");
            return;
        }
        arrayList.remove(bp.SPDY_3);
        if (!arrayList.equals(this.X)) {
            this.B9 = null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        listUnmodifiableList.getClass();
        this.X = listUnmodifiableList;
    }

    public final void G(long j) {
        this.B4 = q21.l.D(j);
    }

    public final void H(SocketFactory socketFactory) {
        if (socketFactory instanceof SSLSocketFactory) {
            p99.d.B3("socketFactory instanceof SSLSocketFactory");
            return;
        }
        if (!socketFactory.equals(this.S)) {
            this.B9 = null;
        }
        this.S = socketFactory;
    }
}
