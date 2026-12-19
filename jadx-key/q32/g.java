package q32;

import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import android.util.Log;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import l58.q;
import m90.l2;
import okhttp3.OkHttpClient;
import q41.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static volatile g B;
    public static final Logger C;

    static {
        try {
            for (Map.Entry entry : q33.f.C.entrySet()) {
                q33.f.C((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (RuntimeException e) {
            System.err.println("Possibly running android unit test without robolectric");
            e.printStackTrace();
        } catch (UnsatisfiedLinkError e14) {
            System.err.println("Possibly running android unit test without robolectric");
            e14.printStackTrace();
        }
        g bVar = b.G ? new b() : null;
        if (bVar == null) {
            boolean z = d.G;
            bVar = q.F();
        }
        if (bVar == null) {
            p99.d.B4(Build.VERSION.SDK_INT, "Expected Android API level 21+ but was ");
        } else {
            B = bVar;
            C = Logger.getLogger(OkHttpClient.class.getName());
        }
    }

    public abstract l2 D(X509TrustManager x509TrustManager);

    public abstract void F(SSLSocket sSLSocket, String str, List list, p pVar);

    public void G(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public q26.b H(SSLException sSLException) {
        return null;
    }

    public abstract String J(SSLSocket sSLSocket);

    public Object K() {
        if (C.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean L(String str) {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    public void M(int i, String str, Throwable th) {
        if (i == 5) {
            boolean z = d.G;
            q.X();
            Log.w("OkHttp", str, th);
        } else {
            boolean z8 = d.G;
            q.X();
            Log.i("OkHttp", str, th);
        }
    }

    public void N(Object obj, String str) {
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        M(5, str, (Throwable) obj);
    }

    public SSLContext P() throws NoSuchAlgorithmException {
        StrictMode.noteSlowCall("newSSLContext");
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.getClass();
        return sSLContext;
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
