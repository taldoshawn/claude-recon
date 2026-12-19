package q33;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.OkHttpClient;
import p52.bk;
import p79.x;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final CopyOnWriteArraySet B = new CopyOnWriteArraySet();
    public static final Map C;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r2 = OkHttpClient.class.getPackage();
        String name = r2 != null ? r2.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(OkHttpClient.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(q29.h.class.getName(), "okhttp.Http2");
        linkedHashMap.put(q23.f.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        C = bk.BR(linkedHashMap);
    }

    public static void B(int i, String str, String str2, Throwable th) {
        int iMin;
        String strF8 = (String) C.get(str);
        if (strF8 == null) {
            strF8 = x.F8(str, 23);
        }
        if (Log.isLoggable(strF8, i)) {
            if (th != null) {
                str2 = str2 + '\n' + Log.getStackTraceString(th);
            }
            int length = str2.length();
            int i24 = 0;
            while (i24 < length) {
                int iCW = x.CW(str2, '\n', i24, 4);
                if (iCW == -1) {
                    iCW = length;
                }
                do {
                    iMin = Math.min(iCW, i24 + 4000);
                    Log.println(i, strF8, str2.substring(i24, iMin));
                    i24 = iMin;
                } while (iMin < iCW);
                i24 = iMin + 1;
            }
        }
    }

    public static void C(String str, String str2) {
        Level level;
        Logger logger = Logger.getLogger(str);
        if (B.add(logger)) {
            logger.setUseParentHandlers(false);
            if (Log.isLoggable(str2, 3)) {
                level = Level.FINE;
            } else {
                level = Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING;
            }
            logger.setLevel(level);
            logger.addHandler(g.B);
        }
    }
}
