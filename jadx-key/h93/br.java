package h93;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.anthropic.claude.mainactivity.MainActivity;
import d54.ss;
import h0.ct;
import h94.cm;
import i05.d9;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class br implements p69.b {
    public final /* synthetic */ byte CF;

    public /* synthetic */ br(byte b) {
        this.CF = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.b
    public final Object invoke() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        byte b = 16;
        byte b44 = 0;
        z = false;
        boolean z = false;
        ArrayList arrayListBK = null;
        switch (this.CF) {
            case 0:
                return new p79.v("(?<![A-Za-z0-9._~/-])/android-widget-builder");
            case 1:
                return h9.j.BH(null);
            case 2:
                int i = MainActivity.LM;
                return new cm(b44);
            case 3:
                int i24 = MainActivity.LM;
                return ((i58.d) ((i58.b) ss.H(i58.b.class, null))).D();
            case 4:
                return new h94.k((byte) 13);
            case 5:
                i02.bj.T("warm.deferred");
                return p51.b2.B;
            case 6:
                i02.bj.T("warm.deferredFlushed");
                return p51.b2.B;
            case 7:
            case 8:
            case 9:
                return null;
            case 10:
                return new c72.c3(b);
            case 11:
                return new c72.c3(b);
            case 12:
                return new c72.c3(b);
            case 13:
                return null;
            case 14:
                return new d9(null);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new q20.s(5, 20L, TimeUnit.SECONDS);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                long jNanoTime = System.nanoTime();
                p80.h hVar = p80.j.CG;
                return Long.valueOf(p80.j.Q(p80.l.W(5, p80.m.SECONDS)) + jNanoTime);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                Map mapBC = p52.bk.BC(new p51.k("ebed6475c2c2d80fcb199f3fe8dd6e6b3ce60b77eb15d4e42c3dec0c6f5b5105", "EM DV TLS CA - G3B"), new p51.k("49dd353dc2b919a3770645117d0e60c16115e7d1bc259eefe734b00ea434fe5f", "EM DV TLS CA - G3C"), new p51.k("e0254c7fcdc265e2f0f8a428dabb75ab4ae039b4872d62f5ee57f0877d5a8a41", "EM EV TLS CA - G3B"), new p51.k("5c0660a2b164910d8ff589c18e14552e9e0ec237dcefe2cb736d41a4811f81a0", "EM EV TLS CA - G3C"), new p51.k("43bffa19d6ef651451f6841e019931e96f6f2eaeff28ab4b6f1ce4576de2717b", "EM OV TLS CA - G3B"), new p51.k("63ecefee431d49523bc1136c4e72d0206a477086caf606cd5cf025686c109cf8", "EM OV TLS CA - G3C"), new p51.k("ec4ffa1ad0ac88081314b7aaffef6a91f97cd57291bb5ba686c5415f5eb4f6b6", "EM OV CS CA - G3B"), new p51.k("92c063d67e8f14db71d288e11266ffdaf69cbf115f7bab14f3bc2f68d25e0e30", "EM OV CS CA - G3C"));
                Map mapBC2 = p52.bk.BC(new p51.k("CN=EM DV TLS CA - G3B,O=eMudhra BV,C=NL", "EM DV TLS CA - G3B"), new p51.k("CN=EM DV TLS CA - G3C,O=eMudhra Inc,C=US", "EM DV TLS CA - G3C"), new p51.k("CN=EM EV TLS CA - G3B,O=eMudhra BV,C=NL", "EM EV TLS CA - G3B"), new p51.k("CN=EM EV TLS CA - G3C,O=eMudhra Inc,C=US", "EM EV TLS CA - G3C"), new p51.k("CN=EM OV TLS CA - G3B,O=eMudhra BV,C=NL", "EM OV TLS CA - G3B"), new p51.k("CN=EM OV TLS CA - G3C,O=eMudhra Inc,C=US", "EM OV TLS CA - G3C"), new p51.k("CN=EM OV CS CA - G3B,O=eMudhra BV,C=NL", "EM OV CS CA - G3B"), new p51.k("CN=EM OV CS CA - G3C,O=eMudhra Inc,C=US", "EM OV CS CA - G3C"));
                LinkedHashMap linkedHashMap = new LinkedHashMap(p52.bl.B7(mapBC2.size()));
                for (Map.Entry entry : mapBC2.entrySet()) {
                    linkedHashMap.put(new X500Principal((String) entry.getKey()), entry.getValue());
                }
                return new i26.d(mapBC, linkedHashMap);
            case 21:
                KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore.load(null);
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init(keyStore);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                trustManagers.getClass();
                ArrayList arrayList = new ArrayList();
                int length = trustManagers.length;
                while (b44 < length) {
                    TrustManager trustManager = trustManagers[b44];
                    if (trustManager instanceof X509TrustManager) {
                        arrayList.add(trustManager);
                    }
                    b44++;
                }
                return (X509TrustManager) p52.b2.C1(arrayList);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return null;
            case 24:
                HandlerThread handlerThread = new HandlerThread("FrozenFrameDays");
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            case 25:
                i42.b0 b0Var = j07.c4.C;
                if (b0Var != null && ct.C(b0Var.B.F)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 26:
                i36.z zVar = i36.z.B;
                try {
                    arrayListBK = g04.b.BK(System.currentTimeMillis(), 0);
                    break;
                } catch (Throwable unused) {
                }
                zVar.L("crash_log", arrayListBK == null ? "shut" : "open");
                return p51.b2.B;
            case 27:
                return Long.valueOf(SystemClock.elapsedRealtime() + 300);
            case 28:
            default:
                return null;
        }
    }

    public /* synthetic */ br(Object obj, byte b) {
        this.CF = b;
    }
}
