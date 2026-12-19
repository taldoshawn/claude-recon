package d92;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements q20.bh {
    public final /* synthetic */ byte B = 1;
    public final OkHttpClient C;
    public final Object D;

    public s(d32.b1 b1Var, OkHttpClient okHttpClient) {
        this.D = b1Var;
        this.C = okHttpClient;
    }

    @Override // q20.bh
    public final q20.bx intercept(q20.bg bgVar) {
        byte b = this.B;
        Object obj = this.D;
        OkHttpClient okHttpClient = this.C;
        switch (b) {
            case 0:
                return d75.j.BP((q27.j) bgVar, "X-Target-Device-Id", okHttpClient, new c72.q((String) obj, (byte) 1));
            default:
                return d75.j.BP((q27.j) bgVar, "X-Trusted-Device-Token", okHttpClient, new d77.g(0, (d32.b1) obj, null, "", "d410857c65a4", 0, (byte) 27));
        }
    }

    public s(OkHttpClient okHttpClient, String str) {
        this.C = okHttpClient;
        this.D = str;
    }
}
