package q32;

import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import m90.l2;
import okhttp3.OkHttpClient;
import q33.h;
import q33.l;
import q33.p;
import q33.r;
import q33.s;
import q33.t;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends g implements f {
    public static final boolean G;
    public Context D;
    public final ArrayList F;

    static {
        G = Build.VERSION.SDK_INT < 29;
    }

    public d() {
        t tVar;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            Class.forName("com.android.org.conscrypt.OpenSSLSocketFactoryImpl");
            Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            tVar = new t(cls);
        } catch (Exception e) {
            CopyOnWriteArraySet copyOnWriteArraySet = q33.f.B;
            q33.f.B(5, OkHttpClient.class.getName(), "unable to load android socket classes", e);
            tVar = null;
        }
        int i = 0;
        List listC0 = p52.t.C0(new s[]{tVar, new r(h.G), new r(p.B), new r(l.B)});
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listC0;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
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
        q36.g cVar;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        q33.d dVar = x509TrustManagerExtensions != null ? new q33.d(x509TrustManager, x509TrustManagerExtensions) : null;
        if (dVar != null) {
            return dVar;
        }
        try {
            StrictMode.noteSlowCall("buildTrustRootIndex");
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            cVar = new c(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused2) {
            X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
            cVar = new q36.c((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
        }
        return new q36.b(cVar);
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
    public final void G(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e;
            }
            throw new IOException("Exception in connect", e);
        }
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
    public final boolean L(String str) {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // q32.g
    public final void M(int i, String str, Throwable th) {
        if (i == 5) {
            Log.w("OkHttp", str, th);
        } else {
            Log.i("OkHttp", str, th);
        }
    }

    @Override // q32.g
    public final SSLContext P() throws NoSuchAlgorithmException {
        StrictMode.noteSlowCall("newSSLContext");
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.getClass();
        return sSLContext;
    }
}
