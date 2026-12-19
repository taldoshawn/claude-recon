package d71;

import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d4 {
    public static final h9.b7 B = new h9.b7(new d65.b4((byte) 24), (byte) 1);

    public static final b2 B(Uri uri) {
        String scheme = uri.getScheme();
        String host = uri.getHost();
        int port = uri.getPort();
        Integer numValueOf = Integer.valueOf(port);
        if (port == -1) {
            numValueOf = null;
        }
        return new b2(scheme, host, numValueOf);
    }
}
