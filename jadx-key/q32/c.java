package q32;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import p70.q;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements q36.g {
    public final X509TrustManager B;
    public final Method C;

    public c(X509TrustManager x509TrustManager, Method method) {
        this.B = x509TrustManager;
        this.C = method;
    }

    @Override // q36.g
    public final X509Certificate B(X509Certificate x509Certificate) {
        try {
            Object objInvoke = this.C.invoke(this.B, x509Certificate);
            objInvoke.getClass();
            return ((TrustAnchor) objInvoke).getTrustedCert();
        } catch (IllegalAccessException e) {
            throw new AssertionError("unable to get issues and signature", e);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return q.H(this.B, cVar.B) && this.C.equals(cVar.C);
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + this.C.hashCode();
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.B + ", findByIssuerAndSignatureMethod=" + this.C + ')';
    }
}
