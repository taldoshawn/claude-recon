package j07;

import d54.ss;
import java.net.Socket;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedTrustManager;

/* JADX INFO: loaded from: classes2.dex */
public final class b6 extends X509ExtendedTrustManager {
    public final X509ExtendedTrustManager B;
    public final i26.d C;

    public b6(X509ExtendedTrustManager x509ExtendedTrustManager, i26.d dVar) {
        this.B = x509ExtendedTrustManager;
        this.C = dVar;
    }

    public final void B(X509Certificate[] x509CertificateArr) throws CertificateException {
        String str;
        int length = x509CertificateArr.length;
        int i = 0;
        while (true) {
            str = null;
            if (i >= length) {
                break;
            }
            X509Certificate x509Certificate = x509CertificateArr[i];
            i26.d dVar = this.C;
            str = (String) dVar.C.get(x509Certificate.getIssuerX500Principal());
            if (str == null) {
                String strB = i26.f.B(x509Certificate);
                str = null;
                if (strB != null) {
                    str = (String) dVar.B.get(strB);
                }
            }
            if (str != null) {
                break;
            } else {
                i++;
            }
        }
        if (str != null) {
            throw new CertificateException(ss.N("The server's certificate chain includes a certificate of, or issued by, ", str, ", a certificate authority that this app refuses"));
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        this.B.checkClientTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        B(x509CertificateArr);
        this.B.checkServerTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        X509Certificate[] acceptedIssuers = this.B.getAcceptedIssuers();
        acceptedIssuers.getClass();
        return acceptedIssuers;
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
        this.B.checkClientTrusted(x509CertificateArr, str, socket);
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
        B(x509CertificateArr);
        this.B.checkServerTrusted(x509CertificateArr, str, socket);
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
        this.B.checkClientTrusted(x509CertificateArr, str, sSLEngine);
    }

    @Override // javax.net.ssl.X509ExtendedTrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
        B(x509CertificateArr);
        this.B.checkServerTrusted(x509CertificateArr, str, sSLEngine);
    }
}
