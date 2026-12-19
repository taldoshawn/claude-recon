package q32;

import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.net.ssl.EchConfigList;
import android.os.Build;
import android.os.StrictMode;
import android.util.CloseGuard;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import k69.j;
import l58.m;
import m90.jk;
import m90.l2;
import p52.t;
import p79.v;
import q33.h;
import q33.l;
import q33.p;
import q33.r;
import q33.s;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends g implements f {
    public static final boolean G;
    public Context D;
    public final ArrayList F;

    static {
        G = Build.VERSION.SDK_INT >= 29;
    }

    public b() {
        int i = Build.VERSION.SDK_INT;
        List listC0 = t.C0(new s[]{i >= 37 ? new q33.c((byte) 1) : null, i >= 29 ? new q33.c((byte) 0) : null, new r(h.G), new r(p.B), new r(l.B)});
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listC0;
        int size = arrayList2.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayList2.get(i24);
            i24++;
            if (((s) obj).B()) {
                arrayList.add(obj);
            }
        }
        this.F = arrayList;
    }

    @Override // q32.f
    public final Context B() {
        return this.D;
    }

    @Override // q32.f
    public final void C(Context context) {
        this.D = context;
    }

    @Override // q32.g
    public final l2 D(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        q33.d dVar = x509TrustManagerExtensions != null ? new q33.d(x509TrustManager, x509TrustManagerExtensions) : null;
        if (dVar != null) {
            return dVar;
        }
        StrictMode.noteSlowCall("buildTrustRootIndex");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new q36.b(new q36.c((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length)));
    }

    @Override // q32.g
    public final void F(SSLSocket sSLSocket, String str, List list, q41.p pVar) {
        Object obj;
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        int i = 0;
        do {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!((s) obj).D(sSLSocket));
        s sVar = (s) obj;
        if (sVar != null) {
            sVar.C(sSLSocket, str, list, pVar);
        }
    }

    @Override // q32.g
    public final q26.b H(SSLException sSLException) {
        String publicHostname;
        byte[] bytes;
        if (Build.VERSION.SDK_INT < 37 || !g74.c.P(sSLException) || (publicHostname = g74.c.F(sSLException).getPublicHostname()) == null) {
            return null;
        }
        v vVar = q26.b.D;
        EchConfigList retryConfigList = g74.c.F(sSLException).getRetryConfigList();
        q41.p pVar = null;
        if (retryConfigList != null && (bytes = retryConfigList.toBytes()) != null) {
            int length = bytes.length;
            jk.BL(bytes.length, 0L, length);
            pVar = new q41.p(t.BN(bytes, 0, length));
        }
        return m.BD(publicHostname, pVar);
    }

    @Override // q32.g
    public final String J(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        int i = 0;
        do {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!((s) obj).D(sSLSocket));
        s sVar = (s) obj;
        if (sVar != null) {
            return sVar.F(sSLSocket);
        }
        return null;
    }

    @Override // q32.g
    public final Object K() {
        if (Build.VERSION.SDK_INT < 30) {
            return super.K();
        }
        CloseGuard closeGuard = new CloseGuard();
        closeGuard.open("response.body().close()");
        return closeGuard;
    }

    @Override // q32.g
    public final void N(Object obj, String str) {
        if (Build.VERSION.SDK_INT < 30) {
            super.N(obj, str);
        } else {
            obj.getClass();
            j.G(obj).warnIfOpen();
        }
    }
}
