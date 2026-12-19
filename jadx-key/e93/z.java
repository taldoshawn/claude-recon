package e93;

import h93.br;
import i50.dh;
import java.io.IOException;
import java.io.Serializable;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import k88.j6;
import p52.b7;
import p52.b9;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements i31.g {
    public final p51.p B;

    public z(byte b) {
        switch (b) {
            case 2:
                this.B = p51.j.D(new dh((byte) 4));
                break;
            default:
                this.B = p51.j.D(new br((byte) 21));
                break;
        }
    }

    @Override // i31.g
    public String B() {
        String name = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm()).getProvider().getName();
        name.getClass();
        return name;
    }

    @Override // i31.g
    public void C(X509Certificate[] x509CertificateArr) throws CertificateException {
        ((X509TrustManager) this.B.getValue()).checkServerTrusted(x509CertificateArr, "ECDHE_ECDSA");
    }

    public Object D(f60.k kVar, x xVar) {
        Object obj = xVar.CG;
        try {
            if (xVar.CJ) {
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                t5.d dVar = new t5.d(kVar.B38());
                t1.j jVar = (t1.j) this.B.getValue();
                d38.l lVar = new d38.l(dVar, kVar, (byte) 18);
                xVar.CJ = true;
                Object objF = t5.j.F(jVar, lVar, xVar);
                p59.b bVar = p59.b.CF;
                if (objF == bVar) {
                    return bVar;
                }
            }
        } catch (IOException unused) {
        }
        return p51.b2.B;
    }

    public Serializable F(x xVar) {
        Object objB6 = xVar.CG;
        try {
            if (xVar.CJ) {
                p51.j.F(objB6);
            } else {
                p51.j.F(objB6);
                p93.p data = ((t1.j) this.B.getValue()).getData();
                xVar.CJ = true;
                objB6 = p93.v.B6(data, xVar);
                p59.b bVar = p59.b.CF;
                if (objB6 == bVar) {
                    return bVar;
                }
            }
            Set<Map.Entry> setEntrySet = ((t5.b) objB6).B().entrySet();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : setEntrySet) {
                t5.d dVar = (t5.d) entry.getKey();
                List listDR = p79.x.DR(entry.getValue().toString(), new String[]{","}, 0, 6);
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(listDR, 10));
                Iterator it = listDR.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new d30.b(dVar.B, (String) it.next()));
                }
                b7.BB(arrayList, arrayList2);
            }
            return arrayList;
        } catch (IOException unused) {
            return b9.CF;
        }
    }

    public z(j6 j6Var) {
        this.B = p51.j.D(j6Var);
    }
}
