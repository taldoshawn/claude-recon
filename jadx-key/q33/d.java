package q33;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import m90.l2;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends l2 {
    public final X509TrustManager C;
    public final X509TrustManagerExtensions D;

    public d(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        super((byte) 16);
        this.C = x509TrustManager;
        this.D = x509TrustManagerExtensions;
    }

    @Override // m90.l2
    public final List L(List list, String str) throws SSLPeerUnverifiedException {
        try {
            List<X509Certificate> listCheckServerTrusted = this.D.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str);
            listCheckServerTrusted.getClass();
            return listCheckServerTrusted;
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).C == this.C;
    }

    @Override // m90.l2
    public final int hashCode() {
        return System.identityHashCode(this.C);
    }
}
