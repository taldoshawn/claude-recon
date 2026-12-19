package k78;

import android.os.Build;
import j84.bb0;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import p52.b2;
import q20.bn;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j {
    public static final List B = p52.v.T("x25519", "secp256r1", "secp384r1");

    public static final void B(SSLParameters sSLParameters) {
        List listS = p52.v.S("X25519MLKEM768");
        String[] namedGroups = sSLParameters.getNamedGroups();
        sSLParameters.setNamedGroups((String[]) b2.BS(b2.CZ(listS, namedGroups != null ? p52.t.B5(namedGroups) : B)).toArray(new String[0]));
    }

    public static final OkHttpClient C(OkHttpClient okHttpClient, boolean z, bb0 bb0Var) {
        if (Build.VERSION.SDK_INT < 37) {
            return okHttpClient;
        }
        bn bnVarC = okHttpClient.C();
        SSLSocketFactory sSLSocketFactory = okHttpClient.S;
        if (sSLSocketFactory == null) {
            p99.d.Q("CLEARTEXT-only client");
            return null;
        }
        l lVar = new l(sSLSocketFactory, z, (p69.b) bb0Var.invoke());
        X509TrustManager x509TrustManager = okHttpClient.T;
        if (x509TrustManager == null) {
            p99.d.Q("Required value was null.");
            return null;
        }
        if (!lVar.equals(bnVarC.T) || !x509TrustManager.equals(bnVarC.V)) {
            bnVarC.B9 = null;
        }
        bnVarC.T = lVar;
        q32.g gVar = q32.g.B;
        bnVarC.B1 = q32.g.B.D(x509TrustManager);
        bnVarC.V = x509TrustManager;
        return new OkHttpClient(bnVarC);
    }
}
