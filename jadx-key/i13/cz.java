package i13;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cz implements i22.c0 {
    public final /* synthetic */ g16.b2 B;

    public final Integer B() {
        q20.b0 b0Var;
        int size;
        OkHttpClient okHttpClient = (OkHttpClient) this.B.L(OkHttpClient.class, g16.b1.B);
        if (okHttpClient == null || (b0Var = okHttpClient.B) == null) {
            return null;
        }
        synchronized (b0Var) {
            size = b0Var.F.size();
        }
        return Integer.valueOf(size);
    }
}
