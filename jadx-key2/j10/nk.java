package j10;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nk {
    public static final g16.b0 B;
    public static final g16.b0 C;
    public static final g16.b0 D;

    static {
        g16.b0.B.getClass();
        B = g16.z.B("sessions_requests");
        C = g16.z.B("sessions_okhttp");
        D = g16.z.B("sessions_sse");
    }

    public static final OkHttpClient B(g16.b2 b2Var) {
        q20.bn bnVarC = ((OkHttpClient) b2Var.G(OkHttpClient.class, C)).C();
        bnVarC.G(nh.G);
        bnVarC.D.add(0, i23.b6.B);
        return new OkHttpClient(bnVarC);
    }
}
