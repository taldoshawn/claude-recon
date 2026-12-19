package g64;

import com.anthropic.claude.core.telemetry.SilentException;
import d38.fs;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements i31.g {
    public final p51.p B;

    public b() {
        this.B = p51.j.D(new i06.n((byte) 4));
    }

    @Override // i31.g
    public String B() {
        String name = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm()).getProvider().getName();
        name.getClass();
        return name;
    }

    @Override // i31.g
    public void C(X509Certificate[] x509CertificateArr) throws NoSuchAlgorithmException, KeyStoreException, CertificateException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        Object value = this.B.getValue();
        value.getClass();
        trustManagerFactory.init((KeyStore) value);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        trustManagers.getClass();
        ArrayList arrayList = new ArrayList();
        for (TrustManager trustManager : trustManagers) {
            if (trustManager instanceof X509TrustManager) {
                arrayList.add(trustManager);
            }
        }
        ((X509TrustManager) p52.b2.C1(arrayList)).checkServerTrusted(x509CertificateArr, "ECDHE_ECDSA");
    }

    public Object D(g09.d dVar) {
        Object objB6 = dVar.CG;
        long jLongValue = 0;
        try {
            if (dVar.CH) {
                p51.j.F(objB6);
            } else {
                p51.j.F(objB6);
                p93.p data = ((t1.j) this.B.getValue()).getData();
                dVar.CH = true;
                objB6 = p93.v.B6(data, dVar);
                p59.b bVar = p59.b.CF;
                if (objB6 == bVar) {
                    return bVar;
                }
            }
            Long l = (Long) ((t5.b) objB6).F(c.B);
            if (l != null) {
                jLongValue = l.longValue();
            }
        } catch (IOException unused) {
        }
        return new Long(jLongValue);
    }

    public Object F(long j, g36.q qVar) {
        Object obj = qVar.CG;
        try {
            if (qVar.CH) {
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                t1.j jVar = (t1.j) this.B.getValue();
                fs fsVar = new fs(j, (byte) 1);
                qVar.CH = true;
                Object objF = t5.j.F(jVar, fsVar, qVar);
                p59.b bVar = p59.b.CF;
                if (objF == bVar) {
                    return bVar;
                }
            }
        } catch (IOException e) {
            SilentException.B(new SilentException("The optional update prompt's dismissal time could not be written; the prompt may come back before its cooldown has passed: ".concat(i3.b.B4(e))), g59.z.CG, null, 6);
        }
        return p51.b2.B;
    }

    public b(p51.p pVar) {
        this.B = pVar;
    }
}
